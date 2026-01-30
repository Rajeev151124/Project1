<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.BloodBankIssueTbl"%>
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

<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df = new DecimalFormat("#0.00");
	ArrayList list	=	new ArrayList();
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
				<%	Date fromDate		= null;
					Date toDate			= null;
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
						fromDate	=	(Date)request.getAttribute("fromDate");%>
						document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
						document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
				<%	}
					if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
						toDate	=	(Date)request.getAttribute("toDate");%>
						document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
						document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
				<%	}
					if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){	
						System.out.println("-------list-------"+request.getAttribute("list"));
						list	=	(ArrayList)request.getAttribute("list");%>
						
						DiscardReport();
						document.getElementById('stockAvailableReportTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='STOCK LEVEL DISCARD REPORT';
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Discard Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}%>	
					
			});	
			
			function DiscardReport(){	
			var	str = 'Stock Level Discard Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#stockAvailableReportTbl','<%=userName%>');
			});
					$("#stockAvailableReportTbl").dataTable( {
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
											{ "sName": "donor_name" },
											{ "sName": "pre_donor_id" },
											{ "sName": "date_of_collection" },
											{ "sName": "discarded_by" },
											{ "sName": "discardede_date" },
											{ "sName": "status" },
											{ "sName": "discard_reason" }
										]
								 
				});
			} 
			function set(target) {
				
				
				document.searchForm.dispatch.value	=	target;	
				
			}
			function exportToExcel() {
				var val = "Stock Level Discard Report"; 
				$j('#stockAvailableReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value + ".xls",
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
					<h3>Stock Level Discard Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="discardReportAction.do" method="get">	
				<table>
					<tr>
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
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('discardReport')"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
						</th>
					</tr>
				</table>
				
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
				 <input type="button" name="Excel" id="excel" value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcel()" />
				<div id="demo_jui">
					<table id="stockAvailableReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Donor Name</th>
								<th>PreDonor ID</th>
								<th>Date Of Collection</th>
								<th>DiscardedBy</th>
								<th>Discarded Date</th>
								<th>Status</th>
								<th>Discard Reason</th>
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
										String patientName	=	"";
										if(obj[0]!=null && obj[1]!=null){
										patientName = (String) obj[0];
										patientName	=	patientName +" "+ (String)obj[1];%>
											<td><%=patientName%></td>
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
									<%	}
										if(obj[4]!=null){%>
												<td><%=obj[4].toString()%></td>
									<%	}else{%>
												<td></td>
									<%	}
										if(obj[5]!=null){%>
											<td><%=util.convertDateFormat((Date)obj[5])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									  </tr>
						<% 		}
						}%>							
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</tbody>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/>
				</div>	
				
				</form>
			</div>
		</div>
	</body>
	