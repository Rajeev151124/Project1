<%@page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.CovidScreenTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientVitalsTbl"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<jsp:useBean id="physioForm" class="com.cgsl.neura.bean.CovidScreenTbl" scope="page" />
<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		
		
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		 <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
		 <script src="js/jquery.validationEngine.js"></script>
		<script src="js/jquery.blockUI.js"></script>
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
		.bannerTab td:first-child,.bannerTab td:nth-child(4),.bannerTab td:nth-child(7){
			width: 125px;
		}
		.midTable td:first-child{
			width: 440px;
		}
		.midTable td:nth-child(2){
			width: 10px;
			min-width: 10px;
		}
		
		.midTable td{
			padding: 5px 0;
			font-family: Tahoma;
font-size: 13px;
min-width: 175px;
			
		}
		/* custom rado buttons start here */
		.custom {
			display: inline-block;
		}
		
		.custom input{
	display: none;
}
.custom label{
	position: relative;
	color: #fff;
	background-color: #aaa;
	font-size: 14px;
	text-align: center;
	padding: 0px 20px;
	cursor: pointer;
	border: 1px solid transparent;
	-webkit-box-sizing: border-box;
	-moz-box-sizing: border-box;
	box-sizing: border-box;
	border-radius: 30px;
	margin-left: 5px;
	color: #000;
}
.custom input:checked + label{
	border: 3px solid rgb(156, 179, 210);
	border-radius: 30px;
	background-color: rgb(95, 129, 48);
	color: #ffffff;
}
.insideSymtoms{
	display: block;
	margin: 5px 0;
}
.textBox{
	border: 0 !important;
	border-bottom: 1px solid #000000 !important;
border-radius: 0!important;
box-shadow: unset !important;
margin: 0 ;
padding: 4px;
width: 100px !important;
}
	/* custom rado buttons end here */
		</style>
		
		<script>
		
			 <%	String patId=request.getParameter("patientId");
				String epdId=request.getParameter("episodeId");
				int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				 PatientVitalsTbl pvt	=	null;
				if(epdId!=null){
					pvt	=	(PatientVitalsTbl)util.getObject("PatientVitalsTbl","episodeDetailsTbl.episodeId",epdId,0,0l);
				}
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
				if(epType=='opd' || epType=='hlck' || epType=='proc'){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
			
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
				}
				<%
				if(pvt!=null && pvt.getTemperature()!=null && pvt.getTemperature()!=0){%>
								document.getElementById('temp').value='<%=pvt.getTemperature()%>';
								<%}
				if(pvt!=null && pvt.getSpo()!=null && pvt.getSpo()!=0){%>
								document.getElementById('sp02').value='<%=pvt.getSpo()%>';
				<%}
				if(pvt!=null && pvt.getPulseRate()!=null && pvt.getPulseRate()!=0){%>
					document.getElementById('prBox').value='<%=pvt.getPulseRate()%>';
				<%}
								%>
				getPhysiotherapyWhileLoad();
				
			});
			function printFile(epdId){
			 window.open("Prints/"+"CovidScreenChecklist_"+epdId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
		function savePage(){
				var flag = true;
				if(flag){
					document.getElementById('record').disabled=true;
					document.getElementById('signOffBtn').disabled=true;
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					 var jqxhr = $.post("covidScreenAction.do?dispatch=saveCovidCheckList&patientId="+patId+"&episodeId="+epdId, $( "#clinicalPhysiotherapyForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							alert(responseText);
								
							getPhysiotherapyWhileLoad();
							$('#preview').show();
							document.getElementById('record').disabled=false;
							document.getElementById('signOffBtn').disabled=false;
						})
				}
			}
			function signOffPage(){
				var flag = true;
				if(flag){
					document.getElementById('record').style.display='none';
					document.getElementById('signOffBtn').style.display='none';
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					var physioId=document.getElementById('covidScreenId').value;
					var jqxhr = $.post("covidScreenAction.do?dispatch=saveCovidCheckList&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&physioId="+physioId, $( "#clinicalPhysiotherapyForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							
							alert(responseText);
							$('#clinicalPhysiotherapyForm')[0].reset();
							getPhysiotherapyWhileLoad();
							//disableAllFields();
							$('#preview').show();
						}) 
				}
			}
			function getPhysiotherapyWhileLoad(){
				var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				$.ajax({
					type: "GET",
					url: "covidScreenAction.do?dispatch=getCovidNote&episodeId="+epdId+"&patientId="+patId,
					dataType:"json",
					success: function(data){
						if(data.physiotherapyNote.length){
							$.each(data.physiotherapyNote, function(i,data){
								
								//if(data.signOff=="" || data.signOff=="0"){
									document.getElementById("covidScreenId").value = data.getCovidScreenId;
									if(data.getTravelDate){
										document.getElementById("dateBox").value = data.getTravelDate;
										document.getElementById("yes1").style.display="block";
									}
									if(data.getHistoryOfTravel){
										document.getElementById("placeBox").value = data.getHistoryOfTravel;
										document.getElementById("yes1").style.display="block";
									}
									document.getElementById("AnyCovidTesting").value = data.getAnyCovidTesting;
									if(data.getContactWithCovid){
										 document.getElementById("ContactWithCovid").value =data.getContactWithCovid;
										 document.getElementById("ContactWithCovid").style.display="block";
										
									}
									if(data.getQuarantienedCareTaker){
										document.getElementById("QuarantienedCareTaker").value = data.getQuarantienedCareTaker;
										document.getElementById("QuarantienedCareTaker").style.display="block";
									}
									if(data.getForeignTraveler){
										document.getElementById("ForeignTraveler").value = data.getForeignTraveler;
										document.getElementById("ForeignTraveler").style.display="block";
									}
									if(data.getFever){
										document.getElementById("Fever").value = data.getFever;
										document.getElementById("Fever").style.display="block";
									}
									if(data.getDryCough){
										document.getElementById("DryCough").value = data.getDryCough;
										document.getElementById("DryCough").style.display="block";
									}
									if(data.getRunningNose){
											document.getElementById("RunningNose").value = data.getRunningNose;
											document.getElementById("RunningNose").style.display="block";
									}
									if(data.getSoreThroat){
										document.getElementById("SoreThroat").value = data.getSoreThroat;
										document.getElementById("SoreThroat").style.display="block";
									}
									if(data.getShortnessOfBreath){
										document.getElementById("ShortnessOfBreath").value = data.getShortnessOfBreath;
										document.getElementById("ShortnessOfBreath").style.display="block";
									}
									if(data.getTemperature){
										document.getElementById("temp").value = data.getTemperature;
										document.getElementById("temp").style.display="block";
									}
									if(data.getSpo2){
										document.getElementById("sp02").value = data.getSpo2;
										document.getElementById("sp02").style.display="block";
									}
									
									document.getElementById("signOff").value = data.signOff;
									document.getElementById("prBox").value = data.getPrBox;
									document.getElementById("doctorSign").value = data.getDoctorSign;
									
									document.getElementById("field").value = data.field;
									document.getElementById("field1").value = data.field1;
									document.getElementById("field2").value = data.field2;
									document.getElementById("field3").value = data.field3;
									document.getElementById("field4").value = data.field10;
									document.getElementById("field5").value = data.field8;
									document.getElementById("field6").value = data.field7;
									document.getElementById("field7").value = data.field6;
									document.getElementById("field8").value = data.field5;
									document.getElementById("field10").value = data.field4;
									if(data.signOff=="1"){
										//disableAllFields();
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
			function openPrintPage(){
				//$('#record').hide();
				//$('#signOffBtn').hide();
				//$('#preview').hide();
				//window.print();
				
				window.open('CovidScreen.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<% if(selectedLoc==1001){%>
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;">
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Header.jpg" style="margin:5px  5px 0; width:100%;">
										<%}%></div></td>
									</tr>
								</table>
								<br><br>
								<table class="bannerTab" style="border:1px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td><b>Patient ID</b></td>
										<td>:</td>
										<td><label id="patientIdPP"></label></td>
										
										<td><b>Patient Name</b></td>
										<td>:</td>
										<td><label id="patientName"></label></td>

										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
									</tr>
									<tr >	
										
										<td><b>Visit ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
										
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
											<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<!-- <td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label></td> -->
										<td><b>Employee category</b></td>
										<td>:</td>
										<td><label id=""></label></td>

										<td><b>Employee Id</b></td>
										<td>:</td>
										<td><label id=""></label></td>

										<td><b>Mobile Number</b></td>
										<td>:</td>
										<td><label id=""></label></td>
									</tr>
									<tr >	
										

										<td><b>Address</b></td>
										<td>:</td>
										<td colspan="6"><label id=""></label></td>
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
				<!-- header logo and banner end here -->
				<br>
				<table  width="100%" border="0" cellspacing="0" cellpadding="0" >
					<tr><td align="center"><h3>Covid Screening Checklist <!--<input type="text" class="dateTime" id="currentDateTime">--></h3></td></tr>
					<tr><td><h3><span style="float: right;padding-right: 50px;" id="currentDateTime"></span></h3></td></tr>
				</table>
				<br>
			 	<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr><td>History of Travel Whether Interstate </td><td>:</td>
							<td>
							<section class="custom">
							<input type="radio" name="radio1" id="YES"  onclick="HistiryYES()" ><label id="checking" class="col" for="YES">YES</label>
							<input type="radio" name="radio1" id="NO"  onclick="HistiryYES()" ><label class=" col" for="NO">NO</label>
						</section>
					</td>
					<td>
						<div  id="yes1" style="display: none;" >
							<input type="text" id="placeBox" name="placeBox" class="textBox" style="width: 200px !important;" placeholder="Place" />
							<input type="text" id="dateBox" name="dateBox" class="textBox" style="width: 200px !important;" placeholder="Travel Date" />
						</div>
					
					</td>
				</tr>
						<tr><td>Any COVID Testing Was Done Prior Or Was A COVID Positive Patient</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="radio2" id="YES1"  onclick="HistiryYES1()"><label class="col" for="YES1">YES</label>
								<input type="radio" name="radio2" id="NO1"  onclick="HistiryYES1()"><label class=" col" for="NO1">NO</label>
							</section>
						</td>
						<td>
							<textarea name="AnyCovidTesting" id="AnyCovidTesting" cols="30" rows="3" style="display: none;" ></textarea>
						</td>
					</tr>
						<tr><td>Contact With COVID-19 Positive Cases</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="radio3" id="YES2"  onclick="HistiryYES2()"><label class="col" for="YES2">YES</label>
								<input type="radio" name="radio3" id="NO2"  onclick="HistiryYES2()"><label class=" col" for="NO2">NO</label>
							</section>
						</td>
						<td>
							<textarea name="ContactWithCovid" id="ContactWithCovid" cols="30" rows="3" style="display: none;" ></textarea>
						</td>
					</tr>
						<tr><td>Whether Stayed Under Same Roof Where COVID-19 Positive Case Was Quarantined Or As A Caretaker Of COVID-19 Positive Case</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="radio4" id="YES3"  onclick="HistiryYES3()"><label class="col" for="YES3">YES</label>
								<input type="radio" name="radio4" id="NO3"  onclick="HistiryYES3()"><label class=" col" for="NO3">NO</label>
							</section>
						</td>
						<td>
							<textarea name="QuarantienedCareTaker" id="QuarantienedCareTaker" cols="30" rows="3" style="display: none;" ></textarea>
						</td>
					</tr>

				</tr>
				<tr><td>Contact With Any Foreign Traveler</td><td>:</td>
					<td>
					<section class="custom">
						<input type="radio" name="radio10" id="YES10"  onclick="HistiryYES10()"><label class="col" for="YES10">YES</label>
						<input type="radio" name="radio10" id="NO10"  onclick="HistiryYES10()"><label class=" col" for="NO10">NO</label>
					</section>
				</td>
				<td>
					<textarea name="ForeignTraveler" id="ForeignTraveler" cols="30" rows="3" style="display: none;" ></textarea>
				</td>
			</tr>
						<tr><td colspan="4" style="font-size: 16px;" ><b>Clinical Signs & Symptoms</b></td></tr>
						<tr>
							<td>Fever</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="radio9" id="YES4"  onclick="HistiryYES4()"><label class="col" for="YES4">YES</label>
								<input type="radio" name="radio9" id="NO4"  onclick="HistiryYES4()"><label class=" col" for="NO4">NO</label>
							</section></td>
							<td><textarea name="Fever" id="Fever" cols="30" rows="3" style="display: none;" ></textarea></td>
						</tr>
						<tr>
							<td>Dry Cough</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="radio5" id="YES5"  onclick="HistiryYES5()"><label class="col" for="YES5">YES</label>
								<input type="radio" name="radio5" id="NO5"  onclick="HistiryYES5()"><label class=" col" for="NO5">NO</label>
							</section></td>
							<td><textarea name="DryCough" id="DryCough" cols="30" rows="3" style="display: none;" ></textarea></td>
						</tr>
						<tr>
							<td>Running Nose</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="radio6" id="YES6"  onclick="HistiryYES6()"><label class="col" for="YES6">YES</label>
								<input type="radio" name="radio6" id="NO6"  onclick="HistiryYES6()"><label class=" col" for="NO6">NO</label>
							</section></td>
							<td><textarea name="RunningNose" id="RunningNose" cols="30" rows="3" style="display: none;" ></textarea></td>
						</tr>
						<tr>
							<td>Sore Throat</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="radio7" id="YES7"  onclick="HistiryYES7()"><label class="col" for="YES7">YES</label>
								<input type="radio" name="radio7" id="NO7"  onclick="HistiryYES7()"><label class=" col" for="NO7">NO</label>
							</section></td>
							<td><textarea name="SoreThroat" id="SoreThroat" cols="30" rows="3" style="display: none;" ></textarea></td>
						</tr>
						<tr>
							<td>Shortness Of Breath</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="radio8" id="YES8"  onclick="HistiryYES8()"><label class="col" for="YES8">YES</label>
								<input type="radio" name="radio8" id="NO8"  onclick="HistiryYES8()"><label class=" col" for="NO8">NO</label>
							</section></td>
							<td><textarea name="ShortnessOfBreath" id="ShortnessOfBreath" cols="30" rows="3" style="display: none;" ></textarea></td>
						</tr>
						<tr>
							<td colspan="4">Temperature<input type="text" id="temp" name="temp" class="textBox" /> <sup>0</sup>F </td>
						</tr>
						<tr>
							<td colspan="4">SPO2<input type="text" id="sp02" name="sp02" class="textBox" />%</td>
						</tr>
						<tr>
							<td colspan="4">PR<input type="text" id="prBox" name="prBox" class="textBox" />/pmt</td>
						</tr>
						
					</table>
				    
				
					
				<br><br>
			    	<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
						
						<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
						<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="printFile('<%=epdId%>')" style="display:none"/>
							</td>
						</tr>
						<tr>
						<input type="hidden" name="field" id="field"/>
						<input type="hidden" name="field1" id="field1"/>
						<input type="hidden" name="field2" id="field2"/>
						<input type="hidden" name="field3" id="field3"/>
						<input type="hidden" name="field4" id="field4"/>
						<input type="hidden" name="field5" id="field5"/>
						<input type="hidden" name="field6" id="field6"/>
						<input type="hidden" name="field7" id="field7"/>
						<input type="hidden" name="field8" id="field8"/>
						<input type="hidden" name="field10" id="field10"/>
						<input type="hidden" name="doctorSign" id="doctorSign"/>
							<input type="hidden" name="epdType" id="epdType"/>
							<input type="hidden" name="physioId" id="physioId"/>
							<input type="hidden" name="signOff" id="signOff" />
							<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							<input type="hidden" name="generatedBy" id="generatedBy" />
							<input type="hidden" name="generatedDate1" id="generatedDate1" />
							<input type="hidden" name="screen" id="screen" />
							<input type="hidden" name="admsnDateTilte" id="admsnDateTilte" />
							<input type="hidden" name="covidScreenId" id="covidScreenId" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />						
						</tr>
					</table>

				
				</form>
			</div>
		</div>
		
		<script src="https://code.jquery.com/jquery-1.12.4.js"></script>
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>
		<script>
			function HistiryYES() {
        var YES = document.getElementById("YES");
		if(document.getElementById("YES").checked){
			document.getElementById("field").value="Yes";	
		}if(document.getElementById("NO").checked){
			document.getElementById("field").value="No";
		}
		
        var yes1 = document.getElementById("yes1");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES1() {
        var YES = document.getElementById("YES1");
		if(document.getElementById("YES1").checked){
			document.getElementById("field1").value="Yes";	
		}if(document.getElementById("NO1").checked){
			document.getElementById("field1").value="No";
		}
        var yes1 = document.getElementById("AnyCovidTesting");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES2() {
        var YES = document.getElementById("YES2");
		if(document.getElementById("YES2").checked){
			document.getElementById("field2").value="Yes";	
		}if(document.getElementById("NO2").checked){
			document.getElementById("field2").value="No";
		}
        var yes1 = document.getElementById("ContactWithCovid");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES3() {
        var YES = document.getElementById("YES3");
		if(document.getElementById("YES3").checked){
			document.getElementById("field3").value="Yes";	
		}if(document.getElementById("NO3").checked){
			document.getElementById("field3").value="No";
		}
        var yes1 = document.getElementById("QuarantienedCareTaker");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES10() {
        var YES = document.getElementById("YES10");
		if(document.getElementById("YES10").checked){
			document.getElementById("field10").value="Yes";	
		}if(document.getElementById("NO10").checked){
			document.getElementById("field10").value="No";
		}
        var yes1 = document.getElementById("ForeignTraveler");
        yes1.style.display = YES.checked ? "block" : "none";
    }

	function HistiryYES4() {
        var YES = document.getElementById("YES4");
		if(document.getElementById("YES4").checked){
			document.getElementById("field4").value="Yes";	
		}if(document.getElementById("NO4").checked){
			document.getElementById("field4").value="No";
		}
        var yes1 = document.getElementById("Fever");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES5() {
        var YES = document.getElementById("YES5");
		if(document.getElementById("YES5").checked){
			document.getElementById("field5").value="Yes";	
		}if(document.getElementById("NO5").checked){
			document.getElementById("field5").value="No";
		}
        var yes1 = document.getElementById("DryCough");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES6() {
        var YES = document.getElementById("YES6");
		if(document.getElementById("YES6").checked){
			document.getElementById("field6").value="Yes";	
		}if(document.getElementById("NO6").checked){
			document.getElementById("field6").value="No";
		}
        var yes1 = document.getElementById("RunningNose");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES7() {
        var YES = document.getElementById("YES7");
		if(document.getElementById("YES7").checked){
			document.getElementById("field7").value="Yes";	
		}if(document.getElementById("NO7").checked){
			document.getElementById("field7").value="No";
		}
        var yes1 = document.getElementById("SoreThroat");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	function HistiryYES8() {
        var YES = document.getElementById("YES8");
		if(document.getElementById("YES8").checked){
			document.getElementById("field8").value="Yes";	
		}if(document.getElementById("NO8").checked){
			document.getElementById("field8").value="No";
		}
        var yes1 = document.getElementById("ShortnessOfBreath");
        yes1.style.display = YES.checked ? "block" : "none";
    }
	

// datetime set start here
	var today = new Date();
var date = today.getDate()+'-'+(today.getMonth()+1)+'-'+today.getFullYear();
var time = today.getHours() + ":" + today.getMinutes() + ":" + today.getSeconds();
var dateTime = date+' '+time;


  document.getElementById("currentDateTime").innerHTML = "Current Date   and Time : "+dateTime;
  // datetime set end here
  $( function() {
    $( "#dateBox" ).datepicker({
      changeMonth: true,
      changeYear: true
    });
  } );
		</script>
	</body>
</html>