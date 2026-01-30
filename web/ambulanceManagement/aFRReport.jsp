<%@page import="com.cgsl.neura.bean.AmbulanceFuelRefillingTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.FinancialReportVO" %>
<%@ page import="com.cgsl.neura.bean.SpecialityWiseSummaryVO" %>
<%@ page import="com.cgsl.neura.bean.GenericVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	int listSize =0;

		if(request.getAttribute("afrList")!=null){
			list	=	(ArrayList)request.getAttribute("afrList");
			listSize = list.size();
			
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
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	Date fromDate		= null;
				Date toDate			= null;
				String advanceCategory= "";
				if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
					fromDate	=	(Date)request.getAttribute("fromDate");%>
					document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
					document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
			<%	}
				if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
					toDate	=	(Date)request.getAttribute("toDate");%>
					document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
					document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
			<%	}%>
				
				
					advancedReport();
					
					document.getElementById('AdvancedReportTbl').style.display	=	"table";
		
			});			
			function advancedReport(){	
				var str = 'Ambulance Fuel Refilling';
				$("#pdf").click(function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AdvancedReportTbl','<%=userName%>');
				});
					$("#AdvancedReportTbl").dataTable( {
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
							"sDom": 'W <"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sno" },
							
											{  "sName": "Refill Date" },
											{  "sName": "Vehicle No" },
											{ "sName": "Opening Kms" },
											{ "sName": "Closing Kms" },
											{ "sName": "Total Kms" },
											{ "sName": "Fuel Refilled" },
											{ "sName": "Remarks" },
											{ "sName": "Generated By"},
											{ "sName": "Generated Date & Time"}
										 ],
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var TotalMarks = 0;
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ )
									{	
										TotalMarks += aaData[row[i]][6]*1;
										
									}
									
								}
							}			 
				});
			} 
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			function exportToExcelFun() {
			var str="Ambulance Fuel Refilling";
				
						$j('#AdvancedReportTbl').table2excel({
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
			
			
			function resettvalues(){
				location.reload();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Ambulance Fuel Refilling</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="aFRReportAction.do" method="post">	
				<table>
					<tr>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
							<input type="button" id="reset" name="reset" value="Reset" onclick="resettvalues();";/>
							<input type="hidden" id="AdvanceCategory" name="AdvanceCategory" value="AdvanceReport"/>
						</th>
					</tr>
				</table>
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
            
			<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">							

				
				<div id="demo_jui" >
					<table id="AdvancedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Sno</th>
								<th>Refill Date</th>
								<th>Vehicle No</th>
								<th>Opening Kms</th>
								<th>Closing Kms</th>
								<th>Total Kms</th>
								<th>Fuel Refilled</th>
								<th>Remarks</th>
								<th>Generated By</th>
								<th>Generated Date & Time</th>
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){
									for (int i = 0; i <listSize;  i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<td align="center"><%=i+1%></td>
								<%	if(obj.length>1 && obj[1]!=null){
									System.out.println(obj[1].toString());%>
										<td align="center"><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>11 && obj[11]!=null){
									System.out.println(obj[11].toString());%>
										<td align="center"><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>2 && obj[2]!=null){
									System.out.println(obj[2].toString());%>
										<td align="center"><%=obj[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>3 && obj[3]!=null){
									System.out.println(obj[3].toString());%>
										<td align="center"><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){
									System.out.println(obj[4].toString());%>
										<td align="center"><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){
									System.out.println(obj[5].toString());%>
										<td align="center"><%=obj[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>6 && obj[6]!=null){
									System.out.println(obj[6].toString());%>
										<td align="center"><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>7 && obj[7]!=null){
									System.out.println(obj[7].toString());%>
										<td align="center"><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj[8]!=null){
									System.out.println(sdf2.format((Date)obj[8]));%>
										<td align="center"><%=sdf2.format((Date)obj[8])%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								
								</tr>
							<%}%>
						<%}%>
						
						</tbody>
					</table>
				</div>
				<style type="text/css">
					#AdvancedReportTbl td, th {
						font-size: 10px;
					}
				</style>
				
				</form>
			</div>
		</div>
	</body>
	