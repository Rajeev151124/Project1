<%@page import="javax.imageio.spi.ServiceRegistry"%>
<%@page import="com.cgsl.neura.bean.AllergyDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.TurnAroundConsTbl" %>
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
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	Integer locationValue=0;
	Integer superAdmin=0;
	String deptDesc="";
	String multiLocationId="";
	String locationListSize="";
	
	
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<%	ArrayList list	=	null;
		int listSize	=	0;
		if(request.getAttribute("patientAllergyReportList")!=null){
			list	=	(ArrayList)request.getAttribute("patientAllergyReportList");
			listSize	=	list.size();
		}
	  
	   %>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>	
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
					<%	Date fromDate	     = null;
						Date toDate		     = null;
						String vendorIdd = "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
					<%	}
					    
						if(request.getAttribute("displayTable1")!=null && !request.getAttribute("displayTable1").equals("")){%>
					        ExternalRefReport();
					        document.getElementById("rprtText").innerHTML='Patient Allergy Report';
					        document.getElementById('patAllergyTbl').style.display	=	"table";	
					<%}%>					
			});

            function ExternalRefReport(){
				
				var str = 'Patient Allergy Report';
				$("#pdf").click(function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#patAllergyTbl','<%=userName%>');
				});
					$("#patAllergyTbl").dataTable( {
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
							"aoColumns": [	
							                { "sName": "Sno" },
											{ "sName": "Patient Id" },
											{ "sName": "Patient Name" },
											{ "sName": "Age/Gender" },
											{ "sName": "Allergy Category" },
											{ "sName": "Generic" },
											{ "sName": "Allergen" },
											{ "sName": "Reaction" },
											{ "sName": "Status" },
											{ "sName": "Generated Date"},
											{ "sName": "Generated By"},
									     /* { "sName": "Location"} */
										 ]
								 
				});
			}
			
			function exportToExcelFun() {
						$j('#patAllergyTbl').table2excel({
						include: ".noExl",
							name: "Patient Allergy Report",
							filename: "Patient Allergy Report",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
						});
						}
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Patient Allergy Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="patientAllergyReportsAction.do" method="post">		
							<table>
						<tr>	
                         						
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
									<td id="patientIdLbl" style="display:none">Patient Id<span id="patId" class="mandatory">*</span></td>
									<td style="display:none" id="patientIdTxt">
										<input type="text" id="patientId" name="patientId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>
									</td>
						</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('patAllergyReport')"/>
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
			                <input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
							
							
							
				    <div id="demo_jui">
					<table id="patAllergyTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Sno</th>
								<th>Patient id</th>
								<th>Patient Name</th>
								<th>Age/Gender</th>
								<th>Allergy Category</th>
								<th>Generic</th>
								<th>Allergen</th>
								<th>Reaction</th>
								<th>Status</th>
								<th>Generated Date</th>
								<th>Generated By</th>
							  <!--   <th>Location</th>    -->
							</tr>
						</thead>
						<tbody>
						<% AllergyDetailsTbl bean =null;
						if(list!=null && list.size()>0){
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									  bean 	=(AllergyDetailsTbl)it.next();%>
							  <tr>
							  		<%	if(bean!=null){%>
									<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){%>
											<td><%=bean.getPatientDetailsTbl().getPatientId()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%String patName	=	"";
									if(bean.getPatientDetailsTbl()!=null){
										if(bean.getPatientDetailsTbl().getFirstName()!=null && !bean.getPatientDetailsTbl().getFirstName().equals("")){
											patName	=	bean.getPatientDetailsTbl().getFirstName();
										}
										if(bean.getPatientDetailsTbl().getLastName()!=null && !bean.getPatientDetailsTbl().getLastName().equals("")){
											patName	=	patName+" "+bean.getPatientDetailsTbl().getLastName();
										}%>
									<td><%=patName%></td>
									<%	}else{%>
											<td></td>
									<%}%>
									<%if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getMasterGenderTbl()!=null && bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){%>
											<td><%=bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMasterAllergyCategoryTbl()!=null && bean.getMasterAllergyCategoryTbl().getAllergyCategoryDesc()!=null){%>
											<td><%=bean.getMasterAllergyCategoryTbl().getAllergyCategoryDesc()%></td>
									<%	}else if(bean.getAllergyCategoryRemarks()!=null){%>
									        <td><%=bean.getAllergyCategoryRemarks()%></td>
									
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMasterMoleculeTbl()!=null && bean.getMasterMoleculeTbl().getMoleculeDesc()!=null){%>
											<td><%=bean.getMasterMoleculeTbl().getMoleculeDesc()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMasterAllergenTbl()!=null && bean.getMasterAllergenTbl().getAllergenDesc()!=null ){%>
											<td><%=bean.getMasterAllergenTbl().getAllergenDesc()%></td>
									<%	}else if(bean.getAllergenRemarks()!=null){%>
										<td><%=bean.getAllergenRemarks()%></td>
									<%}else if(true){%>
									         <td></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMasterAllergyReactionsTbl()!=null && bean.getMasterAllergyReactionsTbl().getReactionDesc()!=null){%>
											<td><%=bean.getMasterAllergyReactionsTbl().getReactionDesc()%></td>
									<%	}else if(bean.getAllergyReactionRemarks()!=null){%>
									     <td><%=bean.getAllergyReactionRemarks()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getStatus()!=null){%>
											<td><%=bean.getStatus()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getRecordedDate()!=null && !bean.getRecordedDate().equals("")){%>
											<td><%=sdf.format(bean.getRecordedDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									<%	if(bean.getRecordedBy()!=null && !bean.getRecordedBy().equals("")){%>
											<td><%=bean.getRecordedBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
                                  <%--   <%	if(true){%>
											<td></td>
									<%	}else{%>
											<td></td>   
											
									<%	}%>			 --%>							
								</tr>
						<%	}
							}%>	 
						
						</tbody>
					</table>
				    </div>
			
			
			<style type="text/css">
				#patAllergyTbl td, th {
						font-size: 10px;
					}
				
			</style>	
			<input type="hidden" id="patientId" name="patientId"/>
		</form>
	</div>
  </div>
  <input type="hidden" id="directExcel" name="directExcel" />
  <input type="hidden" id="totalQuantity">
  <input type="hidden" id="totalWeightinKgs">
  </body>
  