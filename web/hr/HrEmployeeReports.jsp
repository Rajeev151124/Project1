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
<%@ page import="com.cgsl.neura.bean.AuditLogTbl" %>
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
	<%	ArrayList list	=	null;
		int listSize	=	0;
		
	   ArrayList<AuditLogTbl> EmplyoeeAuditLogReportList = null;
	   if(request.getAttribute("EmplyoeeAuditLogReportList")!=null){
		   EmplyoeeAuditLogReportList = (ArrayList<AuditLogTbl>)request.getAttribute("EmplyoeeAuditLogReportList");    	   
       }
	   %>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript"src="js/HrEmployeeReports.js"></script>		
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate				= null;
						String reportCategory	= null;
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}	
						if(reportCategory!=null && reportCategory.equals("EmplyoeeAuditLogReport")){%>
							EmplyoeeAuditLogReport('<%=userName%>');
							document.getElementById('patientIdLbl').style.display="table-cell";
							document.getElementById('patientIdTxt').style.display="table-cell";
							$('#fromDateLbl').hide();
							$('#toDateLbl').hide();
							$('#fromDateTxt').hide();
							$('#toDateTxt').hide();
							document.getElementById('EmplyoeeAuditLogReportTbl').style.display = "table";
					<%}%>
			});	
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>HR Employee Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="HrEmployeeReportsAction.do" method="post">		
							<table>
								<tr>
									<td>OPD Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="trendAnalysisCheck()">	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"HrEmployee");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									
									
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td id="fromDateTxt">
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td id="toDateTxt">
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
									
									<td id="patientIdLbl" style="display:none">EmployeeId Id<span id="patId" class="mandatory">*</span></td>
									<td style="display:none" id="patientIdTxt">
										<input type="text" id="employeeId" name="employeeId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>
									</td>
								</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printHrEmployeeReports')" />
										<input type="reset" id="reset" name="reset" value="Reset" />
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
			<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
			<div id="demo_jui">
		       
				<table id="EmplyoeeAuditLogReportTbl" style="display:none" class="display" >
		            <thead>
		                <tr>
		                    <th>S.No</th><th>Employee ID</th><th>Field Name</th><th>Old Value</th><th>New Value</th><th>Generated Date</th><th>Updated By</th>
						</tr>
		            </thead>
					<tbody>
		          		<% if(reportCategory!=null && reportCategory.equalsIgnoreCase("EmplyoeeAuditLogReport") && EmplyoeeAuditLogReportList!=null && EmplyoeeAuditLogReportList.size()>0){ 
								int size	=	EmplyoeeAuditLogReportList.size();
							for (int i = 0; i < size; i++){
								AuditLogTbl 	auditLogObj	=	(AuditLogTbl)EmplyoeeAuditLogReportList.get(i);%>
							<tr>
								<%	if(auditLogObj!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getPrimarykeyValue()!=null && !auditLogObj.getPrimarykeyValue().equals("")){%>
										<script>document.getElementById('employeeId').value='<%=auditLogObj.getPrimarykeyValue()%>'
										</script>
										<td><%=auditLogObj.getPrimarykeyValue()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(auditLogObj.getFieldName()!=null && !auditLogObj.getFieldName().equals("")){%>
										<td><%=auditLogObj.getFieldName()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getOldValue()!=null  && !auditLogObj.getOldValue().equals("")){%>
										<td><%=auditLogObj.getOldValue()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(auditLogObj.getNewValue()!=null  && !auditLogObj.getNewValue().equals("")){%>
										<td><%=auditLogObj.getNewValue()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(auditLogObj.getTimeStamp()!=null){%>
										<td><%=sdfDate1.format((Date)auditLogObj.getTimeStamp())%></td>
								<%	}else{%>
										<td></td>
								<%	}if(auditLogObj.getUpdatedBy()!=null  && !auditLogObj.getUpdatedBy().equals("")){%>
										<td><%=auditLogObj.getUpdatedBy()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
							</tr>
					<% 		}
							EmplyoeeAuditLogReportList.clear();
						} %>
		            </tbody>
				</table>
				<%if (list!=null && list.size()>0){
						list.clear();
				}%>
			</div>
			<style type="text/css">
				
				#EmplyoeeAuditLogReport td, th {
					font-size: 10px;
				}
			</style>	
			<input type="hidden" id="employeeId" name="employeeId"/>
		</form>
	</div>
  </div>
  </body>
  