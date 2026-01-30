<%@page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.PhysiotherapyTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="physioForm" class="com.cgsl.neura.bean.PhysiotherapyTbl" scope="page" />
<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style>
			@page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		
		</style>
		
		<script>
		
			 <%	String patId=request.getParameter("patientId");
				String epdId=request.getParameter("episodeId");
				
			 %>
			 $(document).ready(function () {
				document.getElementById('patientIdPP').innerHTML = '<%=request.getParameter("patientId")%>';
				document.getElementById('episodeId').innerHTML = '<%=request.getParameter("episodeId")%>';
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				document.getElementById('epdType').value = window.opener.document.getElementById('episodeType').value;
				var epType	=	window.opener.document.getElementById('episodeType').value;
				if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc'){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}
				getPhysiotherapyWhileLoad();
				
			});
			function rankinScaleCheckMethod(){
				if(document.getElementById("rankinScaleCheck").checked){
					document.getElementById('modifiedRankinScaleTbl').style.display='table';
					document.getElementById("rankinScaleCheck").checked ="true";
				}else{
					document.getElementById('modifiedRankinScaleTbl').style.display='none';
					document.getElementById("rankinScaleScore").value = "";
					document.getElementById("rankinScaleDrop").value  = "";
					document.getElementById("rankinTotal").value      = "";
				}
			}
			function rankinScaleDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var rankinScaleDrop		= document.getElementById("rankinScaleScore").value;
				grandTotal  = Number(rankinScaleDrop);
				document.getElementById("rankinTotal").value = grandTotal;	
				
			}

			function barthelIndexCheckMethod(){
				if(document.getElementById("barthelIndexCheck").checked){
					document.getElementById('barthelIndexTbl').style.display = 'table';
					document.getElementById("barthelIndexCheck").checked     = "true";
				}else{
					document.getElementById('barthelIndexTbl').style.display = 'none';
					document.getElementById("feeding").value 			= "";
					document.getElementById("bathing").value 			= "";
					document.getElementById("grooming").value 			= "";
				    document.getElementById("dressing").value			= "";
					document.getElementById("bowels").value 			= "";
					document.getElementById("bladder").value 			= "";
					document.getElementById("toiletUse").value			= "";
					document.getElementById("transfers").value 			= "";
					document.getElementById("mobility").value 			= "";
					document.getElementById("stairs").value      		= "";
					document.getElementById("feedingScore").value		= "";
					document.getElementById("bathingScore").value 		= "";
					document.getElementById("groomingScore").value 		= "";
				    document.getElementById("dressingScore").value 		= "";
					document.getElementById("bowelsScore").value 		= "";
					document.getElementById("bladderScore").value 		= "";
					document.getElementById("toiletUseScore").value 	= "";
					document.getElementById("transfersScore").value 	= "";
					document.getElementById("mobilityScore").value 		= "";
					document.getElementById("stairsScore").value    	= "";
					document.getElementById("barthelIndexTotal").value  ="";
				}
			}
			function barthelIndexDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var feeding   = document.getElementById("feedingScore").value;
				var bathing   = document.getElementById("bathingScore").value;
				var grooming  = document.getElementById("groomingScore").value;
				var dressing  = document.getElementById("dressingScore").value;
				var bowels    = document.getElementById("bowelsScore").value;
				var bladder   = document.getElementById("bladderScore").value;
				var toiletUse = document.getElementById("toiletUseScore").value;
				var transfers = document.getElementById("transfersScore").value;
				var mobility  = document.getElementById("mobilityScore").value;
				var stairs    = document.getElementById("stairsScore").value;
				grandTotal    = Number(feeding)+Number(bathing)+Number(grooming)+Number(dressing)+Number(bowels)+Number(bladder)+Number(toiletUse)+Number(transfers)+Number(mobility)+Number(stairs);
				document.getElementById("barthelIndexTotal").value = grandTotal;
				
			}
			function NIHStrokeCheckMethod(){
				if(document.getElementById("nihStrokeCheck").checked){
					document.getElementById('NIHStrokeScaleTbl').style.display = 'table';
					document.getElementById("nihStrokeCheck").checked  		   = "true";
				}else{
					document.getElementById('NIHStrokeScaleTbl').style.display = 'none';
					
					document.getElementById("consciousness").value 		= "";
					document.getElementById("patientAge").value 		= "";
					document.getElementById("patientEyes").value		= "";
					document.getElementById("gaze").value				= "";
					document.getElementById("visualField").value	 	= "";
					document.getElementById("facialParesis").value		= "";
					document.getElementById("rightArm").value			= "";
					document.getElementById("lefttArm").value			= "";
					document.getElementById("rightLeg").value	 		= "";
					document.getElementById("leftLeg").value			= "";
					document.getElementById("limbAtaxia").value			= "";
					document.getElementById("pinprick").value 			= "";
					document.getElementById("language").value 			= "";
					document.getElementById("dysarthria").value 		= "";
					document.getElementById("inattention").value 		= "";
					
					document.getElementById("consciousnessScore").value	= "";
					document.getElementById("patientAgeScore").value    = "";
					document.getElementById("patientEyesScore").value   = "";
					document.getElementById("gazeScore").value          = "";
					document.getElementById("visualFieldScore").value   = "";
					document.getElementById("facialParesisScore").value = "";
					document.getElementById("rightArmScore").value		= "";
					document.getElementById("lefttArmScore").value  	= "";
					document.getElementById("rightLegScore").value		= "";
					document.getElementById("leftLegScore").value		= "";
					document.getElementById("limbAtaxiaScore").value	= "";
					document.getElementById("pinprickScore").value 		= "";
					document.getElementById("languageScore").value 		= "";
					document.getElementById("dysarthriaScore").value	= "";
					document.getElementById("inattentionScore").value 	= "";
					document.getElementById("nihStrokeScaleTotal").value="";
				}
			}
			function NIHStrokeDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var consciousness   = document.getElementById("consciousnessScore").value;
				var patientAge   	= document.getElementById("patientAgeScore").value;
				var patientEyes 	= document.getElementById("patientEyesScore").value;
				var gaze  			= document.getElementById("gazeScore").value;
				var visualField     = document.getElementById("visualFieldScore").value;
				var facialParesis   = document.getElementById("facialParesisScore").value;
				var rightArm 		= document.getElementById("rightArmScore").value;
				var lefttArm 		= document.getElementById("lefttArmScore").value;
				var rightLeg  		= document.getElementById("rightLegScore").value;
				var leftLeg   		= document.getElementById("leftLegScore").value;
				var limbAtaxia 		= document.getElementById("limbAtaxiaScore").value;
				var pinprick 		= document.getElementById("pinprickScore").value;
				var language  		= document.getElementById("languageScore").value;
				var dysarthria   	= document.getElementById("dysarthriaScore").value;
				var inattention  	= document.getElementById("inattentionScore").value;
				
				grandTotal    		= Number(consciousness)+Number(patientAge)+Number(patientEyes)+Number(gaze)+Number(visualField)+Number(facialParesis)+Number(rightArm)+Number(lefttArm)+Number(rightLeg)+Number(leftLeg)+Number(limbAtaxia)+Number(pinprick)+Number(language)+Number(dysarthria)+Number(inattention);
				document.getElementById("nihStrokeScaleTotal").value = grandTotal;	
			
			}
		
			function saraCheckMethod(){
				if(document.getElementById("saraGaitCheck").checked){
					document.getElementById('saraTbl').style.display ='table';
					document.getElementById("saraGaitCheck").checked = "true";
				}else{
					document.getElementById('saraTbl').style.display 			= 'none';
					document.getElementById("saraGait").value 					= "";
					document.getElementById("saraStance").value					= "";
					document.getElementById("saraSitting").value				= "";
					document.getElementById("saraSpeechDisturbance").value		= "";
					document.getElementById("saraFingerChase").value			= "";
					document.getElementById("saraNoseFinger").value				= "";
					document.getElementById("saraHandMovements").value			= "";
					document.getElementById("saraHeelShin").value				= "";
					document.getElementById("saraGaitScore").value				= "";
					document.getElementById("saraStanceScore").value			= "";
					document.getElementById("saraSittingScore").value		   	= "";
					document.getElementById("saraSpeechDisturbanceScore").value	= "";
					document.getElementById("saraFingerChaseScore").value		= "";
					document.getElementById("saraNoseFingerScore").value		= "";
					document.getElementById("saraHandMovementsScore").value		= "";
					document.getElementById("saraHeelShinScore").value			= "";
					document.getElementById("saraGainTotal").value				= "";
				}
			}
			function saraGaitDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var saraGait					= document.getElementById("saraGaitScore").value;
				var saraStance 					= document.getElementById("saraStanceScore").value;
				var saraSitting   				= document.getElementById("saraSittingScore").value;
				var saraSpeechDisturbance 		= document.getElementById("saraSpeechDisturbanceScore").value;
				var saraFingerChase  			= document.getElementById("saraFingerChaseScore").value;
				var saraNoseFinger    			= document.getElementById("saraNoseFingerScore").value;
				var saraHandMovements 			= document.getElementById("saraHandMovementsScore").value;
				var saraHeelShin 				= document.getElementById("saraHeelShinScore").value;
		
				grandTotal   = Number(saraGait)+Number(saraStance)+Number(saraSitting)+Number(saraSpeechDisturbance)+Number(saraFingerChase)+Number(saraNoseFinger)
										+Number(saraHandMovements)+Number(saraHeelShin);
				document.getElementById("saraGainTotal").value = grandTotal;	
				
			}
			function UPDRSCheckMethod(){
				if(document.getElementById("updrsMoodCheck").checked){
					document.getElementById('UPDRSMoodTbl').style.display ='table';
					document.getElementById("updrsMoodCheck").checked 	  = true;
				}else{
					document.getElementById('UPDRSMoodTbl').style.display = 'none';
					
					document.getElementById("impairment").value 	 	  = "";
					document.getElementById("disorder").value  		  	  = "";
					document.getElementById("depression").value		 	  = "";
					document.getElementById("motivation").value 	 	  = "";
					document.getElementById("impairmentScore").value 	  = "";
					document.getElementById("disorderScore").value   	  = "";
					document.getElementById("depressionScore").value 	  = "";
					document.getElementById("motivationScore").value 	  = "";
					document.getElementById("updrsMoodTotal").value 	  = "";
					
					document.getElementById("speech").value 			  = "";
					document.getElementById("salivation").value 	 	  = "";
					document.getElementById("swallowing").value 	 	  = "";
					document.getElementById("handwriting").value 	 	  = "";
					document.getElementById("utensils").value 		 	  = "";
					document.getElementById("updrsDressing").value 	 	  = "";
					document.getElementById("hygiene").value 			  = "";
					document.getElementById("bedClothes").value 		  = "";
					document.getElementById("falling").value 			  = "";
					document.getElementById("freezing").value 			  = "";
					document.getElementById("walking").value      		  = "";
					document.getElementById("tremor").value 			  = "";
					document.getElementById("parkinsonism").value 	 	  = "";
					document.getElementById("speechScore").value 	      = "";
					document.getElementById("salivationScore").value      = "";
					document.getElementById("swallowingScore").value      = "";
					document.getElementById("handwritingScore").value     ="";
					document.getElementById("utensilsScore").value 	      = "";
					document.getElementById("updrsDressingScore").value   ="";
					document.getElementById("hygieneScore").value		  = "";
					document.getElementById("bedClothesScore").value 	  = "";
					document.getElementById("fallingScore").value 		  = "";
					document.getElementById("freezingScore").value 		  = "";
					document.getElementById("walkingScore").value 		  = "";
					document.getElementById("tremorScore").value 		  = "";
					document.getElementById("parkinsonismScore").value    = "";
					document.getElementById("updrsDailylivingTotal").value= "";
					
					document.getElementById("motorSpeech").value 		  = "";
					document.getElementById("motorExpression").value 	  = "";
					document.getElementById("motorTremor").value          = "";
					document.getElementById("motorHands").value 		  = "";
					document.getElementById("motorRigidity").value 		  = "";
					document.getElementById("motorFinger").value 		  = "";
					document.getElementById("motorMovements").value 	  = "";
					document.getElementById("motorRapid").value			  = "";
					document.getElementById("motorLeg").value 			  = "";
					document.getElementById("motorChair").value 		  = "";
					document.getElementById("motorPosture").value 		  = "";
					document.getElementById("motorGait").value 			  = "";
					document.getElementById("motorStability").value 	  = "";
					document.getElementById("motorHypokinesia").value 	  = "";
					
					document.getElementById("motorSpeechScore").value 	  = "";
					document.getElementById("motorExpressionScore").value = "";
					document.getElementById("motorTremorScore").value 	  = "";
					document.getElementById("motorHandsScore").value 	  = "";
					document.getElementById("motorRigidityScore").value   = "";
					document.getElementById("motorFingerScore").value 	  = "";
					document.getElementById("motorMovementsScore").value  = "";
					document.getElementById("motorRapidScore").value 	  = "";
					document.getElementById("motorLegScore").value 		  = "";
					document.getElementById("motorChairScore").value      = "";
					document.getElementById("motorPostureScore").value    = "";
					document.getElementById("motorGaitScore").value       = "";
					document.getElementById("motorStabilityScore").value  = "";
					document.getElementById("motorHypokinesiaScore").value= "";
					document.getElementById("updrsMotorexamTotal").value  = "";	
					//4th
					document.getElementById("dyskinesiasDuration").value   = "";
					document.getElementById("dyskinesiasDisability").value = "";
					document.getElementById("dyskinesiasPainful").value    = "";
					document.getElementById("dyskinesiasDystonia").value   = "";
					
					document.getElementById("dyskinesiasDurationScore").value   = "";
					document.getElementById("dyskinesiasDisabilityScore").value = "";
					document.getElementById("dyskinesiasPainfulScore").value    = "";
					document.getElementById("dyskinesiasDystoniaScore").value   = "";
					document.getElementById("updrsDyskinesiasTotal").value      = ""; 
					//5th
					document.getElementById("periodsPredictable").value 	    = "";
					document.getElementById("periodsUnpredictable").value       = "";
					document.getElementById("periodsComeonSudden").value 		= "";
					document.getElementById("patientWalking").value 			= "";	
						
					document.getElementById("periodsPredictableScore").value 	= "";
					document.getElementById("periodsUnPredictableScore").value  = "";
					document.getElementById("periodsComeonSuddenScore").value 	= "";
					document.getElementById("patientWalkingScore").value 		= "";
					document.getElementById("updrsClinicalTotal").value 		= "";
				
					document.getElementById("anorexia").value 					= "";
					document.getElementById("insomnia").value 					= "";
					document.getElementById("orthostasis").value  				= "";
					document.getElementById("anorexiaScore").value 				= "";
					document.getElementById("insomniaScore").value 				= "";
					document.getElementById("orthostasisScore").value 			= "";
					document.getElementById("updrsOtherclinicalTotal").value 	= "";
				
					document.getElementById("hoehnAndYahrstaging").value 		= "";
					document.getElementById("hoehnAndYahrstagingScore").value 	= "";
					
					document.getElementById("updrsHoehnandyahrTotal").value 	= "";
					
				}
			}
			function UPDRSMoodDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var impairment    = document.getElementById("impairmentScore").value;
				var disorder      = document.getElementById("disorderScore").value;
				var depression    = document.getElementById("depressionScore").value;
				var motivation    = document.getElementById("motivationScore").value;
				grandTotal        = Number(impairment)+Number(disorder)+Number(depression)+Number(motivation);
				document.getElementById("updrsMoodTotal").value = grandTotal;	
							
			}
			
			function UPDRSDailyLivingDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var speech			= document.getElementById("speechScore").value;
				var salivation      = document.getElementById("salivationScore").value;
				var swallowing   	= document.getElementById("swallowingScore").value;
				var handwriting 	= document.getElementById("handwritingScore").value;
				var utensils  		= document.getElementById("utensilsScore").value;
				var updrsDressing   = document.getElementById("updrsDressingScore").value;
				var hygiene         = document.getElementById("hygieneScore").value;
				var bedClothes 		= document.getElementById("bedClothesScore").value;
				var falling 		= document.getElementById("fallingScore").value;
				var freezing  		= document.getElementById("freezingScore").value;
				var walking   		= document.getElementById("walkingScore").value;
				var tremor 		    = document.getElementById("tremorScore").value;
				var parkinsonism 	= document.getElementById("parkinsonismScore").value;
				grandTotal    		= Number(speech)+Number(salivation)+Number(swallowing)+Number(handwriting)+Number(utensils)+Number(updrsDressing)+Number(hygiene)+Number(bedClothes)+Number(falling)+Number(freezing)+Number(walking)+Number(tremor)+Number(parkinsonism);
				document.getElementById("updrsDailylivingTotal").value = grandTotal;	
				
			}
			
			function UPDRSMotorExamDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var motorSpeech		= document.getElementById("motorSpeechScore").value;
				var motorExpression = document.getElementById("motorExpressionScore").value;
				var motorTremor   	= document.getElementById("motorTremorScore").value;
				var motorHands 		= document.getElementById("motorHandsScore").value;
				var motorRigidity  	= document.getElementById("motorRigidityScore").value;
				var motorFinger     = document.getElementById("motorFingerScore").value;
				var motorMovements  = document.getElementById("motorMovementsScore").value;
				var motorRapid 		= document.getElementById("motorRapidScore").value;
				var motorLeg 		= document.getElementById("motorLegScore").value;
				var motorChair 		= document.getElementById("motorChairScore").value;
				var motorPosture  	= document.getElementById("motorPostureScore").value;
				var motorGait   	= document.getElementById("motorGaitScore").value;
				var motorStability 	= document.getElementById("motorStabilityScore").value;
				var motorHypokinesia= document.getElementById("motorHypokinesiaScore").value;
				grandTotal    		= Number(motorSpeech)+Number(motorExpression)+Number(motorTremor)+Number(motorHands)+Number(motorRigidity)
										+Number(motorFinger)+Number(motorMovements)+Number(motorRapid)+Number(motorLeg)+
										Number(motorChair)+Number(motorPosture)+Number(motorGait)+Number(motorStability)+Number(motorHypokinesia);
				document.getElementById("updrsMotorexamTotal").value = grandTotal;	
				
			}
			
			function UPDRSDyskinesiasDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var dyskinesiasDuration		= document.getElementById("dyskinesiasDurationScore").value;
				var dyskinesiasDisability 	= document.getElementById("dyskinesiasDisabilityScore").value;
				var dyskinesiasPainful   	= document.getElementById("dyskinesiasPainfulScore").value;
				var dyskinesiasDystonia 	= document.getElementById("dyskinesiasDystoniaScore").value;
				grandTotal  = Number(dyskinesiasDuration)+Number(dyskinesiasDisability)+Number(dyskinesiasPainful)+Number(dyskinesiasDystonia);
				document.getElementById("updrsDyskinesiasTotal").value = grandTotal;
								
			}
		
			function UPDRSClinicalDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var periodsPredictable		= document.getElementById("periodsPredictableScore").value;
				var periodsUnpredictable 	= document.getElementById("periodsUnPredictableScore").value;
				var periodsComeonSudden   	= document.getElementById("periodsComeonSuddenScore").value;
				var patientWalking 			= document.getElementById("patientWalkingScore").value;
				grandTotal  = Number(periodsPredictable)+Number(periodsUnpredictable)+Number(periodsComeonSudden)+Number(patientWalking);
				document.getElementById("updrsClinicalTotal").value = grandTotal;	
				
			}
			
			function UPDRSOtherClinicalDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var anorexia		= document.getElementById("anorexiaScore").value;
				var insomnia 		= document.getElementById("insomniaScore").value;
				var orthostasis   	= document.getElementById("orthostasisScore").value;
				grandTotal  = Number(anorexia)+Number(insomnia)+Number(orthostasis);
				document.getElementById("updrsOtherclinicalTotal").value = grandTotal;	
				
			}
			
			function UPDRSHoehnAndYahrDropMethod(id,id1){
				var grandTotal=0.00;
				document.getElementById(''+id1+'').value = document.getElementById(''+id+'').value;
				var hoehnAndYahrstaging		= document.getElementById("hoehnAndYahrstagingScore").value;
				grandTotal  = Number(hoehnAndYahrstaging);
				document.getElementById("updrsHoehnandyahrTotal").value = grandTotal;
				
			}
			 
			function brackmannCheckMethod(){
				 if(document.getElementById("brackmannCheck").checked){
					document.getElementById('brackmannTbl').style.display = 'table';
					document.getElementById("brackmannCheck").checked     = true;
				}else{
					document.getElementById('brackmannTbl').style.display = 'none';
					document.getElementById("gradeOneCheck").checked 	  = false;
					document.getElementById("gradeTwoCheck").checked 	  = false;
					document.getElementById("gradeThreeCheck").checked	  = false;
					document.getElementById("gradeFourCheck").checked 	  = false;
					document.getElementById("gradeFiveCheck").checked     = false;
					document.getElementById("gradeSixCheck").checked      = false;
				}
			}
			function savePage(){
				var flag = $("#clinicalPhysiotherapyForm").validationEngine('validate');
				if(flag){
					document.getElementById('record').disabled=true;
					document.getElementById('signOffBtn').disabled=true;
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					 var jqxhr = $.post("clinicalPhysiotherapyAction.do?dispatch=savePhysiotherapyForPrint&patientId="+patId+"&episodeId="+epdId, $( "#clinicalPhysiotherapyForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Physiotherapy Note', 
								message:  responseText, 
								timeout:   3000 
							});
							getPhysiotherapyWhileLoad();
							$('#preview').show();
							document.getElementById('record').disabled=false;
							document.getElementById('signOffBtn').disabled=false;
						})
				}
			}
			function signOffPage(){
				var flag = $("#clinicalPhysiotherapyForm").validationEngine('validate');
				if(flag){
					document.getElementById('record').style.display='none';
					document.getElementById('signOffBtn').style.display='none';
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					var physioId=document.getElementById('physioId').value;
					var jqxhr = $.post("clinicalPhysiotherapyAction.do?dispatch=savePhysiotherapyForPrint&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&physioId="+physioId, $( "#clinicalPhysiotherapyForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							$('#clinicalPhysiotherapyForm')[0].reset();
							getPhysiotherapyWhileLoad();
							alert("Physiotherapy Note Saved successfully");
							disableAllFields();
							$('#preview').show();
						}) 
				}
			}
			function getPhysiotherapyWhileLoad(){
				var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				$.ajax({
					type: "GET",
					url: "clinicalPhysiotherapyAction.do?dispatch=getPhysiotherapyNote&episodeId="+epdId+"&patientId="+patId,
					dataType:"json",
					success: function(data){
						if(data.physiotherapyNote.length){
							$.each(data.physiotherapyNote, function(i,data){
								//if(data.signOff=="" || data.signOff=="0"){
									document.getElementById("physioId").value = data.physioId;
									document.getElementById("rankinScaleDrop").value = data.rankinScaleDrop;
									document.getElementById("feeding").value = data.feeding;
									document.getElementById("bathing").value = data.bathing;
									document.getElementById("grooming").value = data.grooming;
									document.getElementById("dressing").value = data.dressing;
									document.getElementById("bowels").value = data.bowels;
									document.getElementById("bladder").value = data.bladder;
									document.getElementById("toiletUse").value = data.toiletUse;
									document.getElementById("transfers").value = data.transfers;
									document.getElementById("mobility").value = data.mobility;
									document.getElementById("stairs").value = data.stairs;
									document.getElementById("consciousness").value = data.consciousness;
									document.getElementById("patientAge").value = data.patientAge;
									document.getElementById("patientEyes").value = data.patientEyes;
									document.getElementById("gaze").value = data.gaze;
									document.getElementById("visualField").value = data.visualField;
									document.getElementById("facialParesis").value = data.facialParesis;
									document.getElementById("rightArm").value = data.rightArm;
									document.getElementById("lefttArm").value = data.lefttArm;
									document.getElementById("rightLeg").value = data.rightLeg;
									document.getElementById("leftLeg").value = data.leftLeg;
									document.getElementById("limbAtaxia").value = data.limbAtaxia;
									document.getElementById("pinprick").value = data.pinprick;
									document.getElementById("language").value = data.language;
									document.getElementById("dysarthria").value = data.dysarthria;
									document.getElementById("inattention").value = data.inattention;
									document.getElementById("impairment").value = data.impairment;
									document.getElementById("disorder").value = data.disorder;
									document.getElementById("depression").value = data.depression;
									document.getElementById("motivation").value = data.motivation;
									document.getElementById("speech").value = data.speech;
									document.getElementById("salivation").value = data.salivation;
									document.getElementById("swallowing").value = data.swallowing;
									document.getElementById("handwriting").value = data.handwriting;
									document.getElementById("utensils").value = data.utensils;
									document.getElementById("updrsDressing").value = data.updrsDressing;
									document.getElementById("hygiene").value = data.hygiene;
									document.getElementById("bedClothes").value = data.bedClothes;
									document.getElementById("falling").value = data.falling;
									document.getElementById("freezing").value = data.freezing;
									document.getElementById("walking").value = data.walking;
									document.getElementById("tremor").value = data.tremor;
									document.getElementById("parkinsonism").value = data.parkinsonism;
									document.getElementById("motorSpeech").value = data.motorSpeech;
									document.getElementById("motorExpression").value = data.motorExpression;
									document.getElementById("motorTremor").value = data.motorTremor;
									document.getElementById("motorHands").value = data.motorHands;
									document.getElementById("motorRigidity").value = data.motorRigidity;
									document.getElementById("motorFinger").value = data.motorFinger;
									document.getElementById("motorMovements").value = data.motorMovements;
									document.getElementById("motorRapid").value = data.motorRapid;
									document.getElementById("motorLeg").value = data.motorLeg;
									document.getElementById("motorChair").value = data.motorChair;
									document.getElementById("motorPosture").value = data.motorPosture;
									document.getElementById("motorGait").value = data.motorGait;
									document.getElementById("motorStability").value = data.motorStability;
									document.getElementById("motorHypokinesia").value = data.motorHypokinesia;
									document.getElementById("dyskinesiasDuration").value = data.dyskinesiasDuration;
									document.getElementById("dyskinesiasDisability").value = data.dyskinesiasDisability;
									document.getElementById("dyskinesiasPainful").value = data.dyskinesiasPainful;
									document.getElementById("dyskinesiasDystonia").value = data.dyskinesiasDystonia;
									document.getElementById("periodsPredictable").value = data.periodsPredictable;
									document.getElementById("periodsUnpredictable").value = data.periodsUnpredictable;
									document.getElementById("periodsComeonSudden").value = data.periodsComeonSudden;
									document.getElementById("patientWalking").value = data.patientWalking;
									document.getElementById("anorexia").value = data.anorexia;
									document.getElementById("insomnia").value = data.insomnia;
									document.getElementById("orthostasis").value = data.orthostasis;
									document.getElementById("hoehnAndYahrstaging").value = data.hoehnAndYahrstaging;
									
									document.getElementById("rankinScaleScore").value = data.rankinScaleDrop;
									document.getElementById("feedingScore").value = data.feeding;
									document.getElementById("bathingScore").value = data.bathing;
									document.getElementById("groomingScore").value = data.grooming;
									document.getElementById("dressingScore").value = data.dressing;
									document.getElementById("bowelsScore").value = data.bowels;
									document.getElementById("bladderScore").value = data.bladder;
									document.getElementById("toiletUseScore").value = data.toiletUse;
									document.getElementById("transfersScore").value = data.transfers;
									document.getElementById("mobilityScore").value = data.mobility;
									document.getElementById("stairsScore").value = data.stairs;
									document.getElementById("consciousnessScore").value = data.consciousness;
									document.getElementById("patientAgeScore").value = data.patientAge;
									document.getElementById("patientEyesScore").value = data.patientEyes;
									document.getElementById("gazeScore").value = data.gaze;
									document.getElementById("visualFieldScore").value = data.visualField;
									document.getElementById("facialParesisScore").value = data.facialParesis;
									document.getElementById("rightArmScore").value = data.rightArm;
									document.getElementById("lefttArmScore").value = data.lefttArm;
									document.getElementById("rightLegScore").value = data.rightLeg;
									document.getElementById("leftLegScore").value = data.leftLeg;
									document.getElementById("limbAtaxiaScore").value = data.limbAtaxia;
									document.getElementById("pinprickScore").value = data.pinprick;
									document.getElementById("languageScore").value = data.language;
									document.getElementById("dysarthriaScore").value = data.dysarthria;
									document.getElementById("inattentionScore").value = data.inattention;
									document.getElementById("impairmentScore").value = data.impairment;
									document.getElementById("disorderScore").value = data.disorder;
									document.getElementById("depressionScore").value = data.depression;
									document.getElementById("motivationScore").value = data.motivation;
									document.getElementById("speechScore").value = data.speech;
									document.getElementById("salivationScore").value = data.salivation;
									document.getElementById("swallowingScore").value = data.swallowing;
									document.getElementById("handwritingScore").value = data.handwriting;
									document.getElementById("utensilsScore").value = data.utensils;
									document.getElementById("updrsDressingScore").value = data.updrsDressing;
									document.getElementById("hygieneScore").value = data.hygiene;
									document.getElementById("bedClothesScore").value = data.bedClothes;
									document.getElementById("fallingScore").value = data.falling;
									document.getElementById("freezingScore").value = data.freezing;
									document.getElementById("walkingScore").value = data.walking;
									document.getElementById("tremorScore").value = data.tremor;
									document.getElementById("parkinsonismScore").value = data.parkinsonism;
									document.getElementById("motorSpeechScore").value = data.motorSpeech;
									document.getElementById("motorExpressionScore").value = data.motorExpression;
									document.getElementById("motorTremorScore").value = data.motorTremor;
									document.getElementById("motorHandsScore").value = data.motorHands;
									document.getElementById("motorRigidityScore").value = data.motorRigidity;
									document.getElementById("motorFingerScore").value = data.motorFinger;
									document.getElementById("motorMovementsScore").value = data.motorMovements;
									document.getElementById("motorRapidScore").value = data.motorRapid;
									document.getElementById("motorLegScore").value = data.motorLeg;
									document.getElementById("motorChairScore").value = data.motorChair;
									document.getElementById("motorPostureScore").value = data.motorPosture;
									document.getElementById("motorGaitScore").value = data.motorGait;
									document.getElementById("motorStabilityScore").value = data.motorStability;
									document.getElementById("motorHypokinesiaScore").value = data.motorHypokinesia;
									document.getElementById("dyskinesiasDurationScore").value = data.dyskinesiasDuration;
									document.getElementById("dyskinesiasDisabilityScore").value = data.dyskinesiasDisability;
									document.getElementById("dyskinesiasPainfulScore").value = data.dyskinesiasPainful;
									document.getElementById("dyskinesiasDystoniaScore").value = data.dyskinesiasDystonia;
									document.getElementById("periodsPredictableScore").value = data.periodsPredictable;
									document.getElementById("periodsUnPredictableScore").value = data.periodsUnpredictable;
									document.getElementById("periodsComeonSuddenScore").value = data.periodsComeonSudden;
									document.getElementById("patientWalkingScore").value = data.patientWalking;
									document.getElementById("anorexiaScore").value = data.anorexia;
									document.getElementById("insomniaScore").value = data.insomnia;
									document.getElementById("orthostasisScore").value = data.orthostasis;
									document.getElementById("hoehnAndYahrstagingScore").value = data.hoehnAndYahrstaging;
						
									document.getElementById("saraGait").value = data.saraGait;
									document.getElementById("saraStance").value = data.saraStance;
									document.getElementById("saraSitting").value = data.saraSitting;
									document.getElementById("saraSpeechDisturbance").value = data.saraSpeechDisturbance;
									document.getElementById("saraFingerChase").value = data.saraFingerChase;
									document.getElementById("saraNoseFinger").value = data.saraNoseFinger;
									document.getElementById("saraHandMovements").value = data.saraHandMovements;
									document.getElementById("saraHeelShin").value = data.saraHeelShin;
									
									document.getElementById("saraGaitScore").value = data.saraGait;
									document.getElementById("saraStanceScore").value = data.saraStance;
									document.getElementById("saraSittingScore").value = data.saraSitting;
									document.getElementById("saraSpeechDisturbanceScore").value = data.saraSpeechDisturbance;
									document.getElementById("saraFingerChaseScore").value = data.saraFingerChase;
									document.getElementById("saraNoseFingerScore").value = data.saraNoseFinger;
									document.getElementById("saraHandMovementsScore").value = data.saraHandMovements;
									document.getElementById("saraHeelShinScore").value = data.saraHeelShin;
									document.getElementById("saraGainTotal").value = data.saraGainTotal;
									
									document.getElementById("rankinTotal").value = data.rankinTotal;
									document.getElementById("barthelIndexTotal").value = data.barthelIndexTotal;
									document.getElementById("nihStrokeScaleTotal").value = data.nihStrokeScaleTotal;
									document.getElementById("updrsMoodTotal").value = data.updrsMoodTotal;
									document.getElementById("updrsDailylivingTotal").value = data.updrsDailylivingTotal;
									document.getElementById("updrsMotorexamTotal").value = data.updrsMotorexamTotal;
									document.getElementById("updrsDyskinesiasTotal").value = data.updrsDyskinesiasTotal;
									document.getElementById("updrsClinicalTotal").value = data.updrsClinicalTotal;
									document.getElementById("updrsOtherclinicalTotal").value = data.updrsOtherclinicalTotal;
									document.getElementById("updrsHoehnandyahrTotal").value = data.updrsHoehnandyahrTotal;	
									document.getElementById("signOff").value = data.signOff;
									document.getElementById("generatedBy").value = data.genBy;
									genBy1 = document.getElementById("generatedBy").value;
									document.getElementById("geneBy").innerHTML = genBy1;
									document.getElementById("generatedDate1").value = data.genDate;
									
									var gradeone = data.gradeOneCheck;
									if(gradeone=='1'){
										document.getElementById("gradeOneCheck").checked 	= true;
									}
									var gradetwo = data.gradeTwoCheck;
									if(gradetwo=='1'){
										document.getElementById("gradeTwoCheck").checked 	= true;
									}
									var gradethree = data.gradeThreeCheck;
									if(gradethree=='1'){
										document.getElementById("gradeThreeCheck").checked  = true;
									}
									var gradefour = data.gradeFourCheck;
									if(gradefour=='1'){
										document.getElementById("gradeFourCheck").checked   = true;
									}
									var gradefive = data.gradeFiveCheck;
									if(gradefive=='1'){
										document.getElementById("gradeFiveCheck").checked   = true;
									}
									var gradesix = data.gradeSixCheck;
									if(gradesix=='1'){
										document.getElementById("gradeSixCheck").checked    = true;
									}
									
									var rankinScale  = data.rankinScaleCheck;
									var barthelIndex = data.barthelIndexCheck;
									var nihStroke    = data.nihStrokeCheck;
									var brackmann	 = data.brackmannCheck;
									var saraGait     = data.saraGaitCheck;
									var updrsMood    = data.updrsMoodCheck;
									
									if(rankinScale=='1'){
										document.getElementById("rankinScaleCheck").checked 	= true;
										rankinScaleCheckMethod();
									}
									if(barthelIndex=='1'){
										document.getElementById("barthelIndexCheck").checked = true;
										barthelIndexCheckMethod();
									}
									if(nihStroke=='1'){
										document.getElementById("nihStrokeCheck").checked 	= true;
										NIHStrokeCheckMethod();
									}
									if(brackmann=='1'){
										document.getElementById("brackmannCheck").checked 	= true;
										brackmannCheckMethod();
									}
									if(saraGait=='1'){
										document.getElementById("saraGaitCheck").checked 	= true;
										saraCheckMethod();
									}
									if(updrsMood=='1'){
										document.getElementById("updrsMoodCheck").checked 	= true;
										UPDRSCheckMethod();
									}
									
									if(data.signOff=="1"){
										disableAllFields();
										$('#record').hide();
										$('#signOffBtn').hide();
										$('#preview').show();
									}
								//}
							});
						}
					}
				});
			}
			function disableAllFields(){
					document.getElementById("rankinScaleDrop").disabled			= true;
					document.getElementById("feeding").disabled					= true;
					document.getElementById("bathing").disabled					= true;
					document.getElementById("grooming").disabled				= true;
					document.getElementById("dressing").disabled				= true;
					document.getElementById("bowels").disabled					= true;
					document.getElementById("bladder").disabled 				= true;
					document.getElementById("toiletUse").disabled				= true;
					document.getElementById("transfers").disabled				= true;
					document.getElementById("mobility").disabled				= true;
					document.getElementById("stairs").disabled					= true;
					document.getElementById("consciousness").disabled			= true;
					document.getElementById("patientAge").disabled				= true;
					document.getElementById("patientEyes").disabled				= true;
					document.getElementById("gaze").disabled					= true;
					document.getElementById("visualField").disabled				= true;
					document.getElementById("facialParesis").disabled			= true;
					document.getElementById("rightArm").disabled				= true;
					document.getElementById("lefttArm").disabled				= true;
					document.getElementById("rightLeg").disabled				= true;
					document.getElementById("leftLeg").disabled					= true;
					document.getElementById("limbAtaxia").disabled				= true;
					document.getElementById("pinprick").disabled				= true;
					document.getElementById("language").disabled				= true;
					document.getElementById("dysarthria").disabled				= true;
					document.getElementById("inattention").disabled				= true;
					document.getElementById("impairment").disabled				= true;
					document.getElementById("disorder").disabled				= true;
					document.getElementById("depression").disabled				= true;
					document.getElementById("motivation").disabled				= true;
					document.getElementById("speech").disabled					= true;	
					document.getElementById("salivation").disabled				= true;
					document.getElementById("swallowing").disabled				= true;
					document.getElementById("handwriting").disabled				= true;
					document.getElementById("utensils").disabled				= true;
					document.getElementById("updrsDressing").disabled			= true;
					document.getElementById("hygiene").disabled					= true;
					document.getElementById("bedClothes").disabled				= true;
					document.getElementById("falling").disabled					= true;
					document.getElementById("freezing").disabled				= true;
					document.getElementById("walking").disabled					= true;
					document.getElementById("tremor").disabled					= true;
					document.getElementById("parkinsonism").disabled			= true;
					document.getElementById("motorSpeech").disabled				= true;
					document.getElementById("motorExpression").disabled			= true;
					document.getElementById("motorTremor").disabled				= true;
					document.getElementById("motorHands").disabled				= true;
					document.getElementById("motorRigidity").disabled			= true;
					document.getElementById("motorFinger").disabled				= true;
					document.getElementById("motorMovements").disabled			= true;
					document.getElementById("motorRapid").disabled				= true;	
					document.getElementById("motorLeg").disabled				= true;
					document.getElementById("motorChair").disabled				= true;
					document.getElementById("motorPosture").disabled			= true;
					document.getElementById("motorGait").disabled				= true;
					document.getElementById("motorStability").disabled			= true;
					document.getElementById("motorHypokinesia").disabled		= true;
					document.getElementById("dyskinesiasDuration").disabled		= true;
					document.getElementById("dyskinesiasDisability").disabled	= true;
					document.getElementById("dyskinesiasPainful").disabled		= true;
					document.getElementById("dyskinesiasDystonia").disabled		= true;
					document.getElementById("periodsPredictable").disabled		= true;
					document.getElementById("periodsUnpredictable").disabled	= true;
					document.getElementById("periodsComeonSudden").disabled		= true;
					document.getElementById("patientWalking").disabled			= true;
					document.getElementById("anorexia").disabled				= true;
					document.getElementById("insomnia").disabled				= true;
					document.getElementById("orthostasis").disabled				= true;
					document.getElementById("hoehnAndYahrstaging").disabled		= true;
					
					document.getElementById("gradeOneCheck").disabled 			= true;
					document.getElementById("gradeTwoCheck").disabled			= true;
					document.getElementById("gradeThreeCheck").disabled 		= true;
					document.getElementById("gradeFourCheck").disabled 			= true;
					document.getElementById("gradeFiveCheck").disabled 			= true;
					document.getElementById("gradeSixCheck").disabled 			= true;
					document.getElementById("rankinScaleCheck").disabled 		= true;
					document.getElementById("barthelIndexCheck").disabled  		= true;
					document.getElementById("nihStrokeCheck").disabled 			= true;
					document.getElementById("saraGaitCheck").disabled 			= true;
					document.getElementById("updrsMoodCheck").disabled 			= true;
					document.getElementById("brackmannCheck").disabled 			= true;
					
					document.getElementById("rankinScaleScore").readOnly 		= true;
					document.getElementById("feedingScore").readOnly 			= true;
					document.getElementById("bathingScore").readOnly 			= true;
					document.getElementById("groomingScore").readOnly 			= true;
					document.getElementById("dressingScore").readOnly 			= true;
					document.getElementById("bowelsScore").readOnly 			= true;
					document.getElementById("bladderScore").readOnly 			= true;
					document.getElementById("toiletUseScore").readOnly 			= true;
					document.getElementById("transfersScore").readOnly 			= true;
					document.getElementById("mobilityScore").readOnly 			= true;
					document.getElementById("stairsScore").readOnly 			= true;
					document.getElementById("consciousnessScore").readOnly  	= true;
					document.getElementById("patientAgeScore").readOnly 		= true;
					document.getElementById("patientEyesScore").readOnly 		= true;
					document.getElementById("gazeScore").readOnly 				= true;
					document.getElementById("visualFieldScore").readOnly 		= true;
					document.getElementById("facialParesisScore").readOnly  	= true;
					document.getElementById("rightArmScore").readOnly 			= true;
					document.getElementById("lefttArmScore").readOnly 			= true;
					document.getElementById("rightLegScore").readOnly 			= true;
					document.getElementById("leftLegScore").readOnly 			= true;	
					document.getElementById("limbAtaxiaScore").readOnly 		= true;
					document.getElementById("pinprickScore").readOnly 			= true;
					document.getElementById("languageScore").readOnly 			= true;
					document.getElementById("dysarthriaScore").readOnly 		= true;
					document.getElementById("inattentionScore").readOnly 		= true;
					document.getElementById("impairmentScore").readOnly 		= true;
					document.getElementById("disorderScore").readOnly 			= true;
					document.getElementById("depressionScore").readOnly 		= true;
					document.getElementById("motivationScore").readOnly			= true;
					document.getElementById("speechScore").readOnly 			= true;	
					document.getElementById("salivationScore").readOnly 		= true;
					document.getElementById("swallowingScore").readOnly 		= true;
					document.getElementById("handwritingScore").readOnly 		= true;
					document.getElementById("utensilsScore").readOnly 			= true;
					document.getElementById("updrsDressingScore").readOnly 		= true;
					document.getElementById("hygieneScore").readOnly 			= true;
					document.getElementById("bedClothesScore").readOnly 		= true;
					document.getElementById("fallingScore").readOnly 			= true;
					document.getElementById("freezingScore").readOnly 			= true;
					document.getElementById("walkingScore").readOnly 			= true;
					document.getElementById("tremorScore").readOnly				= true;
					document.getElementById("parkinsonismScore").readOnly  		= true;
					document.getElementById("motorSpeechScore").readOnly 		= true;
					document.getElementById("motorExpressionScore").readOnly	= true;
					document.getElementById("motorTremorScore").readOnly 		= true;
					document.getElementById("motorHandsScore").readOnly 		= true;
					document.getElementById("motorRigidityScore").readOnly 		= true;
					document.getElementById("motorFingerScore").readOnly 		= true;
					document.getElementById("motorMovementsScore").readOnly		= true;
					document.getElementById("motorRapidScore").readOnly 		= true;	
					document.getElementById("motorLegScore").readOnly 			= true;
					document.getElementById("motorChairScore").readOnly			= true;
					document.getElementById("motorPostureScore").readOnly 		= true;
					document.getElementById("motorGaitScore").readOnly 			= true;
					document.getElementById("motorStabilityScore").readOnly 	= true;
					document.getElementById("motorHypokinesiaScore").readOnly 		= true;
					document.getElementById("dyskinesiasDurationScore").readOnly 	= true;
					document.getElementById("dyskinesiasDisabilityScore").readOnly 	= true;
					document.getElementById("dyskinesiasPainfulScore").readOnly		= true;
					document.getElementById("dyskinesiasDystoniaScore").readOnly 	= true;	
					document.getElementById("periodsPredictableScore").readOnly 	= true;
					document.getElementById("periodsUnPredictableScore").readOnly 	= true;
					document.getElementById("periodsComeonSuddenScore").readOnly 	= true;
					document.getElementById("patientWalkingScore").readOnly 		= true;
					document.getElementById("anorexiaScore").readOnly 				= true;
					document.getElementById("insomniaScore").readOnly 				= true;
					document.getElementById("orthostasisScore").readOnly 			= true;
					document.getElementById("hoehnAndYahrstagingScore").readOnly 	= true;
					document.getElementById("rankinTotal").readOnly 				= true;
					document.getElementById("barthelIndexTotal").readOnly 			= true;
					document.getElementById("nihStrokeScaleTotal").readOnly 		= true;
					document.getElementById("updrsMoodTotal").readOnly 				= true;
					document.getElementById("updrsDailylivingTotal").readOnly		= true;
					document.getElementById("updrsMotorexamTotal").readOnly 		= true;
					document.getElementById("updrsDyskinesiasTotal").readOnly 		= true;
					document.getElementById("updrsClinicalTotal").readOnly 			= true;
					document.getElementById("updrsOtherclinicalTotal").readOnly		= true;
					document.getElementById("updrsHoehnandyahrTotal").readOnly 		= true;
					
					document.getElementById("saraGait").disabled					= true;
					document.getElementById("saraStance").disabled					= true;
					document.getElementById("saraSitting").disabled					= true;
					document.getElementById("saraSpeechDisturbance").disabled		= true;
					document.getElementById("saraFingerChase").disabled				= true;
					document.getElementById("saraNoseFinger").disabled				= true;
					document.getElementById("saraHandMovements").disabled			= true;
					document.getElementById("saraHeelShin").disabled				= true;
					
					document.getElementById("saraGaitScore").readOnly 				= true;
					document.getElementById("saraStanceScore").readOnly 			= true;
					document.getElementById("saraSittingScore").readOnly 			= true;
					document.getElementById("saraSpeechDisturbanceScore").readOnly	= true;
					document.getElementById("saraFingerChaseScore").readOnly 		= true;
					document.getElementById("saraNoseFingerScore").readOnly 		= true;
					document.getElementById("saraHandMovementsScore").readOnly		= true;
					document.getElementById("saraHeelShinScore").readOnly			= true;
					document.getElementById("saraGainTotal").readOnly 				= true;
				
			}
			function openPrintPage(){
				//$('#record').hide();
				//$('#signOffBtn').hide();
				//$('#preview').hide();
				//window.print();
				
				window.open('physiotherapyNotePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
		    }
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#preview').hide();
				}
			});
		</script>
	</head>
	<body>
	  <div id="content">
		<div id="wrapper1">
			<form  name="clinicalPhysiotherapyForm" id="clinicalPhysiotherapyForm" method="POST">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
				<td colspan="2"><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
				  </tr>
								</table>
								<br><br>
								<table style="border:1px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td width="25%"><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Encounter ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label></td>
									</tr>
								</table>
								<table id="consultByTbl" style="border:2px solid #000; font-size:14px; margin-top:5px; margin-bottom:5px; display:none;" width="100%" border="0" cellspacing="0" cellpadding="2" >
									<tr>
										<td  width="19%"><b>Consult By</b></td>
										<td width="4%">:</td>
										<td><label id="consultBy"></b></label></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<br><br>
			 	<table>
				    <tr> 
						<td width="1%"><input type="checkbox" id="rankinScaleCheck" name="rankinScaleCheck"  onclick="rankinScaleCheckMethod();"></td>
						<td width="30%"><label><b>Modified Rankin Scale</b></label></td>
					</tr>
					<tr>	
					    <td></td><td></td>
						<td width="80%">
							<table width="100%" id="modifiedRankinScaleTbl" style="display:none">
								<tr>	
									<td aligh="center" width="50%"><b>Descrption</b></td>
									<td></td>
									<td aligh="center" width="50%"><b>Score</b></td>
								</tr>
								<tr>	
									<td width="50%">Rankin Scale&nbsp;&nbsp;</td>
									<td width="30%"><select id="rankinScaleDrop"  name="rankinScaleDrop" class="input_field_ldropdown"  onChange="rankinScaleDropMethod('rankinScaleDrop','rankinScaleScore');">
										<option  value="">Select</option>
										<option  value="0">No symptoms at all </option>
										<option  value="1">No significant disability despite symptoms;able to carry out all usual duties and activities </option>
										<option  value="2">Slight disability; unable to carry out all previous activities, but able to look after own affairs without assistance </option>
										<option  value="3">Moderate disability; requiring some help, but able to walk without assistance</option>
										<option  value="4">Moderately severe disability; unable to walk without assistance and unable to attend to 	own bodily needs without assistance </option>
										<option  value="5">Severe disability; bedridden, incontinent and requiring constant nursing care and attention</option>
										<option  value="6">Dead</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="rankinScaleScore" name="rankinScaleScore"></td>
								</tr>
								<tr><td></td><td align="right"><b>Total:</b></td><td><input type="text" id="rankinTotal" name="rankinTotal" readonly="true"></td></tr>
							</table>
						</td>
				    </tr>
					<!--2nd one -->
					 <tr>
						<td width="1%"><input type="checkbox" id="barthelIndexCheck" name="barthelIndexCheck" onclick="barthelIndexCheckMethod();"></td>
						<td width="30%"><label><b>The Barthel ADL Index</b></label></td>
					</tr>
					<tr>
						<td></td><td></td>
						<td width="80%">
							<table width="100%" id="barthelIndexTbl" style="display:none">
								<tr>
									<td width="50%" aligh="center"><b>Description</b></td>
									<td></td>
									<td width="50%" aligh="center"><b>Score</b></td>
								</tr>
								<tr>
									<td width="50%">Feeding&nbsp;&nbsp;</td>
									<td width="30%"><select id="feeding"  name="feeding" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('feeding','feedingScore');">
										<option  value="">Select</option>
										<option  value="0">unable</option>
										<option  value="5">needs help cutting, spreading butter, etc., or requires modified diet</option>
										<option  value="10">independent</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="feedingScore" name="feedingScore"></td>
								</tr>
								<tr>
									<td width="50%">Bathing&nbsp;&nbsp;</td>
									<td width="30%"><select id="bathing"  name="bathing" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('bathing','bathingScore');">
										<option  value="">Select</option>
										<option  value="0">dependent</option>
										<option  value="5">independent (or in shower)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="bathingScore" name="bathingScore"></td>
								</tr>
								<tr>
									<td width="50%">Grooming&nbsp;&nbsp;</td>
									<td width="30%"><select id="grooming"  name="grooming" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('grooming','groomingScore');">
										<option  value="">Select</option>
										<option  value="0">needs to help with personal care</option>
										<option  value="5">independent face/hair/teeth/shaving (implements provided)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="groomingScore" name="groomingScore"></td>
								</tr>
								<tr>
								<td width="50%">Dressing&nbsp;&nbsp;</td>
								<td width="30%"><select id="dressing"  name="dressing" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('dressing','dressingScore');">
									<option  value="">Select</option>
									<option  value="0">dependent</option>
									<option  value="5">needs help but can do about half unaided</option>
									<option  value="10">independent (including buttons, zips, laces, etc.)</option>
								</td>
								<td width="20%"><input type="text"  readonly="true" id="dressingScore" name="dressingScore"></td>
								</tr>
								<tr>
									<td width="50%">Bowels&nbsp;&nbsp;</td>
									<td width="30%"><select id="bowels"  name="bowels" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('bowels','bowelsScore');">
										<option  value="">Select</option>
										<option  value="0">incontinent (or needs to be given enemas) </option>
										<option  value="5">occasional accident</option>
										<option  value="10">continent</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="bowelsScore" name="bowelsScore"></td>
								</tr>
								<tr>
									<td width="50%">Bladder&nbsp;&nbsp;</td>
									<td width="30%"><select id="bladder"  name="bladder" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('bladder','bladderScore');">
										<option  value="">Select</option>
										<option  value="0">incontinent, or catheterized and unable to manage alone </option>
										<option  value="5">occasional accident</option>
										<option  value="10">continent</option>	
									</td>
									<td width="20%"><input type="text"  readonly="true" id="bladderScore"  name="bladderScore"></td>
								</tr>
								<tr>
									<td width="50%">Toilet use&nbsp;&nbsp;</td>
									<td width="30%"><select id="toiletUse"  name="toiletUse" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('toiletUse','toiletUseScore');">
										<option  value="">Select</option>
										<option  value="0">dependent</option>
										<option  value="5">needs some help, but can do something alone</option>
										<option  value="10">independent (on and off, dressing, wiping)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="toiletUseScore"  name="toiletUseScore"></td>
								</tr>
								<tr>
									<td width="50%">Transfers (bed to chair and back)&nbsp;&nbsp;</td>
									<td width="30%"><select id="transfers"  name="transfers" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('transfers','transfersScore');">
										<option  value="">Select</option>
										<option  value="0">unable, no sitting balance</option>
										<option  value="5">major help (one or two people, physical), can sit</option>
										<option  value="10">minor help (verbal or physical)</option>
										<option  value="15">independent</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="transfersScore"  name="transfersScore"></td>
								</tr>
								<tr>
									<td width="50%">Mobility (on level surfaces)&nbsp;&nbsp;</td>
									<td width="30%"><select id="mobility"  name="mobility" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('mobility','mobilityScore');">
										<option  value="">Select</option>
										<option  value="0">immobile or < 50 yards</option>
										<option  value="5">wheelchair independent, including corners, > 50 yards </option>
										<option  value="10">walks with help of one person (verbal or physical) > 50 yards</option>
										<option  value="15">independent (but may use any aid; for example, stick) > 50 yards</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="mobilityScore"  name="mobilityScore"></td>
								</tr>
								<tr>
									<td width="50%">Stairs&nbsp;&nbsp;</td>
									<td width="30%"><select id="stairs"  name="stairs" class="input_field_ldropdown"  onChange="barthelIndexDropMethod('stairs','stairsScore');">
										<option  value="">Select</option>
										<option  value="0">unable</option>
										<option  value="10">needs help (verbal, physical, carrying aid)</option>
										<option  value="15">independent</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="stairsScore"  name="stairsScore"></td>
								</tr>
								<tr><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="barthelIndexTotal" name="barthelIndexTotal"></td></tr>
							</table>
						</td>
					</tr>
					<!--3rd one-->
					<tr>
						<td width="1%"><input type="checkbox" id="nihStrokeCheck" name="nihStrokeCheck" onclick="NIHStrokeCheckMethod();"></td>
						<td width="30%"><label><b>NIH Stroke Scale</b></label></td>
					</tr>
					<tr>
						<td></td><td></td>
						<td width="80%">
							<table width="100%" id="NIHStrokeScaleTbl" style="display:none">
								<tr>
									<td width="50%" aligh="center"><b>Descrption</b></td>
									<td></td>
									<td width="50%" aligh="center"><b>Score</b></td>
								</tr>
								<tr>
									<td width="50%">Level of Consciousness&nbsp;&nbsp;</td>
									<td width="30%"><select id="consciousness"  name="consciousness" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('consciousness','consciousnessScore');">
										<option  value="">Select</option>
										<option  value="0">Alert</option>
										<option  value="1">Not alert, but arousable with minimal stimulation</option>
										<option  value="2">Not alert, requires repeated stimulation to attend</option>
										<option  value="3">Coma</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="consciousnessScore"  name="consciousnessScore" ></td>
								</tr>
								<tr>	
									<td width="50%">Patient Knows Month and Own Age&nbsp;&nbsp;</td>
									<td width="30%"><select id="patientAge"  name="patientAge" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('patientAge','patientAgeScore');">
										<option  value="">Select</option>
										<option  value="0">Answers both correctly</option>
										<option  value="1">Answers one correctly</option>
										<option  value="2">Both incorrect</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="patientAgeScore"  name="patientAgeScore"></td>
								</tr>
								<tr>
									<td width="50%">Patient Opens and Close Eyes on Command&nbsp;&nbsp;</td>
									<td width="30%"><select id="patientEyes"  name="patientEyes" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('patientEyes','patientEyesScore');">
										<option  value="">Select</option>
										<option  value="0">Obeys both correctly</option>
										<option  value="1">Obeys one correctly </option>
										<option  value="2">Both incorrect</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="patientEyesScore" name="patientEyesScore"></td>
								</tr>
								<tr>
									<td width="50%">Best Gaze (only horizontal eye movement)&nbsp;&nbsp;</td>
									<td width="30%"><select id="gaze"  name="gaze" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('gaze','gazeScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Partial gaze palsy (Gaze is abnormal in one or both eyes, but where forced deviation or total gaze paresis are not present)</option>
										<option  value="2">Forced deviation or total gaze paresis not overcome by oculocephalic maneuver</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="gazeScore"  name="gazeScore"></td>
								</tr>
								<tr>
									<td width="50%">Visual Field testing&nbsp;&nbsp;</td>
									<td width="30%"><select id="visualField"  name="visualField" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('visualField','visualFieldScore');">
										<option  value="">Select</option>
										<option  value="0">No visual field loss</option>
										<option  value="1">Partial hemianopia</option>
										<option  value="2">Complete hemianopia</option>
										<option  value="3">Bilateral hemianopia (blind including cortical blindness)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="visualFieldScore"  name="visualFieldScore"></td>
								</tr>
								<tr>
									<td width="50%">Facial Paresis (Ask patient to show teeth or raise eyebrows and close eye)&nbsp;&nbsp;</td>
									<td width="30%"><select id="facialParesis"  name="facialParesis" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('facialParesis','facialParesisScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal symmetrical movement</option>
										<option  value="1">Minor paralysis</option>
										<option  value="2">Partial paralysis (total or near total paralysis of lower face)</option>
										<option  value="3">Complete paralysis of one or both sides(total absence of movement in upper and lower face)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="facialParesisScore"  name="facialParesisScore"></td>
								</tr>
								<tr>
									<td width="50%">Motor Function of Right Arm&nbsp;&nbsp;</td>
									<td width="30%"><select id="rightArm"  name="rightArm" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('rightArm','rightArmScore');">
										<option  value="">Select</option>
										<option  value="0">Normal (No drift. Limb holds 90 (or 45) degrees for full 10 sec)</option>
										<option  value="1">Drift (Limb holds 90 (or 45) degrees, but drifts down before 10 sec, but doesnot hit the bed or other support)</option>
										<option  value="2">Some effort against gravity (Limb cannot get to or maintain 90 (or 45) degrees, drifts down to bed, but has some effort against gravity)</option>
										<option  value="3">No effort against gravity (limb falls)</option>
										<option  value="4">No movement (4 points)</option>
										<option></option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="rightArmScore"  name="rightArmScore"></td>
								</tr>
								<tr>
									<td width="50%">Motor Function of Left Arm&nbsp;&nbsp;</td>
									<td width="30%"><select id="lefttArm"  name="lefttArm" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('lefttArm','lefttArmScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal (No drift. Limb holds 90 (or 45) degrees for full 10 sec)</option>
										<option  value="1">Drift (Limb holds 90 (or 45) degrees, but drifts down before 10 sec, but doesnot hit the bed or other support)</option>
										<option  value="2">Some effort against gravity (Limb cannot get to or maintain 90 (or 45) degrees, drifts down to bed, but has some effort against gravity)</option>
										<option  value="3">No effort against gravity (limb falls)</option>
										<option  value="4">No movement(4 points)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="lefttArmScore"  name="lefttArmScore"></td>
								</tr>
								<tr>
									<td width="50%">Motor Function of Right Leg&nbsp;&nbsp;</td>
									<td width="30%"><select id="rightLeg" name="rightLeg" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('rightLeg','rightLegScore');"  >
										<option  value="">Select</option>
										<option  value="0">Normal (No drift. Limb holds 90 (or 45) degrees for full 10 sec)</option>
										<option  value="1">Drift (Limb holds 90 (or 45) degrees, but drifts down before 10 sec, but doesnot hit the bed or other support)</option>
										<option  value="2">Some effort against gravity (Limb cannot get to or maintain 90 (or 45) degrees, drifts down to bed, but has some effort against gravity)</option>
										<option  value="3">No effort against gravity (limb falls)</option>
										<option  value="4">No movement (4 points)</option>
										<option  value="9">Amputation)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="rightLegScore" name="rightLegScore"></td>
								</tr>
								<tr>
									<td width="50%">Motor Function of Left Leg&nbsp;&nbsp;</td>
									<td width="30%"><select id="leftLeg"  name="leftLeg" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('leftLeg','leftLegScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal (No drift. Limb holds 90 (or 45) degrees for full 10 sec)</option>
										<option  value="1">Drift (Limb holds 90 (or 45) degrees, but drifts down before 10 sec, but doesnot hit the bed or other support)</option>
										<option  value="2">Some effort against gravity (Limb cannot get to or maintain 90 (or 45) degrees, drifts down to bed, but has some effort against gravity)</option>
										<option  value="3">No effort against gravity (limb falls)</option>
										<option  value="4">No movement (4 points)</option>
										<option  value="9">Amputation)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="leftLegScore"  name="leftLegScore"></td>
								</tr>
								<tr>
									<td width="50%">Limb Ataxia&nbsp;&nbsp;</td>
									<td width="30%"><select id="limbAtaxia"  name="limbAtaxia" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('limbAtaxia','limbAtaxiaScore');" >
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">One limb</option>
										<option  value="2">Two Limbs</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="limbAtaxiaScore"  name="limbAtaxiaScore"></td>
								</tr>
								<tr>
									<td width="50%">Sensory by Pinprick&nbsp;&nbsp;</td>
									<td width="30%"><select id="pinprick"  name="pinprick" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('pinprick','pinprickScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal (No sensory loss)</option>
										<option  value="1">Mild to moderate decrease in sensation (Patient feels pinprick is less sharp or is dull on the affected side; or there is a loss of superficial pain with pin prick but patient is aware he is being touched)</option>
										<option  value="2">Severe to total sensory loss (Patient is not aware of being touched in the face / arm and leg)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="pinprickScore"  name="pinprickScore"></td>
								</tr>
								<tr>
									<td width="50%">Language&nbsp;&nbsp;</td>
									<td width="30%"><select id="language"  name="language" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('language','languageScore');"  >
										<option  value="">Select</option>
										<option  value="0">No aphasia</option>
										<option  value="1">Mild - Moderate aphasia</option>
										<option  value="2">Severe aphasia</option>
										<option  value="3">No speech production (Mute)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="languageScore"  name="languageScore"></td>
								</tr>
								<tr>
									<td width="50%">Dysarthria&nbsp;&nbsp;</td>
									<td width="30%"><select id="dysarthria"  name="dysarthria" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('dysarthria','dysarthriaScore');"  >
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Mild - Moderate slurring (Patient slurs at least some words and at worst can be understood with some difficulty)</option>
										<option  value="2">Severe (Patient's speech is so slurred as to be unintelligible in the absence of or out of proportion to any dysphasia or is mute / anarthric)</option>
										<option></option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="dysarthriaScore"  name="dysarthriaScore"></td>
								</tr>
								<tr>
									<td width="50%">Extinction and Inattention&nbsp;&nbsp;</td>
									<td width="30%"><select id="inattention"  name="inattention" class="input_field_ldropdown"  onChange="NIHStrokeDropMethod('inattention','inattentionScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal (0 points)</option>
										<option  value="1">Visual / tactile / auditory / spatial or personal inattention or extinction in one of the sensory modalities</option>
										<option  value="2">Severe hemi-inattention or hemi-inattention to more than one modality (Doesnot recognize own hand or orients to only one side of space)</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="inattentionScore"  name="inattentionScore"></td>
								</tr>
								<tr><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="nihStrokeScaleTotal"  name="nihStrokeScaleTotal"></td></tr>
							</table>
						</td>
					</tr>
					<!--6th-->
					<tr> 
						<td width="1%"><input type="checkbox" id="brackmannCheck" name="brackmannCheck"  onclick="brackmannCheckMethod();"></td>
						<td width="30%"><label><b>House-Brackmann Facial Nerve Grading System </b></label></td>	
					</tr>
					<tr>
					 <td></td> <td></td>
					 <td width="50%">
						<table width="100%" id="brackmannTbl" style="display:none">
							<tr>	
								 <td width="30%"><input type="checkbox" id="gradeOneCheck" name="gradeOneCheck">Grade I - Normal</td>
								 <td width="50%"><textarea id="gradeOne" name="gradeOne" cols="50" rows="1" readOnly="true">Normal facial function in all areas</textarea> </td>
							</tr>
							<tr>	
								<td width="30%"><input type="checkbox" id="gradeTwoCheck" name="gradeTwoCheck">Grade II - Slight Dysfunction </td>
								<td width="50%"><textarea id="gradeTwo" name="gradeTwo" cols="50" rows="4" readOnly="true">Gross:slight weakness noticeable on close inspection;may have very slight synkinesis&#10;At rest: normal symmetry and tone &#10;Motion: forehead - moderate to good function; eye - complete closure with minimum effort; mouth - slight asymmetry.</textarea>
								</td>												
							</tr>
							<tr>	
								<td width="30%"><input type="checkbox" id="gradeThreeCheck" name="gradeThreeCheck">Grade III - Moderate Dysfunction </td>
								<td width="50%"><textarea id="gradeThree" name="gradeThree" cols="50" rows="4" readOnly="true">Gross:obvious but not disfiguring difference between two sides;noticeable but not severe synkinesis,contracture,and/or hemi-facial spasm.&#10;At rest: normal symmetry and tone&#10;Motion: forehead - slight to moderate movement; eye - complete closure with effort; mouth - slightly weak with maximum effort. </textarea>
								</td>												
							</tr>
							<tr>	
								<td width="30%"><input type="checkbox" id="gradeFourCheck" name="gradeFourCheck">Grade IV - Moderate Severe Dysfunction </td>
								<td width="50%"><textarea id="gradeFour" name="gradeFour" cols="50" rows="4" readOnly="true">Gross:obvious weakness and/or disfiguring asymmetry&#10;At rest: normal symmetry and tone&#10;Motion:forehead - none; eye - incomplete closure; mouth - asymmetric with maximum effort.</textarea>
								</td>												
							</tr>
							<tr>	
								<td width="30%"><input type="checkbox" id="gradeFiveCheck" name="gradeFiveCheck">Grade V - Severe Dysfunction</td>
								<td width="50%"><textarea id="gradeFive" name="gradeFive" cols="50" rows="4" readOnly="true">Gross: only barely perceptible motion At rest: asymmetry &#10;Motion: forehead - none; eye - incomplete closure; mouth - slight movement</textarea>
								</td>												
							</tr>
							<tr>	
								<td width="30%"><input type="checkbox" id="gradeSixCheck" name="gradeSixCheck">Grade VI - Total Paralysis</td>
								<td width="50%"><textarea id="gradeSix" name="gradeSix" cols="50" rows="1"  readOnly="true">No movement </textarea>
								</td>												
							</tr>
						</table>
					 </td>
				    </tr>
					<!--4th one-->
					<tr>
						<td><input type="checkbox" id="saraGaitCheck" name="saraGaitCheck" onclick="saraCheckMethod();"></td>
						<td><label><b>Scale for the assessment and rating of ataxia(SARA)</b> </label></td>
					</tr>
					<tr>
						<td></td><td></td>
						<td>
							<table width="100%" id="saraTbl" style="display:none" >
								<tr>
									<td width="50%" aligh="center"><b>Descrption</b></td>
									<td></td>
									<td width="50%" aligh="center"><b>Score</b></td>
								</tr>
								<tr>
									<td width="50%">Gait&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraGait"  name="saraGait" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraGait','saraGaitScore');">
										<option  value="">Select</option>
										<option  value="0">Normal, no difficulties in walking,turning and walking tandem (up to one misstep allowed) </option>
										<option  value="1">Slight difficulties, only visible when walking 10 consecutive steps in tandem </option>
										<option  value="2">Clearly abnormal, tandem walking >10 steps not possible </option>
										<option  value="3">Considerable staggering, difficulties in half-turn, but without support </option>
										<option  value="4">Marked staggering, intermittent support of the wall required </option>
										<option  value="5">Severe staggering, permanent support of one stick or light support by one arm required </option>
										<option  value="6">Walking > 10 m only with strong support (two special sticks or stroller or accompanying person)</option>
										<option  value="7">Walking < 10 m only with strong support (two special sticks or stroller or accompanying person)</option>
										<option  value="8">Unable to walk, even supported</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraGaitScore" name="saraGaitScore"></td>
								 </tr>
								 <tr>
									<td width="50%">Stance&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraStance"  name="saraStance" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraStance','saraStanceScore');">
										<option  value="">Select</option>
										<option  value="0">Normal, able to stand in tandem for > 10 s</option>
										<option  value="1">Able to stand with feet together without sway, but not in tandem for > 10s </option>
										<option  value="2">Able to stand with feet together for > 10 s, but only with sway </option>
										<option  value="3">Able to stand for > 10 s without support in natural position, but not with feet together </option>
										<option  value="4">Able to stand for >10 s in natural position only with intermittent support  </option>
										<option  value="5">Able to stand >10 s in natural position only with constant support of one arm</option>
										<option  value="6"> Unable to stand for >10 s even with constant support of one arm</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraStanceScore" name="saraStanceScore"></td>
								 </tr>
								 <tr>
									<td width="50%">Sitting&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraSitting"  name="saraSitting" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraSitting','saraSittingScore');">
										<option  value="">Select</option>
										<option  value="0">Normal, no difficulties sitting >10 sec</option>
										<option  value="1">Slight difficulties, intermittent sway</option>
										<option  value="2">Constant sway, but able to sit > 10 s without support</option>
										<option  value="3">Able to sit for > 10 s only with intermittent support </option>
										<option  value="4">Unable to sit for >10 s without continuous support  </option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraSittingScore" name="saraSittingScore"></td>
								</tr>
								<tr>
									<td width="50%">Speech Disturbance&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraSpeechDisturbance"  name="saraSpeechDisturbance" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraSpeechDisturbance','saraSpeechDisturbanceScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Suggestion of speech disturbance</option>
										<option  value="2">Impaired speech, but easy to understand </option>
										<option  value="3">Occasional words difficult to understand </option>
										<option  value="4">Many words difficult to understand  </option>
										<option  value="5">Only single words understandable</option>
										<option  value="6">Speech unintelligible / anarthria</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraSpeechDisturbanceScore" name="saraSpeechDisturbanceScore"></td>
								</tr>
								<tr>
									<td width="50%">Finger Chase&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraFingerChase"  name="saraFingerChase" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraFingerChase','saraFingerChaseScore');">
										<option  value="">Select</option>
										<option  value="0">No dysmetria </option>
										<option  value="1">Dysmetria,under/ overshooting target <5 cm</option>
										<option  value="2">Dysmetria,under/ overshooting target < 15cm </option>
										<option  value="3">Dysmetria,under/ overshooting target > 15cm</option>
										<option  value="4">Unable to perform 5 pointing movements </option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraFingerChaseScore" name="saraFingerChaseScore"></td>
								</tr>
								<tr>
									<td width="50%">Nose-finger test &nbsp;&nbsp;</td>
									<td width="30%"><select id="saraNoseFinger"  name="saraNoseFinger" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraNoseFinger','saraNoseFingerScore');">
										<option  value="">Select</option>
										<option  value="0">No tremor</option>
										<option  value="1">Tremor with an amplitude < 2 cm</option>
										<option  value="2">Tremor with an amplitude < 5 cm</option>
										<option  value="3">Tremor with an amplitude > 5 cm </option>
										<option  value="4">Unable to perform 5 pointing movements</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraNoseFingerScore" name="saraNoseFingerScore"></td>
								</tr>
								<tr>
									<td width="50%">Fast alternating hand movements&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraHandMovements"  name="saraHandMovements" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraHandMovements','saraHandMovementsScore');">
										<option  value="">Select</option>
										<option  value="0">Normal, no irregularities (performs <10s)</option>
										<option  value="1">Slightly irregular (performs <10s)</option>
										<option  value="2">Clearly irregular, single movements difficult to distinguish or relevant interruptions,but performs <10s </option>
										<option  value="3">Very irregular, single movements difficult to distinguish or relevant interruptions,performs >10s </option>
										<option  value="4">Unable to complete 10 cycles</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraHandMovementsScore" name="saraHandMovementsScore"></td>
								</tr>
								<tr>
									<td width="50%"> Heel-shin slide&nbsp;&nbsp;</td>
									<td width="30%"><select id="saraHeelShin"  name="saraHeelShin" class="input_field_ldropdown"  onChange="saraGaitDropMethod('saraHeelShin','saraHeelShinScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Slightly abnormal, contact to shin maintained</option>
										<option  value="2">Clearly abnormal, goes off shin up to 3 times during 3 cycles</option>
										<option  value="3">Severely abnormal, goes off shin 4 or more times during 3 cycles </option>
										<option  value="4">Unable to perform the task</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="saraHeelShinScore" name="saraHeelShinScore"></td>
								</tr>
								 <tr><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="saraGainTotal"  name="saraGainTotal"></td></tr>			
						
							</table>
						</td>
					</tr>	
					<!--5th one-->
					<tr>
						<td><input type="checkbox" id="updrsMoodCheck" name="updrsMoodCheck" onclick="UPDRSCheckMethod();"></td>
						<td><label><b>Unified Parkinson's Disease Rating Scale(UPDRS)</b></label></td>	
					</tr>
					<tr id="updrsRow" >
							<table id="UPDRSMoodTbl" style="display:none">
								<tr>
									<td width="37%"></td>
									<td width="39%"><b>Description<b></td>
									<td width="30%"></td>
									<td width="20%"><b>Score<b></td>
								</tr>
								<tr>
									<td width="37%">1. Mentation, Behavior and Mood</td>
									<td width="39%">Intellectual Impairment</td>
									<td width="30%"><select id="impairment"  name="impairment" class="input_field_ldropdown"  onChange="UPDRSMoodDropMethod('impairment','impairmentScore');" >
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Mild. Consistent forgetfulness with partial recollection of events and no other difficulties</option>
										<option  value="2">Moderate memory loss,with disorientation and moderate difficulty handling complex problems.Mild but definite impairment of function at home with need of occasional prompting</option>
										<option  value="3">Severe memory loss with disorientation for time and often to place. Severe impairment in handling problems</option>
										<option  value="4">Severe memory loss with orientation preserved to person only. Unable to make judgements or solve problems. Requires much help with personal care. Cannot be left alone at all</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="impairmentScore"  name="impairmentScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Thought Disorder (Due to dementia or drug intoxication)</td>
									<td width="30%"><select id="disorder"  name="disorder" class="input_field_ldropdown"  onChange="UPDRSMoodDropMethod('disorder','disorderScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Vivid dreaming</option>
										<option  value="2">"Benign" hallucinations with insight retained</option>
										<option  value="3">Occasional to frequent hallucinations or delusions; without insight; could interfere with daily activities</option>
										<option  value="4">Persistent hallucinations, delusions, or florrid psychosis. Not able to care for self</option>
									</td>
									<td width="20%"><input type="text"  readonly="true"  id="disorderScore"  name="disorderScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Depression</td>
									<td width="30%"><select id="depression"  name="depression" class="input_field_ldropdown"  onChange="UPDRSMoodDropMethod('depression','depressionScore');" >
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Periods of sadness or guilt greater than normal, never sustained for days or weeks</option>
										<option  value="2">Sustained depression (1 week or more)</option>
										<option  value="3">Sustained depression with vegetative symptoms (insomnia, anorexia, weight loss, loss of interest)</option>
										<option  value="4">Sustained depression with vegetative symptoms and suicidal thoughts or intent</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="depressionScore"  name="depressionScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Motivation/Initiative</td>
									<td width="30%"><select id="motivation"  name="motivation" class="input_field_ldropdown"  onChange="UPDRSMoodDropMethod('motivation','motivationScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Less assertive than usual; more passive</option>
										<option  value="2">Loss of initiative or disinterest in elective (nonroutine) activities</option>
										<option  value="3">Loss of initiative or disinterest in day to day (routine) activities</option>
										<option  value="4">Withdrawn, complete loss of motivation</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motivationScore"  name="motivationScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsMoodTotal"  name="updrsMoodTotal"></td></tr>
							    <tr>
									<td width="37%">2. Activities of Daily Living (for both "on" and "off")</td>
									<td width="39%">Speech &nbsp;&nbsp;</td>
									<td width="30%"><select id="speech"  name="speech" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('speech','speechScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mildly affected. No difficulty being understood</option>
										<option  value="2">Moderately affected. Sometimes asked to repeat statements</option>
										<option  value="3">Severely affected. Frequently asked to repeat statements</option>
										<option  value="4">Unintelligible most of the time</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="speechScore"  name="speechScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Salivation&nbsp;&nbsp;</td>
									<td width="30%"><select id="salivation"  name="salivation" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('salivation','salivationScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Slight but definite excess of saliva in mouth; may have night time drooling</option>
										<option  value="2">Moderately excessive saliva; may have minimal drooling</option>
										<option  value="3">Marked excess of saliva with some drooling</option>
										<option  value="4">Marked drooling, requires constant tissue or handkerchief</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="salivationScore"  name="salivationScore"></td>
							
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Swallowing&nbsp;&nbsp;</td>
									<td width="30%"><select id="swallowing"  name="swallowing" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('swallowing','swallowingScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Rare choking</option>
										<option  value="2">Occasional choking</option>
										<option  value="3">Requires soft food</option>
										<option  value="4">Requires NG tube or gastrotomy feeding</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="swallowingScore"  name="swallowingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Handwriting&nbsp;&nbsp;</td>
									<td width="30%"><select id="handwriting"  name="handwriting" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('handwriting','handwritingScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Slightly slow or small</option>
										<option  value="2">Moderately slow or small; all words are legible</option>
										<option  value="3">Severely affected; not all words are legible</option>
										<option  value="4">The majority of words are not legible</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="handwritingScore"  name="handwritingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Cutting food and handling utensils&nbsp;&nbsp;</td>
									<td width="30%"><select id="utensils"  name="utensils" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('utensils','utensilsScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Somewhat slow and clumsy, but no help needed</option>
										<option  value="2">Can cut most foods, although clumsy and slow; some help needed</option>
										<option  value="3">Food must be cut by someone, but can still feed slowly</option>
										<option  value="4">Needs to be fed</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="utensilsScore"  name="utensilsScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Dressing&nbsp;&nbsp;</td>
									<td width="30%"><select id="updrsDressing"  name="updrsDressing" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('updrsDressing','updrsDressingScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Somewhat slow, but no help needed</option>
										<option  value="2">Occasional assistance with buttoning, getting arms in sleeves</option>
										<option  value="3">Considerable help required, but can do some things alone</option>
										<option  value="4">Helpless</option>
									</td>
									<td width="20%"><input type="text"  readonly="true"id="updrsDressingScore"  name="updrsDressingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Hygiene&nbsp;&nbsp;</td>
									<td width="30%"><select id="hygiene"  name="hygiene" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('hygiene','hygieneScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Somewhat slow, but no help needed</option>
										<option  value="2">Needs help to shower or bathe; or very slow in hygienic care</option>
										<option  value="3">Requires assistance for washing, brushing teeth, combing hair, going to bathroom</option>
										<option  value="4">Foley catheter or other mechanical aids</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="hygieneScore"  name="hygieneScore" ></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Turning in bed and adjusting bed clothes&nbsp;&nbsp;</td>
									<td width="30%"><select id="bedClothes"  name="bedClothes" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('bedClothes','bedClothesScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Somewhat slow and clumsy, but no help needed</option>
										<option  value="2">Can turn alone or adjust sheets, but with great difficulty</option>
										<option  value="3">Can initiate, but not turn or adjust sheets alone</option>
										<option  value="4">Helpless</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="bedClothesScore"  name="bedClothesScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Falling (unrelated to freezing)&nbsp;&nbsp;</td>
									<td width="30%"><select id="falling"  name="falling" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('falling','fallingScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Rare falling</option>
										<option  value="2">Occasionally falls, less than once per day</option>
										<option  value="3">Falls an average of once daily</option>
										<option  value="4">Falls more than once daily</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="fallingScore"  name="fallingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Freezing when walking&nbsp;&nbsp;</td>
									<td width="30%"><select id="freezing"  name="freezing" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('freezing','freezingScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Rare freezing when walking; may have starthesitation</option>
										<option  value="2">Occasional freezing when walking</option>
										<option  value="3">Frequent freezing. Occasionally falls from freezing</option>
										<option  value="4">Frequent falls from freezing</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="freezingScore"  name="freezingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Walking&nbsp;&nbsp;</td>
									<td width="30%"><select id="walking"  name="walking" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('walking','walkingScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mild difficulty. May not swing arms or may tend to drag leg</option>
										<option  value="2">Moderate difficulty, but requires little or no assistance</option>
										<option  value="3">Severe disturbance of walking, requiring assistance</option>
										<option  value="4">Cannot walk at all, even with assistance</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="walkingScore"  name="walkingScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Tremor (Symptomatic complaint of tremor in any part of body.)</td>
									<td width="30%"><select id="tremor"  name="tremor" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('tremor','tremorScore');">
										<option  value="">Select</option>
										<option  value="0">Absent</option>
										<option  value="1">Slight and infrequently present</option>
										<option  value="2">Moderate; bothersome to patient</option>
										<option  value="3">Severe; interferes with many activities</option>
										<option  value="4">Marked; interferes with most activities</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="tremorScore"  name="tremorScore"></td>
									</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Sensory complaints related to parkinsonism&nbsp;&nbsp;</td>
									<td width="30%"><select id="parkinsonism"  name="parkinsonism" class="input_field_ldropdown"  onChange="UPDRSDailyLivingDropMethod('parkinsonism','parkinsonismScore');" >
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Occasionally has numbness, tingling, or mild aching</option>
										<option  value="2">Frequently has numbness, tingling, or aching; not distressing</option>
										<option  value="3">Frequent painful sensations</option>
										<option  value="4">Excruciating pain</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="parkinsonismScore"  name="parkinsonismScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsDailylivingTotal"  name="updrsDailylivingTotal"></td></tr>
								<tr>
									<td width="37%">3.Motor Examination</td>
									<td width="39%">Speech&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorSpeech"  name="motorSpeech" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorSpeech','motorSpeechScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Slight loss of expression, diction and/or volume</option>
										<option  value="2">Monotone, slurred but understandable; moderately impaired</option>
										<option  value="3">Marked impairment, difficult to understand</option>
										<option  value="4">Unintelligible</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorSpeechScore" name="motorSpeechScore"></td>
								</tr>
							
								<tr>
									<td width="37%"></td>
									<td width="39%">Facial Expression&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorExpression"  name="motorExpression" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorExpression','motorExpressionScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Minimal hypomimia,could be normal "Poker Face"</option>
										<option  value="2">Slight but definitely abnormal diminution of facial expression</option>
										<option  value="3">Moderate hypomimia; lips parted some of the time</option>
										<option  value="4">Masked or fixed facies with severe or complete loss of facial expression; lips parted 1/4 inch or more</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorExpressionScore"  name="motorExpressionScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Tremor at rest&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorTremor"  name="motorTremor" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorTremor','motorTremorScore');" >
										<option  value="">Select</option>
										<option  value="0">Absent</option>
										<option  value="1">Slight and infrequently present</option>
										<option  value="2">Mild in amplitude and persistent. Or moderate in amplitude, but only intermittently present</option>
										<option  value="3">Moderate in amplitude and present most of the time</option>
										<option  value="4">Marked in amplitude and present most of the time</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorTremorScore"  name="motorTremorScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Action or Postural Tremor of hands&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorHands"  name="motorHands" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorHands','motorHandsScore');">
										<option  value="">Select</option>
										<option  value="0">Absent</option>
										<option  value="1">Slight; present with action</option>
										<option  value="2">Moderate in amplitude, present with action</option>
										<option  value="3">Moderate in amplitude with posture holding as well as action</option>
										<option  value="4">Marked in amplitude; interferes with feeding</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorHandsScore"  name="motorHandsScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Rigidity&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorRigidity"  name="motorRigidity" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorRigidity','motorRigidityScore');">
										<option  value="">Select</option>
										<option  value="0">Absent</option>
										<option  value="1">Slight or detectable only when activated by mirror or other movements</option>
										<option  value="2">Mild to moderate</option>
										<option  value="3">Marked, but full range of motion easily achieved</option>
										<option  value="4">Severe, range of motion achieved with difficulty</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorRigidityScore"  name="motorRigidityScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Finger Taps&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorFinger"  name="motorFinger" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorFinger','motorFingerScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mild slowing and/or reduction in amplitude</option>
										<option  value="2">Moderately impaired. Definite and early fatiguing. May have occasional arrests in movement</option>
										<option  value="3">Severely impaired. Frequent hesitation in initiating movements or arrests in ongoing movement</option>
										<option  value="4">Can barely perform the task</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorFingerScore"  name="motorFingerScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Hand Movements &nbsp;&nbsp;</td>
									<td width="30%"><select id="motorMovements"  name="motorMovements" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorMovements','motorMovementsScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mild slowing and/or reduction in amplitude</option>
										<option  value="2">Moderately impaired. Definite and early fatiguing. May have occasional arrests in movement</option>
										<option  value="3">Severely impaired. Frequent hesitation in initiating movements or arrests in ongoing movement</option>
										<option  value="4">Can barely perform the task</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorMovementsScore" name="motorMovementsScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Rapid Alternating Movements of Hands&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorRapid"  name="motorRapid" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorRapid','motorRapidScore');" >
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mild slowing and/or reduction in amplitude</option>
										<option  value="2">Moderately impaired. Definite and early fatiguing. May have occasional arrests in movement</option>
										<option  value="3">Severely impaired. Frequent hesitation in initiating movements or arrests in ongoing movement</option>
										<option  value="4">Can barely perform the task</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorRapidScore" name="motorRapidScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Leg Agility&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorLeg"  name="motorLeg" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorLeg','motorLegScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Mild slowing and/or reduction in amplitude</option>
										<option  value="2">Moderately impaired. Definite and early fatiguing. May have occasional arrests in movement</option>
										<option  value="3">Severely impaired. Frequent hesitation in initiating movements or arrests in ongoing movement</option>
										<option  value="4">Can barely perform the task</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorLegScore" name="motorLegScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Arising from Chair&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorChair"  name="motorChair" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorChair','motorChairScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Slow; or may need more than one attempt.</option>
										<option  value="2">Pushes self up from arms of seat</option>
										<option  value="3">Tends to fall back and may have to try more than one time, but can get up without help</option>
										<option  value="4">Unable to arise without help</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorChairScore" name="motorChairScore"></td>
							    </tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Posture&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorPosture"  name="motorPosture" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorPosture','motorPostureScore');">
										<option  value="">Select</option>
										<option  value="0">Normal erect</option>
										<option  value="1">Not quite erect, slightly stooped posture; could be normal for older person</option>
										<option  value="2">Moderately stooped posture, definitely abnormal; can be slightly leaning to one side</option>
										<option  value="3">Severely stooped posture with kyphosis; can be moderately leaning to one side</option>
										<option  value="4">Marked flexion with extreme abnormality of posture</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorPostureScore" name="motorPostureScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Gait&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorGait"  name="motorGait" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorGait','motorGaitScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">SelectWalks slowly, may shuffle with short steps, but no festination(hastening steps) or propulsion</option>
										<option  value="2">Walks with difficulty, but requires little or no assistance;may have some festination, short steps, or propulsion</option>
										<option  value="3">Severe disturbance of gait, requiring assistance</option>
										<option  value="4">Cannot walk at all, even with assistance</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorGaitScore" name="motorGaitScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Postural Stability&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorStability"  name="motorStability" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorStability','motorStabilityScore');">
										<option  value="">Select</option>
										<option  value="0">Normal</option>
										<option  value="1">Retropulsion, but recovers unaided</option>
										<option  value="2">Absence of postural response; would fall if not caught by examiner</option>
										<option  value="3">Very unstable, tends to lose balance spontaneously</option>
										<option  value="4">Unable to stand without assistance</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorStabilityScore" name="motorStabilityScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Body Bradykinesia and Hypokinesia&nbsp;&nbsp;</td>
									<td width="30%"><select id="motorHypokinesia"  name="motorHypokinesia" class="input_field_ldropdown"  onChange="UPDRSMotorExamDropMethod('motorHypokinesia','motorHypokinesiaScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">Minimal slowness, giving movement a deliberate character; could be normal for some persons. Possibly reduced amplitude</option>
										<option  value="2">Mild degree of slowness and poverty of movement which is definitely abnormal. Alternatively, some reduced amplitude</option>
										<option  value="3">Moderate slowness, poverty or small amplitude of movement</option>
										<option  value="4">Marked slowness, poverty or small amplitude of movement</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="motorHypokinesiaScore" name="motorHypokinesiaScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsMotorexamTotal"  name="updrsMotorexamTotal"></td></tr>		
								
								<tr>
									<td width="37%">4. Complications of Therapy-Dyskinesias</td>
									<td width="50%">Duration: What proportion of the waking day are dyskinesias present? &nbsp;&nbsp;</td>
									<td width="30%"><select id="dyskinesiasDuration"  name="dyskinesiasDuration" class="input_field_ldropdown"  onChange="UPDRSDyskinesiasDropMethod('dyskinesiasDuration','dyskinesiasDurationScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">1-25% of day</option>
										<option  value="2">26-50% of day</option>
										<option  value="3">51-75% of day</option>
										<option  value="4">76-100% of day</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="dyskinesiasDurationScore" name="dyskinesiasDurationScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Disability: How disabling are the dyskinesias? &nbsp;&nbsp;</td>
									<td width="30%"><select id="dyskinesiasDisability"  name="dyskinesiasDisability" class="input_field_ldropdown"  onChange="UPDRSDyskinesiasDropMethod('dyskinesiasDisability','dyskinesiasDisabilityScore');" >
										<option  value="">Select</option>
										<option  value="0">Not disabling</option>
										<option  value="1">Mildly disabling</option>
										<option  value="2">Moderately disabling</option>
										<option  value="3">Severely disabling</option>
										<option  value="4">Completely disabled</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="dyskinesiasDisabilityScore" name="dyskinesiasDisabilityScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Painful Dyskinesias: How painful are the dyskinesias?&nbsp;&nbsp;</td>
									<td width="30%"><select id="dyskinesiasPainful"  name="dyskinesiasPainful" class="input_field_ldropdown"  onChange="UPDRSDyskinesiasDropMethod('dyskinesiasPainful','dyskinesiasPainfulScore');">
										<option  value="">Select</option>
										<option  value="0">No painful dyskinesias</option>
										<option  value="1">Slight</option>
										<option  value="2">Moderate</option>
										<option  value="3">Severe</option>
										<option  value="4">Marked</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="dyskinesiasPainfulScore" name="dyskinesiasPainfulScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Presence of Early Morning Dystonia  (Historical information.)&nbsp;&nbsp;</td>
									<td width="30%"><select id="dyskinesiasDystonia"  name="dyskinesiasDystonia" class="input_field_ldropdown"  onChange="UPDRSDyskinesiasDropMethod('dyskinesiasDystonia','dyskinesiasDystoniaScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="dyskinesiasDystoniaScore" name="dyskinesiasDystoniaScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsDyskinesiasTotal"  name="updrsDyskinesiasTotal"></td></tr>			
								<tr>
									<td width="37%">5. Complications of Therapy-Clinical Fluctuations</td>
									<td width="39%">Are "off" periods predictable as to timing after a dose of medications?&nbsp;&nbsp;</td>
									<td width="30%"><select id="periodsPredictable"  name="periodsPredictable" class="input_field_ldropdown"  onChange="UPDRSClinicalDropMethod('periodsPredictable','periodsPredictableScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="periodsPredictableScore" name="periodsPredictableScore"></td>
								</tr>
							   <tr>
									<td width="37%"></td>
									<td width="39%">Are "off" periods unpredictable as to timing after a dose of medications?&nbsp;&nbsp;</td>
									<td width="30%"><select id="periodsUnpredictable"  name="periodsUnpredictable" class="input_field_ldropdown"  onChange="UPDRSClinicalDropMethod('periodsUnpredictable','periodsUnPredictableScore');" >
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="periodsUnPredictableScore" name="periodsUnPredictableScore"></td>
								</tr>
								
								<tr>
									<td width="37%"></td>
									<td width="39%">Do "off" periods come on suddenly, within a few seconds?&nbsp;&nbsp;</td>
									<td width="30%"><select id="periodsComeonSudden"  name="periodsComeonSudden" class="input_field_ldropdown"  onChange="UPDRSClinicalDropMethod('periodsComeonSudden','periodsComeonSuddenScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="periodsComeonSuddenScore" name="periodsComeonSuddenScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">What proportion of the waking day is the patient "off" on average?&nbsp;&nbsp;</td>
									<td width="30%"><select id="patientWalking"  name="patientWalking" class="input_field_ldropdown"  onChange="UPDRSClinicalDropMethod('patientWalking','patientWalkingScore');">
										<option  value="">Select</option>
										<option  value="0">None</option>
										<option  value="1">1-25% of day</option>
										<option  value="2">26-50% of day</option>
										<option  value="3">51-75% of day</option>
										<option  value="4">76-100% of day</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="patientWalkingScore" name="patientWalkingScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsClinicalTotal"  name="updrsClinicalTotal"></td></tr>			
						
								<tr>
									<td width="37%">6. Complications of Therapy-Other Complications</td>
									<td width="39%">Does the patient have anorexia, nausea, or vomiting?&nbsp;&nbsp;</td>
									<td width="30%"><select id="anorexia"  name="anorexia" class="input_field_ldropdown"  onChange="UPDRSOtherClinicalDropMethod('anorexia','anorexiaScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="anorexiaScore" name="anorexiaScore"></td>
								</tr>
								<tr>
									<td width="37%"></td>
									<td width="39%">Any sleep disturbances, such as insomnia or hypersomnolence?&nbsp;&nbsp;</td>
									<td width="30%"><select id="insomnia"  name="insomnia" class="input_field_ldropdown"  onChange="UPDRSOtherClinicalDropMethod('insomnia','insomniaScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="insomniaScore" name="insomniaScore"></td>
								</tr>
							     <tr>
									<td width="37%"></td>
									<td width="39%">Does the patient have symptomatic orthostasis?&nbsp;&nbsp;</td>
									<td width="30%"><select id="orthostasis"  name="orthostasis" class="input_field_ldropdown"  onChange="UPDRSOtherClinicalDropMethod('orthostasis','orthostasisScore');">
										<option  value="">Select</option>
										<option  value="0">No</option>
										<option  value="1">Yes</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="orthostasisScore" name="orthostasisScore"></td>
								</tr>
								<tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsOtherclinicalTotal"  name="updrsOtherclinicalTotal"></td></tr>			
								<tr>
								    <td width="37%">7. Modified Hoehn And Yahr Staging</td>
									<td width="39%">Modified Hoehn And Yahr Staging</td>
									<td width="30%"><select id="hoehnAndYahrstaging"  name="hoehnAndYahrstaging" class="input_field_ldropdown"  onChange="UPDRSHoehnAndYahrDropMethod('hoehnAndYahrstaging','hoehnAndYahrstagingScore');">
										<option  value="">Select</option>
										<option  value="0">No signs of disease</option>
										<option  value="1">Unilateral disease</option>
										<option  value="1.5">Unilateral plus axial involvement</option>
										<option  value="2">Bilateral disease, without impairment of balance</option>
										<option  value="2.5">Mild bilateral disease, with recovery on pull test</option>
										<option  value="3">Mild to moderate bilateral disease; some postural instability;physically independent</option>
										<option  value="4">Severe disability; still able to walk or stand unassisted</option>
										<option  value="5">Wheelchair bound or bedridden unless aided</option>
									</td>
									<td width="20%"><input type="text"  readonly="true" id="hoehnAndYahrstagingScore" name="hoehnAndYahrstagingScore"></td>
								 </tr>
							     <tr><td></td><td></td><td align="right"><b>Total:</b></td><td><input type="text"  readonly="true" id="updrsHoehnandyahrTotal"  name="updrsHoehnandyahrTotal"></td></tr>		 
							</table>
					</tr>
				</table>
				<br><br>
			    	<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
						
						<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
						<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/>
							</td>
						</tr>
						<tr>
							<input type="hidden" name="epdType" id="epdType"/>
							<input type="hidden" name="physioId" id="physioId"/>
							<input type="hidden" name="signOff" id="signOff" />
							<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							<input type="hidden" name="generatedBy" id="generatedBy" />
							<input type="hidden" name="generatedDate1" id="generatedDate1" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />						
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>