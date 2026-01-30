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
   String empName="";
   if(user.getEmpDetailsTbl().getFirstName()!=null && !user.getEmpDetailsTbl().getFirstName().equals("")){
	   empName = user.getEmpDetailsTbl().getFirstName();
   }
   if(user.getEmpDetailsTbl().getMiddleName()!=null && !user.getEmpDetailsTbl().getMiddleName().equals("")){
	   empName = empName+" "+user.getEmpDetailsTbl().getMiddleName();
   }
   if(user.getEmpDetailsTbl().getLastName()!=null && !user.getEmpDetailsTbl().getLastName().equals("")){
	   empName = empName+" "+user.getEmpDetailsTbl().getLastName();
   }
   Date disDate=null;%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<!DOCTYPE html>
	<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    <script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
	<script type="text/javascript" src="webcam_files/jquery.js"></script>
	<script type="text/javascript" src="webcam_files/prettify.js"></script>
	<script src="webcam_files/default.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script src="js/descOTajax.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/dynamicNote.js"></script>
	<script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	<script>
	function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}	
	function loadValues() {
		//alert("hi");
		
		
	 	<%SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
		if(request.getAttribute("episodeBean") != null && !request.getAttribute("episodeBean").equals("")) {
				epForm = (EpisodeDetailsTbl)request.getAttribute("episodeBean");
				String patFullName = "";
				String age="";
				String doctorName="";
				if(epForm.getPatientDetailsTbl()!=null) { %>
				//alert("id"+'<%=epForm.getPatientDetailsTbl().getPatientId()%>');
					document.getElementById("patId").innerHTML				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%	if(epForm.getPatientDetailsTbl().getMasterTitleTbl()!=null){
				patFullName = epForm.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(epForm.getPatientDetailsTbl().getFirstName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getFirstName();
			}
			if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getMiddleName();
			}
			if(epForm.getPatientDetailsTbl().getLastName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
			}%>
			//alert("name"+'<%=patFullName%>');
			document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
			document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
			document.getElementById("episodeId").value				=	'<%=epForm.getEpisodeId()%>';
		<%	if(epForm.getPatientDetailsTbl().getDob() != null) {
				//dob				=	sdf1.format(form.getDob());
				age				=	util.convertDatetoAgeForIDCard(sdf.format(epForm.getPatientDetailsTbl().getDob()));
			}%>
			document.getElementById("years").innerHTML		=	'<%=age%>';
			document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%	if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
				alert("bloodGroup"+'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>');
				document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';


		<%	}}if(epForm.getMasterDepartmentTbl()!=null){%>
			//alert("Speciality"+'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>');
			document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';	
		
		<%}	if(epForm.getEmpDetailsTbl()!=null){
				doctorName=util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
				document.getElementById("doctor").innerHTML			=	'<%=doctorName%>';
		<%	}if(request.getAttribute("serviceRenderId") != null && !request.getAttribute("serviceRenderId").equals("")) { %>
				document.getElementById('serviceRenderId').value='<%=request.getAttribute("serviceRenderId").toString()%>';
				//alert("serviceRenderId"+document.getElementById('serviceRenderId').innerHTML);
	<%	 	}	
	     } %>

	}


		
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiotheraphy Fraction Details', 
						message:  '<%=status1%>', 
						timeout:   2000 
					});
		<%		}%>
				<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>	
						$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br></h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										window.opener.gridRefreshOpd();
										window.close();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									window.opener.gridRefreshOpd();
									window.close();
									$(this).remove();
								}
							});
			  <%} %>
				loadValues();
				 $('#cancelDate').datepicker({ 
						minDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
				
			});

			function validateInput(input){
				 const regex =/^[a-zA-Z. ]*$/;
				 if(!regex.test(input.value)){
					 input.value = input.value.slice(0,-1);
				 }
			 }
			
	</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper1">
            <form id="saveForm" name="saveForm" action="endoscopyWorkListAction.do" method="post">
				<table width="100%" border="1">
					<tr width="100%">
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
													<td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" name="patName"></label></strong></td>
													<td width="10%" align="left">Patient ID</td>
													<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" name="patId"></label></strong></a></td>
													<td width="10%" align="left">Encounter ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" name="visit" ></label></strong></td>
													<td rowspan="3" align="left"><div><input style="display:none" type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
													<td align="left">Age</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
													<td align="left">Gender </td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
													<td align="left">Blood Group</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" name="bloodGroup"></label></strong></td>
													<td align="left"></td>
									</tr>
									<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" name="speciality"></label></strong></td>
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
													

									</tr>
									
								</table>
							</div>
						</td>
					</tr>
					<tr width="100%">
						<td>
							<table>
								<tr>
									<td>
										<div style="" id="titletxt">
											<h3>Cancel Endoscopy Services</h3>    
										</div>
									</td>
								</tr>
							
									
									<tr>
										<td align="right" >Cancel By Whom<span class="mandatory">*</span></td>
										<td><input type="text" id="cancelBywhom" name="cancelBywhom"  value="<%=empName%>" class="input_field_medium validate[required]" maxlength="40" oninput="validateInput(this)" /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right">Cancel Date <span class="mandatory">*</span></td>
										<td><input type="text" name="cancelDate" id="cancelDate" placeholder="DD/MM/YYYY" size="7" class="input_field_medium validate[optional, text-input datepicker]" readOnly></td>
										<td></td>
										<td></td>
									</tr>		
									<tr>
										<td  width="25%" align="right">Authorized By <span class="mandatory">*</span></td>
										<td><input type="text" id="authorizedBy" name="authorizedBy"  class="input_field_medium validate[required]" maxlength="40" oninput="validateInput(this)" /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
									</tr>
								 	<tr>
										<td  width="25%" align="right">Remarks <span class="mandatory">*</span></td>
										<td><textarea id="remarks" name="remarks" cols="17" rows="3" class="input_field_medium validate[required]"></textarea></td>
										<td></td>
										<td></td>

									</tr>
									
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td width="75%"align="right">
												
											<input type="hidden" name="patientId" id="patientId">
											<input type="hidden" name="episodeId" id="episodeId">
											<input type="hidden" name="serviceRenderId" id="serviceRenderId">
											<input type="submit" name="cancel" id="cancel" value="Submit" onClick="set('cancelEndoscopyService');" >
											<input type="hidden" name="status" id="status" value="Unscreened">
											<input type="hidden" name="dispatch" id="dispatch">
											
											
										</td>
									</tr>
							</table>
						</td>
					</tr>
				</table>
			</form>
        </div>		
	</body>