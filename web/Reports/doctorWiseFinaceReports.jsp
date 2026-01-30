<%@page import="com.cgsl.neura.bean.DoctorWiseDailyRevenueReportVO"%>
<%@page import="com.cgsl.neura.bean.UserwiseReportVO"%>
<%@page import="com.cgsl.neura.bean.DailyCollectionVO"%>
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
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.FinancialReportVO" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.RefundHeaderTbl" %>
<%@ page import="com.cgsl.neura.bean.GenericVO" %>
<%@ page import="com.cgsl.neura.bean.DoctorWiseDailyRevenueVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.util.Calendar" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfTime=	new SimpleDateFormat("HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	ArrayList list	=	null;
	int listSize	=	0;
	if(request.getAttribute("paymentCategoryList")!=null){
		list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		listSize	=	list.size();
		
		
	}
	HttpSession	session1	=	request.getSession(false);
	String userName			=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/doctorWisefinanceReport.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<style>.hide{visibility: hidden}</style>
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
			function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","95.2%"); 
					$(".copyright").css("padding-left","2.5%");
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
					$(".copyright").css("padding-left","15px");
				}
			}

			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate			= null;
						String paymentCategory	= "";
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
						if(request.getAttribute("paymentCategory")!=null && !request.getAttribute("paymentCategory").equals("")){
							paymentCategory	=	(String)request.getAttribute("paymentCategory");%>
							$("#paymentCategory option[value='<%=paymentCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#paymentCategory option:selected").text().toUpperCase();
					 <% }
						if(paymentCategory.equals("AllDoctorAndSpecialityWiseDailyRevForOPD")){%>
							allDoctorAndSpecialityWiseDailyRevForOPDFun("<%=userName%>");
							document.getElementById('allDoctorAndSpecialityWiseDailyRevForOPDTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("AllDoctorAndSpecialityWiseDetailedRevForIPD")){%>
							allDoctorAndSpecialityWiseDetailedRevForIPDFun("<%=userName%>");
							document.getElementById('allDoctorAndSpecialityWiseDetailedRevForIPDTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("AllDoctorAndSpecialityWiseRevForOPD")){%>
							allDoctorAndSpecialityWiseRevForOPDFun("<%=userName%>");
							document.getElementById('allDoctorAndSpecialityWiseRevForOPDTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("AllDoctorAndSpecialityWiseRevForIPD")){%>
							allDoctorAndSpecialityWiseRevForIPDFun("<%=userName%>");
							document.getElementById('allDoctorAndSpecialityWiseRevForIPDTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("ItemWiseReport")){%>
							document.getElementById('materialRow').style.display='table-row';
							itemWiseReportFun("<%=userName%>");
							document.getElementById('itemWiseReportTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("DoctorAndSpecialityWiseTotalRevenue")){%>
							doctorAndSpecialityWiseTotalRevenueReportFun("<%=userName%>");
							document.getElementById('doctorAndSpecialityWiseTotalRevenueReportTbl').style.display	=	"table";
					<%	}if(paymentCategory.equals("PrivilegecardRenewalReport")){%>
							PrivilegecardRenewalReportFun("<%=userName%>");
							document.getElementById('PrivilegecardRenewalReportTbl').style.display	=	"table";
					<%	}%>
			});	
			$(function() {
				$( "#materialDesc" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&generic="+document.getElementById('genericName').value,
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#materialDesc" ).val( ui.item.name);
						$( "#materialId" ).val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialDesc").value='';
							document.getElementById("materialId").value='';
							return false;
						}else{
							document.getElementById("materialDesc").readOnly=true;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			function addAnotherCell(id){
				if(id=="ItemWiseReport"){
					document.getElementById('materialRow').style.display='table-row';
				}else{
					document.getElementById('materialRow').style.display='none';
				}
			}
			
			
			function exportToExcelFun(val) {
				if(val=="AllDoctorAndSpecialityWiseDetailedRevForIPD"){
						$j('#allDoctorAndSpecialityWiseDetailedRevForIPDTbl').table2excel({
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
				
			
				if(val=="AllDoctorAndSpecialityWiseDailyRevForOPD"){
						$j('#allDoctorAndSpecialityWiseDailyRevForOPDTbl').table2excel({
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
				
				if(val=="AllDoctorAndSpecialityWiseRevForIPD"){
						$j('#allDoctorAndSpecialityWiseRevForIPDTbl').table2excel({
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
				
				if(val=="AllDoctorAndSpecialityWiseRevForOPD"){
						$j('#allDoctorAndSpecialityWiseRevForOPDTbl').table2excel({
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
				
				if(val=="DoctorAndSpecialityWiseTotalRevenue"){
						$j('#doctorAndSpecialityWiseTotalRevenueReportTbl').table2excel({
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
				
				if(val=="ItemWiseReport"){
						$j('#itemWiseReportTbl').table2excel({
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
				
				
				
				if(val=="PrivilegecardRenewalReport"){
						$j('#PrivilegecardRenewalReportTbl').table2excel({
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
					<h3>Doctor Wise Finance Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="doctorWiseFinanceReportsAction.do" method="post">		
							<table>
								<tr>
									<td>Payment Report Category<span class="mandatory">*</span></td>
									<td><select style="background-color: #ECF6C3;width: 120px;" name="paymentCategory" id="paymentCategory" class="input_field_mdropdown validate[required]" onchange="addAnotherCell(this.value)" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"DoctorWiseFinance");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												int listOfIdsSize		=	listOfIds.size();
												if(listOfIds != null) {
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}
												ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/></td>
									
								</tr>
								<tr id="materialRow" style="display:none">
									<td align="right">Super Speciality</td>
									<td><select style="background-color: #ECF6C3;width: 120px;" name="materialGroup" id="materialGroup" class="input_field_mdropdown validate[optional]">	
											<option value="">Select</option>
										<% 				try {
											Hashtable ht		=	util.getMasterServiceMaterialGroupList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											long mgId			=	0;
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString(); %>
													<option value="<%=id%>"><%=desc%></option>
										<%		  	}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										}  %>
										</select>
									</td>
									<td align="right">Speciality</td>
									<td><select style="background-color: #ECF6C3;width: 120px;" name="deptId" id="deptId" class="input_field_mdropdown validate[optional]">	
									<option value="">Select</option>
									<% 				try {
										Hashtable ht		=	util.getDepartmentList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int deptId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
													<option value="<%=id%>"><%=desc%></option>
					            <%			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
		
										</select>
									</td>
									<td align="right">Material Name</td>
									<td> <input type="text" id="materialDesc" name="materialDesc" style="background-color: #ECF6C3;" class="input_field_medium validate[optional] "/>
									<input type="hidden" id="materialId" name="materialId" />
									<input type="hidden" id="genericName" name="genericName" /></td>
								</tr>
								
							</table>	
							
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('dailyCollectionReport')" />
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
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('paymentCategory').value)">
					<div id="demo_jui">
						<table id="allDoctorAndSpecialityWiseDailyRevForOPDTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No.</th>
									<th>PatientId</th>
									<th>PatientType</th>
									<th>EpisodeId</th>
									<th>Patient Name</th>
									<th>Doctor Id</th>
									<th>Doctor Name</th>
									<th>Bill Id</th>
									<th>Laboratory Amt</th>
									<th>Consultation Amt</th>
									<th>Radiology Amt</th>
									<th>Cardialogy Amt</th>
									<th>MedicalCapitals Amt</th>
									<th>Pharmacy Amt</th>
									<th>CommonServices Amt</th>
									<th>NeuroSciences Amt</th>
									<th>OthersAmt</th>
									<th>Bill Amt</th>
									<th>Discount Amt</th>
									<th>Refund Amt</th>
									<th>Net Amt</th>
									
									
									
								</tr>
							</thead>
							<tbody>
								<% 
								  if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorAndSpecialityWiseDailyRevForOPD") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>20 && obj[20]!=null){%>
														<td><%=obj[20].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=obj[3].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td align="right"><%=df.format(obj[6]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td align="right"><%=df.format(obj[7]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td align="right"><%=df.format(obj[8]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>9 && obj[9]!=null){%>
														<td align="right"><%=df.format(obj[9]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td align="right"><%=df.format(obj[10]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td align="right"><%=df.format(obj[11]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td align="right"><%=df.format(obj[12]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td align="right"><%=df.format(obj[13]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td align="right"><%=df.format(obj[14]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=df.format(obj[15]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=df.format(obj[16]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>17 && obj[17]!=null){%>
														<td align="right"><%=df.format(obj[17]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>18 && obj[18]!=null){%>
														<td align="right"><%=df.format(obj[18]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}%>
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td align="right"><b>GrandTotal</b></td>
											<td align="right" id="grandTotalForLabAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForConsAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForRadAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForCardAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForMedCapAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForPharAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForCommonServAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForNeuroAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForOthersAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalBillAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalDisAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalRefundAmount" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalNetAmount" style="font-weight:bold;"></td>
										
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						
						<table id="allDoctorAndSpecialityWiseDetailedRevForIPDTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No.</th>
									<th>PatientId</th>
									<th>EpisodeId</th>
									<th>Patient Name</th>
									<th>Doctor Id</th>
									<th>Doctor Name</th>
									<th>Bill Id</th>
									<th>Laboratory Amt</th>
									<th>Consultation Amt</th>
									<th>Patient Rooms Amt</th>
									<th>Radiology Amt</th>
									<th>Cardialogy Amt</th>
									<th>MedicalCapitals Amt</th>
									<th>Pharmacy Amt</th>
									<th>CommonServices Amt</th>
									<th>NeuroSciences Amt</th>
									<th>OthersAmt</th>
									<th>Bill Amt</th>
									<th>Discount Amt</th>
									<th>Refund Amt</th>
									<th>Net Amt</th>
									
								</tr>
							</thead>
							<tbody>
								<% 
								  if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorAndSpecialityWiseDetailedRevForIPD") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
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
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=obj[3].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td align="right"><%=df.format(obj[6]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td align="right"><%=df.format(obj[7]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td align="right"><%=df.format(obj[8]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>9 && obj[9]!=null){%>
														<td align="right"><%=df.format(obj[9]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td align="right"><%=df.format(obj[10]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td align="right"><%=df.format(obj[11]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td align="right"><%=df.format(obj[12]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td align="right"><%=df.format(obj[13]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td align="right"><%=df.format(obj[14]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=df.format(obj[15]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=df.format(obj[16]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>17 && obj[17]!=null){%>
														<td align="right"><%=df.format(obj[17]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>18 && obj[18]!=null){%>
														<td align="right"><%=df.format(obj[18]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>19 && obj[19]!=null){%>
														<td align="right"><%=df.format(obj[19]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}%>
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td align="right"><b>GrandTotal</b></td>
											<td align="right" id="grandTotalForLabAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForConsAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForPatRoomsAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForRadAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForCardAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForMedCapAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForPharAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForCommonServAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForNeuroAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalForOthersAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalBillAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalDisAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalRefundAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandtotalNetAmountForIPD" style="font-weight:bold;"></td>
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						
						<table id="allDoctorAndSpecialityWiseRevForOPDTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>Doctor Name</th>
									<th>Speciality</th>
									<th>No.Of First Visits</th>
									<th>No.Of FollowUp Visits</th>
									<th>Total Laboratory Amt</th>
									<th>Total Consultation Amt</th>
									<th>Total Radiology Amt</th>
									<th>Total Cardialogy Amt</th>
									<th>Total MedicalCapitals Amt</th>
									<th>Total Pharmacy Amt</th>
									<th>Total CommonServices Amt</th>
									<th>Total NeuroSciences Amt</th>
									<th>Total Others Amt</th>
									<th>Total Amount</th>
									<th>Total Discount Amt</th>
									<th>Total Cancel Amt</th>
									<th>Total Net Amount</th>
									
								</tr>
							</thead>
							<tbody>
								<%if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorAndSpecialityWiseRevForOPD") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td align="right"><%=obj[2].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td align="right"><%=obj[3].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td align="right"><%=df.format(obj[4]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td align="right"><%=df.format(obj[5]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td align="right"><%=df.format(obj[6]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td align="right"><%=df.format(obj[7]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td align="right"><%=df.format(obj[8]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>9 && obj[9]!=null){%>
														<td align="right"><%=df.format(obj[9]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td align="right"><%=df.format(obj[10]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td align="right"><%=df.format(obj[11]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td align="right"><%=df.format(obj[12]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td align="right"><%=df.format(obj[13]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td align="right"><%=df.format(obj[14]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=df.format(obj[15]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=df.format(obj[16]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}%>
												
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td align="right"><b>GrandTotal</b></td>
											<td align="right" id="grandTotSummaryForOldVisittForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForNewVisittForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForLabAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForConsAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForRadAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForCardAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForMedCapAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForPharAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForCommonServAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForNeuroAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForOthersAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryBillAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryDisAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryRefundAmountForOPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryNetAmountForOPD" style="font-weight:bold;"></td>
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						
						<table id="allDoctorAndSpecialityWiseRevForIPDTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>Doctor Name</th>
									<th>Speciality</th>
									<th>No.Of Visits</th>
									<th>Total Laboratory Amt</th>
									<th>Total Consultation Amt</th>
									<th>Total PatientRooms Amt</th>
									<th>Total Radiology Amt</th>
									<th>Total Cardialogy Amt</th>
									<th>Total MedicalCapitals Amt</th>
									<th>Total Pharmacy Amt</th>
									<th>Total CommonServices Amt</th>
									<th>Total NeuroSciences Amt</th>
									<th>Total Others Amt</th>
									<th>Total Amount</th>
									<th>Total Discount Amt</th>
									<th>Total Cancel Amt</th>
									<th>Total Net Amount</th>
									
								</tr>
							</thead>
							<tbody>
								<%if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorAndSpecialityWiseRevForIPD") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td align="right"><%=df.format(obj[3]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td align="right"><%=df.format(obj[4]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td align="right"><%=df.format(obj[5]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td align="right"><%=df.format(obj[6]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td align="right"><%=df.format(obj[7]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td align="right"><%=df.format(obj[8]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>9 && obj[9]!=null){%>
														<td align="right"><%=df.format(obj[9]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td align="right"><%=df.format(obj[10]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td align="right"><%=df.format(obj[11]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td align="right"><%=df.format(obj[12]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td align="right"><%=df.format(obj[13]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td align="right"><%=df.format(obj[14]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=df.format(obj[15]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=df.format(obj[16]).toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}%>
												
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td></td>
											<td align="right"><b>GrandTotal</b></td>
											<td align="right" id="grandTotSummaryForLabAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForConsAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForPatRoomsAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForRadAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForCardAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForMedCapAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForPharAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForCommonServAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForNeuroAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryForOthersAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryBillAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryDisAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryRefundAmountForIPD" style="font-weight:bold;"></td>
											<td align="right" id="grandTotSummaryNetAmountForIPD" style="font-weight:bold;"></td>
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						<table id="itemWiseReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No.</th>
									<th>PatientId</th>
									<th>Patient Name</th>
									<th>Age</th>
									<th>Episode Id</th>
									<th>Consultant Name</th>
									<th>Referral Doctor Name</th>
									<th>Super Speciality</th>
									<th>Speciality</th>
									<th>Service Name</th>
									<th>Price</th>
									<th>Is Payment</th>
									<th>Visit Type</th>
									<th>Remarks</th>
									<th>Generated By</th>
									<th>Generated Time</th>
								</tr>
							</thead>
							<tbody>
								<%if(!paymentCategory.equals("") && paymentCategory.equals("ItemWiseReport") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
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
												<%	}if(obj.length>14 && obj[14]!=null){
														String str = util.convertDatetoAge(sdf.format(sdf3.parse(obj[14].toString())));
														String[] splited = str.split("\\s+");
														if(splited.length>=2){%>
															<td><%=(splited[0]+" "+splited[1])%></td>
														<%}else {%>
															<td><%=("0 yrs")%></td>
														<%}%>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=obj[3].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td ><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td  align="right"><%=df.format(obj[8]).toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>9 && obj[9]!=null && obj[9].toString().equals("0")){
												//	System.out.println("sagar"+obj[9]);%>
														 <td align="center"> <%="No"%></td>
												<%	}else{%>
														<td align="center"> <%="Yes"%></td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
													   <td align="center"> <%=obj[10].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td ><%=obj[11].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td ><%=obj[12].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td ><%=sdfDate.format((Date)obj[13])%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td align="right"><b>TOTAL</b></td>
											<td align="right" id="grandTotal" style="font-weight:bold;"></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						<table id="doctorAndSpecialityWiseTotalRevenueReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No.</th>
									<th>PatientId</th>
									<th>Patient Name</th>
									<th>EpisodeId</th>
									<th>Consultant Name</th>
									<th>OP Consultation</th>
									<th>IP Consultation</th>
									<th>IP Professional Fees</th>
									<th>Patient Room</th>
									<th>Laboratory</th>
									<th>Radiology</th>
									<th>Cardiology</th>
									<th>OT</th>
									<th>Anaesthesiology</th>
									<th>Pharmacy</th>
									<th>Common Serives</th>
									<th>Other Services</th>
									<th>OutStanding</th>
									<th>Cancellation</th>
									<th>Disounts</th>
									<th>Refunds</th>
									<th>Total Bill</th>
								</tr>
							</thead>
							<tbody>
								<% 
								  if(!paymentCategory.equals("") && paymentCategory.equals("DoctorAndSpecialityWiseTotalRevenue") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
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
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=obj[3].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td align="right"><%=obj[4].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td align="right"><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td align="right"><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td align="right"><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td align="right"><%=obj[8].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>9 && obj[9]!=null){%>
														<td align="right"><%=obj[9].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td align="right"><%=obj[10].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td align="right"><%=obj[11].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td align="right"><%=obj[12].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td align="right"><%=obj[13].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td align="right"><%=obj[14].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=obj[15].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=obj[16].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>17 && obj[17]!=null){%>
														<td align="right"><%=obj[17].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>18 && obj[18]!=null){%>
														<td align="right"><%=obj[18].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>19 && obj[19]!=null){%>
														<td align="right"><%=obj[19].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}if(obj.length>20 && obj[20]!=null){%>
														<td align="right"><%=obj[20].toString()%></td>
												<%	}else{%>
														<td align="right">0.00</td>
												<%	}%>
											</tr>
									  <%}%>
									<tfoot>
										<tr>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td><b>Grand Total</b></td>
											<td align="right" id="grandTotOpDoctorFee" style="font-weight:bold;"></td>
											<td align="right" id="grandTotIPConsultation" style="font-weight:bold;"></td>
											<td align="right" id="grandTotIPProfessionalFees" style="font-weight:bold;"></td>
											<td align="right" id="grandTotPatientRoom" style="font-weight:bold;"></td>
											<td align="right" id="grandTotLaboratory" style="font-weight:bold;"></td>
											<td align="right" id="grandTotRadiology" style="font-weight:bold;"></td>
											<td align="right" id="grandTotCardiology" style="font-weight:bold;"></td>
											<td align="right" id="grandTotOT" style="font-weight:bold;"></td>
											<td align="right" id="grandTotAnaesthesiology" style="font-weight:bold;"></td>
											<td align="right" id="grandTotPharmacy" style="font-weight:bold;"></td>
											<td align="right" id="grandTotCommonSerives" style="font-weight:bold;"></td>
											<td align="right" id="grandTotOtherServices" style="font-weight:bold;"></td>
											<td align="right" id="grandTotOutstanding" style="font-weight:bold;"></td>
											<td align="right" id="grandTotCancellation" style="font-weight:bold;"></td>
											<td align="right" id="grandTotDisounts" style="font-weight:bold;"></td>
											<td align="right" id="grandTotRefunds" style="font-weight:bold;"></td>
											<td align="right" id="grandTotalBill" style="font-weight:bold;"></td>
										</tr>
									</tfoot>
							<%	} %>
						</tbody>
						</table>
						
					<table id="PrivilegecardRenewalReportTbl" style="display:none" class="display" >
		            <thead>
		                <tr>
		                    <th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Gender</th><th>Card Expire On</th><th>Card Renewal date</th><th>Renewal Amt</th><th>ValidUpto</th><th>Created By</th>
						</tr>
		            </thead>
					<tbody>
		          		<% if(paymentCategory!=null && paymentCategory.equalsIgnoreCase("PrivilegecardRenewalReport") && list!=null && list.size()>0){ 
								
								for (int i = 0; i < listSize; i++){
									
								Object[] obj		=	(Object[])list.get(i);%>
							<tr>
								<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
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
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td  align="right"><%=sdf1.format((Date)obj[3])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td  align="right"><%=sdf1.format((Date)obj[4])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td align="right"><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td  align="right"><%=sdf1.format((Date)obj[6])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
														
												<%	}else{%>
														<td></td>
												<%	}%>
								
							</tr>
					<% 		}%>
							
						<%} %>
		            </tbody>
				</table>
					<%	if(list!=null && list.size()>0){
							list.clear();
						}%>
					</div>
					<style type="text/css">
						div#demo_jui th, div#demo_jui td {
							font-size: 10px;
						}				
					</style>
				</form>
			</div>
		</div>
	</body>