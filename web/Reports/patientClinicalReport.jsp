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
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientCheifComplaintsLevelTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientCheifComplaintsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDiagnosisTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientPhysicianAdviceTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat  sdf1  = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df = new DecimalFormat("#0.00");
                 Integer loginUserId	= 0;
	             Integer locationValue=0;
	             Integer superAdmin=0;
	             String deptDesc="";
	             String multiLocationId="";
	             String locationListSize="";
	             tp.saveToken(request);
				 
	          ArrayList list	=	new ArrayList();

		if(request.getAttribute("paymentCategoryList")!=null){
		System.out.print("paymentCategoryList"+request.getAttribute("paymentCategoryList"));
			list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		}
		
		HttpSession	session1					=	request.getSession(false);
        HttpSession userSession	=	request.getSession(false);
if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
		
		
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
		String userName		=	session1.getAttribute("LoginUser").toString();
		String ccd ="";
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			function MM_openBrWindow1(theURL,winName,features) {                                 
                                 window.open(theURL,winName,features);                                         
                    }
					function getMaterialIdFromMaterialSFS(adata){
						document.getElementById('employeeId').value=adata[0];
					}
					
					
				function openPrintPage(){	
						window.open('patientSFSForReport.jsp','check1','width=600,height=500,left=600,top=50,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
	}
			$(document).ready(function () {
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
					if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						finalReport();
						document.getElementById('FinalReportTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='Patient Clinical History Report';
				<%	}%>	
						<%Vector listOfParamVec = new Vector();
		                   String[] multiLocations=multiLocationId.split("@");
						   Integer multiLocationsSize = multiLocations.length;
						   String locId = locationValue.toString();
						  if(superAdmin!=0){//super admin
							 if(multiLocationsSize!=Integer.parseInt(locationListSize)){//locations not equal
								 StringTokenizer str = new StringTokenizer(locId,",");
							        while(str.hasMoreTokens()){
								    listOfParamVec.add(str.nextToken());
							     }
							 }else {//locations equal
						    }
						  } else{ 
							   StringTokenizer str = new StringTokenizer(locId,",");
							    while(str.hasMoreTokens()){
								listOfParamVec.add(str.nextToken());
						  }
						  }
		                %>
			}		
			);			
			function finalReport(){	
			var	str = 'Patient Clnical Note Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#FinalReportTbl','<%=userName%>');
			});
					$("#FinalReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value,
								"bShowAll" : false
							} ]
						},	
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "SNO" },
											{  "sName": "patientId" },
											{ "sName": "episodeId" },
											{ "sName": "patName" },
											{ "sName": "ageGender" },
											{ "sName": "ageGender" },
											{ "sName": "diagType"},
											{ "sName": "icdCode"},
											{ "sName": "desc"},
											{ "sName": "docName"},
											{ "sName": "genTime"},
											{ "sName": "locDesc"}
											]
					});
	}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			function exportToExcelFun() {
			var str="Patient Clinical History Report";
				if(str=="Patient Clinical History Report"){
						$j('#FinalReportTbl').table2excel({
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
			function openPrintPage2(){
				
				
				window.open('employeeCodeSFSforPatient.jsp','','width=600,height=500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				
		    }
			function getEmpDetailsForRcfDoc(adata1,adata2,adata3,adata4,adata5){
				document.getElementById('DocName').value=adata2;
				document.getElementById('empCode').value=adata1;
				//alert(document.getElementById('empCode').value +"-----iii---------"+adata1);
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Patient Clinical History Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="patientClinicalHistoryReportAction.do" method="post">	
				<table>
				<tr>
				<td>Patient Id</td>
				<td><input type="text" name="employeeId" style="background-color: #ECF6C3;"  id="employeeId" readonly /></td>
				<td><input type="button" id="substitute" name="substitute" value="..."  onClick="openPrintPage();"/></td>
				<td>Doctor Name<input type="text" name="DocName" style="background-color: #ECF6C3;"  id="DocName" readonly /></td>

										<td><input  type="button" id="substitute1" name="substitute1" value="..."   onClick="openPrintPage2();" />
										
										</td>
				</tr>
					<tr>
					<% 	Date d= new Date();
							Calendar cal2					=	Calendar.getInstance();
							String currDate=sdf1.format(d);%>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" value='<%=currDate%>'/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"value='<%=currDate%>'/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
						
														<td align="right">Location <span class="mandatory">*</span></td>
	<% 							Hashtable ht			= util.getLocationList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize1			=	0;
								if(listOfIds != null ){
									listSize1			=	listOfIds.size();
								}		%>
							<td>
								<select id="locationId" name="locationId" multiple style="background-color: #ECF6C3;width:180px;" class="input_field_mdropdown validate[required]">
	<%								 try{
										String id=""; String desc="";
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id =listOfIds.get(i).toString();
												desc = ht.get(Integer.parseInt(id)).toString();
											 if(superAdmin!=0 && multiLocationsSize==Integer.parseInt(locationListSize)){ %>
													<option value="<%=id%>" > <%=desc%></option>
	<% 											}else if(listOfParamVec.contains(id)){%>
													<option  selected="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else if(!listOfParamVec.contains(id)){%>
													<option  disabled="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else {%>
													<option value="<%=id%>" > <%=desc%></option>
	<%											}
											} 
										}
									} catch(Exception e){ e.printStackTrace();}  %>  
								</select> 
							</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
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
				<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
				
				<div id="demo_jui">
					<table id="FinalReportTbl" name="FinalReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Gender/Age</th>
								<th>Visit ID</th>
								<th>Doctor Name</th>
								<th width="80">Chief Complaints</th>
								<th>Life Style Diseases</th>
								<th>Significant Diseases</th>
								<th>Case History</th>
								<th>Final Diagnosis</th>
								<th>Generated date</th>
							</tr>
						</thead>
						<tbody>
						<% 
						
						if(list!=null && list.size()>0){%>
						<% int j=0;
						
								for (int i = 0; i < list.size(); i++){
									Object[] obj = (Object[])list.get(i);
									j++;
									String desc2="";
									
									Session session2  					=  HibernateUtil.getSessionFactory().openSession();
									 List<PatientCheifComplaintsLevelTbl> list2 = session2.createQuery("from PatientCheifComplaintsLevelTbl a where a.episodeDetailsTbl.episodeId='"+obj[4].toString()+"' ").list();
									//System.out.println("*********************list2 varssss**1111********************"+list2.size());
							
							for (PatientCheifComplaintsLevelTbl obj2 : list2) {
								if(obj2.getMasterCheifComplaintsNewTbl()!=null && !obj2.getMasterCheifComplaintsNewTbl().getChiefComplaintDesc().equals("")){
									ccd=obj2.getMasterCheifComplaintsNewTbl().getChiefComplaintDesc();
								}else{
									ccd="Others";
								}
								if(obj2.getMasterChiefComplaintsLevel1Tbl().getDescription()!=null && !obj2.getMasterChiefComplaintsLevel1Tbl().getDescription().equals("")){
								if(!desc2.equals("")){
									
									//desc2= desc2+","+"<br/>"+ccd+" :- "+obj2.getMasterChiefComplaintsLevel1Tbl().getDescription().toString();
									desc2= desc2+","+"<br/>"+ccd;
									
								}else{
									//desc2=ccd+" :- "+obj2.getMasterChiefComplaintsLevel1Tbl().getDescription().toString();
									desc2=ccd;
								}
								}	 
								
							}
							
						
						
						String desc5="";
									
									 List<PatientPhysicianAdviceTbl> list5 = session2.createQuery("from PatientPhysicianAdviceTbl a where a.episodeDetailsTbl.episodeId='"+obj[4].toString()+"' ").list();
									
							for (PatientPhysicianAdviceTbl obj5 : list5) {
								if(obj5.getRemarks()!=null && !obj5.getRemarks().equals("")){
								if(!desc5.equals("")){
									
									desc5= desc5+","+"<br/>"+obj5.getRemarks().toString();
								}else{
									desc5=obj5.getRemarks().toString();
								}
								} 
								
							}
							
							String desc6="";
									
									 List<PatientDiagnosisTbl> list6 = session2.createQuery("from PatientDiagnosisTbl a where a.episodeDetailsTbl.episodeId='"+obj[4].toString()+"' and a.diagnosisType='Final' ").list();
									
							for (PatientDiagnosisTbl obj6 : list6) {
								if(obj6.getMasterIcdCodesDllTbl()!=null && !obj6.getMasterIcdCodesDllTbl().getIcdCodeLongDesc().equals("")){
									ccd=obj6.getMasterIcdCodesDllTbl().getIcdCodeLongDesc();
								}else{
									ccd="Others";
								}
								
								if(obj6.getDescription()!=null && !obj6.getDescription().equals("")){
									if(!desc6.equals("")){
										
										desc6= desc6+","+"<br/>"+ccd+" :- "+obj6.getDescription().toString();
									}else{
										desc6=ccd+" :- "+obj6.getDescription().toString();
									}
								}	 
								
							}
									String gender="";%>
									
									<tr>
									<%	if(obj!=null){%>
											<td><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null && obj.length>3 && obj[3]!=null ){
											gender = obj[2].toString();
											String age	=	util.convertDatetoAge(sdf.format((Date)obj[3]));
											int age3=0;
											int age4=0;
											int age5=0;
										if(age.contains("Yrs")){
											String age2[]= age.split("Yrs");
											age3=Integer.parseInt(age2[0].trim());%>
											<td><%=gender+" / "+age3+"Y"%></td>
									<% 	}else if(age.contains("Yr")){
											String age2[]= age.split("Yr");
											age3=Integer.parseInt(age2[0].trim());%>
												<td><%=gender+" / "+age3+"Y"%></td>
									<%  }else if(age.contains("Mons")){
											String age2[]= age.split("Mons");
											age4=Integer.parseInt(age2[0].trim());%>
											<td><%=gender+" / "+age4+"M"%></td>
											
									<%	}else if(age.contains("Mon")){
											String age2[]= age.split("Mon");
											age4=Integer.parseInt(age2[0].trim());%>
											<td><%=gender+" / "+age4+"M"%></td>
									<%	}else if(age.contains("Days")){
											String age2[]= age.split("Days");
											age5=Integer.parseInt(age2[0].trim());%>
											<td><%=gender+" / "+age5+"D"%></td>
									<%	}else if(age.contains("Day")){
											String age2[]= age.split("Day");
											age5=Integer.parseInt(age2[0].trim());%>
											<td><%=gender+" / "+age5+"D"%></td>
									<%	}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
									<%	}if(obj.length>4 && obj[4]!=null ){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
									EpisodeDetailsTbl epd = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", obj[4].toString(), 0, 0l);
												String docName="";
												if(epd!=null && epd.getEmpDetailsTbl()!=null){
													if(epd.getEmpDetailsTbl()!=null && epd.getEmpDetailsTbl().getMasterTitleTbl()!=null){
											//docName						=	epd.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
										}
										if(epd.getEmpDetailsTbl()!=null && epd.getEmpDetailsTbl().getFirstName()!=null){
											docName						=	docName+" "+epd.getEmpDetailsTbl().getFirstName();
										}
										if(epd.getEmpDetailsTbl()!=null && epd.getEmpDetailsTbl().getMiddleName()!=null){
											docName						=	docName+" "+epd.getEmpDetailsTbl().getMiddleName();
										}
										if(epd.getEmpDetailsTbl()!=null && epd.getEmpDetailsTbl().getLastName()!=null){
											docName						=	docName+" "+epd.getEmpDetailsTbl().getLastName();
										}
												}
									
									if(obj.length>5 && docName!=null && !docName.equals("")){%>
											<td><%=docName%></td>
									<%	}else{%>
											<td></td>
									<%	}	
									if(obj.length>6 && obj[6]!=null && desc2!=null && !desc2.equals("")){%>
											<td><%=desc2%></td>
									<%	}else{%>
											<td></td>
									<%	}
									
									if(obj.length>7 && obj[7]!=null ){%>
											<td></td>
									<%	}else{%>
											<td></td>
									<%  }
									
									if(obj.length>8 && obj[8]!=null ){%>
											<td></td>
									<%	}else{%>
								
											<td></td>
									<%	}
									
									if(obj.length>9 && obj[9]!=null && desc5!=null && !desc5.equals("")){%>
											<td><%=desc5%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>10 && obj[10]!=null && desc6!=null && !desc6.equals("")){%>
									<td><%=desc6%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>11 && obj[11]!=null){%>
											<td><%=sdfDate.format(obj[11])%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(session2.isOpen()){session2.close();}%>											
									</tr>
						<%		}list.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	
				<style type="text/css">
					#FinalReportTbl td, th {
						font-size: 10px;
					}
				</style>
				<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
					   <input type="hidden" name="empCode" id="empCode"/>
					</div>
				</form>
			</div>
		</div>
	</body>
	