<%@page import="javax.imageio.spi.ServiceRegistry"%>
<%@page import="com.cgsl.neura.bean.DiscardItemsTbl"%>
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
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<%	ArrayList list	=	null;
		int listSize	=	0;
		if(request.getAttribute("discardedItemsReportList")!=null){
			list	=	(ArrayList)request.getAttribute("discardedItemsReportList");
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
						Integer store	     = 0;
						String discardMethod = "";
					
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
					<%	}if(request.getAttribute("store")!=null && !request.getAttribute("store").equals("")){
						store	=	(Integer)request.getAttribute("store");%>
						document.getElementById('store').value='<%=store%>';
						
				<%	}if(request.getAttribute("discardMethod")!=null && !request.getAttribute("discardMethod").equals("")){
						discardMethod	=	(String)request.getAttribute("discardMethod");%>
						document.getElementById('discardMethod').value='<%=discardMethod%>';
						
				<%	}
						if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){%>
					advancedReport();
					document.getElementById("rprtText").innerHTML='Discard Items Report';
					document.getElementById('DiscardItemTbl').style.display	=	"table";	
					<%}%>			
			});

            function advancedReport(){
				
				var str = 'Discard Items Report';
				$("#pdf").click(function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DiscardItemTbl','<%=userName%>');
				});
					$("#DiscardItemTbl").dataTable( {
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
							                {  "sName": "Sno" },
											{  "sName": "Material Id" },
											{ "sName": "Material Name" },
											{ "sName": "Batch No" },
											{ "sName": "Expiry Date" },
											{ "sName": "Discarded Qty" },
											{ "sName": "Discard method" },
											{ "sName": "Store Name" },
											{ "sName": "Location" },
											{ "sName": "Generated By"},
											{ "sName": "Generated Date"}
										  ],
										 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
										var row = aiDisplay.toString().split(",");
										var totQuantity  = 0;
										if (row.length >= 1 && aiDisplay.toString() != "") {
											for ( var i = 0; i < row.length; i++) {
												totQuantity   += aaData[row[i]][5] * 1;
											}
											document.getElementById("totQuantity").innerHTML = totQuantity;
											
										}else{
											document.getElementById("totQuantity").innerHTML = 0;
										}
									}
								 
				});
			}
			
			function exportToExcelFun() {
						$j('#DiscardItemTbl').table2excel({
						include: ".noExl",
							name: "Discard Items Report",
							filename:  "Discard Items Report",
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
					<h3>Discard Items Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="discardedItemsReportAction.do" method="post">		
							<table>
								<tr>
									
									<td>Discard Method</td>
									<td>
										<select name="discardMethod" id="discardMethod" style="background-color: #ECF6C3;width:170px;" class=" input_field_ldropdown validate[optional]" >
										<option  value="">SELECT</option>	
										<option value="Expired">EXPIRED</option>
										<option value="Damaged">DAMAGED</option>
										</select>
										<input type="hidden" name="discardedMethod" id="discardedMethod"/>	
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
											<td id="patientIdLbl" style="display:none">Patient Id<span id="patId" class="mandatory">*</span></td>
											<td style="display:none" id="patientIdTxt">
												<input type="text" id="patientId" name="patientId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/>
											</td>
								</tr>
							<tr>
						    <td>Storage Location</td>
							<!-- <td>
								<input type="text" id="storeDesc" name="storeDesc"  style="background-color: #ECF6C3;width:180px;" class="input_field_large validate[required]"/>
								<input type="hidden" id="store" name="store"/>
							</td>-->
							<td>
								<select name="store" id="store" style="background-color: #ECF6C3;width:170px;" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
							<%		try {

										Hashtable ht1		= 	util.getStoreList();
										ArrayList listOfIds1 =	(ArrayList)ht1.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeIdd			=	0;
										String desc			=	"";
                                             
									    
                               
										if(listOfIds1 != null){
											for(int i=0;i<listOfIds1.size();i++) {
												id 			= 	Integer.parseInt(listOfIds1.get(i).toString());
												desc 		= 	ht1.get(id).toString();
												if(id == storeIdd) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht1.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						    </tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('execute')"/>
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
					<table id="DiscardItemTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Sno</th>
								<th>Material Id</th>
								<th>Material name</th>
								<th>Batch No</th>
								<th>Expiry Date</th>
								<th>Discarded Qty</th>
								<th>Discard Method</th>
								<th>Store Name</th>
								<th>Location</th>
								<th>Generated By</th>
								<th>Generated Date</th>
							</tr>
						</thead>
						<tbody>
						<% DiscardItemsTbl bean =null;
						if(list!=null && list.size()>0){
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									  bean 	=(DiscardItemsTbl)it.next();%>
							  <tr>
							  		<%	if(bean!=null){%>
									<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMaterialServiceSpId()!=null){
										%>
									
											<td><%=bean.getMaterialServiceSpId()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMaterialDesc()!=null){%>
											<td><%=bean.getMaterialDesc()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getBatchNo()!=null){%>
											<td><%=bean.getBatchNo()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getExpiryDate()!=null){%>
											<td><%=sdf.format(bean.getExpiryDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getDiscardedQty()!=null){%>
											<td><%=bean.getDiscardedQty()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getDiscardMethod()!=null){%>
											<td><%=bean.getDiscardMethod()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getStoreId()!=null){%>
											<td><%=util.getStoreDescFromStoreId(bean.getStoreId())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getMasterLocationTbl()!=null && bean.getMasterLocationTbl().getLocationId()!=null){%>
											<td><%=util.getLocationNameFromLocationId(bean.getMasterLocationTbl().getLocationId())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%	if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){%>
											<td><%=bean.getGeneratedBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){%>
											<td><%=sdf.format(bean.getGeneratedDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>			
								</tr>
						<%	}
							}%>	 
						
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="totQuantity" align="left" style="font-weight:bold;"></td><td></td><td></td><td></td><td></td><td></td></tfoot>
					</table>
				    </div>
			
			
			<style type="text/css">
				#DiscardItemTbl td, th {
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
  