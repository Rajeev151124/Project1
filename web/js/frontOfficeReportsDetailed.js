var str = '';
			
			function currentOccupancyTable(){
				str = 'Current Occupancy Report';
				$("#pdf").live('click',function(){
					var today = new Date();					
					var Reporttime=today.getDate()+'-'+(today.getMonth()+1)+'-'+today.getFullYear()+' '+today.getHours() + ":" + today.getMinutes();
					generatePDF(false,str+' ',Reporttime,'#CurrentOccupancyReportTbl','<%=userName%>');
				});
				$("#CurrentOccupancyReportTbl").dataTable( {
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
												{ "sName": "Admission_date" },
												{ "sName": "Los" },
												{ "sName": "Patient_type" },
												{ "sName": "Admiting_doctor" },
												{ "sName": "bedNAme" },
												{ "sName": "NursingStationDesc" },
												{ "sName": "FloorDesc" },
												{ "sName": "BuildingDesc" },
												{ "sName": "CompanyName" },
												{ "sName": "generatedDate" },
												{ "sName": "generatedTime" },
												{ "sName": "paymentMode" },
												{ "sName": "buddyName" }
											]
												 
				});
			}
			
			function currentOccupancyTable1(){
				str = 'Ip patient list';
				$("#pdf").live('click',function(){
					var today = new Date();					
					var Reporttime=today.getDate()+'-'+(today.getMonth()+1)+'-'+today.getFullYear()+' '+today.getHours() + ":" + today.getMinutes();
					generatePDF(false,str+' ',Reporttime,'#CurrentOccupancyReportTbl111','<%=userName%>');
				});
				$("#CurrentOccupancyReportTbl111").dataTable( {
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
												{ "sName": "Admission_date" },
												{ "sName": "Los" },
												{ "sName": "Patient_type" },
												{ "sName": "Admiting_doctor" },
												{ "sName": "bedNAme" },
												{ "sName": "NursingStationDesc" },
												{ "sName": "FloorDesc" },
												{ "sName": "BuildingDesc" },
												{ "sName": "CompanyName" },
												{ "sName": "generatedDate" },
												{ "sName": "generatedTime" },
												{ "sName": "paymentMode" },
												{ "sName": "buddyName" }
											]
												 
				});
			}
			
			function dischargePeriod(){
				str = 'Discharges Between A Period Of Time';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DischargesBetweenAPeriodTbl','<%=userName%>');
				});
				$("#DischargesBetweenAPeriodTbl").dataTable( {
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
									{ "sName": "EncounterId" },
									{ "sName": "PatientType" },
									{ "sName": "patientName" },
									{ "sName": "admission_date" },
									{ "sName": "admission_time" },
									{ "sName": "dischage_date" },
									{ "sName": "dischage_time" },
				                    { "sName": "stay_time" },
									{ "sName": "age" },
									{ "sName": "pat_gender" },
									{ "sName": "corr_city" },
									{ "sName": "pat_district" },
									{ "sName": "doctor_name" },
									{ "sName": "pat_category" },
									{ "sName": "pat_dept_desc" },
									{ "sName": "episode_type" },
									{ "sName": "bed" },
				                    { "sName": "floor_name" },
									{ "sName": "ward" },
									{ "sName": "payer" },
									{ "sName": "payment_mode" },
									{ "sName": "discharge_type" }
								]
				});
			}
			function followupPeriod(){
				str = 'Followups Between A Period Of Time';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#FollowUpsBetweenAPeriodTbl','<%=userName%>');
				});
				$("#FollowUpsBetweenAPeriodTbl").dataTable( {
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
									{ "sName": "generated_date" },
									{ "sName": "generated_time" },
									{ "sName": "age" },
									{ "sName": "pat_gender" },
									{ "sName": "doctor_name" },
									{ "sName": "corr_hsno" },
									{ "sName": "corr_city" },
									{ "sName": "pat_district" },
									{ "sName": "state" },
									{ "sName": "mobile" },
									{ "sName": "emergency_no" },
									{ "sName": "pat_category" },
				                    { "sName": "nationality" },
									{ "sName": "language" },
									{ "sName": "dept_desc" },
				                    { "sName": "insurance company name" }
								]
				});
			}
			function admissionPeriod(){
				str = 'Admissions Between A Period Of Time';
				$("#pdf").live('click',function(){
					generatePDF2(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AdmissionsBetweenAPeriodTbl',"");
				});
				$("#AdmissionsBetweenAPeriodTbl").dataTable( {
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
									{ "sName": "patientType" },
									{ "sName": "patientName" },
									{ "sName": "generated_date" },
									{ "sName": "generated_time" },
									{ "sName": "age" },
									{ "sName": "pat_gender" },
									{ "sName": "doctor_name" },
									{ "sName": "corr_hsno" },
									{ "sName": "corr_city" },
									{ "sName": "pat_district" },
									{ "sName": "state" },
									{ "sName": "mobile" },
									{ "sName": "emergency_no" },
									{ "sName": "pat_category" },
									{ "sName": "Adimitting_doctor_name" },
				                    { "sName": "nationality" },
									{ "sName": "language" },
									{ "sName": "dept_desc" } ,
									{ "sName": "Other_Referal" } ,  
									{ "sName": "Gp_Referal" },
									{ "sName": "Buddy_Name" }									
									
									
								]
				});
			}
			function registrationPeriod(){
				str = 'Registrations Between A Period Of Time';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#RegistrationsBetweenAPeriodTbl','<%=userName%>');
				});
				$("#RegistrationsBetweenAPeriodTbl").dataTable( {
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
									{ "sName": "generated_date" },
									{ "sName": "generated_time" },
									{ "sName": "age" },
									{ "sName": "pat_gender" },
									{ "sName": "corr_hsno" },
									{ "sName": "corr_city" },
									{ "sName": "pat_district" },
									{ "sName": "state" },
									{ "sName": "mobile" },
									{ "sName": "pat_category" },
				                    { "sName": "nationality" },
									{ "sName": "language" },
									{ "sName": "Amt" },
									{ "sName": "cash/payer" },
									{ "sName": "genBy" },
									{ "sName": "payMode" }
								],
								
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
						      var row	= aiDisplay.toString().split(",");
						      var regAmt = 0.00;
					
						if(row.length>=1 && aiDisplay.toString()!=""){
							for ( var i=0 ; i<row.length; i++ )
							{
								regAmt += (aaData[row[i]][15])*1;
							
							}
							document.getElementById("regAmt").innerHTML = regAmt.toFixed(2);
							
						}
					}
				});
			}
			function monthlyRegAgeGen(){
				str = 'Monthly Registrations - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyRegistrationAgeAndGenderTbl','<%=userName%>');
				});
				$("#MonthlyRegistrationAgeAndGenderTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyRegArea(){
				str = 'Monthly Registrations - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyRegistrationAreaTbl','<%=userName%>');
				});
				$("#MonthlyRegistrationAreaTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyRegDocDept(){
				str = 'Monthly Registrations - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyRegistrationDoctorAndDeptTbl','<%=userName%>');
				});
				$("#MonthlyRegistrationDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyRegPatCat(){
				str = 'Monthly Registrations - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyRegistrationCategoryTbl','<%=userName%>');
				});
				$("#MonthlyRegistrationCategoryTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyRegPayer(){
				str = 'Monthly Registrations - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyRegistrationPayerTbl','<%=userName%>');
				});
				$("#MonthlyRegistrationPayerTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Cash/Credit/company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//MONTHLY ADMISSIONS
			function monthlyAdmAgeGen(){
				str = 'Monthly Admissions - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyAdmissionAgeAndGenderTbl','<%=userName%>');
				});
				$("#MonthlyAdmissionAgeAndGenderTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyAdmArea(){
				str = 'Monthly Admissions - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyAdmissionAreaTbl','<%=userName%>');
				});
				$("#MonthlyAdmissionAreaTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyAdmDocDept(){
				str = 'Monthly Admissions - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyAdmissionDoctorAndDeptTbl','<%=userName%>');
				});
				$("#MonthlyAdmissionDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyAdmPatCat(){
				str = 'Monthly Admissions - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyAdmissionCategoryTbl','<%=userName%>');
				});
				$("#MonthlyAdmissionCategoryTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyAdmPayer(){
				str = 'Monthly Admissions - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyAdmissionPayerTbl','<%=userName%>');
				});
				$("#MonthlyAdmissionPayerTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//MONTHLY FOLLOW UPS
			function monthlyFollowAgeGen(){
				str = 'Monthly FollowUps - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyFollowUpAgeAndGenderTbl','<%=userName%>');
				});
				$("#MonthlyFollowUpAgeAndGenderTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyFollowArea(){
				str = 'Monthly FollowUps - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyFollowUpAreaTbl','<%=userName%>');
				});
				$("#MonthlyFollowUpAreaTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyFollowDocDept(){
				str = 'Monthly FollowUps - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyFollowUpDoctorAndDeptTbl','<%=userName%>');
				});
				$("#MonthlyFollowUpDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyFollowPatCat(){
				str = 'Monthly FollowUps - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyFollowUpCategoryTbl','<%=userName%>');
				});
				$("#MonthlyFollowUpCategoryTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyFollowPayer(){
				str = 'Monthly FollowUps - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyFollowUpPayerTbl','<%=userName%>');
				});
				$("#MonthlyFollowUpPayerTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//MONTHLY DISCHARGE
			function monthlyDisAgeGen(){
				str = 'Monthly Discharges - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyDischargeAgeAndGenderTbl','<%=userName%>');
				});
				$("#MonthlyDischargeAgeAndGenderTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyDisArea(){
				str = 'Monthly Discharges - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyDischargeAreaTbl','<%=userName%>');
				});
				$("#MonthlyDischargeAreaTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyDisDocDept(){
				str = 'Monthly Discharges - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyDischargeDoctorAndDeptTbl','<%=userName%>');
				});
				$("#MonthlyDischargeDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyDisPatCat(){
				str = 'Monthly Discharges - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyDischargeCategoryTbl','<%=userName%>');
				});
				$("#MonthlyDischargeCategoryTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function monthlyDisPayer(){
				str = 'Monthly Discharges - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyDischargePayerTbl','<%=userName%>');
				});
				$("#MonthlyDischargePayerTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//YEARLY REGISTRATIONS
			function yearlyRegAgeGen(){
				str = 'Yearly Registrations - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyRegistrationAgeAndGenderTbl','<%=userName%>');
				});
				$("#YearlyRegistrationAgeAndGenderTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyRegArea(){
				str = 'Yearly Registrations - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyRegistrationAreaTbl','<%=userName%>');
				});
				$("#YearlyRegistrationAreaTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyRegDocDept(){
				str = 'Yearly Registrations - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyRegistrationDoctorAndDeptTbl','<%=userName%>');
				});
				$("#YearlyRegistrationDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyRegPatCat(){
				str = 'Yearly Registrations - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyRegistrationCategoryTbl','<%=userName%>');
				});
				$("#YearlyRegistrationCategoryTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyRegPayer(){
				str = 'Yearly Registrations - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyRegistrationPayerTbl','<%=userName%>');
				});
				$("#YearlyRegistrationPayerTbl").dataTable( {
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
									{ "sName": "month" },
									{ "sName": "Cash/Credit/company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//YEARLY ADMISSIONS
			function yearlyAdmAgeGen(){
				str = 'Yearly Admissions - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyAdmissionAgeAndGenderTbl','<%=userName%>');
				});
				$("#YearlyAdmissionAgeAndGenderTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyAdmArea(){
				str = 'Yearly Admissions - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyAdmissionAreaTbl','<%=userName%>');
				});
				$("#YearlyAdmissionAreaTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyAdmDocDept(){
				str = 'Yearly Admissions - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyAdmissionDoctorAndDeptTbl','<%=userName%>');
				});
				$("#YearlyAdmissionDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyAdmPatCat(){
				str = 'Yearly Admissions - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyAdmissionCategoryTbl','<%=userName%>');
				});
				$("#YearlyAdmissionCategoryTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyAdmPayer(){
				str = 'Yearly Admissions - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyAdmissionPayerTbl','<%=userName%>');
				});
				$("#YearlyAdmissionPayerTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//YEARLY FOLLOW UPS
			function yearlyFollowAgeGen(){
				str = 'Yearly FollowUps - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyFollowUpAgeAndGenderTbl','<%=userName%>');
				});
				$("#YearlyFollowUpAgeAndGenderTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyFollowArea(){
				str = 'Yearly FollowUps - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyFollowUpAreaTbl','<%=userName%>');
				});
				$("#YearlyFollowUpAreaTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyFollowDocDept(){
				str = 'Yearly FollowUps - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyFollowUpDoctorAndDeptTbl','<%=userName%>');
				});
				$("#YearlyFollowUpDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyFollowPatCat(){
				str = 'Yearly FollowUps - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyFollowUpCategoryTbl','<%=userName%>');
				});
				$("#YearlyFollowUpCategoryTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyFollowPayer(){
				str = 'Yearly FollowUps - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyFollowUpPayerTbl','<%=userName%>');
				});
				$("#YearlyFollowUpPayerTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//MONTHLY DISCHARGE
			function yearlyDisAgeGen(){
				str = 'Yearly Discharges - Age and Gender';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyDischargeAgeAndGenderTbl','<%=userName%>');
				});
				$("#YearlyDischargeAgeAndGenderTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "age" },
									{ "sName": "gender" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyDisArea(){
				str = 'Yearly Discharges - Area wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyDischargeAreaTbl','<%=userName%>');
				});
				$("#YearlyDischargeAreaTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "District" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyDisDocDept(){
				str = 'Yearly Discharges - Doctor and Department wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyDischargeDoctorAndDeptTbl','<%=userName%>');
				});
				$("#YearlyDischargeDoctorAndDeptTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Doctor" },
									{ "sName": "Speciality" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyDisPatCat(){
				str = 'Yearly Discharges - Patient Category wise';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyDischargeCategoryTbl','<%=userName%>');
				});
				$("#YearlyDischargeCategoryTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Category" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			function yearlyDisPayer(){
				str = 'Yearly Discharges - Cash/Credit';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#YearlyDischargePayerTbl','<%=userName%>');
				});
				$("#YearlyDischargePayerTbl").dataTable( {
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
									{ "sName": "Year" },
									{ "sName": "Cash/Credit/Company" },
									{ "sName": "No. of Patients" }
								]
				});
			}
			//added by varshini
			function patientReferralReport(){
				str = 'Patient Referral Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#patientReferralReportTbl','<%=userName%>');
				});
				$("#patientReferralReportTbl").dataTable( {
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
												{ "sName": "patient_Id" },
												{ "sName": "Episode_Id" },
												{ "sName": "patient Name" },
												{ "sName": "doctor" },
												{ "sName": "department" },
												{ "sName": "patient source" },
												{ "sName": "source name" },
												{ "sName": "address" },
												{ "sName": "Email" },
												{ "sName": "Phone" },
												{ "sName": "GeneratedBy" },
												{ "sName": "generatedTime" }
											]
												 
				});
			}
			function InpatientDueReportFun(){
				str = 'In Patient Due Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#InpatientDueReportTbl','<%=userName%>');
				});
				$("#InpatientDueReportTbl").dataTable( {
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
					"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Episode ID"
						}, {
							"sName" : "patient Name"
						}, {
							"sName" : "Bed no"
						}, {
							"sName" : "age"
						}, {
							"sName" : "gender"
						}, {
							"sName" : "emergency contact Name"
						}, {
							"sName" : "emergency contact No"
						}, {
							"sName" : "payer type"
						}, {
							"sName" : "payer name"
						}, {
							"sName" : "admission date"
						}, {
							"sName" : "los"
						}, {
							"sName" : "total bill"
						}, {
							"sName" : "amount paid"
						}, {
							"sName" : "amount due"
						}, {
							"sName" : "last paid"
						}, {
							"sName" : "last paid amt"
						} ,{
							"sName" : "Doctor"
						},{
							"sName" : "Speciality"
						}],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var toatlbill = 0;
							var amtpaid = 0;
							var amtDue = 0;
							var lastPaidAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									toatlbill += aaData[row[i]][13] * 1;
									amtpaid += aaData[row[i]][14] * 1;
									amtDue += aaData[row[i]][15] * 1;
									lastPaidAmt += aaData[row[i]][17] * 1;
								}
								document.getElementById("totalAmt").innerHTML = toatlbill.toFixed(2);
								document.getElementById("amtPaid").innerHTML = amtpaid.toFixed(2);
								document.getElementById("amtDue").innerHTML = amtDue.toFixed(2);
								document.getElementById("lastAmtPaid").innerHTML = lastPaidAmt.toFixed(2);
							}
						}
												 
				});
			}
			
			function ReferralDoctorReport(){
				str = 'Referral Doctor Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ReferralDoctorReportTbl','<%=userName%>');
				});
				$("#ReferralDoctorReportTbl").dataTable( {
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
									{ "sName": "generated_date" },
									{ "sName": "generated_time" },
									{ "sName": "age" },
									{ "sName": "pat_gender" },
									{ "sName": "corr_hsno" },
									{ "sName": "corr_city" },
									{ "sName": "pat_district" },
									{ "sName": "pat_district" }
									
									
								]
								
					
				});
			}
			function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function trendAnalysisCheck(){
				var reportCategory = document.getElementById('reportCategory').value;
				if((reportCategory=='CurrentOccupancyReport') || (reportCategory=='InpatientDueReport')||(reportCategory=='Ippatientlist')){					
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();					
					$('#fromDate').hide();
					$('#toDate').hide();					
					$('#frmDt').hide();
					$('#toDte').hide();
				}else{
					$('#fromDateLbl').show();
					$('#toDateLbl').show();
					$('#fromDate').show();
					$('#toDate').show();				
					$('#frmDt').show();
					$('#toDte').show();
				}
			
				
				
				if(reportCategory=='TrendAnalysisReport'){	
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}else{
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}
				if(reportCategory=='CurrentInPatientCheckList'){
					cancelMandatory();
				}else{
					showMandatory();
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
			
			function showMandatory(){
			   	$('#frmDt').show();
				$('#toDte').show();				  			 
			    $('#fromDate').addClass('input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker');
			    $('#toDate').addClass('input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker');
			}
			
			function exportToExcelFun(val) {
				if(val=="AdmissionsBetweenAPeriodOfTime"){
						$j('#AdmissionsBetweenAPeriodTbl').table2excel({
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
				
				if(val=="CurrentOccupancyReport"){
						$j('#CurrentOccupancyReportTbl').table2excel({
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
				
				if(val=="Ippatientlist"){
					$j('#CurrentOccupancyReportTbl111').table2excel({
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
				
				if(val=="DischargesBetweenAPeriodOfTime"){
						$j('#DischargesBetweenAPeriodTbl').table2excel({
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
				
				if(val=="FollowUpsBetweenAPeriodOfTime"){
						$j('#FollowUpsBetweenAPeriodTbl').table2excel({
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
				
				if(val=="InpatientDueReport"){
						$j('#InpatientDueReportTbl').table2excel({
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
				
				if(val=="MonthlyAdmissionPayer"){
						$j('#MonthlyAdmissionPayerTbl').table2excel({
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
				
				if(val=="MonthlyDischargeAgeAndGender"){
						$j('#MonthlyDischargeAgeAndGenderTbl').table2excel({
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
				
				if(val=="MonthlyDischargeArea"){
						$j('#MonthlyDischargeAreaTbl').table2excel({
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
				
				if(val=="MonthlyDischargeCategory"){
						$j('#MonthlyDischargeCategoryTbl').table2excel({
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
				if(val=="MonthlyDischargeDoctorAndDept"){
						$j('#MonthlyDischargeDoctorAndDeptTbl').table2excel({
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
				
				
				if(val=="MonthlyDischargePayer"){
						$j('#MonthlyDischargePayerTbl').table2excel({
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
				
				if(val=="MonthlyFollowUpAgeAndGender"){
						$j('#MonthlyFollowUpAgeAndGenderTbl').table2excel({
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
				
				if(val=="MonthlyFollowUpArea"){
						$j('#MonthlyFollowUpAreaTbl').table2excel({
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
				
				if(val=="MonthlyFollowUpCategory"){
						$j('#MonthlyFollowUpCategoryTbl').table2excel({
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
				if(val=="MonthlyFollowUpDoctorAndDept"){
						$j('#MonthlyFollowUpDoctorAndDeptTbl').table2excel({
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
				
				if(val=="MonthlyFollowUpPayer"){
						$j('#MonthlyFollowUpPayerTbl').table2excel({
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
				
				if(val=="MonthlyRegistrationAgeAndGender"){
						$j('#MonthlyRegistrationAgeAndGenderTbl').table2excel({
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
				
				
				if(val=="MonthlyRegistrationArea"){
						$j('#MonthlyRegistrationAreaTbl').table2excel({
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
				
				if(val=="MonthlyRegistrationCategory"){
						$j('#MonthlyRegistrationCategoryTbl').table2excel({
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
				
				if(val=="MonthlyRegistrationDoctorAndDept"){
						$j('#MonthlyRegistrationDoctorAndDeptTbl').table2excel({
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
				
				if(val=="MonthlyRegistrationPayer"){
						$j('#MonthlyRegistrationPayerTbl').table2excel({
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
				
				
				if(val=="PatientReferralReport"){
						$j('#patientReferralReportTbl').table2excel({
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
				
				
				if(val=="ReferralDoctorReport"){
						$j('#ReferralDoctorReportTbl').table2excel({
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
				
				if(val=="RegistrationsBetweenAPeriodOfTime"){
						$j('#RegistrationsBetweenAPeriodTbl').table2excel({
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
				
				if(val=="YearlyAdmissionAgeAndGender"){
						$j('#YearlyAdmissionAgeAndGenderTbl').table2excel({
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
				
				if(val=="YearlyAdmissionArea"){
						$j('#YearlyAdmissionAreaTbl').table2excel({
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
				
				if(val=="YearlyAdmissionCategory"){
						$j('#YearlyAdmissionCategoryTbl').table2excel({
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
				
				if(val=="YearlyAdmissionDoctorAndDept"){
						$j('#YearlyAdmissionDoctorAndDeptTbl').table2excel({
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
				
				
				if(val=="YearlyAdmissionPayer"){
						$j('#YearlyAdmissionPayerTbl').table2excel({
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
				
				if(val=="YearlyDischargeAgeAndGender"){
						$j('#YearlyDischargeAgeAndGenderTbl').table2excel({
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
				
				if(val=="YearlyDischargeArea"){
						$j('#YearlyDischargeAreaTbl').table2excel({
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
				
				if(val=="YearlyDischargeCategory"){
						$j('#YearlyDischargeCategoryTbl').table2excel({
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
				
				if(val=="YearlyDischargeDoctorAndDept"){
						$j('#YearlyDischargeDoctorAndDeptTbl').table2excel({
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
				
				if(val=="YearlyDischargePayer"){
						$j('#YearlyDischargePayerTbl').table2excel({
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
				
				if(val=="YearlyFollowUpAgeAndGender"){
						$j('#YearlyFollowUpAgeAndGenderTbl').table2excel({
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
				
				if(val=="YearlyFollowUpArea"){
						$j('#YearlyFollowUpAreaTbl').table2excel({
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
				
				if(val=="YearlyFollowUpCategory"){
						$j('#YearlyFollowUpCategoryTbl').table2excel({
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
				
				if(val=="YearlyFollowUpDoctorAndDept"){
						$j('#YearlyFollowUpDoctorAndDeptTbl').table2excel({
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
				
				if(val=="YearlyFollowUpPayer"){
						$j('#YearlyFollowUpPayerTbl').table2excel({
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
				
				if(val=="YearlyRegistrationAgeAndGender"){
						$j('#YearlyRegistrationAgeAndGenderTbl').table2excel({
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
				
				if(val=="YearlyRegistrationArea"){
						$j('#YearlyRegistrationAreaTbl').table2excel({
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
				
				if(val=="YearlyRegistrationCategory"){
						$j('#YearlyRegistrationCategoryTbl').table2excel({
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
				
				
				if(val=="YearlyRegistrationDoctorAndDept"){
						$j('#YearlyRegistrationDoctorAndDeptTbl').table2excel({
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
				
				if(val=="YearlyRegistrationPayer"){
						$j('#YearlyRegistrationPayerTbl').table2excel({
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
			
			
			
		