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
<jsp:useBean id="adultSelfReportTblBean" class="com.cgsl.neura.bean.AdultSelfReportTbl" scope="page" />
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
				getFolsteinMini();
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
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
		
			 var jqxhr = $.post("folsteinMiniMentalAction.do?dispatch=saveFolsteinMiniMental&patientId="+patId+"&episodeId="+epdId, $( "#folsteinMiniMentalForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Folstein Mini-Mental State Examination(MMSE)', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getFolsteinMini();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
		
	
		function signOffPage(){
			
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var miniMentalId=document.getElementById('miniMentalId').value;
			var jqxhr = $.post("folsteinMiniMentalAction.do?dispatch=saveFolsteinMiniMental&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&miniMentalId="+miniMentalId, $( "#folsteinMiniMentalForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#folsteinMiniMentalForm')[0].reset();
					getFolsteinMini();
					
					disableAllFields();
					
					$('#preview').show();
				}) 
			//}
		}
		function getFolsteinMini(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "folsteinMiniMentalAction.do?dispatch=getFolsteinMiniMental&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
//alert(data);
//alert(data.FolsteinMiniMental.length);

					if(data.FolsteinMiniMental.length){

						$.each(data.FolsteinMiniMental, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert(data.signOff);
								document.getElementById("miniMentalId").value = data.miniMentalId;
								document.getElementById("firstTask").value = data.firstTaskScore;
								document.getElementById("secondTask").value = data.secondTaskScore;
								document.getElementById("thirdTask").value = data.thirdTaskScore;
								document.getElementById("fourthTask").value = data.fourthTaskScore;
								document.getElementById("fifthTask").value = data.fifthTaskScore;
								document.getElementById("sixthTask").value = data.sixthTaskScore;
								document.getElementById("seventhTask").value = data.sevenTaskScore;
								document.getElementById("eigthTask").value = data.eightTaskScore;
								document.getElementById("ninthTask").value = data.nineTaskScore;
								document.getElementById("tenthTask").value = data.tenTaskScore;
								document.getElementById("elevenTask").value = data.elevenTaskScore;
								
								document.getElementById("firstTaskScore").value = data.firstTaskScore;
								document.getElementById("secondTaskScore").value = data.secondTaskScore;
								document.getElementById("thirdTaskScore").value = data.thirdTaskScore;
								document.getElementById("fourthTaskScore").value = data.fourthTaskScore;
								document.getElementById("fifthTaskScore").value = data.fifthTaskScore;
								document.getElementById("sixthTaskScore").value = data.sixthTaskScore;	
								document.getElementById("sevenTaskScore").value = data.sevenTaskScore;
								document.getElementById("eightTaskScore").value = data.eightTaskScore;
								document.getElementById("nineTaskScore").value = data.nineTaskScore;
								document.getElementById("tenTaskScore").value = data.tenTaskScore;
								document.getElementById("elevenTaskScore").value = data.elevenTaskScore;
								document.getElementById("total").value = data.total;
								document.getElementById("generatedBy").value=data.generatedBy;
								document.getElementById("generatedBy").innerHTML=data.generatedBy;
								document.getElementById("generatedDate").value = data.generatedDate;
									document.getElementById("generatedDate").innerHTML = data.generatedDate;
								//alert(data.signOff);
								if(data.signOff=="1"){
												//alert(data.signOff);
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0;
				if(document.getElementById("firstTask").value!=""){
					s1	=	document.getElementById("firstTask").value;
				}
				if(document.getElementById("secondTask").value!=""){
					s2	=	document.getElementById("secondTask").value;
				}
				if(document.getElementById("thirdTask").value!=""){
					s3	=	document.getElementById("thirdTask").value;
				}
				if(document.getElementById("fourthTask").value!=""){
					s4	=	document.getElementById("fourthTask").value;
				}
				if(document.getElementById("fifthTask").value!=""){
					s5	=	document.getElementById("fifthTask").value;
				}
				if(document.getElementById("sixthTask").value!=""){
					s6	=	document.getElementById("sixthTask").value;
				}
				if(document.getElementById("seventhTask").value!=""){
					s7	=	document.getElementById("seventhTask").value;
				}
				if(document.getElementById("eigthTask").value!=""){
					s8	=	document.getElementById("eigthTask").value;
				}
				if(document.getElementById("ninthTask").value!=""){
					s9	=	document.getElementById("ninthTask").value;
				}
				if(document.getElementById("tenthTask").value!=""){
					s10	=	document.getElementById("tenthTask").value;
				}
				if(document.getElementById("elevenTask").value!=""){
					s11	=	document.getElementById("elevenTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("firstTask").disabled = true;
			document.getElementById("secondTask").disabled = true;
			document.getElementById("thirdTask").disabled = true;
			document.getElementById("fourthTask").disabled = true;
			document.getElementById("fifthTask").disabled = true;
			document.getElementById("sixthTask").disabled = true;
			document.getElementById("seventhTask").disabled = true;
			document.getElementById("eigthTask").disabled = true;
			document.getElementById("ninthTask").disabled = true;
			document.getElementById("tenthTask").disabled = true;
			document.getElementById("elevenTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("firstTask").readOnly = true;
			document.getElementById("secondTask").readOnly = true;
			document.getElementById("thirdTask").readOnly = true;
			document.getElementById("fourthTask").readOnly = true;
			document.getElementById("fifthTask").readOnly = true;
			document.getElementById("sixthTask").readOnly = true;	
			document.getElementById("seventhTask").readOnly = true;
			document.getElementById("eigthTask").readOnly = true;
			document.getElementById("ninthTask").readOnly = true;
			document.getElementById("tenthTask").readOnly = true;
			document.getElementById("elevenTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('folsteinMiniMentalPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="folsteinMiniMentalForm" name="folsteinMiniMentalForm" action="folsteinMiniMentalAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Folstein Mini-Mental State Examination(MMSE)</u><br></b></h2>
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
				<div style="text-align: left;"><h3>Ask the following Questions to the patient and score accordingly. For questions 6,7,8,9 and 11 patients with significantly impaired eyesight or deafness should be scored E or D.<h3></div>
				<div style="text-align: left;"><h3><u>Scoring</u><p>For a person with 7 years schooling, good eyesight and hearing, a score of less than 24/30 is highly suggestive of dementia or delirium, Where illiteracy or eyesight is relevant the score is expressed as x/30-y (Where y is the number of disqualified questions and x the number of correct answers).</p><h3></div>
			
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						
							<td>1.&nbsp a) What is today's date?<br>
							      &nbsp &nbsp b)What is the month? <br>
								  &nbsp &nbsp c)What is the year? <br>
								  &nbsp &nbsp d)What is the day of the week today?<br>
								  &nbsp &nbsp e)What season is it?							
							</td>
							<td>
								<select name="firstTask" id="firstTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'firstTaskScore','first')">	
									<option  value="">Select</option>
									<option  value="4">5</option>
									<option  value="4">4</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="firstTaskScore" name="firstTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.&nbsp a) In which country are we?<br>
							      &nbsp &nbsp b)In which province are we? <br>
								  &nbsp &nbsp c)in which town or city are we? <br>
								  &nbsp &nbsp d)In which hospital are we?<br>
								  &nbsp &nbsp e)In which floor/clinic/ward are we?						
							</td>
							<td>
								<select name="secondTask" id="secondTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'secondTaskScore','second')">	
									<option  value="">Select</option>
									<option  value="4">5</option>
									<option  value="4">4</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="secondTaskScore" name="secondTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.Ask if you may test his/her memory. Then say "ball", "flag", "tree" clearly and slowly, about 1 second for each. After you have said all 3 words, ask him/her to repeat them - the first repetition determines the score (0-3): </td>
							<td>
								<select name="thirdTask" id="thirdTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'thirdTaskScore','third')">	
									<option  value="">Select</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="thirdTaskScore" name="thirdTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.Ask the individual to begin with 100 and count backwards by 7. Stop after 5 subtractions.Score the correct subtractions.<br>Ask the individual to spell the word "WORLD" backwards. The score is the number of letters in correct position. </td>
							<td>
								<select name="fourthTask" id="fourthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fourthTaskScore','fourth')">	
									<option  value="">Select</option>
									<option  value="4">5</option>
									<option  value="4">4</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="fourthTaskScore" name="fourthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.Ask the individual to recall the 3 words you previously asked him/her to remember (as in question 3). Score one point for each correct answer</td>
							<td>
								<select name="fifthTask" id="fifthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fifthTaskScore','fifth')">	
									<option  value="">Select</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="fifthTaskScore" name="fifthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.Show the individual a wrist watch and ask him/her what it is. Repeat for pencil. </td>
							<td>
								<select name="sixthTask" id="sixthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sixthTaskScore','sixth')">	
									<option  value="">Select</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="sixthTaskScore" name="sixthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>	
							<td>7.Tell patient "I am going to say something once and then I want you to repeat it".Then say "No if, ands, or buts" </td>
							<td>
								<select name="seventhTask" id="seventhTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sevenTaskScore','seventh')">	
									<option  value="">Select</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="sevenTaskScore" name="sevenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.Ask patient to folllow this three-stage command "Take the paper in your hand, fold it in half, and put it on the floor".</td>
							<td>
								<select name="eigthTask" id="eigthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'eightTaskScore','eigth')">	
									<option  value="">Select</option>
									<option  value="3">3</option>
									<option  value="2">2</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="eightTaskScore" name="eightTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.Hold up the card reading: "Close your eyes" so the individual can see it clearly. Ask him/her to read it and do what it says. Score correctly only if the individual actually closes his/her eyes. </td>                                               
							<td>
								<select name="ninthTask" id="ninthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'nineTaskScore','ninth')">	
									<option  value="">Select</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="nineTaskScore" name="nineTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.Give the individual a piece of paper and ask him/her to write a sentence. It is to be written spontaneously. It must contain a subject and verb and be sensible.</td>
							<td>
								<select name="tenthTask" id="tenthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tenTaskScore','tenth')">	
									<option  value="">Select</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="tenTaskScore" name="tenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>11. Give the individual a piece of paper and ask him/her to copy a design of two intersecting shapes.One point is awarded for correctly copying the shapes. All angles on both figures must be present, and the figures must have one overlapping angle. </td>
							<td>
								<select name="elevenTask" id="elevenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'elevenTaskScore','eleven')">	
									<option  value="">Select</option>
									<option  value="1">1</option>
									<option  value="0">0</option>
								</select>
							</td>
							<td>
								<input type="text" id="elevenTaskScore" name="elevenTaskScore" class="input_field_medium" readOnly />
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
								<input type="hidden" name="first" id="first"/>
								<input type="hidden" name="second" id="second"/>
								<input type="hidden" name="third" id="third"/>
								<input type="hidden" name="fourth" id="fourth"/>
								<input type="hidden" name="fifth" id="fifth"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="sixth" id="sixth"/>
								<input type="hidden" name="seventh" id="seventh"/>
								<input type="hidden" name="eigth" id="eigth"/>
								<input type="hidden" name="ninth" id="ninth"/>
								<input type="hidden" name="tenth" id="tenth"/>
								<input type="hidden" name="eleven" id="eleven"/>
								<input type="hidden" name="miniMentalId" id="miniMentalId"/>
							   <input type="hidden" name="signOff" id="signOff" />
							  <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="genBy" id="generatedBy" />
							   <input type="hidden" name="generatedDateTime1" id="generatedDateTime1" />
							   <input type="hidden" name="empIDD" id="empIDD" />
							  <!-- <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' /> -->
							</th>
						</tr>
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>.
