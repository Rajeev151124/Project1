<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="crheadervo" class="com.cgsl.neura.bean.PatientClinicalRecordTbl" scope="page" />
<jsp:useBean id="sch" class="com.cgsl.neura.bean.ShedulingDetailsTbl" scope="page" />
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	if(request.getAttribute("crheadervo")!=null){
		crheadervo = (PatientClinicalRecordTbl)request.getAttribute("crheadervo");
	}	%>
<!DOCTYPE html>
<html>	
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script src="js/descOTajax.js"></script>
		<!--Web Cam Js Files-->
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<style type="text/css">
			
			#webcam {
				width: 320px;
				border:20px solid #333;
				background:#eee;
				-webkit-border-radius: 20px;
				-moz-border-radius: 20px;
				border-radius: 20px;
			}
			
			#canvas {
				width: 500px;
				border:20px solid #333;
				background:#eee;
				-webkit-border-radius: 20px;
				-moz-border-radius: 20px;
				border-radius: 20px;
			}
			
			#webcam {
				position:relative;
				margin-top:50px;
				margin-bottom:50px;
			}

			#webcam > span {
				z-index:2;
				position:absolute;
				color:#eee;
				font-size:10px;
				bottom: -16px;
				left:152px;
			}

			#webcam > img {
				z-index:1;
				position:absolute;
				border:0px none;
				padding:0px;
				bottom:-40px;
				left:89px;
			}

			#webcam > div {
				border:5px solid #333;
				position:absolute;
				right:-90px;
				padding:5px;
				-webkit-border-radius: 8px;
				-moz-border-radius: 8px;
				border-radius: 8px;
				cursor:pointer;
			}

			#webcam a {
				background:#fff;
				font-weight:bold;
			}

			#webcam a > img {
				border:0px none;
			}

			#canvas {
				border:20px solid #ccc;
				background:#eee;
			}

			#flash {
				position:absolute;
				top:0px;
				left:0px;
				z-index:5000;
				width:100%;
				height:500px;
				background-color:#c00;
				display:none;
			}
			
			object {
				display:block; /* HTML5 fix */
				position:relative;
				z-index:1000;
			}
			
		</style>
		<script>
			window.onload = function() {
				prettyPrint();
			}
		</script>
		<script type="text/javascript">
		
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientID").value=id;
				document.getElementById("episodeID").value=episodeId;
				if(epiosdeType!='opd'){
					document.getElementById("ipinst").style.display='table-row';
				} else {
					document.getElementById("ipinst").style.display='none';
				}
				if(gender != 'Male') {
					document.getElementById("obstreticHry").style.display='table-row';
					document.getElementById("menstrualH").style.display='table-row';
				}
				document.getElementById("dob").value=dob;
				if(dob != ""){
					findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
				}
				document.getElementById("gend").value=gender;
				document.getElementById("patName").value=firstName;
			}

			function getPat(){
				var patid= document.getElementById("patientID").value;
				var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+patid;
				MM_openBrWindow(url,'123','scrollbars=yes,width=1030,height=650')
			}
		
			function GetICDValueFromChild(id,purpose,code,desc) {
				if(purpose=="famHis"){
					document.getElementById("familyHistoryID").value=id;
					document.getElementById("familyHistory").value=code;
				} if(purpose  =="proDiag"){
					document.getElementById("pDiagnosisID").value=id;
					document.getElementById("provisionalDiagnosis").value=code;
					document.getElementById("provdesc").value=desc;
				} if(purpose  =="finDiag"){
					document.getElementById("fDiagnosisID").value=id;
					document.getElementById("finalDiagnosis").value=code;
					document.getElementById("finaldesc").value=desc;
				} if(purpose  =="drugs"){
					document.getElementById("drugsID").value=id;
					document.getElementById("drugs").value=id;
				}
			}

			function GetValueFromICD(idval,myVal,purpose,desc) {
				if(purpose=="famHis") {
					document.getElementById("familyHistoryID").value=idval;
					document.getElementById("familyHistory").value=myVal;
				} if(purpose=="proDiag") {
					document.getElementById("pDiagnosisID").value=idval;
					document.getElementById("provisionalDiagnosis").value=myVal;
				} if(purpose=="finDiag") {
					document.getElementById("fDiagnosisID").value=idval;
					document.getElementById("finalDiagnosis").value=myVal;
				} if(purpose=="drugs") {
					document.getElementById("drugsID").value=idval;
					document.getElementById("drugs").value=myVal;
				}
			}

			function getDrugValuesFromDrugSFS(idval,myVal,purpose,molecule,route,strength,stock) {
				if(purpose=="drugs"){
					document.getElementById("drugsID").value=idval;
					document.getElementById("drugs").value=myVal;
					document.getElementById("molecule").value=molecule;
					document.getElementById("route").value=route;
					document.getElementById("strength").value=strength;
					document.getElementById("stock").value=stock;
				}
			}

			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
		
			function validations(target){
				var patientId	=	document.patientHistory.patientID.value;
				var episodeId	=	document.patientHistory.episodeID.value;
				var ccLength	=	document.getElementById('tablelength').value;
				var pmLength	=	document.getElementById('medicaltablelength').value;
				if(patientId==""){
					alert("Enter Patient ID");
					return false;
				} if(episodeId==""){
					alert("Enter Episode ID");
					return false;
				} if (ccLength < 1) {
					alert("Enter Chief Complaints");
					return false;
				} else {
					for(i=1;i<=ccLength;i++){
						var ccStartDate 	= 	document.getElementById("startDate"+i).value;
						var ccStartHr		=	document.getElementById("startHH"+i).value;
						var ccStartMin		=	document.getElementById("startMM"+i).value;
						var ccEndDate		=	document.getElementById("endDate"+i).value;
						var ccEndHr			=	document.getElementById("endHH"+i).value;
						var ccEndMin		=	document.getElementById("endMM"+i).value;
						if(ccStartDate != "" && ccEndDate != "" ) {
							var dt1   = parseInt(ccStartDate.substring(0,2),10); 
							var mon1  = parseInt(ccStartDate.substring(3,5),10);
							var yr1   = parseInt(ccStartDate.substring(6,10),10); 
							var dt2   = parseInt(ccEndDate.substring(0,2),10); 
							var mon2  = parseInt(ccEndDate.substring(3,5),10); 
							var yr2   = parseInt(ccEndDate.substring(6,10),10); 
							var stDate = new Date(yr1, mon1-1, dt1,ccStartHr,ccStartMin,0,0); 
							var edDate = new Date(yr2, mon2-1, dt2,ccEndHr,ccEndMin,0,0); 
							if(edDate < stDate) {
								alert("Cheif compliants End Date & End Time should be Greater than Start Date & Start Time");
								document.getElementById('tab1').click();
								document.getElementById("startHH"+i).focus();
								return false;
							}
						}
					}
				}
				if(	pmLength >= 1) {
					for(i=1;i<=pmLength;i++){
						var pmStartDate 	= 	document.getElementById("mstartDate"+i).value;
						var pmStartHr		=	document.getElementById("mstartHH"+i).value;
						var pmStartMin		=	document.getElementById("mstartMM"+i).value;
						var pmEndDate		=	document.getElementById("mendDate"+i).value;
						var pmEndHr			=	document.getElementById("mendHH"+i).value;
						var pmEndMin		=	document.getElementById("mendMM"+i).value;
						if(pmStartDate != "" && pmEndDate != "" ) {
							var dt1   = parseInt(pmStartDate.substring(0,2),10); 
							var mon1  = parseInt(pmStartDate.substring(3,5),10);
							var yr1   = parseInt(pmStartDate.substring(6,10),10); 
							var dt2   = parseInt(pmEndDate.substring(0,2),10); 
							var mon2  = parseInt(pmEndDate.substring(3,5),10); 
							var yr2   = parseInt(pmEndDate.substring(6,10),10); 
							var stDate = new Date(yr1, mon1-1, dt1,pmStartHr,pmStartMin,0,0); 
							var edDate = new Date(yr2, mon2-1, dt2,pmEndHr,pmEndMin,0,0); 
							if(edDate < stDate) {
								alert("Past Medical/Surgical History End Date & End Time should be Greater than Start Date & Start Time");
								document.getElementById('tab1').click();
								document.getElementById("mstartHH"+i).focus();
								return false;
							}
						}
					}
				}
				if (document.getElementById('provisionaltablelength').value < 1 && document.getElementById('finaltablelength').value < 1){
					alert("Enter Diagnosis");
					return false;
				}
				document.patientHistory.dispatch.value	=	target;
				return true;
			}

			var wind=""; 
			function printFile(consultationId){ // patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/Prescription"+consultationId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}

			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}

			function calculatePounds(val,field){
				var pounds = Math.round(val*2.2);
				document.getElementById(field).value=pounds;
				var tlen = document.getElementById('tblGeneral').rows.length;
				var cms = 0;   
				var age = 0;
				var DOB = 0;
				DOB = document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age = document.getElementById("ageYear").value;
				}
				var ii =1;
				for(ii = 1; ii<tlen ; ii++){
					if(document.getElementById('height'+ii)!=null){
						if(document.getElementById('height'+ii).value!=""){
							cms = document.getElementById('height'+ii).value;
						}
					}
				}
				var gender = document.getElementById('gend').value;
				var bmr = 0;
				if(gender == "Male" && cms!=0 && val!=0){
					bmr =  66 + (13.7 * val) + (5 * cms) - (6.8 * age)
				}if(gender == "Female" && cms!=0 && val!=0){
					bmr =  655 + (9.6 * val)+ (1.8 * cms) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
				// BMI CALCULATION
				var bmi = 0;
				if(cms!=0 && val !=0){
					bmi = val/((cms/100)*(cms/100));
				}
				document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
			}

			function calculateWeightinKgs(value,field){
				var kgs = Math.round(value/2.2);
				document.getElementById(field).value=kgs;
				var pounds =  value;
				var tlen = document.getElementById('tblGeneral').rows.length;
				var cms = 0;
				var age = 0;
				var DOB = 0;
				DOB = document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age = document.getElementById("ageYear").value;
				}
				var ii =1;
				for(ii = 1; ii<tlen ; ii++){
					if(document.getElementById('height'+ii)!=null){
						if(document.getElementById('height'+ii).value!=""){
							cms = document.getElementById('height'+ii).value;
						}
					}
				}
				var gender = document.getElementById('gend').value;
				var bmr = 0;
				if(gender == "Male" && cms!=0 && pounds!=0){
					bmr = 66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				}if(gender == "Female" && cms!=0 && pounds!=0){
					bmr = 655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
				// BMI CALCULATION
				var bmi = 0;
				if(cms!=0 && kgs !=0){
					bmi = kgs/((cms/100)*(cms/100));
				}
				document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
			}

			function calculateCmsFromFeets(feet,inch,centimeters) {
				var cms = document.getElementById(centimeters).value;
				var f = document.getElementById(feet).value;
				document.getElementById(centimeters).value =0;
				document.getElementById(centimeters).value =Math.round(((document.getElementById(inch).value)*2.54)+(f*30.48));
				cms = document.getElementById(centimeters).value;
				var tlen = document.getElementById('tblGeneral').rows.length;
				var wt = 0;
				var age = 0;
				var DOB = 0;
				DOB = document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age = document.getElementById("ageYear").value;
				}
				var ii =1;
				for(ii = 1; ii<tlen ; ii++){
					if(document.getElementById('weightPounds'+ii)!=null){
						if(document.getElementById('weightPounds'+ii).value!=""){
							wt = document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender = document.getElementById('gend').value;
				var bmr = 0;
				if(gender == "Male" && cms!=0 && wt!=0){
					bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
				}if(gender == "Female" && cms!=0 && wt!=0){
					bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
				// BMI CALCULATION
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
			}

			function calculateCmsFromInches(feet,inch,centimeters){
				var inches = document.getElementById(inch).value;
				var cms = 0;
				if(inches!=""){
					if(parseInt(inches)<=11){
						cms = document.getElementById(centimeters).value;
						document.getElementById(centimeters).value =0;
						document.getElementById(centimeters).value =Math.round(((document.getElementById(feet).value)*30.48)+(inches*2.54)); 
					}else{
						alert("please enter Inches lessthan or equals to 11");
						document.getElementById(inch).focus();
					}
				}
				cms = document.getElementById(centimeters).value;
				var tlen = document.getElementById('tblGeneral').rows.length;
				var wt = 0;   
				var age = 0;
				var DOB = 0;
				DOB = document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age = document.getElementById("ageYear").value;
				}
				var ii =1;
				for(ii = 1; ii<tlen ; ii++){
					if(document.getElementById('weightPounds'+ii)!=null){
						if(document.getElementById('weightPounds'+ii).value!=""){
							wt = document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender = document.getElementById('gend').value;
				var bmr = 0;
				if(gender == "Male" && cms!=0 && wt!=0){
					bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
				}if(gender == "Female" && cms!=0 && wt!=0){
					bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
				// BMI CALCULATION
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
			}
		 
			function calculateFeetInchesFromCms(centimeters,feet,inches){
				var cms = centimeters;
				var value =parseInt(cms/30.48);
				var num = Math.round(cms%30.48);
				num = Math.round(num/2.54);
				if(num==12){
					num = 0;
					value = value + 1;
				}
				document.getElementById(feet).value = value;
				document.getElementById(inches).value = num;
				var tlen = document.getElementById('tblGeneral').rows.length;
				var wt = 0;   
				var age = 0;
				var DOB = 0;
				DOB = document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age = document.getElementById("ageYear").value;
				}
				var ii =1;
				for(ii = 1; ii<tlen ; ii++){
					if(document.getElementById('weightPounds'+ii)!=null){
						if(document.getElementById('weightPounds'+ii).value!=""){
							wt = document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender = document.getElementById('gend').value;
				var bmr = 0;
				if(gender == "Male" && cms!=0 && wt!=0){
					bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
				}if(gender == "Female" && cms!=0 && wt!=0){
					bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
				// BMI CALCULATION
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
			}
		
			$(document).ready(function(){
				$("#patientHistory").validationEngine();
				document.getElementById('prescription').disabled = true;
		<%		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails"); %>
				document.getElementById("favUser").value = '<%=user.getUserId()%>';
		<%		if(request.getAttribute("ConsultationId")!=null) {
					String id = request.getAttribute("ConsultationId").toString(); %>
					printFile('<%=id%>');
		<%		} if(request.getAttribute("conStatus")!=null) {
					String dcID = (String)request.getAttribute("conStatus");	%>
					document.getElementById('tempId').value = '<%=(String)request.getAttribute("conStatus")%>';
					jQuery.blockUI( {
						theme:     true,
						title:    'Clinical Record',
						message:  "Clinical Record Created Successfully with ID : "+'<%=(String)request.getAttribute("conStatus")%>',
						timeout:   2000
					});
					document.getElementById('prescription').disabled = false;
		<%		} if(request.getAttribute("episodeBean") != null) {
					EpisodeDetailsTbl ed 						=	(EpisodeDetailsTbl)request.getAttribute("episodeBean");	%>
					document.getElementById('patientID').value	=	'<%=ed.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById('episodeID').value	=	'<%=ed.getEpisodeId()%>';
					document.getElementById("temp").style.display = "none";
		<%			if(!ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")) { %>
						document.getElementById("obstreticHry").style.display	=	'table-row';
						document.getElementById("menstrualH").style.display		=	'table-row';
		<%			}	%>
					var dob 									=	'<%=sdf.format(ed.getPatientDetailsTbl().getDob())%>';
					document.getElementById("dob").value		=	dob;
					if(dob != "") {
						findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
					}
					document.getElementById("gend").value		=	'<%=ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					document.getElementById("patName").value	= 	'<%=ed.getPatientDetailsTbl().getFirstName()%>';
		<%		}	%>
				document.getElementById('tab1').click();
			});
			
		</script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Clinical Record</h3>
				</div> 
				<form name="patientHistory" id="patientHistory"  action="saveclinicalrecord.do" method="post" encType="multipart/form-data">
					<div class="webfx-main-body">
						<!-- begin tab pane -->
						<div class="tab-pane" id="article-tab">
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF PATIENT HISTORY  -->
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Patient History</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
								
									function checkStartDate(stDate,endDate,row) {
										if(document.getElementById(endDate+row).value != "") {
											checkDateValid(stDate,endDate,row);
										}
									}
			
									function checkEndDate(stDate,endDate,row) {
										if(document.getElementById(stDate+row).value != "") {
											checkDateValid(stDate,endDate,row);
										} else {
											alert("First Select Start Date");
											document.getElementById(endDate+row).value = "";
										}
									}
			
									function checkDateValid(stDate,endDate,row){
										var ft = document.getElementById(stDate+row).value;
										var tt = document.getElementById(endDate+row).value;
										var fdate = new Date();
										var frmArr = ft.split("/");
										fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
										var tDate = new Date();
										var toArr = tt.split("/");
										tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
										if(tDate.getTime() < fdate.getTime()){
											alert("End date should be greater than start date");
											document.getElementById(endDate+row).value = "";
											document.getElementById(endDate+row).focus();
											return false;
										}	
									}
			
									function checkTimes(stDate,endDate,stHr,stMin,endHr,endMin,row) {
										if(document.getElementById(stDate+row).value != "" && document.getElementById(endDate+row).value != "" ) {
											var ccStartDate = 	document.getElementById(stDate+row).value;
											var ccEndDate	=	document.getElementById(endDate+row).value;
											var dt1   		= 	parseInt(ccStartDate.substring(0,2),10); 
											var mon1  		= 	parseInt(ccStartDate.substring(3,5),10);
											var yr1   		= 	parseInt(ccStartDate.substring(6,10),10); 
											var dt2   		= 	parseInt(ccEndDate.substring(0,2),10); 
											var mon2  		= 	parseInt(ccEndDate.substring(3,5),10); 
											var yr2  		=	parseInt(ccEndDate.substring(6,10),10);
											var stDate 		= 	new Date(yr1, mon1-1, dt1,document.getElementById(stHr+row).value,document.getElementById(stMin+row).value,0,0); 
											var edDate 		= 	new Date(yr2, mon2-1, dt2,document.getElementById(endHr+row).value,document.getElementById(endMin+row).value,0,0); 
											if(edDate < stDate) {
												alert("End Date & End Time should be Greater than Start Date & Start Time");
												document.getElementById(stHr+row).focus();
												return false;
											}
										}
									}

									function addRowToPTable() {
										var flag="false";
										if(document.getElementById('chiefComplaint').value==""){
											alert("Select Chief Complaints");
											flag = "true";
										}
										if (document.getElementById('tablelength').value>=1) {
											var a=document.getElementById('tablelength').value;
											var b;
											for(b=1;b<=a;b++){
												if( (document.getElementById('hcheifComplaints'+b).value) ==	(document.getElementById('chiefComplaint').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblPatient').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblPatient');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
											$(row).addClass('hder'); 
											var cheif= document.getElementById('chiefComplaint').value;
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Chief Complaints');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('History');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Description');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(4);
												var textNode = document.createTextNode('Start Date');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(5);
												var textNode = document.createTextNode('Start Time');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(6);
												var textNode = document.createTextNode('End Date');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(7);
												var textNode = document.createTextNode('End Time');
												cell8.appendChild(textNode);
												//Delete button
												var cell9 = row.insertCell(8);
												var textNode = document.createTextNode('Delete');
												cell9.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('tablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="sno"+iteration;
												el0.name="sno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hcheifComplaints' + iteration;
												el2h.id = 'hcheifComplaints' + iteration;
												el2h.value = document.getElementById('chiefComplaint').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'cheifComplaints' + iteration;
												el2.id = 'cheifComplaints' + iteration;
												el2.size = 15;
												el2.disabled = true;
												el2.readOnly=true;
												el2.setAttribute('class','input_field_medium');
												getClinicalDescriptionFromId(document.getElementById('chiefComplaint').value,'cheifComplaints','cheifComplaints',iteration);
												cell2.appendChild(el2); 
												cell2.appendChild(el2h); 
												// create a new cell  --3
												var cell3 = row.insertCell(2);
												var el3 = document.createElement('select') ;
												el3.name = 'history' + iteration;
												el3.id = 'history' + iteration;
												el3.setAttribute('class','input_field_color');
												var objOption = document.createElement('option');
												objOption.text="Select"; 
												objOption.value="";
												el3.options.add(objOption)
												cell3.appendChild(el3);
												// create a new cell   --4
												var cell4 = row.insertCell(3);
												var el4 = document.createElement('textarea');
												el4.name = 'description' + iteration;
												el4.id = 'description' + iteration;
												el4.cols = 8;
												el4.style.width ='178px';
												el4.style.height= '27px';
												el4.style.overflow="auto";
												el4.setAttribute('class','input_field_color');
												cell4.appendChild(el4);
												// create a new cell   --5
												var cell5 = row.insertCell(4);
												var el5 = document.createElement('input');
												el5.type = 'text';
												el5.name = 'startDate' + iteration;
												el5.id = 'startDate' + iteration;
												el5.setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker ');
												el5.value="";
												el5.size = 11;
												el5.onblur=function (){return checkStartDate('startDate','endDate',iteration)};
												cell5.appendChild(el5);
												// create a new cell   --6
												var cell6 = row.insertCell(5);
												var el6 = document.createElement('select') ;
												el6.name = 'startHH' + iteration;
												el6.id = 'startHH' + iteration;
												el6.setAttribute('class','input_field_color');
												for(i=0;i<24;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i; 
													objOption0.value=i;
													el6.options.add(objOption0)
												}
												var el6a = document.createElement('select') ;
												el6a.name = 'startMM' + iteration;
												el6a.id = 'startMM' + iteration;
												el6a.setAttribute('class','input_field_color');
												for(i=0;i<60;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el6a.options.add(objOption0)
												}
												cell6.appendChild(el6);
												cell6.appendChild(el6a);
												// create a new cell   --7
												var cell7 = row.insertCell(6);
												var el7 = document.createElement('input');
												el7.type = 'text';
												el7.name = 'endDate' + iteration;
												el7.id = 'endDate' + iteration;
												el7.setAttribute('class','input_field_medium validate[custom[custdate],future[#startDate'+iteration+'],past[now]] text-input datepicker ');
												el7.size = 11;
												cell7.appendChild(el7);
												// create a new cell   --8
												var cell8 = row.insertCell(7);
												var el8 = document.createElement('select') ;
												el8.name = 'endHH' + iteration;
												el8.id = 'endHH' + iteration;
												el8.setAttribute('class','input_field_color');
												for(i=0;i<24;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el8.options.add(objOption0)
												}
												el8.onchange=function (){return checkTimes('startDate','endDate','startHH','startMM','endHH','endMM',iteration)};
												var el8a = document.createElement('select') ;
												el8a.name = 'endMM' + iteration;
												el8a.id = 'endMM' + iteration;
												el8a.setAttribute('class','input_field_color');
												for(i=0;i<60;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el8a.options.add(objOption0)
												}
												el8a.onchange=function (){return checkTimes('startDate','endDate','startHH','startMM','endHH','endMM',iteration)};
												cell8.appendChild(el8);
												cell8.appendChild(el8a);
												//changes
												var cell9 = row.insertCell(8);
												var el9 = document.createElement('img');
												//el9.type = 'image';
												el9.name = 'del' + iteration;
												el9.id = 'del' + iteration;
												el9.src="images/delete.png";
												el9.onclick = function(){deleteRecordFromPTable(iteration)};
												cell9.appendChild(el9);
											}
											getHistory(document.getElementById('chiefComplaint').value,'history');
										}
										dynCalendar(iteration);
										$("#patientHistory").validationEngine();
									}
									
									function deleteRecordFromPTable(index) {
										document.getElementById('del' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('del' + index).onclick			=	function(){deleteRecordFromPTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('tablelength').value;
														document.getElementById("tblPatient").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hcheifComplaints'+i).id	=	'hcheifComplaints' + j;
																document.getElementById('hcheifComplaints'+j).name	=	'hcheifComplaints' + j;
																document.getElementById('cheifComplaints'+i).id		=	'cheifComplaints' + j;
																document.getElementById('cheifComplaints'+j).name	=	'cheifComplaints' + j;
																document.getElementById('history' + i).id			=	'history' + j;
																document.getElementById('history' + j).name			=	'history' + j;
																document.getElementById('description' + i).id		=	'description' + j;
																document.getElementById('description' + j).name		=	'description' + j;
																document.getElementById('startDate' + i).id			=	'startDate' + j;
																document.getElementById('startDate' + j).name		=	'startDate' + j;
																document.getElementById('startDate' + j).onblur		=   function (){return checkStartDate('startDate','endDate',j)};
																document.getElementById('startHH' + i).id			=	'startHH' + j;
																document.getElementById('startHH' + j).name			=	'startHH' + j;
																document.getElementById('startMM' + i).id			=	'startMM' + j;
																document.getElementById('startMM' + j).name			=	'startMM' + j;
																document.getElementById('endDate' + i).id			=	'endDate' + j;
																document.getElementById('endDate' + j).name			=	'endDate' + j;
																document.getElementById('endDate' + j).setAttribute('class','input_field_medium validate[custom[custdate],future[#startDate'+j+'],past[now]] text-input datepicker ');
																document.getElementById('endHH' + i).id				=	'endHH' + j;
																document.getElementById('endHH' + j).name			=	'endHH' + j;
																document.getElementById('endHH' + j).onchange		=	function (){return checkTimes('startDate','endDate','startHH','startMM','endHH','endMM',j)};
																document.getElementById('endMM' + i).id				=	'endMM' + j;
																document.getElementById('endMM' + j).name			=	'endMM' + j;
																document.getElementById('endMM' + j).onchange		=	function (){return checkTimes('startDate','endDate','startHH','startMM','endHH','endMM',j)};
																document.getElementById('del' + i).id				=	'del' + j;
																document.getElementById('del' + j).name				=	'del' + j;
																document.getElementById('sno' + i).id				=	'sno' + j;
																document.getElementById('sno' + j).name				=	'sno' + j;
																document.getElementById('sno' + j).innerHTML 		=	j;
																document.getElementById('del' + j).onclick			=	function(){deleteRecordFromPTable(j)};
																reArangeId(j);
																dynCalendar(j);
															}(i));
																
														}
														document.getElementById('tablelength').value				=	length-1;
														if(document.getElementById('tablelength').value == 0) {
															document.getElementById("tblPatient").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('tablelength').value != 0){
														document.getElementById('del' + index).onclick			=	function(){deleteRecordFromPTable(index)};
													}
												}
											});
									}

									//Detaching calender from the row.
									function reArangeId(num){
										$('#startDate'+num).datepicker("destroy");										
									}

									function dynCalendar(num) {
										$('#startDate'+num).datepicker({
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
										$('#endDate'+num).datepicker({
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
									}

									//	Adding rows to medical history table
									function addRowToMedicalTable() {
										var flag="false";
										if(document.getElementById('surgicalHistory').value == "default"){
											alert("Select Past Medical / Surgical History");
											flag = "true";
										}	
										if (document.getElementById('medicaltablelength').value>=1)	{
											var a=document.getElementById('medicaltablelength').value;
											var b;
											for(b=1;b<=a;b++){
												if( (document.getElementById('hsurgicalHistorys'+b).value) == 	(document.getElementById('surgicalHistory').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblMedical').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblMedical');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('surgicalHistory').value;
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Medical History');
												cell2.appendChild(textNode);
												var cell4 = row.insertCell(2);
												var textNode = document.createTextNode('Description');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(3);
												var textNode = document.createTextNode('Start Date');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(4);
												var textNode = document.createTextNode('Start Time');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(5);
												var textNode = document.createTextNode('End Date');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(6);
												var textNode = document.createTextNode('End Time');
												cell8.appendChild(textNode);
												//Delete button
												var cell9 = row.insertCell(7);
												var textNode = document.createTextNode('Delete');
												cell9.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('medicaltablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="medSno"+iteration;
												el0.name="medSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hsurgicalHistorys' + iteration;
												el2h.id = 'hsurgicalHistorys' + iteration;
												el2h.value = document.getElementById('surgicalHistory').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'surgicalHistorys' + iteration;
												el2.id = 'surgicalHistorys' + iteration;
												el2.setAttribute('class','input_field_medium');
												el2.size = 30;
												el2.readOnly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('surgicalHistory').value,'surgicalHistorys','surgicalHistorys',iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h); 
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('textarea');
												el4.name = 'mdescription' + iteration;
												el4.id = 'mdescription' + iteration;
												el4.cols = 8;
												cell4.appendChild(el4); 
												el4.style.width ='178px';
												el4.style.height= '27px';
												el4.style.overflow="auto";
												el4.setAttribute('class','input_field_color');
												// create a new cell   --4
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('input');
												el5.type = 'text';
												el5.name = 'mstartDate' + iteration;
												el5.id = 'mstartDate' + iteration;
												el5.setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker ');
												el5.size = 10;
												cell5.appendChild(el5);
												// create a new cell   --5
												var cell6 = row.insertCell(4);
												var el6 = document.createElement('select');
												el6.onchange=function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',iteration)};
												el6.name = 'mstartHH' + iteration;
												el6.id = 'mstartHH' + iteration;
												el6.setAttribute('class','input_field_color');
												for(i=0;i<24;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el6.options.add(objOption0)
												}
												var el6a = document.createElement('select');
												el6a.onchange=function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',iteration)};
												el6a.name = 'mstartMM' + iteration;
												el6a.id = 'mstartMM' + iteration;
												for(i=0;i<60;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el6a.options.add(objOption0)
												}	
												cell6.appendChild(el6);
												cell6.appendChild(el6a);
												// create a new cell   --6
												var cell7 = row.insertCell(5);
												var el7 = document.createElement('input');
												el7.type = 'text';
												el7.name = 'mendDate' + iteration;
												el7.id = 'mendDate' + iteration;
												el7.size = 11;
												el7.setAttribute('class','input_field_medium validate[custom[custdate],future[#mstartDate'+iteration+'],past[now]] text-input datepicker ');
												el7.onblur=function (){return checkEndDate('mstartDate','mendDate',iteration)};
												cell7.appendChild(el7);
												// create a new cell   --7
												var cell8 = row.insertCell(6);
												var el8 = document.createElement('select');
												el8.onchange=function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',iteration)};
												el8.name = 'mendHH' + iteration;
												el8.id = 'mendHH' + iteration;
												el8.setAttribute('class','input_field_color');
												for(i=0;i<24;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el8.options.add(objOption0)
												}
												var el8a = document.createElement('select');
												el8a.onchange=function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',iteration)};
												el8a.name = 'mendMM' + iteration;
												el8a.id = 'mendMM' + iteration;
												el8a.setAttribute('class','input_field_color');
												for(i=0;i<60;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el8a.options.add(objOption0);
												}
												cell8.appendChild(el8);
												cell8.appendChild(el8a);
												//create a cell for delete
												var cell9 = row.insertCell(7);
												var el9 = document.createElement('img');
												el9.name = 'mdel' + iteration;
												el9.id = 'mdel' + iteration;
												el9.src="images/delete.png";
												el9.onclick = function(){deleteRecordFromMedicalTable(iteration)};
												cell9.appendChild(el9);
											}
										}
										mDynCalendar(iteration);
										$("#patientHistory").validationEngine();
									}
									
									//Deleting Record From Medical Table
									function deleteRecordFromMedicalTable(index) {
										document.getElementById('mdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('mdel' + index).onclick			=	function(){deleteRecordFromMedicalTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('medicaltablelength').value;
														document.getElementById("tblMedical").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('medSno' + i).id			=	'medSno' + j;
																document.getElementById('medSno' + j).name			=	'medSno' + j;
																document.getElementById('medSno' + j).innerHTML 	=	j;
																document.getElementById('hsurgicalHistorys'+i).id	=	'hsurgicalHistorys' + j;
																document.getElementById('hsurgicalHistorys'+j).name	=	'hsurgicalHistorys' + j;
																document.getElementById('surgicalHistorys'+i).id	=	'surgicalHistorys' + j;
																document.getElementById('surgicalHistorys'+j).name	=	'surgicalHistorys' + j;
																document.getElementById('mdescription' + i).id		=	'mdescription' + j;
																document.getElementById('mdescription' + j).name	=	'mdescription' + j;
																document.getElementById('mstartDate' + i).id		=	'mstartDate' + j;
																document.getElementById('mstartDate' + j).name		=	'mstartDate' + j;
																document.getElementById('mstartHH' + i).id			=	'mstartHH' + j;
																document.getElementById('mstartHH' + j).name		=	'mstartHH' + j;
																document.getElementById('mstartHH' + j).onchange	=	function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',j)};
																document.getElementById('mstartMM' + i).id			=	'mstartMM' + j;
																document.getElementById('mstartMM' + j).name		=	'mstartMM' + j;
																document.getElementById('mstartMM' + j).onchange	=	function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',j)};
																document.getElementById('mendDate' + i).id			=	'mendDate' + j;
																document.getElementById('mendDate' + j).name		=	'mendDate' + j;
																document.getElementById('mendDate' + j).setAttribute('class','input_field_medium validate[custom[custdate],future[#mstartDate'+j+'],past[now]] text-input datepicker ');
																document.getElementById('mendDate' + j).onblur		=	function (){return checkEndDate('mstartDate','mendDate',j)};
																document.getElementById('mendHH' + i).id			=	'mendHH' + j;
																document.getElementById('mendHH' + j).name			=	'mendHH' + j;
																document.getElementById('mendHH' + j).onchange		=	function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',j)};
																document.getElementById('mendMM' + i).id			=	'mendMM' + j;
																document.getElementById('mendMM' + j).name			=	'mendMM' + j;
																document.getElementById('mendMM' + j).onchange		=	function (){return checkTimes('mstartDate','mendDate','mstartHH','mstartMM','mendHH','mendMM',j)};
																document.getElementById('mdel' + i).id				=	'mdel' + j;
																document.getElementById('mdel' + j).name			=	'mdel' + j;
																document.getElementById('mdel' + j).onclick			=	function(){deleteRecordFromMedicalTable(j)};
																mreArangeId(j);
																mDynCalendar(j);
															}(i));	
														}
														document.getElementById('medicaltablelength').value				=	length-1;
														if(document.getElementById('medicaltablelength').value == 0) {
															document.getElementById("tblMedical").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('medicaltablelength').value != 0){
														document.getElementById('mdel' + index).onclick			=	function(){deleteRecordFromMedicalTable(index)};
													}
												}
											});
									}
									
									function mreArangeId(num){
										$('#mstartDate'+num).datepicker("destroy");										
									}
									function mDynCalendar(num) {
										$('#mstartDate'+num).datepicker({
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
										$('#mendDate'+num).datepicker({
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
									}
									
									//	Adding rows to family history table
									function addRowToFamilyTable() {
										var flag="false";
										if(document.getElementById('familyHistory').value == ""){
											alert("Select Family History");
											flag = "true";
										}
										if (document.getElementById('familytablelength').value>=1){
											var a=document.getElementById('familytablelength').value;
											var b;
											for(b=1;b<=a;b++){
												if( (document.getElementById('hfamilyHistorys'+b).value) == (document.getElementById('familyHistoryID').value) ){
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblFamily').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblFamily');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder'); 
											var cheif= document.getElementById('familyHistory').value;
											var flag="flase";
											if(mlastRow==-1){
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Family History');
												cell2.appendChild(textNode);
												var cell4 = row.insertCell(2);
												var textNode = document.createTextNode('Relation');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(3);
												var textNode = document.createTextNode('Description');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(4);
												var textNode = document.createTextNode('Delete');
												cell6.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('familytablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="famSno"+iteration;
												el0.name="famSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
										 		var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hfamilyHistorys' + iteration;
												el2h.id = 'hfamilyHistorys' + iteration;
												el2h.value = document.getElementById('familyHistoryID').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'familyHistorys' + iteration;
												el2.id = 'familyHistorys' + iteration;
												el2.setAttribute('class','input_field_medium');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												el2.value= document.getElementById('familyHistory').value;
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('select');
												el4.name = 'relation' + iteration;
												el4.id = 'relation' + iteration;
												el4.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el4.options.add(objOption0)
												var objOption = document.createElement('option');
												objOption.text="Brother";
												objOption.value="Brother";
												el4.options.add(objOption)
												var objOption1 = document.createElement('option');
												objOption1.text="Daughter";
												objOption1.value="Daughter";
												el4.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="Father";
												objOption2.value="Father";
												el4.options.add(objOption2)
												var objOption3 = document.createElement('option');
												objOption3.text="Father in law";
												objOption3.value="Father in law";
												el4.options.add(objOption3)
												var objOption3 = document.createElement('option');
												objOption3.text="Grand Father";
												objOption3.value="Grand Father";
												el4.options.add(objOption3)
												var objOption4 = document.createElement('option');
												objOption4.text="Grand Mother";
												objOption4.value="Grand Mother";
												el4.options.add(objOption4)
												var objOption5 = document.createElement('option');
												objOption5.text="Mother";
												objOption5.value="Mother";
												el4.options.add(objOption5)
												var objOption6 = document.createElement('option');
												objOption6.text="Mother in law";
												objOption6.value="Mother in law";
												el4.options.add(objOption6)
												var objOption7 = document.createElement('option');
												objOption7.text="Self";
												objOption7.value="Self";
												el4.options.add(objOption7)
												var objOption8 = document.createElement('option');
												objOption8.text="Sister";
												objOption8.value="Sister";
												el4.options.add(objOption8)
												var objOption9 = document.createElement('option');
												objOption9.text="Son"; 
												objOption9.value="Son";
												el4.options.add(objOption9)
												cell4.appendChild(el4);
												// create a new cell   --4
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('textarea');
												el5.name = 'fdescription' + iteration;
												el5.id = 'fdescription' + iteration;
												el5.style.width ='400px';
												el5.style.height= '32px';
												el5.style.overflow="auto";
												el5.setAttribute('class','input_field_color');
												el5.style.overflow="auto";
												cell5.appendChild(el5);
												// create a new cell for delete
												var cell6 = row.insertCell(4);
												var el6 = document.createElement('img');
												el6.name = 'fdel' + iteration;
												el6.id = 'fdel' + iteration;
												el6.src="images/delete.png";
												el6.onclick = function(){deleteRecordFromFamilyTable(iteration)};
												cell6.appendChild(el6);
											}
										}
									}
									
									//Delete Row from family table
									function deleteRecordFromFamilyTable(index) {
										document.getElementById('fdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('fdel' + index).onclick			=	function(){deleteRecordFromFamilyTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('familytablelength').value;
														document.getElementById("tblFamily").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hfamilyHistorys'+i).id		=	'hfamilyHistorys' + j;
																document.getElementById('hfamilyHistorys'+j).name	=	'hfamilyHistorys' + j;
																document.getElementById('familyHistorys'+i).id		=	'familyHistorys' + j;
																document.getElementById('familyHistorys'+j).name	=	'familyHistorys' + j;
																document.getElementById('relation' + i).id			=	'relation' + j;
																document.getElementById('relation' + j).name		=	'relation' + j;
																document.getElementById('fdescription' + i).id		=	'fdescription' + j;
																document.getElementById('fdescription' + j).name	=	'fdescription' + j;
																document.getElementById('fdel' + i).id				=	'fdel' + j;
																document.getElementById('fdel' + j).name			=	'fdel' + j;
																document.getElementById('famSno' + i).id			=	'famSno' + j;
																document.getElementById('famSno' + j).name			=	'famSno' + j;
																document.getElementById('famSno' + j).innerHTML 	=	j;
																document.getElementById('fdel' + j).onclick			=	function(){deleteRecordFromFamilyTable(j)};
															}(i));	
														}
														document.getElementById('familytablelength').value				=	length-1;
														if(document.getElementById('familytablelength').value == 0) {
															document.getElementById("tblFamily").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('familytablelength').value != 0){
														document.getElementById('fdel' + index).onclick			=	function(){deleteRecordFromFamilyTable(index)};
													}
												}
											});
										}

									
									//	Adding rows to personal history table
									function addRowToPersonalTable(){
										var flag="false";
										if(document.getElementById('personalHistory').value == "default"){
											alert("Select Personal History");
											flag = "true";
										}
										if (document.getElementById('personaltablelength').value>=1){
											var a=document.getElementById('personaltablelength').value;
											var b;
											for(b=1;b<=a;b++){
												if( (document.getElementById('hpersonalHistorys'+b).value) == 	(document.getElementById('personalHistory').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblPersonal').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblPersonal');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('personalHistory').value;
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Personal History');
												cell2.appendChild(textNode);
												var cell5 = row.insertCell(2);
												var textNode = document.createTextNode('Description');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(3);
												var textNode = document.createTextNode('Years');
												cell6.appendChild(textNode);
												var cell4 = row.insertCell(4);
												var textNode = document.createTextNode('Months');
												cell4.appendChild(textNode);
												var cell7 = row.insertCell(5);
												var textNode = document.createTextNode('Quantity (ml)');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(6);
												var textNode = document.createTextNode('Diet');
												cell8.appendChild(textNode);
												var cell9 = row.insertCell(7);
												var textNode = document.createTextNode('Delete');
												cell9.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('personaltablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="pSno"+iteration;
												el0.name="pSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var pHis = document.getElementById('personalHistory').value;
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hpersonalHistorys' + iteration;
												el2h.id = 'hpersonalHistorys' + iteration;
												el2h.value = document.getElementById('personalHistory').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'personalHistorys' + iteration;
												el2.id = 'personalHistorys' + iteration;
												el2.setAttribute('class','input_field_medium');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('personalHistory').value,'personalHistorys','personalHistorys',iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell5 = row.insertCell(2);
												var el5 = document.createElement('textarea');
												el5.name = 'pdescription' + iteration;
												el5.id = 'pdescription' + iteration;
												el5.style.width ='220px';
												el5.style.height= '27px';
												el5.style.overflow="auto";
												el5.setAttribute('class','input_field_color');
												el5.rows = 2;
												el5.cols = 10;
												el5.style.overflow="auto";
												cell5.appendChild(el5);
												// create a new cell   --5
												var cell6 = row.insertCell(3);
												var el6 = document.createElement('select') ;
												el6.name = 'peryears' + iteration;
												el6.id = 'peryears' + iteration;
												el6.setAttribute('class','input_field_color');
												for(i=0;i<20;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i;
													objOption0.value=i;
													el6.options.add(objOption0)
												}
												if(pHis=="1003" || pHis=="1005" || pHis=="1006" || pHis=="1007"){
													el6.readonly = true;
													el6.disabled=true;
												}
												cell6.appendChild(el6);
												// create a new cell   --4
												var cell4 = row.insertCell(4);
												var el4 = document.createElement('select');
												el4.name = 'permonths' + iteration;
												el4.id = 'permonths' + iteration;
												el4.setAttribute('class','input_field_color');
												for(i=0;i<12;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el4.options.add(objOption0)
												}
												if(pHis=="1003" || pHis=="1005" || pHis=="1006" || pHis=="1007"){
													el4.readonly = true;
													el4.disabled = true;
												}
												cell4.appendChild(el4);
												// create a new cell   --6
												var cell7 = row.insertCell(5);
												var el7 = document.createElement('input');
												el7.type = 'text';
												el7.name = 'quantity' + iteration;
												el7.id = 'quantity' + iteration;
												el7.setAttribute('class','input_field_medium validate[custom[onlyNumbers],maxSize[3]] text-input datepicker ');
												el7.size = 11;
												el7.maxLength = 3;
												if(pHis=="1001" || pHis=="1002" || pHis=="1003" || pHis=="1005" || pHis=="1006" || pHis=="1007"){
													el7.readonly = true;
													el7.disabled=true;
												}
												cell7.appendChild(el7);
												// create a new cell   --7
												var cell8 = row.insertCell(6);
												var el8 = document.createElement('select') ;
												el8.name = 'diet' + iteration;
												el8.id = 'diet' + iteration;
												el8.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text=""; 
												objOption0.value="";
												el8.options.add(objOption0)  
												var objOption = document.createElement('option');
												objOption.text="Veg";
												objOption.value="Veg";
												el8.options.add(objOption)
												var objOption1 = document.createElement('option') ;
												objOption1.text="Non-Veg";
												objOption1.value="Non-Veg";
												el8.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Mixed";
												objOption2.value="Mixed";
												el8.options.add(objOption2)
												if(pHis=="1001" || pHis=="1002" || pHis=="1004" || pHis=="1005" || pHis=="1006" || pHis=="1007"){
													el8.readonly = true;
													el8.disabled=true;
												}
												cell8.appendChild(el8);
												//create a cell for delete
												var cell9 = row.insertCell(7);
												var el9 = document.createElement('img');
												el9.name = 'pdel' + iteration;
												el9.id = 'pdel' + iteration;
												el9.src="images/delete.png";
												el9.onclick = function(){deleteRecordFromPersonalTable(iteration)};
												cell9.appendChild(el9);
											}
										}
										$("#patientHistory").validationEngine();
									}
									
									//Delete record from Personal table
									function deleteRecordFromPersonalTable(index) {
										document.getElementById('pdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('pdel' + index).onclick			=	function(){deleteRecordFromPersonalTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('personaltablelength').value;
														document.getElementById("tblPersonal").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hpersonalHistorys'+i).id	=	'hpersonalHistorys' + j;
																document.getElementById('hpersonalHistorys'+j).name	=	'hpersonalHistorys' + j;
																document.getElementById('personalHistorys'+i).id	=	'personalHistorys' + j;
																document.getElementById('personalHistorys'+j).name	=	'personalHistorys' + j;
																document.getElementById('pdescription' + i).id		=	'pdescription' + j;
																document.getElementById('pdescription' + j).name	=	'pdescription' + j;
																document.getElementById('peryears' + i).id			=	'peryears' + j;
																document.getElementById('peryears' + j).name		=	'peryears' + j;
																document.getElementById('permonths' + i).id			=	'permonths' + j;
																document.getElementById('permonths' + j).name		=	'permonths' + j;
																document.getElementById('quantity' + i).id			=	'quantity' + j;
																document.getElementById('quantity' + j).name		=	'quantity' + j;
																document.getElementById('diet' + i).id				=	'diet' + j;
																document.getElementById('diet' + j).name			=	'diet' + j;
																document.getElementById('pdel' + i).id				=	'pdel' + j;
																document.getElementById('pdel' + j).name			=	'pdel' + j;
																document.getElementById('pSno' + i).id				=	'pSno' + j;
																document.getElementById('pSno' + j).name			=	'pSno' + j;
																document.getElementById('pSno' + j).innerHTML 		=	j;
																document.getElementById('pdel' + j).onclick			=	function(){deleteRecordFromPersonalTable(j)};
															}(i));	
														}
														document.getElementById('personaltablelength').value				=	length-1;
														if(document.getElementById('personaltablelength').value == 0) {
															document.getElementById("tblPersonal").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('personaltablelength').value != 0){
														document.getElementById('pdel' + index).onclick			=	function(){deleteRecordFromPersonalTable(index)};
													}
												}
											});
									}
									
									//	Adding rows to occupational history table
									function addRowToOccupationalTable(){
										var flag="false";
										if(document.getElementById('occupationalHistory').value == "default"){
											alert("Select Occupational History");
											flag = "true";
										}
										if (document.getElementById('occupationaltablelength').value>=1){
											var a=document.getElementById('occupationaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( (document.getElementById('hoccupationalHistorys'+b).value) == (document.getElementById('occupationalHistory').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblOccupational').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblOccupational');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('occupationalHistory').value;
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Occupational History');
												cell2.appendChild(textNode);
												var cell4 = row.insertCell(2);
												var textNode = document.createTextNode('Description');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(3);
												var textNode = document.createTextNode('Delete');
												cell5.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('occupationaltablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="oSno"+iteration;
												el0.name="oSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hoccupationalHistorys' + iteration;
												el2h.id = 'hoccupationalHistorys' + iteration;
												el2h.value = document.getElementById('occupationalHistory').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'occupationalHistorys' + iteration;
												el2.id = 'occupationalHistorys' + iteration;
												el2.setAttribute('class','input_field_medium');
												el2.size = 75;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('occupationalHistory').value,'occupationalHistorys','occupationalHistorys',iteration);
												cell2.appendChild(el2); 
												cell2.appendChild(el2h); 
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('textarea');
												el4.name = 'ocdescription' + iteration;
												el4.id = 'ocdescription' + iteration;
												el4.style.width ='300px';
												el4.style.height= '32px';
												el4.style.overflow="auto";
												el4.setAttribute('class','input_field_color');
												el4.cols = 8;
												el4.style.overflow="auto";
												cell4.appendChild(el4); 
												// create a new cell for delete
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('img');
												el5.name = 'odel' + iteration;
												el5.id = 'odel' + iteration;
												el5.src="images/delete.png";
												el5.onclick = function(){deleteRecordFromOccupationalTable(iteration)};
												cell5.appendChild(el5);
											}
										}
									}

									//Delete record from occupational table
									function deleteRecordFromOccupationalTable(index) {
										document.getElementById('odel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('odel' + index).onclick			=	function(){deleteRecordFromOccupationalTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('occupationaltablelength').value;
														document.getElementById("tblOccupational").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hoccupationalHistorys'+i).id		=	'hoccupationalHistorys' + j;
																document.getElementById('hoccupationalHistorys'+j).name		=	'hoccupationalHistorys' + j;
																document.getElementById('occupationalHistorys'+i).id		=	'occupationalHistorys' + j;
																document.getElementById('occupationalHistorys'+j).name		=	'occupationalHistorys' + j;
																document.getElementById('ocdescription' + i).id				=	'ocdescription' + j;
																document.getElementById('ocdescription' + j).name			=	'ocdescription' + j;
																document.getElementById('odel' + i).id						=	'odel' + j;
																document.getElementById('odel' + j).name					=	'odel' + j;
																document.getElementById('oSno' + i).id						=	'oSno' + j;
																document.getElementById('oSno' + j).name					=	'oSno' + j;
																document.getElementById('oSno' + j).innerHTML 				=	j;
																document.getElementById('odel' + j).onclick					=	function(){deleteRecordFromOccupationalTable(j)};
															}(i));	
														}
														document.getElementById('occupationaltablelength').value			=	length-1;
														if(document.getElementById('occupationaltablelength').value == 0) {
															document.getElementById("tblOccupational").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('occupationaltablelength').value != 0){
														document.getElementById('odel' + index).onclick			=	function(){deleteRecordFromOccupationalTable(index)};
													}
												}
											});
									}

									//	Adding rows to menstrual history table
									function addRowToMenstrualTable() {
										var flag="false";
										if(document.getElementById('menstrualHistory').value == "default"){
											alert("Select Menstrual History");
											flag = "true";
										}
										if (document.getElementById('menstrualtablelength').value>=1){
											var a=document.getElementById('menstrualtablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if(  (document.getElementById('hmenstrualHistorys'+b).value) == 	(document.getElementById('menstrualHistory').value)  ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblMenstrual').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblMenstrual');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('menstrualHistory').value;
											var flag="flase";
											if(mlastRow==-1){
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Menstrual History');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Months');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Years');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(4);
												var textNode = document.createTextNode('Date');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(5);
												var textNode = document.createTextNode('Contraception');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(6);
												var textNode = document.createTextNode('Menstrual Cycle');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(7);
												var textNode = document.createTextNode('EDD');
												cell8.appendChild(textNode);
												var cell9 = row.insertCell(8);
												var textNode = document.createTextNode('Days cycle');
												cell9.appendChild(textNode);
												var cell10 = row.insertCell(9);
												var textNode = document.createTextNode('Period of gestation');
												cell10.appendChild(textNode);
												var cell11 = row.insertCell(10);
												var textNode = document.createTextNode('Description');
												cell11.appendChild(textNode);
												var cell12 = row.insertCell(11);
												var textNode = document.createTextNode('Delete');
												cell12.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('menstrualtablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="menSno"+iteration;
												el0.name="menSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var menHis = document.getElementById('menstrualHistory').value;
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hmenstrualHistorys' + iteration;
												el2h.id = 'hmenstrualHistorys' + iteration;
												el2h.value = document.getElementById('menstrualHistory').value;	
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'menstrualHistorys' + iteration;
												el2.id = 'menstrualHistorys' + iteration;
												el2.setAttribute('class','input_field_medium');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('menstrualHistory').value,'menstrualHistorys','menstrualHistorys',iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('select');
												el4.name = 'menmonths' + iteration;
												el4.id = 'menmonths' + iteration;
												el4.setAttribute('class','input_field_color');
												for(i=0;i<12;i++){
													var objOption0 = document.createElement('option') ;  
													objOption0.text=i;
													objOption0.value=i;
													el4.options.add(objOption0)
												}	
												if(menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1007"){
													el4.readonly = true;
													el4.disabled = true;
												}
												cell4.appendChild(el4);
												// create a new cell   --4
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('select');
												el5.name = 'menyears' + iteration;
												el5.id = 'menyears' + iteration;
												el5.setAttribute('class','input_field_color');
												for(i=0;i<20;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i; 
													objOption0.value=i;
													el5.options.add(objOption0)
												}	
												if(menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1007"){
													el5.readonly = true;
													el5.disabled = true;
												}
												cell5.appendChild(el5);
												// create a new cell   --5
												var cell6 = row.insertCell(4);
												var el6 = document.createElement('input') ;
												el6.type = 'text';
												el6.name = 'date' + iteration;
												el6.id = 'date' + iteration;
												el6.setAttribute('class','input_field_small');
												el6.size=10;
												el6.onblur = function(){calculateEDD(this.value,el9.name)};
												if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1006" || menHis=="1007"){
												}
												cell6.appendChild(el6);
												// create a new cell   --6
												var cell7 = row.insertCell(5);
												var el7 = document.createElement('select');
												el7.name = 'contraception' + iteration;
												el7.id = 'contraception' + iteration;
												el7.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option') ;
												objOption0.text="";
												objOption0.value="";
												el7.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Barrier Method";
												objOption1.value="Barrier Method";
												el7.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="Contraceptive Pill";
												objOption2.value="Contraceptive Pill";
												el7.options.add(objOption2)
												var objOption3 = document.createElement('option');
												objOption3.text="IUD";
												objOption3.value="IUD";
												el7.options.add(objOption3)
												var objOption4 = document.createElement('option');
												objOption4.text="Natural Method";
												objOption4.value="Natural Method";
												el7.options.add(objOption4)
												if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
													el7.readonly = true;
													el7.disabled = true;
												}
												cell7.appendChild(el7);
												// create a new cell   --7
												var cell8 = row.insertCell(6);
												var el8 = document.createElement('select') ;
												el8.name = 'menstrualCycle' + iteration;
												el8.id = 'menstrualCycle' + iteration;
												el8.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el8.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Regular";
												objOption1.value="Regular";
												el8.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Irregular";
												objOption2.value="Irregular";
												el8.options.add(objOption2)
												el8.onchange = function(){disableDaysCycle(this.value,'daysCycle' + iteration)}; 
												if(menHis=="1001" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
													el8.readonly = true;
													el8.disabled = true;
												}
												cell8.appendChild(el8);
												// create a new cell   --8
												var cell9 = row.insertCell(7);
												var el9 = document.createElement('input') ;
												el9.type = 'text';
												el9.name = 'edd' + iteration;
												el9.id = 'edd' + iteration;
												el9.setAttribute('class','input_field_medium');
												el9.size = 11;
												if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007" || menHis=="1008" || menHis=="1009"){
													el9.readonly = true;
													el9.disabled = true;
												}
												cell9.appendChild(el9 );
												// create a new cell   --9
												var cell10 = row.insertCell(8);
												var el10 = document.createElement('select') ;
												el10.name = 'daysCycle' + iteration;
												el10.id = 'daysCycle' + iteration;
												el10.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el10.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="20";
												objOption1.value="20";
												el10.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="28";
												objOption2.value="28";
												el10.options.add(objOption2) 
												var objOption3 = document.createElement('option');
												objOption3.text="30";
												objOption3.value="30";
												el10.options.add(objOption3)
												if(menHis=="1001" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
													el10.readonly = true;
													el10.disabled = true;
												}
												cell10.appendChild(el10 );
												// create a new cell   --10
												var cell11 = row.insertCell(9);
												var el11 = document.createElement('select') ;
												el11.name = 'periodOfGestation' + iteration;
												el11.id = 'periodOfGestation' + iteration;
												el11.setAttribute('class','input_field_color');
												for(i=0;i<=40;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i;
													objOption0.value=i;
													el11.options.add(objOption0)
												}
												if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1006" || menHis=="1007"){
													el11.readonly = true;
													el11.disabled = true;
												}
												cell11.appendChild(el11);
												// create a new cell   --11
												var cell12 = row.insertCell(10);
												var el12 = document.createElement('textarea') ;
												el12.name = 'msdescription' + iteration;
												el12.id = 'msdescription' + iteration;
												el12.style.width ='178px';
												el12.style.height= '27px';
												el12.style.overflow="auto";
												el12.setAttribute('class','input_field_color');
												el12.cols = 8;
												el12.style.overflow="auto";
												cell12.appendChild(el12 );
												//create a cell for delete
												var cell13 = row.insertCell(11);
												var el13 = document.createElement('img');
												el13.name = 'menDel' + iteration;
												el13.id = 'menDel' + iteration;
												el13.src="images/delete.png";
												el13.onclick = function(){deleteRecordFromMenstrualTable(iteration)};
												cell13.appendChild(el13);
											}
										}
										menstrualDynCalendar(iteration);
										$("#patientHistory").validationEngine();
									}
									
									//Delete Record from Menstrual table
									function deleteRecordFromMenstrualTable(index) {
										document.getElementById('menDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('menDel' + index).onclick			=	function(){deleteRecordFromMenstrualTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('menstrualtablelength').value;
														document.getElementById("tblMenstrual").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hmenstrualHistorys'+i).id		=	'hmenstrualHistorys' + j;
																document.getElementById('hmenstrualHistorys'+j).name	=	'hmenstrualHistorys' + j;
																document.getElementById('menstrualHistorys'+i).id		=	'menstrualHistorys' + j;
																document.getElementById('menstrualHistorys'+j).name		=	'menstrualHistorys' + j;
																document.getElementById('menmonths' + i).id				=	'menmonths' + j;
																document.getElementById('menmonths' + j).name			=	'menmonths' + j;
																document.getElementById('menyears' + i).id				=	'menyears' + j;
																document.getElementById('menyears' + j).name			=	'menyears' + j;
																document.getElementById('date' + i).id					=	'date' + j;
																document.getElementById('date' + j).name				=	'date' + j;
																document.getElementById('contraception' + i).id			=	'contraception' + j;
																document.getElementById('contraception' + j).name		=	'contraception' + j;
																document.getElementById('menstrualCycle' + i).id		=	'menstrualCycle' + j;
																document.getElementById('menstrualCycle' + j).name		=	'menstrualCycle' + j;
																document.getElementById('menstrualCycle' + j).onchange 	= function(){disableDaysCycle(this.value,'daysCycle' + j)}; 
																document.getElementById('edd' + i).id					=	'edd' + j;
																document.getElementById('edd' + j).name					=	'edd' + j;
																document.getElementById('daysCycle' + i).id				=	'daysCycle' + j;
																document.getElementById('daysCycle' + j).name			=	'daysCycle' + j;
																document.getElementById('periodOfGestation' + i).id		=	'periodOfGestation' + j;
																document.getElementById('periodOfGestation' + j).name	=	'periodOfGestation' + j;
																document.getElementById('msdescription' + i).id			=	'msdescription' + j;
																document.getElementById('msdescription' + j).name		=	'msdescription' + j;
																document.getElementById('menDel' + i).id				=	'menDel' + j;
																document.getElementById('menDel' + j).name				=	'menDel' + j;
																document.getElementById('menSno' + i).id				=	'menSno' + j;
																document.getElementById('menSno' + j).name				=	'menSno' + j;
																document.getElementById('menSno' + j).innerHTML			=	j;
																document.getElementById('menDel' + j).onclick			=	function(){deleteRecordFromMenstrualTable(j)};
																menstrualReArangeId(j);
																menstrualDynCalendar(j);
															}(i));	
														}
														document.getElementById('menstrualtablelength').value			=	length-1;
														if(document.getElementById('menstrualtablelength').value == 0) {
															document.getElementById("tblMenstrual").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('menstrualtablelength').value != 0){
														document.getElementById('menDel' + index).onclick			=	function(){deleteRecordFromMenstrualTable(index)};
													}
												}
											});
										}
									//Detaching calender from the row.
									function menstrualReArangeId(num){
										$('#date'+num).datepicker("destroy");										
									}
									function menstrualDynCalendar(num) {
										$('#date'+num).datepicker({
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
									}

									//	Adding rows to obstretic history table
									function addRowToObstreticTable(){
										var flag="false";
										if(document.getElementById('obstreticHistory').value == "default"){
											alert("Select Obstretic History");
											flag = "true";
										}
										if (document.getElementById('obstretictablelength').value>=1){
											var a=document.getElementById('obstretictablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if(  (document.getElementById('obstreticHistorys'+b).value) == 	(document.getElementById('obstreticHistory').value)  )	{
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblObstretic').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblObstretic');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('obstreticHistory').value;
											var flag="flase";
											if(mlastRow==-1){
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Obstretic History');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Marital Status');
												cell3.appendChild(textNode);
												var cell5 = row.insertCell(3);
												var textNode = document.createTextNode('Duration of marriage [Years - Months]');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(4);
												var textNode = document.createTextNode('Gravida');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(5);
												var textNode = document.createTextNode('Parity');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(6);
												var textNode = document.createTextNode('G/P/L/A');
												cell8.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('obstretictablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode(iteration);
												cell0.appendChild(textNode);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'obstreticHistorys' + iteration;
												el2.id = 'obstreticHistorys' + iteration;
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												el2.value= document.getElementById('obstreticHistory').value;
												cell2.appendChild(el2); 
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('input');
												el4.type = 'text';
												el4.name = 'maritalStatus' + iteration;
												el4.id = 'maritalStatus' + iteration;
												el4.value= document.getElementById('maritalStatus').value;
												el4.size = 11;
												el4.readonly=true;
												el4.disabled=true;
												cell4.appendChild(el4); 
												// create a new cell   --5
												var cell6 = row.insertCell(3);
												var el6 = document.createElement('select') ;
												el6.name = 'obsyears' + iteration;
												el6.id = 'obsyears' + iteration;
												for(i=0;i<20;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el6.options.add(objOption0)
												}
												var el5 = document.createElement('select');
												el5.name = 'obsmonths' + iteration;
												el5.id = 'obsmonths' + iteration;
												for(i=0;i<12;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el5.options.add(objOption0)
												}	
												cell6.appendChild(el6);
												cell6.appendChild(el5);
												// create a new cell   --6
												var cell7 = row.insertCell(4);
												var el7 = document.createElement('select');
												el7.name = 'gravida' + iteration;
												el7.id = 'gravida' + iteration;
												var objOption0 = document.createElement('option');
												objOption0.text=""; 
												objOption0.value="";
												el7.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Nulligravida";
												objOption1.value="Nulligravida";
												el7.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="Primigravida";
												objOption2.value="Primigravida";
												el7.options.add(objOption2) 
												var objOption3 = document.createElement('option');
												objOption3.text="Elderly primi"; 
												objOption3.value="Elderly primi";
												el7.options.add(objOption3)
												var objOption3 = document.createElement('option');
												objOption3.text="Multigravida"; 
												objOption3.value="Multigravida";
												el7.options.add(objOption3)
												cell7.appendChild(el7);
												// create a new cell   --7
												var cell8 = row.insertCell(5);
												var el8 = document.createElement('select') ;
												el8.name = 'parity' + iteration;
												el8.id = 'parity' + iteration;
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el8.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Nulliparous";
												objOption1.value="Nulliparous";
												el8.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="Primiparous";
												objOption2.value="Primiparous";
												el8.options.add(objOption2)
												var objOption3 = document.createElement('option');
												objOption3.text="Mutiparous";
												objOption3.value="Mutiparous";
												el8.options.add(objOption3)
												cell8.appendChild(el8);
												// create a new cell   --8
												var cell9 = row.insertCell(6);
												var el9 = document.createElement('input') ;
												el9.type = 'text';
												el9.name = 'gpla' + iteration;
												el9.id = 'gpla' + iteration;
												el9.size = 11;
												cell9.appendChild(el9 );
											}
											addRowToPreBirthTable();
										}
									}

									//	Adding rows to previous birth details table
									function addRowToPreBirthTable(){
										var flag="false";
										if(document.getElementById('obstreticHistory').value == "default"){
											flag = "true";
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblPreBirth').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblPreBirth');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											var cheif= document.getElementById('obstreticHistory').value;
											var flag="flase";
											if(mlastRow==-1){
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Month / Year');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Method of delivery');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Baby Gender');
												cell4.appendChild(textNode);
												var cell6 = row.insertCell(4);
												var textNode = document.createTextNode('Delete');
												cell6.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('pbirthtablelength').value=iteration;
											if(mlastRow>=0){
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="pbSno"+iteration;
												el0.name="pbSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2 = document.createElement('select');
												el2.name = 'mths' + iteration;
												el2.id = 'mths' + iteration;
												for(i=0;i<12;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i; 
													objOption0.value=i;
													el2.options.add(objOption0)
												}
												var el3 = document.createElement('select') ;
												el3.name = 'yrs' + iteration;
												el3.id = 'yrs' + iteration;
												for(i=0;i<20;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i; 
													objOption0.value=i;
													el3.options.add(objOption0)
												}
												cell2.appendChild(el2);
												cell2.appendChild(el3);
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('select');
												el4.name = 'methodOfDelivery' + iteration;
												el4.id = 'methodOfDelivery' + iteration;
												var objOption0 = document.createElement('option');
												objOption0.text=""; 
												objOption0.value="";
												el4.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Abortion"; 
												objOption1.value="Abortion";
												el4.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="NVD";
												objOption2.value="NVD";
												el4.options.add(objOption2)
												var objOption3 = document.createElement('option');
												objOption3.text="LSCS"; 
												objOption3.value="LSCS";
												el4.options.add(objOption3)
												cell4.appendChild(el4);
												// create a new cell   --4
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('select');
												el5.name = 'babyGender' + iteration;
												el5.id = 'babyGender' + iteration;
												var objOption0 = document.createElement('option') ;
												objOption0.text=""; 
												objOption0.value="";
												el5.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="Male"; 
												objOption1.value="Male";
												el5.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Female";
												objOption2.value="Female";
												el5.options.add(objOption2)
												var objOption3 = document.createElement('option') ;
												objOption3.text="Intermediate";
												objOption3.value="Intermediate";
												el5.options.add(objOption3)
												var el5a = document.createElement('input');
												el5a.type ="button";
												el5a.value = "Add";
												el5a.onclick=function (){ addRowToPreBirthTable() };
												cell5.appendChild(el5);
												cell5.appendChild(el5a);
												// create a new cell for delete
												var cell6 = row.insertCell(4);
												var el6 = document.createElement('img');
												el6.name = 'pbDel' + iteration;
												el6.id = 'pbDel' + iteration;
												el6.src="images/delete.png";
												el6.onclick = function(){deleteRecordFromPreBirthTable(iteration)};
												cell6.appendChild(el6);
											}
											return false;
										}
									}
									
									//Deleting Row from PreBirthTable.
									function deleteRecordFromPreBirthTable(index) {
										document.getElementById('pbDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('pbDel' + index).onclick			=	function(){deleteRecordFromPreBirthTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('pbirthtablelength').value;
														document.getElementById("tblPreBirth").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('mths'+i).id					=	'mths' + j;
																document.getElementById('mths'+j).name					=	'mths' + j;
																document.getElementById('yrs'+i).id						=	'yrs' + j;
																document.getElementById('yrs'+j).name					=	'yrs' + j;
																document.getElementById('methodOfDelivery' + i).id		=	'methodOfDelivery' + j;
																document.getElementById('methodOfDelivery' + j).name	=	'methodOfDelivery' + j;
																document.getElementById('babyGender' + i).id			=	'babyGender' + j;
																document.getElementById('babyGender' + j).name			=	'babyGender' + j;
																document.getElementById('pbDel' + i).id					=	'pbDel' + j;
																document.getElementById('pbDel' + j).name				=	'pbDel' + j;
																document.getElementById('pbSno' + i).id					=	'pbSno' + j;
																document.getElementById('pbSno' + j).name				=	'pbSno' + j;
																document.getElementById('pbSno' + j).innerHTML 			=	j;
																document.getElementById('pbDel' + j).onclick			=	function(){deleteRecordFromPreBirthTable(j)};
															}(i));	
														}
														document.getElementById('pbirthtablelength').value				=	length-1;
														if(document.getElementById('pbirthtablelength').value == 0) {
															document.getElementById("tblPreBirth").deleteRow(0);
															document.getElementById("tblObstretic").deleteRow(1);
															document.getElementById("tblObstretic").deleteRow(0);
															document.getElementById('obstretictablelength').value		=	0;
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('pbirthtablelength').value != 0){
														document.getElementById('pbDel' + index).onclick			=	function(){deleteRecordFromPreBirthTable(index)};
													}
												}
											});
									}
									
									//	Adding rows to general examination table
									var h = "";
									var w = "";
									function addRowToGeneralTable()	{
										var flag="false";
										if(document.getElementById('generalExam').value == "default"){
											alert("Select General Examination");
											flag = "true";
										}
										if (document.getElementById('generaltablelength').value>=1) {
											var a=document.getElementById('generaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if(  (document.getElementById('hgeneralExams'+b).value) == 	(document.getElementById('generalExam').value)  ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true"){
											var mlastRow=document.getElementById('tblGeneral').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblGeneral');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var cheif= document.getElementById('generalExam').value;
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('General Examination');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Built');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Edema');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(4);
												var textNode = document.createTextNode('Decubitus/Thyromegaly');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(5);
												var textNode = document.createTextNode('Description');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(6);
												var textNode = document.createTextNode('Height [ fts-inches-cms ]');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(7);
												var textNode = document.createTextNode('Weight [ kg(s)./ pnd(s).]');
												cell8.appendChild(textNode);
												var cell9 = row.insertCell(8);
												var textNode = document.createTextNode('BMR');
												cell9.appendChild(textNode);
												var cell10 = row.insertCell(9);
												var textNode = document.createTextNode('BMI');
												cell10.appendChild(textNode);
												var cell11 = row.insertCell(10);
												var textNode = document.createTextNode('Head Circumference [ Cm ]');
												cell11.appendChild(textNode);
												var cell11 = row.insertCell(11);
												var textNode = document.createTextNode('Others');
												cell11.appendChild(textNode);
												var cell12 = row.insertCell(12);
												var textNode = document.createTextNode('Delete');
												cell12.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('generaltablelength').value=iteration;
											if(mlastRow>=0) {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="gSno"+iteration;
												el0.name="gSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var genExa = document.getElementById('generalExam').value;
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hgeneralExams' + iteration;
												el2h.id = 'hgeneralExams' + iteration;
												el2h.value = document.getElementById('generalExam').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'generalExams' + iteration;
												el2.id = 'generalExams' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('generalExam').value,'generalExams','generalExams',	iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell4 = row.insertCell(2);
												var el4 = document.createElement('select');
												el4.name = 'built' + iteration;
												el4.id = 'built' + iteration;
												el4.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option') ;
												objOption0.text="";
												objOption0.value="";
												el4.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="Normal";
												objOption1.value="Normal";
												el4.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Short";
												objOption2.value="Short";
												el4.options.add(objOption2)
												var objOption3 = document.createElement('option') ;
												objOption3.text="Tall Stature";
												objOption3.value="Tall Stature";
												el4.options.add(objOption3)
												if(genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el4.readonly = true;
													el4.disabled = true;
												}
												cell4.appendChild(el4);
												// create a new cell   --4
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('select');
												el5.name = 'edema' + iteration;
												el5.id = 'edema' + iteration;
												el5.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el5.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="Pedal";
												objOption1.value="Pedal";
												el5.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Generalized";
												objOption2.value="Generalized";
												el5.options.add(objOption2)
												var objOption3 = document.createElement('option') ;
												objOption3.text="Localized";
												objOption3.value="Localized";
												el5.options.add(objOption3)
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el5.readonly = true;
													el5.disabled = true;
												}
												cell5.appendChild(el5);
												// create a new cell   --5
												var cell6 = row.insertCell(4);
												var el6 = document.createElement('select') ;
												el6.name = 'decuThyr' + iteration;
												el6.id = 'decuThyr' + iteration;
												el6.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option');
												objOption0.text="";
												objOption0.value="";
												el6.options.add(objOption0)
												var objOption1 = document.createElement('option');
												objOption1.text="Yes";
												objOption1.value="Yes";
												el6.options.add(objOption1)
												var objOption2 = document.createElement('option');
												objOption2.text="No";
												objOption2.value="No";
												el6.options.add(objOption2)
												if(genExa=="1001" || genExa=="1002" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el6.readonly = true;
													el6.disabled = true;
												}
												cell6.appendChild(el6); 
												// create a new cell   --6
												var cell7 = row.insertCell(5);
												var el7 = document.createElement('select');
												el7.name = 'gedescription' + iteration;
												el7.id = 'gedescription' + iteration;
												el7.setAttribute('class','input_field_color');
												if(genExa=='1002' || genExa=='1006' ){
													var objOption0 = document.createElement('option');
													objOption0.text=""; 
													objOption0.value="";
													el7.options.add(objOption0)
													var objOption1 = document.createElement('option');
													objOption1.text="Present";
													objOption1.value="Present";
													el7.options.add(objOption1)
													var objOption2 = document.createElement('option');
													objOption2.text="Not Present"; 
													objOption2.value="Not Present";
													el7.options.add(objOption2)
												}
												if(genExa == '1004'){
													var objOption0 = document.createElement('option');
													objOption0.text="";
													objOption0.value="";
													el7.options.add(objOption0)
													var objOption1 = document.createElement('option');
													objOption1.text="Central";
													objOption1.value="Central";
													el7.options.add(objOption1)
													var objOption2 = document.createElement('option');
													objOption2.text="Peripheral"; 
													objOption2.value="Peripheral";
													el7.options.add(objOption2)
													var objOption3 = document.createElement('option');
													objOption3.text="Mixed";
													objOption3.value="Mixed";
													el7.options.add(objOption3)
												}
												if(genExa == '1007'){
													var objOption0 = document.createElement('option');
													objOption0.text="";
													objOption0.value="";
													el7.options.add(objOption0)
													var objOption1 = document.createElement('option');
													objOption1.text="Supraclavicular fossa";
													objOption1.value="Supraclavicular fossa";
													el7.options.add(objOption1)
													var objOption2 = document.createElement('option');
													objOption2.text="Axillary glands";
													objOption2.value="Axillary glands";
													el7.options.add(objOption2)
													var objOption3 = document.createElement('option');
													objOption3.text="Supratraochlear lymph nodes";
													objOption3.value="Supratraochlear lymph nodes";
													el7.options.add(objOption3)
													var objOption4 = document.createElement('option');
													objOption4.text="Inquinal nodes";
													objOption4.value="Inquinal nodes";
													el7.options.add(objOption4)
													var objOption5 = document.createElement('option');
													objOption5.text="Scalene nodes";
													objOption5.value="Scalene nodes";
													el7.options.add(objOption5)
												}
												if(genExa == '1008'){
													var objOption0 = document.createElement('option');
													objOption0.text="";
													objOption0.value="";
													el7.options.add(objOption0)
													var objOption1 = document.createElement('option');
													objOption1.text="Grade I";
													objOption1.value="Grade I";
													el7.options.add(objOption1)
													var objOption2 = document.createElement('option');
													objOption2.text="Grade II";
													objOption2.value="Grade II";
													el7.options.add(objOption2)
													var objOption3 = document.createElement('option');
													objOption3.text="Grade III";
													objOption3.value="Grade III";
													el7.options.add(objOption3)
													var objOption4 = document.createElement('option');
													objOption4.text="Grade IV";
													objOption4.value="Grade IV";
													el7.options.add(objOption4)
												}
												if(genExa == '1013'){
													var objOption0 = document.createElement('option');
													objOption0.text="";
													objOption0.value="";
													el7.options.add(objOption0)
													var objOption1 = document.createElement('option');
													objOption1.text="Normal";
													objOption1.value="Normal";
													el7.options.add(objOption1)
													var objOption2 = document.createElement('option');
													objOption2.text="Abnormal";
													objOption2.value="Abnormal";
													el7.options.add(objOption2)
												}
												if(genExa=="1001" || genExa=="1003" || genExa=="1005" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1014" ){
													el7.readonly = true;
													el7.disabled = true;
												}
												cell7.appendChild(el7);
												// create a new cell   --7
												var cell8 = row.insertCell(6);
												var el8 = document.createElement('input') ;
												el8.type = 'text';
												el8.name = 'heightFeet' + iteration;
												el8.id = 'heightFeet' + iteration;
												el8.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker');
												el8.maxLength = 1;
												el8.size = 1;
												el8.onblur=function(){calculateCmsFromFeets('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};			  
												var el81 = document.createElement('input') ;
												el81.type = 'text';
												el81.name = 'heightInches' + iteration;
												el81.id = 'heightInches' + iteration;
												el81.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
												el81.maxLength = 2;
												el81.size = 2;
												el81.onblur=function(){calculateCmsFromInches('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};	
												var el82 = document.createElement('input') ;
												el82.type = 'text';
												el82.name = 'height' + iteration;
												el82.id = 'height' + iteration;
												el82.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
												el82.maxLength = 3;
												el82.size = 3;
												el82.onblur=function(){calculateFeetInchesFromCms(this.value,'heightFeet'+iteration,'heightInches'+iteration)};
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el8.readonly = true;
													el8.disabled = true;
													el81.readonly = true;
													el81.disabled = true;
													el82.readonly = true;
													el82.disabled = true;
												}
												cell8.appendChild(el8);
												cell8.appendChild(el81);
												cell8.appendChild(el82);
												// create a new cell   --8
												var cell9 = row.insertCell(7);
												var el9 = document.createElement('input') ;
												el9.type = 'text';
												el9.name = 'weight' + iteration;
												el9.id = 'weight' + iteration;
												el9.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
												el9.maxLength = 3;
												el9.size = 3;
												el9.onblur=function(){calculatePounds(this.value,'weightPounds'+iteration)};
												var el91 = document.createElement('input') ;
												el91.type = 'text';
												el91.name = 'weightPounds' + iteration;
												el91.id = 'weightPounds' + iteration;
												el91.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
												el91.maxLength = 3;
												el91.size = 3;
												el91.onblur=function(){calculateWeightinKgs(this.value,'weight'+iteration)};
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1013" || genExa=="1014"){
													el9.readonly = true;
													el9.disabled = true;
													el91.readonly = true;
													el91.disabled = true;
												}
												cell9.appendChild(el9); 
												cell9.appendChild(el91);
												// create a new cell   --9
												var cell10 = row.insertCell(8);
												var el10 = document.createElement('input') ;
												el10.type = 'text';
												el10.name = 'bmr' + iteration;
												el10.id = 'bmr' + iteration;
												el10.setAttribute('class','input_field_color');
												el10.size = 6;
												// el10.disabled = true;
												el10.readOnly = true;
												if(genExa=="1011" || genExa=="1012"){
													h = document.getElementById('height' + iteration).value;
													el10.disabled = false;
												}else{
													el10.disabled = true;
												}
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el10.readonly = true;
												}
												cell10.appendChild(el10 );
												// create a new cell   --10
												var cell11 = row.insertCell(9);
												var el11 = document.createElement('input') ;
												el11.type = 'text';
												el11.name = 'bmi' + iteration;
												el11.id = 'bmi' + iteration;
												el11.setAttribute('class','input_field_color');
												el11.size = 6;
												// el11.disabled = true;
												el11.readOnly = true;
												if(genExa=="1011" || genExa=="1012"){
													h = document.getElementById('height' + iteration).value;
													el11.disabled = false;
												}else{
													el11.disabled = true;
												}
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el11.readonly = true;
												}
												cell11.appendChild(el11);
												// create a new cell   --11
												var cell12 = row.insertCell(10);
												var el12 = document.createElement('input') ;
												el12.type = 'text';
												el12.name = 'headCircum' + iteration;
												el12.id = 'headCircum' + iteration;
												el12.setAttribute('class','input_field_color');
												el12.maxLength = 4;
												el12.size = 11;
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013"){
													el12.readonly = true;
													el12.disabled = true;
												}
												cell12.appendChild(el12);
												// create a new cell   --12
												var cell13 = row.insertCell(11);
												var el13 = document.createElement('input') ;
												el13.type = 'text';
												el13.name = 'others' + iteration;
												el13.id = 'others' + iteration;
												el13.setAttribute('class','input_field_color');
												el13.size = 11;
												if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
													el13.readonly = true;
													el13.disabled = true;
												}
												cell13.appendChild(el13);
												// Create a cell for delete button
												var cell14 = row.insertCell(12);
												var el14 = document.createElement('img');
												el14.name = 'gdel' + iteration;
												el14.id = 'gdel' + iteration;
												el14.src="images/delete.png";
												el14.onclick = function(){deleteRecordFromGeneralTable(iteration)};
												cell14.appendChild(el14);
											}
										}
										$("#patientHistory").validationEngine();
									}
									
									//Deleting row from GeneralTable
									function deleteRecordFromGeneralTable(index) {
										document.getElementById('gdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('gdel' + index).onclick			=	function(){deleteRecordFromGeneralTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('generaltablelength').value;
														document.getElementById("tblGeneral").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hgeneralExams'+i).id			=	'hgeneralExams' + j;
																document.getElementById('hgeneralExams'+j).name			=	'hgeneralExams' + j;
																document.getElementById('generalExams'+i).id			=	'generalExams' + j;
																document.getElementById('generalExams'+j).name			=	'generalExams' + j;
																document.getElementById('built' + i).id					=	'built' + j;
																document.getElementById('built' + j).name				=	'built' + j;
																document.getElementById('edema' + i).id					=	'edema' + j;
																document.getElementById('edema' + j).name				=	'edema' + j;
																document.getElementById('decuThyr' + i).id				=	'decuThyr' + j;
																document.getElementById('decuThyr' + j).name			=	'decuThyr' + j;
																document.getElementById('gedescription' + i).id			=	'gedescription' + j;
																document.getElementById('gedescription' + j).name		=	'gedescription' + j;
																document.getElementById('heightFeet' + i).id			=	'heightFeet' + j;
																document.getElementById('heightFeet' + j).name			=	'heightFeet' + j;
																document.getElementById('heightFeet' + j).onblur		=	function(){calculateCmsFromFeets('heightFeet'+j,'heightInches'+j,'height'+j)};			  
																document.getElementById('heightInches' + i).id			=	'heightInches' + j;
																document.getElementById('heightInches' + j).name		=	'heightInches' + j;
																document.getElementById('heightInches' + j).onblur		=	function(){calculateCmsFromInches('heightFeet'+j,'heightInches'+j,'height'+j)};
																document.getElementById('height' + i).id				=	'height' + j;
																document.getElementById('height' + j).name				=	'height' + j;
																document.getElementById('height' + j).onblur			=	function(){calculateFeetInchesFromCms(this.value,'heightFeet'+j,'heightInches'+j)};
																document.getElementById('weight' + i).id				=	'weight' + j;
																document.getElementById('weight' + j).name				=	'weight' + j;
																document.getElementById('weight' + j).onblur			=	function(){calculatePounds(this.value,'weightPounds'+j)};
																document.getElementById('weightPounds' + i).id			=	'weightPounds' + j;
																document.getElementById('weightPounds' + j).name		=	'weightPounds' + j;
																document.getElementById('weightPounds' + j).onblur		=	function(){calculateWeightinKgs(this.value,'weight'+j)};
																document.getElementById('bmr' + i).id					=	'bmr' + j;
																document.getElementById('bmr' + j).name					=	'bmr' + j;
																document.getElementById('bmi' + i).id					=	'bmi' + j;
																document.getElementById('bmi' + j).name					=	'bmi' + j;
																document.getElementById('headCircum' + i).id			=	'headCircum' + j;
																document.getElementById('headCircum' + j).name			=	'headCircum' + j;
																document.getElementById('others' + i).id				=	'others' + j;
																document.getElementById('others' + j).name				=	'others' + j;
																document.getElementById('gdel' + i).id					=	'gdel' + j;
																document.getElementById('gdel' + j).name				=	'gdel' + j;
																document.getElementById('gSno' + i).id					=	'gSno' + j;
																document.getElementById('gSno' + j).name				=	'gSno' + j;
																document.getElementById('gSno' + j).innerHTML 			=	j;
																document.getElementById('gdel' + j).onclick				=	function(){deleteRecordFromGeneralTable(j)};
															}(i));	
														}
														document.getElementById('generaltablelength').value				=	length-1;
														if(document.getElementById('generaltablelength').value == 0) {
															document.getElementById("tblGeneral").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('generaltablelength').value != 0){
														document.getElementById('gdel' + index).onclick			=	function(){deleteRecordFromGeneralTable(index)};
													}
												}
											});
									}


									function calculateEDD(date,edd){
										if(window.confirm('Do you want to calculate EDD?')){
											var lmp = new Date();
											var dateArr = date.split("/");
											lmp.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
											var tedd = new Date();
											tedd.setFullYear(lmp.getFullYear(),lmp.getMonth()+9,lmp.getDate()+7);
											var month = tedd.getMonth()+1;
											var eddvalue = tedd.getDate()+"/"+month+"/"+tedd.getFullYear();
											document.getElementById(edd).value = eddvalue;
											return true;
										}else{
											return false;
										}
									}

									function disableDaysCycle(value,field){
										if(value!=""){
											if(value=="Irregular"){
												document.getElementById(field).disabled = true;
											}
											if(value=="Regular"){
												document.getElementById(field).disabled = false;
											}
										}
									}

									function set(target){
										document.patientHistory.dispatch.value	=	target;
									}
		
									function PopupCenter(pageURL, title,w,h,criteria) {
										var pageURL				=	""+pageURL+"?criteria="+criteria;
										var left 				= 	(screen.width/2)-(w/2)+85;
										var top 				= 	(screen.height/2)-(h/2)-32;
										var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
										targetWin.focus();
									}
									
									function PopupCenterForScheduling(pageURL, title,w,h) {
										var patId				=	document.getElementById("patientID").value;
										var patName				=	document.getElementById("patName").value;
										var gender				=	document.getElementById("gend").value;
										var dob					=	document.getElementById("dob").value;
										var pageURL				=	""+pageURL+"?patId="+patId+"&patName="+patName+"&gender="+gender+"&dob="+dob;
										var left 				= 	(screen.width/2)-(w/2)+85;
										var top 				= 	(screen.height/2)-(h/2)-32;
										var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
										targetWin.focus();
									}

									function getScheduleDetails(){
										var pID = document.getElementById("patientID").value;
										getScheduleDetailsFromPatId(pID,'schedule','schedule','');
										var sch = document.getElementById("schedule").value;
										var schArr = sch.split(",");
										//document.getElementById("doctorID").value = schArr[0];
										//document.getElementById("doctor").value = schArr[1];
										//document.getElementById("schFromTime").value = schArr[2];
										//document.getElementById("schToTime").value = schArr[3];
										//document.getElementById("scheduleDate").value = schArr[4];
									}

								</script>
			<%					ArrayList bannerlist = null;
								if(request.getAttribute("Banner")!=null){
									String str = request.getAttribute("Banner").toString();
									javax.servlet.http.HttpSession sess = request.getSession(false);
									if(sess.getAttribute("BannerList")!=null){
										bannerlist =(ArrayList)sess.getAttribute("BannerList");
										if(str.equalsIgnoreCase("ClinicalBanner")&& bannerlist.size()>0){ }
									}
								}	%>
								<div id="basic-chief-content"></div>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width=22% align="right">Patient ID <span class="mandatory">*</span></td>
			<%										String pID = "";
													if(crheadervo.getPatientDetailsTbl()!=null) {
														pID = crheadervo.getPatientDetailsTbl().getPatientId();
													}	%>
													<td width=78%><input type="text" name="patientID" id="patientID" class="input_field_medium validate[required]"  readonly value="<%=pID%>" />
														<a id="temp" href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>&nbsp; &nbsp; &nbsp;
													</td>
												</tr>
												<tr >
													<td  width=22% align="right">Episode ID <span class="mandatory">*</span></td>
				<%									String eID = "",episodeType = ""; 
													if(crheadervo. getEpisodeDetailsTbl() !=null)
														eID = crheadervo.getEpisodeDetailsTbl().getEpisodeId();
													if(!eID.equalsIgnoreCase("")){
														episodeType = eID.substring(0,4);
													}	%>
													<td><input type="text" maxlength="10" name="episodeID" id="episodeID" value="<%=eID%>" class="input_field_medium" readonly />
														<input type="hidden" name="maritalStatus" id="maritalStatus" value="<%="status" %>"/>
											<% 			String dob1 = "";
														if(crheadervo.getPatientDetailsTbl() !=null){
															dob1 = util.convertDateFormat(crheadervo.getPatientDetailsTbl().getDob());
														}  %>
														<input type="hidden" name="dob" id="dob" value=""/>
														<input type="hidden" name="ageYear" id="ageYear" value=""/>
														<input type="hidden" name="ageMonth" id="ageMonth" value=""/>
														<input type="hidden" name="ageDays" id="ageDays" value=""/>
														<input type="hidden" name="gend" id="gend" value=""/> 
													</td>
												</tr>
												<tr>
													<td align="right">Chief Complaints <span class="mandatory">*</span></td>
													<td>
														<select name="chiefComplaint" id="chiefComplaint" class="input_field_mdropdown validate[required]" onfocus="getChiefComplaints(this.id)">
															<option value="">Choose</option>
			<% 												try{
																Hashtable ht		=	util.getChiefComplaintsList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>
														<input type="button" name="add" value="Add" onclick="addRowToPTable();"/>
														<input type="button" name="newCC" id="newCC" value="New"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table id="tblPatient" border="0" width="100%">
												<input type="hidden" name="tablelength" id="tablelength" />
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="19%" align="right">Past Medical / Surgical History</td>
													<td width="67%" >
														<select name="surgicalHistory" id="surgicalHistory" class="input_field_color" onfocus="getSurgicalHistory(this.id)">
															<option value="default"></option>
			<% 												try{
																Hashtable ht		= 	util.getMedicalHistoryList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) { %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>
														<input type="button" name="add" value="Add" onclick="addRowToMedicalTable();"/>
														<input type="button" name="newPM" id="newPM" value="New"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table id="tblMedical" border="0" width="100%">
												<input type="hidden" name="medicaltablelength" id="medicaltablelength" />
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Family History</td>
													<td width="80%" >
														<input type="text" name="familyHistory" id="familyHistory" size="10" readonly="readonly" class="input_field_medium"/>
														<a href="javascript:MM_openBrWindow('ICDSearchSFS.jsp?purpose=famHis','123','scrollbars=yes,width=1075,height=650'); ">
															<img border="0" src="images/icon_sfs.gif" class="icon">
														</a>
														<input type="button" name="add" value="Add" onclick="addRowToFamilyTable();"/>
														<input type="hidden" id="familyHistoryID" name="familyHistoryID"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblFamily" border="0" width="100%">
												<input type="hidden" name="familytablelength" id="familytablelength" />
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Personal History</td>
													<td width="80%" >
														<select name="personalHistory" id="personalHistory" class="input_field_color" onfocus="getPersonalHistory(this.id)">
															<option value="default"></option>
			<% 												try{
																Hashtable ht		= 	util.getPersonalHistoryList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToPersonalTable();"/>
																		<input type="button" name="newPH" id="newPH" value="New"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="tblPersonal" border="0" width="100%">
												<input type="hidden" name="personaltablelength" id="personaltablelength" />
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="21%" align="right">Occupational History</td>
													<td width="75%">
														<select name="occupationalHistory" id="occupationalHistory" class="input_field_color" onfocus="getOccupationalHistory(this.id)">
															<option value="default"></option>
			<% 												try{
																Hashtable ht		=	util.getOccupationalHistoryList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToOccupationalTable(); "/>
																		<input type="button" name="newOH" id="newOH" value="New"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="tblOccupational" border="0" width="100%">
												<input type="hidden" name="occupationaltablelength" id="occupationaltablelength" />  
											</table>	
										</td>
									</tr>
									<tr id="menstrualH" style="display:none;">
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="21%" align="right">Menstrual History</td>
													<td width="75%">
														<select name="menstrualHistory" id="menstrualHistory" >
															<option value="default"></option>
			<%												try{
																Hashtable ht		= 	util.getMenstrualHistoryList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToMenstrualTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="tblMenstrual" border="0" width="100%">
												<input type="hidden" name="menstrualtablelength" id="menstrualtablelength" />
											</table>
										</td>
									</tr>
									<tr id="obstreticHry" style="display:none;">
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="21%" align="right">Obstetric History</td>
													<td width="75%">
														<select name="obstreticHistory" id="obstreticHistory" >
															<option value="default"></option>
															<option value="Obstreric History Details" > Obstetric History Details</option>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToObstreticTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="tblObstretic" border="0" width="100%">
												<input type="hidden" name="obstretictablelength" id="obstretictablelength" />
											</table>
											<table class="odd" id="tblPreBirth" border="0" width="100%">
												<input type="hidden" name="pbirthtablelength" id="pbirthtablelength" />
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Vitals</td>
													<td width="80%" >
														<input type="button" id ="addVitals" name="addVitals" value="Enter Add / Modify vitals" onclick="getPat();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">General Examination</td>
													<td width="80%">
														<select name="generalExam" id="generalExam" class="input_field_color">
															<option value="default"></option>
			<% 												try{
																Hashtable ht		= 	util.getGeneralExaminationList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToGeneralTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="tblGeneral" border="0" width="100%">
												<input type="hidden" name="generaltablelength" id="generaltablelength" />  
											</table>
										</td>
									</tr>
								</table>
							</div>
							<!--  END OF PATIENT HISTORY TAB    --><!--  BEGIN OF REVIEW OF SYSTEMS  -->
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Review Of Systems</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<script>
								
									function addRowToROSTable() {
										var flag="false";
										if(document.getElementById('ros').value=="default"){
											alert("Select Review Of Systems");
											flag = "true";
										}
										if (document.getElementById('rostablelength').value>=1)	{
											var a=document.getElementById('rostablelength').value;
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblROS').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblROS');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Review of System');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Examination');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Assessment');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(4);
												var textNode = document.createTextNode('Finding 1');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(5);
												var textNode = document.createTextNode('Finding 2');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(6);
												var textNode = document.createTextNode('Finding 3');
												cell7.appendChild(textNode);
												var cell8 = row.insertCell(7);
												var textNode = document.createTextNode('Finding 4');
												cell8.appendChild(textNode);
												var cell9 = row.insertCell(8);
												var textNode = document.createTextNode('Duration');
												cell9.appendChild(textNode);
												var cell10 = row.insertCell(9);
												var textNode = document.createTextNode('Description');
												cell10.appendChild(textNode);
												var cell11 = row.insertCell(10);
												var textNode = document.createTextNode('Delete');
												cell11.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('rostablelength').value=iteration;
											if(mlastRow>=0)  {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="rosSno"+iteration;
												el0.name="rosSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hross' + iteration;
												el2h.id = 'hross' + iteration;
												el2h.value = document.getElementById('ros').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'ross' + iteration;
												el2.id = 'ross' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 20;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('ros').value,'ross','ross',iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell  --3
												var cell3 = row.insertCell(2);
												var el3 = document.createElement('select');
												el3.name = 'examination' + iteration;
												el3.id = 'examination' + iteration;
												el3.setAttribute('class','input_field_color');
												var objOption = document.createElement('option');
												objOption.text="Select"; 
												objOption.value="";
												el3.options.add(objOption)
												getRos(document.getElementById('ros').value,'examination',iteration);
												el3.onchange = function() { getRos(document.getElementById('examination'+iteration).value,'assessment',iteration)  };
												cell3.appendChild(el3); 
												// create a new cell   --4
												var cell4 = row.insertCell(3);
												var el4 = document.createElement('select');
												el4.name = 'assessment' + iteration;
												el4.id = 'assessment' + iteration;
												el4.setAttribute('class','input_field_color');
												var objOption = document.createElement('option');
												objOption.text="Select"; 
												objOption.value="";
												el4.options.add(objOption)
												el4.onchange = function() { getRos(document.getElementById('assessment'+iteration).value,'finding1',iteration)  };
												cell4.appendChild(el4);
												// create a new cell   --5
												var cell5 = row.insertCell(4);
												var el5 = document.createElement('select');
												el5.name = 'finding1' + iteration;
												el5.id = 'finding1' + iteration;
												el5.setAttribute('class','input_field_color');
												var objOption = document.createElement('option');
												objOption.text="Select"; 
												objOption.value="";
												el5.options.add(objOption)
												el5.onchange = function() { getRos(document.getElementById('finding1'+iteration).value,'finding2',iteration)  };
												cell5.appendChild(el5);
												// create a new cell   --6
												var cell6 = row.insertCell(5);
												var el6 = document.createElement('select') ;
												el6.name = 'finding2' + iteration;
												el6.id = 'finding2' + iteration;
												el6.setAttribute('class','input_field_color');
												var objOption = document.createElement('option') ;
												objOption.text="Select"; 
												objOption.value="";
												el6.options.add(objOption)
												el6.onchange = function() { getRos(document.getElementById('finding2'+iteration).value,'finding3',iteration)  };
												cell6.appendChild(el6);
												// create a new cell   --7
												var cell7 = row.insertCell(6);
												var el7 = document.createElement('select');
												el7.name = 'finding3' + iteration;
												el7.id = 'finding3' + iteration;
												el7.setAttribute('class','input_field_color');
												var objOption = document.createElement('option') ;
												objOption.text="Select";
												objOption.value="";
												el7.options.add(objOption)
												el7.onchange = function() { getRos(document.getElementById('finding3'+iteration).value,'finding4',iteration)  };
												cell7.appendChild(el7);
												// create a new cell   --8
												var cell8 = row.insertCell(7);
												var el8 = document.createElement('select');
												el8.name = 'finding4' + iteration;
												el8.id = 'finding4' + iteration;
												el8.setAttribute('class','input_field_color');
												var objOption = document.createElement('option');
												objOption.text="Select"; 
												objOption.value="";
												el8.options.add(objOption)
												cell8.appendChild(el8); 
												// create a new cell   --9
												var cell9 = row.insertCell(8);
												var el9 = document.createElement('textarea');
												el9.name = 'durationn' + iteration;
												el9.id = 'durationn' + iteration;
												el9.style.width ='178px';
												el9.style.height= '27px';
												el9.style.overflow="auto";
												el9.setAttribute('class','input_field_color');
												el9.cols = 8;
												el9.style.overflow="auto";
												cell9.appendChild(el9);
												// create a new cell   --10
												var cell10 = row.insertCell(9);
												var el10 = document.createElement('textarea');
												el10.name = 'redescription' + iteration;
												el10.id = 'redescription' + iteration;
												el10.style.width ='178px';
												el10.style.height= '27px';
												el10.style.overflow="auto";
												el10.setAttribute('class','input_field_color');
												el10.cols = 8;
												el10.style.overflow="auto";
												cell10.appendChild(el10);
												// create a cell for delete button
												var cell11 = row.insertCell(10);
												var el11 = document.createElement('img');
												el11.name = 'rdel' + iteration;
												el11.id = 'rdel' + iteration;
												el11.src="images/delete.png";
												el11.onclick = function(){deleteRecordFromROSTable(iteration)};
												cell11.appendChild(el11);
											}
										}
									}
									
									//Deleting Record From ROS Table
									function deleteRecordFromROSTable(index) {
										document.getElementById('rdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('rdel' + index).onclick			=	function(){deleteRecordFromROSTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('rostablelength').value;
														document.getElementById("tblROS").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hross'+i).id				=	'hross' + j;
																document.getElementById('hross'+j).name				=	'hross' + j;
																document.getElementById('ross'+i).id				=	'ross' + j;
																document.getElementById('ross'+j).name				=	'ross' + j;
																document.getElementById('examination' + i).id		=	'examination' + j;
																document.getElementById('examination' + j).name		=	'examination' + j;
																document.getElementById('examination' + j).onchange = 	function() { getRos(document.getElementById('examination'+j).value,'assessment',j)  };
																document.getElementById('assessment' + i).id		=	'assessment' + j;
																document.getElementById('assessment' + j).name		=	'assessment' + j;
																document.getElementById('assessment' + j).onchange 	= 	function() { getRos(document.getElementById('assessment'+j).value,'finding1',j)  };
																document.getElementById('finding1' + i).id			=	'finding1' + j;
																document.getElementById('finding1' + j).name		=	'finding1' + j;
																document.getElementById('finding1' + j).onchange	=	function() { getRos(document.getElementById('finding1'+j).value,'finding2',j)  };
																document.getElementById('finding2' + i).id			=	'finding2' + j;
																document.getElementById('finding2' + j).name		=	'finding2' + j;
																document.getElementById('finding2' + j).onchange	=	function() { getRos(document.getElementById('finding2'+j).value,'finding3',j)  };
																document.getElementById('finding3' + i).id			=	'finding3' + j;
																document.getElementById('finding3' + j).name		=	'finding3' + j;
																document.getElementById('finding3' + j).onchange	=	function() { getRos(document.getElementById('finding3'+j).value,'finding4',j)  };
																document.getElementById('finding4' + i).id			=	'finding4' + j;
																document.getElementById('finding4' + j).name		=	'finding4' + j;
																document.getElementById('durationn' + i).id			=	'durationn' + j;
																document.getElementById('durationn' + j).name		=	'durationn' + j;
																document.getElementById('redescription' + i).id		=	'redescription' + j;
																document.getElementById('redescription' + j).name	=	'redescription' + j;
																document.getElementById('rdel' + i).id				=	'rdel' + j;
																document.getElementById('rdel' + j).name			=	'rdel' + j;
																document.getElementById('rosSno' + i).id			=	'rosSno' + j;
																document.getElementById('rosSno' + j).name			=	'rosSno' + j;
																document.getElementById('rosSno' + j).innerHTML 	=	j;
																document.getElementById('rdel' + j).onclick			=	function(){deleteRecordFromROSTable(j)};
															}(i));	
														}
														document.getElementById('rostablelength').value				=	length-1;
														if(document.getElementById('rostablelength').value == 0) {
															document.getElementById("tblROS").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('rostablelength').value != 0){
														document.getElementById('rdel' + index).onclick			=	function(){deleteRecordFromROSTable(index)};
													}
												}
											});
										}
									
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Review Of Systems</td>
													<td width="80%">
														<select name="ros" id="ros" class="input_field_color">
															<option value="default"></option>
			<% 												try{
																Hashtable ht		= 	util.getRosList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	}
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToROSTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblROS" border="0" width="100%">
												<input type="hidden" name="rostablelength" id="rostablelength" />
											</table>
										</td>
									</tr>
								</table>
							</div>
							<!--  END OF REVIEW OF SYSTEMS TAB  --><!--  START OF DIAGNOSIS TAB  -->
							<div class="tab-page" id="implementation-page">
								<h2 id="tab3" class="tab">Diagnosis</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "implementation-page" ) );
								</script>
								<script>
								
									function addRowToProvisionalTable(){
										var flag="false";
										if(document.getElementById('provisionalDiagnosis').value == ""){
											alert("Select Provisional Diagnosis");
											flag = "true";
										}
										if (document.getElementById('provisionaltablelength').value>=1)	{
											var a=document.getElementById('provisionaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( (document.getElementById('hprovisionalDiagnosiss'+b).value) == (document.getElementById('pDiagnosisID').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblProvisional').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblProvisional');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Provisional Diagnosis');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Description');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Delete');
												cell4.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('provisionaltablelength').value=iteration;
											if(mlastRow>=0) {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="proSno"+iteration;
												el0.name="proSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hprovisionalDiagnosiss' + iteration;
												el2h.id = 'hprovisionalDiagnosiss' + iteration;
												el2h.value = document.getElementById('pDiagnosisID').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'provisionalDiagnosiss' + iteration;
												el2.id = 'provisionalDiagnosiss' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 15;
												el2.value = document.getElementById('provisionalDiagnosis').value;
												el2.readonly=true;
												el2.disabled=true;
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell3 = row.insertCell(2);
												var el3h = document.createElement('input');
												el3h.type = 'hidden';
												el3h.name = 'pddescription' + iteration;
												el3h.id = 'pddescription' + iteration;
												el3h.value = document.getElementById('provdesc').value;
												el3h.size = 140;
												var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'pddescriptionn' + iteration;
												el3.id = 'pddescriptionn' + iteration;
												el3.setAttribute('class','input_field_color');
												el3.value = document.getElementById('provdesc').value;
												el3.size = 100;
												if(el2.value != 'JI01') {
													el3.readonly=true;
													el3.disabled=true;
												}
												cell3.appendChild(el3);
												cell3.appendChild(el3h); 
												// create a new cell for delete
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('img');
												el5.name = 'proDel' + iteration;
												el5.id = 'proDel' + iteration;
												el5.src="images/delete.png";
												el5.onclick = function(){deleteRecordFromProvisionalTable(iteration)};
												cell5.appendChild(el5);
											}
										}
									}
									
									//Delete record from Provisional Table
									function deleteRecordFromProvisionalTable(index) {
										document.getElementById('proDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('provisionaltablelength').value;
														document.getElementById("tblProvisional").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hprovisionalDiagnosiss'+i).id		=	'hprovisionalDiagnosiss' + j;
																document.getElementById('hprovisionalDiagnosiss'+j).name	=	'hprovisionalDiagnosiss' + j;
																document.getElementById('provisionalDiagnosiss'+i).id		=	'provisionalDiagnosiss' + j;
																document.getElementById('provisionalDiagnosiss'+j).name		=	'provisionalDiagnosiss' + j;
																document.getElementById('pddescription' + i).id				=	'pddescription' + j;
																document.getElementById('pddescription' + j).name			=	'pddescription' + j;
																document.getElementById('pddescriptionn' + i).id			=	'pddescriptionn' + j;
																document.getElementById('pddescriptionn' + j).name			=	'pddescriptionn' + j;
																document.getElementById('proDel' + i).id					=	'proDel' + j;
																document.getElementById('proDel' + j).name					=	'proDel' + j;
																document.getElementById('proSno' + i).id					=	'proSno' + j;
																document.getElementById('proSno' + j).name					=	'proSno' + j;
																document.getElementById('proSno' + j).innerHTML 			=	j;
																document.getElementById('proDel' + j).onclick				=	function(){deleteRecordFromProvisionalTable(j)};
															}(i));	
														}
														document.getElementById('provisionaltablelength').value				=	length-1;
														if(document.getElementById('provisionaltablelength').value == 0) {
															document.getElementById("tblProvisional").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('provisionaltablelength').value != 0){
														document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
													}
												}
											});
									}
									
									function addRowToFinalTable() {
										var flag="false";
										if(document.getElementById('finalDiagnosis').value == ""){
											alert("Select Final Diagnosis");
											flag = "true";
										}
										if (document.getElementById('finaltablelength').value>=1) {
											var a=document.getElementById('finaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( (document.getElementById('hfinalDiagnosiss'+b).value) == (document.getElementById('fDiagnosisID').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblFinal').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblFinal');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Final Diagnosis');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('Description');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Delete');
												cell4.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('finaltablelength').value=iteration;
											if(mlastRow>=0) {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="finSno"+iteration;
												el0.name="finSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hfinalDiagnosiss' + iteration;
												el2h.id = 'hfinalDiagnosiss' + iteration;
												el2h.value = document.getElementById('fDiagnosisID').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'finalDiagnosiss' + iteration;
												el2.id = 'finalDiagnosiss' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												el2.value= document.getElementById('finalDiagnosis').value;
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell3 = row.insertCell(2);
												var el3h = document.createElement('input');
												el3h.type = 'hidden';
												el3h.name = 'fddescription' + iteration;
												el3h.id = 'fddescription' + iteration;
												el3h.value = document.getElementById('finaldesc').value;
												el3h.size = 140;
												var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'fddescriptionn' + iteration;
												el3.id = 'fddescriptionn' + iteration;
												el3.setAttribute('class','input_field_color');
												el3.value= document.getElementById('finaldesc').value;
												el3.size = 100;
												if(el2.value != 'JI01') {
													el3.readonly=true;
													el3.disabled=true;
												}	
												cell3.appendChild(el3);
												cell2.appendChild(el3h); 
												// create a new cell for delete
												var cell5 = row.insertCell(3);
												var el5 = document.createElement('img');
												el5.name = 'finDel' + iteration;
												el5.id = 'finDel' + iteration;
												el5.src="images/delete.png";
												el5.onclick = function(){deleteRecordFromFinalTable(iteration)};
												cell5.appendChild(el5);
											}
										}
									}
									
									//Delete record from Provisional Table
									function deleteRecordFromFinalTable(index) {
										document.getElementById('finDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('finaltablelength').value;
														document.getElementById("tblFinal").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hfinalDiagnosiss'+i).id			=	'hfinalDiagnosiss' + j;
																document.getElementById('hfinalDiagnosiss'+j).name			=	'hfinalDiagnosiss' + j;
																document.getElementById('finalDiagnosiss'+i).id				=	'finalDiagnosiss' + j;
																document.getElementById('finalDiagnosiss'+j).name			=	'finalDiagnosiss' + j;
																document.getElementById('fddescription' + i).id				=	'fddescription' + j;
																document.getElementById('fddescription' + j).name			=	'fddescription' + j;
																document.getElementById('fddescriptionn' + i).id			=	'fddescriptionn' + j;
																document.getElementById('fddescriptionn' + j).name			=	'fddescriptionn' + j;
																document.getElementById('finDel' + i).id					=	'finDel' + j;
																document.getElementById('finDel' + j).name					=	'finDel' + j;
																document.getElementById('finSno' + i).id					=	'finSno' + j;
																document.getElementById('finSno' + j).name					=	'finSno' + j;
																document.getElementById('finSno' + j).innerHTML				=	j;
																document.getElementById('finDel' + j).onclick				=	function(){deleteRecordFromFinalTable(j)};
															}(i));	
														}
														document.getElementById('finaltablelength').value					=	length-1;
														if(document.getElementById('finaltablelength').value == 0) {
															document.getElementById("tblFinal").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('finaltablelength').value != 0){
														document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
													}
												}
											});
									}
									
									function addRowToIPInstTable() {
										var flag="false";
										if(document.getElementById('ipInstruction').value == "default"){
											alert("Select IP Instruction to nurse");
											flag = "true";
										}
										if (document.getElementById('ipinsttablelength').value>=1) {
											var a=document.getElementById('ipinsttablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( (document.getElementById('hipInstructions'+b).value) == (document.getElementById('ipInstruction').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblIPInst').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblIPInst');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell2 = row.insertCell(1);
												var textNode = document.createTextNode('Instruction');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(2);
												var textNode = document.createTextNode('UOM');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(3);
												var textNode = document.createTextNode('Interval');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(4);
												var textNode = document.createTextNode('Start Date');
												cell5.appendChild(textNode);
												var cell6 = row.insertCell(5);
												var textNode = document.createTextNode('End Date');
												cell6.appendChild(textNode);
												var cell7 = row.insertCell(6);
												var textNode = document.createTextNode('Description');
												cell7.appendChild(textNode);
												var cell9 = row.insertCell(7);
												var textNode = document.createTextNode('Delete');
												cell9.appendChild(textNode);
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('ipinsttablelength').value=iteration;
											if(mlastRow>=0) {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="ipSno"+iteration;
												el0.name="ipSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												// create a new cell  --2
												var cell2 = row.insertCell(1);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hipInstructions' + iteration;
												el2h.id = 'hipInstructions' + iteration;
												el2h.value = document.getElementById('ipInstruction').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'ipInstructions' + iteration;
												el2.id = 'ipInstructions' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												getClinicalDescriptionFromId(document.getElementById('ipInstruction').value,'ipInstructions','ipInstructions',iteration);
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell3 = row.insertCell(2);
												var el3 = document.createElement('select');
												el3.name = 'uom' + iteration;
												el3.id = 'ipuom' + iteration;
												el3.setAttribute('class','input_field_color');
												var objOption1 = document.createElement('option');
												objOption1.text="Days"; 
												objOption1.value="1007";
												el3.options.add(objOption1)
												cell3.appendChild(el3);
												// create a new cell   --4
												var cell4 = row.insertCell(3);
												var el4 = document.createElement('select');
												el4.name = 'interval' + iteration;
												el4.id = 'interval' + iteration;
												el4.setAttribute('class','input_field_color');
												for(i=0;i<20;i++){
													var objOption0 = document.createElement('option');
													objOption0.text=i; 
													objOption0.value=i;
													el4.options.add(objOption0)
												}	
												cell4.appendChild(el4);
												// create a new cell   --5
												var cell5 = row.insertCell(4);
												var el5 = document.createElement('input');
												el5.type = 'text';
												el5.name = 'ipstartDate' + iteration;
												el5.id = 'ipstartDate' + iteration;
												el5.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],past[#ipendDate'+iteration+'],maxSize[10]] text-input datepicker ');
												el5.size = 11;
												el5.value="";
												cell5.appendChild(el5);
												// create a new cell   --6
												var cell6 = row.insertCell(5);
												var el6 = document.createElement('input');
												el6.type = 'text';
												el6.name = 'ipendDate' + iteration;
												el6.id = 'ipendDate' + iteration;
												el6.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],maxSize[10]] text-input datepicker ');
												el6.size = 11;
												el6.value="";
												cell6.appendChild(el6);
												// create a new cell   --7
												var cell7 = row.insertCell(6);
												var el7 = document.createElement('textarea');
												el7.name = 'ipdescription' + iteration;
												el7.id = 'ipdescription' + iteration;
												el7.style.width ='178px';
												el7.style.height= '27px';
												el7.style.overflow="auto";
												el7.setAttribute('class','input_field_color');
												el7.cols= 8;
												el7.style.overflow="auto";
												cell7.appendChild(el7);
												//create new cell for delete
												var cell9 = row.insertCell(7);
												var el9 = document.createElement('img');
												el9.name = 'ipInstDel' + iteration;
												el9.id = 'ipInstDel' + iteration;
												el9.src="images/delete.png";
												el9.onclick = function(){deleteRecordFromIPInstTable(iteration)};
												cell9.appendChild(el9);
											}
										}
										ipInstDynCalendar(iteration);
										$("#patientHistory").validationEngine();
									}
									
									//Delete rows from  IP Inst table
									function deleteRecordFromIPInstTable(index) {
										document.getElementById('ipInstDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('ipinsttablelength').value;
														document.getElementById("tblIPInst").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('hipInstructions'+i).id		=	'hipInstructions' + j;
																document.getElementById('hipInstructions'+j).name	=	'hipInstructions' + j;
																document.getElementById('ipInstructions'+i).id		=	'ipInstructions' + j;
																document.getElementById('ipInstructions'+j).name	=	'ipInstructions' + j;
																document.getElementById('ipuom' + i).id				=	'ipuom' + j;
																document.getElementById('ipuom' + j).name			=	'uom' + j;
																document.getElementById('interval' + i).id			=	'interval' + j;
																document.getElementById('interval' + j).name		=	'interval' + j;
																document.getElementById('ipstartDate' + i).id		=	'ipstartDate' + j;
																document.getElementById('ipstartDate' + j).name		=	'ipstartDate' + j;
																document.getElementById('ipstartDate' + j).setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],past[#ipendDate'+j+'],maxSize[10]] text-input datepicker ');
																document.getElementById('ipendDate' + i).id			=	'ipendDate' + j;
																document.getElementById('ipendDate' + j).name		=	'ipendDate' + j;
																document.getElementById('ipdescription' + i).id		=	'ipdescription' + j;
																document.getElementById('ipdescription' + j).name	=	'ipdescription' + j;
																document.getElementById('ipInstDel' + i).id			=	'ipInstDel' + j;
																document.getElementById('ipInstDel' + j).name		=	'ipInstDel' + j;
																document.getElementById('ipSno' + i).id				=	'ipSno' + j;
																document.getElementById('ipSno' + j).name			=	'ipSno' + j;
																document.getElementById('ipSno' + j).innerHTML 		=	j;
																document.getElementById('ipInstDel' + j).onclick	=	function(){deleteRecordFromIPInstTable(j)};
																ipInstReArangeId(j);
																ipInstDynCalendar(j);
															}(i));
																
														}
														document.getElementById('ipinsttablelength').value			=	length-1;
														if(document.getElementById('ipinsttablelength').value == 0) {
															document.getElementById("tblIPInst").deleteRow(0);
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('ipinsttablelength').value != 0){
														document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
													}
												}
											});
									}

									//Detaching calender from the row.
									function ipInstReArangeId(num){
										$('#ipstartDate'+num).datepicker("destroy");
										$('#ipendDate'+num).datepicker("destroy");
									}
									function ipInstDynCalendar(num){
										$('#ipstartDate'+num).datepicker({
											minDate:0,
											dateFormat: 'dd/mm/yy',
										});
										$('#ipendDate'+num).datepicker({
											minDate:0,
											dateFormat: 'dd/mm/yy',
										});
									}
									
									function addScheduleRows(noOfRows) {
										var mlastRow		=	document.getElementById('tblSchedule').rows.length-1;
										var tbl				=	document.getElementById('tblSchedule');
										lastRow				=	tbl.rows.length;
										var iteration		=	lastRow;
										var row				=	tbl.insertRow(lastRow);
										var cheif			=	document.getElementById('generalExam').value;
										var flag			=	"false";
										if(lastRow == 0) {
											$(row).addClass('hder');
										}
										if(mlastRow == -1) {
											var cell0		=	row.insertCell(0);
											var textNode	=	document.createTextNode('S.No.');
											cell0.appendChild(textNode);
											var cell1		=	row.insertCell(1);
											var textNode	=	document.createTextNode('Doctor');
											cell1.appendChild(textNode);
											var cell2		=	row.insertCell(2);
											var textNode	=	document.createTextNode('Schedule Time');
											cell2.appendChild(textNode);
											var cell3		=	row.insertCell(3);
											var textNode	=	document.createTextNode('Schedule Date');
											cell3.appendChild(textNode);
											var iteration	=	1;
											var row			=	tbl.insertRow(1);
											mlastRow		=	0;
										}
										if(mlastRow >= 0) {
											// if there's no header row in the table, then iteration = lastRow + 1 
											// create a new cell  --0 or Index
											var cell0 		= 	row.insertCell(0);
											var textNode 	= 	document.createTextNode(iteration);
											cell0.appendChild(textNode);
											var cell1 		= 	row.insertCell(1);
											var el1 		= 	document.createElement('input');
											el1.type 		= 	'text';
											el1.className	=	'input_field_small ';
											el1.name 		= 	'doctor' + iteration;
											el1.id 			= 	'doctor' + iteration;
											el1.readOnly	=	true;
											cell1.appendChild(el1);
											var cell2 		= 	row.insertCell(2);
											var el2 		= 	document.createElement('input');
											el2.type 		= 	'text';
											el2.className	=	'input_field_small ';
											el2.name 		= 	'scheduleTime' + iteration;
											el2.id 			= 	'scheduleTime' + iteration;
											el2.readOnly	=	true;
											cell2.appendChild(el2);
											var cell3 		= 	row.insertCell(3);
											var el3 		= 	document.createElement('input');
											el3.type 		= 	'text';
											el3.className	=	'input_field_small ';
											el3.name 		= 	'scheduleDate' + iteration;
											el3.id 			= 	'scheduleDate' + iteration;
											el3.readnly	=	true;
											cell3.appendChild(el3);
										}
										document.getElementById('scheduleTblLength').value		=	iteration;
									}
									
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="20%" align="right">Provisional Diagnosis</td>
													<td width="80%" ><input type="text" name="provisionalDiagnosis" id="provisionalDiagnosis" size="10" readonly="readonly" class="input_field_medium"/><input type="hidden" id="pDiagnosisID" name="pDiagnosisID"/>
														<input type="hidden" id="provdesc" name="provdesc"/>
														<input name="button2" type="button" onclick="MM_openBrWindow('ICDSearchSFS.jsp?purpose=proDiag','123','scrollbars=yes,width=1075,height=650')"  value="..." />&nbsp;<input type="button" name="add" value="Add" onclick="addRowToProvisionalTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblProvisional" border="0" width="100%">
												<input type="hidden" name="provisionaltablelength" id="provisionaltablelength" />  
											</table>
										</td>
									</tr> 
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="20%" align="right">Final Diagnosis</td>
													<td width="80%" >
														<input type="text" name="finalDiagnosis" id="finalDiagnosis" size="10" readonly="readonly" class="input_field_medium"/>
														<input type="hidden" id="fDiagnosisID" name="fDiagnosisID"/>
														<input type="hidden" id="finaldesc" name="finaldesc"/>
														<input name="button2" type="button" onclick="MM_openBrWindow('ICDSearchSFS.jsp?purpose=finDiag','123','scrollbars=yes,width=1075,height=650')"  value="..." />&nbsp;<input type="button" name="add" value="Add" onclick="addRowToFinalTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblFinal" border="0" width="100%">
												<input type="hidden" name="finaltablelength" id="finaltablelength" />  
											</table>
										</td>
									</tr>
									<tr id="ipinst" style="display:none;">
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="20%" align="right">IP Instruction to nurse</td>
													<td width="100%">
														<select name="ipInstruction" id="ipInstruction" >
															<option value="default"></option>
			<% 												try{
																Hashtable ht		= 	util.getIpInstructionList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select> &nbsp;<input type="button" name="add" value="Add" onclick="addRowToIPInstTable();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblIPInst" border="0" width="100%">
												<input type="hidden" name="ipinsttablelength" id="ipinsttablelength" />  
											</table>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width=20% align="right">Comments<span class="mandatory"></span></td>
													<td width=80%><textarea name="comments" id="comments" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
												</tr>
												<tr>
													<td  width=20% align="right">Advice<span class="mandatory"></span></td>
													<td><textarea name="advice" id="advice" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
												</tr>
											<tr>
													<td width=20% align="right">Follow Up</td>
													<td align="left">
														<a href="bookscheduling.do" target="_blank">Next Appointment Scheduling</a>&nbsp;			
														<input type="button" name="getDetails" id="getDetails" value="Get Details" onclick="getScheduleDetails()"/>
														<input type="hidden" name="schedule" id="schedule"/>
													</td>
												</tr>
												<tr>
													<td align=left colspan="2">
														<table class="odd" id="tblSchedule" width="100%" style=""></table>
														<input type="hidden" name="scheduleTblLength" id="scheduleTblLength" />  
													</td>
												</tr>
												<tr>
													<td align="right">Appointment</td>
													<td><input type="text" name="appointment" id="appointment" class="input_field_medium" /></td>
												</tr>
												<tr>
													<td align="right">Progress Notes</td>
													<td><textarea name="progressNote" id="progressNote" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
							<!--  END OF DIAGNOSIS TAB  --><!--  START OF UPLOAD IMAGE TAB  -->
							<div class="tab-page" id="uploadtab">
								<h2 id="tab5" class="tab">Upload Images</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "uploadtab" ) );
								</script>
								<table cellpadding="0" cellspacing="0" border="0" width="100%">
									<tr>
										<td colspan="2"><fieldset class="step"><legend>Capture through Camera</legend></fieldset></td>
									</tr>
									<tr>
										<td><p id="status" style="height:10px; color:#c00;font-weight:bold;">notify: Camera started</p></td>
									</tr>
									<tr>
										<td><div id="webcam"></div><p style="width:360px;text-align:center;font-size:12px"><a href="javascript:webcam.capture(3);changeFilter();void(0);">Take a picture after 3 seconds</a> | <a href="javascript:webcam.capture();changeFilter();void(0);">Take a picture instantly</a></p></td>
										<td><div id="imgHolder"></div>
										<p><canvas id="canvas" height="240" width="320" style="display:none"></canvas></p>
											<script type="text/javascript">
												var pos = 0;
												var ctx = null;
												var cam = null;
												var image = null;
												var filter_on = false;
												var filter_id = 0;
												// variables for image capture & thumbnail view
												var di	=	0;
												var myArray = new Array();
												
												function changeFilter() {
													if (filter_on) {
														filter_id = (filter_id + 1) & 7;
													}
												}
												function toggleFilter(obj) {
													if (filter_on =!filter_on) {
														obj.parentNode.style.borderColor = "#c00";
													} else {
														obj.parentNode.style.borderColor = "#333";
													}
												}
												jQuery("#webcam").webcam({
													width: 320,
													height: 240,
													mode: "callback",
													swffile: "webcam_files/jscam_canvas_only.swf",
													onTick: function(remain) {
														if (0 == remain) {
															jQuery("#status").text("Cheese!");
														} else {
															jQuery("#status").text(remain + " seconds remaining...");
														}
													},
													onSave: function(data) {
														var col = data.split(";");
														var img = image;
														if (false == filter_on) {
															for(var i = 0; i < 320; i++) {
																var tmp = parseInt(col[i]);
																img.data[pos + 0] = (tmp >> 16) & 0xff;
																img.data[pos + 1] = (tmp >> 8) & 0xff;
																img.data[pos + 2] = tmp & 0xff;
																img.data[pos + 3] = 0xff;
																pos+= 4;
															}
														} else {
															var id = filter_id;
															var r,g,b;
															var r1 = Math.floor(Math.random() * 255);
															var r2 = Math.floor(Math.random() * 255);
															var r3 = Math.floor(Math.random() * 255);
															for(var i = 0; i < 320; i++) {
																var tmp = parseInt(col[i]);
																/* Copied some xcolor methods here to be faster than calling all methods inside of xcolor and to not serve complete library with every req */
																if (id == 0) {
																	r = (tmp >> 16) & 0xff;
																	g = 0xff;
																	b = 0xff;
																} else if (id == 1) {
																	r = 0xff;
																	g = (tmp >> 8) & 0xff;
																	b = 0xff;
																} else if (id == 2) {
																	r = 0xff;
																	g = 0xff;
																	b = tmp & 0xff;
																} else if (id == 3) {
																	r = 0xff ^ ((tmp >> 16) & 0xff);
																	g = 0xff ^ ((tmp >> 8) & 0xff);
																	b = 0xff ^ (tmp & 0xff);
																} else if (id == 4) {
																	r = (tmp >> 16) & 0xff;
																	g = (tmp >> 8) & 0xff;
																	b = tmp & 0xff;
																	var v = Math.min(Math.floor(.35 + 13 * (r + g + b) / 60), 255);
																	r = v;
																	g = v;
																	b = v;
																} else if (id == 5) {
																	r = (tmp >> 16) & 0xff;
																	g = (tmp >> 8) & 0xff;
																	b = tmp & 0xff;
																	if ((r+= 32) < 0) r = 0;
																		if ((g+= 32) < 0) g = 0;
																			if ((b+= 32) < 0) b = 0;
																} else if (id == 6) {
																	r = (tmp >> 16) & 0xff;
																	g = (tmp >> 8) & 0xff;
																	b = tmp & 0xff;
																	if ((r-= 32) < 0) r = 0;
																		if ((g-= 32) < 0) g = 0;
																			if ((b-= 32) < 0) b = 0;
																} else if (id == 7) {
																	r = (tmp >> 16) & 0xff;
																	g = (tmp >> 8) & 0xff;
																	b = tmp & 0xff;
																	r = Math.floor(r / 255 * r1);
																	g = Math.floor(g / 255 * r2);
																	b = Math.floor(b / 255 * r3);
																}
																img.data[pos + 0] = r;
																img.data[pos + 1] = g;
																img.data[pos + 2] = b;
																img.data[pos + 3] = 0xff;
																pos+= 4;
															}
														}
														if (pos >= 4 * 320 * 240) {
															ctx.putImageData(img, 0, 0);
															/*var jqxhr = $.post("ajaxAction.do?dispatch=uploadPhoto", {type: "data", image: canvas.toDataURL("image/png"),success: function (data) {	}	})
															.done(function(responseText) { 
																//alert(responseText);																
															}) */															
															localStorage.clear();
															localStorage.setItem(di, canvas.toDataURL("image/png"));
															var newImag 	= { "imgId": di,
																				"imgVal":canvas.toDataURL("image/png")};
															myArray.push(newImag);
															var imag 		= 	localStorage.getItem(di);
															$("#tmpImg").attr("src", localStorage.getItem(di));
															createThumbNail(imag,di);
															di++;
															var JSONString	=	JSON.stringify(myArray);
															document.getElementById("jsonImg").value	=	JSONString.toString();
														}
														if (pos >= 0x4B000) {
															ctx.putImageData(img, 0, 0);
															pos = 0;
														}
													},
													onCapture: function () {
														webcam.save('webCamSave.jsp');
														jQuery("#flash").css("display", "block");
														jQuery("#flash").fadeOut(100, function () {
															jQuery("#flash").css("opacity", 1);
														});
													},
													debug: function (type, string) {
														jQuery("#status").html(type + ": " + string);
													},
													onLoad: function () {
														var cams = webcam.getCameraList();
														for(var i in cams) {
															jQuery("#cams").append("<li>" + cams[i] + "</li>");
														}
													}
												});
												
												function createThumbNail(imag,i){
													var divTag = document.createElement('div');												
													divTag.setAttribute("id", "imgThumb"+i);
													divTag.setAttribute("name", "imgThumb"+i);
													divTag.setAttribute("style", "border: 3px solid #CCCCCC;display:table;padding:4px;");
													var imgTag = document.createElement('img');
													imgTag.setAttribute("src", imag);
													imgTag.setAttribute("width", "80");
													imgTag.setAttribute("height", "60");
													divTag.appendChild(imgTag);
													var closeImgTag = document.createElement('img');
													closeImgTag.setAttribute("src", "images/x.png");
													closeImgTag.onclick = function(){removeImage(i);};
													divTag.appendChild(closeImgTag);
													imgHolder.appendChild(divTag);
												}
												
												function removeImage(i){
													document.getElementById("imgThumb"+i).style.display	=	"none";
													localStorage.removeItem(i);
													myArray.remove("imgId", i);
													if(myArray.length>0) {
														var JSONString	=	JSON.stringify(myArray);
														document.getElementById("jsonImg").value	=	JSONString.toString();
													} else {
														document.getElementById("jsonImg").value	=	"";
													}
												}
												
												Array.prototype.remove = function(name, value) {  
													var rest = $.grep(this, function(item){    
														return (item[name] !== value); // <- You may or may not want strict equality
													});
													this.length = 0;
													this.push.apply(this, rest);
													return this; // <- This seems like a jQuery-ish thing to do but is optional
												};

												function getPageSize() {
													var xScroll, yScroll;
													if (window.innerHeight && window.scrollMaxY) {
														xScroll = window.innerWidth + window.scrollMaxX;
														yScroll = window.innerHeight + window.scrollMaxY;
													} else if (document.body.scrollHeight > document.body.offsetHeight){ // all but Explorer Mac
														xScroll = document.body.scrollWidth;
														yScroll = document.body.scrollHeight;
													} else { // Explorer Mac...would also work in Explorer 6 Strict, Mozilla and Safari
														xScroll = document.body.offsetWidth;
														yScroll = document.body.offsetHeight;
													}
													var windowWidth, windowHeight;
													if (self.innerHeight) { // all except Explorer
														if(document.documentElement.clientWidth){
															windowWidth = document.documentElement.clientWidth;
														} else {
															windowWidth = self.innerWidth;
														}
														windowHeight = self.innerHeight;
													} else if (document.documentElement && document.documentElement.clientHeight) { // Explorer 6 Strict Mode
														windowWidth = document.documentElement.clientWidth;
														windowHeight = document.documentElement.clientHeight;
													} else if (document.body) { // other Explorers
														windowWidth = document.body.clientWidth;
														windowHeight = document.body.clientHeight;
													}
													// for small pages with total height less then height of the viewport
													if(yScroll < windowHeight){
														pageHeight = windowHeight;
													} else {
														pageHeight = yScroll;
													}
													// for small pages with total width less then width of the viewport
													if(xScroll < windowWidth){
														pageWidth = xScroll;
													} else {
														pageWidth = windowWidth;
													}
													return [pageWidth, pageHeight];
												}
												window.addEventListener("load", function() {
													jQuery("body").append("<div id=\"flash\"></div>");
													var canvas = document.getElementById("canvas");
													if (canvas.getContext) {
														ctx = document.getElementById("canvas").getContext("2d");
														ctx.clearRect(0, 0, 320, 240);
														var img = new Image();
														img.src = "images/neura_logo.png";
														img.onload = function() {
															ctx.drawImage(img, 129, 89);
														}
														image = ctx.getImageData(0, 0, 320, 240);
													}
													var pageSize = getPageSize();
													jQuery("#flash").css({ height: pageSize[1] + "px" });
												}, false);
												window.addEventListener("resize", function() {
													var pageSize = getPageSize();
													jQuery("#flash").css({ height: pageSize[1] + "px" });
												}, false);
												
												
												function addFileRows() {
													var mlastRow	=	document.getElementById('fileTable').rows.length-1;
													var tbl 		= 	document.getElementById('fileTable');
													var lastRow 	= 	tbl.rows.length;
													// if there's no header row in the table, then iteration = lastRow + 1
													var iteration 	= 	lastRow;
													var row 		= 	tbl.insertRow(lastRow);
													var cell1 		= 	row.insertCell(0);
													var el1 		= 	document.createElement('input');
													el1.type 		= 	'file';
													el1.name 		= 	'uploads['+iteration+']';
													el1.id 			= 	'file' + iteration;
													cell1.appendChild(el1);
													document.getElementById("fileTableLength").value=lastRow; 
												}
												
											</script>
										</td>
									</tr>
									<tr>
										<td colspan="2"></td>
									</tr>
									<tr style="display:none;">
										<td>Uploaded images</td>
										<td> <img id="tmpImg" name="tmpImg" border="0" src="" alt="image" width="304" height="228"></td>
									</tr>
									<tr>
										<td colspan="2"></td>
									</tr>
									<tr>
										<td colspan="2"><fieldset class="step"><legend>Upload Images</legend></fieldset></td>
									</tr>
									<tr>
										<td>Images to Upload</td>
										<td>
											<table id="fileTable" name="fileTable" width="100%" border="0">
												<tr>
													<td>
														<input id="file1" accept="image/jpeg,image/gif,image/png" type="file" name="uploads[0]"/> &nbsp;
														<input type="button" id="add" name="add" value="add Files" onclick="addFileRows()"/>
														<input type="hidden" id="fileTableLength" name="fileTableLength"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
							<!--  END OF UPLOAD IMAGE TAB  --><!--  START OF Rx TAB  -->
							<div class="tab-page" id="rxtab">
								<h2 id="tab4" class="tab">Rx</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "rxtab" ) );
								</script>
								<script>

									function enableMOPValue(val,i) {
										if(val == "Dose") {
											document.getElementById("mopValue"+i).value	=	"";
											document.getElementById("mopValue"+i).disabled = false;
										} else {
											document.getElementById("mopValue"+i).value	=	"";
											document.getElementById("mopValue"+i).disabled = true;
										}
									}
									
									function checkDosage(val,i) {
										var dUom	=	'durationUom'+i;
										var uom 	= 	'duration'+i;
										if(val == "SOS"|| val == "STAT") {
											$("select[name='"+dUom+"'] option[value='Days']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Days']").attr("disabled", true);
											if(val == "STAT") {
												$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
												$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
											} else {
												$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
												$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
											}
										} else if(val == "HS") {
											$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
											$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Days']").attr("disabled", false);
										} else {
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Days']").attr("disabled", false);
											$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
											$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
										}
										calQuantity(val,i);
									}
									
									function calQuantity(val,i) {
										var dUom		=	document.getElementById('durationUom'+i).value;
										var uom 		= 	document.getElementById('duration'+i).value;
										var dosage 		=	document.getElementById('dosages'+i).value;
										var calDosage 	= 	0;
										var calDUom		=	0;
										if(dosage != "") {  
											if(dosage == "OD") {
												calDosage 	= 	1;
											} else if(dosage == "BD") {
												calDosage 	= 	2;
											} else if(dosage == "TD") {
												calDosage 	= 	3;
											} else if(dosage == "QD") {
												calDosage 	= 	4;
											} else if(dosage == "HS") {
												calDosage 	= 	1;
											} else if(dosage == "SOS") {
												calDosage 	= 	1;
											} else if(dosage == "STAT") {
												calDosage 	= 	1;
											}
											if(dUom != "") {
												if(dUom == "Days") {
													calDUom = 	1;
												} else if(dUom == "Weeks") {
													calDUom = 	7;
												} else if(dUom == "Months") {
													calDUom = 	30;
												} else if(dUom == "Years") {
													calDUom = 	365;
												}
												if(uom != 0) {
													document.getElementById('hQuantity'+i).value= Number(calDosage) * Number(calDUom) * Number(uom);
												}
											}
										}									
									}
									
									function calDrugQuantity(val,i) {
										var dUom		=	document.getElementById('durationUom'+i).value;
										var uom 		= 	document.getElementById('durationD'+i).value;
										var dosage 		=	document.getElementById('dosages'+i).value;
										var calDUom		=	0;
										if(dosage != "") {  
											if(dUom != "") {
												if(dUom == "Days") {
													calDUom = 	1;
												} else if(dUom == "Weeks") {
													calDUom = 	7;
												} else if(dUom == "Months") {
													calDUom = 	30;
												} else if(dUom == "Years") {
													calDUom = 	365;
												}
												if(uom != 0) {
													//document.getElementById('hQuantity'+i).value= Number(dosage) * Number(calDUom) * Number(uom);
													document.getElementById('hQuantity'+i).value	= 	document.getElementById('dosages'+i).value;
												}
											}
										}
									}

									function addRowToDrugsTable() {
										if(document.getElementById("patientID").value==""){
											alert("select Patient ID");
											document.getElementById('drugs').value = "";
											return false;
										}
										var flag="false";
										if(document.getElementById('drugs').value == ""){
											alert("Select Drug");
											flag = "true";
										}
										if (document.getElementById('drugstablelength').value>=1) {
											var a=document.getElementById('drugstablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( (document.getElementById('hdrugss'+b).value) == (document.getElementById('drugsID').value) ) {
													alert('Record Already there, Update that Record');
													flag="true";
													document.getElementById('drugs').value="";
													document.getElementById('drugs').readOnly=false;
													document.getElementById('drugsID').value="";
												}
											}
										}
										if (flag!="true") {
											var mlastRow=document.getElementById('tblDrugs').rows.length-1;
											var aRow1 = document.getElementById('txtRow1'+mlastRow);
											var tbl = document.getElementById('tblDrugs');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
												$(row).addClass('hder');
											var flag="flase";
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('S.No.');
												cell0.appendChild(textNode);
												var cell11 = row.insertCell(1);
												var textNode = document.createTextNode('');
												cell11.appendChild(textNode);
												var cell2 = row.insertCell(2);
												var textNode = document.createTextNode('Drugs');
												cell2.appendChild(textNode);
												var cell3 = row.insertCell(3);
												var textNode = document.createTextNode('Molecule');
												cell3.appendChild(textNode);
												var cell4 = row.insertCell(4);
												var textNode = document.createTextNode('Route');
												cell4.appendChild(textNode);
												var cell5 = row.insertCell(5);
												var el55=document.createElement("div");
												var sp = document.createElement("span");
												sp.className="mandatory";
												var sptxt = document.createTextNode("*");
												sp.appendChild(sptxt);
												var textNode = document.createTextNode('Dosage');												
												el55.appendChild(textNode);
												el55.appendChild(sp);
												cell5.appendChild(el55);
												var cell6 = row.insertCell(6);
												var el66=document.createElement("div");
												var sp = document.createElement("span");
												sp.className="mandatory";
												var sptxt = document.createTextNode("*");
												sp.appendChild(sptxt);
												var textNode = document.createTextNode('Duration');
												el66.appendChild(textNode);
												el66.appendChild(sp);
												cell6.appendChild(el66);
												var cell7 = row.insertCell(7);
												var el77=document.createElement("div");
												var sp = document.createElement("span");
												sp.className="mandatory";
												var sptxt = document.createTextNode("*");
												sp.appendChild(sptxt);
												var textNode = document.createTextNode('Duration UOM');
												el77.appendChild(textNode);
												el77.appendChild(sp);
												cell7.appendChild(el77);
												var cell8 = row.insertCell(8);
												var textNode = document.createTextNode('Strength');
												cell8.setAttribute("style","display:none;");
												cell8.appendChild(textNode);
												var cell9 = row.insertCell(9);
												var textNode = document.createTextNode('I/E');
												cell9.setAttribute("style","display:none;");
												cell9.appendChild(textNode);
												var cell10 = row.insertCell(10);
												var textNode = document.createTextNode('Stock');
												cell10.appendChild(textNode);
												var cell11 = row.insertCell(11);
												var textNode = document.createTextNode('Description');
												cell11.appendChild(textNode);
												var cell12 = row.insertCell(12);
												var textNode = document.createTextNode('Delete');
												cell12.appendChild(textNode);												
												var iteration = 1;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('drugstablelength').value=iteration;
											if(mlastRow>=0) {
												// if there's no header row in the table, then iteration = lastRow + 1 
												// create a new cell  --0 or Index
												var cell0 = row.insertCell(0);
												var el0=document.createElement("div");
												el0.id="drugsSno"+iteration;
												el0.name="drugsSno"+iteration;
												var textNode = document.createTextNode(iteration);
												el0.appendChild(textNode);
												cell0.appendChild(el0);
												//create a cell for Favourite
												checkFavDrug(document.getElementById('drugsID').value,document.getElementById("favUser").value,iteration);
												var cell11 = row.insertCell(1);
												var el11h = document.createElement('input');
												el11h.type = 'hidden';
												el11h.name = 'isFavDrug' + iteration;
												el11h.id = 'isFavDrug' + iteration;
												cell11.appendChild(el11h);
												var el11 = document.createElement('img');
												el11.name = 'fav' + iteration;
												el11.id = document.getElementById('drugsID').value;
												if(document.getElementById("favImage").value == "1" ) {
													el11.src="images/favourite_icon.png";
													el11.onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
												} else {
													el11.src="images/unfavourite_icon.png";
													el11.onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
												}
												cell11.appendChild(el11);												
												// create a new cell  --2
												var cell2 = row.insertCell(2);
												var el2h = document.createElement('input');
												el2h.type = 'hidden';
												el2h.name = 'hdrugss' + iteration;
												el2h.id = 'hdrugss' + iteration;
												el2h.value = document.getElementById('drugsID').value;
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'drugss' + iteration;
												el2.id = 'drugss' + iteration;
												el2.setAttribute('class','input_field_color');
												el2.size = 15;
												el2.readonly=true;
												el2.disabled=true;
												el2.value= document.getElementById('drugs').value;
												cell2.appendChild(el2);
												cell2.appendChild(el2h);
												// create a new cell   --3
												var cell3 = row.insertCell(3);
												var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'molecules' + iteration;
												el3.id = 'molecules' + iteration;
												el3.setAttribute('class','input_field_color');
												el3.value = document.getElementById('molecule').value;
												el3.readOnly=true;
												cell3.appendChild(el3);
												// create a new cell   --4
												var cell4 = row.insertCell(4);
												var el4 = document.createElement('input');
												el4.type = 'text';
												el4.name = 'route' + iteration;
												el4.id = 'route' + iteration;
												el4.setAttribute('class','input_field_color');
												el4.size = 11;
												el4.value = document.getElementById('route').value;
												el4.readOnly=true;
												cell4.appendChild(el4);
												// create a new cell   --5
												var cell5 = row.insertCell(5);
												var el5 = document.createElement('select');
												el5.name = 'dosages' + iteration;
												el5.id = 'dosages' + iteration;
												el5.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option') ;
												objOption0.text=""; 
												objOption0.value="";
												el5.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="OD";
												objOption1.value="OD";
												el5.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="BD";
												objOption2.value="BD";
												el5.options.add(objOption2)
												var objOption3 = document.createElement('option') ;
												objOption3.text="TD"; 
												objOption3.value="TD";
												el5.options.add(objOption3)
												var objOption4 = document.createElement('option') ;
												objOption4.text="QD"; 
												objOption4.value="QD";
												el5.options.add(objOption4)
												var objOption5 = document.createElement('option') ;
												objOption5.text="HS"; 
												objOption5.value="HS";
												el5.options.add(objOption5)
												var objOption6 = document.createElement('option') ;
												objOption6.text="SOS"; 
												objOption6.value="SOS";
												el5.options.add(objOption6)
												var objOption7 = document.createElement('option') ;
												objOption7.text="STAT"; 
												objOption7.value="STAT";
												el5.options.add(objOption7)
												el5.onchange = function() { checkDosage(this.value,iteration)};
												el5.className	=	"validate[required]";
												cell5.appendChild(el5);
												// create a new cell   --6
												var cell7 = row.insertCell(6);
												var el7 = document.createElement('select');
												el7.name = 'duration' + iteration;
												el7.id = 'duration' + iteration;
												el7.setAttribute('class','input_field_color');
												for(i=0;i<10;i++){
													var objOption0 = document.createElement('option') ;
													objOption0.text=i; 
													objOption0.value=i;
													el7.options.add(objOption0)
												}
												el7.onchange = function() { calQuantity(this.value,iteration)};
												el7.className	=	"validate[required]";
												cell7.appendChild(el7);
												// create a new cell   --6
												var cell6 = row.insertCell(7);
												var el6 = document.createElement('select');
												el6.name = 'durationUom' + iteration;
												el6.id = 'durationUom' + iteration;
												el6.setAttribute('class','input_field_color');
												var objOption0 = document.createElement('option') ;
												objOption0.text="";
												objOption0.value="";
												el6.options.add(objOption0)
												var objOption1 = document.createElement('option') ;
												objOption1.text="Days";
												objOption1.value="Days";
												el6.options.add(objOption1)
												var objOption2 = document.createElement('option') ;
												objOption2.text="Weeks";
												objOption2.value="Weeks";
												el6.options.add(objOption2)
												var objOption3 = document.createElement('option') ;
												objOption3.text="Months";
												objOption3.value="Months";
												el6.options.add(objOption3)
												var objOption4 = document.createElement('option') ;
												objOption4.text="Years";
												objOption4.value="Years";
												el6.options.add(objOption4)
												el6.onchange = function() { calQuantity(this.value,iteration)};
												el6.className	=	"validate[required]";
												cell6.appendChild(el6);
												// create a new cell   --8
												var cell8 = row.insertCell(8);
												var el8 = document.createElement('input');
												el8.type = 'text';
												el8.name = 'strength' + iteration;
												el8.id = 'strength' + iteration;
												el8.setAttribute('class','input_field_color');
												el8.size = 3;
												el8.value = document.getElementById('strength').value;
												el8.readOnly=true;
												cell8.setAttribute("style","display:none;");
												cell8.appendChild(el8);
												// create a new cell   --9
												var cell9 = row.insertCell(9);
												var el9 = document.createElement('input');
												el9.type = 'text';
												el9.name = 'ie' + iteration;
												el9.id = 'ie' + iteration;
												el9.setAttribute('class','input_field_color');
												el9.size = 3;
												el9.readOnly=true;
												cell9.setAttribute("style","display:none;");
												cell9.appendChild(el9);
												// create a new cell   --10
												var cell10 = row.insertCell(10);
												var el10 = document.createElement('input');
												el10.type = 'text';
												el10.name = 'stock' + iteration;
												el10.id = 'stock' + iteration;
												el10.setAttribute('class','input_field_color');
												el10.size = 11;
												el10.value = document.getElementById('stock').value;
												el10.readOnly=true;
												cell10.appendChild(el10);
												// create a new cell   --11
												var cell11 = row.insertCell(11);
												var el11 = document.createElement('textarea');
												el11.name = 'predescription' + iteration;
												el11.id = 'predescription' + iteration;
												el11.style.width ='200px';
												el11.style.height= '27px';
												el11.style.overflow="auto";
												el11.setAttribute('class','input_field_color');
												el11.cols= 8;
												el11.style.overflow="auto";
												var el11h = document.createElement('input');
												el11h.type = 'hidden';
												el11h.name = 'hQuantity' + iteration;
												el11h.id = 'hQuantity' + iteration;
												//el11h.value = document.getElementById('drugsID').value;
												cell11.appendChild(el11);
												cell11.appendChild(el11h);
												//create a cell for delete
												var cell12 = row.insertCell(12);
												var el12 = document.createElement('img');
												el12.name = 'DrugsDel' + iteration;
												el12.id = 'DrugsDel' + iteration;
												el12.src="images/delete.png";
												el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
												cell12.appendChild(el12);
											}
											document.getElementById('drugs').value="";
											document.getElementById('drugs').readOnly=false;
											document.getElementById('drugsID').value="";
											getDrugInteraction();
										}
										$("#patientHistory").validationEngine();
									}
									
									//Delete from Drugs Table
									function deleteRecordFromDrugsTable(index) {
										document.getElementById('DrugsDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('drugstablelength').value;
														document.getElementById("tblDrugs").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).innerHTML	=	j;
																document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
																document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
																document.getElementById('drugss'+i).id				=	'drugss' + j;
																document.getElementById('drugss'+j).name			=	'drugss' + j;
																document.getElementById('molecules' + i).id			=	'molecules' + j;
																document.getElementById('molecules' + j).name		=	'molecules' + j;
																document.getElementById('route' + i).id				=	'route' + j;
																document.getElementById('route' + j).name			=	'route' + j;
																document.getElementById('durationUom' + i).id		=	'durationUom' + j;
																document.getElementById('durationUom' + j).name		=	'durationUom' + j;
																document.getElementById('duration' + i).id			=	'duration' + j;
																document.getElementById('duration' + j).name		=	'duration' + j;
																document.getElementById('dosages' + i).id			=	'dosages' + j;
																document.getElementById('dosages' + j).name			=	'dosages' + j;
																document.getElementById('dosages' + j).onchange 	= 	function() { checkDosage(this.value,j)};
																document.getElementById('duration' + j).onchange 	= 	function() { calQuantity(this.value,j)};
																document.getElementById('durationUom' + j).onchange = 	function() { calQuantity(this.value,j)};
																document.getElementById('strength' + i).id			=	'strength' + j;
																document.getElementById('strength' + j).name		=	'strength' + j;
																document.getElementById('ie' + i).id				=	'ie' + j;
																document.getElementById('ie' + j).name				=	'ie' + j;
																document.getElementById('stock' + i).id				=	'stock' + j;
																document.getElementById('stock' + j).name			=	'stock' + j;
																document.getElementById('predescription' + i).id	=	'predescription' + j;
																document.getElementById('predescription' + j).name	=	'predescription' + j;
																document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
																document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
																document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
															}(i));	
														}
														document.getElementById('drugstablelength').value			=	length-1;
														if(document.getElementById('drugstablelength').value == 0) {
															document.getElementById("tblDrugs").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('drugstablelength').value != 0){
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													}
												}
											});
										}
									
									function getDrugInteraction(){
										var length=document.getElementById('drugstablelength').value;
										if(length>1){
											var myArray = new Array();
											for(var i=1;i<=length;i++){
												myArray.push(document.getElementById('hdrugss'+i).value);
											}
											var JSONString	=	JSON.stringify(myArray);
											jQuery.blockUI({ css: { 
												border: 'none', 
												padding: '10px', 
												backgroundColor: '#000', 
												'-webkit-border-radius': '10px', 
												'-moz-border-radius': '10px', 
												opacity: .5, 
												color: '#fff'
											} });
											var jqxhr = $.post("ajaxAction.do?dispatch=getDrugInteraction",{type: "data", drugs: JSONString.toString(),success: function (data) {	}	})
															.done(function(responseText) {
																if(responseText!="null"){
																	$('<div></div>').appendTo('body')
																		.html('<div"><h6>'+responseText+'</h6></div>')
																		.dialog({
																			modal: true, title: 'Drug to Drug Interaction', zIndex: 10000, autoOpen: true,
																			width: '350px', resizable: false,
																			buttons: {
																				ok: function () {
																					$(this).dialog("close");
																				}
																			},
																			close: function (event, ui) {
																				$(this).remove();
																			}
																		});
																}
																jQuery.unblockUI();	
															})
																	
										}
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#drugs" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchDrugs",
											select: function( event, ui ) {
												$( "#drugs" ).val( ui.item.name);
												$( "#drugsID" ).val( ui.item.id);
												$( "#molecule" ).val( ui.item.molecule);
												$( "#route" ).val( ui.item.route);
												$( "#strength" ).val( ui.item.strength);
												$( "#stock" ).val( ui.item.stock);
												document.getElementById("drugs").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("drugs").value='';
													document.getElementById("drugsID").value='';
													return false;
												}else{
													document.getElementById("drugs").readOnly=true;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.name +"</a>" )
											.appendTo( ul );											
										};
									});
									
									function resetDrugValue(){
										document.getElementById('drugsID').value="";
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
									}
									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#serviceName" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchClinicalServices",
											select: function( event, ui ) {
												$( "#serviceName" ).val( ui.item.name);
												$( "#serviceId" ).val( ui.item.id);
												document.getElementById("serviceName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("serviceName").value='';
													document.getElementById("serviceId").value='';
													return false;
												}else{
													document.getElementById("serviceName").readOnly=true;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
									});
									
									function resetServiceValue(){
										document.getElementById('serviceId').value="";
										document.getElementById('serviceName').value="";
										document.getElementById('serviceName').readOnly=false;
									}
									
									function getServicePriceandUOM() {
										if(document.getElementById("patientID").value==""){
											alert("select Patient ID");
											resetServiceValue();
											return false;
										}
										var str			=	document.getElementById('serviceId').value;
										var payer		=	1001;
										if(str == "") {
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Clinical Record', 
												message:  'Select Service', 
												timeout:   2000 
											});
											return false;
										}
										getServicePrice(str,payer);
									}
									
									function openServices(path)	{
										var url			=	'serviceList.do?serID='+path;
										window.open(url,'444','height=250, width=500');
									}
									
									// materialSFS
									function getMaterialIdFromMaterialSFS(id,lineNo,name) {
										document.getElementById('serviceId').value		=	id;
										document.getElementById('serviceName').value	=	name;
										document.getElementById('serviceName').focus();
									}
									
									function addServiceRows(result) {
										document.getElementById("serviceTbl").style.display ="table";
										var items		=	result.split("#");
										var mlastRow	=	document.getElementById('serviceTbl').rows.length;
										var tbl 		= 	document.getElementById('serviceTbl');
										var lastRow 	= 	tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										var iteration 	= 	lastRow;
										var row 		= 	tbl.insertRow(lastRow);		
										var cell0 		= 	row.insertCell(0);
										var el0			=	document.createElement("div");
										el0.id			=	"serSno"+iteration;
										el0.name		=	"serSno"+iteration;
										var textNode 	= 	document.createTextNode(iteration);
										el0.appendChild(textNode);
										cell0.appendChild(el0);										
										var cell1 		= 	row.insertCell(1);
										var el1 		= 	document.createTextNode("Self");
										cell1.appendChild(el1);
										var el11 		= 	document.createElement('input') ;
										el11.type		=	'hidden';
										el11.name		=	'payerPlan'+iteration;
										el11.id			=	'payerPlan'+iteration;
										el11.value		=	1001;
										cell1.appendChild(el11);
										var cell2 		= 	row.insertCell(2);
										var el2 		= 	document.createTextNode(items[1]);
										cell2.appendChild(el2);
										var el21 		= 	document.createElement('input') ;
										el21.type		=	'hidden';
										el21.name		=	'serviceGroup'+iteration;
										el21.id			=	'serviceGroup'+iteration;
										el21.value		=	items[0];
										cell2.appendChild(el21);				
										var cell3 		=	row.insertCell(3);
										var el3 		=	document.createTextNode(items[3]);
										cell3.appendChild(el3); 
										var el31 		= 	document.createElement('input') ;
										el31.type		=	'hidden';
										el31.name		=	'department'+iteration;
										el31.id			=	'department'+iteration;
										el31.value		=	items[2];
										cell3.appendChild(el31);
										var cell4 		= 	row.insertCell(4);
										if(items[0] != "1013") {
											var el4 	= 	document.createTextNode(items[5]);
											cell4.appendChild(el4);
										} else {  
											var newdiv 	= 	document.createElement('div');
											var divIdName 	= 	'my'+iteration+'Div';
											newdiv.setAttribute('id',divIdName);
											var serName = 	items[5];
											newdiv.innerHTML= 	"<a href=\"#\" onclick=\"openServices('"+items[4]+"')\">"+serName+"</a>";
											cell4.appendChild(newdiv);
										}
										var el41 		= 	document.createElement('input') ;
										el41.type		=	'hidden';
										el41.name		=	'service'+iteration;
										el41.id			=	'service'+iteration;
										el41.value		=	items[4];
										cell4.appendChild(el41);	 
										var cell5 		= 	row.insertCell(5);
										var el5 		= 	document.createTextNode(items[7]);
										cell5.appendChild(el5);
										var el51 		= 	document.createElement('input');
										el51.type 		= 	'hidden';
										el51.name 		= 	'servicePrice' + iteration;
										el51.id 		= 	'servicePrice' + iteration;
										el51.value		=	items[7];
										cell5.appendChild(el51);
										var cell6 		= 	row.insertCell(6);
										var el6		 	= 	document.createElement('input');
										el6.className	=	'input_field_text';
										el6.type		=	'text';
										el6.name 		= 	'frequency' + iteration;
										el6.id 			= 	'frequency' + iteration;
										if(items[0] == "1014") {
											el6.readOnly=	true;
										}
										el6.value		=	'1';
										el6.size 		= 	5;
										el6.maxLength 	= 	3;
										el6.className	=	"input_field_mdropdown validate[optional,custom[onlyNumbers]]";	
										cell6.appendChild(el6);
										var cell7 		= 	row.insertCell(7);
										var el7 		= 	document.createElement('select');
										el7.name 		= 	'uom' + iteration;
										el7.id 			= 	'uom' + iteration;
										el7.setAttribute('class','input_field_color');
										var objOption0 	= 	document.createElement('option') ;
										objOption0.text	=	""; 
										objOption0.value=	"";
										el7.options.add(objOption0)
										var objOption1 	=	document.createElement('option') ;
										objOption1.text	=	"Days"; 
										objOption1.value=	"Days";
										el7.options.add(objOption1)
										var objOption2 	=	document.createElement('option') ;
										objOption2.text	=	"Weeks"; 
										objOption2.value=	"Weeks";
										el7.options.add(objOption2)
										var objOption3 	=	document.createElement('option') ;
										objOption3.text	=	"Months";
										objOption3.value=	"Months";
										el7.options.add(objOption3)
										var objOption4 	=	document.createElement('option') ;
										objOption4.text	=	"Years"; 
										objOption4.value=	"Years";
										el7.options.add(objOption4)
										cell7.appendChild(el7);										
										var cell8 		=	row.insertCell(8);
										var el8 		= 	document.createElement('input');
										el8.type 		= 	'text';
										el8.name 		= 	'durationS' + iteration;
										el8.id 			= 	'durationS' + iteration;
										el8.setAttribute('class','input_field_medium validate[custom[integer]]');
										el8.size		=	5;
										el8.maxLength 	=	2;
										cell8.appendChild(el8);
										var cell9 		= 	row.insertCell(9);
										var el9 		= 	document.createTextNode(items[8]);
										cell9.appendChild(el9);
										var el91 		= 	document.createElement('input');
										el91.type 		= 	'hidden';
										el91.name 		= 	'minPrice' + iteration;
										el91.id 		= 	'minPrice' + iteration;
										el91.value		=	items[8];
										cell9.appendChild(el91);
										//create a cell for delete
										var cell10 = row.insertCell(10);
										var el10 = document.createElement('img');
										el10.name = 'ServcDel' + iteration;
										el10.id = 'ServcDel' + iteration;
										el10.src="images/delete.png";
										el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
										cell10.appendChild(el10);
										document.patientHistory.serviceTblLength.value	=	lastRow;
										resetServiceValue();
										$("#patientHistory").validationEngine();
									}
									
									//Delete from Services Table
									function deleteRecordFromServicesTable(index) {
										document.getElementById('ServcDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('serviceTblLength').value;
														document.getElementById("serviceTbl").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
																document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
																document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
																document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
																document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
																document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
																document.getElementById('department' + i).id		=	'department' + j;
																document.getElementById('department' + j).name		=	'department' + j;
																document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
																document.getElementById('service' + i).id			=	'service' + j;
																document.getElementById('service' + j).name			=	'service' + j;
																document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
																document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
																document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
																document.getElementById('frequency' + i).id			=	'frequency' + j;
																document.getElementById('frequency' + j).name		=	'frequency' + j;
																document.getElementById('uom' + i).id				=	'uom' + j;
																document.getElementById('uom' + j).name				=	'uom' + j;
																document.getElementById('durationS' + i).id			=	'durationS' + j;
																document.getElementById('durationS' + j).name		=	'durationS' + j;
																document.getElementById('minPrice' + i).id			=	'minPrice' + j;
																document.getElementById('minPrice' + j).name		=	'minPrice' + j;
																document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
																document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
																document.getElementById('serSno' + i).id			=	'serSno' + j;
																document.getElementById('serSno' + j).name			=	'serSno' + j;
																document.getElementById('serSno' + j).innerHTML 	=	j;
																document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
															}(i));	
														}
														document.getElementById('serviceTblLength').value		=	length-1;
														if(document.getElementById('serviceTblLength').value == 0) {
															//document.getElementById("serviceTbl").deleteRow(0);
															document.getElementById("serviceTbl").style.display ="none";
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('serviceTblLength').value != 0){
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
													}
												}
											});
									}

									function changeAutoCompleteSource(val) {
										if(val) {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs" );
											document.getElementById("favImage").value	=	"1";
										} else {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
											document.getElementById("favImage").value	=	"0";
										}
									}
									
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Services</td>
													<td align="left" width="80%" >
														<input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">
														<input type="hidden" name="serviceId"  id="serviceId">
														<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
														<span class="tblFooters">
															<input name="serviceBtn" type="button" value="..." id="serviceBtn" onclick="javascript:PopupCenter('materialSFS.jsp','111',835,650,'search')"/>
														</span>
														<input type="button" value="Add" onclick="getServicePriceandUOM();"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
												<tr class="hder">
													<td>S.No</td>
													<td>Payer</td>
													<td>Service Group</td>
													<td>Department</td>
													<td>Service</td>
													<td>Service Price</td>
													<td>Frequency</td>
													<td>UOM</td>
													<td>Duration</td>
													<td>Min. Price</td>
													<td>Delete</td>
												</tr>
											</table>
											<input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
										</td>
									</tr>
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="22%" align="right">Drugs</td>
													<td width="80%" >
														<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
														<input type="hidden" id="drugsID" name="drugsID"/>
														<input type="hidden" id="molecule" name="molecule"/>
														<input type="hidden" id="route" name="route"/>
														<input type="hidden" id="strength" name="strength"/>
														<input type="hidden" id="stock" name="stock"/> 
														<input type="hidden" id="patName" name="patName"/>
													<!--<input type="hidden" id="medicalDiscipline" name="medicalDiscipline"/>-->
														<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
														<input name="button2" type="button" onclick="MM_openBrWindow('drugSFS.jsp?purpose=drugs','123','scrollbars=yes,width=835,height=650')"  value="..." /> <input type="button" name="add" value="Add" onclick="addRowToDrugsTable(); "/>
														<input type="checkbox" id="favCheck" name="favCheck" onclick="changeAutoCompleteSource(this.checked)"/> From Favourites
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td> 
											<table class="odd" id="tblDrugs" border="0" width="100%">
												<input type="hidden" name="drugstablelength" id="drugstablelength" />  
											</table>
										</td>
									</tr>
									<tr>
										<th class="tblFooters" align="right" colspan=5>
											<input name="save" type="submit" onclick="return validations('saveClinicalRecord');" id="save" value="Save">
											<input type="submit" id="reset" name="reset" value="Reset"  onclick="set('resetAction');"/> 
											<input name="dispatch" id="dispatch" type="hidden">
										</th>
									</tr>
								</table>
							</div>
							<!--  END OF Rx TAB  --><!--  START OF Prescription TAB  -->
							<div class="tab-page" id="prescriptiontab">
								<h2 id="tab5" class="tab">Prescription</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "prescriptiontab" ) );
								</script>
								<input type="hidden" id="tempId" name="tempId" />
								<input name="prescription" type="submit" onclick="set('printPrescription');" id="prescription" value="Print Prescription">
							</div>
							<!--  END OF Prescription TAB  -->
						</div>
					</div>
					<input type="hidden" id="jsonImg" name="jsonImg" value="">
					<input type="hidden" id="favUser" name="favUser" value="">
					<input type="hidden" id="favImage" name="favImage" value="">	
				</form>
			</div>
		</div>
	</body>
</html>