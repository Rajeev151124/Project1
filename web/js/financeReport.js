var str = '';
function ipDischargeReport(user) {
	str = 'IP Discharge Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ipdDischargeReportTbl', user,1);
			});
	$("#ipdDischargeReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "episode Id"
						}, {
							"sName" : "speciality"
						}, {
							"sName" : "Admission Date"
						}, {
							"sName" : "Discharge Date"
						}, {
							"sName" : "payer name"
						}, {
							"sName" : "Bill No"		
						}, {
							"sName" : "Total Bill Amount"
						}, {
							"sName" : "Paid Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Refund"
						}, {
							"sName" : "Balance"
						}, {
							"sName" : "Patient Contribution"
						}, {
							"sName" : "Payer Contribution"
						}, {
							"sName" : "User Name"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0.00;
							var totalPaidAmt = 0.00;
							var totalDisAmt = 0.00;
							var totalRefundAmt = 0.00;
							var totBalAmt = 0.00;
							var payerCont = 0.00;
							var patCon = 0.00;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt += aaData[row[i]][9] * 1;
									totalPaidAmt += aaData[row[i]][10] * 1;
									totalDisAmt += aaData[row[i]][11] * 1;
									totalRefundAmt += aaData[row[i]][12] * 1;
									totBalAmt += aaData[row[i]][13] * 1;
									patCon += aaData[row[i]][14] * 1;
									payerCont += aaData[row[i]][15] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt
										.toFixed(2);
								document.getElementById("totalPaidAmt").innerHTML = totalPaidAmt
										.toFixed(2);
								document.getElementById("totalDisAmt").innerHTML = totalDisAmt
										.toFixed(2);
								document.getElementById("totalRefundAmt").innerHTML = totalRefundAmt
										.toFixed(2);
								document.getElementById("totalBalanceAmt").innerHTML = totBalAmt
										.toFixed(2);
								document.getElementById("patCont").innerHTML = patCon
										.toFixed(2);
								document.getElementById("payerCont").innerHTML = payerCont
										.toFixed(2);
							}
						}
					});
}

function DailyCollectionReport(user) {
	var str = 'Daily Collection Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DailyCollectionReport', user,1);
			});
	$("#DailyCollectionReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "sno"
						}, {
							"sName" : "pat_name"
						}, {
							"sName" : "pat_Id"
						}, {
							"sName" : "episode_Id"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Bill_No"
						}, {
							"sName" : "Deposit"
						}, {
							"sName" : "Settled Against Bill"
						}, {
							"sName" : "Paid Against Credit Bill"
						}, {
							"sName" : "Paid Amount"
						}, {
							"sName" : "Payment Mode"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "user_name"
						}, {
							"sName" : "Invoice No"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var deposit = 0.00;
							var incoming = 0.00;
							var credit = 0.00;
							var grandTtl = 0.00;
							var paidAmtTtl = 0.00;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									deposit += aaData[row[i]][6] * 1;
									incoming += aaData[row[i]][7] * 1;
									credit += aaData[row[i]][8] * 1;
									paidAmtTtl += aaData[row[i]][9] * 1;
								}
								grandTtl = deposit + incoming + credit;
								 document.getElementById("deposit").innerHTML=deposit.toFixed(2);
								 document.getElementById("incoming").innerHTML=incoming.toFixed(2);
								 document.getElementById("credit").innerHTML=credit.toFixed(2);
								// document.getElementById("grandTtl").innerHTML=grandTtl;
								document.getElementById("paidAmtTtl").innerHTML = paidAmtTtl.toFixed(2);
							}
						}
					});
}
function doctorWiseRevenueSummaryReport(user) {
	var str = 'Doctor Wise Revenue Summary Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#doctorWiseRevenueSummaryReportTbl', user,1);
			});
	$("#doctorWiseRevenueSummaryReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "sno"
						}, {
							"sName" : "DoctorName"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "SpltyCode"
						}, {
							"sName" : "NoOfBill"
						}, {
							"sName" : "GrossBill"
						}, {
							"sName" : "Paid Amount"
						}, {
							"sName" : "Discount Amount"
						}, {
							"sName" : "Cancelled Amount"
						}, {
							"sName" : "Outstanding Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var grossBill = 0.00;
							var paidAmount = 0.00;
							var disAmt = 0.00;
							var cancelAmt = 0.00;
							var outStdAmt = 0.00;
							var noOfBills = 0.00;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									noOfBills += aaData[row[i]][4] * 1;
									grossBill += aaData[row[i]][5] * 1;
									paidAmount += aaData[row[i]][6] * 1;
									disAmt += aaData[row[i]][7] * 1;
									cancelAmt += aaData[row[i]][8] * 1;
									outStdAmt += aaData[row[i]][9] * 1;
								}
								document.getElementById("noOfBillsRev").innerHTML = noOfBills;
								document.getElementById("grossBillIdRev").innerHTML = grossBill
										.toFixed(2);
								document.getElementById("paidAmountIdRev").innerHTML = paidAmount
										.toFixed(2);
								document.getElementById("disAmtIdRev").innerHTML = disAmt
										.toFixed(2);
								document.getElementById("cancelAmtIdRev").innerHTML = cancelAmt
										.toFixed(2);
								document.getElementById("outStdAmtIdRev").innerHTML = outStdAmt
										.toFixed(2);
							}
						}

					});
}

function DailyRefundReport(user) {
	var str = 'Daily Refund Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DailyRefundReport', user);
			});
	$("#DailyRefundReport").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
				"aoColumns" : [ {
					"sName" : "sno"
				}, {
					"sName" : "Id"
				}, {
					"sName" : "episode_Id"
				}, {
					"sName" : "pat_name"
				}, {
					"sName" : "Recipt_no"
				}, {
					"sName" : "Recipt_vocher_no"
				}, {
					"sName" : "Refund_amount"
				}, {
					"sName" : "user_name"
				}, {
					"sName" : "Authorised_by"
				} ]
			});
}
function DailySummary(user) {
	var str = 'Daily Summary';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DailySummary', user,1);
			});
	$("#DailySummary").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
			});
}
function UserWiseDailyCollections(user) {
	var str = 'User Wise Daily Collections';
	$("#pdf").live(
			'click',
			function() {
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#UserWiseDailyCollections', user);
			});
	$("#UserWiseDailyCollections").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
				"aoColumns" : [ {
					"sName" : "","bSortable":false
				}, {
					"sName" : "Sno","bSortable":false
				},{
					"sName" : "User Name","bSortable":false
				}, {
					"sName" : "Description","bSortable":false
				}, {
					"sName" : "Cash","bSortable":false
				}, {
					"sName" : "Credit/DebitCard","bSortable":false
				}, {
					"sName" : "Cheque","bSortable":false
				}, {
					"sName" : "Neft","bSortable":false
				}, {
					"sName" : "Total","bSortable":false
				},

				{
					"sName" : "Total","bSortable":false
				},
				
				{
					"sName" : "Total","bSortable":false
				}
				
				
				
				]
			 ,
			  "fnFooterCallback": function ( nRow, aaData, iStart, iEnd,
			  aiDisplay ) { var row = aiDisplay.toString().split(","); var
			  TotalCollections = 0; var CashsSum = 0; var CreditsSum = 0; var
			  DebitsSum = 0; var RefundsSum = 0; var NetCollectionsSum = 0; var sumOFAllvalues =0;
			  if(row.length>=1 && aiDisplay.toString()!=""){ for ( var i=0 ; i<row.length;
			 i++ ){  //alert(aaData[row[i]][3]);
			 if(aaData[row[i]][3]=="GRAND TOTAL"){
			 TotalCollections += aaData[row[i]][4]*1;
			 CashsSum +=aaData[row[i]][5]*1; CreditsSum += aaData[row[i]][6]*1; DebitsSum +=
			  aaData[row[i]][7]*1; RefundsSum += aaData[row[i]][8]*1;
			  NetCollectionsSum += aaData[row[i]][9]*1;  sumOFAllvalues +=aaData[row[i]][10]*1;}
			  document.getElementById("sumOfTotalCollections").innerHTML=TotalCollections.toFixed(2);
			  document.getElementById("sumOfCashs").innerHTML=CashsSum.toFixed(2);
			  document.getElementById("sumOfCredits").innerHTML=CreditsSum.toFixed(2);
			  document.getElementById("sumOfDebits").innerHTML=DebitsSum.toFixed(2);
			  document.getElementById("sumOfRefunds").innerHTML=RefundsSum.toFixed(2);
			  document.getElementById("sumOfNetCollections").innerHTML=NetCollectionsSum.toFixed(2);
			  document.getElementById("sumOfAllValues").innerHTML=sumOFAllvalues.toFixed(2);
			}
			  
			}
         }	
	});
			
}
function UserWiseDailyCollectionReport(user, etype) {
	
	var str ='User Wise Daily Collection Report';
	if(etype!=null && !etype===('')){
	str=str+' for '+eType;
	}
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#UserWiseDailyCollectionReport', user,1);
			});
	$("#UserWiseDailyCollectionReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Cashier Name"
						}, {
							"sName" : "No Of Receipts"
						}, {
							"sName" : "Total Collection"
						}, {
							"sName" : "Cash"
						}, {
							"sName" : "CC"
						}, {
							"sName" : "Cheque"
						}, {
							"sName" : "DC"
						}, {
							"sName" : "NEFT"
						},{
							"sName" : "Deposit"
						}, {
							"sName" : "Refund"
						}, {
							"sName" : "net collections"
						},
						
						{
							"sName" : "net collections"
						},
						
						{
							"sName" : "net collections"
						},
						
						{
							"sName" : "net collections"
						}

						],

						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var TotalCollections = 0;
							var CashsSum = 0;
							var chequeSum=0;
							var CreditsSum = 0;
							var DebitsSum = 0;
							var neftSum	=	0;
							var depositSum	=	0;
							var RefundsSum = 0;
							var chequeRefundsSum = 0;
							var onlineRefundsSum = 0;
							var chequeRefundsSum1 = 0;
							var chequeRefundsSum11 = 0;
							//var NetCollectionsSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									TotalCollections += aaData[row[i]][3] * 1;
									CashsSum += aaData[row[i]][4] * 1;
									chequeSum += aaData[row[i]][5] * 1;
									CreditsSum += aaData[row[i]][6] * 1;
									DebitsSum += aaData[row[i]][7] * 1;
									neftSum += aaData[row[i]][8] * 1;
									depositSum += aaData[row[i]][9] * 1;
									RefundsSum += aaData[row[i]][10] * 1;
									chequeRefundsSum += aaData[row[i]][11] * 1;
									onlineRefundsSum += aaData[row[i]][12] * 1;
									chequeRefundsSum1 += aaData[row[i]][13] * 1;
									chequeRefundsSum11 += aaData[row[i]][14] * 1;
									//NetCollectionsSum += aaData[row[i]][12] * 1;
									
								}
								document.getElementById("sumOfTotalCollections").innerHTML = TotalCollections.toFixed(2);
								document.getElementById("sumOfCashs").innerHTML = CashsSum.toFixed(2);
								document.getElementById("sumOfCheques").innerHTML = chequeSum.toFixed(2);
								document.getElementById("sumOfCredits").innerHTML = CreditsSum.toFixed(2);
								document.getElementById("sumOfDebits").innerHTML = DebitsSum.toFixed(2);
								document.getElementById("sumOfNEFT").innerHTML = neftSum.toFixed(2);
								document.getElementById("sumOfDeposit").innerHTML = depositSum.toFixed(2);
								document.getElementById("sumOfRefunds").innerHTML = RefundsSum.toFixed(2);
								document.getElementById("sumOfchequeRefunds").innerHTML = chequeRefundsSum.toFixed(2);
								document.getElementById("sumOfonlineRefunds").innerHTML = onlineRefundsSum.toFixed(2);
								document.getElementById("sumOfNetCollections1").innerHTML = chequeRefundsSum1.toFixed(2);
								document.getElementById("sumOfNetCollections11").innerHTML = chequeRefundsSum11.toFixed(2);
								//document.getElementById("sumOfNetCollections").innerHTML = NetCollectionsSum.toFixed(2);
							}
						}
					});
}

function paymentModeDetailsReportTbl(user) {
	var str = 'Payment Mode Details Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#paymentModeDetailsReportTbl', user,1);
			});
	$("#paymentModeDetailsReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Reciept Id"
						}, {
							"sName" : "Payment Type"
						}, {
							"sName" : "Amount"
						}, {
							"sName" : "Batch No"
						}, {
							"sName" : "Payment Mode Desc"
						}, {
							"sName" : "Bank "	
						}, {
							"sName" : "Card Holder Name"
						}, {
							"sName" : "Card No"
						}, {
							"sName" : "Card Type"
						}, {
							"sName" : "Approval  no"
						}, {
							"sName" : "TID No"	
						}, {
							"sName" : "Remarks"	
						}, {
							"sName" : "EFT REF"	
						
						}  ]
						

					});
}
function corporatepaymentReportTbl(user) {
	var str = 'Corporate Payment Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#corporatepaymentReportTbl', user,1);
			});
	$("#corporatepaymentReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "S.No"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Admission Date"
						}, {
							"sName" : "Discharge date"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Total Bill Amount"
						}, {
							"sName" : "Patient Paid Amount"
						}, {
							"sName" : "Credit Amount"
						}, {
							"sName" : "TDS"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "DisAllowance"	
						}, {
							"sName" : "Deductions"	
						}, {
							"sName" : "Remarks"	
						}, {
							"sName" : "Payment Mode"	
						}, {
							"sName" : "Bank"	
						}, {
							"sName" : "Received Amount"	
						}, {
							"sName" : "Amount Received Date"	
						}, {
							"sName" : "Reference No"	
						}, {
							"sName" : "OPT1 Ref No"	
						}, {
							"sName" : "OPT2 Ref No"	
						},{
							"sName" : "patient_type"	
						}  ]
						

					});
}
function DoctorsWiseDailyRevenue(user) {
	var str = 'Doctors Wise Daily Revenue';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DoctorsWiseDailyRevenue', user,1);
			});
	$("#DoctorsWiseDailyRevenue")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "patient Name"
						}, {
							"sName" : "Patient ID"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "DR ID NO"
						}, {
							"sName" : "splty"
						}, {
							"sName" : "splty No"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discout amount"
						}, {
							"sName" : "refund amount"
						}, {
							"sName" : "Net amount"
						}, {
							"sName" : "Discount authorized by"
						}, {
							"sName" : "Remarks"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountTotalSum = 0;
							var discoutTotalSum = 0;
							var cancelledAmoutTotalSum = 0;
							var netAmountTotalSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountTotalSum += aaData[row[i]][9] * 1;
									discoutTotalSum += aaData[row[i]][10] * 1;
									cancelledAmoutTotalSum += aaData[row[i]][11] * 1;
									netAmountTotalSum += aaData[row[i]][12] * 1;
								}
								document.getElementById("billAmountTotal").innerHTML = billAmountTotalSum
										.toFixed(2);
								document.getElementById("discoutTotal").innerHTML = discoutTotalSum
										.toFixed(2);
								document.getElementById("cancelledAmoutTotal").innerHTML = cancelledAmoutTotalSum
										.toFixed(2);
								document.getElementById("netAmountTotal").innerHTML = netAmountTotalSum
										.toFixed(2);
							}
						}
					});
}
function RegistrationOverDue(user) {
	var str = 'Registration Over Due';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RegistrationOverDue', user,1);
			});
	$("#RegistrationOverDue").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
				"aoColumns" : [ {
					"sName" : "Sno"
				}, {
					"sName" : "patientID"
				}, {
					"sName" : "Patient Name"
				}, {
					"sName" : "Age"
				}, {
					"sName" : "Mobile No"
				}, {
					"sName" : "Email"
				}, {
					"sName" : "Registration Name"
				} ]
			});
}

function DoctorsWiseDailyReport(user) {
	var str = 'Doctors Wise Daily Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DoctorsWiseDailyReport', user,1);
			});
	$("#DoctorsWiseDailyReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "DR ID NO"
						}, {
							"sName" : "splty"
						}, {
							"sName" : "splty No"
						}, {
							"sName" : "Patient ID No"
						}, {
							"sName" : "patient Name"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "Payment_Mode"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discout amount"
						}, {
							"sName" : "refund amount"
						}, {
							"sName" : "Net amount"
						}, {
							"sName" : "Discount authorized by"
						}, {
							"sName" : "Remarks"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountTotalSum = 0;
							var discoutTotalSum = 0;
							var cancelledAmoutTotalSum = 0;
							var netAmountTotalSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountTotalSum += aaData[row[i]][10] * 1;
									discoutTotalSum += aaData[row[i]][11] * 1;
									cancelledAmoutTotalSum += aaData[row[i]][12] * 1;
									netAmountTotalSum += aaData[row[i]][13] * 1;
								}
								document.getElementById("billAmountTotal45").innerHTML = billAmountTotalSum
										.toFixed(2);
								document.getElementById("discoutTotal45").innerHTML = discoutTotalSum
										.toFixed(2);
								document
										.getElementById("cancelledAmoutTotal45").innerHTML = cancelledAmoutTotalSum
										.toFixed(2);
								document.getElementById("netAmountTotal45").innerHTML = netAmountTotalSum
										.toFixed(2);
							}
						}

					});
}
function doctorWiseSummerRevenue(user) {
	var str = 'Doctor Wise Summer Revenue';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#doctorWiseSummerRevenue', user,1);
			});
	$("#doctorWiseSummerRevenue")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Doctor Id"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Splty Code"
						}, {
							"sName" : "No Of Bills"
						}, {
							"sName" : "Gross Bill"
						}, {
							"sName" : "Paid Bill"
						}, {
							"sName" : "Outstanding"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalNoOfBillsSum = 0;
							var totalGrossBillSum = 0;
							var totalPaidSum = 0;
							var totalOutStandingSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalNoOfBillsSum += aaData[row[i]][5] * 1;
									totalGrossBillSum += aaData[row[i]][6] * 1;
									totalPaidSum += aaData[row[i]][7] * 1;
									totalOutStandingSum += aaData[row[i]][8] * 1;
								}
								document.getElementById("totalNoOfBills").innerHTML = totalNoOfBillsSum;
								document.getElementById("totalGrossBill").innerHTML = totalGrossBillSum
										.toFixed(2);
								document.getElementById("totalPaid").innerHTML = totalPaidSum
										.toFixed(2);
								document.getElementById("totalOutStanding").innerHTML = totalOutStandingSum
										.toFixed(2);
							}
						}
					});
}
function allDoctorsWiseDailyRevenueForOpd(user) {
	var str = 'All Doctors Wise Daily Revenue For Opd';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#AllDoctorsWiseDailyRevenueForOpd', user,1);
			});
	$("#AllDoctorsWiseDailyRevenueForOpd")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Receipt No"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Net Amount"
						}, {
							"sName" : "Cancellation"
						}, {
							"sName" : "User Name"
						} ],

						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountSum = 0;
							var disAmountSum = 0;
							var refundAmountSum = 0;
							var netAmountSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountSum += aaData[row[i]][7] * 1;
									disAmountSum += aaData[row[i]][8] * 1;
									refundAmountSum += aaData[row[i]][9] * 1;
									netAmountSum += aaData[row[i]][10] * 1;
								}
								document.getElementById("grandtotalBillAmount").innerHTML = billAmountSum
										.toFixed(2);
								document.getElementById("grandtotalDisAmount").innerHTML = disAmountSum
										.toFixed(2);
								document
										.getElementById("grandtotalRefundAmount").innerHTML = refundAmountSum
										.toFixed(2);
								document.getElementById("grandtotalNetAmount").innerHTML = netAmountSum
										.toFixed(2);
							}
						}
					});
}
function allDoctorsWiseDailyForOpdCorporate(user) {
	var str = 'All Doctors Wise Daily For Opd Corporate';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#AllDoctorsWiseDailyForOpdCorporate', user,1);
			});
	$("#AllDoctorsWiseDailyForOpdCorporate")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Receipt No"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Net Amount"
						}, {
							"sName" : "Cancellation"
						}, {
							"sName" : "User Name"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var opdCorpBillAmtSum = 0;
							var opdCorpDisAmtSum = 0;
							var opdCorpRefAmtSum = 0;
							var opdCorpNetAmtSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									opdCorpBillAmtSum += aaData[row[i]][7] * 1;
									opdCorpDisAmtSum += aaData[row[i]][8] * 1;
									opdCorpRefAmtSum += aaData[row[i]][9] * 1;
									opdCorpNetAmtSum += aaData[row[i]][10] * 1;
								}
								document.getElementById("opdCorpBillAmt").innerHTML = opdCorpBillAmtSum
										.toFixed(2);
								document.getElementById("opdCorpDisAmt").innerHTML = opdCorpDisAmtSum
										.toFixed(2);
								document.getElementById("opdCorpRefAmt").innerHTML = opdCorpRefAmtSum
										.toFixed(2);
								document.getElementById("opdCorpNetAmt").innerHTML = opdCorpNetAmtSum
										.toFixed(2);
							}
						}
					});
}
function allDoctorsWiseDailyRevenueForIpd(user) {
	var str = 'Doctors Wise Ipd Revenue ';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#AllDoctorsWiseDailyRevenueForIpd', user,1);
			});
	$("#AllDoctorsWiseDailyRevenueForIpd")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Receipt No"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Net Amount"
						}, {
							"sName" : "User Name"
						} ],

						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountSum = 0;
							var disAmountSum = 0;
							var netAmountSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountSum += aaData[row[i]][7] * 1;
									disAmountSum += aaData[row[i]][8] * 1;
									netAmountSum += aaData[row[i]][9] * 1;
								}
								document.getElementById("grandtotalBillAmount1").innerHTML = billAmountSum.toFixed(2);
								document.getElementById("grandtotalDisAmount1").innerHTML = disAmountSum.toFixed(2);
								document.getElementById("grandtotalNetAmount1").innerHTML = netAmountSum.toFixed(2);
							}
						}

					});
}
function allDoctorsWiseDailyRevenueForOutStanding(user) {
	var str = 'All Doctors Wise Daily Revenue For OutStanding';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#AllDoctorsWiseDailyRevenueForOutStanding', user,1);
			});
	$("#AllDoctorsWiseDailyRevenueForOutStanding")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "OutStanding Amount"
						}, {
							"sName" : "Authorized By"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountSum += aaData[row[i]][6] * 1;
								}
								document.getElementById("totOutStdAmount").innerHTML = billAmountSum
										.toFixed(2);
							}
						}

					});
}

function doctorsWiseDailyRevenueSum(user) {
	var str = 'Doctors Wise Revenue Summary Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DoctorsWiseDailyRevenueSum', user,1);
			});
	$("#DoctorsWiseDailyRevenueSum")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Doctor Id"
						}, {
							"sName" : "Speciality"
						}, {
							"sName" : "Speciality Code"
						}, {
							"sName" : "Bill AMount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Refund"
						}, {
							"sName" : "Net Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var billAmountSum = 0;
							var discountAmountSum = 0;
							var refundAmountSum = 0;
							var netAmountSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									billAmountSum += aaData[row[i]][5] * 1;
									discountAmountSum += aaData[row[i]][6] * 1;
									refundAmountSum += aaData[row[i]][7] * 1;
									netAmountSum += aaData[row[i]][8] * 1;
								}
								document.getElementById("totBillAmount").innerHTML = billAmountSum
										.toFixed(2);
								document.getElementById("totDiscountAmount").innerHTML = discountAmountSum
										.toFixed(2);
								document.getElementById("totRefundAmount").innerHTML = refundAmountSum
										.toFixed(2);
								document.getElementById("totNetAmount").innerHTML = netAmountSum
										.toFixed(2);
							}
						}

					});
}

function doctorsWiseOutPatientsSum(user) {
	var str = 'Doctors Wise Out-Patients Sum';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DoctorsWiseOutPatientsSum', user,1);
			});
	$("#DoctorsWiseOutPatientsSum")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Doctor Id"
						}, {
							"sName" : "Speciality"
						}, {
							"sName" : "Speciality Code"
						}, {
							"sName" : "New Patients"
						}, {
							"sName" : "FollowUps Patients"
						}, {
							"sName" : "Free Visit Patients"
						}, {
							"sName" : "Referred"
						}, {
							"sName" : "Total"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var newPatientsSum = 0;
							var followPatientsSum = 0;
							var freePatientsSum = 0;
							var refPatientsSum = 0;
							var patientsSum = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									newPatientsSum += aaData[row[i]][5] * 1;
									followPatientsSum += aaData[row[i]][6] * 1;
									freePatientsSum += aaData[row[i]][7] * 1;
									refPatientsSum += aaData[row[i]][8] * 1;
									patientsSum += aaData[row[i]][9] * 1;
								}
								document.getElementById("totNewPatients").innerHTML = newPatientsSum;
								document.getElementById("totFollowPatients").innerHTML = followPatientsSum;
								document.getElementById("totFreePatients").innerHTML = freePatientsSum;
								document.getElementById("totRefPatients").innerHTML = refPatientsSum;
								document.getElementById("totPatients").innerHTML = patientsSum;
							}
						}

					});
}

function serviceWiseReport(user) {
	var str = 'Service Wise Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ServiceWiseReport', user,1);
			});
	$("#ServiceWiseReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Dept Name"
						}, {
							"sName" : "Dept Code"
						}, {
							"sName" : "Sub Dept Name"
						}, {
							"sName" : "Sub Dept Code"
						}, {
							"sName" : "Service Name"
						}, {
							"sName" : "Service Code"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Doctor Id"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "Bill Amount"//12
						}, {
							"sName" : "Discount"//13
						}, {
							"sName" : "Net Bill Amount"//14
						}, {
							"sName" : "Patient Contribution"//15
						}, {
							"sName" : "Patient Paid"//16
						}, {
							"sName" : "Payer Contribution"	//17
						}, {
							"sName" : "Corporate Discount"//18
						}, {
							"sName" : "Corporate Paid"//19
						}, {
							"sName" : "Ref name"//20
						}, {
							"sName" : "ref dept"//21
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0;
							var totalDisAmt = 0;
							var totalNetAmt = 0;
							var totalPatientContribution  = 0;
							var totalPatientPaid = 0;
							var totalPayerContribution  = 0;
							var totalCorporateDiscount  = 0;
							var totalCorporatePaid = 0;
							console.log("row.length : "+row.length);
							
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
								console.log("aaData[row[i]][12] : "+aaData[row[i]][13]);
									totalBillAmt += aaData[row[i]][13] * 1;
									totalDisAmt += aaData[row[i]][14] * 1;
									totalNetAmt += aaData[row[i]][15] * 1;
									totalPatientContribution += aaData[row[i]][16] * 1;
									totalPatientPaid += aaData[row[i]][17] * 1;
									totalPayerContribution += aaData[row[i]][18] * 1;
									totalCorporateDiscount += aaData[row[i]][19] * 1;
									totalCorporatePaid += aaData[row[i]][20] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt.toFixed(2);
								document.getElementById("totalDisAmt").innerHTML = totalDisAmt.toFixed(2);
								document.getElementById("totalNetAmt").innerHTML = totalNetAmt.toFixed(2);
								document.getElementById("totalPatientContribution").innerHTML = totalPatientContribution.toFixed(2);
								document.getElementById("totalPatientPaid").innerHTML = totalPatientPaid.toFixed(2);
								document.getElementById("totalPayerContribution").innerHTML = totalPayerContribution.toFixed(2);
								document.getElementById("totalCorporateDiscount").innerHTML = totalCorporateDiscount.toFixed(2);
								document.getElementById("totalCorporatePaid").innerHTML = totalCorporatePaid.toFixed(2);										
							}
						}
					});
}

function inpatientsAdmittedReports(user) {
	var str = 'Inpatients Admitted Reports';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#InpatientsAdmittedReports', user,1);
			});
	$("#InpatientsAdmittedReports")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Encounter"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Date"
						}, {
							"sName" : "Doctor Code"
						}, {
							"sName" : "SPLTY Code"
						}, {
							"sName" : "SPLTY Name"
						}, {
							"sName" : "Nursing Station"
						}, {
							"sName" : "Room Type"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "PaidAmt"
						}, {
							"sName" : "PatientContributeAmt"
						}, {
							"sName" : "PayerContributeAmt"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totPaidAmt = 0;
							var totPatientAmt = 0;
							var totPayerAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totPaidAmt += aaData[row[i]][12] * 1;
									totPatientAmt += aaData[row[i]][13] * 1;
									totPayerAmt += aaData[row[i]][14] * 1;
								}
								document.getElementById("totPaidAmount").innerHTML = totPaidAmt
										.toFixed(2);
								document.getElementById("totPatientAmount").innerHTML = totPatientAmt
										.toFixed(2);
								document.getElementById("totPayerAmount").innerHTML = totPayerAmt
										.toFixed(2);
							}
						}
					});
}

function serviceWiseSumReport(user) {
	var str = 'Service Wise Sum Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ServiceWiseSumReport', user,1);
			});
	$("#ServiceWiseSumReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Dept Name"
						}, {
							"sName" : "Dept Code"
						}, {
							"sName" : "Sub Dept Name"
						}, {
							"sName" : "Sub Dept Code"
						}, {
							"sName" : "Service Name"
						}, {
							"sName" : "Service Code"
						}, {
							"sName" : "Quantity"
						}, {
							"sName" : "Final Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Cancelled"
						}, {
							"sName" : "Net Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0;
							var totalDisAmt = 0;
							var totalCancelAmt = 0;
							var totalNetAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt += aaData[row[i]][8] * 1;
									totalDisAmt += aaData[row[i]][9] * 1;
									totalCancelAmt += aaData[row[i]][10] * 1;
									totalNetAmt += aaData[row[i]][11] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt
										.toFixed(2);
								document.getElementById("totalDisAmt").innerHTML = totalDisAmt
										.toFixed(2);
								document.getElementById("totalCancelAmt").innerHTML = totalCancelAmt
										.toFixed(2);
								document.getElementById("totalNetAmt").innerHTML = totalNetAmt
										.toFixed(2);
							}
						}
					});
}

function opBillRegisterReport(user) {
	var str = 'OP Bill Register Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#OPBillRegisterReport', user,1);
			});
	$("#OPBillRegisterReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalOpBillAmt = 0;
							var totalPaidAmount = 0;
							var totalDisAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									// console.log("row data :: i : "+i+" == "+aaData[row[i]][10]);
									totalOpBillAmt += aaData[row[i]][10] * 1;
									totalPaidAmount +=aaData[row[i]][11] * 1;
									totalDisAmt += aaData[row[i]][12] * 1;
								}
								document.getElementById("totalOpBillAmt").innerHTML = totalOpBillAmt
										.toFixed(2);
								document.getElementById("totalPaidAmount").innerHTML = totalPaidAmount
										.toFixed(2);
								document.getElementById("totalOpDisAmt").innerHTML = totalDisAmt
										.toFixed(2);
							}

						}
					});
}

function opBillCancelReport(user) {
	var str = 'OP Bill Cancellation Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#OPBillCancellationReport', user,1);
			});

	$("#OPBillCancellationReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalCanAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalCanAmt += aaData[row[i]][8] * 1;
								}
								document.getElementById("totalOpCanAmt").innerHTML = totalCanAmt
										.toFixed(2);
							}
						}
					});
}

function specialityWiseSummaryReport(user) {
	var str = 'Speciality Wise Summary Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#specialityWiseSummaryReport', user,1);
			});
	$("#specialityWiseSummaryReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var opBillAmt = 0;
							var opDiscAmt = 0;
							var opCancAmt = 0;
							var opNetAmt = 0;
							var ipBillAmt = 0;
							var ipDiscAmt = 0;
							var ipCancAmt = 0;
							var ipNetAmt = 0;

							var totalNetAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									opBillAmt += aaData[row[i]][4] * 1;
									opDiscAmt += aaData[row[i]][5] * 1;
									opCancAmt += aaData[row[i]][6] * 1;
									opNetAmt += aaData[row[i]][7] * 1;
									ipBillAmt += aaData[row[i]][9] * 1;
									ipDiscAmt += aaData[row[i]][10] * 1;
									ipCancAmt += aaData[row[i]][11] * 1;
									ipNetAmt += aaData[row[i]][12] * 1;
									totalNetAmt += aaData[row[i]][13] * 1;
								}
								document.getElementById("opBillAmt").innerHTML = opBillAmt
										.toFixed(2);
								document.getElementById("opDiscAmt").innerHTML = opDiscAmt
										.toFixed(2);
								document.getElementById("opCancAmt").innerHTML = opCancAmt
										.toFixed(2);
								document.getElementById("opNetAmt").innerHTML = opNetAmt
										.toFixed(2);
								document.getElementById("ipBillAmt").innerHTML = ipBillAmt
										.toFixed(2);
								document.getElementById("ipDiscAmt").innerHTML = ipDiscAmt
										.toFixed(2);
								document.getElementById("ipCancAmt").innerHTML = ipCancAmt
										.toFixed(2);
								document.getElementById("ipNetAmt").innerHTML = ipNetAmt
										.toFixed(2);
								document.getElementById("totalNetAmt").innerHTML = totalNetAmt
										.toFixed(2);
							}
						}
					});
}

function oPBillDueReport(user) {
	var str = 'OP Bill Due Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#OPBillDueReportTbl', user,1);
			});
	$("#OPBillDueReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						},{
							"sName" : "Date"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Receipt id"
						}, {
							"sName" : "payer Name"
						}, {
							"sName" : "Final Bill Amount"
						}, {
							"sName" : "Discount Amount"
						},{
							"sName" : "Received Amount"
						}, {
							"sName" : "Due Amount"
						}, {
							"sName" : "User Name"
						},{
							"sName" : "authorize_date"
						}

						],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalOpBillAmt = 0;
							var totalOpDisAmt = 0;
							var totalOpRecvAmt = 0;
							var totalOpDueAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalOpBillAmt += aaData[row[i]][9] * 1;
									totalOpDisAmt += aaData[row[i]][10] * 1;
									totalOpRecvAmt += aaData[row[i]][11] * 1;
									totalOpDueAmt += aaData[row[i]][12] * 1;
								}
								document.getElementById("totalOpBillAmt").innerHTML = totalOpBillAmt.toFixed(2);
								document.getElementById("totalOpDisAmt").innerHTML = totalOpDisAmt.toFixed(2);
								document.getElementById("totalOpRecvAmt").innerHTML = totalOpRecvAmt.toFixed(2);
								document.getElementById("totalOpDueAmt").innerHTML = totalOpDueAmt.toFixed(2);
							}
						}
					});
}
function opPharBillDueReport(user) {
	var str = 'OP Pharmacy Bill Due Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#OpPharBillDueReportTbl', user,1);
			});
	$("#OpPharBillDueReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						},{
							"sName" : "episode_id"
						},  {
							"sName" : "Date"
						},{
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Receipt id"
						}, {
							"sName" : "payer Name"
						}, {
							"sName" : "Final Bill Amount"
						}, {
							"sName" : "Discount Amount"
						},{
							"sName" : "Received Amount"
						}, {
							"sName" : "Due Amount"
						}, {
							"sName" : "User Name"
						},{
							"sName" : "authorize_date"
						}

						],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalOpBillAmt = 0;
							var totalOpDisAmt = 0;
							var totalOpRecvAmt = 0;
							var totalOpDueAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalOpBillAmt += aaData[row[i]][9] * 1;
									totalOpDisAmt += aaData[row[i]][10] * 1;
									totalOpRecvAmt += aaData[row[i]][11] * 1;
									totalOpDueAmt += aaData[row[i]][12] * 1;
								}
								document.getElementById("totalOpBillAmt").innerHTML = totalOpBillAmt.toFixed(2);
								document.getElementById("totalOpDisAmt").innerHTML = totalOpDisAmt.toFixed(2);
								document.getElementById("totalOpRecvAmt").innerHTML = totalOpRecvAmt.toFixed(2);
								document.getElementById("totalOpDueAmt").innerHTML = totalOpDueAmt.toFixed(2);
							}
						}
					});
}
//ipbill due report
function iPBillDueReportFun(user) {
	var str = 'IP Bill Due Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#iPBillDueReportTbl', user,1);
			});
	$("#iPBillDueReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [
						{
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						},{
							"sName" : "Patient Name"
						}, {
							"sName" : "episode_id"
						}, {
							"sName" : "generatedDate"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "department"
						}, {
							"sName" : "floor"
						}, {
							"sName" : "rate"
						}, {
							"sName" : "bed name"
						}, {
							"sName" : "payer Name"
						}, {
							"sName" : "Final Bill Amount"
						}, {
							"sName" : "Discount Amount"
						},{
							"sName" : "Received Amount"
						}, {
							"sName" : "Due Amount"
						}, {
							"sName" : "authorize_by"
						},{
							"sName" : "authorize_date"
						}

						],
					/*	"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalipBillAmt = 0;
							var totalipDisAmt = 0;
							var totalipRecvAmt = 0;
							var totalipDueAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalipBillAmt += aaData[row[i]][9] * 1;
									totalipDisAmt += aaData[row[i]][10] * 1;
									totalipRecvAmt += aaData[row[i]][11] * 1;
									totalipDueAmt += aaData[row[i]][12] * 1;
								}
								document.getElementById("totalIpBillAmt").innerHTML = totalipBillAmt.toFixed(2);
								document.getElementById("totalIpDisAmt").innerHTML = totalipDisAmt.toFixed(2);
								document.getElementById("totalIpRecvAmt").innerHTML = totalipRecvAmt.toFixed(2);
								document.getElementById("totalIpDueAmt").innerHTML = totalipDueAmt.toFixed(2);
							}
						}*/
					});
}
function SalesReport(user) {
	var str = 'Sales Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#SalesReport', user,1);
			});
	$("#SalesReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient name"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Invoice No"
						}, {
							"sName" : "Invoice Date"
						}, {
							"sName" : "Dept Name"
						},/* {
							"sName" : "Dept Code"
						}, {
							"sName" : "Sub Dept Name"
						}, {
							"sName" : "Sub Dept Code"
						}, {
							"sName" : "Service Code"
						}, */{
							"sName" : "Service Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Doctor Id"
						}, {
							"sName" : "Bill Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0;
							var totalDisAmt = 0;
							var totalCancelAmt = 0;
							var totalNetAmt = 0;
							var totalCashPaid = 0;
							var totalCreditPaid = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt += aaData[row[i]][10] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt.toFixed(2);
							}
						}
					});
}

function TotalSalesReport(user) {
	var str = 'Total Sales Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#TotalSalesReport', user,1);
			});
	$("#TotalSalesReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Bill No"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Encounter Id"
						}, {
							"sName" : "Payer"
						}, {
							"sName" : "Bill Type"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Cancelled Amount"
						}, {
							"sName" : "Net Amount"
						}, {
							"sName" : "Paid Amount"
						}, {
							"sName" : "OutStanding Amount"
						}, {
							"sName" : "Patient Contribution"
						}, {
							"sName" : "Payer Contribution"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0;
							var totalDisAmt = 0;
							var totalCancelAmt = 0;
							var totalNetAmt = 0;
							var totalPaidAmt = 0;
							var outstandAmt = 0;
							var patCont = 0;
							var payerCont = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt += aaData[row[i]][8] * 1;
									totalDisAmt += aaData[row[i]][9] * 1;
									totalCancelAmt += aaData[row[i]][10] * 1;
									totalNetAmt += aaData[row[i]][11] * 1;
									totalPaidAmt += aaData[row[i]][12] * 1;
									outstandAmt += aaData[row[i]][13] * 1;
									patCont += aaData[row[i]][14] * 1;
									payerCont += aaData[row[i]][15] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt
										.toFixed(2);
								document.getElementById("totalDisAmt").innerHTML = totalDisAmt
										.toFixed(2);
								document.getElementById("totalCancelAmt").innerHTML = totalCancelAmt
										.toFixed(2);
								document.getElementById("totalNetAmt").innerHTML = totalNetAmt
										.toFixed(2);
								document.getElementById("totalPaidAmt").innerHTML = totalPaidAmt
										.toFixed(2);
								document.getElementById("outstandAmt").innerHTML = outstandAmt
										.toFixed(2);
								document.getElementById("patCont").innerHTML = patCont
										.toFixed(2);
								document.getElementById("payerCont").innerHTML = payerCont
										.toFixed(2);
							}
						}
					});
}

function SegmentWiseSalesReport(user) {
	var str = 'Segment Wise Sales Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#SegmentWiseSalesReport', user);
			});
	$("#SegmentWiseSalesReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Speciality Name"
						}, {
							"sName" : "Speciality Code"
						}, {
							"sName" : "No.of Services"
						}, {
							"sName" : "Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
                         //alert(aaData);
							var row = aiDisplay.toString().split(",");
							var totalBillAmt 		= 	0;
							var totalNoOfServices 	= 	0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalNoOfServices 	+= aaData[row[i]][3] * 1;
									totalBillAmt 		+= aaData[row[i]][4] * 1;
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt.toFixed(2);
								document.getElementById("totalNoOfServices").innerHTML = totalNoOfServices;
							}
						}
					});
}
function SubSegmentWiseSalesReport(user) {
	var str = 'Sub Segment Wise Sales Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#SubSegmentWiseSalesReport', user);
			});
	$("#SubSegmentWiseSalesReport")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						},
						{
							"sName" : "Speciality Code"
						}, 
						{
							"sName" : "Speciality Name"
						},
						{
							"sName" : "Sub Speciality Code"
						}, 
						{
							"sName" : "Sub Speciality Name"
						},
						{
							"sName" : "No.of Services"
						},
						{
							"sName" : "Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt 		= 	0;
							var totalNoOfServices 	= 	0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalNoOfServices 	+= aaData[row[i]][5] * 1;
									totalBillAmt 		+= aaData[row[i]][6] * 1;
								}
								document.getElementById("totalSubBillAmt").innerHTML = totalBillAmt.toFixed(2);
								document.getElementById("totalNoOfSubServices").innerHTML = totalNoOfServices;
							}
						}
					});
}

function payerWiseRevenueAndOutStanding(user) {
	var str = 'Payer Wise Revenue And OutStanding';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#payerWiseRevenueAndOutStandingTbl', user,1);
			});
	$("#payerWiseRevenueAndOutStandingTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "compName"
						}, {
							"sName" : "payerName"
						}, {
							"sName" : "noOfDischarges"
						}, {
							"sName" : "finalBillAmt"
						}, {
							"sName" : "payerAmt"
						}, {
							"sName" : "payerDisc"
						}, {
							"sName" : "patientAmt"
						}, {
							"sName" : "patientDisc"
						}, {
							"sName" : "netDue"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var noOfDischarges = 0;
							var finalBillAmt = 0;
							var payerAmt = 0;
							var payerDisc = 0;
							var patientAmt = 0;
							var patientDisc = 0;
							var netDueAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									noOfDischarges += aaData[row[i]][4] * 1;
									finalBillAmt += aaData[row[i]][5] * 1;
									payerAmt += aaData[row[i]][6] * 1;
									payerDisc += aaData[row[i]][7] * 1;
									patientAmt += aaData[row[i]][8] * 1;
									patientDisc += aaData[row[i]][9] * 1;
									netDueAmt += aaData[row[i]][10] * 1;
								}
								document.getElementById("noOfDischarges").innerHTML = noOfDischarges;
								document.getElementById("finalBillAmt").innerHTML = finalBillAmt
										.toFixed(2);
								document.getElementById("payerAmt").innerHTML = payerAmt
										.toFixed(2);
								document.getElementById("payerDisc").innerHTML = payerDisc
										.toFixed(2);
								document.getElementById("patientAmt").innerHTML = patientAmt
										.toFixed(2);
								document.getElementById("patientDisc").innerHTML = patientDisc
										.toFixed(2);
								document.getElementById("netDueAmt").innerHTML = netDueAmt
										.toFixed(2);
							}
						}
					});
}

function corpWiseDischargeRevenueReport(user) {
	var str = 'Corp Wise Discharge Revenue Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#CorpWiseDischargeRevenueReportTbl', user,1);
			});
	$("#CorpWiseDischargeRevenueReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Payer ID"
						}, {
							"sName" : "Payer Name"
						}, {
							"sName" : "No Of Bills"
						}, {
							"sName" : "Bill Amount"
						}, {
							"sName" : "Discount"
						}, {
							"sName" : "Net Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalCorpReceipts = 0;
							var totalCorpBillAmt = 0;
							var totalCorpDisAmt = 0;
							var totalCorpNetAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalCorpReceipts += aaData[row[i]][3] * 1;
									totalCorpBillAmt += aaData[row[i]][4] * 1;
									totalCorpDisAmt += aaData[row[i]][5] * 1;
									totalCorpNetAmt += aaData[row[i]][6] * 1;
								}
								document.getElementById("totalCorpReceiptsId").innerHTML = totalCorpReceipts;
								document.getElementById("totalCorpBillAmtId").innerHTML = totalCorpBillAmt
										.toFixed(2);
								document.getElementById("totalCorpDisAmtId").innerHTML = totalCorpDisAmt
										.toFixed(2);
								document.getElementById("totalCorpNetAmtId").innerHTML = totalCorpNetAmt
										.toFixed(2);
							}
						}
					});
}

function payerWiseRevenue(user) {
	var str = 'Payer Wise Revenue';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#PayerWiseRevenueTbl', user,1);
			});
	$("#PayerWiseRevenueTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Episode Id"
						}, {
							"sName" : "Payer Name"
						}, {
							"sName" : "Patient Name"
						}, {
							"sName" : "Doctor Name"
						}, {
							"sName" : "Splty"
						}, {
							"sName" : "Final Bill Type"
						}, {
							"sName" : "Final Bill No"
						}, {
							"sName" : "Bill Date"
						}, {
							"sName" : "Final Bill Amount"
						}, {
							"sName" : "Discount Amount"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmount = 0;
							var totalDiscountAmt = 0;
							var count = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									count++;
									totalBillAmount += aaData[row[i]][10] * 1;
									totalDiscountAmt += aaData[row[i]][11] * 1;
								}
								document.getElementById("countId").innerHTML = count;
								document.getElementById("totalBillAmountId1").innerHTML = totalBillAmount
										.toFixed(2);
								document.getElementById("totalDisAmountId1").innerHTML = totalDiscountAmt
										.toFixed(2);
							}
						}
					});
}
function bedOccupiedDays(user) {
	var str = 'Bed Occupied Days';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#bedOccupiedDaysTbl', user,1);
			});
	$("#bedOccupiedDaysTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "patientId"
						}, {
							"sName" : "episodeId"
						}, {
							"sName" : "DOA"
						}, {
							"sName" : "dischargeDate"
						}, {
							"sName" : "patientName"
						}, {
							"sName" : "doctorName"
						}, {
							"sName" : "speciality"
						}, {
							"sName" : "noOfDays"
						}, {
							"sName" : "billType"
						},
						/*{
							"sName" : "corpName"
						},*/ 
						{
							"sName" : "payerName"
						}, {
							"sName" : "finalBillNo"
						}, {
							"sName" : "finalBIllAmt"
						}, {
							"sName" : "paidAmt"
						}, {
							"sName" : "discount"
						}, {
							"sName" : "userName"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var finalBillAmount = 0;
							var paidAmt = 0;
							var discount = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									/*finalBillAmount += aaData[row[i]][13] * 1;
									paidAmt += aaData[row[i]][14] * 1;
									discount += aaData[row[i]][15] * 1;*/
									finalBillAmount += aaData[row[i]][12] * 1;
									paidAmt += aaData[row[i]][13] * 1;
									discount += aaData[row[i]][14] * 1;
									
								}
								document.getElementById("finalBillAmount").innerHTML = finalBillAmount
										.toFixed(2);
								document.getElementById("paidAmt").innerHTML = paidAmt
										.toFixed(2);
								document.getElementById("discount").innerHTML = discount
										.toFixed(2);
							}
						}
					});
}

function ipCashBillReport(user) {
	var str = 'IP Cash Bill Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ipCashBillReport', user,1);
			});
	$("#ipCashBillReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var ipFinalBillAmt = 0;
							var ipPaidBillAmt = 0;
							var ipDiscBillAmt = 0;
							var ipRefBillAmt = 0;
							var ipNetBillAmt = 0;
							var ipDueBillAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									ipFinalBillAmt += aaData[row[i]][11] * 1;
									ipPaidBillAmt += aaData[row[i]][12] * 1;
									ipDiscBillAmt += aaData[row[i]][13] * 1;
									ipRefBillAmt += aaData[row[i]][14] * 1;
									ipNetBillAmt += aaData[row[i]][15] * 1;
									ipDueBillAmt += aaData[row[i]][16] * 1;
								}
								document.getElementById("ipFinalBillAmt").innerHTML = ipFinalBillAmt
										.toFixed(2);
								document.getElementById("ipPaidBillAmt").innerHTML = ipPaidBillAmt
										.toFixed(2);
								document.getElementById("ipDiscBillAmt").innerHTML = ipDiscBillAmt
										.toFixed(2);
								document.getElementById("ipRefBillAmt").innerHTML = ipRefBillAmt
										.toFixed(2);
								document.getElementById("ipNetBillAmt").innerHTML = ipNetBillAmt
										.toFixed(2);
								document.getElementById("ipDueBillAmt").innerHTML = ipDueBillAmt
										.toFixed(2);
							}
						}
					});
}
function ipCreditBillReport(user) {
	var str = 'IP Credit Bill Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ipCreditBillReportTbl', user,1);
			});
	$("#ipCreditBillReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var ipCreditFinalBillAmt = 0;
							var ipCreditPaidBillAmt = 0;
							var ipCreditDiscBillAmt = 0;
							var ipCreditNetBillAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									ipCreditFinalBillAmt += aaData[row[i]][12] * 1;
									ipCreditPaidBillAmt += aaData[row[i]][13] * 1;
									ipCreditDiscBillAmt += aaData[row[i]][14] * 1;
									ipCreditNetBillAmt += aaData[row[i]][15] * 1;
								}
								document.getElementById("ipCreditFinalBillAmt").innerHTML = ipCreditFinalBillAmt
										.toFixed(2);
								document.getElementById("ipCreditPaidBillAmt").innerHTML = ipCreditPaidBillAmt
										.toFixed(2);
								document.getElementById("ipCreditDiscBillAmt").innerHTML = ipCreditDiscBillAmt
										.toFixed(2);
								document.getElementById("ipCreditNetBillAmt").innerHTML = ipCreditNetBillAmt
										.toFixed(2);
							}
						}
					});
}

function docAppttknButNtComeReport(user) {
	var str = 'Doc Appopintment But Not Come Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#DocAppttknButNtComeReportTbl', user,1);
			});
	$("#DocAppttknButNtComeReportTbl").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
			});
}

function ipdDischargePendingReport(user) {
	var str = 'IPD Discharge Pending Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#ipdDischargePendingReportTbl', user,1);
			});
	$("#ipdDischargePendingReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var penPatientAmt = 0;
							var penDiscountAmt = 0;
							var penPayerAmt = 0;
							var penPaidAmt = 0;
							var penBalanceAmt = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									penPatientAmt += aaData[row[i]][9] * 1;
									penDiscountAmt += aaData[row[i]][10] * 1;
									penPayerAmt += aaData[row[i]][11] * 1;
									penPaidAmt += aaData[row[i]][12] * 1;
									penBalanceAmt += aaData[row[i]][13] * 1;
								}
								document.getElementById("penPatientAmt").innerHTML = penPatientAmt
										.toFixed(2);
								document.getElementById("penDiscountAmt").innerHTML = penDiscountAmt
										.toFixed(2);
								document.getElementById("penPayerAmt").innerHTML = penPayerAmt
										.toFixed(2);
								document.getElementById("penPaidAmt").innerHTML = penPaidAmt
										.toFixed(2);
								document.getElementById("penBalanceAmt").innerHTML = penBalanceAmt
										.toFixed(2);
							}
						}
					});
}

function discountCancelRefundReport(user) {
	var str = 'Report On Discount, Cancel & Refund ';
	$("#pdf").live(
			'click',
			function() {
				generatePDF(true, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#discountCancelRefundReportTbl', user);
			});
	$("#discountCancelRefundReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "sno"
						}, {
							"sName" : "PatientId"
						}, {
							"sName" : "PatientName"
						},{
							"sName" : "Age"
						}, {
							"sName" : "EncounterId"
						}, {
							"sName" : "Type"
						}, {
							"sName" : "Amount"
						}, {
							"sName" : "genDate"
						} ,{
							"sName" : "genBy"
						},{
							"sName" : "remarks"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var disAmt = 0.00;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									disAmt += aaData[row[i]][6] * 1;
								}
								document.getElementById("disAmtIdDCR").innerHTML = disAmt.toFixed(2);
							}
						}

					});
}

function RevenuePerBedTbl(user) {
	var str = 'Revenue Per Bed';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#RevenuePerBedTbl', user,1);
			});
	$("#RevenuePerBedTbl").dataTable(
			{
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase() + "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
				"sDom" : 'W T<"clear">lfrtip',
				"bJQueryUI" : true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType" : "full_numbers",
				"aoColumns" : [ {
					"sName" : "sno"
				}, {
					"sName" : "PatientId"
				}, {
					"sName" : "EpisodeId"
				}, {
					"sName" : "Total Price"
				} ]

			});
}

	function billOutStandingReprtTbl(user) {
		var str = 'Bill OutStanding Reprt';
		$("#pdf").live(
				'click',
				function() {
					generatePDF1(false, str + ' ', 'From : '
							+ document.getElementById('frDate').value + '  To : '
							+ document.getElementById('tDate').value,
							'#billOutStandingReprtTbl', user,1);
				});
		$("#billOutStandingReprtTbl").dataTable(
				{
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase() + "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value,
							"bShowAll" : false
						} ]
					},
					"sDom" : 'W T<"clear">lfrtip',
					"bJQueryUI" : true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType" : "full_numbers",
					"aoColumns" : [ {
						"sName" : "sno"
					}, {
						"sName" : "Patient ID"
					}, {
						"sName" : "Patient Name"
					}, {
						"sName" : "Generated Date"
					}, {
						"sName" : "Sponsor"
					}, {
						"sName" : "Bill No"
					}, {
						"sName" : "Bill Amount"
					}, {
						"sName" : "Discount"
					}, {
						"sName" : "Cancelled Amount"
					}, {
						"sName" : "Paid Amount"
					}, {
						"sName" : "Net Amount"
					},{
						"sName" : "outstanding Amount"
					}, {
						"sName" : "Remarks"
					} ]
	
		});

	}

	function ipDischargeListReportTbl(user){	
	var str = 'IP Discharge List Report';
		$("#pdf").live(
				'click',
				function() {
					generatePDF1(false, str + ' ', 'From : '
							+ document.getElementById('frDate').value + '  To : '
							+ document.getElementById('tDate').value,
							'#IpDischargeListReportTbl', user,1);
				});
		$("#IpDischargeListReportTbl").dataTable( {
				//"sDom": 'T<"clear">lfrtip',
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase() + "  From Date  "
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
								{  "sName": "patient Id" },
								{ "sName": "pat_name" },
								{ "sName": "encounter Id" },
								{ "sName": "Gender" },
								{ "sName": "Age" },
								{ "sName": "Admission date and time" },
								{ "sName": "Discharge date and time"},
								{ "sName": "Admission type"},
								{ "sName": "Discharge Type"},
								{ "sName": "Speciality" },
								{ "sName": "Attending Doctor" },
								{ "sName": "Nursing Stn" },
								{ "sName": "Room type and Bed No"},
								{ "sName": "LOS"}
							]
		});
	}
	
	function PayerPatientDueReportFun(user){	
	var str = 'Payer Patient Due Report';
		$("#pdf").live(
				'click',
				function() {
					generatePDF1(false, str + ' ', 'From : '
							+ document.getElementById('frDate').value + '  To : '
							+ document.getElementById('tDate').value,
							'#PayerPatientDueReportTbl', user,1);
				});
		$("#PayerPatientDueReportTbl").dataTable( {
				
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase() + "  From Date  "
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
								{  "sName": "patient Id" },
								{ "sName": "pat_name" },
								{ "sName": "encounter Id" },
								{ "sName": "Gender" },
								{ "sName": "Age" },
								{ "sName": "Admission date and time" },
								{ "sName": "Discharge date and time"},
								{ "sName": "Admission type"},
								{ "sName": "Discharge Type"},
								{ "sName": "Speciality" },
								{ "sName": "Attending Doctor" },
								{ "sName": "Nursing Stn" },
								{ "sName": "Room type and Bed No"},
								{ "sName": "LOS"},
							    { "sName": "LOS"},
							    { "sName": "LOS"},
							    { "sName": "LOS"}
							   		]
		});
	}
	
	function DayCareFinalBillReportFun(user){	
	var str = 'Day Care Final Bill Report';
		$("#pdf").live(
				'click',
				function() {
					generatePDF1(false, str + ' ', 'From : '
							+ document.getElementById('frDate').value + '  To : '
							+ document.getElementById('tDate').value,
							'#DayCareFinalBillReportTbl', user,1);
				});
		$("#DayCareFinalBillReportTbl").dataTable( {
				
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase() + "  From Date  "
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
								{  "sName": "patient Id" },
								{ "sName": "pat_name" },
								{ "sName": "encounter Id" },
								{ "sName": "Gender" },
								{ "sName": "Age" },
								{ "sName": "Admission date and time" },
								{ "sName": "Discharge date and time"},
								{ "sName": "Admission type"},
								{ "sName": "Discharge Type"},
								{ "sName": "Speciality" },
								{ "sName": "Attending Doctor" },
								{ "sName": "Nursing Stn" },
								{ "sName": "Room type and Bed No"},
								{ "sName": "LOS"},
							    { "sName": "LOS"},
							    { "sName": "LOS"},
							   { "sName": "LOS"},
							   { "sName": "LOS"},
							   { "sName": "LOS"},
							    { "sName": "LOS"},
							   { "sName": "LOS"}
							   		],
						"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt = 0;
							
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt += aaData[row[i]][8] * 1;
									
								}
								document.getElementById("totalBillAmt").innerHTML = totalBillAmt.toFixed(2);
								
							}
						}
		});
	}
	
	//hari emergency
	function EmergencypatientReportFun(user){	
		var str = 'Emergency Report';
			$("#pdf").live(
					'click',
					function() {
						generatePDF1(false, str + ' ', 'From : '
								+ document.getElementById('frDate').value + '  To : '
								+ document.getElementById('tDate').value,
								'#EmergrncyReportTbl', user,1);
					});
			$("#EmergrncyReportTbl").dataTable( {
					
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase() + "  From Date  "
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
									{  "sName": "patient Id" },
									{ "sName": "pat_name" },
									{ "sName": "encounter Id" },
									{ "sName": "Gender" },
									{ "sName": "Age" },
									{ "sName": "Admission date and time" },
									{ "sName": "Discharge date and time"},
									{ "sName": "Admission type"},
									{ "sName": "Discharge Type"},
									{ "sName": "Speciality" },
									{ "sName": "Attending Doctor" },
									{ "sName": "Nursing Stn" },
									{ "sName": "Room type and Bed No"},
									{ "sName": "LOS"},
								    { "sName": "LOS"},
								    { "sName": "LOS"},
								   { "sName": "LOS"},
								   { "sName": "LOS"},
								   { "sName": "LOS"},
								    { "sName": "LOS"},
								    { "sName": "LOS"}
								   		],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var totalBillAmt = 0;
								
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										totalBillAmt += aaData[row[i]][8] * 1;
										
									}
									document.getElementById("totalBillAmt1").innerHTML = totalBillAmt.toFixed(2);
									
								}
							}
			});
		}
	
	
	
	
	function tATReportTbl(user){	
		var str = 'TAT Report';
			$("#pdf").live(
					'click',
					function() {
						generatePDF1(false, str + ' ', 'From : '
								+ document.getElementById('frDate').value + '  To : '
								+ document.getElementById('tDate').value,
								'#TATReportTbl', user,1);
					});
			$("#TATReportTbl").dataTable( {
					//"sDom": 'T<"clear">lfrtip',
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase() + "  From Date  "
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
					"aoColumns":[	{  "sName": "sno" },
									{  "sName": "patient Id" },
									{ "sName": "pat_name" },
									{ "sName": "encounter Id" },
									{ "sName": "Gender" },
									{ "sName": "Age" },
									{ "sName": "Customer Id" },
									{ "sName": "Financial Discharge Date&Time" },
									{ "sName": "submittedBy" },
									{ "sName": "submitted Time"},
									{ "sName": "ClamiedBy"},
									{ "sName": "Clamied Time"},
									{ "sName": "Amount"},
									{ "sName": "Status"}
								]
			});
		}
function PackageAnalysisReportFun(user) {
	var str = 'Package Analysis Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#packageAnalysisReportTbl', user,1);
			});
	$("#packageAnalysisReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [
						{
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						},{
							"sName" : "episode_id"
						},{
							"sName" : "Patient Name"
						},  {
							"sName" : "gender"
						}, {
							"sName" : "age"
						}, {
							"sName" : "bed"
						}, {
							"sName" : "payer"
						}, {
							"sName" : "package"
						}, {
							"sName" : "package_amt"
						}, {
							"sName" : "pack_date"
						}, {
							"sName" : "no_of_days"
						}, {
							"sName" : "non_pack_amt"
						},{
							"sName" : "diff_amt"
						}

						],
					});
}
function PatientCashDueReportFun(user) {
	var str = 'Patient Cash Due Report';
	$("#pdf").live(
			'click',
			function() {
				generatePDF1(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,
						'#patientCashDueReportTbl', user,1);
			});
	$("#patientCashDueReportTbl")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [
						{
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						},{
							"sName" : "episode_id"
						},{
							"sName" : "Patient Name"
						},  {
							"sName" : "adm_date"
						}, {
							"sName" : "bed"
						}, {
							"sName" : "discharge_date"
						}, {
							"sName" : "discharge_type"
						}, {
							"sName" : "bill_amt"
						}, {
							"sName" : "disc_amt"
						}, {
							"sName" : "received_amt"
						}, {
							"sName" : "due_amt"
						}, {
							"sName" : "remarks"
						}

						],
					});
}
function SpecialDepositsFun(user) { //added by saipriya
	var str = 'Special Deposits';
	$("#pdf").live('click', function() {
				generatePDF(false, str + ' ', 'From : ' + document.getElementById('frDate').value + '  To : ' + document.getElementById('tDate').value, '#SpecialDeposits', user);

			});
	$("#SpecialDeposits")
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
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType" : "full_numbers",
						"aoColumns" : [ {
							"sName" : "Sno"
						}, {
							"sName" : "Patient Id"
						}, {
							"sName" : "Patient name"
						}, {
							"sName" : "Transaction Type"
						}, {
							"sName" : "Deposit ID"
						}, {
							"sName" : "Refund ID"
						}, {
							"sName" : "Amount"
						
						}, {
							"sName" : "Payment Mode"
						},{
							"sName" : "Generated By"
						}, {
							"sName" : "Generated Time"
						} ],
						"fnFooterCallback" : function(nRow, aaData, iStart,
								iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalBillAmt1 = 0.00;
							var totalDiscAmt1 = 0.00;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalBillAmt1 += aaData[row[i]][6] * 1;
									//totalDiscAmt1 += aaData[row[i]][6] * 1;
								}
								document.getElementById("depositTotal").innerHTML = totalBillAmt1
										.toFixed(2);
								
								}
						}
						
					});
}
				
			//ipFinalBillAmt,ipPaidBillAmt,ipDiscBillAmt,ipRefBillAmt,ipNetBillAmt,ipDueBillAmt
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			/*function abc1(value){
				if(value=='DoctorsWiseDailyReport'){
					document.getElementById('docID').style.display = "table-row";
				}else{
					document.getElementById('docID').style.display = "none";
				}
				if(value=='OPBillDueReport' || value=='IPDischargePendingReport'){
				   cancelMandatory();
				 }else{
					showMandatory();
				 }
			}*/
			function cancelMandatory(){
				if(document.getElementById('paymentCategory').value=='OPBillDueReport' || document.getElementById('paymentCategory').value=='IPDischargePendingReport'){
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
			
			
			function exportToExcelFun(val) {
					if(val=="OPPaymentDetailsReport"){
						$j('#oPPaymentDetailsTbl').table2excel({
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
				if(val=="AllDoctorsWiseDailyRevenueForIpd"){
						$j('#AllDoctorsWiseDailyRevenueForIpd').table2excel({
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
				
				
				if(val=="AllDoctorsWiseDailyRevenueForOpd"){
						$j('#AllDoctorsWiseDailyRevenueForOpd').table2excel({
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
				
				if(val=="AllDoctorsWiseDailyForOpdCorporate"){
						$j('#AllDoctorsWiseDailyForOpdCorporate').table2excel({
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
				
				if(val=="AllDoctorsWiseDailyRevenueForOpdOutStanding"){
						$j('#AllDoctorsWiseDailyRevenueForOutStanding').table2excel({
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
				
				
				if(val=="bedOccupiedDays"){
						$j('#bedOccupiedDaysTbl').table2excel({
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
				
				if(val=="CorpWiseDischargeRevenueReport"){
						$j('#CorpWiseDischargeRevenueReportTbl').table2excel({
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
				
				if(val=="DailyCollectionReport"){
						$j('#DailyCollectionReport').table2excel({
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
				
				if(val=="DailyRefundReport"){
						$j('#DailyRefundReport').table2excel({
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
				
				if(val=="DailySummary"){
						$j('#DailySummary').table2excel({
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
				
				
				if(val=="DayCareFinalBillReport"){
						$j('#DayCareFinalBillReportTbl').table2excel({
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
				
				
				if(val=="DiscountCancelRefundReport"){
						$j('#discountCancelRefundReportTbl').table2excel({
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
				
				
				if(val=="DocAppttknButNtComeReport"){
						$j('#DocAppttknButNtComeReportTbl').table2excel({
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
				
				if(val=="DoctorsWiseDailyReport"){
						$j('#DoctorsWiseDailyReport').table2excel({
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
				
				if(val=="DoctorWiseRevenueSummary"){
						$j('#doctorWiseRevenueSummaryReportTbl').table2excel({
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
				
				
				if(val=="DoctorsWiseDailyRevenue"){
						$j('#DoctorsWiseDailyRevenue').table2excel({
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
				
				if(val=="DoctorsWiseDailyRevenueSum"){
						$j('#DoctorsWiseDailyRevenueSum').table2excel({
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
				
				if(val=="DoctorsWiseOutPatientsSum"){
						$j('#DoctorsWiseOutPatientsSum').table2excel({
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
				
				if(val=="EmergencyReport"){
						$j('#EmergrncyReportTbl').table2excel({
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
				
				if(val=="IPCashBillReport"){
						$j('#ipCashBillReportTbl').table2excel({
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
				
				
				if(val=="IPCreditBillReport"){
						$j('#ipCreditBillReportTbl').table2excel({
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
				
				if(val=="IPDischargePendingReport"){
						$j('#ipdDischargePendingReportTbl').table2excel({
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
				
				if(val=="IPDischargeReport"){
						$j('#ipdDischargeReportTbl').table2excel({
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
				
				if(val=="InpatientsAdmittedReports"){
						$j('#InpatientsAdmittedReports').table2excel({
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
				
				if(val=="IpDischargeListReport"){
						$j('#IpDischargeListReportTbl').table2excel({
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
				
				if(val=="OPBillDueReport"){
						$j('#OPBillDueReportTbl').table2excel({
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
				
				
				if(val==="OpPharBillDueReport"){
						$j('#OpPharBillDueReportTbl').table2excel({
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
				
				
				
				if(val=="OPBillRegisterReport"){
						$j('#OPBillRegisterReport').table2excel({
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
				
				if(val=="PackageAnalysisReport"){
						$j('#packageAnalysisReportTbl').table2excel({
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
				
				if(val=="PatientCashDueReport"){
						$j('#patientCashDueReportTbl').table2excel({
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
				
				if(val=="PayerPatientDueReport"){
						$j('#PayerPatientDueReportTbl').table2excel({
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
				
				if(val=="PayerWiseRevenue"){
						$j('#PayerWiseRevenueTbl').table2excel({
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
				
				if(val=="payerWiseRevenueAndOutStanding"){
						$j('#payerWiseRevenueAndOutStandingTbl').table2excel({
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
				
				if(val=="PaymentModeDetails"){
						$j('#paymentModeDetailsReportTbl').table2excel({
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
				
				if(val=="RegistrationOverDue"){
						$j('#RegistrationOverDue').table2excel({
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
				
				if(val=="SalesReport"){
						$j('#SalesReport').table2excel({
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
				
				if(val=="SegmentWiseSalesReport"){
						$j('#SegmentWiseSalesReport').table2excel({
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
				
				if(val=="ServiceWiseReport"){
						$j('#ServiceWiseReport').table2excel({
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
				
				if(val=="ServiceWiseSumReport"){
						$j('#ServiceWiseSumReport').table2excel({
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
				
				if(val=="SpecialityWiseSummary"){
						$j('#specialityWiseSummaryReport').table2excel({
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
				
				if(val=="SubSegmentWiseSalesReport"){
						$j('#SubSegmentWiseSalesReport').table2excel({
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
				
				if(val=="TATReport"){
						$j('#TATReport').table2excel({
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
				
				if(val=="TotalSalesReport"){
						$j('#TotalSalesReport').table2excel({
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
				
				if(val=="UserWiseDailyCollectionReport"){
						$j('#UserWiseDailyCollectionReport').table2excel({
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
				
				if(val=="UserWiseDailyCollections"){
						$j('#UserWiseDailyCollections').table2excel({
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
				
				if(val=="corporatepayment"){
						$j('#corporatepaymentReportTbl').table2excel({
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
if(val=="SpecialDeposits"){
						$j('#SpecialDeposits').table2excel({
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

			function abc1(value){if(value=='DoctorsWiseDailyReport'){document.getElementById('docID').style.display = "table-row";
			}else{document.getElementById('docID').style.display = "none";	}if(value=='OpPharBillDueReport' ||value=='OPBillDueReport' || value=='IPDischargePendingReport'){ cancelMandatory(); }else{showMandatory(); } if(document.getElementById('paymentCategory').value==="UserWiseDailyCollectionReport"){document.getElementById('episodeTypeLvl').style.display = "block";document.getElementById('episodeTypeId').style.display = "block";document.getElementById('rprtType').style.display = "block";
			}else{	document.getElementById('episodeTypeLvl').style.display = "none";document.getElementById('episodeTypeId').style.display = "none";document.getElementById('rprtType').style.display = "none";}}
			function opPaymentDetailsReportFun(user){	
				var str = 'OP Payment Details Report';
					$("#pdf").live(
							'click',
							function() {
								generatePDF1(false, str + ' ', 'From : '
										+ document.getElementById('frDate').value + '  To : '
										+ document.getElementById('tDate').value,
										'#oPPaymentDetailsTbl', user,1);
							});
					$("#oPPaymentDetailsTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons" : [ {
										"sExtends" : "xls",
										"sTitle" : str.toUpperCase() + "  From Date  "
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
							"aoColumns":[	{  "sName": "sno" },
											{  "sName": "patient Id" },
											{ "sName": "pat_name" },
											{ "sName": "episode Id" },
											{ "sName": "total_bill_amount" },
											{ "sName": "amount_received" },
											{ "sName": "outstanding_amount" },
											{ "sName": "discount_amount" },
											{ "sName": "refund_amount"},
											{ "sName": "generated_date"}
											],
											"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var totalBillAmt  = 0;
												var totalRecvdAmt = 0;
												var totalDueAmt   = 0;
												var totalDiscAmt = 0;
												var totalRefundAmt   = 0;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														totalBillAmt     += aaData[row[i]][4] * 1;
														totalRecvdAmt    += aaData[row[i]][5] * 1;
														totalDueAmt      += aaData[row[i]][6] * 1;
														totalDiscAmt     += aaData[row[i]][7] * 1;
														totalRefundAmt   += aaData[row[i]][8] * 1;}
													document.getElementById("totalBillAmt").innerHTML   = totalBillAmt.toFixed(2);
													document.getElementById("totalRecvdAmt").innerHTML  = totalRecvdAmt.toFixed(2);
													document.getElementById("totalDueAmt").innerHTML    = totalDueAmt.toFixed(2);
													document.getElementById("totalDiscAmt").innerHTML   = totalDiscAmt.toFixed(2);
													document.getElementById("totalRefundAmt").innerHTML = totalRefundAmt.toFixed(2);
												}	} });}
			
			function opPaymentDetailsReportFun(user){	
				var str = 'OP Payment Details Report';
					$("#pdf").live(
							'click',
							function() {
								generatePDF1(false, str + ' ', 'From : '
										+ document.getElementById('frDate').value + '  To : '
										+ document.getElementById('tDate').value,
										'#oPPaymentDetailsTbl', user,1);
							});
					$("#oPPaymentDetailsTbl").dataTable( {
							//"sDom": 'T<"clear">lfrtip',
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons" : [ {
										"sExtends" : "xls",
										"sTitle" : str.toUpperCase() + "  From Date  "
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
							"aoColumns":[	{  "sName": "sno" },
											{  "sName": "patient Id" },
											{ "sName": "pat_name" },
											{ "sName": "episode Id" },
											{ "sName": "total_bill_amount" },
											{ "sName": "amount_received" },
											{ "sName": "outstanding_amount" },
											{ "sName": "discount_amount" },
											{ "sName": "refund_amount"},
											{ "sName": "generated_date"}
											],
											"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var totalBillAmt  = 0;
												var totalRecvdAmt = 0;
												var totalDueAmt   = 0;
												var totalDiscAmt = 0;
												var totalRefundAmt   = 0;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														totalBillAmt     += aaData[row[i]][4] * 1;
														totalRecvdAmt    += aaData[row[i]][5] * 1;
														totalDueAmt      += aaData[row[i]][6] * 1;
														totalDiscAmt     += aaData[row[i]][7] * 1;
														totalRefundAmt   += aaData[row[i]][8] * 1;
													}
													document.getElementById("totalBillAmt").innerHTML   = totalBillAmt.toFixed(2);
													document.getElementById("totalRecvdAmt").innerHTML  = totalRecvdAmt.toFixed(2);
													document.getElementById("totalDueAmt").innerHTML    = totalDueAmt.toFixed(2);
													document.getElementById("totalDiscAmt").innerHTML   = totalDiscAmt.toFixed(2);
													document.getElementById("totalRefundAmt").innerHTML = totalRefundAmt.toFixed(2);
												}
											}
					     });
				}