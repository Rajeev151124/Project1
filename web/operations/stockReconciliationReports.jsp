<%@page import="com.cgsl.neura.bean.StockReconciliation"%>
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
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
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
		if(empBean!=null && empBean.getIsAdmin()!=null){
			superAdmin = empBean.getIsAdmin();
			multiLocationId = userForm.getMasterLocationTbl().getLocationId().toString();
			locationListSize = util.getLocationListSize();
			
		}
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	ArrayList list	=	new ArrayList();

		if(request.getAttribute("stockReconcileReport")!=null){
			list	=	(ArrayList)request.getAttribute("stockReconcileReport");
			
		}
		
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
			function disableMenuItems1(){
				if(document.getElementById("storeId").value!=''){
					$("#storeId option[value='"+document.getElementById("storeId").value+"']").attr("selected","selected");
					$("#storeId option[value!='"+document.getElementById("storeId").value+"']").attr("disabled","disabled");
					
				}
			}
		
			$(document).ready(function () {
				
			<%	Integer usernamee			=	0;	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee 			=	userr.getMasterStoreTbl().getStoreId();
		   
		}if(usernamee!= null && usernamee>0) { %>	
			$("#storeId").val('<%=usernamee%>');
			disableMenuItems1();
    <%	}%>
		
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	Date fromDate		= null;
				Date toDate			= null;
				String storeId="";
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
			<%	}if(request.getAttribute(storeId)!=null && !request.getAttribute(storeId).equals("")){
						storeId	=	(String)request.getAttribute(storeId);%>
						document.getElementById('storeId').value='<%=storeId%>';
						document.getElementById(storeId).value='<%=storeId%>';
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){%>
					advancedReport();
					document.getElementById("rprtText").innerHTML='Stock Reconciliation';
					document.getElementById('AdvancedReportTbl').style.display	=	"table";
			<%  }%>
			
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
				
			});			
			
			
			function advancedReport(){
				
				var str = 'Stock Reconciliation Report';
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
							"aoColumns": [	
											{  "sName": "Material Description" },
											{ "sName": "Batch No" },
											{ "sName": "Batch No" },
											{ "sName": "Expiry Date" },
											{ "sName": "Actual Qty" },
											{ "sName": "Updated Qty" },
											{ "sName": "Diff Qty" },
											{ "sName": "Location" }, 
											{ "sName": "Store"},
											
											{ "sName": "Generated By"},
											{ "sName": "Generated Date & Time"}
										 ],
										 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
											 var row	=	aiDisplay.toString().split(",");
								var actQty = 0;
								var upQty = 0;
								var diffQty = 0;
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										actQty += aaData[row[i]][4]*1;
										upQty += aaData[row[i]][5]*1;
										diffQty += aaData[row[i]][6]*1;
									}
									document.getElementById("actQty").innerHTML=actQty;
									document.getElementById("upQty").innerHTML=upQty;
									document.getElementById("diffQty").innerHTML=diffQty;
								}else{
									document.getElementById("actQty").innerHTML=0;
									document.getElementById("upQty").innerHTML=0;
									document.getElementById("diffQty").innerHTML=0;
								}
						}
								 
				});
			} 
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			function exportToExcelFun() {
						$j('#AdvancedReportTbl').table2excel({
						include: ".noExl",
							name: "Stock Reconciliation Report",
							filename: "sale" 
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
					<h3>Stock Reconciliation Report </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="StockReconciliationReportsAction.do" method="post">	
				<table>
					<tr>
					<td align="right">Location <span class="mandatory">*</span></td>
	<% 							Hashtable ht			= util.getLocationList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize1			=	0;
								if(listOfIds != null ){
									listSize1			=	listOfIds.size();
								}		%>
							<td>
								<select id="locationId" name="locationId" multiple style="background-color: #ECF6C3;width:180px;" class="input_field_mdropdown validate[required]" onchange="getSubStoresMultiple(this.value,'storeId');">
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
						<td >Store:<span class="mandatory" />*
						</td>
						<td ><select id="storeId" name="storeId" class="input_field_mdropdown validate[required]" style="background-color: #ECF6C3;">
								<option value="">Select</option>
						<%		try {

										Hashtable httt1		= 	util.getStoreList();
										ArrayList listOfIds4 =	(ArrayList)httt1.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeId1			=	0;
										String desc			=	"";
                                      if(superAdmin!=0 && multiLocationsSize==Integer.parseInt(locationListSize)){
											locId1			=	userForm.getMasterLocationTbl().getLocationId();
											listOfIds4 		=	(ArrayList)httt1.get("Ids");
										} else {
											locId1			=	userForm.getMasterLocationTbl().getLocationId();
											httt1				=	util.getStroesByLocation(locId1);
											listOfIds4 		=	(ArrayList)httt1.get("Ids");
										}        
                               
										if(listOfIds4 != null){for(int i=0;i<listOfIds4.size();i++) {
												id 			= 	Integer.parseInt(listOfIds4.get(i).toString());
												desc 		= 	httt1.get(id).toString();
												if(id == storeId1) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         httt1.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
						</select>
						</td>
					
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;"  class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
								
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
							<!--<input type="hidden" id="AdvanceCategory" name="AdvanceCategory" value="AdvanceReport"/>-->
						</th>
					</tr>
				</table>
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
				<input  style="display:none;" type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>			
				<div id="demo_jui">
					<table id="AdvancedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
							
							
								<th>Material Id</th>
								<th>Material Desc</th>
								<th>Batch No</th>
								<th>Expiry Date</th>
								<th>Actual Qty</th>
								<th>Updated Qty</th>
								<th>Diff Qty</th>
							    <th>Location</th> 
								<th>Store</th>
								
								<th>Generated By</th>
								<th>Generated Date </th>
							</tr>
						</thead>
						<tbody>
						<% 
						StockReconciliation  bean 	=null;
						if(list!=null && list.size()>0){
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									bean 	=(StockReconciliation)it.next();%>
							 
						
						
							<tr>
								<%
								if(bean.getMaterialServiceSpId()!=null){%>
										<td><%=bean.getMaterialServiceSpId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean. getMaterialDesc()!=null){%>
										<td><%=bean. getMaterialDesc()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean. getBatchNo()!=null){%>
											<td><%=bean. getBatchNo()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getProductionDate()!=null){%>
											<td><%=sdf1.format(bean.getProductionDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getQuantity()!=null){%>
											<td><%=bean.getQuantity()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getIssueQuantity()!=null){%>
											<td><%=bean.getIssueQuantity()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getIssueQuantity()!=null && bean.getQuantity()!=null){%>
											<td><%=bean.getIssueQuantity() - bean.getQuantity()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									<%if(bean.getLocationId()!=null && bean.getLocationId()!=null){%>
											<td><%=util.getLocationNameFromLocationId(bean.getLocationId())%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getStoreId()!=null){%>
											<td><%=util.getStoreDescFromStoreId(bean.getStoreId()) %></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){%>
											<td><%=bean.getGeneratedBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean. getGeneratedTime()!=null && !bean. getGeneratedTime().equals("")){%>
											<td><%=sdf1.format(bean. getGeneratedTime())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
										
										<%}%>							
							</tr>
							
							<%	}%>
							
							<tfoot><tr><td></td><td></td>
								  <td></td>
								   <td align="right"><b>Total</b></td><td id="actQty" align="left" style="font-weight:bold;"></td><td id="upQty" align="left" style="font-weight:bold;"></td><td id="diffQty" align="left" style="font-weight:bold;"></td><td></td>
								  <td></td><td></td>
								  <td></td>							  
								</tr>
							</tfoot>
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
			<input type="hidden" id="totalQuantity">
			<input type="hidden" id="totalWeightinKgs">
			</div>
	</body>
	