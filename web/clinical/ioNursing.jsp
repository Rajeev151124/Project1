<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PatientIoDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientIoTimingTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import=" java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); 
String ipaddress        =        request.getServerName();//ownIP.getHostAddress();        
          int port                =        request.getLocalPort();%>	
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientIoDetailsTbl" scope="page" />
	<head>
	<style>
           .pointerEvents{
                pointer-events:none !important;
                }#patientBannerTable{
					color:#000;
					background:#f3acac;
				}
		</style>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<script language="javaScript" type="text/javaScript" src="js/timepicker.js"></script>
		<script src="js/XYGraph.js" type="text/javascript"></script>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
			  $('#recFromDate').datepicker({ 
					minDate: new Date,
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			   $('#recToDate').datepicker({ 
					minDate: new Date,
					maxDate: "+1d",
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
		
			   $('#recFromTime').timepicker({
                    showPeriod: true,
                    showLeadingZero: true
                });
			   $('#recToTime').timepicker({
                    showPeriod: true,
                    showLeadingZero: true
                });
		
			});
			
			function MM_openBrWindow(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function GetValueFromChild(patId,patName,epiId){
				document.getElementById('patientId').value=patId;
				document.getElementById('episodeId').value=epiId;
				document.getElementById('patientId').focus();
			}
			
			function viewHistory(){
				var value=document.getElementById('ioId').value;
				targetWin = window.open('changeHistory.jsp?name=NursingIOChart&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			
			function validateIOFields(){
				var pa=document.getElementById("patientId").value;
				if(pa==""){
					alert("Please provide Patient ID and fetch details");
					document.getElementById("patientId").focus();
					return false;
				}
				return true;
			}
			
			function checkRequired(){
				var recdat			=	document.getElementById("recFromDate").value;
				var recFromTime		=	document.getElementById("recFromTime").value;
				var recToTime		=	document.getElementById("recToTime").value;
				/*if( recdat=="" || recFromTime=="" || recToTime==""){
					alert("Enter Above All Fields Data");
					document.getElementById("recInterval").value="";
					return false;
				}if(recdat!=""){
					var cDate = new Date();
					var ffDate = new Date();
					var dateArr = recdat.split("/");
					ffDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(ffDate.getTime() > cDate.getTime()){
						alert("Recording date should not be a future date");
						document.getElementById("recFromDate").value="";
						return false;
					}
				}
				// time checking
				var frmPeriod =  recFromTime.split(" ");
				var toPeriod =  recToTime.split(" ");
				var frmTime	=	frmPeriod[0].split(":");
				var frmHr	=	frmTime[0];
				var frmMin	=	frmTime[1];
				var toTime	=	toPeriod[0].split(":");
				var toHr	=	toTime[0];
				var toMin	=	toTime[1];
				if(frmPeriod[1] == "pm" && toPeriod[1] =="am" ) {
					alert("Recording To Time should be Greater than From Time");
					document.getElementById("recToTime").value	=	"";
					document.getElementById("recInterval").value	=	"";
					return false;
				}
				if(frmPeriod[1] == toPeriod[1]) {
					if(frmPeriod[1] == "am" || frmPeriod[1] == "pm") {
						if(frmHr == 12){
							frmHr =	0;
						}
					}	
					if(toPeriod[1] == "am" || toPeriod[1] == "pm" ) {
						if(toHr == 12){
							toHr =	0;
						}
					}
					if(toHr >= frmHr) {
						if(toHr == frmHr) {
							if(toMin < frmMin){
								alert("Recording To Minute should be Greater than From Minute");
								document.getElementById("recToTime").value	=	"";
								document.getElementById("recInterval").value	=	"";
								return false;
							}						
						}
					} else {
						alert("Recording To Hour should be Greater than From Hour");
						document.getElementById("recToTime").value	=	"";
						document.getElementById("recInterval").value	=	"";
						return false;
					}
				}*/				
				timeValidation(insertForm.recFromTime.value,insertForm.recToTime.value,insertForm.recInterval.value,insertForm.recFromDate.value,insertForm.recToDate.value)
				//return true;
			}
			
			function mandatory(){
				var pa=document.getElementById("patientId").value;
				var ep=document.getElementById("episodeId").value;
				var procedureDate	=	document.getElementById("doctorId").value;
				var fromDate		=	document.getElementById("recFromDate").value;
				var toDate			=	document.getElementById("recToDate").value;
				var recFromTime		=	document.getElementById("recFromTime").value;
				var recToTime		=	document.getElementById("recToTime").value;
				var recInterval		=	document.getElementById("recInterval").value;
				if(pa=="" || pa==0){
					alert("Enter PatientID ");
					document.getElementById("patientId").focus();
					return false;
				} if(ep=="" || ep==0){
					alert("Enter EpisodeID ");
					document.getElementById("episodeId").focus();
					return false;
				} if(procedureDate==""){
					alert("Enter DoctorName ");
					document.getElementById("doctorId").focus();
					return false;
				}  if(fromDate==""){
					alert("Enter Recording From Date ");
					document.getElementById("recFromDate").focus();
					return false;
				} if(toDate==""){
					alert("Enter Recording To Date ");
					document.getElementById("recToDate").focus();
					return false;
				} if(fromDate!=""){
					var cDate = new Date();
					var ffDate = new Date();
					var dateArr = fromDate.split("/");
					ffDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(ffDate.getTime() > cDate.getTime()){
						alert("Recording date should not be a future date");
						document.getElementById("recFromDate").value="";
						return false;
					}
				} if(recFromTime==""){
					alert("Enter From Time ");
					document.getElementById("recFromTime").focus();
					return false;
				} if(recToTime==""){
					alert("Enter To Time ");
					document.getElementById("recToTime").focus();
					return false;
				} if(recInterval==""){
					alert("Select Record Interaval ");
					document.getElementById("recInterval").focus();
					return false;
				}
				// time checking
				var frmPeriod =  recFromTime.split(" ");
				var toPeriod =  recToTime.split(" ");
				var frmTime	=	frmPeriod[0].split(":");
				var frmHr	=	frmTime[0];
				var frmMin	=	frmTime[1];
				var toTime	=	toPeriod[0].split(":");
				var toHr	=	toTime[0];
				var toMin	=	toTime[1];
				if(frmPeriod[1] == "pm" && toPeriod[1] =="am" ) {
					alert("Recording To Time should be Greater than From Time");
					document.getElementById("recToTime").value	=	"";
					document.getElementById("recInterval").value	=	"";
					return false;
				}
				if(frmPeriod[1] == toPeriod[1]) {
					if(frmPeriod[1] == "am" || frmPeriod[1] == "pm") {
						if(frmHr == 12){
							frmHr =	0;
						}
					}	
					if(toPeriod[1] == "am" || toPeriod[1] == "pm" ) {
						if(toHr == 12){
							toHr =	0;
						}
					}
					if(toHr >= frmHr) {
						if(toHr == frmHr) {
							if(toMin < frmMin){
								alert("Recording To Minute should be Greater than From Minute");
								document.getElementById("recToTime").value	=	"";
								document.getElementById("recInterval").value	=	"";
								return false;
							}						
						}
					} else {
						alert("Recording To Hour should be Greater than From Hour");
						document.getElementById("recToTime").value	=	"";
						document.getElementById("recInterval").value	=	"";
						return false;
					}
				}				
				return true;	
			}

			//Function for caliculating Time intervals.i.e by giving From ,To time nd interval this function will caliculate no of intervals 
			function timeValidation(fTime,tTime,recIntr,recdate,recToDate){
				document.getElementById("FromTime").value=fTime;
				document.getElementById("ToTime").value=tTime;
				/*fromtime	=	fTime;
				totime		=	tTime;
				var fhh		=	new Array();
				var thh		=	new Array();
				ftime		=	fromtime.split(" ");
				fhh			=	ftime[0].split(":");
				var fhour	=	fhh[0];
				fhour		=	parseInt(fhour);
				fsecond		=	fhh[1];
				fsecond		=	parseInt(fsecond);
				var frmTime	=	fhour+"."+fsecond;
				var fap=ftime[1];
				if(fap=="am") {
					fap=1;
				} else {
					fap=2;
				}	
				ttime		=	totime.split(" ");
				thh			=	ttime[0].split(":");
				thour		=	thh[0];
				thour		=	parseInt(thour);
				tsecond		=	thh[1];
				tsecond		=	parseInt(tsecond);
				var toTim	=	thour+"."+tsecond;
				var tap		=	ttime[1];
				if(tap=="am") {
					tap=1;
				} else {
					tap=2;
				}	
				if(fap == 1 && tap == 1){
					if(fhour == 12){
						fhour 	= 	0;
					} else {
						fhour=parseInt(fhour);
					}
					if(thour == 12) {
						thour 	= 	0;
					} else {
						thour=parseInt(thour);
					}
				} else if(fap==1 && tap == 2){
					if(fap == 1 && fhour == 12){
						fhour 	= 	0;
					} else {
						fhour=parseInt(fhour);
					}
					if(tap == 2 && thour == 12){
						thour 	= 	12;
					} else {
						thour	=	parseInt(thour)+12;
					}
				} else {
					if(fap == 1 && fhour == 12){
						fhour 	= 	0;
					} else {
						if(fap == 2 && fhour == 12) {
							fhour	=	12;
						} else {
							fhour	=	parseInt(fhour)+12;
						}	
					}
					if(tap == 1 && thour == 12){
						thour 	= 	0;
					} else {
						if(tap == 2 && thour == 12){
							thour 	= 	12;
						} else {
							thour	=	parseInt(thour)+12;
						}	
					}
				}
				var frmTime=fhour+"."+fsecond;			
				var toTim=thour+"."+tsecond;*/
				var url="";
				if(document.getElementById('ioId').value!=''){
					url="showIONursing.do?dispatch=displayUpdateInterval&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&frmTime="+document.getElementById('recFromTime').value+'&toTim='+document.getElementById('recToTime').value+'&recIntr='+recIntr+'&recfromdate='+recdate+'&rectodate='+recToDate+'&ioDId='+document.getElementById('ioId').value;
				}else{
					url="showIONursing.do?dispatch=displayInterval&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&frmTime="+document.getElementById('recFromTime').value+'&toTim='+document.getElementById('recToTime').value+'&recIntr='+recIntr+'&recfromdate='+recdate+'&rectodate='+recToDate;
				}
				window.location.replace(url);
				jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
				} });
			}

			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                  setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.insertForm.dispatch.value=target;
			}
		
			function MM_openBrWindowpatient(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function clearInterval() {
				document.getElementById("recInterval").value	=	"";
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				<%	ArrayList al	=	null;
				if(request.getAttribute("List")!=null){
					al		=	(ArrayList)request.getAttribute("List");
				}if(request.getAttribute("Status") != null) {
					String status 	=	(String) request.getAttribute("Status");  
					if(status=="UP"){
						status=" Update Sucessfully ";
					} else if(status=="SA"){
						status=" Saved Sucessfully ";
					}%>
                       document.getElementById('tab2').click();
					jQuery.blockUI( { 	
						theme:     true, 
						title:    'Nursing IO ', 
						message:  '<%=status%>', 
						timeout:   2000 
                   });
                    
			<%	}if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>
						//console.log("update------------");
						document.getElementById('tab1').click();
						document.getElementById('recFromDate').readOnly=true;
						document.getElementById('recToDate').readOnly=true;
						document.getElementById('recFromTime').readOnly=true;
						document.getElementById('recToTime').readOnly=true;
						$('#recFromDate').datepicker("destroy");
						$('#recToDate').datepicker("destroy");
						$('#recFromTime').timepicker('destroy');
						$('#recToTime').timepicker('destroy');
			<%		}else{%>
						document.getElementById('tab2').click();
			<%		}
				}%>		
				loadValues();
			<% 	if(al!=null){%>
					jQuery.unblockUI();
			<%	}%>
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
			//Function for generationg IOchart Table view and IoChart Graphical view.
			function IOReport(){
				var queryString = "";
				var ww = 0;
	<% 			if (al!=null) { %>
					var ww = <%=al.size()%>
	<% 			} 	%>
				//intake
				var inf_vol=0;
				var feed_vol=0;
				var oth_vol=0;
				var oral_vol=0;
				var blood_vol=0;
				// outtake
				var urine_vol=0;
				var stool_vol=0;
				var vom_vol=0;
				var drn_vol=0;
				var rtasp_vol=0;
				var othOut_vol=0;
				// Other variables
				var grandInputVol	=	0;
				var grandOutputVol = 0;
				var cummVol = 0;
				var input = new Array(ww);
				var output = new Array(ww);
				for(i=1;i<=ww;i++){
					var Inptotvol=0;
					var infvol=document.getElementById('infVol'+i).value;
					if(infvol!=''){
						inf_vol = 	parseInt(infvol);
					} else {
						inf_vol	=	0;
					}
					var feedvol=document.getElementById('feedVol'+i).value;
					if(feedvol!='') {
						feed_vol = parseInt(feedvol);
					} else {
						feed_vol=0;
					}
					var oralvol=document.getElementById('orlVol'+i).value;
					if(oralvol!=''){
						oral_vol = parseInt(oralvol);
					} else {
						oral_vol=0;
					}
					var bloodvol=document.getElementById('bldVol'+i).value;
					if(bloodvol!=''){
						blood_vol = parseInt(bloodvol);
					}else{
						blood_vol=0;
					}
					var othervol=document.getElementById('othersInputVol'+i).value;
					if(othervol!=''){
						oth_vol = parseInt(othervol);
					} else {
						oth_vol=0;
					}
					Inptotvol=inf_vol+feed_vol+oral_vol+blood_vol+oth_vol;//'Inptotvol' Contains the total input
					queryString = queryString + "TI"+i+"="+Inptotvol+"&"; //Appending the 'Inptotvol' to query string that can be accesed in iochart jsps.
					input[i] = Inptotvol;
					<!--For Output-->
					var OuptotVol=0;
					
					var uri_vol=document.getElementById('urineVol'+i).value;
					if(uri_vol!=''){
						urine_vol = parseInt(uri_vol);
					} else {
						urine_vol=0;
					}
					var sto_vol=document.getElementById('stoolsVol'+i).value;
					if(sto_vol!=''){
						stool_vol = parseInt(sto_vol);
					} else {
						stool_vol=0;
					}
					var vomit_vol=document.getElementById('vomitusVol'+i).value;
					if(vomit_vol!=''){
						vom_vol = parseInt(vomit_vol);
					} else {
						vom_vol=0;
					}
					var drnvol=document.getElementById('drnVol'+i).value;
					if(drnvol!=''){
						drn_vol = parseInt(drnvol);
					} else {
						drn_vol=0;
					}
					var rtaspvol=document.getElementById('rtaspVol'+i).value;
					if(rtaspvol!=''){
						rtasp_vol = parseInt(rtaspvol);
					}else{
						rtasp_vol=0;
					}
					var othVol=document.getElementById('othersOutputVol'+i).value;
					if(othVol!=''){
						othOut_vol = parseInt(othVol);
					}else{
						othOut_vol=0;
					}
					OuptotVol=urine_vol+stool_vol+vom_vol+drn_vol+rtasp_vol+othOut_vol;//'Outputvol' Contains the total Output
					queryString = queryString + "TO"+i+"="+OuptotVol+"&";  //Appending the 'Outputvol' to query string that can be accesed in iochart jsps.
					output[i] = OuptotVol;
					grandInputVol = grandInputVol+Inptotvol;
					grandOutputVol	=	grandOutputVol+OuptotVol;
					// Calculations
					var tf		 =	document.getElementById('fromTime'+i).value; 
					queryString  =	queryString + "Time"+i+"="+tf+"&";
					queryString  = queryString + "GTI"+i+"="+grandInputVol+"&";
					queryString  = queryString + "GTO"+i+"="+grandOutputVol+"&";
					cummVol 	 = grandInputVol-grandOutputVol;//'Cumm' contains total cumulative values.
					queryString  = queryString + "CUMM"+i+"="+cummVol+"&";
				}
				queryString = queryString + "i="+ww;
				//alert(queryString);
				var url='iotable.jsp?'+queryString;
				var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
				//MM_openBrWindow('iotable.jsp?'+queryString,'a','width=740,height=600,toolbar=no,location=no,status=no,menubar=no,scrollbars=yes,resizable=yes');
			}
			
			//For Graph
			function IOGraph(){
				var queryString = "";
				var ww = 0;
	<% 			if (al!=null) { %>
					var ww = <%=al.size()%>
	<% 			} 	%>
				//intake
				var inf_vol=0;
				var feed_vol=0;
				var oth_vol=0;
				var oral_vol=0;
				var blood_vol=0;
				var oth_vol=0;
				// outtake
				var urine_vol=0;
				var stool_vol=0;
				var vom_vol=0;
				var drn_vol=0;
				var rtasp_vol=0;
				var othOut_vol=0;
				// Other variables
				var grandInputVol	=	0;
				var grandOutputVol = 0;
				var cummVol = 0;
				var input = new Array(ww);
				var output = new Array(ww);
				for(i=1;i<=ww;i++){
					var Inptotvol=0;
					var infvol=document.getElementById('infVol'+i).value;
					if(infvol!=''){
						inf_vol = 	parseInt(infvol);
					} else {
						inf_vol	=	0;
					}
					var feedvol=document.getElementById('feedVol'+i).value;
					if(feedvol!='') {
						feed_vol = parseInt(feedvol);
					} else {
						feed_vol=0;
					}
					
					var oralvol=document.getElementById('orlVol'+i).value;
					if(oralvol!=''){
						oral_vol = parseInt(oralvol);
					} else {
						oral_vol=0;
					}
					var bloodvol=document.getElementById('bldVol'+i).value;
					if(bloodvol!=''){
						blood_vol = parseInt(bloodvol);
					}else{
						blood_vol=0;
					}
					var othervol=document.getElementById('othersInputVol'+i).value;
					if(othervol!=''){
						oth_vol = parseInt(othervol);
					} else {
						oth_vol=0;
					}
					Inptotvol=inf_vol+feed_vol+oral_vol+blood_vol+oth_vol;//'Inptotvol' Contains the total input
					queryString = queryString + "TI"+i+"="+Inptotvol+"&"; //Appending the 'Inptotvol' to query string that can be accesed in iochart jsps.
					input[i] = Inptotvol;
					<!--For Output-->
					var OuptotVol=0;
					var uri_vol=document.getElementById('urineVol'+i).value;
					if(uri_vol!=''){
						urine_vol = parseInt(uri_vol);
					} else {
						urine_vol=0;
					}
					var sto_vol=document.getElementById('stoolsVol'+i).value;
					if(sto_vol!=''){
						stool_vol = parseInt(sto_vol);
					} else {
						stool_vol=0;
					}
					var vomit_vol=document.getElementById('vomitusVol'+i).value;
					if(vomit_vol!=''){
						vom_vol = parseInt(vomit_vol);
					} else {
						vom_vol=0;
					}
					var drnvol=document.getElementById('drnVol'+i).value;
					if(drnvol!=''){
						drn_vol = parseInt(drnvol);
					} else {
						drn_vol=0;
					}
					var rtaspvol=document.getElementById('rtaspVol'+i).value;
					if(rtaspvol!=''){
						rtasp_vol = parseInt(rtaspvol);
					}else{
						rtasp_vol=0;
					}
					var othVol=document.getElementById('othersOutputVol'+i).value;
					if(othVol!=''){
						othOut_vol = parseInt(othVol);
					}else{
						othOut_vol=0;
					}
					OuptotVol=urine_vol+stool_vol+vom_vol+drn_vol+rtasp_vol+othOut_vol;//'Outputvol' Contains the total Output
					queryString = queryString + "TO"+i+"="+OuptotVol+"&";  //Appending the 'Outputvol' to query string that can be accesed in iochart jsps.
					output[i] = OuptotVol;
					grandInputVol = grandInputVol+Inptotvol;
					grandOutputVol	=	grandOutputVol+OuptotVol;
					// Calculations
					var tf		 =	document.getElementById('fromTime'+i).value; 
					queryString  =	queryString + "Time"+i+"="+tf+"&";
					queryString  = queryString + "GTI"+i+"="+grandInputVol+"&";
					queryString  = queryString + "GTO"+i+"="+grandOutputVol+"&";
					cummVol 	 = grandInputVol-grandOutputVol;//'Cumm' contains total cumulative values.
					queryString  = queryString + "CUMM"+i+"="+cummVol+"&";
				}
				queryString = queryString + "i="+ww;
				//alert(queryString);
				var url='iochart.jsp?'+queryString;
				var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			function loadValues() {
			<%	String userId 					= 	"";
				HttpSession session1			=	request.getSession(false);
				DateFormat timeFormatter		=	new SimpleDateFormat("hh:mm:ss");
				SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
				if(session1.getAttribute("LoginUser")!=null){
					userId 			=	session1.getAttribute("LoginUser").toString(); 
				}	
				String userdesc	=	userId;
				String patName	=	"";
				long diffDays	=	0;
				if(request.getAttribute("nurseio")!=null){
					bean =(PatientIoDetailsTbl)request.getAttribute("nurseio");
					if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getFirstName()!=null){
						patName=bean.getPatientDetailsTbl().getFirstName();
					}if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getLastName()!=null){
						patName=patName+" "+bean.getPatientDetailsTbl().getLastName();
					}
					diffDays=bean.getDiffDays();					
					if(bean.getEpisodeDetailsTbl()!=null) {  %> 
						$("#episodeId").val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>') ;
						document.getElementById("visit").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("episodeId").value					=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		if(bean.getMasterBedTbl()!=null){%>
							document.getElementById("bedNameView").innerHTML			=	'<%=bean.getMasterBedTbl().getBedName()%>';
							$("#bed").val('<%=bean.getMasterBedTbl().getBedId() %>') ;
							document.getElementById("nursingStationView").innerHTML		=	'<%=bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
				<%		}
						if(bean.getPatientDetailsTbl()!=null) {
							String imagePath=	bean.getPatientDetailsTbl().getPatientImagePath();		%>
							document.getElementById("patId").innerHTML		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientId").value				=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patName").innerHTML		=	'<%=patName%>';
				<%			if(bean.getPatientDetailsTbl().getDob() != null) { %>
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()))%>';
				<%			}
							if(bean.getEpisodeDetailsTbl().getGeneratedDate()!= null) { %>
								document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(bean.getEpisodeDetailsTbl().getGeneratedDate())%>';
				<%			}	%>
							document.getElementById("gender").innerHTML			=	'<%=bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%			
							if(bean.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
								document.getElementById("bloodGroup").innerHTML		=	'<%=bean.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
				<%			}if(bean.getPatientDetailsTbl().getPhotoIdCard() != null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(bean.getPatientDetailsTbl().getPhotoIdCard());%>
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%			}else{
								//if(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {
									%>
								if(request1==null){
									photoCard.setAttribute("src", "images/femaleImage.jpeg");
									//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
								}else if(request1==null){
									photoCard.setAttribute("src", "images/maleImage.jpeg");
								}else{
									
								}
				<%				//}
							}
						}if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){%>
							document.getElementById("consdoctor").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';
							$("#doctorId").val('<%=bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()%>') ;
				<%		}if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
							document.getElementById("speciality").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';		
				<%		}
					} if(bean.getPatientDetailsTbl()!=null) {   %> 
						$("#patientId").val('<%=bean.getPatientDetailsTbl().getPatientId()%>') ;
		   <%		} if(bean.getEmpDetailsTblByDoctorId()!=null) {   %> 
						$("#doctorId").val('<%=bean.getEmpDetailsTblByDoctorId().getEmployeeId()%>') ;	
		   <%		} if(bean.getEmpDetailsTblByDoctorId()!=null) {   %> 
						$("#doctorName").val('<%=bean.getEmpDetailsTblByDoctorId().getFirstName()%>') ;	
		   <%		}if(bean.getMasterWardTbl()!=null) {   %> 
						$("#wardId").val('<%=bean.getMasterWardTbl().getWardId()%>') ;	
		   <%		}if(bean.getMasterWardTbl()!=null) {   %> 
						$("#wardName").val('<%=bean.getMasterWardTbl().getWardName()%>') ;	
		   <%		}if(bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#deptId").val('<%=bean.getMasterDepartmentTbl().getDeptId()%>') ;	
		   <%		}if(bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#deptDesc").val('<%=bean.getMasterDepartmentTbl().getDepartmentDesc()%>') ;	
		   <%		}if(bean.getMasterBedTbl() !=null) {   %> 
						$("#bedNumber").val('<%=bean.getMasterBedTbl().getBedId()%>') ;	
		   <%		}if(bean.getMasterBedTbl() !=null) {   %> 
						$("#bedName").val('<%=bean.getMasterBedTbl().getBedName()%>') ;
						$("#bed").val('<%=bean.getMasterBedTbl().getBedId() %>') ;
		   <%		}if(userdesc!=null) {   %> 
						$("#nurseId").val('<%=userdesc%>') ;	
		   <%		}if( bean.getRecordingDate()!=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");		%> 
						$("#recFromDate").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;	
		   <%		}else{%>
						$("#recFromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%		}
					if( bean.getRecordingEndDate()!=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");		%> 
						$("#recToDate").val('<%=sdf1. format ( bean.getRecordingEndDate())%>') ;	
		   <%		}else{%>
						$("#recToDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%		}if( bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#dept").val('<%=bean.getMasterDepartmentTbl().getDeptId() %>') ;	
		   <%		}if( bean.getMasterWardTbl() !=null) {   %> 
						$("#ward").val('<%=bean.getMasterWardTbl().getWardId()  %>') ;	
		   <%		}if( bean.getGeneratedDate() !=null) {   %> 
						$("#createdDate").val('<%=bean.getGeneratedDate() %>') ;	
		   <%		}if( bean.getGeneratedBy() !=null) {   %> 
						$("#createdBy").val('<%=bean.getGeneratedBy()  %>') ;	
		   <%		}if( bean.getGeneratedTime()  !=null) {   %> 
						$("#createdTime").val('<%=timeFormatter.format(bean. getGeneratedTime()) %>') ;	
		   <%		}if( bean.getRecordingInterval()  !=null) {   %> 
						$("select[name='recInterval'] option[value='<%=bean.getRecordingInterval()%>']").attr("selected", true);	
		   <%		}if( bean.getRecordingDate() !=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");	%> 
						$("#recDate1").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;
		   <%		}if( bean.getComments() !=null) {   %> 
						$("#comments").val('<%=bean.getComments() %>') ;	 
		   <%		}if( bean.getFromTime() !=null) {   %> 
						$("#recFromTime").val('<%=bean.getFromTime() %>') ;	 
		   <%		}if( bean.getToTime() !=null) {   %> 
						$("#recToTime").val('<%=bean.getToTime() %>') ;	 
		   <%		}
					if( bean.getIoId() !=null) {   %> 
						$("#ioId").val('<%=bean.getIoId()%>') ;	 
		   <%		}
				}else{%>
					$("#recFromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#recToDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	}%>
					patIOChartSearch();
			} 
			

			var patientIdValues='<%=bean.getPatientDetailsTbl().getPatientId()%>';
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValues+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('photoCard1').style.display='block';
						document.getElementById("photoCard1").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValues+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
			
			
			$("#patIODetails tbody tr").live('click',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				$(patIOChartTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = patIOChartTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("ioId").value	=	aData[0];					
				}
				document.insertForm.dispatch.value	=	'display';
				$('#insertForm').trigger('submit');
			});
			
			var patIOChartTable;
			function patIOChartSearch(){
				var patId=document.getElementById('patientId').value;
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patIOChartTable1 = $("#patIODetails").dataTable();
				patIOChartTable1.fnDestroy();
				patIOChartTable	=	$("#patIODetails").dataTable( {
					"bServerSide": true,
					"sAjaxSource": "ionursing.do?dispatch=searchIONursing&patientId="+patId+"&fromDate="+fromDate+"&toDate="+toDate,
					"bProcessing": true,
					"sPaginationType": "full_numbers",
					"bJQueryUI": true,
					"aoColumns": [	{  "sName": "id" ,"bSortable": false},
									{ "sName": "episode_id" ,"bSortable": false},
									{ "sName": "nursing_station","bSortable": false },
									{ "sName": "from_date" ,"bSortable": false},
									{ "sName": "to_date","bSortable": false },
									{ "sName": "from_time","bSortable": false},
									{ "sName": "To_Time" ,"bSortable": false},
									{ "sName": "order_by" ,"bSortable": false},
									{ "sName": "userName" ,"bSortable": false}
								 ]	
				});
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>I/O Chart</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="ionursing.do"  method="post">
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
											<td width="20%" rowspan="5" align="right"><div id="photoCard1"  ><img id="photoCard" width="80" height="80"></div></td>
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
											<td>:&nbsp;&nbsp;<strong><label id="consdoctor" value=""></label></strong></td>
											<td>Admitting Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Date of Admission</td>
											<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td>Nursing Station</td>
											<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong></td>
											<td>Bed</td>
											<td>:&nbsp;&nbsp;<strong><label id="bedNameView" value=""></label></strong></td>
											<!--<td><input type="button" name="extraNotes" id="extraNotes"/></td> -->
										</tr>
									</table>
								</div>
								<!--<div id="patientbannerRight" class="patientbannerRight"></div>-->
							</td>
						</tr>
					</table>
					<div class="webfx-main-body">
							<!-- begin tab pane -->
						<div class="tab-pane" id="article-tab">
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF CHEIF COMPLAINTS  -->
							
							<div class="tab-page" id="search-page" >
								<h2 id="tab2" class="tab">Search IO Chart</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "search-page" ) );
								</script>
								<div id="container">
									<div id="demo_jui">
										<table>
											<tr>
												<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
												<td><input type="button" id="searchMarByDate" name="searchMarByDate" value="Search" onClick='patIOChartSearch()'   /></td>
											</tr>
										</table>
										<table id="patIODetails" class="display" width="100%">
											<thead>
												<tr>
													<th>IO Id</th>
													<th>Encounter Id</th>
													<th>Nursing Station</th>
													<th>From Date</th>
													<th>To Date</th>
													<th>From Time</th>
													<th>To Time</th>
													<th>Attending Doctor</th>
													<th>User Name</th>
												</tr>
											</thead>
											<tbody> </tbody>
										</table>
									</div>
								</div>
							</div>
							<div class="tab-page" id="create-page" >
								<h2 id="tab1" class="tab">Create IO Chart</h2>
						<!--  --><script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "create-page" ) );
								</script>
								<table width="100%" border="0">
									<input type="hidden" id="ioId" name="ioId" />
									<input type="hidden" id="dept" name="dept" />
									<input type="hidden" id="doctorId" name="doctorId" />
									<input type="hidden" id="deptId" name="deptId" />
									<input type="hidden" id="ward" name="ward"  readonly="readonly"/>
									<input type="hidden" id="bed" name="bed" />
									<input type="hidden" id="patientId" name="patientId"  />
									<input type="hidden"  id="episodeId" name="episodeId"  />
									<tr align="left" >
										<td colspan="2"><fieldset class="step"><legend>Time Frame</legend></fieldset></td>
									</tr>
									<tr>
									  <td  width="25%" align=right>Recording Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
									  <td>
										<input type="text"  id="recFromDate"  name="recFromDate" readonly size="10" />
										<input type="text"  id="recToDate"  name="recToDate" size="10" readonly/>
									  </td>
									</tr>
									<tr>
										<input type="hidden" id="processName" name="processName"  value="IO Nursing List"/>
										<td colspan="2" align=left><fieldset class="step"><legend>Duration</legend></fieldset></td>
									</tr>
									<TR>
										<TD align=right>Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</TD>
										<TD>
										<input type="text"  id="recFromTime" size=8  maxlength=8  name="recFromTime" readonly="readonly" class="input_field_small validate[required]"/> 
										<input type="text"  id="recToTime" size=8 maxlength=8   name="recToTime" readonly="readonly" class="input_field_small validate[required]"/> 
									</TR>	
									<tr>
										<td  width="25%" align=right>Recording Interval<span class="mandatory">*</span><span class="mandatory"></span></td>
										<td>
											<select id="recInterval" name="recInterval" onchange="checkRequired();" class="input_field_sdropdown validate[required]"> 
												<option value="">Select</option>
												  <option value="15">15</option>
												  <option value="30">30</option>
												  <option value="45">45</option>
												  <option value="60">60</option>
												  <option value="75">75</option>
												  <option value="90">90</option>
												  <option value="105">105</option>
												  <option value="120">120</option>
												  <option value="stat">STAT</option>
											</select>
										</td>
									</tr>
									<tr>
										<td colspan="2">
											<div  style="width:1197; height:250px;  overflow:scroll; border:1px solid">
												<table width="100%" border=1 name="iotable" id="iotable">
													<tr align="left" class="hder">
														<th height="20" colspan="7" align="center">Intake</th>
														<th height="20" colspan="8" align="center">Output</th>
													</tr>
													<tr class="hder">
														<td><b>Time</b></td>
														<td><b>Infusion</b></td>
														<td><b>Enteral Feed</b></td>
														<td><b>Oral Intake</b></p></td>
														<td><b>Blood Products</b></td>
														<td><b>Others</b></td>
														<td><b>Remarks</b></td>
														<td width=1 border=1></td>
														<td><b>Urine</b></td>
														<td><b>Stools</b></td>
														<td><b>Vomitus</b></td>
														<td><b>Drains</b></td>
														<td><b>	Aspirate</b> </td>
														<td><b>Others</b></td>
														<td><b>Remarks</b></td>
														<input type="hidden" name="count" id="count" value="<%=bean.getCount()%>"/>
													</tr>
													<script>
														function validatePreviousRow(val,id){
															var flag=true;
															if(val!=1){
																var it=parseInt(val)-1;
																var infusion=document.getElementById('infusion'+it).value;//$('infusion'+it).val();
																var infVol=document.getElementById('infVol'+it).value;//$('infVol'+it).val();
																var feed=document.getElementById('feed'+it).value;//$('feed'+it).val();
																var feedVol=document.getElementById('feedVol'+it).value;//$('feedVol'+it).val();
																var oralIntake=document.getElementById('oralIntake'+it).value;//$('oralIntake'+it).val();
																var orlVol=document.getElementById('orlVol'+it).value;//$('orlVol'+it).val();
																var bloodProd=document.getElementById('bloodProd'+it).value;//$('bloodProd'+it).val();
																var bldVol=document.getElementById('bldVol'+it).value;//$('bldVol'+it).val();
																var othersInput=document.getElementById('othersInput'+it).value;//$('othersInput'+it).val();
																var othersVolume=document.getElementById('othersInputVol'+it).value;//$('othersVol'+it).val();
																var inputText=document.getElementById('inputText'+it).value;
																var urine=document.getElementById('urine'+it).value;//$('urine'+it).val();
																var urineVol=document.getElementById('urineVol'+it).value;//$('urineVol'+it).val();
																var stools=document.getElementById('stools'+it).value;//$('stools'+it).val();
																var stoolsVol=document.getElementById('stoolsVol'+it).value;//$('stoolsVol'+it).val();
																var drain=document.getElementById('drain'+it).value;//$('drain'+it).val();
																var drnVol=document.getElementById('drnVol'+it).value;//$('drnVol'+it).val();
																var rtAspirate=document.getElementById('rtAspirate'+it).value;//$('rtAspirate'+it).val();
																var rtaspVol=document.getElementById('rtaspVol'+it).value;
																var othersOutput=document.getElementById('othersOutput'+it).value;
																var othersOutputVol=document.getElementById('othersOutputVol'+it).value;//$('othersOutputVol'+it).val();
																var outputText=document.getElementById('outputText'+it).value;
																/*console.log("infusion----"+infusion);
																console.log("infVol----"+infVol);
																console.log("feed----"+feed);
																console.log("feedVol----"+feedVol);
																console.log("oralIntake----"+oralIntake);
																console.log("orlVol----"+orlVol);
																console.log("bloodProd----"+bloodProd);
																console.log("bldVol----"+bldVol);
																console.log("othersInput----"+othersInput);
																console.log("othersVol----"+othersVolume);
																console.log("inputText----"+inputText);
																console.log("urine----"+urine);
																console.log("urineVol----"+urineVol);
																console.log("stools----"+stools);
																console.log("stoolsVol----"+stoolsVol);
																console.log("drain----"+drain);
																console.log("drnVol----"+drnVol);
																console.log("rtAspirate----"+rtAspirate);
																console.log("rtaspVol----"+rtaspVol);
																console.log("othersOutput----"+othersOutput);
																console.log("othersOutputVol----"+othersOutputVol);
																console.log("outputText----"+outputText);*/
																if(infusion=="" && infVol=="" && feed=="" && feedVol=="" && oralIntake=="" && orlVol=="" && bloodProd=="" && bldVol=="" && othersInput=="" && othersVolume=="" && inputText=="" &&
																	urine=="" && urineVol=="" && stools=="" && stoolsVol=="" && drain=="" && drnVol=="" && rtAspirate=="" && rtaspVol=="" && othersOutput=="" && othersOutputVol=="" && outputText==""){
																	alert(" please fill atleast one value in above row(s)");
																	document.getElementById(id).value='';
																}
															}
														}
													  function restartPage() {
														   event.preventDefault();
															window.location.reload();
														}
document.addEventListener('DOMContentLoaded', function() {
    function restrictSpecialCharacters(element) {
        console.log("Function called"); // Debugging line
        const allowedCharacters = /^[a-zA-Z0-9\s]*$/;
        
        // Remove invalid characters
        if (!allowedCharacters.test(element.value)) {
            element.value = element.value.replace(/[^a-zA-Z0-9\s]/g, '');
        }
    }

    // Attach event listener manually
    document.querySelectorAll('textarea[id^="outputText"]').forEach(textarea => {
        textarea.addEventListener('input', function() {
            restrictSpecialCharacters(this);
        });
    });
});
													</script>
							<%  					if(al!=null){ %>
														<input type="hidden" name="count1" id="count1" value="<%=al.size()%>"/>
							<%						}		 
													String disabled="";;
													if(al!=null){
														int count=al.size();
														int k=1; 
														for(int j=0;j<al.size();j++)	{   
															PatientIoTimingTbl iovo =(PatientIoTimingTbl)al.get(j);
															String lineId="";
															String infusionDesc="";
															String infusionVol="";
															String feedDesc="";
															String feedVol="";
															String oralIntakeDesc="";
															String oralIntakeVol="";
															String bloodprodDesc="";
															String bloodProdVol="";
															String othersInputDesc="";
															String othersInputVol="";
															String inputTextDesc="";
															String urineDesc="";
															String urineVol="";
															String looseStoolDesc="";
															String looseStoolVol="";
															String vomitusDesc="";
															String vomitusVol="";
															String drainDesc="";
															String drainVol="";
															String aspirateDesc="";
															String aspirateVol="";
															String othersOutputDesc="";
															String othersOutputVol="";
															String othersTextDesc="";
															String read="";
															String readOnly="";
															
															if(diffDays>0){
																readOnly="readonly";
																disabled="disabled";
															}
															if(iovo.getId()!=null){
																lineId=iovo.getId().toString();
															}
															if(iovo.getInfusion()!=null){
																infusionDesc=iovo.getInfusion().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getInflusionVolume()!=null){
																infusionVol = iovo.getInflusionVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getEnteralFeeds()!=null){
																feedDesc=iovo.getEnteralFeeds().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getFeedVolume()!=null){
																feedVol=iovo.getFeedVolume().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOralIntake()!=null){
																oralIntakeDesc=iovo.getOralIntake().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOralIntakeVolume()!=null){
																oralIntakeVol=iovo.getOralIntakeVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getBloodProducts()!=null){
																bloodprodDesc=iovo.getBloodProducts().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getBloodProductsVolume()!=null){
																bloodProdVol=iovo.getBloodProductsVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOthersIntakes()!=null){
																othersInputDesc=iovo.getOthersIntakes().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOthersIntakesVolume()!=null){
																othersInputVol=iovo.getOthersIntakesVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getInputRemarks()!=null){
																inputTextDesc=iovo.getInputRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getUrineOutput()!=null){
																urineDesc=iovo.getUrineOutput().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getUrineOutputVolume()!=null){
																urineVol=iovo.getUrineOutputVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getLooseStools()!=null){
																looseStoolDesc=iovo.getLooseStools().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getLooseStoolsVolume()!=null){
																looseStoolVol=iovo.getLooseStoolsVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getVomits()!=null){
																vomitusDesc=iovo.getVomits().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getVomitsVolume()!=null){
																vomitusVol=iovo.getVomitsVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getDrains()!=null){
																drainDesc=iovo.getDrains().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getDrainsVolume()!=null){
																drainVol=iovo.getDrainsVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getAspirate()!=null){
																aspirateDesc=iovo.getAspirate().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getRtAspirateVolume()!=null){
																aspirateVol=iovo.getRtAspirateVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOthersOutputs()!=null){
																othersOutputDesc=iovo.getOthersOutputs().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOthersOutputsVolume()!=null){
																othersOutputVol=iovo.getOthersOutputsVolume().toString().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}if(iovo.getOutputRemarks()!=null){
																othersTextDesc=iovo.getOutputRemarks().replaceAll("[\r]", "") .replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">") .replaceAll("\"", "").replaceAll("\'", "");
															}
															if((iovo.getInfusion()!=null && !iovo.getInfusion().equalsIgnoreCase("")) || 
																(iovo.getInflusionVolume()!=null) || 
																(iovo.getEnteralFeeds()!=null && !iovo.getEnteralFeeds().equalsIgnoreCase(""))  || 
																(iovo.getFeedVolume()!=null ) ||
																(iovo.getOralIntake()!=null && !iovo.getOralIntake().equalsIgnoreCase(""))|| 
																(iovo.getOralIntakeVolume()!=null)|| 
																(iovo.getBloodProducts()!=null  && !iovo.getBloodProducts().equalsIgnoreCase(""))|| 
																(iovo.getBloodProductsVolume()!=null)|| 
																(iovo.getOthersIntakes()!=null && !iovo.getOthersIntakes().equalsIgnoreCase(""))|| 
																(iovo.getOthersIntakesVolume()!=null ) || 
																(iovo.getInputRemarks()!=null &&  !iovo.getInputRemarks().equalsIgnoreCase("")) || 
																(iovo.getUrineOutput()!=null  && !iovo.getUrineOutput().equalsIgnoreCase(""))||
																(iovo.getUrineOutputVolume()!=null ) || 
																(iovo.getLooseStools()!=null && !iovo.getLooseStools().equalsIgnoreCase(""))|| 
																(iovo.getLooseStoolsVolume()!=null ) || 
																(iovo.getVomits()!=null && !iovo.getVomits().equalsIgnoreCase("")) || 
																(iovo.getVomitsVolume()!=null ) || 
																(iovo.getDrains()!=null && !iovo.getDrains().equalsIgnoreCase("")) || 
																(iovo.getDrainsVolume()!=null )|| 
																(iovo.getAspirate()!=null && !iovo.getAspirate().equalsIgnoreCase("")) || 
																(iovo.getRtAspirateVolume()!=null ) || 
																(iovo.getOthersOutputs()!=null && !iovo.getOthersOutputs().equalsIgnoreCase("")) || 
																(iovo.getOthersOutputsVolume()!=null ) || 
																(iovo.getOutputRemarks()!=null && !iovo.getOutputRemarks().equalsIgnoreCase(""))){
																//System.out.println("hi---");	
																read="readOnly";
															}
															%>
															<tr>
																<input type="hidden" name="lineId<%=k%>" id="lineId<%=k%>" value="<%=lineId%>">
																<td><%=iovo.getIoTakenTime() %> <input type="hidden" name="fromTime<%=k%>" id="fromTime<%=k%>" value="<%=iovo.getIoTakenTime() %>"></td>
																<TD><input type="text" <%=readOnly%> id="infusion<%=k%>" name="infusion<%=k%>" value="<%=infusionDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="infVol<%=k%>" name="infVol<%=k%>" value="<%=infusionVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="feed<%=k%>" name="feed<%=k%>" value="<%=feedDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="feedVol<%=k%>" name="feedVol<%=k%>" value="<%=feedVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																
																<TD><input type="text" <%=readOnly%> id="oralIntake<%=k%>" name="oralIntake<%=k%>" value="<%=oralIntakeDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="orlVol<%=k%>" name="orlVol<%=k%>" size="4"  value="<%=oralIntakeVol%>" <%=read%>  class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="bloodProd<%=k%>" name="bloodProd<%=k%>" value="<%=bloodprodDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);" />
																	<input type="text" <%=readOnly%> id="bldVol<%=k%>" name="bldVol<%=k%>" value="<%=bloodProdVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="othersInput<%=k%>" name="othersInput<%=k%>" value="<%=othersInputDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);" />
																	<input type="text" <%=readOnly%> id="othersInputVol<%=k%>" name="othersInputVol<%=k%>" value="<%=othersInputVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<td><textarea <%=readOnly%>  name="inputText<%=k%>" id="inputText<%=k%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"><%=inputTextDesc%></textarea></td>
																<td width=1 border=1></td>
																<TD><input type="text" <%=readOnly%> id="urine<%=k%>" name="urine<%=k%>" value="<%=urineDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="urineVol<%=k%>" name="urineVol<%=k%>" value="<%=urineVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);" />
																</TD>
																<TD><input type="text" <%=readOnly%> id="stools<%=k%>" name="stools<%=k%>"  value="<%=looseStoolDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="stoolsVol<%=k%>" name="stoolsVol<%=k%>" value="<%=looseStoolVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="vomitus<%=k%>" name="vomitus<%=k%>" value="<%=vomitusDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																	<input type="text" <%=readOnly%> id="vomitusVol<%=k%>" name="vomitusVol<%=k%>" value="<%=vomitusVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="drain<%=k%>" name="drain<%=k%>" value="<%=drainDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);"/>
																<input type="text" <%=readOnly%> id="drnVol<%=k%>" name="drnVol<%=k%>" value="<%=drainVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="rtAspirate<%=k%>" name="rtAspirate<%=k%>" value="<%=aspirateDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);" />
																	<input type="text" <%=readOnly%> id="rtaspVol<%=k%>" name="rtaspVol<%=k%>" value="<%=aspirateVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>
																<TD><input type="text" <%=readOnly%> id="othersOutput<%=k%>" name="othersOutput<%=k%>"  value="<%=othersOutputDesc%>" <%=read%>  onblur="validatePreviousRow(<%=k%>,this.id);" />
																	<input type="text" <%=readOnly%> id="othersOutputVol<%=k%>" name="othersOutputVol<%=k%>" value="<%=othersOutputVol%>" <%=read%>  size="4" class="input_field_small validate[optional,custom[integer],maxSize[4]]" onblur="validatePreviousRow(<%=k%>,this.id);"/>
																</TD>	
																<td><textarea <%=readOnly%> name="outputText<%=k%>" id="outputText<%=k%>" <%=read%>   onblur="validatePreviousRow(<%=k%>,this.id);" oninput="restrictSpecialCharacters(this);"> <%=othersTextDesc%> </textarea></td>
															</tr>
											<% 				k++;
														}
													}	%>
												</table>
											</div>
										</td>
									</tr>
									<tr>
										<td colspan="2">
											<table width=100% >
												<TR>
													<th height="27" align="left"><input name="report" type="button" value="I/O Chart (Table View)" onclick="IOReport();">
														<input name="graph" type="button" value="I/O Chart (Graphical View)" onClick="IOGraph();"></th>
													<TH class="tblFooters" align="right">
										<%				if(request.getParameter("encounterStat")==null || request.getParameter("encounterStat").equals("")){
															if(request.getAttribute("buttonText")!=null){	
																if(request.getAttribute("buttonText").equals("update")){ %>
																	<input name="update" type="submit" <%=disabled%> value="Save" id="update" class="addPointerEvents"  onclick="set('update');"/>
																	<!--<input type="button" value="View History" onClick="viewHistory()"> -->
											<%					}
															}else{ %>
																<INPUT name="add" type="submit" id="add" class="addPointerEvents" value="Save" onclick="set('save');">					
											<% 				}
														}%>
								<input type="submit" name="restart" id="restart" value="Reset" onclick="restartPage()" />
													</TH>
													<input type="hidden" name="dispatch" id="dispatch"/>
													<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
													<input type="hidden" name="createdDate" id="createdDate"/>
													<input type="hidden" name="createdBy" id="createdBy"/>
													<input type="hidden" name="createdTime" id="createdTime"/>
													<input type="hidden" name="nursingID" id="nursingID"/>
													<input type="hidden" name="FromTime" id="FromTime"/>
													<input type="hidden" name="ToTime" id="ToTime"/>
												</TR>
											</table>
										</td>
									</tr>
								</table>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</body>