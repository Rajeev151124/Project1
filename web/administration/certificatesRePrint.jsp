<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");%>
<%Date d = new Date();
	String currDate=sdf.format(d);%>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>

	<head>
		<script type="text/javascript">
		$(document).ready(function () {
			myFunction();
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		});
		function mlcTrekcertificatereprint(val) {
				var queryString 	= 	"";	 
				var medicalFitnessId				= 	val;	 
				queryString 		= 	queryString +"medicalFitnessId="+medicalFitnessId;   
				MM_openBrWindow('medicalCertificateForTrekkingPrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
		function mlccertificatereprint(val) {
				var queryString 	= 	"";	 
				var mlcId				= 	val;	 
				queryString 		= 	queryString +"mlcId="+mlcId;   
				MM_openBrWindow('mlcCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			function sickLeaveCertificatePrint(val,val2) {
				var queryString 	= 	"";	 
				var slcId				= 	val;
				var slcItemId				= 	val2;	 
				queryString 		= 	queryString +"slcId="+slcId+"&slcItemId="+slcItemId;   
				MM_openBrWindow('sickLeaveCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			function fitnessCertificatePrint(val) {
				var queryString 	= 	"";	 
				var fitId				= 	val;	 
				queryString 		= 	queryString +"fitnessId="+fitId;   
				MM_openBrWindow('fitnessCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			function studentMedicalCertificatePrint(val) {
				var queryString 	= 	"";	 
				var mcId				= 	val;	 
				queryString 		= 	queryString +"mcId="+mcId;   
				MM_openBrWindow('studentMedicalCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			function deathCertificatePrint(val) {
				var queryString 	= 	"";	 
				var dcId				= 	val;	 
				queryString 		= 	queryString +"dcId="+dcId;   
				MM_openBrWindow('deathCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			function birthCertificatePrint(val){
				var queryString 	= 	"";	 
				var bcId				= 	val;	 
				queryString 		= 	queryString +"bcId="+bcId;   
				MM_openBrWindow('birthCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
	
		$(function() {
			$('#smcFromDate,#slcFromDate,#dFromDate,#mlcFromDate,#mlcTrekFromDate,#fitFromDate,#bcFromDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#smcToDate,#slcToDate,#dToDate,#mlcToDate,#mlcTrekToDate,#fitToDate,#bcToDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			 function validateDateSelection(fromDate, toDate) {
        var currentDate = new Date();
        var fromDateObj = $.datepicker.parseDate('dd/mm/yy', fromDate);
        var toDateObj = $.datepicker.parseDate('dd/mm/yy', toDate);

        if (fromDateObj > currentDate || toDateObj > currentDate) {
            alert("The selected dates should not be greater than the current date.");
            return false;
        }
        return true;
    }
		//$('#slcsearch').live('click', function(event) {
		$("#slcsearch").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("slcFromDate").value;
            var toDate = document.getElementById("slcToDate").value;
           /*  if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                slcgrid();
            } */
			slcgrid();
        }
    });

    //$('#dc').live('click', function(event) {
		$("#dc").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("dFromDate").value;
            var toDate = document.getElementById("dToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                dcgrid();
            } */
			dcgrid();
        }
    });

   // $('#smc').live('click', function(event) {
	   $("#smc").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("smcFromDate").value;
            var toDate = document.getElementById("smcToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                smcgrid();
            } */
			smcgrid();
        }
    });

    //$('#mic').live('click', function(event) {
		$("#mic").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("mlcFromDate").value;
            var toDate = document.getElementById("mlcToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                mlcgrid();
            } */
			mlcgrid();
        }
    });

    //$('#mlcTrek').live('click', function(event) {
		$("#mlcTrek").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("mlcTrekFromDate").value;
            var toDate = document.getElementById("mlcTrekToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                mlcTrekgrid();
            } */
			mlcTrekgrid();
        }
    });

    //$('#fitsearch').live('click', function(event) {
		$("#fitsearch").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("fitFromDate").value;
            var toDate = document.getElementById("fitToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                fitgrid2();
            } */
			fitgrid2();
        }
    });

   // $('#bcsearch').live('click', function(event) {
		$("#bcsearch").click(function() {
        var formStatus = $('#searchForm').validationEngine('validate');
        if (formStatus) {
            var fromDate = document.getElementById("bcFromDate").value;
            var toDate = document.getElementById("bcToDate").value;
            /* if (fromDate > toDate) {
                alert("From Date is prior to To Date");
            } else if (validateDateSelection(fromDate, toDate)) {
                bcgrid2();
            } */
			bcgrid2();
        }
    });
});

			
			/* Ajax Data grid*/
			//studentMedicalCertificate GRID
			function smcgrid(){
				var fromDate=	document.getElementById("smcFromDate").value;
				var toDate	=	document.getElementById("smcToDate").value;
				var oTable = $("#mcId").dataTable();
				oTable.fnDestroy();
				oTable	=	$("#mcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "studentMedicalCertificateAction.do?dispatch=searchstudentMedicalCertificate&fromDateStudentMed="+fromDate+"&toDateStudentMed="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																studentMedicalCertificatePrint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
								
							});
							oTable.fnSetColumnVis( 0, false, false );
							document.getElementById('mcId').style.display="table";
			}
			//sickleavecertificate grid
			function slcgrid(){
		var fromDate=	document.getElementById("slcFromDate").value;
			var toDate	=	document.getElementById("slcToDate").value;
				var oTable1 = $("#slcId").dataTable();
				oTable1.fnDestroy();
				oTable1	=	$("#slcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=searchSickLeaveCertificate&slcFromDate="+fromDate+"&slcToDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt","bVisible": false },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																sickLeaveCertificatePrint(oData[1],oData[14]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "billAmt" ,
                                                  "bVisible": false }
											  ]
								
							});
							oTable1.fnSetColumnVis( 0, false, false );
							document.getElementById('slcId').style.display="table";
							
			
			}
			function fitgrid2(){
				
			var fromDate=	document.getElementById("fitFromDate").value;
			var toDate	=	document.getElementById("fitToDate").value;
			
				 oTable = $("#fitId").dataTable();
				oTable.fnDestroy();
				oTable	=	$("#fitId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "fitnessCertificateAuthorizationAction.do?dispatch=SearchFitnessCertificateApproved&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																fitnessCertificatePrint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
								
							});
							oTable.fnSetColumnVis( 0, false, false );
							document.getElementById('fitId').style.display="table";
			}
			//deathCertificate grid
			function dcgrid(){
			var fromDate=	document.getElementById("dFromDate").value;
				var toDate	=	document.getElementById("dToDate").value;	
			
			var oTable2 = $("#employeeId").dataTable();
				oTable2.fnDestroy();
			
				oTable2	=	$("#employeeId").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "deathCertificateAction.do?dispatch=searchDeathCertificate&fromDateDeath="+fromDate+"&toDateDeath="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
												
																deathCertificatePrint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
												
											  ]
							});
							oTable2.fnSetColumnVis( 0, false, false );
							document.getElementById('employeeId').style.display="table";
			
			}
				//mlccertificate grid
				function mlcgrid(){
					
				var fromDate=	document.getElementById("mlcFromDate").value;
				var toDate	=	document.getElementById("mlcToDate").value;
				var oTable3 = $("#mlcId").dataTable();
				oTable3.fnDestroy();
			
				oTable3	=	$("#mlcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "mLCIntimationCertificateAction.do?dispatch=searchMlcIntimationCertificate&fromDateMlc="+fromDate+"&toDateMlc="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																mlccertificatereprint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
												
											  ]
								
							});
							oTable3.fnSetColumnVis( 0, false, false );
							document.getElementById('mlcId').style.display="table";
			
				}
				
				//mlc Trekking Certificate grid
				function mlcTrekgrid(){
					
				var fromDate=	document.getElementById("mlcTrekFromDate").value;
				var toDate	=	document.getElementById("mlcTrekToDate").value;
				var oTable3 = $("#mlcTrekId").dataTable();
				oTable3.fnDestroy();
			
				oTable3	=	$("#mlcTrekId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "medicalCertificateForTrekkingAction.do?dispatch=searchMedicalTrekkingCertificate&mlcTrekFromDate="+fromDate+"&mlcTrekToDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "doctorName" },
												{ "sName": "generatedBy " },
												{ "sName": "generatedDate" },
												{ "sName": "generatedDate" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																mlcTrekcertificatereprint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
												
											  ]
								
							});
							oTable3.fnSetColumnVis( 0, false, false );
							document.getElementById('mlcTrekId').style.display="table";
			
				}
				function bcgrid2(){
				
			var fromDate=	document.getElementById("bcFromDate").value;
			var toDate	=	document.getElementById("bcToDate").value;
			
				 oTable = $("#bcId").dataTable();
				oTable.fnDestroy();
				oTable	=	$("#bcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "birthCertificateAction.do?dispatch=searchbabyBirthCertificate&bcFromDate="+fromDate+"&bcToDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																birthCertificatePrint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
												
											  ]
								
							});
							oTable.fnSetColumnVis( 0, false, false );
							document.getElementById('bcId').style.display="table";
			}
				
		function myFunction(){
			
			var ctype=document.getElementById('certificateType').value;
			if(ctype=="1"){
				document.getElementById('sickDiv').style.display="block";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('ftDateDiv1').style.display="table";
				$('#slcFromDate').val('<%=currDate%>');
				$('#slcToDate').val('<%=currDate%>');
				slcgrid();
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
			}
			else if(ctype=="2"){
				document.getElementById('deathDiv').style.display="block";
				document.getElementById('ftDateDiv2').style.display="table";
				$('#dFromDate').val('<%=currDate%>');
				$('#dToDate').val('<%=currDate%>');
				dcgrid();
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				
			}
			else if(ctype=="3"){
				document.getElementById('smcDiv').style.display="block";
				document.getElementById('ftDateDiv3').style.display="table";
				$('#smcFromDate').val('<%=currDate%>');
				$('#smcToDate').val('<%=currDate%>');
				smcgrid();
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				
			}
			else if(ctype=="4") {
				document.getElementById('mlcDiv').style.display="block";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="table";
				$('#mlcFromDate').val('<%=currDate%>');
				$('#mlcToDate').val('<%=currDate%>');
				mlcgrid();
				document.getElementById('ftDateDiv5').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				
			}
			else if(ctype=="5") {
				document.getElementById('mlcTrekDiv').style.display="block";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv5').style.display="table";
				$('#mlcTrekFromDate').val('<%=currDate%>');
				$('#mlcTrekToDate').val('<%=currDate%>');
				mlcTrekgrid();
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
			}
			else if(ctype=="6") {
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv6').style.display="table";
				$('#fitFromDate').val('<%=currDate%>');
				$('#fitToDate').val('<%=currDate%>');
				fitgrid2();
				document.getElementById('bcDateDiv7').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="block";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				
			}
			else if(ctype=="7") {
				document.getElementById('bcDiv').style.display="block";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('bcDateDiv7').style.display="table";
				$('#bcFromDate').val('<%=currDate%>');
				$('#bcToDate').val('<%=currDate%>');
				bcgrid2();
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				
			}
			else{
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('bcDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
			}
		}
		
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>CERTIFICATES REPRINT</h3>
				</div>
					<form id="searchForm" name="searchForm" action="" method="post">
						<table>
							<tr>
								<td width="30%">Certificate Type </td>
								<td width="70%">
									<select id="certificateType" onchange="myFunction()">
										<option value="0">SELECT</option>
										<!--	<option value="7">BABY BIRTH CERTIFICATE</option>   -->     
										<option value="2">DEATH CERTIFICATE</option>
										<option value="6">FITNESS CERTIFICATE</option>   
										<option value="5">MEDICAL CERTIFICATE FOR TREKKING</option>  
										<option value="4">MLC INTIMATION CERTIFICATE</option>   
										<option value="1">SICK LEAVE CERTIFICATE</option>  
										<option value="3">STUDENT MEDICAL CERTIFICATE</option>   
									</select>
								</td>
							</tr>
						</table>
						
						<div id="sickDiv" name="sickDiv" style="display">
							<div>
								<table id="ftDateDiv1" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="slcFromDate" name="slcFromDate"   class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
										<td>To Date</td>
										<td><input type="text" id="slcToDate" name="slcToDate"  class="input_field_medium validate[required,custom[custdate],future[#slcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="slcsearch" name="slcsearch" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
						
							<div>
								<table id="slcHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Sick Leave Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="slcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Date</th>
											<th>Patient Name</th>
											<th>Disease</th>
											<th>From</th>
											<th>To</th>
											<th style="display:none;">Resume From</th>
											<th>Doctor Name</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										    <th style="display:none;">Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						
						<div id="deathDiv" name="deathDiv" style="display">
							<div>
								<table id="ftDateDiv2" name="ftDateDiv2" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="dFromDate" name="dFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="dToDate" name="dToDate" class="input_field_medium validate[required,custom[custdate],future[#dFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="dc" name="dc" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="dcHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Death Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="employeeId"  class="display" style="display:none" width="100%">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>IP NO</th>
											<th>Date</th>
											<th>Patient Name</th>
											<th>location</th>
											<th>from</th>
											<th>Ward</th>
											<th>Suffering from</th>
											<th>Expired at</th>
											<th>Expired date</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
							
						<div id="smcDiv" name="smcDiv" style="display">
							<div>
								<table id="ftDateDiv3" name="ftDateDiv3" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="smcFromDate" name="smcFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="smcToDate" name="smcToDate" class="input_field_medium validate[required,custom[custdate],future[#smcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="smc" name="smc" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="smcHead" width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Student Medical Cerficate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="mcId" class="display" style="display:none" width="100%">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Student Name</th>
											<th>Relation Type
											<th>Father Name</th>
											<th>Date Of Birth</th>
											<th>Identification Mark</th>
											<th>Remark</th>
											<th>Remark1</th>
											<th>Hearing ability</th>
											<th>Any other disease or disability</th>
											<th>Blood Group</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						
						<div id="mlcDiv" name="mlcDiv" style="display">
							<div>
								<table id="ftDateDiv4" name="ftDateDiv4" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="mlcFromDate" name="mlcFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="mlcToDate" name="mlcToDate" class="input_field_medium validate[required,custom[custdate],future[#mlcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="mic" name="mic" value="Search" /></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="mlcHead" width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>MLC Intimation Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="mlcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Death Date</th>
											<th>Death Time</th>
											<th>Patient Name</th>
											<th>Age</th>
											<th>Reason</th>
											<th>Refer To</th>
											<th>Disease</th>
											<th>Expired Place</th>
											<th>Expired on</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
							</div>
						</div>
						<!--saisagar code start-->
						<div id="mlcTrekDiv" name="mlcTrekDiv" style="display">
							<div>
								<table id="ftDateDiv5" name="ftDateDiv5" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="mlcTrekFromDate" name="mlcTrekFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="mlcTrekToDate" name="mlcTrekToDate" class="input_field_medium validate[required,custom[custdate],future[#mlcTrekFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="mlcTrek" name="mlcTrek" value="Search" /></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="mlcTrekHead" width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>MLC Intimation Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="mlcTrekId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Patient Name</th>
											<th>Doctor Name</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
							</div>
						</div>
						<div id="fitDiv" name="fitDiv" style="display">
							<div>
								<table id="ftDateDiv6" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="fitFromDate" name="fitFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
										<td>To Date</td>
										<td><input type="text" id="fitToDate" name="fitToDate" class="input_field_medium validate[required,custom[custdate],future[#fitFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="fitsearch" name="fitsearch" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
						
							<div>
								<table id="fitHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>fitness Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="fitId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Patient Name</th>
											<th>Father Name</th>
											<th>AGE</th>
											<th>Purpose of</th>
											<th>Date</th>											
											<th>Medical Officer</th>
											<th>Reg No.</th>											
											<th>Generated By</th>
											<th>Generated Date</th>	
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						<!-- Baby Birth Certificate-->
						<div id="bcDiv" name="bcDiv" style="display">
							<div>
								<table id="bcDateDiv7" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="bcFromDate" name="bcFromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
										<td>To Date</td>
										<td><input type="text" id="bcToDate" name="bcToDate" class="input_field_medium validate[required,custom[custdate],future[#bcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="bcsearch" name="bcsearch" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
						
							<div>
								<table id="bcHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Baby Birth Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="bcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Patient Name</th>
											<th>Father Name</th>
											<th>Delivery Date</th>
											<th>Time of Delivery</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
					</form>
			</div>
		</div>		
	</body>