			var str = '';
			function PatientCountRptTbl(user){
			str = 'Patient Count Report';
			$("#pdf").click(function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientCountRptTbl',user);
			});
				$("#PatientCountRptTbl").dataTable( {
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
					"sDom": 'T<"clear">lfrtip',
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "", bSortable:false   },
									{ "sName": "SNo" ,bSortable:false },																	
									{ "sName": "0-10" ,bSortable:false },																								
									{ "sName": "10-20",bSortable:false  },	
									{ "sName": "20-30",bSortable:false },
									{ "sName": "30-40",bSortable:false },
									{ "sName": "40-50",bSortable:false },
									{ "sName": "50-60",bSortable:false },
									{ "sName": "60-70",bSortable:false },
									{ "sName": "70-80",bSortable:false },
									{ "sName": "80-90",bSortable:false },
									{ "sName": "90-100",bSortable:false },
									{ "sName": "100 Above"}
								 ]
				});
			}
			
			function ProcedureEncounterReportTbl(user){
				str = 'Procedure Encounter Report';
			$("#pdf").click(function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#procEncntrReprtTbl',user);
			});
			var table = $("#procEncntrReprtTbl").dataTable({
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
								"aoColumns": [	{ "sName": "SNo" },	
												{ "sName": "patient_name" },								
												{ "sName": "patient_id" },																								
												{ "sName": "Gender" },	
												{ "sName": "Age" },
												{ "sName": "episode_id" },
												{ "sName": "Doctor Name" },
												{ "sName": "Procedure Type" }
											 ] 
				});
			}
			
			function PatientCategoryReport(user){
				str = 'Patient Category Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientCategoryReport',user);
				});
				$("#PatientCategoryReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "Date" },
												{ "sName": "mobile" },
												{ "sName": "Gender" },
												{ "sName": "age" ,"bSortable": false},
												{ "sName": "email_id","bSortable": false },
												{ "sName": "patient_category"},
												{ "sName": "corporate"},												
											 ]
				});
			}
			
			function PatientSourceReport(user){
				str = 'Patient Source Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientSourceReport',user);
			});
				$("#PatientSourceReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "Date" },
												{ "sName": "mobile" },
												{ "sName": "email_id","bSortable": false },
												{ "sName": "Gender" },
												{ "sName": "age" ,"bSortable": false},
												{ "sName": "nationality"},
												{ "sName": "patient_source"},
												{ "sName": "free_text"}
											]
							});
			}
			
			function PatientDataBase(user){
				str = 'Patient Database';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientDataBase',user);
			});
				$("#PatientDataBase").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "Date" },
												{ "sName": "mobile" },
												{ "sName": "email_id"},
												{ "sName": "Occupation" },
												{ "sName": "Language" },
												{ "sName": "town_city"},
												{ "sName": "nationality"},
												{ "sName": "age_range" },
												{ "sName": "gender" }
											 ]
							});
			}
			
			function UnassignedPatients(user){
				str = 'Unassigned Patients';
			$("#pdf").live('click',function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#UnassignedPatients',user);
			});
				$("#UnassignedPatients").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "EpisodeID"},
												{ "sName": "Date" },
												{ "sName": "Unassigned - Remarks" },
												{ "sName": "Referredto_PractitionerName"},
												{ "sName": "Speciality" }											
											]
							});
			}
			
			function ExternalReferralsReport(user){
				str = 'External Referrals Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ExternalReferralsReport',user);
			});
				$("#ExternalReferralsReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "EpisodeID"},
												{ "sName": "Date" },
												{ "sName": "ReferredBy_ExternalSource"},
												{ "sName": "Referred_To"},
												{ "sName": "Speciality" }
												
											 ]
							});
			}
			
			function TatRegistrationDesk(user){
				str = 'Tat Registration Desk';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TatRegistrationDesk',user);
				});
				$("#TatRegistrationDesk").dataTable( {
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
					"aoColumns": [	{ "sName": "SNo" },
									{ "sName": "patient_id" },
									{ "sName": "patient_name" },
									{ "sName": "Date" },
									{ "sName": "Registration_Time_in" },
									{ "sName": "Registration_Time_out" },
									{ "sName": "net time" },
									{ "sName": "Genereted By" }
								 ]
				});
			}
			
			function PatientHistoryReport(user){
				str = 'Patient History Report';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientHistoryReport',user);
				});
				$("#PatientHistoryReport").dataTable( {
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
					"aoColumns": [	{ "sName": "S.No" },
									{ "sName": "patient_id" },
									{ "sName": "patient_name" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "mobile" },
									{ "sName": "previous_encounters" },
									{ "sName": "Date" }
								 ]
				});
			}
			
			function EveningClinicsReport(user){
			str = 'Evening Clinics Report';
			$("#pdf").live('click',function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#EveningClinicsReport',user);
			});
				$("#EveningClinicsReport").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [{
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value,
							"bShowAll" : false
						}]
					},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "Date & Time" },
												{ "sName": "gender" },
												{ "sName": "age" },
												{ "sName": "speciality" },
												{ "sName": "practitioner" }
											 ]
							});
			}
			
			function TrendAnalysisReport(user){
			str = 'Trend Analysis Report';
			$("#pdf").live('click',function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TrendAnalysisReport',user);
			});
				$("#TrendAnalysisReport").dataTable( {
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
								"aoColumns": [	{ "sName": "speciality" },
												{ "sName": "practitioner" },
												{ "sName": "visit_jul" },
												{ "sName": "visit_aug" },
												{ "sName": "visit_sep" },
												{ "sName": "visit_oct" },
												{ "sName": "%rise_in_every_month" },
												{ "sName": "visits_in_each_month" }
											 ]
							});
			}
				
			function CrossRefferalReport(user){
				str = 'Cross Referral-Format for OP Department';
			$("#pdf").live('click',function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#CrossRefferalReport',user);
			});
				$("#CrossRefferalReport").dataTable( {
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
								"aoColumns": [	{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "date" },
												{ "sName": "refered_from" },
												{ "sName": "refFrom_speciality" },
												{ "sName": "refered_to" },
												{ "sName": "refTo_speciality" }
											 ]
							});
			}
			//Cancel Bed
			function CancelBedReport(user){
				str = 'Cancel Bed Info Report';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,						'#CancelBedInfoReportTbl',user);
				});
				$("#CancelBedInfoReportTbl").dataTable( {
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
									{ "sName": "patient_id" },
									{ "sName": "patient_name" },
									{ "sName": "Encounter_Id" },
									{ "sName": "Bookedby_UserName" },
									{ "sName": "BedBooked_Date&Time" },
									{ "sName": "BedCancelled_Date&Time" },
									{ "sName": "BedCancelled_UserName" },
									{ "sName": "Reason" }
								 ]
				});
			}
			
			function AppointmentSchedulingMasterReport(user){
				str = 'Appointment Scheduling Master Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AppointmentSchedulingMasterReport',user);
			});
				$("#AppointmentSchedulingMasterReport").dataTable( {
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
												{ "sName": "patient id" },
												{ "sName": "patient Name" },
												{ "sName": "date" },
												{ "sName": "appointment time" },
												{ "sName": "ref no" },
												{ "sName": "visit_type" },
												{ "sName": "gender" },
												{ "sName": "age" },
												{ "sName": "contactno" },
												{ "sName": "nationality" },
												{ "sName": "Speciality" },
												{ "sName": "Doctor" },
												{ "sName": "cancelled_Rescheduled_NoShow" },
												{ "sName": "generated date" },
												{ "sName": "username" },
												{ "sName": "reason" }
											 ]
												 
							});
			}
					
			function AdmissionsIPDEncounterReport(user){
				str = 'Admissions IPD Encounter Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AdmissionsIPDEncounterReport',user);
				});
				$("#AdmissionsIPDEncounterReport").dataTable( {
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
						"aoColumns": [	{ "sName": "s.No" },
										{ "sName": "patient_id" },
										{ "sName": "episode_id" },
										{ "sName": "patient_name" },
										{ "sName": "age_gender" },
										{ "sName": "nationality" },
										{ "sName": "adm_datetime" },
										{ "sName": "adm_type" },
										{ "sName": "practitioner" },
										{ "sName": "speciality" },
										{ "sName": "ref_source" },
										{ "sName": "insuranceDetails" },
										{ "sName": "patient_category" },
										{ "sName": "floor" },
										{ "sName": "bed_type" },
										{ "sName": "bed _no" },
										{ "sName": "generated _by" }
									 ]
				});
			}
			
			function OPDVisitReport(user){
				str = 'OPD Visit Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDVisitReport',user);
				});
				
				$("#OPDVisitReport").dataTable( {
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
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "gender_age" },
												{ "sName": "episode_id" },
												{ "sName": "visit_type" },
												{ "sName": "episode_type" },
												{ "sName": "medical_discipline" },
												{ "sName": "speciality" },
												{ "sName": "practitioner" },
												{ "sName": "mobile_no" },
												//{ "sName": "insurancedetails" },
												{ "sName": "patientcategory" },
												{ "sName": "referral_patientSource"},
												{ "sName": "Generated_By"},
												{ "sName": "time" },
												//{ "sName": "Sheduling Time","bVisible": false }
											 ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
						//	console.log(row.length);
							var opdCorpBillAmtSum = 0;
							var opdCorp =0;
							var opdCorp1 =0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for (var i = 0; i < row.length; i++) {
									opdCorpBillAmtSum += aaData[row[i]][12] * 1;
								}
								document.getElementById("opdCorpBillAmt").innerHTML = opdCorpBillAmtSum.toFixed(2);
							}
							//op vist and followup start here
							var opVisit = 0;
							var opFollowup = 0;
							if (row.length >= 1 && aaData[5] != "") {								
								for (var iB = 0; iB < row.length; iB++) {
									if(aaData[row[iB]][5].length == "11"){
										opFollowup += 1;
									}
									else{
										opVisit += 1;
									}
								}
								document.getElementById("opFollowup").innerHTML = opFollowup;
								document.getElementById("opVisit").innerHTML = opVisit;
								
							}
							//op vist and followup end here
							
							
							
								}
							
							});
								
							
							
							
			}
				
			function DailyMonthlyVisitByClinics(user){
				str = 'Clincs Wise Patient Visit Count';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DailyMonthlyVisitByClinics',user);
				});
				$("#DailyMonthlyVisitByClinics").dataTable( {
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
								"aoColumns": [	{ "sName": "speciality" },
												{ "sName": "appointments" },
												{ "sName": "walkin" },
												{ "sName": "new patients" },
												{ "sName": "follow up patients" },
												{ "sName": "refferal patients" },
												{ "sName": "total visits" }
											 ],
								"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
											var row	=	aiDisplay.toString().split(",");
											var grandTotAptmt 		= 0;
											var grandTotWalkIn 		= 0;
											var grandTotNewPat 		= 0;
											var grandTotFollowUp 	= 0;
											var grandTotVisits 		= 0;
											var grandTotReferalPat 	= 0;
											if(row.length>=1 && aiDisplay.toString()!=""){
												for ( var i=0 ; i<row.length; i++ ){	
													grandTotAptmt 		+= aaData[row[i]][1]*1;
													grandTotWalkIn 		+= aaData[row[i]][2]*1;
													grandTotNewPat 		+= aaData[row[i]][3]*1;
													grandTotFollowUp 	+= aaData[row[i]][4]*1;
													grandTotVisits 		+= aaData[row[i]][5]*1;
													grandTotReferalPat	+= aaData[row[i]][6]*1;
												}
												document.getElementById("grandTotAptmt").innerHTML=grandTotAptmt;
												document.getElementById("grandTotWalkIn").innerHTML=grandTotWalkIn;
												document.getElementById("grandTotNewPat").innerHTML=grandTotNewPat;
												document.getElementById("grandTotFollowUp").innerHTML=grandTotFollowUp;
												document.getElementById("grandTotVisits").innerHTML=grandTotVisits;
												document.getElementById("grandTotReferalPatId").innerHTML=grandTotReferalPat;
											}
									}
							});
			}
					
			function NationalityWiseOPDVisits(user){
				str = 'Nationality Wise OPD Visits Report';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#NationalityWiseOPDVisits',user);
				});
				$("#NationalityWiseOPDVisits").dataTable( {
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
								"aoColumns": [	{ "sName": "Practitioner" },
												{ "sName": "Appointments" },
												{ "sName": "walkin" },
												{ "sName": "new patients" },
												{ "sName": "follow up patients" },
												{ "sName": "total visits" },
												{ "sName": "nationality Wise" }
											 ]
							});
			}
			
			function DailyMonthlyVisitByPractitioner(user){
				str = 'Patient visit Count by Practitioner';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DailyMonthlyVisitByPractitioner',user);
				});
					$("#DailyMonthlyVisitByPractitioner").dataTable( {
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
									"aaSorting": [],
									"aoColumns": [	{ "sName": "Practitioner" },
													{ "sName": "dept","bSortable": false },
													{ "sName": "Appointments" },
													{ "sName": "new patients" },
													{ "sName": "follow up patients" },
													{ "sName": "total visits" },
													{ "sName": "transfer patient count" }
												 ],
									"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
												var row	=	aiDisplay.toString().split(",");
												var grandTotAptmtByPract = 0;
												var grandTotNewPatByPract = 0;
												var grandTotFollowUpByPract = 0;
												var grandTotVisitsByPract = 0;
												var grandTotReferalPat = 0;
												if(row.length>=1 && aiDisplay.toString()!=""){
													for ( var i=0 ; i<row.length; i++ ){	
														grandTotAptmtByPract += aaData[row[i]][2]*1;
														grandTotNewPatByPract += aaData[row[i]][3]*1;
														grandTotFollowUpByPract += aaData[row[i]][4]*1;
														grandTotVisitsByPract += aaData[row[i]][5]*1;
														grandTotReferalPat += aaData[row[i]][6]*1;
														
													}
													document.getElementById("grandTotAptmtByPract").innerHTML=grandTotAptmtByPract;
													document.getElementById("grandTotNewPatByPract").innerHTML=grandTotNewPatByPract;
													document.getElementById("grandTotFollowUpByPract").innerHTML=grandTotFollowUpByPract;
													document.getElementById("grandTotVisitsByPract").innerHTML=grandTotVisitsByPract;
													document.getElementById("grandTotReferalPat").innerHTML=grandTotReferalPat;
												}
										}
													 
					});
			}
			
			function TATAnalysisReportOPD(user){
				str = 'TAT Analysis Report OPD Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATAnalysisReportOPD',user);
				});
				$("#TATAnalysisReportOPD").dataTable( {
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
									{ "sName": "date" },
									{ "sName": "patient_id" },
									{ "sName": "patient_name" },
									{ "sName": "Encounter_ID" },
									{ "sName": "practitioner" },
									{ "sName": "speciality" },
									{ "sName": "patient_arrival_time" },
									{ "sName": "vitals_recorder_time" },
									{ "sName": "consultation_start_time" },
									{ "sName": "check_out_time" },
									{ "sName": "net_time" }
								 ]
				});
			}

			function TATAnalysisReportForEndoscopy(user){
				str = 'TAT Analysis Report For Endoscopy';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATAnalysisReportForEndoscopy',user);
				});
					$("#TATAnalysisReportForEndoscopy").dataTable( {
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
													{ "sName": "patient_id" },
													{ "sName": "orderId" },
													{ "sName": "order date and time" },
													{ "sName": "arrival date and time" },
													{ "sName": "procedure start date and time" },
													{ "sName": "procedure end date and time" },
													{ "sName": "net time" }
													]
					});
			}
			
			function TATAnalysisReportForEnt(user){
				str = 'TAT Analysis Report For Ent';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATAnalysisReportForENT',user);
				});
					$("#TATAnalysisReportForENT").dataTable( {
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
													{ "sName": "patient_id" },
													{ "sName": "orderId" },
													{ "sName": "order date and time" },
													{ "sName": "arrival date and time" },
													{ "sName": "procedure start date and time" },
													{ "sName": "procedure end date and time" },
													{"sName":"net time"}
													]
								});
							
			}
			
			function TATAnalysisReportForNuclearMedicine(user){
				str = 'TAT Analysis Report For  Nuclear Medicine';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATAnalysisReportForNuclearMedicine',user);
				});
					$("#TATAnalysisReportForNuclearMedicine").dataTable( {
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
													{ "sName": "patient_id" },
													{ "sName": "orderId" },
													{ "sName": "order date and time" },
													{ "sName": "acknowledged date and time" },
													{ "sName": "resultEntry date and time" },
													{ "sName": "authorization date and time" },
													{ "sName": "net time" }
													]
													 
								});
							
			}

			function TATAnalysisReportForCardiology(user){
				str = 'TAT Analysis Report For  Cardiology';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TATAnalysisReportForCardiology',user);
				});
					$("#TATAnalysisReportForCardiology").dataTable( {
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
													{ "sName": "patient_id" },
													{ "sName": "orderId" },
													{ "sName": "order date and time" },
													{ "sName": "arrival date and time" },
													{ "sName": "procedure start date and time" },
													{ "sName": "procedure end date and time" },
													{ "sName": "net time" }
													]
													 
								});
							
			}
			
			function VisitByPractitionerHealthCheckPackage(user){
				str = 'Visit By Practitioner Health Check Package Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#VisitByPractitionerHealthCheckPackage',user);
				});
					$("#VisitByPractitionerHealthCheckPackage").dataTable( {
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
									"aoColumns": [	{ "sName": "Practitioner" },
													{ "sName": "Speciality" },
													{ "sName": "name of package" },
													{ "sName": "new patients" },
													{ "sName": "follow up patients" },
													{ "sName": "total visits" }
												 ]
								});
			}
			
			function HealthChecksReport(user){
			str = 'Health Checks Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#HealthChecksReport',user);
			});
				$("#HealthChecksReport").dataTable( {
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
												{ "sName": "date" },
												{ "sName": "patientName" },
												{ "sName": "patientId" },
												{ "sName": "name_of_Package" },
												{ "sName": "practitoner" },
												{ "sName": "contactNumber" },
												{ "sName": "age" },
												{ "sName": "gender" },
												{ "sName": "Occupation" },
												{ "sName": "patientSource" },
												{ "sName": "patientCatogery" },
												{ "sName": "nationality" },
												{ "sName": "Referral Dept" },
												{ "sName": "Referral Doctor" }
											]
							});
			}
			
			function OPDTrackSheet(user){
				str = 'OPD Analysis Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDTrackSheet',user);
				});
				$("#OPDTrackSheet").dataTable( {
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
					"aoColumns":[	{ "sName": "patientName" },
									{ "sName": "patientId" },
									{ "sName": "age/gender" },
									{ "sName": "episodeId" },
									{ "sName": "episodeType" },
									{ "sName": "packageName" },
									{ "sName": "VisitType" },
									{ "sName": "speciality" },
									{ "sName": "practitoner" },
									{ "sName": "Referral Advised" },
									{ "sName": "Referral Avail" },									
									{ "sName": "Rad. Order Placed" },
									{ "sName": "Rad. Order Done" },
									{ "sName": "Rad. Order Cancelled" },
									{ "sName": "Lab. Order Placed" },
									{ "sName": "Lab. Order Done" },
									{ "sName": "Lab. Order Cancelled" },
									{ "sName": "Pharmacy Order Placed" },
									{ "sName": "Pharmacy Order Done" }
								],
					"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
						var row	=	aiDisplay.toString().split(",");
						var TotalAmount1 = 0;
						var TotalAmount2 = 0;
						var TotalAmount3 = 0;
						var TotalAmount4 = 0;
						var TotalAmount5 = 0;
						var TotalAmount6 = 0;
						var TotalAmount7 = 0;
						var TotalAmount8 = 0;
						if(row.length>=1 && aiDisplay.toString()!=""){
							for ( var i=0 ; i<row.length; i++ )
							{	
								TotalAmount1 += aaData[row[i]][11]*1;
								TotalAmount2 += aaData[row[i]][12]*1;
								TotalAmount3 += aaData[row[i]][13]*1;
								TotalAmount4 += aaData[row[i]][14]*1;
								TotalAmount5 += aaData[row[i]][15]*1;
								TotalAmount6 += aaData[row[i]][16]*1;
								TotalAmount7 += aaData[row[i]][17]*1;
								TotalAmount8 += aaData[row[i]][18]*1;
								
							}
							document.getElementById("opRadOrdTot").innerHTML=TotalAmount1;
							document.getElementById("opRadOrdDoneTot").innerHTML=TotalAmount2;
							document.getElementById("opRadOrdCanclTot").innerHTML=TotalAmount3;
							document.getElementById("opLabOrdTot").innerHTML=TotalAmount4;
							document.getElementById("opLabOrdDoneTot").innerHTML=TotalAmount5;
							document.getElementById("opLabOrdCanclTot").innerHTML=TotalAmount6;
							document.getElementById("opPharOrdTot").innerHTML=TotalAmount7;
							document.getElementById("opPharOrdDoneTot").innerHTML=TotalAmount8;
						}	
					}			 
				});
			}
			
			function currentInpatientTable(user){
				str = 'Current In-patient List';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#currInpatientTbl',user);
				});
				$("#currInpatientTbl").dataTable( {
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
									{ "sName": "patientId" },
									{ "sName": "patientName" },
									{ "sName": "buddyName" },
									{ "sName": "Gender" },
									{ "sName": "AdmissionDate&Time" },									
									{ "sName": "NursingStation" },
									{ "sName": "EncounterID" },
									{ "sName": "Attending Practioner" },
				                    { "sName": "Admitting Practioner" },
									{ "sName": "RoomType" },
									{ "sName": "RoomNo" },
									{ "sName": "BedNo" },
									{ "sName": "Floor" },
									{ "sName": "patCat" }
								]
				});
			}
						
			function AdvisedAdmissionReportTbl(user){
				str = 'Adviced Admission Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AdvisedAdmissionReport',user);
				});
				$("#AdvisedAdmissionReport").dataTable( {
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
												{ "sName": "patient id" },
												{ "sName": "patient Name" },
												{ "sName": "encounterId" },
												{ "sName": "age" },
												{ "sName": "gender" },
												{ "sName": "speciality" },
												{ "sName": "doctor" },
												{ "sName": "recordedby" },
												{ "sName": "recordedDate" }
											 ]
							});
			}

			function OpToIpConvertReportTbl(user){
				str = 'OP to IP Conversion Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPtoIPConversionReport',user);
				});
				$("#OPtoIPConversionReport").dataTable( {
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
												{ "sName": "patient id" },
												{ "sName": "patient Name" },
												{ "sName": "encounterId" },
												{ "sName": "age" },
												{ "sName": "gender" },
												{ "sName": "speciality" },
												{ "sName": "doctor" },
												{ "sName": "recordedby" },
												{ "sName": "recordedDate" }
											 ]
							});
			}
					
			function noShowsAppointmentAndScheduling(user){
				str = 'No Shows Appointment & Scheduling Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#NoShowsAppointmentAndSchedulingReportTbl',user);
				});
				$("#NoShowsAppointmentAndSchedulingReportTbl").dataTable( {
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
												{ "sName": "patient id" },
												{ "sName": "patient Name" },
												{ "sName": "mobile" },
												{ "sName": "Doc Name" },
												{ "sName": "Scheduling_Date" },
												{ "sName": "Appt. Time" },
												{ "sName": "Ref_No" },
												{ "sName": "Appt. Booked Date&Time" },
												{ "sName": "BookedBy" }
											 ]
												 
				});
			}
			
			function encounteOpenCloseReport(user){
				str = 'Encounter Open/Close Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#EncounteOpenCloseReportTbl',user);
				});
				$("#EncounteOpenCloseReportTbl").dataTable( {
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
												{ "sName": "patient_Id" },
												{ "sName": "patient Name" },
												{ "sName": "Episode_Id" },
												{ "sName": "Status" },
												{ "sName": "Remarks" },
												{ "sName": "Generated_By" },
												{ "sName": "Generated_Date&Time" }
											]
												 
				});
			}
			function patientAuditLogReport(user){
				str = 'Patient Audit Log Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','Patient Id : '+ document.getElementById('patientId').value,'#PatientAuditLogReportTbl',user);
					//generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#EncounteOpenCloseReportTbl',user);
				});
				$("#PatientAuditLogReportTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  Patient Id "
									+ document.getElementById('patientId').value,
							"bShowAll" : false
						} ]
					},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "sno" },
									{ "sName": "patient_Id" },
									{ "sName": "field_Name" },
									{ "sName": "old_Value" },
									{ "sName": "new_Value" },
									{ "sName": "Generated_Date" },
									{ "sName": "Updated_By" }
								]
				});
			}
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatient",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						//$(" #patientName ").val( ui.item.name );
						//document.getElementById("patientName").readOnly=true;
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							//document.getElementById("patientName").value='';
							//document.getElementById("patientSourceName").value='';
							//document.getElementById("interPatientCategory").value='';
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
					.append( "<a>" + item.id +"--"+item.name+"</a>" )
					.appendTo( ul );
					
				};	
				
			});

			
			function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function trendAnalysisCheck(){
				if(document.getElementById('reportCategory').value=='TrendAnalysisReport'){	
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}else{
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}
				if(document.getElementById('reportCategory').value=='CurrentInPatientCheckList'){
				   cancelMandatory();
				 }else{
					 showMandatory();
				 }
				if(document.getElementById('reportCategory').value=='PatientAuditLogReport'){	
					document.getElementById('patientIdLbl').style.display="table-cell";
					document.getElementById('patientIdTxt').style.display="table-cell";
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();
					$('#fromDateTxt').hide();
					$('#toDateTxt').hide();
				}else{
					$('#patientIdLbl').hide();
					$('#patientIdTxt').hide();
					document.getElementById('fromDateLbl').style.display="table-cell";
					document.getElementById('toDateLbl').style.display="table-cell";
					document.getElementById('fromDateTxt').style.display="table-cell";
					document.getElementById('toDateTxt').style.display="table-cell";
				}
			}	
			
			function cancelMandatory(){
			    if(document.getElementById('reportCategory').value=='CurrentInPatientCheckList'){
					$('#fromDate').removeClass('input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker');
					$('#toDate').removeClass('input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker');
					$('#frmDt').hide();
					$('#toDte').hide();
					if(document.getElementById('fromDate').value=='' && document.getElementById('toDate').value!=''){				    
						document.getElementById('toDate').value='';
						document.getElementById('fromDate').value='';
					}
				}
			}
			function PatientCategoryChangeReport(user){
				str = 'Patient Category ChangeReport';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientCategoryChangeReport',user);
				});
				$("#PatientCategoryChangeReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "patient_id" },
												{ "sName": "patient_name" },
												{ "sName": "from_category" },
												{ "sName": "to_category" },
												{ "sName": "generated_by" },
												{ "sName": "alias_name" },

																							
							      	 ]
				});
			}
			function TransferPractitionerReport(user){
				//alert("new enter"+'user');
				str = 'Transfer Practitioner Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#TransferPractitionerReport',user);
			});
				$("#TransferPractitionerReport").dataTable( {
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
												{ "sName": "patient_Id" },
												{ "sName": "patient Name" },
												{ "sName": "Episode_Id" },
												{ "sName": "transfered_By" },
												{ "sName": "from_dept" },
												{ "sName": "doctor" },
												{ "sName": "to_dept" },
												{ "sName": "doctor" },
												{ "sName": "Remarks" },											
												{ "sName": "Generated_Date" }
											 ]
												 
							});
			}
			
			function showMandatory(){
			   	$('#frmDt').show();
				$('#toDte').show();				  			 
			    $('#fromDate').addClass('input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker');
			    $('#toDate').addClass('input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker');
			}
			function RegistrationDiscountReportFun(user){
				str = 'Registration Discount Report';
				$("#pdf").click(function()
				{
					generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#RegistrationDiscountReport',user);
				});
				var table = $("#RegistrationDiscountReport").dataTable({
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
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "SNo" },	
									{ "sName": "patient_id" },
									{ "sName": "patient_name" },																							
									{ "sName": "Gender" },	
									{ "sName": "Age" },
									{ "sName": "mobile" },
									{ "sName": "reg_Amount" },
									{ "sName": "Discount Amount" },
									{ "sName": "net_Amount" },
									{ "sName": "outstandina_Amount" },
									{ "sName": "Discount Remarks" },
									{ "sName": "Genterated By" },
									{ "sName": "Generated Time" }
								 ] ,
					"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
						var row	= aiDisplay.toString().split(",");
						var regAmt = 0.00;
						var discountReg = 0.00;	
						var netAmt = 0.00;							
						var outstandinAmt = 0.00;	
						if(row.length>=1 && aiDisplay.toString()!=""){
							for ( var i=0 ; i<row.length; i++ )
							{
								regAmt += (aaData[row[i]][6])*1;
								discountReg += (aaData[row[i]][7])*1;
								netAmt += (aaData[row[i]][8])*1;
								outstandinAmt += (aaData[row[i]][9])*1;
							}
							document.getElementById("regAmt").innerHTML = regAmt.toFixed(2);
							document.getElementById("discountAmt").innerHTML = discountReg.toFixed(2);
							document.getElementById("netAmt").innerHTML = netAmt.toFixed(2);
							document.getElementById("outStandingAmt").innerHTML = outstandinAmt.toFixed(2);
						}
					}
				});
			}
			
			//gopi
			
			
			function exportToExcelFun(val) {
				if(val=="PatientCategoryReport"){
						$j('#PatientCategoryReport').table2excel({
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
				
				if(val=="AdmissionsIPDEncounterReport"){
						$j('#AdmissionsIPDEncounterReport').table2excel({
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
				
				
				if(val=="AdvisedAdmissionReport"){
						$j('#AdvisedAdmissionReport').table2excel({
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
				
				
				if(val=="AppointmentSchedulingMasterReport"){
						$j('#AppointmentSchedulingMasterReport').table2excel({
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
				
				
				
				
				if(val=="CurrentInPatientCheckList"){
						$j('#currInpatientTbl').table2excel({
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
				
				if(val=="DailyMonthlyVisitByClinics"){
						$j('#DailyMonthlyVisitByClinics').table2excel({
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
				
				
				if(val=="DailyMonthlyVisitByPractitioner"){
						$j('#DailyMonthlyVisitByPractitioner').table2excel({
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
				
				if(val=="DoctorConsultationReport"){
						$j('#DoctorConsultationReport').table2excel({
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
				
				if(val=="EveningClinicsReport"){
						$j('#EveningClinicsReport').table2excel({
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
				
				
				if(val=="ExternalReferralsReport"){
						$j('#ExternalReferralsReport').table2excel({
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
				
				if(val=="HealthChecksReport"){
						$j('#HealthChecksReport').table2excel({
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
				
				if(val=="NationalityWiseOPDVisits"){
						$j('#NationalityWiseOPDVisits').table2excel({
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
				
				if(val=="OPtoIPConversionReport"){
						$j('#OPtoIPConversionReport').table2excel({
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
				
				if(val=="OPDTrackSheet"){
						$j('#OPDTrackSheet').table2excel({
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
				
				if(val=="PatientAgeRangeReport"){
						$j('#PatientCountRptTbl').table2excel({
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
				
				if(val=="PatientAuditLogReport"){
						$j('#PatientAuditLogReportTbl').table2excel({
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
				
				
				
				if(val=="PatientDataBase"){
						$j('#PatientDataBase').table2excel({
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
				
				
				if(val=="PatientHistoryReport"){
						$j('#PatientHistoryReport').table2excel({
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
				
				if(val=="PatientSourceReport"){
						$j('#PatientSourceReport').table2excel({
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
				
				if(val=="ProcedureEncounterReport"){
						$j('#ProcedureEncounterReport').table2excel({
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
				
				if(val=="RegistrationDiscountReport"){
						$j('#RegistrationDiscountReport').table2excel({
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
				
				
				if(val=="TATAnalysisReportOPD"){
						$j('#TATAnalysisReportOPD').table2excel({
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
				
				
				if(val=="TatRegistrationDesk"){
						$j('#TatRegistrationDesk').table2excel({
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
				
				if(val=="TATAnalysisReportForCardiology"){
						$j('#TATAnalysisReportForCardiology').table2excel({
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
				
				
				
				if(val=="TATAnalysisReportForENT"){
						$j('#TATAnalysisReportForENT').table2excel({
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
				
				
				if(val=="TATAnalysisReportForEndoscopy"){
						$j('#TATAnalysisReportForEndoscopy').table2excel({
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
				
				
				if(val=="TrendAnalysisReport"){
						$j('#TrendAnalysisReport').table2excel({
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
				
				
				if(val=="UnassignedPatients"){
						$j('#UnassignedPatients').table2excel({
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
				
				
				
				
				if(val=="VisitByPractitionerHealthCheckPackage"){
						$j('#VisitByPractitionerHealthCheckPackage').table2excel({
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
				
			}