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
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<jsp:useBean id="userForm1" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	Integer locationValue=0;
	Integer superAdmin=0;
	String deptDesc="";
	String multiLocationId="";
	String locationListSize="";
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm1 = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm1.getUserId();
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm1.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		if(empBean!=null && empBean.getIsAdmin()!=null){
			superAdmin = empBean.getIsAdmin();
		//	multiLocationId = userForm1.getMultiLocationId();
			locationListSize = util.getLocationListSize();
			
		}
		if(userForm1.getMasterLocationTbl()!=null && userForm1.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm1.getMasterLocationTbl().getLocationId();
		}
	}
	ArrayList list	=	null;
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
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
	
					<%	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
						Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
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
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
					<%	}if(request.getAttribute("reportCategoryList")!=null){
							list	=	(ArrayList)request.getAttribute("reportCategoryList");%>
							inTransitReports();
							document.getElementById('inTransitStockTbl').style.display	=	"table";
							<%	}if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
							jQuery.blockUI( { 
					theme:     true, 
					title:    'Reports', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
							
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
							
			});				
			
			function inTransitReports(){	
				var	str = 'Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#inTransitStockTbl','<%=userName%>');
			});
				$("#inTransitStockTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('fromDate').value
									+ "  To Date  "
									+ document.getElementById('toDate').value,
							"bShowAll" : false
						} ]
					},	
							"sDom": 'W <"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "AssetsaleId" },
											{ "sName": "Assetclass" },
											{  "sName": "AssetName" },
											{ "sName": "Amount" },
											{ "sName": "ProfitAmount"},
											{ "sName": "SellingAmount"},
											{ "sName": "LossAmount" },
											{ "sName": "CustomerName"},
											{ "sName": "GeneratedBy"},
											{ "sName": "GeneratedDate"}
										 ],
										 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
										var row = aiDisplay.toString().split(",");
										var reqQuantity  = 0;
										var issQuantity  = 0;
										if (row.length >= 1 && aiDisplay.toString() != "") {
											for ( var i = 0; i < row.length; i++) {
												reqQuantity   += aaData[row[i]][4] * 1;
												issQuantity   += aaData[row[i]][7] * 1;
											}
											document.getElementById("reqQuantity").innerHTML = reqQuantity;
											document.getElementById("issQuantity").innerHTML = issQuantity;
											
										}else{
											document.getElementById("reqQuantity").innerHTML = 0;
											document.getElementById("issQuantity").innerHTML = 0;
										}
									}
				});
			}
			function exportToExcelFun() {
			var str="In TransitStockReport";
				if(str=="In TransitStockReport"){
						$j('#inTransitStockTbl').table2excel({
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
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>In Transit Stock Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="inTransitReportAction.do" method="post">		
					<table>
						<tr>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromDate" style="background-color: #ECF6C3;" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="frDate" id="frDate"/>
							</td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/>
							</td>
                            												
						</tr>
						
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('searchInTransitStockReport')" />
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
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
					<table id="inTransitStockTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Material Id</th>
								<th>Material Name</th>
								<th>From Store</th>
								<th>To Store</th>
								<th>Requested Qty</th>
								<th>Requested By</th>
								<th>Requested Date&Time </th>
								<th>Issue Qty </th>
								<th>Issued By </th>
								<th>Issued Date&Time </th>
							</tr>
						</thead>
						<tbody>
							<% 	if(list!=null && list.size()>0){ 
									Date date1 = null;
									Date date2 = null;
								   SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:MM");
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>4&& turn[4]!=null){%>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>7&& turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>8&& turn[8]!=null){%>
												<td><%=turn[8]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>10&& turn[10]!=null){%>
											<td><%=sdfT.format(turn[10])%></td>
										<%	}else{ %>
												<td></td>
										<%	} %>
										</tr>
								  <%}
								}%>
						</tbody>
                        <tfoot><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="reqQuantity" style="font-weight:bold;"></td><td></td><td></td><td id="issQuantity" style="font-weight:bold;"></td><td></td><td></td></tfoot>
					</table>
				</form>
				<style type="text/css">
					#inTransitStockTbl td, th {
						font-size: 10px;
					}
				</style>
			</div>
		</div>
	</body>
	