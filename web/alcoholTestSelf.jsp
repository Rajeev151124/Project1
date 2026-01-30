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
<jsp:useBean id="alcoholTestSelfTblBean" class="com.cgsl.neura.bean.AlcoholTestSelfTbl" scope="page" />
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
						getAlcoholSelfTest();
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
			 var jqxhr = $.post("alcoholSelfAction.do?dispatch=saveAlcoholTestSelf&patientId="+patId+"&episodeId="+epdId, $( "#alcoholTestSelfForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'The Alcohol Use Disorders Identification Test: Self-Report Version', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getAlcoholSelfTest();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			//var flag = $("#alcoholTestSelfForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var alcoholTestSelfId=document.getElementById('alcoholTestSelfId').value;
			var jqxhr = $.post("alcoholSelfAction.do?dispatch=saveAlcoholTestSelf&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&alcoholTestSelfId="+alcoholTestSelfId, $( "#alcoholTestSelfForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#alcoholTestSelfForm')[0].reset();
					getAlcoholSelfTest();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getAlcoholSelfTest(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "alcoholSelfAction.do?dispatch=getAlcoholTestSelf&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.AlcoholTestSelfReport.length){
                      //alert(data.AlcoholTestSelfReport.length);
						$.each(data.AlcoholTestSelfReport, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("alcoholTestSelfId").value = data.alcoholTestSelfId;
								
								document.getElementById("drinkContainingAlcoholTask").value = data.drinkContainingAlcohol;
								document.getElementById("typicalDayDrinkingTask").value = data.typicalDayDrinking;
								document.getElementById("moreDrinksTask").value = data.moreDrinks;
								document.getElementById("stopDrinkingTask").value = data.stopDrinking;
								document.getElementById("expectedDrinkingTask").value = data.expectedDrinking;
								document.getElementById("firstDrinkMorningTask").value = data.firstDrinkMorning;
								document.getElementById("guiltAfterDrinkingTask").value = data.guiltAfterDrinking;
								document.getElementById("nightBeforeDrinkingTask").value = data.nightBeforeDrinking;
								document.getElementById("someoneInjuredDrinkingTask").value = data.someoneInjuredDrinking;
								document.getElementById("concernedAboutDrinkingTask").value = data.concernedAboutDrinking;
								
								
								document.getElementById("drinkContainingAlcohol").value = data.drinkContainingAlcohol;
								document.getElementById("typicalDayDrinking").value = data.typicalDayDrinking;
								document.getElementById("moreDrinks").value = data.moreDrinks;
								document.getElementById("stopDrinking").value = data.stopDrinking;
								document.getElementById("expectedDrinking").value = data.expectedDrinking;
								document.getElementById("firstDrinkMorning").value = data.firstDrinkMorning;	
								document.getElementById("guiltAfterDrinking").value = data.guiltAfterDrinking;
								document.getElementById("nightBeforeDrinking").value = data.nightBeforeDrinking;
								document.getElementById("someoneInjuredDrinking").value = data.someoneInjuredDrinking;
								document.getElementById("concernedAboutDrinking").value = data.concernedAboutDrinking;
								document.getElementById("total").value = data.total;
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
		function getScore(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0;
				if(document.getElementById("drinkContainingAlcoholTask").value!=""){
					s1	=	document.getElementById("drinkContainingAlcoholTask").value;
				}
				if(document.getElementById("typicalDayDrinkingTask").value!=""){
					s2	=	document.getElementById("typicalDayDrinkingTask").value;
				}
				if(document.getElementById("moreDrinksTask").value!=""){
					s3	=	document.getElementById("moreDrinksTask").value;
				}
				if(document.getElementById("stopDrinkingTask").value!=""){
					s4	=	document.getElementById("stopDrinkingTask").value;
				}
				if(document.getElementById("expectedDrinkingTask").value!=""){
					s5	=	document.getElementById("expectedDrinkingTask").value;
				}
				if(document.getElementById("firstDrinkMorningTask").value!=""){
					s6	=	document.getElementById("firstDrinkMorningTask").value;
				}
				if(document.getElementById("guiltAfterDrinkingTask").value!=""){
					s7	=	document.getElementById("guiltAfterDrinkingTask").value;
				}
				if(document.getElementById("nightBeforeDrinkingTask").value!=""){
					s8	=	document.getElementById("nightBeforeDrinkingTask").value;
				}
				if(document.getElementById("someoneInjuredDrinkingTask").value!=""){
					s9	=	document.getElementById("someoneInjuredDrinkingTask").value;
				}
				if(document.getElementById("concernedAboutDrinkingTask").value!=""){
					s10	=	document.getElementById("concernedAboutDrinkingTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("drinkContainingAlcoholTask").disabled = true;
			document.getElementById("typicalDayDrinkingTask").disabled = true;
			document.getElementById("moreDrinksTask").disabled = true;
			document.getElementById("stopDrinkingTask").disabled = true;
			document.getElementById("expectedDrinkingTask").disabled = true;
			document.getElementById("firstDrinkMorningTask").disabled = true;
			document.getElementById("guiltAfterDrinkingTask").disabled = true;
			document.getElementById("nightBeforeDrinkingTask").disabled = true;
			document.getElementById("someoneInjuredDrinkingTask").disabled = true;
			document.getElementById("concernedAboutDrinkingTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("drinkContainingAlcoholTask").readOnly = true;
			document.getElementById("typicalDayDrinkingTask").readOnly = true;
			document.getElementById("moreDrinksTask").readOnly = true;
			document.getElementById("stopDrinkingTask").readOnly = true;
			document.getElementById("expectedDrinkingTask").readOnly = true;
			document.getElementById("firstDrinkMorningTask").readOnly = true;	
			document.getElementById("guiltAfterDrinkingTask").readOnly = true;
			document.getElementById("nightBeforeDrinkingTask").readOnly = true;
			document.getElementById("someoneInjuredDrinkingTask").readOnly = true;
			document.getElementById("concernedAboutDrinkingTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('alcoholTestSelfPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="alcoholTestSelfForm" name="alcoholTestSelfForm" action="alcoholSelfAction.do" method="POST">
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
									<tr align="center"><b><h2><u>The Alcohol Use Disorders Identification Test: Self-Report Version</u><br></b></h2>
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
				<!--<div style="text-align: left;"><h3>Which of The following symptoms apply to you at this time?Please mark the appropriate box for each symptom <br>For symptoms that do not apply, please mark "none"<h3></div>
				<div style="text-align: left;"><h3>0= None,1=Mild,2=Moderate,3=Severe,4=Extremely severe </h3><div>-->
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Questions</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						<!--<tr bgcolor="orange"><td>Symptoms</td><td><td></td></td></tr>-->
							<td>1. How often do you have a drink containing alcohol?</td>
							<td>
								<select name="drinkContainingAlcoholTask" id="drinkContainingAlcoholTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'drinkContainingAlcohol','drinkContainingAlcohol1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Monthly or less</option>
									<option  value="2">2 to 4 times a month</option>
									<option  value="3">2 to 3 times a week</option>
									<option  value="4">4 or more times a week</option>
								</select>
							</td>
							<td>
								<input type="text" id="drinkContainingAlcohol" name="drinkContainingAlcohol" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2. How many drinks containing alcohol do you have on a typical day when you are drinking?</td>
							<td>
								<select name="typicalDayDrinkingTask" id="typicalDayDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'typicalDayDrinking','typicalDayDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">1 or 2</option>
									<option  value="1">3 or 4</option>
									<option  value="2">5 or 6</option>
									<option  value="3">7 to 9</option>
									<option  value="4">10 or more</option>
								</select>
							</td>
							<td>
								<input type="text" id="typicalDayDrinking" name="typicalDayDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3. How often do you have six or more drinks on one occasion?</td>
							<td>
								<select name="moreDrinksTask" id="moreDrinksTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'moreDrinks','moreDrinks1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="moreDrinks" name="moreDrinks" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4. How often during the last year have you found that you were not able to stop drinking once you had started?</td>
							<td>
								<select name="stopDrinkingTask" id="stopDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'stopDrinking','stopDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="stopDrinking" name="stopDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5. How often during the last year have you failed to do what was normally expected from you because of drinking?</td>
							<td>
								<select name="expectedDrinkingTask" id="expectedDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'expectedDrinking','expectedDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="expectedDrinking" name="expectedDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6. How often during the last year have you needed a first drink in the morning to get yourself going after a heavy drinking session?</td>
							<td>
								<select name="firstDrinkMorningTask" id="firstDrinkMorningTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'firstDrinkMorning','firstDrinkMorning1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="firstDrinkMorning" name="firstDrinkMorning" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						<td>7. How often during the last year have you had a feeling of guilt or remorse after drinking?</td>
							<td>
								<select name="guiltAfterDrinkingTask" id="guiltAfterDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'guiltAfterDrinking','guiltAfterDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="guiltAfterDrinking" name="guiltAfterDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8. How often during the last year have you been unable to remember what happened the night before because you had been drinking?</td>
							<td>
								<select name="nightBeforeDrinkingTask" id="nightBeforeDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'nightBeforeDrinking','nightBeforeDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">Never</option>
									<option  value="1">Less than monthly</option>
									<option  value="2">Monthly</option>
									<option  value="3">Weekly</option>
									<option  value="4">Daily or almost daily</option>
								</select>
							</td>
							<td>
								<input type="text" id="nightBeforeDrinking" name="nightBeforeDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9. Have you or someone else been injured as a result of your drinking?</td>
							<td>
								<select name="someoneInjuredDrinkingTask" id="someoneInjuredDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'someoneInjuredDrinking','someoneInjuredDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">No</option>
									<option  value="1"></option>
									<option  value="2">Yes but not in the last year</option>
									<option  value="3"></option>
									<option  value="4">Yes during the last year</option>
								</select>
							</td>
							<td>
								<input type="text" id="someoneInjuredDrinking" name="someoneInjuredDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10. Has a relative or friend or a doctor or another health worker been concerned about your drinking or suggested you cut down?</td>
							<td>
								<select name="concernedAboutDrinkingTask" id="concernedAboutDrinkingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'concernedAboutDrinking','concernedAboutDrinking1')">	
									<option  value="">Select</option>
									<option  value="0">No</option>
									<option  value="1"></option>
									<option  value="2">Yes but not in the last year</option>
									<option  value="3"></option>
									<option  value="4">Yes during the last year</option>
								</select>
							</td>
							<td>
								<input type="text" id="concernedAboutDrinking" name="concernedAboutDrinking" class="input_field_medium" readOnly />
							</td>
						</tr>
		
						<tr>
							<td></td>
							<td align="right">
								Total Score
							</td>
							<td>
								<input type="text" id="total" name="total" class="input_field_medium" readOnly />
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
								<input type="hidden" name="alcoholTestSelfId" id="alcoholTestSelfId"/> 
								<input type="hidden" name="drinkContainingAlcohol1" id="drinkContainingAlcohol1"/>
								<input type="hidden" name="typicalDayDrinking1" id="typicalDayDrinking1"/>
								<input type="hidden" name="moreDrinks1" id="moreDrinks1"/>
								<input type="hidden" name="stopDrinking1" id="stopDrinking1"/>
								<input type="hidden" name="expectedDrinking1" id="expectedDrinking1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="firstDrinkMorning1" id="firstDrinkMorning1"/>
								<input type="hidden" name="guiltAfterDrinking1" id="guiltAfterDrinking1"/>
								<input type="hidden" name="nightBeforeDrinking1" id="nightBeforeDrinking1"/>
								<input type="hidden" name="someoneInjuredDrinking1" id="someoneInjuredDrinking1"/>
								<input type="hidden" name="concernedAboutDrinking1" id="concernedAboutDrinking1"/>
								<!--<input type="hidden" name="alcoholTestSelfId" id="alcoholTestSelfId"/> -->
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
