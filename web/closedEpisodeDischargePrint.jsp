<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterReviewSystemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ReviewOfSystemsItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExamItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.DischargeHeaderTbl" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="crheadervo" class="com.cgsl.neura.bean.PatientClinicalRecordTbl" scope="page" />
<jsp:useBean id="sch" class="com.cgsl.neura.bean.ShedulingDetailsTbl" scope="page" />
<jsp:useBean id="disHdrForm" class="com.cgsl.neura.bean.DischargeHeaderTbl" scope="page" />
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<%	
	UserProfilesTbl user =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String purpose = "";
	if(request.getAttribute("crheadervo")!=null){
		crheadervo = (PatientClinicalRecordTbl)request.getAttribute("crheadervo");
	}
	 Integer departId =	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
	String patId=request.getParameter("patientId");
	String epdId=request.getParameter("episodeId");
	String epdType=request.getParameter("epdType");
	long consDocId=0;
	String consDocName="";
	String admittingDoctor = "";
	long admittingDocId=0;
	%>
	
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script src="js/descOTajax.js"></script>
	<style>
		#wrapper1 {
			background-color: #FFFFFF;
			border: 2px solid #FFFFFF;
			border-radius: 10px;
			box-shadow: 0 0 3px #AAAAAA;
			height: 100%;
			overflow: scroll;
			width: 100%;
		}
	</style>
	<script>
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight);
		$(document).ready(function(){
		<%		//departId
				String deptArr1	= "1282,1278,1010,1011,1012";//for_Age bifurcation for dept neonates and paediatrics
				String patientId 		=	"";
				String age1				=	"";
				SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd / MM / yyyy");
				String patFullName = "";
				if(request.getAttribute("episodeBean") != null) {
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("episodeBean");	%>
		<%		if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%			if(epForm.getPatientDetailsTbl()!=null){
						patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());
					}%>
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
		<%			if(epForm.getEmpDetailsTblAdmitingDoctor()!=null){
						//admittingDoctor = epForm.getEmpDetailsTblAdmitingDoctor().getFirstName();
						admittingDoctor = util.getDoctorFullName(epForm.getEmpDetailsTblAdmitingDoctor());
						admittingDocId = epForm.getEmpDetailsTblAdmitingDoctor().getEmployeeId();
					}
					if(epForm.getPatientDetailsTbl().getDob() != null) { 
						if(deptArr1.contains(departId.toString())){%>
							document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()))%>';
		<%				}else{
							String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
							String[] splited = str1.split("\\s+");//Split the string by Spaces
							if(splited.length>=2){
								age1	=	splited[0]+" "+splited[1];
							}else {
								age1	=	"0 Yrs";
							}	%>
							document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%				}	
					}if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { %>
						document.getElementById("admittingDoctor").innerHTML		=	'<%=admittingDoctor%>';
		<%			}
					if(epForm.getGeneratedDate()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			
					if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
		<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						//document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
			<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
						document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
						document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
					<%	if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					}
			<%	}%>
				
		<%		if(epForm.getEmpDetailsTbl()!=null){
					consDocId = epForm.getEmpDetailsTbl().getEmployeeId();
					consDocName = util.getDoctorFullName(epForm.getEmpDetailsTbl());
					//consDocName = epForm.getEmpDetailsTbl().getFirstName()+" "+epForm.getEmpDetailsTbl().getLastName();%>
					document.getElementById("doctor").innerHTML				=	'<%=consDocName%>';
					document.getElementById("consDoctorId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>'
					document.getElementById("consDoctorName").value			=	'<%=consDocName%>';
		<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML				=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>
				
		<%	}%>
		<%		if(request.getAttribute("formBean")!=null){
					disHdrForm = (DischargeHeaderTbl)request.getAttribute("formBean");
					purpose = "rePrint";
					if(disHdrForm.getCourseInHospital()!=null){
						String courseInHosp	=	"";
						courseInHosp = disHdrForm.getCourseInHospital().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
						var problem = "<%=courseInHosp%>";
						while(problem.contains('br/>')) {
							problem = problem.replace('<br/>', '\n');
						}
						document.getElementById("courseInHosp").value = problem;
		<%			}
					if(disHdrForm.getMedicationsAndInst()!=null){
						String medNdInst	=	"";
						medNdInst = disHdrForm.getMedicationsAndInst().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
						var problem = "<%=medNdInst%>";
						while(problem.contains('br/>')) {
							problem = problem.replace('<br/>', '\n');
						}
						document.getElementById("medNdInst").value = problem;
		<%			}
					if(disHdrForm.getDischargeAdvice()!=null){
						String dischargeAdvice	=	"";
						dischargeAdvice = disHdrForm.getDischargeAdvice().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
						var problem = "<%=dischargeAdvice%>";
						while(problem.contains('br/>')) {
							problem = problem.replace('<br/>', '\n');
						}
						document.getElementById("dischargeAdvice").value = problem;
		<%			}
					if(disHdrForm.getNextAppointment()!=null){
						String appointment1	=	"";
						appointment1 = disHdrForm.getNextAppointment().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
						var problem = "<%=appointment1%>";
						while(problem.contains('br/>')) {
							problem = problem.replace('<br/>', '\n');
						}
						document.getElementById("appointment").value = problem;
		<%			}
					if(disHdrForm.getEmpDetailsTbl()!=null &&disHdrForm.getEmpDetailsTbl().getEmployeeId()!=null ){	%>
						document.getElementById("practioner").value = '<%=disHdrForm.getEmpDetailsTbl().getEmployeeId()%>';
		<%			}
					if(disHdrForm.getDischargeType()!=null ){	%>
						document.getElementById("dischargeType1").value = '<%=disHdrForm.getDischargeType()%>';
		<%			}
					if(disHdrForm.getDischargeStatus()!=null ){	%>
						document.getElementById("dischargeStatus1").value = '<%=disHdrForm.getDischargeStatus()%>';
		<%			}
					if(disHdrForm.getSurgeonDate()!=null ){	%>
						document.getElementById("date").innerHTML = '<%=disHdrForm.getSurgeonDate()%>';
		<%			}
					if(disHdrForm.getSurgeonName()!=null ){	%>
						document.getElementById("surgeon").innerHTML = '<%=disHdrForm.getSurgeonName()%>';
		<%			}
					if(disHdrForm.getAnaesthetistName()!=null ){	%>
						document.getElementById("anaesthetist").innerHTML = '<%=disHdrForm.getAnaesthetistName()%>';
		<%			}
					if(disHdrForm.getAnaesthesiaType()!=null ){	%>
						document.getElementById("anaesthesiaType").innerHTML = '<%=disHdrForm.getAnaesthesiaType()%>';
		<%			}
					if(disHdrForm.getSurgeryNotes()!=null ){	%>
						document.getElementById("surgeryNotes").innerHTML = '<%=disHdrForm.getSurgeryNotes()%>';
		<%			}
					if(disHdrForm.getProcedureDone()!=null && disHdrForm.getProcedureDone().equalsIgnoreCase("Y") ){	%>
						document.getElementById("procedureDone").innerHTML = 'Done';
		<%			}
				}
					%>
				printPreview();
		});
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		function printPreview(){
			var epdId=document.getElementById('episodeID').value;
			var epdType=document.getElementById('episodeType').value;
			var patId=document.getElementById('patientID').value;
			var purpose = document.getElementById('purpose').value;
			document.getElementById("patNamePP").value=document.getElementById('patName').innerHTML;
			document.getElementById("patGenderPP").value=document.getElementById('gender').innerHTML;
			document.getElementById("patAgePP").value=document.getElementById('years').innerHTML;
			document.getElementById("patAttndDocPP").value=document.getElementById('doctor').innerHTML;
			
			if(document.getElementById("ccTblPPL").value>0){
				$("#ccTblPP tr").remove();
				document.getElementById("ccTblPPL").value=0;
			}if(document.getElementById("presentIllnessTblPPL").value>0){
				$("#presentIllnessTblPP tr").remove();
				document.getElementById("presentIllnessTblPPL").value=0;
			}if(document.getElementById("surgHistTblPPL").value>0){
				$("#surgHistTblPP tr").remove();
				document.getElementById("surgHistTblPPL").value=0;
			}if(document.getElementById("immunizationTblPPL").value>0){
				$("#immunizationTblPP tr").remove();
				document.getElementById("immunizationTblPPL").value=0;
			}if(document.getElementById("famHistTblPPL").value>0){
				$("#famHistTblPP tr").remove();
				document.getElementById("famHistTblPPL").value=0;
			}if(document.getElementById("persHistTblPPL").value>0){
				$("#persHistTblPP tr").remove();
				document.getElementById("persHistTblPPL").value=0;
			}/*if(document.getElementById("coMorbidTblPPL").value>0){
				$("#coMorbidTblPP tr").remove();
				document.getElementById("coMorbidTblPPL").value=0;
			}*/if(document.getElementById("medicationTblPPL").value>0){
				$("#medicationTblPP tr").remove();
				document.getElementById("medicationTblPPL").value=0;
			}if(document.getElementById("occupationalTblPPL").value>0){
				$("#occupationalTblPP tr").remove();
				document.getElementById("occupationalTblPPL").value=0;
			}if(document.getElementById("obstetricTblPPL").value>0){
				$("#obstetricTblPP tr").remove();
				document.getElementById("obstetricTblPPL").value=0;
			}if(document.getElementById("menstrualTblPPL").value>0){
				$("#menstrualTblPP tr").remove();
				document.getElementById("menstrualTblPPL").value=0;
			}if(document.getElementById("birthTblPPL").value>0){
				$("#birthTblPP tr").remove();
				document.getElementById("birthTblPPL").value=0;
			}if(document.getElementById("rosTblPPL").value>0){
				$("#rosTblPP tr").remove();
				document.getElementById("rosTblPPL").value=0;
			}if(document.getElementById("genExamTblPPL").value>0){
				$("#genExamTblPP tr").remove();
				document.getElementById("genExamTblPPL").value=0;
			}if(document.getElementById("finalDiagnosisTblPPL").value>0){
				$("#finalDiagnosisTblPP tr").remove();
				document.getElementById("finalDiagnosisTblPPL").value=0;
			}if(document.getElementById("provDiagnosisTblPPL").value>0){
				$("#provDiagnosisTblPP tr").remove();
				document.getElementById("provDiagnosisTblPPL").value=0;
			}if(document.getElementById("dietTblPPL").value>0){
				$("#dietTblPP tr").remove();
				document.getElementById("dietTblPPL").value=0;
			}if(document.getElementById("drugsTblPPL").value>0){
				$("#drugsTblPP tr").remove();
				document.getElementById("drugsTblPPL").value=0;
			}if(document.getElementById("servicesTblPPL").value>0){
				$("#servicesTblPP tr").remove();
				document.getElementById("servicesTblPPL").value=0;
			}if(document.getElementById("genInstTblPPL").value>0){
				$("#genInstTblPP tr").remove();
				document.getElementById("genInstTblPPL").value=0;
			}if(document.getElementById("procTblPPL").value>0){
				$("#procTblPP tr").remove();
				document.getElementById("procTblPPL").value=0;
			}if(document.getElementById("reffTblPPL").value>0){
				$("#reffTblPP tr").remove();
				document.getElementById("reffTblPPL").value=0;
			}
			
			getChiefComplaintsForPP(epdId,epdType,purpose);
			getPatHistPresentIllnessForPP(epdId,epdType,purpose);
			getPatAllergiesForPP(epdId,epdType,purpose);
			getSurgicalHistoryForPP(epdId,epdType,purpose);
			getImmunizationForPP(epdId,epdType,purpose);
			getFamilyHistoryForPP(epdId,epdType,purpose);
			getPersonalHistoryForPP(epdId,epdType,purpose);
			//getCoMorbidForPP(epdId,epdType);
			getMedicationHistForPP(epdId,epdType,purpose);
			getOccupationalHistForPP(epdId,epdType,purpose);
			getMenstrualHistForPP(epdId,epdType,purpose);
			getObstetricHistForPP(epdId,epdType,purpose);
			getChildBirthForPP(epdId,epdType,purpose);
			getROSForPP(epdId,epdType,purpose);
			getGenExaminationForPP(epdId,epdType,purpose);
			getDiagnosisForPP(epdId,epdType,purpose);
			getServicesForPP(epdId,epdType,purpose);
			getOpdDrugsForPP(epdId,epdType,purpose);
			getIpdDrugsForPP(epdId,epdType,purpose);
			getDietForPP(epdId,epdType,purpose);
			getGenInstructionsForPP(epdId,epdType,purpose);
			getProceduresForPP(epdId,epdType,purpose);
			getCrossReferenceForPP(epdId,epdType,purpose);
			getScheduleDetailsOfPatientPP(patId,purpose);
			getSurgicalDetailsForPP(patId,epdId,epdType);
			getDischargeDetailsForPP(patId,epdId);
		}
		
		function getChiefComplaintsForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToChiefComplaintPP(data);
						});
					}else{
						document.getElementById('ccRowPP').style="display:none";
					}
				}
			});
			
		}
		
		function addRowToChiefComplaintPP(data){
			var mlastRow=document.getElementById('ccTblPP').rows.length-1;
			var tbl = document.getElementById('ccTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Chief Complaint');
				cell2.appendChild(textNode);
				var cell5 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell5.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('ccTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'ccCheckPP' + iteration;
				el0.id 		= 	'ccCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'ccId' + iteration;
				el0h.id = 'ccId' + iteration;
				el0h.setAttribute('value',data.ccId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="ccNamePP"+iteration;
				el1.name="ccNamePP"+iteration;
				var textNode = document.createTextNode(data.ccName);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				// create a new cell   --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="ccDescPP"+iteration;
				el2.name="ccDescPP"+iteration;
				var textNode = document.createTextNode(data.ccDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
			
		
		function getPatHistPresentIllnessForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToPatHistoryIllnessPP(data);
						});
					}else{
						document.getElementById('patHistRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToPatHistoryIllnessPP(data){
			var mlastRow=document.getElementById('presentIllnessTblPP').rows.length-1;
			var tbl = document.getElementById('presentIllnessTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('presentIllnessTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'prsntIllCheckPP' + iteration;
				el0.id 		= 	'prsntIllCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'illnessId' + iteration;
				el0h.id = 'illnessId' + iteration;
				el0h.setAttribute('value',data.illnessId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="prsntIllDescPP"+iteration;
				el1.name="prsntIllDescPP"+iteration;
				var textNode = document.createTextNode(data.illnessDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
			}
		}
		
		function getPatAllergiesForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatAllergiesForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToPatAllergiesForPP(data);
						});
					}else{
						document.getElementById('allergiesPP').style="display:none";
					}
				}
			});
			
		}
		
		function addRowToPatAllergiesForPP(data){
			var mlastRow=document.getElementById('patientAllergiesTblPP').rows.length-1;
			var tbl = document.getElementById('patientAllergiesTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell1 = row.insertCell(1);
				var textNode = document.createTextNode('Allergy');
				cell1.appendChild(textNode);
				var cell2 = row.insertCell(2);
				var textNode = document.createTextNode('Allergen');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(3);
				var textNode = document.createTextNode('Reaction');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('patientAllergiesTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'allergyCheckPP' + iteration;
				el0.id 		= 	'allergyCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'allergyId' + iteration;
				el0h.id = 'allergyId' + iteration;
				el0h.setAttribute('value',data.allergyId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="allergyPP"+iteration;
				el1.name="allergyPP"+iteration;
				var textNode = document.createTextNode(data.allergy);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				// create a new cell   --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="allergenPP"+iteration;
				el2.name="allergenPP"+iteration;
				var textNode = document.createTextNode(data.allergen);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				// create a new cell   --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="reactionPP"+iteration;
				el3.name="reactionPP"+iteration;
				var textNode = document.createTextNode(data.reaction);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
			}
		}
		
		function getSurgicalHistoryForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToSurgicalHistoryTblPP(data);
						});
					}else{
						document.getElementById('surgRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToSurgicalHistoryTblPP(data){
			var mlastRow=document.getElementById('surgHistTblPP').rows.length-1;
			var tbl = document.getElementById('surgHistTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('surgHistTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'surgHistCheckPP' + iteration;
				el0.id 		= 	'surgHistCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'surHistId' + iteration;
				el0h.id = 'surHistId' + iteration;
				el0h.setAttribute('value',data.surHistId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="surgHistDescPP"+iteration;
				el1.name="surgHistDescPP"+iteration;
				var textNode = document.createTextNode(data.surHistDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
			}
		}
		
		function getImmunizationForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getImmunizationForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToImmunizationTblPP(data);
						});
					}else{
						document.getElementById('immunRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToImmunizationTblPP(data){
			var mlastRow=document.getElementById('immunizationTblPP').rows.length-1;
			var tbl = document.getElementById('immunizationTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('immunizationTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'immunizationCheckPP' + iteration;
				el0.id 		= 	'immunizationCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'patImmunId' + iteration;
				el0h.id = 'patImmunId' + iteration;
				el0h.setAttribute('value',data.patImmunId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="immunizationDescPP"+iteration;
				el1.name="immunizationDescPP"+iteration;
				var textNode = document.createTextNode(data.patImmunDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
			}
		}
		
		function getFamilyHistoryForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToFamilyHistoryTblPP(data);
						});
					}else{
						document.getElementById('famHistRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToFamilyHistoryTblPP(data){
			var mlastRow=document.getElementById('famHistTblPP').rows.length-1;
			var tbl = document.getElementById('famHistTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('famHistTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'famHistCheckPP' + iteration;
				el0.id 		= 	'famHistCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'famHistId' + iteration;
				el0h.id = 'famHistId' + iteration;
				el0h.setAttribute('value',data.famHistId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="famHistDescPP"+iteration;
				el1.name="famHistDescPP"+iteration;
				var textNode = document.createTextNode(data.famHistDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}
		
		function getPersonalHistoryForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPersonalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToPersonalHistoryTblPP(data);
						});
					}else{
						document.getElementById('perHistRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToPersonalHistoryTblPP(data){
			var mlastRow=document.getElementById('persHistTblPP').rows.length-1;
			var tbl = document.getElementById('persHistTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Personal History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				/*var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Year');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Month');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('Qunatity(ml)');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Diet');
				cell7.appendChild(textNode);*/
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('persHistTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'persHistCheckPP' + iteration;
				el0.id 		= 	'persHistCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'persHistoryId' + iteration;
				el0h.id = 'persHistoryId' + iteration;
				el0h.setAttribute('value',data.persHistoryId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="persHistPP"+iteration;
				el1.name="persHistPP"+iteration;
				var textNode = document.createTextNode(data.persHistory);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="persHistDescPP"+iteration;
				el2.name="persHistDescPP"+iteration;
				var textNode = document.createTextNode(data.histDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				/*// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="persHistYrPP"+iteration;
				el3.name="persHistYrPP"+iteration;
				var textNode = document.createTextNode(data.histYear);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				// create a new cell  --3
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="persHistMnthPP"+iteration;
				el4.name="persHistMnthPP"+iteration;
				var textNode = document.createTextNode(data.histMonths);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				// create a new cell  --3
				var cell5 = row.insertCell(5);
				var el5=document.createElement("div");
				el5.id="persHistQuantPP"+iteration;
				el5.name="persHistQuantPP"+iteration;
				var textNode = document.createTextNode(data.histQuant);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				// create a new cell  --3
				var cell6 = row.insertCell(6);
				var el6=document.createElement("div");
				el6.id="persHistDietPP"+iteration;
				el6.name="persHistDietPP"+iteration;
				var textNode = document.createTextNode(data.histDiet);
				el6.appendChild(textNode);
				cell6.appendChild(el6);*/
			}
		}
		
		/*function getCoMorbidForPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getCoMorbidForPP&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToCoMorbidTblPP(data);
						});
					}else{
						document.getElementById('coMorbidRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToCoMorbidTblPP(data){
			var mlastRow=document.getElementById('coMorbidTblPP').rows.length-1;
			var tbl = document.getElementById('coMorbidTblPP');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('coMorbidTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'coMorbidCheckPP' + iteration;
				el0.id 		= 	'coMorbidCheckPP' + iteration;
				el0.checked	=	true;
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'coMorbidId' + iteration;
				el0h.id = 'coMorbidId' + iteration;
				el0h.setAttribute('value',data.coMorbidId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="coMorbidDescPP"+iteration;
				el1.name="coMorbidDescPP"+iteration;
				var textNode = document.createTextNode(data.coMorbidDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}*/
		
		function getMedicationHistForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getMedicationHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToMedicationTblPP(data);
						});
					}else{
						document.getElementById('medicationRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToMedicationTblPP(data){
			var mlastRow=document.getElementById('medicationTblPP').rows.length-1;
			var tbl = document.getElementById('medicationTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('medicationTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'medicationCheckPP' + iteration;
				el0.id 		= 	'medicationCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'medHistId' + iteration;
				el0h.id = 'medHistId' + iteration;
				el0h.setAttribute('value',data.medHistId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="medicationDescPP"+iteration;
				el1.name="medicationDescPP"+iteration;
				var textNode = document.createTextNode(data.medHistDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}
		
		function getOccupationalHistForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getOccupationalHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToOccupationTblPP(data);
						});
					}else{
						document.getElementById('occupRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToOccupationTblPP(data){
			var mlastRow=document.getElementById('occupationalTblPP').rows.length-1;
			var tbl = document.getElementById('occupationalTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('occupationalTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'occupationalCheckPP' + iteration;
				el0.id 		= 	'occupationalCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'occupId' + iteration;
				el0h.id = 'occupId' + iteration;
				el0h.setAttribute('value',data.occupId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="occupationalDescPP"+iteration;
				el1.name="occupationalDescPP"+iteration;
				var textNode = document.createTextNode(data.occupDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}
		
		function getMenstrualHistForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToMenstrualTablePP(data);
						});
					}else{
						document.getElementById('menstRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToMenstrualTablePP(data){
			var mlastRow=document.getElementById('menstrualTblPP').rows.length-1;
			var tbl = document.getElementById('menstrualTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Menstrual History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Months');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Years');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Date');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('Contraception');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Menstrual Cycle');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(7);
				var textNode = document.createTextNode('EDD');
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(8);
				var textNode = document.createTextNode('Days cycle');
				cell9.appendChild(textNode);
				var cell10 = row.insertCell(9);
				var textNode = document.createTextNode('Period of gestation');
				cell10.appendChild(textNode);
				var cell11 = row.insertCell(10);
				var textNode = document.createTextNode('Description');
				cell11.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('menstrualTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'menHistCheckPP' + iteration;
				el0.id 		= 	'menHistCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'menstHistoryId' + iteration;
				el0h.id = 'menstHistoryId' + iteration;
				el0h.setAttribute('value',data.menstHistoryId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="menHistPP"+iteration;
				el1.name="menHistPP"+iteration;
				var textNode = document.createTextNode(data.menstHistory);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="menHistMnthPP"+iteration;
				el2.name="menHistMnthPP"+iteration;
				var textNode = document.createTextNode(data.menstMonths);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="menHistYrPP"+iteration;
				el3.name="menHistYrPP"+iteration;
				var textNode = document.createTextNode(data.menstYear);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				// create a new cell  --3
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="menHistDatePP"+iteration;
				el4.name="menHistDatePP"+iteration;
				var textNode = document.createTextNode(data.menstDate);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				// create a new cell  --3
				var cell5 = row.insertCell(5);
				var el5=document.createElement("div");
				el5.id="contraceptionPP"+iteration;
				el5.name="contraceptionPP"+iteration;
				var textNode = document.createTextNode(data.contraceptive);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				// create a new cell  --3
				var cell6 = row.insertCell(6);
				var el6=document.createElement("div");
				el6.id="mensCyclePP"+iteration;
				el6.name="mensCyclePP"+iteration;
				var textNode = document.createTextNode(data.menstCycle);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(7);
				var el6=document.createElement("div");
				el6.id="eddPP"+iteration;
				el6.name="eddPP"+iteration;
				var textNode = document.createTextNode(data.menstEdd);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(8);
				var el6=document.createElement("div");
				el6.id="daysCyclePP"+iteration;
				el6.name="daysCyclePP"+iteration;
				var textNode = document.createTextNode(data.mestDayCycle);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(9);
				var el6=document.createElement("div");
				el6.id="persOfGestPP"+iteration;
				el6.name="persOfGestPP"+iteration;
				var textNode = document.createTextNode(data.periodOfGest);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(10);
				var el6=document.createElement("div");
				el6.id="menHistDescPP"+iteration;
				el6.name="menHistDescPP"+iteration;
				var textNode = document.createTextNode(data.menstDesc);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
			}
		}
		
		function getObstetricHistForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getObstetricHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToObstetricHistTablePP(data);
						});
					}else{
						document.getElementById('obsRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToObstetricHistTablePP(data){
			var mlastRow=document.getElementById('obstetricTblPP').rows.length-1;
			var tbl = document.getElementById('obstetricTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Obstretic History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Marital Status');
				cell3.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Duration of marriage [Years - Months]');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode('Gravida');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(5);
				var textNode = document.createTextNode('Parity');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(6);
				var textNode = document.createTextNode('G/P/L/A');
				cell8.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('obstetricTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'obsHistCheckPP' + iteration;
				el0.id 		= 	'obsHistCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'obsHistId' + iteration;
				el0h.id = 'obsHistId' + iteration;
				el0h.setAttribute('value',data.obsHistId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="obsHistPP"+iteration;
				el1.name="obsHistPP"+iteration;
				var textNode = document.createTextNode('');
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="obsHistMarStatPP"+iteration;
				el2.name="obsHistMarStatPP"+iteration;
				var textNode = document.createTextNode(data.maritialStat);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="obsHistMarDurPP"+iteration;
				el3.name="obsHistMarDurPP"+iteration;
				var textNode = document.createTextNode(data.obsHistYear+' Yrs '+data.obsHistMonths+' Mnths' );
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				// create a new cell  --3
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="obsHistGravidaPP"+iteration;
				el4.name="obsHistGravidaPP"+iteration;
				var textNode = document.createTextNode(data.obsHistGravida);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				// create a new cell  --3
				var cell5 = row.insertCell(5);
				var el5=document.createElement("div");
				el5.id="obsHistParityPP"+iteration;
				el5.name="obsHistParityPP"+iteration;
				var textNode = document.createTextNode(data.obsHistParity);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				// create a new cell  --3
				var cell6 = row.insertCell(6);
				var el6=document.createElement("div");
				el6.id="obsHistGPLAPP"+iteration;
				el6.name="obsHistGPLAPP"+iteration;
				var textNode = document.createTextNode(data.obsHistGPLA);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
			}
		}
		
		function getChildBirthForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChildBirthForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToChildBirthTablePP(data);
						});
					}else{
						document.getElementById('childBirthRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToChildBirthTablePP(data){
			var mlastRow=document.getElementById('birthTblPP').rows.length-1;
			var tbl = document.getElementById('birthTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Month / Year');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Method of delivery');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Baby Gender');
				cell4.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('birthTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'birthCheckPP' + iteration;
				el0.id 		= 	'birthCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'childBirthId' + iteration;
				el0h.id = 'childBirthId' + iteration;
				el0h.setAttribute('value',data.childBirthId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="birthMnthYrPP"+iteration;
				el1.name="birthMnthYrPP"+iteration;
				var textNode = document.createTextNode(data.chldMnthYear);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="birthDelMthdPP"+iteration;
				el2.name="birthDelMthdPP"+iteration;
				var textNode = document.createTextNode(data.mthdOfDel);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="babyGndrPP"+iteration;
				el3.name="babyGndrPP"+iteration;
				var textNode = document.createTextNode(data.babyGender);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
			}
		}
		
		function getROSForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getROSForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToROSTablePP(data);
						});
					}else{
						document.getElementById('rosRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToROSTablePP(data){
			var mlastRow=document.getElementById('rosTblPP').rows.length-1;
			var tbl = document.getElementById('rosTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('System');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Comments');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('rosTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'rosCheckPP' + iteration;
				el0.id 		= 	'rosCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'rosId' + iteration;
				el0h.id = 'rosId' + iteration;
				el0h.setAttribute('value',data.rosId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				cell1.align="left";
				var el1=document.createElement("div");
				el1.id="rsoSysPP"+iteration;
				el1.name="rsoSysPP"+iteration;
				var textNode = document.createTextNode(data.rosName);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				cell2.align="left";
				var el2=document.createElement("div");
				el2.id="rosCommentsPP"+iteration;
				el2.name="rosCommentsPP"+iteration;
				var textNode = document.createTextNode(data.rosDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
			}
		}
		
		function getGenExaminationForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToGenExaminationTablePP(data);
						});
					}else{
						document.getElementById('genExaminationRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToGenExaminationTablePP(data){
			var mlastRow=document.getElementById('genExamTblPP').rows.length-1;
			var tbl = document.getElementById('genExamTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('System');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Comments');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('genExamTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'genExamCheckPP' + iteration;
				el0.id 		= 	'genExamCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'genExamId' + iteration;
				el0h.id = 'genExamId' + iteration;
				el0h.setAttribute('value',data.genExamId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				cell1.align="left";
				var el1=document.createElement("div");
				el1.id="genExamPP"+iteration;
				el1.name="genExamPP"+iteration;
				var textNode = document.createTextNode(data.genExamName);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				cell2.align="left";
				var el2=document.createElement("div");
				el2.id="genExamRmrkPP"+iteration;
				el2.name="genExamRmrkPP"+iteration;
				var textNode = document.createTextNode(data.genExamDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
			}
		}
		
		function getDiagnosisForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.diagType=='Final'){
								addRowToFinalDiagnosisTablePP(data);
							}else{
								addRowToProvDiagnosisTablePP(data);
							}
							
						});
					}else{
						document.getElementById('provisionalDiagRowPP').style.display='none';
						document.getElementById('finalDiagRowPP').style.display='none';
					}
				}
			});
		}
		function addRowToProvDiagnosisTablePP(data){
			var mlastRow=document.getElementById('provDiagnosisTblPP').rows.length-1;
			var tbl = document.getElementById('provDiagnosisTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Diagnosis');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('provDiagnosisTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'provDiagCheckPP' + iteration;
				el0.id 		= 	'provDiagCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'diagId' + iteration;
				el0h.id = 'diagId' + iteration;
				el0h.setAttribute('value',data.diagId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="provDiagPP"+iteration;
				el1.name="provDiagPP"+iteration;
				var textNode = document.createTextNode(data.icdId);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="provRmrkPP"+iteration;
				el2.name="provRmrkPP"+iteration;
				var textNode = document.createTextNode(data.diagDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
			}
		}
		function addRowToFinalDiagnosisTablePP(data){
			var mlastRow=document.getElementById('finalDiagnosisTblPP').rows.length-1;
			var tbl = document.getElementById('finalDiagnosisTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Diagnosis');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('finalDiagnosisTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'finalDiagCheckPP' + iteration;
				el0.id 		= 	'finalDiagCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'finalDiagId' + iteration;
				el0h.id = 'finalDiagId' + iteration;
				el0h.setAttribute('value',data.diagId);
				cell0.appendChild(el0h);
				
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="finalDiagPP"+iteration;
				el1.name="finalDiagPP"+iteration;
				var textNode = document.createTextNode(data.icdId);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="finalRmrkPP"+iteration;
				el2.name="finalRmrkPP"+iteration;
				var textNode = document.createTextNode(data.diagDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
			}
		}
		
		function getServicesForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToServicesTablePP(data);
						});
					}else{
						document.getElementById('servicesRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToServicesTablePP(data){
			var mlastRow=document.getElementById('servicesTblPP').rows.length-1;
			var tbl = document.getElementById('servicesTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Service Group');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Department');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Service');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Frequency');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('UOM');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Duration');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(7);
				var textNode = document.createTextNode('Reason For Procedure');
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(8);
				var textNode = document.createTextNode('Comments');
				cell9.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('servicesTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'servicesCheckPP' + iteration;
				el0.id 		= 	'servicesCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'serId' + iteration;
				el0h.id = 'serId' + iteration;
				el0h.setAttribute('value',data.serId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="servGrpPP"+iteration;
				el1.name="servGrpPP"+iteration;
				var textNode = document.createTextNode(data.serMatGrp);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="servDeptPP"+iteration;
				el2.name="servDeptPP"+iteration;
				var textNode = document.createTextNode(data.serDept);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(3);
				var el2=document.createElement("div");
				el2.id="servNamePP"+iteration;
				el2.name="servNamePP"+iteration;
				var textNode = document.createTextNode(data.serName);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(4);
				var el2=document.createElement("div");
				el2.id="servFreqPP"+iteration;
				el2.name="servFreqPP"+iteration;
				var textNode = document.createTextNode(data.serDosage);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(5);
				var el2=document.createElement("div");
				el2.id="servUOMPP"+iteration;
				el2.name="servUOMPP"+iteration;
				var textNode = document.createTextNode(data.serDurationUOM);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(6);
				var el2=document.createElement("div");
				el2.id="servDurationPP"+iteration;
				el2.name="servDurationPP"+iteration;
				var textNode = document.createTextNode(data.serPhDuration);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(7);
				var el2=document.createElement("div");
				el2.id="servReasnPP"+iteration;
				el2.name="servReasnPP"+iteration;
				var textNode = document.createTextNode(data.serReasnFrProc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell2 = row.insertCell(8);
				var el2=document.createElement("div");
				el2.id="servCommntsPP"+iteration;
				el2.name="servCommntsPP"+iteration;
				var textNode = document.createTextNode(data.serRemarks);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
		
		function getOpdDrugsForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getOpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToOPDDrugsTablePP(data);
						});
					}else{
						document.getElementById('drugsRowPP').style.display='none';
					}
				}
			});
		}
		function addRowToOPDDrugsTablePP(data){
			var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
			var tbl = document.getElementById('drugsTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Drug');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('drugsTblPPL').value=iteration;
			document.getElementById('drugsTblTyp').value='opd';
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'opdDrugCheckPP' + iteration;
				el0.id 		= 	'opdDrugCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'opdDrgId' + iteration;
				el0h.id = 'opdDrgId' + iteration;
				el0h.setAttribute('value',data.opdDrgId);
				cell0.appendChild(el0h);
				
				var str		=	data.opdDrgDosageQuan+" Dose(s) "+data.opdDrgDosage+" time(s) *  "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
				str			=	data.opdDrgName +" "+str;
				
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="opdDrgNamePP"+iteration;
				el1.name="opdDrgNamePP"+iteration;
				var textNode = document.createTextNode(str);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}
		function getIpdDrugsForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToIpdDrugsTablePP(data);
						});
					}  
				}
			});
		}
		function addRowToIpdDrugsTablePP(data){
			var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
			var tbl = document.getElementById('drugsTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Drug');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('drugsTblTyp').value='ipd';
			document.getElementById('drugsTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'ipdDrugCheckPP' + iteration;
				el0.id 		= 	'ipdDrugCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'ipdDrugSerId' + iteration;
				el0h.id = 'ipdDrugSerId' + iteration;
				el0h.setAttribute('value',data.ipdDrugSerId);
				cell0.appendChild(el0h);
				
				var str1	=	data.ipdDrgDosageQuan+" Tab(s) "+data.ipdDrgDosage+" time(s) *  "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
				str1		=	data.ipdDrgName +" "+str1;
				
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="ipdDrgNamePP"+iteration;
				el1.name="ipdDrgNamePP"+iteration;
				var textNode = document.createTextNode(str1);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
			}
		}
		
		function getDietForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDietForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToDietTablePP(data);
						});
					}else{
						document.getElementById('dietRowPP').style="display:none";
					}  
				}
			});
		}
		function addRowToDietTablePP(data){
			var mlastRow=document.getElementById('dietTblPP').rows.length-1;
			var tbl = document.getElementById('dietTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Meal Timings');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Diet Type');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('dietTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'dietCheckPP' + iteration;
				el0.id 		= 	'dietCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				/*hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'dietId' + iteration;
				el0h.id = 'dietId' + iteration;
				el0h.setAttribute('value',data.dietId);
				cell0.appendChild(el0h);*/
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="mealTymPP"+iteration;
				el1.name="mealTymPP"+iteration;
				var textNode = document.createTextNode(data.mealType);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="dietTypePP"+iteration;
				el2.name="dietTypePP"+iteration;
				var textNode = document.createTextNode(data.dietType);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
		
		function getGenInstructionsForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getGenInstructionsForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToGenInstructTablePP(data);
						});
					}else{
						document.getElementById('genInstructionRowPP').style="display:none";
					} 
				}
			});
		}
		function addRowToGenInstructTablePP(data){
			var mlastRow=document.getElementById('genInstTblPP').rows.length-1;
			var tbl = document.getElementById('genInstTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Instuction');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Instructed Date');
				cell4.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('genInstTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'genInstCheckPP' + iteration;
				el0.id 		= 	'genInstCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'nurseIpInstId' + iteration;
				el0h.id = 'nurseIpInstId' + iteration;
				el0h.setAttribute('value',data.nurseIpInstId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="genInstPP"+iteration;
				el1.name="genInstPP"+iteration;
				var textNode = document.createTextNode(data.genInst);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="genInstDescPP"+iteration;
				el2.name="genInstDescPP"+iteration;
				var textNode = document.createTextNode(data.genInstDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell2 = row.insertCell(3);
				var el2=document.createElement("div");
				el2.id="instDatePP"+iteration;
				el2.name="instDatePP"+iteration;
				var textNode = document.createTextNode(data.genInstStrtDate);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
		
		function getProceduresForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getProceduresForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToProcedureTablePP(data);
						});
					}else{
						document.getElementById('recProcedureRowPP').style="display:none";
					}
				}
			});
		} 
		function addRowToProcedureTablePP(data){
			var mlastRow=document.getElementById('procTblPP').rows.length-1;
			var tbl = document.getElementById('procTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Diagnosis');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('procTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'procCheckPP' + iteration;
				el0.id 		= 	'procCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'procId' + iteration;
				el0h.id = 'procId' + iteration;
				el0h.setAttribute('value',data.procId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="procDiagPP"+iteration;
				el1.name="procDiagPP"+iteration;
				var textNode = document.createTextNode(data.cptCode);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="procDescPP"+iteration;
				el2.name="procDescPP"+iteration;
				var textNode = document.createTextNode(data.procDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
		
		function getCrossReferenceForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getCrossReferenceForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToReffernceTablePP(data);
						});
					}else{
						document.getElementById('referralRowPP').style="display:none";
					}
				}
			});
		}
		function addRowToReffernceTablePP(data){
			var mlastRow=document.getElementById('reffTblPP').rows.length-1;
			var tbl = document.getElementById('reffTblPP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('From Speciality');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('From Doctor');
				cell3.appendChild(textNode);
				var cell1 = row.insertCell(3);
				var textNode = document.createTextNode('To Speciality');
				cell1.appendChild(textNode);
				var cell4 = row.insertCell(4);
				var textNode = document.createTextNode('To Doctor');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(5);
				var textNode = document.createTextNode('Remarks');
				cell5.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('reffTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'reffCheckPP' + iteration;
				el0.id 		= 	'reffCheckPP' + iteration;
				if(purpse=='rePrint'){
					el0.checked	=	true;
				}else{
					el0.checked	=	false;
				}
				cell0.appendChild(el0);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'crossRefId' + iteration;
				el0h.id = 'crossRefId' + iteration;
				el0h.setAttribute('value',data.crossRefId);
				cell0.appendChild(el0h);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="frmSpclPP"+iteration;
				el1.name="frmSpclPP"+iteration;
				var textNode = document.createTextNode(data.frmSpeciality);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="fromDocPP"+iteration;
				el2.name="fromDocPP"+iteration;
				var textNode = document.createTextNode(data.frmDocName);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell1 = row.insertCell(3);
				var el1=document.createElement("div");
				el1.id="toSpclPP"+iteration;
				el1.name="toSpclPP"+iteration;
				var textNode = document.createTextNode(data.toSpeciality);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --4
				var cell2 = row.insertCell(4);
				var el2=document.createElement("div");
				el2.id="toDocPP"+iteration;
				el2.name="toDocPP"+iteration;
				var textNode = document.createTextNode(data.toDocName);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --5
				var cell2 = row.insertCell(5);
				var el2=document.createElement("div");
				el2.id="reffRemrksPP"+iteration;
				el2.name="reffRemrksPP"+iteration;
				var textNode = document.createTextNode(data.reffNotes);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}
		}
		function getScheduleDetailsOfPatientPP(patVal,purpose){
			if(document.getElementById("appointmentTableLengthPP").value!="" && document.getElementById("appointmentTableLengthPP").value>0){
				$("#appointmentTablePP tr").remove();
				document.getElementById("appointmentTableLengthPP").value=0;
			}
			var flag	=	false;
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,small){
							$.each(small, function(property, cheif) {
								if(property=="scheArray"){
									if(cheif.length){
										$.each(cheif, function(s,scheData){
											addRowAppointmentDetailsPP(scheData);
											flag=true;
										});	
									}
								}
							});	
						});
					}if(!flag){
						//document.getElementById('nextAppointRowPP').style="display:none";
						document.getElementById('nextAppointTextRow').style="table-row";
					}
				}
			});
		}
		
		function addRowAppointmentDetailsPP(scheData) {
			var mlastRow=document.getElementById('appointmentTablePP').rows.length-1;
			var tbl = document.getElementById('appointmentTablePP');
			var purpse = document.getElementById('purpose').value;
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
			$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell11 = row.insertCell(0);
				var textNode11 = document.createTextNode('Print');
				cell11.appendChild(textNode11);
				var cell1 = row.insertCell(1);
				var textNode1 = document.createTextNode('ScheduleID');
				cell1.appendChild(textNode1);
				var cell2 = row.insertCell(2);
				var textNode2 = document.createTextNode('PatientId');
				cell2.appendChild(textNode2);
				var cell3 = row.insertCell(3);
				var textNode3 = document.createTextNode('Schedule Date');
				cell3.appendChild(textNode3);
				var cell4 = row.insertCell(4);
				var textNode4 = document.createTextNode('From Time');
				cell4.appendChild(textNode4);
				var cell5 = row.insertCell(5);
				var textNode5 = document.createTextNode('To Time');
				cell5.appendChild(textNode5);
				var cell6 = row.insertCell(6);
				var textNode6 = document.createTextNode('Doctor Name');
				cell6.appendChild(textNode6);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('appointmentTableLengthPP').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell01 	= 	row.insertCell(0);
				var el01 	= 	document.createElement('input');
				el01.type 	= 	'checkbox';
				el01.name 	= 	'nextappPP' + iteration;
				el01.id 	= 	'nextappPP' + iteration;
				if(purpse=='rePrint'){
					el01.checked	=	true;
				}else{
					el01.checked	=	false;
				}
				cell01.appendChild(el01);
				//hidden variable
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'scheId' + iteration;
				el0h.id = 'scheId' + iteration;
				el0h.setAttribute('value',scheData.scheId);
				cell01.appendChild(el0h);
				
				var cell0 = row.insertCell(1);
				var el0=document.createElement("div");
				el0.id="schPP"+iteration;
				el0.name="schPP"+iteration;
				var textNode = document.createTextNode(scheData.scheId);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				
				var cell10 = row.insertCell(2);
				var el10=document.createElement("div");
				el10.id="patPP"+iteration;
				el10.name="patPP"+iteration;
				var textNode = document.createTextNode(scheData.PatId);
				el10.appendChild(textNode);
				cell10.appendChild(el10);
				
				var cell30 = row.insertCell(3);
				var el30=document.createElement("div");
				el30.id="scdatePP"+iteration;
				el30.name="scdatePP"+iteration;
				var textNode = document.createTextNode(scheData.scheDate);
				el30.appendChild(textNode);
				cell30.appendChild(el30);
				
				var cell40 = row.insertCell(4);
				var el40=document.createElement("div");
				el40.id="scfrtimePP"+iteration;
				el40.name="scfrtimePP"+iteration;
				var textNode = document.createTextNode(scheData.scFromtime);
				el40.appendChild(textNode);
				cell40.appendChild(el40);
				
				var cell50 = row.insertCell(5);
				var el50=document.createElement("div");
				el50.id="sctotimePP"+iteration;
				el50.name="sctotimePP"+iteration;
				var textNode = document.createTextNode(scheData.scTotime);
				el50.appendChild(textNode);
				cell50.appendChild(el50);
				
				var cell60 = row.insertCell(6);
				var el60=document.createElement("div");
				el60.id="docPP"+iteration;
				el60.name="docPP"+iteration;
				var textNode = document.createTextNode(scheData.docName);
				el60.appendChild(textNode);
				cell60.appendChild(el60);
			}
		}
		function getSurgicalDetailsForPP(patId,epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getSurgicalDetailsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							k="<tr><td>Date</td><td id=date>"+data.date+"</td></tr>";
							document.getElementById('surDate').value = data.date;
							$("#surgicalTblPP").append(k);
							k="";
							k="<tr style=display:none><td>Surgeon</td><td id=surgeon >"+data.surgeon+"</td></tr>";
							document.getElementById('surgeonName').value = data.surgeon;
							$("#surgicalTblPP").append(k);
							k="";
							k="<tr style=display:none><td>Anaesthetist</td><td id=anaesthetist>"+data.anaesthetist+"</td></tr>";
							document.getElementById('anaesthetistName').value = data.anaesthetist;
							$("#surgicalTblPP").append(k);
							k="";
							k="<tr><td>Anaesthesia Type</td><td id=anaesthesiaType>"+data.anaesthesiaType+"</td></tr>";
							document.getElementById('anaesthesiaType1').value = data.anaesthesiaType;
							$("#surgicalTblPP").append(k);
							k="";
							k="<tr><td>Surgery Notes</td><td id=surgeryNotes>"+data.surgeryNotes+"</td></tr>";
							document.getElementById('surgeryNotes1').value = data.surgeryNotes;
							$("#surgicalTblPP").append(k);
							k="";
							k="<tr><td>Procedure Done</td><td id=procedureDone>"+data.procedureDone+"</td></tr>";
							document.getElementById('procedureDone1').value = data.procedureDone;
							$("#surgicalTblPP").append(k);
							k="";
						});
					}else{
						document.getElementById('surgicalRowPP').style="display:none";
						k="<tr style=display:none><td id=date></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
						k="<tr style=display:none><td id= surgeon></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
						k="<tr style=display:none><td id=anaesthetist></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
						k="<tr style=display:none><td id=anaesthesiaType ></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
						k="<tr style=display:none><td id=surgeryNotes></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
						k="<tr style=display:none><td id=procedureDone></td><td></td></tr>";
						$("#surgicalTblPP").append(k);
						k="";
					}
				}
			});
		}
		function getDischargeDetailsForPP(patId,epdId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDischargeDetailsTableForPP&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							k="<tr><td width=23%><b>Discharge Type:</b></td><td><div id=dischargeType>"+data.dischargeType+"</div></td></tr>";
							document.getElementById('dischargeType1').value=data.dischargeType;
							$("#dischargeTblPP").append(k);
							k="";
							k="<tr><td width=23%><b>Discharge Status:</b></td><td><div id=dischargeStatus>"+data.dischargeStatus+"</div></td></tr>";
							document.getElementById('dischargeStatus1').value=data.dischargeStatus;
							$("#dischargeTblPP").append(k);
							k="";
						});
					}else{
						k="<tr style=display:none><td><div id=dischargeType></div></td><td></td></tr>";
						$("#dischargeTblPP").append(k);
						k="";
						k="<tr style=display:none><td><div id=dischargeStatus></div></td><td></td></tr>";
						$("#dischargeTblPP").append(k);
						k="";
					}
				}
			});
		}
		/*function openPrintPage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalSearchAction.do?dispatch=saveDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  responseText, 
						timeout:   3000 
					});
					
				}) 
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('dischargeSummaryPrint.jsp','Discharge Summary Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
			
		}
		function rePrint123(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalSearchAction.do?dispatch=updateDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('dischargeSummaryPrint.jsp','Discharge Summary Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
		}*/
		function openPrintPage(){
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('dischargeSummaryPrint.jsp','Discharge Summary Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
			
		}
		function savePage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalSearchAction.do?dispatch=saveDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					document.getElementById('save').disabled=true;
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  responseText, 
						timeout:   3000 
					});
					
				}) 
		}
		function updatePage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalSearchAction.do?dispatch=updateDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
			.done(function(responseText) { 
					document.getElementById('rePrint').disabled=true;
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  responseText, 
						timeout:   3000 
					});
					
				}) 
		}
	</script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Discharge Summary</h3>
				</div>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" id="episodeId" name="episodeId"/>
					<input type="hidden" id="episodeType" name="episodeType"/>
					<input type="hidden" id="consDoctorId" name="consDoctorId"/>
					<input type="hidden" id="consDoctorName" name="consDoctorName"/>
					<input type="hidden" id="dispatch" name="dispatch">
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){
			if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Consulting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Visit Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="3" valign="middle"></td>
										<td width="20%" rowspan="3" align="right" style="padding-top:5px"><div ><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Attending Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Admitting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left"> 
										<td>Date of Admission</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}
		}%>
			
				<form id="printPreviewForm" name="printPreviewForm" method="POST">
					<table width="100%" border="0">
					  <tr id="ccRowPP" width="100%">
						<td><fieldset class="step">
						  <legend>Chief Complaints</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="ccTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="ccTblPPL" id="ccTblPPL" />
						</td>
					  </tr>
					  <tr id="patHistRowPP">
						<td ><fieldset class="step">
						  <legend>History Of Presenting Illness</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="presentIllnessTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="presentIllnessTblPPL" id="presentIllnessTblPPL" />
						</td>
					  </tr>
					  
					  <tr id="allergiesPP">
						<td ><fieldset class="step">
						  <legend>Allergies</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="patientAllergiesTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="patientAllergiesTblPPL" id="patientAllergiesTblPPL" />
						</td>
					  </tr>
					  
					  <tr id="surgRowPP">
						<td ><fieldset class="step">
						  <legend>Past Medical / Surgical History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="surgHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="surgHistTblPPL" id="surgHistTblPPL" />
						</td>
					  </tr>
					  <tr id="immunRowPP">
						<td ><fieldset class="step">
						  <legend>Immunizations</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="immunizationTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="immunizationTblPPL" id="immunizationTblPPL" />
						</td>
					  </tr>
					  <tr id="famHistRowPP">
						<td ><fieldset class="step">
						  <legend>Family History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="famHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="famHistTblPPL" id="famHistTblPPL" />
						</td>
					  </tr>
					  <tr id="perHistRowPP">
						<td ><fieldset class="step">
						  <legend>Social History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="persHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="persHistTblPPL" id="persHistTblPPL" />
						</td>
					  </tr>
					  <tr>
						<td><table class="odd" id="coMorbidTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="coMorbidTblPPL" id="coMorbidTblPPL" />
						</td>
					  </tr>
					  <tr id="medicationRowPP">
						<td ><fieldset class="step">
						  <legend>Medication History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="medicationTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="medicationTblPPL" id="medicationTblPPL" />
						</td>
					  </tr>
					  <tr id="occupRowPP">
						<td ><fieldset class="step">
						  <legend>Occupational History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="occupationalTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="occupationalTblPPL" id="occupationalTblPPL" />
						</td>
					  </tr>
					  <tr id="menstRowPP">
						<td ><fieldset class="step">
						  <legend>Menstrual History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="menstrualTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="menstrualTblPPL" id="menstrualTblPPL" />
						</td>
					  </tr>
					  <tr id="obsRowPP">
						<td ><fieldset class="step">
						  <legend>Obstetric History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="obstetricTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="obstetricTblPPL" id="obstetricTblPPL" />
						</td>
					  </tr>
					  <tr id="childBirthRowPP">
						<td ><fieldset class="step">
						  <legend>Child Birth History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="birthTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="birthTblPPL" id="birthTblPPL" />
						</td>
					  </tr>
					  <tr id="rosRowPP">
						<td ><fieldset class="step">
						  <legend>Review Of System</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="rosTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="rosTblPPL" id="rosTblPPL" />
						</td>
					  </tr>
					  <tr id="genExaminationRowPP">
						<td ><fieldset class="step">
						  <legend>General Examination</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="genExamTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="genExamTblPPL" id="genExamTblPPL" />
						</td>
					  </tr>
					  <tr id="provisionalDiagRowPP">
						<td ><fieldset class="step">
						  <legend>Provisional Diagnosis</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="provDiagnosisTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="provDiagnosisTblPPL" id="provDiagnosisTblPPL" />
						</td>
					  </tr>
					  <tr id="finalDiagRowPP">
						<td><fieldset class="step">
						  <legend>Final Diagnosis</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="finalDiagnosisTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="finalDiagnosisTblPPL" id="finalDiagnosisTblPPL" />
						</td>
					  </tr>
					  <tr id="servicesRowPP">
						<td><fieldset class="step">
						  <legend>Services</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="servicesTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="servicesTblPPL" id="servicesTblPPL" />
						</td>
					  </tr>
					  <tr id="drugsRowPP">
						<td><fieldset class="step">
						  <legend>Drugs</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="drugsTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="drugsTblPPL" id="drugsTblPPL" />
						  <input type="hidden" name="drugsTblTyp" id="drugsTblTyp" />
						</td>
					  </tr>
					  <tr id="dietRowPP">
						<td><fieldset class="step">
						  <legend>Diet</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="dietTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="dietTblPPL" id="dietTblPPL" />
						</td>
					  </tr>
					  <tr id="genInstructionRowPP">
						<td><fieldset class="step">
						  <legend>General Instruction</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="genInstTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="genInstTblPPL" id="genInstTblPPL" />
						</td>
					  </tr>
					  <tr id="recProcedureRowPP">
						<td><fieldset class="step">
						  <legend>Record Procedure</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="procTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="procTblPPL" id="procTblPPL" />
						</td>
					  </tr>
					  <tr id="referralRowPP">
						<td><fieldset class="step">
						  <legend>Referral</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="reffTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="reffTblPPL" id="reffTblPPL" />
						</td>
					  </tr>
					  
					  <tr id="surgicalRowPP">
						<td><fieldset class="step">
						  <legend>Surgical Details</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td>
						  <table width="100%" align="center" id="surgicalTblPP" name="surgicalTblPP">
						  <input type="hidden" id="surDate" name="surDate" />
						  <input type="hidden" id="surgeonName" name="surgeonName" />
						  <input type="hidden" id="anaesthetistName" name="anaesthetistName" />
						  <input type="hidden" id="anaesthesiaType1" name="anaesthesiaType1" />
						  <input type="hidden" id="surgeryNotes1" name="surgeryNotes1" />
						  <input type="hidden" id="procedureDone1" name="procedureDone1" />
						  <input type="hidden" id="date" name="date" />
						  <input type="hidden" id="surgeon" name="surgeon" />
						  <input type="hidden" id="anaesthetist" name="anaesthetist" />
						  <input type="hidden" id="anaesthesiaType" name="anaesthesiaType" />
						  <input type="hidden" id="surgeryNotes" name="surgeryNotes" />
						  <input type="hidden" id="procedureDone" name="procedureDone" />
						  </table>
						</td>
					  <tr>
					  <tr id="courseRowPP">
						<td><table width="100%"><td width="23%"><b>Course in Hospital:</b></td>
						<td><textarea id="courseInHosp" name="courseInHosp" rows="3" cols="50"></textarea></td></table></td>
					  </tr>
					  <tr id="medicationRowPP">
						<td><table width="100%"><td width="23%"><b>Discharge Medications and Instructions:</b></td>
						<td><textarea id="medNdInst" name="medNdInst" rows="3" cols="50"></textarea></td></table></td>
					  </tr>
					  
					  <tr id="dischargeTypeNdStatus">
						<td>
						  <table width="100%" align="center" id="dischargeTblPP" name="dischargeTblPP">
						  <input type="hidden" id="dischargeType1" name="dischargeType" />
						  <input type="hidden" id="dischargeStatus1" name="dischargeStatus" />
						  </table>
						</td>
					  <tr>
					  
					  <tr id="dischargeAdviceRowPP">
						<td><table width="100%"><td width="23%"><b>Discharge Advice:</b></td>
						<td><textarea id="dischargeAdvice" name="dischargeAdvice" rows="3" cols="50"></textarea></td></table></td>
					  </tr>
					  
					  <tr id="nextAppointRowPP">
						<td><fieldset class="step">
						  <legend>Next Appointment Details</legend>
						  </fieldset></td>
					  </tr>
					  <tr id="nextAppointTextRow" style="display:none">
						<td><textarea id="appointment" name="appointment" rows="3" cols="100"></textarea></td>
					 </tr>
					 <tr>
						<td>
							<table id="appointmentTablePP" border="0" width="100%">
								<input type="hidden" name="appointmentTableLengthPP" id="appointmentTableLengthPP" />
							</table>
						</td>
					 </tr>
					 <tr>
					 <td><table width="100%">
						<td width="15%">Practioner</td>
						<td>
							<select class="input_field_mdropdown validate[required]" id="practioner" name="practioner"  />            
								<option value="">Select</option>
								<option value="<%=consDocId%>"><%=consDocName%></option>
								<option value="<%=admittingDocId%>"><%=admittingDoctor%></option>
						</td></table></td>
					 </tr>
					<tr align="right">
						<td>
						<%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Reprint")){	%>
							<!--	<input type="button" id="rePrint" name="rePrint" value="Re Print" onClick= "rePrint123()" /> -->
								<input type="button" id="rePrint" name="rePrint" value="Update" onClick= "updatePage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/>
						<%	}else{%>
								<!-- <input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/> -->
								<input type="button" id="save" name="save" value="Save" onClick="savePage()"/>
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/>
						<%	}%>
						</td>
					</tr>
					<tr style="display:none;">
						<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
						<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
                        <input type="hidden" name="maritalStatus" id="maritalStatus" value="<%="status" %>"/>
                        <input type="hidden" name="dob" id="dob" value=""/>
                        <input type="hidden" name="ageYear" id="ageYear" value=""/>
                        <input type="hidden" name="ageMonth" id="ageMonth" value=""/>
                        <input type="hidden" name="ageDays" id="ageDays" value=""/>
                        <input type="hidden" name="consDoctorId" id="consDoctorId" value="<%=consDocId%>"/>
                        <input type="hidden" name="consDoctorName" id="consDoctorName" value="<%=consDocName%>"/>
                        <input type="hidden" name="gend" id="gend" value=""/>
                        <input type="hidden" name="episodeType" id="episodeType" value="<%=epdType%>"/>
                      </td>
                    </tr>
					  <input type="hidden" name="" id="patNamePP"/>
					  <input type="hidden" name="patAgePP" id="patAgePP" />
					  <input type="hidden" name="patGenderPP" id="patGenderPP" />
					  <input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
					  <input type="hidden" name="purpose" id="purpose" value="<%=purpose%>" />
					</table>
				</form>
			
		</div>
	</div>
</body>
