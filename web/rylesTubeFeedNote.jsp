<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.RylesTubeTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df   =  new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="rylesForm" class="com.cgsl.neura.bean.RylesTubeTbl" scope="page" />
<html>
	<head>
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
		}@media print {
    .content {
        margin: 0; /* Remove margins for printing */
    }
    .hidden-on-print {
        display: none; /* Hide elements specifically for printing */
    }
}

 @media print {
    /* Set margins to zero for maximum content area */
    body {
        margin: 0;
    }

    /* Ensure that elements do not break across pages */
    .no-page-break {
        page-break-inside: avoid;
    }

    /* Adjust font size for better readability in print */
    p {
        font-size: 12pt;
    }

    /* Specify page size to match content size */
    @page {
        size: auto;
        margin: 0;
    }
}

	</style>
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
		
		<script>
		<%	String patId=request.getParameter("patientId");
			String epdId=request.getParameter("episodeId");
			String signOff1 = "";
			String genBy1="";
		%>
	   $(document).ready(function () {
			//$("#clinicalRylesTubeForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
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
			getRylesTubeWhileLoad();
			
		});
		function savePage(){
			var flag = $("#clinicalRylesTubeForm").validationEngine('validate');
			if(flag){
				document.getElementById('record').disabled=true;
				document.getElementById('signOffBtn').disabled=true;
				var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				 var jqxhr = $.post("clinicalRylesTubeAction.do?dispatch=saveRylesTubeForPrint&patientId="+patId+"&episodeId="+epdId, $( "#clinicalRylesTubeForm" ).serialize(),{type: "data",success: function (data) {	}	})
					.done(function(responseText) { 
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Ryles Tube Feeds', 
							message:  responseText, 
							timeout:   3000 
						});
						getRylesTubeWhileLoad();
						$('#preview').show();
						document.getElementById('record').disabled=false;
						document.getElementById('signOffBtn').disabled=false;
					})
			}
		}
		function signOffPage(){
			var flag = $("#clinicalRylesTubeForm").validationEngine('validate');
			if(flag){
				document.getElementById('record').style.display='none';
				document.getElementById('signOffBtn').style.display='none';
				var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				var disId=document.getElementById('rylesTubeId').value;
				var jqxhr = $.post("clinicalRylesTubeAction.do?dispatch=saveRylesTubeForPrint&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&rylesTubeId="+disId, $( "#clinicalRylesTubeForm" ).serialize(),{type: "data",success: function (data) {	}	})
					.done(function(responseText) { 
						$('#clinicalRylesTubeForm')[0].reset();
						getRylesTubeWhileLoad();
						alert("Ryles Tube Feeds Saved successfully");
						disableAllFields();
						$('#preview').show();
					}) 
			}
		}
		function getRylesTubeWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "clinicalRylesTubeAction.do?dispatch=getRylesTubeNote&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.rylesTubeFeedNote.length){
						$.each(data.rylesTubeFeedNote, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("rylesTubeId").value = data.rylesTubeId;
								document.getElementById("sixAmFeeds").value = data.sixamFeeds;
								document.getElementById("sixAmEnergy").value = data.sixamEnergy;
								document.getElementById("sixAmProtein").value = data.sixamProtein;
								document.getElementById("eightAmFeeds").value = data.eightamFeeds;
								document.getElementById("eightAmEnergy").value = data.eightamEnergy;
								document.getElementById("eightAmProtein").value = data.eightamProtein;
								document.getElementById("tenAmFeeds").value = data.tenamFeeds;
								document.getElementById("tenAmEnergy").value = data.tenamEnergy;
								document.getElementById("tenAmProtein").value = data.tenamProtein;
								document.getElementById("twelvePmFeeds").value = data.twelvepmFeeds;
								document.getElementById("twelvePmEnergy").value = data.twelvepmEnergy;
								document.getElementById("twelvePmProtein").value = data.twelvepmProtein;
								document.getElementById("twoPmFeeds").value = data.twopmFeeds;
								document.getElementById("twoPmEnergy").value = data.twopmEnergy;
								document.getElementById("twoPmProtein").value = data.twopmProtein;
								document.getElementById("fourPmFeeds").value = data.fourpmFeeds;
								document.getElementById("fourPmEnergy").value = data.fourpmEnergy;
								document.getElementById("fourPmProtein").value = data.fourpmProtein;
								document.getElementById("sixPmFeeds").value = data.sixpmFeeds;
								document.getElementById("sixPmEnergy").value = data.sixpmEnergy;
								document.getElementById("sixPmProtein").value = data.sixpmProtein;
								document.getElementById("eightPmFeeds").value = data.eightpmFeeds;
								document.getElementById("eightPmEnergy").value = data.eightpmEnergy;
								document.getElementById("eightPmProtein").value = data.eightpmProtein;
								document.getElementById("tenPmFeeds").value = data.tenpmFeeds;
								document.getElementById("tenPmEnergy").value = data.tenpmEnergy;
								document.getElementById("tenPmProtein").value = data.tenpmProtein;
								document.getElementById("supplement").value = data.supplement;
								document.getElementById("totalEnergy").value = data.totalEnergy;
								document.getElementById("totalProtein").value = data.totalProtein;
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
			document.getElementById("sixAmFeeds").readOnly = true;
			document.getElementById("sixAmEnergy").readOnly = true;
			document.getElementById("sixAmProtein").readOnly = true;
			document.getElementById("eightAmFeeds").readOnly = true;
			document.getElementById("eightAmEnergy").readOnly = true;
			document.getElementById("eightAmProtein").readOnly = true;
			document.getElementById("tenAmFeeds").readOnly = true;
			document.getElementById("tenAmEnergy").readOnly = true;
			document.getElementById("tenAmProtein").readOnly = true;
			document.getElementById("twelvePmFeeds").readOnly = true;
			document.getElementById("twelvePmEnergy").readOnly = true;
			document.getElementById("twelvePmProtein").readOnly = true;
			document.getElementById("twoPmFeeds").readOnly = true;
			document.getElementById("twoPmEnergy").readOnly = true;
			document.getElementById("twoPmProtein").readOnly = true;
			document.getElementById("fourPmFeeds").readOnly = true;
			document.getElementById("fourPmEnergy").readOnly = true;
			document.getElementById("fourPmProtein").readOnly = true;
			document.getElementById("sixPmFeeds").readOnly = true;
			document.getElementById("sixPmEnergy").readOnly = true;
			document.getElementById("sixPmProtein").readOnly = true;	
			document.getElementById("eightPmFeeds").readOnly = true;
			document.getElementById("eightPmEnergy").readOnly = true;
			document.getElementById("eightPmProtein").readOnly = true;
			document.getElementById("tenPmFeeds").readOnly = true;
			document.getElementById("tenPmEnergy").readOnly = true;
			document.getElementById("tenPmProtein").readOnly = true;
			document.getElementById("supplement").readOnly = true;
			document.getElementById("totalEnergy").readOnly = true;
			document.getElementById("totalProtein").readOnly = true;
	
		}
		function openPrintPage(){
			window.print();
			//document.getElementById("preview").addEventListener("click", printPage);
		}
		

		function getTotalEnergy(id,value){
			//alert("getTotalEnergy");
			if(jQuery.isNaN(value)){
				document.getElementById(''+id+'').value = "";
			}
			var totalEnergy=0.00;
			var sixAmValue    = document.getElementById("sixAmEnergy").value;
			var eightAmValue  = document.getElementById("eightAmEnergy").value;
			var tenAmValue	  = document.getElementById("tenAmEnergy").value;
			var twelvePmValue = document.getElementById("twelvePmEnergy").value;
			var twoPmValue    = document.getElementById("twoPmEnergy").value;
			var fourPmValue   = document.getElementById("fourPmEnergy").value;
			var sixPmvalue    = document.getElementById("sixPmEnergy").value;
			var eightPmvalue  = document.getElementById("eightPmEnergy").value;
			var tenPmValue    = document.getElementById("tenPmEnergy").value;
			totalEnergy  = Number(sixAmValue)+Number(eightAmValue)+Number(tenAmValue)+Number(twelvePmValue)+Number(twoPmValue)
								+Number(fourPmValue)+Number(sixPmvalue)+Number(eightPmvalue)+Number(tenPmValue);
			document.getElementById("totalEnergy").value = totalEnergy.toFixed(2);
			
		}
		function getTotalProtein(id,value){
			//alert("getTotalProtein");
			if(jQuery.isNaN(value)){
				document.getElementById(''+id+'').value = "";
			}
			var totalProtein=0.00;
			var sixAmValue    = document.getElementById("sixAmProtein").value;
			var eightAmValue  = document.getElementById("eightAmProtein").value;
			var tenAmValue	  = document.getElementById("tenAmProtein").value;
			var twelvePmValue = document.getElementById("twelvePmProtein").value;
			var twoPmValue    = document.getElementById("twoPmProtein").value;
			var fourPmValue   = document.getElementById("fourPmProtein").value;
			var sixPmvalue    = document.getElementById("sixPmProtein").value;
			var eightPmvalue  = document.getElementById("eightPmProtein").value;
			var tenPmValue    = document.getElementById("tenPmProtein").value;
			totalProtein  = Number(sixAmValue)+Number(eightAmValue)+Number(tenAmValue)+Number(twelvePmValue)+Number(twoPmValue)
								+Number(fourPmValue)+Number(sixPmvalue)+Number(eightPmvalue)+Number(tenPmValue);
			document.getElementById("totalProtein").value = totalProtein.toFixed(2);	
		}
		jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#preview').hide();
				}
			});
		</script>
	</head>
	<body>
		<div id="content"   class="no-page-break">            
			<div id="wrapper1">
			 <form id="clinicalRylesTubeForm" name="clinicalRylesTubeForm" method="POST">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
								<tr>
								<td>
								 <div> <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div>
								</td>
								</tr>
									<!--<tr>
									<td width="35%"><div align="left" id="innerOpdDiv">
										<img src="images/CHARNOCK.jpg" height="auto" width="200px" align="left"  style="margin: 5px;"/>
										<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getHospitalFullName()%></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getStreetAddress()%><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getMainAddress()%><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getPhoneNo()%><br></div></td>
										<td><div align="left" id="innerOpdDiv"> -->
										</table>
								<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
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
					<tbody>
						<tr>
							<table width="100%">
									<tr align="center"><b><h3>Ryles Tube Feed Schedule</b></h3>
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
				<br>
				<table width="100%" border="1" cellspacing="0" cellpadding="0" style="font-size: 12px;">
  <tr>
    <th align="center" style="padding: 0 15px;"><b>Time</b></th>
    <th align="center" style="padding: 0 15px; width: 30%;"><b>Types Of Feed</b></th>
    <th align="center" style="padding: 0 15px; width: 13%;"><b>Energy(cal)</b></th>
    <th align="center" style="padding: 0 15px; width: 12%;"><b>Protein(gms)</b></th>
  </tr>
					<tr>
					<td align="center" style="padding:0 15px 0 15px;">6&nbsp;am</td>
					<td ><input type="text" id="sixAmFeeds" name="sixAmFeeds" size="70" style=" border: none" maxlength="80"></td>
					<td ><input type="text" id="sixAmEnergy" name="sixAmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('sixAmEnergy',this.value)"></td>
					<td><input type="text" id="sixAmProtein" name="sixAmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('sixAmProtein',this.value)"></td>
					</tr>  
<tr>
						    <td align="center" style="padding:0 15px 0 15px;">8&nbsp;am</td>
							<td ><input type="text" id="eightAmFeeds" name="eightAmFeeds" size="60" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="eightAmEnergy" name="eightAmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('eightAmEnergy',this.value)"></td>
							<td ><input type="text" id="eightAmProtein" name="eightAmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('eightAmProtein',this.value)"></td>
						</tr>
					    <tr>
						    <td align="center" style="padding:0 15px 0 15px;">10&nbsp;am</td>
							<td ><input type="text" id="tenAmFeeds" name="tenAmFeeds" size="60" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="tenAmEnergy" name="tenAmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" class="validate[custom[amount]]"  onBlur="getTotalEnergy('tenAmEnergy',this.value)"></td>
							<td ><input type="text" id="tenAmProtein" name="tenAmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" class="validate[custom[amount]]" onBlur="getTotalProtein('tenAmProtein',this.value)"></td>
					    </tr>
					    <tr>
						    <td align="center" style="padding:0 15px 0 15px;">12&nbsp;pm</td>
							<td ><input type="text" id="twelvePmFeeds" name="twelvePmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="twelvePmEnergy" name="twelvePmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('twelvePmEnergy',this.value)"></td>
							<td ><input type="text" id="twelvePmProtein" name="twelvePmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('twelvePmProtein',this.value)"></td>
					    </tr>
					    <tr>
						    <td align="center" style="padding:0 15px 0 15px;">2&nbsp;pm</td>
							<td ><input type="text" id="twoPmFeeds" name="twoPmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="twoPmEnergy" name="twoPmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none"  maxlength="10" onBlur="getTotalEnergy('twoPmEnergy',this.value)"></td>
							<td ><input type="text" id="twoPmProtein" name="twoPmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none"  maxlength="10" onBlur="getTotalProtein('twoPmProtein',this.value)"></td>
					    </tr>
					    <tr>
						    <td align="center" style="padding:0 15px 0 15px;">4&nbsp;pm</td>
							<td ><input type="text" id="fourPmFeeds" name="fourPmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="fourPmEnergy" name="fourPmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('fourPmEnergy',this.value)"></td>
							<td ><input type="text" id="fourPmProtein" name="fourPmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('fourPmProtein',this.value)"></td>
					    </tr>
					    <tr>
						    <td align="center" style="padding:0 15px 0 15px;">6&nbsp;pm</td>
							<td ><input type="text" id="sixPmFeeds" name="sixPmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="sixPmEnergy" name="sixPmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('sixPmEnergy',this.value)"></td>
							<td ><input type="text" id="sixPmProtein" name="sixPmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('sixPmProtein',this.value)"></td>
						</tr>
						<tr>
						    <td align="center" style="padding:0 15px 0 15px;">8&nbsp;pm</td>
							<td ><input type="text" id="eightPmFeeds" name="eightPmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="eightPmEnergy" name="eightPmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('eightPmEnergy',this.value)"></td>
							<td ><input type="text" id="eightPmProtein" name="eightPmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('eightPmProtein',this.value)"></td>
						</tr>
						<tr>
						    <td align="center" style="padding:0 15px 0 15px;">10&nbsp;pm</td>
							<td ><input type="text" id="tenPmFeeds" name="tenPmFeeds" size="70" style=" border: none" maxlength="100"></td>
							<td ><input type="text" id="tenPmEnergy" name="tenPmEnergy" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalEnergy('tenPmEnergy',this.value)"></td>
							<td ><input type="text" id="tenPmProtein" name="tenPmProtein" size="10" class="validate[custom[amount]]" style="text-align:right; border: none" maxlength="10" onBlur="getTotalProtein('tenPmProtein',this.value)"></td>
						</tr>
			<tr>
    <td colspan="2" style="padding: 0 15px; text-align: right;"><b>Total</b></td>
    <td style="padding: 0 15px; text-align: right;"><input type="text" id="totalEnergy" name="totalEnergy" size="10" style="text-align:right; border: none"></td>
    <td style="padding: 0 15px; text-align: right;"><input type="text" id="totalProtein" name="totalProtein" size="10" style="text-align:right; border: none"></td>
  </tr>
</table>
				<br>
			    	<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
						<tr>
							<td align="left"><b>Supplement:</b><textarea id="supplement" name="supplement" cols="100" rows="4" style=" border: none;overflow:hidden" maxlength="1000" ></textarea> </td>
							<td></td>
					    </tr>
						<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
						<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/>
							</td>
						</tr>
						
						<tr>
							<input type="hidden" name="rylesTubeId" id="rylesTubeId"/>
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