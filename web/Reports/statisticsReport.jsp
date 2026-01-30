<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	
	Date date				=	new Date();
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	String reportCategory	= "";
	if(request.getAttribute("reportCategoryList")!=null){
		list	=	(ArrayList)request.getAttribute("reportCategoryList");
	}
	
	HttpSession	session1	=	request.getSession(false);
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
			String departmentName 		= null;
    		String patientCategory 	= null;
    		String patientSource 	= null;
    		String patientType 		= null;
    		String episodeType		= null;
    		String nursingStationDesc 		= null;
    		String doctorName 		= null;
    		String payer		= null;
    		String rateTypeDesc 		= null;
		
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
			if(request.getAttribute("deptId")!=null && !request.getAttribute("deptId").equals("")){
				departmentName		=	(String)request.getAttribute("deptId");%>
			document.getElementById('departmentName').value='<%=request.getAttribute("deptId")%>';
		<%	}
			if(request.getAttribute("customerSpCode")!=null && !request.getAttribute("customerSpCode").equals("")){
				payer				=	(String)request.getAttribute("customerSpCode");%>
			document.getElementById('payer').value='<%=request.getAttribute("customerSpCode")%>';
		<%	}
			if(request.getAttribute("patientCategoryId")!=null && !request.getAttribute("patientCategoryId").equals("")){
				patientCategory		=	(String)request.getAttribute("patientCategoryId");%>
			document.getElementById('patientCategory').value='<%=request.getAttribute("patientCategoryId")%>';
		<%	}
			if(request.getAttribute("patientSourceId")!=null && !request.getAttribute("patientSourceId").equals("")){
				patientSource		=	(String)request.getAttribute("patientSourceId");%>
			document.getElementById('patientSource').value='<%=request.getAttribute("patientSourceId")%>';
		<%	}
			if(request.getAttribute("episodeType")!=null && !request.getAttribute("episodeType").equals("")){
				episodeType			=	(String)request.getAttribute("episodeType");%>
			document.getElementById('episodeType').value='<%=request.getAttribute("episodeType")%>';
		<%	}
			if(request.getAttribute("employeeId")!=null && !request.getAttribute("employeeId").equals("")){
				doctorName			=	(String)request.getAttribute("employeeId");%>
			document.getElementById('doctorName').value='<%=request.getAttribute("employeeId")%>';
		<%	}
			if(request.getAttribute("nursingStationId")!=null && !request.getAttribute("nursingStationId").equals("")){
				nursingStationDesc	=	(String)request.getAttribute("nursingStationId");%>
			document.getElementById('nursingStationDesc').value='<%=request.getAttribute("nursingStationId")%>';
		<%	}
			if(request.getAttribute("rateTypeId")!=null && !request.getAttribute("rateTypeId").equals("")){
				rateTypeDesc		=	(String)request.getAttribute("rateTypeId");%>
			document.getElementById('rateTypeDesc').value='<%=request.getAttribute("rateTypeId")%>';
		<%	}
			if(request.getAttribute("patientTypeId")!=null && !request.getAttribute("patientTypeId").equals("")){
				patientType			=	(String)request.getAttribute("patientTypeId");%>
			document.getElementById('patientType').value='<%=request.getAttribute("patientTypeId")%>';
			
		<%	}
			if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
				reportCategory	=	(String)request.getAttribute("reportCategory");%>
				$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
				onReportCategorySelected('<%=reportCategory%>','<%=sdf1.format(fromDate)%>','<%=sdf1.format(toDate)%>');
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("administrativeReport")){
				String rprttxt = "Administrative Report   from    "+sdf1.format(fromDate)   +"   "+"   to  "+     sdf1.format(toDate);%>
				administrativeReport();
				document.getElementById('administrativeReportTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
					
		<%	}
			if(!reportCategory.equals("") && reportCategory.equals("clinical")){
				String rprttxt = "Clinical  from "+sdf1.format(fromDate)+"    to    "+sdf1.format(toDate);%>
				clinical();
				document.getElementById('clinicalTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML='<%=rprttxt%>';
					
		<%	}%>
		$("#administrativeReportTbl th").css("font-size","9px");
		$("#clinicalTbl th").css("font-size","9px");
});
	function administrativeReport(){
		str = 'Administrative Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#administrativeReportTbl','<%=userName%>');
			});
				$("#administrativeReportTbl").dataTable( {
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
							"aLengthMenu": [[25, 50, 75, -1], [25, 50, 75, "All"]],
							"iDisplayLength": 25,
							"bDestroy": true,
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							
							"aoColumns": [	{	"sName":""},
											{  "sName": "Parameters" },
											{  "sName": "Values" }
											
										]	
							
				});
			}
	
function clinical(){
		str = 'Clinical';
			$("#pdf").live('click',function()
			{
				generatePDF(false, str + ' ', 'From : '
						+ document.getElementById('frDate').value + '  To : '
						+ document.getElementById('tDate').value,'#clinicalTbl','<%=userName%>');
			});
				$("#clinicalTbl").dataTable({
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
							"aLengthMenu": [[25, 50, 75, -1], [25, 50, 75, "All"]],
							"iDisplayLength": 25,
							"bDestroy": true,
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{	"sName":""},
											{  "sName": "Parameters" },
											{  "sName": "Values" }
										]	
							
				});
			}
		function getDoctorListForDept(ccName,deptId) {
			fieldName 			= 	ccName;
			var dept			=	deptId;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url        	=   "ajaxAction.do?dispatch=getDoctorListForDept&deptID="+dept;
				xmlHttp.onreadystatechange	=	stateChangedDoc;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { border: 'none',
										padding: '10px',
										backgroundColor: '#000',
										'-webkit-border-radius': '10px',
										'-moz-border-radius': '10px',
										opacity: .5,
										color: '#fff'
									} });
			}
		}
		
		function stateChangedDoc() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {				
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
					jQuery.unblockUI();
				}else{
					//alert('Rostering Not Done For Doctor');
					jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Statistics Report', 
				            message:  'Doctors Not Available For This Speciality', 
				            timeout:   3000 
				        });
				}
				//jQuery.unblockUI();
			}
		}
	/*function onReportCategorySelected(category) {
		if(category == "clinical"){
			document.getElementById('roomtypeidtd').style.display	=	"none"; 
			document.getElementById('roomtypetd').style.display		=	"none"; 
			//document.getElementById('servicesidtd').style.display	=	"table"; 
			//document.getElementById('servicestd').style.display		=	"table"; 
		}else if(category == "administrativeReport"){
			document.getElementById('roomtypeidtd').style.display	=	"table-cell"; 
			document.getElementById('roomtypetd').style.display		=	"table-cell"; 
		}else{
			document.getElementById('roomtypeidtd').style.display	=	"none"; 
			document.getElementById('roomtypetd').style.display		=	"none"; 
		}
	}
	*/
	function onReportCategorySelected(category,fromDate,toDate) {
		if(category == "administrativeReport"){
				var rprttxt = "Administrative Report   from    "+fromDate   +"   "+"   to  "+    toDate;
				administrativeReport();
				document.getElementById('administrativeReportTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML=rprttxt;
		}else if(category == "clinical"){
			var rprttxt = "Clinical Report   from    "+fromDate   +"   "+"   to  "+    toDate;
				clinical();
				document.getElementById('clinicalTbl').style.display	=	"table";
				document.getElementById("rprtText").innerHTML=rprttxt;
		}
	}
	
	
		</script>
	</head>
		</head>
<body>
	<div id="content">            
		<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Master Statistics Report</h3>    
				</div>
	<form id="searchForm" name="searchForm" action="statisticsReportAction.do" method="post" >		
					<table>
						<tr>
							<td>Report Category<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" >	
									<option value="">Select</option>
									<option value="administrativeReport">Administrative </option>
									<option value="clinical">Clinical </option>
									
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
						<tr>
							<td>Department</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="deptId" name="deptId" class="input_field_medium" onchange="getDoctorListForDept('employeeId',this.value)">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getDepartmentListByCondition();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td>Patient Category</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="patientCategoryId" name="patientCategoryId" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientCategoryList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td>Patient Source</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="patientSourceId" name="patientSourceId" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientSourceList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							
							<td>Episode Type</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="episodeType" name="episodeType" class="input_field_medium" >
									<option value="">Select</option>
									<option value="opd">OPD</option>
									<option value="ipd">IPD</option>
									<option value="healthcheck">Health Check</option>
									<option value="emergency">Emergency</option>
									<option value="daycare">Day Care</option>
				<!--% 					try {
										Hashtable ht		= 	util.getEpisodeType();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
											<option value=</option>					 
				<!--%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%-->
								</select>
							</td>
						</tr>
						<tr>
						<td>Patient Type</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="patientTypeId" name="patientTypeId" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						
							<td>Location</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="nursingStationId" name="nursingStationId" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getNursingStationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td>Doctor Name</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="employeeId" name="employeeId" class="input_field_medium" >
									
								</select>
							</td>
							<td>Payer Name</td>
							<td><select style="background-color: #ECF6C3;width:120px;" id="customerSpCode" name="customerSpCode" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getAllCustomerList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id				=	null; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td id="roomtypetd">Room Type</td>
							<td id="roomtypeidtd"><select style="background-color: #ECF6C3;width:120px;" id="rateTypeId" name="rateTypeId" class="input_field_medium" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							
						</tr>
						
						
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('statisticsReport')" />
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
					<table id="administrativeReportTbl" class="display" style="display:none;text-align:center;">
						<thead>
							<tr>
								<th></th>
								<th>Parameters</th>
								<th>Values</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("administrativeReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
											<td></td>
											<%	if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}%>
										</tr>
							<% 		}%>
							<%	} %>
					    </tbody>
					</table>
					<table id="clinicalTbl" class="display" style="display:none;text-align:center;">
						<thead>
							<tr>
								<th></th>
								<th>Parameters </th>
								<th>Values</th>									
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("clinical") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
										<td></td>
										<%	
										if(obj.length>0 && obj[0]!=null){%>
												<td><%=obj[0].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
												
									</tr>
					<% 		}%>
					  <%} %>
					  </tbody>
					</table>
					
	</form>
		</div>
	</div>
		
</body>