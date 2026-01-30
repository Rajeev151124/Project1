<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.AllergyDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientMedicationVO" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ClinicalMenusUserAssgnTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   Date disDate=null;%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<!DOCTYPE html>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/> <link type="text/css" rel="stylesheet" href="css/style.css"/><link type="text/css" rel="stylesheet" href="css/mainstyle.css"/><link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/><link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/><link rel="stylesheet" type="text/css" href="css/jquery-ui.css"><link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/> <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/><link type="text/css" rel="stylesheet" href="grid/media/dataTables/TableTools.css"/><link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/><link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css"><link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css"><link rel="stylesheet" type="text/css" href="css/clinicalRecordDashBoard.css"><script src="autocompleteManager/cgslJquery.js"></script> 
	<script src="autocompleteManager/jquery-ui.js"></script><script src="js/jquery.ui.timepicker.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script><script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script><script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script><script type="text/javascript" src="grid/scripts/TableTools.js"></script><script type="text/javascript" src="grid/scripts/ZeroClipboard.js"></script><script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script><script type="text/javascript" src="webcam_files/jquery.js"></script><script type="text/javascript" src="webcam_files/prettify.js"></script><script src="webcam_files/default.js"></script><script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script><script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script><script type="text/javascript" src="js/jquery.blockUI.js"></script><script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script><script language="javaScript" type="text/javascript" src="js/ajax.js"></script><script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script><script src="js/descOTajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script><link href="css/tab.webfx.css " type="text/css" rel="stylesheet"><script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script><script language="javaScript" type="text/javascript" src="js/dynamicNote.js"></script><script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script><script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script><script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	<script language="javaScript" type="text/javascript" src="http://code.highcharts.com/highcharts.js"></script><script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>
		<style>
			fieldset.step {
		  border: none;
		  padding: 0;
		  margin: 0;
		}

		fieldset.step legend {
		  font-weight: bold;
		  padding: 0 5px;
		}
</style>
	
<script>
	$(document).ready(function() {
		refferalSearch();
		<%		if(request.getAttribute("epsBean") != null) {
			  
				String category         =   "";	
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("epsBean");
			if(request.getAttribute("patientCategory")!= null && !request.getAttribute("patientCategory").equals("")){
					category = request.getAttribute("patientCategory").toString();%>
					document.getElementById("payrCategory").innerHTML       =   '<%=category%>';
			<%	}				
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getPatientId()!=null){	
				%>
					document.getElementById("patientId").value	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patId").innerHTML	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					
			<%	}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null ){%>	
					document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
					//document.getElementById("patientName").value		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
			<%	}
				if(epForm!=null && epForm.getEpisodeId()!=null){%>
					document.getElementById('visit').innerHTML	=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeId").value		=	'<%=epForm.getEpisodeId()%>';
					
			<%	}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
					String completeAge = util.convertDatetoAge(sdfDate2.format(epForm.getPatientDetailsTbl().getDob()));
					String yearsAge = "";
					String[] splited = completeAge.split("\\s+");
					if(splited.length>=2){
						yearsAge = splited[0]+" "+splited[1];
					}else {
						yearsAge = "0 Years";
					}%>		
					document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
			<%	}	
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
					String gender	=	epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					%>						
					document.getElementById("gender").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					<%			if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){%>
						//document.getElementById("femalePatientForBBRow").style.display="table-row";
				<%}%>
			<%	}if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMaritalStatus()!=null){%>
					//document.getElementById("maritalStatus").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMaritalStatus()%>';
			<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}%>	
				<% if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>	
		<%	if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
						$("select[name='bloodGroupType'] option[value='<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
		<%			}else{  %>
						$("select[name='bloodGroupType'] option[value='']").attr("disabled", false);
		<%			}	%>	
		 <% if(epForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
					//	document.getElementById("admDate").innerHTML				=	'<%=upSdf.format(epForm.getGeneratedTime())%>';
						document.getElementById("admissionDateTime").value		=	'<%=sdfvt.format(epForm.getGeneratedTime())%>';
			<%			}	%>	
				<% if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl().getMasterTitleTbl()!=null && epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						doctorName = epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(epForm.getEmpDetailsTbl().getFirstName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getFirstName();
					}
					if(epForm.getEmpDetailsTbl().getMiddleName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getMiddleName();
					}
					if(epForm.getEmpDetailsTbl().getLastName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getLastName();
					 }%>			 
				document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
				<%}%>
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
					//	getPreviousDayOrders();
						//getPatPaymentInfo();
					<%	if(epForm.getFinanceDischargeDate()!= null) {
							disDate = epForm.getFinanceDischargeDate();%>
					<%	}if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("medDischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
							document.getElementById("medDischargeDateTime").value	=	'<%=sdfvt.format(epForm.getMedDischargeDate())%>';
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
							document.getElementById("dischargeDateTime").value	=	'<%=sdfvt.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					} 
				<%	}
				if(epForm.getTatId()!=null){%>
					document.getElementById("tatId").value				=	'<%=epForm.getTatId()%>';	
			<%	} 
				%>
			<% String bedDetails	=	util.getBedDetailsForDietitianWL(epForm.getPatientDetailsTbl().getPatientId(), epForm.getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("bedNameView").innerHTML			=	temp[0];
										document.getElementById("nursingStationView").innerHTML	=	temp[1];
								<%	}%>
				document.getElementById("episodeType").value	=	'<%=epForm.getEpisodeType()%>';
		
			<%	if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
				String empTypeId1	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
				if(empTypeId1.equals("1086") || empTypeId1.equals("1106") || empTypeId1.equals("1001")){
					String loginDocName = 	"";
					if(user.getEmpDetailsTbl().getMasterTitleTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						loginDocName 	= 	user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}if(user.getEmpDetailsTbl().getFirstName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getFirstName();
					}if(user.getEmpDetailsTbl().getMiddleName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getMiddleName();
					}if(user.getEmpDetailsTbl().getLastName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getLastName();
						
					}	%>
			<%	}	%>
			<%  }
			
			    if(epForm!=null && epForm.getMasterMedicalDisciplineTbl()!=null){		%>  
				   $("select[name='fromMedicalDiscipline'] option[value='<%=epForm.getMasterMedicalDisciplineTbl().getMedicalDisciplineId()%>']").attr("selected", true);
			  <%}
				if(epForm!=null && epForm.getMasterDepartmentTbl()!=null){		%>  
				   $("select[name='fromSpecialityName'] option[value='<%=epForm.getMasterDepartmentTbl().getDeptId()%>']").attr("selected", true);
			  <%}
			    if(epForm!=null && epForm.getEmpDetailsTbl()!=null){		%>  
					$("select[name='fromDoctorName'] option[value='<%=epForm.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected", true);
			  <%}%>
				<%}%>
				
	});
        	function getDeptListForCrossReferral(val){
				document.getElementById('fromSpecialityName').value="";
				document.getElementById('fromDoctorName').value="";
				getDepartmentListFromMedicalDiscipline(val,'fromSpecialityName');
			}
			function changeDepartmentSelectionForCrossRefferal(val){
				getMasterTableIdsAndNamesForDeptAndMedDescId(val,'fromDoctorName');
				//getMasterTableIdsAndNamesForDeptAndMedDescIdForFromCrossReferral(val,'fromDoctorName');
			}
			function getMasterTableIdsAndNamesForDeptAndMedDescId(str,serId)	{
				console.log("---------episodeajax------");
				var disId	  		=	str;
				fieldName	 		= 	serId;
				var medicalDisciplineId	=	document.getElementById('fromMedicalDiscipline').value;
				xmlHttp				=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url1        =   "ajaxAction.do?dispatch=getMasterTableIdsAndNamesForDeptAndMedDescId&id="+disId+"&medicalDisciplineId="+medicalDisciplineId;
					xmlHttp.onreadystatechange	=	stateChanged;
					xmlHttp.open("GET",url1,true);
					xmlHttp.send(null);
					jQuery.blockUI({ css: { 
						border: 'none', 
						padding: '10px', 
						backgroundColor: '#000', 
						'-webkit-border-radius': '10px', 
						'-moz-border-radius': '10px', 
						opacity: .5, 
						color: '#fff'
					} });
				}
			}
			function getDeptListForToCrossReferral(val){
				document.getElementById('toSpecialityName').value="";
				document.getElementById('toDoctorName').value="";
				getDepartmentListFromMedicalDiscipline(val,'toSpecialityName');
			}
			function printPatientDetails() {
			var queryString 	= 	"";	 
			var pid				= 	document.getElementById("patientId").value;	 
			queryString 		= 	queryString +"patientId="+pid+"&";   
			MM_openBrWindow('patientInfoForClinical.jsp?'+queryString,'','width=750,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function MM_openBrWindow(theURL,winName,features) { 	
			targetWin 			= 	window.open(theURL,winName,features);
			if(targetWin != null ) {
				targetWin.focus();
			}	
		}
		                    $('#fromSpecialityBtn').live('click', function (event) {
								document.getElementById('fromSpecialityName').value="";
								document.getElementById('fromSpecialityName').readOnly=false;
								document.getElementById('fromDoctorName').value="";
								document.getElementById('fromDoctorName').readOnly=false;
							//	$( "#fromDoctorName" ).attr( "disabled",true);
							});
							$('#fromDoctorBtn').live('click', function (event) {
								document.getElementById('fromDoctorName').value="";
								document.getElementById('fromDoctorName').readOnly=false;
							});
							$('#fromMedicalDisciplineBtn').live('click', function (event) {
								document.getElementById('fromMedicalDiscipline').value="";
								document.getElementById('fromSpecialityName').value="";
								document.getElementById('fromDoctorName').value="";
								document.getElementById('fromMedicalDiscipline').readOnly=false;
								document.getElementById('fromDoctorName').readOnly=false;
								document.getElementById('fromSpecialityName').readOnly=false;
								//$( "#toDoctorName" ).attr( "disabled",true);
							});
							$('#toMedicalDisciplineBtn').live('click', function (event) {
								document.getElementById('toMedicalDiscipline').value="";
								document.getElementById('toSpecialityName').value="";
								document.getElementById('toDoctorName').value="";
								document.getElementById('toMedicalDiscipline').readOnly=false;
								document.getElementById('toDoctorName').readOnly=false;
								document.getElementById('toSpecialityName').readOnly=false;
								//$( "#toDoctorName" ).attr( "disabled",true);
							});
							$('#toSpecialityBtn').live('click', function (event) {
								document.getElementById('toSpecialityName').value="";
								document.getElementById('toSpecialityName').readOnly=false;
								document.getElementById('toDoctorName').value="";
								document.getElementById('toDoctorName').readOnly=false;
								//$( "#toDoctorName" ).attr( "disabled",true);
							});
							$('#toDoctorBtn').live('click', function (event) {
								document.getElementById('toDoctorName').value="";
								document.getElementById('toDoctorName').readOnly=false;
							});
			<%
	String patId=request.getParameter("patientId");
	String tatId=request.getParameter("tatId");%>
			function changeDepartmentSelectionForToCrossRefferal(val){
				getMasterTableIdsAndNamesForDeptAndMedDescId1(val,'toDoctorName');
				//getMasterTableIdsAndNamesForDeptAndMedDescIdForToCrossReferral(val,'toDoctorName');
			}
			function getMasterTableIdsAndNamesForDeptAndMedDescId1(str,serId)	{
				console.log("---------episodeajax------");
				var disId	  		=	str;
				fieldName	 		= 	serId;
				var medicalDisciplineId	=	document.getElementById('toMedicalDiscipline').value;
				xmlHttp				=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url1        =   "ajaxAction.do?dispatch=getMasterTableIdsAndNamesForDeptAndMedDescId&id="+disId+"&medicalDisciplineId="+medicalDisciplineId;
					xmlHttp.onreadystatechange	=	stateChanged;
					xmlHttp.open("GET",url1,true);
					xmlHttp.send(null);
					jQuery.blockUI({ css: { 
						border: 'none', 
						padding: '10px', 
						backgroundColor: '#000', 
						'-webkit-border-radius': '10px', 
						'-moz-border-radius': '10px', 
						opacity: .5, 
						color: '#fff'
					} });
				}
			}
			function stateChanged() { 
				if (xmlHttp.readyState == 4) { 
					var combo			=	document.getElementById(fieldName);
					combo.options.length=	0;
					var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
					if(results.childNodes[0] != null) {
						var items		=	results.childNodes[0].nodeValue.split(",");
						var count		=	items.length;
						var i			=	0;
						var j			=	1;
						//combo.options[0]= 	new Option('');
						combo.options[0] 	= 	new Option('Select','Select');
						while(i<count) {
							var options	=	items[i];
							//	combo.options[i]=new Option(items[i]);
							var m 		= 	new Option(items[i+1],items[i]);
							combo.options[j]=	m;
							if(stateValue != "" && stateValue == items[i+1]) {
								combo.options[j].selected 	= 	true;
							}
							i 			= 	i + 2;
							j 			= 	j + 1;
						}
					}
					jQuery.unblockUI();	
				}
			}
							$('#referralSave').live('click', function (event) {
								var flag = $("#refferalSaveForm").validationEngine('validate');
								if(flag){
									var consDocFeeVal ="";
									if(document.getElementById("consDocFee").checked){
										consDocFeeVal = "1";
									}
										var toMedicalDiscipline = document.getElementById('toMedicalDiscipline').value;
										var toSpecialityName = document.getElementById('toSpecialityName').value;
										var toDoctorName = document.getElementById('toDoctorName').value;
										var fromMedicalDiscipline = document.getElementById('fromMedicalDiscipline').value;
										var fromSpecialityName = document.getElementById('fromSpecialityName').value;
										var fromDoctorName = document.getElementById('fromDoctorName').value;

										// Validation
										if (toMedicalDiscipline === "" || toMedicalDiscipline === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Medical Discipline',
												timeout: 2000
											});
										} else if (toSpecialityName === "" || toSpecialityName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Speciality',
												timeout: 2000
											});
										} else if (toDoctorName === "" || toDoctorName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Doctor',
												timeout: 2000
											});
										} else if (fromMedicalDiscipline === "" || fromMedicalDiscipline === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Medical Discipline',
												timeout: 2000
											});
										} else if (fromSpecialityName === "" || fromSpecialityName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Medical Speciality',
												timeout: 2000
											});
										} else if (fromDoctorName === "" || fromDoctorName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Doctor',
												timeout: 2000
											});
										} else {
											document.getElementById("referralSave").disabled = true;

											var patId = document.getElementById('patientId').value;
											var epdId = document.getElementById('episodeId').value;
											var tatId = '<%=tatId%>';
											var epdType = document.getElementById('episodeType').value;

											var jqxhr = $.post(
												"clinicalRecordAjaxAction.do?dispatch=saveReferralsData&patientId=" + patId + "&episodeId=" + epdId + "&episodeType=" + epdType + "&tatId=" + tatId + "&patientName=" + document.getElementById("patName").innerHTML + "&primarySpeciality=" + document.getElementById("speciality").innerHTML + "&consltDocFee=" + consDocFeeVal,
												$("#refferalSaveForm").serialize(),
												{
													type: "data",
													success: function (data) { }
												}
											).done(function (responseText) {
												$('#refferalSaveForm')[0].reset();
												refferalSearch();
												getReferralData();
												$.blockUI({
													theme: true,
													title: 'Referral Save',
													message: responseText,
													timeout: 2000
												});
												document.getElementById("referralSave").disabled = false;
											});
										}
									}
									
								});
	
								var reffTable;
							function refferalSearch(){
								var reffTable1 = $("#referralDetails").dataTable();
								reffTable1.fnDestroy();
								reffTable	=	$("#referralDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchRefferals&patientId="+'<%=patId%>',
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": false,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
										
									}],
									"fnInitComplete"  : function () {$('#check_all_ref').click( function() {$('input', reffTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								reffTable.fnSetColumnVis( 7, false,false );
								reffTable.fnSetColumnVis( 8, false,false );
								reffTable.fnSetColumnVis( 9, false,false );
								reffTable.fnSetColumnVis( 10, false,false );
								reffTable.fnSetColumnVis( 11, false,false );
							}
</script>
</head>
<div>
				<table width="100%">
					<tr><td height="10%" valign="top">
						<input type="hidden" name="patientId" id="patientId"/>
						<input type="hidden" id="episodeId" name="episodeId"/>
						<input type="hidden" id="tatId" name="tatId"/>
						<input type="hidden" name="encounterStatus" id="encounterStatus" value=""/>
						<input type="hidden" name="encounterDeptId" id="encounterDeptId" value=""/>
						<input type="hidden" id="episodeType" name="episodeType"/>
						<input type="hidden" id="consDoctorId" name="consDoctorId"/>
						<input type="hidden" id="consDoctorName" name="consDoctorName"/>
						<input type="hidden" id="dischargeDateTime" name="dischargeDateTime" value=""/>
						<input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/>
						<input type="hidden" id="admissionDateTime" name="admissionDateTime" value=""/>
						<input type="hidden" id="signOfUser" name="signOfUser" value=""/>
						<input type="hidden" id="signOftime" name="signOftime" value=""/>
						<input type="hidden" id="dispatch" name="dispatch">
						<input type="hidden" id="openingFrom" name="openingFrom" value="Clinical Record">
					
						<td height="10%" valign="top">
						<input type="hidden" id="dispatch" name="dispatch">
						<%	if(epForm!=null && epForm.getEpisodeType()!=null){
						if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc") || epForm.getEpisodeType().equalsIgnoreCase("rtd") || epForm.getEpisodeType().equalsIgnoreCase("tc")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%" align="left">Patient Name</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td><td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Visit ID</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
												</tr>
												<tr>
													<td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Visit Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
												<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" value=""></label></strong></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
			<%			}
					}%>
	<div id="referralSummary">
							<form name="refferalSaveForm" id="refferalSaveForm">
								<div id="container">
									<div id="demo_jui">
										<table id="referralDetails" class="display" width="100%">
											<thead>
												<tr>
													<th width="10%"><input type="checkbox" name="check_all_ref" id="check_all_ref" class="mainchecked"/></th>
													<th>Encounter Id</th><th>From Speciality</th><th>From Doctor</th><th>To Speciality</th>
													<th>To Doctor </th><th>Remarks</th><th>Acknowledgement</th><th>From Speciality Id</th>
													<th>From Doctor Id</th><th>To Speciality Id</th><th>To Doctor Id</th><th>Recorded By</th><th>Recorded Date</th>
												</tr>
											</thead>
											<tbody> </tbody>
										</table>
									</div>
								</div>
								<table border="0" align="center" width="100%">
				<tr>
					<td width="50%" valign="top">
					<table width="100%">
					<tr><td colspan="2" align="center"><fieldset class="step"> <legend>From</legend></fieldset></td></tr>
												 
					<tr>
					 <td align="right">Medical Discipline<span class="mandatory">*</span></td>
							<td>
								<select id="fromMedicalDiscipline" name="fromMedicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptListForCrossReferral(this.value,'fromSpecialityName');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td><td><input style="display:none;" type="button" id="fromMedicalDisciplineBtn" name="fromMedicalDisciplineBtn" value="Clear" /></td></tr><tr>
							<td align="right">Speciality<span class="mandatory">*</span></td>
							<td>
								<select id="fromSpecialityName" name="fromSpecialityName" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelectionForCrossRefferal(this.value,'fromDoctorName');">
									<option value="">Select</option>
				<% 					try {
										
										
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td><td><input style="display:none;" type="button" id="fromSpecialityBtn" name="fromSpecialityBtn" value="Clear" /></td></tr>
						<tr>
							<td align="right">Doctor<span class="mandatory">*</span></td>
							<td>
								<select id="fromDoctorName" name="fromDoctorName" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										Integer doctorId			=	0;
										if(epForm.getEmpDetailsTbl()!= null) {
											doctorId	=	epForm.getEmpDetailsTbl().getEmployeeId().intValue(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == doctorId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td><td><input style="display:none;" type="button" id="fromDoctorBtn" name="fromDoctorBtn" value="Clear" /></td></tr>
							
						
												<tr>
													<td align="right">Referral Notes</td>
													<td ><textarea name="referralRemarks" id="referralRemarks" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
												</tr>
											</table>
										</td>
										<td width="50%" valign="top">
											<table width="100%">
												<tr >
													<td colspan="2" align="center"><fieldset class="step"><legend>To</legend></fieldset></td>
												</tr>
												<tr>
							
							<td align="right">Medical Discipline<span class="mandatory">*</span></td>
							<td>
								<select id="toMedicalDiscipline" name="toMedicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptListForToCrossReferral(this.value,'toSpecialityName');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td><td><input type="button" id="toMedicalDisciplineBtn" name="toMedicalDisciplineBtn" value="Clear" /></td></tr><tr>
							<td align="right">Speciality<span class="mandatory">*</span></td>
							<td>
							<select id="toSpecialityName" name="toSpecialityName" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelectionForToCrossRefferal(this.value,'toDoctorName');">
								<option value="">Select</option> 
				<% 					try {
										
										
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td>
							<td><input type="button" id="toSpecialityBtn" name="toSpecialityBtn" value="Clear" /></td></tr>
						<tr>
							<td align="right">Doctor<span class="mandatory">*</span></td>
							<td>
								<select id="toDoctorName" name="toDoctorName" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										Integer doctorId			=	0;
										if(epForm.getEmpDetailsTbl()!= null) {
											doctorId	=	epForm.getEmpDetailsTbl().getEmployeeId().intValue(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == doctorId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td><td><input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" /></td></tr>
						
					
												<tr id='referralRowID' >
												    <td align="right" style='display:none'  >With Fee(uncheck means no fee)<input type="checkbox" id="consDocFee" name="consDocFee" ></td>
													<td align="center"><input type="button" name="referralSave" id="referralSave" value="Save"/></td>	  
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</form>
						</div>
</html>