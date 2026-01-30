<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.BedCountVO"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd-MMM-yyyy(HH:mm)");
	SimpleDateFormat sdf2   =   new SimpleDateFormat("dd/MM/yyyy");
	Date date				=	new Date();
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	if(request.getAttribute("typeOfdonationreportList")!=null){
		list	=	(ArrayList)request.getAttribute("typeOfdonationreportList");
	}
	HttpSession	session1					=	request.getSession(false);
		String userName		=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
		<style>
			.hide{
				visibility: hidden
			}
		</style>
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
			});
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					<%	Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf2.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf2.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf2.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf2.format(toDate)%>';
					<%	}
						if(request.getAttribute("typeOfdonationreport")!=null && !request.getAttribute("typeOfdonationreport").equals("")){%>
							document.getElementById('reportCategory').value='<%=request.getAttribute("typeOfdonationreport")%>';
					<%	}
						if(request.getAttribute("typeOfdonationreportList")!=null && !request.getAttribute("typeOfdonationreportList").equals("")){	
						System.out.println("-------list-------"+request.getAttribute("typeOfdonationreportList"));
						list	=	(ArrayList)request.getAttribute("typeOfdonationreportList");%>
						
						wholeBlood();
						document.getElementById('wholeBloodTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='TYPE OF DONATION REPORT';
					<%	}if(request.getAttribute("status") != null) {
							String status 	=	(String) request.getAttribute("status");   	%>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Type Of Donation Report', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
					<%	}%>
						
							
			});	
			var str;
			function wholeBlood(){	
			str = 'Whole Blood Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#wholeBloodTbl','<%=userName%>');
			});
				$("#wholeBloodTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "Whole Blood Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "predonorId" },
											{ "sName": "donorType" },
											{ "sName": "typeOfBloodCollect" },
											{ "sName": "generatedDate" }
										]
				});
			}
				
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
			function SingleDonorPlatelet(){	
			str = 'singleDonorplatelet Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#wholeBloodTbl','<%=userName%>');
			});
				$("#wholeBloodTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "Whole Blood Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "predonorId" },
											{ "sName": "donorType" },
											{ "sName": "typeOfBloodCollect" },
											{ "sName": "generatedDate" }
										]
				});
			}
			function exportToExcelFun(val) {
				if(val === "wholeblood") {
					val = "Whole Blood";
				} else {
					val = "Single Donor Platelet";
				}
				$j('#wholeBloodTbl').table2excel({
						include: ".noExl",
						name: "Excel Document Name",
						filename:val.toUpperCase()
								+ "  From Date  "
								+ document.getElementById('fromDate').value
								+ "  To Date  "
								+ document.getElementById('toDate').value+ ".xls",
						fileext: ".xls",
						exclude_img: true,
						exclude_links: true,
						exclude_inputs: true
						
					});
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Type of Donation Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="typeOfDonationreportAction.do" method="post" />		
					<table>
						<tr>
							<td>Type of donation<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" >	
									<option value="">Select</option>
									<option  value="wholeblood">Whole blood</option>
									<option  value="singledonorPlatelet ">Single donor platelet</option>
								</select>
							</td>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="frDate" id="frDate"/>
							</td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/>	
							</td>
						</tr>
						
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('typeOfdonationreport')" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
					<table id="wholeBloodTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>PreDonor Id</th>
								<th>Donor Type</th>
								<th>Type Of Blood Collect</th>
								<th>Generated Date</th>
							</tr>
						</thead>
						<tbody>
							<% if(list!=null && list.size()>0){
							for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=util.convertDateFormat((Date)obj[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									  </tr>
						<% 		}
						}%>
						
						</tbody>
					</table>
					<style type="text/css">
						#wholeBloodTbl td, th {
							font-size: 10px;
						}
						#SingleDonorPlateletReportTbl td, th {
							font-size: 10px;
						}
						<input type="hidden" id="dispatch" name="dispatch"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						
					</style>
				</form>
			</div>
		</div>
	</body>
	