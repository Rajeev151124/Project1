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
<%@ page import="com.cgsl.neura.bean.FinaldischargeVO" %>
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
	    <script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/xlsx/0.17.0/xlsx.full.min.js"></script>		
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
				
				<%	
				
					ArrayList<FinaldischargeVO> list	=	new ArrayList<FinaldischargeVO>();
					if(request.getAttribute("list")!=null){
						list	=	(ArrayList)request.getAttribute("list");%>
						document.getElementById('stockOverview').style.display="table";
						searchStockOverview(); 
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Final Diagnosis', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}if(request.getAttribute("fromDate1") != null) {
						String fromDate1 	=	(String) request.getAttribute("fromDate1"); %>
						document.getElementById('fromDate').value='<%=fromDate1%>';
				<%	}if(request.getAttribute("toDate1") != null) {
						String toDate1 	=	(String) request.getAttribute("toDate1"); %>
						document.getElementById('toDate').value='<%=toDate1%>';
				<%	}%>
			});	
			function searchStockOverview(){
				$("#stockOverview").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
									//	"copy",
									//	"csv",
										{
											"sExtends": "pdf",
											"sTitle": "Final Diagnosis",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "Final Diagnosis."
										},
										{
											"sExtends": "xls",
											"sTitle": "Final Diagnosis",											
										},
										
								//		"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
								              	{ "sName": "material_id" },
												{ "sName": "material_name" },
												{ "sName": "batchno" },
												{ "sName": "age" },
												{ "sName": "batchno" },
												{ "sName": "age" },
												{ "sName": "histonumber" },	
												{ "sName": "histoImpression" },	
												{ "sName": "age" },
												{ "sName": "histonumber" },	
												{ "sName": "histoImpression" }	
											 ]
													
							});
			  
			}
			function exportToExcel() {
				var table = document.getElementById("stockOverview");
				var wb = XLSX.utils.table_to_book(table, {sheet: "Final Diagnosis"});
				XLSX.writeFile(wb, "CytoHistoCorrelations.xlsx");
			}
			
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>CYTO-HISTO CORRELATIONS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="cytoHistoCorrelaDefAction.do" method="post">		
							<table>
								<tr>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
										<input type="text" id="fromDate" readOnly  name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" readOnly  name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
									<input type="hidden" name="deptId1" id="deptId1" value="1126"/>	</td>
									<input type="hidden" name="deptId2" id="deptId2" value="1222"/>	</td>
								</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="left" colspan="2">
									    <input type="reset" id="reset" name="reset" value="Reset" align="right" style="text-align: right;float:right;" />
										<input type="submit" id="printReport" name="printReport" value="Search" align="right" style="text-align: right;float:right;" onclick="set('searchCytoHistoCorrelation')" />
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
					         <input type="button" name="Excel" id="excel" value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcel()" />
				<div id="demo_jui">
						<table id="stockOverview" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Episode Id</th>
									<th>Age</th>
									<th>Gender</th>
									<th>Impression For Cyto</th>
									<th>Date</th>
									<th>Dept</th>
									<th>Cyto Number</th>
									<th>Impression For Histo</th>
									<th>Histo Number</th>									
								</tr>
							</thead>
							<tbody>
		          		<% if(list!=null && list.size()>0){ 
								Iterator raj = list.iterator();
								int i = 1;
								while(raj.hasNext()){
									FinaldischargeVO childBean	=	(FinaldischargeVO)raj.next(); %>
									<tr>
									<%	if(childBean!=null){%>
											<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getPatientId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getPatientname()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getEpisodeid()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getAge()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getGender()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getDescriptionForCyto()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getResultdate()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getDeptname()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getCytonumber()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getDescriptionForHisto()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(childBean!=null && !childBean.equals("")){%>
											<td><%=childBean.getHistonumber()%></td>
									<%	}else{%>
											<td></td>
									<%	}
									i++;%>	
																		
									</tr>
							<% 	}
							}  %>
						</tbody>
					</table>
				</div>
				<style type="text/css">
				#stockOverview td, th {
					font-size: 10px;
				}
			</style>
		</form>
	</div>
  </div>
  </body>
  