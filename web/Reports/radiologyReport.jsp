<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />

<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MM-yy");
	SimpleDateFormat sdfDate  =	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	ArrayList eList = (ArrayList)request.getAttribute("catList");
    request.setAttribute("eList", eList); ArrayList sumList = (ArrayList)request.getAttribute("summaryList");
	request.setAttribute("sumList", sumList); 
	String d1 = (String)request.getAttribute("fdt");
    String d2 = (String)request.getAttribute("tdt");
     String rType = (String)request.getAttribute("reportType");    
	ArrayList list = null;
	if(request.getAttribute("list")!=null){
	   list = (ArrayList)request.getAttribute("list");  
	}
%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>	
		<script>
		$( document ).ready(function() {
			<%  if(request.getAttribute("printFormId") != null && !request.getAttribute("printFormId").equals("")) {
					String printName	=	(String)request.getAttribute("printFormId");	%>
					printFile('<%=printName%>');
		   <%	} %>
		      $("#radiologyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			 <% if(eList!=null){%>
						
					 document.getElementById('UnAvailedservicesforOPDTbl').style.display	=	"table";
					$("#reportCategory").val('<%=rType%>');
					$("#reportCategory option[value='<%=rType%>']").attr("selected","selected");
					document.getElementById('fromDate').value = '<%=d1%>';
					document.getElementById('toDate').value = '<%=d2%>';
					document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
					unAvailedservicesforOPD("<%=userName%>");
			 <% }if(sumList!=null){%>
					
					 document.getElementById('UnAvailedOPDSummaryTbl').style.display	=	"table";
					 document.getElementById('fromDate').value = '<%=d1%>';
					 document.getElementById('toDate').value = '<%=d2%>';
					 $("#reportCategory").val('<%=rType%>');
					 $("#reportCategory option[value='<%=rType%>']").attr("selected","selected");
					 console.log("Report Name : "+$("#reportCategory option:selected").text().toUpperCase());
					 document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
				
		  <%    }if(rType!=null && rType.equals("RadiologyTatReport")){%>
					RadiologyTatReportFun("<%=userName%>");
					document.getElementById('RadiologyTatReportTbl').style.display = "table";
					 $("#reportCategory option[value='<%=rType%>']").attr("selected","selected");
					document.getElementById('fromDate').value = '<%=d1%>';
					document.getElementById('toDate').value = '<%=d2%>'; 
		<%		} 
		  		String Message = (String)request.getAttribute("Message");
		  		if(Message != null && !Message.equals("")){%>
			  		jQuery.blockUI( {
						theme:     true,
						title:    'Radiology Reports',
						message:  '<%=Message%>',
						timeout:   2000
					}); 
		<%		} %>
			});
		
			function unAvailedservicesforOPD(user) {
				var str = 'Un Availed services for OPD Report';
				$("#pdf").live(
						'click',
						function() {
							generatePDF1(false, str + ' ', 'From : '
									+ document.getElementById('fromDate').value + '  To : '
									+ document.getElementById('toDate').value,
									'#UnAvailedservicesforOPDTbl', user,1);
						});
				$("#UnAvailedservicesforOPDTbl").dataTable(
								{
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
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ {
										"sName" : "sno"
									}, {
										"sName" : "Patient Id"
									},  {
										"sName" : "Episode Id"
									},{
										"sName" : "Patient Name"
									}, {
										"sName" : "Contact Number"
									}, {
										"sName" : "Referral Doctor"
									}, {
										"sName" : "Date of Investigations Ordered"
									}, {
										"sName" : "Not availed"
									}, {
										"sName" : "Status"
									}, {
										"sName" : "Price"
									} ]
									

								});
			}
			function RadiologyTatReportFun(user){
				
				str = 'Radiology Tat Report';
				$("#pdf").live('click',function() {
							generatePDF1(false, str + ' ', 'From : '
									+'<%=d1%>' + '  To : '
									+ '<%=d2%>',
									'#RadiologyTatReportTbl', user,1);
						});
				$("#RadiologyTatReportTbl").dataTable( {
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
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers"
								/*"aoColumns": [	{ "sName": "sno" },
												{ "sName": "patientid" },
												{ "sName": "episodeid" },
												{ "sName": "patientName" },
												{ "sName": "bed" },
												{ "sName": "age" },
												{ "sName": "gender" },
												{ "sName": "orderid" },
												{ "sName": "servicename" },
												{ "sName": "genDate" },
												{ "sName": "genBy" },
												{ "sName": "ackDate" },
												{ "sName": "ackBy" },
												{ "sName": "resultEnteredDate" },
												{ "sName": "resultEnteredBy" },
												{ "sName": "authorizeDate" },
												{ "sName": "authorizeBy" }
											 ]*/
							});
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
		function set(target) {
			 document.radiologyForm.dispatch.value	= target;	
		}
		
		var wind=""; 
		function printFile(printName){
			wind = window.open("Prints/"+printName+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind.window.focus();
		}
		
		function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
		}	
		
		function exportToExcelFun(val) {
				if(val=="RadiologyTatReport"){
						$j('#RadiologyTatReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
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
				
				if(val=="SummaryUnAvailedservicesforOPD"){
						$j('#UnAvailedservicesforOPDTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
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
				
				
				if(val=="UnAvailedservicesforOPD"){
						$j('#UnAvailedservicesforOPDTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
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
			}
		

 </script>
 <style type="text/css">
	#UnAvailedservicesforOPDTbl td, th {
		font-size: 10px;				
	}
</style>
</head>
<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Radiology Reports</h3>    
				</div>
				<form id="radiologyForm" name="radiologyForm" action="radiologyReportsAction.do" method="post">		
		<table>
			<tr>
				<td>Report Category<span class="mandatory">*</span></td>
				<td><select style="width:250px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="">	
						<option value="">Select</option>
				<%		try {
							Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"Radiology");
							ArrayList listOfIds =	(ArrayList)ht.get("Ids");
							String id			=	""; 
							String desc			=	"";
							if(listOfIds != null) {
								for(int i=0;i<listOfIds.size();i++) {
									id 			= 	listOfIds.get(i).toString();
									desc 		= 	ht.get(id).toString();	%>
									<option value="<%=id.trim()%>"> <%=desc%></option>					 
				<%				}
							}
						}catch(Exception ex) {
							ex.printStackTrace();
						} 	%>
					</select>
				</td>
				<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
				<td>
					<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
					<input type="hidden" name="frDate" id="frDate"/>
				</td>
				<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
				<td>
					<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
					<input type="hidden" name="tDate" id="tDate"/>	
				</td>
				<td class="tblFooters" align="right" colspan="2">
					<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printUAOPDReports')" />
					<input type="reset" id="reset" name="reset" value="Reset" />
					<input type="hidden" id="dispatch" name="dispatch" />
				</td>
			</tr>
			</table>
			
			<table>
				<tr align="center">
					<td><h3 id="rprtText"></h3></td>
				</tr>
			</table>
			<% if("SummaryUnAvailedservicesforOPD".equals(rType)){ %>
				<input type="submit" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;" onclick="set('getRadiologySummeryRpt')" />
			<%}else{%>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;" />
			<%}%>
			<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
			<div id="demo_jui">
		        <table id="UnAvailedservicesforOPDTbl" style="display:none" class="display" width="100%">
		            <thead>
		                <tr>
		                    <th>S.No</th>
							<th>Patient ID</th>
							<th>Episode ID</th>
							<th>Patient Name</th>							
							<th>Contact Number</th>
							<th>Referral Doctor</th>
							<th>Date of Investigations Ordered</th>
							<th>Investigations Name which were not availed (In case of OP
							not billed)</th>
							<th>Status</th>
							<th>Price</th>							
		                </tr>
		            </thead>
		            <tbody>
		             
		          		<% if(eList!=null){
							for (int i = 0; i < eList.size(); i++){
								Object[] obj	=	(Object[])eList.get(i);	%>
						  <tr>
							<%	if(obj!=null){%>
								<td><%=i+1%></td>	
							<%	if(obj.length>0 && obj[0]!=null){%>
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
							<%}if(obj.length>5 && obj[5]!=null){
									String patDate	=	sdf1.format(sdf2.parse(obj[5].toString()));
								%>
									<td align="center"><%=patDate%></td>
							
							
							<%	}else{%>
									<td></td>
							
							<%	}if(obj.length>6 && obj[6]!=null){%>
									<td align="center"><%=obj[6].toString()%></td>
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
							     <%}%>
						  <%}%>
						  </tr>
					<% }}%>		           
		            </tbody>
				</table>
				<table id="RadiologyTatReportTbl" style="display:none" class="display" width="100%">
		            <thead>
		                <tr>
		                    <th>S.No</th>
							<th>Patient ID</th>
							<th>Episode ID</th>
							<th>Patient Name</th>							
							<th>Bed</th>
							<th>Age</th>
							<th>Gender</th>
							<th>Order Id</th>
							<th>Service</th>
							<th>Ordered Date</th>							
							<th>Ordered By</th>	
							<th>Acknowledged Date</th>							
							<th>Acknowledged By</th>	
							<th>Result Entered Date</th>							
							<th>Result Entered By</th>	
							<th>Authorized Date</th>							
							<th>Authorized By</th>
							<th>Department</th>
                            <th>Service Price</th>
                             <th>Payer</th>							
							
		                </tr>
		            </thead>
		            <tbody>
		             <% if(list!=null && rType!=null && rType.equalsIgnoreCase("RadiologyTatReport")){
							for (int i = 0; i < list.size(); i++){
								Object[] obj	=	(Object[])list.get(i);	%>
						  <tr>
							<%	if(obj!=null){%>
								<td><%=i+1%></td>	
							<%	if(obj.length>0 && obj[0]!=null){%>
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
									<td><%=obj[3].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>4 && obj[4]!=null){%>
									<td><%=obj[4].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>5 && obj[5]!=null){%>
									<td><%=obj[5].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>6 && obj[6]!=null){%>
									<td><%=obj[6].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>7 && obj[7]!=null){%>
									<td><%=obj[7].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>8 && obj[8]!=null){%>
									<td><%=sdfDate.format((Date)obj[8]) %></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>9 && obj[9]!=null){%>
									<td><%=obj[9].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>10 && obj[10]!=null){%>
									<td><%=sdfDate.format((Date)obj[10]) %></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>11 && obj[11]!=null){%>
									<td><%=obj[11].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>12 && obj[12]!=null){%>
									<td><%=sdfDate.format((Date)obj[12]) %></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>13 && obj[13]!=null){%>
									<td><%=obj[13].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>14 && obj[14]!=null){%>
									<td><%=sdfDate.format((Date)obj[14]) %></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>15 && obj[15]!=null){%>
									<td><%=obj[15].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>16 && obj[16]!=null){%>
									<td><%=obj[16].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>17 && obj[17]!=null){%>
									<td><%=obj[17].toString()%></td>
							<%	}else{%>
									<td></td>
									<%	}if(obj.length>18 && obj[18]!=null){%>
									<td><%=obj[18].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
						  <%}%>
						  </tr>
					<% }list.clear();
					}%>		           
		            </tbody>
				</table>
			</div>
			<div>	
				<table id="UnAvailedOPDSummaryTbl" style="display:none;text-align: center;" border="1" class="display" >
				<%if(sumList!=null){
					for(int i=0;i<sumList.size();i++){
					Object[] obj	=	(Object[])sumList.get(i);
					if(i==0){%>
						
							<tr style="background: #F6F6F6;"> 
								<td><b>Patient Count (did not </br>avail Radiology Service)</b></td>
								
								<td><%=obj[0]%></td>
							</tr>
						
						
				<%	}else if(i==1){%>
					
						<tr style="background: #EAF0B4;">
							<td><b>Investigation Count </br>(not billed)</b></td>
							<td>
								<table border="1" class="display" style="text-align:center;" width="100%">
									
										<tr width="100%" >
											<td width="10%"><b>BMD</b></td>
											<td width="10%"><b>CT</b></td>
											<td width="10%"><b>MRI</b></td>
											<td width="10%"><b>PET-CT</b></td>
											<td width="15%"><b>Mammography</b></td>
											<td width="10%"><b>X-Ray</b></td>
											<td width="15%"><b>Ultrasound</b></td>
											<td width="10%"><b>Fluoroscope</b></td>
											<td width="10%"><b>Total</b></td>
										</tr>
									
									
										<tr>
										<%	if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
											 
										<%	}if(obj.length>2 && obj[2]!=null){%>
												<td><%=obj[2].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>5 && obj[5]!=null){%>
												<td><%=obj[5].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>7 && obj[7]!=null){%>
												<td><%=obj[7].toString()%></td>
										<%	}else{%>
												<td></td>
											 
										<%	}if(obj.length>10 && obj[10]!=null){%>
												<td><%=obj[10].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>9 && obj[9]!=null){%>
												<td><%=obj[9].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>8 && obj[8]!=null){%>
												<td><%=obj[8].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>3 && obj[3]!=null){%>
												<td><%=obj[3].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>11 && obj[11]!=null){%>
												<td><%=obj[11].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									  </tr>
									
								</table>
							</td>
						</tr>
				<%	}else if(i==2){%>
						<tr style="background: #F6F6F6;"> 
							<td><b>Revenue Loss</b></td>
							<td>
								<table border="1" class="display" style="text-align:center;" width="100%">
									
										<tr style="visibility:hidden;display:none;" width="100%">
											<td width="10%">BMD</td>
											<td width="10%">CT</td>
											<td width="10%">MRI</td>
											<td width="10%">PET-CT</td>
											<td width="15%">Mammography</td>
											<td width="10%">X-Ray</td>
											<td width="15%">Ultrasound</td>
											<td width="10%">Fluoroscope</td>
											<td width="10%">Total</td>
										</tr>
									
									
										<tr width="100%">
										<%	if(obj.length>1 && obj[1]!=null){%>
												<td width="10%"><%=obj[1].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
											 
										<%	}if(obj.length>2 && obj[2]!=null){%>
												<td width="10%"><%=obj[2].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
										<%	}if(obj.length>5 && obj[5]!=null){%>
												<td width="10%"><%=obj[5].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
										<%	}if(obj.length>7 && obj[7]!=null){%>
												<td width="10%"><%=obj[7].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
											 
										<%	}if(obj.length>10 && obj[10]!=null){%>
												<td width="15%"><%=obj[10].toString()%></td>
										<%	}else{%>
												<td width="15%">0</td>
										<%	}if(obj.length>9 && obj[9]!=null){%>
												<td width="10%"><%=obj[9].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
										<%	}if(obj.length>8 && obj[8]!=null){%>
												<td width="15%"><%=obj[8].toString()%></td>
										<%	}else{%>
												<td width="15%">0</td>
										<%	}if(obj.length>3 && obj[3]!=null){%>
												<td width="10%"><%=obj[3].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
										<%	}if(obj.length>11 && obj[11]!=null){%>
												<td width="10%"><%=obj[11].toString()%></td>
										<%	}else{%>
												<td width="10%">0</td>
										<%	}%>
									  </tr>
									
								</table>
							</td>
						</tr>
				<%	}%>
					
					<%}
					}%>
				</table>
		    </div>
			
		</form>
	</div>
  </div> 
</body>