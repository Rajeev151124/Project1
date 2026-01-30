<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="org.apache.commons.lang3.StringEscapeUtils" %>
<% Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();
 %>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="otReqForm" class="com.cgsl.neura.bean.OtRequestDetailsTbl" scope="page" /> 
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" scope="page" />
<jsp:useBean id="otShedulingForm" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" /> 
	<head>
	    <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
		</style>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#startTime').timepicker();
			});
			function set(target) {
				document.saveForm.dispatch.value			=	target;
				var flag = $("#saveForm").validationEngine('validate');								
				if(flag){
					//document.getElementById("add").disabled		=	true;
					//document.getElementById("add1").disabled	=	true;
					$('.addPointerEvents').addClass('pointerEvents');
					   setTimeout(function () {
	                    $('.addPointerEvents').removeClass('pointerEvents');
			 	    }, 6000);
				}	
			}
			
			function signOff1(target){
				document.getElementById("signOff").value	=	"1";
				set(target);
			}
			
			
			function loadValues() {
				/* ----------------------------Patient Banner -----------------------------*/
			<%	
				SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("otBean")!=null){
					otReqForm 	=	(OtRequestDetailsTbl) request.getAttribute("otBean");
					if(otReqForm.getOtRequestId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= otReqForm.getOtRequestId()%>';
				<%	}	
					if(otReqForm!=null && otReqForm.getPatientDetailsTbl()!=null && otReqForm.getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otReqForm.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patientId").value	=	'<%=otReqForm.getPatientDetailsTbl().getPatientId()%>';
						var patientIdValues= '<%=otReqForm.getPatientDetailsTbl().getPatientId()%>';
						//alert('<%=otReqForm.getPatientDetailsTbl().getPatientId()%>');
				<%	}
					if(otReqForm!=null && otReqForm.getPatientDetailsTbl()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(otReqForm.getPatientDetailsTbl())%>';
				<%	}
					if(otReqForm!=null && otReqForm.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null ){%>	
					document.getElementById("proc").innerHTML		=	'<%=otReqForm.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
			<%	}
					if(otReqForm!=null && otReqForm.getEpisodeId()!=null){%>
					    document.getElementById('visit').innerHTML	=	'<%=otReqForm.getEpisodeId()%>';
						document.getElementById("visit").value		=	'<%=otReqForm.getEpisodeId()%>';
						//alert('<%=otReqForm.getEpisodeId()%>');
				<%	}
					if(otReqForm!=null && otReqForm.getPatientDetailsTbl()!=null && otReqForm.getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
						String completeAge = util.convertDatetoAge(sdfDate2.format(otReqForm.getPatientDetailsTbl().getDob()));
						String yearsAge = "";
						String[] splited = completeAge.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							yearsAge = splited[0]+" "+splited[1];
						}else {
							yearsAge = "0 Years";
						}%>		
						document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
				<%	}	
					if(otReqForm!=null && otReqForm.getPatientDetailsTbl()!=null && otReqForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && otReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}if(otReqForm.getFinanceDischargeDate()!=null){%>
						document.getElementById("dischargeDate").innerHTML	 =	'<%=sdfDate1.format(otReqForm.getFinanceDischargeDate())%>';
				<%	}	
					if(otReqForm!=null && otReqForm.getOtSchedulingId()!=null ){%>
						document.getElementById("doctor").innerHTML		=	'<%=otReqForm.getOtSchedulingId()%>';
				<%	}
					String bedDetails	=	util.getBedDetailsForDietitianWL(otReqForm.getPatientDetailsTbl().getPatientId(), otReqForm.getEpisodeId());	
					if(bedDetails!=null && !bedDetails.equals("")){%>
						var bed				=	'<%=bedDetails%>';
						var temp			=	bed.split(",");
						document.getElementById("room").innerHTML			=	temp[0];
						document.getElementById("nurseStation").innerHTML	=	temp[1];
				<%	}	
					if(otReqForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(otReqForm.getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(otReqForm.getPatientDetailsTbl()!=null && otReqForm.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						if(otReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}}
					}	%>
			<%	}if(request.getAttribute("otSheduleBean")!=null){
					otShedulingForm 	=	(OtShedulingTbl) request.getAttribute("otSheduleBean");
					if(otShedulingForm.getEpisodeDetailsTbl()!=null){ %>
						document.getElementById("attendingDoctor").innerHTML =	'<%=util.getDoctorFullName(otShedulingForm.getEpisodeDetailsTbl().getEmpDetailsTbl())%>';
						//document.getElementById("admittingDoctor").innerHTML =	'<%=util.getDoctorFullName(otShedulingForm.getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor())%>';
						document.getElementById("speciality").innerHTML		 =	'<%=otShedulingForm.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
						document.getElementById("admDate").innerHTML	 =	'<%=sdfDate1.format(otShedulingForm.getEpisodeDetailsTbl().getGeneratedTime())%>';
					//	document.getElementById("admDate").innerHTML		 =	'<%=upSdf.format(otShedulingForm.getEpisodeDetailsTbl().getGeneratedDate())%>';
			<%		} 
				}%>
				
				/* -------------------------------Loading values into Form------------------------- */
			<%	if(request.getAttribute("formBean")!=null){
					surBean 	=	(PreAnesthesiaNotesTbl) request.getAttribute("formBean");
					
					if(surBean.getOperativeDiagnosis()!=null ){ 	%>
						
						document.getElementById("opDiag").value				=	'<%= StringEscapeUtils.escapeEcmaScript(surBean.getOperativeDiagnosis()) %>';
				<%	}if(surBean.getProcedures()!=null){  %>
							
						document.getElementById("proc").value				=	'<%=surBean.getProcedures()%>';
				<%	}if(surBean.getAllergies()!=null){  %>
							
						document.getElementById("allergy").value			=	'<%= StringEscapeUtils.escapeEcmaScript(surBean.getAllergies()) %>';
				<%	}if(surBean.getTemp()!=null){ %>
				
						document.getElementById("temp").value				=	'<%=surBean.getTemp()%>';
				<%	}if(surBean.getPulse()!=null){ %>		
						document.getElementById("pulse").value				=	'<%=surBean.getPulse()%>';
				<%	}if(surBean.getRespRate()!=null){ %>		
						document.getElementById("respRate").value			=	'<%=surBean.getRespRate()%>';
				<%	}if(surBean.getBp()!=null ){ %>		
						document.getElementById("bloodPressureSBP").value	=	'<%=surBean.getBp()%>';
				<%	}if(surBean.getBpDbp()!=null ){ %>		
						document.getElementById("bloodPressureDBP").value	=	'<%=surBean.getBpDbp()%>';
				<%	}if(surBean.getHeight()!=null ){ %>		
						document.getElementById("height").value				=	'<%=surBean.getHeight()%>';
				<%	}if(surBean.getWeight()!=null){ %>		
						document.getElementById("weight").value				=	'<%=surBean.getWeight()%>';
				<%	}if(surBean.getSpo2()!=null){ %>		
						document.getElementById("spo2").value				=	'<%=surBean.getSpo2()%>';
				<%	}if(surBean.getSpecify()!=null){ %>		
						document.getElementById("specifySH").value			=	'<%=surBean.getSpecify()%>';
				<%	}if(surBean.getCardiovascularSysRemarks()!=null){  %> 
							
						document.getElementById("cardioNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCardiovascularSysRemarks())%>';
				<%	}if(surBean.getGastrointestinalSysRemarks()!=null){   %> 
								
						document.getElementById("gastroNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getGastrointestinalSysRemarks())%>';
				<%	}if(surBean.getRespiratorySysRemarks()!=null){   %>  
									
						document.getElementById("respSysNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getRespiratorySysRemarks())%>';
				<%	}if(surBean.getMuscleSkeletonSysRemarks()!=null){  %>    
								
						document.getElementById("muscSysNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getMuscleSkeletonSysRemarks())%>';
				<%	}if(surBean.getGenitourinarySysRemarks()!=null){     %>
							
						document.getElementById("geniSysNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getGenitourinarySysRemarks())%>';
				<%	}if(surBean.getCentralNervousSysRemarks()!=null){   %>   
								
						document.getElementById("centralSysNotes").value	=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCentralNervousSysRemarks())%>';
				<%	}if(surBean.getEndocrineSystemRemarks()!=null){    %>   
							
						document.getElementById("endocrineSysNotes").value	=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getEndocrineSystemRemarks())%>';
				<%	}if(surBean.getOtherMedicalHistory()!=null){     %>   
								
						document.getElementById("medHistory").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getOtherMedicalHistory())%>';
				<%	}if(surBean.getMedicationRemarks()!=null){     %>    
							
						document.getElementById("medicationNotes").value	=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getMedicationRemarks())%>';
				<%	}if(surBean.getPrevAnestheticsRemarks()!=null){    %>     
							
						document.getElementById("prevAnestheticsNotes").value	=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPrevAnestheticsRemarks())%>';
				<%	}if(surBean.getCns()!=null){       %>   
								
						document.getElementById("cns").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCns())%>';
				<%	}if(surBean.getCvs()!=null){     %>     
								
						document.getElementById("cvs").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCvs())%>';
				<%	}if(surBean.getRs()!=null){   %>       
							
						document.getElementById("rs").value					=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getRs())%>';
				<%	}if(surBean.getGi()!=null){      %>    
								
						document.getElementById("gi").value					=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getGi())%>';
				<%	}if(surBean.getGu()!=null ){    %>      
							
						document.getElementById("gu").value					=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getGu())%>';
				<%	}if(surBean.getPhyEndocrineSys()!=null){  %>        
								
						document.getElementById("endoSys").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPhyEndocrineSys())%>';
				<%	}if(surBean.getOthers()!=null){       %>   
						
						document.getElementById("others").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getOthers())%>';
				<%	}if(surBean.getAirwayRemarks()!=null){  %>

							
						document.getElementById("airwayNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getAirwayRemarks())%>';
				<%	}if(surBean.getSpineRemarks()!=null){  %>         
							
						document.getElementById("spineNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getSpineRemarks())%>';
				<%	}if(surBean.getCardiacRemarks()!=null){  %>        
							
						document.getElementById("cardiacNotes").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCardiacRemarks())%>';
				<%	}if(surBean.getLungsRemarks()!=null ){ %>         
								
						document.getElementById("lungsNotes").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getLungsRemarks())%>';
				<%	}if(surBean.getOtherFindings()!=null){   %>        
								
						document.getElementById("othersFindings").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getOtherFindings())%>';
				<%	}if(surBean.getLaboratory()!=null){   %>         
								
						document.getElementById("lab").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getLaboratory())%>';
				<%	}if(surBean.getRadiology()!=null){   %>         
							
						document.getElementById("radio").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getRadiology())%>';
				<%	}if(surBean.getDepartmentResults()!=null){ %>           
							
						document.getElementById("dept").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getDepartmentResults())%>';
				<%	}if(surBean.getTreatmentProcRes()!=null ){       %>    
								
						document.getElementById("treatment").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getTreatmentProcRes())%>';
				<%	}if(surBean.getUnits()!=null ){ %>		
						document.getElementById("units").value			=	'<%=surBean.getUnits()%>';		
				<%	}if(surBean.getPreMedication()!=null ){  %>          
							
						document.getElementById("preMed").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPreMedication())%>';
				<%	}if(surBean.getNpoStatus()!=null){    %>        
								
						document.getElementById("npoStatus").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getNpoStatus())%>';
				<%	}if(surBean.getPreOpOthers()!=null){   %>         
							
						document.getElementById("otherOrder").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPreOpOthers())%>';
				<%	}if(surBean.getAnesSpecify()!=null){ %>		
						document.getElementById("specify").value			=	'<%=surBean.getAnesSpecify()%>';
					
				<%	}if(surBean.getComments()!=null){       %>      
								
						document.getElementById("comments").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getComments())%>';
				<%	}if(surBean.getAirway()!=null){  %>
							
						document.getElementById("airwayNotes1").value		=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getAirway())%>';
				<%	}if(surBean.getWeightLoss()!=null){ 
						System.out.println("===jsp----====wtloss====="+surBean.getWeightLoss());%>		
						document.getElementById("wtloss").value				=	'<%=surBean.getWeightLoss()%>';	
				<%	}if(surBean.getMonths()!=null){ %>		
						document.getElementById("months").value				=	'<%=surBean.getMonths()%>';
				
				<%	}if(surBean.getInvestigations()!=null && !surBean.getInvestigations().equals("")){   %> 
						
						document.getElementById("investigations").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getInvestigations())%>';
				<%	}if(surBean.getProblems()!=null){ %>	
						document.getElementById("problems").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getProblems())%>';	
				<%	}if(surBean.getAdvice()!=null){ %>		
						document.getElementById("advice").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getAdvice())%>';		
				<%	}if(surBean.getRisksSpecificPatient()!=null){ %>		
						document.getElementById("risks").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getRisksSpecificPatient())%>';		
				<%	}if(surBean.getRisksExplained()!=null){ %>		
						document.getElementById("risksExp").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getRisksExplained())%>';	
				<%	}if(surBean.getAnaesthesiaCarePlan()!=null){ %>		
						document.getElementById("anaesthesia").value				=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getAnaesthesiaCarePlan())%>';
				<%	}if(surBean.getDm()!=null && surBean.getDm().equals("1") ) {					%>
						document.getElementById("dm").click();	
				<%	}if(surBean.getCad()!=null && surBean.getCad().equals("1") ) {					%>
						document.getElementById("cad").click();	
				<%	}if(surBean.getAsthma()!=null && surBean.getAsthma().equals("1") ) {					%>
						document.getElementById("asthma").click();
				<%	}if(surBean.getHtn()!=null && surBean.getHtn().equals("1") ) {
						System.out.println("=====htnnn=111===="+surBean.getHtn());%>
						document.getElementById("htn").click();		
				<%	}if(surBean.getEpilepsy()!=null && surBean.getEpilepsy().equals("1") ) {					%>
						document.getElementById("epilepsy").click();
				<%	}if(surBean.getCva()!=null && surBean.getCva().equals("1") ) {					%>
						document.getElementById("cva").click();	
				<%	}if(surBean.getIcterus()!=null && surBean.getIcterus().equals("yes") ) {					%>
						document.getElementById("yes1").checked=true;	
				<%	}if(surBean.getIcterus()!=null && surBean.getIcterus().equals("no") ) {					%>
						document.getElementById("no1").checked=true;
				<%	}if(surBean.getPallor()!=null && surBean.getPallor().equals("yes") ) {					%>
						document.getElementById("yes2").checked=true;	
				<%	}if(surBean.getPallor()!=null && surBean.getPallor().equals("no") ) {					%>
						document.getElementById("no2").checked=true;
				<%	}if(surBean.getLymphadenopathy()!=null && surBean.getLymphadenopathy().equals("yes") ) {					%>
						document.getElementById("yes3").checked=true;	
				<%	}if(surBean.getLymphadenopathy()!=null && surBean.getLymphadenopathy().equals("no") ) {					%>
						document.getElementById("no3").checked=true;
				<%	}if(surBean.getEdema()!=null && surBean.getEdema().equals("yes") ) {					%>
						document.getElementById("yes4").checked=true;		
				<%	}if(surBean.getEdema()!=null && surBean.getEdema().equals("no") ) {					%>
						document.getElementById("no4").checked=true;
				<%	}if(surBean.getSga()!=null && surBean.getSga().equals("a") ) {					%>
						document.getElementById("a").checked=true;
				<%	}if(surBean.getSga()!=null && surBean.getSga().equals("b") ) {					%>
						document.getElementById("b").checked=true;
				<%	}if(surBean.getSga()!=null && surBean.getSga().equals("c") ) {					%>
						document.getElementById("c").checked=true;
				<%	}if(surBean.getAnaesthesiaRiskInformationGiven()!=null && surBean.getAnaesthesiaRiskInformationGiven().equals("yes") ) {					%>
						document.getElementById("yes5").checked=true;	
				<%	}if(surBean.getAnaesthesiaRiskInformationGiven()!=null && surBean.getAnaesthesiaRiskInformationGiven().equals("no") ) {					%>
						document.getElementById("no5").checked=true;		
				<%	}if(surBean.getConsentGiven()!=null && surBean.getConsentGiven().equals("yes") ) {	
						System.out.println("======consent given====="+surBean.getConsentGiven());%>
						document.getElementById("yes6").checked=true;	
				<%	}if(surBean.getConsentGiven()!=null && surBean.getConsentGiven().equals("no") ) {					%>
						document.getElementById("no6").checked=true;
				<%	}if(surBean.getTelugu()!=null && surBean.getTelugu().equalsIgnoreCase("1") ) {					%>
						document.getElementById("telugu").click();
				<%	}if(surBean.getEnglish()!=null && surBean.getEnglish().equals("1") ) {					%>
						document.getElementById("english").click();						
				<%	}if(surBean.getDate()!=null){ 
					System.out.println("=====date===="+surBean.getDate());
					System.out.println("=====date===="+upSdf.format(surBean.getDate()));
					%>		
						document.getElementById("toDate").value				=	'<%=upSdf.format(surBean.getDate())%>';	
						console.log("-------------toDate---------"+document.getElementById("toDate").value);
				<%		System.out.println("===== after if date===="+upSdf.format(surBean.getDate()));
				}if(surBean.getTime()!=null){ %>		
						document.getElementById("startTime").value				=	'<%=surBean.getTime()%>';
				<%	}if(surBean.getDoctorname()!=null){  %>
						document.getElementById("doctorname").value	=	'<%=surBean.getDoctorname()%>';
				<%	}if(surBean.getGeneratedBy()!=null){  %>
						document.getElementById("generatedBy").value	=	'<%=surBean.getGeneratedBy()%>';
				<%	}if(surBean.getGeneratedDate()!=null) {	%>
						document.getElementById("generatedDate").value	=	'<%=sdfDate1.format(surBean.getGeneratedDate())%>';
				<%	}
					if(surBean.getSmoking()!=null && surBean.getSmoking().equals("1") ) {					%>
						document.getElementById("smoking").click();	
				<%	} if(surBean.getDrugUse()!=null && surBean.getDrugUse().equals("1")) {			%>
						document.getElementById("drugsUse").click();	
				<%	} if(surBean.getAlcohol()!=null && surBean.getAlcohol().equals("1")) {			%>
						document.getElementById("alcohol").click();	
				<%	} if(surBean.getPtAdvisedRegBt()!=null && surBean.getPtAdvisedRegBt().equals("1")) {				%>
						document.getElementById("ptAdvise").click();	
				<%	} if(surBean.getAbtsForExcDon()!=null && surBean.getAbtsForExcDon().equals("1")) {			%>
						document.getElementById("abts").click();	
				<%	}if(surBean.getTH()!=null && surBean.getTH().equals("1")) {					%>
						document.getElementById("th").click();	
				<%	} if(surBean.getTC()!=null && surBean.getTC().equals("1")) {			%>
						document.getElementById("tc").click();	
				<%	} if(surBean.getGeneral()!=null && surBean.getGeneral().equals("1")) {			%>
						document.getElementById("general").click();	
				<%	} if(surBean.getRegional()!=null && surBean.getRegional().equals("1")) {				%>
						document.getElementById("regional").click();	
				<%	} if(surBean.getMac()!=null && surBean.getMac().equals("1")) {			%>
						document.getElementById("mac").click();	
				<%	}if(surBean.getSpinal()!=null && surBean.getSpinal().equals("1")) {					%>
						document.getElementById("spinal").click();	
				<%	} if(surBean.getEpidural()!=null && surBean.getEpidural().equals("1")) {			%>
						document.getElementById("epidural").click();	
				<%	} if(surBean.getLocal()!=null && surBean.getLocal().equals("1")) {			%>
						document.getElementById("local").click();	
				<%	} if(surBean.getPnb()!=null && surBean.getPnb().equals("1")) {				%>
						document.getElementById("pnb").click();	
				<%	} if(surBean.getAnesOthers()!=null && surBean.getAnesOthers().equals("1")) {			%>
						document.getElementById("othersAnesthesia").click();	
				<%	}if(surBean.getAsaClassI()!=null && surBean.getAsaClassI().equals("1")) {					%>
						document.getElementById("i").click();	
				<%	} if(surBean.getAsaClassIi()!=null && surBean.getAsaClassIi().equals("1")) {			%>
						document.getElementById("ii").click();	
				<%	} if(surBean.getAsaClassIii()!=null && surBean.getAsaClassIii().equals("1")) {			%>
						document.getElementById("iii").click();	
				<%	} if(surBean.getAsaClassIv()!=null && surBean.getAsaClassIv().equals("1")) {				%>
						document.getElementById("iv").click();	
				<%	} if(surBean.getAsaClassV()!=null && surBean.getAsaClassV().equals("1")) {			%>
						document.getElementById("v").click();	
				<%	}if(surBean.getAsaClass6e()!=null && surBean.getAsaClass6e().equals("1")) {					%>
						document.getElementById("6E").click();	
				<%	}if(surBean.getVentilate()!=null && surBean.getVentilate().equals("1") ) {
						System.out.println("=====getVentilate====="+surBean.getVentilate());%>
						document.getElementById("ventilate").click();		
				<%	} if(surBean.getAnaestehsiaPlanDisPt()!=null && surBean.getAnaestehsiaPlanDisPt().equals("1")) {			%>
						document.getElementById("ansPlan").click();	
				<%	} if(surBean.getRisksAndBenefitsDis()!=null && surBean.getRisksAndBenefitsDis().equals("1")) {			%>
						document.getElementById("risk").click();	
				<%	} if(surBean.getAllQuestionsAns()!=null && surBean.getAllQuestionsAns().equals("1")) {				%>
						document.getElementById("allQues").click();	
				<%	} if(surBean.getInvasiveMonitExp()!=null && surBean.getInvasiveMonitExp().equals("1")) {			%>
						document.getElementById("invasive").click();
				
				<%	}if(surBean.getEcogStatus()!=null){ %>	
						$("select[name='ecogStatus'] option[value='<%=surBean.getEcogStatus()%>']").attr("selected", true);			
						//$("#ecogStatus  option[value='<%=surBean.getEcogStatus()%>']").attr("selected",true);
						//$("#ecogStatus  option[value!='<%=surBean.getEcogStatus()%>']").attr("disabled","disabled");				
						//document.getElementById("ecogStatus").value				=	'<%=surBean.getEcogStatus()%>';
				<%	}if(surBean.getPtt()!=null && !surBean.getPtt().equals("")){   %> 
						document.getElementById("ptt").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPtt())%>';
				<%	}if(surBean.getInr()!=null && !surBean.getInr().equals("")){   %> 
						document.getElementById("inr").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getInr())%>';
				<%	}if(surBean.getHb()!=null && !surBean.getHb().equals("")){   %> 
						document.getElementById("hb").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getHb())%>';
				<%	}if(surBean.getWbc()!=null && !surBean.getWbc().equals("")){   %> 
						document.getElementById("wbc").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getWbc())%>';
				<%	}if(surBean.getPlatelets()!=null && !surBean.getPlatelets().equals("")){   %> 
						document.getElementById("platelets").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getPlatelets())%>';
				<%	}if(surBean.getBloodgroup()!=null && !surBean.getBloodgroup().equals("")){   %> 
						document.getElementById("bloodgroup").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getBloodgroup())%>';
				<%	}if(surBean.getCue()!=null && !surBean.getCue().equals("")){   %> 
						document.getElementById("cue").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getCue())%>';
				<%	}if(surBean.getBloodurea()!=null && !surBean.getBloodurea().equals("")){   %> 
						document.getElementById("bloodurea").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getBloodurea())%>';
				<%	}if(surBean.getSerumcreatinine()!=null && !surBean.getSerumcreatinine().equals("")){   %> 
						document.getElementById("serumcreatinine").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getSerumcreatinine())%>';
				<%	}if(surBean.getSerumelectrolytes()!=null && !surBean.getSerumelectrolytes().equals("")){   %> 
						document.getElementById("serumelectrolytes").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getSerumelectrolytes())%>';
				<%	}if(surBean.getHbsag()!=null && !surBean.getHbsag().equals("")){   %> 
						document.getElementById("hbsag").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getHbsag())%>';
				<%	}if(surBean.getHiv()!=null && !surBean.getHiv().equals("")){   %> 
						document.getElementById("hiv").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getHiv())%>';
				<%	}if(surBean.getHcv()!=null && !surBean.getHcv().equals("")){   %> 
						document.getElementById("hcv").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getHcv())%>';
				<%	}if(surBean.getEcg()!=null && !surBean.getEcg().equals("")){   %> 
						document.getElementById("ecg").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getEcg())%>';
				<%	}if(surBean.getEcho()!=null && !surBean.getEcho().equals("")){   %> 
						document.getElementById("echo").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getEcho())%>';
				<%	}if(surBean.getLft()!=null && !surBean.getLft().equals("")){   %> 
						document.getElementById("lft").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getLft())%>';
				<%	}if(surBean.getTsh()!=null && !surBean.getTsh().equals("")){   %> 
						document.getElementById("tsh").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getTsh())%>';
				<%	}if(surBean.getXraychest()!=null && !surBean.getXraychest().equals("")){   %> 
						document.getElementById("xraychest").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getXraychest())%>';
				<%	}if(surBean.getOtherspecificinvest()!=null && !surBean.getOtherspecificinvest().equals("")){   %> 
						document.getElementById("specificInevestigation").value			=	'<%=StringEscapeUtils.escapeEcmaScript(surBean.getOtherspecificinvest())%>';
				<%	}
				
					//Vector listOfItems	 	= 	new Vector();
					try {
						if(surBean.getCardiovascularSys() != null) {
							String str 			= 	surBean.getCardiovascularSys();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='cardio'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getGastrointestinalSystem() != null) {
							String str 			= 	surBean.getGastrointestinalSystem();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='gastro'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getRespiratorySys() != null) {
							String str 			= 	surBean.getRespiratorySys();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='respSys'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getMuscleSkeletonSys() != null) {
							String str 			= 	surBean.getMuscleSkeletonSys();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='muscSys'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getGenitourinarySys() != null) {
							String str 			= 	surBean.getGenitourinarySys();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='geniSys'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getCentralNervousSys() != null) {
							String str 			= 	surBean.getCentralNervousSys();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='centralSys'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getEndocrineSystem() != null) {
							String str 			= 	surBean.getEndocrineSystem();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='endocrineSys'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getMedicationDesc() != null) {
							String str 			= 	surBean.getMedicationDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='medication'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getPrevAnestheticsDesc() != null) {
							String str 			= 	surBean.getPrevAnestheticsDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='prevAnesthetics'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getAirwayDesc() != null) {
							String str 			= 	surBean.getAirwayDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='airway'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						}
						if(surBean.getSpineDesc() != null) {
							String str 			= 	surBean.getSpineDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='spine'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						}	
						if(surBean.getCardiacDesc() != null) {
							String str 			= 	surBean.getCardiacDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='cardiac'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
						if(surBean.getLungsDesc() != null) {
							String str 			= 	surBean.getLungsDesc();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>
								$("select[name='lungs'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
				<%			}
						} 
					} catch (Exception e) {
						e.printStackTrace();
					}
					if(surBean.getSignOff()!=null && surBean.getSignOff().equals("1")){	%>
						disableField();
				<%	}	
				}		%>

				 var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValues+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValues+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
			}
			
			function createThumbNailForPhoto(imag){

				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			 function labResults(){
					var patId=document.getElementById("patientId").value;
					//alert(patId);
					var epid=document.getElementById("visit").value;
					//alert(epid);
					var url='labResultsTreeView.jsp?patientId='+document.getElementById("patientId").value+'&episodeId='+document.getElementById('visit').value;
					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:990; dialogHeight:680; dialogLeft:80px; dialogTop:40px;');
			}
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pre Anaesthesia Notes', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					self.close();
					//window.opener.location.reload();
			<%	}String category="";
				 if(request.getAttribute("patientCategory")!= null && !request.getAttribute("patientCategory").equals("")){
				category = request.getAttribute("patientCategory").toString();%>
				document.getElementById("payrCategory").innerHTML       =   '<%=category%>';	
			<%  } %>
				loadValues();
			});
			
			function disableField(){
				document.getElementById("opDiag").readOnly	=	true;
				document.getElementById("proc").readOnly	=	true;
				document.getElementById("allergy").readOnly	=	true;
				document.getElementById("temp").readOnly	=	true;
				document.getElementById("pulse").readOnly	=	true;
				document.getElementById("respRate").readOnly	=	true;
				document.getElementById("bloodPressureSBP").readOnly	=	true;
				document.getElementById("bloodPressureDBP").readOnly	=	true;
				document.getElementById("height").readOnly	=	true;
				document.getElementById("weight").readOnly	=	true;
				document.getElementById("spo2").readOnly	=	true;
				document.getElementById("specifySH").readOnly	=	true;
				document.getElementById("cardioNotes").readOnly	=	true;
				document.getElementById("gastroNotes").readOnly	=	true;
				document.getElementById("respSysNotes").readOnly	=	true;
				document.getElementById("muscSysNotes").readOnly	=	true;
				document.getElementById("geniSysNotes").readOnly	=	true;
				document.getElementById("centralSysNotes").readOnly	=	true;
				document.getElementById("endocrineSysNotes").readOnly	=	true;
				document.getElementById("medHistory").readOnly	=	true;
				document.getElementById("medicationNotes").readOnly	=	true;
				document.getElementById("prevAnestheticsNotes").readOnly	=	true;
				document.getElementById("cns").readOnly	=	true;
				document.getElementById("cvs").readOnly	=	true;
				document.getElementById("rs").readOnly	=	true;
				document.getElementById("gi").readOnly	=	true;
				document.getElementById("gu").readOnly	=	true;
				document.getElementById("endoSys").readOnly	=	true;
				document.getElementById("others").readOnly	=	true;
				document.getElementById("airwayNotes").readOnly	=	true;
				document.getElementById("airwayNotes1").readOnly= true;
				document.getElementById("spineNotes").readOnly	=	true;
				document.getElementById("cardiacNotes").readOnly	=	true;
				document.getElementById("lungsNotes").readOnly	=	true;
				document.getElementById("othersFindings").readOnly	=	true;
				document.getElementById("lab").readOnly	=	true;
				document.getElementById("radio").readOnly	=	true;
				document.getElementById("dept").readOnly	=	true;
				document.getElementById("treatment").readOnly	=	true;
				document.getElementById("units").readOnly	=	true;
				document.getElementById("preMed").readOnly	=	true;
				document.getElementById("npoStatus").readOnly	=	true;
				document.getElementById("otherOrder").readOnly	=	true;
				document.getElementById("specify").readOnly	=	true;
				document.getElementById("comments").readOnly	=	true;
				document.getElementById("smoking").readOnly	=	true;
				document.getElementById("drugsUse").readOnly	=	true;
				document.getElementById("alcohol").readOnly	=	true;
				document.getElementById("ptAdvise").readOnly	=	true;
				document.getElementById("abts").readOnly	=	true;
				document.getElementById("th").readOnly	=	true;
				document.getElementById("tc").readOnly	=	true;
				document.getElementById("general").readOnly	=	true;
				document.getElementById("regional").readOnly	=	true;
				document.getElementById("mac").readOnly	=	true;
				document.getElementById("spinal").readOnly	=	true;
				document.getElementById("epidural").readOnly	=	true;
				document.getElementById("local").readOnly	=	true;
				document.getElementById("pnb").readOnly	=	true;
				document.getElementById("othersAnesthesia").readOnly	=	true;
				document.getElementById("i").readOnly	=	true;
				document.getElementById("ii").readOnly	=	true;
				document.getElementById("iii").readOnly	=	true;
				document.getElementById("iv").readOnly	=	true;
				document.getElementById("v").readOnly	=	true;
				document.getElementById("6E").readOnly	=	true;
				document.getElementById("ansPlan").readOnly	=	true;
				document.getElementById("ventilate").readOnly =	true;
				document.getElementById("risk").readOnly	=	true;
				document.getElementById("allQues").readOnly	=	true;
				document.getElementById("invasive").readOnly	=	true;
				document.getElementById("cardio").disabled	=	true;
				document.getElementById("gastro").disabled	=	true;
				document.getElementById("respSys").disabled	=	true;
				document.getElementById("muscSys").disabled	=	true;
				document.getElementById("geniSys").disabled	=	true;
				document.getElementById("centralSys").disabled	=	true;
				document.getElementById("endocrineSys").disabled	=	true;
				document.getElementById("medication").disabled	=	true;
				document.getElementById("prevAnesthetics").disabled	=	true;
				document.getElementById("airway").disabled	=	true;
				document.getElementById("spine").disabled	=	true;
				document.getElementById("cardiac").disabled	=	true;
				document.getElementById("lungs").disabled	=	true;
				document.getElementById("htn").disabled	=	true;
				document.getElementById("dm").disabled	=	true;
				document.getElementById("cad").disabled	=	true;
				document.getElementById("asthma").disabled	=	true;
				document.getElementById("epilepsy").disabled	=	true;
				document.getElementById("cva").disabled	=	true;
				document.getElementById("yes1").disabled	=	true;
				document.getElementById("no1").disabled	=	true;
				document.getElementById("yes2").disabled	=	true;
				document.getElementById("no2").disabled	=	true;
				document.getElementById("yes3").disabled	=	true;
				document.getElementById("no3").disabled	=	true;
				document.getElementById("yes4").disabled	=	true;
				document.getElementById("no4").disabled	=	true;
				document.getElementById("yes5").disabled	=	true;
				document.getElementById("no5").disabled	=	true;
				document.getElementById("yes6").disabled	=	true;
				document.getElementById("no6").disabled	=	true;
				document.getElementById("a").disabled	=	true;
				document.getElementById("b").disabled	=	true;
				document.getElementById("c").disabled	=	true;
				document.getElementById("wtloss").disabled	=	true;
				document.getElementById("months").disabled	=	true;
				document.getElementById("ecogStatus").disabled	=	true;
				//document.getElementById("airwayNotes").disabled	=	true;
				//document.getElementById("airwayNotes1").disabled	=	true;
				//document.getElementById("investigations").disabled	=	true;
				//document.getElementById("problems").disabled	=	true;
				//document.getElementById("advice").disabled	=	true;
				//document.getElementById("risks").disabled	=	true;
				document.getElementById("risksExp").disabled	=	true;
				//document.getElementById("anaesthesia").disabled	=	true;
				document.getElementById("toDate").disabled	=	true;
				document.getElementById("startTime").disabled	=	true;
				document.getElementById("doctorname").disabled	=	true;
				document.getElementById("inr").readOnly		=	true;
				document.getElementById("problems").readOnly		=	true;
				document.getElementById("investigations").readOnly		=	true;
				document.getElementById("specificInevestigation").readOnly		=	true;
				document.getElementById("advice").readOnly		=	true;
				//document.getElementById("inr").disabled		=	true;
				document.getElementById("ptt").readOnly		=	true;
				document.getElementById("hb").readOnly		=	true;
				document.getElementById("wbc").readOnly		=	true;
				document.getElementById("platelets").readOnly		=	true;
				document.getElementById("bloodgroup").readOnly		=	true;
				document.getElementById("cue").readOnly		=	true;
				document.getElementById("bloodurea").readOnly		=	true;
				document.getElementById("serumcreatinine").readOnly		=	true;
				document.getElementById("serumelectrolytes").readOnly		=	true;
				document.getElementById("hbsag").readOnly		=	true;
				document.getElementById("hiv").readOnly		=	true;
				document.getElementById("hcv").readOnly		=	true;
				document.getElementById("xraychest").readOnly		=	true;
				document.getElementById("ecg").readOnly		=	true;
				document.getElementById("echo").readOnly		=	true;
				document.getElementById("lft").readOnly		=	true;
				document.getElementById("tsh").readOnly		=	true;
				document.getElementById("anaesthesia").readOnly	=	true;
				document.getElementById("risks").readOnly	=	true;
			}
			function enable(val){
				if(val=='No'){
					document.getElementById("yes1").checked = false;
				}else{
					document.getElementById("no1").checked = false;
				}
			}
			function enable1(val){
				if(val=='No'){
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("yes2").checked = false;
				}else{
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("no2").checked = false;
				}
			}
			function enable2(val){
				if(val=='No'){
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("yes3").checked = false;
				}else{
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("no3").checked = false;
				}
			}
			function enable3(val){
				if(val=='No'){
					document.getElementById("yes4").checked = false;
				}else{
					document.getElementById("no4").checked = false;
				}
			}
			function enable4(val){
				if(val=='a'){
					document.getElementById("b").checked = false;
					document.getElementById("c").checked = false;
				}else if(val=='b'){
					document.getElementById("a").checked = false;
					document.getElementById("c").checked = false;
				}else{
					document.getElementById("a").checked = false;
					document.getElementById("b").checked = false;
				}
			}
			function enable5(val){
				if(val=='No'){
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("yes5").checked = false;
				}else{
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("no5").checked = false;
				}
			}
			
			function enable6(val){
				if(val=='No'){
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("yes6").checked = false;
				}else{
					//document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("no6").checked = false;
				}
			}
			function printForm(){
				var url='preAnesthesiaPrint.jsp';
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:650;dialogLeft:150px; dialogTop:70px;');
			}
			function closeForm(){
				window.opener.location.reload();
				//self.close();
			}
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3 id="titletxt1">Pre Anaesthesia Notes</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otAnesWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										<td width="20%" rowspan="6" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>OT Scheduling Id</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
									</tr>
									<tr>
										<td>Speciality </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="speciality" name="speciality" value=""></label></strong></td>
										<td>Attending Doctor</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="attendingDoctor" name="attendingDoctor" value=""></label></strong></td>
										<td>Category</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="payrCategory" name="payrCategory" value=""></label></strong></td>
									</tr>
									<tr>
										<td>Admission Date</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="admDate" name="admDate" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dischargeDate" name="dischargeDate" value=""></label></strong></td>
										<td align="left" width="12%">Nursing Station/Bed </td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label>/<label id="room" name="room" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
						<td width="50%" align="right">Operative Diagnosis</td>
						<%if(surBean!=null && surBean.getOperativeDiagnosis()!=null ){ 
						String comment="";
						comment=surBean.getOperativeDiagnosis().replace("/n","");	
						String note = comment; 
						%>
						<td><textarea name="opDiag" id="opDiag"
								class="input_field_medium " style="overflow: auto"
								maxlength="1000" rows="3" cols="30"><%=note%></textarea></td>
				<%	}else if(otReqForm!=null && otReqForm.getDiagnosis()!=null && !otReqForm.getDiagnosis().equals("null")){ 
						String comment="";
						comment=otReqForm.getDiagnosis();	
						String note = comment;%>
						<td><textarea name="opDiag" id="opDiag"
								class="input_field_medium " style="overflow: auto"
								maxlength="1000" rows="3" cols="30"><%=note%></textarea></td>
				<%	}else{%>
					<td><textarea name="opDiag" id="opDiag"
								class="input_field_medium " style="overflow: auto"
								maxlength="1000" rows="3" cols="30"></textarea></td>
				<%}%>
						
					</tr>
						<tr>
							<td  width="50%" align="right">Procedures</td>
								<%	if(surBean!=null && surBean.getProcedures()!=null){  
						String comments1="";
						comments1=surBean.getProcedures();	
						String note2 = comments1;%>
							<td>
								<textarea name="proc" id="proc" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"><%=note2%></textarea>
							</td>
						<%	}else if(otReqForm!=null && otReqForm.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !otReqForm.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("null")){ 
						String comments1="";
						comments1=otReqForm.getMsMatServiceHeaderSpTbl().getMaterialDesc();	
						String note2 = comments1;%>
						<td>
								<textarea name="proc" id="proc" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"><%=note2%></textarea>
							</td>
						<%} else {%>
						<td>
								<textarea name="proc" id="proc" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						<%}%>
						</tr>
						<tr>
							<td  width="50%" align="right">Allergies</td>
							<td>
								<textarea name="allergy" id="allergy" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Vital Signs</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Temp</td>
							<td width="25%" align="left">
								<input  id="temp" size="6" maxlength="4" name="temp" class="input_field_medium validate[custom[amount],maxSize[4]]" />Degree Celsius
							</td>
							<td align="right" width="25%">Pulse</td>
							<td width="25%" align="left">
								<input  id="pulse" size="6" maxlength="5" name="pulse" class="input_field_medium validate[custom[amount],maxSize[5]]" />beats / Min
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Resp Rate</td>
							<td width="25%" align="left">
								<input  id="respRate" size="6" maxlength="5" name="respRate" class="input_field_medium validate[custom[amount],maxSize[5]]" />breaths / Min
							</td>
							<td align="right" width="25%">BP</td>
							<td width="25%" align="left">
								<input type="text" id="bloodPressureSBP" size="3" maxlength="5" name="bloodPressureSBP" class="input_field_medium validate[custom[amount],maxSize[5]]"/>SBP - mmHg / 
								<input type="text" id="bloodPressureDBP" size="3" name="bloodPressureDBP" maxlength="5" class="input_field_medium validate[custom[amount],maxSize[5]]"/>DBP - mmHg
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Height</td>
							<td width="25%" align="left">
								<input id="height" size="6" maxlength="5" name="height" class="input_field_medium validate[custom[amount],maxSize[5]]" />Cms.
							</td>
							<td align="right" width="25%">Weight</td>
							<td width="25%" align="left">
								<input id="weight" size="6" maxlength="5" name="weight" class="input_field_medium validate[custom[amount],maxSize[5]]"/>Kg.
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right">spo2</td>
							<td colspan="2" align="left">
								<input  id="spo2" size="11" name="spo2" maxlength="5" class="input_field_medium validate[custom[amount],maxSize[5]]"/>  %
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Social History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Smoking</td>
							<td width="25%" align="left">
								<input type="checkbox" id="smoking" name="smoking"/>
							</td>
							<td align="right" width="25%">Drug Use</td>
							<td width="25%" align="left">
								<input type="checkbox" id="drugsUse" name="drugsUse"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Alcohol</td>
							<td width="25%" align="left">
								<input type="checkbox" id="alcohol" name="alcohol" />
							</td>
							<td align="right" width="25%">Specify</td>
							<td width="25%" align="left">
								<input id="specifySH" name="specifySH" class="input_field_medium"/>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Review Of Systems</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Cardiovascular System</td>
							<td width="25%" align="left">
								<select id="cardio" name="cardio" class="input_field_mdropdown " multiple="multiple" size="5" >
									<option value="WNL">WNL</option>
									<option value="Angina">Angina</option>
									<option value="MI">MI</option>
									<option value="CHF">CHF</option>
									<option value="MVP">MVP</option>
									<option value="Valvular Stenosis">Valvular Stenosis</option>
									<option value="Insufficiency">Insufficiency</option>
									<option value="Congenital Birth Defect">Congenital Birth Defect</option>
									<option value="Implantable Device">Implantable Device</option>
									<option value="HTN">HTN</option>
									<option value="ASD">ASD</option>
									<option value="VSD">VSD</option>
									<option value="PIO">PIO</option>
									<option value="Carotid Disease">Carotid Disease</option>
									<option value="Arotic Disease">Arotic Disease</option>
									<option value="Arrythmias">Arrythmias</option>
									<option value="Syncope">Syncope</option>
									<option value="Others">Others</option>
								</select>	
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="cardioNotes" id="cardioNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Gastrointestinal System</td>
							<td width="25%" align="left">
								<select id="gastro" name="gastro" class="input_field_mdropdown "  multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="Hepatitis">Hepatitis</option>
									<option value="Cirrhosis">Cirrhosis</option>
									<option value="worm infection">worm infection</option>
									<option value="Ulcers">Ulcers</option>
									<option value="Cholecystitis">Cholecystitis</option>
									<option value="Cholelithiasis">Cholelithiasis</option>
									<option value="Bleeding Problem">Bleeding Problem</option>
									<option value="Others">Others</option>
								</select>	
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="gastroNotes" id="gastroNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Respiratory System</td>
							<td width="25%" align="left">
								<select id="respSys" name="respSys" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="Tuberculosis">Tuberculosis</option>
									<option value="Pneumonia">Pneumonia</option>
									<option value="COPD">COPD</option>
									<option value="Broncial Asthma">Broncial Asthma</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="respSysNotes" id="respSysNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Musc. and Skeleton System</td>
							<td width="25%" align="left">
								<select id="muscSys" name="muscSys" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="Mysthenia Gravis">Mysthenia Gravis</option>
									<option value="Muscular Dystropy">Muscular Dystropy</option>
									<option value="Paraplegia">Paraplegia</option>
									<option value="Quadriplegia">Quadriplegia</option>
									<option value="Ghemiplegia">Ghemiplegia</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="muscSysNotes" id="muscSysNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Genitourinary System</td>
							<td width="25%" align="left">
								<select id="geniSys" name="geniSys" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="Congenital Defects">Congenital Defects</option>
									<option value="UTI">UTI</option>
									<option value="Polycystic Kidney">Polycystic Kidney</option>
									<option value="ARF">ARF</option>
									<option value="CRF">CRF</option>
									<option value="Pyelonephritis">Pyelonephritis</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="geniSysNotes" id="geniSysNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Central Nervous System</td>
							<td width="25%" align="left">
								<select id="centralSys" name="centralSys" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="Seizures">Seizures</option>
									<option value="LOC">LOC</option>
									<option value="Multiple Scelerosis">Multiple Scelerosis</option>
									<option value="Drepression">Drepression</option>
									<option value="Mania">Mania</option>
									<option value="Schizophernia">Schizophernia</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="centralSysNotes" id="centralSysNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Endocrine System</td>
							<td width="25%" align="left">
								<select id="endocrineSys" name="endocrineSys" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="WNL">WNL</option>
									<option value="NIDDM">NIDDM</option>
									<option value="IDDM">IDDM</option>
									<option value="Hyperthyroidism">Hyperthyroidism</option>
									<option value="Hypothyroidism">Hypothyroidism</option>
									<option value="Parathyroidism">Parathyroidism</option>
									<option value="Cushings Syndrome">Cushings Syndrome</option>
									<option value="Obesity">Obesity</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Details / Remarks</td>
							<td width="25%" align="left">
								<textarea name="endocrineSysNotes" id="endocrineSysNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Past History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td  align="center">
								HTN	<input type="checkbox" id="htn" name="htn"/>
							</td>
							<td  align="center">
								DM	<input type="checkbox" id="dm" name="dm"/>
							</td>
							<td colspan="2"  align="center">
								CAD	<input type="checkbox" id="cad" name="cad"/>
							</td>
							
						</tr>
						<tr>
							<td  align="center">
								Asthma<input type="checkbox" id="asthma" name="asthma"/>
							</td>
							<td  align="center">
								Epilepsy<input type="checkbox" id="epilepsy" name="epilepsy"/>
							</td>
							<td colspan="2" align="center">
								CVA <input type="checkbox" id="cva" name="cva"/>
							</td>
							
						</tr>
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Other Medical History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right" width="50%">Other Medical History</td>
							<td width="50%" align="left" colspan="2">
								<textarea name="medHistory" id="medHistory" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Medication History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Medication</td>
							<td width="25%" align="left">
								<select id="medication" name="medication" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="Anti hypertensive">Anti hypertensive</option>
									<option value="Anti platelets">Anti platelets</option>
									<option value="Digoxin">Digoxin</option>
									<option value="Anti histamines">Anti histamines</option>
									<option value="Antibiotics">Antibiotics</option>
									<option value="anti convulsants">anti convulsants</option>
									<option value="NSAIDs">NSAIDs</option>
									<option value="Anti depressants">Anti depressants</option>
									<option value="Anti Anxiety">Anti Anxiety</option>
									<option value="Oral Hypoglecimic">Oral Hypoglecimic</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="medicationNotes" id="medicationNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Previous Anesthetics</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Previous Anesthetics</td>
							<td width="25%" align="left">
								<select id="prevAnesthetics" name="prevAnesthetics" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="GA">GA</option>
									<option value="SA">SA</option>
									<option value="SA+Epi">SA+Epi</option>
									<option value="Local">Local</option>
									<option value="Block">Block</option>
									<option value="IV Sedation">IV Sedation</option>
									<option value="MAC">MAC</option>
									<option value="Adverse Reaction">Adverse Reaction</option>
									<option value="Others">Others</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="prevAnestheticsNotes" id="prevAnestheticsNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Physical Examination</legend>
								</fieldset>
							</td>
						</tr>
						<tr >
							<td  colspan="2" align="center">   Icterus
								<input type="radio" id= "yes1" value="Yes" name="statusIcterus" onclick="enable(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >Yes</label>
								<input type="radio" id= "no1" value="No" name="statusIcterus" onclick="enable(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >No</label>
							</td>	
							<td colspan="2" align="center"> Pallor
								<input type="radio" id= "yes2" value="Yes" name="statusPallor" onclick="enable1(this.value)" class="input_field validate[optional]" >
								<label for = "form1_no" >Yes</label>
								<input type="radio" id= "no2" value="No" name="statusPallor" onclick="enable1(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >No</label>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="center"> Lymphadenopathy
								<input type="radio" id= "yes3" value="Yes" name="statusLymphadenopathy" onclick="enable2(this.value)" class="input_field validate[optional]" >
								<label for = "form1_no" >Yes</label>
								<input type="radio" id= "no3" value="No" name="statusLymphadenopathy" onclick="enable2(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >No</label>
							</td>
							<td colspan="2"  align="center"> Edema
								<input type="radio" id= "yes4" value="Yes" name="statusEdema" onclick="enable3(this.value)" class="input_field validate[optional]" >
								<label for = "form1_no" >Yes</label>
								<input type="radio" id= "no4" value="No" name="statusEdema" onclick="enable3(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >No</label>
							</td>
						</tr>
						
						<tr>
							<td colspan="3"  align="center"> SGA   &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;  A
								<input type="radio" id= "a" value="a" name="statusa" onclick="enable4(this.value)" class="input_field validate[optional]"/>&nbsp; &nbsp; B 
								<input type="radio" id= "b" value="b" name="statusb" onclick="enable4(this.value)" class="input_field validate[optional]"/>&nbsp; &nbsp; C
								<input type="radio" id= "c" value="c" name="statusc" onclick="enable4(this.value)" class="input_field validate[optional]"/>
							</td>
						</tr>	
						<tr>
							<td align="right" >Wt.Loss:</td>
							<td align="left">
								<input  id="wtloss"  maxlength="3" name="wtloss" class="input_field validate[custom[amount],maxSize[3]]" />Kgs in
							</td>
							<td colspan="2" align="left">
								<input  id="months" maxlength="3" name="months" class="input_field validate[custom[amount],maxSize[3]]"/>Months
							</td>
						</tr>
						<tr>
							<td align="right" width="25%" >ECOG Status </td>
							<td  align="left" width="25%">
								<select id="ecogStatus" name="ecogStatus"  >
									<option value="0">0</option>
									<option value="1">1</option>
									<option value="2">2</option>
									<option value="3">3</option>
									<option value="4">4</option>
									<option value="5">5</option>
								</select>
							</td>
							<td width="25%" align="right" >AirWay</td>
							<td  width="25%" align="left">
								<textarea name="airwayNotes" id="airwayNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						
						<tr>
							<td align="right" width="25%">CNS</td>
							<td width="25%" align="left">
								<textarea name="cns" id="cns" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td align="right" width="25%">CVS</td>
							<td width="25%" align="left">
								<textarea name="cvs" id="cvs" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">RS</td>
							<td width="25%" align="left">
								<textarea name="rs" id="rs" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td align="right" width="25%">GI</td>
							<td width="25%" align="left">
								<textarea name="gi" id="gi" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">GU</td>
							<td width="25%" align="left">
								<textarea name="gu" id="gu" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td align="right" width="25%">Endocrine System</td>
							<td width="25%" align="left">
								<textarea name="endoSys" id="endoSys" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Others</td>
							<td width="25%" align="left">
								<textarea name="others" id="others" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td></td><td></td>
						</tr>
						<tr>
							<td align="right" width="25%">Airway</td>
							<td width="25%" align="left">
								<select id="airway" name="airway" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="MP1">MP 1 (Mouth Opening >3 Fingers)</option>
									<option value="MP2">MP 2 (Mouth Opening >2 Fingers)</option>
									<option value="MP3">MP 3 (Restricted)</option>
									<option value="MP4">MP 4 (Difficulty Airway)</option>
									<option value="MP5">MP 5 (Neck Movement Restricted)</option>
									<option value="Overbite">Overbite</option>
									<option value="MH distance">MH distance</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="airwayNotes1" id="airwayNotes1" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Spine</td>
							<td width="25%" align="left">
								<select id="spine" name="spine" class="input_field_mdropdown " multiple="multiple" size="5">
									<option value="Grade 1">Grade 1</option>
									<option value="Grade 2">Grade 2</option>
									<option value="Grade 3">Grade 3</option>
									<option value="Grade 4">Grade 4</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="spineNotes" id="spineNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Cardiac</td>
							<td width="25%" align="left">
								<select id="cardiac" name="cardiac" class="input_field_mdropdown " multiple="multiple" size="4">
									<option value="S1 S2 Normal">S1 S2 Normal</option>
									<option value="Systolic Murmur">Systolic Murmur</option>
									<option value="Diastolic Murmur">Diastolic Murmur</option>
									<option value="JVP">JVP</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="cardiacNotes" id="cardiacNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Lungs(Added Sounds)</td>
							<td width="25%" align="left">
								<select id="lungs" name="lungs" class="input_field_mdropdown " multiple="multiple" size="4">
									<option value="Crepts">Crepts</option>
									<option value="Ronchi">Ronchi</option>
									<option value="Rub">Rub</option>
									<option value="Conducted Sounds">Conducted Sounds</option>
								</select>
							</td>
							<td align="right" width="25%">Remarks</td>
							<td width="25%" align="left">
								<textarea name="lungsNotes" id="lungsNotes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Other Findings</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Others</td>
							<td width="50%" align="left">
								<textarea name="othersFindings" id="othersFindings" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table>					
						<tr>
							<td colspan="4">
								<fieldset class="step">
									<legend>Investigation</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Laboratory</td>
							<td width="25%" align="left">
								<textarea name="lab" id="lab" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">Radiology</td>
							<td width="25%" align="right">
								<textarea name="radio" id="radio" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Department Results</td>
							<td width="50%" align="left">
								<textarea name="dept" id="dept" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="50%">Treatment/Procedure Results</td>
							<td width="50%" align="left">
								<textarea name="treatment" id="treatment" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Problems</td>
							<td width="25%" align="left">
								<textarea name="problems" id="problems" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">Other Specific Investigation</td>
							<td width="25%" align="left">
								<textarea name="specificInevestigation" id="specificInevestigation" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
						</tr>	
						<tr>
							<td  align="right">RBS</td>
							<td  align="left">
								<textarea name="investigations" id="investigations" value="" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea><a href="#" onclick="labResults()"><strong>lab results</strong></a>
							</td>				
							<td align="right" width="25%">Advice</td>
							<td width="25%" align="left">
								<textarea name="advice" id="advice" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
						</tr>
						<tr>						
							<td align="right" width="25%">INR</td>
							<td width="25%" align="left">
								<textarea name="inr" id="inr" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">PTT</td>
							<td width="25%" align="left">
								<textarea name="ptt" id="ptt" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">Hb%</td>
							<td width="25%" align="left">
								<input  id="hb" size="11" name="hb" maxlength="5" class="input_field_medium validate[custom[amount],maxSize[5]]"/>
							</td>
						</tr>	
						<tr>						
							<td align="right" width="25%">WBC</td>
							<td width="25%" align="left">
								<textarea name="wbc" id="wbc" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">Platelets</td>
							<td width="25%" align="left">
								<textarea name="platelets" id="platelets" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">Bloodgroup</td>
							<td width="25%" align="left">
								<textarea name="bloodgroup" id="bloodgroup" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">C.U.E</td>
							<td width="25%" align="left">
								<textarea name="cue" id="cue" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">Blood Urea</td>
							<td width="25%" align="left">
								<textarea name="bloodurea" id="bloodurea" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">Serum Creatinine</td>
							<td width="25%" align="left">
								<textarea name="serumcreatinine" id="serumcreatinine" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">Serum Electrolytes</td>
							<td width="25%" align="left">
								<textarea name="serumelectrolytes" id="serumelectrolytes" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">HBsAg</td>
							<td width="25%" align="left">
								<textarea name="hbsag" id="hbsag" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">HIV</td>
							<td width="25%" align="left">
								<textarea name="hiv" id="hiv" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">HCV</td>
							<td width="25%" align="left">
								<textarea name="hcv" id="hcv" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">X-Ray Chest</td>
							<td width="25%" align="left">
								<textarea name="xraychest" id="xraychest" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">E.C.G</td>
							<td width="25%" align="left">
								<textarea name="ecg" id="ecg" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">ECHO</td>
							<td width="25%" align="left">
								<textarea name="echo" id="echo" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>
							<td align="right" width="25%">LFT</td>
							<td width="25%" align="left">
								<textarea name="lft" id="lft" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						<tr>						
							<td align="right" width="25%">S.TSH</td>
							<td width="25%" align="left">
								<textarea name="tsh" id="tsh" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="2" cols="30"></textarea>
							</td>	
						</tr>
						</table>
						<table width="100%" border="0">	
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Pre OP Orders</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pt advised regarding Blood Transfusion</td>
							<td width="50%" align="left">
								<input type="checkbox" id="ptAdvise" name="ptAdvise"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">ABTS for exchange donors</td>
							<td width="50%" align="left">
								<input type="checkbox" id="abts" name="abts"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">T&H </td>
							<td width="50%" align="left">
								<input type="checkbox" id="th" name="th"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">T&C </td>
							<td width="50%" align="left">
								<input type="checkbox" id="tc" name="tc"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Units</td>
							<td width="50%" align="left">
								<input type="text" id="units" name="units" class="input_field_medium"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pre Medication</td>
							<td width="50%" align="left">
								<textarea name="preMed" id="preMed" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">NPO Status</td>
							<td width="50%" align="left">
								<textarea name="npoStatus" id="npoStatus" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Others</td>
							<td width="50%" align="left">
								<textarea name="otherOrder" id="otherOrder" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">	
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Type of Anesthesia</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								General<input type="checkbox" id="general" name="general"/>
							</td>
							<td width="33%" align="center">
								Regional<input type="checkbox" id="regional" name="regional"/>
							</td>
							<td width="33%" align="center">
								MAC<input type="checkbox" id="mac" name="mac"/>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								Spinal<input type="checkbox" id="spinal" name="spinal"/>
							</td>
							<td width="33%" align="center">
								Epidural<input type="checkbox" id="epidural" name="epidural"/>
							</td>
							<td width="33%" align="center">
								Local<input type="checkbox" id="local" name="local"/>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								PNB<input type="checkbox" id="pnb" name="pnb"/>
							</td>
							<td width="33%" align="center">
								Others<input type="checkbox" id="othersAnesthesia" name="othersAnesthesia"/>
							</td>
							<td width="33%" align="center">
								Specify<input type="text" id="specify" name="specify" class="input_field_medium"/>
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>ASA Class</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								I<input type="checkbox" id="i" name="i"/>
							</td>
							<td width="33%" align="center">
								II<input type="checkbox" id="ii" name="ii"/>
							</td>
							<td width="33%" align="center">
								III<input type="checkbox" id="iii" name="iii"/>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								IV<input type="checkbox" id="iv" name="iv"/>
							</td>
							<td width="33%" align="center">
								V<input type="checkbox" id="v" name="v"/>
							</td>
							<td width="33%" align="center">
								VI<input type="checkbox" id="6E" name="6E"/>
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								E(Cant Ventilate/Intubate-EMERGENCY)<input type="checkbox" id="ventilate" name="ventilate"/>
							</td>
							<td width="33%" align="center">
								Anaesthesia plan dis with pt<input type="checkbox" id="ansPlan" name="ansPlan"/>
							</td>
							<td width="33%" align="center">
								Risks and benefits discussed<input type="checkbox" id="risk" name="risk"/>
							</td>
							<td width="33%" align="center">
							</td>
						</tr>
						<tr>
							<td width="33%" align="center">
								All questions answered<input type="checkbox" id="allQues" name="allQues"/>
							</td>
							<td width="33%" align="center">
								Inasive montioring explained<input type="checkbox" id="invasive" name="invasive"/>
							</td>
							<td width="33%" align="center">
							</td>
						</tr>
					</table>
					
					<table width="100%" border="0">
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Comments</legend>
								</fieldset>
							</td>
						</tr>
						<tr>	
							<td width="50%" align="right">Comments<span class="mandatory">*</span></td>
							<td>
								<textarea name="comments" id="comments" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Pre OP Essesment Summary</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td colspan="1" align="right">Risks/complications Specific to the patient</td>
							<td width="25%" align="left">
								<textarea name="risks" id="risks" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td align="left" width="25%">Risks explained
								<select id="risksExp" name="risksExp" class="input_field_mdropdown ">
									<option value="mild">Mild</option>
									<option value="moderate">Moderate</option>
									<option value="high">High</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%" colspan="1">Anaesthesia Care Plan </td>
							<td width="25%" colspan="1" align="left">
							<textarea name="anaesthesia" id="anaesthesia" class="input_field_medium " style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="1" align="right"> Anaesthesia risk Information Given 
								<input type="radio" id= "yes5" value="Yes" name="statusAnaesthesia" onclick="enable5(this.value)" class="input_field validate[optional]" >
								Yes
								<input type="radio" id= "no5" value="No" name="statusAnaesthesia" onclick="enable5(this.value)" class="input_field validate[optional]" >
								No  
							</td> 
							<td  width="25%" colspan="1" align="left" >
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp; 
								Telugu<input type="checkbox" id="telugu" name="telugu"/>
								English<input type="checkbox" id="english" name="english"/>
							</td>
							
						</tr>
						<tr>
							<td colspan="1" align="right"> Consent Given &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp; 
								<input type="radio" id= "yes6" value="Yes" name="statusConsent" onclick="enable6(this.value)" class="input_field validate[optional]" >
								<label for = "form1_no" >Yes</label>
								<input type="radio" id= "no6" value="No" name="statusConsent" onclick="enable6(this.value)" class="input_field validate[optional]" >
								<label for = "form2_yes" >No</label>
							</td>
						</tr>
						<tr>
							<td width="25%" colspan="1" align="right">Date
								<input type="text" id="toDate" name="toDate" />
							</td>	
							<td width="25%" colspan="1" align="left"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp; Time
								<input type="text" id="startTime" name="startTime"  /></td>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="center">Signature of Attender &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp;&nbsp&nbsp;&nbsp
							<div style="border-bottom:1px solid #000000; display: inline-block;width: 145px;">&nbsp;</div></td>
						</tr>
						<tr>
							<td colspan="2" align="center">Signature of patient &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp;&nbsp&nbsp;&nbsp&nbsp;&nbsp
							<div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;&nbsp;</div></td>
						</tr>
						<tr>
							<td colspan="2" align="center">Name/Relationship of attender 
							<div style="border-bottom:1px solid #000000; display: inline-block;width: 155px;">&nbsp;&nbsp;</div></td>
						</tr>
						<tr>
							<td colspan="1" width="15%" align="right">Doctor's Name
								<input  id="doctorname"  name="doctorname"  />
							</td>
							<td width="15%" align="left"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp; Doctor's Signature
								<input  id="doctorsignature"   name="doctorsignature" class="input_field_medium validate[custom[amount],maxSize[20]]" />
							</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("close")) {	%>
										<input name="print" type="button" value="Print" id="print" onclick="printForm()"/>
										<input type="button" id="close" name="close" value="Close" onclick="closeForm()" />
				<%					}
								} else {	%>
									<input type="submit" id="add" name="add" value="Record" class="addPointerEvents" onclick="set('savePreAnaesthesiaNotes')" />
									<input name="add1" type="submit" id="add1" value="Sign Off" class="addPointerEvents" onclick="signOff1('savePreAnaesthesiaNotes');"/>
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="otWorklistId" name="otWorklistId"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>