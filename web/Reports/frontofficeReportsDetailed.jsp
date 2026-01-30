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
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	SimpleDateFormat sdf4	=	new SimpleDateFormat("dd/MM/yyyy");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<%	
		ArrayList list	=	null;
		int listSize1	=	0;
		if(request.getAttribute("detailsList")!=null){
			list	=	(ArrayList)request.getAttribute("detailsList");
			listSize1	=	list.size();
		}
        ArrayList CurrOccList	=	null;
		int listSize	=	0;
		if(request.getAttribute("CurrOccList")!=null){		  
			CurrOccList	=	(ArrayList)request.getAttribute("CurrOccList");
			listSize	=	CurrOccList.size();
		}
		ArrayList CurrOccList1	=	null;
		if(request.getAttribute("CurrOccList1")!=null){		  
			CurrOccList1	=	(ArrayList)request.getAttribute("CurrOccList1");
			listSize	=	CurrOccList1.size();
		}
		ArrayList DischargesList	= null;
		if(request.getAttribute("DischargesList")!=null){		  
			DischargesList	=	(ArrayList)request.getAttribute("DischargesList");
			listSize		=	DischargesList.size();
		}ArrayList FollowupsList	= null;
		if(request.getAttribute("FollowupsList")!=null){
			FollowupsList	=	(ArrayList)request.getAttribute("FollowupsList");
			listSize        =   FollowupsList.size();
		}ArrayList AdmissionsList	=	null;
		if(request.getAttribute("AdmissionsList")!=null){
			AdmissionsList	=	(ArrayList)request.getAttribute("AdmissionsList");
			if(AdmissionsList!=null){
				listSize		=	 AdmissionsList.size();
			}
		}ArrayList RegistrationsList	=	null;
		if(request.getAttribute("RegistrationsList")!=null){
			RegistrationsList	=	(ArrayList)request.getAttribute("RegistrationsList");
			listSize 		    =	RegistrationsList.size();			
		}ArrayList MonthlyRegAgeGenList	=	null;
		if(request.getAttribute("MonthlyRegAgeGenList")!=null){
			MonthlyRegAgeGenList	=	(ArrayList)request.getAttribute("MonthlyRegAgeGenList");
			listSize				=	MonthlyRegAgeGenList.size();			
		}ArrayList MonthlyRegAreaList	=	null;
		if(request.getAttribute("MonthlyRegAreaList")!=null){
			MonthlyRegAreaList	=	(ArrayList)request.getAttribute("MonthlyRegAreaList");
			listSize			=	MonthlyRegAreaList.size();
		}ArrayList MonthlyRegDocDeptList	=	null;
		if(request.getAttribute("MonthlyRegDocDeptList")!=null){
			MonthlyRegDocDeptList	=	(ArrayList)request.getAttribute("MonthlyRegDocDeptList");
			listSize				=	MonthlyRegDocDeptList.size();
		}ArrayList MonthlyRegCategoryList	=null;
		if(request.getAttribute("MonthlyRegCategoryList")!=null){
			MonthlyRegCategoryList	=	(ArrayList)request.getAttribute("MonthlyRegCategoryList");
			listSize				=   MonthlyRegCategoryList.size();
		}ArrayList MonthlyRegPayerList	=	null;
		if(request.getAttribute("MonthlyRegPayerList")!=null){
			MonthlyRegPayerList	=	(ArrayList)request.getAttribute("MonthlyRegPayerList");
			listSize			=	MonthlyRegPayerList.size();
		}ArrayList MonthlyAdmAgeGenList	=	null;
		if(request.getAttribute("MonthlyAdmAgeGenList")!=null){
			MonthlyAdmAgeGenList	=	(ArrayList)request.getAttribute("MonthlyAdmAgeGenList");
			listSize				= 	MonthlyAdmAgeGenList.size();	
		}ArrayList MonthlyAdmAreaList	=	null;
		if(request.getAttribute("MonthlyAdmAreaList")!=null){
			MonthlyAdmAreaList	=	(ArrayList)request.getAttribute("MonthlyAdmAreaList");
			listSize			=	MonthlyAdmAreaList.size();	
		}ArrayList MonthlyAdmDocDeptList	=	null;
		if(request.getAttribute("MonthlyAdmDocDeptList")!=null){
			MonthlyAdmDocDeptList	=	(ArrayList)request.getAttribute("MonthlyAdmDocDeptList");
			listSize  				= 	MonthlyAdmDocDeptList.size();
		}ArrayList MonthlyAdmCategoryList	=	null;
		if(request.getAttribute("MonthlyAdmCategoryList")!=null){
			MonthlyAdmCategoryList	=	(ArrayList)request.getAttribute("MonthlyAdmCategoryList");
			listSize				=  	MonthlyAdmCategoryList.size();		
		}ArrayList MonthlyAdmPayerList	=	null;
		if(request.getAttribute("MonthlyAdmPayerList")!=null){
			MonthlyAdmPayerList	=	(ArrayList)request.getAttribute("MonthlyAdmPayerList");
			listSize			=	MonthlyAdmPayerList.size();
		}ArrayList MonthlyFollowAgeGenList	=	null;
		if(request.getAttribute("MonthlyFollowAgeGenList")!=null){
			MonthlyFollowAgeGenList	=	(ArrayList)request.getAttribute("MonthlyFollowAgeGenList");
			listSize				=	MonthlyFollowAgeGenList.size();
		}ArrayList MonthlyFollowAreaList	=	null;
		if(request.getAttribute("MonthlyFollowAreaList")!=null){
			MonthlyFollowAreaList	=	(ArrayList)request.getAttribute("MonthlyFollowAreaList");
			listSize				=	MonthlyFollowAreaList.size();	
		}ArrayList MonthlyFollowDocDeptList	=	null;;
		if(request.getAttribute("MonthlyFollowDocDeptList")!=null){
			MonthlyFollowDocDeptList	=	(ArrayList)request.getAttribute("MonthlyFollowDocDeptList");
			listSize					=	MonthlyFollowDocDeptList.size();		
		}ArrayList MonthlyFollowCategoryList	=	null;
		if(request.getAttribute("MonthlyFollowCategoryList")!=null){
			MonthlyFollowCategoryList	=	(ArrayList)request.getAttribute("MonthlyFollowCategoryList");
			listSize					=MonthlyFollowCategoryList.size();						
		}ArrayList MonthlyFollowPayerList	=	null;
		if(request.getAttribute("MonthlyFollowPayerList")!=null){
			MonthlyFollowPayerList	=	(ArrayList)request.getAttribute("MonthlyFollowPayerList");
			listSize				=	MonthlyFollowPayerList.size();		
		}ArrayList MonthlyDisAgeGenList	=	null;
		if(request.getAttribute("MonthlyDisAgeGenList")!=null){
			MonthlyDisAgeGenList	=	(ArrayList)request.getAttribute("MonthlyDisAgeGenList");
			listSize				=    MonthlyDisAgeGenList.size();
		}ArrayList MonthlyDisAreaList	=	null;
		if(request.getAttribute("MonthlyDisAreaList")!=null){
			MonthlyDisAreaList	=	(ArrayList)request.getAttribute("MonthlyDisAreaList");
			listSize			=	MonthlyDisAreaList.size();		
		}ArrayList MonthlyDisDocDeptList	=	null;
		if(request.getAttribute("MonthlyDisDocDeptList")!=null){
			MonthlyDisDocDeptList	=	(ArrayList)request.getAttribute("MonthlyDisDocDeptList");
			listSize				=    MonthlyDisDocDeptList.size();	
		}ArrayList MonthlyDisCategoryList	=	null;
		if(request.getAttribute("MonthlyDisCategoryList")!=null){
			MonthlyDisCategoryList	=	(ArrayList)request.getAttribute("MonthlyDisCategoryList");
			listSize				=	MonthlyDisCategoryList.size();
		}ArrayList MonthlyDisPayerList	=	null;
		if(request.getAttribute("MonthlyDisPayerList")!=null){
			MonthlyDisPayerList	=	(ArrayList)request.getAttribute("MonthlyDisPayerList");
			listSize			=   MonthlyDisPayerList.size(); 		
		}ArrayList YearlyRegAgeGenList	=	null;
		if(request.getAttribute("YearlyRegAgeGenList")!=null){
			YearlyRegAgeGenList	=	(ArrayList)request.getAttribute("YearlyRegAgeGenList");
			listSize			=	YearlyRegAgeGenList.size();	
		}ArrayList YearlyRegAreaList	=	null;
		if(request.getAttribute("YearlyRegAreaList")!=null){
			YearlyRegAreaList	=	(ArrayList)request.getAttribute("YearlyRegAreaList");
			listSize			=	YearlyRegAreaList.size();
		}ArrayList YearlyRegDocDeptList	=	null;
		if(request.getAttribute("YearlyRegDocDeptList")!=null){
			YearlyRegDocDeptList	=	(ArrayList)request.getAttribute("YearlyRegDocDeptList");
			listSize				=	YearlyRegDocDeptList.size();		
		}ArrayList YearlyRegCategoryList	=	null;
		if(request.getAttribute("YearlyRegCategoryList")!=null){
			YearlyRegCategoryList	=	(ArrayList)request.getAttribute("YearlyRegCategoryList");
			listSize				=	YearlyRegCategoryList.size();	
		}ArrayList YearlyRegPayerList	=	null;
		if(request.getAttribute("YearlyRegPayerList")!=null){
			YearlyRegPayerList	=	(ArrayList)request.getAttribute("YearlyRegPayerList");
			listSize			=	YearlyRegPayerList.size();		
		}ArrayList YearlyAdmAgeGenList	= null; 
		if(request.getAttribute("YearlyAdmAgeGenList")!=null){
			YearlyAdmAgeGenList	=	(ArrayList)request.getAttribute("YearlyAdmAgeGenList");
			listSize			=	YearlyAdmAgeGenList.size();	
		}ArrayList YearlyAdmAreaList	=	null;
		if(request.getAttribute("YearlyAdmAreaList")!=null){
			YearlyAdmAreaList	=	(ArrayList)request.getAttribute("YearlyAdmAreaList");
			listSize			=	YearlyAdmAreaList.size();		
		}ArrayList YearlyAdmDocDeptList	=	null;
		if(request.getAttribute("YearlyAdmDocDeptList")!=null){
			YearlyAdmDocDeptList	=	(ArrayList)request.getAttribute("YearlyAdmDocDeptList");
			listSize				=	YearlyAdmDocDeptList.size();
		}ArrayList YearlyAdmCategoryList	=	null;
		if(request.getAttribute("YearlyAdmCategoryList")!=null){
			YearlyAdmCategoryList	=	(ArrayList)request.getAttribute("YearlyAdmCategoryList");
			listSize				=	YearlyAdmCategoryList.size();	
		}ArrayList YearlyAdmPayerList	=	null;
		if(request.getAttribute("YearlyAdmPayerList")!=null){
			YearlyAdmPayerList	=	(ArrayList)request.getAttribute("YearlyAdmPayerList");
			listSize			=    YearlyAdmPayerList.size();		
		}ArrayList YearlyFollowAgeGenList	=	null;
		if(request.getAttribute("YearlyFollowAgeGenList")!=null){
			YearlyFollowAgeGenList	=	(ArrayList)request.getAttribute("YearlyFollowAgeGenList");
			listSize				=	YearlyFollowAgeGenList.size();		
		}ArrayList YearlyFollowAreaList	=	null;
		if(request.getAttribute("YearlyFollowAreaList")!=null){
			YearlyFollowAreaList	=	(ArrayList)request.getAttribute("YearlyFollowAreaList");
			listSize				=	 YearlyFollowAreaList.size();	
		}ArrayList YearlyFollowDocDeptList	=	null;
		if(request.getAttribute("YearlyFollowDocDeptList")!=null){
			YearlyFollowDocDeptList	=	(ArrayList)request.getAttribute("YearlyFollowDocDeptList");
			listSize				=	YearlyFollowDocDeptList.size();	
		}ArrayList YearlyFollowCategoryList	=	null;
		if(request.getAttribute("YearlyFollowCategoryList")!=null){
			YearlyFollowCategoryList	=	(ArrayList)request.getAttribute("YearlyFollowCategoryList");
			listSize					=	YearlyFollowCategoryList.size();		
		}ArrayList YearlyFollowPayerList	=	null;
		if(request.getAttribute("YearlyFollowPayerList")!=null){
			YearlyFollowPayerList	=	(ArrayList)request.getAttribute("YearlyFollowPayerList");
			listSize				=	YearlyFollowPayerList.size();
		}ArrayList YearlyDisAgeGenList	=	null;
		if(request.getAttribute("YearlyDisAgeGenList")!=null){
			YearlyDisAgeGenList	=	(ArrayList)request.getAttribute("YearlyDisAgeGenList");
			listSize			=	YearlyDisAgeGenList.size();
		}ArrayList YearlyDisAreaList	=	null;
		if(request.getAttribute("YearlyDisAreaList")!=null){
			YearlyDisAreaList	=	(ArrayList)request.getAttribute("YearlyDisAreaList");
			listSize			=	YearlyDisAreaList.size();
		}ArrayList YearlyDisDocDeptList	=	null;
		if(request.getAttribute("YearlyDisDocDeptList")!=null){
			YearlyDisDocDeptList	=	(ArrayList)request.getAttribute("YearlyDisDocDeptList");
			listSize				=	YearlyDisDocDeptList.size();
		}ArrayList YearlyDisCategoryList	=	null;
		if(request.getAttribute("YearlyDisCategoryList")!=null){
			YearlyDisCategoryList	=	(ArrayList)request.getAttribute("YearlyDisCategoryList");
			listSize				=	YearlyDisCategoryList.size();	
		}ArrayList YearlyDisPayerList	=	null;
		if(request.getAttribute("YearlyDisPayerList")!=null){
			YearlyDisPayerList	=	(ArrayList)request.getAttribute("YearlyDisPayerList");
			listSize			=	YearlyDisPayerList.size();		
		}
		ArrayList referralList	=	null;
		if(request.getAttribute("patientreferralList")!=null){
			referralList	    =	(ArrayList)request.getAttribute("patientreferralList");
			listSize			=	 referralList.size();		
		}
		ArrayList inPatientDueReportList	=	null;
		if(request.getAttribute("InpatientDueReportList")!=null){
			inPatientDueReportList	=	(ArrayList)request.getAttribute("InpatientDueReportList");
			listSize			=	 inPatientDueReportList.size();		
		}
		ArrayList ReferralDoctorReportList	=	null;
		if(request.getAttribute("ReferralDoctorReportList")!=null){
			ReferralDoctorReportList	=	(ArrayList)request.getAttribute("ReferralDoctorReportList");
			listSize			=	 ReferralDoctorReportList.size();		
		}
       %>
	<head>
	<style>.hide{visibility: hidden}</style>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript"src="js/frontOfficeReportsDetailed.js"></script>
			
		<script>
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}

			function test1(visibl) {if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	setElementVisibility(document.getElementById('sub'),true,true);	$("#content_left_panel").css("width","3.5%");   $("#content").css("width","97%"); $(".copyright").css("padding-left","2.5%");
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');f.setAttribute('cols', '178px,*'); */setElementVisibility(document.getElementById('sub'),false,false);setElementVisibility(document.getElementById('main'),true,true);$("#content_left_panel").css("width","15%");$("#content").css("width","initial"); $(".copyright").css("padding-left","15px");
				}}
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
			function MM_openBrWindow(theURL,winName,features) { targetWin 			= 	window.open(theURL,winName,features);if(targetWin != null ) {
					targetWin.focus();}	}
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
							reportCategory	=	(String)request.getAttribute("reportCategory");
							String newreport=reportCategory;
							if(newreport.equals("AdmissionsIPDEncounterReport"))newreport="AdmissionIPDEncounterReport";%>
							$("#reportCategory option[value='<%=newreport%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}						
						
					if(reportCategory!=null && reportCategory.equals("CurrentOccupancyReport")){%>
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						$('#frmDt').hide();
						$('#toDte').hide();					  
					   currentOccupancyTable();
					   document.getElementById('CurrentOccupancyReportTbl').style.display = "table";
					   <%}
					   if(reportCategory!=null && reportCategory.equals("Ippatientlist")){%>
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						$('#frmDt').hide();
						$('#toDte').hide();					  
					   currentOccupancyTable1();
					   document.getElementById('CurrentOccupancyReportTbl111').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("DischargesBetweenAPeriodOfTime")){%>					
					   dischargePeriod();
					   document.getElementById('DischargesBetweenAPeriodTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("FollowUpsBetweenAPeriodOfTime")){%>					
					   followupPeriod();
					   document.getElementById('FollowUpsBetweenAPeriodTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("AdmissionsBetweenAPeriodOfTime")){%>					
					   admissionPeriod();
					   document.getElementById('AdmissionsBetweenAPeriodTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("RegistrationsBetweenAPeriodOfTime")){%>					
					   registrationPeriod();
					   document.getElementById('RegistrationsBetweenAPeriodTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationAgeAndGender")){%>					
					   monthlyRegAgeGen();
					   document.getElementById('MonthlyRegistrationAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationArea")){%>					
					   monthlyRegArea();
					   document.getElementById('MonthlyRegistrationAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationDoctorAndDept")){%>					
					   monthlyRegDocDept();
					   document.getElementById('MonthlyRegistrationDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationCategory")){%>					
					   monthlyRegPatCat();
					   document.getElementById('MonthlyRegistrationCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationPayer")){%>					
					   monthlyRegPayer();
					   document.getElementById('MonthlyRegistrationPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionAgeAndGender")){%>					
					   monthlyAdmAgeGen();
					   document.getElementById('MonthlyAdmissionAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionArea")){%>					
					   monthlyAdmArea();
					   document.getElementById('MonthlyAdmissionAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionDoctorAndDept")){%>					
					   monthlyAdmDocDept();
					   document.getElementById('MonthlyAdmissionDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionCategory")){%>					
					   monthlyAdmPatCat();
					   document.getElementById('MonthlyAdmissionCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionPayer")){%>					
					   monthlyAdmPayer();
					   document.getElementById('MonthlyAdmissionPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpAgeAndGender")){%>					
					   monthlyFollowAgeGen();
					   document.getElementById('MonthlyFollowUpAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpArea")){%>					
					   monthlyFollowArea();
					   document.getElementById('MonthlyFollowUpAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpDoctorAndDept")){%>					
					   monthlyFollowDocDept();
					   document.getElementById('MonthlyFollowUpDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpCategory")){%>					
					   monthlyFollowPatCat();
					   document.getElementById('MonthlyFollowUpCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpPayer")){%>					
					   monthlyFollowPayer();
					   document.getElementById('MonthlyFollowUpPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyDischargeAgeAndGender")){%>					
					   monthlyDisAgeGen();
					   document.getElementById('MonthlyDischargeAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyDischargeArea")){%>					
					   monthlyDisArea();
					   document.getElementById('MonthlyDischargeAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyDischargeDoctorAndDept")){%>					
					   monthlyDisDocDept();
					   document.getElementById('MonthlyDischargeDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyDischargeCategory")){%>					
					   monthlyDisPatCat();
					   document.getElementById('MonthlyDischargeCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("MonthlyDischargePayer")){%>					
					   monthlyDisPayer();
					   document.getElementById('MonthlyDischargePayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyRegistrationAgeAndGender")){%>					
					   yearlyRegAgeGen();
					   document.getElementById('YearlyRegistrationAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyRegistrationArea")){%>					
					   yearlyRegArea();
					   document.getElementById('YearlyRegistrationAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyRegistrationDoctorAndDept")){%>					
					   yearlyRegDocDept();
					   document.getElementById('YearlyRegistrationDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyRegistrationCategory")){%>					
					   yearlyRegPatCat();
					   document.getElementById('YearlyRegistrationCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyRegistrationPayer")){%>					
					   yearlyRegPayer();
					   document.getElementById('YearlyRegistrationPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyAdmissionAgeAndGender")){%>					
					   yearlyAdmAgeGen();
					   document.getElementById('YearlyAdmissionAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyAdmissionArea")){%>					
					   yearlyAdmArea();
					   document.getElementById('YearlyAdmissionAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyAdmissionDoctorAndDept")){%>					
					   yearlyAdmDocDept();
					   document.getElementById('YearlyAdmissionDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyAdmissionCategory")){%>					
					   yearlyAdmPatCat();
					   document.getElementById('YearlyAdmissionCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyAdmissionPayer")){%>					
					   yearlyAdmPayer();
					   document.getElementById('YearlyAdmissionPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyFollowUpAgeAndGender")){%>					
					   yearlyFollowAgeGen();
					   document.getElementById('YearlyFollowUpAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyFollowUpArea")){%>					
					   yearlyFollowArea();
					   document.getElementById('YearlyFollowUpAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyFollowUpDoctorAndDept")){%>					
					   yearlyFollowDocDept();
					   document.getElementById('YearlyFollowUpDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyFollowUpCategory")){%>					
					   yearlyFollowPatCat();
					   document.getElementById('YearlyFollowUpCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyFollowUpPayer")){%>					
					   yearlyFollowPayer();
					   document.getElementById('YearlyFollowUpPayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyDischargeAgeAndGender")){%>					
					   yearlyDisAgeGen();
					   document.getElementById('YearlyDischargeAgeAndGenderTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyDischargeArea")){%>					
					   yearlyDisArea();
					   document.getElementById('YearlyDischargeAreaTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyDischargeDoctorAndDept")){%>					
					   yearlyDisDocDept();
					   document.getElementById('YearlyDischargeDoctorAndDeptTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyDischargeCategory")){%>					
					   yearlyDisPatCat();
					   document.getElementById('YearlyDischargeCategoryTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("YearlyDischargePayer")){%>					
					   yearlyDisPayer();
					   document.getElementById('YearlyDischargePayerTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("PatientReferralReport")){%>					
					   patientReferralReport();
					   document.getElementById('patientReferralReportTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("ReferralDoctorReport")){%>					
						ReferralDoctorReport();
						document.getElementById('ReferralDoctorReportTbl').style.display = "table";
						
					  
					<%}if(reportCategory!=null && reportCategory.equals("InpatientDueReport")){%>					
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						$('#frmDt').hide();
						$('#toDte').hide();
						//alert("hello  ddvdv");
						InpatientDueReportFun();
						document.getElementById('InpatientDueReportTbl').style.display = "table";
					<%}if(reportCategory!=null && reportCategory.equals("AdmissionsIPDEncounterReport")){%>
							AdmissionsIPDEncounterReport('<%=userName%>');
							document.getElementById('AdmissionsIPDEncounterReport').style.display	=	"table";
					<%  }
					
					%>
				
			});	
				$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#refDoctor" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchReferalDoctorsReports",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #refDoctor ").val( ui.item.name+"-"+ui.item.id );
						document.getElementById("ref").value=ui.item.id;
						//alert(document.getElementById("ref").value);
						document.getElementById("refDoctor").readOnly=true;
						
						
						
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("refDoctor").value='';
							document.getElementById("refDoctorId").value='';
							
							
							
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
					.append( "<a>" +item.name+"-"+item.dept+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function refSource(val) {if(val=='ReferralDoctorReport'){
				 document.getElementById('referenceValues').style.display	=	"table-row";}else{
			 document.getElementById('referenceValues').style.display	=	"none"; }		}
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Front Office Reports Detailed</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="frontofficeReportsDetailedAction.do" method="post">		
							<table>
								<tr>
									<td><!-- OPD --> Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="refSource(this.value),trendAnalysisCheck();">	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"FrontOfficeDetailed");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null){
													int listOfIdsSize=listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											}	%>
										</select>
									</td>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									
					
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
								</tr>
						<tr id="referenceValues" style="display:none;width:100%;">
							
							<td align="right" class="mmd">Doctor Name<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="refDoctor" name="refDoctor"  style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>
								<input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" />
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
										<input type="hidden" id="ref" name="ref" value=""/>
								</tr>
							</table>
			<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
			
						<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">

			<div id="demo_jui">
		       
				<table id="CurrentOccupancyReportTbl" style="display:none" class="display">
				<thead>
				 		 <tr>
						     <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Admission Date</th><th>LOS</th><th>Patient Type</th><th>Admitting Doctor</th><th>Bed Name</th><th>Nursing Station Desc</th>
							 <th>Floor Desc</th><th>Speciality</th><th>Cash/Payer/corporate</th><th>Generated Date</th><th>Generated Time</th><th>Payment Mode</th><th>Mobile Number</th>
						</tr>
				</thead>
					<tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("CurrentOccupancyReport") && CurrOccList!=null && CurrOccList.size()>0){ 
							for (int i = 0; i <listSize; i++){
								Object[] obj	=	(Object[])CurrOccList.get(i);	%>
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
										<td><%=sdf.format((Date)obj[3])%></td>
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
								<%	}
								if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}								
								if(obj.length>12 && obj[12]!=null){%>
										<td><%=sdf.format((Date)obj[12])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>13 && obj[13]!=null){%>
										<td><%=sdfDate2.format((Date)obj[13])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>15 && obj[15]!=null){%>
										<td><%=obj[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>									
								</tr>
					<% 		}CurrOccList.clear(); 
						} %>
		            </tbody>
		        </table>
		        
		        <table id="CurrentOccupancyReportTbl111" style="display:none" class="display">
				<thead>
				 		 <tr>
						     <th>S.No.</th><th>Bed Name</th><th>Patient Name</th><th>Gender</th><th>AGE</th><th>Patient ID</th><th>Encounter ID</th><th>Admission Date</th><th>Admission Time</th><th>LOS</th><th>Patient Type</th><th>Admitting Doctor</th><th>Nursing Station Desc</th>
							 <th>Floor Desc</th><th>Speciality</th><th>Payer Name</th><th>Mobile Number</th>
						</tr>
				</thead>
					<tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("Ippatientlist") && CurrOccList1!=null && CurrOccList1.size()>0){ 
							for (int i = 0; i <listSize; i++){
								Object[] obj	=	(Object[])CurrOccList1.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}	
								if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}	
								if(obj.length>3 && obj[3]!=null){%>
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>2 && obj[2]!=null){%>
										<td><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}				
									
									if(obj.length>0 && obj[0]!=null){%>
										<td><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}									
									
									
									if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){%>
									
										
										<td><%=sdf4.format((Date)obj[6])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
											<td><%=sdfDate2.format((Date)obj[6])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								
								if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}								
								if(obj.length>12 && obj[12]!=null){%>
									<td><%=obj[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>13 && obj[13]!=null){%>
										<td><%=obj[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>15 && obj[15]!=null){%>
										<td><%=obj[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>									
								</tr>
					<% 		}CurrOccList1.clear(); 
						} %>
		            </tbody>
		        </table>
		        
		        <table id="DischargesBetweenAPeriodTbl" style="display:none" class="display">
				<thead>
				 		 <tr>
						     <th>S.No.</th><th>Patient ID</th><th>Encounter ID</th><th>Patient Type</th><th>Patient Name</th><th>Admission Date</th><th>Admission Time</th>
						     <th>Discharge Date</th><th>Discharge Time</th><th>Stay Time</th><th>Age</th>
							<th>Gender</th><th>City</th><th>District</th><th>Doctor</th><th>Patient Category</th><th>Department</th>
							<th>Encounter Type</th><th>Bed</th><th>Floor</th><th>Ward</th><th>Cash/Payer</th><th>Payment Mode</th><th>Discharge Type</th>
		                </tr>
					</thead>
					<tbody>
					
		         <% if(reportCategory!=null && reportCategory.equals("DischargesBetweenAPeriodOfTime") && DischargesList!=null && DischargesList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])DischargesList.get(i); %>
						<tr>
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
									<td><%=b[2].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	} 
								if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>4 && b[4]!=null){%>
									<td><%=sdf.format((Date)b[4])%></td>
							<%	}else{%>
									<td></td>	
							 <% }
								if(b.length>5 && b[5]!=null){%>
								<td><%=sdfDate2.format((Date)b[5])%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>6 && b[6]!=null){%>
									<td><%=sdf.format((Date)b[6])%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>7 && b[7]!=null){%>
								<td><%=sdfDate2.format((Date)b[7])%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>8 && b[8]!=null){%>
									<td><%=b[8].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>9 && b[9]!=null){%>
								<td><%=b[9].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>10 && b[10]!=null){%>
								<td><%=b[10].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>11 && b[11]!=null){%>
								<td><%=b[11].toString()%></td>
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
							<%	}
								if(b.length>14 && b[14]!=null){%>
									<td><%=b[14].toString()%></td>
							<%	}else{%>
									<td></td>	
							 <% }
							
								if(b.length>15 && b[15]!=null){%>
								<td><%=b[15].toString()%></td>
							<%	}
								else{%>
									<td></td>
								<%	} 
								if(b.length>16 && b[16]!=null){%>
									<td><%=b[16].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>17 && b[17]!=null){%>
								<td><%=b[17].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>18 && b[18]!=null){%>
									<td><%=b[18].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>19 && b[19]!=null){%>
								<td><%=b[19].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}if(b.length>20 && b[20]!=null){%>
								<td><%=b[20].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}if(b.length>21 && b[21]!=null){%>
								<td><%=b[21].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
                                if(b.length>22 && b[22]!=null){%>
									<td><%=b[22].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	} 							
								j++;
							}DischargesList.clear();
							   } %>
					 </tr>
					</tbody>
					
					
					
					
					
		        </table>
				<table id="FollowUpsBetweenAPeriodTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Generated Date</th><th>Generated Time</th>
						 <th>Age</th><th>Gender</th><th>Doctor</th><th>H.No:</th><th>City</th><th>District</th><th>State</th><th>Mobile</th>
						 <th>Emergency no.</th><th>Patient Category</th><th>Nationality</th><th>Language</th><th>Department</th><th>Cash/Payer</th>
					</tr>
				</thead>
				<tbody>
			<%  if(reportCategory!=null && reportCategory.equals("FollowUpsBetweenAPeriodOfTime") && FollowupsList!=null && FollowupsList.size()>0){
					int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])FollowupsList.get(i); %>
						<tr>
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
								<td><%=sdf.format((Date)b[2])%></td>
						<%	}else{%>
								<td></td>
						<%	}
							if(b.length>3 && b[3]!=null){%>
								<td><%=sdfDate2.format((Date)b[3])%></td>
						<%	}else{%>
								<td></td>	
						 <% }
							if(b.length>4 && b[4]!=null){%>
							<td><%=b[4].toString()%></td>
						<%	}
							else{%>
								<td></td>
						<%	} 
							if(b.length>5 && b[5]!=null){%>
							<td><%=b[5].toString()%></td>
						<%	}
							else{%>
								<td></td>
						<%	} 		
							if(b.length>6 && b[6]!=null){%>
							<td><%=b[6].toString()%></td>
						<%	}
							else{%>
								<td></td>
						<%	} 
							if(b.length>7 && b[7]!=null){%>
								<td><%=b[7].toString()%></td>
						<%	}else{%>
								<td></td>
						<%	}
							if(b.length>8 && b[8]!=null){%>
							<td><%=b[8].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	}
							if(b.length>9 && b[9]!=null){%>
							<td><%=b[9].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	}
							if(b.length>10 && b[10]!=null){%>
							<td><%=b[10].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	}	
							if(b.length>11 && b[11]!=null){%>
								<td><%=b[11].toString()%></td>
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
						<%	}
							else{%>
								<td></td>
							<%	} 
							if(b.length>15 && b[15]!=null){%>
								<td><%=b[15].toString()%></td>
						<%	}else{%>
								<td></td>
						<%	}
							if(b.length>16 && b[16]!=null){%>
							<td><%=b[16].toString()%></td>
						<%	}
							else{%>
								<td></td>
						<%	} 
							if(b.length>17 && b[17]!=null){%>
								<td><%=b[17].toString()%></td>
						<%	}else{%>
								<td></td>	
						<%	}
								
							j++;
					}FollowupsList.clear();
				} %>
				</tr>
			</tbody>
		    </table>
				
		        <table id="AdmissionsBetweenAPeriodTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Patient ID</th><th>Patient Type</th><th>Episode Type</th><th>Episode Id</th><th>Patient Name</th>
						 <th>Admission Date</th><th>Admission Time</th><th>Age</th><th>Gender</th><th>City</th><th>District</th><th>Admitting Doctor</th>
						 <th>Bed</th><th>Floor</th><th>Ward</th><th>2nd Admitting doctor</th><th>Patient Category</th><th>Department</th><th>Cash/Payer/corporate</th>
						 <th>Other Referal</th><th>Gp Referal</th><th>Buddy Name</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("AdmissionsBetweenAPeriodOfTime") && AdmissionsList!=null && AdmissionsList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])AdmissionsList.get(i); %>
						<tr>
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
							<%	} if(b.length>2 && b[2]!=null){%>
									<td><%=b[2].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>4 && b[4]!=null){%>
									<td><%=b[4].toString()%></td>
							<%	}else{%>
									<td></td>	
							 <% }
								if(b.length>5 && b[5]!=null){%>
								<td><%=sdf.format((Date)b[5])%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>6 && b[6]!=null){%>
								<td><%=sdfDate2.format((Date)b[6])%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 		
								if(b.length>7 && b[7]!=null){%>
								<td><%=b[7].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>8 && b[8]!=null){%>
									<td><%=b[8].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>9 && b[9]!=null){%>
								<td><%=b[9].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>10 && b[10]!=null){%>
								<td><%=b[10].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>11 && b[11]!=null){%>
								<td><%=b[11].toString()%></td>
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
							<%	}
								if(b.length>14 && b[14]!=null){%>
									<td><%=b[14].toString()%></td>
							<%	}else{%>
									<td></td>	
							 <% }
							
								if(b.length>15 && b[15]!=null){%>
								<td><%=b[15].toString()%></td>
							<%	}
								else{%>
									<td></td>
								<%	} 
								if(b.length>16 && b[16]!=null){%>
									<td><%=b[16].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>17 && b[17]!=null){%>
								<td><%=b[17].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}
							if(b.length>18 && b[18]!=null){%>
								<td><%=b[18].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}
							if(b.length>19 && b[19]!=null){%>
								<td><%=b[19].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}
							if(b.length>20 && b[20]!=null){%>
								<td><%=b[20].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}
							if(b.length>21 && b[21]!=null){%>
							    <td><%=b[21].toString()%></td>
						    <%	}
							    else{%>
								    <td></td>
						   <%	}
									
								j++;
							}AdmissionsList.clear();
							   } %>
						</tr>
					</tbody>
		        </table>
				
				<table id="RegistrationsBetweenAPeriodTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Patient ID</th><th>Patient Name</th><th>Registered Date</th><th>Registered Time</th>
						 <th>Age</th><th>Gender</th><th>H.No:</th><th>City</th><th>District</th><th>State</th><th>Mobile</th>
						 <th>Patient Category</th><th>Nationality</th><th>Language</th><th>Amount</th><th>Cash/Payer</th><th>Generated By</th><th>Payment Mode</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("RegistrationsBetweenAPeriodOfTime") && RegistrationsList!=null && RegistrationsList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])RegistrationsList.get(i); %>
						<tr>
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
									<td><%=sdf.format((Date)b[2])%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>3 && b[3]!=null){%>
									<td><%=sdfDate2.format((Date)b[3])%></td>
							<%	}else{%>
									<td></td>	
							 <% }
								if(b.length>4 && b[4]!=null){%>
								<td><%=b[4].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>5 && b[5]!=null){%>
								<td><%=b[5].toString()%></td>
							<%	}
								else{%>
									<td></td>
						 
							<%	} 
								if(b.length>6 && b[6]!=null){%>
									<td><%=b[6].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>7 && b[7]!=null){%>
								<td><%=b[7].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>8 && b[8]!=null){%>
								<td><%=b[8].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}
								if(b.length>9 && b[9]!=null){%>
								<td><%=b[9].toString()%></td>
							<%	}else{%>
									<td></td>	
							<%	}	
								if(b.length>10 && b[10]!=null){%>
									<td><%=b[10].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	} 
								if(b.length>11 && b[11]!=null){%>
									<td><%=b[11].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(b.length>12 && b[12]!=null){%>
									<td><%=b[12].toString()%></td>
							<%	}else{%>
									<td></td>	
							 <% }
							
								if(b.length>13 && b[13]!=null){%>
								<td><%=b[13].toString()%></td>
							<%	}
								else{%>
									<td></td>
								 <%	} 
								if(b.length>14 && b[14]!=null){%>
									<td><%=b[14].toString()%></td>
							<%	}else{%>
									<td></td> 
							<%	}
								if(b.length>15 && b[15]!=null){%>
								<td align="right"><%=b[15].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}if(b.length>16 && b[16]!=null){%>
									<td><%=b[16].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}if(b.length>17 && b[17]!=null){%>
									<td><%=b[17].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}	
								j++;
							} RegistrationsList.clear();
							   } %>
						</tr>
					</tbody>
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
							<td></td>
							<td></td>
							<td></td>
							<td align="center"><b>Total</b></td>
							<td id="regAmt" style="font-weight:bold;" align="right"></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
					</tfoot>
		        </table>
		        <!--MONTHLY REGISTRATIONS-->
		        <table id="MonthlyRegistrationAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationAgeAndGender") && MonthlyRegAgeGenList!=null && MonthlyRegAgeGenList.size()>0){
		        	int j=1;
				    for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyRegAgeGenList.get(i); %>
						<tr>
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
								<td><%=b[2].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	} 
								if(b.length>3 && b[3]!=null){%>
								<td><%=b[3].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}	
								j++;
							}MonthlyRegAgeGenList.clear();
							   } %>
						</tr>
					</tbody>
		        </table>
				<table id="MonthlyRegistrationAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationArea") && MonthlyRegAreaList!=null && MonthlyRegAreaList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyRegAreaList.get(i); %>
						<tr>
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
								<td><%=b[2].toString()%></td>
							<%	}
								else{%>
									<td></td>
							<%	}	
								j++;
							}MonthlyRegAreaList.clear();
							   } %>
						</tr>
					</tbody>
		        </table>
				<table id="MonthlyRegistrationDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationDoctorAndDept") && MonthlyRegDocDeptList!=null && MonthlyRegDocDeptList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyRegDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyRegDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyRegistrationCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationCategory") && MonthlyRegCategoryList!=null && MonthlyRegCategoryList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyRegCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}MonthlyRegCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyRegistrationPayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% 	if(reportCategory!=null && reportCategory.equals("MonthlyRegistrationPayer") && MonthlyRegPayerList!=null && MonthlyRegPayerList.size()>0){
						int j=1;
						for(int i = 0; i < listSize; i++){ 					    	  
							Object[] b	=	(Object[])MonthlyRegPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
						}MonthlyRegPayerList.clear();
					} %>
							</tr>
					</tbody>
				</table>
				<!--MONTHLY ADMISSIONS-->	
		        
				
				<table id="MonthlyAdmissionPayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionPayer") && MonthlyAdmPayerList!=null && MonthlyAdmPayerList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyAdmPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}MonthlyAdmPayerList.clear();
								   } %>
							</tr>
					</tbody>
			</table>
			<!--MONTHLY FOLLOW UPS-->	
		        
				<table id="MonthlyFollowUpAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpAgeAndGender") && MonthlyFollowAgeGenList!=null && MonthlyFollowAgeGenList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyFollowAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyFollowAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyFollowUpAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpArea") && MonthlyFollowAreaList!=null && MonthlyFollowAreaList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyFollowAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyFollowAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyFollowUpDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpDoctorAndDept") && MonthlyFollowDocDeptList!=null && MonthlyFollowDocDeptList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize;  i++){ 					    	  
						Object[] b	=	(Object[])MonthlyFollowDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyFollowDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyFollowUpCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpCategory") && MonthlyFollowCategoryList!=null && MonthlyFollowCategoryList.size()>0){
		        	int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyFollowCategoryList.get(i); %>
							 <tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}MonthlyFollowCategoryList.clear();
								   } %>
							</tr>
							</tbody>
						</table>
						<table id="MonthlyFollowUpPayerTbl" style="display:none" class="display">
						<thead>
							 <tr>
								 <th>S.No.</th><th>Month & Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("MonthlyFollowUpPayer") && MonthlyFollowPayerList!=null && MonthlyFollowPayerList.size()>0){
							int j=1;
							for(int i = 0; i <listSize; i++){ 					    	  
								Object[] b	=	(Object[])MonthlyFollowPayerList.get(i); %>
											<tr>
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
													<td><%=b[2].toString()%></td>
												<%	}
													else{%>
														<td></td>
												<%	} 
													j++;
												}MonthlyFollowPayerList.clear();
												   } %>
											</tr>
					</tbody>
			</table>
			<!--MONTHLY DISCHARGES-->
		        
				<table id="MonthlyDischargeAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyDischargeAgeAndGender") && MonthlyDisAgeGenList!=null && MonthlyDisAgeGenList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyDisAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyDisAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyDischargeAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyDischargeArea") && MonthlyDisAreaList!=null && MonthlyDisAreaList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyDisAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyDisAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyDischargeDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyDischargeDoctorAndDept") && MonthlyDisDocDeptList!=null && MonthlyDisDocDeptList.size()>0){
		        	 int j=1;
					  for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyDisDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyDisDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyDischargeCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyDischargeCategory") && MonthlyDisCategoryList!=null && MonthlyDisCategoryList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyDisCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								} MonthlyDisCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyDischargePayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Month & Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyDischargePayer") && MonthlyDisPayerList!=null && MonthlyDisPayerList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyDisPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}MonthlyDisPayerList.clear();
								   } %>
							</tr>
					</tbody>
				</table>
				<!--YEARLY REGISTRATIONS-->
		        <table id="YearlyRegistrationAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyRegistrationAgeAndGender") && YearlyRegAgeGenList!=null && YearlyRegAgeGenList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize ;i++){ 					    	  
						Object[] b	=	(Object[])YearlyRegAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyRegAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyRegistrationAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyRegistrationArea") && YearlyRegAreaList!=null && YearlyRegAreaList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyRegAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyRegAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyRegistrationDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyRegistrationDoctorAndDept") && YearlyRegDocDeptList!=null && YearlyRegDocDeptList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyRegDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyRegDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyRegistrationCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyRegistrationCategory") && YearlyRegCategoryList!=null && YearlyRegCategoryList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize;  i++){ 					    	  
						Object[] b	=	(Object[])YearlyRegCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}YearlyRegCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyRegistrationPayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyRegistrationPayer") && YearlyRegPayerList!=null && YearlyRegPayerList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyRegPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}YearlyRegPayerList.clear();
								   } %>
							</tr>
					</tbody>
				</table>
				<!--YEARLY ADMISSIONS-->	
		        
				<table id="YearlyAdmissionAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyAdmissionAgeAndGender") && YearlyAdmAgeGenList!=null && YearlyAdmAgeGenList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize;i++){ 					    	  
						Object[] b	=	(Object[])YearlyAdmAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyAdmAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyAdmissionAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyAdmissionArea") && YearlyAdmAreaList!=null && YearlyAdmAreaList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyAdmAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								} YearlyAdmAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyAdmissionDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyAdmissionDoctorAndDept") && YearlyAdmDocDeptList!=null && YearlyAdmDocDeptList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyAdmDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyAdmDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyAdmissionCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyAdmissionCategory") && YearlyAdmCategoryList!=null && YearlyAdmCategoryList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyAdmCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}YearlyAdmCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyAdmissionPayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyAdmissionPayer") && YearlyAdmPayerList!=null && YearlyAdmPayerList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyAdmPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}YearlyAdmPayerList.clear();
								   } %>
							</tr>
					</tbody>
			</table>
			<!--YEARLY FOLLOW UPS-->	
		        
				<table id="YearlyFollowUpAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyFollowUpAgeAndGender") && YearlyFollowAgeGenList!=null && YearlyFollowAgeGenList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyFollowAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyFollowAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyFollowUpAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyFollowUpArea") && YearlyFollowAreaList!=null && YearlyFollowAreaList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyFollowAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyFollowAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyFollowUpDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyFollowUpDoctorAndDept") && YearlyFollowDocDeptList!=null && YearlyFollowDocDeptList.size()>0){
		        	 int j=1;
					 for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyFollowDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								} YearlyFollowDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyFollowUpCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyFollowUpCategory") && YearlyFollowCategoryList!=null && YearlyFollowCategoryList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyFollowCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								} YearlyFollowCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyFollowUpPayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyFollowUpPayer") && YearlyFollowPayerList!=null && YearlyFollowPayerList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize;  i++){ 					    	  
						Object[] b	=	(Object[])YearlyFollowPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}YearlyFollowPayerList.clear();
								   } %>
							</tr>
					</tbody>
			</table>
			<!--YEARLY DISCHARGES-->
		        
				<table id="YearlyDischargeAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Age</th><th>Gender</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyDischargeAgeAndGender") && YearlyDisAgeGenList!=null && YearlyDisAgeGenList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyDisAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyDisAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyDischargeAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>District</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyDischargeArea") && YearlyDisAreaList!=null && YearlyDisAreaList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyDisAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyDisAreaList.clear();
								   } %>
							</tr>
						</tbody>
					</table>
					<table id="YearlyDischargeDoctorAndDeptTbl" style="display:none" class="display">
					<thead>
						 <tr>
							 <th>S.No.</th><th>Year</th><th>Doctor</th><th>Speciality</th><th>No. of Patients</th>
						</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyDischargeDoctorAndDept") && YearlyDisDocDeptList!=null && YearlyDisDocDeptList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyDisDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}YearlyDisDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyDischargeCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Patient Category</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyDischargeCategory") && YearlyDisCategoryList!=null && YearlyDisCategoryList.size()>0){
		        	int j=1;
					for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyDisCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}YearlyDisCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="YearlyDischargePayerTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Year</th><th>Cash/Credit/Company Name</th><th>No. of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("YearlyDischargePayer") && YearlyDisPayerList!=null && YearlyDisPayerList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])YearlyDisPayerList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									j++;
								}YearlyDisPayerList.clear();
								   } %>
							</tr>
					</tbody>
				</table>
				<table id="patientReferralReportTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>Patient Id</th>
						 <th>Episode Id</th>
						 <th>Patient Name</th>
						 <th>Doctor Name</th>
						 <th>Department</th>
						 <th>Patient Source</th>
						 <th>Source Name</th>
						 <th>Address</th>
						 <th>Email</th>
						 <th>Phone</th>
						 <th>Generated By</th>
						 <th>Generated Time</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("PatientReferralReport") && referralList!=null && referralList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] obj	=	(Object[])referralList.get(i); %>
							<tr>
								<%	 if(obj.length>0 && obj[0]!=null){%>
										<td><%=obj[0]%></td>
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
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>3 && obj[3]!=null){%>
									<td><%=obj[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>4 && obj[4]!=null){%>
									<td><%=obj[4].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){%>
									<td><%=obj[5].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
									<td><%=obj[6].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>7 && obj[7]!=null){%>
									<td><%=obj[7].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>8 && obj[8]!=null){%>
									<td><%=obj[8].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>9 && obj[9]!=null){%>
									<td><%=obj[9].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>10 && obj[10]!=null){%>
									<td><%=obj[10].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}
									if(obj.length>11 && obj[11]!=null){%>
									<td><%=obj[11].toString()%></td>
								<%	}
									else{%>
										<td></td>
					
								<%	}
									j++;
								}referralList.clear();
								   } %>
							</tr>
					</tbody>
				</table>
				<table id="InpatientDueReportTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No.</th><th>Patient ID</th><th>Episode ID</th><th>Patient Name</th><th>Bed No.</th><th>Age</th><th>Gender</th><th>Emergency Contact Name</th><th>Emeregency Contact No.</th><th>Payer Type</th><th>Payer Name</th>
						 <th>Adm. Date</th><th>LOS</th><th>Total Bill</th><th>Amt Paid</th><th>Amt Due</th><th>Last Paid On</th><th>Last Paid Amt</th><th>Doctor</th><th>Speciality</th>
					</tr>
				</thead>
					<tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("InpatientDueReport") && inPatientDueReportList!=null && inPatientDueReportList.size()>0){ 
							for (int i = 0; i <listSize; i++){
								Object[] obj	=	(Object[])inPatientDueReportList.get(i);	%>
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
								<%	}
								if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>10 && obj[10]!=null){%>
										<td><%=sdf.format((Date)obj[10])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}								
								if(obj.length>12 && obj[12]!=null){%>
										<td><%=obj[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>13 && obj[13]!=null){%>
										<td><%=obj[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>15 && obj[15]!=null){%>
										<td><%=obj[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>16 && obj[16]!=null){%>
										<td><%=obj[16].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>17 && obj[17]!=null){%>
										<td><%=obj[17].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>18 && obj[18]!=null){%>
										<td><%=obj[18].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>									
								</tr>
					<% 		}inPatientDueReportList.clear(); 
						} %>
		      </tbody>
					<tfoot><tr bgcolor="#fgdrt">
						<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalAmt"style="font-weight:bold;" align="left"></td><td id="amtPaid"style="font-weight:bold;" align="left"></td><td id="amtDue"style="font-weight:bold;" align="left"></td><td></td><td id="lastAmtPaid"style="font-weight:bold;" align="left"></td><td></td><td></td>
					</tr></tfoot>
		      </table>
				
				
				<table id="ReferralDoctorReportTbl" style="display:none" class="display">

						<thead>
							<tr>
						<th>Row</th><th>Doctor Name/Patient ID</th><th>Patient Name</th><th>Age</th><th>Admit Time</th><th>Patient Type</th><th>Episode Id</th><th>Ward</th><th>Bed No.</th>
						 <th>Admit Doctor</th><th>Payer</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("ReferralDoctorReport") && ReferralDoctorReportList!=null && ReferralDoctorReportList.size()>0){ 
							int size=ReferralDoctorReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])ReferralDoctorReportList.get(i);	
							if(bean!=null &&  bean.length>1 && bean[1]!=null && bean[1].toString().equals("")){%>
								<tr style="background-color:lightblue">
								<td style="background-color:lightblue"><%=i+1%></td>
						<%	}else{%>
								<tr><td><%=i+1%></td>
										<%	}
							if(bean.length>0 && bean[0]!=null){%>
								    <td><%=bean[0]%></td>
									<%}else{%>
										<td></td>	
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%}
							ReferralDoctorReportList.clear();%>
				      <%}%>	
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
							for (int i = 0; i <	listSize1;i++){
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
				
				<table id="MonthlyAdmissionAgeAndGenderTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No</th><th>Month & Year</th><th>Age</th><th>Gender</th><th>No. Of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionAgeAndGender") && MonthlyAdmAgeGenList!=null && MonthlyAdmAgeGenList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyAdmAgeGenList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyAdmAgeGenList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
		       
			   <table id="MonthlyAdmissionAreaTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No</th><th>Month & Year</th><th>District</th><th>No. Of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionArea") && MonthlyAdmAreaList!=null && MonthlyAdmAreaList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyAdmAreaList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyAdmAreaList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyAdmissionCategoryTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No</th><th>Month & Year</th><th>Patient Category</th><th>No. Of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionCategory") && MonthlyAdmCategoryList!=null && MonthlyAdmCategoryList.size()>0){
		        	 int j=1;
					 for(int i = 0; i < listSize; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyAdmCategoryList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 	
									j++;
								}MonthlyAdmCategoryList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
				<table id="MonthlyAdmissionDoctorAndDeptTbl" style="display:none" class="display">
				<thead>
					 <tr>
						 <th>S.No</th><th>Month & Year</th><th>Doctor</th><th>Speciality</th><th>No. Of Patients</th>
					</tr>
				</thead>
				<tbody>
				<% if(reportCategory!=null && reportCategory.equals("MonthlyAdmissionDoctorAndDept") && MonthlyAdmDocDeptList!=null && MonthlyAdmDocDeptList.size()>0){
		        	int j=1;
					for(int i = 0; i <listSize ; i++){ 					    	  
						Object[] b	=	(Object[])MonthlyAdmDocDeptList.get(i); %>
							<tr>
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
									<td><%=b[2].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	} 
									if(b.length>3 && b[3]!=null){%>
									<td><%=b[3].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}	
									j++;
								}MonthlyAdmDocDeptList.clear();
								   } %>
							</tr>
					</tbody>
		        </table>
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
				#CurrentOccupancyReportTbl td, th {
					font-size: 10px;
				}
				#CurrentOccupancyReportTbl111 td, th {
					font-size: 10px;
				}
				#DischargesBetweenAPeriodTbl td, th {
					font-size: 10px;
				}
				#FollowUpsBetweenAPeriodTbl td, th {
					font-size: 10px;
				}
				#AdmissionsBetweenAPeriodTbl td, th {
					font-size: 10px;
				}
				#RegistrationsBetweenAPeriodTbl td, th {
					font-size: 10px;
				}
				#MonthlyRegistrationAgeAndGenderTbl td, th {
					font-size: 10px;
				}
				#MonthlyRegistrationAreaTbl td, th {
					font-size: 10px;
				}
				#MonthlyRegistrationDoctorAndDeptTbl td, th {
					font-size: 10px;
				}
				#MonthlyRegistrationCategoryTbl td, th {
					font-size: 10px;
				}
				#MonthlyRegistrationPayerTbl td, th {
					font-size: 10px;
				}
				#MonthlyAdmissionAgeAndGenderTbl td, th {
					font-size: 10px;
				}
				#MonthlyAdmissionAreaTbl td, th {
					font-size: 10px;
				}
				#MonthlyAdmissionDoctorAndDeptTbl td, th {
					font-size: 10px;
				}
				#MonthlyAdmissionCategoryTbl td, th {
					font-size: 10px;
				}
				#MonthlyAdmissionPayerTbl td, th {
					font-size: 10px;
				}
				#MonthlyDischargeAgeAndGenderTbl td, th {
					font-size: 10px;
				}
				#MonthlyDischargeAreaTbl td, th {
					font-size: 10px;
				}
				#MonthlyDischargeDoctorAndDeptTbl td, th {
					font-size: 10px;
				}
				#MonthlyDischargeCategoryTbl td, th {
					font-size: 10px;
				}
				#MonthlyDischargePayerTbl td, th {
					font-size: 10px;
				}
				#YearlyRegistrationAgeAndGenderTbl td, th {
					font-size: 10px;
				}
				#YearlyRegistrationAreaTbl td, th {
					font-size: 10px;
				}
				#YearlyRegistrationDoctorAndDeptTbl td, th {
					font-size: 10px;
				}
				#YearlyRegistrationCategoryTbl td, th {
					font-size: 10px;
				}
				#YearlyRegistrationPayerTbl td, th {
					font-size: 10px;
				}
				#patientReferralReportTbl td, th {
					font-size: 10px;
				}
				#ReferralDoctorReportTbl td, th {
					font-size: 10px;
				}
			</style>	
		</form>
	</div>
  </div>
  </body>
  