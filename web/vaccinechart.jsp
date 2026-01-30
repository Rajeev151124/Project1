 <%@page import="java.util.Date"%>
 <%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
 <%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.PediatricImmunizationItemTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<% 


Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   Date disDate=null;
   String episodeIdJ 		=	"";String ipaddress	=	request.getServerName();int port =	request.getLocalPort();
    Integer locId			=	user.getMasterLocationTbl().getLocationId();
	Hashtable employeeListHt		 = 	util.getEmployeeList();
	Hashtable departmentByCondListHt = 	util.getDepartmentListByCondition();
	ArrayList<PediatricImmunizationItemTbl> immunizationBeanList = new ArrayList<PediatricImmunizationItemTbl>();
	ArrayList<PediatricImmunizationItemTbl> immunizationNewRowsList = new ArrayList<PediatricImmunizationItemTbl>();
	
	SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yyyy");
	String patID=request.getParameter("patientId");
	String patId=request.getParameter("patientId");
	String epdId=request.getParameter("episodeId");
	if(patID!=null && !patID.equals("")){
         immunizationBeanList =	util.getVaccineImmunizationValues(patID);
	}
	%>
<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	<link rel="stylesheet" type="text/css" href="css/clinicalRecordDashBoard.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	
    <script language="javaScript" type="text/javascript" src="http://code.highcharts.com/highcharts.js"></script>
	
	<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>
<script>
 $( function() {
 $('#dueOn').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn1').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn2').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn3').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn4').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn5').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn6').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn7').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn8').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn9').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn10').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn11').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn12').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn13').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn14').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn15').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn16').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn17').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn18').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn19').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn20').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn21').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn22').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn23').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
$('#dueOnV23').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});																		
 $('#dueOn24').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn25').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn26').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn27').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn28').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn29').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn30').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn31').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn32').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn33').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn34').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn430,#dueOn431,#dueOn432,#dueOn433,#dueOn434,#dueOn435,#dueOn436,#dueOn437,#dueOn438,#dueOn439,#dueOnV440,#dueOnV441,#dueOn442,#dueOnV443,#dueOn444,#dueOn445,#dueOnV446').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
																																																																							
 
  $('#dueOn82').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn81').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn180').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#dueOn181').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn221').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn222').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});	
  $('#dueOn223').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn241').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
  $('#dueOn251').datepicker({	minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 
 $('#givenOn').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn1').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn2').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn3').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn4').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn5').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn6').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn7').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn8').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn9').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn10').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn11').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn12').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn13').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn14').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn15').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn16').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn17').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn18').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn19').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn20').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn21').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn22').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn23').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
	$('#givenVOn23').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});																	 
 $('#givenOn24').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn25').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn26').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn27').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn28').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn29').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn30').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn31').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn32').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn33').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn34').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 
 $('#givenOn82').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn81').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn180').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn181').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn221').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn222').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn223').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn241').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
 $('#givenOn251').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
	 $('#givenOn430,#givenOn431,#givenOn432,#givenOn433,#givenOn434,#givenOn435,#givenOn436,#givenVOn437,#givenVOn438,#givenVOn439,#givenVOn440,#givenVOn441,#givenVOn442,#givenVOn443,#givenVOn444,#givenVOn445,#givenVOn446').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
	} );
	</script>
	<script>
	 // Global function to sanitize input fields
    function sanitizeInput(inputElement) {
        // Replace any '~' or '\'' (single quote) with an empty string
        inputElement.value = inputElement.value.replace(/[~'|"]/g, '');
    }

    // Add event listener to all input fields of type "text" globally
    document.addEventListener('input', function (event) {
        if (event.target.type === 'text' || event.target.tagName.toLowerCase() === 'textarea') {
            sanitizeInput(event.target);
        }
    });
	$(function() {
				$('#fromDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				
				
				
			});
			function updatePatientName(name,fieldName,charLength) {
        const patNameLabel = document.getElementById(fieldName);
        if (name.length > charLength) {
            patNameLabel.textContent = name.substring(0, charLength) + '...';
            patNameLabel.setAttribute('title', name);
        } else {
            patNameLabel.textContent = name;
            patNameLabel.setAttribute('title', name);
        }
    }

   

			function detoryDate1(i,k){
	
$("input[id='"+k+"']").datepicker('destroy');
$("#dueOn"+i).datepicker('destroy');
						document.getElementById('dueOn'+i).onclick= null;
						}
			function detoryDate2(i,k){
						//	alert(2222222);
$("input[id='"+k+"']").datepicker('destroy');
$("#givenOn"+i).datepicker('destroy');
document.getElementById('givenOn'+i).onclick= null;
}
           function dynCalendar(num) {
	      
				$('#'+num).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
				$("#"+num).datepicker('show');
			}
function dynCalendar2(num) {
	        
				$('#'+num).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
$("#"+num).datepicker('show');
			}
  function handleInput(event) {
                event.target.value = "";
        }
			$(document).ready(function (){
				$("#vaccineForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				
			});
		$(document).ready(function() {
			    
					var patientValue = window.opener.document.getElementById("patId").innerHTML;
							     $.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=ImmunizationLinked&patientId="+patientValue,
										dataType:"json",
										success: function(data){
											if(data.ImmunizationLinked.length){
												$.each(data.ImmunizationLinked, function(i,data){
												document.getElementById('BooleanFlag').value= data.ImmunizationLinked;
											     if(data.ImmunizationLinked=="true"){
												document.getElementById('adbmM2Vaccine').disabled=true;
												document.getElementById('adbmM2Vaccine').checked=true;
												 }else{
												document.getElementById('adbmM2Vaccine').disabled=false;
												}
												});
												if(Flag=="true")
													document.getElementById("noAllergy").disabled	=	true;
											}
										}
			});
		
		<%	if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){	%>
				document.getElementById('encounterStatus').value	=	'close';
		<%	}else{%>
				window.moveTo(0,0); 
				window.resizeTo(screen.availWidth ,screen.availHeight); 
		<%	}
			
            EpisodeDetailsTbl  bean	=	null; 
			String epiStat= "";
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					String episodeId		=	request.getParameter("episodeId");
					bean	=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0);
					if(bean != null) {
						if(bean.getStatus()!=null){
					    epiStat		=	bean.getStatus();
						System.out.println(epiStat);
					}
		          }
			%>
			<%			if(bean.getEpisodeType().equalsIgnoreCase("opd") || bean.getEpisodeType().equalsIgnoreCase("hlck")|| bean.getEpisodeType().equalsIgnoreCase("tc") || bean.getEpisodeType().equalsIgnoreCase("proc")){	%>
						document.getElementById("patId").innerHTML				=	"<%=patID%>";//window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("abhaName").value = window.opener.document.getElementById('abhaName').value;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("admissionDateTime").value		=	window.opener.document.getElementById('admissionDateTime').value;
	
		<%			}else{	%>
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						document.getElementById("abhaName").value = window.opener.document.getElementById('abhaName').value;
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("admittingDoctor").innerHTML	=	window.opener.document.getElementById('admittingDoctor').innerHTML;
						
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("nursingStationView").innerHTML	=	window.opener.document.getElementById('nursingStationView').innerHTML;
						document.getElementById("bedNameView").innerHTML		=	window.opener.document.getElementById('bedNameView').innerHTML;
						document.getElementById("dischargeDate").innerHTML		=	window.opener.document.getElementById('dischargeDate').innerHTML;
						document.getElementById("admissionDateTime").value		=	window.opener.document.getElementById('admissionDateTime').value;
						document.getElementById("dischargeDateTime").value		=	window.opener.document.getElementById('dischargeDateTime').value;
		<%			}	%>
		updatePatientName(window.opener.document.getElementById('patName').innerHTML,'patName',33);
		updatePatientName(window.opener.document.getElementById('doctor').innerHTML,'doctor',40);
					document.getElementById("payrCategory").innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
					document.getElementById("phoneNo").value = window.opener.document.getElementById('phoneNo').value;
					document.getElementById('noteSignOfUser1').value = window.opener.document.getElementById('signOfUser').value;
					document.getElementById('noteSignOftime1').value = window.opener.document.getElementById('signOftime').value;
		<%		}%>
			loadValues(); 

			var request1 = new XMLHttpRequest();
	    request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
		 request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
		 document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="75" width="80">';				 } else {}}
		 
		 document.getElementById("abhaAddress").innerHTML	=window.opener.document.getElementById('abhaAddress').innerHTML;
document.getElementById("abhaNumber").innerHTML	=window.opener.document.getElementById('abhaNumber').innerHTML;


if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('adbmM2Vaccine').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						
					}else{
						document.getElementById('adbmM2Vaccine').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 



	   });
		
		 
		var wind=""; 
			function printVaccinationFile(printName){
//alert(printName);
				var name=printName.split("$$");
				var d = new Date();
		        var x= d.getMinutes();
		          if (x < 10) {
		          	z = "0" + x;
		           }else{
			         z=x;
		              }
		               var c = "time"+z;
				       wind = window.open("Prints/"+name[0]+c+name[1]+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");			
				       wind.window.focus();
			}
		function loadValues() {
			<%
			String Flag     = "";
			
if(request.getAttribute("epForm")!=null){
epForm = (PatientDetailsTbl)request.getAttribute("epForm");
if(epForm.getImmunizationLinked().equals("true")){
	Flag="true";
}else{
	Flag="false";
}
}else{
	System.out.println("no values found");
}
			
			
			%>
			//alert("4");
			var lenghtIdx = document.getElementById('vacTable').tBodies[0].rows.length;
			//alert(lenghtIdx);
			if(lenghtIdx>41){	
			//alert("====="+lenghtIdx>41);
					for(var s=42;s<=lenghtIdx;s++){
					//	alert("======"+lenghtIdx);
					if(document.getElementById('deleteRow'+s)!=null){
					document.getElementById('deleteRow'+s).style="display:none";}
					//alert("===length==="+document.getElementById('deleteRow'+s).style);}	
					document.getElementById('pediatricSave').disabled = false;
					}				
						}
//Added by srikar 
    var saveButton = document.getElementById('pediatricSave');
    saveButton.addEventListener('click', function() {
    simulateSaveOperation(function() {
var formStatus=$('#vaccineForm').validationEngine('validate');	
								if(formStatus) {
        location.reload();
}
    });
});






function simulateSaveOperation(callback) {
    setTimeout(function() {
        callback(); 
    }, 3000); 
}
//End here
						
			//alert("lenghtIdx"+lenghtIdx);
		<%  if(patID!=null && !patID.equals("")){
		immunizationNewRowsList =	util.getVaccineImmunizationNewRowValues(patID);
		System.out.println("11654132");
	}
	
	for(int j=0; j < immunizationNewRowsList.size(); j++) {
			//System.out.println(immunizationNewRowsList.size()+"====8888");
			%>	
									var inc = <%=j%>;
									
									var idx = 42+inc;
								//	alert(idx);
									if(lenghtIdx>41){										
										document.getElementById('vacTable').value=deleteRow(idx);									
									}
									var ageCatg1 = "ageCatg"+idx;
									var ageCatgVal = '<%=immunizationNewRowsList.get(j).getAge().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';
									var ss4="/";							
						 while(ageCatgVal.indexOf('bkslsh') != -1){
							 ageCatgVal = ageCatgVal.replace('bkslsh',ss4 );
						   
						 }
						 			var ss3="'";							
						 while(ageCatgVal.indexOf('>>111>>') != -1){
							 ageCatgVal = ageCatgVal.replace('>>111>>',ss3 );
						   
						 }
							 while(ageCatgVal.indexOf('<br') != -1){
							 ageCatgVal = ageCatgVal.replace('<br/>', '\n');						   
						 }
									var  vaccineId1 = "vaccine"+idx+"_id";
									var vaccineIdVal = '<%=immunizationNewRowsList.get(j).getItemId()%>';
									var dosage1="dose"+idx;
									var dosageVal = '<%=immunizationNewRowsList.get(j).getDosage().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';
									var ss4="/";	
									 while(dosageVal.indexOf('bkslsh') != -1){
							 dosageVal = dosageVal.replace('bkslsh',ss4 );
						   
						 }
						 var ss3="'";							
						 while(dosageVal.indexOf('>>111>>') != -1){
							 dosageVal = dosageVal.replace('>>111>>',ss3 );
						   
						 }
							 while(dosageVal.indexOf('<br') != -1){
							 dosageVal = dosageVal.replace('<br/>', '\n');						   
						 }
									var  vaccine1  = "vaccine"+idx;
									var vaccineVal = '<%=immunizationNewRowsList.get(j).getMasterImmunizationVaccineTbl().getVaccineDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';
									var ss4="/";	
									 while(vaccineVal.indexOf('bkslsh') != -1){
							 vaccineVal = vaccineVal.replace('bkslsh',ss4 );
						   
						 }
						  var ss3="'";							
						 while(vaccineVal.indexOf('>>111>>') != -1){
							 vaccineVal = vaccineVal.replace('>>111>>',ss3 );
						   
						 }
							 while(vaccineVal.indexOf('<br') != -1){
							 vaccineVal = vaccineVal.replace('<br/>', '\n');						   
						 }
									var dueOn1 = "dueOn"+idx;
											var dueOnVal="";
											<%if(immunizationNewRowsList.get(j).getDueOn()!=null && !immunizationNewRowsList.get(j).getDueOn().equals("")){%>
									 dueOnVal = '<%=sdfv.format(immunizationNewRowsList.get(j).getDueOn())%>';<%}%>
									var givenOn1 = "givenOn"+idx;
var givenOnVal="";
<%if(immunizationNewRowsList.get(j).getGivenOn()!=null && !immunizationNewRowsList.get(j).getGivenOn().equals("")){%>
									 givenOnVal = '<%=sdfv.format(immunizationNewRowsList.get(j).getGivenOn())%>';<%}%>
									var batch1 = "batch"+idx;
									var batchVal="";
								<%if(immunizationNewRowsList.get(j).getBatch()!=null && !immunizationNewRowsList.get(j).getBatch().equals("")){%>	
									 batchVal = '<%=immunizationNewRowsList.get(j).getBatch().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';<%}%>
									var addNotes1 = "addNotes"+idx;
									
									var ss3="'";							
						 while(batchVal.indexOf('>>111>>') != -1){
							 batchVal = batchVal.replace('>>111>>',ss3 );
						   
						 }
							 while(batchVal.indexOf('<br') != -1){
							 batchVal = batchVal.replace('<br/>', '\n');						   
						 }
						 var ss4="/";	
									 while(batchVal.indexOf('bkslsh') != -1){
							 batchVal = batchVal.replace('bkslsh',ss4 );
						   
						 }
						 var notes="";
<%if(immunizationNewRowsList.get(j).getNotes()!=null && !immunizationNewRowsList.get(j).getNotes().equals("")){%>
									 notes = '<%=immunizationNewRowsList.get(j).getNotes().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';
									<%}%>
					
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						 var ss4="/";	
									 while(notes.indexOf('bkslsh') != -1){
							 notes = notes.replace('bkslsh',ss4 );
						   
						 }
									var brand1 = "brand"+idx;
									 var brandDesc="";
<%if(immunizationNewRowsList.get(j).getBrandDesc()!=null && !immunizationNewRowsList.get(j).getBrandDesc().equals("")){%>
									 brandDesc = '<%=immunizationNewRowsList.get(j).getBrandDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("[/\\\\]", "bkslsh")%>';<%}%>
										var ss5="'";							
					                    	 while(brandDesc.indexOf('>>111>>') != -1){
							              brandDesc = brandDesc.replace('>>111>>',ss5 );
						   
					           	 }
						           	 while(brandDesc.indexOf('<br') != -1){
							          brandDesc = brandDesc.replace('<br/>', '\n');						   
					                 	 }
										  var ss4="/";	
									 while(brandDesc.indexOf('bkslsh') != -1){
							 brandDesc = brandDesc.replace('bkslsh',ss4 );
						   
						 }
						 			var brandId1 = "brnad"+idx+"_Id";
									var newRowContent ='<tr><td><input type="text" id="'+ageCatg1+'" name="'+ageCatg1+'" value="'+ageCatgVal+'" readOnly ></td><td class="age" ><input type="text" id="'+vaccine1+'" name="'+vaccine1+'"  <%if(immunizationNewRowsList.get(j).getMasterImmunizationVaccineTbl().getVaccineDesc()!=null){%>value="'+
									vaccineVal+'" <%}else{%>value=""<%}%> readOnly> </td><td  class="age textCenter" ><input type="text" id="'+dosage1+'" name="'+dosage1+'" <%if(immunizationNewRowsList.get(j).getDosage()!=null){%>value="'+
									dosageVal+'" <%}else{%>value=""<%}%>  readOnly/></td><td ><input placeholder="DD/MM/YYYY" class="duedatepick " class="b2" readonly id="'+dueOn1+'" name="'+dueOn1+""+'" type="text" value="'+dueOnVal+'" ></td><td><input placeholder="DD/MM/YYYY" class="givendatepick " id="'+givenOn1+'" name="'+givenOn1+'" type="text" readonly value="'+givenOnVal+'" class="b2"></td><td><input type="hidden" id="'+brandId1+'" name="'+brandId1+'" /><input type="text" id="'+brand1+'" name="'+brand1+'" <%if(immunizationNewRowsList.get(j).getBrandDesc()!=null){%>value="'+
									brandDesc+'" <%}else{%>value=""<%}%>onkeypress="return event.keyCode != 13;" readOnly></td><td><input id="'+batch1+'" name="'+batch1+'" type="text" <%if(immunizationNewRowsList.get(j).getBatch()!=null){%>value="'+
									batchVal+'" <%}else{%>value=""<%}%>  onkeypress="return event.keyCode != 13;" readOnly></td><td><textarea id="'+addNotes1+'" name="'+addNotes1+'"  readOnly></textarea></td> <td></td>';
									$("#vacTable").find('tbody').append(newRowContent);
									
								if(notes!="null"){
									$("#addNotes"+idx).val(notes);
								}else{
										$("#addNotes"+idx).val("");
								}
									document.getElementById("pediatrictbllnth").value=idx;
		<%}%>
			//alert("123");
		<% for(int j=0; j < immunizationBeanList.size(); j++) {%>
			<%	if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1001 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("BIRTH")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						
						document.getElementById("vaccine1_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("BCG").value=notes;
						  document.getElementById("BCG").readOnly=true;
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchBcg").value=notes;
						   document.getElementById("batchBcg").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   
						 document.getElementById("addNotesBcg").value=notes;
						   document.getElementById("addNotesBcg").readOnly=true;
                     <% } 
		}if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1002 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("BIRTH")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine2_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn1").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn1").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn1").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn1").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV").value=notes;
						   document.getElementById("OPV").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOpv").value=notes;
						   document.getElementById("batchOpv").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOpv").value=notes;
						   document.getElementById("addNotesOpv").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1027 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("BIRTH")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine3_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn2").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn2").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn2").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn2").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Hepatitis").value=notes;
						   document.getElementById("Hepatitis").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchHepB").value=notes;
						   document.getElementById("batchHepB").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesHepB").value=notes;
						   document.getElementById("addNotesHepB").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1031 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine5_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn4").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn4").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn4").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn4").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib1").value=notes;
						   document.getElementById("DTAP-IPV-Hib1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtap").value=notes;
						   document.getElementById("batchDtap").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtap").value=notes;
						   document.getElementById("addNotesDtap").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1007 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine6_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn5").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn5").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn5").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn5").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib-IPV1").value=notes;
						   document.getElementById("DTAP-IPV-Hib-IPV1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtapIpv").value=notes;
						   document.getElementById("batchDtapIpv").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtapIpv").value=notes;
						   document.getElementById("addNotesDtapIpv").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1442 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine7_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn6").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn6").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn6").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn6").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTwP-Hib-IPV1").value=notes;
						   document.getElementById("DTwP-Hib-IPV1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtwpIpv").value=notes;
						   document.getElementById("batchDtwpIpv").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtwpIpv").value=notes;
						   document.getElementById("addNotesDtwpIpv").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1032 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine8_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn7").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn7").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn7").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn7").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Rotavirus1").value=notes;
						   document.getElementById("Rotavirus1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchRotaVirus").value=notes;
						   document.getElementById("batchRotaVirus").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesRotaVirus").value=notes;
						   document.getElementById("addNotesRotaVirus").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1031 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine10_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn9").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn9").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn9").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn9").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib2").value=notes;
						   document.getElementById("DTAP-IPV-Hib2").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtap1").value=notes;
						   document.getElementById("batchDtap1").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtap1").value=notes;
						   document.getElementById("addNotesDtap1").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1007 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine11_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn10").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn10").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn10").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn10").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib-IPV2").value=notes;
						   document.getElementById("DTAP-IPV-Hib-IPV2").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtapIpv1").value=notes;
						   document.getElementById("batchDtapIpv1").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtapIpv1").value=notes;
						   document.getElementById("addNotesDtapIpv1").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1031 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("14 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine15_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn14").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn14").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn14").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn14").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib3").value=notes;
						   document.getElementById("DTAP-IPV-Hib3").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtap2").value=notes;
						   document.getElementById("batchDtap2").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtap2").value=notes;
						   document.getElementById("addNotesDtap2").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1007 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("14 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine16_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn15").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn15").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn15").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn15").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTAP-IPV-Hib-IPV3").value=notes;
						   document.getElementById("DTAP-IPV-Hib-IPV3").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtapIpv2").value=notes;
						   document.getElementById("batchDtapIpv2").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtapIpv2").value=notes;
						   document.getElementById("addNotesDtapIpv2").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1028 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("14 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine17_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn16").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn16").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn16").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn16").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTwP-Hib-IPV3").value=notes;
						   document.getElementById("DTwP-Hib-IPV3").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDtwp2").value=notes;
						   document.getElementById("batchDtwp2").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesDtwp2").value=notes;
						   document.getElementById("addNotesDtwp2").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1032 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("14 Weeks")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine18_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn17").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn17").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn17").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn17").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Rotavirus3").value=notes;
						   document.getElementById("Rotavirus3").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchRotaVirus2").value=notes;
						   document.getElementById("batchRotaVirus2").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesRotaVirus2").value=notes;
						   document.getElementById("addNotesRotaVirus2").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1010 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("9 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine23_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn22").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn22").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn22").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn22").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Flu-vaccine2").value=notes;
						   document.getElementById("Flu-vaccine2").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchFlu1").value=notes;
						   document.getElementById("batchFlu1").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesFlu1").value=notes;
						   document.getElementById("addNotesFlu1").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1030 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("9 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine231_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn221").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn221").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn221").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn221").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("PCV221").value=notes;
						   document.getElementById("PCV221").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchPCV221").value=notes;
						   document.getElementById("batchPCV221").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesPCV221").value=notes;
						   document.getElementById("addNotesPCV221").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1032 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("9 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine232_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn222").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn222").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn222").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn222").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("fIPV222").value=notes;
						   document.getElementById("fIPV222").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchfIPV222").value=notes;
						   document.getElementById("batchfIPV222").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesfIPV222").value=notes;
						   document.getElementById("addNotesfIPV222").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1010 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("15 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine24V_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOnV23").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOnV23").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn23").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn23").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV1").value=notes;
						   document.getElementById("MMRV1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmrV").value=notes;
						   document.getElementById("batchMmrV").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmrV").value=notes;
						   document.getElementById("addNotesMmrV").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1017 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("16-18 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine24_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn23").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn23").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn23").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn23").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMR1").value=notes;
						   document.getElementById("MMR1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr").value=notes;
						   document.getElementById("batchMmr").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr").value=notes;
						   document.getElementById("addNotesMmr").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1028 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("16-18 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine25_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn24").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn24").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn24").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn24").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV2").value=notes;
						   document.getElementById("OPV2").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOpv2").value=notes;
						   document.getElementById("batchOpv2").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOpv2").value=notes;
						   document.getElementById("addNotesOpv2").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1017 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("4-6 years")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine26_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn25").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn25").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn25").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn25").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Typhoid-Conjugate1").value=notes;
						   document.getElementById("Typhoid-Conjugate1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchTyphoid").value=notes;
						   document.getElementById("batchTyphoid").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesTyphoid").value=notes;
						   document.getElementById("addNotesTyphoid").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 162 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("4-6 years")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine261_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn251").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn251").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn251").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn251").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV251").value=notes;
						   document.getElementById("OPV251").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOPV251").value=notes;
						   document.getElementById("batchOPV251").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOPV251").value=notes;
						   document.getElementById("addNotesOPV251").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1034 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10 Years")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine27_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn26").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn26").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn26").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn26").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("HepatitisA1").value=notes;
						   document.getElementById("HepatitisA1").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchHepA").value=notes;
						   document.getElementById("batchHepA").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesHepA").value=notes;
						   document.getElementById("addNotesHepA").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1034 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("16 Years")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine28_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn27").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn27").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn27").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn27").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMR2").value=notes;
						   document.getElementById("MMR2").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr1").value=notes;
						   document.getElementById("batchMmr1").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr1").value=notes;
						   document.getElementById("addNotesMmr1").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6 Months")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine430_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn430").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn430").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn430").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn430").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("DTwPDTAP430").value=notes;
						   document.getElementById("DTwPDTAP430").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchDTwPDTAP430").value=notes;
						   document.getElementById("batchDTwPDTAP430").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesbatchDTwPDTAP430").value=notes;
						   document.getElementById("addNotesbatchDTwPDTAP430").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("7 Months") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("2nd")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine431_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn431").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn431").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn431").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn431").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("Typhoid-Conjugate1431").value=notes;
						   document.getElementById("Typhoid-Conjugate1431").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchTyphoid431").value=notes;
						   document.getElementById("batchTyphoid431").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesTyphoid431").value=notes;
						   document.getElementById("addNotesTyphoid431").readOnly=true;
                     <% } 
			   }
if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("7 Months") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("3rd")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine431_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn432").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn432").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn432").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn432").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV432").value=notes;
						   document.getElementById("OPV432").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOPV432").value=notes;
						   document.getElementById("batchOPV432").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOPV432").value=notes;
						   document.getElementById("addNotesOPV432").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("7 Months") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("4th")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine433_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn433").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn433").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn433").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn433").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV433").value=notes;
						   document.getElementById("OPV433").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOPV433").value=notes;
						   document.getElementById("batchOPV433").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOPV433").value=notes;
						   document.getElementById("addNotesOPV433").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("7 Months") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("5th")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine434_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn434").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn434").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn434").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn434").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV434").value=notes;
						   document.getElementById("OPV434").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOPV434").value=notes;
						   document.getElementById("batchOPV434").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOPV434").value=notes;
						   document.getElementById("addNotesOPV434").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1430 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("7 Months") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("6th")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine435_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn435").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn435").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn435").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn435").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("OPV435").value=notes;
						   document.getElementById("OPV435").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchOPV435").value=notes;
						   document.getElementById("batchOPV435").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesOPV435").value=notes;
						   document.getElementById("addNotesOPV435").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1436 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("6-9 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine436_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn436").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn436").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenOn436").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenOn436").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMR436").value=notes;
						   document.getElementById("MMR436").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr436").value=notes;
						   document.getElementById("batchMmr436").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr436").value=notes;
						   document.getElementById("addNotesMmr436").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1437 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("12 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine437_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn437").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn437").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn437").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn437").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV437").value=notes;
						   document.getElementById("MMRV437").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr437").value=notes;
						   document.getElementById("batchMmr437").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr437").value=notes;
						   document.getElementById("addNotesMmr437").readOnly=true;
                     <% } 
			   }
if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1437 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("18-19 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine438_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn438").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn438").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn438").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn438").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV438").value=notes;

						   document.getElementById("MMRV438").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr438").value=notes;
						   document.getElementById("batchMmr438").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr438").value=notes;
						   document.getElementById("addNotesMmr438").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1439 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("12-15 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine439_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn439").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn439").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn439").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn439").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV439").value=notes;
						   document.getElementById("MMRV439").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr439").value=notes;
						   document.getElementById("batchMmr439").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr439").value=notes;
						   document.getElementById("addNotesMmr439").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1440 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("15-18 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine440_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOnV440").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOnV440").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn440").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn440").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV440").value=notes;
						   document.getElementById("MMRV440").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr440").value=notes;
						   document.getElementById("batchMmr440").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr440").value=notes;
						   document.getElementById("addNotesMmr440").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1440 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("18-20 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine441_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOnV441").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOnV441").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn441").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn441").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV441").value=notes;
						   document.getElementById("MMRV441").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr441").value=notes;
						   document.getElementById("batchMmr441").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr441").value=notes;
						   document.getElementById("addNotesMmr441").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1443 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("18 Months") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine442_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn442").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn442").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn442").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn442").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV442").value=notes;
						   document.getElementById("MMRV442").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr442").value=notes;
						   document.getElementById("batchMmr442").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr442").value=notes;
						   document.getElementById("addNotesMmr442").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1443 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("4-6 Year s") ) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine443_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOnV443").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOnV443").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn443").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn443").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV443").value=notes;
						   document.getElementById("MMRV443").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr443").value=notes;
						   document.getElementById("batchMmr443").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr443").value=notes;
						   document.getElementById("addNotesMmr443").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1444 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10-12 Years")  )  {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine444_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn444").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn444").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn444").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn444").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV444").value=notes;
						   document.getElementById("MMRV444").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr444").value=notes;
						   document.getElementById("batchMmr444").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr444").value=notes;
						   document.getElementById("addNotesMmr444").readOnly=true;
                     <% } 
	   
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1445 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10-12 Years") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("1st")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine445_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOn445").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOn445").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn445").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn445").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV445").value=notes;
						   document.getElementById("MMRV445").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr445").value=notes;
						   document.getElementById("batchMmr445").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr445").value=notes;
						   document.getElementById("addNotesMmr445").readOnly=true;
                     <% } 
			   }if(immunizationBeanList.get(j).getMasterImmunizationVaccineTbl().getVaccineId() == 1445 && immunizationBeanList.get(j).getAge().equalsIgnoreCase("10-12 Years") && immunizationBeanList.get(j).getDosage().equalsIgnoreCase("2nd")) {
						if(immunizationBeanList.get(j).getItemId() != null && !immunizationBeanList.get(j).getItemId().equals(""))	%>
						document.getElementById("vaccine446_id").value = '<%=immunizationBeanList.get(j).getItemId()%>';
					<%	if(immunizationBeanList.get(j).getDueOn()!=null && !immunizationBeanList.get(j).getDueOn().equals("")) {%>
					       document.getElementById("dueOnV446").value = '<%=sdfv.format(immunizationBeanList.get(j).getDueOn())%>';
						   	$("#dueOnV446").attr('readOnly',true).datepicker("destroy");
					<%}	if(immunizationBeanList.get(j).getGivenOn()!=null && !immunizationBeanList.get(j).getGivenOn().equals("")){ %>
						   document.getElementById("givenVOn446").value='<%=sdfv.format(immunizationBeanList.get(j).getGivenOn())%>';
						   	$("#givenVOn446").attr('readOnly',true).datepicker("destroy");
					<%	}if(immunizationBeanList.get(j).getBrandDesc()!=null && !immunizationBeanList.get(j).getBrandDesc().equals("")) {
						
						String ss=immunizationBeanList.get(j).getBrandDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("MMRV446").value=notes;
						   document.getElementById("MMRV446").readOnly=true; 
					<%}	if(immunizationBeanList.get(j).getBatch()!=null && !immunizationBeanList.get(j).getBatch().equals("")) {
						String ss=immunizationBeanList.get(j).getBatch().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("batchMmr446").value=notes;
						   document.getElementById("batchMmr446").readOnly=true; 
					 <%} if(immunizationBeanList.get(j).getNotes()!=null && !immunizationBeanList.get(j).getNotes().equals("")) {
						 
						String ss=immunizationBeanList.get(j).getNotes().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
						var notes= '<%=ss%>';
						
						 var ss2="";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
							 while(notes.indexOf('<br') != -1){
							 notes = notes.replace('<br/>', '\n');						   
						 }
						   document.getElementById("addNotesMmr446").value=notes;
						   document.getElementById("addNotesMmr446").readOnly=true;
                     <% } 
			   }}
			     String usernamee1          =   "";
				 Integer usernamee2         =   0;
				 Integer usernamee3         =   0;
					HttpSession userses		=	request.getSession(false);
					UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
					if(userr != null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null) {
						usernamee1 			=	user.getEmpDetailsTbl().getFirstName();  
				    }
					if(userr != null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null) {
						usernamee2 			=	user.getMasterLocationTbl().getLocationId();  
				    }
			   if(usernamee1.equals("Honorary Doctor") && usernamee2==1001) { 
			    System.out.println("*****signalee*****"+usernamee1+usernamee2);%>	//store selection for honorary doctor login by priya
					$("#storeId").val('1048');
					$("#storeId option[value='1048']").attr("selected","selected");
				
			<%	} else if (usernamee1.equals("Honorary Doctor") && usernamee2==1004)  {
				System.out.println("*****twiceeee9*****"+usernamee1+usernamee2);%>
			        $("#storeId").val('1047');
					$("#storeId option[value='1047']").attr("selected","selected");
			<% } %>
 			}
		
		</script>
	</head>
	<body>
	                    <div id="Vaccine">
								<div id="container">
									<div id="demo_jui">
									   <h3>Vaccination Chart</h3>
									</div>
								</div>
			<form name="vaccineForm" id="vaccineForm"  action="clinicalRecordAjaxAction.do" method="post">
			<style>
									.vacTable{
										width:100%;
										margin-bottom:50px;
                                        margin-top: 5px; 
                                        }
									}
									.vacTable tbody tr th:nth-child(2){
										min-width:250px;
									}
									.vacTable tr td select{
										width:100%;
									}
									.vacTable tr td.age{
										background: rgb(187, 255, 190);
										font-weight: bold;
									}
									.vacTable tr td.ageAlt{
										background: rgb(248, 244, 196);
										font-weight: bold;
									}
									.vacTable thead tr{
										background: rgb(187, 255, 243);
									}
									.vacTable tbody tr:nth-child(even){
										background: rgb(196, 222, 248);;
									}
									.textCenter{
										text-align: center;
									}
									.filedDesign{
				width:28px !important;
			}
			.errorMsg{
	color: #990D10;
    font-weight: bold;
    text-align: center;
    font-size: 10px !important;
    border: 0px !important;
	box-shadow:unset !important;
	margin: 0 !important;
    padding: 4px;
	width: 170px;
    background: unset !important;
	
			}
			.errorMsg:focus {
  box-shadow:unset !important;
    outline: medium none !important;
}
.ui-tabs .ui-tabs-nav li a{
padding: 0px !important;	
}
.ui-tabs .ui-tabs-nav li a span{
	width: 100%;
    display: block;
    
    padding: 0.5em 1em ;
}
.iconText{
font-size:9px;
font-weight:bold;	
text-align:center;
}
.ui-tabs .ui-tabs-nav li {
	min-height:60px;
	margin-bottom:3px;
}
.b2 {
  font-weight: bold;
  background-color: #ECF6C3;
}
.vacTable input[type="text"],.vacTable textarea{
    width: 150px !important; 
}
.age input[type="text"]{
width: 60px !important;
} 

							</style>
							<script type="text/javascript">
					
							    $('#pediatricSave').live('click', async function (event) {
									var formStatus=$('#vaccineForm').validationEngine('validate');	
								if(formStatus) {
									document.getElementById('pediatricSave').disabled	=	true;
									var patId='<%=patID%>';
									var epdId=document.getElementById('epdId').value;
									//alert("454"+patId);
									window.linked = false;

									 await vaccineLinkLab();
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=savePediatricNote&patientId="+patId+"&episodeId="+epdId,$( "#vaccineForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
															 console.log(responseText);
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Pediatric Save', 
																	message:  responseText, 
																	timeout:   2000 
																});
														
																loadValues();
																if(responseText!="At Least One Field Is Mandatory To Save Vaccination Details"){
//alert(responseText);
																document.getElementById('pediatricSave').disabled	=	false;
																}else{
//alert(responseText+"123456");
															document.getElementById('pediatricSave').disabled	=	false;
																		}				
															}) }
								});
								
								
								//Vaccination link start here
			async function vaccineLinkLab() {
				if (window.linked) return false;
	window.linked = true;
				console.log("patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("abhaName").value+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+window.opener.document.getElementById("FullYear").value+"==="+"abhaAddress=="+window.opener.document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+window.opener.document.getElementById("abhaNumber").innerHTML);
	if(document.getElementById('BooleanFlag').value != "true" && (window.opener.document.getElementById("abhaAddress").innerHTML !='' ||  window.opener.document.getElementById("abhaNumber").innerHTML !='')){
	if(document.getElementById("adbmM2Vaccine").checked == true )
  
	{
		const records = [
		{
			id: "IM"+document.getElementById("patId").innerHTML,
			title: "Immunization",
		}
		]
		const patient = {
			id: document.getElementById("patId").innerHTML,
			name: document.getElementById("abhaName").value,
			gender: document.getElementById("gender").innerHTML,
			birthYear: window.opener.document.getElementById("FullYear").value,
			abhaAddress: window.opener.document.getElementById("abhaAddress").innerHTML,
			abhaNumber: window.opener.document.getElementById("abhaNumber").innerHTML
		}

		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'ImmunizationRecord');
    
		if (link.status === false) {
			alert("Unable to link Record");
		}

	} else{
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("phoneNo").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
		}
	}
	}
	//document.saveForm.dispatch.value	=	target;	
	
}
			//Vaccination link end here
								
								
								 $('#printPdf').live('click', function (event) {
									document.getElementById('printPdf').disabled	=	true;
									var patId='<%=patID%>';
									var epdId=document.getElementById('epdId').value;
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=immunizationPrint&patientId="+patId+"&episodeId="+epdId,$( "#vaccineForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) {
															    console.log(responseText);
																printVaccinationFile(responseText);
																document.getElementById('printPdf').disabled	=	false;
																
															}) 
								});
								$('#addPediatricRow').live('click', function(event){
									var lenghtIdx =  $("#vacTable").find("tr").length;
                                  //  alert("===="+lenghtIdx);
									var ageCatg = "ageCatg"+lenghtIdx;
									var  vaccineId = "vaccine"+lenghtIdx+"_id";
									var dosage="dose"+lenghtIdx;
									var  vaccine  = "vaccine"+lenghtIdx;
									var dueOn = "dueOn"+lenghtIdx;
									var givenOn = "givenOn"+lenghtIdx;
									var batch = "batch"+lenghtIdx;
									var addNotes = "addNotes"+lenghtIdx;
									var brand = "brand"+lenghtIdx;
									var brandId = "brnad"+lenghtIdx+"_Id";
									var deleteRow = "deleteRow"+lenghtIdx;
									var newRowContent ='<tr><td><input type="text" id="'+ageCatg+'" style="width: 100%;" class="input_field_medium validate[required]" name="'+ageCatg+'" maxlength="19"></td><td class="age"><input style="width: 100%;" type="hidden" id="'+vaccineId+'" style="width: 100%;" name="'+vaccineId+'"  /><input style="width: 100%;" type="text" id="'+vaccine+'" class="input_field_medium validate[required]"  maxlength="40" name="'+vaccine+'" value=""> </td><td   class="age textCenter" ><input type="text" id="'+dosage+'"  style="width: 100%;" maxlength="20" class="input_field_medium validate[required]" name="'+dosage+'"/></td><td ><input placeholder="DD/MM/YYYY" class="input_field_medium validate[required] duedatepick b2" id="'+dueOn+'" name="'+dueOn+'" oninput="handleInput(event)"  type="text"></td><td><input placeholder="DD/MM/YYYY" class="input_field_medium validate[required] givendatepick b2" id="'+givenOn+'" name="'+givenOn+'" oninput="handleInput(event)" type="text" ></td><td><input type="hidden" id="'+brandId+'" name="'+brandId+'" /><input type="text" id="'+brand+'" onkeypress="return event.keyCode != 92 && event.keyCode != 39;" onChange="fetchData(this.value,this.id)" name="'+brand+'" maxlength="40"></td><td><input id="'+batch+'" name="'+batch+'" type="text" onkeypress="return event.keyCode != 92 && event.keyCode != 39;" maxlength="30" ></td><td><textarea id="'+addNotes+'" name="'+addNotes+'" onkeypress="return event.keyCode != 92 && event.keyCode != 39;" maxlength="100" ></textarea></td><td><input id="'+deleteRow+'" name="'+deleteRow+'" type="button" value="Delete" onClick="deleteRow(this)"()></td>';
									$("#vacTable").find('tbody').append(newRowContent);
									$(".duedatepick").each(function(){
										$(this).datepicker({minDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
									});
									$(".givendatepick").each(function(){
										$(this).datepicker({maxDate: new Date,dateFormat: 'dd/mm/yy',changeMonth: true,changeYear: true});
									});
									
									document.getElementById("pediatrictbllnth").value=lenghtIdx;
								});
								function fetchData(val,id){
									var ss3="'";
							 while(val.indexOf(ss3) != -1){
							 val = val.replace(ss3,"");
						 }
						 document.getElementById(id).value=val;
								}
								 function deleteRow(index){
								var tbl 		= 	document.getElementById('vacTable');
								//alert("===="+tbl);
								var length  	= 	tbl.rows.length;
								//alert("===="+length);
								var k=index.parentNode.parentNode.rowIndex;
								//alert("==k==="+index.parentNode.parentNode.rowIndex);
									document.getElementById("vacTable").deleteRow(k);
									//alert("===length=="+document.getElementById("vacTable").deleteRow);
								//	alert(k);
									for(var i=parseInt(k)+1;i<length;i++) {
										$(this).remove();
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('ageCatg'+i).id					=	'ageCatg' + j;
											document.getElementById('ageCatg'+j).name					=	'ageCatg' + j;
											document.getElementById('vaccine'+i).id					=	'vaccine' + j;
											document.getElementById('vaccine'+j).name				=	'vaccine' + j;
											document.getElementById('vaccine'+i+'_id').id					=	'vaccine'+j+'_id';
											document.getElementById('vaccine'+j+'_id').name				=	'vaccine'+j+'_id';
											document.getElementById('dose'+i).id					=	'dose' + j;
											document.getElementById('dose'+j).name				=	'dose' + j;
											detoryDate1(i,'dueOn'+i);
											document.getElementById('dueOn'+i).id				=	'dueOn' + j;
											document.getElementById('dueOn'+j).name			=	'dueOn' + j;
											document.getElementById('dueOn' + j).onclick		=	function(){dynCalendar('dueOn' + j)};
											detoryDate2(i,'givenOn'+i);
											document.getElementById('givenOn'+i).id				=	'givenOn' + j;
											document.getElementById('givenOn'+j).name			=	'givenOn' + j;
											document.getElementById('givenOn' + j).onclick		=	function(){dynCalendar2('givenOn' + j)};
											document.getElementById('brnad'+i+'_Id').id					=	'brnad'+j+'_Id';
											document.getElementById('brnad'+j+'_Id').name				=	'brnad'+j+'_Id';
											document.getElementById('brand'+i).id					=	'brand' + j;
											document.getElementById('brand'+j).name				=	'brand' + j;
											document.getElementById('batch'+i).id					=	'batch' + j;
											document.getElementById('batch'+j).name				=	'batch' + j;
											document.getElementById('addNotes'+i).id					=	'addNotes' + j;
											document.getElementById('addNotes'+j).name				=	'addNotes' + j;
											
											document.getElementById('deleteRow'+i).id					=	'deleteRow' + j;
											document.getElementById('deleteRow'+j).name				=	'deleteRow' + j;
											
											
										}(i));
									}
									$(this).remove();
									document.getElementById('pediatrictbllnth').value			=	length-1;
									if(document.getElementById('pediatrictbllnth').value==0){
										
								var tbl2 		= 	document.getElementById('vacTable');
								var length2  	= 	tbl.rows.length;
								document.getElementById("pediatrictbllnth").value=length2-1;
								document.getElementById("pediatrictbllnth").value=length2-1;
								
							 
								 }}

							</script> 
				<%	if(bean!=null && bean.getEpisodeType()!=null){
			if(bean.getEpisodeType().equalsIgnoreCase("opd") || bean.getEpisodeType().equalsIgnoreCase("hlck") || bean.getEpisodeType().equalsIgnoreCase("proc") || bean.getEpisodeType().equalsIgnoreCase("tc")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="25%" align="left">
    :&nbsp;&nbsp;
    <strong>
        <label 
            id="patId" 
            value="" 
            style="display: inline-block; max-width: 100%; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;" 
            title="">
        </label>
    </strong>
</td>

										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="4" align="right"><div id="photoCard1" ><img id="photoCard1" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Consulting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Visit Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
									<td align="left">Category</td>
									<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong><input type="hidden" id="phoneNo" name="phoneNo" /></td>
								
									<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
									</tr>
									<tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}else{%>
				<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">
    :&nbsp;&nbsp;
    <strong>
        <label 
            id="patName" 
            value="" 
            style="display: inline-block; max-width: 100%; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;" 
            title="">
        </label>
    </strong>
</td>

													<td width="10%" align="left">Patient ID</td>
													<td width="20%">:&nbsp;&nbsp;<strong><label id="patId"></label></strong></td>
													<td width="10%" align="left">Encounter ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td rowspan="3" align="left"><input type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="5" align="right"><div id="photoCard1"  ><img id="photoCard1" width="80" height="75"></div></td>
												</tr>
												<tr>
													<td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Attending Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td align="left">Date of Admission</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left">Discharge Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
													<td align="left" width="11%">Nursing Station/Bed</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
												<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
												</tr>
												<tr>
													<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label> <label id="admittingDoctor" value="" style="display:none"></label></td>
													<td></td><td></td><td></td><td></td><td></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
<%			}
		}%>
				
				<table id="vacTable" class="vacTable" border="5" cellspacing="0" cellpadding="10" width="100%">
						<thead>
							<tr>
							<th>AGE</th>
							<th>VACCINE</th>
							<th>DOSE No</th>
							<th>DUE ON </th>
							<th>GIVEN ON</th>
							<th>BRAND</th>
							<th>BATCH</th>
							<th>NOTES</th>
							<th></th>
							</tr>
						</thead>
					  <tbody  id="vaccTableBody">
						<tr width="50%">
							<td rowspan="3" class="ageAlt">Birth</td>
							<td class="ageAlt" ><input type="hidden" id="vaccine1_id" name="vaccine1_id" />
							<input type="hidden" id="vaccine1" name="vaccine1" value="1001">BCG</td>
							<!-- <td>
							<table id="vaccinetab1"></table>
							<td> -->
							<td  class="ageAlt textCenter" ></td>
							<td ><input placeholder="DD/MM/YYYY" id="dueOn" name="dueOn" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" type="text" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn" name="givenOn" type="text"  class="input_field_medium validate[custom[custdate]] text-input datepicker b2"  oninput="handleInput(event)" ></td>
							<td>
							<input id="BCG" name="BCG" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onChange="fetchData(this.value,this.id)" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchBcg" name="batchBcg" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesBcg" name="addNotesBcg" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
							<td></td>
							<!--<td rowspan="3">
							<input type="button" name="add1" id="add1" width="15%" value="  Add  "  />
							 <div><br/><br/></div>
							<input type="button" name="delete1" id="delete2" width="15%" value="Delete" />
							</td>	-->				
						</tr>
						<tr>
							<td  class="ageAlt"><input type="hidden" id="vaccine2_id" name="vaccine2_id"><input type="hidden" id="vaccine2" name="vaccine2" value="1002">OPV</td>
							<td  class="ageAlt textCenter">0 Dose</td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn1" name="dueOn1" type="text" class="input_field_medium validate[] text-input datepicker b2 " oninput="handleInput(event)" ></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn1" name="givenOn1" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2 " oninput="handleInput(event)" ></td>
							<td><input id="OPV" name="OPV" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onChange="fetchData(this.value,this.id)" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" ></td>
							<td><input id="batchOpv" name="batchOpv" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOpv" name="addNotesOpv" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')"maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							<td  class="ageAlt"><input type="hidden" id="vaccine3_id" name="vaccine3_id" /><input type="hidden" id="vaccine3" name="vaccine3" value="1027">HEP-B</td>
							<td  class="ageAlt textCenter"> 1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn2" name="dueOn2" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2 "oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn2" name="givenOn2" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2 " oninput="handleInput(event)"></td>
							<td>
							<input id="Hepatitis" name="Hepatitis" type="text" class="input_field_medium validate[maxSize[40]]" onChange="fetchData(this.value,this.id)" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchHepB" name="batchHepB" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesHepB" name="addNotesHepB" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
					<!--	<tr>
							<td  class="ageAlt">1 Month</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine4_id" name="vaccine4_id" /><input type="hidden" id="vaccine4" name="vaccine4" value="1003">Hepatitis B</td>
							<td  class="ageAlt textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn3" name="dueOn3" type="text"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn3" name="givenOn3" type="text" ></td>
							<td>
							<select id="Hepatitis1" name="Hepatitis1">
							<option value="">Select</option>
							<option value="2003">Revac B</option>
							<option value="2004">Shanvac B</option>
							</select>
							</td>
							<td><input id="batchHepB1" name="batchHepB1" type="text"></td>
							<td><textarea id="addNotesHepB1" name="addNotesHepB1" ></textarea></td>
								<td></td>
						</tr>-->
						<tr>
							<td rowspan="4"  class="age">6 Weeks</td>
							<td  class="age"><input type="hidden" id="vaccine5_id" name="vaccine5_id" /><input type="hidden" id="vaccine5" name="vaccine5" value="1031">PENTA </td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn4" name="dueOn4" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" type="text" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn4" name="givenOn4" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" type="text" oninput="handleInput(event)" ></td>
							<td>
							<input id="DTAP-IPV-Hib1" name="DTAP-IPV-Hib1" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtap" name="batchDtap" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtap" name="addNotesDtap" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							<td  class="age"><input type="hidden" id="vaccine6_id" name="vaccine6_id" /><input type="hidden" id="vaccine6" name="vaccine6" value="1007">ROTAVIRUS</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn5" name="dueOn5" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn5" name="givenOn5" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)" ></td>
							<td>
							<input id="DTAP-IPV-Hib-IPV1" name="DTAP-IPV-Hib-IPV1" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtapIpv" name="batchDtapIpv" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtapIpv" name="addNotesDtapIpv" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							<td  class="age"><input type="hidden" id="vaccine7_id" name="vaccine7_id" /><input type="hidden" id="vaccine7" name="vaccine7" value="1442">IPV </td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn6" name="dueOn6" type="text"class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn6" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" name="givenOn6" type="text" oninput="handleInput(event)"></td>
							<td>
							<input id="DTwP-Hib-IPV1" name="DTwP-Hib-IPV1" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtwpIpv" name="batchDtwpIpv" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtwpIpv" name="addNotesDtwpIpv" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							<td  class="age"><input type="hidden" id="vaccine8_id" name="vaccine8_id" /><input type="hidden" id="vaccine8" name="vaccine8" value="1032">PCV</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn7" name="dueOn7" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn7" name="givenOn7" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="Rotavirus1" name="Rotavirus1" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchRotaVirus" name="batchRotaVirus" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesRotaVirus" name="addNotesRotaVirus" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr><tr> 
							<td rowspan="2"  class="ageAlt">10 Weeks</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine10_id" name="vaccine10_id" /><input type="hidden" id="vaccine10" name="vaccine10" value="1031">PENTA</td>
							<td  class="ageAlt textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn9" name="dueOn9" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn9" name="givenOn9" type="text"  class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="DTAP-IPV-Hib2" name="DTAP-IPV-Hib2" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtap1" name="batchDtap1" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtap1" name="addNotesDtap1" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td  class="ageAlt"><input type="hidden" id="vaccine11_id" name="vaccine11_id" /><input type="hidden" id="vaccine11" name="vaccine11" value="1007">ROTAVIRUS</td>
							<td  class="ageAlt textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn10" name="dueOn10" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn10" name="givenOn10" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="DTAP-IPV-Hib-IPV2" name="DTAP-IPV-Hib-IPV2" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtapIpv1" name="batchDtapIpv1" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtapIpv1" name="addNotesDtapIpv1"  class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr><tr> 
							<td rowspan="4"  class="age">14 Weeks</td>
							<td  class="age"><input type="hidden" id="vaccine15_id" name="vaccine15_id" /><input type="hidden" id="vaccine15" name="vaccine15" value="1031">PENTA</td>
							<td  class="age textCenter">3<sup>rd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn14" name="dueOn14" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn14" name="givenOn14" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="DTAP-IPV-Hib3" name="DTAP-IPV-Hib3" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchDtap2" name="batchDtap2" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtap2" name="addNotesDtap2" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td  class="age"><input type="hidden" id="vaccine16_id" name="vaccine16_id" /><input type="hidden" id="vaccine16" name="vaccine16" value="1007">ROTAVIRUS</td>
							<td  class="age textCenter">3<sup>rd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn15" name="dueOn15" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn15" name="givenOn15" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="DTAP-IPV-Hib-IPV3" name="DTAP-IPV-Hib-IPV3" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDtapIpv2" name="batchDtapIpv2" type="text" class="input_field_medium validate[maxSize[30]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesDtapIpv2" name="addNotesDtapIpv2" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td  class="age"><input type="hidden" id="vaccine17_id" name="vaccine17_id" />
							<input type="hidden" id="vaccine17" name="vaccine17" value="1028"/> IPV </td>
								<td  class="age textCenter">2<sup>nd</sup></td>
								<td><input placeholder="DD/MM/YYYY" id="dueOn16" name="dueOn16" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
								<td><input placeholder="DD/MM/YYYY" id="givenOn16" name="givenOn16" type="text"  class="input_field_medium validate[custom[custdate]] text-input datepicker b2 " oninput="handleInput(event)"></td>
								<td>
									<input id="DTwP-Hib-IPV3" name="DTwP-Hib-IPV3" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
								</td>
								<td><input id="batchDtwp2" name="batchDtwp2" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
								<td><textarea id="addNotesDtwp2" name="addNotesDtwp2" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td  class="age"><input type="hidden" id="vaccine18_id" name="vaccine18_id" /><input type="hidden" id="vaccine18" name="vaccine18" value="1032">PCV</td>
							<td  class="age textCenter">3<sup>rd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn17" name="dueOn17" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn17" name="givenOn17" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="Rotavirus3" name="Rotavirus3" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchRotaVirus2" name="batchRotaVirus2" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesRotaVirus2" name="addNotesRotaVirus2" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
							<td></td>
						</tr><tr>
							<td rowspan="3" class="age">  9 Months</td>
							<td  class="age"><input type="hidden" id="vaccine23_id" name="vaccine23_id" /><input type="hidden" id="vaccine23" name="vaccine23" value="1010">MMR + VIT A</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn22" name="dueOn22" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn22" name="givenOn22" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="Flu-vaccine2" name="Flu-vaccine2" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchFlu1" name="batchFlu1" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesFlu1" name="addNotesFlu1" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							
							<td  class="age"><input type="hidden" id="vaccine231_id" name="vaccine231_id" /><input type="hidden" id="vaccine231" name="vaccine231" value="1030">FIPV</td>
							<td  class="age textCenter">B1<sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn221" name="dueOn221" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn221" name="givenOn221" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"  oninput="handleInput(event)"></td>
							<td>
								<input id="PCV221" name="PCV221" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchPCV221" name="batchPCV221" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesPCV221" name="addNotesPCV221" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							
							<td  class="age"><input type="hidden" id="vaccine232_id" name="vaccine232_id" /><input type="hidden" id="vaccine232" name="vaccine232" value="1032">PCV</td>
							<td  class="age textCenter">B1<sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn222" name="dueOn222" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn222" name="givenOn222" type="text"  class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="fIPV222" name="fIPV222" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchfIPV222" name="batchfIPV222" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesfIPV222" name="addNotesfIPV222" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="ageAlt">15 Months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine24V_id" name="vaccine24V_id" /><input type="hidden" id="vaccineV24" name="vaccineV24" value="1010">MMR +VIT A</td>
							<td  class="ageAlt textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOnV23" name="dueOnV23" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn23" name="givenVOn23" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV1" name="MMRV1" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchMmrV" name="batchMmrV" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmrV" name="addNotesMmrV" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="2"  class="ageAlt">16-18 months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine24_id" name="vaccine24_id" /><input type="hidden" id="vaccine24" name="vaccine24" value="1017">DTwP/DTaP</td>
							<td  class="ageAlt textCenter">B1<sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn23" name="dueOn23" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn23" name="givenOn23" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMR1" name="MMR1" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchMmr" name="batchMmr" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr" name="addNotesMmr" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td  class="ageAlt"><input type="hidden" id="vaccine25_id" name="vaccine25_id" /><input type="hidden" id="vaccine25" name="vaccine25" value="1028">HIB</td>
							<td  class="ageAlt textCenter">B1<sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn24" name="dueOn24" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn24" name="givenOn24" type="text"  class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="OPV2" name="OPV2" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchOpv2" name="batchOpv2" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOpv2" name="addNotesOpv2" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr><tr>
							<td  rowspan="2" class="age">4-6 years</td>
							<td  class="age"><input type="hidden" id="vaccine26_id" name="vaccine26_id" /><input type="hidden" id="vaccine26" name="vaccine26" value="1017">DTwP/DTAP</td>
							<td  class="age textCenter"> B2</td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn25" name="dueOn25" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn25" name="givenOn25" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="Typhoid-Conjugate1" name="Typhoid-Conjugate1" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchTyphoid" name="batchTyphoid" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesTyphoid" name="addNotesTyphoid" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
						
							<td  class="age"><input type="hidden" id="vaccine261_id" name="vaccine261_id" /><input type="hidden" id="vaccine261" name="vaccine261" value="162">MMR</td>
							<td  class="age textCenter"> 3<sup>rd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn251" name="dueOn251" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn251" name="givenOn251" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="OPV251" name="OPV251" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchOPV251" name="batchOPV251" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOPV251" name="addNotesOPV251" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						
						<tr>
							<td   class="ageAlt">10 Years</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine27_id" name="vaccine27_id" /><input type="hidden" id="vaccine27" name="vaccine27" value="1034">dT/TT</td>
							<td  class="ageAlt textCenter"><sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn26" name="dueOn26" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn26" name="givenOn26" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)" ></td>
							<td>
							<input id="HepatitisA1" name="HepatitisA1" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchHepA" name="batchHepA" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesHepA" name="addNotesHepA" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">16 Years</td>
							<td class="age"><input type="hidden" id="vaccine28_id" name="vaccine28_id" /><input type="hidden" id="vaccine28" name="vaccine28" value="1034">dT/TT</td>
							<td class="age textCenter "><sup></sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn27" name="dueOn27" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn27" name="givenOn27" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
								<input id="MMR2" name="MMR2" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchMmr1" name="batchMmr1" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr1" name="addNotesMmr1" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
							<td rowspan="1" style="width:70%" class="age">Additonal Vaccines</td><td class="age"></td><td class="age"></td><td class="age"><td class="age"></td><td class="age"></td><td class="age"></td></td><td class="age"></td></tr>
							
						<tr>
							<td  rowspan="1" class="age">6 Months</td>
							<td  class="age"><input type="hidden" id="vaccine430_id" name="vaccine430_id" /><input type="hidden" id="vaccine430" name="vaccine430" value="1430">Influenza</td>
							<td  class="age textCenter"> 1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn430" name="dueOn430" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn430" name="givenOn430" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="DTwPDTAP430" name="DTwPDTAP430" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchDTwPDTAP430" name="batchDTwPDTAP430" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesbatchDTwPDTAP430" name="addNotesbatchDTwPDTAP430" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
					
						<tr>
							<td  rowspan="1" class="ageAlt">7 Months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine431_id" name="vaccine431_id" /><input type="hidden" id="vaccine431" name="vaccine431" value="1430">Influenza</td>
							<td  class="ageAlt textCenter"> 2 <sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn431" name="dueOn431" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn431" name="givenOn431" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="Typhoid-Conjugate1431" name="Typhoid-Conjugate1431" onChange="fetchData(this.value,this.id)" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchTyphoid431" name="batchTyphoid431" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesTyphoid431" name="addNotesTyphoid431" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
					<tr>
						<td  rowspan="4" class="ageAlt">Yearly</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine432_id" name="vaccine432_id" /><input type="hidden" id="vaccine432" name="vaccine432" value="1430">Influenza</td>
							<td  class="ageAlt textCenter"> 3<sup>rd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn432" name="dueOn432" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn432" name="givenOn432" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="OPV432" name="OPV432" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											 
				
							</td>
							<td><input id="batchOPV432" name="batchOPV432" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOPV432" name="addNotesOPV432" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
						
							<td  class="ageAlt"><input type="hidden" id="vaccine433_id" name="vaccine433_id" /><input type="hidden" id="vaccine433" name="vaccine433" value="1430">Influenza</td>
							<td  class="ageAlt textCenter"> 4<sup>th</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn433" name="dueOn433" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn433" name="givenOn433" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="OPV433" name="OPV433" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											   
											  
				
							</td>
							<td><input id="batchOPV433" name="batchOPV433" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOPV433" name="addNotesOPV433" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
						
							<td  class="ageAlt"><input type="hidden" id="vaccine434_id" name="vaccine434_id" /><input type="hidden" id="vaccine434" name="vaccine434" value="1430">Influenza</td>
							<td  class="ageAlt textCenter"> 5<sup>th</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn434" name="dueOn434" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn434" name="givenOn434" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="OPV434" name="OPV434" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
							</td>
							<td><input id="batchOPV434" name="batchOPV434" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOPV434" name="addNotesOPV434" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr>
						
							<td  class="ageAlt"><input type="hidden" id="vaccine435_id" name="vaccine435_id" /><input type="hidden" id="vaccine435" name="vaccine435" value="1430">Influenza</td>
							<td  class="ageAlt textCenter"> 6<sup>th</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn435" name="dueOn435" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn435" name="givenOn435" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="OPV435" name="OPV435" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
							</td>
							<td><input id="batchOPV435" name="batchOPV435" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesOPV435" name="addNotesOPV435" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100" ></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="ageAlt">6-9 Months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine436_id" name="vaccine436_id" /><input type="hidden" id="vaccine436" name="vaccine436" value="1436">Typhoid Conj Vaccine</td>
							<td  class="ageAlt textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn436" name="dueOn436" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenOn436" name="givenOn436" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMR436" name="MMR436" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
										
																			  
				
							</td>
							<td><input id="batchMmr436" name="batchMmr436" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr436" name="addNotesMmr436" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">12 Months</td>
							<td  class="age"><input type="hidden" id="vaccine437_id" name="vaccine437_id" /><input type="hidden" id="vaccine437" name="vaccine437" value="1437">Hepatitis</td>
							<td  class="age textCenter">A1</td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn437" name="dueOn437" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn437" name="givenVOn437" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV437" name="MMRV437" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
										   
										   
											 
				
							</td>
							<td><input id="batchMmr437" name="batchMmr437" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr437" name="addNotesMmr437" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="ageAlt">18-19 Months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine438_id" name="vaccine438_id" /><input type="hidden" id="vaccine438" name="vaccine438" value="1437">Hepatitis</td>
							<td  class="ageAlt textCenter">A2</td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn438" name="dueOn438" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn438" name="givenVOn438" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV438" name="MMRV438" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
										   
										   
											 
				
							</td>
							<td><input id="batchMmr438" name="batchMmr438" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr438" name="addNotesMmr438" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">12-15 Months</td>
							<td  class="age"><input type="hidden" id="vaccine439_id" name="vaccine439_id" /><input type="hidden" id="vaccine439" name="vaccine439" value="1439">PCV Booster</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn439" name="dueOn439" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2"oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn439" name="givenVOn439" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV439" name="MMRV439" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											 
				
							</td>
							<td><input id="batchMmr439" name="batchMmr439" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr439" name="addNotesMmr439" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="ageAlt">15-18 Months</td>
							<td  class="ageAlt"><input type="hidden" id="vaccine440_id" name="vaccine440_id" /><input type="hidden" id="vaccine440" name="vaccine440" value="1440">Varicella</td>
							<td  class="ageAlt textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOnV440" name="dueOnV440" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn440" name="givenVOn440" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)" ></td>
							<td>
							<input id="MMRV440" name="MMRV440" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											  
											  
				
							</td>
							<td><input id="batchMmr440" name="batchMmr440" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr440" name="addNotesMmr440" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">18-20 Months</td>
							<td  class="age"><input type="hidden" id="vaccine441_id" name="vaccine441_id" /><input type="hidden" id="vaccine441" name="vaccine441" value="1440">Varicella</td>
							<td  class="age textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOnV441" name="dueOnV441" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn441" name="givenVOn441" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV441" name="MMRV441" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											 
							</td>
							<td><input id="batchMmr441" name="batchMmr441" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr441" name="addNotesMmr441" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">18 Months</td>
							<td  class="age"><input type="hidden" id="vaccine442_id" name="vaccine442_id" /><input type="hidden" id="vaccine442" name="vaccine442" value="1443">IPV Booster</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn442" name="dueOn442" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn442" name="givenVOn442" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV442" name="MMRV442" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
									   
											 
				
							</td>
							<td><input id="batchMmr442" name="batchMmr442" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr442" name="addNotesMmr442" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="1"  class="age">4-6 Year s</td>
							<td  class="age"><input type="hidden" id="vaccine443_id" name="vaccine443_id" /><input type="hidden" id="vaccine443" name="vaccine443" value="1443">IPV Booster</td>
							<td  class="age textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOnV443" name="dueOnV443" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn443" name="givenVOn443" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV443" name="MMRV443" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')">
									   
											   
				
							</td>
							<td><input id="batchMmr443" name="batchMmr443" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr443" name="addNotesMmr443" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							<td rowspan="3"  class="age">10-12 Years<br>(After 15 YRS <br>3 Doses)</td>
							<td  class="age"><input type="hidden" id="vaccine444_id" name="vaccine444_id" /><input type="hidden" id="vaccine444" name="vaccine444" value="1444">Tdap</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn444" name="dueOn444" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn444" name="givenVOn444" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV444" name="MMRV444" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
									   
											 
				
							</td>
							<td><input id="batchMmr444" name="batchMmr444" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr444" name="addNotesMmr444" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							
							<td  class="age"><input type="hidden" id="vaccine445_id" name="vaccine445_id" /><input type="hidden" id="vaccine445" name="vaccine445" value="1445">Hpv</td>
							<td  class="age textCenter">1<sup>st</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOn445" name="dueOn445" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn445" name="givenVOn445" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV445" name="MMRV445" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
									   
											 
				
							</td>
							<td><input id="batchMmr445" name="batchMmr445" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr445" name="addNotesMmr445" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
						<tr> 
							
							<td  class="age"><input type="hidden" id="vaccine446_id" name="vaccine446_id" /><input type="hidden" id="vaccine446" name="vaccine446" value="1445">Hpv</td>
																				  
							<td  class="age textCenter">2<sup>nd</sup></td>
							<td><input placeholder="DD/MM/YYYY" id="dueOnV446" name="dueOnV446" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td><input placeholder="DD/MM/YYYY" id="givenVOn446" name="givenVOn446" type="text" class="input_field_medium validate[custom[custdate]] text-input datepicker b2" oninput="handleInput(event)"></td>
							<td>
							<input id="MMRV446" name="MMRV446" type="text" onChange="fetchData(this.value,this.id)" class="input_field_medium validate[maxSize[40]]" maxlength="40" onkeypress="return event.keyCode != 13;"onkeyup="this.value=this.value.replace(/[\\']/g, '')" >
									   
											
																						  
				
							</td>
							<td><input id="batchMmr446" name="batchMmr446" type="text" class="input_field_medium validate[maxSize[40]]" maxlength="30" onkeypress="return event.keyCode != 13;" onkeyup="this.value=this.value.replace(/[\\']/g, '')"></td>
							<td><textarea id="addNotesMmr446" name="addNotesMmr446" class="input_field_medium validate[optional]" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength="100"></textarea></td>
								<td></td>
						</tr>
	  
					</tbody>
					
				</table>
				<div class=''>
				<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2Vaccine" id="adbmM2Vaccine" ><lable  id="linkAbha">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
				</div>
				<input type="hidden" name="patient_id" id="patient_id" value="" />
				<input type="hidden" name="tbllength" id="tbllength" value="" />
				<!-- <input type="submit" name="pediatricSave" id="pediatricSave" value="Save"  onClick="set('savePediatricNote');"/>
				<input type="submit" name="printPdf" id="printPdf" value="Print PDF"  onClick="set('immunizationPrint');"/> -->
				<input type="button" name="addPediatricRow" id="addPediatricRow" width="15%" value="AddRow" />
				<%if(epiStat!=null && epiStat!="" && epiStat.equals("open")){%>
				   <input type="submit" name="pediatricSave" id="pediatricSave" value="Save"  />
			<%	}%>
				<input type="submit" name="printPdf" id="printPdf" value="Print PDF"  />
				<input type="hidden" id="patId" name="patId" value="<%=patId%>" />
				<input type="hidden" id="epdId" name="epdId" value="<%=epdId%>" />
				<input type="hidden" id="admissionDateTime" name="admissionDateTime"/>
				<td><input type="hidden" id="phoneNo" name="phoneNo" /></td>
				<input type="hidden" id="dispatch" name="dispatch" />
				<input type="hidden" id="dischargeDateTime" name="dischargeDateTime"/>
				<input type="hidden" name="noteSignOfUser1" id="noteSignOfUser1" />
		        <input type="hidden" name="noteSignOftime1" id="noteSignOftime1" />
				<input type="hidden" id="pediatrictbllnth" name="pediatrictbllnth"/>
				<input type="hidden" id="abhaName" name="abhaName"/>
				<input type="hidden" id="BooleanFlag" name="BooleanFlag" >
			</form>
		</div>	
		
	</body>
</html>