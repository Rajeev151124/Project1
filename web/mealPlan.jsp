<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MealPlanTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="mealForm" class="com.cgsl.neura.bean.MealPlanTbl" scope="page" />
<html>
	<head>
		<style>
		 body{
			margin: 5mm 20mm 5mm 20mm;  
			width:880px;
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
				getMealNoteWhileLoad();
			});
		function savePage(){
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			 var jqxhr = $.post("clinicalMealPlanAction.do?dispatch=saveMealPlanForPrint&patientId="+patId+"&episodeId="+epdId, $( "#clinicalMealForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Meal Plan', 
						message:  responseText, 
						timeout:   3000 
					});
					getMealNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		function signOffPage(){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var disId=document.getElementById('mealPlanId').value;
			var jqxhr = $.post("clinicalMealPlanAction.do?dispatch=saveMealPlanForPrint&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&mealPlanId="+disId, $( "#clinicalMealForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#clinicalMealForm')[0].reset();
					getMealNoteWhileLoad();
					alert("Meal Note Saved successfully");
					disableAllFields();
					$('#preview').show();
				}) 
		}
		function getMealNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "clinicalMealPlanAction.do?dispatch=getMealNote&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.mealPlanNote.length){
						$.each(data.mealPlanNote, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("mealPlanId").value = data.mealPlanId;
								document.getElementById("dietPresc").value = data.dietPresc;
								document.getElementById("mrngCoffee").value = data.mrngCoffee;
								document.getElementById("idly").value = data.idly;
								document.getElementById("upma").value = data.upma;
								document.getElementById("curry").value = data.curry;
								document.getElementById("soup").value = data.soup;
								document.getElementById("biscuits").value = data.biscuits;
								document.getElementById("cupRice").value = data.cupRice;
								document.getElementById("ricePhulka").value = data.ricePhulka;
								document.getElementById("rice").value = data.rice;
								document.getElementById("phulka").value = data.phulka;
								document.getElementById("dal").value = data.dal;
								document.getElementById("vegetables").value = data.vegetables;
								document.getElementById("curd").value = data.curd;
								document.getElementById("salad").value = data.salad;
								document.getElementById("fruits").value = data.fruits;
								document.getElementById("chicken").value = data.chicken;
								document.getElementById("egg").value = data.egg;
								document.getElementById("evngCoffee").value = data.evngCoffee;
								document.getElementById("evngFruit").value = data.evngFruit;
								document.getElementById("cupSprouts").value = data.cupSprouts;
								document.getElementById("bedTimeMilk").value = data.bedTimeMilk;
								
								document.getElementById("note").value = data.note;
								document.getElementById("sugar").value = data.sugar;
								document.getElementById("oil").value = data.oil;
								document.getElementById("fluid").value = data.fluid;
								document.getElementById("salt").value = data.salt;
								document.getElementById("supplement").value = data.supplement;
								
								document.getElementById("signOff").value = data.signOff;
								document.getElementById("generatedBy").value = data.genBy;
								document.getElementById("generatedDate1").value = data.genDate;
								genBy1 = document.getElementById("generatedBy").value;
								document.getElementById("geneBy").innerHTML = genBy1;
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
			document.getElementById("dietPresc").readOnly = true;
			document.getElementById("mrngCoffee").readOnly = true;
			document.getElementById("idly").readOnly = true;
			document.getElementById("upma").readOnly = true;
			document.getElementById("curry").readOnly = true;
			document.getElementById("soup").readOnly = true;
			document.getElementById("biscuits").readOnly = true;
			document.getElementById("cupRice").readOnly = true;
			document.getElementById("ricePhulka").readOnly = true;
			document.getElementById("rice").readOnly = true;
			document.getElementById("phulka").readOnly = true;
			document.getElementById("dal").readOnly = true;
			document.getElementById("vegetables").readOnly = true;
			document.getElementById("curd").readOnly = true;
			document.getElementById("salad").readOnly = true;
			document.getElementById("fruits").readOnly = true;
			document.getElementById("chicken").readOnly = true;
			document.getElementById("egg").readOnly = true;
			document.getElementById("evngCoffee").readOnly = true;
			document.getElementById("evngFruit").readOnly = true;
			document.getElementById("cupSprouts").readOnly = true;	
			document.getElementById("bedTimeMilk").readOnly = true;
			document.getElementById("note").readOnly = true;
			document.getElementById("sugar").readOnly = true;
			document.getElementById("oil").readOnly = true;
			document.getElementById("fluid").readOnly = true;
			document.getElementById("salt").readOnly = true;
			document.getElementById("supplement").readOnly = true;
	
		}
		function openPrintPage(){
	
			window.print();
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
			 <form id="clinicalMealForm" name="clinicalMealForm" method="POST">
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
								
								<table style="border:1px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>UH ID</b></td>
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
									<tr align="center"><b><h3>DEPARTMENT OF DIETETICS AND NUTRITION<br><u>MEAL PLAN</u></b></h3>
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
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 12px;">
						<tr align="left">
							<td>Diet Prescription:<input type="text" id="dietPresc" name="dietPresc" size="118" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="100"><br>
							</td>
						</tr>
						<tr>
							<td><input type="text" size="118" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="100">
							</td>
							
						</tr>
				</table>
				<br>
				<table width="100%" border="1" cellspacing="0" cellpadding="0" style="font-size: 12px;">
						<tr>
							<td style="padding:0 15px 0 15px;">EARLY MORNING <br> BEFORE BREAKFAST</td>
							<td style="padding:0 15px 0 15px;"><input type="text" id="mrngCoffee" name="mrngCoffee" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup skim milk for coffee/tea <br> 200 - 250ML MILK (FOR MEDICATION)</td>
						</tr>
					   <tr>
						   <td style="padding:0 15px 0 15px;">BREATFAST <br></td>
						   <td style="padding:0 15px 0 15px;"><input type="text" id="idly" name="idly" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">idlis/dosas/phulkas/bread - whole wheat <br>
						       Or <input type="text" size="2" id="upma" name="upma" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup upma/poha/cereal viz cornflakes / porridge viz. oats <br>
							   <input type="text" size="2" id="curry" name="curry" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup vegetable curry or chutney (as instructed)
						   </td>
					   </tr>
					    <tr>
						   <td style="padding:0 15px 0 15px;">MID MORNING</td>
						   <td style="padding:0 15px 0 15px;"><input type="text" id="soup" name="soup" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">
						           cup soup - vegetable Or salad Or fruit (as instructed)Or <input type="text" id="biscuits" name="biscuits" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">biscuits viz. Marie</td>
					   </tr>
					    <tr>
						   <td style="padding:0 15px 0 15px;">LUNCH</td>
						   <td style="padding:0 15px 0 15px;"><input type="text" id="cupRice" name="cupRice" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup rice (cooked) + 
								<input type="text" id="ricePhulka" name="ricePhulka" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">phulkas Or 
								<input type="text" id="rice" name="rice" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup rice (cooked) Or 
								<input type="text" id="phulka" name="phulka" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">phulkas <br>
								<input type="text" id="dal" name="dal" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup dal (cooked) <br>
								<input type="text" id="vegetables" name="vegetables" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup vegetables (1 - 2 types) <br>
								<input type="text" id="curd" name="curd" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup curd fresly set <br>
								<input type="text" id="salad" name="salad" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup salad as instructed <br>
								<input type="text" id="fruits" name="fruits" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup fruit as instructed <br>
						Non Veg <input type="text" id="chicken" name="chicken" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">grams chicken (no skin) /lean meat/ fish Or 
								<input type="text" id="egg" name="egg" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">egg
						   </td>
					   </tr>
					   <tr>
						   <td style="padding:0 15px 0 15px;">EVENING</td>
						   <td style="padding:0 15px 0 15px;"><input type="text" id="evngCoffee" name="evngCoffee" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup skim milk for coffe / tea <br>
						   biscuits viz Marie Or <input type="text" id="evngFruit" name="evngFruit" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup fruit as instructed Or
												<input type="text" id="cupSprouts" name="cupSprouts" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup sprouts (cooked)
						   </td>
					   </tr>
					    <tr>
						   <td style="padding:0 15px 0 15px;">BEFORE DINNER</td>
						   <td style="padding:0 15px 0 15px;">200 - 250ML MILK (FOR MEDICATION)</td>
					   </tr>
					    <tr>
						   <td style="padding:0 15px 0 15px;">DINNER</td>
						   <td style="padding:0 15px 0 15px;">Same as lunch</td>
					   </tr>
					    <tr>
						   <td style="padding:0 15px 0 15px;">BED TIME(OPTIONAL)</td>
						   <td style="padding:0 15px 0 15px;"><input type="text" id="bedTimeMilk" name="bedTimeMilk"  size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">cup skim milk</td>
					   </tr>
								
				</table>
		
				<table>
						<tr>
							<td align="left"><b>Note:</b><textarea cols="100" id="note" name="note" rows="2" style=" border: none;overflow:hidden" maxlength="1000" ></textarea> </td>
							<td></td>
					    </tr>
				</table>
				<br>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
						
						<tr>
							<td><b>Standard measures :</b>&nbsp;&nbsp;1 cup/glass/bowl = 200 g/ml; 1 tsp = 5 g/ml</td>
						</tr>
						<tr>
							<td align="left"><b>Allowance per day :</b>&nbsp; Sugar<input type="text" id="sugar" name="sugar" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">tsp;
							Oil<input type="text" id="oil" name="oil" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">tsp;
							Fluid<input type="text" id="fluid" name="fluid" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">litre<br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							Salt<input type="text" id="salt" name="salt" size="2" style="border-right:0px;border-left:0px;border-top:0px;border-bottom: 1px solid black;" maxlength="5">tsp  (1 tsp of salt has 2 grams of Sodium i.e Na)</td>
					    </tr>
						<tr>
							<td align="left"><b>Supplement:</b><textarea id="supplement" name="supplement" cols="100" rows="4" style=" border: none;overflow:hidden" maxlength="1000" ></textarea> </td>
							<td></td>
					    </tr>
						<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
						<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" class="no-print" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" class="no-print" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" class="no-print" onClick="openPrintPage()" style="display:none"/>
							</td>
						</tr>
						
						<tr>
							<input type="hidden" name="mealPlanId" id="mealPlanId"/>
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
		<style>
			@media print {
			.no-print {
				display: none !important;
			}
		}
		.print:last-child {
			page-break-after: avoid;
		}
		@media print {
		.page {
			width: 21cm;
			height: calc(29.7cm - 1px); /* Adjust for any border or margin */
			page-break-before: always;
		}
		}
		@media print {
			html, body {
				height: 99%;
			}
		}
		</style>
		
	</body>
</html>