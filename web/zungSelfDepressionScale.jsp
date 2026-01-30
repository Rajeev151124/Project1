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
			String genDate="";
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
				if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc' ){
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
				getHamiltonAnxietyNoteWhileLoad();
				var emrIDD = '<%=request.getParameter("emrID")%>';
				if(emrIDD=='one' ){
					document.getElementById('record').disabled=true;
					document.getElementById('signOffBtn').disabled=true;
					$('#record').hide();
					$('#signOffBtn').hide();
					disableAllFields();

					$('#preview').show();
				getHamiltonAnxietyNoteWhileLoad();
			}	
			});
		function savePage(){
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
		//	alert("Aravind before save page()");
			 var jqxhr = $.post("clinicalZungDepressionAction.do?dispatch=saveZungDepression&patientId="+patId+"&episodeId="+epdId, $( "#clinicalZungDepressionForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Zung Depression Plan', 
						message:  responseText, 
						timeout:   3000 
					});
					//alert("Aravind");
					getHamiltonAnxietyNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		function signOffPage(){
			//var flag = $("#clinicalZungDepressionForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var disId=document.getElementById('zungDepressionId').value;
			var jqxhr = $.post("clinicalZungDepressionAction.do?dispatch=saveZungDepression&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&zungDepressionId="+disId, $( "#clinicalZungDepressionForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#clinicalZungDepressionForm')[0].reset();
					getHamiltonAnxietyNoteWhileLoad();
					//alert("Aravind signOffPage()");
					disableAllFields();
					//alert("Aravind signOffPage() before print button");
					$('#preview').show();
				}) 
			//}
		}
		function getHamiltonAnxietyNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "clinicalZungDepressionAction.do?dispatch=getZungDepressionNote&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.ZungDepressionNote.length){
						$.each(data.ZungDepressionNote, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("zungDepressionId").value = data.zungDepressionId;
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
								document.getElementById("tweleTask").value = data.tweleTaskScore;
								document.getElementById("thirteenTask").value = data.thirteenTaskScore;
								document.getElementById("fourteenTask").value = data.fourteenTaskScore;
								document.getElementById("fifteenTask").value = data.fifteenTaskScore;
								document.getElementById("sixteenTask").value = data.sixteenTaskScore;
								document.getElementById("seventeenTask").value = data.seventeenTaskScore;
								document.getElementById("eighteenTask").value = data.eighteenTaskScore;
								document.getElementById("ninteenTask").value = data.nineteenTaskScore;
								document.getElementById("twentyTask").value = data.twentyTaskScore;
								
								document.getElementById("firstTaskScore").value = data.firstTaskScore;
								document.getElementById("secondTaskScore").value = data.secondTaskScore;
								document.getElementById("thirdTaskScore").value = data.thirdTaskScore;
								document.getElementById("fourthTaskScore").value = data.fourthTaskScore;
								document.getElementById("fifthTaskScore").value = data.fifthTaskScore;
								document.getElementById("sixthTaskScore").value = data.sixthTaskScore;	
								document.getElementById("seventhTaskScore").value = data.sevenTaskScore;
								document.getElementById("eigthTaskScore").value = data.eightTaskScore;
								document.getElementById("ninthTaskScore").value = data.nineTaskScore;
								document.getElementById("tenthTaskScore").value = data.tenTaskScore;
								document.getElementById("elevenTaskScore").value = data.elevenTaskScore;
								document.getElementById("tweleTaskScore").value = data.tweleTaskScore;
								document.getElementById("thirteenTaskScore").value = data.thirteenTaskScore;
						        document.getElementById("fourteenTaskScore").value = data.fourteenTaskScore;
						        document.getElementById("fifteenTaskScore").value = data.fifteenTaskScore;
								document.getElementById("sixteenTaskScore").value = data.sixteenTaskScore;
								document.getElementById("seventeenTaskScore").value = data.seventeenTaskScore;
								document.getElementById("eighteenTaskScore").value = data.eighteenTaskScore;
								document.getElementById("ninteenTaskScore").value = data.nineteenTaskScore;
								document.getElementById("twentyTaskScore").value = data.twentyTaskScore;	
								document.getElementById("totalScore").value = data.totalScore;
								//document.getElementById("generatedBy").value = data.genetaredBy;  generatedBy  generatedDate
								//alert("date "+document.getElementById("generatedBy").value );
								document.getElementById("generatedBy").value=data.generatedBy;
								genBy1 = document.getElementById("generatedBy").value;
									document.getElementById("geneBy").innerHTML = genBy1;
								document.getElementById("generatedDate1").value = data.generatedDate;
								genDate=document.getElementById("generatedDate1").value
								document.getElementById("generatedDate").value = genDate;
								//Aravind
								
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
		/*getScore*/
		function getScore(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0,s19=0,s20=0;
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
				if(document.getElementById("tweleTask").value!=""){
					s12	=	document.getElementById("tweleTask").value;
				}
				if(document.getElementById("thirteenTask").value!=""){
					s13	=	document.getElementById("thirteenTask").value;
				}
				 if(document.getElementById("fourteenTask").value!=""){
					s14	=	document.getElementById("fourteenTask").value;
				} 
				 if(document.getElementById("fifteenTask").value!=""){
						s15	=	document.getElementById("fifteenTask").value;
					}
					if(document.getElementById("sixteenTask").value!=""){
						s16	=	document.getElementById("sixteenTask").value;
					}
					if(document.getElementById("seventeenTask").value!=""){
						s17	=	document.getElementById("seventeenTask").value;
					}
					if(document.getElementById("eighteenTask").value!=""){
						s18	=	document.getElementById("eighteenTask").value;
					}
					if(document.getElementById("ninteenTask").value!=""){
						s19	=	document.getElementById("ninteenTask").value;
					}
					if(document.getElementById("twentyTask").value!=""){
						s20	=	document.getElementById("twentyTask").value;
					}
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18)+parseInt(s19)+parseInt(s20);
				
			}
		function disableAllFields(){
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
			document.getElementById("tweleTask").disabled = true;
			document.getElementById("thirteenTask").disabled = true;
			document.getElementById("fourteenTask").disabled = true;
			document.getElementById("fifteenTask").disabled = true;
			document.getElementById("sixteenTask").disabled = true;
			document.getElementById("seventeenTask").disabled = true;
			document.getElementById("eighteenTask").disabled = true;
			document.getElementById("ninteenTask").disabled = true;
			document.getElementById("twentyTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			document.getElementById("firstTaskScore").readOnly = true;
			document.getElementById("secondTaskScore").readOnly = true;
			document.getElementById("thirdTaskScore").readOnly = true;
			document.getElementById("fourthTaskScore").readOnly = true;
			document.getElementById("fifthTaskScore").readOnly = true;
			document.getElementById("sixthTaskScore").readOnly = true;	
			document.getElementById("seventhTaskScore").readOnly = true;
			document.getElementById("eigthTaskScore").readOnly = true;
			document.getElementById("ninthTaskScore").readOnly = true;
			document.getElementById("tenthTaskScore").readOnly = true;
			document.getElementById("elevenTaskScore").readOnly = true;
			document.getElementById("tweleTaskScore").readOnly = true;
			document.getElementById("thirteenTaskScore").readOnly = true;
	        document.getElementById("fourteenTaskScore").readOnly = true;
	        document.getElementById("fifteenTaskScore").readOnly = true;
			document.getElementById("sixteenTaskScore").readOnly = true;
			document.getElementById("seventeenTaskScore").readOnly = true;
			document.getElementById("eighteenTaskScore").readOnly = true;
			document.getElementById("ninteenTaskScore").readOnly = true;
			document.getElementById("twentyTaskScore").readOnly = true;	
			$('#preview').show()
		}
		function openPrintPage(){
			window.open('zungSelfDepressionScalePrint.jsp','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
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
			 <form id="clinicalZungDepressionForm" name="clinicalZungDepressionForm" method="POST">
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
									<tr align="center"><b><h2><u>ZUNG SELF RATING DEPRESSION SCALE</u><br></b></h2>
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
				<div style="text-align: left;"><h3>Select one of the five responses for each of the fourteen questions:<h3></div>
				<div style="text-align: left;"><h3>0= A little of the time,1=Some of the time,2=Good part of the time,3=Most of the time</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.I feel down hearted and blue </td>
							<td>
								<select name="firstTask" id="firstTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'firstTaskScore','first')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="firstTaskScore" name="firstTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.Morning is the when i feel the best</td>
							<td>
								<select name="secondTask" id="secondTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'secondTaskScore','second')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="secondTaskScore" name="secondTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.I have crying spells or feel like it</td>
							<td>
								<select name="thirdTask" id="thirdTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'thirdTaskScore','third')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="thirdTaskScore" name="thirdTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.I have trouble sleeping at night</td>
							<td>
								<select name="fourthTask" id="fourthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fourthTaskScore','fourth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="fourthTaskScore" name="fourthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.I eat as much as i used to</td>
							<td>
								<select name="fifthTask" id="fifthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fifthTaskScore','fifth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="fifthTaskScore" name="fifthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.I still enjoy sex</td>
							<td>
								<select name="sixthTask" id="sixthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sixthTaskScore','sixth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="sixthTaskScore" name="sixthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.I notice that i am losing weight</td>
							<td>
								<select name="seventhTask" id="seventhTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'seventhTaskScore','seventh')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="seventhTaskScore" name="seventhTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.i have trouble with constipation</td>
							<td>
								<select name="eigthTask" id="eigthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'eigthTaskScore','eigth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="eigthTaskScore" name="eigthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.My heartbeats faster than usual</td>
							<td>
								<select name="ninthTask" id="ninthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'ninthTaskScore','ninth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="ninthTaskScore" name="ninthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.I get tired for no reason </td>
							<td>
								<select name="tenthTask" id="tenthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tenthTaskScore','tenth')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="tenthTaskScore" name="tenthTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>11.My mind is as clear as it used to be </td>
							<td>
								<select name="elevenTask" id="elevenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'elevenTaskScore','eleven')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="elevenTaskScore" name="elevenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12.I find it easy to do things i used to</td>
							<td>
								<select name="tweleTask" id="tweleTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tweleTaskScore','twele')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="tweleTaskScore" name="tweleTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13.I am restless and cant keep still</td>
							<td>
								<select name="thirteenTask" id="thirteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'thirteenTaskScore','thirteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="thirteenTaskScore" name="thirteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>14.I feel hopeful about the future</td>
							<td>
								<select name="fourteenTask" id="fourteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fourteenTaskScore','fourteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="fourteenTaskScore" name="fourteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>15.I am more irritable than usual</td>
							<td>
								<select name="fifteenTask" id="fifteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'thirteenTaskScore','fifteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="fifteenTaskScore" name="fifteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>16.I find it easy to make decissions</td>
							<td>
								<select name="sixteenTask" id="sixteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sixteenTaskScore','sixteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="sixteenTaskScore" name="sixteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>17.I feel that i am useful and needed</td>
							<td>
								<select name="seventeenTask" id="seventeenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'seventeenTaskScore','seventeen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="seventeenTaskScore" name="seventeenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>18.My life is pretty full</td>
							<td>
								<select name="eighteenTask" id="eighteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'eighteenTaskScore','eighteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="eighteenTaskScore" name="eighteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td>19.I feel that others would be better off if i were dead</td>
							<td>
								<select name="ninteenTask" id="ninteenTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'ninteenTaskScore','ninteen')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="ninteenTaskScore" name="ninteenTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td>20.I still enjoy the things i used to do</td>
							<td>
								<select name="twentyTask" id="twentyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'twentyTaskScore','twenty')">	
									<option  value="">Select</option>
									<option  value="3">Most of the time</option>
									<option  value="2">Good part of the time</option>
									<option  value="1">Some of the time</option>
									<option  value="0">A little of the time</option>
								</select>
							</td>
							<td>
								<input type="text" id="twentyTaskScore" name="twentyTaskScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td></td>
							<td align="right">
								Total Score
							</td>
							<td>
								<input type="text" id="totalScore" name="totalScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						
					<!--	<tr>
							<th class="tblFooters" align="right" colSpan="5"> -->
							</table>
							<br><br>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
							<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
							<tr><td align="right" colSpan="2"><label id="generatedDate" name="generatedDate" /></td></tr>
				<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/> 
							</td>
						</tr>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="otWorklistId" id="otWorklistId"/> 
								<input type="hidden" name="first" id="first"/>
								<input type="hidden" name="second" id="second"/>
								<input type="hidden" name="third" id="third"/>
								<input type="hidden" name="fourth" id="fourth"/>
								<input type="hidden" name="fifth" id="fifth"/>
								<!--  <input type="hidden" name="generatedBy" id="generatedBy"/> -->
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="sixth" id="sixth"/>
								<input type="hidden" name="seventh" id="seventh"/>
								<input type="hidden" name="eigth" id="eigth"/>
								<input type="hidden" name="ninth" id="ninth"/>
								<input type="hidden" name="tenth" id="tenth"/>
								<input type="hidden" name="eleven" id="eleven"/>
								<input type="hidden" name="twele" id="twele"/>
								<input type="hidden" name="thirteen" id="thirteen"/>
								<input type="hidden" name="fourteen" id="fourteen"/>
								<input type="hidden" name="eigth" id="fifteen"/>
								<input type="hidden" name="ninth" id="sixteen"/>
								<input type="hidden" name="tenth" id="seventeen"/>
								<input type="hidden" name="eleven" id="eighteen"/>
								<input type="hidden" name="twele" id="ninteen"/>
								<input type="hidden" name="eleven" id="twenty"/>
								<input type="hidden" name="zungDepressionId" id="zungDepressionId"/>
							   <input type="hidden" name="signOff" id="signOff" />
							   <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="generatedBy" id="generatedBy" />
							   <input type="hidden" name="generatedDate1" id="generatedDate1" />
							   <input type="hidden" name="empIDD" id="empIDD" />
							<!-- </th>
						</tr> -->
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>