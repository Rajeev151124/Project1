<%@page import="javax.imageio.spi.ServiceRegistry"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.TurnAroundConsTbl" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeMonthlyVisitByClinicsVO" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeOPDTrackSheet" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeTrendAnalysisVO" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<%@ page import="com.cgsl.neura.bean.AuditLogTbl" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<%	ArrayList list	=	null;
		int listSize	=	0;
		if(request.getAttribute("detailsList")!=null){
			list	=	(ArrayList)request.getAttribute("detailsList");
			listSize	=	list.size();
		}
		ArrayList unassignedList	=	null;
		if(request.getAttribute("unassignedList")!=null){
			unassignedList	=	(ArrayList)request.getAttribute("unassignedList");
		}
		ArrayList patientSourceList	=	null;
		if(request.getAttribute("patientSourceList")!=null){
			patientSourceList	=	(ArrayList)request.getAttribute("patientSourceList");
		}
		ArrayList externalReferralsList	=	null;
		if(request.getAttribute("externalReferralsList")!=null){
			externalReferralsList	=	(ArrayList)request.getAttribute("externalReferralsList");
		}
		ArrayList patList	=	null;
		if(request.getAttribute("patList")!=null){
			patList	=	(ArrayList)request.getAttribute("patList");
		}
		ArrayList tatAnalysisOPDlist	=	null;
		if(request.getAttribute("tatAnalysisOPDlist")!=null){
			tatAnalysisOPDlist	=	(ArrayList)request.getAttribute("tatAnalysisOPDlist");
		}
		ArrayList<TurnAroundConsTbl> HealthChecksReport	=	null;
		if(request.getAttribute("HealthChecksReport")!=null){
			HealthChecksReport	=	(ArrayList)request.getAttribute("HealthChecksReport");
		}
		ArrayList healthCheckReportList	=	null;
		if(request.getAttribute("healthCheckReportList")!=null){
			healthCheckReportList	=	(ArrayList)request.getAttribute("healthCheckReportList");
		}
		ArrayList<Object[]> opdVisitList	=	null;
		if(request.getAttribute("opdVisitList")!=null){
			opdVisitList	=	(ArrayList<Object[]>)request.getAttribute("opdVisitList");
		}
		ArrayList currInpatientList	=	null;
		if(request.getAttribute("currentInpatientList")!=null){		  
			currInpatientList	=	(ArrayList)request.getAttribute("currentInpatientList");
		}
		ArrayList  procEncterRprtList = null;
		if(request.getAttribute("procedureEncnterRprt")!=null){			
			procEncterRprtList = (ArrayList)request.getAttribute("procedureEncnterRprt");
		}
       ArrayList ageRangeList = null;
       if(request.getAttribute("patientAgeRangeList")!=null){
    	   ageRangeList = (ArrayList)request.getAttribute("patientAgeRangeList");    	   
       }
	   ArrayList advicedList = null;
       if(request.getAttribute("advicedAdmReports")!=null){
    	   advicedList = (ArrayList)request.getAttribute("advicedAdmReports");    	   
       }
       ArrayList opToIpRptList = null;
       if(request.getAttribute("opToIpConReports")!=null){
    	   opToIpRptList = (ArrayList)request.getAttribute("opToIpConReports");    	   
       }
	    ArrayList NoShowRptList = null;
       if(request.getAttribute("noShowApptSheduleReports")!=null){
    	   NoShowRptList = (ArrayList)request.getAttribute("noShowApptSheduleReports");    	   
       }
	   ArrayList encounterOpenCloseReasonList = null;
       if(request.getAttribute("encounterOpenCloseReasonReport")!=null){
    	   encounterOpenCloseReasonList = (ArrayList)request.getAttribute("encounterOpenCloseReasonReport");    	   
       }
	   ArrayList tatAnalysisForCardiologyList = null;
       if(request.getAttribute("tatAnalysisForCardiology")!=null){
    	   tatAnalysisForCardiologyList = (ArrayList)request.getAttribute("tatAnalysisForCardiology");    	   
       }
	   ArrayList tatAnalysisForEntList = null;
       if(request.getAttribute("tatAnalysisForEnt")!=null){
    	   tatAnalysisForEntList = (ArrayList)request.getAttribute("tatAnalysisForEnt");    	   
       }
	   ArrayList tatAnalysisForEndoscopyList = null;
       if(request.getAttribute("tatAnalysisForEndoscopy")!=null){
    	   tatAnalysisForEndoscopyList = (ArrayList)request.getAttribute("tatAnalysisForEndoscopy"); 		
       }
	   ArrayList tatAnalysisFoNuclearrMedicineList=null;
       if(request.getAttribute("tatAnalysisFoNuclearrMedicine")!=null){
    	   tatAnalysisFoNuclearrMedicineList = (ArrayList)request.getAttribute("tatAnalysisFoNuclearrMedicine");    	   
       }
	   ArrayList<AuditLogTbl> PatientAuditLogReportList = null;
	   if(request.getAttribute("PatientAuditLogReportList")!=null){
		   PatientAuditLogReportList = (ArrayList<AuditLogTbl>)request.getAttribute("PatientAuditLogReportList");    	   
       }
	   ArrayList registrationDiscountList = null;
	   if(request.getAttribute("registrationDiscountList")!=null){
		   registrationDiscountList = (ArrayList)request.getAttribute("registrationDiscountList");    	   
       }
	   ArrayList PatientCategoryChangeReportlist = null;
	   if(request.getAttribute("PatientCategoryChangeReportlist")!=null){
		   PatientCategoryChangeReportlist = (ArrayList)request.getAttribute("PatientCategoryChangeReportlist");  	   
       }
	   %>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript"src="js/frontOfficeReports.js"></script>	
		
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate				= null;
						String reportCategory	= null;
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}						
						if(reportCategory!=null && reportCategory.equals("PatientCategoryReport")){%>
							PatientCategoryReport('<%=userName%>');
							document.getElementById('PatientCategoryReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("PatientSourceReport")){%>
							PatientSourceReport('<%=userName%>');
							document.getElementById('PatientSourceReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("PatientDataBase")){%>
							PatientDataBase('<%=userName%>');
							document.getElementById('PatientDataBase').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("UnassignedPatients")){%>
							UnassignedPatients('<%=userName%>');
							document.getElementById('UnassignedPatients').style.display	=	"table";
					<%  }  
						if(reportCategory!=null && reportCategory.equals("ExternalReferralsReport")){%>
							ExternalReferralsReport('<%=userName%>');
							document.getElementById('ExternalReferralsReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("TatRegistrationDesk")){%>
							TatRegistrationDesk('<%=userName%>');
							document.getElementById('TatRegistrationDesk').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("PatientHistoryReport")){%>
							PatientHistoryReport('<%=userName%>');
							document.getElementById('PatientHistoryReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("EveningClinicsReport")){%>
							EveningClinicsReport('<%=userName%>');
							document.getElementById('EveningClinicsReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("TrendAnalysisReport")){%>
							TrendAnalysisReport('<%=userName%>');
							document.getElementById('TrendAnalysisReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("CrossRefferalReport")){%>
							CrossRefferalReport('<%=userName%>');
							document.getElementById('CrossRefferalReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("CancelBedInfoReport")){%>
							CancelBedReport('<%=userName%>');
							document.getElementById('CancelBedInfoReportTbl').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("AppointmentSchedulingMasterReport")){%>
							AppointmentSchedulingMasterReport('<%=userName%>');
							document.getElementById('AppointmentSchedulingMasterReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("AdmissionsIPDEncounterReport")){%>
							AdmissionsIPDEncounterReport('<%=userName%>');
							document.getElementById('AdmissionsIPDEncounterReport').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("OPDVisitReport")){%>
							OPDVisitReport('<%=userName%>');
							document.getElementById('OPDVisitReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("DailyMonthlyVisitByClinics")){%>
							DailyMonthlyVisitByClinics('<%=userName%>');
							document.getElementById('DailyMonthlyVisitByClinics').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("TATAnalysisReportOPD")){%>
							TATAnalysisReportOPD('<%=userName%>');
							document.getElementById('TATAnalysisReportOPD').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("NationalityWiseOPDVisits")){%>
							NationalityWiseOPDVisits('<%=userName%>');
							document.getElementById('NationalityWiseOPDVisits').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("PatientCategoryChangeReport")){%>
				    
				    //below function (PatientCategoryChangeReport) we are calling in frontofficereports.js file,we should must mention function or function,
					//in dynamic
					
						PatientCategoryChangeReport('<%=userName%>');
						document.getElementById('PatientCategoryChangeReport').style.display	=	"table";
				<%} 
						if(reportCategory!=null && reportCategory.equals("DailyMonthlyVisitByPractitioner")){%>
							DailyMonthlyVisitByPractitioner('<%=userName%>');
							document.getElementById('DailyMonthlyVisitByPractitioner').style.display	=	"table";
					<%  }   
						if(reportCategory!=null && reportCategory.equals("VisitByPractitionerHealthCheckPackage")){%>
							VisitByPractitionerHealthCheckPackage('<%=userName%>');
							document.getElementById('VisitByPractitionerHealthCheckPackage').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("HealthChecksReport")){%>
							HealthChecksReport('<%=userName%>');
							document.getElementById('HealthChecksReport').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("OPDTrackSheet")){%>
							OPDTrackSheet('<%=userName%>');
							document.getElementById('OPDTrackSheet').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("CurrentInPatientCheckList")){%>					
						   currentInpatientTable('<%=userName%>');
						   cancelMandatory();
						   document.getElementById('currInpatientTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("ProcedureEncounterReport")){%>					
						    ProcedureEncounterReportTbl('<%=userName%>');	
						   	document.getElementById('procEncntrReprtTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("PatientAgeRangeReport")){%>
					      PatientCountRptTbl('<%=userName%>');
					      document.getElementById('PatientCountRptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("AdvisedAdmissionReport")){%>
					      AdvisedAdmissionReportTbl('<%=userName%>');
					      document.getElementById('AdvisedAdmissionReport').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("OPtoIPConversionReport")){%>
					      OpToIpConvertReportTbl('<%=userName%>');
					      document.getElementById('OPtoIPConversionReport').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("NoShowsAppointmentAndSchedulingReport")){%>
					      noShowsAppointmentAndScheduling('<%=userName%>');
					      document.getElementById('NoShowsAppointmentAndSchedulingReportTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("EncounteOpenCloseReport")){%>
					      encounteOpenCloseReport('<%=userName%>');
					      document.getElementById('EncounteOpenCloseReportTbl').style.display = "table";
					<%} if(reportCategory!=null && reportCategory.equals("DoctorConsultationReport")){%>
							DoctorConsultationReport('<%=userName%>');
							document.getElementById('DoctorConsultationReport').style.display	=	"table";
					<%}if(reportCategory!=null && reportCategory.equals("TestFrequencyReport")){%>
					      TestfrequencyReport('<%=userName%>');
					     document.getElementById('TestfrequencyReport').style.display = "table";	  
					<%}if(reportCategory!=null && reportCategory.equals("TestWiseRegistrationReport")){%>
					      TestwiseregistrationreportTbl('<%=userName%>');
					      document.getElementById('TestWiseRegistrationReport').style.display = "table"
					<%}if(reportCategory!=null && reportCategory.equals("DiscountReport")){%>
					      DiscountReportTbl('<%=userName%>');
					      document.getElementById('DiscountReport').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("CurrentInpatientOccupancyReportPROs")){%>					
						   CurrentInpatientOccupancyReportPROsTbl('<%=userName%>');
						   document.getElementById('CurrentInpatientOccupancyReportPROsTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForEndoscopy")){%>
						TATAnalysisReportForEndoscopy('<%=userName%>');
				      	document.getElementById('TATAnalysisReportForEndoscopy').style.display = "table"
					<%}if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForENT")){%>
							TATAnalysisReportForEnt('<%=userName%>');
							document.getElementById('TATAnalysisReportForENT').style.display = "table"
					<%}if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForCardiology")){%>
							TATAnalysisReportForCardiology('<%=userName%>');
							document.getElementById('TATAnalysisReportForCardiology').style.display = "table"
					<%}if(reportCategory!=null && reportCategory.equals("TransferPractitionerReport")){%>
					 TransferPractitionerReport('<%=userName%>');
			//PatientCategoryReportTransferPractitionerReportss
			
			document.getElementById('TransferPractitionerReport').style.display	=	"table";
	<%  }ArrayList transferPractititonerReportList = null;
					   if(request.getAttribute("transferPractititonerReportList")!=null){
						   transferPractititonerReportList = (ArrayList)request.getAttribute("transferPractititonerReportList"); 
						   System.out.println("balu new arrival   Two-----------------------");
				        System.out.println("balu new transferPractititonerReportList"+transferPractititonerReportList);	   
				  		   
				       }if(reportCategory!=null && reportCategory.equals("PatientAuditLogReport")){%>
							patientAuditLogReport('<%=userName%>');
							document.getElementById('patientIdLbl').style.display="table-cell";
							document.getElementById('patientIdTxt').style.display="table-cell";
							$('#fromDateLbl').hide();
							$('#toDateLbl').hide();
							$('#fromDateTxt').hide();
							$('#toDateTxt').hide();
							document.getElementById('PatientAuditLogReportTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("RegistrationDiscountReport")){%>
							RegistrationDiscountReportFun('<%=userName%>');
							document.getElementById('RegistrationDiscountReport').style.display = "table";
					<%	}%>
					
			});	
			function exportToExcelFun(val) {
				if(val=="PatientCategoryChangeReport"){
					$j('#PatientCategoryChangeReport').table2excel({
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
				if(val=="TransferPractitionerReport"){
					$j('#TransferPractitionerReport').table2excel({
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
			if(val=="OPDVisitReport"){
			$j('#OPDVisitReport').table2excel({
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
			if(val=="CrossRefferalReport"){
				$j('#CrossRefferalReport').table2excel({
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
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Front Office Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="frontOfficeReportsAction.do" method="post">		
							<table>
								<tr>
									<td> Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="trendAnalysisCheck()">	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"FrontOffice");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td id="fromDateTxt">
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td id="toDateTxt">
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
									<td id="patientIdLbl" style="display:none">Patient Id<span id="patId" class="mandatory">*</span></td>
									<td style="display:none" id="patientIdTxt">
										<input type="text" id="patientId" name="patientId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>
									</td>
								</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printOPDReports')" />
										<input type="reset" id="reset" name="reset" value="Reset" />
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
			<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
			
			<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
			
			<div id="demo_jui">
		        <table id="PatientCategoryReport" style="display:none" class="display" width="centre">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Date</th><th>Contact Number</th><th>Gender</th>
							<th>Age</th><th>Email Address</th><th>Patient Category</th><th>Details</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("PatientCategoryReport") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize ; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								  <tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>2 && obj[2]!=null){
										if(obj[3]!=null){%>
											<td><%=obj[2].toString()+" "+obj[3].toString()%></td>
								<%		}else{%>
											<td><%=obj[2].toString()%></td>
								<%		}%>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>0 && obj[0]!=null){%>
										<td><%=sdf.format((Date)obj[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){
										String gender	=	"";
										gender			=	obj[5].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){
										String age	=	util.convertDatetoAge(sdf1.format((Date)obj[6]));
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
								<%	}
									if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>8 && obj[8]!=null){%>
									<td><%=obj[8].toString()%></td>
								<%	}else{%>
									<td></td>
									<%	}
									if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								  </tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
			
				<table id="PatientSourceReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Date</th><th>Contact Number</th><th>Email Address</th>
							<th>Gender</th><th>Age</th><th>Nationality</th><th>Patient Source</th><th>Free Text Remarks</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("PatientSourceReport") && patientSourceList!=null && patientSourceList.size()>0){ 
						         int size=patientSourceList.size();
							for (int i = 0; i <size; i++){
								Object[] edt	=	(Object[])patientSourceList.get(i);	%>
								<tr>
								<%	if(edt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>0 && edt[0]!=null){%>
										<td><%=edt[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(edt.length>1 && edt[1]!=null){%>
										<td><%=edt[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>2 && edt[2]!=null){%>
										<td><%=sdf.format((Date)edt[2])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>3 && edt[3]!=null){%>
										<td><%=edt[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>4 && edt[4]!=null){%>
										<td><%=edt[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>5 && edt[5]!=null){
										String gender	=	"";
										gender			=	edt[5].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}
									if(edt.length>6 && edt[6]!=null){%>
										<td><%=edt[6].toString() %></td>
								<%  }else{ %>
								       <td></td>   	
								<%	}
									if(edt.length>7 && edt[7]!=null){%>
										<td><%=edt[7].toString() %></td>
								<%  }else{ %>
								       <td></td>   	
								<%	}
									if(edt.length>8 && edt[8]!=null){%>
										<td><%=edt[8].toString()%></td>		
								<%  }else{%>
										<td></td>		
								<%	}
									if(edt.length>9 && edt[9]!=null){%>
										<td><%=edt[9].toString()%></td>		
								<%  }else{%>
										<td></td>	
								<%  } %>
								</tr>
					<% 		}patientSourceList.clear();
						} %>
		            </tbody>
		        </table>
				
				<table id="PatientDataBase" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Date</th><th>Contact Number</th><th>Email Address</th>
							<th>Occupation</th><th>Language</th><th>Town/City</th><th>Nationality</th><th>Age</th><th>Gender</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("PatientDataBase") && patList!=null && patList.size()>0){ 
							int size=patList.size();
							for (int i = 0; i < size; i++){
								Object[] pdt	=	(Object[])patList.get(i);		 %>
								<tr>
								<%	if(pdt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(pdt.length>0 && pdt[0]!=null){%>
										<td><%=pdt[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(pdt.length>1 && pdt[1]!=null){%>
									<td><%=pdt[1].toString()%></td>
							<%	}else{%>
									<td></td>
								<%	}if(pdt.length>2 && pdt[2]!=null){%>
										<td><%=sdf.format((Date)pdt[2])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>3 && pdt[3]!=null){%>
										<td><%=pdt[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>4 && pdt[4]!=null){%>
										<td><%=pdt[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>5 && pdt[5]!=null){%>
										<td><%=pdt[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>6 && pdt[6]!=null){%>
										<td><%=pdt[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>7 && pdt[7]!=null){%>
											<td><%=pdt[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>8 && pdt[8]!=null){%>
										<td><%=pdt[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(pdt.length>9 && pdt[9]!=null){
									String age	=	util.convertDatetoAge(sdf1.format((Date)pdt[9]));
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
								<%	}
								if(pdt.length>10 && pdt[10]!=null){
										String gender	=	"";
										gender			=	pdt[10].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}%>
								</tr>
					<% 		}patList.clear();
						} %>
		            </tbody>
		        </table>
				<table id="UnassignedPatients" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter - OP/IP</th><th>Date</th>
							<th>Unassigned - Remarks</th><th>Referred to - Practitioner Name</th><th>Speciality</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("UnassignedPatients") && unassignedList!=null && unassignedList.size()>0){ 
							int j=0;
							int size=unassignedList.size();
							for (int i = 0; i < size; i++){
								Object[] edt	=	(Object[])unassignedList.get(i);		 %>
								<tr>
								<%	if(edt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>0 && edt[0]!=null){%>
										<td><%=edt[0]%></td>
								<%	}else{%>
										<td></td>
								<%		}
									if(edt.length>1 && edt[1]!=null){%>
										<td><%=edt[1].toString()%></td>
							<%		}else{%>
									<td></td>
								<%  }
									if(edt.length>2 && edt[2]!=null){%>
									<td><%=edt[2]%></td>
								<%		}else{%>
									<td></td>
								<%	}
									if(edt.length>3 && edt[3]!=null){%>
										<td><%=sdf.format((Date)edt[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>4 && edt[4]!=null){%>
										<td><%=edt[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>5 && edt[5]!=null){%>
									<td><%=edt[5].toString()%></td>
							<%	}else{%>
									<td></td>
								<%	}
									if(edt.length>6 && edt[6]!=null){%>
									<td><%=edt[6].toString()%></td>
							<%	}else{%>
									<td></td>
								<%	}
									j++;%>
									
								</tr>
					<% 		}unassignedList.clear();
						} %>
		            </tbody>
		        </table>
				
				<table id="ExternalReferralsReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter - OP/IP</th><th>Date</th>
		                    <th>Referred By - External Source</th><th>Referred To</th><th>Speciality</th>
						</tr>
		            </thead>					
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("ExternalReferralsReport") && externalReferralsList!=null && externalReferralsList.size()>0){ 
		          			int j=1;
							int size=externalReferralsList.size();
							for (int i = 0; i <size; i++){
								Object[] edt	=	(Object[])externalReferralsList.get(i);	 %>
								<tr>
									<%	if(edt!=null){%>
											<td align="center"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(edt.length>0 && edt[0]!=null){%>
											<td><%=edt[0]%></td>
									<%	}else{%>
											<td></td>
									<%		}
										if(edt.length>1 && edt[1]!=null){%>
											<td><%=edt[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%  }if(edt.length>2 && edt[2]!=null){%>
											<td><%=edt[2]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(edt.length>3&& edt[3]!=null){%>
											<td align="center"><%=sdf.format((Date)edt[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edt.length>4 && edt[4]!=null){%>
											<td><%=edt[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edt.length>5 && edt[5]!=null){%>
											<td><%=edt[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edt.length>6 && edt[6]!=null){%>
											<td><%=edt[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
									j++;%>
								</tr>
					<% 		}externalReferralsList.clear();
						} %>
		            </tbody>
		        </table>
				
				<table id="TatRegistrationDesk" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Date</th><th>Registration Time in</th>
							<th>Registration Time Out</th><th>Net Time (mm:ss)</th><th>Generated By</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("TatRegistrationDesk") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
							Date timeIn		=	null;
							Date timeOut	=	null;
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String patientName	=	"";
									if(obj.length>2 && obj[2]!=null){
										patientName =  obj[2].toString();
									}
									if(obj.length>3 && obj[3]!=null){
										patientName	=	patientName +" "+ obj[3].toString();
									}%>
									<td><%=patientName%></td>
								<%	if(obj.length>0 && obj[0]!=null){%>
										<td align="center"><%=sdf.format((Date)obj[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>4 && obj[4]!=null){
										timeIn	=	(Date)obj[4];
									%>
										<td align="center"><%=sdfDate1.format((Date)obj[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){
										timeOut	=	(Date)obj[5];
									%>
										<td align="center"><%=sdfDate1.format((Date)obj[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(timeIn!=null && timeOut!=null){
										long diff[]	=	TimeDiff.getTimeDifference(timeIn,timeOut);	
										String str1="";
										String str2="";
										if(diff[2]<10){
											str1="0"+diff[2];
										}else{
											str1=""+diff[2];
										}
										if(diff[3]<10){
											str2="0"+diff[3];
										}else{
											str2=""+diff[3];
										}
										%>
										<td align="center"><%=str1+":"+str2%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
									
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				
				<table id="PatientHistoryReport" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Age</th><th>Gender</th>
							<th>Contact number</th><th>Previous Encounters</th><th>Date</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("PatientHistoryReport") && list!=null && list.size()>0){ 
							int m	=	0;
							for (int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td align="center"><%=m+1%></td>
								<% }
									if(obj.length>0 && obj[0]!=null){%>
										<td><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}									
									String patientName	=	"";
									if(obj.length>1 && obj[1]!=null){
										patientName =  obj[1].toString();
									}
									if(obj.length>2 && obj[2]!=null){
										patientName	=	patientName +" "+ obj[2].toString();
									}%>
									<td><%=patientName%></td>
								<%	if(obj.length>3 && obj[3]!=null){
										String age	=	util.convertDatetoAge(sdf1.format((Date)obj[3]));
										int age3=0;
										int age4=0;
										int age5=0;
										if(age.contains("Yrs")){
											String age2[]= age.split("Yrs");
											age3=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age3+"Y"%></td>
									<% 	}else if(age.contains("Yr")){
											String age2[]= age.split("Yr");
											age3=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age3+"Y"%></td>
									<%  }else if(age.contains("Mons")){
											String age2[]= age.split("Mons");
											age4=Integer.parseInt(age2[0].trim());%>
											<td align="center"><%=age4+"M"%></td>
											
									<%	}else if(age.contains("Mon")){
											String age2[]= age.split("Mon");
											age4=Integer.parseInt(age2[0].trim());%>
											<td align="center"><%=age4+"M"%></td>
									<%	}else if(age.contains("Days")){
											String age2[]= age.split("Days");
											age5=Integer.parseInt(age2[0].trim());%>
											<td align="center"><%=age5+"D"%></td>
									<%	}else if(age.contains("Day")){
											String age2[]= age.split("Day");
											age5=Integer.parseInt(age2[0].trim());%>
											<td align="center"><%=age5+"D"%></td>
									<%	}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}
									if(obj.length>4 && obj[4]!=null){										
										String gender	=	"";
										gender			=	obj[4].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){%>
										<td><%=obj[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>7 && obj[7]!=null){%>
										<td align="center"><%=sdf.format((Date)obj[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
									
								</tr>
					<% 		m++;}
						} %>
		            </tbody>
		        </table>
								
				<table id="EveningClinicsReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Date & Time</th>
							<th>Gender</th><th>Age</th><th>Speciality</th><th>Practitioner</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("EveningClinicsReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}								
									if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}									
									String patientName	=	"";
									if(obj.length>2 && obj[2]!=null){
										patientName =  obj[2].toString();
									}
									if(obj.length>3 && obj[3]!=null){
										patientName	=	patientName +" "+ obj[3].toString();
									}%>
									<td><%=patientName%></td>
								<%	if(obj.length>0 && obj[0]!=null){%>
										<td><%=sdfDate.format(obj[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}				
									if(obj.length>4 && obj[4]!=null){
										String gender	=	"";
										gender			=	obj[4].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){
											String age	=	util.convertDatetoAge(sdf1.format((Date)obj[5]));
											int age3=0;
											int age4=0;
											int age5=0;
											if(age.contains("Yrs")){
												String age2[]= age.split("Yrs");
												age3=Integer.parseInt(age2[0].trim());%>
													<td align="center"><%=age3+"Y"%></td>
										<% 	}else if(age.contains("Yr")){
												String age2[]= age.split("Yr");
												age3=Integer.parseInt(age2[0].trim());%>
													<td align="center"><%=age3+"Y"%></td>
										<%  }else if(age.contains("Mons")){
												String age2[]= age.split("Mons");
												age4=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age4+"M"%></td>
												
										<%	}else if(age.contains("Mon")){
												String age2[]= age.split("Mon");
												age4=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age4+"M"%></td>
										<%	}else if(age.contains("Days")){
												String age2[]= age.split("Days");
												age5=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age5+"D"%></td>
										<%	}else if(age.contains("Day")){
												String age2[]= age.split("Day");
												age5=Integer.parseInt(age2[0].trim());%>
												<td align="center"><%=age5+"D"%></td>
										<%	}else{%>
												<td align="center"></td>
										<%	}
									}else{%>
										<td align="center"></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String doctorName	=	"";
									String title		=	"";
									if(obj.length>7 && obj[7]!=null){
										doctorName =  obj[7].toString();
									}
									if(obj.length>8 && obj[8]!=null){
										doctorName	=	doctorName +" "+ obj[8].toString();
									}if(obj.length>9 && obj[9]!=null){
										title 	=  obj[9].toString();
									}%>
									<td><%=title+" "+doctorName%></td>									
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				
				<table id="TrendAnalysisReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <%	String swt1 = "";
								String[] arr = new String[11]; 
								if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
									String toDt=(request.getParameter("toDate"));
									String dtSplit[]=toDt.split("/");
									int k=Integer.parseInt(dtSplit[1]);
									String[] monthNames = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
									for(int r=0;r<4;r++){// 4 is the number of cols to be shown in jsp
										int l=(k-r)-1;
										if(l<0){
											l=12+l;
											swt1 = monthNames[l];
										}else{
											swt1 = monthNames[l];
										}
										arr[r]=swt1;
									}
								}
							%>
		                    <th>Speciality</th><th>Practitioner</th>
							<th>No.Of Visits in <%=arr[3]%></th><th>No.Of Visits in <%=arr[2]%></th>
							<th>No.Of Visits in <%=arr[1]%></th><th>No.Of Visits in <%=arr[0]%></th>
							<th>% rise in Every Month</th><th>No. Of Visits raised in Each month</th>							
		                </tr>
		            </thead>
		            <tbody>
		          		<% 
						if(reportCategory!=null && reportCategory.equals("TrendAnalysisReport") && list!=null && list.size()>0){ 
							FrontOfficeTrendAnalysisVO fvo	=	null;
							Hashtable fht   = new Hashtable();
							int totalCount	=	0;
							for(int i = 0; i < listSize; i++){
								fht			=	(Hashtable)list.get(i);
								Set st		=	fht.keySet();
								Iterator it	=	st.iterator();
								while(it.hasNext()) {
									Object obj=it.next();
									fvo	=	(FrontOfficeTrendAnalysisVO)fht.get(obj);%>
									<tr>
										<%	if(fvo.getDeptName()!=null && !fvo.getDeptName().equals("")){%>
												<td><%=fvo.getDeptName()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getPractitioner()!=null && !fvo.getPractitioner().equals("")){%>
												<td><%=fvo.getPractitioner()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getMonthly1Visit()!=null && !fvo.getMonthly1Visit().equals("")){%>
												<td><%=fvo.getMonthly1Visit()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getMonthly2Visit()!=null && !fvo.getMonthly2Visit().equals("")){%>
												<td><%=fvo.getMonthly2Visit()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getMonthly3Visit()!=null && !fvo.getMonthly3Visit().equals("")){%>
												<td><%=fvo.getMonthly3Visit()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											double h2=0;
											double h =0;
											DecimalFormat df=new DecimalFormat("#0.00");
											if(fvo.getMonthly4Visit()!=null && !fvo.getMonthly4Visit().equals("")){
												if(fvo.getMonthly3Visit()!=null && !fvo.getMonthly3Visit().equals("")){
													h=fvo.getMonthly4Visit()-fvo.getMonthly3Visit();
													double h1=h/fvo.getMonthly3Visit();
													h2=h1*100;
												}%>
												<td><%=fvo.getMonthly4Visit()%></td>
										<%  }else{%>
												<td></td>
										<%  }%>
										<td><%=df.format(h2)%></td>
										<td><%=h%></td>
									</tr>
							<%	}
							}
						}%>
		            </tbody>
		        </table>
				
				<table id="CrossRefferalReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>Patient Id</th><th>Patient Name</th><th>Date</th><th>Referred From</th>
							<th>Speciality</th><th>Referred To</th><th>Speciality</th>									
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("CrossRefferalReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String patientName	=	"";
									if(obj.length>2 && obj[2]!=null){
										patientName = obj[2].toString();
									}
									if(obj.length>3 && obj[3]!=null){
										patientName	=	patientName +" "+ obj[3].toString();
									}%>
									<td><%=patientName%></td>
								<%	if(obj.length>0 && obj[0]!=null){%>
										<td><%=sdf.format((Date)obj[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String referredFrom	=	"";
									if(obj.length>4 && obj[4]!=null){
										referredFrom = obj[4].toString();
									}
									if(obj.length>5 && obj[5]!=null){
										referredFrom	=	referredFrom +" "+ obj[5].toString();
									}%>
									<td><%=referredFrom%></td>
								<%	if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String referredTo	=	"";
									if(obj.length>7 && obj[7]!=null){
										referredTo =  obj[7].toString();
									}
									if(obj.length>8 && obj[8]!=null){
										referredTo	=	referredTo +" "+ obj[8].toString();
									}%>
									<td><%=referredTo%></td>
									
								<%	if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				<table id="CancelBedInfoReportTbl"  style="display:none" class="display">
		            <thead>
		                <tr>
						    <th> S.No. </th><th> Patient Id </th><th> Patient Name </th><th> Encounter Id </th><th> Booked by UserName </th>
							<th> Bed Booked Date & Time </th><th> Bed Cancelled Date & Time </th><th> Bed Cancelled UserName</th><th>Reason</th>						
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("CancelBedInfoReport") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize;  i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
									<td><%=i+1%></td>
								<%	if(obj.length>1 && obj[0]!=null){%>
										<td><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									String patientName	=	"";
									if(obj.length>2 && obj[1]!=null){
										patientName = obj[1].toString();
									}
									if(obj.length>3 && obj[2]!=null){
										patientName	=	patientName +" "+ obj[2].toString();
									}%>
									<td><%=patientName%></td>
								<%	if(obj.length>4 && obj[3]!=null){%>
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[5]!=null){%>
										<td><%=sdfDate.format((Date)obj[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>7 && obj[6]!=null){%>
										<td><%=sdfDate.format((Date)obj[6])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>8 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj[8]!=null){%>
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}	%>
									
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				<table id="AppointmentSchedulingMasterReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Appointment Date</th><th>Appointment Time</th><th>Ref No.</th>
		                    <th>Visit Type</th><th>Gender</th><th>Age</th><th>Contact No.</th><th>Nationality</th><th>Speciality</th>
							<th>Doctor</th><th>Cancelled/Rescheduled/Booked</th><th>Generated Date</th><th>User Name</th><th>Reason</th>
		                </tr>
		            </thead>
		            <tbody>
					<% 	if(reportCategory!=null && reportCategory.equals("AppointmentSchedulingMasterReport") && list!=null && list.size()>0){ 
						for (int i = 0; i <listSize;  i++){
							Object[] sdt	=	(Object[])list.get(i);	%>
							<tr>
								<%	if(sdt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(sdt.length>0 && sdt[0]!=null){%>
										<td><%=sdt[0].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>1 && sdt[1]!=null){%>
										<td><%=sdt[1].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>2 && sdt[2]!=null){%>
										<td><%=sdf.format((Date)sdt[2])%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>3 && sdt[3]!=null){%>
										<td><%=sdt[3].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>4 && sdt[4]!=null){%>
										<td><%=sdt[4].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>5 && sdt[5]!=null){%>
										<td><%=sdt[5].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}				
								if(sdt.length>6 && sdt[6]!=null){
									String gender	=	"";
									gender			=	sdt[6].toString();
									if(!gender.equals("")){
										if(gender.equalsIgnoreCase("Male")){%>
											<td align="center">Male</td>
									<%	}else{%>
											<td align="center">Female</td>
									<%	}
									}else{%>
										<td></td>
								<%	}
								}else{%>
									<td></td>
								<%	}if(sdt.length>7 && sdt[7]!=null){%>
										<td><%=sdt[7].toString()+"Y"%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>8 && sdt[8]!=null){%>
										<td><%=sdt[8].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>9 && sdt[9]!=null){%>
										<td><%=sdt[9].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>10 && sdt[10]!=null){%>
										<td><%=sdt[10].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>11 && sdt[11]!=null){%>
										<td><%=sdt[11].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>12 && sdt[12]!=null){%>
										<td><%=sdt[12].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>13 && sdt[13]!=null){%>
										<td><%=sdfDate1.format((Date)sdt[13])%></td>
								<%	}else{ %>
											<td></td>			
								<%	}if(sdt.length>14 && sdt[14]!=null){%>
										<td><%=sdt[14].toString()%></td>
								<%	}else{ %>
											<td></td>
								<%	}if(sdt.length>15 && sdt[15]!=null){%>
										<td><%=sdt[15].toString()%></td>
								<%	}else{ %>
											<td></td>			
								<%	}%>
							</tr>
					<% 		}
						} %>																	
					</tbody>
		        </table>
				
				<table id="AdmissionsIPDEncounterReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Episode ID</th><th>Patient Name</th><th>Gender</th><th>Nationality</th><th>Admission Date & Time</th>
							<th>Admission Type</th><th>Attending Practitioner</th><th>Speciality</th><th>Referral Source</th><th>Payer</th><th>Patient Category</th>							
		                    <th>Floor</th><th>Room Type</th><th>Bed No</th><th>Generated By</th>
		               
		                </tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("AdmissionsIPDEncounterReport") && list!=null && list.size()>0){ 
		          			String gender	=	"";
							for (int i = 0; i <	listSize;i++){
		          				Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
									<td align="center"><%=i+1%></td>
									<%if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0]%></td>
									<%	}else{%>
											<td></td>
									<%	} 
									if(obj.length>1 && obj[1]!=null){%>
									<td><%=obj[1]%></td>
								<%	}else{%>
									<td></td>
								<%	} 
									if(obj.length>2 && obj[2]!=null){%>
										<td><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>3 &&obj[3]!=null){
										gender = obj[3].toString();
										if(!gender.equals("")){
											if(gender.equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
										}else{%>
											<td></td>
									<%	}
									}else{
										gender = "";%>
										<td></td>
								<%	} 
									if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){%>
										<td><%=sdf.format((Date)obj[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									//Payer
									if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>12 && obj[12]!=null){%>
										<td><%=obj[12]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>13 && obj[13]!=null){%>
										<td><%=obj[13]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>15 && obj[15]!=null){%>
										<td><%=obj[15]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>16 && obj[16]!=null){%>
										<td><%=obj[16]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
		        <table id="PatientCategoryChangeReport" style="display:none" class="display" width="centre">
		            <thead>
		                <tr>
		                    <th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>From Category</th><th>To Category</th><th>Updated By</th><th>Alias</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("PatientCategoryChangeReport") && PatientCategoryChangeReportlist!=null && PatientCategoryChangeReportlist.size()>0){
							   int size = PatientCategoryChangeReportlist.size();
							   System.out.println(reportCategory+"========= "+PatientCategoryChangeReportlist);
							 for (int i = 0; i<size; i++){
								Object[] obj	=	(Object[])PatientCategoryChangeReportlist.get(i);	%>
								  <tr>
								 <%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<% } if(obj.length>1 && obj[1]!=null){%>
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
								   if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								  </tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
		         <table id="TransferPractitionerReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No</th>
							<th>Patient ID</th>
							<th>Patient Name</th>
							<th>Episode ID</th>
							<th>Transfered By</th>
							<th>From Department</th>
							<th>Doctor</th>
							<th>To Department</th>
							<th>Doctor</th>
		                    
							<th>Generated Date&Time </th>
							<th>Remarks</th>   
		                </tr>
		            </thead>
		         	<tbody>
					 <% 
						if(reportCategory!=null && reportCategory.equals("TransferPractitionerReport") && transferPractititonerReportList!=null && transferPractititonerReportList.size()>0){
							for(int i = 0; i < transferPractititonerReportList.size(); i++){ 					    	  
								Object[] obj	=	(Object[])transferPractititonerReportList.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>=1 && obj[0]!=null){%>								                        												
										<td><%=obj[0].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=2 && obj[1]!=null){ %>
										<td><%=obj[1].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=3 && obj[2]!=null){%>						
										<td ><%=obj[2].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>=4 && obj[3]!=null){%>
										<td ><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=5 && obj[4]!=null){%>
										<td><%=obj[4].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=6 && obj[5]!=null){ %>
											<td ><%=obj[5].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=7 && obj[6]!=null){ %>
										<td ><%=obj[6].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=8 && obj[7]!=null){ %>
											<td ><%=obj[7].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=9 && obj[8]!=null){ %>
											<td ><%=sdfDate1.format( (Date) obj[8])%></td>
											
									<%}else{%>
										<td></td>
									<%}if(obj.length>=10 && obj[9]!=null){ %>
										<td ><%=obj[9].toString()%></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}
						}%>
					</tbody>
		        </table>
		        
				
				<table id="OPDVisitReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No</th><th>Patient ID</th><th>Patient Name</th>	
		                    <th>Gender</th><th>Episode Id</th><th>Visit Type</th><th>Episode Type</th><th>Medical Discipline</th><th>Speciality</th>
							<th>Practitioner</th><th>Mobile No</th><th>Patient Category</th><th>Doctor Fee</th>
							<th>Generated By</th><th>Generated Date & Time</th>	 <!-- <th>Payer</th> <th>Sheduling Time</th>	 -->		
		                </tr>
		            </thead>
		            <tbody>
		          	<% 	if(reportCategory!=null && reportCategory.equals("OPDVisitReport") && opdVisitList!=null && opdVisitList.size()>0){
							int size=opdVisitList.size();
							for (int i = 0; i < size; i++){
								Object[] obj		=	(Object[])opdVisitList.get(i); %>
								<tr>
									<td><%=i+1%></td>  <!-- sno -->
								<%	if(obj.length>0 && obj[0]!=null){%>   <!-- patient id -->
										<td><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>1 && obj[1]!=null){%> <!-- patient name -->
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	} String gender="";  String age="";
										if(obj.length>5 && obj[5]!=null){ 
											if(obj[5].toString().equals("Male")){ 
												gender	=	"M";
											}else if(obj[5].toString().equals("Female")){
												gender	=	"F";
											}if(obj.length>6 && obj[6]!=null){
												age = (String)obj[6];%>
												
								<%			} %>
										<td><%=(age+" "+gender)%></td>
								<%	}else{%>
										<td></td>
								<%-- <%	}if(obj.length>6 && obj[6]!=null){%> <!-- age  -->
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td> --%>
								<%	}if(obj.length>2 && obj[2]!=null){%> <!-- episode id -->
										<td><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>8 && obj[8]!=null){%> <!-- visit type id -->
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>17 && obj[17]!=null){ %> <!-- episode type id -->
								<td><%=obj[17].toString().toUpperCase()%></td>
								<% }else { %>
								<td></td>
								<% } if(obj.length>7 && obj[7]!=null){%> <!-- medical descipline id -->
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>10 && obj[10]!=null){%> <!-- speciality id -->
										<td><%=obj[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>9 && obj[9]!=null){%> <!-- practitioner -->
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>11 && obj[11]!=null){%> <!-- mobile no -->
										<td><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%-- <%	}if(obj.length>13 && obj[13]!=null){%> <!-- payer id -->
										<td><%=obj[13].toString()%></td>
								<%	}else{%>
										<td></td> --%>
								<%	}%>
								
							<% 	if(obj.length>14 && obj[14]!=null){%> <!-- patient category -->
										<td><%=obj[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	} if(obj.length>15 && obj[15]!=null){ %> <!-- doctor fee -->
								<td><%=obj[15].toString()%></td>
								<% }else { %>
								<td></td>
								<%-- <% } if(obj.length>4 && obj[4]!=null){ %> <!-- scheduling -->
								<td><%=sdfDate.format((Date)obj[4])%></td> 
								<% }else { %>
								<td></td> --%>
								<%	}if(obj.length>16 && obj[16]!=null && !obj[16].equals("")){%> <!-- gen by  -->
										<td><%=obj[16].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>3 && obj[3]!=null && !obj[3].equals("")){%> <!-- generated date  -->
										<td><%=sdfDate.format((Date)obj[3])%></td>
								<%	}else{%>
										<td></td>		
								<% } %>
										
							</tr>
					<%		}opdVisitList.clear();
						}					%>
						<tfoot>
							<tr bgcolor="#fgdrt">
								<td></td><td></td><td></td><td></td><td><b>First Visit</b></td><td align="left" ><div id="opFollowup" style="font-weight:bold;"></div></td><td></td><td></td><td></td><td></td><td></td>
								<td align="right"><b>GrandTotal</b></td><td align="right" id="opdCorpBillAmt" style="font-weight:bold;"></td><td></td><td></td>
							</tr>
							<tr bgcolor="#fgdrt">
								<td></td><td></td><td></td><td></td><td><b>Follow Up</b></td><td align="left" ><div id="opVisit" style="font-weight:bold;"></div></td><td></td><td></td><td></td><td></td><td></td>
								<td align="right"><b></b></td><td ></td><td></td><td></td>
							</tr>
						</tfoot>
						
		            </tbody>
		        </table>
				
				<table id="DailyMonthlyVisitByClinics" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>Speciality</th><th>Appointment</th><th>Walk-in</th><th>New Patients</th>
							<th>Follow up Patients</th><th>Refferal Patients</th><th>Total Visits</th>
		                </tr>
		            </thead>
		              <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("DailyMonthlyVisitByClinics") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize;  i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>
										<td align="left"><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>1 && obj[1]!=null){%>
										<td align="right"><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}	
									if(obj.length>2 && obj[2]!=null){%>
										<td align="right"><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>3 && obj[3]!=null){%>
										
										<td align="right"><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										
										<td align="right"><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										
										<td align="right"><%=obj[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>6 && obj[6]!=null){%>
										
										<td align="right"><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	} %>
								
								</tr>
					<% 		}
						} %>
						<tfoot>
							<tr bgcolor="#fgdrt">
								<td align="right"><b>GrandTotal</b></td><td align="right" id="grandTotAptmt" style="font-weight:bold;"></td>
								<td align="right" id="grandTotWalkIn" style="font-weight:bold;"></td><td align="right" id="grandTotNewPat" style="font-weight:bold;"></td>
								<td align="right" id="grandTotFollowUp" style="font-weight:bold;"></td><td align="right" id="grandTotVisits" style="font-weight:bold;"></td>
								<td align="right" id="grandTotReferalPatId" style="font-weight:bold;"></td>
							</tr>
						</tfoot>
		            </tbody>
		        </table>	
				
				<table id="NationalityWiseOPDVisits" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>Practitioner</th><th>Appointments</th><th>Walk-in</th><th>New Patients</th>
							<th>Follow up Patients</th><th>Total Visits</th><th>Nationality wise</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("NationalityWiseOPDVisits") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>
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
									if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>		
								<%	}%>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>	
				
				<table id="DailyMonthlyVisitByPractitioner" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>Practitioner</th><th>Department</th><th>Appointments</th><th>New Patients</th><th>Follow up Patients</th><th>Patients</th><th>Total</th>
		                </tr>
		            </thead>
    				<tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("DailyMonthlyVisitByPractitioner") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize;  i++){
								int totalCount	=	0;
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>
										<td align="right"><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>1 && obj[1]!=null){%>
										<td align="right"><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}	
									if(obj.length>2 && obj[2]!=null){%>
										<td align="right"><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										<td align="right"><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										<td align="right"><%=obj[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>6 && obj[6]!=null){%>
										<td align="right"><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%}if(obj.length>7 && obj[7]!=null){%>
										<td align="right"><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%} %>
									
								</tr>
					<% 		}
						} %>
						<tfoot>
							<tr bgcolor="#fgdrt">
								<td></td>
								<td align="right"><b>GrandTotal</b></td>
								<td align="right" id="grandTotAptmtByPract" style="font-weight:bold;"></td>
								<td align="right" id="grandTotNewPatByPract" style="font-weight:bold;"></td>
								<td align="right" id="grandTotFollowUpByPract" style="font-weight:bold;"></td>
								<td align="right" id="grandTotVisitsByPract" style="font-weight:bold;"></td>
								<td align="right" id="grandTotReferalPat" style="font-weight:bold;"></td>
							</tr>
						</tfoot>
		            </tbody>
		        </table>
				
				
				<table id="TATAnalysisReportOPD" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Date</th><th>Practitioner</th><th>Speciality</th>
							<th>Mark Patient Arrival Time</th><th>Vitals Recorded Time</th><th>Consultation Start Time</th><th>Check Out Time</th><th>Net Time (mm:ss)</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("TATAnalysisReportOPD") && tatAnalysisOPDlist!=null && tatAnalysisOPDlist.size()>0){ 
								int j=1;
								int size=tatAnalysisOPDlist.size();
								for(int i = 0; i <size; i++){ 
									Date arrivalTime		=	null;
									Date checkOutTime	    =	null;
									Object[] tat	=	(Object[])tatAnalysisOPDlist.get(i); %>
									<tr>
									<%	if(tat!=null){%>
											<td><%=j%></td>
									<%	} 
										if(tat.length>0 && tat[0]!=null){%>
											<td><%=tat[0]%></td>
									<%	}else{%>
											<td></td>
									<%	}									
										if(tat.length>1 && tat[1]!=null){%>
											<td><%=tat[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}									
										if(tat.length>2 && tat[2]!=null){%>
											<td><%=tat[2]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>3 && tat[3]!=null){%>
											<td align="center"><%=sdf.format((Date)tat[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>4 && tat[4]!=null){%>
											<td><%=tat[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>5 && tat[5]!=null){%>
											<td><%=tat[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>6 && tat[6]!=null){
											arrivalTime	=	(Date)tat[6];%>
											<td align="center"><%=sdfDate1.format((Date)tat[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>7 && tat[7]!=null){%>
											<td align="center"><%=sdfDate.format((Date)tat[7])%></td>
									<%	}else{%>
											<td></td>
										<%	}
										if(tat.length>8 && tat[8]!=null){%>
											<td align="center"><%=sdfDate.format((Date)tat[8])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tat.length>9 && tat[9]!=null){
											checkOutTime	=	(Date)tat[9];
											%>
											<td><%=sdfDate1.format((Date)tat[9])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(arrivalTime!=null && checkOutTime!=null){
											long diff[]	=	TimeDiff.getTimeDifference(arrivalTime,checkOutTime);
											String str1="";
										    String str2="";
											if(diff[2]<10){
												str1="0"+diff[2];
											}else{
												str1=""+diff[2];
											}
											if(diff[3]<10){
												str2="0"+diff[3];
											}else{
												str2=""+diff[3];
											}

											%>
											<td align="center"><%=str1+":"+str2%></td>
									<%	}else{%>
											<td></td>
									<%	}
										j++;%>
									</tr>
					<% 			}tatAnalysisOPDlist.clear();
							} %>
		            </tbody>
		        </table>
				
				<table id="VisitByPractitionerHealthCheckPackage" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>Practitioner</th><th>Speciality</th><th>Name of Package</th>
		                    <th>New Patients</th><th>Follow up Patients</th><th>Total Visits</th>
		                </tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("VisitByPractitionerHealthCheckPackage") && list!=null && list.size()>0){ 
								int totalCount	=	0;
								for (int i = 0; i < listSize; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	String practitioner = "";
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>	
									<%	}else{%>
											<td></td>
									<%  }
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
										if(obj.length>3 && obj[3]!=null){
											totalCount	=	 (Integer)obj[3];%>
											<td><%=obj[3].toString()%></td>	
									<%	}else{%>									
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){
											totalCount	=	totalCount	+ (Integer)obj[4];%>
											<td><%=obj[4].toString()%></td>	
									<%	}else{%>									
											<td></td>
									<%	}%>
										<td><%=totalCount%></td>
									</tr>
					<% 			}
							} %>
						</tbody>
				</table>
				
				
				<table id="HealthChecksReport" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Generated Date & Time</th><th>Name of Package</th>
							<th>Practitioner</th><th>Contact Number</th><th>Age</th><th>Gender</th><th>Occupation</th>
		                    <th>Patient Source</th><th>Patient Category</th><th>Nationality</th><th>Ref. Dept.</th><th>Ref. Dr.</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% 	if(reportCategory!=null && reportCategory.equals("HealthChecksReport") && healthCheckReportList!=null && healthCheckReportList.size()>0){ 
								int j=1;
								int size=healthCheckReportList.size();
								for (int i = 0; i < size; i++){
									Object[] edh	=	(Object[])healthCheckReportList.get(i);	 %>
									<tr>
									<%	if(edh!=null){%>
											<td><%=j%></td>
									<%	}if(edh.length>0 && edh[0]!=null){%>
											<td><%=edh[0]%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>1 && edh[1]!=null){%>
											<td><%=edh[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>2 && edh[2]!=null){%>
											<td><%=sdfDate.format(edh[2])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>3 && edh[3]!=null){%>
											<td><%=edh[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>4 && edh[4]!=null){%>
											<td><%=edh[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>5 && edh[5]!=null){%>
											<td><%=edh[5]%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(edh.length>6 && edh[6]!=null){
										String age	=	util.convertDatetoAge(sdf1.format((Date)edh[6]));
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
									<%	}
									if(edh.length>7 && edh[7]!=null){
											String gender	=	"";
											gender			=	edh[7].toString();
											if(!gender.equals("")){
												if(gender.equalsIgnoreCase("Male")){%>
													<td align="center">M</td>
											<%	}else{%>
													<td align="center">F</td>
											<%	}
											}else{%>
												<td></td>
											<%	}if(edh.length>8 && edh[8]!=null){%>
													<td><%=edh[8].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}
										String patientSourceDetails = "";
										if(edh.length>9 && edh[9]!=null){
											patientSourceDetails = edh[9].toString();
										}
										if(edh.length>10 && edh[10]!=null){
											patientSourceDetails = patientSourceDetails+"  "+edh[10].toString();
										}
										if(edh.length>11 && edh[11]!=null){
											patientSourceDetails = patientSourceDetails+"  "+edh[11].toString();	
										}
										if(edh.length>12 && edh[12]!=null){
											patientSourceDetails = patientSourceDetails+"  "+edh[12].toString();	
										}%>
										<td><%=patientSourceDetails%></td>
									<%	}if(edh.length>13 && edh[13]!=null){%>
											<td><%=edh[13].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>14 && edh[14]!=null){%>
											<td><%=edh[14].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>15 && edh[15]!=null){%>
											<td><%=edh[15].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(edh.length>16 && edh[16]!=null){%>
											<td><%=edh[16].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}j++;%>																
									</tr>
						<% 		}healthCheckReportList.clear();
							} %>
					</tbody>
		        </table>
		        
		        <table id="PatientCountRptTbl" style="display:none" class="display">
		           <thead>
				 		 <tr>
							<th></th><th></th>							
							<th>0-10</th><th>10-20</th><th>20-30</th><th>30-40</th>
		                    <th>40-50</th><th>50-60</th><th>60-70</th>
		                    <th>70-80</th><th>80-90</th><th>90-100</th><th>100 Above</th>
		                </tr>
					</thead>
					<tbody>
					 <%  
					     int ztoten = 0;
						 int tntotw = 0;
						 int twtoth = 0;
						 int thtofr = 0;
						 int frtofv = 0;
						 int fvtost = 0;
						 int sttost = 0;
						 int sttoet = 0;
						 int ettont = 0;
						 int nttohd = 0;
						 int hdabve = 0;
						 
						 
						if(reportCategory!=null && reportCategory.equals("PatientAgeRangeReport") && ageRangeList!=null && ageRangeList.size()>0){
							int size	=	ageRangeList.size();
						  	for(int i = 0; i < size; i++){ 					    	  
								Object[] obj	=	(Object[])ageRangeList.get(i);
								%>
								<tr>
									<td></td>
									<%if(obj.length>0 && obj[0]!=null){ 
									    if(obj[0].toString().equals("Male") || obj[0].toString().equals("Female")){
									%>
										<td style="text-align: right; margin-top: 5px;"><%=obj[0].toString() %></td>
									<%}else{%>
									    <td style="color:firebrick;font-weight:bold"><%=obj[0].toString() %></td>	
									<%}}else{%>
										<td></td>			
									<%}if(obj.length>1 && obj[1]!=null){
									     ztoten = ztoten+Integer.parseInt(obj[1].toString());
									%>						
										<td align="right"><%=obj[1].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>2 && obj[2]!=null){
										 tntotw	= tntotw+Integer.parseInt(obj[2].toString());
									%>								                        												
										<td align="right"><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>3 && obj[3]!=null){
										twtoth = twtoth+Integer.parseInt(obj[3].toString());
									%>
										<td align="right"><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>4 && obj[4]!=null){ 
									    thtofr = thtofr+Integer.parseInt(obj[4].toString());
									%>
										<td align="right"><%=obj[4].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>5 && obj[5]!=null){ 
									   frtofv = frtofv+Integer.parseInt(obj[5].toString());
									%>
										<td align="right"><%=obj[5].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>6 && obj[6]!=null){ 
									    fvtost = fvtost+Integer.parseInt(obj[6].toString());									
									%>
										<td align="right"><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>7 && obj[7]!=null){
										sttost = sttost+Integer.parseInt(obj[7].toString());
									%>
										<td align="right"><%=obj[7].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[8]!=null){
										sttoet = sttoet+Integer.parseInt(obj[8].toString());
									%>
										<td align="right"><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>9 && obj[9]!=null){ 
										ettont = ettont+Integer.parseInt(obj[9].toString());									
									%>
										<td align="right"><%=obj[9].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>10 && obj[10]!=null){
									    nttohd = nttohd+Integer.parseInt(obj[10].toString());
									%>
										<td align="right"><%=obj[10].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>11 && obj[11]!=null){ 
									   hdabve = hdabve+Integer.parseInt(obj[11].toString());
									%>
										<td align="right"><%=obj[11].toString() %></td>			
									<%}else{%>				
										<td></td>
									<%}%>
								</tr>
						  <%}ageRangeList.clear();
						}%>
		               					
					
					 <tfoot>
							<tr bgcolor="#fgdrt">								
								<td></td><td style="font-weight:bold;" align="right"><b>Grand Total</b></td>
							    <td style="font-weight:bold;" align="right"><%=ztoten%></td><td style="font-weight:bold;" align="right"><%=tntotw%></td>
								<td style="font-weight:bold;" align="right"><%=twtoth%></td><td style="font-weight:bold;" align="right"><%=thtofr%></td>
								<td style="font-weight:bold;" align="right"><%=frtofv%></td><td style="font-weight:bold;" align="right"><%=fvtost%></td>
								<td style="font-weight:bold;" align="right"><%=sttost%></td><td style="font-weight:bold;" align="right"><%=sttoet%></td>
								<td style="font-weight:bold;" align="right"><%=ettont%></td><td style="font-weight:bold;" align="right"><%=nttohd%></td>
								<td style="font-weight:bold;" align="right"><%=hdabve%></td>
							</tr>
					</tfoot>
					</tbody>
					    
		        </table>
		        
		        <table id="procEncntrReprtTbl" style="display:none" class="display">
		        	<thead>
				 		 <tr>
						    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th>
							<th>Gender</th><th>Age</th><th>Doctor Name</th><th>Procedure Type</th>
		                </tr>
					</thead>
					<tbody>
					<% 	if(reportCategory!=null && reportCategory.equals("ProcedureEncounterReport") && procEncterRprtList!=null && procEncterRprtList.size()>0){
							int j=1;
							int size	=	procEncterRprtList.size();
							for(int i = 0; i < size; i++){ 					    	  
								Object[] edh	=	(Object[])procEncterRprtList.get(i);%> 
								<tr>
								 <%	if(edh!=null){%>
										<td align="center"><%=j%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edh.length>0 && edh[0]!=null){%>
										<td><%=edh[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edh.length>1 && edh[1]!=null){%>
										<td><%=edh[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<% }if(edh.length>2 && edh[2]!=null){%>
										<td><%=edh[2] %></td>
								<%  }else{ %>
										<td></td>
								<%	}
									if(edh.length>3 && edh[3]!=null){
											String gender	=	"";
											gender			=	edh[3].toString();
											if(!gender.equals("")){
												if(gender.equalsIgnoreCase("Male")){%>
													<td align="center">M</td>
											<%	}else{%>
													<td align="center">F</td>
											<%	}
											}else{%>
												<td></td>
										<%	}
									}else{%>
										<td></td>
								<%	}
									if(edh.length>4 && edh[4]!=null){
										String age	= util.convertDatetoAge(sdf1.format((Date)edh[4]));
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
								<%	}
									if(edh.length>5 && edh[5]!=null){%>
										<td><%=edh[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<% 	}
									if(edh.length>6 && edh[6]!=null){%>
										<td><%=edh[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								 <% }
									j++;
								}procEncterRprtList.clear();
								   } %>
								</tr>
					</tbody>
		        </table>
		        
		        <table id="currInpatientTbl" style="display:none" class="display">
				<thead>
				 		 <tr>
						     <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Buddy Name</th><th>Patient Category</th><th>Gender</th>
							<th>Nationality</th><th>Admission Date & Time</th><th>Nursing Station(Code)</th><th>Speciality/Attending Practioner</th>
							<th>Speciality/Admitting Practioner</th><th>Floor</th><th>Room Type</th><th>Bed No.</th>
		                </tr>
					</thead>
					<tbody>
		         <% if(reportCategory!=null && reportCategory.equals("CurrentInPatientCheckList") && currInpatientList!=null && currInpatientList.size()>0){
		        	 int j=1;
					 int size=currInpatientList.size();
						for(int i = 0; i <size; i++){ 					    	  
							Object[] b	=	(Object[])currInpatientList.get(i); %>
					    <tr id="row<%=i%>">
						<% if(b!=null && b[15]!=null && b.length>0 && b[15].toString().equalsIgnoreCase("MD")){%>
								<script>$("#row"+<%=i%>+"").css("color", "red");</script>
						<%	} %>
						<%	if(b!=null){%>
								<td align="center"><%=j%></td>
						<%	} 
							if(b.length>0 && b[0]!=null){%>
								<td><%=b[0]%></td>
						<%	}else{%>
								<td></td>
						<%	} 
							if(b.length>1 && b[1]!=null){%>
								<td><%=b[1].toString()%></td>
						<%	}else{%>
								<td></td>
						<%	} 
							if(b.length>2 && b[2]!=null){%>
								<td><%=b[2]%></td>
						<%	}else{%>
								<td></td>
						<%	}
							if(b.length>16 && b[16]!=null){%>
								<td><%=b[16]%></td>
						<%	}else{%>
								<td></td>
						<%	}
							if(b.length>3 && b[3]!=null){%>
								<td><%=b[3].toString()%></td>
						<%	}else{%>
								<td></td>	
		        	     <% }
							if(b.length>4 && b[4]!=null){
									String gender	=	"";
									gender			=	b[4].toString();
									if(!gender.equals("")){
										if(gender.equalsIgnoreCase("Male")){%>
											<td align="center">M</td>
									<%	}else{%>
											<td align="center">F</td>
									<%	}
									}else{%>
										<td></td>
								<%	}
							}else{%>
								<td></td>
							<%	} 
							if(b.length>5 && b[5]!=null){%>
								<td><%=b[5].toString()%></td>
						<%	}else{%>
								<td></td>
	        	    	<%	} 
							if(b.length>6 && b[6]!=null){%>
								<td align="center"><%=sdfDate.format((Date)b[6])%></td>
						<%	}else{%>
								<td></td>
						<%	} 
							if(b.length>7 && b[7]!=null){%>
								<td><%=b[7].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	} 
							if(b.length>8 && b[8]!=null && b.length>9 && b[9]!=null){%>
								<td><%=b[8].toString()+"/"+b[9].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	} 
							if(b.length>10 && b[10]!=null && b.length>11 && b[11]!=null ){%>
								<td><%=b[10].toString()+"/"+b[11].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	} 
							if(b.length>12 && b[12]!=null){%>
								<td><%=b[12].toString()%></td>
						<%	}else{%>
								<td></td>	
		        	   	<%	} 
							if(b.length>13 && b[13]!=null){%>
								<td><%=b[13].toString()%></td>
						<%	}else{%>
								<td></td>	
		        	     <% }
							if(b.length>14 && b[14]!=null){%>
								<td><%=b[14].toString()%></td>
						<%	}else{%>
								<td></td>	
		        	     <% }							
							j++;
					    }currInpatientList.clear();
						   } %>
					 </tr>
					</tbody>
		        </table>
		        
		        <table id="OPDTrackSheet" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>Patient Name</th><th>Patient Id</th><th>Age/Gender</th><th>Enc. ID</th><th>Enc. type</th><th>Pkg. Name</th>
							<th>Visit Type</th><th>Speciality</th><th>Dr. name</th><th>Ref. Advised</th><th>Ref. Avail</th>
							<th>Rad. Order Placed</th><th>Rad. Order Done</th><th>Rad. Order Cancelled</th><th>Lab. Order Placed</th>
							<th>Lab. Order Done</th><th>Lab. Order Cancelled</th><th>Pha. Order Placed</th><th>Pha. Order Done</th>
						</tr>
		            </thead>
		            <tbody>
		          	<% 	if(reportCategory!=null && reportCategory.equals("OPDTrackSheet") && list!=null && list.size()>0){ 
							Object[] vo	=	null;
							for (int i = 0; i < listSize; i++){
								vo	=	(Object[])list.get(i);%>
								<tr>
									<%	if(vo.length>0 && vo[0]!=null){%>
											<td><%=vo[0].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }
										if(vo.length>1 && vo[1]!=null && !vo[1].toString().equals("")){%>
											<td><%=vo[1].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }
										String ageNgender	=	"";
										if(vo.length>2 && vo[2]!=null && !vo[2].toString().equals("")){
											ageNgender	=	vo[2].toString();
											if(vo.length>3 && vo[3]!=null && !vo[3].toString().equals("")){
												if(vo[3].toString().equalsIgnoreCase("Male")){
													ageNgender+="/M";
												}else{
													ageNgender+="/F";
												}
											}%>
										<td><%=ageNgender%></td>	
										<%}else{%>
											<td></td>
									<%  }
										if(vo.length>4 && vo[4]!=null && !vo[4].toString().equals("")){%>
											<td><%=vo[4].toString()%></td>
									<%  }else{%>
											<td></td>
									<%	}
										if(vo.length>5 && vo[5]!=null && !vo[5].toString().equals("")){%>
											<td><%=vo[5].toString()%></td>
									<%  }else{%>
											<td></td>
									<%	}
										if(vo.length>6 && vo[6]!=null && !vo[6].toString().equals("")){%>
											<td><%=vo[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%	if(vo.length>7 && vo[7]!=null ){%>
											<td><%=vo[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(vo.length>8 && vo[8]!=null ){%>
											<td><%=vo[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(vo.length>9 && vo[9]!=null ){%>
											<td><%=vo[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(vo.length>10 && vo[10]!=null ){%>
											<td><%=vo[10].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(vo.length>11 && vo[11]!=null ){%>
											<td><%=vo[11].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(vo.length>12 && vo[12]!=null ){%>
											<td align="right"><%=vo[12].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>13 && vo[13]!=null ){%>
											<td align="right"><%=vo[13].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>14 && vo[14]!=null ){%>
											<td align="right"><%=vo[14].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>15 && vo[15]!=null ){%>
											<td align="right"><%=vo[15].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>16 && vo[16]!=null ){%>
											<td align="right"><%=vo[16].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>17 && vo[17]!=null ){%>
											<td align="right"><%=vo[17].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>18 && vo[18]!=null ){%>
											<td align="right"><%=vo[18].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }
										if(vo.length>19 && vo[19]!=null ){%>
											<td align="right"><%=vo[19].toString()%></td>
									<%  }else{%>
											<td align="right">0</td>
									<%  }%>
								</tr>
						<%	}	%>	
							<tfoot>
								<tr bgcolor="#02FA17">
									<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
									<td><b>Total</b></td>
									<td id="opRadOrdTot" style="font-weight:bold;" align="right"></td>
									<td id="opRadOrdDoneTot" style="font-weight:bold;" align="right"></td>
									<td id="opRadOrdCanclTot" style="font-weight:bold;" align="right"></td>
									<td id="opLabOrdTot" style="font-weight:bold;" align="right"></td>
									<td id="opLabOrdDoneTot" style="font-weight:bold;" align="right"></td>
									<td id="opLabOrdCanclTot" style="font-weight:bold;" align="right"></td>
									<td id="opPharOrdTot" style="font-weight:bold;" align="right"></td>
									<td id="opPharOrdDoneTot" style="font-weight:bold;" align="right"></td>
									
								</tr>
							</tfoot>
					<%	}%>
		            </tbody>
		        </table>
				
				
				<table id="AdvisedAdmissionReport" style="display:none" class="display" width="centre">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Age</th><th>Gender</th>
							<th>Speciality</th><th>Doctor</th><th>Recorded By</th><th>Recorded Date</th>		
		                </tr>
		            </thead>
		         	<tbody>
					 <% 
						if(reportCategory!=null && reportCategory.equals("AdvisedAdmissionReport") && advicedList!=null && advicedList.size()>0){
							int size=advicedList.size();
							for(int i = 0; i <size ; i++){ 					    	  
								Object[] obj	=	(Object[])advicedList.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>1 && obj[1]!=null){%>						
										<td ><%=obj[1].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>2 && obj[2]!=null){%>								                        												
										<td><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>3 && obj[3]!=null){%>
										<td ><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>4 && obj[4]!=null){
											String age	= util.convertDatetoAge(sdf1.format((Date)obj[4]));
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
									<%}if(obj.length>5 && obj[5]!=null){ 
											if(obj[5].toString().equalsIgnoreCase("Male")){%>
												<td align="center">M</td>
										<%	}else{%>
												<td align="center">F</td>
										<%	}
									}else{%>
										<td></td>
									<%}if(obj.length>6 && obj[6]!=null){ %>
										<td ><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>7 && obj[7]!=null){%>
										<td ><%=obj[7].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>1 && obj[0]!=null){ %>
										<td ><%=sdf.format(obj[0])%></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}advicedList.clear();
						}%>
					</tbody>
		        </table>
		        
		        <table id="OPtoIPConversionReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Gender</th>
							<th>Age</th><th>Admission Date</th><th>Advised Date</th><th>Speciality</th><th>Doctor</th>
		                </tr>
		            </thead>
		         	<tbody>
					 <% 
						if(reportCategory!=null && reportCategory.equals("OPtoIPConversionReport") && opToIpRptList!=null && opToIpRptList.size()>0){
							int size=opToIpRptList.size();
							for(int i = 0; i < size; i++){ 					    	  
								Object[] obj	=	(Object[])opToIpRptList.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>1 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>2 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>3 && obj[3]!=null){%>
										<td ><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>4 && obj[2]!=null){%>
										<td ><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>5 && obj[4]!=null){
											String age	= util.convertDatetoAge(sdf1.format((Date)obj[4]));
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
									<%}if(obj.length>6 && obj[5]!=null){ %>
										<td ><%=sdfDate.format((Date)obj[5])%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>7 && obj[6]!=null){%>
										<td ><%=sdfDate.format((Date)obj[6])%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[7]!=null){%>
										<td><%=obj[7].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[8]!=null){ %>
										<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}opToIpRptList.clear();
						}%>
		        </table>
				
				 <table id="NoShowsAppointmentAndSchedulingReportTbl" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Mobile</th><th>Doctor Name</th>
		                    <th>Scheduled Date</th><th>Appt. Time </th><th>Reference No. </th><th>Appt. Booked Date & Time </th><th>BookedBy</th>	
						</tr>
		            </thead>
		         	<tbody>
					 <% 
						if(reportCategory!=null && reportCategory.equals("NoShowsAppointmentAndSchedulingReport") && NoShowRptList!=null && NoShowRptList.size()>0){
							int size=NoShowRptList.size();
							for(int i = 0; i < size; i++){ 					    	  
								Object[] obj	=	(Object[])NoShowRptList.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>=1 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>=2 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=3 && obj[2]!=null){%>
										<td ><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=4 && obj[3]!=null){%>
										<td><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=5 && obj[4]!=null){ %>
											<td ><%=sdf.format((Date)obj[4])%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=6 && obj[5]!=null){ %>
										<td><%=obj[5].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=7 && obj[6]!=null){ %>
										<td><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=8 && obj[7]!=null){%>
										<td ><%=sdfDate.format((Date)obj[7])%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=9 && obj[8]!=null){ %>
										<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}NoShowRptList.clear();
						}%>
		        </table>
				
				 <table id="EncounteOpenCloseReportTbl" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Episode ID</th>
							<th>Status</th><th>Remarks</th><th>Generated By</th><th>Generated Date & Time </th>
						</tr>
		            </thead>
		         	<tbody>
					 <% 
						if(reportCategory!=null && reportCategory.equals("EncounteOpenCloseReport") && encounterOpenCloseReasonList!=null && encounterOpenCloseReasonList.size()>0){
							int size=encounterOpenCloseReasonList.size();
							for(int i = 0; i <size ; i++){ 					    	  
								Object[] obj	=	(Object[])encounterOpenCloseReasonList.get(i);%>
								<tr>
								<%	if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>=2 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=7 && obj[6]!=null){ %>
										<td><%=obj[6].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=1 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>=3 && obj[2]!=null){%>
										<td ><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=4 && obj[3]!=null){%>
										<td><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=5 && obj[4]!=null){ %>
											<td ><%=obj[4].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=6 && obj[5]!=null){ %>
										<td><%=sdfDate.format(obj[5]) %></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}encounterOpenCloseReasonList.clear();
						}%>
		        </table>
		       <table id="TATAnalysisReportForNuclearMedicine" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Order ID</th><th>Order Date and Time</th><th>Acknowledged Date and Time</th><th>Result Entry Date and Time</th>
							<th>Authorization Date and Time</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForNuclearMedicine") && tatAnalysisFoNuclearrMedicineList!=null && 
		          				tatAnalysisFoNuclearrMedicineList.size()>0){ 
								int size=tatAnalysisFoNuclearrMedicineList.size();
							for (int i = 0; i < size; i++){
								Object[] tatNM	=	(Object[])tatAnalysisFoNuclearrMedicineList.get(i);	%>
								<tr>
								<%	if(tatNM!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatNM.length>0 && tatNM[0]!=null){%>
										<td><%=tatNM[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(tatNM.length>1 && tatNM[1]!=null){%>
										<td><%=tatNM[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatNM.length>2 && tatNM[2]!=null){%>
										<td><%=sdfDate1.format((Date)tatNM[2])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatNM.length>3 && tatNM[3]!=null){%>
										<td><%=sdfDate1.format((Date)tatNM[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatNM.length>4 && tatNM[4]!=null){%>
										<td><%=sdfDate1.format((Date)tatNM[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(tatNM.length>5 && tatNM[5]!=null){%>
										<td><%=sdfDate1.format((Date)tatNM[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
									
								</tr>
					<% 		}tatAnalysisFoNuclearrMedicineList.clear();
						} %>
		            </tbody>
		        </table>
		        <table id="TATAnalysisReportForCardiology" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Order ID</th><th>Order Date and Time</th><th>Arrival Date and Time</th><th>Procedure Start Date and Time</th>
							<th>Procedure End Date and Time</th><th>Net Time (mm:ss)</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForCardiology") && tatAnalysisForCardiologyList!=null && 
		          				tatAnalysisForCardiologyList.size()>0){ 
								int size=tatAnalysisForCardiologyList.size();
							for (int i = 0; i < size; i++){
								Date startTime = null;
								Date endTime   = null;
								Object[] tatCardio	=	(Object[])tatAnalysisForCardiologyList.get(i);	%>
								<tr>
								<%	if(tatCardio!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatCardio.length>0 && tatCardio[0]!=null){%>
										<td><%=tatCardio[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(tatCardio.length>1 && tatCardio[1]!=null){%>
										<td><%=tatCardio[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatCardio.length>2 && tatCardio[2]!=null){%>
										<td><%=sdfDate1.format((Date)tatCardio[2])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatCardio.length>3 && tatCardio[3]!=null){%>
										<td><%=sdfDate1.format((Date)tatCardio[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatCardio.length>4 && tatCardio[4]!=null){
										startTime	=	(Date)tatCardio[4];%>
										<td><%=sdfDate1.format((Date)tatCardio[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(tatCardio.length>5 && tatCardio[5]!=null){
										endTime	=	(Date)tatCardio[5];%>
										<td><%=sdfDate1.format((Date)tatCardio[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(startTime!=null && endTime!=null){
										long diff[]	=	TimeDiff.getTimeDifference(startTime,endTime);	
										String str1="";
										String str2="";
										if(diff[2]<10){
											str1="0"+diff[2];
										}else{
											str1=""+diff[2];
										}
										if(diff[3]<10){
											str2="0"+diff[3];
										}else{
											str2=""+diff[3];
										}
										%>
										<td align="center"><%=str1+":"+str2%></td>
								<%	}else{%>
										<td></td>
								<%	}  %>
							</tr>
					<% 		}tatAnalysisForCardiologyList.clear();
						} %>
		            </tbody>
		        </table>
		         <table id="TATAnalysisReportForENT" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Order ID</th><th>Order Date and Time</th><th>Arrival Date and Time</th><th>Procedure Start Date and Time</th>
							<th>Procedure End Date and Time</th><th>Net Time (mm:ss)</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("TATAnalysisReportForENT") && tatAnalysisForEntList!=null && 
		          				tatAnalysisForEntList.size()>0){ 
								int size=tatAnalysisForEntList.size();
							for (int i = 0; i <size ; i++){
								Date startTime = null;
								Date endTime = null;
								Object[] tatEnt	=	(Object[])tatAnalysisForEntList.get(i);	%>
								<tr>
								<%	if(tatEnt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatEnt.length>0 && tatEnt[0]!=null){%>
										<td><%=tatEnt[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(tatEnt.length>1 && tatEnt[1]!=null){%>
										<td><%=tatEnt[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatEnt.length>2 && tatEnt[2]!=null){%>
										<td><%=sdfDate1.format((Date)tatEnt[2])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatEnt.length>3 && tatEnt[3]!=null){%>
										<td><%=sdfDate1.format((Date)tatEnt[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(tatEnt.length>4 && tatEnt[4]!=null){
										startTime=	(Date)tatEnt[4];%>
										<td><%=sdfDate1.format((Date)tatEnt[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(tatEnt.length>5 && tatEnt[5]!=null){
										endTime	=	(Date)tatEnt[5];%>
										<td><%=sdfDate1.format((Date)tatEnt[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(startTime!=null && endTime!=null){
										long diff[]	=	TimeDiff.getTimeDifference(startTime,endTime);
										String str1="";
										String str2="";
										if(diff[2]<10){
											str1="0"+diff[2];
										}else{
											str1=""+diff[2];
										}
										if(diff[3]<10){
											str2="0"+diff[3];
										}else{
											str2=""+diff[3];
										}
										%>
										<td align="center"><%=str1+":"+str2%></td>
								<%	}else{%>
										<td></td>
								<%	} %>
							</tr>
					<% 		}tatAnalysisForEntList.clear();
						} %>
		            </tbody>
		        </table>
		         <table id="TATAnalysisReportForEndoscopy" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Order ID</th><th>Order Date and Time</th><th>Arrival Date and Time</th><th>Procedure Start Date and Time</th>
							<th>Procedure End Date and Time</th><th>Net Time (mm:ss)</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equalsIgnoreCase("TATAnalysisReportForEndoscopy") && tatAnalysisForEndoscopyList!=null && tatAnalysisForEndoscopyList.size()>0){ 
								int size=tatAnalysisForEndoscopyList.size(); 
								for (int i = 0; i <size; i++){
									Date startTime= null;
									Date endTime = null;
									Object[] tatEndoscopy	=	(Object[])tatAnalysisForEndoscopyList.get(i);
									%>
									<tr>
									<%	if(tatEndoscopy!=null){%>
											<td><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tatEndoscopy.length>0 && tatEndoscopy[0]!=null){%>
											<td><%=tatEndoscopy[0].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}
										if(tatEndoscopy.length>1 && tatEndoscopy[1]!=null){%>
											<td><%=tatEndoscopy[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tatEndoscopy.length>2 && tatEndoscopy[2]!=null){%>
											<td><%=sdfDate1.format((Date)tatEndoscopy[2])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tatEndoscopy.length>3 && tatEndoscopy[3]!=null){%>
											<td><%=sdfDate1.format((Date)tatEndoscopy[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(tatEndoscopy.length>4 && tatEndoscopy[4]!=null){
											startTime	=	(Date)tatEndoscopy[4];%>
											<td><%=sdfDate1.format((Date)tatEndoscopy[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(tatEndoscopy.length>5 && tatEndoscopy[5]!=null){
											endTime	=	(Date)tatEndoscopy[5];%>
											<td><%=sdfDate1.format((Date)tatEndoscopy[5])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(startTime!=null && endTime!=null){
											long diff[]	=	TimeDiff.getTimeDifference(startTime,endTime);
											String str1="";
											String str2="";
											if(diff[2]<10){
												str1="0"+diff[2];
											}else{
												str1=""+diff[2];
											}
											if(diff[3]<10){
												str2="0"+diff[3];
											}else{
												str2=""+diff[3];
											}
											%>
											<td align="center"><%=str1+":"+str2%></td>
									<%	}else{%>
											<td></td>
									<%	} %>
								</tr>
					<% 		}tatAnalysisForEndoscopyList.clear();
						} %>
		            </tbody>
		        </table>
				<table id="PatientAuditLogReportTbl" style="display:none" class="display" >
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Field Name</th><th>Old Value</th><th>New Value</th><th>Generated Date</th><th>Updated By</th>
						</tr>
		            </thead>
					<tbody>
		          		<% if(reportCategory!=null && reportCategory.equalsIgnoreCase("patientAuditLogReport") && PatientAuditLogReportList!=null && PatientAuditLogReportList.size()>0){ 
								int size	=	PatientAuditLogReportList.size();
							for (int i = 0; i < size; i++){
								AuditLogTbl 	auditLogObj	=	(AuditLogTbl)PatientAuditLogReportList.get(i);%>
							<tr>
								<%	if(auditLogObj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getPrimarykeyValue()!=null && !auditLogObj.getPrimarykeyValue().equals("")){%>
										<script>document.getElementById('patientId').value='<%=auditLogObj.getPrimarykeyValue()%>'
										</script>
										<td><%=auditLogObj.getPrimarykeyValue()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(auditLogObj.getFieldName()!=null && !auditLogObj.getFieldName().equals("")){%>
										<td><%=auditLogObj.getFieldName()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getOldValue()!=null  && !auditLogObj.getOldValue().equals("")){%>
										<td><%=auditLogObj.getOldValue()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getNewValue()!=null  && !auditLogObj.getNewValue().equals("")){%>
										<td><%=auditLogObj.getNewValue()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(auditLogObj.getTimeStamp()!=null){%>
										<td><%=sdfDate1.format((Date)auditLogObj.getTimeStamp())%></td>
								<%	}else{%>
										<td></td>
								<%	}if(auditLogObj.getUpdatedBy()!=null  && !auditLogObj.getUpdatedBy().equals("")){%>
										<td><%=auditLogObj.getUpdatedBy()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
							</tr>
					<% 		}
							PatientAuditLogReportList.clear();
						} %>
		            </tbody>
				</table>
				<table id="RegistrationDiscountReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Gender</th><th>Age</th><th>Mobile</th>
							<th>Reg. Fee</th><th>Discount Amount</th><th>Net Amount</th><th>Outstanding Amount</th><th>Discount Remarks</th><th>Generated By</th><th>Generated Date</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("RegistrationDiscountReport") && registrationDiscountList!=null && registrationDiscountList.size()>0){ 
						         int size=registrationDiscountList.size();
								 double regAmt = 0.00;
								 double discAmt = 0.00;
								 double netAmt = 0.00;
							for (int i = 0; i <size; i++){
								Object[] edt	=	(Object[])registrationDiscountList.get(i);
								regAmt = 0.00;
								discAmt = 0.00;
								netAmt = 0.00;%>
								<tr>
								<%	if(edt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>0 && edt[0]!=null){%>
										<td><%=edt[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(edt.length>1 && edt[1]!=null){%>
										<td><%=edt[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>2 && edt[2]!=null){%>
										<td><%=edt[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>3 && edt[3]!=null){
										String age	=	util.convertDatetoAge(sdf1.format((Date)edt[3]));										
										%>
										<td><%=age%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>4 && edt[4]!=null){%>
										<td><%=edt[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>5 && edt[5] != null ){
										regAmt =  (Double)edt[5] ;%>
									<td align="right"><%=regAmt%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>6 && edt[6]!=null){
										discAmt =  (Double)edt[6] ;%>
										<td align="right"><%=discAmt%></td>
								<%  }else{ %>
								       <td align="right">0.00</td>   	
								<%	}
									netAmt = regAmt-discAmt;%>
								    <td align="right"><%=netAmt%></td>   	
								<%	if(edt.length>8 && edt[8]!=null && edt[8].toString().equals("1") && edt[5]!=null){%>
										<td align="right"><%=edt[5].toString() %></td>
								<%  }else{ %>
								       <td align="right">0.00</td>   	
								<%	}if(edt.length>9 && edt[9]!=null){%>
										<td><%=edt[9].toString() %></td>
								<%  }else{ %>
								       <td></td>   	
								<%	}if(edt.length>10 && edt[10]!=null){%>
										<td><%=edt[10].toString() %></td>
								<%  }else{ %>
								       <td></td>   	
								<%	}
									if(edt.length>11 && edt[11]!=null){%>
										<td><%=sdfDate.format(edt[11]) %></td>
								<%  }else{ %>
								       <td></td>   	
								<%	}
									
									 %>
								</tr>
					<% 		}registrationDiscountList.clear();
						} %>
		            </tbody>
					<tfoot>
						<tr>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td align="right"><b>Total</b></td>
							<td id="regAmt" style="font-weight:bold;" align="right"></td>
							<td id="discountAmt" style="font-weight:bold;" align="right"></td>
							<td id="netAmt" style="font-weight:bold;" align="right"></td>
							<td id="outStandingAmt" style="font-weight:bold;" align="right"></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
					</tfoot>
		        </table>
				<%if (list!=null && list.size()>0){
						list.clear();
				}%>
			</div>
			<style type="text/css">
				#PatientCategoryReport td, th {
					font-size: 10px;
				}
				#PatientSourceReport td, th {
					font-size: 10px;
				}
				#PatientDataBase td, th {
					font-size: 10px;
				}
				#UnassignedPatients td, th {
					font-size: 10px;
				}
				#ExternalReferralsReport td, th {
					font-size: 10px;
				}
				#TatRegistrationDesk td, th {
					font-size: 10px;
				}
				#PatientHistoryReport td, th {
					font-size: 10px;
				}
				#EveningClinicsReport td, th {
					font-size: 10px;
				}
				#TrendAnalysisReport td, th {
					font-size: 10px;
				}
				#CrossRefferalReport td, th {
					font-size: 10px;
				}
				#CancelBedInfoReportTbl td, th {
					font-size: 10px;
				}
				#AppointmentSchedulingMasterReport td, th {
					font-size: 10px;
				}
				#AdmissionsIPDEncounterReport td, th {
					font-size: 10px;
				}
				#OPDVisitReport td, th {
					font-size: 10px;
				}
				#DailyMonthlyVisitByClinics td, th {
					font-size: 10px;
				}
				#NationalityWiseOPDVisits td, th {
					font-size: 10px;
				}
				#DailyMonthlyVisitByPractitioner td, th {
					font-size: 10px;
				}
				#TATAnalysisReportOPD td, th {
					font-size: 10px;
				}
				#VisitByPractitionerHealthCheckPackage td, th {
					font-size: 10px;
				}
				#HealthChecksReport td, th {
					font-size: 10px;
				}
				#PatientCountRptTbl td, th {
					font-size: 10px;
				}
				#procEncntrReprtTbl td, th {
					font-size: 10px;
				}
				#currInpatientTbl td, th {
					font-size: 10px;
				}
				#OPDTrackSheet td, th {
					font-size: 10px;
				}
				#AdvisedAdmissionReport td, th {
					font-size: 10px;
				}
				#OPtoIPConversionReport td, th {
					font-size: 10px;
				}
				#NoShowsAppointmentAndSchedulingReportTbl td, th {
					font-size: 10px;
				}
				#EncounteOpenCloseReportTbl td, th {
					font-size: 10px;
				}
				#patientAuditLogReport td, th {
					font-size: 10px;
				}
				#RegistrationDiscountReport td, th {
					font-size: 10px;
				}
				#PatientCategoryChangeReport td, th {
					font-size: 10px;
				}
				#TransferPractitionerReport td, th {
					font-size: 10px;
				}
			</style>	
			<input type="hidden" id="patientId" name="patientId"/>
		</form>
	</div>
  </div>
  </body>
  