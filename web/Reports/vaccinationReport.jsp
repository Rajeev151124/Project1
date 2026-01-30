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
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat  sdf1  = new SimpleDateFormat("dd/MM/yyyy");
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
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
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
						document.getElementById("rprtText").innerHTML='Vaccination Report';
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
			var	str = 'Vaccination Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('fromDate').value +'  To : '+document.getElementById('toDate').value,'#FinalReportTbl','<%=userName%>');
			});
					$("#FinalReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('fromDate').value,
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
											{ "sName": "locDesc"},
											{ "sName": "locDesc"}
											]
					});
	}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			function exportToExcelFun() {
			var str="Vaccination Report";
				if(str=="Vaccination Report"){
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
			
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Vaccination Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="vaccinationReportAction.do" method="post">	
				<table>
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
						
						<td Style="display:none">
								<select name="diagType" id="diagType" style="background-color: #ECF6C3;width:300px;" class=" input_field_ldropdown validate[optional]">
									<option value="">Select</option>
									<option value="Final"> Final Diagnosis</option>				 
									<option value="Provisional">Provisional Diagnosis</option>				 
								</select>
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
							
						</th>
					</tr>
				</table>
				
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;" >
				<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
				
				<div id="demo_jui">
					<table id="FinalReportTbl" name="FinalReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								
								
								<th>Age</th>
								<th>Dosage</th>
								<th>vaccine Name</th>
								<th>Due On</th>
								<th>Given On</th>
								<th>Brand Desc</th>
								<th>Batch</th>
								<th>Notes</th>
								<th>Generated By</th>
								<th>Location</th>
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){%>
						<% int j=0;
								for (int i = 0; i < list.size(); i++){
									Object[] obj = (Object[])list.get(i);
									j++;%>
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
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	}if(obj.length>6 && obj[4]!=null){%>
											<td><%=sdf3.format((Date)obj[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[5]!=null){%>
											<td><%=sdf3.format((Date)obj[5])%></td>
									<%	}else{%>
											<td></td>
									<%  }if(obj.length>8 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
								
											<td></td>
									<%	}if(obj.length>9 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
											<%	}if(obj.length>11 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>13 && obj[13]!=null){
											if((obj[13].toString()).equals("1001")){%>
											<td><%="BANJARA HILLS"%></td>
											<%	}else{%>
												<td><%="HYDERABAD"%></td>
											<%}}else{%>
											<td></td>
									<%	}%>											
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
				</form>
			</div>
		</div>
	</body>
	