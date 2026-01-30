<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.SwabCountOtTbl" %>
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
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.SwabCountOtTbl" scope="page" /> 
	<head>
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
			}
		
			function loadValues() {
			
			<%	if(request.getAttribute("count")!=null){
					Integer count	=	(Integer)request.getAttribute("count");%>
					document.saveForm.count.value			=	'<%= count%>';
			<%	}%>
			/* ----------------------------Patient Banner -----------------------------*/
			<%	if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.saveForm.otWorklistId.value			=	'<%= otForm.getOtWorklistId()%>';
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
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()+"  "+otForm.getOtShedulingTbl().getPatientDetailsTbl().getLastName()%>';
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
						//createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}
					}	%>	
			<%	}	%>
			
			/* -------------------------------Loading values into Form------------------------- */
			<%	if(request.getAttribute("formBean")!=null){
					surBean 	=	(SwabCountOtTbl) request.getAttribute("formBean");
					if(surBean.getSwabCountOtId()!=null){ %>
						document.getElementById("swabCountId").value			=	'<%= surBean.getSwabCountOtId()%>';
				<%	}if(request.getAttribute("count")!=null){
						Integer count	=	(Integer)request.getAttribute("count");
						if(count==1){%>
							addFirstValues();
					<%	}else if(count==2){%>
							addFirstValues();
							addSecondValues();
					<%	}else if(count==3){%>
							addFirstValues();
							addSecondValues();
							addThirdValues();
					<%	}else if(count==4){%>
							/*addFirstValues();
							addSecondValues();
							addThirdValues();
							addFourthValues();*/
							addAllValues();
					<%	}else if(count==5){%>
							addAllValues();
					<%	}
						
					}
				}	%>
			} 
			
			function addFirstValues(){
			<%	if(surBean.getGauzeOneCnt()!=null){%>
					document.getElementById("gauze1").value		=	'<%=surBean.getGauzeOneCnt()%>';
					document.getElementById("gauze1").readOnly	=	true;
					$('#gauze2').addClass('validate[required]');		
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeOneCnt()!=null){%>
					document.getElementById("rayGauze1").value		=	'<%=surBean.getRaytecGauzeOneCnt()%>';
					document.getElementById("rayGauze1").readOnly	=	true;
					$('#rayGauze2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdOneCnt()!=null){%>
					document.getElementById("rayAbd1").value		=	'<%=surBean.getRaytecAbdOneCnt()%>';
					document.getElementById("rayAbd1").readOnly	=	true;
					$('#rayAbd2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeOneCnt()!=null){%>
					document.getElementById("raySpnge1").value		=	'<%=surBean.getRaytecSpongeOneCnt()%>';
					document.getElementById("raySpnge1").readOnly	=	true;
					$('#raySpnge2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeOneCnt()!=null){%>
					document.getElementById("ribGauze1").value		=	'<%=surBean.getRibbonGauzeOneCnt()%>';
					document.getElementById("ribGauze1").readOnly	=	true;
					$('#ribGauze2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsOneCnt()!=null){%>
					document.getElementById("peanuts1").value		=	'<%=surBean.getPeanutsOneCnt()%>';
					document.getElementById("peanuts1").readOnly	=	true;
					$('#peanuts2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsOneCnt()!=null){%>
					document.getElementById("cotton1").value		=	'<%=surBean.getCottonoidsOneCnt()%>';
					document.getElementById("cotton1").readOnly	=	true;
					$('#cotton2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesOneCnt()!=null){%>
					document.getElementById("patties1").value		=	'<%=surBean.getPattiesOneCnt()%>';
					document.getElementById("patties1").readOnly	=	true;
					$('#patties2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesOneCnt()!=null){%>
					document.getElementById("blades1").value		=	'<%=surBean.getBladesOneCnt()%>';
					document.getElementById("blades1").readOnly	=	true;	
					$('#blades2').addClass('validate[required]');
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesOneCnt()!=null){%>
					document.getElementById("needles1").value		=	'<%=surBean.getNeedlesOneCnt()%>';
					document.getElementById("needles1").readOnly	=	true;
					$('#needles2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesOneCnt()!=null){%>
					document.getElementById("atrNeedles1").value		=	'<%=surBean.getAtrNeedlesOneCnt()%>';
					document.getElementById("atrNeedles1").readOnly	=	true;
					$('#atrNeedles2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlOneCnt()!=null){%>
					document.getElementById("vessel1").value		=	'<%=surBean.getVlOneCnt()%>';
					document.getElementById("vessel1").readOnly	=	true;
					$('#vessel2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsOneCnt()!=null){%>
					document.getElementById("bullDog1").value		=	'<%=surBean.getBulldogsOneCnt()%>';
					document.getElementById("bullDog1").readOnly	=	true;
					$('#bullDog2').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsOneCnt()!=null){%>
				document.getElementById("instruments1").value		=	'<%=surBean.getInstrumentsOneCnt()%>';
				document.getElementById("instruments1").readOnly	=	true;
				$('#instruments2').addClass('validate[required]');	
		<%	}else{	%>
				disableRow("instruments");					
		<%	}%>
			}
			
			function addSecondValues(){
			<%	if(surBean.getGauzeOneAdditions()!=null){%>
					document.getElementById("gauze2").value		=	'<%=surBean.getGauzeOneAdditions()%>';
					document.getElementById("gauze2").readOnly	=	true;
					$('#gauze3').addClass('validate[required]');		
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeOneAdditions()!=null){%>
					document.getElementById("rayGauze2").value		=	'<%=surBean.getRaytecGauzeOneAdditions()%>';
					document.getElementById("rayGauze2").readOnly	=	true;
					$('#rayGauze3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdOneAdditions()!=null){%>
					document.getElementById("rayAbd2").value		=	'<%=surBean.getRaytecAbdOneAdditions()%>';
					document.getElementById("rayAbd2").readOnly	=	true;
					$('#rayAbd3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeOneAdditions()!=null){%>
					document.getElementById("raySpnge2").value		=	'<%=surBean.getRaytecSpongeOneAdditions()%>';
					document.getElementById("raySpnge2").readOnly	=	true;
					$('#raySpnge3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeOneAdditions()!=null){%>
					document.getElementById("ribGauze2").value		=	'<%=surBean.getRibbonGauzeOneAdditions()%>';
					document.getElementById("ribGauze2").readOnly	=	true;
					$('#ribGauze3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsOneAdditions()!=null){%>
					document.getElementById("peanuts2").value		=	'<%=surBean.getPeanutsOneAdditions()%>';
					document.getElementById("peanuts2").readOnly	=	true;
					$('#peanuts3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsOneAdditions()!=null){%>
					document.getElementById("cotton2").value		=	'<%=surBean.getCottonoidsOneAdditions()%>';
					document.getElementById("cotton2").readOnly	=	true;
					$('#cotton3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesOneAdditions()!=null){%>
					document.getElementById("patties2").value		=	'<%=surBean.getPattiesOneAdditions()%>';
					document.getElementById("patties2").readOnly	=	true;
					$('#patties3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesOneAdditions()!=null){%>
					document.getElementById("blades2").value		=	'<%=surBean.getBladesOneAdditions()%>';
					document.getElementById("blades2").readOnly	=	true;	
					$('#blades3').addClass('validate[required]');
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesOneAdditions()!=null){%>
					document.getElementById("needles2").value		=	'<%=surBean.getNeedlesOneAdditions()%>';
					document.getElementById("needles2").readOnly	=	true;
					$('#needles3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesOneAdditions()!=null){%>
					document.getElementById("atrNeedles2").value		=	'<%=surBean.getAtrNeedlesOneAdditions()%>';
					document.getElementById("atrNeedles2").readOnly	=	true;
					$('#atrNeedles3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlOneAdditions()!=null){%>
					document.getElementById("vessel2").value		=	'<%=surBean.getVlOneAdditions()%>';
					document.getElementById("vessel2").readOnly	=	true;
					$('#vessel3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsOneAdditions()!=null){%>
					document.getElementById("bullDog2").value		=	'<%=surBean.getBulldogsOneAdditions()%>';
					document.getElementById("bullDog2").readOnly	=	true;
					$('#bullDog3').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsOneAdditions()!=null){%>
				document.getElementById("instruments2").value		=	'<%=surBean.getInstrumentsOneAdditions()%>';
				document.getElementById("instruments2").readOnly	=	true;
				$('#instruments3').addClass('validate[required]');	
			<%	}else{	%>
				disableRow("instruments");					
			<%	}%>
				}
			
			function addThirdValues(){
			<%	if(surBean.getGauzeTwoCnt()!=null){%>
					document.getElementById("gauze3").value		=	'<%=surBean.getGauzeTwoCnt()%>';
					document.getElementById("gauze3").readOnly	=	true;
					addAfterSecondCount('gauze');
					$('#gauze4').addClass('validate[required]');
					addValidationToActualCount("gauze");	
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeTwoCnt()!=null){%>
					document.getElementById("rayGauze3").value		=	'<%=surBean.getRaytecGauzeTwoCnt()%>';
					document.getElementById("rayGauze3").readOnly	=	true;
					addAfterSecondCount('rayGauze');
					$('#rayGauze4').addClass('validate[required]');	
					addValidationToActualCount("rayGauze");
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdTwoCnt()!=null){%>
					document.getElementById("rayAbd3").value		=	'<%=surBean.getRaytecAbdTwoCnt()%>';
					document.getElementById("rayAbd3").readOnly	=	true;
					addAfterSecondCount('rayAbd');
					$('#rayAbd4').addClass('validate[required]');
					addValidationToActualCount("rayAbd");	
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeTwoCnt()!=null){%>
					document.getElementById("raySpnge3").value		=	'<%=surBean.getRaytecSpongeTwoCnt()%>';
					document.getElementById("raySpnge3").readOnly	=	true;
					addAfterSecondCount('raySpnge');
					$('#raySpnge4').addClass('validate[required]');	
					addValidationToActualCount("raySpnge");
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeTwoCnt()!=null){%>
					document.getElementById("ribGauze3").value		=	'<%=surBean.getRibbonGauzeTwoCnt()%>';
					document.getElementById("ribGauze3").readOnly	=	true;
					addAfterSecondCount('ribGauze');
					$('#ribGauze4').addClass('validate[required]');	
					addValidationToActualCount("ribGauze");
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsTwoCnt()!=null){%>
					document.getElementById("peanuts3").value		=	'<%=surBean.getPeanutsTwoCnt()%>';
					document.getElementById("peanuts3").readOnly	=	true;
					addAfterSecondCount('peanuts');
					$('#peanuts4').addClass('validate[required]');
					addValidationToActualCount("peanuts");	
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsTwoCnt()!=null){%>
					document.getElementById("cotton3").value		=	'<%=surBean.getCottonoidsTwoCnt()%>';
					document.getElementById("cotton3").readOnly	=	true;
					addAfterSecondCount('cotton');
					$('#cotton4').addClass('validate[required]');	
					addValidationToActualCount("cotton");
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesTwoCnt()!=null){%>
					document.getElementById("patties3").value		=	'<%=surBean.getPattiesTwoCnt()%>';
					document.getElementById("patties3").readOnly	=	true;
					addAfterSecondCount('patties');
					$('#patties4').addClass('validate[required]');	
					addValidationToActualCount("patties");
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesTwoCnt()!=null){%>
					document.getElementById("blades3").value		=	'<%=surBean.getBladesTwoCnt()%>';
					document.getElementById("blades3").readOnly	=	true;	
					addAfterSecondCount('blades');
					$('#blades4').addClass('validate[required]');	
					addValidationToActualCount("blades");
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesTwoCnt()!=null){%>
					document.getElementById("needles3").value		=	'<%=surBean.getNeedlesTwoCnt()%>';
					document.getElementById("needles3").readOnly	=	true;
					addAfterSecondCount('needles');
					$('#needles4').addClass('validate[required]');	
					addValidationToActualCount("needles");	
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesTwoCnt()!=null){%>
					document.getElementById("atrNeedles3").value		=	'<%=surBean.getAtrNeedlesTwoCnt()%>';
					document.getElementById("atrNeedles3").readOnly	=	true;
					addAfterSecondCount('atrNeedles');
					$('#atrNeedles4').addClass('validate[required]');	
					addValidationToActualCount("atrNeedles");
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlTwoCnt()!=null){%>
					document.getElementById("vessel3").value		=	'<%=surBean.getVlTwoCnt()%>';
					document.getElementById("vessel3").readOnly	=	true;
					addAfterSecondCount('vessel');
					$('#vessel4').addClass('validate[required]');	
					addValidationToActualCount("vessel");	
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsTwoCnt()!=null){%>
					document.getElementById("bullDog3").value		=	'<%=surBean.getBulldogsTwoCnt()%>';
					document.getElementById("bullDog3").readOnly	=	true;
					addAfterSecondCount('bullDog');
					$('#bullDog4').addClass('validate[required]');	
					addValidationToActualCount("bullDog");
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsTwoCnt()!=null){%>
				document.getElementById("instruments3").value		=	'<%=surBean.getInstrumentsTwoCnt()%>';
				document.getElementById("instruments3").readOnly	=	true;
				addAfterSecondCount('instruments');
				$('#instruments4').addClass('validate[required]');	
				addValidationToActualCount("instruments");
			<%	}else{	%>
				disableRow("instruments");					
			<%	}%>
				}
			
			function addFourthValues(){
			<%	if(surBean.getGauzeTwoAdditions()!=null){%>
					document.getElementById("gauze4").value		=	'<%=surBean.getGauzeTwoAdditions()%>';
					document.getElementById("gauze4").readOnly	=	true;
					$('#gauzeActual').addClass('validate[required]');		
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeTwoAdditions()!=null){%>
					document.getElementById("rayGauze4").value		=	'<%=surBean.getRaytecGauzeTwoAdditions()%>';
					document.getElementById("rayGauze4").readOnly	=	true;
					$('#rayGauzeActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdTwoAdditions()!=null){%>
					document.getElementById("rayAbd4").value		=	'<%=surBean.getRaytecAbdTwoAdditions()%>';
					document.getElementById("rayAbd4").readOnly	=	true;
					$('#rayAbdActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeTwoAdditions()!=null){%>
					document.getElementById("raySpnge4").value		=	'<%=surBean.getRaytecSpongeTwoAdditions()%>';
					document.getElementById("raySpnge4").readOnly	=	true;
					$('#raySpngeActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeTwoAdditions()!=null){%>
					document.getElementById("ribGauze4").value		=	'<%=surBean.getRibbonGauzeTwoAdditions()%>';
					document.getElementById("ribGauze4").readOnly	=	true;
					$('#ribGauzeActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsTwoAdditions()!=null){%>
					document.getElementById("peanuts4").value		=	'<%=surBean.getPeanutsTwoAdditions()%>';
					document.getElementById("peanuts4").readOnly	=	true;
					$('#peanutsActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsTwoAdditions()!=null){%>
					document.getElementById("cotton4").value		=	'<%=surBean.getCottonoidsTwoAdditions()%>';
					document.getElementById("cotton4").readOnly	=	true;
					$('#cottonActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesTwoAdditions()!=null){%>
					document.getElementById("patties4").value		=	'<%=surBean.getPattiesTwoAdditions()%>';
					document.getElementById("patties4").readOnly	=	true;
					$('#pattiesActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesTwoAdditions()!=null){%>
					document.getElementById("blades4").value		=	'<%=surBean.getBladesTwoAdditions()%>';
					document.getElementById("blades4").readOnly	=	true;	
					$('#bladesActual').addClass('validate[required]');
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesTwoAdditions()!=null){%>
					document.getElementById("needles4").value		=	'<%=surBean.getNeedlesTwoAdditions()%>';
					document.getElementById("needles4").readOnly	=	true;
					$('#needlesActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesTwoAdditions()!=null){%>
					document.getElementById("atrNeedles4").value		=	'<%=surBean.getAtrNeedlesTwoAdditions()%>';
					document.getElementById("atrNeedles4").readOnly	=	true;
					$('#atrNeedlesActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlTwoAdditions()!=null){%>
					document.getElementById("vessel4").value		=	'<%=surBean.getVlTwoAdditions()%>';
					document.getElementById("vessel4").readOnly	=	true;
					$('#vesselActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsTwoAdditions()!=null){%>
					document.getElementById("bullDog4").value		=	'<%=surBean.getBulldogsTwoAdditions()%>';
					document.getElementById("bullDog4").readOnly	=	true;
					$('#bullDogActual').addClass('validate[required]');	
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsTwoAdditions()!=null){%>
				document.getElementById("instruments4").value		=	'<%=surBean.getInstrumentsTwoAdditions()%>';
				document.getElementById("instruments4").readOnly	=	true;
				$('#instrumentsActual').addClass('validate[required]');	
			<%	}else{	%>
				disableRow("instruments");					
			<%	}%>
			/* ----------Loading Final Values------------ */
			<%	if(surBean.getGauzeFinalCnt()!=null){%>
					document.getElementById("gauzeFinal").value		=	'<%=surBean.getGauzeFinalCnt()%>';
					document.getElementById("gauzeFinal").readOnly	=	true;
						
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeFinalCnt()!=null){%>
					document.getElementById("rayGauzeFinal").value		=	'<%=surBean.getRaytecGauzeFinalCnt()%>';
					document.getElementById("rayGauzeFinal").readOnly	=	true;
						
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdFinalCnt()!=null){%>
					document.getElementById("rayAbdFinal").value		=	'<%=surBean.getRaytecAbdFinalCnt()%>';
					document.getElementById("rayAbdFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeFinalCnt()!=null){%>
					document.getElementById("raySpngeFinal").value		=	'<%=surBean.getRaytecSpongeFinalCnt()%>';
					document.getElementById("raySpngeFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeFinalCnt()!=null){%>
					document.getElementById("ribGauzeFinal").value		=	'<%=surBean.getRibbonGauzeFinalCnt()%>';
					document.getElementById("ribGauzeFinal").readOnly	=	true;
						
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsFinalCnt()!=null){%>
					document.getElementById("peanutsFinal").value		=	'<%=surBean.getPeanutsFinalCnt()%>';
					document.getElementById("peanutsFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsFinalCnt()!=null){%>
					document.getElementById("cottonFinal").value		=	'<%=surBean.getCottonoidsFinalCnt()%>';
					document.getElementById("cottonFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesFinalCnt()!=null){%>
					document.getElementById("pattiesFinal").value		=	'<%=surBean.getPattiesFinalCnt()%>';
					document.getElementById("pattiesFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesFinalCnt()!=null){%>
					document.getElementById("bladesFinal").value		=	'<%=surBean.getBladesFinalCnt()%>';
					document.getElementById("bladesFinal").readOnly	=	true;	
					
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesFinalCnt()!=null){%>
					document.getElementById("needlesFinal").value		=	'<%=surBean.getNeedlesFinalCnt()%>';
					document.getElementById("needlesFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesFinalCnt()!=null){%>
					document.getElementById("atrNeedlesFinal").value		=	'<%=surBean.getAtrNeedlesFinalCnt()%>';
					document.getElementById("atrNeedlesFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlFinalCnt()!=null){%>
					document.getElementById("vesselFinal").value		=	'<%=surBean.getVlFinalCnt()%>';
					document.getElementById("vesselFinal").readOnly	=	true;
						
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsFinalCnt()!=null){%>
					document.getElementById("bullDogFinal").value		=	'<%=surBean.getBulldogsFinalCnt()%>';
					document.getElementById("bullDogFinal").readOnly	=	true;
					
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsFinalCnt()!=null){%>
				document.getElementById("instrumentsFinal").value		=	'<%=surBean.getInstrumentsFinalCnt()%>';
				document.getElementById("instrumentsFinal").readOnly	=	true;
				
		<%	}else{	%>
				disableRow("instruments");					
		<%	}%>
			}
			
			function addAllValues(){
				addFirstValues();
				addSecondValues();
				addThirdValues();
				addFourthValues();
				
			<%	if(surBean.getGauzeActualCnt()!=null){%>
					document.getElementById("gauzeActual").value		=	'<%=surBean.getGauzeActualCnt()%>';
					document.getElementById("gauzeActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("gauze");					
			<%	}
				if(surBean.getRaytecGauzeActualCnt()!=null){%>
					document.getElementById("rayGauzeActual").value		=	'<%=surBean.getRaytecGauzeActualCnt()%>';
					document.getElementById("rayGauzeActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("rayGauze");					
			<%	}
				if(surBean.getRaytecAbdActualCnt()!=null){%>
					document.getElementById("rayAbdActual").value		=	'<%=surBean.getRaytecAbdActualCnt()%>';
					document.getElementById("rayAbdActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("rayAbd");					
			<%	}
				if(surBean.getRaytecSpongeActualCnt()!=null){%>
					document.getElementById("raySpngeActual").value		=	'<%=surBean.getRaytecSpongeActualCnt()%>';
					document.getElementById("raySpngeActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("raySpnge");					
			<%	}
				if(surBean.getRibbonGauzeActualCnt()!=null){%>
					document.getElementById("ribGauzeActual").value		=	'<%=surBean.getRibbonGauzeActualCnt()%>';
					document.getElementById("ribGauzeActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("ribGauze");					
			<%	}
				if(surBean.getPeanutsActualCnt()!=null){%>
					document.getElementById("peanutsActual").value		=	'<%=surBean.getPeanutsActualCnt()%>';
					document.getElementById("peanutsActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("peanuts");					
			<%	}
				if(surBean.getCottonoidsActualCnt()!=null){%>
					document.getElementById("cottonActual").value		=	'<%=surBean.getCottonoidsActualCnt()%>';
					document.getElementById("cottonActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("cotton");					
			<%	}
				if(surBean.getPattiesActualCnt()!=null){%>
					document.getElementById("pattiesActual").value		=	'<%=surBean.getPattiesActualCnt()%>';
					document.getElementById("pattiesActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("patties");					
			<%	}
				if(surBean.getBladesActualCnt()!=null){%>
					document.getElementById("bladesActual").value		=	'<%=surBean.getBladesActualCnt()%>';
					document.getElementById("bladesActual").readOnly	=	true;	
			<%	}else{	%>
					disableRow("blades");					
			<%	}
				if(surBean.getNeedlesActualCnt()!=null){%>
					document.getElementById("needlesActual").value		=	'<%=surBean.getNeedlesActualCnt()%>';
					document.getElementById("needlesActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("needles");					
			<%	}
				if(surBean.getAtrNeedlesActualCnt()!=null){%>
					document.getElementById("atrNeedlesActual").value		=	'<%=surBean.getAtrNeedlesActualCnt()%>';
					document.getElementById("atrNeedlesActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("atrNeedles");					
			<%	}
				if(surBean.getVlActualCnt()!=null){%>
					document.getElementById("vesselActual").value		=	'<%=surBean.getVlActualCnt()%>';
					document.getElementById("vesselActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("vessel");					
			<%	}
				if(surBean.getBulldogsActualCnt()!=null){%>
					document.getElementById("bullDogActual").value		=	'<%=surBean.getBulldogsActualCnt()%>';
					document.getElementById("bullDogActual").readOnly	=	true;
			<%	}else{	%>
					disableRow("bullDog");					
			<%	}
				if(surBean.getInstrumentsActualCnt()!=null){%>
				document.getElementById("instrumentsActual").value		=	'<%=surBean.getInstrumentsActualCnt()%>';
				document.getElementById("instrumentsActual").readOnly	=	true;
		<%	}else{	%>
				disableRow("instruments");					
		<%	}%>
			/* ----------Loading Reamrks------------ */
			<%	if(surBean.getGauzeRemarks()!=null){%>
					document.getElementById("gauzeReamrks").value		=	'<%=surBean.getGauzeRemarks()%>';
					document.getElementById("gauzeReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("gauzeReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getRaytecGauzeRemarks()!=null){%>
					document.getElementById("rayGauzeReamrks").value		=	'<%=surBean.getRaytecGauzeRemarks()%>';
					document.getElementById("rayGauzeReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("rayGauzeReamrks").readOnly	=	true;			
			<%	}
				if(surBean.getRaytecAbdRemarks()!=null){%>
					document.getElementById("rayAbdReamrks").value		=	'<%=surBean.getRaytecAbdRemarks()%>';
					document.getElementById("rayAbdReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("rayAbdReamrks").readOnly	=	true;				
			<%	}
				if(surBean.getRaytecSpongeRemarks()!=null){%>
					document.getElementById("raySpngeReamrks").value		=	'<%=surBean.getRaytecSpongeRemarks()%>';
					document.getElementById("raySpngeReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("raySpngeReamrks").readOnly	=	true;				
			<%	}
				if(surBean.getRibbonGauzeRemarks()!=null){%>
					document.getElementById("ribGauzeReamrks").value		=	'<%=surBean.getRibbonGauzeRemarks()%>';
					document.getElementById("ribGauzeReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("ribGauzeReamrks").readOnly	=	true;				
			<%	}
				if(surBean.getPeanutsRemarks()!=null){%>
					document.getElementById("peanutsReamrks").value		=	'<%=surBean.getPeanutsRemarks()%>';
					document.getElementById("peanutsReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("peanutsReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getCottonoidsRemarks()!=null){%>
					document.getElementById("cottonReamrks").value		=	'<%=surBean.getCottonoidsRemarks()%>';
					document.getElementById("cottonReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("cottonReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getPattiesRemarks()!=null){%>
					document.getElementById("pattiesReamrks").value		=	'<%=surBean.getPattiesRemarks()%>';
					document.getElementById("pattiesReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("pattiesReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getBladesRemarks()!=null){%>
					document.getElementById("bladesReamrks").value		=	'<%=surBean.getBladesRemarks()%>';
					document.getElementById("bladesReamrks").readOnly	=	true;	
			<%	}else{	%>
					document.getElementById("bladesReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getNeedlesRemarks()!=null){%>
					document.getElementById("needlesReamrks").value		=	'<%=surBean.getNeedlesRemarks()%>';
					document.getElementById("needlesReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("needlesReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getAtrNeedlesRemarks()!=null){%>
					document.getElementById("atrNeedlesReamrks").value		=	'<%=surBean.getAtrNeedlesRemarks()%>';
					document.getElementById("atrNeedlesReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("atrNeedlesReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getVlRemarks()!=null){%>
					document.getElementById("vesselReamrks").value		=	'<%=surBean.getVlRemarks()%>';
					document.getElementById("vesselReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("vesselReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getBulldogsRemarks()!=null){%>
					document.getElementById("bullDogReamrks").value		=	'<%=surBean.getBulldogsRemarks()%>';
					document.getElementById("bullDogReamrks").readOnly	=	true;
			<%	}else{	%>
					document.getElementById("bullDogReamrks").readOnly	=	true;					
			<%	}
				if(surBean.getInstrumentsRemarks()!=null){%>
				document.getElementById("instrumentsReamrks").value		=	'<%=surBean.getInstrumentsRemarks()%>';
				document.getElementById("instrumentsReamrks").readOnly	=	true;
			<%	}else{	%>
				document.getElementById("instrumentsReamrks").readOnly	=	true;					
			<%	}%>	
				}
			
			function disableRow(val){
				for(var i=1;i<=4;i++){
					document.getElementById(val+i).disabled	=	true;
				}
				document.getElementById(val+"Final").disabled	=	true;
				document.getElementById(val+"Actual").disabled	=	true;
				document.getElementById(val+"Reamrks").disabled	=	true;
			}
			
			function disableColumn(num){
				document.getElementById("gauze"+num).disabled	=	true;
				document.getElementById("rayGauze"+num).disabled	=	true;
				document.getElementById("rayAbd"+num).disabled	=	true;
				document.getElementById("raySpnge"+num).disabled	=	true;
				document.getElementById("ribGauze"+num).disabled	=	true;
				document.getElementById("peanuts"+num).disabled	=	true;
				document.getElementById("cotton"+num).disabled	=	true;
				document.getElementById("patties"+num).disabled	=	true;
				document.getElementById("blades"+num).disabled	=	true;
				document.getElementById("needles"+num).disabled	=	true;
				document.getElementById("atrNeedles"+num).disabled	=	true;
				document.getElementById("vessel"+num).disabled	=	true;
				document.getElementById("bullDog"+num).disabled	=	true;
				document.getElementById("instruments"+num).disabled	=	true;
			}
			
			function addValidationToActualCount(val){
				$('#'+val+'Actual').addClass('validate[required]');
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						alert('<%=status%>');
						/*jQuery.blockUI( { 
							theme:     true, 
							title:    'Swab Count', 
							message:  '<%=status%>', 
							timeout:   2000 
						});*/
						self.close();
						window.opener.location.reload();
						
				<%	}	%>
				loadValues();
			});
			
			function addAfterSecondCount(val){
				var temp1=	document.getElementById(val+"1").value;
				var temp2=	document.getElementById(val+"2").value;
				document.getElementById(val+"Final").value=	parseInt(temp1)+parseInt(temp2);
			}
			
			function add(val){
				var temp1=	document.getElementById(val+"1").value;
				var temp2=	document.getElementById(val+"2").value;
				var temp3=	document.getElementById(val+"4").value;	
				document.getElementById(val+"Final").value=	parseInt(temp1)+parseInt(temp2)+parseInt(temp3);
			}
			
			function addRemarksValidation(val){
				var temp1	=	document.getElementById(val+"Final").value;
				var temp2	=	document.getElementById(val+"Actual").value;
				if(parseInt(temp1)!=parseInt(temp2)){
					var name	=	val+"Reamrks";
					$('#'+name).addClass('validate[required]');
				}else{
					var name	=	val+"Reamrks";
					$('#'+name).removeClass('validate[required]');
				}	
			}
			
			
			function closeForm(){
				self.close();
				//window.opener.location.reload();
			}
			
			
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function saveValidations(val){
				//console.log("-----val----"+val)
				var val1	=	document.getElementById("gauze1").value;
				var val2	=	document.getElementById("rayGauze1").value;
				var val3	=	document.getElementById("rayAbd1").value;
				var val4	=	document.getElementById("raySpnge1").value;
				var val5	=	document.getElementById("ribGauze1").value;
				var val6	=	document.getElementById("peanuts1").value;
				var val7	=	document.getElementById("cotton1").value;
				var val8	=	document.getElementById("patties1").value;
				var val9	=	document.getElementById("blades1").value;
				var val10	=	document.getElementById("needles1").value;
				var val11	=	document.getElementById("atrNeedles1").value;
				var val12	=	document.getElementById("vessel1").value;
				var val13	=	document.getElementById("bullDog1").value;
				var val14	=	document.getElementById("instruments1").value;
				if(val1=="" && val2=="" && val3=="" && val4=="" && val5=="" && val6=="" && val7=="" && val8=="" && val9=="" && val10=="" && val11=="" && val12=="" && val13=="" && val14==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Swab Count', 
						message:  'Please Enter Atleast One Value', 
						timeout:   2000 
					});
					return false;
				}else{
					set(val);
				}
			}
		</script>
	</head>
	<body >
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3>Swab Count Form</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otNurseWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Encounter ID</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>OT Scheduling Id</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label></strong></td>
											<td>Bed No:</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="room" name="room" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table >
					<table width="100%" border="1">
						<tr class='hder'>
							<td align="center">
								Component
							</td>
							<td align="center">
								First Count
							</td>
							<td align="center">
								Addition
							</td>
							<td align="center">
								Second Count
							</td>
							<td align="center">
								Addition
							</td>
							<td align="center">
								Final Count
							</td>
							<td align="center">
								Actual Count
							</td>
							<td align="center">
								Remarks
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Gauze - 7.5cm x 7.5cm</td>
							<td>
								<input type="text" id="gauze1" name="gauze1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="gauze2" name="gauze2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="gauze3" name="gauze3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="gauze4" name="gauze4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('gauze')"/>
							</td>
							<td>
								<input type="text" id="gauzeFinal" name="gauzeFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="gauzeActual" name="gauzeActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('gauze')"/>
							</td>
							<td>
								<input type="text" id="gauzeReamrks" name="gauzeReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Raytec Gauze 15 x 15</td>
							<td>
								<input type="text" id="rayGauze1" name="rayGauze1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayGauze2" name="rayGauze2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayGauze3" name="rayGauze3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayGauze4" name="rayGauze4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('rayGauze')"/>
							</td>
							<td>
								<input type="text" id="rayGauzeFinal" name="rayGauzeFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="rayGauzeActual" name="rayGauzeActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('rayGauze')"/>
							</td>
							<td>
								<input type="text" id="rayGauzeReamrks" name="rayGauzeReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Raytec Abdominal Sponge</td>
							<td>
								<input type="text" id="rayAbd1" name="rayAbd1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayAbd2" name="rayAbd2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayAbd3" name="rayAbd3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="rayAbd4" name="rayAbd4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('rayAbd')"/>
							</td>
							<td>
								<input type="text" id="rayAbdFinal" name="rayAbdFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="rayAbdActual" name="rayAbdActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('rayAbd')"/>
							</td>
							<td>
								<input type="text" id="rayAbdReamrks" name="rayAbdReamrks" class="input_field_medium "/>
							</td>
						</tr>
						
						<tr>
							<td align="right" width="50%">Raytec Sponge 30x30</td>
							<td>
								<input type="text" id="raySpnge1" name="raySpnge1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="raySpnge2" name="raySpnge2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="raySpnge3" name="raySpnge3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="raySpnge4" name="raySpnge4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('raySpnge')"/>
							</td>
							<td>
								<input type="text" id="raySpngeFinal" name="raySpngeFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="raySpngeActual" name="raySpngeActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('raySpnge')"/>
							</td>
							<td>
								<input type="text" id="raySpngeReamrks" name="raySpngeReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Ribbon Gauze</td>
							<td>
								<input type="text" id="ribGauze1" name="ribGauze1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="ribGauze2" name="ribGauze2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="ribGauze3" name="ribGauze3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="ribGauze4" name="ribGauze4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('ribGauze')"/>
							</td>
							<td>
								<input type="text" id="ribGauzeFinal" name="ribGauzeFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="ribGauzeActual" name="ribGauzeActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('ribGauze')"/>
							</td>
							<td>
								<input type="text" id="ribGauzeReamrks" name="ribGauzeReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Peanuts</td>
							<td>
								<input type="text" id="peanuts1" name="peanuts1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="peanuts2" name="peanuts2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="peanuts3" name="peanuts3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="peanuts4" name="peanuts4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('peanuts')"/>
							</td>
							<td>
								<input type="text" id="peanutsFinal" name="peanutsFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="peanutsActual" name="peanutsActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('peanuts')"/>
							</td>
							<td>
								<input type="text" id="peanutsReamrks" name="peanutsReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Cottonoids</td>
							<td>
								<input type="text" id="cotton1" name="cotton1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="cotton2" name="cotton2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="cotton3" name="cotton3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="cotton4" name="cotton4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('cotton')"/>
							</td>
							<td>
								<input type="text" id="cottonFinal" name="cottonFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="cottonActual" name="cottonActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('cotton')"/>
							</td>
							<td>
								<input type="text" id="cottonReamrks" name="cottonReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Patties</td>
							<td>
								<input type="text" id="patties1" name="patties1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="patties2" name="patties2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="patties3" name="patties3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="patties4" name="patties4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('patties')"/>
							</td>
							<td>
								<input type="text" id="pattiesFinal" name="pattiesFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="pattiesActual" name="pattiesActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('patties')"/>
							</td>
							<td>
								<input type="text" id="pattiesReamrks" name="pattiesReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Blades</td>
							<td>
								<input type="text" id="blades1" name="blades1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="blades2" name="blades2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="blades3" name="blades3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="blades4" name="blades4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('blades')"/>
							</td>
							<td>
								<input type="text" id="bladesFinal" name="bladesFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="bladesActual" name="bladesActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('blades')"/>
							</td>
							<td>
								<input type="text" id="bladesReamrks" name="bladesReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Needles</td>
							<td>
								<input type="text" id="needles1" name="needles1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="needles2" name="needles2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="needles3" name="needles3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="needles4" name="needles4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('needles')"/>
							</td>
							<td>
								<input type="text" id="needlesFinal" name="needlesFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="needlesActual" name="needlesActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('needles')"/>
							</td>
							<td>
								<input type="text" id="needlesReamrks" name="needlesReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Atraumatic Needles</td>
							<td>
								<input type="text" id="atrNeedles1" name="atrNeedles1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="atrNeedles2" name="atrNeedles2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="atrNeedles3" name="atrNeedles3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="atrNeedles4" name="atrNeedles4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('atrNeedles')"/>
							</td>
							<td>
								<input type="text" id="atrNeedlesFinal" name="atrNeedlesFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="atrNeedlesActual" name="atrNeedlesActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('atrNeedles')"/>
							</td>
							<td>
								<input type="text" id="atrNeedlesReamrks" name="atrNeedlesReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Vessel Loops</td>
							<td>
								<input type="text" id="vessel1" name="vessel1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="vessel2" name="vessel2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="vessel3" name="vessel3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="vessel4" name="vessel4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('vessel')"/>
							</td>
							<td>
								<input type="text" id="vesselFinal" name="vesselFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="vesselActual" name="vesselActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('vessel')"/>
							</td>
							<td>
								<input type="text" id="vesselReamrks" name="vesselReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Bulldogs</td>
							<td>
								<input type="text" id="bullDog1" name="bullDog1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="bullDog2" name="bullDog2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="bullDog3" name="bullDog3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="bullDog4" name="bullDog4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('bullDog')"/>
							</td>
							<td>
								<input type="text" id="bullDogFinal" name="bullDogFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="bullDogActual" name="bullDogActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('bullDog')"/>
							</td>
							<td>
								<input type="text" id="bullDogReamrks" name="bullDogReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Instruments</td>
							<td>
								<input type="text" id="instruments1" name="instruments1" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="instruments2" name="instruments2" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="instruments3" name="instruments3" class="input_field_medium validate[custom[onlyNumbers]]"/>
							</td>
							<td>
								<input type="text" id="instruments4" name="instruments4" class="input_field_medium validate[custom[onlyNumbers]]" value="0" onchange="add('instruments')"/>
							</td>
							<td>
								<input type="text" id="instrumentsFinal" name="instrumentsFinal" class="input_field_medium validate[custom[onlyNumbers]]" readOnly="true"/>
							</td>
							<td>
								<input type="text" id="instrumentsActual" name="instrumentsActual" class="input_field_medium validate[custom[onlyNumbers]]" onchange="addRemarksValidation('instruments')"/>
							</td>
							<td>
								<input type="text" id="instrumentsReamrks" name="instrumentsReamrks" class="input_field_medium "/>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="8">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("close")) {	%>
										<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
								<%	}else if(request.getAttribute("buttonText").equals("update")){%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateSwabCount')" />
								<%	}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="return saveValidations('saveSwabCount')" />
							<% 	}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="otWorklistId" name="otWorklistId"/>
								<input type="hidden" id="swabCountId" name="swabCountId"/>
								<input type="hidden" id="count" name="count"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>