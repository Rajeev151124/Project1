<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.PreOpChecklistTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance(); 
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();
%>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreOpChecklistTbl" scope="page" /> 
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
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			
			function set(target) {
				document.saveForm.dispatch.value					=	target;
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
		var patientIdValue ='';
			function loadValues() {
			/* ----------------------------Patient Banner -----------------------------*/
			<%	if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.saveForm.otWorklistId.value			=	'<%= otForm.getOtWorklistId()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
						 patientIdValue ='<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(otForm.getOtShedulingTbl().getPatientDetailsTbl())%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()))%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("visit").innerHTML		=	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getOtShedulingId()!=null ){%>
						document.getElementById("doctor").innerHTML		=	'<%=otForm.getOtShedulingTbl().getOtShedulingId()%>';
				<%	}
					String bedDetails	=	util.getBedDetailsForDietitianWL(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId(), otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());	
					if(bedDetails!=null && !bedDetails.equals("")){%>
						var bed				=	'<%=bedDetails%>';
						var temp			=	bed.split(",");
						document.getElementById("room").innerHTML			=	temp[0];
						document.getElementById("nurseStation").innerHTML	=	temp[1];
				<%	}	%>
				<%	if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}
					}	%>	
			<%	}	%>
			/* -------------------------------Loading values into Form When Ward Nurse done------------------------- */
			<%	if(request.getAttribute("wardFormBean")!=null){	
					surBean 	=	(PreOpChecklistTbl) request.getAttribute("wardFormBean");
					if(surBean.getIsBandOn()!=null){%>
						$("select[name='idBand'] option[value='<%=surBean.getIsBandOn()%>']").attr("selected", true);
				<%	} if(surBean.getIsBandOnDesc()!=null){	
						String comment="";
						comment=surBean.getIsBandOnDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note1 = "<%=comment%>";
						while(note1.indexOf('<br/>') != -1 || note1.indexOf('<br>') != -1) {
							note1 = note1.replace('<br/>', '\n');
						}
						document.getElementById("idBandNotes").style		=	"table-row";
						document.getElementById("idBandNotes").value		=	note1;
				<%	}if(surBean.getIsPac()!=null){%>
						$("select[name='pac'] option[value='<%=surBean.getIsPac()%>']").attr("selected", true);
				<%	} if(surBean.getIsPacDesc()!=null){		
						String comment="";
						comment=surBean.getIsPacDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note2 = "<%=comment%>";
						while(note2.indexOf('<br/>') != -1 || note2.indexOf('<br>') != -1) {
							note2 = note2.replace('<br/>', '\n');
						}
						document.getElementById("pacNotes").style			=	"table-row";
						document.getElementById("pacNotes").value			=	note2;
				<%	}if(surBean.getPhysicianClearance()!=null){%>
						$("select[name='phyClearance'] option[value='<%=surBean.getPhysicianClearance()%>']").attr("selected", true);
				<%	} if(surBean.getPhysicianClearanceDesc()!=null){		
						String comment="";
						comment=surBean.getPhysicianClearanceDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note3 = "<%=comment%>";
						while(note3.indexOf('<br/>') != -1 || note3.indexOf('<br>') != -1) {
							note3 = note3.replace('<br/>', '\n');
						}
						document.getElementById("phyClearanceNotes").style	=	"table-row";
						document.getElementById("phyClearanceNotes").value	=	note3;
				<%	}if(surBean.getConsentForSurgery()!=null){%>
						$("select[name='consent'] option[value='<%=surBean.getConsentForSurgery()%>']").attr("selected", true);
				<%	} if(surBean.getConsentForSurgeryDesc()!=null){		
						String comment="";
						comment=surBean.getConsentForSurgeryDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note4 = "<%=comment%>";
						while(note4.indexOf('<br/>') != -1 || note4.indexOf('<br>') != -1) {
							note4 = note4.replace('<br/>', '\n');
						}
						document.getElementById("consentNotes").style		=	"table-row";
						document.getElementById("consentNotes").value		=	note4;
				<%	}if(surBean.getIdentificationOfSite()!=null){%>
						$("select[name='idForSite'] option[value='<%=surBean.getIdentificationOfSite()%>']").attr("selected", true);
				<%	} if(surBean.getIdentificationOfSiteDesc()!=null){			
						String comment="";
						comment=surBean.getIdentificationOfSiteDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note5 = "<%=comment%>";
						while(note5.indexOf('<br/>') != -1 || note5.indexOf('<br>') != -1) {
							note5 = note5.replace('<br/>', '\n');
						}
						document.getElementById("idForSiteNotes").style		=	"table-row";
						document.getElementById("idForSiteNotes").value		=	note5;
				<%	}if(surBean.getIsSkinPrep()!=null){%>
						$("select[name='skin'] option[value='<%=surBean.getIsSkinPrep()%>']").attr("selected", true);
				<%	} if(surBean.getIsSkinPrepDesc()!=null){		
						String comment="";
						comment=surBean.getIsSkinPrepDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note6 = "<%=comment%>";
						while(note6.indexOf('<br/>') != -1 || note6.indexOf('<br>') != -1) {
							note6 = note6.replace('<br/>', '\n');
						}
						document.getElementById("skinNotes").style			=	"table-row";
						document.getElementById("skinNotes").value			=	note6;
				<%	}if(surBean.getNbmSince()!=null){%>
						$("select[name='nbm'] option[value='<%=surBean.getNbmSince()%>']").attr("selected", true);
				<%	} if(surBean.getNbmSinceDesc()!=null){		
						String comment="";
						comment=surBean.getNbmSinceDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note7 = "<%=comment%>";
						while(note7.indexOf('<br/>') != -1 || note7.indexOf('<br>') != -1) {
							note7 = note7.replace('<br/>', '\n');
						}
						document.getElementById("nbmNotes").style			=	"table-row";
						document.getElementById("nbmNotes").value			=	note7;
				<%	}if(surBean.getIsAllergies()!=null){%>
						$("select[name='allergies'] option[value='<%=surBean.getIsAllergies()%>']").attr("selected", true);
				<%	} if(surBean.getIsAllergiesDesc()!=null){		
						String comment="";
						comment=surBean.getIsAllergiesDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note8 = "<%=comment%>";
						while(note8.indexOf('<br/>') != -1 || note8.indexOf('<br>') != -1) {
							note8 = note8.replace('<br/>', '\n');
						}
						document.getElementById("allergiesNotes").style		=	"table-row";
						document.getElementById("allergiesNotes").value		=	note8;
				<%	}if(surBean.getIsPreOpMedications()!=null){%>
						$("select[name='preMed'] option[value='<%=surBean.getIsPreOpMedications()%>']").attr("selected", true);
				<%	} if(surBean.getIsPreOpMedicationsDesc()!=null){		
						String comment="";
						comment=surBean.getIsPreOpMedicationsDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note9 = "<%=comment%>";
						while(note9.indexOf('<br/>') != -1 ||note9.indexOf('<br>') != -1) {
							note9 = note9.replace('<br/>', '\n');
						}
						document.getElementById("preMedNotes").style		=	"table-row";
						document.getElementById("preMedNotes").value		=	note9;
				<%	}if(surBean.getIsAntiplateletsGiven()!=null){%>
						$("select[name='platelet'] option[value='<%=surBean.getIsAntiplateletsGiven()%>']").attr("selected", true);
				<%	} if(surBean.getIsAntiplateletsGivenDesc()!=null){		
						String comment="";
						comment=surBean.getIsAntiplateletsGivenDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note10 = "<%=comment%>";
						while(note10.indexOf('<br/>') != -1 || note10.indexOf('<br>') != -1) {
							note10 = note10.replace('<br/>', '\n');
						}
						document.getElementById("plateletNotes").style		=	"table-row";
						document.getElementById("plateletNotes").value		=	note10;
				<%	}if(surBean.getTemp()!=null){%>
						$("select[name='temp'] option[value='<%=surBean.getTemp()%>']").attr("selected", true);
				<%	} if(surBean.getTempDesc()!=null){		
						String comment="";
						comment=surBean.getTempDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note11 = "<%=comment%>";
						while(note11.indexOf('<br/>') != -1 || note11.indexOf('<br>') != -1) {
							note11 = note11.replace('<br/>', '\n');
						}
						document.getElementById("tempNotes").style			=	"table-row";
						document.getElementById("tempNotes").value			=	note11;
				<%	}if(surBean.getPulse()!=null){%>
						$("select[name='pulse'] option[value='<%=surBean.getPulse()%>']").attr("selected", true);
				<%	} if(surBean.getPulseDesc()!=null){			
						String comment="";
						comment=surBean.getPulseDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note12 = "<%=comment%>";
						while(note12.indexOf('<br/>') != -1 || note12.indexOf('<br>') != -1) {
							note12 = note12.replace('<br/>', '\n');
						}
						document.getElementById("pulseNotes").style			=	"table-row";
						document.getElementById("pulseNotes").value			=	note12;
				<%	}if(surBean.getRespRate()!=null){%>
						$("select[name='respRate'] option[value='<%=surBean.getRespRate()%>']").attr("selected", true);
				<%	} if(surBean.getRespRateDesc()!=null){			
						String comment="";
						comment=surBean.getRespRateDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note13 = "<%=comment%>";
						while(note13.indexOf('<br/>') != -1 || note13.indexOf('<br>') != -1) {
							note13 = note13.replace('<br/>', '\n');
						}
						document.getElementById("respRateNotes").style		=	"table-row";
						document.getElementById("respRateNotes").value		=	note13;
				<%	}if(surBean.getBp()!=null){%>
						$("select[name='bp'] option[value='<%=surBean.getBp()%>']").attr("selected", true);
				<%	} if(surBean.getBpDesc()!=null){			
						String comment="";
						comment=surBean.getBpDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note14 = "<%=comment%>";
						while(note14.indexOf('<br/>') != -1 || note14.indexOf('<br>') != -1) {
							note14 = note14.replace('<br/>', '\n');
						}
						document.getElementById("bpNotes").style			=	"table-row";
						document.getElementById("bpNotes").value			=	note14;
				<%	}if(surBean.getBladder()!=null){%>
						$("select[name='bladder'] option[value='<%=surBean.getBladder()%>']").attr("selected", true);
				<%	} if(surBean.getBladderDesc()!=null){			
						String comment="";
						comment=surBean.getBladderDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note15 = "<%=comment%>";
						while(note15.indexOf('<br/>') != -1 || note15.indexOf('<br>') != -1) {
							note15 = note15.replace('<br/>', '\n');
						}
						document.getElementById("bladderNotes").style		=	"table-row";
						document.getElementById("bladderNotes").value		=	note15;
				<%	}if(surBean.getOtDressOn()!=null){%>
						$("select[name='otDress'] option[value='<%=surBean.getOtDressOn()%>']").attr("selected", true);
				<%	} if(surBean.getOtDressOnDesc()!=null){			
						String comment="";
						comment=surBean.getOtDressOnDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note16 = "<%=comment%>";
						while(note16.indexOf('<br/>') != -1 || note16.indexOf('<br>') != -1) {
							note16 = note16.replace('<br/>', '\n');
						}
						document.getElementById("otDressNotes").style		=	"table-row";						
						document.getElementById("otDressNotes").value		=	note16;
				<%	}if(surBean.getJewellary()!=null){%>
						$("select[name='jewel'] option[value='<%=surBean.getJewellary()%>']").attr("selected", true);
				<%	} if(surBean.getJewellaryDesc()!=null){			
						String comment="";
						comment=surBean.getJewellaryDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note17 = "<%=comment%>";
						while(note17.indexOf('<br/>') != -1 || note17.indexOf('<br>') != -1) {
							note17 = note17.replace('<br/>', '\n');
						}
						document.getElementById("jewelNotes").style			=	"table-row";
						document.getElementById("jewelNotes").value			=	note17;
				<%	}if(surBean.getProsthesis()!=null){%>
						$("select[name='prosethesis'] option[value='<%=surBean.getProsthesis()%>']").attr("selected", true);
				<%	} if(surBean.getProsthesisDesc()!=null){			
						String comment="";
						comment=surBean.getProsthesisDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note18 = "<%=comment%>";
						while(note18.indexOf('<br/>') != -1 || note18.indexOf('<br>') != -1) {
							note18 = note18.replace('<br/>', '\n');
						}
						document.getElementById("prosethesisNotes").style	=	"table-row";
						document.getElementById("prosethesisNotes").value	=	note18;
				<%	}if(surBean.getDentures()!=null){%>
						$("select[name='dentures'] option[value='<%=surBean.getDentures()%>']").attr("selected", true);
				<%	} if(surBean.getDenturesDesc()!=null){			
						String comment="";
						comment=surBean.getDenturesDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note19 = "<%=comment%>";
						while(note19.indexOf('<br/>') != -1 || note19.indexOf('<br>') != -1) {
							note19 = note19.replace('<br/>', '\n');
						}
						document.getElementById("denturesNotes").style		=	"table-row";
						document.getElementById("denturesNotes").value		=	note19;
				<%	}if(surBean.getPacemaker()!=null){%>
						$("select[name='pacemaker'] option[value='<%=surBean.getPacemaker()%>']").attr("selected", true);
				<%	} if(surBean.getPacemakerDesc()!=null){			
						String comment="";
						comment=surBean.getPacemakerDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note20 = "<%=comment%>";
						while(note20.indexOf('<br/>') != -1 || note20.indexOf('<br>') != -1) {
							note20 = note20.replace('<br/>', '\n');
						}
						document.getElementById("pacemakerNotes").style		=	"table-row";
						document.getElementById("pacemakerNotes").value		=	note20;
				<%	}if(surBean.getAvFistulaOnHand()!=null){%>
						$("select[name='avFistula'] option[value='<%=surBean.getAvFistulaOnHand()%>']").attr("selected", true);
				<%	} if(surBean.getAvFistulaOnHandDesc()!=null){		
						String comment="";
						comment=surBean.getAvFistulaOnHandDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note21 = "<%=comment%>";
						while(note21.indexOf('<br/>') != -1 || note21.indexOf('<br>') != -1) {
							note21 = note21.replace('<br/>', '\n');
						}
						document.getElementById("avFistulaNotes").style		=	"table-row";
						document.getElementById("avFistulaNotes").value		=	note21;
				<%	}if(surBean.getHiv()!=null){%>
						$("select[name='hiv'] option[value='<%=surBean.getHiv()%>']").attr("selected", true);
				<%	} if(surBean.getHivDesc()!=null){			
						String comment="";
						comment=surBean.getHivDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note22 = "<%=comment%>";
						while(note22.indexOf('<br/>') != -1 ||note22.indexOf('<br>') != -1) {
							note22 = note22.replace('<br/>', '\n');
						}
						document.getElementById("hivNotes").style			=	"table-row";
						document.getElementById("hivNotes").value			=	note22;
				<%	}if(surBean.getHbsAg()!=null){%>
						$("select[name='hbsAg'] option[value='<%=surBean.getHbsAg()%>']").attr("selected", true);
				<%	} if(surBean.getHbsAgDesc()!=null){		
						String comment="";
						comment=surBean.getHbsAgDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note23 = "<%=comment%>";
						while(note23.indexOf('<br/>') != -1 || note23.indexOf('<br>') != -1) {
							note23 = note23.replace('<br/>', '\n');
						}
						document.getElementById("hbsAgNotes").style			=	"table-row";
						document.getElementById("hbsAgNotes").value			=	note23;
				<%	}if(surBean.getHcv()!=null){%>
						$("select[name='hcv'] option[value='<%=surBean.getHcv()%>']").attr("selected", true);
				<%	} if(surBean.getHcvDesc()!=null){			
						String comment="";
						comment=surBean.getHcvDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note24 = "<%=comment%>";
						while(note24.indexOf('<br/>') != -1 || note24.indexOf('<br>') != -1) {
							note24 = note24.replace('<br/>', '\n');
						}
						document.getElementById("hcvNotes").style			=	"table-row";
						document.getElementById("hcvNotes").value			=	note24;
				<%	}if(surBean.getBloodGrouping()!=null){%>
						$("select[name='blood'] option[value='<%=surBean.getBloodGrouping()%>']").attr("selected", true);
				<%	} if(surBean.getBloodGroupingDesc()!=null){			
						String comment="";
						comment=surBean.getBloodGroupingDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note25 = "<%=comment%>";
						while(note25.indexOf('<br/>') != -1 || note25.indexOf('<br>') != -1) {
							note25 = note25.replace('<br/>', '\n');
						}
						document.getElementById("bloodNotes").style			=	"table-row";
						document.getElementById("bloodNotes").value			=	note25;
				<%	}if(surBean.getRhTyping()!=null){%>
						$("select[name='rhType'] option[value='<%=surBean.getRhTyping()%>']").attr("selected", true);
				<%	} if(surBean.getRhTypingDesc()!=null){			
						String comment="";
						comment=surBean.getRhTypingDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note26 = "<%=comment%>";
						while(note26.indexOf('<br/>') != -1 || note26.indexOf('<br>') != -1) {
							note26 = note26.replace('<br/>', '\n');
						}
						document.getElementById("rhTypeNotes").style		=	"table-row";
						document.getElementById("rhTypeNotes").value		=	note26;
				<%	}if(surBean.getBldProductsReserved()!=null){%>
						$("select[name='bloodProduct'] option[value='<%=surBean.getBldProductsReserved()%>']").attr("selected", true);
				<%	} if(surBean.getBldProductsReservedDesc()!=null){			
						String comment="";
						comment=surBean.getBldProductsReservedDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note27 = "<%=comment%>";
						while(note27.indexOf('<br/>') != -1 || note27.indexOf('<br>') != -1) {
							note27 = note27.replace('<br/>', '\n');
						}
						document.getElementById("bloodProductNotes").style	=	"table-row";
						document.getElementById("bloodProductNotes").value	=	note27;
				<%	}if(surBean.getFrozenBiopsyReq()!=null){%>
						$("select[name='frozen'] option[value='<%=surBean.getFrozenBiopsyReq()%>']").attr("selected", true);
				<%	} if(surBean.getFrozenBiopsyReqDesc()!=null){			
						String comment="";
						comment=surBean.getFrozenBiopsyReqDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note28 = "<%=comment%>";
						while(note28.indexOf('<br/>') != -1 || note28.indexOf('<br>') != -1) {
							note28 = note28.replace('<br/>', '\n');
						}
						document.getElementById("frozenNotes").style		=	"table-row";
						document.getElementById("frozenNotes").value		=	note28;
				<%	}if(surBean.getRadiologyFilmsReq()!=null){%>
						$("select[name='radiology'] option[value='<%=surBean.getRadiologyFilmsReq()%>']").attr("selected", true);
				<%	} if(surBean.getRadiologyFilmsReqDesc()!=null){		
						String comment="";
						comment=surBean.getRadiologyFilmsReqDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note29 = "<%=comment%>";
						while(note29.indexOf('<br/>') != -1 || note29.indexOf('<br>') != -1) {
							note29 = note29.replace('<br/>', '\n');
						}
						document.getElementById("radiologyNotes").style		=	"table-row";
						document.getElementById("radiologyNotes").value		=	note29;
				<%	}if(surBean.getPainScore()!=null){%>
						$("select[name='painScore'] option[value='<%=surBean.getPainScore()%>']").attr("selected", true);
				<%	} if(surBean.getPainScoreDesc()!=null){		
						String comment="";
						comment=surBean.getPainScoreDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note30 = "<%=comment%>";
						while(note30.indexOf('<br/>') != -1 || note30.indexOf('<br>') != -1) {
							note30 = note30.replace('<br/>', '\n');
						}
						document.getElementById("painScoreNotes").style		=	"table-row";
						document.getElementById("painScoreNotes").value		=	note30;
				<%	}if(surBean.getSurgicalProfile()!=null){%>
						$("select[name='surProfile'] option[value='<%=surBean.getSurgicalProfile()%>']").attr("selected", true);
				<%	} if(surBean.getSurgicalProfileDesc()!=null){		
						String comment="";
						comment=surBean.getSurgicalProfileDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note31 = "<%=comment%>";
						while(note31.indexOf('<br/>') != -1 || note31.indexOf('<br>') != -1) {
							note31 = note31.replace('<br/>', '\n');
						}
						document.getElementById("surProfileNotes").style	=	"table-row";
						document.getElementById("surProfileNotes").value	=	note31;
				<%	}if(surBean.getWardSignOff()!=null && surBean.getWardSignOff().equals("1")){%>
						disableWardFields();
				<%	}	%>
				
				<%	if(request.getAttribute("wardNurse") != null && request.getAttribute("wardNurse").equals("Yes")){%>
						//alert("test1");
						//Will disable OT half of the fields for Ward Nurse Only.
						//disableOTFields();
                         disableWardFields();
				<%	} %>
			<%	}else if(request.getAttribute("formBean")!=null){	
			/* -------------------------------Loading values into Form When Both Nurse done------------------------- */					
					surBean 	=	(PreOpChecklistTbl) request.getAttribute("formBean");
					if(surBean.getIsBandOn()!=null){%>
						$("select[name='idBand'] option[value='<%=surBean.getIsBandOn()%>']").attr("selected", true);
				<%	} if(surBean.getIsBandOnDesc()!=null){	
						String comment="";
						comment=surBean.getIsBandOnDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note1 = "<%=comment%>";
						while(note1.indexOf('<br/>') != -1 || note1.indexOf('<br>') != -1) {
							note1 = note1.replace('<br/>', '\n');
						}
						document.getElementById("idBandNotes").style		=	"table-row";
						document.getElementById("idBandNotes").value		=	note1;
				<%	}if(surBean.getIsPac()!=null){%>
						$("select[name='pac'] option[value='<%=surBean.getIsPac()%>']").attr("selected", true);
				<%	} if(surBean.getIsPacDesc()!=null){		
						String comment="";
						comment=surBean.getIsPacDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note2 = "<%=comment%>";
						while(note2.indexOf('<br/>') != -1 || note2.indexOf('<br>') != -1) {
							note2 = note2.replace('<br/>', '\n');
						}
						document.getElementById("pacNotes").style			=	"table-row";
						document.getElementById("pacNotes").value			=	note2;
				<%	}if(surBean.getPhysicianClearance()!=null){%>
						$("select[name='phyClearance'] option[value='<%=surBean.getPhysicianClearance()%>']").attr("selected", true);
				<%	} if(surBean.getPhysicianClearanceDesc()!=null){		
						String comment="";
						comment=surBean.getPhysicianClearanceDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note3 = "<%=comment%>";
						while(note3.indexOf('<br/>') != -1 || note3.indexOf('<br>') != -1) {
							note3 = note3.replace('<br/>', '\n');
						}
						document.getElementById("phyClearanceNotes").style	=	"table-row";
						document.getElementById("phyClearanceNotes").value	=	note3;
				<%	}if(surBean.getConsentForSurgery()!=null){%>
						$("select[name='consent'] option[value='<%=surBean.getConsentForSurgery()%>']").attr("selected", true);
				<%	} if(surBean.getConsentForSurgeryDesc()!=null){		
						String comment="";
						comment=surBean.getConsentForSurgeryDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note4 = "<%=comment%>";
						while(note4.indexOf('<br/>') != -1 || note4.indexOf('<br>') != -1) {
							note4 = note4.replace('<br/>', '\n');
						}
						document.getElementById("consentNotes").style		=	"table-row";
						document.getElementById("consentNotes").value		=	note4;
				<%	}if(surBean.getIdentificationOfSite()!=null){%>
						$("select[name='idForSite'] option[value='<%=surBean.getIdentificationOfSite()%>']").attr("selected", true);
				<%	} if(surBean.getIdentificationOfSiteDesc()!=null){			
						String comment="";
						comment=surBean.getIdentificationOfSiteDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note5 = "<%=comment%>";
						while(note5.indexOf('<br/>') != -1 || note5.indexOf('<br>') != -1) {
							note5 = note5.replace('<br/>', '\n');
						}
						document.getElementById("idForSiteNotes").style		=	"table-row";
						document.getElementById("idForSiteNotes").value		=	note5;
				<%	}if(surBean.getIsSkinPrep()!=null){%>
						$("select[name='skin'] option[value='<%=surBean.getIsSkinPrep()%>']").attr("selected", true);
				<%	} if(surBean.getIsSkinPrepDesc()!=null){		
						String comment="";
						comment=surBean.getIsSkinPrepDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note6 = "<%=comment%>";
						while(note6.indexOf('<br/>') != -1 || note6.indexOf('<br>') != -1) {
							note6 = note6.replace('<br/>', '\n');
						}
						document.getElementById("skinNotes").style			=	"table-row";
						document.getElementById("skinNotes").value			=	note6;
				<%	}if(surBean.getNbmSince()!=null){%>
						$("select[name='nbm'] option[value='<%=surBean.getNbmSince()%>']").attr("selected", true);
				<%	} if(surBean.getNbmSinceDesc()!=null){		
						String comment="";
						comment=surBean.getNbmSinceDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note7 = "<%=comment%>";
						while(note7.indexOf('<br/>') != -1 || note7.indexOf('<br>') != -1) {
							note7 = note7.replace('<br/>', '\n');
						}
						document.getElementById("nbmNotes").style			=	"table-row";
						document.getElementById("nbmNotes").value			=	note7;
				<%	}if(surBean.getIsAllergies()!=null){%>
						$("select[name='allergies'] option[value='<%=surBean.getIsAllergies()%>']").attr("selected", true);
				<%	} if(surBean.getIsAllergiesDesc()!=null){		
						String comment="";
						comment=surBean.getIsAllergiesDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note8 = "<%=comment%>";
						while(note8.indexOf('<br/>') != -1 || note8.indexOf('<br>') != -1) {
							note8 = note8.replace('<br/>', '\n');
						}
						document.getElementById("allergiesNotes").style		=	"table-row";
						document.getElementById("allergiesNotes").value		=	note8;
				<%	}if(surBean.getIsPreOpMedications()!=null){%>
						$("select[name='preMed'] option[value='<%=surBean.getIsPreOpMedications()%>']").attr("selected", true);
				<%	} if(surBean.getIsPreOpMedicationsDesc()!=null){		
						String comment="";
						comment=surBean.getIsPreOpMedicationsDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note9 = "<%=comment%>";
						while(note9.indexOf('<br/>') != -1 || note9.indexOf('<br>') != -1) {
							note9 = note9.replace('<br/>', '\n');
						}
						document.getElementById("preMedNotes").style		=	"table-row";
						document.getElementById("preMedNotes").value		=	note9;
				<%	}if(surBean.getIsAntiplateletsGiven()!=null){%>
						$("select[name='platelet'] option[value='<%=surBean.getIsAntiplateletsGiven()%>']").attr("selected", true);
				<%	} if(surBean.getIsAntiplateletsGivenDesc()!=null){		
						String comment="";
						comment=surBean.getIsAntiplateletsGivenDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note10 = "<%=comment%>";
						while(note10.indexOf('<br/>') != -1 || note10.indexOf('<br>') != -1) {
							note10 = note10.replace('<br/>', '\n');
						}
						document.getElementById("plateletNotes").style		=	"table-row";
						document.getElementById("plateletNotes").value		=	note10;
				<%	}if(surBean.getTemp()!=null){%>
						$("select[name='temp'] option[value='<%=surBean.getTemp()%>']").attr("selected", true);
				<%	} if(surBean.getTempDesc()!=null){		
						String comment="";
						comment=surBean.getTempDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note11 = "<%=comment%>";
						while(note11.indexOf('<br/>') != -1 || note11.indexOf('<br>') != -1) {
							note11 = note11.replace('<br/>', '\n');
						}
						document.getElementById("tempNotes").style			=	"table-row";
						document.getElementById("tempNotes").value			=	note11;
				<%	}if(surBean.getPulse()!=null){%>
						$("select[name='pulse'] option[value='<%=surBean.getPulse()%>']").attr("selected", true);
				<%	} if(surBean.getPulseDesc()!=null){			
						String comment="";
						comment=surBean.getPulseDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note12 = "<%=comment%>";
						while(note12.indexOf('<br/>') != -1 || note12.indexOf('<br>') != -1) {
							note12 = note12.replace('<br/>', '\n');
						}
						document.getElementById("pulseNotes").style			=	"table-row";
						document.getElementById("pulseNotes").value			=	note12;
				<%	}if(surBean.getRespRate()!=null){%>
						$("select[name='respRate'] option[value='<%=surBean.getRespRate()%>']").attr("selected", true);
				<%	} if(surBean.getRespRateDesc()!=null){			
						String comment="";
						comment=surBean.getRespRateDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note13 = "<%=comment%>";
						while(note13.indexOf('<br/>') != -1 || note13.indexOf('<br>') != -1) {
							note13 = note13.replace('<br/>', '\n');
						}
						document.getElementById("respRateNotes").style		=	"table-row";
						document.getElementById("respRateNotes").value		=	note13;
				<%	}if(surBean.getBp()!=null){%>
						$("select[name='bp'] option[value='<%=surBean.getBp()%>']").attr("selected", true);
				<%	} if(surBean.getBpDesc()!=null){			
						String comment="";
						comment=surBean.getBpDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note14 = "<%=comment%>";
						while(note14.indexOf('<br/>') != -1 || note14.indexOf('<br>') != -1) {
							note14 = note14.replace('<br/>', '\n');
						}
						document.getElementById("bpNotes").style			=	"table-row";
						document.getElementById("bpNotes").value			=	note14;
				<%	}if(surBean.getBladder()!=null){%>
						$("select[name='bladder'] option[value='<%=surBean.getBladder()%>']").attr("selected", true);
				<%	} if(surBean.getBladderDesc()!=null){			
						String comment="";
						comment=surBean.getBladderDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note15 = "<%=comment%>";
						while(note15.indexOf('<br/>') != -1 || note15.indexOf('<br>') != -1) {
							note15 = note15.replace('<br/>', '\n');
						}
						document.getElementById("bladderNotes").style		=	"table-row";
						document.getElementById("bladderNotes").value		=	note15;
				<%	}if(surBean.getOtDressOn()!=null){%>
						$("select[name='otDress'] option[value='<%=surBean.getOtDressOn()%>']").attr("selected", true);
				<%	} if(surBean.getOtDressOnDesc()!=null){			
						String comment="";
						comment=surBean.getOtDressOnDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note16 = "<%=comment%>";
						while(note16.indexOf('<br/>') != -1 || note16.indexOf('<br>') != -1) {
							note16 = note16.replace('<br/>', '\n');
						}
						document.getElementById("otDressNotes").style		=	"table-row";		
						document.getElementById("otDressNotes").value		=	note16;
				<%	}if(surBean.getJewellary()!=null){%>
						$("select[name='jewel'] option[value='<%=surBean.getJewellary()%>']").attr("selected", true);
				<%	} if(surBean.getJewellaryDesc()!=null){			
						String comment="";
						comment=surBean.getJewellaryDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note17 = "<%=comment%>";
						while(note17.indexOf('<br/>') != -1 || note17.indexOf('<br>') != -1) {
							note17 = note17.replace('<br/>', '\n');
						}
						document.getElementById("jewelNotes").style			=	"table-row";
						document.getElementById("jewelNotes").value			=	note17;
				<%	}if(surBean.getProsthesis()!=null){%>
						$("select[name='prosethesis'] option[value='<%=surBean.getProsthesis()%>']").attr("selected", true);
				<%	} if(surBean.getProsthesisDesc()!=null){			
						String comment="";
						comment=surBean.getProsthesisDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note18 = "<%=comment%>";
						while(note18.indexOf('<br/>') != -1 || note18.indexOf('<br>') != -1) {
							note18 = note18.replace('<br/>', '\n');
						}
						document.getElementById("prosethesisNotes").style	=	"table-row";
						document.getElementById("prosethesisNotes").value	=	note18;
				<%	}if(surBean.getDentures()!=null){%>
						$("select[name='dentures'] option[value='<%=surBean.getDentures()%>']").attr("selected", true);
				<%	} if(surBean.getDenturesDesc()!=null){			
						String comment="";
						comment=surBean.getDenturesDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note19 = "<%=comment%>";
						while(note19.indexOf('<br/>') != -1 || note19.indexOf('<br>') != -1) {
							note19 = note19.replace('<br/>', '\n');
						}
						document.getElementById("denturesNotes").style		=	"table-row";
						document.getElementById("denturesNotes").value		=	note19;
				<%	}if(surBean.getPacemaker()!=null){%>
						$("select[name='pacemaker'] option[value='<%=surBean.getPacemaker()%>']").attr("selected", true);
				<%	} if(surBean.getPacemakerDesc()!=null){			
						String comment="";
						comment=surBean.getPacemakerDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note20 = "<%=comment%>";
						while(note20.indexOf('<br/>') != -1 || note20.indexOf('<br>') != -1) {
							note20 = note20.replace('<br/>', '\n');
						}
						document.getElementById("pacemakerNotes").style		=	"table-row";
						document.getElementById("pacemakerNotes").value		=	note20;
				<%	}if(surBean.getAvFistulaOnHand()!=null){%>
						$("select[name='avFistula'] option[value='<%=surBean.getAvFistulaOnHand()%>']").attr("selected", true);
				<%	} if(surBean.getAvFistulaOnHandDesc()!=null){		
						String comment="";
						comment=surBean.getAvFistulaOnHandDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note21 = "<%=comment%>";
						while(note21.indexOf('<br/>') != -1 || note21.indexOf('<br>') != -1) {
							note21 = note21.replace('<br/>', '\n');
						}
						document.getElementById("avFistulaNotes").style		=	"table-row";
						document.getElementById("avFistulaNotes").value		=	note21;
				<%	}if(surBean.getHiv()!=null){%>
						$("select[name='hiv'] option[value='<%=surBean.getHiv()%>']").attr("selected", true);
				<%	} if(surBean.getHivDesc()!=null){			
						String comment="";
						comment=surBean.getHivDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note22 = "<%=comment%>";
						while(note22.indexOf('<br/>') != -1 || note22.indexOf('<br>') != -1) {
							note22 = note22.replace('<br/>', '\n');
						}
						document.getElementById("hivNotes").style			=	"table-row";
						document.getElementById("hivNotes").value			=	note22;
				<%	}if(surBean.getHbsAg()!=null){%>
						$("select[name='hbsAg'] option[value='<%=surBean.getHbsAg()%>']").attr("selected", true);
				<%	} if(surBean.getHbsAgDesc()!=null){		
						String comment="";
						comment=surBean.getHbsAgDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note23 = "<%=comment%>";
						while(note23.indexOf('<br/>') != -1 || note23.indexOf('<br>') != -1) {
							note23 = note23.replace('<br/>', '\n');
						}
						document.getElementById("hbsAgNotes").style			=	"table-row";
						document.getElementById("hbsAgNotes").value			=	note23;
				<%	}if(surBean.getHcv()!=null){%>
						$("select[name='hcv'] option[value='<%=surBean.getHcv()%>']").attr("selected", true);
				<%	} if(surBean.getHcvDesc()!=null){			
						String comment="";
						comment=surBean.getHcvDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note24 = "<%=comment%>";
						while(note24.indexOf('<br/>') != -1 || note24.indexOf('<br>') != -1) {
							note24 = note24.replace('<br/>', '\n');
						}
						document.getElementById("hcvNotes").style			=	"table-row";
						document.getElementById("hcvNotes").value			=	note24;
				<%	}if(surBean.getBloodGrouping()!=null){%>
						$("select[name='blood'] option[value='<%=surBean.getBloodGrouping()%>']").attr("selected", true);
				<%	} if(surBean.getBloodGroupingDesc()!=null){			
						String comment="";
						comment=surBean.getBloodGroupingDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note25 = "<%=comment%>";
						while(note25.indexOf('<br/>') != -1 || note25.indexOf('<br>') != -1) {
							note25 = note25.replace('<br/>', '\n');
						}
						document.getElementById("bloodNotes").style			=	"table-row";
						document.getElementById("bloodNotes").value			=	note25;
				<%	}if(surBean.getRhTyping()!=null){%>
						$("select[name='rhType'] option[value='<%=surBean.getRhTyping()%>']").attr("selected", true);
				<%	} if(surBean.getRhTypingDesc()!=null){			
						String comment="";
						comment=surBean.getRhTypingDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note26 = "<%=comment%>";
						while(note26.indexOf('<br/>') != -1 || note26.indexOf('<br>') != -1) {
							note26 = note26.replace('<br/>', '\n');
						}
						document.getElementById("rhTypeNotes").style		=	"table-row";
						document.getElementById("rhTypeNotes").value		=	note26;
				<%	}if(surBean.getBldProductsReserved()!=null){%>
						$("select[name='bloodProduct'] option[value='<%=surBean.getBldProductsReserved()%>']").attr("selected", true);
				<%	} if(surBean.getBldProductsReservedDesc()!=null){			
						String comment="";
						comment=surBean.getBldProductsReservedDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note27 = "<%=comment%>";
						while(note27.indexOf('<br/>') != -1 || note27.indexOf('<br>') != -1) {
							note27 = note27.replace('<br/>', '\n');
						}
						document.getElementById("bloodProductNotes").style	=	"table-row";
						document.getElementById("bloodProductNotes").value	=	note27;
				<%	}if(surBean.getFrozenBiopsyReq()!=null){%>
						$("select[name='frozen'] option[value='<%=surBean.getFrozenBiopsyReq()%>']").attr("selected", true);
				<%	} if(surBean.getFrozenBiopsyReqDesc()!=null){			
						String comment="";
						comment=surBean.getFrozenBiopsyReqDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note28 = "<%=comment%>";
						while(note28.indexOf('<br/>') != -1 || note28.indexOf('<br>') != -1) {
							note28 = note28.replace('<br/>', '\n');
						}
						document.getElementById("frozenNotes").style		=	"table-row";
						document.getElementById("frozenNotes").value		=	note28;
				<%	}if(surBean.getRadiologyFilmsReq()!=null){%>
						$("select[name='radiology'] option[value='<%=surBean.getRadiologyFilmsReq()%>']").attr("selected", true);
				<%	} if(surBean.getRadiologyFilmsReqDesc()!=null){		
						String comment="";
						comment=surBean.getRadiologyFilmsReqDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note29 = "<%=comment%>";
						while(note29.indexOf('<br/>') != -1||note29.indexOf('<br>') != -1) {
							note29 = note29.replace('<br/>', '\n');
						}
						document.getElementById("radiologyNotes").style		=	"table-row";
						document.getElementById("radiologyNotes").value		=	note29;
				<%	}if(surBean.getPainScore()!=null){%>
						$("select[name='painScore'] option[value='<%=surBean.getPainScore()%>']").attr("selected", true);
				<%	} if(surBean.getPainScoreDesc()!=null){		
						String comment="";
						comment=surBean.getPainScoreDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note30 = "<%=comment%>";
						while(note30.indexOf('<br/>') != -1 || note30.indexOf('<br>') != -1) {
							note30 = note30.replace('<br/>', '\n');
						}
						document.getElementById("painScoreNotes").style		=	"table-row";
						document.getElementById("painScoreNotes").value		=	note30;
				<%	}if(surBean.getSurgicalProfile()!=null){%>
						$("select[name='surProfile'] option[value='<%=surBean.getSurgicalProfile()%>']").attr("selected", true);
				<%	} if(surBean.getSurgicalProfileDesc()!=null){		
						String comment="";
						comment=surBean.getSurgicalProfileDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note31 = "<%=comment%>";
						while(note31.indexOf('<br/>') != -1 || note31.indexOf('<br>') != -1) {
							note31 = note31.replace('<br/>', '\n');
						}
						document.getElementById("surProfileNotes").style	=	"table-row";
						document.getElementById("surProfileNotes").value	=	note31;
				<%	}	%>
				/*	-----------------Setting Values of OT Nurse ------------ */
				<%	if(surBean.getIsBandOnOt()!=null){%>
						$("select[name='idBandOT'] option[value='<%=surBean.getIsBandOnOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsBandOnDescOt()!=null){			
						String comment="";
						comment=surBean.getIsBandOnDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note32 = "<%=comment%>";
						while(note32.indexOf('<br/>') != -1 || note32.indexOf('<br>') != -1) {
							note32 = note32.replace('<br/>', '\n');
						}
						document.getElementById("idBandOTNotes").style		=	"table-row";
						document.getElementById("idBandOTNotes").value		=	note32;
				<%	}if(surBean.getIsPacOt()!=null){%>
						$("select[name='pacOT'] option[value='<%=surBean.getIsPacOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsPacDescOt()!=null){			
						String comment="";
						comment=surBean.getIsPacDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note33 = "<%=comment%>";
						while(note33.indexOf('<br/>') != -1 || note33.indexOf('<br>') != -1) {
							note33 = note33.replace('<br/>', '\n');
						}
						document.getElementById("pacOTNotes").style			=	"table-row";
						document.getElementById("pacOTNotes").value			=	note33;
				<%	}if(surBean.getPhysicianClearanceOt()!=null){%>
						$("select[name='phyClearanceOT'] option[value='<%=surBean.getPhysicianClearanceOt()%>']").attr("selected", true);
				<%	} if(surBean.getPhysicianClearanceDescOt()!=null){			
						String comment="";
						comment=surBean.getPhysicianClearanceDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note34 = "<%=comment%>";
						while(note34.indexOf('<br/>') != -1 || note34.indexOf('<br>') != -1) {
							note34 = note34.replace('<br/>', '\n');
						}
						document.getElementById("phyClearanceOTNotes").style	=	"table-row";
						document.getElementById("phyClearanceOTNotes").value	=	note34;
				<%	}if(surBean.getConsentForSurgeryOt()!=null){%>
						$("select[name='consentOT'] option[value='<%=surBean.getConsentForSurgeryOt()%>']").attr("selected", true);
				<%	} if(surBean.getConsentForSurgeryDescOt()!=null){			
						String comment="";
						comment=surBean.getConsentForSurgeryDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note35 = "<%=comment%>";
						while(note35.indexOf('<br/>') != -1 ||note35.indexOf('<br>') != -1) {
							note35 = note35.replace('<br/>', '\n');
						}
						document.getElementById("consentOTNotes").style		=	"table-row";
						document.getElementById("consentOTNotes").value		=	note35;
				<%	}if(surBean.getIdentificationOfSiteOt()!=null){%>
						$("select[name='idForSiteOT'] option[value='<%=surBean.getIdentificationOfSiteOt()%>']").attr("selected", true);
				<%	} if(surBean.getIdentificationOfSiteDescOt()!=null){			
						String comment="";
						comment=surBean.getIdentificationOfSiteDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note36 = "<%=comment%>";
						while(note36.indexOf('<br/>') != -1 || note36.indexOf('<br>') != -1) {
							note36 = note36.replace('<br/>', '\n');
						}
						document.getElementById("idForSiteOTNotes").style	=	"table-row";
						document.getElementById("idForSiteOTNotes").value	=	note36;
				<%	}if(surBean.getIsSkinPrepOt()!=null){%>
						$("select[name='skinOT'] option[value='<%=surBean.getIsSkinPrepOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsSkinPrepDescOt()!=null){			
						String comment="";
						comment=surBean.getIsSkinPrepDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note37 = "<%=comment%>";
						while(note37.indexOf('<br/>') != -1 || note37.indexOf('<br>') != -1) {
							note37 = note37.replace('<br/>', '\n');
						}
						document.getElementById("skinOTNotes").style		=	"table-row";
						document.getElementById("skinOTNotes").value		=	note37;
				<%	}if(surBean.getNbmSinceOt()!=null){%>
						$("select[name='nbmOT'] option[value='<%=surBean.getNbmSinceOt()%>']").attr("selected", true);
				<%	} if(surBean.getNbmSinceDescOt()!=null){			
						String comment="";
						comment=surBean.getNbmSinceDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note38 = "<%=comment%>";
						while(note38.indexOf('<br/>') != -1 || note38.indexOf('<br>') != -1) {
							note38 = note38.replace('<br/>', '\n');
						}
						document.getElementById("nbmOTNotes").style			=	"table-row";
						document.getElementById("nbmOTNotes").value			=	'<%= surBean.getNbmSinceDescOt()%>';
				<%	}if(surBean.getIsAllergiesOt()!=null){%>
						$("select[name='allergiesOT'] option[value='<%=surBean.getIsAllergiesOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsAllergiesDescOt()!=null){		
						String comment="";
						comment=surBean.getIsAllergiesDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note39 = "<%=comment%>";
						while(note39.indexOf('<br/>') != -1 || note39.indexOf('<br>') != -1) {
							note39 = note39.replace('<br/>', '\n');
						}
						document.getElementById("allergiesOTNotes").style	=	"table-row";
						document.getElementById("allergiesOTNotes").value	=	note39;
				<%	}if(surBean.getIsPreOpMedicationsOt()!=null){%>
						$("select[name='preMedOT'] option[value='<%=surBean.getIsPreOpMedicationsOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsPreOpMedicationsDescOt()!=null){			
						String comment="";
						comment=surBean.getIsPreOpMedicationsDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note40 = "<%=comment%>";
						while(note40.indexOf('<br/>') != -1 || note40.indexOf('<br>') != -1) {
							note40 = note40.replace('<br/>', '\n');
						}
						document.getElementById("preMedOTNotes").style		=	"table-row";
						document.getElementById("preMedOTNotes").value		=	note40;
				<%	}if(surBean.getIsAntiplateletsGivenOt()!=null){%>
						$("select[name='plateletOT'] option[value='<%=surBean.getIsAntiplateletsGivenOt()%>']").attr("selected", true);
				<%	} if(surBean.getIsAntiplateletsGivenDescOt()!=null){			
						String comment="";
						comment=surBean.getIsAntiplateletsGivenDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note41 = "<%=comment%>";
						while(note41.indexOf('<br/>') != -1 || note41.indexOf('<br>') != -1) {
							note41 = note41.replace('<br/>', '\n');
						}
						document.getElementById("plateletOTNotes").style	=	"table-row";
						document.getElementById("plateletOTNotes").value	=	note41;
				<%	}if(surBean.getTempOt()!=null){%>
						$("select[name='tempOT'] option[value='<%=surBean.getTempOt()%>']").attr("selected", true);
				<%	} if(surBean.getTempDescOt()!=null){			
						String comment="";
						comment=surBean.getTempDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note42 = "<%=comment%>";
						while(note42.indexOf('<br/>') != -1 || note42.indexOf('<br>') != -1) {
							note42 = note42.replace('<br/>', '\n');
						}
						document.getElementById("tempOTNotes").style		=	"table-row";
						document.getElementById("tempOTNotes").value		=	note42;
				<%	}if(surBean.getPulseOt()!=null){%>
						$("select[name='pulseOT'] option[value='<%=surBean.getPulseOt()%>']").attr("selected", true);
				<%	} if(surBean.getPulseDescOt()!=null){			
						String comment="";
						comment=surBean.getPulseDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note43 = "<%=comment%>";
						while(note43.indexOf('<br/>') != -1 || note43.indexOf('<br>') != -1) {
							note43 = note43.replace('<br/>', '\n');
						}
						document.getElementById("pulseOTNotes").style		=	"table-row";
						document.getElementById("pulseOTNotes").value		=	note43;
				<%	}if(surBean.getRespRateOt()!=null){%>
						$("select[name='respRateOT'] option[value='<%=surBean.getRespRateOt()%>']").attr("selected", true);
				<%	} if(surBean.getRespRateDescOt()!=null){			
						String comment="";
						comment=surBean.getRespRateDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note44 = "<%=comment%>";
						while(note44.indexOf('<br/>') != -1 || note44.indexOf('<br>') != -1) {
							note44 = note44.replace('<br/>', '\n');
						}
						document.getElementById("respRateOTNotes").style	=	"table-row";
						document.getElementById("respRateOTNotes").value	=	note44;
				<%	}if(surBean.getBpOt()!=null){%>
						$("select[name='bpOT'] option[value='<%=surBean.getBpOt()%>']").attr("selected", true);
				<%	} if(surBean.getBpDescOt()!=null){			
						String comment="";
						comment=surBean.getBpDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note45 = "<%=comment%>";
						while(note45.indexOf('<br/>') != -1 || note45.indexOf('<br>') != -1) {
							note45 = note45.replace('<br/>', '\n');
						}
						document.getElementById("bpOTNotes").style			=	"table-row";
						document.getElementById("bpOTNotes").value			=	note45;
				<%	}if(surBean.getBladderOt()!=null){%>
						$("select[name='bladderOT'] option[value='<%=surBean.getBladderOt()%>']").attr("selected", true);
				<%	} if(surBean.getBladderDescOt()!=null){		
						String comment="";
						comment=surBean.getBladderDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note46 = "<%=comment%>";
						while(note46.indexOf('<br/>') != -1 || note46.indexOf('<br>') != -1) {
							note46 = note46.replace('<br/>', '\n');
						}
						document.getElementById("bladderOTNotes").style		=	"table-row";
						document.getElementById("bladderOTNotes").value		=	note46;
				<%	}if(surBean.getOtDressOnOt()!=null){%>
						$("select[name='otDressOT'] option[value='<%=surBean.getOtDressOnOt()%>']").attr("selected", true);
				<%	} if(surBean.getOtDressOnDescOt()!=null){		
						String comment="";
						comment=surBean.getOtDressOnDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note47 = "<%=comment%>";
						while(note47.indexOf('<br/>') != -1 || note47.indexOf('<br>') != -1) {
							note47 = note47.replace('<br/>', '\n');
						}
						document.getElementById("otDressOTNotes").style		=	"table-row";	
						document.getElementById("otDressOTNotes").value		=	note47;
				<%	}if(surBean.getJewellaryOt()!=null){%>
						$("select[name='jewelOT'] option[value='<%=surBean.getJewellaryOt()%>']").attr("selected", true);
				<%	} if(surBean.getJewellaryDescOt()!=null){		
						String comment="";
						comment=surBean.getJewellaryDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note48 = "<%=comment%>";
						while(note48.indexOf('<br/>') != -1 || note48.indexOf('<br>') != -1) {
							note48 = note48.replace('<br/>', '\n');
						}
						document.getElementById("jewelOTNotes").style		=	"table-row";
						document.getElementById("jewelOTNotes").value		=	note48;
				<%	}if(surBean.getProsthesisOt()!=null){%>
						$("select[name='prosethesisOT'] option[value='<%=surBean.getProsthesisOt()%>']").attr("selected", true);
				<%	} if(surBean.getProsthesisDescOt()!=null){			
						String comment="";
						comment=surBean.getProsthesisDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note49 = "<%=comment%>";
						while(note49.indexOf('<br/>') != -1 || note49.indexOf('<br>') != -1) {
							note49 = note49.replace('<br/>', '\n');
						}
						document.getElementById("prosethesisOTNotes").style	=	"table-row";
						document.getElementById("prosethesisOTNotes").value	=	note49;
				<%	}if(surBean.getDenturesOt()!=null){%>
						$("select[name='denturesOT'] option[value='<%=surBean.getDenturesOt()%>']").attr("selected", true);
				<%	} if(surBean.getDenturesDescOt()!=null){			
						String comment="";
						comment=surBean.getDenturesDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note50 = "<%=comment%>";
						while(note50.indexOf('<br/>') != -1 || note50.indexOf('<br>') != -1) {
							note50 = note50.replace('<br/>', '\n');
						}
						document.getElementById("denturesOTNotes").style	=	"table-row";
						document.getElementById("denturesOTNotes").value	=	note50;
				<%	}if(surBean.getPacemakerOt()!=null){%>
						$("select[name='pacemakerOT'] option[value='<%=surBean.getPacemakerOt()%>']").attr("selected", true);
				<%	} if(surBean.getPacemakerDescOt()!=null){			
						String comment="";
						comment=surBean.getPacemakerDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note51 = "<%=comment%>";
						while(note51.indexOf('<br/>') != -1 || note51.indexOf('<br>') != -1) {
							note51 = note51.replace('<br/>', '\n');
						}
						document.getElementById("pacemakerOTNotes").style	=	"table-row";
						document.getElementById("pacemakerOTNotes").value	=	note51;
				<%	}if(surBean.getAvFistulaOnHandOt()!=null){%>
						$("select[name='avFistulaOT'] option[value='<%=surBean.getAvFistulaOnHandOt()%>']").attr("selected", true);
				<%	} if(surBean.getAvFistulaOnHandDescOt()!=null){			
						String comment="";
						comment=surBean.getAvFistulaOnHandDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note52 = "<%=comment%>";
						while(note52.indexOf('<br/>') != -1 || note52.indexOf('<br>') != -1) {
							note52 = note52.replace('<br/>', '\n');
						}
						document.getElementById("avFistulaOTNotes").style	=	"table-row";
						document.getElementById("avFistulaOTNotes").value	=	note52;
				<%	}if(surBean.getHivOt()!=null){%>
						$("select[name='hivOT'] option[value='<%=surBean.getHivOt()%>']").attr("selected", true);
				<%	} if(surBean.getHivDescOt()!=null){			
						String comment="";
						comment=surBean.getHivDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note53 = "<%=comment%>";
						while(note53.indexOf('<br/>') != -1 || note53.indexOf('<br>') != -1) {
							note53 = note53.replace('<br/>', '\n');
						}
						document.getElementById("hivOTNotes").style			=	"table-row";
						document.getElementById("hivOTNotes").value			=	note53;
				<%	}if(surBean.getHbsAgOt()!=null){%>
						$("select[name='hbsAgOT'] option[value='<%=surBean.getHbsAgOt()%>']").attr("selected", true);
				<%	} if(surBean.getHbsAgDescOt()!=null){			
						String comment="";
						comment=surBean.getHbsAgDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note54 = "<%=comment%>";
						while(note54.indexOf('<br/>') != -1 || note54.indexOf('<br>') != -1) {
							note54 = note54.replace('<br/>', '\n');
						}
						document.getElementById("hbsAgOTNotes").style		=	"table-row";
						document.getElementById("hbsAgOTNotes").value		=	note54;
				<%	}if(surBean.getHcvOt()!=null){%>
						$("select[name='hcvOT'] option[value='<%=surBean.getHcvOt()%>']").attr("selected", true);
				<%	} if(surBean.getHcvDescOt()!=null){			
						String comment="";
						comment=surBean.getHcvDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note55 = "<%=comment%>";
						while(note55.indexOf('<br/>') != -1 || note55.indexOf('<br>') != -1) {
							note55 = note55.replace('<br/>', '\n');
						}
						document.getElementById("hcvOTNotes").style			=	"table-row";
						document.getElementById("hcvOTNotes").value			=	note55;
				<%	}if(surBean.getBloodGroupingOt()!=null){%>
						$("select[name='bloodOT'] option[value='<%=surBean.getBloodGroupingOt()%>']").attr("selected", true);
				<%	} if(surBean.getBloodGroupingDescOt()!=null){			
						String comment="";
						comment=surBean.getBloodGroupingDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note56 = "<%=comment%>";
						while(note56.indexOf('<br/>') != -1 || note56.indexOf('<br>') != -1) {
							note56 = note56.replace('<br/>', '\n');
						}
						document.getElementById("bloodOTNotes").style		=	"table-row";
						document.getElementById("bloodOTNotes").value		=	note56;
				<%	}if(surBean.getRhTypingOt()!=null){%>
						$("select[name='rhTypeOT'] option[value='<%=surBean.getRhTypingOt()%>']").attr("selected", true);
				<%	} if(surBean.getRhTypingDescOt()!=null){			
						String comment="";
						comment=surBean.getRhTypingDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note57 = "<%=comment%>";
						while(note57.indexOf('<br/>') != -1 || note57.indexOf('<br>') != -1) {
							note57 = note57.replace('<br/>', '\n');
						}
						document.getElementById("rhTypeOTNotes").style		=	"table-row";
						document.getElementById("rhTypeOTNotes").value		=	note57;
				<%	}if(surBean.getBldProductsReservedOt()!=null){%>
						$("select[name='bloodProductOT'] option[value='<%=surBean.getBldProductsReservedOt()%>']").attr("selected", true);
				<%	} if(surBean.getBldProductsReservedDescOt()!=null){			
						String comment="";
						comment=surBean.getBldProductsReservedDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note58 = "<%=comment%>";
						while(note58.indexOf('<br/>') != -1|| note58.indexOf('<br>') != -1) {
							note58 = note58.replace('<br/>', '\n');
						}
						document.getElementById("bloodProductOTNotes").style	=	"table-row";
						document.getElementById("bloodProductOTNotes").value	=	note58;
				<%	}if(surBean.getFrozenBiopsyReqOt()!=null){%>
						$("select[name='frozenOT'] option[value='<%=surBean.getFrozenBiopsyReqOt()%>']").attr("selected", true);
				<%	} if(surBean.getFrozenBiopsyReqDescOt()!=null){			
						String comment="";
						comment=surBean.getFrozenBiopsyReqDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note59 = "<%=comment%>";
						while(note59.indexOf('<br/>') != -1 || note59.indexOf('<br>') != -1) {
							note59 = note59.replace('<br/>', '\n');
						}
						document.getElementById("frozenOTNotes").style		=	"table-row";
						document.getElementById("frozenOTNotes").value		=	note59;
				<%	}if(surBean.getRadiologyFilmsReqOt()!=null){%>
						$("select[name='radiologyOT'] option[value='<%=surBean.getRadiologyFilmsReqOt()%>']").attr("selected", true);
				<%	} if(surBean.getRadiologyFilmsReqDescOt()!=null){		
						String comment="";
						comment=surBean.getRadiologyFilmsReqDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note60 = "<%=comment%>";
						while(note60.indexOf('<br/>') != -1 || note60.indexOf('<br>') != -1) {
							note60 = note60.replace('<br/>', '\n');
						}
						document.getElementById("radiologyOTNotes").style	=	"table-row";
						document.getElementById("radiologyOTNotes").value	=	note60;
				<%	}if(surBean.getPainScoreOt()!=null){%>
						$("select[name='painScoreOT'] option[value='<%=surBean.getPainScoreOt()%>']").attr("selected", true);
				<%	} if(surBean.getPainScoreDescOt()!=null){			
						String comment="";
						comment=surBean.getPainScoreDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note61 = "<%=comment%>";
						while(note61.indexOf('<br/>') != -1 || note61.indexOf('<br>') != -1) {
							note61 = note61.replace('<br/>', '\n');
						}
						document.getElementById("painScoreOTNotes").style	=	"table-row";
						document.getElementById("painScoreOTNotes").value	=	note61;
				<%	}if(surBean.getSurgicalProfileOt()!=null){%>
						$("select[name='surProfileOT'] option[value='<%=surBean.getSurgicalProfileOt()%>']").attr("selected", true);
				<%	} if(surBean.getSurgicalProfileDescOt()!=null){		
						String comment="";
						comment=surBean.getSurgicalProfileDescOt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note62 = "<%=comment%>";
						while(note62.indexOf('<br/>') != -1 || note62.indexOf('<br>') != -1) {
							note62 = note62.replace('<br/>', '\n');
						}
						document.getElementById("surProfileOTNotes").style	=	"table-row";
						document.getElementById("surProfileOTNotes").value	=	note62;
				<%	}if(surBean.getOtSignOff()!=null && surBean.getOtSignOff().equals("1")){%>
						//alert("test");
						//disableWardFields();
						disableOTFields();
				<%	}else{%>
						disableWardFields();
				<%	}	%>
				
			<%	}else{%>	
					disableFields();
			<%	}	%>
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
				 
				}
			  }
			
			
			} 
			
			function disableWardFields(){
				//alert("disableWardFields");
				 document.getElementById("idBand").disabled=true;
				document.getElementById("pac").disabled=true;
				document.getElementById("skin").disabled=true;
				document.getElementById("otDress").disabled=true;
				document.getElementById("allergies").disabled=true;
				document.getElementById("preMed").disabled=true;
				document.getElementById("platelet").disabled=true;
				document.getElementById("bloodProduct").disabled=true;
				document.getElementById("frozen").disabled=true;
				document.getElementById("radiology").disabled=true;
				document.getElementById("idForSite").disabled=true;
				document.getElementById("phyClearance").disabled=true;
				document.getElementById("surProfile").disabled=true;
				document.getElementById("temp").disabled=true;
				document.getElementById("pulse").disabled=true;
				document.getElementById("respRate").disabled=true;
				document.getElementById("bp").disabled=true;
				document.getElementById("jewel").disabled=true;
				document.getElementById("prosethesis").disabled=true;
				document.getElementById("dentures").disabled=true;
				document.getElementById("avFistula").disabled=true;
				document.getElementById("consent").disabled=true;
				document.getElementById("nbm").disabled=true;
				document.getElementById("bladder").disabled=true;
				document.getElementById("pacemaker").disabled=true;
				document.getElementById("hiv").disabled=true;
				document.getElementById("hcv").disabled=true;
				document.getElementById("hbsAg").disabled=true;
				document.getElementById("rhType").disabled=true;
				document.getElementById("blood").disabled=true;
				document.getElementById("painScore").disabled=true; 
				
				/*	Ward Notes */
				document.getElementById("idBandNotes").readOnly=true;
				document.getElementById("pacNotes").readOnly=true;
				document.getElementById("skinNotes").readOnly=true;
				document.getElementById("otDressNotes").readOnly=true;
				document.getElementById("allergiesNotes").readOnly=true;
				document.getElementById("preMedNotes").readOnly=true;
				document.getElementById("plateletNotes").readOnly=true;
				document.getElementById("bloodProductNotes").readOnly=true;
				document.getElementById("frozenNotes").readOnly=true;
				document.getElementById("radiologyNotes").readOnly=true;
				document.getElementById("idForSiteNotes").readOnly=true;
				document.getElementById("phyClearanceNotes").readOnly=true;
				document.getElementById("surProfileNotes").readOnly=true;
				document.getElementById("tempNotes").readOnly=true;
				document.getElementById("pulseNotes").readOnly=true;
				document.getElementById("respRateNotes").readOnly=true;
				document.getElementById("bpNotes").readOnly=true;
				document.getElementById("jewelNotes").readOnly=true;
				document.getElementById("prosethesisNotes").readOnly=true;
				document.getElementById("denturesNotes").readOnly=true;
				document.getElementById("avFistulaNotes").readOnly=true;
				document.getElementById("consentNotes").readOnly=true;
				document.getElementById("nbmNotes").readOnly=true;
				document.getElementById("bladderNotes").readOnly=true;
				document.getElementById("pacemakerNotes").readOnly=true;
				document.getElementById("hivNotes").readOnly=true;
				document.getElementById("hcvNotes").readOnly=true;
				document.getElementById("hbsAgNotes").readOnly=true;
				document.getElementById("rhTypeNotes").readOnly=true;
				document.getElementById("bloodNotes").readOnly=true;
				document.getElementById("painScoreNotes").readOnly=true;
				
				$("#idBandOT option[value='"+document.getElementById("idBandOT").value+"']").attr("selected",true);
				//$("#idBandOT option[value!='"+document.getElementById("idBandOT").value+"']").attr("disabled","disabled");
				$("#pacOT option[value='"+document.getElementById("pacOT").value+"']").attr("selected",true);
				//$("#pacOT option[value!='"+document.getElementById("pacOT").value+"']").attr("disabled","disabled");
				$("#skinOT option[value='"+document.getElementById("skinOT").value+"']").attr("selected",true);
				//$("#skinOT option[value!='"+document.getElementById("skinOT").value+"']").attr("disabled","disabled");
				$("#otDressOT option[value='"+document.getElementById("otDressOT").value+"']").attr("selected",true);
				//$("#otDressOT option[value!='"+document.getElementById("otDressOT").value+"']").attr("disabled","disabled");
				$("#allergiesOT option[value='"+document.getElementById("allergiesOT").value+"']").attr("selected",true);
				//$("#allergiesOT option[value!='"+document.getElementById("allergiesOT").value+"']").attr("disabled","disabled");
				$("#preMedOT option[value='"+document.getElementById("preMedOT").value+"']").attr("selected",true);
				//$("#preMedOT option[value!='"+document.getElementById("preMedOT").value+"']").attr("disabled","disabled");
				$("#plateletOT option[value='"+document.getElementById("plateletOT").value+"']").attr("selected",true);
				//$("#plateletOT option[value!='"+document.getElementById("plateletOT").value+"']").attr("disabled","disabled");
				$("#bloodProductOT option[value='"+document.getElementById("bloodProductOT").value+"']").attr("selected",true);
				//$("#bloodProductOT option[value!='"+document.getElementById("bloodProductOT").value+"']").attr("disabled","disabled");
				$("#frozenOT option[value='"+document.getElementById("frozenOT").value+"']").attr("selected",true);
				//$("#frozenOT option[value!='"+document.getElementById("frozenOT").value+"']").attr("disabled","disabled");
				$("#radiologyOT option[value='"+document.getElementById("radiologyOT").value+"']").attr("selected",true);
				//$("#radiologyOT option[value!='"+document.getElementById("radiologyOT").value+"']").attr("disabled","disabled");
				$("#idForSiteOT option[value='"+document.getElementById("idForSiteOT").value+"']").attr("selected",true);
				//$("#idForSiteOT option[value!='"+document.getElementById("idForSiteOT").value+"']").attr("disabled","disabled");
				$("#phyClearanceOT option[value='"+document.getElementById("phyClearanceOT").value+"']").attr("selected",true);
				//$("#phyClearanceOT option[value!='"+document.getElementById("phyClearanceOT").value+"']").attr("disabled","disabled");
				$("#surProfileOT option[value='"+document.getElementById("surProfileOT").value+"']").attr("selected",true);
				//$("#surProfileOT option[value!='"+document.getElementById("surProfileOT").value+"']").attr("disabled","disabled");
				$("#tempOT option[value='"+document.getElementById("tempOT").value+"']").attr("selected",true);
				//$("#tempOT option[value!='"+document.getElementById("tempOT").value+"']").attr("disabled","disabled");
				$("#pulseOT option[value='"+document.getElementById("pulseOT").value+"']").attr("selected",true);
				//$("#pulseOT option[value!='"+document.getElementById("pulseOT").value+"']").attr("disabled","disabled");
				$("#respRateOT option[value='"+document.getElementById("respRateOT").value+"']").attr("selected",true);
				//$("#respRateOT option[value!='"+document.getElementById("respRateOT").value+"']").attr("disabled","disabled");
				$("#bpOT option[value='"+document.getElementById("bpOT").value+"']").attr("selected",true);
				//$("#bpOT option[value!='"+document.getElementById("bpOT").value+"']").attr("disabled","disabled");
				$("#jewelOT option[value='"+document.getElementById("jewelOT").value+"']").attr("selected",true);
				//$("#jewelOT option[value!='"+document.getElementById("jewelOT").value+"']").attr("disabled","disabled");
				$("#prosethesisOT option[value='"+document.getElementById("prosethesisOT").value+"']").attr("selected",true);
				//$("#prosethesisOT option[value!='"+document.getElementById("prosethesisOT").value+"']").attr("disabled","disabled");
				$("#denturesOT option[value='"+document.getElementById("denturesOT").value+"']").attr("selected",true);
				//$("#denturesOT option[value!='"+document.getElementById("denturesOT").value+"']").attr("disabled","disabled");
				$("#avFistulaOT option[value='"+document.getElementById("avFistulaOT").value+"']").attr("selected",true);
				//$("#avFistulaOT option[value!='"+document.getElementById("avFistulaOT").value+"']").attr("disabled","disabled");
				$("#consentOT option[value='"+document.getElementById("consentOT").value+"']").attr("selected",true);
				//$("#consentOT option[value!='"+document.getElementById("consentOT").value+"']").attr("disabled","disabled");
				$("#nbmOT option[value='"+document.getElementById("nbmOT").value+"']").attr("selected",true);
				//$("#nbmOT option[value!='"+document.getElementById("nbmOT").value+"']").attr("disabled","disabled");
				$("#bladderOT option[value='"+document.getElementById("bladderOT").value+"']").attr("selected",true);
				//$("#bladderOT option[value!='"+document.getElementById("bladderOT").value+"']").attr("disabled","disabled");
				$("#pacemakerOT option[value='"+document.getElementById("pacemakerOT").value+"']").attr("selected",true);
				//$("#pacemakerOT option[value!='"+document.getElementById("pacemakerOT").value+"']").attr("disabled","disabled");
				$("#hivOT option[value='"+document.getElementById("hivOT").value+"']").attr("selected",true);
				//$("#hivOT option[value!='"+document.getElementById("hivOT").value+"']").attr("disabled","disabled");
				$("#hcvOT option[value='"+document.getElementById("hcvOT").value+"']").attr("selected",true);
				//$("#hcvOT option[value!='"+document.getElementById("hcvOT").value+"']").attr("disabled","disabled");
				$("#hbsAgOT option[value='"+document.getElementById("hbsAgOT").value+"']").attr("selected",true);
				//$("#hbsAgOT option[value!='"+document.getElementById("hbsAgOT").value+"']").attr("disabled","disabled");
				$("#rhTypeOT option[value='"+document.getElementById("rhTypeOT").value+"']").attr("selected",true);
				//$("#rhTypeOT option[value!='"+document.getElementById("rhTypeOT").value+"']").attr("disabled","disabled");
				$("#bloodOT option[value='"+document.getElementById("bloodOT").value+"']").attr("selected",true);
				//$("#bloodOT option[value!='"+document.getElementById("bloodOT").value+"']").attr("disabled","disabled");
				$("#painScoreOT option[value='"+document.getElementById("painScoreOT").value+"']").attr("selected",true);
				//$("#painScoreOT option[value!='"+document.getElementById("painScoreOT").value+"']").attr("disabled","disabled");
				
				
				
				/*$("#idBand option[value='"+document.getElementById("idBand").value+"']").attr("selected",true);
				$("#idBand option[value!='"+document.getElementById("idBand").value+"']").attr("disabled","disabled");
				$("#pac option[value='"+document.getElementById("pac").value+"']").attr("selected",true);
				$("#pac option[value!='"+document.getElementById("pac").value+"']").attr("disabled","disabled");
				$("#skin option[value='"+document.getElementById("skin").value+"']").attr("selected",true);
				$("#skin option[value!='"+document.getElementById("skin").value+"']").attr("disabled","disabled");
				$("#otDress option[value='"+document.getElementById("otDress").value+"']").attr("selected",true);
				$("#otDress option[value!='"+document.getElementById("otDress").value+"']").attr("disabled","disabled");
				$("#allergies option[value='"+document.getElementById("allergies").value+"']").attr("selected",true);
				$("#allergies option[value!='"+document.getElementById("allergies").value+"']").attr("disabled","disabled");
				$("#preMed option[value='"+document.getElementById("preMed").value+"']").attr("selected",true);
				$("#preMed option[value!='"+document.getElementById("preMed").value+"']").attr("disabled","disabled");
				$("#platelet option[value='"+document.getElementById("platelet").value+"']").attr("selected",true);
				$("#platelet option[value!='"+document.getElementById("platelet").value+"']").attr("disabled","disabled");
				$("#bloodProduct option[value='"+document.getElementById("bloodProduct").value+"']").attr("selected",true);
				$("#bloodProduct option[value!='"+document.getElementById("bloodProduct").value+"']").attr("disabled","disabled");
				$("#frozen option[value='"+document.getElementById("frozen").value+"']").attr("selected",true);
				$("#frozen option[value!='"+document.getElementById("frozen").value+"']").attr("disabled","disabled");
				$("#radiology option[value='"+document.getElementById("radiology").value+"']").attr("selected",true);
				$("#radiology option[value!='"+document.getElementById("radiology").value+"']").attr("disabled","disabled");
				$("#idForSite option[value='"+document.getElementById("idForSite").value+"']").attr("selected",true);
				$("#idForSite option[value!='"+document.getElementById("idForSite").value+"']").attr("disabled","disabled");
				$("#phyClearance option[value='"+document.getElementById("phyClearance").value+"']").attr("selected",true);
				$("#phyClearance option[value!='"+document.getElementById("phyClearance").value+"']").attr("disabled","disabled");
				$("#surProfile option[value='"+document.getElementById("surProfile").value+"']").attr("selected",true);
				$("#surProfile option[value!='"+document.getElementById("surProfile").value+"']").attr("disabled","disabled");
				$("#temp option[value='"+document.getElementById("temp").value+"']").attr("selected",true);
				$("#temp option[value!='"+document.getElementById("temp").value+"']").attr("disabled","disabled");
				$("#pulse option[value='"+document.getElementById("pulse").value+"']").attr("selected",true);
				$("#pulse option[value!='"+document.getElementById("pulse").value+"']").attr("disabled","disabled");
				$("#respRate option[value='"+document.getElementById("respRate").value+"']").attr("selected",true);
				$("#respRate option[value!='"+document.getElementById("respRate").value+"']").attr("disabled","disabled");
				$("#bp option[value='"+document.getElementById("bp").value+"']").attr("selected",true);
				$("#bp option[value!='"+document.getElementById("bp").value+"']").attr("disabled","disabled");
				$("#jewel option[value='"+document.getElementById("jewel").value+"']").attr("selected",true);
				$("#jewel option[value!='"+document.getElementById("jewel").value+"']").attr("disabled","disabled");
				$("#prosethesis option[value='"+document.getElementById("prosethesis").value+"']").attr("selected",true);
				$("#prosethesis option[value!='"+document.getElementById("prosethesis").value+"']").attr("disabled","disabled");
				$("#dentures option[value='"+document.getElementById("dentures").value+"']").attr("selected",true);
				$("#dentures option[value!='"+document.getElementById("dentures").value+"']").attr("disabled","disabled");
				$("#avFistula option[value='"+document.getElementById("avFistula").value+"']").attr("selected",true);
				$("#avFistula option[value!='"+document.getElementById("avFistula").value+"']").attr("disabled","disabled");
				$("#consent option[value='"+document.getElementById("consent").value+"']").attr("selected",true);
				$("#consent option[value!='"+document.getElementById("consent").value+"']").attr("disabled","disabled");
				$("#nbm option[value='"+document.getElementById("nbm").value+"']").attr("selected",true);
				$("#nbm option[value!='"+document.getElementById("nbm").value+"']").attr("disabled","disabled");
				$("#bladder option[value='"+document.getElementById("bladder").value+"']").attr("selected",true);
				$("#bladder option[value!='"+document.getElementById("bladder").value+"']").attr("disabled","disabled");
				$("#pacemaker option[value='"+document.getElementById("pacemaker").value+"']").attr("selected",true);
				$("#pacemaker option[value!='"+document.getElementById("pacemaker").value+"']").attr("disabled","disabled");
				$("#hiv option[value='"+document.getElementById("hiv").value+"']").attr("selected",true);
				$("#hiv option[value!='"+document.getElementById("hiv").value+"']").attr("disabled","disabled");
				$("#hcv option[value='"+document.getElementById("hcv").value+"']").attr("selected",true);
				$("#hcv option[value!='"+document.getElementById("hcv").value+"']").attr("disabled","disabled");
				$("#hbsAg option[value='"+document.getElementById("hbsAg").value+"']").attr("selected",true);
				$("#hbsAg option[value!='"+document.getElementById("hbsAg").value+"']").attr("disabled","disabled");
				$("#rhType option[value='"+document.getElementById("rhType").value+"']").attr("selected",true);
				$("#rhType option[value!='"+document.getElementById("rhType").value+"']").attr("disabled","disabled");
				$("#blood option[value='"+document.getElementById("blood").value+"']").attr("selected",true);
				$("#blood option[value!='"+document.getElementById("blood").value+"']").attr("disabled","disabled");
				$("#painScore option[value='"+document.getElementById("painScore").value+"']").attr("selected",true);
				$("#painScore option[value!='"+document.getElementById("painScore").value+"']").attr("disabled","disabled");
				*/
				
			}
			
			function disableOTFields(){
				//alert("disableOTFields");
				 document.getElementById("idBandOT").disabled=true;
				document.getElementById("pacOT").disabled=true;
				document.getElementById("skinOT").disabled=true;
				document.getElementById("otDressOT").disabled=true;
				document.getElementById("allergiesOT").disabled=true;
				document.getElementById("preMedOT").disabled=true;
				document.getElementById("plateletOT").disabled=true;
				document.getElementById("bloodProductOT").disabled=true;
				document.getElementById("frozenOT").disabled=true;
				document.getElementById("radiologyOT").disabled=true;
				document.getElementById("idForSiteOT").disabled=true;
				document.getElementById("phyClearanceOT").disabled=true;
				document.getElementById("surProfileOT").disabled=true;
				document.getElementById("tempOT").disabled=true;
				document.getElementById("pulseOT").disabled=true;
				document.getElementById("respRateOT").disabled=true;
				document.getElementById("bpOT").disabled=true;
				document.getElementById("jewelOT").disabled=true;
				document.getElementById("prosethesisOT").disabled=true;
				document.getElementById("denturesOT").disabled=true;
				document.getElementById("avFistulaOT").disabled=true;
				document.getElementById("consentOT").disabled=true;
				document.getElementById("nbmOT").disabled=true;
				document.getElementById("bladderOT").disabled=true;
				document.getElementById("pacemakerOT").disabled=true;
				document.getElementById("hivOT").disabled=true;
				document.getElementById("hcvOT").disabled=true;
				document.getElementById("hbsAgOT").disabled=true;
				document.getElementById("rhTypeOT").disabled=true;
				document.getElementById("bloodOT").disabled=true;
				document.getElementById("painScoreOT").disabled=true; 
				
				/*OT Notes*/
				document.getElementById("idBandOTNotes").readOnly=true;
				document.getElementById("pacOTNotes").readOnly=true;
				document.getElementById("skinOTNotes").readOnly=true;
				document.getElementById("otDressOTNotes").readOnly=true;
				document.getElementById("allergiesOTNotes").readOnly=true;
				document.getElementById("preMedOTNotes").readOnly=true;
				document.getElementById("plateletOTNotes").readOnly=true;
				document.getElementById("bloodProductOTNotes").readOnly=true;
				document.getElementById("frozenOTNotes").readOnly=true;
				document.getElementById("radiologyOTNotes").readOnly=true;
				document.getElementById("idForSiteOTNotes").readOnly=true;
				document.getElementById("phyClearanceOTNotes").readOnly=true;
				document.getElementById("surProfileOTNotes").readOnly=true;
				document.getElementById("tempOTNotes").readOnly=true;
				document.getElementById("pulseOTNotes").readOnly=true;
				document.getElementById("respRateOTNotes").readOnly=true;
				document.getElementById("bpOTNotes").readOnly=true;
				document.getElementById("jewelOTNotes").readOnly=true;
				document.getElementById("prosethesisOTNotes").readOnly=true;
				document.getElementById("denturesOTNotes").readOnly=true;
				document.getElementById("avFistulaOTNotes").readOnly=true;
				document.getElementById("consentOTNotes").readOnly=true;
				document.getElementById("nbmOTNotes").readOnly=true;
				document.getElementById("bladderOTNotes").readOnly=true;
				document.getElementById("pacemakerOTNotes").readOnly=true;
				document.getElementById("hivOTNotes").readOnly=true;
				document.getElementById("hcvOTNotes").readOnly=true;
				document.getElementById("hbsAgOTNotes").readOnly=true;
				document.getElementById("rhTypeOTNotes").readOnly=true;
				document.getElementById("bloodOTNotes").readOnly=true;
				document.getElementById("painScoreOTNotes").readOnly=true;
				
				
				$("#idBand option[value='"+document.getElementById("idBand").value+"']").attr("selected",true);
				//$("#idBand option[value!='"+document.getElementById("idBand").value+"']").attr("disabled","disabled");
				$("#pac option[value='"+document.getElementById("pac").value+"']").attr("selected",true);
				//$("#pac option[value!='"+document.getElementById("pac").value+"']").attr("disabled","disabled");
				$("#skin option[value='"+document.getElementById("skin").value+"']").attr("selected",true);
				//$("#skin option[value!='"+document.getElementById("skin").value+"']").attr("disabled","disabled");
				$("#otDress option[value='"+document.getElementById("otDress").value+"']").attr("selected",true);
				//$("#otDress option[value!='"+document.getElementById("otDress").value+"']").attr("disabled","disabled");
				$("#allergies option[value='"+document.getElementById("allergies").value+"']").attr("selected",true);
				//$("#allergies option[value!='"+document.getElementById("allergies").value+"']").attr("disabled","disabled");
				$("#preMed option[value='"+document.getElementById("preMed").value+"']").attr("selected",true);
				//$("#preMed option[value!='"+document.getElementById("preMed").value+"']").attr("disabled","disabled");
				$("#platelet option[value='"+document.getElementById("platelet").value+"']").attr("selected",true);
				//$("#platelet option[value!='"+document.getElementById("platelet").value+"']").attr("disabled","disabled");
				$("#bloodProduct option[value='"+document.getElementById("bloodProduct").value+"']").attr("selected",true);
				//$("#bloodProduct option[value!='"+document.getElementById("bloodProduct").value+"']").attr("disabled","disabled");
				$("#frozen option[value='"+document.getElementById("frozen").value+"']").attr("selected",true);
				//$("#frozen option[value!='"+document.getElementById("frozen").value+"']").attr("disabled","disabled");
				$("#radiology option[value='"+document.getElementById("radiology").value+"']").attr("selected",true);
				//$("#radiology option[value!='"+document.getElementById("radiology").value+"']").attr("disabled","disabled");
				$("#idForSite option[value='"+document.getElementById("idForSite").value+"']").attr("selected",true);
				//$("#idForSite option[value!='"+document.getElementById("idForSite").value+"']").attr("disabled","disabled");
				$("#phyClearance option[value='"+document.getElementById("phyClearance").value+"']").attr("selected",true);
				//$("#phyClearance option[value!='"+document.getElementById("phyClearance").value+"']").attr("disabled","disabled");
				$("#surProfile option[value='"+document.getElementById("surProfile").value+"']").attr("selected",true);
				//$("#surProfile option[value!='"+document.getElementById("surProfile").value+"']").attr("disabled","disabled");
				$("#temp option[value='"+document.getElementById("temp").value+"']").attr("selected",true);
				//$("#temp option[value!='"+document.getElementById("temp").value+"']").attr("disabled","disabled");
				$("#pulse option[value='"+document.getElementById("pulse").value+"']").attr("selected",true);
				//$("#pulse option[value!='"+document.getElementById("pulse").value+"']").attr("disabled","disabled");
				$("#respRate option[value='"+document.getElementById("respRate").value+"']").attr("selected",true);
				//$("#respRate option[value!='"+document.getElementById("respRate").value+"']").attr("disabled","disabled");
				$("#bp option[value='"+document.getElementById("bp").value+"']").attr("selected",true);
				//$("#bp option[value!='"+document.getElementById("bp").value+"']").attr("disabled","disabled");
				$("#jewel option[value='"+document.getElementById("jewel").value+"']").attr("selected",true);
				//$("#jewel option[value!='"+document.getElementById("jewel").value+"']").attr("disabled","disabled");
				$("#prosethesis option[value='"+document.getElementById("prosethesis").value+"']").attr("selected",true);
				//$("#prosethesis option[value!='"+document.getElementById("prosethesis").value+"']").attr("disabled","disabled");
				$("#dentures option[value='"+document.getElementById("dentures").value+"']").attr("selected",true);
				//$("#dentures option[value!='"+document.getElementById("dentures").value+"']").attr("disabled","disabled");
				$("#avFistula option[value='"+document.getElementById("avFistula").value+"']").attr("selected",true);
				//$("#avFistula option[value!='"+document.getElementById("avFistula").value+"']").attr("disabled","disabled");
				$("#consent option[value='"+document.getElementById("consent").value+"']").attr("selected",true);
				//$("#consent option[value!='"+document.getElementById("consent").value+"']").attr("disabled","disabled");
				$("#nbm option[value='"+document.getElementById("nbm").value+"']").attr("selected",true);
				//$("#nbm option[value!='"+document.getElementById("nbm").value+"']").attr("disabled","disabled");
				$("#bladder option[value='"+document.getElementById("bladder").value+"']").attr("selected",true);
				//$("#bladder option[value!='"+document.getElementById("bladder").value+"']").attr("disabled","disabled");
				$("#pacemaker option[value='"+document.getElementById("pacemaker").value+"']").attr("selected",true);
				//$("#pacemaker option[value!='"+document.getElementById("pacemaker").value+"']").attr("disabled","disabled");
				$("#hiv option[value='"+document.getElementById("hiv").value+"']").attr("selected",true);
				//$("#hiv option[value!='"+document.getElementById("hiv").value+"']").attr("disabled","disabled");
				$("#hcv option[value='"+document.getElementById("hcv").value+"']").attr("selected",true);
				//$("#hcv option[value!='"+document.getElementById("hcv").value+"']").attr("disabled","disabled");
				$("#hbsAg option[value='"+document.getElementById("hbsAg").value+"']").attr("selected",true);
				//$("#hbsAg option[value!='"+document.getElementById("hbsAg").value+"']").attr("disabled","disabled");
				$("#rhType option[value='"+document.getElementById("rhType").value+"']").attr("selected",true);
				//$("#rhType option[value!='"+document.getElementById("rhType").value+"']").attr("disabled","disabled");
				$("#blood option[value='"+document.getElementById("blood").value+"']").attr("selected",true);
				//$("#blood option[value!='"+document.getElementById("blood").value+"']").attr("disabled","disabled");
				$("#painScore option[value='"+document.getElementById("painScore").value+"']").attr("selected",true);
				//$("#painScore option[value!='"+document.getElementById("painScore").value+"']").attr("disabled","disabled");
				
				
				/*$("#idBandOT option[value='"+document.getElementById("idBandOT").value+"']").attr("selected",true);
				$("#idBandOT option[value!='"+document.getElementById("idBandOT").value+"']").attr("disabled","disabled");
				$("#pacOT option[value='"+document.getElementById("pacOT").value+"']").attr("selected",true);
				$("#pacOT option[value!='"+document.getElementById("pacOT").value+"']").attr("disabled","disabled");
				$("#skinOT option[value='"+document.getElementById("skinOT").value+"']").attr("selected",true);
				$("#skinOT option[value!='"+document.getElementById("skinOT").value+"']").attr("disabled","disabled");
				$("#otDressOT option[value='"+document.getElementById("otDressOT").value+"']").attr("selected",true);
				$("#otDressOT option[value!='"+document.getElementById("otDressOT").value+"']").attr("disabled","disabled");
				$("#allergiesOT option[value='"+document.getElementById("allergiesOT").value+"']").attr("selected",true);
				$("#allergiesOT option[value!='"+document.getElementById("allergiesOT").value+"']").attr("disabled","disabled");
				$("#preMedOT option[value='"+document.getElementById("preMedOT").value+"']").attr("selected",true);
				$("#preMedOT option[value!='"+document.getElementById("preMedOT").value+"']").attr("disabled","disabled");
				$("#plateletOT option[value='"+document.getElementById("plateletOT").value+"']").attr("selected",true);
				$("#plateletOT option[value!='"+document.getElementById("plateletOT").value+"']").attr("disabled","disabled");
				$("#bloodProductOT option[value='"+document.getElementById("bloodProductOT").value+"']").attr("selected",true);
				$("#bloodProductOT option[value!='"+document.getElementById("bloodProductOT").value+"']").attr("disabled","disabled");
				$("#frozenOT option[value='"+document.getElementById("frozenOT").value+"']").attr("selected",true);
				$("#frozenOT option[value!='"+document.getElementById("frozenOT").value+"']").attr("disabled","disabled");
				$("#radiologyOT option[value='"+document.getElementById("radiologyOT").value+"']").attr("selected",true);
				$("#radiologyOT option[value!='"+document.getElementById("radiologyOT").value+"']").attr("disabled","disabled");
				$("#idForSiteOT option[value='"+document.getElementById("idForSiteOT").value+"']").attr("selected",true);
				$("#idForSiteOT option[value!='"+document.getElementById("idForSiteOT").value+"']").attr("disabled","disabled");
				$("#phyClearanceOT option[value='"+document.getElementById("phyClearanceOT").value+"']").attr("selected",true);
				$("#phyClearanceOT option[value!='"+document.getElementById("phyClearanceOT").value+"']").attr("disabled","disabled");
				$("#surProfileOT option[value='"+document.getElementById("surProfileOT").value+"']").attr("selected",true);
				$("#surProfileOT option[value!='"+document.getElementById("surProfileOT").value+"']").attr("disabled","disabled");
				$("#tempOT option[value='"+document.getElementById("tempOT").value+"']").attr("selected",true);
				$("#tempOT option[value!='"+document.getElementById("tempOT").value+"']").attr("disabled","disabled");
				$("#pulseOT option[value='"+document.getElementById("pulseOT").value+"']").attr("selected",true);
				$("#pulseOT option[value!='"+document.getElementById("pulseOT").value+"']").attr("disabled","disabled");
				$("#respRateOT option[value='"+document.getElementById("respRateOT").value+"']").attr("selected",true);
				$("#respRateOT option[value!='"+document.getElementById("respRateOT").value+"']").attr("disabled","disabled");
				$("#bpOT option[value='"+document.getElementById("bpOT").value+"']").attr("selected",true);
				$("#bpOT option[value!='"+document.getElementById("bpOT").value+"']").attr("disabled","disabled");
				$("#jewelOT option[value='"+document.getElementById("jewelOT").value+"']").attr("selected",true);
				$("#jewelOT option[value!='"+document.getElementById("jewelOT").value+"']").attr("disabled","disabled");
				$("#prosethesisOT option[value='"+document.getElementById("prosethesisOT").value+"']").attr("selected",true);
				$("#prosethesisOT option[value!='"+document.getElementById("prosethesisOT").value+"']").attr("disabled","disabled");
				$("#denturesOT option[value='"+document.getElementById("denturesOT").value+"']").attr("selected",true);
				$("#denturesOT option[value!='"+document.getElementById("denturesOT").value+"']").attr("disabled","disabled");
				$("#avFistulaOT option[value='"+document.getElementById("avFistulaOT").value+"']").attr("selected",true);
				$("#avFistulaOT option[value!='"+document.getElementById("avFistulaOT").value+"']").attr("disabled","disabled");
				$("#consentOT option[value='"+document.getElementById("consentOT").value+"']").attr("selected",true);
				$("#consentOT option[value!='"+document.getElementById("consentOT").value+"']").attr("disabled","disabled");
				$("#nbmOT option[value='"+document.getElementById("nbmOT").value+"']").attr("selected",true);
				$("#nbmOT option[value!='"+document.getElementById("nbmOT").value+"']").attr("disabled","disabled");
				$("#bladderOT option[value='"+document.getElementById("bladderOT").value+"']").attr("selected",true);
				$("#bladderOT option[value!='"+document.getElementById("bladderOT").value+"']").attr("disabled","disabled");
				$("#pacemakerOT option[value='"+document.getElementById("pacemakerOT").value+"']").attr("selected",true);
				$("#pacemakerOT option[value!='"+document.getElementById("pacemakerOT").value+"']").attr("disabled","disabled");
				$("#hivOT option[value='"+document.getElementById("hivOT").value+"']").attr("selected",true);
				$("#hivOT option[value!='"+document.getElementById("hivOT").value+"']").attr("disabled","disabled");
				$("#hcvOT option[value='"+document.getElementById("hcvOT").value+"']").attr("selected",true);
				$("#hcvOT option[value!='"+document.getElementById("hcvOT").value+"']").attr("disabled","disabled");
				$("#hbsAgOT option[value='"+document.getElementById("hbsAgOT").value+"']").attr("selected",true);
				$("#hbsAgOT option[value!='"+document.getElementById("hbsAgOT").value+"']").attr("disabled","disabled");
				$("#rhTypeOT option[value='"+document.getElementById("rhTypeOT").value+"']").attr("selected",true);
				$("#rhTypeOT option[value!='"+document.getElementById("rhTypeOT").value+"']").attr("disabled","disabled");
				$("#bloodOT option[value='"+document.getElementById("bloodOT").value+"']").attr("selected",true);
				$("#bloodOT option[value!='"+document.getElementById("bloodOT").value+"']").attr("disabled","disabled");
				$("#painScoreOT option[value='"+document.getElementById("painScoreOT").value+"']").attr("selected",true);
				$("#painScoreOT option[value!='"+document.getElementById("painScoreOT").value+"']").attr("disabled","disabled");
				*/	
			}
			function disableFields(){
			<%	HttpSession session1		=	request.getSession(false);
				if(session1.getAttribute("LoginDetails")!=null){
					UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
					int emyTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
					//System.out.println("*************Id**********************"+emyTypeId);
					if(emyTypeId==1078){//OT Nurse 	%>
						disableWardFields();	
				<%	}else if(emyTypeId==1049){ //Ward Nurse	%>
						disableOTFields();	
				<%	}
				}%>
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
			<%	String category = "";
					if(request.getAttribute("patientCategory")!= null && !request.getAttribute("patientCategory").equals("")){
						category = request.getAttribute("patientCategory").toString();%>
						document.getElementById("payrCategory").innerHTML       =   '<%=category%>';
			<%}	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						alert('<%=status%>');
						/*jQuery.blockUI( { 
							theme:     true, 
							title:    'Pre Operative Checklist', 
							message:  '<%=status%>', 
							timeout:   2000 
						});*/
					<%	if(request.getAttribute("wardStatus") == null){%>
							self.close();
							//window.opener.location.reload();
							
					<%	}	%>					

				<%	}	%>
				loadValues();
			});
			
			function showNotes(id){
				// For ward Nurse
				if(id=="idBand"||id=="pac"||id=="skin"||id=="otDress"){
					if(document.getElementById(id).value=="Yes"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="allergies"||id=="preMed"||id=="platelet"||id=="bloodProduct"||id=="frozen"||id=="radiology"){
					if(document.getElementById(id).value=="No"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="idForSite"||id=="phyClearance"||id=="surProfile"){
					if(document.getElementById(id).value=="Done"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="temp"||id=="pulse"||id=="respRate"||id=="bp"){
					if(document.getElementById(id).value=="Normal"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="jewel"||id=="prosethesis"||id=="dentures"||id=="avFistula"){
					if(document.getElementById(id).value=="Nil"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="consent"){
					if(document.getElementById(id).value=="Taken"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="nbm"){
					if(document.getElementById(id).value=="Last Midnight"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="bladder"){
					if(document.getElementById(id).value=="Voided"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="pacemaker"){
					if(document.getElementById(id).value=="Absent"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="hiv"||id=="hcv"){
					if(document.getElementById(id).value=="Non Reactive"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="hbsAg"){
					if(document.getElementById(id).value=="Negative"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="rhType"){
					if(document.getElementById(id).value=="Positive"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="blood"){
					if(document.getElementById(id).value=="O"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="painScore"){
					if(document.getElementById(id).value=="0"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				/* ---------------------------For OT Nurse---------------------------*/
				if(id=="idBandOT"||id=="pacOT"||id=="skinOT"||id=="otDressOT"){
					if(document.getElementById(id).value=="Yes"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="allergiesOT"||id=="preMedOT"||id=="plateletOT"||id=="bloodProductOT"||id=="frozenOT"||id=="radiologyOT"){
					if(document.getElementById(id).value=="No"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="idForSiteOT"||id=="phyClearanceOT"||id=="surProfileOT"){
					if(document.getElementById(id).value=="Done"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="tempOT"||id=="pulseOT"||id=="respRateOT"||id=="bpOT"){
					if(document.getElementById(id).value=="Normal"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="jewelOT"||id=="prosethesisOT"||id=="denturesOT"||id=="avFistulaOT"){
					if(document.getElementById(id).value=="Nil"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="consentOT"){
					if(document.getElementById(id).value=="Taken"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="nbmOT"){
					if(document.getElementById(id).value=="Last Midnight"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="bladderOT"){
					if(document.getElementById(id).value=="Voided"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="pacemakerOT"){
					if(document.getElementById(id).value=="Absent"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="hivOT"||id=="hcvOT"){
					if(document.getElementById(id).value=="Non Reactive"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="hbsAgOT"){
					if(document.getElementById(id).value=="Negative"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="rhTypeOT"){
					if(document.getElementById(id).value=="Positive"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="bloodOT"){
					if(document.getElementById(id).value=="O"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
				if(id=="painScoreOT"){
					if(document.getElementById(id).value=="0"){
						document.getElementById(id+"Notes").style="display:none";
					}else{
						document.getElementById(id+"Notes").style="table-row";
					}
				}
			}
			
			function closeForm(){
				//window.opener.location.reload();
				self.close();
			}
			
		
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
		</script>
	</head>
	<body >
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3>Pre Operative CheckList</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otNurseWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Encounter ID</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>OT Scheduling Id</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label></strong></td>
											<td>Bed No:</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="room" name="room" value=""></label></strong></td></tr>
											<tr><td width="15%" align="left">Category:</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" name="payrCategory" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table >
					<table width="100%" border="1">
						<tr class='hder'>
							<td  width="50%" align="center">
								Fields Name
							</td>
							<td  width="25%" align="center">
								Ward Nurse
							</td>
							<td  width="25%" align="center">
								OT Nurse
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">ID BandOn</td>
							<td width="25%">
								<select id="idBand" name="idBand" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
							<td width="25%">
								<select id="idBandOT" name="idBandOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr id="idBand1">
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="idBandNotes" id="idBandNotes" class="input_field_medium  validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="idBandOTNotes" id="idBandOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">PAC</td>
							<td width="25%">
								<select id="pac" name="pac" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
							<td width="25%">
								<select id="pacOT" name="pacOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr id="pac1">
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="pacNotes" id="pacNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="pacOTNotes" id="pacOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Physician's Clearance</td>
							<td width="25%">
								<select id="phyClearance" name="phyClearance" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
								</select>
							</td>
							<td width="25%">
								<select id="phyClearanceOT" name="phyClearanceOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
								</select>
							</td>
						</tr>
						<tr id="phyClearance1">
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="phyClearanceNotes" id="phyClearanceNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="phyClearanceOTNotes" id="phyClearanceOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Consent For Surgery</td>
							<td width="25%">
								<select id="consent" name="consent" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Taken">Taken</option>
									<option value="Not Taken">Not Taken</option>
								</select>
							</td>
							<td width="25%">
								<select id="consentOT" name="consentOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Taken">Taken</option>
									<option value="Not Taken">Not Taken</option>
								</select>
							</td>
						</tr>
						<tr id="consent1">
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="consentNotes" id="consentNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="consentOTNotes" id="consentOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Identification Of Site</td>
							<td width="25%">
								<select id="idForSite" name="idForSite" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
									<option value="Not Applicable">Not Applicable</option>
								</select>
							</td>
							<td width="25%">
								<select id="idForSiteOT" name="idForSiteOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
								</select>
							</td>
						</tr>
						<tr id="idForSite1" >
							<td  width="25%" align="right">Comments</td>
							<td width="25%">
								<textarea name="idForSiteNotes" id="idForSiteNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="idForSiteOTNotes" id="idForSiteOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Skin Preparation Completed</td>
							<td width="25%">
								<select id="skin" name="skin" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
							<td width="25%">
								<select id="skinOT" name="skinOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr id="skin1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="skinNotes" id="skinNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="skinOTNotes" id="skinOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">NBM Since</td>
							<td width="25%">
								<select id="nbm" name="nbm" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Last Midnight">Last Midnight</option>
									<option value="4">4hrs</option>
									<option value="6">6hrs</option>
									<option value="Nil">Nil</option>
								</select>
							</td>
							<td width="25%">
								<select id="nbmOT" name="nbmOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Last Midnight">Last Midnight</option>
									<option value="4">4hrs</option>
									<option value="6">6hrs</option>
									<option value="Nil">Nil</option>
								</select>
							</td>
						</tr>
						<tr id="nbm1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="nbmNotes" id="nbmNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="nbmOTNotes" id="nbmOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Allergies</td>
							<td width="25%">
								<select id="allergies" name="allergies" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="allergiesOT" name="allergiesOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="allergies1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="allergiesNotes" id="allergiesNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="allergiesOTNotes" id="allergiesOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pre Op Medication</td>
							<td width="25%">
								<select id="preMed" name="preMed" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="preMedOT" name="preMedOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="preMed1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="preMedNotes" id="preMedNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="preMedOTNotes" id="preMedOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">AntiPlatelets Given</td>
							<td width="25%">
								<select id="platelet" name="platelet" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="plateletOT" name="plateletOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="platelet1" >
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="plateletNotes" id="plateletNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="plateletOTNotes" id="plateletOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Vitals</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Temp</td>
							<td width="25%">
								<select id="temp" name="temp" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypothermia">Hypothermia</option>
									<option value="Hyperthermia">Hyperthermia</option>
								</select>
							</td>
							<td width="25%">
								<select id="tempOT" name="tempOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypothermia">Hypothermia</option>
									<option value="Hyperthermia">Hyperthermia</option>
								</select>
							</td>
						</tr>
						<tr id="temp1" >
							<td width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="tempNotes" id="tempNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="tempOTNotes" id="tempOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pulse</td>
							<td width="25%">
								<select id="pulse" name="pulse" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachycardia">Tachycardia</option>
									<option value="Bradycardia">Bradycardia</option>
								</select>
							</td>
							<td width="25%">
								<select id="pulseOT" name="pulseOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachycardia">Tachycardia</option>
									<option value="Bradycardia">Bradycardia</option>
								</select>
							</td>
						</tr>
						<tr id="pulse1" >
							<td  width="25%" align="right">Comments</td>
							<td width="25%">
								<textarea name="pulseNotes" id="pulseNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="pulseOTNotes" id="pulseOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Resp Rate</td>
							<td width="25%">
								<select id="respRate" name="respRate" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachypnea">Tachypnea</option>
									<option value="Bradypnea">Bradypnea</option>
								</select>
							</td>
							<td width="25%">
								<select id="respRateOT" name="respRateOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachypnea">Tachypnea</option>
									<option value="Bradypnea">Bradypnea</option>
								</select>
							</td>
						</tr>
						<tr id="respRate1" >
							<td  width="25%" align="right">Comments</td>
							<td width="25%">
								<textarea name="respRateNotes" id="respRateNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="respRateOTNotes" id="respRateOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">BP</td>
							<td width="25%">
								<select id="bp" name="bp" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypertension">Hypertension</option>
									<option value="Hypotension">Hypotension</option>
								</select>
							</td>
							<td width="25%">
								<select id="bpOT" name="bpOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypertension">Hypertension</option>
									<option value="Hypotension">Hypotension</option>
								</select>
							</td>
						</tr>
						<tr id="bp1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="bpNotes" id="bpNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="bpOTNotes" id="bpOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Bladder</td>
							<td width="25%">
								<select id="bladder" name="bladder" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Voided">Voided</option>
									<option value="On Catheter">On Catheter</option>
								</select>
							</td>
							<td width="25%">
								<select id="bladderOT" name="bladderOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Voided">Voided</option>
									<option value="On Catheter">On Catheter</option>
								</select>
							</td>
						</tr>
						<tr id="bladder1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="bladderNotes" id="bladderNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="bladderOTNotes" id="bladderOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">OT Dress on</td>
							<td width="25%">
								<select id="otDress" name="otDress" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
							<td width="25%">
								<select id="otDressOT" name="otDressOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr id="otDress1">
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="otDressNotes" id="otDressNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="otDressOTNotes" id="otDressOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Jewellery</td>
							<td width="25%">
								<select id="jewel" name="jewel" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
							<td width="25%">
								<select id="jewelOT" name="jewelOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
						</tr>
						<tr id="jewel1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="jewelNotes" id="jewelNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="jewelOTNotes" id="jewelOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Prosethesis</td>
							<td width="25%">
								<select id="prosethesis" name="prosethesis" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
							<td width="25%">
								<select id="prosethesisOT" name="prosethesisOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
						</tr>
						<tr id="prosethesis1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="prosethesisNotes" id="prosethesisNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="prosethesisOTNotes" id="prosethesisOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Dentures</td>
							<td width="25%">
								<select id="dentures" name="dentures" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
							<td width="25%">
								<select id="denturesOT" name="denturesOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Removed">Removed</option>
								</select>
							</td>
						</tr>
						<tr id="dentures1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="denturesNotes" id="denturesNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="denturesOTNotes" id="denturesOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pacemaker</td>
							<td width="25%">
								<select id="pacemaker" name="pacemaker" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Absent">Absent</option>
									<option value="Present">Present</option>
								</select>
							</td>
							<td width="25%">
								<select id="pacemakerOT" name="pacemakerOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Absent">Absent</option>
									<option value="Present">Present</option>
								</select>
							</td>
						</tr>
						<tr id="pacemaker1" >
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="pacemakerNotes" id="pacemakerNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="pacemakerOTNotes" id="pacemakerOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">AV Fistula on Hand</td>
							<td width="25%">
								<select id="avFistula" name="avFistula" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Right">Right</option>
									<option value="Left">Left</option>
								</select>
							</td>
							<td width="25%">
								<select id="avFistulaOT" name="avFistulaOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Right">Right</option>
									<option value="Left">Left</option>
								</select>
							</td>
						</tr>
						<tr id="avFistula1" >
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="avFistulaNotes" id="avFistulaNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="avFistulaOTNotes" id="avFistulaOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Viral Screening</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">HIV</td>
							<td width="25%">
								<select id="hiv" name="hiv" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Non Reactive">Non Reactive</option>
									<option value="Reactive">Reactive</option>
								</select>
							</td>
							<td width="25%">
								<select id="hivOT" name="hivOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Non Reactive">Non Reactive</option>
									<option value="Reactive">Reactive</option>
								</select>
							</td>
						</tr>
						<tr id="hiv1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="hivNotes" id="hivNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="hivOTNotes" id="hivOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">HBsAg</td>
							<td width="25%">
								<select id="hbsAg" name="hbsAg" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Negative">Negative</option>
									<option value="Positive">Positive</option>
								</select>
							</td>
							<td width="25%">
								<select id="hbsAgOT" name="hbsAgOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Negative">Negative</option>
									<option value="Positive">Positive</option>
								</select>
							</td>
						</tr>
						<tr id="hbsAg1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="hbsAgNotes" id="hbsAgNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="hbsAgOTNotes" id="hbsAgOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">HCV</td>
							<td width="25%">
								<select id="hcv" name="hcv" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Non Reactive">Non Reactive</option>
									<option value="Reactive">Reactive</option>
								</select>
							</td>
							<td width="25%">
								<select id="hcvOT" name="hcvOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Non Reactive">Non Reactive</option>
									<option value="Reactive">Reactive</option>
								</select>
							</td>
						</tr>
						<tr id="hcv1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="hcvNotes" id="hcvNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="hcvOTNotes" id="hcvOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Blood Grouping</td>
							<td width="25%">
								<select id="blood" name="blood" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="O">O</option>
									<option value="A">A</option>
									<option value="B">B</option>
									<option value="AB">AB</option>
									<option value="Not Applicable">Un Known</option>
								</select>
							</td>
							<td width="25%">
								<select id="bloodOT" name="bloodOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="O">O</option>
									<option value="A">A</option>
									<option value="B">B</option>
									<option value="AB">AB</option>
									<option value="Not Applicable">Not Applicable</option>
								</select>
							</td>
						</tr>
						<tr id="blood1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="bloodNotes" id="bloodNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="bloodOTNotes" id="bloodOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Rh Typing</td>
							<td width="25%">
								<select id="rhType" name="rhType" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Positive">Positive</option>
									<option value="Negative">Negative</option>
								</select>
							</td>
							<td width="25%">
								<select id="rhTypeOT" name="rhTypeOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Positive">Positive</option>
									<option value="Negative">Negative</option>
								</select>
							</td>
						</tr>
						<tr id="rhType1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="rhTypeNotes" id="rhTypeNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="rhTypeOTNotes" id="rhTypeOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Blood Products Reserved as advised</td>
							<td width="25%">
								<select id="bloodProduct" name="bloodProduct" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="bloodProductOT" name="bloodProductOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="bloodProduct1" >
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="bloodProductNotes" id="bloodProductNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="bloodProductOTNotes" id="bloodProductOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Frozen Biopsy Required</td>
							<td width="25%">
								<select id="frozen" name="frozen" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="frozenOT" name="frozenOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="frozen1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="frozenNotes" id="frozenNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="frozenOTNotes" id="frozenOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Radiology Films Received</td>
							<td width="25%">
								<select id="radiology" name="radiology" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
							<td width="25%">
								<select id="radiologyOT" name="radiologyOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="radiology1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="radiologyNotes" id="radiologyNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="radiologyOTNotes" id="radiologyOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pain Score</td>
							<td width="25%">
								<select id="painScore" name="painScore" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="0">0</option>
									<option value="1">1</option>
									<option value="2">2</option>
									<option value="3">3</option>
									<option value="4">4</option>
									<option value="5">5</option>
									<option value="6">6</option>
									<option value="7">7</option>
									<option value="8">8</option>
									<option value="9">9</option>
									<option value="10">10</option>
									<option value="Cant Be Accessed">Cant Be Accessed</option>
								</select>
							</td>
							<td width="25%">
								<select id="painScoreOT" name="painScoreOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="0">0</option>
									<option value="1">1</option>
									<option value="2">2</option>
									<option value="3">3</option>
									<option value="4">4</option>
									<option value="5">5</option>
									<option value="6">6</option>
									<option value="7">7</option>
									<option value="8">8</option>
									<option value="9">9</option>
									<option value="10">10</option>
									<option value="Cant Be Accessed">Cant Be Accessed</option>
								</select>
							</td>
						</tr>
						<tr id="painScore1" >
							<td  width="50%" align="right">Comments</td>
							<td width="25%">
								<textarea name="painScoreNotes" id="painScoreNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td width="25%">
								<textarea name="painScoreOTNotes" id="painScoreOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Surgical Profile</td>
							<td width="25%">
								<select id="surProfile" name="surProfile" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
								</select>
							</td>
							<td width="25%">
								<select id="surProfileOT" name="surProfileOT" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Done">Done</option>
									<option value="Not Done">Not Done</option>
								</select>
							</td>
						</tr>
						<tr id="surProfile1" >
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="surProfileNotes" id="surProfileNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
							<td>
								<textarea name="surProfileOTNotes" id="surProfileOTNotes" class="input_field_medium validate[required]" style="overflow:auto;display:none" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("close")) {	%>
										<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
								<%	}
								} else {	%>
								    <%	HttpSession session2		=	request.getSession(false);
									if(session2.getAttribute("LoginDetails")!=null){
										UserProfilesTbl user1	=	(UserProfilesTbl)session2.getAttribute("LoginDetails");
										int emyId			=	user1.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
										//System.out.println("*************Id**********************"+emyId);
										if(emyId==1078 || emyId==1049){//OT Nurse  //Ward Nurse	%>
											<input type="submit" id="add" name="add" class="addPointerEvents" value="Record" onclick="set('savePreOPCheckList')" />
											<input name="add1" type="submit" id="add1" class="addPointerEvents" value="Sign Off" onclick="signOff1('savePreOPCheckList');"/>
										<%	}}%>
							<% 	}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="otWorklistId" name="otWorklistId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>