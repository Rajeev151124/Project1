<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.PostOpChecklistTbl" %>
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
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PostOpChecklistTbl" scope="page" /> 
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
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			
			function set(target) {
				document.saveForm.dispatch.value				=	target;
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
			<%	SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= otForm.getOtWorklistId()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
						var patientIdValue ='<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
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
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(otForm.getOtShedulingTbl().getPatientDetailsTbl())%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
						String completeAge = util.convertDatetoAge(sdfDate2.format(otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()));
						String yearsAge = "";
						String[] splited = completeAge.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							yearsAge = splited[0]+" "+splited[1];
						}else {
							yearsAge = "0 Years";
						}%>		
						document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
				<%	}if(otForm.getFinanceDischargeDate()!=null){%>
						document.getElementById("dischargeDate").innerHTML	 =	'<%=sdfDate1.format(otForm.getFinanceDischargeDate())%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("visit").innerHTML		=	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("attendingDoctor").innerHTML =	'<%=util.getDoctorFullName(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEmpDetailsTbl())%>';
						document.getElementById("admittingDoctor").innerHTML =	'<%=util.getDoctorFullName(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor())%>';
						document.getElementById("speciality").innerHTML		 =	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
						document.getElementById("admissionDate").innerHTML	 =	'<%=sdfDate1.format(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getGeneratedTime())%>';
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
			
			/* ----------------------------Loading Values into Form -----------------------------*/
			<%	if(request.getAttribute("formBean")!=null){
					surBean 	=	(PostOpChecklistTbl) request.getAttribute("formBean");
					if(surBean.getDrainsOrTubes()!=null){ %>	
						$("select[name='drain'] option[value='<%=surBean.getDrainsOrTubes()%>']").attr("selected", true);
				<%	}if(surBean.getFoleysCatheter()!=null){ %>	
						$("select[name='foleys'] option[value='<%=surBean.getFoleysCatheter()%>']").attr("selected", true);
				<%	}if(surBean.getEpiduralCatheter()!=null){ %>	
						$("select[name='epidural'] option[value='<%=surBean.getEpiduralCatheter()%>']").attr("selected", true);
				<%	}if(surBean.getSkinIntact()!=null){ %>	
						$("select[name='skinIntact'] option[value='<%=surBean.getSkinIntact()%>']").attr("selected", true);
				<%	}if(surBean.getPreOpAntibioticsGiven()!=null){ %>	
						$("select[name='antibiotics'] option[value='<%=surBean.getPreOpAntibioticsGiven()%>']").attr("selected", true);
				<%	}if(surBean.getTemp()!=null){ %>	
						$("select[name='temp'] option[value='<%=surBean.getTemp()%>']").attr("selected", true);
				<%	}if(surBean.getPulse()!=null){ %>	
						$("select[name='pulse'] option[value='<%=surBean.getPulse()%>']").attr("selected", true);
				<%	}if(surBean.getRespRate()!=null){ %>	
						$("select[name='respRate'] option[value='<%=surBean.getRespRate()%>']").attr("selected", true);
				<%	}if(surBean.getBp()!=null){ %>	
						$("select[name='bp'] option[value='<%=surBean.getBp()%>']").attr("selected", true);
				<%	}if(surBean.getO2Suppliment()!=null){ %>	
						$("select[name='o2Suppli'] option[value='<%=surBean.getO2Suppliment()%>']").attr("selected", true);
				<%	}if(surBean.getIvFluid()!=null){ %>	
						$("select[name='ivFluid'] option[value='<%=surBean.getIvFluid()%>']").attr("selected", true);
				<%	}if(surBean.getPostOpAnalgesics()!=null){ %>	
						$("select[name='analgesics'] option[value='<%=surBean.getPostOpAnalgesics()%>']").attr("selected", true);
				<%	}if(surBean.getAirway()!=null){ %>	
						$("select[name='airway'] option[value='<%=surBean.getAirway()%>']").attr("selected", true);
				<%	}if(surBean.getPainScore()!=null){ %>	
						$("select[name='painScore'] option[value='<%=surBean.getPainScore()%>']").attr("selected", true);
				<%	}if(surBean.getTypeOfAnesthesia()!=null){ %>	
						$("select[name='anesthesiaType'] option[value='<%=surBean.getTypeOfAnesthesia()%>']").attr("selected", true);
				<%	}if(surBean.getConciousness()!=null){ %>	
						$("select[name='conciousness'] option[value='<%=surBean.getConciousness()%>']").attr("selected", true);
				<%	}if(surBean.getEtTube()!=null){ %>	
						$("select[name='etTube'] option[value='<%=surBean.getEtTube()%>']").attr("selected", true);
				<%	}if(surBean.getDrainsOrTubesDesc()!=null){ 
						String comment="";
						comment=surBean.getDrainsOrTubesDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note = "<%=comment%>";
						while(note.indexOf('<br/>') != -1 ||note.indexOf('<br>') != -1) {
							note = note.replace('<br/>', '\n');
						}
						document.getElementById("drain1").style="table-row";
						document.getElementById("drainNotes").value			=	note;
				<%	}if(surBean.getFoleysCatheterDesc()!=null){  
						String comment="";
						comment=surBean.getFoleysCatheterDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note1 = "<%=comment%>";
						while(note1.indexOf('<br/>') != -1 || note1.indexOf('<br>') != -1) {
							note1 = note1.replace('<br/>', '\n');
						}
						document.getElementById("foleys1").style="table-row";
						document.getElementById("foleysNotes").value		=	note1;
				<%	}if(surBean.getEpiduralCatheterDesc()!=null){  
						String comment="";
						comment=surBean.getEpiduralCatheterDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note2 = "<%=comment%>";
						while(note2.indexOf('<br/>') != -1 ||note2.indexOf('<br>') != -1) {
							note2 = note2.replace('<br/>', '\n');
						}document.getElementById("epidural1").style="table-row";
						document.getElementById("epiduralNotes").value		=	note2;
				<%	}if(surBean.getSkinIntactDesc()!=null){  
						String comment="";
						comment=surBean.getSkinIntactDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note3 = "<%=comment%>";
						while(note3.indexOf('<br/>') != -1 ||note3.indexOf('<br>') != -1) {
							note3 = note3.replace('<br/>', '\n');
						}
						document.getElementById("skinIntact1").style="table-row";
						document.getElementById("skinIntactNotes").value	=	note3;
				<%	}if(surBean.getPreOpAntibioticsGivenDesc()!=null){  
						String comment="";
						comment=surBean.getPreOpAntibioticsGivenDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note4 = "<%=comment%>";
						while(note4.indexOf('<br/>') != -1 || note4.indexOf('<br>') != -1) {
							note4 = note4.replace('<br/>', '\n');
						}
						document.getElementById("antibiotics1").style="table-row";
						document.getElementById("antibioticsNotes").value	=	note4;
				<%	}if(surBean.getTempDesc()!=null){  
						String comment="";
						comment=surBean.getTempDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note5 = "<%=comment%>";
						while(note5.indexOf('<br/>') != -1 || note5.indexOf('<br>') != -1) {
							note5 = note5.replace('<br/>', '\n');
						}
						document.getElementById("temp1").style="table-row";
						document.getElementById("tempNotes").value			=	note5;
				<%	}if(surBean.getPulseDesc()!=null){  
						String comment="";
						comment=surBean.getPulseDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note6 = "<%=comment%>";
						while(note6.indexOf('<br/>') != -1 || note6.indexOf('<br>') != -1) {
							note6 = note6.replace('<br/>', '\n');
						}
						document.getElementById("pulse1").style="table-row";
						document.getElementById("pulseNotes").value			=	note6;
				<%	}if(surBean.getRespRateDesc()!=null){  
						String comment="";
						comment=surBean.getRespRateDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note7 = "<%=comment%>";
						while(note7.indexOf('<br/>') != -1 || note7.indexOf('<br>') != -1) {
							note7 = note7.replace('<br/>', '\n');
						}
						document.getElementById("respRate1").style="table-row";
						document.getElementById("respRateNotes").value		=	note7;
				<%	}if(surBean.getBpDesc()!=null){  
						String comment="";
						comment=surBean.getBpDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note8 = "<%=comment%>";
						while(note8.indexOf('<br/>') != -1 || note8.indexOf('<br>') != -1) {
							note8 = note8.replace('<br/>', '\n');
						}
						document.getElementById("bp1").style="table-row";
						document.getElementById("bpNotes").value			=	note8;
				<%	}if(surBean.getO2SupplimentDesc()!=null){  
						String comment="";
						comment=surBean.getO2SupplimentDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note9 = "<%=comment%>";
						while(note9.indexOf('<br/>') != -1 || note9.indexOf('<br>') != -1) {
							note9 = note9.replace('<br/>', '\n');
						}
						document.getElementById("o2Suppli1").style="table-row";
						document.getElementById("o2SuppliNotes").value		=	note9;
				<%	}if(surBean.getIvFluidDesc()!=null){  
						String comment="";
						comment=surBean.getIvFluidDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note10 = "<%=comment%>";
						while(note10.indexOf('<br/>') != -1 || note10.indexOf('<br>') != -1) {
							note10 = note10.replace('<br/>', '\n');
						}
						document.getElementById("ivFluid1").style="table-row";
						document.getElementById("ivFluidNotes").value		=	note10;
						//document.getElementById("ivFluidNotes").disabled	=	true;
				<%	}if(surBean.getPostOpAnalgesicsDesc()!=null){  
						String comment="";
						comment=surBean.getPostOpAnalgesicsDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note11 = "<%=comment%>";
						while(note11.indexOf('<br/>') != -1 || note11.indexOf('<br>') != -1) {
							note11 = note11.replace('<br/>', '\n');
						}
						document.getElementById("analgesics1").style="table-row";
						document.getElementById("analgesicsNotes").value	=	note11;
						document.getElementById("analgesicsNotes").disabled	=	true;
				<%	}if(surBean.getAirwayDesc()!=null){  
						String comment="";
						comment=surBean.getAirwayDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note12 = "<%=comment%>";
						while(note12.indexOf('<br/>') != -1 || note12.indexOf('<br>') != -1) {
							note12 = note12.replace('<br/>', '\n');
						}
						document.getElementById("airway1").style="table-row";
						document.getElementById("airwayNotes").value		=	note12;
						document.getElementById("airwayNotes").disabled	=	true;
				<%	}if(surBean.getPainScoreDesc()!=null){  
						String comment="";
						comment=surBean.getPainScoreDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note13 = "<%=comment%>";
						while(note13.indexOf('<br/>') != -1 || note13.indexOf('<br>') != -1) {
							note13 = note13.replace('<br/>', '\n');
						}
						document.getElementById("painScore1").style="table-row";
						document.getElementById("painScoreNotes").value		=	note13;
				<%	}if(surBean.getGeneratedBy()!=null){  %>
						document.getElementById("generatedBy").value	=	'<%=surBean.getGeneratedBy()%>';
				<%	}if(surBean.getGeneratedDate()!=null) {	%>
						document.getElementById("generatedDate").value	=	'<%=sdfDate1.format(surBean.getGeneratedDate())%>';
				<%	}
					if(surBean.getSignOff()!=null && surBean.getSignOff().equals("1")){%>
						disableField();
				<%	}	%>	
			<%	}%>
			}
			
			function disableField(){
				document.getElementById("painScoreNotes").readOnly	=	true;
				document.getElementById("airwayNotes").readOnly	=	true;
				document.getElementById("analgesicsNotes").readOnly	=	true;
				document.getElementById("ivFluidNotes").readOnly	=	true;
				document.getElementById("o2SuppliNotes").readOnly	=	true;
				document.getElementById("bpNotes").readOnly	=	true;
				document.getElementById("respRateNotes").readOnly	=	true;
				document.getElementById("pulseNotes").readOnly	=	true;
				document.getElementById("tempNotes").readOnly	=	true;
				document.getElementById("antibioticsNotes").readOnly	=	true;
				document.getElementById("skinIntactNotes").readOnly	=	true;
				document.getElementById("epiduralNotes").readOnly	=	true;
				document.getElementById("foleysNotes").readOnly	=	true;
				document.getElementById("drainNotes").readOnly	=	true;
				
				$("#etTube option[value='"+document.getElementById("etTube").value+"']").attr("selected",true);
				$("#etTube option[value!='"+document.getElementById("etTube").value+"']").attr("disabled","disabled");
				$("#conciousness option[value='"+document.getElementById("conciousness").value+"']").attr("selected",true);
				$("#conciousness option[value!='"+document.getElementById("conciousness").value+"']").attr("disabled","disabled");
				$("#anesthesiaType option[value='"+document.getElementById("anesthesiaType").value+"']").attr("selected",true);
				$("#anesthesiaType option[value!='"+document.getElementById("anesthesiaType").value+"']").attr("disabled","disabled");
				$("#painScore option[value='"+document.getElementById("painScore").value+"']").attr("selected",true);
				$("#painScore option[value!='"+document.getElementById("painScore").value+"']").attr("disabled","disabled");
				$("#airway option[value='"+document.getElementById("airway").value+"']").attr("selected",true);
				$("#airway option[value!='"+document.getElementById("airway").value+"']").attr("disabled","disabled");
				$("#analgesics option[value='"+document.getElementById("analgesics").value+"']").attr("selected",true);
				$("#analgesics option[value!='"+document.getElementById("analgesics").value+"']").attr("disabled","disabled");
				$("#ivFluid option[value='"+document.getElementById("ivFluid").value+"']").attr("selected",true);
				$("#ivFluid option[value!='"+document.getElementById("ivFluid").value+"']").attr("disabled","disabled");
				$("#o2Suppli option[value='"+document.getElementById("o2Suppli").value+"']").attr("selected",true);
				$("#o2Suppli option[value!='"+document.getElementById("o2Suppli").value+"']").attr("disabled","disabled");
				$("#bp option[value='"+document.getElementById("bp").value+"']").attr("selected",true);
				$("#bp option[value!='"+document.getElementById("bp").value+"']").attr("disabled","disabled");
				$("#respRate option[value='"+document.getElementById("respRate").value+"']").attr("selected",true);
				$("#respRate option[value!='"+document.getElementById("respRate").value+"']").attr("disabled","disabled");
				$("#pulse option[value='"+document.getElementById("pulse").value+"']").attr("selected",true);
				$("#pulse option[value!='"+document.getElementById("pulse").value+"']").attr("disabled","disabled");
				$("#temp option[value='"+document.getElementById("temp").value+"']").attr("selected",true);
				$("#temp option[value!='"+document.getElementById("temp").value+"']").attr("disabled","disabled");
				$("#antibiotics option[value='"+document.getElementById("antibiotics").value+"']").attr("selected",true);
				$("#antibiotics option[value!='"+document.getElementById("antibiotics").value+"']").attr("disabled","disabled");
				$("#skinIntact option[value='"+document.getElementById("skinIntact").value+"']").attr("selected",true);
				$("#skinIntact option[value!='"+document.getElementById("skinIntact").value+"']").attr("disabled","disabled");
				$("#epidural option[value='"+document.getElementById("epidural").value+"']").attr("selected",true);
				$("#epidural option[value!='"+document.getElementById("epidural").value+"']").attr("disabled","disabled");
				$("#foleys option[value='"+document.getElementById("foleys").value+"']").attr("selected",true);
				$("#foleys option[value!='"+document.getElementById("foleys").value+"']").attr("disabled","disabled");
				$("#drain option[value='"+document.getElementById("drain").value+"']").attr("selected",true);
				$("#drain option[value!='"+document.getElementById("drain").value+"']").attr("disabled","disabled");
				
				
				/* document.getElementById("etTube").disabled	=	true;
				document.getElementById("conciousness").disabled	=	true;
				document.getElementById("anesthesiaType").disabled	=	true;
				document.getElementById("painScore").disabled	=	true;
				document.getElementById("airway").disabled	=	true;
				document.getElementById("analgesics").disabled	=	true;
				document.getElementById("ivFluid").disabled	=	true;
				document.getElementById("o2Suppli").disabled	=	true;
				document.getElementById("bp").disabled	=	true;
				document.getElementById("respRate").disabled	=	true;
				document.getElementById("pulse").disabled	=	true;
				document.getElementById("temp").disabled	=	true;
				document.getElementById("antibiotics").disabled	=	true;
				document.getElementById("skinIntact").disabled	=	true;
				document.getElementById("epidural").disabled	=	true;
				document.getElementById("foleys").disabled	=	true;
				document.getElementById("drain").disabled	=	true;*/
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//document.getElementById('generatedBy').value='<%=request.getParameter("generatedBy")%>';
				//document.getElementById('generatedDate').value='<%=request.getParameter("date")%>';
			<%	if(request.getAttribute("status") != null) {
					String status 		=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Post Operative CheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					self.close();
				//	window.opener.location.reload();
					
			<%	}	%>		
				loadValues();
			});
			
			function showNotes(id){
				if(id=="drain"||id=="foleys"||id=="epidural"){
					if(document.getElementById(id).value=="Absent"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="skinIntact"){
					if(document.getElementById(id).value=="Yes"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="antibiotics"){
					if(document.getElementById(id).value=="No"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="temp"||id=="pulse"||id=="respRate"||id=="bp"){
					if(document.getElementById(id).value=="Normal"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="o2Suppli"||id=="ivFluid"){
					if(document.getElementById(id).value=="Nil"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				
				if(id=="analgesics"){
					if(document.getElementById(id).value=="Not Given"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="airway"){
					if(document.getElementById(id).value=="Patent"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
				if(id=="painScore"){
					if(document.getElementById(id).value=="0"){
						document.getElementById(id+"1").style="display:none";
					}else{
						document.getElementById(id+"1").style="table-row";
					}
				}
			}
			
			function closeForm(){
			//	window.opener.location.reload();
				self.close();
			}
			function printForm(){
				var url='otNotesPrint.jsp';
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:650;dialogLeft:150px; dialogTop:70px;');
			}
			
			
			
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3 id="titletxt1">Post Operative CheckList</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otNurseWorkListAction.do" method="post">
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
											<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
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
											<td>Admitting Doctor</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="admittingDoctor" name="attendingDoctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Admission Date</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="admissionDate" name="admissionDate" value=""></label></strong></td>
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
							<td colspan="2">
								<fieldset class="step">
									<legend>Vitals</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Temp</td>
							<td width="50%">
								<select id="temp" name="temp" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypothermia">Hypothermia</option>
									<option value="Hyperthermia">Hyperthermia</option>
								</select>
							</td>
						</tr>
						<tr id="temp1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="tempNotes" id="tempNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pulse</td>
							<td width="50%">
								<select id="pulse" name="pulse" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachycardia">Tachycardia</option>
									<option value="Bradycardia">Bradycardia</option>
								</select>
							</td>
						</tr>
						<tr id="pulse1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="pulseNotes" id="pulseNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Resp Rate</td>
							<td width="50%">
								<select id="respRate" name="respRate" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Tachypnea">Tachypnea</option>
									<option value="Bradypnea">Bradypnea</option>
								</select>
							</td>
						</tr>
						<tr id="respRate1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="respRateNotes" id="respRateNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">BP</td>
							<td width="50%">
								<select id="bp" name="bp" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Normal">Normal</option>
									<option value="Hypertension">Hypertension</option>
									<option value="Hypotension">Hypotension</option>
								</select>
							</td>
						</tr>
						<tr id="bp1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="bpNotes" id="bpNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pre Op antibiotics given</td>
							<td width="50%">
								<select id="antibiotics" name="antibiotics" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="No">No</option>
									<option value="Yes">Yes</option>
								</select>
							</td>
						</tr>
						<tr id="antibiotics1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="antibioticsNotes" id="antibioticsNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Type of Anaesthesia</td>
							<td width="50%">
								<select id="anesthesiaType" name="anesthesiaType" class="input_field_mdropdown validate[required]" >
									<option value="GA">GA</option>
									<option value="SA">SA</option>
									<option value="SA+Epi">SA+Epi</option>
									<option value="MAC">MAC</option>
									<option value="Local">Local</option>
									<option value="Nil">Nil</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Conciousness</td>
							<td width="50%">
								<select id="conciousness" name="conciousness" class="input_field_mdropdown validate[required]">
									<option value="Fully Awake">Fully Awake</option>
									<option value="Arousable on calling">Arousable on calling</option>
									<option value="Unresponsive">Unresponsive</option>
									<option value="Not Applicable">Not Applicable</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">O2 Suppliment</td>
							<td width="50%">
								<select id="o2Suppli" name="o2Suppli" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="O2 Mask">O2 Mask</option>
									<option value="Nasal Prongs">Nasal Prongs</option>
								</select>
							</td>
						</tr>
						<tr id="o2Suppli1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="o2SuppliNotes" id="o2SuppliNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">ET Tube</td>
							<td width="50%">
								<select id="etTube" name="etTube" class="input_field_mdropdown validate[required]">
									<option value="On Ventilation">On Ventilation</option>
									<option value="Extubated">Extubated</option>
									<option value="Not Applicable">Not Applicable</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Airway</td>
							<td width="50%">
								<select id="airway" name="airway" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Patent">Patent</option>
									<option value="OPA">OPA</option>
									<option value="NPA">NPA</option>
								</select>
							</td>
						</tr>
						<tr id="airway1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="airwayNotes" id="airwayNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">IV Fluid</td>
							<td width="50%">
								<select id="ivFluid" name="ivFluid" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Nil">Nil</option>
									<option value="Onflow">OnFlow</option>
								</select>
							</td>
						</tr>
						<tr id="ivFluid1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="ivFluidNotes" id="ivFluidNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pain Score</td>
							<td width="50%">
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
						</tr>
						<tr id="painScore1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="painScoreNotes" id="painScoreNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Drain/Tubes</td>
							<td width="50%">
								<select id="drain" name="drain" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Absent">Absent</option>
									<option value="Present">Present</option>
								</select>
							</td>
						</tr>
						<tr id="drain1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="drainNotes" id="drainNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Foleys Catheter</td>
							<td width="50%">
								<select id="foleys" name="foleys" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Absent">Absent</option>
									<option value="Present">Present</option>
								</select>
							</td>
						</tr>
						<tr id="foleys1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="foleysNotes" id="foleysNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Skin Intact</td>
							<td width="50%">
								<select id="skinIntact" name="skinIntact" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr id="skinIntact1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="skinIntactNotes" id="skinIntactNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Post OP Analgesics</td>
							<td width="50%">
								<select id="analgesics" name="analgesics" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Not Given">Not Given</option>
									<option value="Given">Given</option>
								</select>
							</td>
						</tr>
						<tr id="analgesics1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="analgesicsNotes" id="analgesicsNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Epidural Catheter</td>
							<td width="50%">
								<select id="epidural" name="epidural" class="input_field_mdropdown validate[required]" onchange="showNotes(this.id)">
									<option value="Absent">Absent</option>
									<option value="Present">Present</option>
								</select>
							</td>
						</tr>
						<tr id="epidural1" style="display:none">
							<td  width="50%" align="right">Comments</td>
							<td>
								<textarea name="epiduralNotes" id="epiduralNotes" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("close")) {	%>
										<input name="print" type="button" value="Print" id="print" onclick="printForm()"/>
										<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
				<%					}
								} else {	%>
									<input type="submit" id="add" name="add" value="Record" class="addPointerEvents" onclick="set('savePostOPCheckList')" />
									<input name="add1" type="submit" id="add1" value="Sign Off" class="addPointerEvents" onclick="signOff1('savePostOPCheckList');"/>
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