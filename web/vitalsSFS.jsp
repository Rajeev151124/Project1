	<%@ page import="java.util.*"%>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%@ page import="java.util.ArrayList"%>
	<%@ page import="java.util.Iterator"%>
	<%@ page import="com.cgsl.neura.utility.Utility" %>
	<% Utility util = Utility.getInstance();
	%>
	<%@ page import="com.cgsl.neura.bean.PatientVitalsTbl" %>
	<%@ page import="java.util.HashMap"%>
	<%@ page import="java.util.Hashtable"%>
	<%@ page import="java.text.SimpleDateFormat"%>
	<%@ page import="java.text.DateFormat"%>
	<%@ page import="java.net.InetAddress"%> 
	<%@ page import="java.text.DecimalFormat"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
	<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientVitalsTbl" scope="page" /> 
	<head>	
	   <style>
                .pointerEvents{
                pointer-events:none !important;
                } .delete-button {
            background-color: red;
            color: white;
            padding: 10px;
            border: none;
            cursor: pointer;
            font-size: 16px;
            border-radius: 4px;
            transition: background-color 0.3s;
        }

        .delete-button:hover {
            background-color: darkred;
        }

        .hidden {
            display: none;
        }primarykey {
    display: none;
}     company .delete-button {
    background-color: #dc3545;
    color: white;
    padding: 5px 10px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
}#patientBannerTable{
					color:#000;
					background:#f3acac;
				}

		</style>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<!-- calender -->
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">  
		<!-- calender -->
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="highcharts/highcharts.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
	</head>
	
	<%
	String dateD		=	"";
	%>
	<script>
 document.addEventListener("keydown", function(event) {
        // Check if F5 key was pressed or Ctrl+Shift+R (keyCode 82 with Ctrl and Shift pressed)
        if (event.keyCode === 116 || (event.keyCode === 82 && event.ctrlKey && event.shiftKey)) {
            // Prevent default browser refresh action
            event.preventDefault();
        }
    });
	document.addEventListener("contextmenu", function (event) {
            event.preventDefault();
        });
		$(function(){
			$(function() {
			  $('#date').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
					
			   });
			});
		});//]]> 	
	
		function calculatePounds(val,field){
			var pounds = Math.round(val*2.2);
			document.getElementById(field).value=pounds;
			var cms = 0;   
			var age = 0;
			cms = document.getElementById('height').value;
			// BMI CALCULATION
			var bmi = 0;
			if(cms!="" && cms!=0 && val !=0){
				bmi = val/((cms/100)*(cms/100));
			}
			document.getElementById('bmi').value = bmi.toFixed(2);
		}

		function calculateWeightinKgs(value,field){
			var kgs = Math.round(value/2.2);
			document.getElementById(field).value=kgs;
			var pounds =  value;
			var cms = 0;
			var age = 0;
			cms = document.getElementById('height').value;
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && kgs !=0){
				bmi = kgs/((cms/100)*(cms/100));
			}
			document.getElementById('bmi').value = bmi.toFixed(2);
		}

		function calculateCmsFromFeets(feet,inch,centimeters) {
			var cms = document.getElementById(centimeters).value;
			var f = document.getElementById(feet).value;
			document.getElementById(centimeters).value =0;
			document.getElementById(centimeters).value =Math.round(((document.getElementById(inch).value)*2.54)+(f*30.48));
			cms = document.getElementById(centimeters).value;
			var wt = 0;
			wt = document.getElementById('weightPounds').value;
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi').value = bmi.toFixed(2);
		}
<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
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
			var wt = 0;   
			wt = document.getElementById('weightPounds').value;
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi').value = bmi.toFixed(2);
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
			var wt = 0;   
			wt = document.getElementById('weightPounds').value;
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi').value = bmi.toFixed(2);
		}
			
		function loadValues() {
			
		<%	String ipaddress	=	request.getServerName();	
	          int port			=	request.getLocalPort();
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfDisp=	new SimpleDateFormat("dd/MM/yyyy");
			String episodeType		=	"";
			if(request.getAttribute("nursevitallist")!=null){
				bean 									=	(PatientVitalsTbl)request.getAttribute("nursevitallist");
				if(bean.getPatientDetailsTbl()!=null) {
					String imagePath=	bean.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patName").innerHTML		=	'<%=bean.getPatientDetailsTbl().getFirstName()%>'+" "+'<%=bean.getPatientDetailsTbl().getLastName()%>';
					 var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+document.getElementById("patientId").value+'.jpg', true);
			    request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  document.getElementById('photoCard1').style.display='block';
						document.getElementById("photoCard1").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+document.getElementById("patientId").value+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
		<%			if(bean.getPatientDetailsTbl().getDob() != null) { %>
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()))%>';
		<%			}
					if(bean.getPatientDetailsTbl().getMasterBloodGroupTbl() != null) { %>
						document.getElementById("bloodGroup").innerHTML		=	'<%=bean.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(bean.getPatientDetailsTbl().getPhotoIdCard() != null) {
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(bean.getPatientDetailsTbl().getPhotoIdCard());%>
							//alert("---");
							//document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%			}else{
				if(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
							 
						}
				}
				if(bean.getEpisodeDetailsTbl()!=null){
					episodeType=bean.getEpisodeDetailsTbl().getEpisodeType();%>
					document.getElementById("visit").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("visit").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
		<%			if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){%>
						document.getElementById("doctor").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';		
		<%			}
					if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
						document.getElementById("speciality").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%			}
					if(bean.getEpisodeDetailsTbl().getGeneratedDate()!=null){%>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfDisp.format(bean.getEpisodeDetailsTbl().getGeneratedDate())%>';		
		<%			}
					if(bean.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd") || bean.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg") || bean.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("dac")){
						if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getBedName()!=null &&  bean.getMasterBedTbl().getNursingCategoryTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){%>
							document.getElementById("bedNameView").innerHTML			=	'<%=bean.getMasterBedTbl().getBedName()%>';
							document.getElementById("nursingStationView").innerHTML		=	'<%=bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
		<%				}
					}
				}				
			}
			String userId 									= 	"";
			HttpSession session1							=	request.getSession(false); 
			if(session1.getAttribute("LoginUser")!=null)
				userId 			=	session1.getAttribute("LoginUser").toString();
			String userdesc	=	userId;  
			if(bean.getEpisodeDetailsTbl()!=null) {	%>
				$("#episodeId").val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>') ;	
	  <%	} 
			if(request.getAttribute("patientID12")!=null) { %> 
				$("#patientId").val('<%=request.getAttribute("patientID12")%>') ;	
	  <%	}    	  
			if(request.getParameter("patientID")!=null) { %> 
				$("#patientId").val('<%=request.getParameter("patientID")%>') ;
				$("#episodeId").val('<%=request.getParameter("episodeId")%>') ;
				$("#hh").removeClass("validate[required]");
				$("#mm").removeClass("validate[required]");
				document.getElementById('fetch').click();
	  <%	}   %>  
		} 	
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}	
		$(document).ready(function(){
			//$("#insertForm").validationEngine();
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	
				if(request.getAttribute("Message") != null) {
					String status 	=	(String) request.getAttribute("Message"); 
					if(status.equalsIgnoreCase("Vital Id is created successfully")){%>
						if(window.opener.document.getElementById('openingFrom')!=null && window.opener.document.getElementById('openingFrom').value == "Clinical Record") {
							window.opener.getLatestVitals();
						}
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Nurse Vitals', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			<%		}else{%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Nurse Vitals', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			<%		}
				}	
				String vitalType 		=	request.getParameter("vitaltype");
				if(request.getAttribute("vitalType")!=null){
					vitalType = request.getAttribute("vitalType").toString();
					if(vitalType.equalsIgnoreCase("maternity")){%>
						document.getElementById("induction").style.display="none";
			<%		}	
				} 
				ArrayList al1		=	new ArrayList();
				HttpSession session2=	request.getSession(false);
				if(request.getAttribute("vitallist")!=null){
					al1 				=	(ArrayList)request.getAttribute("vitallist");}%>
				loadValues();
			<%		DateFormat timeFormatterD				=	new SimpleDateFormat("hh:mm");
					DateFormat dateFormatterD				=	new SimpleDateFormat("dd/MM/yyyy");
					Iterator tit=al1.iterator();
					String heartD		=	"";
					String pulseD		=	"";
					String respirationD	=	"";
					String bPD			=	"";
					String dbPD			=	"";
					String temperatureD	=	"";
					String temperature1 =   "";
					
					String timeD		=	"";
					String temp         =   "";
					String painScoreD   =   "";
					
					while(tit.hasNext()){
						PatientVitalsTbl viVO1=(PatientVitalsTbl)tit.next();
						String pname=util.getPatientNameFromId(viVO1.getPatientDetailsTbl().getPatientId()); //  getPatientNameFromPatientId(viVO1.getPatientDetailsTbl().getPatientId() );
						if(viVO1.getHeartRate()!=null){
							if(heartD.equals("")){
								heartD=viVO1.getHeartRate().toString();
							}else{
								heartD 	=	heartD+","+viVO1.getHeartRate().toString();
							}
						}
						if(viVO1.getRespiratoryRate()!=null){
							if(respirationD.equals("")){
								respirationD=viVO1.getRespiratoryRate().toString();
							}else{
								respirationD 	=	respirationD+","+viVO1.getRespiratoryRate().toString();
							}
						}
						
						if(viVO1.getPainScore()!=null){
							if(painScoreD.equals("")){
								painScoreD=viVO1.getPainScore();
							}else{
								painScoreD 	=	painScoreD+","+viVO1.getPainScore();
							}
							//System.out.println("=======painScoreD======"+painScoreD);
						}
						
						
						/*if(viVO1.getTemperature()!=null){
							temp  =String.valueOf(viVO1.getTemperature());
							System.out.println("=======temp======"+temp);
							double xx		   =   viVO1.getTemperature()*1.8+32;
							System.out.println("=======xx======"+xx);
							DecimalFormat decimalFrt = new DecimalFormat("#.00");
							temperature1 =   decimalFrt.format(xx);
							if(temperatureD.equals("")){
								temperatureD = temperature1;
							}else{
								temperatureD 	=	temperatureD+","+temperature1;
							}
							//System.out.println("=======temperatureD======"+temperatureD);
						}*/
						if(viVO1.getTemperature()!=null){
							temp  =String.valueOf(viVO1.getTemperature());
							DecimalFormat decimalFrt = new DecimalFormat("#.00");
							temperature1 =   decimalFrt.format(viVO1.getTemperature());
							if(temperatureD.equals("")){
								temperatureD = temperature1;
							}else{
								temperatureD 	=	temperatureD+","+temperature1;
							}
						}
										
						if(viVO1.getVitalTime()!=null){
							timeD = viVO1.getVitalTime().toString() ;
						}	
						if(viVO1.getGeneratedDate()!=null){
							if(dateD.equals("")){
								dateD="'"+dateFormatterD.format( viVO1.getGeneratedDate()).toString() +" "+timeD+"'" ;
							}else{
								dateD 	=	dateD+","+"'"+dateFormatterD.format( viVO1.getGeneratedDate()).toString()+" "+timeD+"'"  ;
							}
						}
					}	%>
			
			
			chart = new Highcharts.Chart({
					chart: {
						renderTo: 'container',
						defaultSeriesType: 'line'
					},
					title: {
						text: 'Patient Vitals'
					},
					xAxis: {
						categories: [<%=dateD%>],
						labels: {
							rotation: -30,
							align: 'right',                          
							style: {
								fontSize: '10px',
								font: 'bold 1em Arial'														
							}
						}
					},					
					yAxis: {
						title: {
							text: 'Vital Rate'
						}
					},
					tooltip: {
						enabled: false,
						formatter: function() {
							return '<b>'+ this.series.name +'</b><br/>'+
								this.x +': '+ this.y +'�C';
						}
					},					
					plotOptions: {
						line: {
							dataLabels: {
								enabled: true
							},
							enableMouseTracking: false
						}
					},
					series: [{
						name: 'Heart',
						data: [<%=heartD%>]
					},  {
						name: 'Respiration',
						data: [<%=respirationD%>]
					}, {
						name: 'Temperature',
						data: [<%=temperatureD%>]
					},{
						name: 'Pain Score',
						data:[<%=painScoreD%>]
					}
					]
				});
		<!-- *** Added by Vittal for AutoDate *** -->
			<%  		Date 	dd	=	new Date(System.currentTimeMillis());
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(dd);
						int hours   = 	calendar.get(Calendar.HOUR_OF_DAY);
						int mm		=	calendar.get(Calendar.MINUTE);									%>
						
							<%for(int i=00 ;i<=23 ; i++){
								if(i==hours){%>
									$("#hh option[value='<%=i%>']").attr("selected",true);
								<%}
								if(i>hours){%>
									$("#hh option[value='<%=i%>']").attr("disabled",true);
							<%	}else {%>
									$("#hh option[value='<%=i%>']").attr("disabled",false);	
							<%	}
							}%>
							<%for(int j=00 ;j<=59 ; j++){
								if(j==mm){%>
									$("#mm option[value='<%=j%>']").attr("selected",true);
								<%}
								if(j>mm){%>
									$("#mm option[value='<%=j%>']").attr("disabled",true);
							<%	}else {%>
									$("#mm option[value='<%=j%>']").attr("disabled",false);	
							<%	}
							}%>
		
		
		
		});
			
		function fetchValidation(){
			$('#hh').removeClass("validate[required]");
			$('#mm').removeClass("validate[required]");
			$('#heartRate').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#respiration').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#spo2').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#height').removeClass("validate[custom[amount],maxSize[5]]");
			$('#heightFeet').removeClass("input_field validate[custom[amount],maxSize[5]]");
			$('#heightInches').removeClass("input_field validate[custom[amount],maxSize[5]]");
			$('#weight').removeClass("validate[custom[amount],maxSize[5]]");
			$('#weightPounds').removeClass("input_field validate[custom[amount],maxSize[5]]");
			$('#bmi').removeClass("input_field validate[custom[amount],maxSize[5]]");
			$('#bloodPressureSBP').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#bloodPressureDBP').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#temperatureC').removeClass("input_field validate[custom[amount],maxSize[6]]");
			$('#temperatureF').removeClass("input_field validate[custom[amount],maxSize[6]]");
			//return true;
		}
		
		function set(target){
			
			
			$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
			 }, 3000);
			document.insertForm.dispatch.value=target;		
		}
	
		function GetValueFromChild(myValue){
			document.getElementById('patientId').value=myValue;
			document.getElementById('patientId').focus(); 
		}
	
		function MM_openBrWindow(theURL,winName,features) { //v2.0
			targetWin = window.open(theURL,winName,features);
			targetWin.focus();
			document.insertForm.episodeId.value="";
		}
	
		function validateFetch(){
			var p=document.getElementById("patientId").value;
			if(p=="null" || p==""){
				alert("Enter Patient ID");
				document.getElementById("patientId").focus();
				return false;
			}
			return true;
		}
		function validateSearch(){
			var p	=	document.getElementById("patientId").value;
			var h	=	document.getElementById("heartRate").value;
			var tf	=	document.getElementById("temperatureFrom").value;
			var tff	=	document.getElementById("temperatureF").value;
             $('#temperatureF').addClass("required").attr("required", "true");	
			var tc	=	document.getElementById("temperatureC").value;
			var sp	=	document.getElementById("spo2").value;
			var rp	=	document.getElementById("respiration").value;
			var bp	=	document.getElementById("bloodPressureSBP").value;
			var bpp	=	document.getElementById("bloodPressureDBP").value;
			var pr	=	document.getElementById("pulseRate").value;
			var cb	=	document.getElementById("cbg").value;
			
			if(p=="" || p=="null"){
				alert("Enter Patient ID");
				return false;
			}
			var e=document.getElementById("episodeId").value;
			if(e=="null" || e==""){
				alert("Please click FetchDetails to get Episode ID");
				return false;
			}
			if(h=="" && tf=="" && tc=="" && sp=="" && rp=="" && bp=="" && bpp=="" && pr=="" &&cb==""){
				alert("Please enter atleast one vital field");
				return false;
			}
			return true;
			
		}
	        
		function celtofarenhiet(){
			if(document.getElementById("temperatureC").value!=""){
				var xx	=	document.getElementById("temperatureC").value*1.8+32;
				document.getElementById("temperatureF").value=xx.toFixed(2);
			}
		}
		function farenhiettocell(){
			if(document.getElementById("temperatureF").value!=""){
				var x=(document.getElementById("temperatureF").value-32)*5/9;
				document.getElementById("temperatureC").value=x.toFixed(2);
			}
		}
		
		document.addEventListener('keydown', function(event) {
    if (event.ctrlKey && event.key === 'r') {
        event.preventDefault();
        //alert('Page refresh is disabled.');
    }
});
//Added by srikar for enter button issue releated 
function checkQuote() {
	if(event.keyCode ==13) {//enter key
		event.keyCode = 0;
		return false;
		}
	}
	</script>
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Vitals</h3>    
				</div>
				<form name="insertForm"  id="insertForm" action="vital.do" method=post> 
					<%	if(episodeType!=null){
						if(episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("hlck") || episodeType.equalsIgnoreCase("proc") || episodeType.equalsIgnoreCase("rtd") || episodeType.equalsIgnoreCase("tc")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" >
											<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
												<tr>
													<td width="10%">Patient Name</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="15%">Patient ID</td>
													<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
													<td width="10%">Encounter ID</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="4" align="right"><div  id="photoCard1" align="center"><img id="photoCard" width="80" height="80">
												</tr>
												<tr>
													<td>Age</td>
													<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td>Gender </td>
													<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td>Blood Group</td>
													<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Speciality</td>
													<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td>Consulting Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td>Visit Date</td>
													<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
												</tr>
											</table>
										</div>
										<!--<div id="patientbannerRight" class="patientbannerRight"></div>-->
									</td>
								</tr>
							</table>
			<%			}else{%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" >
											<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
												<tr>
													<td width="10%">Patient Name</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%">Patient ID</td>
													<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
													<td width="10%">Encounter ID</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="4" align="right"><div id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
												</tr>
												<tr>
													<td>Age</td>
													<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td>Gender </td>
													<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td>Blood Group</td>
													<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Speciality</td>
													<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td>Attending Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td>Admitting Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Date of Admission</td>
													<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td>Discharge Date</td>
													<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
													<td>Nursing Station/Bed</td>
													<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
													
													<td></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
			<%			}
					}%>
					<table width="100%">
						<tbody>
							<tr>
								<td height="200px"><div id="container" style="width: 900px; height: 300px; margin: 0 auto;"></div></td>
							</tr>
							<tr style="display:none;">
								<td width="50%" align=right >Patient ID <span class="mandatory">*</span></td>
								<td>
									<input id="patientId" size="15" name="patientId" readonly="readonly" class="input_field_medium validate[required]"/>
									<!--<input name="Search" type="button" value="..." id="Search"  onClick="MM_openBrWindow('patientOpenSFS.jsp','990','width=800,height=450')">
									<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>-->&nbsp; &nbsp; &nbsp;
									<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetchDetails');return validateFetch();"/>
								</td>
							</tr>
						</tbody>
					</table>
	<script id="xmlDataIsland" type="xml/data">
    <companies>
        <%  HttpSession session3 = request.getSession(false);
            Iterator it = al1.iterator();
            while(it.hasNext()){
                String age = "";
                String heartRate = "";
                String pulse = "";
                String respiration = "";
                String bP = "";
                String dbP = "";
                String temperature = "";
                String date = "";
                String time = "";
                String remarks = "";
                double xx1 = 0 ;
                double xx = 0 ;
                String painScore = "";
                String userName = "";
                String PrimaryKey = "";
				String cbg = "";
				String pulseRate = "";

                PatientVitalsTbl viVO1 = (PatientVitalsTbl)it.next();
                String pname = util.getPatientNameFromId(viVO1.getPatientDetailsTbl().getPatientId());
                  if(viVO1.getPatientDetailsTbl()!=null){
					PrimaryKey=  viVO1.getId();
				  }
            if(viVO1.getPatientDetailsTbl().getDob() != null){
              age = util.convertDatetoAge(sdf.format(viVO1.getPatientDetailsTbl().getDob()));
            }
			if (viVO1.getHeartRate() != null) {
            heartRate = viVO1.getHeartRate().toString();
            if (heartRate.contains(".")) {
            String[] parts = heartRate.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            heartRate = parts[0];
            }
            } else {
            }
            }
            if(viVO1.getPulseRate() != null){
             pulse = viVO1.getPulseRate().toString();
            }
			if (viVO1.getRespiratoryRate() != null) {
            respiration = viVO1.getRespiratoryRate().toString();
            if (respiration.contains(".")) {
            String[] parts = respiration.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            respiration = parts[0];
            }
            } else {
            }
            }
            if(viVO1.getPainScore() != null){
              painScore = viVO1.getPainScore().toString();
            }
            if(viVO1.getGeneratedBy() != null){
             userName = viVO1.getGeneratedBy().toString();
            }
			if (viVO1.getBpSbp() != null) {
            bP = viVO1.getBpSbp().toString();
            if (bP.contains(".")) {
            String[] parts = bP.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            bP = parts[0];
            }
            } else {
            }
            }
            if(viVO1.getTemperature() != null){
             xx1 = viVO1.getTemperature();
            }
			if (viVO1.getBpDbp() != null) {
            dbP = viVO1.getBpDbp().toString();
            if (dbP.contains(".")) {
            String[] parts = dbP.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            dbP = parts[0];
            }
            } else {
            }
            }
            if(viVO1.getGeneratedDate() != null){
            date = sdfDisp.format(viVO1.getGeneratedDate());
            }
            if(viVO1.getVitalTime() != null){
            time = viVO1.getVitalTime();
            }
            if(viVO1.getComments() != null){
             remarks = viVO1.getComments();
            }
			if (viVO1.getCbg() != null) {
            cbg = viVO1.getCbg().toString();
            if (cbg.contains(".")) {
            String[] parts = cbg.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            cbg = parts[0];
            }
            } else {
            }
            }
            if (viVO1.getPulseRate() != null) {
            pulseRate = viVO1.getPulseRate().toString();
            if (pulseRate.contains(".")) {
            String[] parts = pulseRate.split("\\.");
            if (parts.length > 1 && (parts[1].isEmpty() || parts[1].matches("0+"))) {
            pulseRate = parts[0];
            }
            } else {
            }
            }   %>
                <company>
                    <Date><%= date %></Date>
                    <Time><%= time %></Time>
					<PulseRate><%= pulseRate %></PulseRate>
					<CBG><%= cbg %></CBG>
                    <HeartRate><%= heartRate %></HeartRate>
                    <Respiration><%= respiration %></Respiration>
                    <% if (!bP.equals("") || !dbP.equals("")) { %>
                        <BP><%= bP %>/<%= dbP %></BP>
                    <% } else { %>
                        <BP><%= bP %><%= dbP %></BP>
                    <% } %>
                    <Temperature><%= xx1 %></Temperature>
                    <Remarks><%= remarks %></Remarks>
                    <PainScore><%= painScore %></PainScore>
                    <UserName><%= userName %></UserName>
                    <primarykey><%= PrimaryKey %></primarykey>
                    <Delete class="delete-button">Delete</Delete>
                </company>
        <% } %>
    </companies>
</script>

<script type="text/javascript">
    // Create ActiveWidgets data model - XML-based table
    var table = new AW.XML.Table;
    
    // Get reference to the XML data island node
    var xmlNode = document.getElementById("xmlDataIsland");
    
    // Extract XML string
    var xmlString = xmlNode.innerHTML;
    
    // Assign XML data
    table.setXML(xmlString);
    
    // Define column labels
    var columns = ["Date","Time","Pulse Rate (Min)","CBG (mg/dl)","Heart Rate (Min)","Respiration (Min)","BP (mmhg)","Temperature (F)","Remarks","Pain Score","User Name","id","Delete"];
   //  alert(columns);
    // Create ActiveWidgets Grid javascript object
    var obj = new AW.UI.Grid;
    
    // Assign unique id for the grid element
    obj.setId("myGrid");
    obj.setStyle("width", "97%");
    
    // Set number of columns, rows
    obj.setColumnCount(14);
    obj.setRowCount(<%= al1.size() %>);
    
    // Provide column labels
    obj.setHeaderText(columns);
    
    // Define data formats
    var str = new AW.Formats.String;
    var num = new AW.Formats.Number;
    
    // Set data formats
    obj.setCellFormat([str, str, str, str, str, str, str, str, str,str,str,str,str,str]);
    
    // Provide external model as a grid data source
    obj.setCellModel(table);
    
    // Write grid html to the page
    document.write(obj);
    
    obj.onCellClicked = function(event, col, row) {
        if (col == 12) { // Assuming "Delete" is the 10th column
            var rowId = row; // Get row id (you may need to adjust this based on your actual row id)
            var userName = this.getCellText(11, row); // Assuming "User Name" is the 9th column
            deleteRow(rowId, userName);
        } else {
            setValue(this.getCellText(0, row));
        }
    };
    
    // Function to delete row through AJAX
    function deleteRow(rowId, userName) {
        var patvalu = document.getElementById("patientId").value;
        var visitValu = document.getElementById("visit").innerHTML;
    
        if (confirm("Are you sure you want to delete this row?")) {
            var url = "ajaxAction.do?dispatch=deleteRow"
                        + "&rowId=" + rowId
                        + "&userName=" + encodeURIComponent(userName)
                        + "&patvalu=" + encodeURIComponent(patvalu)
                        + "&visitValu=" + encodeURIComponent(visitValu);
    
            $.ajax({
                url: url,
                method: 'GET',
                success: function(response) {
                    jQuery.blockUI( { 
							theme:     true, 
							title:    'Nurse Vitals', 
							message:  'Row deleted successfully.', 
							timeout:   2000 
						});
                    obj.deleteRow(rowId); // Remove row from ActiveWidgets grid
                  
            		setTimeout(function() {
    if (typeof chart !== 'undefined') {
		
						document.getElementById('fetch').click();

    }

}, 1000); 
                },
                error: function(jqXHR, textStatus, errorThrown) {
                    alert("Error deleting row. Please try again.");
                    console.error("AJAX error: ", textStatus, errorThrown);
                }
            });
        }
    }
        window.addEventListener('resize', function() {
            // Handle resize event here
            console.log('Window resized');
            // Simulate click on the reset button
           // document.getElementById('reset').click();
        });
		
		//Added by srikar for decimal validation
		 function decimalNumberValidation(ele) {
        if ($(ele).data('decimal') != null) {
        var decimal = parseInt($(ele).data('decimal')) || 0;
        var val = $(ele).val();
        if (decimal > 0) {
            var splitVal = val.split('.');
            if (splitVal.length == 2 && splitVal[1].length > decimal) {
                $(ele).val(splitVal[0] + '.' + splitVal[1].substr(0, decimal));
            }
        } else if (decimal == 0) {
            var splitVal = val.split('.');
            if (splitVal.length > 1) {
                $(ele).val(splitVal[0]);
            }
        }
    }
}//End here
</script>
		<table width="100%">
						<tbody>
							<input type="hidden" id="vitalType" size="11" name="vitalType" value="<%=vitalType%>" />
							<input type="hidden" id="vitalId" size="11" name="vitalId" />
							<input type="hidden" id="checkTime" size="11" name="checkTime" />
							<input type="hidden" id="processName" size="11" name="processName"  value="Vitals"/>
							<input type="hidden" id="createdDate" size="11" name="createdDate" />
							<input type="hidden" id="bedDate" size="11" name="bedDate" />
							<input type="hidden" id="createdTime" size="11" name="createdTime" />
							<input type="hidden" id="nurseActivityId" size="11" name="nurseActivityId" />
							<input type="hidden" id="episodeId" size="11" name="episodeId" />
							<input type="hidden" id="nurseId" size="11" name="nurseId" value="4000000002"/> 
					<%	try{
							if(vitalType.equalsIgnoreCase("maternity"))	{%>  
				
							<script>
								function getLabormethod(){
									if(document.getElementById("labor").value="induced"){
										document.getElementById("induction").style.display="inline";
									}else{
										document.getElementById("induction").style.display="none";
									}
								}
								function getLabormethodS(){
									if(document.getElementById("labor").value="spontaneous"){
										document.getElementById("induction").style.display="none";
									}
								}
							</script>	
						</tbody>
					</table>
					<table width="100%">	
						<tr >
							<td width="25%" align=right>Labor</td>
							<td width="25%" ><input type="radio" name="labor" id="labor" value="spontaneous" checked="true" onclick="getLabormethodS();">Spontaneous
							<input type="radio" name="labor" id="labor" value="induced" onclick="getLabormethod();">Induced</td>  
							<td>
								<table width="100%" id="induction" display="none">
									<tbody>
										<tr>   
											<td width="30%" align=right>Induction Method </td> 
											<td width="50%" ><select id="inductionMethod" name="inductionMethod">
												<option value="">Select</option>
												<% 			try{
																Hashtable ht		= 	util.getInductionMethod();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(bean.getMasterInductionMethodTbl()!= null) {
																	deptId			=	bean.getMasterInductionMethodTbl().getInductionMethodId(); 
																}										
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
												<%						} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
												<%						}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>	
												</select>
											</td>
										</tr>   
									</tbody>
								</table>
							</td>
						</tr>
					</table>		
			   <%} }catch(Exception e){} %>
					<table  width="100%" border="0">
						<tr>
							<td width="10%" align=right >Date</td>
							<% 	Date d= new Date();
								SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
								String currDate=sdf1.format(d);%>
							<td ><input type="text" id="date" size="11" maxlength="10" name="date" readOnly   value="<%=currDate%>"/> 
							</td>
							<td width="15%" align=right >Time <span class="mandatory">*</span> </td>
							<td>
								<select name="hh" id="hh" class="input_field_sdropdown validate[required]" >
									<option  value=""></option>
									<option  value="00" selected="true">00</option>
									<option  value="00">00</option>
									<option  value="01">01</option>
									<option  value="02">02</option>
									<option  value="03">03</option>
									<option  value="04">04</option>
									<option  value="05">05</option>
									<option  value="06">06</option>
									<option  value="07">07</option>
									<option  value="08">08</option>
									<option  value="09">09</option>
									<option  value="10">10</option>
									<option  value="11">11</option>
									<option  value="12">12</option>
									<option  value="13">13</option>
									<option  value="14">14</option>
									<option  value="15">15</option>
									<option  value="16">16</option>
									<option  value="17">17</option>
									<option  value="18">18</option>
									<option  value="19">19</option>
									<option  value="20">20</option>
									<option  value="21">21</option>
									<option  value="22">22</option>
									<option  value="23">23</option>
							   
								</select>
								  (hrs.)
								<select name="mm" id="mm" class="input_field_sdropdown validate[required]">
									<option  value=""></option>
									 <option  value="00" selected="true">00</option> 
									<option  value="00">00</option>
									<option  value="01">01</option>
									<option  value="02">02</option>
									<option  value="03">03</option>
									<option  value="04">04</option>
									<option  value="05">05</option>
									<option  value="06">06</option>
									<option  value="07">07</option>
									<option  value="08">08</option>
									<option  value="09">09</option>
									<option  value="10">10</option>
									<option  value="11">11</option>
									<option  value="12">12</option>
									<option  value="13">13</option>
									<option  value="14">14</option>
									<option  value="15">15</option>
									<option  value="16">16</option>
									<option  value="17">17</option>
									<option  value="18">18</option>
									<option  value="19">19</option>
									<option  value="20">20</option>
									<option  value="21">21</option>
									<option  value="22">22</option>
									<option  value="23">23</option>
									<option  value="24">24</option>
									<option  value="25">25</option>
									<option  value="26">26</option>
									<option  value="27">27</option>
									<option  value="28">28</option>
									<option  value="29">29</option>
									<option  value="30">30</option>
									<option  value="31">31</option>
									<option  value="32">32</option>
									<option  value="33">33</option>
									<option  value="34">34</option>
									<option  value="35">35</option>
									<option  value="36">36</option>
									<option  value="37">37</option>
									<option  value="38">38</option>
									<option  value="39">39</option>
									<option  value="40">40</option>
									<option  value="41">41</option>
									<option  value="42">42</option>
									<option  value="43">43</option>
									<option  value="44">44</option>
									<option  value="45">45</option>
									<option  value="46">46</option>
									<option  value="47">47</option>
									<option  value="48">48</option>
									<option  value="49">49</option>
									<option  value="50">50</option>
									<option  value="51">51</option>
									<option  value="52">52</option>
									<option  value="53">53</option>
									<option  value="54">54</option>
									<option  value="55">55</option>
									<option  value="56">56</option>
									<option  value="57">57</option>
									<option  value="58">58</option>
									<option  value="59">59</option>
								</select>
							  (mins.)
							</td>
						</tr>
						<tr>
						<td align=right >CBG </td>
						<td ><input type="text" id="cbg" name="cbg" maxLength="6" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/> mg/dl </td>
						<td align=right >Pulse Rate </td>
						<td ><input type="text" id="pulseRate" name="pulseRate" maxLength="6" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/> / Min </td>
						</tr>
						<tr >
							<td align=right >Heart Rate </td>
							<td ><input type="text" id="heartRate" name="heartRate" maxLength="6" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/> / Min </td>
							<td   align="right">Temperature From </td>
							<td >
								<select id="temperatureFrom" name="temperatureFrom">
									<option value="">Select</option> 
									<option value="Oral">Oral</option>
									<option value="Rectal">Rectal</option>
									<option value="Auxillary">Axillary</option>
								</select>
								<!--<input type="text" id="temperatureC" size="3"  maxLength="6" name="temperatureC" data-decimal="2" oninput="decimalNumberValidation(this)"  class="input_field validate[custom[amount],maxSize[6]]" onblur="celtofarenhiet();"/><sup>o</sup>C &nbsp;-->
								<input type="text" id="temperatureF" size="3"  maxLength="6" name="temperatureF" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]" onblur="farenhiettocell();"/><sup>o</sup>F &nbsp;
							</td>
							<!--<td   align="right">Temperature From </td>
							<td>
								<select id="temperatureFrom" name="temperatureFrom">
									<option value="">Select</option> 
									<option value="Oral">Oral</option>
									<option value="Rectal">Rectal</option>
									<option value="Auxillary">Auxillary</option>
								</select>
								<input type="text" id="temperatureC" size="3"  name="temperatureC" class="input_field validate[custom[amount]]" onblur="celtofarenhiet();"/><sup>o</sup>C &nbsp;
								<input type="text" id="temperatureF" size="3"  name="temperatureF" class="input_field validate[custom[amount]]" onblur="farenhiettocell();"/><sup>o</sup>F &nbsp;
							</td> -->
						</tr>
						<tr >
							<td  align=right >Respiration Rate </td>
							<td ><input type="text" id="respiration" size="11" maxlength="6" data-decimal="2" oninput="decimalNumberValidation(this)" name="respiration" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/>  / Min </td>
							<td  align=right >SpO<sub>2</sub></td>
							<td ><input type="text" id="spo2" size="11" name="spo2" maxlength="6" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/>  % 
							</td>
						</tr>
						<tr >
							<td  align=right >Height </td>
							<td >
								<input type="text" id="height" size="3" maxlength="5" name="height" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateFeetInchesFromCms(this.value,'heightFeet','heightInches');"/>Cms- &nbsp;
								<input type="text" id="heightFeet" size="3" maxlength="5" name="heightFeet" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateCmsFromFeets('heightFeet','heightInches','height');"/>Feet &nbsp;
								<input type="text" id="heightInches" size="3" maxlength="5" name="heightInches" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateCmsFromInches('heightFeet','heightInches','height');"/>Inches 
							</td>
							<td  align=right >Weight </td>
							<td ><input type="text" id="weight" size="3" maxlength="5" name="weight" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculatePounds(this.value,'weightPounds');"/>Kg's &nbsp;
								<input type="text" id="weightPounds" size="3" maxlength="5" name="weightPounds" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateWeightinKgs(this.value,'weight');"/>Pound's &nbsp;
							</td>
						</tr>
						<tr >
							<td  align=right >BMI</td>
							<td ><input type="text" id="bmi" maxlength="5" name="bmi" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[5]]" readOnly /> </td>
							<td  align=right >Pain Score </td>
							<td >
								<select name="painScore" id="painScore">
									<option  value="00" selected="true">00</option>
									<option  value="01">01</option>
									<option  value="02">02</option>
									<option  value="03">03</option>
									<option  value="04">04</option>
									<option  value="05">05</option>
									<option  value="06">06</option>
									<option  value="07">07</option>
									<option  value="08">08</option>
									<option  value="09">09</option>
									<option  value="10">10</option>
									
								</select>
							</td>
						</tr>
						<tr >
							<td align=right > Blood Pressure</td>
							<td ><input type="text" id="bloodPressureSBP" size="11" maxlength="6" data-decimal="2" oninput="decimalNumberValidation(this)" name="bloodPressureSBP" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/> Systolic Blood Pressure (mmHg) / 
								<input type="text" id="bloodPressureDBP" size="11" name="bloodPressureDBP" maxlength="6" data-decimal="2" oninput="decimalNumberValidation(this)" onkeypress="return checkQuote();" class="input_field validate[custom[amount],maxSize[6]]"/>Diastolic Blood Pressure (mmHg)
							</td>
							<td align=right> Remarks</td>
							<td><textarea cols=20 rows=3 id="comments" size="11" name="comments"  textarea style="overflow:auto" maxlength="300"></textarea> </td>
						</tr>
					</table>
					<table width="100%">
						<tr>
							<TH class="tblFooters" align="right"  colSpan="5">
		   <%				if(request.getParameter("encounterStat")==null || request.getParameter("encounterStat").equals("")){
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
									<input name="update" type="submit"  class="addPointerEvents" value="Update" id="update" onclick="set('update');"/>
				<%					}
								}else{%>
								<input name="add" type="submit" id="add" value="Save" class="addPointerEvents" onclick="set('saveVital');return validateSearch();">
				<% 				} 
							}	%>
							<input type="hidden" name="dispatch" id="dispatch"/> 
			<%    			String clinical ="";
							if(request.getParameter("purpose")!=null){
								clinical=request.getParameter("purpose");
							}if(request.getAttribute("purpose")!=null){
								clinical=(String)request.getAttribute("purpose");
							} %>
								<input type="submit" name="reset" id="reset" value="Reset" onclick="set('resetActionClinical');fetchValidation();"/>	
							<input type="hidden" name="clinicalRecord" id="clinicalRecord" value="<%=clinical%>" /> 
                            <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>" value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
						</TH>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>