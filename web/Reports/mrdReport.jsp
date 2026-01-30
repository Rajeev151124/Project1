<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	
	Date date				=	new Date();
	tp.saveToken(request);
	ArrayList list			=	null;
	String reportCategory	= 	"";
	int listSize			=	0;
	if(request.getAttribute("reportCategoryList")!=null){
		list		=	(ArrayList)request.getAttribute("reportCategoryList");
		listSize	=	list.size();
	}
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
		<%	Date fromDate			= null;
			Date toDate			= null;
		
			if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
			fromDate	=	(Date)request.getAttribute("fromDate");%>
			document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
			document.getElementById('frDate').value='<%=sdf2.format(fromDate)%>';
		<%	}
			if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
			toDate	=	(Date)request.getAttribute("toDate");%>
			document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
			document.getElementById('tDate').value='<%=sdf2.format(toDate)%>';
		<%	}
			if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
				reportCategory	=	(String)request.getAttribute("reportCategory");%>
				$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("mortalityCasesConsolidateInformation")){
				String rprttxt = "Mortality    Cases    Consolidate    Information    from    "+sdf1.format(fromDate)   +"   "+"   to  "+     sdf1.format(toDate);%>
				mortalityCasesConsolidateInformation();
				document.getElementById('mortalityCasesTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
					
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("monthlyMortalityList")){
				String rprttxt = "Monthly  Mortality  List     from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
				monthlyMortalityList();
				document.getElementById('monthlyMortalityListTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
					
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("physicianwiseMortalityList")){
				String rprttxt = "Physician wise  Mortality List    from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
				physicianwiseMortalityList();
				document.getElementById('physicianListTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("monthlyMortalityStats")){
				String rprttxt = "Monthly Mortality Stats    from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
				monthlyMortalityStats();
				document.getElementById('monthlyMortalityStatsTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
								
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("agewiseMortalityList")){
				String rprttxt = "Age Wise  Mortality  List    from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
				agewiseMortalityList();
				document.getElementById('agewiseMortalityListTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';	
				
		<% 	}
			if(!reportCategory.equals("") && reportCategory.equals("medicalRecordsReport")){
				String rprttxt = "Medical Records Report    from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
			
				medicalRecordsReport();
				document.getElementById('medicalRecordsReportTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';		
		<% 	}%>
		
		function mortalityCasesConsolidateInformation(){	
			str = 'Mortality  Cases  Consolidate  Information';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#mortalityCasesTbl','<%=userName%>');
			});
				$("#mortalityCasesTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "PatientId"},
											{  "sName": "PatientName"},
											{  "sName": "Age"},
											{  "sName": "Gender"},
											{  "sName": "DOA"},
											{  "sName": "DOD"},
											{  "sName": "Physician"},
											{  "sName": "Speciality"},
											{  "sName": "Location"},
											
											{  "sName": "CauseOfDeath"}
										]	
							
				});
			}
			function monthlyMortalityList(){	
			str = 'Monthly  Mortality  List';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#monthlyMortalityListTbl','<%=userName%>');
			});
				$("#monthlyMortalityListTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "PatientId"},
											{  "sName": "PatientName"},
											{  "sName": "Age"},
											{  "sName": "Gender"},
											{  "sName": "DOA"},
											{  "sName": "DOD"},
											{  "sName": "Physician"},
											{  "sName": "CauseOfDeath"}
										]	
							
				});
			}
			function physicianwiseMortalityList(){	
			str = 'Physicianwise  Mortality  List';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#physicianListTbl','<%=userName%>');
			});
				$("#physicianListTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "Physician"},
											{  "sName": "Male"},
											{  "sName": "Female"},
											{  "sName": "Total"}
											
											]	
							
				});
			}
			function monthlyMortalityStats(){	
				str = 'Monthly  Mortality  Stats';
				$("#pdf").live('click',function()
				{
					generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#monthlyMortalityStatsTbl','<%=userName%>');
				});
					$("#monthlyMortalityStatsTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										
										{
											"sExtends": "xls",
											"sTitle" : str.toUpperCase()
											+ "  From Date  "
											+ document.getElementById('frDate').value
											+ "  To Date  "
											+ document.getElementById('tDate').value,
											"bShowAll" : false
										}
										
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								
								"aoColumns": [	{  "sName": "Sno" },
												{  "sName": "Physician"},
												{  "sName": "Male"},
												{  "sName": "Female"},
												{  "sName": "Total"}
												
												]	
								
					});
				}
			function agewiseMortalityList(){	
				str = 'Agewise  Mortality  List';
				$("#pdf").live('click',function()
				{
					generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#agewiseMortalityListTbl','<%=userName%>');
				});
					$("#agewiseMortalityListTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										
										{
											"sExtends": "xls",
											"sTitle" : str.toUpperCase()
											+ "  From Date  "
											+ document.getElementById('frDate').value
											+ "  To Date  "
											+ document.getElementById('tDate').value,
											"bShowAll" : false
										}
										
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								
								"aoColumns": [	{  "sName": "Sno" },
												{  "sName": "AgeRange"},
												{  "sName": "Male" },
												{  "sName": "Female" },
												{  "sName": "Total"}
												]	
								
					});
				}
			function medicalRecordsReport(){	
				str = 'Medical  Records  Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#medicalRecordsReportTbl','<%=userName%>');
				});
					$("#medicalRecordsReportTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										
										{
											"sExtends": "xls",
											"sTitle" : str.toUpperCase()
											+ "  From Date  "
											+ document.getElementById('frDate').value
											+ "  To Date  "
											+ document.getElementById('tDate').value,
											"bShowAll" : false
										}
										
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								
								"aoColumns": [	{  "sName": "Sno" },
												{  "sName": "PatientId"},
												{  "sName": "PatientName"},
												{  "sName": "EpisodeId"},
												{  "sName": "AdmitingDoc"},
												{  "sName": "AttendingDoc"},
												{  "sName": "DOA"},
												{  "sName": "DOD"},
												{  "sName": "ClinicalNotes"},
												{  "sName": "NursingNotes"},
												{  "sName": "GenDate"}
											]	
								
					});
				}
			$("#agewiseMortalityListTbl th").css("font-size","13px");
			$("#monthlyMortalityStatsTbl th").css("font-size","13px");
			$("#physicianListTbl th").css("font-size","13px");
			$("#monthlyMortalityListTbl th").css("font-size","13px");
			$("#mortalityCasesTbl th").css("font-size","13px");
			$("#medicalRecordsReportTbl th").css("font-size","13px");
	}); 
	
	function exportToExcelFun(val) {
				if(val=="mortalityCasesConsolidateInformation"){
						$j('#reportCategory').table2excel({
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
				
				if(val=="monthlyMortalityList"){
						$j('#reportCategory').table2excel({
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
				
				
				if(val=="physicianwiseMortalityList"){
						$j('#reportCategory').table2excel({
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
				
				
				if(val=="monthlyMortalityStats"){
						$j('#reportCategory').table2excel({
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
				
				
				if(val=="agewiseMortalityList"){
						$j('#reportCategory').table2excel({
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
				
				if(val=="medicalRecordsReport"){
						$j('#reportCategory').table2excel({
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
				<h3>MRD Reports</h3>    
			</div>
				<form id="searchForm" name="searchForm" action="mrdReportAction.do" method="post">		
					<table>
						<tr>
							<td>Report Category<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" >	
									<option value="">Select</option>
									<option value="agewiseMortalityList"> Age Wise Mortality List</option>
									<option value="medicalRecordsReport">Medical Records Report</option>
									<option value="monthlyMortalityList">Monthly Mortality List</option>
									<option value="monthlyMortalityStats">Monthly Mortality Stats</option>
									<option value="mortalityCasesConsolidateInformation">Mortality Cases Consolidated Information</option>
									<option value="physicianwiseMortalityList">Physician wise Mortality List</option>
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
						</tr>
						
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('mrdReport')" />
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
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
					<table id="mortalityCasesTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Patient Id</th>
							<th>Patient Name</th>
							<th>Age</th>
							<th>Gender</th>
							<th>DOA</th>
							<th>DOD</th>
							<th>Physician</th>
							<th>Speciality</th>
							<th>Location</th>
							
							<th>Cause of Death</th>
						</tr>
					</thead>
					<tbody>
				<% 	if(!reportCategory.equals("") && reportCategory.equals("mortalityCasesConsolidateInformation") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
								<%	}if(obj.length>2 && obj[2]!=null){
								 System.out.println("date:"+sdf2.format((Date)obj[2]));
								String age	=	util.convertDatetoAge(sdf2.format((Date)obj[2]));
								int age3=0;
								int age4=0;
								int age5=0;
								if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());%>
										<td><%=age3+"Y"%></td>
								<% 	}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());%>
										<td><%=age3+"Y"%></td>
								<%  }else if(age.contains("Mons")){
									String age2[]= age.split("Mons");
									age4=Integer.parseInt(age2[0].trim());%>
									<td><%=age4+"M"%></td>
									
								<%	}else if(age.contains("Mon")){
									String age2[]= age.split("Mon");
									age4=Integer.parseInt(age2[0].trim());%>
									<td><%=age4+"M"%></td>
								<%	}else if(age.contains("Days")){
									String age2[]= age.split("Days");
									age5=Integer.parseInt(age2[0].trim());%>
									<td><%=age5+"D"%></td>
							<%	}else if(age.contains("Day")){
									String age2[]= age.split("Day");
									age5=Integer.parseInt(age2[0].trim());%>
									<td><%=age5+"D"%></td>
							<%	}else{%>
									<td></td>
							<%	}
							}else{%>
										<td></td>
								<%	}if(obj.length>3 && obj[3]!=null){%>
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										<td><%=sdf1.format(obj[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										<td><%=sdf1.format(obj[5])%></td>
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
										<td><%=obj[8].toString()%></td>
								<%	}else{%>
										<td></td>
								
								<%	}if(obj.length>10 && obj[10]!=null){%>
										<td><%=obj[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
										
							</tr>
				<% 		}%>
				<%  } %>
					</tbody>
					</table>
					<table id="monthlyMortalityListTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Patient Id</th>
							<th>Patient Name</th>
							<th>Age</th>
							<th>Gender</th>
							<th>DOA</th>
							<th>DOD</th>
							<th>Physician</th>
							<th>Cause of Death</th>
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("monthlyMortalityList") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
							<%	}if(obj.length>2 && obj[2]!=null){
								 System.out.println("date:"+sdf2.format((Date)obj[2]));
								String age	=	util.convertDatetoAge(sdf2.format((Date)obj[2]));
								int age3=0;
								int age4=0;
								int age5=0;
								if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());%>
										<td><%=age3+"Y"%></td>
								<% 	}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());%>
										<td><%=age3+"Y"%></td>
								<%  }else if(age.contains("Mons")){
									String age2[]= age.split("Mons");
									age4=Integer.parseInt(age2[0].trim());%>
									<td><%=age4+"M"%></td>
									
								<%	}else if(age.contains("Mon")){
									String age2[]= age.split("Mon");
									age4=Integer.parseInt(age2[0].trim());%>
									<td><%=age4+"M"%></td>
								<%	}else if(age.contains("Days")){
									String age2[]= age.split("Days");
									age5=Integer.parseInt(age2[0].trim());%>
									<td><%=age5+"D"%></td>
								<%	}else if(age.contains("Day")){
									String age2[]= age.split("Day");
									age5=Integer.parseInt(age2[0].trim());%>
									<td><%=age5+"D"%></td>
								<%	}else{%>
									<td></td>
								<%	}
									}else{%>
										<td></td>
								<%	}if(obj.length>3 && obj[3]!=null){%>
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										<td><%=sdf1.format(obj[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										<td><%=sdf1.format(obj[5])%></td>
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
								<%	}%>
							</tr>
				<% 			}%>
					<%	} %>
					</tbody>
				</table>
				<table id="physicianListTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Physician</th>
							<th>Male</th>
							<th>Female</th>
							<th>Total</th>
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("physicianwiseMortalityList") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
										
								</tr>
				<% 			}%>
				<%		} %>
					    </tbody>
					</table>
					<table id="monthlyMortalityStatsTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Month</th>
							<th>Male</th>
							<th>Female</th>
							<th>Total</th>
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("monthlyMortalityStats") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
										
							</tr>
					<% 		}%>
					<%	} %>
					</tbody> 
				</table>
				<table id="agewiseMortalityListTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Age Range</th>
							<th>Male</th>
							<th>Female</th>
							<th>Total</th>
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("agewiseMortalityList") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
										
							</tr>
					<% 		}%>
					<%	} %>
					</tbody>
				</table>
				<table id="medicalRecordsReportTbl" class="display" style="display:none;text-align:center;">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Patient Id</th>
							<th>Patient Name</th>
							<th>Episode Id</th>
							<th>Admitting Doc</th>
							<th>Attending Doc</th>
							<th>DOA</th>
							<th>DOD</th>
							<th>Clinical Note</th>
							<th>Nursing Notes</th>
							<th>Gen. Date</th>
						</tr>
					</thead>
					<tbody>
					<% 	if(!reportCategory.equals("") && reportCategory.equals("medicalRecordsReport") && list!=null && list.size()>0){ 
							for(int i = 0; i < listSize; i++){
								Object[] obj	=	(Object[])list.get(i);%>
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
										<td><%=obj[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>4 && obj[4]!=null){%>
										<td><%=obj[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>5 && obj[5]!=null){%>
										<td><%=sdf1.format((Date)obj[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>6 && obj[6]!=null){%>
										<td><%=sdf1.format((Date)obj[6])%></td>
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
								<%	}if(obj.length>9 && obj[9]!=null){%>
										<td><%=sdf1.format((Date)obj[9])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								</tr>
			<% 				}%>
					<%	} %>
					</tbody>
				</table>
			<%	if(list!=null && list.size()>0){
					list.clear();
				}%>
			</form>		
		</div>
	</div>				
</body>
					