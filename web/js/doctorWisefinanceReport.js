var str = '';
function allDoctorAndSpecialityWiseDailyRevForOPDFun(user) {
	var str = 'All Doctor And Speciality Wise Daily Rev For OPD';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#allDoctorAndSpecialityWiseDailyRevForOPDTbl', user,1);
	});
	$("#allDoctorAndSpecialityWiseDailyRevForOPDTbl").dataTable({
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
					},{
						"sName" : "Doctor Id"
					}, {
						"sName" : "Doctor Name"
					},  {
						"sName" : "Bill No"
					},{
						"sName" : "labAmt"
					},{
						"sName" : "consAmt"
					},{
						"sName" : "radAmt"
					},{
						"sName" : "cardAmt"
					},{
						"sName" : "medical_capitals_amt"
					},{
						"sName" : "pharAmt"
					},{
						"sName" : "common_service_amt"
					},{
						"sName" : "neuroAmt"
					},{
						"sName" : "othersAmt"
					},{
						"sName" : "Bill Amount"
					}, {
						"sName" : "Discount"
					}, {
						"sName" : "Net Amount"
					}, {
						"sName" : "Cancellation"
					},{
						"sName" : "payerType"
					} ],

					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var grandTotalForLabAmount1 = 0;
						var grandTotalForConsAmount1 = 0;
						var grandTotalForRadAmount1 = 0;
						var grandTotalForCardAmount1 = 0;
						var grandTotalForMedCapAmount1 = 0;
						var grandTotalForPharAmount1 = 0;
						var grandTotalForCommonServAmount1 = 0;
						var grandTotalForNeuroAmount1 = 0;
						var grandTotalForOthersAmount1 = 0;
						var billAmountSum = 0;
						var disAmountSum = 0;
						var refundAmountSum = 0;
						var netAmountSum = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								grandTotalForLabAmount1 += aaData[row[i]][8] * 1;
								grandTotalForConsAmount1 += aaData[row[i]][9] * 1;
								grandTotalForRadAmount1 += aaData[row[i]][10] * 1;
								grandTotalForCardAmount1 += aaData[row[i]][11] * 1;
								grandTotalForMedCapAmount1 += aaData[row[i]][12] * 1;
								grandTotalForPharAmount1 += aaData[row[i]][13] * 1;
								grandTotalForCommonServAmount1 += aaData[row[i]][14] * 1;
								grandTotalForNeuroAmount1 += aaData[row[i]][15] * 1;
								grandTotalForOthersAmount1 += aaData[row[i]][16] * 1;
								billAmountSum += aaData[row[i]][17] * 1;
								disAmountSum += aaData[row[i]][18] * 1;
								refundAmountSum += aaData[row[i]][19] * 1;
								netAmountSum += aaData[row[i]][20] * 1;
							}
							document.getElementById("grandTotalForConsAmount").innerHTML = grandTotalForConsAmount1.toFixed(2);
							document.getElementById("grandTotalForLabAmount").innerHTML = grandTotalForLabAmount1.toFixed(2);
							document.getElementById("grandTotalForRadAmount").innerHTML = grandTotalForRadAmount1.toFixed(2);
							document.getElementById("grandTotalForCardAmount").innerHTML = grandTotalForCardAmount1.toFixed(2);
							document.getElementById("grandTotalForMedCapAmount").innerHTML = grandTotalForMedCapAmount1.toFixed(2);
							document.getElementById("grandTotalForPharAmount").innerHTML = grandTotalForPharAmount1.toFixed(2);
							document.getElementById("grandTotalForCommonServAmount").innerHTML = grandTotalForCommonServAmount1.toFixed(2);
							document.getElementById("grandTotalForNeuroAmount").innerHTML = grandTotalForNeuroAmount1.toFixed(2);
							document.getElementById("grandTotalForOthersAmount").innerHTML = grandTotalForOthersAmount1.toFixed(2);
							document.getElementById("grandtotalBillAmount").innerHTML = billAmountSum.toFixed(2);
							document.getElementById("grandtotalDisAmount").innerHTML = disAmountSum.toFixed(2);
							document.getElementById("grandtotalRefundAmount").innerHTML = refundAmountSum.toFixed(2);
							document.getElementById("grandtotalNetAmount").innerHTML = netAmountSum.toFixed(2);
						}
					}
				});
}

function allDoctorAndSpecialityWiseDetailedRevForIPDFun(user) {
	var str = 'All Doctor And Speciality Wise Daily Rev For IPD';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#allDoctorAndSpecialityWiseDetailedRevForIPDTbl', user,1);
	});
	$("#allDoctorAndSpecialityWiseDetailedRevForIPDTbl").dataTable({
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
					},{
						"sName" : "Doctor Id"
					}, {
						"sName" : "Doctor Name"
					},  {
						"sName" : "Bill No"
					},{
						"sName" : "labAmt"
					},{
						"sName" : "consAmt"
					},{
						"sName" : "patient_rooms_amt"
					},{
						"sName" : "radAmt"
					},{
						"sName" : "cardAmt"
					},{
						"sName" : "medical_capitals_amt"
					},{
						"sName" : "pharAmt"
					},{
						"sName" : "common_service_amt"
					},{
						"sName" : "neuroAmt"
					},{
						"sName" : "othersAmt"
					},{
						"sName" : "Bill Amount"
					}, {
						"sName" : "Discount"
					}, {
						"sName" : "Net Amount"
					}, {
						"sName" : "Cancellation"
					} ],

					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var grandTotalForLabAmount1 = 0;
						var grandTotalForConsAmount1 = 0;
						var grandTotalForPatRoomsAmount1 = 0;
						var grandTotalForRadAmount1 = 0;
						var grandTotalForCardAmount1 = 0;
						var grandTotalForMedCapAmount1 = 0;
						var grandTotalForPharAmount1 = 0;
						var grandTotalForCommonServAmount1 = 0;
						var grandTotalForNeuroAmount1 = 0;
						var grandTotalForOthersAmount1 = 0;
						var billAmountSum = 0;
						var disAmountSum = 0;
						var refundAmountSum = 0;
						var netAmountSum = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								grandTotalForLabAmount1 += aaData[row[i]][7] * 1;
								grandTotalForConsAmount1 += aaData[row[i]][8] * 1;
								grandTotalForPatRoomsAmount1 += aaData[row[i]][9] * 1;
								grandTotalForRadAmount1 += aaData[row[i]][10] * 1;
								grandTotalForCardAmount1 += aaData[row[i]][11] * 1;
								grandTotalForMedCapAmount1 += aaData[row[i]][12] * 1;
								grandTotalForPharAmount1 += aaData[row[i]][13] * 1;
								grandTotalForCommonServAmount1 += aaData[row[i]][14] * 1;
								grandTotalForNeuroAmount1 += aaData[row[i]][15] * 1;
								grandTotalForOthersAmount1 += aaData[row[i]][16] * 1;
								billAmountSum += aaData[row[i]][17] * 1;
								disAmountSum += aaData[row[i]][18] * 1;
								refundAmountSum += aaData[row[i]][19] * 1;
								netAmountSum += aaData[row[i]][20] * 1;
							}
							document.getElementById("grandTotalForConsAmountForIPD").innerHTML = grandTotalForConsAmount1.toFixed(2);
							document.getElementById("grandTotalForPatRoomsAmountForIPD").innerHTML = grandTotalForPatRoomsAmount1.toFixed(2);
							document.getElementById("grandTotalForLabAmountForIPD").innerHTML = grandTotalForLabAmount1.toFixed(2);
							document.getElementById("grandTotalForRadAmountForIPD").innerHTML = grandTotalForRadAmount1.toFixed(2);
							document.getElementById("grandTotalForCardAmountForIPD").innerHTML = grandTotalForCardAmount1.toFixed(2);
							document.getElementById("grandTotalForMedCapAmountForIPD").innerHTML = grandTotalForMedCapAmount1.toFixed(2);
							document.getElementById("grandTotalForPharAmountForIPD").innerHTML = grandTotalForPharAmount1.toFixed(2);
							document.getElementById("grandTotalForCommonServAmountForIPD").innerHTML = grandTotalForCommonServAmount1.toFixed(2);
							document.getElementById("grandTotalForNeuroAmountForIPD").innerHTML = grandTotalForNeuroAmount1.toFixed(2);
							document.getElementById("grandTotalForOthersAmountForIPD").innerHTML = grandTotalForOthersAmount1.toFixed(2);
							document.getElementById("grandtotalBillAmountForIPD").innerHTML = billAmountSum.toFixed(2);
							document.getElementById("grandtotalDisAmountForIPD").innerHTML = disAmountSum.toFixed(2);
							document.getElementById("grandtotalRefundAmountForIPD").innerHTML = refundAmountSum.toFixed(2);
							document.getElementById("grandtotalNetAmountForIPD").innerHTML = netAmountSum.toFixed(2);
						}
					}
				});
}
function allDoctorAndSpecialityWiseRevForOPDFun(user) {
	var str = 'All Doctor And Speciality Wise Rev For OPD';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#allDoctorAndSpecialityWiseRevForOPDTbl', user,1);
	});
	$("#allDoctorAndSpecialityWiseRevForOPDTbl").dataTable({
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
						"sName" : "doctor_name"
					}, {
						"sName" : "dept_desc"
					}, {
						"sName" : "patient_id_count"
					}, {
						"sName" : "patient_id_count2"
					}, {
						"sName" : "laboratory_amt"
					}, {
						"sName" : "doctor_fee_amt"
					},  {
						"sName" : "radiology_amt"
					},{
						"sName" : "cardiology_amt"
					},{
						"sName" : "medical_capitals_amt"
					},{
						"sName" : "pharmacy_amt"
					},{
						"sName" : "common_services_amt"
					},{
						"sName" : "neuro_sciences_amt"
					},{
						"sName" : "other_collection_amt"
					},{
						"sName" : "total_bill_amt"
					},{
						"sName" : "discount_amount"
					}, {
						"sName" : "service_cancel_amt"
					}, {
						"sName" : "net_amount"
					}],

					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var grandTotSummaryForLabAmountForOPD1 = 0;
						var grandTotSummaryForConsAmountForOPD1 = 0;
						var grandTotSummaryForRadAmountForOPD1 = 0;
						var grandTotSummaryForCardAmountForOPD1 = 0;
						var grandTotSummaryForMedCapAmountForOPD1 = 0;
						var grandTotSummaryForPharAmountForOPD1 = 0;
						var grandTotSummaryForCommonServAmountForOPD1 = 0;
						var grandTotSummaryForNeuroAmountForOPD1 = 0;
						var grandTotSummaryForOthersAmountForOPD1 = 0;
						var grandTotSummaryBillAmountForOPD1 = 0;
						var grandTotSummaryDisAmountForOPD1 = 0;
						var grandTotSummaryRefundAmountForOPD1 = 0;
						var grandTotSummaryNetAmountForOPD1 = 0;
						var grandTotSummaryForOldVisittForOPD1=0;
						var grandTotSummaryForNewVisittForOPD1 =0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								grandTotSummaryForOldVisittForOPD1 += aaData[row[i]][2] * 1
								grandTotSummaryForNewVisittForOPD1 += aaData[row[i]][3] * 1
								grandTotSummaryForLabAmountForOPD1 += aaData[row[i]][4] * 1;
								grandTotSummaryForConsAmountForOPD1 += aaData[row[i]][5] * 1;
								grandTotSummaryForRadAmountForOPD1 += aaData[row[i]][6] * 1;
								grandTotSummaryForCardAmountForOPD1 += aaData[row[i]][7] * 1;
								grandTotSummaryForMedCapAmountForOPD1 += aaData[row[i]][8] * 1;
								grandTotSummaryForPharAmountForOPD1 += aaData[row[i]][9] * 1;
								grandTotSummaryForCommonServAmountForOPD1 += aaData[row[i]][10] * 1;
								grandTotSummaryForNeuroAmountForOPD1 += aaData[row[i]][11] * 1;
								grandTotSummaryForOthersAmountForOPD1 += aaData[row[i]][12] * 1;
								grandTotSummaryBillAmountForOPD1 += aaData[row[i]][13] * 1;
								grandTotSummaryDisAmountForOPD1 += aaData[row[i]][14] * 1;
								grandTotSummaryRefundAmountForOPD1 += aaData[row[i]][15] * 1;
								grandTotSummaryNetAmountForOPD1 += aaData[row[i]][16] * 1;
							}
							document.getElementById("grandTotSummaryForOldVisittForOPD").innerHTML = grandTotSummaryForOldVisittForOPD1.toFixed(0);
							document.getElementById("grandTotSummaryForNewVisittForOPD").innerHTML = grandTotSummaryForNewVisittForOPD1.toFixed(0);
							document.getElementById("grandTotSummaryForLabAmountForOPD").innerHTML = grandTotSummaryForLabAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForConsAmountForOPD").innerHTML = grandTotSummaryForConsAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForRadAmountForOPD").innerHTML = grandTotSummaryForRadAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForCardAmountForOPD").innerHTML = grandTotSummaryForCardAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForMedCapAmountForOPD").innerHTML = grandTotSummaryForMedCapAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForPharAmountForOPD").innerHTML = grandTotSummaryForPharAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForCommonServAmountForOPD").innerHTML = grandTotSummaryForCommonServAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForNeuroAmountForOPD").innerHTML = grandTotSummaryForNeuroAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryForOthersAmountForOPD").innerHTML = grandTotSummaryForOthersAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryBillAmountForOPD").innerHTML = grandTotSummaryBillAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryDisAmountForOPD").innerHTML = grandTotSummaryDisAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryRefundAmountForOPD").innerHTML = grandTotSummaryRefundAmountForOPD1.toFixed(2);
							document.getElementById("grandTotSummaryNetAmountForOPD").innerHTML = grandTotSummaryNetAmountForOPD1.toFixed(2);
						}
					}
				});
}

function allDoctorAndSpecialityWiseRevForIPDFun(user) {
	var str = 'All Doctor And Speciality Wise Rev For IPD';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#allDoctorAndSpecialityWiseRevForIPDTbl', user,1);
	});
	$("#allDoctorAndSpecialityWiseRevForIPDTbl").dataTable({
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
						"sName" : "doctor_name"
					}, {
						"sName" : "dept_desc"
					}, {
						"sName" : "patient_id_count"
					}, {
						"sName" : "laboratory_amt"
					}, {
						"sName" : "doctor_fee_amt"
					},{
						"sName" : "patient_room_amt"
					},  {
						"sName" : "radiology_amt"
					},{
						"sName" : "cardiology_amt"
					},{
						"sName" : "medical_capitals_amt"
					},{
						"sName" : "pharmacy_amt"
					},{
						"sName" : "common_services_amt"
					},{
						"sName" : "neuro_sciences_amt"
					},{
						"sName" : "other_collection_amt"
					},{
						"sName" : "total_bill_amt"
					},{
						"sName" : "discount_amount"
					}, {
						"sName" : "service_cancel_amt"
					}, {
						"sName" : "net_amount"
					}],

					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var grandTotSummaryForLabAmountForIPD1 = 0;
						var grandTotSummaryForConsAmountForIPD1 = 0;
						var grandTotSummaryForPatRoomsAmountForIPD1 = 0;
						var grandTotSummaryForRadAmountForIPD1 = 0;
						var grandTotSummaryForCardAmountForIPD1 = 0;
						var grandTotSummaryForMedCapAmountForIPD1 = 0;
						var grandTotSummaryForPharAmountForIPD1 = 0;
						var grandTotSummaryForCommonServAmountForIPD1 = 0;
						var grandTotSummaryForNeuroAmountForIPD1 = 0;
						var grandTotSummaryForOthersAmountForIPD1 = 0;
						var grandTotSummaryBillAmountForIPD1 = 0;
						var grandTotSummaryDisAmountForIPD1 = 0;
						var grandTotSummaryRefundAmountForIPD1 = 0;
						var grandTotSummaryNetAmountForIPD1 = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								grandTotSummaryForLabAmountForIPD1 += aaData[row[i]][3] * 1;
								grandTotSummaryForConsAmountForIPD1 += aaData[row[i]][4] * 1;
								grandTotSummaryForPatRoomsAmountForIPD1 += aaData[row[i]][5] * 1;
								grandTotSummaryForRadAmountForIPD1 += aaData[row[i]][6] * 1;
								grandTotSummaryForCardAmountForIPD1 += aaData[row[i]][7] * 1;
								grandTotSummaryForMedCapAmountForIPD1 += aaData[row[i]][8] * 1;
								grandTotSummaryForPharAmountForIPD1 += aaData[row[i]][9] * 1;
								grandTotSummaryForCommonServAmountForIPD1 += aaData[row[i]][10] * 1;
								grandTotSummaryForNeuroAmountForIPD1 += aaData[row[i]][11] * 1;
								grandTotSummaryForOthersAmountForIPD1 += aaData[row[i]][12] * 1;
								grandTotSummaryBillAmountForIPD1 += aaData[row[i]][13] * 1;
								grandTotSummaryDisAmountForIPD1 += aaData[row[i]][14] * 1;
								grandTotSummaryRefundAmountForIPD1 += aaData[row[i]][15] * 1;
								grandTotSummaryNetAmountForIPD1 += aaData[row[i]][16] * 1;
							}
							document.getElementById("grandTotSummaryForLabAmountForIPD").innerHTML = grandTotSummaryForLabAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForConsAmountForIPD").innerHTML = grandTotSummaryForConsAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForPatRoomsAmountForIPD").innerHTML = grandTotSummaryForPatRoomsAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForRadAmountForIPD").innerHTML = grandTotSummaryForRadAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForCardAmountForIPD").innerHTML = grandTotSummaryForCardAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForMedCapAmountForIPD").innerHTML = grandTotSummaryForMedCapAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForPharAmountForIPD").innerHTML = grandTotSummaryForPharAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForCommonServAmountForIPD").innerHTML = grandTotSummaryForCommonServAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForNeuroAmountForIPD").innerHTML = grandTotSummaryForNeuroAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryForOthersAmountForIPD").innerHTML = grandTotSummaryForOthersAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryBillAmountForIPD").innerHTML = grandTotSummaryBillAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryDisAmountForIPD").innerHTML = grandTotSummaryDisAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryRefundAmountForIPD").innerHTML = grandTotSummaryRefundAmountForIPD1.toFixed(2);
							document.getElementById("grandTotSummaryNetAmountForIPD").innerHTML = grandTotSummaryNetAmountForIPD1.toFixed(2);
						}
					}

					
				});
}
function itemWiseReportFun(user) {
	var str = 'Item Wise Report';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#itemWiseReportTbl', user,1);
	});
	$("#itemWiseReportTbl").dataTable({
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
						"sName" : "sNo"
					},  {
						"sName" : "patient_id"
					}, {
						"sName" : "patient_name"
					}, {
						"sName" : "age"
					},  {
						"sName" : "episode_id"
					},  {
						"sName" : "consultant_name"
					},  {
						"sName" : "referaldoc_name"
					},{
						"sName" : "super speciality"
					},{
						"sName" : "speciality"
					},{
						"sName" : "service_name"
						
					},{
						"sName" : "price"
					},{
						"sName" : "ispayment"
					},{
						"sName" : "encounter_type" 
					},{
						"sName" : "Remarks" 
					},{
						"sName" : "gen_by"
					},{
						"sName" : "gen_time"
					}],

					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var grandTotal1 = 0;
						
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								grandTotal1 += aaData[row[i]][10] * 1;
							}
							document.getElementById("grandTotal").innerHTML = grandTotal1.toFixed(2);
						}
					}
				});
}
function doctorAndSpecialityWiseTotalRevenueReportFun(user) {
	var str = 'Doctor And SpecialityWise Total Revenue';
	$("#pdf").live('click',function() {
		generatePDF1(false, str + ' ', 'From : '
				+ document.getElementById('frDate').value + '  To : '
				+ document.getElementById('tDate').value,
				'#doctorAndSpecialityWiseTotalRevenueReportTbl', user,1);
	});
	$("#doctorAndSpecialityWiseTotalRevenueReportTbl").dataTable({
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
						"sName" : "sNo"
					},  {
						"sName" : "patient_id"
					}, {
						"sName" : "patient_name"
					}, {
						"sName" : "episode_id"
					},  {
						"sName" : "doctor_name"
					},{
						"sName" : "op_doctor_fee"
					},{
						"sName" : "ip_doctor_fee"
					},{
						"sName" :  "ip_professional_charges"
					},{
						"sName" : "patient_room"
					},{
						"sName" : "laboratory"
					},{
						"sName" : "radiology"
					},{
						"sName" : "cardiology" 
					},{
						"sName" : "ot_procedures"
					},{
						"sName" : "anaesthesiology"
					},{
						"sName" : "pharmacy"
					},{
						"sName" : "common_services" 
					},{
						"sName" : "other_services"
					},{
						"sName" : "out_standing"
					},{
						"sName" : "service_cancel"
					},{
						"sName" : "discount_amount" 
					},{
						"sName" : "refund_amount"
					},{
						"sName" : "total_bill"
					}],
					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var totalOpDoctorFee = 0;
						var totalIPConsultation = 0;
						var totalIPProfessionalFees = 0;
						var totalPatientRoom = 0;
						var totalLaboratory = 0;
						var totalRadiology = 0;
						var totalCardiology = 0;
						var totalOT = 0;
						var totalAnaesthesiology = 0;
						var totalPharmacy = 0;
						var totalCommonSerives = 0;
						var totalOtherServices = 0;
						var totalOutstanding = 0;
						var totalCancellation = 0;
						var totalDisounts = 0;
						var totalRefunds = 0;
						var totalBill = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								totalOpDoctorFee += aaData[row[i]][5] * 1;
								totalIPConsultation += aaData[row[i]][6] * 1;
								totalIPProfessionalFees += aaData[row[i]][7] * 1;
								totalPatientRoom += aaData[row[i]][8] * 1;
								totalLaboratory += aaData[row[i]][9] * 1;
								totalRadiology += aaData[row[i]][10] * 1;
								totalCardiology += aaData[row[i]][11] * 1;
								totalOT += aaData[row[i]][12] * 1;
								totalAnaesthesiology += aaData[row[i]][13] * 1;
								totalPharmacy += aaData[row[i]][14] * 1;
								totalCommonSerives += aaData[row[i]][15] * 1;
								totalOtherServices += aaData[row[i]][16] * 1;
								totalOutstanding += aaData[row[i]][17] * 1;
								totalCancellation += aaData[row[i]][18] * 1;
								totalDisounts += aaData[row[i]][19] * 1;
								totalRefunds += aaData[row[i]][20] * 1;	
								totalBill += aaData[row[i]][21] * 1;	
							}
							document.getElementById("grandTotOpDoctorFee").innerHTML = totalOpDoctorFee.toFixed(2);
							document.getElementById("grandTotIPConsultation").innerHTML = totalIPConsultation.toFixed(2);
							document.getElementById("grandTotIPProfessionalFees").innerHTML = totalIPProfessionalFees.toFixed(2);
							document.getElementById("grandTotPatientRoom").innerHTML = totalPatientRoom.toFixed(2);
							document.getElementById("grandTotLaboratory").innerHTML = totalLaboratory.toFixed(2);
							document.getElementById("grandTotRadiology").innerHTML = totalRadiology.toFixed(2);
							document.getElementById("grandTotCardiology").innerHTML = totalCardiology.toFixed(2);
							document.getElementById("grandTotOT").innerHTML = totalOT.toFixed(2);
							document.getElementById("grandTotAnaesthesiology").innerHTML = totalAnaesthesiology.toFixed(2);
							document.getElementById("grandTotPharmacy").innerHTML = totalPharmacy.toFixed(2);
							document.getElementById("grandTotCommonSerives").innerHTML = totalCommonSerives.toFixed(2);
							document.getElementById("grandTotOtherServices").innerHTML = totalOtherServices.toFixed(2);
							document.getElementById("grandTotOutstanding").innerHTML = totalOutstanding.toFixed(2);
							document.getElementById("grandTotCancellation").innerHTML = totalCancellation.toFixed(2);
							document.getElementById("grandTotDisounts").innerHTML = totalDisounts.toFixed(2);
							document.getElementById("grandTotRefunds").innerHTML = totalRefunds.toFixed(2);
							document.getElementById("grandTotalBill").innerHTML = totalBill.toFixed(2);
						}
					}

				
				});
}

function PrivilegecardRenewalReportFun(user){
				str = 'PrivilegecardRenewalReport';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PrivilegecardRenewalReportTbl',user);
				});
				$("#PrivilegecardRenewalReportTbl").dataTable( {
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
												{ "sName": "gender" },
												{ "sName": "cardexpOn", },
												{ "sName": "cardexprenewdate"},
												{ "sName": "renamt"},	
												{ "sName": "valid"},
												{ "sName": "genBy"}
												
											 ]
				});
			}
			

//ipFinalBillAmt,ipPaidBillAmt,ipDiscBillAmt,ipRefBillAmt,ipNetBillAmt,ipDueBillAmt
function closeWin(){
	if(wind && wind.open() && !wind.closed)wind.close();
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