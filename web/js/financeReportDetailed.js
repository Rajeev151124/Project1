var str = '';

function PatientLedgerReportTbl(user) {
	var str = 'Patient Ledger Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#PatientLedgerReportTbl', user,1);
			});
	$("#PatientLedgerReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "bill_no"
						}, {
							"sName" : "bill Date"
						}, {
							"sName" : "receipt_id"
						}, {
							"sName" : "total_bill_amount"
						}, {
							"sName" : "total_discount_amount"
						}, {
							"sName" : "net_amount"
						}, {
							"sName" : "company_desc"
						}  ]
						

					});
}
//ARSDuesReportTbl
function ARSDuesReportTbl(user) {
	var str = 'ARS Dues Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ARSDuesReportTbl', user,1);
			});
	$("#ARSDuesReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Patient Category"
						}, {
							"sName" : "Ward"
						}, {
							"sName" : "Floor"
						}, {
							"sName" : "Bed"
						}, {
							"sName" : "Admission Date"
						}, {
							"sName" : "Admission Time"
						}, {
							"sName" : "Doctor"
						}, {
							"sName" : "Utilized amount"
						}, {
							"sName" : "Approval Amount"
						}, {
							"sName" : "WAP"
						}, {
							"sName" : "Case No"
						}, {
							"sName" : "Remarks"
						}  ]
						
					});
}
//CompanyWiseDisallowanceReportTbl
function CompanyWiseDisallowanceReportTbl(user) {
	var str = 'Company Wise Disallowance Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CompanyWiseDisallowanceReportTbl', user,1);
			});
	$("#CompanyWiseDisallowanceReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Corporate Payment ID"
						}, {
							"sName" : "Bill No."
						}, {
							"sName" : "Generated Date"
						}, {
							"sName" : "Net Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "Received Amount"
						}, {
							"sName" : "Disallowance"
						}, {
							"sName" : "TDS"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Outstanding Amount"
						}, {
							"sName" : "Payer Name"
						}  ]
						
					});
}
//CashDuesIPTbl
function CashDuesIPTbl(user) {
	var str = 'Cash Dues(IP) Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CashDuesIPTbl', user,1);
			});
	$("#CashDuesIPTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Encounter Type"	
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Bed"
						}, {
							"sName" : "Floor"
						}, {
							"sName" : "Ward"
						}, {
							"sName" : "Admission Date"
						}, {
							"sName" : "Doctor"
						}, {
							"sName" : "Utilized amount"
						}, {
							"sName" : "Deposit"
						}, {
							"sName" : "Receipt"
						}, {
							"sName" : "Balance"
						}, {
							"sName" : "Status"
						}, {
							"sName" : "Remarks"	
						}  ]
						
					});
}
//AllCompanySummaryReportTbl
function AllCompanySummaryReportTbl(user) {
	var str = 'All Company Summary Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#AllCompanySummaryReportTbl', user,1);
			});
	$("#AllCompanySummaryReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Company"
						}, {
							"sName" : "No.of Patients"
						}, {
							"sName" : "Total Bill Amount"	
						}, {
							"sName" : "Total Discount"
						}, {
							"sName" : "Total Adv/Co Payment"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "TAX"
						}, {
							"sName" : "Total Net Amount"
						} ]
						
					});
}
//ServiceWiseCollectionReportTbl
function ServiceWiseCollectionReportTbl(user) {
	var str = 'Service Wise Collection Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ServiceWiseCollectionReportTbl', user,1);
			});
	$("#ServiceWiseCollectionReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Service Name"	
						}, {
							"sName" : "Generated Date"
						}, {
							"sName" : "Generated Time"
						}, {
							"sName" : "Amount"
						}]
						
					});
}
function SpecialDepositLedgerReportTbl(user) {
	var str = 'Service Wise Collection Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#SpecialDepositLedgerReportTbl', user,1);
			});
	$("#SpecialDepositLedgerReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Deposit ID"	
						}, {
							"sName" : "Deposit Date"
						}, {
							"sName" : " Type of Transaction"
						}, {
							"sName" : "Amount"
						}]
						
					});
}
function RadiotherapyFractionsConsolidatedReportTbl(user) {
	var str = 'Radiotherapy Fractions Consolidated Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RadiotherapyFractionsConsolidatedReportTbl', user,1);
			});
	$("#RadiotherapyFractionsConsolidatedReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Service Name"	
						}, {
							"sName" : "ARS Count"
						}, {
							"sName" : "Cash Count"
						}, {
							"sName" : "Credit Count"
						}]
						
					});
}
function DoctorWiseRadiotherapyConsolidatedReportTbl(user) {
	var str = 'Doctor Wise Radiotherapy Consolidated Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DoctorWiseRadiotherapyConsolidatedReportTbl', user,1);
			});
	$("#DoctorWiseRadiotherapyConsolidatedReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Doctor Name"	
						}, {
							"sName" : "ARS Count"
						}, {
							"sName" : "Cash Count"
						}, {
							"sName" : "Credit Count"
						}]
						
					});
}
//RTDuesReportTbl
function RTDuesReportTbl(user) {
	var str = 'RT Dues Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RTDuesReportTbl', user,1);
			});
	$("#RTDuesReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "bill_no"
						}, {
							"sName" : "Start Date"
						}, {
							"sName" : "End Date"
						}, {
							"sName" : "prescribed_fraction"
						}, {
							"sName" : "utilized_fraction"
						}, {
							"sName" : "balance_fraction"
						}, {
							"sName" : "total_bill_amount"
						}, {
							"sName" : "amount_received"
						}, {
							"sName" : "Bill Status"
						}, {
							"sName" : "Doctor Name"
						}  ]
						
						});
}
//DiscountsPeriodReportTbl
function DiscountsperiodreportTbl(user) {
	var str = 'Discount Period Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DiscountsperiodreportTbl', user,1);
			});
	$("#DiscountsperiodreportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Bill No"	
						}, {
							"sName" : "Generated Date"
						}, {
							"sName" : "Company"
						}, {
							"sName" : "Total Amount"
						}, {
							"sName" : "Paid Amount"
						}, {
							"sName" : "Total Discount Amount"
						}, {
							"sName" : "Net Amount"		
						}, {
							"sName" : "Bill Status"				
						}]
						
					});
}
//RtservicefractionTbl
function RtservicefractionTbl(user) {
	var str = 'Rt Service Fraction';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RtservicefractionTbl', user,1);
			});
	$("#RtservicefractionTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Rt No"
						}, {
							"sName" : "Patient Name"	
						}, {
							"sName" : "Service Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Generated Date"	
						}]
						
					});
}
//RtdoctorfractionTbl
function RtdoctorfractionTbl(user) {
	var str = 'Rt Doctor Fraction';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RtdoctorfractionTbl', user,1);
			});
	$("#RtdoctorfractionTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Rt No"
						}, {
							"sName" : "Patient Name"	
						}, {
							"sName" : "Service Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Generated Date"	
						}]
						
					});
}
					
//ScrollReport
function ScrollReportTbl(user) {
	var str = 'Scroll Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ScrollReportTbl', user,1);
			});
	$("#ScrollReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "patient_name"
						}, {
							"sName" : "invoice_no"
						}, {
							"sName" : "receipt_no"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "credit"
						}, {
							"sName" : "cheque"
						}, {
							"sName" : "remarks"
						}  ]
						

					});
}
//CreditCardCollectionReportTbl
function CreditCardCollectionReportTbl(user) {
	var str = 'Credit Card Collection Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CreditCardCollectionReportTbl', user,1);
			});
	$("#CreditCardCollectionReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "patient_name"
						}, {
							"sName" : "invoice_no"
						}, {
							"sName" : "receipt_no"
						}, {
							"sName" : "Amount"
						}, {
							"sName" : "card_no"
						}, {
							"sName" : "cc_invoice_no"
						}, {
							"sName" : "tid_no"
						}  ]
						

					});
}
//ChequeCollectionsReportTbl
function ChequeCollectionsReportTbl(user) {
	var str = 'Cheque Collections Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ChequeCollectionsReportTbl', user,1);
			});
	$("#ChequeCollectionsReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "patient_name"
						}, {
							"sName" : "invoice_no"
						}, {
							"sName" : "receipt_no"
						}, {
							"sName" : "Amount"
						}, {
							"sName" : "cheque no"
						}, {
							"sName" : "cheque Date"
						}, {
							"sName" : "Bank Name"
						}  ]
						

					});
}
//CashBookReportTbl
function CashBookReportTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CashBookReportTbl', user,1);
			});
	$("#CashBookReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "patient_name"
						}, {
							"sName" : "invoice_no"
						}, {
							"sName" : "receipt_no"
						}, {
							"sName" : "Amount"
						}  ]
						

					});
}
//DepartmentWiseCollectionsDetailReportTbl
function DepartmentWiseCollectionsDetailReportTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DepartmentWiseCollectionsDetailReportTbl', user,1);
			});
	$("#DepartmentWiseCollectionsDetailReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "service_name"
						}, {
							"sName" : "dept"
						}, {
							"sName" : "pat_id"
						}, {
							"sName" : "pat_name"
						}, {
							"sName" : "gen_date"
						}, {
							"sName" : "epi_id"
						}, {
							"sName" : "bill_id"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "credit"
						}, {
							"sName" : "dis_amt"
						}, {
							"sName" : "net_amt"
						}  ]
						

					});
}
//DepartmentWiseserviceCollectionsReportTbl
function DepartmentWiseserviceCollectionsReportTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DepartmentWiseserviceCollectionsReportTbl', user,1);
			});
	$("#DepartmentWiseserviceCollectionsReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "service_name"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "ARS"
						}, {
							"sName" : "Others Credits"
						}, {
							"sName" : "No of Patients"
						}, {
							"sName" : "Cash Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "Discount Amount"
						}, {
							"sName" : "Net Amount"
						}  ]
						

					});
}
//DepartmentWiseCollectionsConsolidatedTbl
function DepartmentWiseCollectionsConsolidatedTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DepartmentWiseCollectionsConsolidatedTbl', user,1);
			});
	$("#DepartmentWiseCollectionsConsolidatedTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Department Name"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "ARS"
						}, {
							"sName" : "Others Credits"
						}, {
							"sName" : "No of Patients"
						}, {
							"sName" : "Cash Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "Discount Amount"
						}, {
							"sName" : "Net Amount"
						}  ]
						

					});
}
//CashDuesOPTbl
function CashDuesOPTbl(user) {
	var str = 'Cash Dues(IP) Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CashDuesOPTbl', user,1);
			});
	$("#CashDuesOPTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Bill No."
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Generated Date"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Gross amount"
						}, {
							"sName" : "discount_amount"
						}, {
							"sName" : "paid_amount"
						}, {
							"sName" : "dues_amount"
						}, {
							"sName" : "bill_status"
						}, {
							"sName" : "generated_by"
						} ]
						
					});
}
//IPDepartmentWiseCollectionsDetailReportTbl
function IPDepartmentWiseCollectionsDetailReportTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#IPDepartmentWiseCollectionsDetailReportTbl', user,1);
			});
	$("#IPDepartmentWiseCollectionsDetailReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "service_name"
						}, {
							"sName" : "dept"
						}, {
							"sName" : "pat_id"
						}, {
							"sName" : "pat_name"
						}, {
							"sName" : "gen_date"
						}, {
							"sName" : "epi_id"
						}, {
							"sName" : "bill_id"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "credit"
						}, {
							"sName" : "dis_amt"
						}, {
							"sName" : "net_amt"
						}  ]
						

					});
}
//IPDepartmentWiseServiceCollectionsReportTbl
function IPDepartmentWiseServiceCollectionsReportTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#IPDepartmentWiseServiceCollectionsReportTbl', user,1);
			});
	$("#IPDepartmentWiseServiceCollectionsReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "service_name"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "ARS"
						}, {
							"sName" : "Others Credits"
						}, {
							"sName" : "No of Patients"
						}, {
							"sName" : "Cash Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "Discount Amount"
						}, {
							"sName" : "Net Amount"
						}  ]
						

					});
}
//IPDepartmentWiseCollectionsConsolidatedTbl
function IPDepartmentWiseCollectionsConsolidatedTbl(user) {
	var str = 'Cash Book Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#IPDepartmentWiseCollectionsConsolidatedTbl', user,1);
			});
	$("#IPDepartmentWiseCollectionsConsolidatedTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Department Name"
						}, {
							"sName" : "cash"
						}, {
							"sName" : "ARS"
						}, {
							"sName" : "Others Credits"
						}, {
							"sName" : "No of Patients"
						}, {
							"sName" : "Cash Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "Discount Amount"
						}, {
							"sName" : "Net Amount"
						}  ]
						

					});
}
//CreditDuesReportTbl
function CreditDuesReportTbl(user) {
	var str = 'Credit Dues Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CreditDuesReportTbl', user,1);
			});
	$("#CreditDuesReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"	
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Ward"
						}, {
							"sName" : "Floor"
						}, {
							"sName" : "bed"
						}, {
							"sName" : "Admission Date"
						}, {
							"sName" : "Utilized amount"
						}, {
							"sName" : "Deposit"
						}, {
							"sName" : "Balance"
						}, {
							"sName" : "Status"
						}, {
							"sName" : "Remarks"	
						}, {
							"sName" : "Doctor"
						}  ]
						
					});
}
//CompanyWiseOutstandingReportTbl
function CompanyWiseOutstandingReportTbl(user) {
	var str = 'Company Wise Outstanding Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CompanyWiseOutstandingReportTbl', user,1);
			});
	$("#CompanyWiseOutstandingReportTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Bill No."
						}, {
							"sName" : "Generated Date"
						}, {
							"sName" : "Gross amount"
						}, {
							"sName" : "discount_amount"
						}, {
							"sName" : "paid_amount"
						}, {
							"sName" : "outstanding amt"
						} ]
						
					});
}
//OPCreditBillsListTbl
function OPCreditBillsListTbl(user) {
	var str = 'OP Credit Bills List';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#OPCreditBillsListTbl', user,1);
			});
	$("#OPCreditBillsListTbl")
			.dataTable(
					{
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
						"sDom" : 'W T<"clear">lfrtip',
						"bJQueryUI" : true,
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Bill Amount"	
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Co Payment"
						}, {
							"sName" : "net_amount"
						}, {
							"sName" : "approval amt"	
						}]
						
					});
}


			//ipFinalBillAmt,ipPaidBillAmt,ipDiscBillAmt,ipRefBillAmt,ipNetBillAmt,ipDueBillAmt
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			function abc1(value){
				if(value=='DoctorsWiseDailyReport'){
					document.getElementById('docID').style.display = "table-row";
				}else{
					document.getElementById('docID').style.display = "none";
				}
			}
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