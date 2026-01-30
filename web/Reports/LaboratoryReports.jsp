<%@ page import="javax.imageio.spi.ServiceRegistry"%>
<%@ page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.HistoReportBean"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<head>
	<script type="text/javascript" src="js/validations.js"></script>
	<script type="text/javascript" src="js/ajax.js"></script>	
	<script type="text/javascript" src="js/pdfmake.js"></script>
	<script type="text/javascript"src="js/vfs_fonts.js"></script>
	<script type="text/javascript"src="js/generic.js"></script>
	<style>.hide{visibility: hidden}</style>
<script>
<%
	TokenProcessor tp		  =	TokenProcessor.getInstance();
	Utility util 			  = Utility.getInstance();
	SimpleDateFormat sdf	  =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	  =	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate  =	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1 =	new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2 =	new SimpleDateFormat("dd-MM-yyyy");
		tp.saveToken(request);
		Integer loginUserId	= 0;
		HttpSession userSession	=	request.getSession(false);
		if(userSession.getAttribute("LoginDetails") != null) {
			userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
			loginUserId = userForm.getUserId();
		}
		   HttpSession	session1   =	request.getSession(false);
		   String userName		   =	session1.getAttribute("LoginUser").toString();
		
	       ArrayList testfrequencyRptList = null;
	       if(request.getAttribute("TestFrequencyReport")!=null){
	    	   testfrequencyRptList = (ArrayList)request.getAttribute("TestFrequencyReport");  
		    }
		   ArrayList testwiseregistrationRptList =null;
	       if(request.getAttribute("TestWiseRegistrationReport")!=null){
	    	   testwiseregistrationRptList = (ArrayList)request.getAttribute("TestWiseRegistrationReport"); 
			}
	       ArrayList repeatTestList = null;
	       if(request.getAttribute("RepeatTestReport")!=null){
	    	   repeatTestList = (ArrayList)request.getAttribute("RepeatTestReport"); 
			}
	      
	       ArrayList testwisesampleCollectionRptList = null;
	       if(request.getAttribute("TestWiseSampleCollectionReport")!=null){
	    	   testwisesampleCollectionRptList = (ArrayList)request.getAttribute("TestWiseSampleCollectionReport"); 
			}
	       ArrayList hastoSampleStatusRpList = null;
	       if(request.getAttribute("HistoSampleStatusReport")!=null){
	    	  	hastoSampleStatusRpList = (ArrayList)request.getAttribute("HistoSampleStatusReport"); 
			}
	       ArrayList list      = null;
	       if(request.getAttribute("PositiveCultureReport")!=null){
				list  = (ArrayList)request.getAttribute("PositiveCultureReport");
		   }
	       ArrayList labSummaryReportList = null;
		   if(request.getAttribute("labSummaryReport")!=null){
			    labSummaryReportList  = (ArrayList)request.getAttribute("labSummaryReport");
		   }
		   ArrayList tatReportList = null;
		   if(request.getAttribute("TATLabReport")!=null){
			    tatReportList  = (ArrayList)request.getAttribute("TATLabReport");
		   }
		   ArrayList labInvestigationReportList = null;
		   if(request.getAttribute("LabInvestigationsScrollReport")!=null){
			    labInvestigationReportList  = (ArrayList)request.getAttribute("LabInvestigationsScrollReport");
		   }
	%>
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
		/* 		$(function() {
					$("#fromTime").timepicker();
					$("#toTime").timepicker({
							onSelect: function(dateText,inst){
								console.log("dateText = "+dateText+"   inst : "+inst);
								var fromTime = $('#fromTime').val();
							//calculateTime();
							}
						});
				}); */
			 function timeSlotForTestReport(reportCategory){
					if(reportCategory=="TestFrequencyReport"){			
	                     $("#testFrequencyTimeSlotLbl").show();				 
						 $("#timeSlotLbl").show();
					 }else{
						  $("#testFrequencyTimeSlotLbl").hide();
						  $("#timeSlotLbl").hide();
			   		}
			  }
			 function MM_openBrWindow(theURL,winName,features) { 	
					targetWin 			= 	window.open(theURL,winName,features);
					if(targetWin != null ) {
						targetWin.focus();
					}	
			  }
			  
			  
			  //hari
			  function exportToExcelFun(val) {
				  var str = '';
				if(val=="HistoSampleStatus"){
					str = 'HISTO SAMPLE STATUS';
						$j('#HistoSampleStatusReport').table2excel({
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
				
				
				if(val=="LabInvestigationsScrollReport"){
					str = 'LAB INVESTIGATIONS SCROLL REPORT';
						$j('#LabInvestigationsScrollReport').table2excel({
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
				
				
				
				if(val=="LabSummaryReport"){
					str = 'LAB SUMMARY REPORT';
						$j('#labSummaryReport').table2excel({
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
				if(val=="PositiveCultureReport"){
					str = 'POSITIVE CULTURE REPORT';
						$j('#PositiveCultureReport').table2excel({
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
				
				if(val=="RepeatTestReport"){
					str = 'REPEAT TEST REPORT';
						$j('#RepeatTestReport').table2excel({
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
				
				
				
				if(val=="TATLabReport"){
					str = 'TAT LAB REPORT';
						$j('#TATLabReport').table2excel({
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
				
				
				if(val=="TestFrequencyReport"){
					str = 'TEST FREQUENCY REPORT';
						$j('#TestfrequencyReport').table2excel({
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
				
				if(val=="TestWiseRegistrationReport"){
					str = 'TEST WISE REGISTRATION REPORT';
						$j('#TestWiseRegistrationReport').table2excel({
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
				
				if(val=="TestWiseSampleCollectionReport"){
					str = 'TEST WISE SAMPLE COLLECTION REPORT';
						$j('#TestWiseSampleCollectionReport').table2excel({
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
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			  
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
						var wind=""; 
						<%	Date fromDate			= null;
							Date toDate				= null;
							String reportCategory	= null;
							String fromTime		    = null;
							String toTime		    = null;
							String slotTime		    = "";
							if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
								fromDate	=	(Date)request.getAttribute("fromDate");%>
								document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
								document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
						<%	}
							if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
								toDate		=	(Date)request.getAttribute("toDate");%>
								document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
								document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
						 <%-- <% }if(request.getAttribute("fromTime")!=null && !request.getAttribute("fromTime").equals("")){
								fromTime	=	(String)request.getAttribute("fromTime");%>
								document.getElementById('fromTime').value='<%=fromTime%>';
								document.getElementById('frTime').value='<%=fromTime%>';
						 <%	}
							if(request.getAttribute("toTime")!=null && !request.getAttribute("toTime").equals("")){
								toTime	=	(String)request.getAttribute("toTime");%>
								document.getElementById('toTime').value='<%=toTime%>';
								document.getElementById('tTime').value='<%=toTime%>';	 --%>		
						<%	}if(request.getAttribute("timeSlot")!=null && !request.getAttribute("timeSlot").equals("")){
								slotTime	=	(String)request.getAttribute("timeSlot");%>
								 document.getElementById('timeSlot').value='<%=slotTime%>';
						 <%	}if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
								reportCategory	=	(String)request.getAttribute("reportCategory");%>
								$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
								document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
						<%	}if(reportCategory!=null && reportCategory.equals("TestFrequencyReport")){%>
						      timeSlotForTestReport('<%=reportCategory%>');
						      TestfrequencyReport();
						     document.getElementById('TestfrequencyReport').style.display = "table";	  
						<%}if(reportCategory!=null && reportCategory.equals("TestWiseRegistrationReport")){%>
						      timeSlotForTestReport();
						      TestwiseregistrationreportTbl();
						      document.getElementById('TestWiseRegistrationReport').style.display = "table";
						<%}if(reportCategory!=null && reportCategory.equals("RepeatTestReport")){%>
					          RepeatTestreportTbl();
				              document.getElementById('RepeatTestReport').style.display = "table";
				        <%}if(reportCategory!=null && reportCategory.equals("TestWiseSampleCollectionReport")){%>
				              TestWiseSampleCollectionreportTbl();
				              document.getElementById('TestWiseSampleCollectionReport').style.display = "table";
				        <%}	if(reportCategory!=null && reportCategory.equals("HistoSampleStatus")){%>
						      HistosamplestatusreportTbl();
						      document.getElementById('HistoSampleStatusReport').style.display = "table"
						<%} if(reportCategory!=null && reportCategory.equals("PositiveCultureReport")){%>
						      PositiveculturereportTbl();
							  document.getElementById('positiveCultureReport').style.display = "table";
					    <%}if(reportCategory!=null && reportCategory.equals("LabSummaryReport")){%>
					          labSummaryReportTbl();
					          document.getElementById('labSummaryReport').style.display = "table";  
						<%}if(reportCategory!=null && reportCategory.equals("TATLabReport")){%>
						      tatReportTbl();
					          document.getElementById('TATLabReport').style.display = "table";  
						<%}if(reportCategory!=null && reportCategory.equals("LabInvestigationsScrollReport")){%>
						      LabInvestigationsScrollReportTbl();
					          document.getElementById('LabInvestigationsScrollReport').style.display = "table";  
						<%}%>
				});	
				var str = '';
				function TestfrequencyReport(){
				str = 'Test Frequency Report';
				$("#pdf").live('click',function()
				{ 
				    generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TestfrequencyReport','<%=userName%>');
				});
				$("#TestfrequencyReport").dataTable( {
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
						"aoColumns": [	
										{"sName" :"S.no" },
										{"sName" :"Episode Type" },
										{ "sName": "Material Desc" },
										{ "sName": "Department" },
										{ "sName": "Serviceoccurence" },
										{ "sName": "Serviceprice" },
										{ "sName": "Costvalue" }
									 ]
					});
				}
				function TestwiseregistrationreportTbl(){
					str = 'Test Wise Registration Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TestWiseRegistrationReport','<%=userName%>');
				});
					$("#TestWiseRegistrationReport").dataTable( {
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
									"aoColumns": [	{ "sName": "generateddate" },
													{ "sName": "patientid" },
													{ "sName": "episodeid" },
													{ "sName": "patientName" },
													{ "sName": "doctor" },
													{ "sName": "serviceid" },
													{ "sName": "servicename" },
													{ "sName": "mobileno" }
												 ]
								});
				}
				function RepeatTestreportTbl(){
					str = 'Repeat Test Report';
					$("#pdf").live('click',function()
					{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#RepeatTestReport','<%=userName%>');
					});
					$("#RepeatTestReport").dataTable( {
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
									"aoColumns": [	{ "sName": "sno" },
													{ "sName": "patientid" },
													{ "sName": "patientName" },
													{ "sName": "episodeid" },
													{ "sName": "orderid" },
													{ "sName": "servicename" },
													{ "sName": "noOftimesretested" },
													{ "sName": "genDate" },
													{ "sName": "reasonforretesting" },
													{ "sName": "suggestedby" }
												 ]
								});
				 }
				 function  TestWiseSampleCollectionreportTbl(){
						str = 'Test Wise Sample Collection Report';
						$("#pdf").live('click',function()
						{
							generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TestWiseSampleCollectionReport','<%=userName%>');
						});
						$("#TestWiseSampleCollectionReport").dataTable( {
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
										"aoColumns": [{ "sName": "Sno" },
													  { "sName": "Mr no" },
													  { "sName": "patientName" },
													  { "sName": "episodeid" },
													  { "sName": "gender" },
													  { "sName": "patientcategory" },
													  { "sName": "department" },
													  { "sName": "episodetype" },
													  { "sName": "ordereddate" },
													  { "sName": "payer" },
													  { "sName": "collecteddate" },
													  { "sName": "service name" },
													  { "sName": "mobile no" },
													 ]
									});
				 }
				 function HistosamplestatusreportTbl() {
						str = 'Histo Sample Status Report';
					$("#pdf").live('click',function()
					{
						generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#HistoSampleStatusReport','<%=userName%>');
					
					});
						$("#HistoSampleStatusReport").dataTable( {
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
										"bJQueryUI": true,	
                                    "aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],										
											"sDom": 'W T<"clear">lfrtip',								
										"sPaginationType": "full_numbers",
										"aoColumns": [	
														{ "sName": "patientName" },
														{ "sName": "patientId" },
														{ "sName": "episodeId" },
														{ "sName": "orderId" },
														{ "sName": "service" },
														{"sName":"Sample Acknowledge Date"},
														{"sName":"Barcode Date"},
														{"sName":"Barcode No"},
														{ "sName": "frozen" },
														{ "sName": "processing" },
														{ "sName": "enbeddingcuttingstaining" },
														{ "sName": "submission" },
														{ "sName": "pathologist" },
														{ "sName": "resubmission" },
														{ "sName": "repathologist" },
														{ "sName": "reportfortying" }
													 ]	 
									});
				 }
				function PositiveculturereportTbl(){
					str = 'positive Culture Report';
						$("#pdf").live('click',function()
							{
								generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#positiveCultureReport','<%=userName%>');
						});
						$("#positiveCultureReport").dataTable( {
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
										"aoColumns": [	{ "sName": "sno" },
														{ "sName": "patientName" },
														{ "sName": "mrNo" },
														{ "sName": "episodeId" },									
														{ "sName": "speciality" },
														{ "sName": "doctor" },
														{ "sName": "ward" },
									                    { "sName": "orderId" },
														{ "sName": "orderDate&Time" },
														{ "sName": "resultEntryDate&Time" },
														{ "sName": "resultAuthorizationDate&Time" },
														{ "sName": "test" },
														{ "sName": "organism" },
														{ "sName": "antibiotics" },
														{ "sName": "results" }
								]
				   });
			    }
			function labSummaryReportTbl(){
			str = 'Lab Summary Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#labSummaryReport','<%=userName%>');
			});
				$("#labSummaryReport").dataTable( {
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
								"aoColumns": [	{ "sName": "S.No"},
												{ "sName": "patient Name"},
												{ "sName": "patient Id"},
												{ "sName": "Episode Id"},
												{ "sName": "Order Id"},
												{ "sName": "OrderBy"},
												{ "sName": "Order DateTime"},
												{ "sName": "Service Name"},
												{ "sName": "Test Panel Desc"},
												{ "sName": "Test Group Desc"},
												{ "sName": "V Test Desc"},
												{ "sName": "CollectedBy"},
												{ "sName": "Collection DateTime"},
												{ "sName": "AcknowledgeBy"},
												{ "sName": "Acknowledge DateTime"},
												{ "sName": "ResultEntryBy"},
												{ "sName": "Result entry DateTime"},
												{ "sName": "AuthorizeBy"},
												{ "sName": "AuthorizeDateTime"},
												{ "sName": "Status"}
												
											 ]
										});
				}
			   function  tatReportTbl(){
					str = 'TAT Lab Report';
					$("#pdf").live('click',function()
					{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATLabReport','<%=userName%>');
					});
					$("#TATLabReport").dataTable( {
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
									"aoColumns": [{ "sName": "Sno" },
									              { "sName": "TestName" },
												  { "sName": "patientid" },
												  { "sName": "patientName" },
												  { "sName": "episodeid" },
												  { "sName": "orderid" },
												  { "sName": "barcodeid" },
												  { "sName": "sampleAckdate&time " },
												  { "sName": "resultEntereddate&time" },
												  { "sName": "resultAuthorizationTime" },
												  { "sName": "tat" },
												  { "sName": "tatdifference" }
												 ]
													 
								});
			   }
			   function LabInvestigationsScrollReportTbl(user) {
					var str = 'Lab Investigations Scroll Report ';
					$("#pdf").live('click',function()
							{
								generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#LabInvestigationsScrollReport','<%=userName%>');
							});
							$("#LabInvestigationsScrollReport").dataTable( {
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
										"sPaginationType" : "full_numbers",
										"aoColumns" : [ {"sName" : "SNo"}, 
										                {"sName" : "Patient Id"},
										                {"sName" : "Patient name"}, 
										                {"sName" : "Age"}, 
										                {"sName" : "Gender"}, 
													    {"sName" : "Episode Id"}, 
										                {"sName" : "Prescribing Doctor Name"}, 
										                {"sName" : "Bill Amount"},
														{"sName" : "Total Amount"},
														{"sName" : "Paid Amount"}, 
										                {"sName" : "Discount Amount"},				
														{"sName" : "Receipt"}, 
														{"sName" : "Bill"}, 
														{"sName" : "Bill Date"}, 
														{"sName" : "User"}, 
										                {"sName" : "Status"} 
										               ]
								/* 	 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay) {
															var row	=	aiDisplay.toString().split(",");
														
															var billAmount	      = 0.00;										
															var totalAmount	      = 0.00;
															var paidAmount	      = 0.00;
															var discountAmount	  = 0.00;
															
															if(row.length>=1 && aiDisplay.toString()!=""){
																for ( var i=0 ; i<row.length; i++ ){	
																	
																	billAmount   	+= aaData[row[i]][7]*1;
																	totalAmount 	+= aaData[row[i]][8]*1;
																	paidAmount 	    += aaData[row[i]][9]*1;
																	discountAmount  += aaData[row[i]][10]*1;
																}
															
															//document.getElementById("billAmount").innerHTML=billAmount.toFixed(2);
															document.getElementById("totalAmount").innerHTML=totalAmount.toFixed(2);
															document.getElementById("paidAmount").innerHTML=paidAmount.toFixed(2);
															document.getElementById("discountAmount").innerHTML=discountAmount.toFixed(2);
																										
														}
													} */
									});
				}
		     function printFile(reportCategory){
					 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					 wind.window.focus();
			}
			function closeWin(){
					if(wind && wind.open() && !wind.closed)wind.close();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Laboratory Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="labReportsAction.do" method="post">		
							<table>
								<tr>
									<td>Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onChange="timeSlotForTestReport(this.value)" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"LabReports");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null && listOfIds.size()>0) {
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
									<td>
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
								<!-- <td id="fromTimeLbl">From Time<span class="mandatory">*</span></td>
									<td><input type="text" id="fromTime" name="fromTime"  style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>  -->
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
								<!-- <td id="toTimeLbl">To Time<span class="mandatory">*</span></td>
									<td><input type="text" id="toTime" name="toTime" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>  -->
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
									<td id="timeSlotLbl" style="display:none">Time Slot<span class="mandatory">*</span></td>
									<td id="testFrequencyTimeSlotLbl" style="display:none">
										<select style="background-color: #ECF6C3;width: 120px;" name="timeSlot" id="timeSlot" class="validate[required]"  >	
											<option value="">Select</option>
											<option value="00:00-01:59">00:00 - 01:59</option>
											<option value="02:00-03:59">02:00 - 03:59</option>
											<option value="04:00-05:59">04:00 - 05:59</option>
											<option value="06:00-07:59">06:00 - 07:59</option>
											<option value="08:00-09:59">08:00 - 09:59</option>
											<option value="10:00-11:59">10:00 - 11:59</option>
											<option value="12:00-13:59">12:00 - 13:59</option>
											<option value="14:00-15:59">14:00 - 15:59</option>
											<option value="16:00-17:59">16:00 - 17:59</option>
											<option value="18:00-19:59">18:00 - 19:59</option>
											<option value="20:00-21:59">20:00 - 21:59</option>
											<option value="22:00-23:59">22:00 - 23:59</option>
									</select>
									</td>
								</tr>
								</table>
								<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printLABReports')" />
			<!-- 				<input type="button" id="printReport" name="printReport" value="Print" onclick="printReports()" /> -->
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
			          <table id="TestfrequencyReport" style="display:none" class="display">
						  <thead>
							<tr>
								<th>S.no</th>
								<th>Episode Type</th>
								<th>Material Desc</th>
								<th>Department</th>
								<th>Service Price</th>
								<th>Service Occurence</th>
								<th>Cost Value</th>
							</tr>
						  </thead>
					      <tbody>
					      <%if(reportCategory!=null && reportCategory.equals("TestFrequencyReport") && testfrequencyRptList!=null && testfrequencyRptList.size()>0){
								int size=testfrequencyRptList.size();
								for(int i = 0; i <size; i++){ 					    	  
									Object[] obj	=	(Object[])testfrequencyRptList.get(i);	%>
                                	<tr>
										<% if(obj!=null){%>
                                         	<td><%=i+1%></td>
										<%	}else{%>
	                                        <td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>
                                        	<td ><%=obj[0].toString() %></td>
										<%}else{ %>
											<td></td>
										<%}if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>2 && obj[2]!=null){%>
											<td ><%=obj[2].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString() %></td>
										<%}else{%>
											<td></td>
										<%}%>
										</tr>
							  <%}testfrequencyRptList.clear();
							}%>
					</table>
					<table id="TestWiseRegistrationReport" style="display:none" class="display">
						<thead>
							<tr>
							  <th>Generated date</th>
								<th>Patient ID</th>
								<th>Episode ID</th>
								<th>Patient Name</th>
								<th>Doctor Name</th>
								<th>Service id</th>	
								<th>Service Name</th>
								<th>Mobile no</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("TestWiseRegistrationReport") && testwiseregistrationRptList!=null && testwiseregistrationRptList.size()>0){
								int size=testwiseregistrationRptList.size();
								for(int i = 0; i <size;i++){ 					    	  
									Object[] obj	=	(Object[])testwiseregistrationRptList.get(i);	%>
									<tr>
									<% if(obj.length>0 && obj[0]!=null){%>						
											<td ><%=obj[0].toString() %></td>
										<%}else{ %>
											<td></td>
										<%}if(obj.length>1 && obj[1]!=null){%>								                        												
											<td><%=obj[1].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>2 && obj[2]!=null){%>
											<td ><%=obj[2].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString() %></td>
										<%}else{%>
											<td></td>
										<%}%>
									</tr>
							  <%}testwiseregistrationRptList.clear();
							}%>
					</table>
				<table id="RepeatTestReport" style="display:none" class="display">
						<thead>
							<tr>
							    <th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Episode Id</th>
								<th>Order id</th>	
								<th>Service Name</th>
								<th>No.Of times Retested</th>
								<th>GeneratedDate and Time</th>
								<th>Reason for Retesting</th>
								<th>Suggested By</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("RepeatTestReport") && repeatTestList!=null && repeatTestList.size()>0){
								int m	=	0;
								int size=repeatTestList.size();
								for(int i = 0; i <size;i++){ 
									Object[] obj	=	(Object[])repeatTestList.get(i);%>
									<tr>
									 <%	if(obj!=null){%>
											<td align="center"><%=m+1%></td> 
									 <%}if(obj.length>0 && obj[0]!=null){%>						
											<td ><%=obj[0].toString() %></td>
									<%}else{%>
											<td></td>
									<%}
									  String patientName	=	"";
									  if(obj.length>1 && obj[1]!=null){
											patientName =  obj[1].toString();
									   }
									  if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName + " "+ obj[2].toString();
									  }%>
									   <td><%=patientName%></td>
									<%if(obj.length>3 && obj[3]!=null){%>
										<td><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>5 && obj[5]!=null){%>
										<td><%=obj[5].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>6 && obj[6]!=null){%>
										<td align="center"><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>7 && obj[7]!=null){%>
										<td><%=sdfDate1.format((Date)obj[7]) %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString() %></td>
									<%}else{%>
										<td></td>
									<%}%>
									</tr>
							  <%m++;}repeatTestList.clear();
							}%>
					</table>
					<table id="TestWiseSampleCollectionReport" style="display:none" class="display">
						<thead>
							<tr>
							    <th>S No </th>
							    <th>MR No</th>
							    <th>Patient Name</th>
								<th>Episode ID</th>
								<th>Gender</th>
								<th>Patient Category</th>	
								<th>Department</th>
								<th>Episode Type</th>
								<th>Ordered Date</th>
								<th>Payer</th>
								<th>Collected Date</th>
								<th>Service Name</th>
								<th>Mobile No</th>
							</tr>
						</thead>
						<tbody>
						 <% 
							if(reportCategory!=null && reportCategory.equals("TestWiseSampleCollectionReport") && testwisesampleCollectionRptList!=null && testwisesampleCollectionRptList.size()>0){
								int m	  =	0;
								int size  =testwisesampleCollectionRptList.size();
								for(int i = 0; i <size;i++){
									Object[] obj	=	(Object[])testwisesampleCollectionRptList.get(i);	%>
									<tr>
									    <%if(obj!=null){%>
									       <td align="center"><%=m+1%></td> 
									    <%}if(obj.length>0 && obj[0]!=null){%>						
											<td ><%=obj[0].toString() %></td>
										<%}else{ %>
											<td></td>
										<%}String patientName	=	"";
										  if(obj.length>1 && obj[1]!=null){
												patientName =  obj[1].toString();
										   }
										  if(obj.length>2 && obj[2]!=null){
												patientName	=	patientName + " "+ obj[2].toString();
										  }%>
											<td><%=patientName%></td>
										<%if(obj.length>3 && obj[3]!=null){%>								                        												
											<td><%=obj[3].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[6].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>8 && obj[8]!=null){%>
											<td><%=sdfDate1.format((Date)obj[8])%></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString() %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>10 && obj[10]!=null){%>
											<td><%=sdfDate1.format((Date)obj[10]) %></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
										<%}else{%>
											<td></td>
										<%}%>
										</tr>
							    <%m++;}testwisesampleCollectionRptList.clear();
							}%>
					</table>
				 <!--  Histo sample status  --> 
				<table id="HistoSampleStatusReport" style="display:none" class="display">
					<thead>
							<tr>					
							    <th>Patient Name</th>
								<th>Patient ID</th>
								<th>Episode ID</th>
								<th>Order Id</th>
								<th>Service</th>
								<th>Sample Acknowledge Date</th>
								<th>Barcode Date</th>
								<th>Barcode No</th>
								<th>Frozen Date</th>
								<th>Processing Date</th>
								<th>Enbedding/Cutting/Staining</th>
								<th>Submission Date</th>
								<th>Pathologist(Submission)</th>
								<th>Re-Submission Date</th>
								<th>Pathologist</th>
								<th>Report for Typing</th>	
							</tr>
					</thead>
					<tbody>
					   <% if(reportCategory!=null && reportCategory.equals("HistoSampleStatus") && hastoSampleStatusRpList!=null && hastoSampleStatusRpList.size()>0){
							int size=hastoSampleStatusRpList.size();
								for(int i = 0; i <size;i++){ 	
									HistoReportBean	 obj	=	(HistoReportBean)hastoSampleStatusRpList.get(i);%>
									<tr>
										<%if(obj.getPatientName()!=null && !obj.getPatientName().equals("")){%>
										<td><%=obj.getPatientName()%></td>
							          	<%  }else{%>
										<td></td>									
							         	<%  }if(obj.getPatientID()!=null && !obj.getPatientID().equals("")){%>
						         		<td><%=obj.getPatientID()%></td>
					                  	<%  }else{%>
										<td></td>	
										<%}if(obj.getEpisodeID()!=null && !obj.getEpisodeID().equals("")){%>
										<td><%=obj.getEpisodeID()%></td>
										<%  }else{%>
												<td></td>	
										<%}if(obj.getOrderID()!=null && !obj.getOrderID().equals("")){%>
										<td><%=obj.getOrderID()%></td>
										<%  }else{%>
												<td></td>	
										<%}if(obj.getSerivceName()!=null && !obj.getSerivceName().equals("")){%>
										<td><%=obj.getSerivceName()%></td>
										<%  }else{%>
												<td></td>	
										<%}if(obj.getSampleAckDateTime()!=null && !obj.getSampleAckDateTime().equals("")){%>
										<td><%=obj.getSampleAckDateTime()%></td>
										<%  }else{%>
												<td></td>	
										<%}if(obj.getBarcodeDateTime()!=null && !obj.getBarcodeDateTime().equals("")){%>
										<td><%=obj.getBarcodeDateTime()%></td>
										<%  }else{%>
												<td></td>	
									    <%}if(obj.getBarcodeNo()!=null && !obj.getBarcodeNo().equals("")){%>
										<td><%=obj.getBarcodeNo().replace(","," ")%></td>
										<%  }else{%>
												<td></td>									    
									    <%}if(obj.getFrozen()!=null && !obj.getFrozen().equals("")){%>
										<td><%=obj.getFrozen()%></td>
										<%  }else{%>
												<td></td>	
									    <%}if(obj.getProcessing()!=null && !obj.getProcessing().equals("")){%>
										<td><%=obj.getProcessing()%></td>
										<%  }else{%>
												<td></td>	
									    <%}if(obj.getEmbeddingCuttingStaging()!=null && !obj.getEmbeddingCuttingStaging().equals("")){%>
										<td><%=obj.getEmbeddingCuttingStaging()%></td>
										<%  }else{%>
												<td></td>	
									    <%} if(obj.getSubmission()!=null && !obj.getSubmission().equals("")){%>
										<td><%=obj.getSubmission()%></td>
										<%  }else{%>
												<td></td>	
									    <%}if(obj.getPathologist()!=null && !obj.getPathologist().equals("")){%>
										<td><%=obj.getPathologist()%></td>
										<%  }else{%>
												<td></td>	
									    <%}if(obj.getReSubmission()!=null && !obj.getReSubmission().equals("")){%>
										<td><%=obj.getReSubmission()%></td>
										<%  }else{%>
												<td></td>	
										<%}if(obj.getRePathologist()!=null && !obj.getRePathologist().equals("")){%>
										<td><%=obj.getRePathologist()%></td>
										<%  }else{%>
										<td></td>	
										<%}if(obj.getReportForTyping()!=null && !obj.getReportForTyping().equals("")){
											String date=obj.getReportForTyping();%>										  
										<td><%=obj.getReportForTyping()%></td>
										<%  }else{%>
												<td></td>											
						            <%}%>
							</tr>
							<%}hastoSampleStatusRpList.clear(); 
							}%>
						</tbody>	
					</table>
				<!-- End of design of Histo sample status -->	
				
			<!-- *** Added by Sunayana Mehar ***-->
				<table id="positiveCultureReport" style="display:none" class="display">
					<thead>
						<tr>
						    <th>S.No</th>
							<th>Patient Id</th>
							<th>Patient Name</th>
							<th>Episode Id</th>
							<th>Speciality</th>	
							<th>Doctor</th>
							<th>Ward</th>
							<th>Order Id</th>
							<th>Order Date and Time</th>
							<th>Result Entry Date and Time</th>
							<th>Result Authorization Date and Time</th>
							<th>Test</th>
							<th>Organism</th>
							<th>Antibiotic's</th>
							<th>Results</th>
						</tr>
					</thead>
					<tbody>
						<% if(reportCategory!=null && reportCategory.equals("PositiveCultureReport") && list!=null && list.size()>0){
								int m	=	0;
								String pname     = "";
								String pid       = "";
								String epid      = "";
								String sp        = "";
								String war       = "";
								String orId      = "";
								String doc       = "";
								String dt        = "";
								String resid     = "";
								String ordate    =  "";
								String redate  = "";
								String radate  = "";
								String test  = "";
								String org = "";
								int size=list.size();
								for(int i = 0; i < size; i++){ 					    	  
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<% String resultId = "";
									   if(obj!=null){%>
											<td align="center"><%=m+1%></td> 
								    <%	resultId = obj[14].toString(); } 
								        String patientId="";
								        if(obj.length>1 && obj[1]!=null){
									     patientId = obj[1].toString();
									    }
                                        if(pid.equals("")){
										   pid = patientId; %>
										   <td><%=pid%></td>
									<% }else if(!pid.equals("") && !resid.equals(resultId)){ 
									       pid = patientId;%>
										  <td><%=pid%></td> 
									<%  }else{%>
										<td></td>
									<% 	}
									   if(resid.equals("")){
										  resid = resultId;
									   }
									   String patientName	=	"";
									   if(obj.length>0 && obj[0]!=null){
										   patientName =  obj[0].toString();
									   }
									   if(pname.equals("")){
										  pname = patientName; %>
										<td><%=pname%></td>  
									<%	}else if(!pname.equals("") && !resid.equals(resultId)){
											  pname = patientName; %>
											 <td><%=pname%></td> 
									<%	 }else{ %>
											  <td></td>
									
									<% }
										 String episodeId="";
										 if(obj.length>2 && obj[2]!=null){
											episodeId=obj[2].toString();
										  }
										 if(epid.equals("")){
											epid = episodeId; %> 
											<td><%=epid%></td>
									<% }else if(!epid.equals("") && !resid.equals(resultId)){
											epid = episodeId; %>
											<td><%=epid%></td>
									<%}else{%>
											<td></td>
									<%}String speciality = "";
										if(obj.length>3 && obj[3]!=null){
											speciality=obj[3].toString();
										}
										if(sp.equals("")){
											  sp= speciality;%>
											  <td><%=sp%></td>
									<%}else if(!sp.equals("") && !resid.equals(resultId)){
											sp= speciality; %>
											<td><%=sp%></td>
									<%}else{%>
											<td></td>
									<%}String doctor = "";
										if(obj.length>4 && obj[4]!=null){
											doctor=obj[4].toString();
										}
										if(doc.equals("")){
											  doc= doctor; %>
											  <td><%=doc%></td>
									<%}else if (!doc.equals("") && !resid.equals(resultId)){
											doc= doctor; %>
											<td><%=doc%></td>
									<%}else{%>
											<td></td>
									<%}String ward = "";
										if(obj.length>5 && obj[5]!=null){
											ward=obj[5].toString();
										}
										if(war.equals("")){
											  war= ward; %>
											  <td><%=war%></td>
									<%}else if(!war.equals("") && !resid.equals(resultId)){
											war= ward; %>
											<td><%=war%></td>
									<%}else{%>
											<td></td>
									<%} String orderId = "";
										if(obj.length>6 && obj[6]!=null){
											orderId=obj[6].toString();
										}
										if(orId.equals("")){
											  orId= orderId; %>
											  <td><%=orId%></td>
									<%}else if(!orId.equals("") && !resid.equals(resultId)){
											orId= orderId; %>
											<td><%=orId%></td>
									<%}else{%>
											<td></td>
									<%} String orderDate = "";
										if(obj.length>7 && obj[7]!=null){
										   orderDate=sdfDate1.format((Date)obj[7]);
										}
										if(ordate.equals("")){
											  ordate= orderDate; %>
											  <td><%=ordate%></td>
									<%}else if(!resid.equals(resultId)){%>
											<td><%=orderDate%></td>
									<%}else{%>
											<td></td>
									<%}String resultdate = "";
									   if(obj.length>8 && obj[8]!=null){
										   resultdate=sdfDate1.format((Date)obj[8]);
										}
										if(redate.equals("")){
											  redate= resultdate; %>
											  <td><%=resultdate%></td>
								    <%}else if(!resid.equals(resultId)){%>
											<td><%=resultdate%></td>
									<%}else{%>
											<td></td>
									<%}String authrdate = "";
										if(obj.length>9 && obj[9]!=null){
										   authrdate=sdfDate1.format((Date)obj[9]);
										}
										if(radate.equals("")){
											  radate= resultdate; %>
											  <td><%=authrdate%></td>
									<%}else if(!resid.equals(resultId)){%>
											<td><%=authrdate%></td>
									<%}else{%>
											<td></td>
									<%}String service = "";
										if(obj.length>10 && obj[10]!=null){
										   service=obj[10].toString();
										}
										if(test.equals("")){
											  test= service; %>
											  <td><%=service%></td>
									<%}else if(!resid.equals(resultId)){%>
											<td><%=service%></td>
									<%}else{%>
											<td></td>
									<%}String Organisam = "";
										 if(obj.length>11 && obj[11]!=null){
										   Organisam=obj[11].toString();
										}if(org.equals("")){
											  org= Organisam; %>
											  <td><%=Organisam%></td>
									<%}else if(resid.equals(resultId) && !org.equals(Organisam)){
									          org= Organisam; %>
											<td><%=Organisam%></td>
									<%}else if(!resid.equals(resultId)){
											  org= Organisam; %>
											<td><%=Organisam%></td>
									<%  }else{%>
											<td></td>
									<%}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString() %></td>
									<%}else{%>
											<td></td>
									<%}String oresult = "";
										 if(obj.length>13 && obj[13]!=null){
											  oresult = obj[13].toString();
										 if(oresult.equalsIgnoreCase("S")){
												  oresult = "Sensitive";
										 }else if(oresult.equalsIgnoreCase("MS")){
												  oresult = "Moderately Sensitive";
										 }else if(oresult.equalsIgnoreCase("R")){
												  oresult = "Resistant";
										 } %>
											  <td><%=oresult%></td>
									<%  }else{%>
											<td></td>
									<%}%>
									</tr>
							        <% m++;
									if(!resid.equals("") && !resid.equals(resultId)){
											   resid = resultId ;
									}
							    }list.clear();
							}%>
					</tbody>
				</table>
				<table id="labSummaryReport" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>S.No</th>
							<th>Patient Name</th>
							<th>Patient Id</th>
		                    <th>Episode Id</th>
		                    <th>Order Id</th>
							<th>Order By</th>
		                    <th>Order DateTime</th>
		                    <th>Service</th>
		                    <th>Test Panel</th>
		                    <th>Test Group</th>
		                    <th>Test</th>
							<th>Collected By</th>
							<th>Collection Date</th>
							<th>Acknowledge By</th>	
							<th>Acknowledge Date</th>	
							<th>Result Entry By</th>
							<th>Result Entry Date</th>
							<th>Authorized By</th>
							<th>Authorized Date</th>
							<th>Status</th>
		                </tr>
		            </thead>
		         	<tbody>
					 <%if(reportCategory!=null && reportCategory.equals("LabSummaryReport") && labSummaryReportList!=null && labSummaryReportList.size()>0){
						int size=labSummaryReportList.size();
							for(int i = 0; i < size; i++){ 					    	  
								Object[] obj	=	(Object[])labSummaryReportList.get(i);	%>
								<tr>
									<% if(obj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
									<%}if(obj.length>0 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>1 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>2 && obj[2]!=null){%>
										<td ><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>3 && obj[3]!=null){%> 
										<td><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>5 && obj[5]!=null){%>
										<td><%=sdfDate1.format((Date)obj[5]) %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>11 && obj[11]!=null){%>
										<td><%=sdfDate1.format((Date)obj[11]) %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>12 && obj[12]!=null){%>
										<td><%=obj[12].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>13 && obj[13]!=null){%>
										<td><%=sdfDate1.format((Date)obj[13]) %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>15 && obj[15]!=null){%>
										<td><%=sdfDate1.format((Date)obj[15]) %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>16 && obj[16]!=null){%>
										<td><%=obj[16].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>17 && obj[17]!=null){%>
										<td><%=sdfDate1.format((Date)obj[17])%></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>18 && obj[18]!=null){%>
										<td><%=obj[18].toString() %></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}labSummaryReportList.clear();
		                }%>
						</tbody>
		        </table>
		        <table id="TATLabReport" style="display:none" class="display">
						<thead>
							<tr>
							    <th>S No </th>
							    <th>Test Name</th>
							    <th>Patient Id</th>
							    <th>Patient Name</th>
								<th>Episode ID</th>
								<th>Order Id</th>
								<th>Barcode Id</th>	
								<th>SampleAck Date and Time</th>
								<th>Result Entered Date and Time</th>
								<th>Result Authorization Time</th>
								<th>TAT</th>
								<th>TAT Difference(Minutes)</th>
							</tr>
						</thead>
						<tbody>
						 <% 
							if(reportCategory!=null && reportCategory.equals("TATLabReport") && tatReportList!=null && tatReportList.size()>0){
								int m	 =	0;
								int size =  tatReportList.size(); 
								for(int i = 0; i <size;i++){
									Object[] obj	=	(Object[])tatReportList.get(i);	%>
									<tr>
									    <%if(obj!=null){%>
									       <td align="center"><%=m+1%></td> 
										    <%if(obj.length>0 && obj[0]!=null){%>						
												<td ><%=obj[0].toString() %></td>
											<%}else{ %>
												<td></td>
											<%}if(obj.length>1 && obj[1]!=null){%>						
											     <td ><%=obj[1].toString() %></td>
										    <%}else{ %>
											     <td></td>
											<%}if(obj.length>2 && obj[2]!=null){%>						
											     <td ><%=obj[2].toString() %></td>
										    <%}else{ %>
											     <td></td>
											<%}if(obj.length>3 && obj[3]!=null){%>								                        												
												<td><%=obj[3].toString() %></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>4 && obj[4]!=null){%>
												<td><%=obj[4].toString() %></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>5 && obj[5]!=null){%>
												<td><%=obj[5].toString() %></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>7 && obj[7]!=null){%>
												<td><%=sdfDate1.format((Date)obj[7])%></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>9 && obj[9]!=null){%>
												<td><%=sdfDate1.format((Date)obj[9])%></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>9 && obj[9]!=null){%>
												<td><%=sdfDate1.format((Date)obj[9]) %></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>10 && obj[10]!=null){%>
												<td><%=obj[10].toString()%></td>
											<%}else{%>
												<td></td>
											<%}if(obj.length>11 && obj[11]!=null){%>
												<td><%=obj[11].toString()%></td>
											<%}else{%>
												<td></td>
											<%}
										 }%>
									</tr>
							    <%m++;
							    }tatReportList.clear();
							}%>
					</table>
				<table id="LabInvestigationsScrollReport" style="display:none" class="display">
				<thead>	
				    <tr>
			            <th>S No</th> 
			            <th>Patient Id</th>
			            <th>Patient Name</th>
			            <th>Age</th> 
			            <th>Gender</th> 
			            <th>Episode Id </th>
			            <th>Prescribing Doctor Name</th>
			            <th>Bill Amount(Rs)</th>
			            <th>Total Amount(Rs)</th> 
		                <th>Paid Amount(Rs)</th>
		                <th>Discount Amount(Rs)</th>
		                <th>Receipt Id</th>
		                <th>Bill No</th>
		                <th>Bill Date</th>
		                <th>User</th>
		                <th>Status</th>
			       </tr>
			   </thead>
			   <tbody>
					<% if(reportCategory!=null && reportCategory.equals("LabInvestigationsScrollReport") && labInvestigationReportList!=null && labInvestigationReportList.size()>0){ 
					    int size=labInvestigationReportList.size();
							for (int i = 0; i<size; i++){
								Object[] obj	=	(Object[])labInvestigationReportList.get(i); %> <tr>
								<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%> <td></td>
								<%	}if(obj.length>0 && obj[0]!=null){%>
									   <td><%=obj[0].toString()%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>2 && obj[2]!=null){%>
										<td><%=obj[2]%></td>
								<%	}else{%><td></td>
								<%	} String	genderAge	=	"";
									 if(obj.length>3 && obj[3]!=null){
										if(obj[3].toString().equals("Male")){
											genderAge	=	"M";
										}else if(obj[3].toString().equals("Female")){
											genderAge	=	"F"; }%>
										<td><%=genderAge%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4]%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										<td><%=obj[5]%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6]%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7]%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>8 && obj[8]!=null){ %>
										<td><%=obj[8]%></td>
								<%	}else{%><td></td>
								<%	}if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9]%></td>
								<%	}else{%><td></td>
						        <%	}if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10]%></td>
								<%	}else{%><td></td>
						        <%	} if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11]%></td>
								<%	}else{%><td></td>
						        <%	} if(obj.length>12 && obj[12]!=null){%>
										<td><%=sdfDate2.format(obj[12])%></td>
								<%	}else{%><td></td>
						        <%	}if(obj.length>13 && obj[13]!=null){%>
										<td><%=obj[13]%></td>
								<%	}else{%><td></td>
						        <%	} if(obj.length>14 && obj[14]!=null){%>
										<td><%=obj[14]%></td>
								<%	}else{%><td></td>
						        <%	} %> 								
					  	</tr>   <%	}labInvestigationReportList.clear(); %>
						<% }%>
					</tbody>
						<!--  <tfoot><tr bgcolor="#fgdrt"><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>GrandTotal</b></td>
								<td></td>
								<td align="left" id="totalAmount" style="font-weight:bold;"></td>
								<td align="left" id="paidAmount" style="font-weight:bold;"></td>
								<td align="left" id="discountAmount" style="font-weight:bold;"></td><td></td><td></td><td></td><td></td><td></td></tr></tfoot> -->
				</table>
		    </div>
			<style type="text/css">
				#TestfrequencyReport td, th {
					font-size: 10px;
				}
				#TestWiseRegistrationReport td, th {
					font-size: 10px;
				}
				#RepeatTestReport td, th {
					font-size: 10px;
				}	
                #TestWiseSampleCollectionReport td, th {
                	font-size: 10px;
				}
				#HistoSampleStatusReport td, th {
					font-size: 10px;
				}	
				#positiveCultureReportTbl td, th {
					font-size: 10px;
				}
				#labSummaryReport td, th {
					font-size: 10px;
				}
				#TATLabReport td, th {
					font-size: 10px;
				}
				#LabInvestigationsScrollReport td, th {
				    font-size: 10px;
				}
			</style>	
		</form>
	</div>
  </div>