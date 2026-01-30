<%@page import="javax.imageio.spi.ServiceRegistry"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.TurnAroundConsTbl" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeMonthlyVisitByClinicsVO" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeOPDTrackSheet" %>
<%@ page import="com.cgsl.neura.bean.FrontOfficeTrendAnalysisVO" %>
<%-- <%@ page import="com.cgsl.neura.bean.FinaldischargeVO" %> --%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript" src="js/fdgReports.js"></script>
	    <script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>		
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
					onSelect: checkGreaterDate,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					onSelect: checkGreaterDate,
				});
			});
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				
			<%	   ArrayList FileTrackingReportList	=	new ArrayList();
		if(request.getAttribute("FileTrackingReportList")!=null){		  
			FileTrackingReportList	=	(ArrayList)request.getAttribute("FileTrackingReportList");
		}
			Date fromDate			= null;
						Date toDate				= null;
						String reportCategory	= null;
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
					<%	}%>
				FileTrackingReportTbl();
				 document.getElementById('FileTrackingReportTbl').style.display = "table";
			});	
			function FileTrackingReportTbl(){
				str = 'File Tracking Report Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#FileTrackingReportTbl','<%=userName%>');
				});
				$("#FileTrackingReportTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										{
											"sExtends": "pdf",
											"sTitle": "File Tracking Report",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "File Tracking Report."
										},
										{
											"sExtends": "xls",
											"sTitle": "Final Diagnosis",											
										},
										
										"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
								              	{ "sName": "Patient ID" },
												{ "sName": "Patient Name" },
												{ "sName": "From Location" },
												{ "sName": "To Location" },
												{ "sName": "Reason" },
												{ "sName": "File Requested by" },
												{ "sName": "File Requested Date" },
												{ "sName": "File Transfered by" },
												{ "sName": "File Transfer Date" },
												{ "sName": "File Accepted by" },
												{ "sName": "File Accepted Date" },
												{ "sName": "Cancelled by" },
												{ "sName": "Cancelled Date" }												
											 ]
													
							});
			}
			
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>File Tracking Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="fileTrackingReportAction.do" method="post">		
							<table>
								<tr>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
								</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="left" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('searchFileTrackingReport')" />
										<input type="reset" id="reset" name="reset" value="Reset" />
										<input type="button" name="PDF" id="pdf" value="PDF to Print"/>	
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
				<div id="demo_jui">
						<table id="FileTrackingReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									 <th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>From Location</th><th>To Location</th><th>Reason</th><th>File Requested by</th><th>File Requested Date</th>
							<th>File Transfered by</th><th>File Transfer Date</th><th>File Accepted by</th><th>File Accepted Date</th><th>Cancelled by</th><th>Cancelled Date</th>
								</tr>
							</thead>
							<tbody>	<% if(FileTrackingReportList!=null && FileTrackingReportList.size()>0){ 
							for (int i = 0; i < FileTrackingReportList.size(); i++){
								Object[] obj	=	(Object[])FileTrackingReportList.get(i);	%>
								<tr>
								<%	if(obj!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}								
									if(obj.length>0 && obj[0]!=null){%>
										<td><%=obj[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}									
									if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}				
									if(obj.length>3 && obj[3]!=null){%>
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>5 && obj[5]!=null){%>
										<td><%=obj[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>6 && obj[6]!=null){%>
										<td><%=obj[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>7 && obj[7]!=null){%>
										<td><%=obj[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>8 && obj[8]!=null){%>
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>9 && obj[9]!=null){%>
										<td><%=obj[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>11 && obj[11]!=null){%>
										<td><%=obj[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>12 && obj[12]!=null){%>
										<td><%=obj[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>13 && obj[13]!=null){%>
										<td><%=obj[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								
																	
								</tr>
					<% 		}
						} %>
						</tbody>
					</table>
				</div>
				<style type="text/css">
				#FileTrackingReportTbl td, th {
					font-size: 10px;
				}
			</style>
		</form>
	</div>
  </div>
  </body>
  