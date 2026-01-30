<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MealPlanTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="hamiltonDepressionRatingTblBean" class="com.cgsl.neura.bean.HamiltonDepressionRatingTbl" scope="page" />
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
		 body{
			margin: 5mm 20mm 5mm 20mm;  
			/*width:880px;*/
			height: 100%;
		}
		
		 fieldset{border:none;font-weight:bold;}
			 td {font-size:10pt;font-family:tahoma;padding:3px;}
			 ul{
			 margin:0px;
			 padding:0px;
		 }
		 ul li{
		  padding:0px;
		  margin:0px;
		  list-style:none;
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
	</style>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		
		<script>
		<%	String patId=request.getParameter("patientId");
		String epdId=request.getParameter("episodeId");
			String signOff1 = "";
			String genBy1="";
			String empID=request.getParameter("empID");
				%>
				 $(document).ready(function () {
						
	

					
						document.getElementById('patientIdPP').innerHTML = '<%=request.getParameter("patientId")%>';
						document.getElementById('episodeId').innerHTML = '<%=request.getParameter("episodeId")%>';
						document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
						document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
						document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
						document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
						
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
						getLiebowitzSocialPhobia();
						var emrIDD = '<%=request.getParameter("emrID")%>';
						if(emrIDD=='one' ){
						document.getElementById('record').disabled=true;
						document.getElementById('signOffBtn').disabled=true;
						$('#record').hide();
						$('#signOffBtn').hide();
						disableAllFields();

						$('#preview').show();
			}
		  });
		function savePage(){
			//alert(document.getElementById('record').disabled=true);
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			 var jqxhr = $.post("liebowitzSocialPhobiaAction.do?dispatch=saveLiebowitzSocial&patientId="+patId+"&episodeId="+epdId, $( "#liebowitzSocialForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Liebowitz Social Phobia Symptom Scale', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getLiebowitzSocialPhobia();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			//var flag = $("#liebowitzSocialForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var liebowitzSocialId=document.getElementById('liebowitzSocialId').value;
			var jqxhr = $.post("liebowitzSocialPhobiaAction.do?dispatch=saveLiebowitzSocial&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&liebowitzSocialId="+liebowitzSocialId, $( "#liebowitzSocialForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#liebowitzSocialForm')[0].reset();
					getLiebowitzSocialPhobia();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getLiebowitzSocialPhobia(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "liebowitzSocialPhobiaAction.do?dispatch=getLiebowitzSocial&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.LiebowitzSocialPhobia.length){
                      
						$.each(data.LiebowitzSocialPhobia, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("liebowitzSocialId").value = data.liebowitzSocialId;
								
								document.getElementById("fearOneTask").value = data.fearOne;
								document.getElementById("avoidanceOneTask").value = data.avoidanceOne;
								document.getElementById("fearTwoTask").value = data.fearTwo;
								document.getElementById("avoidanceTwoTask").value = data.avoidanceTwo;
								document.getElementById("fearThreeTask").value = data.fearThree;
								document.getElementById("avoidanceThreeTask").value = data.avoidanceThree;
								document.getElementById("fearFourTask").value = data.fearFour;
								document.getElementById("avoidanceFourTask").value = data.avoidanceFour;
								document.getElementById("fearFiveTask").value = data.fearFive;
								document.getElementById("avoidanceFiveTask").value = data.avoidanceFive;
								document.getElementById("fearSixTask").value = data.fearSix;
								document.getElementById("avoidanceSixTask").value = data.avoidanceSix;
								document.getElementById("fearSevenTask").value = data.fearSeven;
								document.getElementById("avoidanceSevenTask").value = data.avoidanceSeven;
								document.getElementById("fearEightTask").value = data.fearEight;
								document.getElementById("avoidanceEightTask").value = data.avoidanceEight;
								document.getElementById("fearNineTask").value = data.fearNine;
								document.getElementById("avoidanceNineTask").value = data.avoidanceNine;
								document.getElementById("fearTenTask").value = data.fearTen;
								document.getElementById("avoidanceTenTask").value = data.avoidanceTen;
								document.getElementById("fearElevenTask").value = data.fearEleven;
								document.getElementById("avoidanceElevenTask").value = data.avoidanceEleven;
								document.getElementById("fearTwelveTask").value = data.fearTwelve;
								document.getElementById("avoidanceTwelveTask").value = data.avoidanceTwelve;
								document.getElementById("fearThirteenTask").value = data.fearThirteen;
								document.getElementById("avoidanceThirteenTask").value = data.avoidanceThirteen;
								document.getElementById("fearFourteenTask").value = data.fearFourteen;
								document.getElementById("avoidanceFourteenTask").value = data.avoidanceFourteen;
								document.getElementById("fearFfifteenTask").value = data.fearFfifteen;
								document.getElementById("avoidanceFifteenTask").value = data.avoidanceFifteen;
								document.getElementById("fearSixteenTask").value = data.fearSixteen;
								document.getElementById("avoidanceSixteenTask").value = data.avoidanceSixteen;
								document.getElementById("fearSeventeenTask").value = data.fearSeventeen;
								document.getElementById("avoidanceSeventeenTask").value = data.avoidanceSeventeen;
								document.getElementById("fearEighteenTask").value = data.fearEighteen;
								document.getElementById("avoidanceEighteenTask").value = data.avoidanceEighteen;
								document.getElementById("fearNineteenTask").value = data.fearNineteen;
								document.getElementById("avoidanceNineteenTask").value = data.avoidanceNineteen;
								document.getElementById("fearTwentyTask").value = data.fearTwenty;
								document.getElementById("avoidanceTwentyTask").value = data.avoidanceTwenty;
								document.getElementById("fearTwentyOneTask").value = data.fearTwentyOne;
								document.getElementById("avoidanceTwentyOneTask").value = data.avoidanceTwentyOne;
								document.getElementById("fearTwentyTwoTask").value = data.fearTwentyTwo;
								document.getElementById("avoidanceTwentyTwoTask").value = data.avoidanceTwentyTwo;
								document.getElementById("fearTwentyThreeTask").value = data.fearTwentyThree;
								document.getElementById("avoidanceTwentyThreeTask").value = data.avoidanceTwentyThree;
								document.getElementById("fearTwentyFourTask").value = data.fearTwentyFour;
								document.getElementById("avoidanceTwentyFourTask").value = data.avoidanceTwentyFour;
								
								document.getElementById("fearOne").value = data.fearOne;
								document.getElementById("avoidanceOne").value = data.avoidanceOne;
								document.getElementById("fearTwo").value = data.fearTwo;
								document.getElementById("avoidanceTwo").value = data.avoidanceTwo;
								document.getElementById("fearThree").value = data.fearThree;
								document.getElementById("avoidanceThree").value = data.avoidanceThree;	
								document.getElementById("fearFour").value = data.fearFour;
								document.getElementById("avoidanceFour").value = data.avoidanceFour;
								document.getElementById("fearFive").value = data.fearFive;
								document.getElementById("avoidanceFive").value = data.avoidanceFive;
								document.getElementById("fearSix").value = data.fearSix;
								document.getElementById("avoidanceSix").value = data.avoidanceSix;
								document.getElementById("fearSeven").value = data.fearSeven;
						        document.getElementById("avoidanceSeven").value = data.avoidanceSeven;
						        document.getElementById("fearEight").value = data.fearEight;
								document.getElementById("avoidanceEight").value = data.avoidanceEight;
								document.getElementById("fearNine").value = data.fearNine;
								document.getElementById("avoidanceNine").value = data.avoidanceNine;
								document.getElementById("fearTen").value = data.fearTen;
								document.getElementById("avoidanceTen").value = data.avoidanceTen;
								document.getElementById("fearEleven").value = data.fearEleven;
								document.getElementById("avoidanceEleven").value = data.avoidanceEleven;
								document.getElementById("fearTwelve").value = data.fearTwelve;
								
								document.getElementById("avoidanceTwelve").value = data.avoidanceTwelve;
								document.getElementById("fearThirteen").value = data.fearThirteen;
								document.getElementById("avoidanceThirteen").value = data.avoidanceThirteen;
								document.getElementById("fearFourteen").value = data.fearFourteen;
								document.getElementById("avoidanceFourteen").value = data.avoidanceFourteen;
								document.getElementById("fearFfifteen").value = data.fearFfifteen;	
								document.getElementById("avoidanceFifteen").value = data.avoidanceFifteen;
								document.getElementById("fearSixteen").value = data.fearSixteen;
								document.getElementById("avoidanceSixteen").value = data.avoidanceSixteen;
								document.getElementById("fearSeventeen").value = data.fearSeventeen;
								document.getElementById("avoidanceSeventeen").value = data.avoidanceSeventeen;
								document.getElementById("fearEighteen").value = data.fearEighteen;
								document.getElementById("avoidanceEighteen").value = data.avoidanceEighteen;
						        document.getElementById("fearNineteen").value = data.fearNineteen;
						        document.getElementById("avoidanceNineteen").value = data.avoidanceNineteen;
								document.getElementById("fearTwenty").value = data.fearTwenty;
								document.getElementById("avoidanceTwenty").value = data.avoidanceTwenty;
								document.getElementById("fearTwentyOne").value = data.fearTwentyOne;
								document.getElementById("avoidanceTwentyOne").value = data.avoidanceTwentyOne;
								document.getElementById("fearTwentyTwo").value = data.fearTwentyTwo;
								document.getElementById("avoidanceTwentyTwo").value = data.avoidanceTwentyTwo;
								document.getElementById("fearTwentyThree").value = data.fearTwentyThree;
								document.getElementById("avoidanceTwentyThree").value = data.avoidanceTwentyThree;
								document.getElementById("fearTwentyFour").value = data.fearTwentyFour;
								document.getElementById("avoidanceTwentyFour").value = data.avoidanceTwentyFour;
								document.getElementById("totalFear").value = data.totalFear;
								document.getElementById("totalAvoidance").value = data.totalAvoidance;
								document.getElementById("generatedBy").value=data.generatedBy;
								document.getElementById("generatedBy").innerHTML=data.generatedBy;
								document.getElementById("generatedDate").value = data.generatedDate;
									document.getElementById("generatedDate").innerHTML = data.generatedDate;
								//alert(data.signOff);
								if(data.signOff=="1"){
												//alert("afetr signoff 1"+" "+data.signOff);
									//alert("afetr signoff 1");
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
		/*getScore*/
		function getScoreFear(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0,s19=0,s20=0,s21=0,s22=0,s23=0,s24=0;
				if(document.getElementById("fearOneTask").value!=""){
					s1	=	document.getElementById("fearOneTask").value;
				}
				
				if(document.getElementById("fearTwoTask").value!=""){
					s2	=	document.getElementById("fearTwoTask").value;
				}
				
				if(document.getElementById("fearThreeTask").value!=""){
					s3	=	document.getElementById("fearThreeTask").value;
				}
				
				if(document.getElementById("fearFourTask").value!=""){
					s4	=	document.getElementById("fearFourTask").value;
				}
				
				if(document.getElementById("fearFiveTask").value!=""){
					s5	=	document.getElementById("fearFiveTask").value;
				}
				
				if(document.getElementById("fearSixTask").value!=""){
					s6	=	document.getElementById("fearSixTask").value;
				}
				
				if(document.getElementById("fearSevenTask").value!=""){
					s7	=	document.getElementById("fearSevenTask").value;
				}
				 
				 if(document.getElementById("fearEightTask").value!=""){
					s8	=	document.getElementById("fearEightTask").value;
				}
				if(document.getElementById("fearNineTask").value!=""){
					s9	=	document.getElementById("fearNineTask").value;
				}
					
					if(document.getElementById("fearTenTask").value!=""){
					s10	=	document.getElementById("fearTenTask").value;
				} 
				 
					if(document.getElementById("fearElevenTask").value!=""){
					s11	=	document.getElementById("fearElevenTask").value;
				}
					
					if(document.getElementById("fearTwelveTask").value!=""){
					s12	=	document.getElementById("fearTwelveTask").value;
				}
					
				if(document.getElementById("fearThirteenTask").value!=""){
					s13	=	document.getElementById("fearThirteenTask").value;
				}
				
				if(document.getElementById("fearFourteenTask").value!=""){
					s14	=	document.getElementById("fearFourteenTask").value;
				}
				
				if(document.getElementById("fearFfifteenTask").value!=""){
					s15	=	document.getElementById("fearFfifteenTask").value;
				}
				
				if(document.getElementById("fearSixteenTask").value!=""){
					s16	=	document.getElementById("fearSixteenTask").value;
				}
				
				if(document.getElementById("fearSeventeenTask").value!=""){
					s17	=	document.getElementById("fearSeventeenTask").value;
				}
				
				if(document.getElementById("fearEighteenTask").value!=""){
					s18	=	document.getElementById("fearEighteenTask").value;
				}
				
				if(document.getElementById("fearNineteenTask").value!=""){
					s19	=	document.getElementById("fearNineteenTask").value;
				}
				 
				 if(document.getElementById("fearTwentyTask").value!=""){
					s20	=	document.getElementById("fearTwentyTask").value;
				}
					
				if(document.getElementById("fearTwentyOneTask").value!=""){
					s21	=	document.getElementById("fearTwentyOneTask").value;
				}
					
				if(document.getElementById("fearTwentyTwoTask").value!=""){
					s22	=	document.getElementById("fearTwentyTwoTask").value;
				} 
				 
				if(document.getElementById("fearTwentyThreeTask").value!=""){
					s23	=	document.getElementById("fearTwentyThreeTask").value;
				}
					
				if(document.getElementById("fearTwentyFourTask").value!=""){
					s24	=	document.getElementById("fearTwentyFourTask").value;
				}
					
				document.getElementById("totalFear").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18)+parseInt(s19)+parseInt(s20)+parseInt(s21)+parseInt(s22)+parseInt(s23)+parseInt(s24);
				
			}
			function getScoreAvoidance(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0,s19=0,s20=0,s21=0,s22=0,s23=0,s24=0;
				
				if(document.getElementById("avoidanceOneTask").value!=""){
					s1	=	document.getElementById("avoidanceOneTask").value;
				}
				
				if(document.getElementById("avoidanceTwoTask").value!=""){
					s2	=	document.getElementById("avoidanceTwoTask").value;
				}
			
				if(document.getElementById("avoidanceThreeTask").value!=""){
					s3	=	document.getElementById("avoidanceThreeTask").value;
				}
				
				if(document.getElementById("avoidanceFourTask").value!=""){
					s4	=	document.getElementById("avoidanceFourTask").value;
				}
				
				if(document.getElementById("avoidanceFiveTask").value!=""){
					s5	=	document.getElementById("avoidanceFiveTask").value;
				}
				
				if(document.getElementById("avoidanceSixTask").value!=""){
					s6	=	document.getElementById("avoidanceSixTask").value;
				}
				
				 if(document.getElementById("avoidanceSevenTask").value!=""){
					s7	=	document.getElementById("avoidanceSevenTask").value;
				} 
				 
				if(document.getElementById("avoidanceEightTask").value!=""){
					s8	=	document.getElementById("avoidanceEightTask").value;
				}
					
				if(document.getElementById("avoidanceNineTask").value!=""){
					s9	=	document.getElementById("avoidanceNineTask").value;
				}
					
				 if(document.getElementById("avoidanceTenTask").value!=""){
					s10	=	document.getElementById("avoidanceTenTask").value;
				}
					
				if(document.getElementById("avoidanceElevenTask").value!=""){
					s11	=	document.getElementById("avoidanceElevenTask").value;
				}
					
				if(document.getElementById("avoidanceTwelveTask").value!=""){
					s12	=	document.getElementById("avoidanceTwelveTask").value;
				}
				
				if(document.getElementById("avoidanceThirteenTask").value!=""){
					s13	=	document.getElementById("avoidanceThirteenTask").value;
				}
				
				if(document.getElementById("avoidanceFourteenTask").value!=""){
					s14	=	document.getElementById("avoidanceFourteenTask").value;
				}
				
				if(document.getElementById("avoidanceFifteenTask").value!=""){
					s15	=	document.getElementById("avoidanceFifteenTask").value;
				}
				
				if(document.getElementById("avoidanceSixteenTask").value!=""){
					s16	=	document.getElementById("avoidanceSixteenTask").value;
				}
				
				if(document.getElementById("avoidanceSeventeenTask").value!=""){
					s17	=	document.getElementById("avoidanceSeventeenTask").value;
				}
				
				if(document.getElementById("avoidanceEighteenTask").value!=""){
					s18	=	document.getElementById("avoidanceEighteenTask").value;
				}
				
				 if(document.getElementById("avoidanceNineteenTask").value!=""){
					s19	=	document.getElementById("avoidanceNineteenTask").value;
				} 
				 
				if(document.getElementById("avoidanceTwentyTask").value!=""){
					s20	=	document.getElementById("avoidanceTwentyTask").value;
				}
					
				if(document.getElementById("avoidanceTwentyOneTask").value!=""){
					s21	=	document.getElementById("avoidanceTwentyOneTask").value;
				}
					
				if(document.getElementById("avoidanceTwentyTwoTask").value!=""){
					s22	=	document.getElementById("avoidanceTwentyTwoTask").value;
				}
					
				if(document.getElementById("avoidanceTwentyThreeTask").value!=""){
					s23	=	document.getElementById("avoidanceTwentyThreeTask").value;
				}
					
				if(document.getElementById("avoidanceTwentyFourTask").value!=""){
					s24	=	document.getElementById("avoidanceTwentyFourTask").value;
				}
				document.getElementById("totalAvoidance").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18)+parseInt(s19)+parseInt(s20)+parseInt(s21)+parseInt(s22)+parseInt(s23)+parseInt(s24);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("fearOneTask").disabled = true;
			document.getElementById("avoidanceOneTask").disabled = true;
			document.getElementById("fearTwoTask").disabled = true;
			document.getElementById("avoidanceTwoTask").disabled = true;
			document.getElementById("fearThreeTask").disabled = true;
			document.getElementById("avoidanceThreeTask").disabled = true;
			document.getElementById("fearFourTask").disabled = true;
			document.getElementById("avoidanceFourTask").disabled = true;
			document.getElementById("fearFiveTask").disabled = true;
			document.getElementById("avoidanceFiveTask").disabled = true;
			document.getElementById("fearSixTask").disabled = true;
			document.getElementById("avoidanceSixTask").disabled = true;
			document.getElementById("fearSevenTask").disabled = true;
			document.getElementById("avoidanceSevenTask").disabled = true;
			document.getElementById("fearEightTask").disabled = true;
			document.getElementById("avoidanceEightTask").disabled = true;
			document.getElementById("fearNineTask").disabled = true;
			document.getElementById("avoidanceNineTask").disabled = true;
			document.getElementById("fearTenTask").disabled = true;
			document.getElementById("avoidanceTenTask").disabled = true;
			document.getElementById("fearElevenTask").disabled = true;
			document.getElementById("avoidanceElevenTask").disabled = true;
			document.getElementById("fearTwelveTask").disabled = true;

			document.getElementById("avoidanceTwelveTask").disabled = true;
			document.getElementById("fearThirteenTask").disabled = true;
			document.getElementById("avoidanceThirteenTask").disabled = true;
			document.getElementById("fearFourteenTask").disabled = true;
			document.getElementById("avoidanceFourteenTask").disabled = true;
			document.getElementById("fearFfifteenTask").disabled = true;
			document.getElementById("avoidanceFifteenTask").disabled = true;
			document.getElementById("fearSixteenTask").disabled = true;
			document.getElementById("avoidanceSixteenTask").disabled = true;
			document.getElementById("fearSeventeenTask").disabled = true;
			document.getElementById("avoidanceSeventeenTask").disabled = true;
			document.getElementById("fearEighteenTask").disabled = true;
			document.getElementById("avoidanceEighteenTask").disabled = true;
			document.getElementById("fearNineteenTask").disabled = true;
			document.getElementById("avoidanceNineteenTask").disabled = true;
			document.getElementById("fearTwentyTask").disabled = true;
			document.getElementById("avoidanceTwentyTask").disabled = true;
			document.getElementById("fearTwentyOneTask").disabled = true;
			document.getElementById("avoidanceTwentyOneTask").disabled = true;
			document.getElementById("fearTwentyTwoTask").disabled = true;
			document.getElementById("avoidanceTwentyTwoTask").disabled = true;
			document.getElementById("fearTwentyThreeTask").disabled = true;
			document.getElementById("avoidanceTwentyThreeTask").disabled = true;
			document.getElementById("fearTwentyFourTask").disabled = true;
			document.getElementById("avoidanceTwentyFourTask").disabled = true;
			document.getElementById("totalFear").readOnly = true;
			document.getElementById("totalAvoidance").readOnly = true;
			
			document.getElementById("fearOneTask").readOnly = true;
			document.getElementById("avoidanceOneTask").readOnly = true;
			document.getElementById("fearTwoTask").readOnly = true;
			document.getElementById("avoidanceTwoTask").readOnly = true;
			document.getElementById("fearThreeTask").readOnly = true;
			document.getElementById("avoidanceThreeTask").readOnly = true;	
			document.getElementById("fearFourTask").readOnly = true;
			document.getElementById("avoidanceFourTask").readOnly = true;
			document.getElementById("fearFiveTask").readOnly = true;
			document.getElementById("avoidanceFiveTask").readOnly = true;
			document.getElementById("fearSixTask").readOnly = true;
			document.getElementById("avoidanceSixTask").readOnly = true;
			document.getElementById("fearSevenTask").readOnly = true;
	        document.getElementById("avoidanceSevenTask").readOnly = true;
	        document.getElementById("fearEightTask").readOnly = true;
			document.getElementById("avoidanceEightTask").readOnly = true;
			document.getElementById("fearNineTask").readOnly = true;
			document.getElementById("avoidanceNineTask").readOnly = true;
			document.getElementById("fearTenTask").readOnly = true;
			document.getElementById("avoidanceTenTask").readOnly = true;
			document.getElementById("fearElevenTask").readOnly = true;
			document.getElementById("avoidanceElevenTask").readOnly = true;
			document.getElementById("fearTwelveTask").readOnly = true;

			document.getElementById("avoidanceTwelveTask").readOnly = true;
			document.getElementById("fearThirteenTask").readOnly = true;
			document.getElementById("avoidanceThirteenTask").readOnly = true;
			document.getElementById("fearFourteenTask").readOnly = true;
			document.getElementById("avoidanceFourteenTask").readOnly = true;
			document.getElementById("fearFfifteenTask").readOnly = true;	
			document.getElementById("avoidanceFifteenTask").readOnly = true;
			document.getElementById("fearSixteenTask").readOnly = true;
			document.getElementById("avoidanceSixteenTask").readOnly = true;
			document.getElementById("fearSeventeenTask").readOnly = true;
			document.getElementById("avoidanceSeventeenTask").readOnly = true;
			document.getElementById("fearEighteenTask").readOnly = true;
			document.getElementById("avoidanceEighteenTask").readOnly = true;
			document.getElementById("fearNineteenTask").readOnly = true;
	        document.getElementById("avoidanceNineteenTask").readOnly = true;
	        document.getElementById("fearTwentyTask").readOnly = true;
			document.getElementById("avoidanceTwentyTask").readOnly = true;
			document.getElementById("fearTwentyOneTask").readOnly = true;
			document.getElementById("avoidanceTwentyOneTask").readOnly = true;
			document.getElementById("fearTwentyTwoTask").readOnly = true;
			document.getElementById("avoidanceTwentyTwoTask").readOnly = true;
			document.getElementById("fearTwentyThreeTask").readOnly = true;
			document.getElementById("avoidanceTwentyThreeTask").readOnly = true;
			document.getElementById("fearTwentyFourTask").readOnly = true;
			document.getElementById("avoidanceTwentyFourTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('liebowitzSocialPhobiaPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
					//window.print();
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
			 <form id="liebowitzSocialForm" name="liebowitzSocialForm" action="liebowitzSocialPhobiaAction.do" method="POST">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="30%"><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" align="left" style="width:100%;height: auto;" />
										<!-- <img src="images/neura_logo.png" height="auto" width="90px" align="left"  style="margin: 5px;"/>
										<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Crane Global Solutions Limited</div><div align="left" style="font-size: 12px;">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sanali Info Park, 8-2-120/113, Road No.2,<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Park View Enclave, Banjara Hills,<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Hyderabad, Telangana 500034<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contact No: 040 23555322.<br>
        </div> --></td></tr>
								</table>
								
								<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td><label id="patientIdPP">-</label></td>
										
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
					<tbody>
						<tr>
							<table width="100%">
									<tr align="center"><b><h2><u>Liebowitz Social Phobia Symptom Scale</u><br></b></h2>
									</tr>
							</table>
							<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
							</table>
						</tr>
					</tbody>
				</table>
				<div style="text-align: left;"><h3><b>Instructions:</b> Rate all items using the past week, including today, as the frame of reference. If any situation did not occur in the past week, rate according to how the patient says he/she would have reacted if confronted by the situation. Rate both the degree of fear or would have been experienced and the frequency with which the patient avoided or would have avoided the situation.<h3></div>
				<div style="text-align: left;"><h3><b>Fear or Anxiety</b> 1= None, 2=Mild, 3=Moderate, 4=Severe</h3><div>
				<div style="text-align: left;"><h3><b>Avoidance</b> 1= Never(0%), 2=Occasionally(1-33%), 3=Offen(34-67%), 4=Usually(68-100%)</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Fear or Anxiety</th>
							<th>Score</th>
							<th>Avoidance</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1. Using a telephone in public</td>
							<td>
								<select name="fearOneTask" id="fearOneTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearOne','fearOne1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearOne" name="fearOne" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceOneTask" id="avoidanceOneTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceOne','avoidanceOne1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceOne" name="avoidanceOne" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2. Participating in a small group activity</td>
							<td>
								<select name="fearTwoTask" id="fearTwoTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwo','fearTwo1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwo" name="fearTwo" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwoTask" id="avoidanceTwoTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwo','avoidanceTwo1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwo" name="avoidanceTwo" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3. Eating in public</td>
							<td>
								<select name="fearThreeTask" id="fearThreeTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearThree','fearThree1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearThree" name="fearThree" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceThreeTask" id="avoidanceThreeTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceThree','avoidanceThree1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceThree" name="avoidanceThree" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4. Drinking with others</td>
							<td>
								<select name="fearFourTask" id="fearFourTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearFour','fearFour1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearFour" name="fearFour" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceFourTask" id="avoidanceFourTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceFour','avoidanceFour1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceFour" name="avoidanceFour" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5. Talking to someone in authority</td>
							<td>
								<select name="fearFiveTask" id="fearFiveTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearFive','fearFive1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearFive" name="fearFive" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceFiveTask" id="avoidanceFiveTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceFive','avoidanceFive1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceFive" name="avoidanceFive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6. Acting, performing, or speaking in front of an audience</td>
							<td>
								<select name="fearSixTask" id="fearSixTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearSix','fearSix1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearSix" name="fearSix" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceSixTask" id="avoidanceSixTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceSix','avoidanceSix1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceSix" name="avoidanceSix" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7. Going to a party</td>
							<td>
								<select name="fearSevenTask" id="fearSevenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearSeven','fearSeven1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearSeven" name="fearSeven" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceSevenTask" id="avoidanceSevenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceSeven','avoidanceSeven1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceSeven" name="avoidanceSeven" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8. Working while being observed</td>
							<td>
								<select name="fearEightTask" id="fearEightTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearEight','fearEight1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearEight" name="fearEight" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceEightTask" id="avoidanceEightTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceEight','avoidanceEight1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceEight" name="avoidanceEight" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9. Writing while being observed</td>
							<td>
								<select name="fearNineTask" id="fearNineTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearNine','fearNine1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearNine" name="fearNine" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceNineTask" id="avoidanceNineTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceNine','avoidanceNine1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceNine" name="avoidanceNine" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10. Calling someone you don't know very well</td>
							<td>
								<select name="fearTenTask" id="fearTenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTen','fearTen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTen" name="fearTen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTenTask" id="avoidanceTenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTen','avoidanceTen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTen" name="avoidanceTen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td> 11. Talking face to face with someone you don't know very well</td>
							<td>
								<select name="fearElevenTask" id="fearElevenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearEleven','fearEleven1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearEleven" name="fearEleven" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceElevenTask" id="avoidanceElevenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceEleven','avoidanceEleven1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceEleven" name="avoidanceEleven" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12. Meeting strangers</td>
							<td>
								<select name="fearTwelveTask" id="fearTwelveTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwelve','fearTwelve1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwelve" name="fearTwelve" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwelveTask" id="avoidanceTwelveTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwelve','avoidanceTwelve1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwelve" name="avoidanceTwelve" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13. Urinating in a public bathroom</td>
							<td>
								<select name="fearThirteenTask" id="fearThirteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearThirteen','fearThirteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearThirteen" name="fearThirteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceThirteenTask" id="avoidanceThirteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceThirteen','avoidanceThirteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceThirteen" name="avoidanceThirteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>14. Entering a room when others are already seated</td>
							<td>
								<select name="fearFourteenTask" id="fearFourteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearFourteen','fearFourteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearFourteen" name="fearFourteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceFourteenTask" id="avoidanceFourteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceFourteen','avoidanceFourteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceFourteen" name="avoidanceFourteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>15. Being the center of attention</td>
							<td>
								<select name="fearFfifteenTask" id="fearFfifteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearFfifteen','fearFfifteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearFfifteen" name="fearFfifteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceFifteenTask" id="avoidanceFifteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceFifteen','avoidanceFifteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceFifteen" name="avoidanceFifteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>16. Speaking up at a meeting</td>
							<td>
								<select name="fearSixteenTask" id="fearSixteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearSixteen','fearSixteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearSixteen" name="fearSixteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceSixteenTask" id="avoidanceSixteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceSixteen','avoidanceSixteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceSixteen" name="avoidanceSixteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>17. Taking a test of your ability, skill, or knowledge</td>
							<td>
								<select name="fearSeventeenTask" id="fearSeventeenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearSeventeen','fearSeventeen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearSeventeen" name="fearSeventeen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceSeventeenTask" id="avoidanceSeventeenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceSeventeen','avoidanceSeventeen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceSeventeen" name="avoidanceSeventeen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>18. Expressing disagreement or disapproval to someone you don't know very well</td>
							<td>
								<select name="fearEighteenTask" id="fearEighteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearEighteen','fearEighteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearEighteen" name="fearEighteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceEighteenTask" id="avoidanceEighteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceEighteen','avoidanceEighteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceEighteen" name="avoidanceEighteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>19. Looking someone who you don't know very well straight in the eyes</td>
							<td>
								<select name="fearNineteenTask" id="fearNineteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearNineteen','fearNineteen1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearNineteen" name="fearNineteen" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceNineteenTask" id="avoidanceNineteenTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceNineteen','avoidanceNineteen1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceNineteen" name="avoidanceNineteen" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>20. Giving a prepared oral talk to a group</td>
							<td>
								<select name="fearTwentyTask" id="fearTwentyTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwenty','fearTwenty1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwenty" name="fearTwenty" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwentyTask" id="avoidanceTwentyTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwenty','avoidanceTwenty1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwenty" name="avoidanceTwenty" class="input_field_medium" readOnly />
							</td>
						</tr>
									
						<tr>
							<td>21. Trying to make someone's acquaintance for the purpose of a romantic/sexual relationship</td>
							<td>
								<select name="fearTwentyOneTask" id="fearTwentyOneTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwentyOne','fearTwentyOne1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwentyOne" name="fearTwentyOne" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwentyOneTask" id="avoidanceTwentyOneTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwentyOne','avoidanceTwentyOne1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
																
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwentyOne" name="avoidanceTwentyOne" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>22. Returning goods to a store for a refund</td>
							<td>
								<select name="fearTwentyTwoTask" id="fearTwentyTwoTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwentyTwo','fearTwentyTwo1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwentyTwo" name="fearTwentyTwo" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwentyTwoTask" id="avoidanceTwentyTwoTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwentyTwo','avoidanceTwentyTwo1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwentyTwo" name="avoidanceTwentyTwo" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>23. Giving a party</td>
							<td>
								<select name="fearTwentyThreeTask" id="fearTwentyThreeTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwentyThree','fearTwentyThree1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwentyThree" name="fearTwentyThree" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwentyThreeTask" id="avoidanceTwentyThreeTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwentyThree','avoidanceTwentyThree1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwentyThree" name="avoidanceTwentyThree" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>24. Resisting a high pressure sales person</td>
							<td>
								<select name="fearTwentyFourTask" id="fearTwentyFourTask" class="input_field_mdropdown validate[required]" onchange="getScoreFear(this.id,'fearTwentyFour','fearTwentyFour1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Mild</option>
									<option  value="3">Moderate</option>
									<option  value="4">Severe</option>
																
								</select>
							<td>
								<input type="text" id="fearTwentyFour" name="fearTwentyFour" class="input_field_medium" readOnly />
							</td>
							</td>
							<td>
								<select name="avoidanceTwentyFourTask" id="avoidanceTwentyFourTask" class="input_field_mdropdown validate[required]" onchange="getScoreAvoidance(this.id,'avoidanceTwentyFour','avoidanceTwentyFour1')">	
									<option  value="">Select</option>
									<option  value="1">Never(0%)</option>
									<option  value="2">Occasionally(1-33%)</option>
									<option  value="3">Offen(34-67%)</option>
									<option  value="4">Usually(68-100%)</option>
								</select>
							</td>
							<td>
								<input type="text" id="avoidanceTwentyFour" name="avoidanceTwentyFour" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td></td>
							<td align="left">
								Total Score
							</td>
							<td>
								<input type="text" id="totalFear" name="totalFear" class="input_field_medium" readOnly />
							</td>
						
						
							
							<td align="right">
								Total Score
							</td>
							<td>
								<input type="text" id="totalAvoidance" name="totalAvoidance" class="input_field_medium" readOnly />
							</td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/> 
							</td>
						</tr>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="liebowitzSocialId" id="liebowitzSocialId"/> 
								<input type="hidden" name="fearOne1" id="fearOne1"/>
								<input type="hidden" name="avoidanceOne1" id="avoidanceOne1"/>
								<input type="hidden" name="fearTwo1" id="fearTwo1"/>
								<input type="hidden" name="avoidanceTwo1" id="avoidanceTwo1"/>
								<input type="hidden" name="fearThree1" id="fearThree1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="avoidanceThree1" id="avoidanceThree1"/>
								<input type="hidden" name="fearFour1" id="fearFour1"/>
								<input type="hidden" name="avoidanceFour1" id="avoidanceFour1"/>
								<input type="hidden" name="fearFive1" id="fearFive1"/>
								<input type="hidden" name="avoidanceFive1" id="avoidanceFive1"/>
								<input type="hidden" name="fearSix1" id="fearSix1"/>
								<input type="hidden" name="avoidanceSix1" id="avoidanceSix1"/>
								<input type="hidden" name="fearSeven1" id="fearSeven1"/>
								<input type="hidden" name="avoidanceSeven1" id="avoidanceSeven1"/>
								<input type="hidden" name="fearEight1" id="fearEight1"/>
								<input type="hidden" name="avoidanceEight1" id="avoidanceEight1"/>
								<input type="hidden" name="fearNine1" id="fearNine1"/>
								<input type="hidden" name="avoidanceNine1" id="avoidanceNine1"/>
								<input type="hidden" name="fearTen1" id="fearTen1"/>
								<input type="hidden" name="avoidanceTen1" id="avoidanceTen1"/>
								<input type="hidden" name="fearEleven1" id="fearEleven1"/>
								<input type="hidden" name="avoidanceEleven1" id="avoidanceEleven1"/>
								<input type="hidden" name="fearTwelve1" id="fearTwelve1"/>
								<input type="hidden" name="avoidanceTwelve1" id="avoidanceTwelve1"/>
								<input type="hidden" name="fearThirteen1" id="fearThirteen1"/>
								<input type="hidden" name="avoidanceThirteen1" id="avoidanceThirteen1"/>
								<input type="hidden" name="fearFourteen1" id="fearFourteen1"/>
								<input type="hidden" name="avoidanceFourteen1" id="avoidanceFourteen1"/>
								<input type="hidden" name="fearFfifteen1" id="fearFfifteen1"/>
								<input type="hidden" name="avoidanceFifteen1" id="avoidanceFifteen1"/>
								<input type="hidden" name="fearSixteen1" id="fearSixteen1"/>
								<input type="hidden" name="avoidanceSixteen1" id="avoidanceSixteen1"/>
								<input type="hidden" name="fearSeventeen1" id="fearSeventeen1"/>
								<input type="hidden" name="avoidanceSeventeen1" id="avoidanceSeventeen1"/>
								<input type="hidden" name="fearEighteen1" id="fearEighteen1"/>
								<input type="hidden" name="avoidanceEighteen1" id="avoidanceEighteen1"/>
								<input type="hidden" name="fearNineteen1" id="fearNineteen1"/>
								<input type="hidden" name="avoidanceNineteen1" id="avoidanceNineteen1"/>
								<input type="hidden" name="fearTwenty1" id="fearTwenty1"/>
								<input type="hidden" name="avoidanceTwenty1" id="avoidanceTwenty1"/>
								<input type="hidden" name="fearTwentyOne1" id="fearTwentyOne1"/>
								<input type="hidden" name="avoidanceTwentyOne1" id="avoidanceTwentyOne1"/>
								<input type="hidden" name="fearTwentyTwo1" id="fearTwentyTwo1"/>
								<input type="hidden" name="avoidanceTwentyTwo1" id="avoidanceTwentyTwo1"/>
								<input type="hidden" name="fearTwentyThree1" id="fearTwentyThree1"/>
								<input type="hidden" name="avoidanceTwentyThree1" id="avoidanceTwentyThree1"/>
								<input type="hidden" name="fearTwentyFour1" id="fearTwentyFour1"/>
								<input type="hidden" name="avoidanceTwentyFour1" id="avoidanceTwentyFour1"/>
							   <input type="hidden" name="signOff" id="signOff" />
							  <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="genBy" id="generatedBy" />
							   <input type="hidden" name="generatedDateTime1" id="generatedDateTime1" />
							   <input type="hidden" name="empIDD" id="empIDD" />
							   <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>
