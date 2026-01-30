<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.BedCountVO"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Date"%>
<%
	TokenProcessor tp = TokenProcessor.getInstance();
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy(HH:mm)");
	SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
	Date date = new Date();
	tp.saveToken(request);
	ArrayList list = null;
	int listSize = 0;
	if (request.getAttribute("reportCategoryList") != null) {
		list = (ArrayList) request.getAttribute("reportCategoryList");
		listSize = list.size();
		}
	HttpSession session1 = request.getSession(false);
	String userName = session1.getAttribute("LoginUser").toString();
%>
<head>
<script type="text/javascript" src="js/validations.js"></script>
<script type="text/javascript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/pdfmake.js"></script>
<script type="text/javascript" src="js/vfs_fonts.js"></script>
<script type="text/javascript" src="js/generic.js"></script>

<style>
.hide {
	visibility: hidden
}
</style>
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
					<%Date fromDate = null;
			Date toDate = null;
			String reportCategory = "";
			if (request.getAttribute("fromDate") != null
					&& !request.getAttribute("fromDate").equals("")) {
				fromDate = (Date) request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf2.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf2.format(fromDate)%>';
					<%}
			if (request.getAttribute("toDate") != null
					&& !request.getAttribute("toDate").equals("")) {
				toDate = (Date) request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf2.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf2.format(toDate)%>';
					<%}
			if (request.getAttribute("reportCategory") != null
					&& !request.getAttribute("reportCategory").equals("")) {
				reportCategory = (String) request
						.getAttribute("reportCategory");%>
						
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							<%if (reportCategory.equals("bedCategoryWiseOccupancyReport")) {
					String rprttxt = "Bed Category Wise Occupancy Report as on "
							+ sdf1.format(date);%>
								document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
						<%} else {%>
								document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
							<%}%>
					<%}
			if (!reportCategory.equals("")
					&& reportCategory.equals("roomAllocationTrackSheet")) {%>
							roomAllocationTrackSheet();
							document.getElementById('roomAllocationTrackSheetTbl').style.display	=	"table";
					<%}
			if (!reportCategory.equals("")
					&& reportCategory.equals("bedStatisticsReport")) {%>
							$('#fromDate').hide();
							$('#toDate').hide();
							$('#fromDateLbl').hide();
							$('#toDateLbl').hide();
							bedStatisticsReport();
							document.getElementById('bedStatisticsReportTbl').style.display	=	"table";
					<%}
			if (!reportCategory.equals("")&& reportCategory.equals("bedCategoryWiseOccupancyReport")) {%>
					$('#fromDate').hide();
					$('#toDate').hide();
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();
					bedCategoryWiseOccupancyReport();
					document.getElementById('bedCategoryWiseOccupancyReportTbl').style.display	=	"table";
			<%}if(!reportCategory.equals("") && reportCategory.equals("bedMovementReport")){%>
					/*$('#fromDate').hide();
					$('#toDate').hide();
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();*/
					bedMovementReport();
					document.getElementById('bedMovementReportTbl').style.display	=	"table";
			
			<%	}if(!reportCategory.equals("") && reportCategory.equals("BedTransferReport")){%>
								
							BedTransferReport();
							document.getElementById('bedTransferReportTbl').style.display	=	"table";
					<%	}%>
						
							
			});			
			function enable(value){
				if(value=="bedStatisticsReport" || value=="bedCategoryWiseOccupancyReport" ){
					$('#fromDate').hide();
					$('#toDate').hide();
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();
				}else if(value=="BedTransferReport"){
					$('#fromDate').show();
					$('#toDate').show();
					$('#fromDateLbl').show();
					$('#toDateLbl').show();
					$('.fd span').remove();
					fromDate.removeAttribute("class");
					$('.td span').remove();
					toDate.removeAttribute("class");
					//patientId.removeAttribute("class");
					$('#patientId').show();
					$('#pID').show();
				}else{
					$('#fromDate').show();
					$('#toDate').show();
					$('#fromDateLbl').show();
					$('#toDateLbl').show();
				}
			}
			var str;
			function roomAllocationTrackSheet(){	
			str = 'Room Allocation Track Sheet Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#roomAllocationTrackSheetTbl','<%=userName%>');
			});
				$("#roomAllocationTrackSheetTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "Room Allocation Track Sheet Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "patientId" },
											{ "sName": "episodeId" },
											{ "sName": "patientName" },
											{ "sName": "DOA" },
											{ "sName": "doctorName"},
											{ "sName": "optedFor"},
											{ "sName": "alloted"},
											{ "sName": "roomNo"},
											{ "sName": "cash/credit"},
											{ "sName": "remarks"}
										]
				});
			}
			function bedStatisticsReport(){	
			str = 'bed Statistics Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ',"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,'#bedStatisticsReportTbl','<%=userName%>');
			});
				$("#bedStatisticsReportTbl").dataTable( {
						"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Bed Statistics Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "id","bVisible": false  },
											{  "sName": "floor","bSortable": false  },
											{  "sName": "ratetype" },
											{ "sName": "total" },
											{ "sName": "available" },
											{ "sName": "booked" },
											{ "sName": "maintanence"},
											{ "sName": "occupied"}
										]
							/*"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var grandTotalBeds = 0;
								var grandAvailBeds = 0;
								var grandBookedBeds = 0;
								var grandMaintanenceBeds = 0;
								var grandOccupiedBeds = 0;
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										if(!isNaN(aaData[row[i]][3])){
											grandTotalBeds += aaData[row[i]][3]*1;
										}
										if(!isNaN(aaData[row[i]][4])){
											grandAvailBeds += aaData[row[i]][4]*1;
										}
										if(!isNaN(aaData[row[i]][5])){
											grandBookedBeds += aaData[row[i]][5]*1;
										}
										if(!isNaN(aaData[row[i]][6])){
											grandMaintanenceBeds += aaData[row[i]][6]*1;
										}
										if(!isNaN(aaData[row[i]][7])){
											grandOccupiedBeds += aaData[row[i]][7]*1;
										}
									}
									document.getElementById("grandTotalBeds").innerHTML=grandTotalBeds;
									document.getElementById("grandAvailBeds").innerHTML=grandAvailBeds;
									document.getElementById("grandBookedBeds").innerHTML=grandBookedBeds;
									document.getElementById("grandMaintanenceBeds").innerHTML=grandMaintanenceBeds;
									document.getElementById("grandOccupiedBeds").innerHTML=grandOccupiedBeds;
								}	
							}*/
				});
			}
			function bedCategoryWiseOccupancyReport(){	
			str = 'bed Category Wise Occupancy Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#bedCategoryWiseOccupancyReportTbl','<%=userName%>');
				});
		$("#bedCategoryWiseOccupancyReportTbl")
				.dataTable(
						{
							"oTableTools" : {
								"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons" : [ {
									"sExtends" : "xls",
									"sTitle" : "Bed Category Wise Occupancy Report"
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
								"sName" : "id",
								"bVisible" : false
							}, {
								"sName" : "ratetype"
							}, {
								"sName" : "available"
							}, {
								"sName" : "booked"
							}, {
								"sName" : "maintanence"
							}, {
								"sName" : "occupied"
							}, {
								"sName" : "total"
							} ],
							"fnFooterCallback" : function(nRow, aaData, iStart,
									iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var grandTotalBeds = 0;
								var grandAvailBeds = 0;
								var grandBookedBeds = 0;
								var grandMaintanenceBeds = 0;
								var grandOccupiedBeds = 0;
								if (row.length >= 1
										&& aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										if (!isNaN(aaData[row[i]][6])) {
											grandTotalBeds += aaData[row[i]][6] * 1;
										}
										if (!isNaN(aaData[row[i]][2])) {
											grandAvailBeds += aaData[row[i]][2] * 1;
										}
										if (!isNaN(aaData[row[i]][3])) {
											grandBookedBeds += aaData[row[i]][3] * 1;
										}
										if (!isNaN(aaData[row[i]][4])) {
											grandMaintanenceBeds += aaData[row[i]][4] * 1;
										}
										if (!isNaN(aaData[row[i]][5])) {
											grandOccupiedBeds += aaData[row[i]][5] * 1;
										}
									}
									document.getElementById("totalBeds").innerHTML = grandTotalBeds;
									document.getElementById("availBeds").innerHTML = grandAvailBeds;
									document.getElementById("bookedBeds").innerHTML = grandBookedBeds;
									document.getElementById("maintanenceBeds").innerHTML = grandMaintanenceBeds;
									document.getElementById("occupiedBeds").innerHTML = grandOccupiedBeds;
								}
							}
						});
	}
	function bedMovementReport(){	
		str = 'Bed Movement Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#bedMovementReportTbl','<%=userName%>');
		});
			$("#bedMovementReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
								
								{
									"sExtends": "xls",
									"sTitle": "Bed Movement Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
									"bShowAll": false
								}
								
							]
						},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "Sno" },
										{ "sName": "patientId" },
										{ "sName": "EpisodeId" },
										{ "sName": "patientName" },
										{ "sName": "gender" },
										{ "sName": "age" },
										{ "sName": "Primary Consultant" },
										{ "sName": "Category" },
										{ "sName": "Date of Admission" },
										{ "sName": "Movement Date And Time" }, 	
										{ "sName": "From Ward Description" },
										{ "sName": "From Bed Number" }, 
										{ "sName": "To Ward Description" },											
										{ "sName": "toBedNo" },											
										{ "sName": "reason"},
										{ "sName": "transferedBy" }
										
									]
																
			});
		}
	
	function BedTransferReport(){	
		str = 'Bed Transfer Report';
		//alert(str);
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#bedTransferReportTbl','<%=userName%>');
		});
			$("#bedTransferReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
								
								{
									"sExtends": "xls",
									"sTitle": "Bed Transfer Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
									"bShowAll": false
								}
								
							]
						},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{  "sName": "Sno" },
										{  "sName": "patientId" },
										{ "sName": "patientName" },
										{ "sName": "visitId" },
										{ "sName": "fromBed" },
										{ "sName": "toBed"},
										{ "sName": "fromFloor"},
										{ "sName": "toFloor"},
										{"sName":"fromNursingStation"},
										{"sName":"toNursingStation"},
										{"sName":"transferredDate"},
										{"sName":"transferredBy"}
									]
			});
		}
		
		
		function exportToExcelFun(val) {
				if(val=="roomAllocationTrackSheet"){
						$j('#roomAllocationTrackSheetTbl').table2excel({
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
				
				
				if(val=="bedStatisticsReport"){
						$j('#bedStatisticsReportTbl').table2excel({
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
				
				if(val=="bedCategoryWiseOccupancyReport"){
						$j('#bedCategoryWiseOccupancyReportTbl').table2excel({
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
				
				if(val=="bedMovementReport"){
						$j('#bedMovementReportTbl').table2excel({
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
				
				if(val=="BedTransferReport"){
						$j('#bedTransferReportTbl').table2excel({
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

</script>
</head>
<body>
	<div id="content">
		<div id="wrapper_report">
			<div style="" id="titletxt">
				<h3>Bed Management Reports</h3>
			</div>
			<form id="searchForm" name="searchForm" action="bedMgmtReports.do"
				method="post">
				<table>
					<tr>
						<td>Report Category<span class="mandatory">*</span></td>
						<td><select style="background-color: #ECF6C3; width: 120px;"
							name="reportCategory" id="reportCategory"
							class="validate[required]" onChange="enable(this.value)">
								<option value="">Select</option>
								<option value="roomAllocationTrackSheet">Room Allocation Track Sheet</option>
								<option value="bedStatisticsReport">Bed Statistics Report</option>
								<option value="bedCategoryWiseOccupancyReport">Bed Category Wise Occupancy Report</option>
								<option value="bedMovementReport">Bed Movement Report</option>
								<option value="BedTransferReport">Bed Transfer Report</option>
						</select></td>
						<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
						<td><input type="text" id="fromDate" name="fromDate"
							style="background-color: #ECF6C3;"
							class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" />
							<input type="hidden" name="frDate" id="frDate" /></td>
						<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
						<td><input type="text" id="toDate" name="toDate"
							style="background-color: #ECF6C3;"
							class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" />
							<input type="hidden" name="tDate" id="tDate" /></td>
					</tr>

				</table>
				<table width="100%">
					<tr>
						<th class="tblFooters" align="right" colspan="2"><input
							type="submit" id="printReport" name="printReport" value="Search"
							onclick="set('displayBedMgmtReport')" /> <input type="hidden"
							id="dispatch" name="dispatch" /></th>
					</tr>
				</table>
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print"
					align="right" style="text-align: right; float: right;" />
					
					
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
				<table id="roomAllocationTrackSheetTbl" style="display: none"
					class="display">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Patient Id</th>
							<th>Patient Name</th>
							<th>Encounter Id</th>
							<th>DOA</th>
							<th>Consultant</th>
							<th>Opted for</th>
							<th>Allotted</th>
							<th>Room No</th>
							<th>Cash/Credit</th>
							<th>Remarks</th>
						</tr>
					</thead>
					<tbody>
						<%
							if (!reportCategory.equals("")
									&& reportCategory.equals("roomAllocationTrackSheet")
									&& list != null && list.size() > 0) {
								for (int i = 0; i < listSize; i++) {
									Object[] obj = (Object[]) list.get(i);
						%>
						<tr>
							<td align="center"><%=i + 1%></td>
							<%if (obj[0] != null) {%>
							<td><%=obj[0]%></td>
							<%} else {%>
							<td></td>
							<%}String patName = "";
								if (obj[1] != null) {
									patName = obj[1].toString();
								}
								if (obj[2] != null) {
								patName = patName + " " + obj[2].toString();
								}%>
							<td><%=patName%></td>
							<%if (obj[3] != null) {%>
							<td><%=obj[3]%></td>
							<%} else {%>
							<td></td>
							<%}if (obj[4] != null) {%>
							<td><%=sdf2.format(obj[4])%></td>
							<%} else {%>
							<td></td>
							<%}String docName = "";
								if (obj[5] != null) {
									docName = obj[5].toString();
								}
								if (obj[6] != null) {
									docName = docName + " " + obj[6].toString();
								}%>
							<td><%=docName%></td>
							<%if (obj[7] != null) {%>
							<td><%=obj[7].toString()%></td>
							<%} else {%>
							<td></td>
							<%}if (obj[8] != null) {%>
							<td><%=obj[8].toString()%></td>
							<%} else {%>
							<td></td>
							<%}if (obj[9] != null) {%>
							<td><%=obj[9].toString()%></td>
							<%} else {%>
							<td></td>
							<%}if (obj[10] != null) {
									if (obj[10].toString().equalsIgnoreCase("SELF")) {%>
										<td>CASH</td>
									<%} else {%>
										<td><%=obj[10]%></td>
									<%}
							} else {%>
								<td></td>
							<%}%>
								<td></td>
						</tr>
						<%}%>
						<%}%>
					</tbody>
				</table>
				<table id="bedStatisticsReportTbl" style="display: none"
					class="display">
					<thead>
						<tr>
							<th></th>
							<th>Floor</th>
							<th>Room Category</th>
							<th>Available</th>
							<th>Booked</th>
							<th>Maintenance</th>
							<th>Occupied</th>
							<th>Total</th>
						</tr>
					</thead>
					<tbody>
						<%
							if (!reportCategory.equals("")
									&& reportCategory.equals("bedStatisticsReport")
									&& list != null && list.size() > 0) {
								for (int i = 0; i < listSize; i++) {
									Object[] obj = (Object[]) list.get(i);
									if (obj.length > 1 && obj[1] != null
											&& obj[1].toString().equalsIgnoreCase("TOTAL")) {
						%>
						<tr style="background: #848484">
							<%
								} else {
							%>
						
						<tr>
							<%
								}
							%>
							<td></td>
							<%
								if (obj.length > 0 && obj[0] != null) {
							%>
							<td><%=obj[0].toString()%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 1 && obj[1] != null) {
							%>
							<td><%=obj[1].toString()%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 2 && obj[2] != null) {
							%>
							<td><%=obj[2]%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 3 && obj[3] != null) {
							%>
							<td><%=obj[3]%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 4 && obj[4] != null) {
							%>
							<td><%=obj[4]%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 5 && obj[5] != null) {
							%>
							<td><%=obj[5]%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
										if (obj.length > 6 && obj[6] != null) {
							%>
							<td><%=obj[6]%></td>
							<%
								} else {
							%>
							<td></td>
							<%
								}
							%>
						</tr>

						<%
							}list.size();
						%>
						<!-- <tfoot>
										<tr class="availableDates">
											<td></td>
											<td></td>
											<td><b>Grand Total</b></td>
											<td id="grandTotalBeds"  style="font-weight:bold;" align="right"></td>
											<td id="grandAvailBeds" style="font-weight:bold;" align="right"></td>
											<td id="grandBookedBeds" style="font-weight:bold;" align="right"></td>
											<td id="grandMaintanenceBeds"  style="font-weight:bold;" align="right"></td>
											<td id="grandOccupiedBeds"  style="font-weight:bold;" align="right"></td>
										</tr>
									</tfoot> -->
						<%
							}
						%>
					</tbody>
				</table>
				
				<table id="bedTransferReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient Id</th>
								<th>Patient Name</th>
								<th>Visit Id</th>
								<th>From Bed</th>
								<th>To Bed</th>
								<th>From Floor</th>
								<th>To Floor</th>
								<th>From Nursing Station</th>
								<th>To Nursing Station</th>
								<th>Transferred Date And Time</th>
								<th>Transferred By</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("BedTransferReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
												<td align="center"><%=i+1%></td>
										<%	if(obj[0]!=null){%>
													<td><%=obj[0]%></td>
											<%	}else{%>
												<td></td>
											<%	}
												String patName = "";
												if(obj[1]!=null){
													patName = obj[1].toString();
												}if(obj[2]!=null){
													patName = patName+" "+obj[2].toString();
												}%>
												<td><%=patName%></td>
											<%	if(obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{%>
													<td></td>
											<%	}	
											if(obj[4]!=null){%>
											<td><%=obj[4]%></td>
									<%	}else{%>
											<td></td>
									<%	}
												if(obj[9]!=null){%>
												<td><%=obj[9]%></td>
										<%	}else{%>
												<td></td>
										<%	}
												if(obj[5]!=null){%>
													<td><%=obj[5]%></td>
												
										<%	}else{%>
												<td></td>
										<%	}
										if(obj[10]!=null){%>
												<td><%=obj[10]%></td>
												
										<%	}else{%>
												<td></td>
										<%	}
											if(obj[6]!=null){%>
												<td><%=obj[6]%></td>
												
										<%	}else{%>
												<td></td>
										<%	}
							             if(obj[11]!=null){%>
												<td><%=obj[11]%></td>
												
										<%	}else{%>
												<td></td>
										<%	}
										if(obj[7]!=null){%>
												<td><%=obj[7]%></td>
												
										<%	}else{%>
												<td></td>
										<%	}
										 if(obj[8]!=null){%>
											<td><%=obj[8]%></td>
											
									<%	}else{%>
											<td></td>
									<%	}
													%>
											
										</tr>
								  <%}%>
									<tfoot>
									<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						</tfoot>
						<%		}%>
						
						</tbody>
					</table>
				
				<table id="bedCategoryWiseOccupancyReportTbl" style="display: none"
					class="display">
					<thead>
						<tr>
							<th></th>
							<th>Room Category</th>
							<th>Available</th>
							<th>Booked</th>
							<th>Maintenance</th>
							<th>Occupied</th>
							<th>Total</th>
						</tr>
					</thead>
					<tbody>
						<%
							if (!reportCategory.equals("")
									&& reportCategory.equals("bedCategoryWiseOccupancyReport")
									&& list != null && list.size() > 0) {
								for (int i = 0; i < listSize; i++) {
									Object[] obj = (Object[]) list.get(i);
						%>
						<td></td>
						<%
							if (obj.length > 0 && obj[0] != null) {
						%>
						<td><%=obj[0].toString()%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
									if (obj.length > 1 && obj[1] != null) {
						%>
						<td><%=obj[1]%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
									if (obj.length > 2 && obj[2] != null) {
						%>
						<td><%=obj[2]%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
									if (obj.length > 3 && obj[3] != null) {
						%>
						<td><%=obj[3]%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
									if (obj.length > 4 && obj[4] != null) {
						%>
						<td><%=obj[4]%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
									if (obj.length > 5 && obj[5] != null) {
						%>
						<td><%=obj[5]%></td>
						<%
							} else {
						%>
						<td></td>
						<%
							}
						%>
						</tr>

						<%
							}list.clear();
						%>
					
					<tfoot>
						<tr class="availableDates">
							<td></td>
							<td><b>Total</b></td>
							<td id="availBeds" style="font-weight: bold;" align="right"></td>
							<td id="bookedBeds" style="font-weight: bold;" align="right"></td>
							<td id="maintanenceBeds" style="font-weight: bold;" align="right"></td>
							<td id="occupiedBeds" style="font-weight: bold;" align="right"></td>
							<td id="totalBeds" style="font-weight: bold;" align="right"></td>
						</tr>
					</tfoot>
					<%}%>
					</tbody>
				</table>
				<table id="bedMovementReportTbl" style="display:none" class="display">
					<thead>
						<tr>
							<th>S.No</th> 										
							<th>Patient Id</th>							
							<th>Patient Name</th>
							<th>Episode Id</th>
							<th>Gender</th>
							<th>Age</th>
							<th>Primary Consultant</th>
							<th>Category</th>
							<th>Date of Admission</th>
							<th>Movement Date And Time</th>
							<th>from Ward Description</th>
							<th>from Bed No</th>
							<th>To ward Description</th>
							<th>to Bed No</th>
							<th>Reason</th>                          
							<th>Transfered By</th>
														
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("bedMovementReport") && list!=null && list.size()>0){ 
								for(int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);%>
									<tr>
											<%	if(obj!=null){%>
									<td><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>0 && obj[0]!=null){%>						
									<td ><%=obj[0].toString() %></td>
								<%}else{ %>
									<td></td>
							<%}if(obj.length>1 && obj[1]!=null){%>						
									<td ><%=obj[1].toString() %></td>
								<%}else{ %>
									<td></td>
							   <%}
								if(obj.length>2 && obj[2]!=null){%>						
									<td ><%=obj[2].toString() %></td>
								<%}else{ %>
									<td></td>
							   <%}
								if(obj.length>3 && obj[3]!=null){%>						
									<td ><%=obj[3].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}
								if(obj.length>4 && obj[4]!=null){%>						
									<td ><%=obj[4].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>6 && obj[6]!=null){%>						
									<td ><%=obj[6].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>16 && obj[16]!=null){%>						
									<td ><%=obj[16] %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>5 && obj[5]!=null){%>						
									<td ><%=obj[5].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>10 && obj[10]!=null){%>						
									<td ><%=obj[10].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>13 && obj[13]!=null){%>						
									<td ><%=obj[13].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>11 && obj[11]!=null){%>						
									<td ><%=obj[11].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>15 && obj[15]!=null){%>						
									<td ><%=obj[15].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>12 && obj[12]!=null){%>						
									<td ><%=obj[12].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>14 && obj[14]!=null){%>						
									<td ><%=obj[14].toString() %></td>
								<%}else{ %>
									<td></td>
								<%}if(obj.length>9 && obj[9]!=null){%>						
									<td ><%=obj[9].toString() %></td>
								<%}else{ %>
									<td></td>
								
								<%}%>
									</tr>
							  <%}%>
								
					<%		}%>	
					
					</tbody>
				</table>
				<style type="text/css">
					#roomAllocationTrackSheetTbl td,th {
						font-size: 10px;
					}

					#bedStatisticsReportTbl td,th {
						font-size: 10px;
					}

					#bedCategoryWiseOccupancyReportTbl td,th {
						font-size: 10px;
					}
					#bedMovementReportTbl td, th {
						font-size: 10px;
					}
					#bedTransferReportTbl td, th {
							font-size: 10px;
						}
				</style>
			<%	if (list != null && list.size() > 0){
					list.clear();
				}%>
		</form>
	</div>
		
	</div>
</body>
