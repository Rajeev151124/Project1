<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df 		= new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	String reportCategory	= "";
		if(request.getAttribute("reportCategoryList")!=null){
			list	=	(ArrayList)request.getAttribute("reportCategoryList");
		}
		
		HttpSession	session1					=	request.getSession(false);
		String userName		=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
		<script>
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
				$("#fromTime").timepicker();
				$("#toTime").timepicker({
					onSelect: function(dateText,inst){
						console.log("dateText = "+dateText+"   inst : "+inst);
						var fromTime = $('#fromTime').val();
						calculateTime();
					}
				});				
			});
			
			function calculateTime() {
			   var fromTime = $('#fromTime').val();
			   var toTime = $('#toTime').val();
			   var fromDate = $('#fromDate').val();
			   var toDate = $('#toDate').val();
			   var startTimeArray = fromTime.split(":");
			   var startInputHrs = parseInt(startTimeArray[0]);
			   var startInputMins = parseInt(startTimeArray[1]);

			   var endTimeArray = toTime.split(":");
			   var endInputHrs = parseInt(endTimeArray[0]);
			   var endInputMins = parseInt(endTimeArray[1]);

			   var startMin = startInputHrs*60 + startInputMins;
			   var endMin = endInputHrs*60 + endInputMins;
			   var result;
			  if (endMin < startMin && fromDate==toDate) {
				  jQuery.blockUI({ 
						theme:     true, 
						message:  'To Time should not be Lessthan From Time', 
						timeout:   2000 
					});
			   } else {
				  result = endMin - startMin;
			   }

			   var minutesElapsed = result % 60;
			   var hoursElapsed = (result - minutesElapsed) / 60;
			   var elapsedTime = hoursElapsed + ":" + (minutesElapsed < 10 ? '0'+minutesElapsed : minutesElapsed)
				console.log(elapsedTime);
				if(elapsedTime === "0:00" && fromDate==toDate )
				{
					jQuery.blockUI({ 
						theme:     true, 
						message:  'From time and To time should not be same', 
						timeout:   2000 
					});
					$("#toTime").val("");
				} 
			}
			
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	Date fromDate		= null;
					Date toDate			= null;
					String fromTime		= null;
					String toTime		= null;
					
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
						fromDate	=	(Date)request.getAttribute("fromDate");%>
						document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';					
						document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
				<%	}
					if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
						toDate	=	(Date)request.getAttribute("toDate");%>
						document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
						document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
						//CensusReport();
						//document.getElementById('censusreportTbl').style.display	=	"table";
						//document.getElementById("rprtText").innerHTML='CENSUS REPORT';
				<%	}
					if(request.getAttribute("fromTime")!=null && !request.getAttribute("fromTime").equals("")){
						fromTime	=	(String)request.getAttribute("fromTime");%>
						document.getElementById('fromTime').value='<%=fromTime%>';
						document.getElementById('frTime').value='<%=fromTime%>';
				<%	}
					if(request.getAttribute("toTime")!=null && !request.getAttribute("toTime").equals("")){
						toTime	=	(String)request.getAttribute("toTime");%>
						document.getElementById('toTime').value='<%=toTime%>';
						document.getElementById('tTime').value='<%=toTime%>';
				<%	}
					if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
						reportCategory	=	(String)request.getAttribute("reportCategory");%>
						$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
				<%	}
					if(!reportCategory.equals("") && reportCategory.equals("censusSummary")){
						String rprttxt = "Census Summary   from    "+sdf1.format(fromDate)   +"   "+"   to  "+     sdf1.format(toDate);%>
						censusSummary();
						document.getElementById('censusSummaryTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
				<%	}
					if(!reportCategory.equals("") && reportCategory.equals("censusDetails")){
						String rprttxt = "Census Details   from    "+sdf1.format(fromDate)   +"   "+"   to  "+     sdf1.format(toDate);%>
						censusDetails();
						document.getElementById('censusDetailsTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='<%=rprttxt%>';		
				<%	}
				%>
					
			});	
		
			function censusSummary(){	
			str = 'census Summary';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#censusSummaryTbl','<%=userName%>');
			});
				$("#censusSummaryTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									{
										"sExtends": "xls",
										"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{ "sName": "Sno" },
											{ "sName": "Currentinpatients" },
											{ "sName": "No" },
											{ "sName": "Payer" },
											{ "sName": "No" },
											{ "sName": "MedicalDischarge" },
											{ "sName": "No" },
											{ "sName": "FinalDischarge" },
											{ "sName": "No" },
											{ "sName": "OPDVisits" },
											{ "sName": "No" },
											{ "sName": "RadiologyServices" },
											{ "sName": "No" },
											{ "sName": "A&EVisits" },
											{ "sName": "No" },
											{ "sName": "Procedures" },
											{ "sName": "No" }											
										]	
							
				});
			}
			function censusDetails(){	
			str = 'census Details';
			$("#pdf").live('click',function()
			{		
				generatePDFCensus(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#censusDetailsTbl','<%=userName%>');
			});
				$("#censusDetailsTbl").dataTable({
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [									
									{										
										"sExtends": "xls",
										"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
									}																		
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "" },
											{  "sName": "Sno" },
											{  "sName": "PatientName"},
											{  "sName": "CHID"},
											{  "sName": "DateOfAdmission"},
											{  "sName": "Location"},
											{  "sName": "ConsultantName"},
											{  "sName": "Payer"},
											{  "sName": "PatientCategory"},
											{  "sName": "PatientSource"},
											{  "sName": "Diagnosis"}
										]	
							
				});
			}
			$("#censusSummaryTbl th").css("font-size","13px");
			$("#censusDetailsTbl th").css("font-size","13px");
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}

			function exportToExcelFun(val) {
                                if(val=="censusSummary"){
                                                $j('#censusSummaryTbl').table2excel({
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
								if(val=="censusDetails"){
                                                $j('#censusDetailsTbl').table2excel({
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
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Census Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="censusReportAction.do" method="post">	
				<table>
					<tr>
						<td>Report Category<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" >	
									<option value="">Select</option>
									<option value="censusSummary">Census Summary</option>
									<option value="censusDetails">Census Details</option>
								</select>
							</td>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
						<td>From Time</td>
						<td>
							<input type="text" id="fromTime" name="fromTime" style="background-color: #ECF6C3;" class="input_field_medium validate[maxSize[8]]" readonly/>
							<input type="hidden" name="frTime" id="frTime"/>
						</td>
						<td>To Time</td>
						<td>
							<input type="text" id="toTime" name="toTime" style="background-color: #ECF6C3;" class="input_field_medium validate[maxSize[8]]" readonly />
							<input type="hidden" name="tTime" id="tTime"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('censusReport')" />
							<input type="reset" id="reset" name="reset" value="Reset" />
							<input type="hidden" id="dispatch" name="dispatch" />
						</th>
					</tr>
				</table>
				
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;margin:0 10px;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
				<div id="demo_jui">
					<table id="censusSummaryTbl" style="display:none" class="display">	
						<thead>
							<tr>
								<th>S.No</th>
								<th>Current InPatients</th>
								<th>No</th>
								<th>Payer</th>
								<th>No</th>
								<th>Medical Discharges</th>
								<th>No</th>
								<th>Financial Discharges</th>
								<th>No</th>
								<th>OPD Visits</th>
								<th>No</th>
								<th>Radiology Services</th>
								<th>No</th>
								<th>AE Visits</th>
								<th>No</th>
								<th>Procedures</th>
								<th>No</th>								
							</tr>
						</thead>
						<tbody>	
						<% 	if(!reportCategory.equals("") && reportCategory.equals("censusSummary") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
									<tr>
										<%	if(obj!=null){%>
												<td align="left"><%=i+1%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>
												<td  align="left"><%=obj[0].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>1 && obj[1]!=null){%>
												<td  align="left"><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>2 && obj[2]!=null){%>
												<td  align="left"><%=obj[2].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>3 && obj[3]!=null){%>
												<td  align="left"><%=obj[3].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>4 && obj[4]!=null){%>
												<td  align="left"><%=obj[4].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>5 && obj[5]!=null){%>
												<td  align="left"><%=obj[5].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>6 && obj[6]!=null){%>
												<td  align="left"><%=obj[6].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>7 && obj[7]!=null){%>
												<td  align="left"><%=obj[7].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>8 && obj[8]!=null){%>
												<td  align="left"><%=obj[8].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>9 && obj[9]!=null){%>
												<td  align="left"><%=obj[9].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>10 && obj[10]!=null){%>
												<td  align="left"><%=obj[10].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>11 && obj[11]!=null){%>
												<td  align="left"><%=obj[11].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>12 && obj[12]!=null){%>
												<td  align="left"><%=obj[12].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>13 && obj[13]!=null){%>
												<td  align="left"><%=obj[13].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>14 && obj[14]!=null){%>
												<td  align="left"><%=obj[14].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>15 && obj[15]!=null){%>
												<td  align="left"><%=obj[15].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	} %>
									</tr>
										
						<% 	}%>
					  <%} %>
						</tbody>
					</table>
					<table id="censusDetailsTbl" style="display:none" class="display">	
						<thead>
							<tr>
								<th style="display:none"></th>								
								<th>SNo</th>
								<th>Patient Name</th>
								<th>CHID</th>
								<th>Date Of Admission</th>
								<th>Location</th>
								<th>Consultant Name</th>
								<th>Payer</th>
								<th>Patient Category</th>
								<th>Patient Source</th>
								<th>Diagnosis</th>
							</tr>
						</thead>
						<tbody>	
						<% 	if(!reportCategory.equals("") && reportCategory.equals("censusDetails") && list!=null && list.size()>0){ 
									int j=1;
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
									<tr>
										<td style="display:none">.</td>
										<%	if(obj[0]!=null){%>
												<td align="left"><%=j%></td>
												<%j++;%>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>
												<td align="left"><%=obj[0].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>1 && obj[1]!=null){%>
												<td align="left"><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>2 && obj[2]!=null){%>
												<td align="left"><%=obj[2].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>3 && obj[3]!=null){%>
												<td align="left"><%=obj[3].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>4 && obj[4]!=null){%>
												<td align="left"><%=obj[4].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>5 && obj[5]!=null){%>
												<td align="left"><%=obj[5].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>6 && obj[6]!=null){%>
												<td align="left"><%=obj[6].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>7 && obj[7]!=null){%>
												<td align="left"><%=obj[7].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>8 && obj[8]!=null){%>
												<td align="left"><%=obj[8].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									</tr>
										
						<% 	}%>
					  <%} %>
						</tbody>
					</table>
				</div>	
				</form>
			</div>
		</div>
	</body>
	