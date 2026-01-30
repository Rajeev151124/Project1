<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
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
<% Utility util = Utility.getInstance(); %>	
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientIoDetailsTbl" scope="page" />
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.PatientIoTimingTbl" scope="page" />
<%	ArrayList al	=	null;
	ArrayList arl	=	null;
	ArrayList list1	=	null;
	String s[]		=	new String[0];			  	   
	if(request.getAttribute("List")!=null){
		al		=	(ArrayList)request.getAttribute("List");
	} if(request.getAttribute("List2")!=null){
		arl			=	(ArrayList)request.getAttribute("List2");
	} if(request.getAttribute("list1")!=null){
		list1		=	(ArrayList)request.getAttribute("list1");
		s			=	new String[list1.size()];
		Iterator it	=	list1.iterator();
		int next	=	0;
		while(it.hasNext()){
			String time	=	(String)it.next();
			s[next]		=	time;
			next++;
		}
	}	%>
	<head>
		<script src="js/aw.js" type="text/javascript"></script>
		<script language="javaScript" type="text/javaScript" src="js/timepicker.js"></script>
		<script src="js/XYGraph.js" type="text/javascript"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
			  $('#recDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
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
				var pa=document.getElementById("patientId").value;
				var ep=document.getElementById("episodeId").value;
				var doc	=	document.getElementById("doctorId").value;
				var dept			=	document.getElementById("deptId").value;
				var recdat			=	document.getElementById("recDate").value;
				var timepicker1		=	document.getElementById("timepicker1").value;
				var timepicker2		=	document.getElementById("timepicker2").value;
				if(pa=="" || ep=="" || doc=="" || dept=="" || recdat=="" || timepicker1=="" || timepicker2==""){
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
						document.getElementById("recDate").value="";
						return false;
					}
				}
				// time checking
				var frmPeriod =  timepicker1.split(" ");
				var toPeriod =  timepicker2.split(" ");
				var frmTime	=	frmPeriod[0].split(":");
				var frmHr	=	frmTime[0];
				var frmMin	=	frmTime[1];
				var toTime	=	toPeriod[0].split(":");
				var toHr	=	toTime[0];
				var toMin	=	toTime[1];
				if(frmPeriod[1] == "pm" && toPeriod[1] =="am" ) {
					alert("Recording To Time should be Greater than From Time");
					document.getElementById("timepicker2").value	=	"";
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
								document.getElementById("timepicker2").value	=	"";
								document.getElementById("recInterval").value	=	"";
								return false;
							}						
						}
					} else {
						alert("Recording To Hour should be Greater than From Hour");
						document.getElementById("timepicker2").value	=	"";
						document.getElementById("recInterval").value	=	"";
						return false;
					}
				}				
				timeValidation(insertForm.timepicker1.value,insertForm.timepicker2.value,insertForm.recInterval.value,insertForm.patientId.value,insertForm.episodeId.value,insertForm.nurseId.value,insertForm.doctorId.value,insertForm.deptId.value,insertForm.wardId.value,insertForm.bedNumber.value,insertForm.recDate.value,insertForm.dept.value,insertForm.ward.value,insertForm.count.value,insertForm.bed.value,insertForm.doctor.value)
				return true;
			}
			
			function mandatory(){
				var pa=document.getElementById("patientId").value;
				var ep=document.getElementById("episodeId").value;
				var procedureDate	=	document.getElementById("doctorId").value;
				var status			=	document.getElementById("deptId").value;
				var Date1			=	document.getElementById("recDate").value;
				var timepicker1		=	document.getElementById("timepicker1").value;
				var timepicker2		=	document.getElementById("timepicker2").value;
				var recInterval		=	document.getElementById("recInterval").value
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
				} if(status==""){
					alert("Enter Department ");
					document.getElementById("deptId").focus();
					return false;
				} if(Date1==""){
					alert("Enter Recording Date ");
					document.getElementById("recDate").focus();
					return false;
				} if(Date1!=""){
					var cDate = new Date();
					var ffDate = new Date();
					var dateArr = Date1.split("/");
					ffDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(ffDate.getTime() > cDate.getTime()){
						alert("Recording date should not be a future date");
						document.getElementById("recDate").value="";
						return false;
					}
				} if(timepicker1==""){
					alert("Enter From Time ");
					document.getElementById("timepicker1").focus();
					return false;
				} if(timepicker2==""){
					alert("Enter To Time ");
					document.getElementById("timepicker2").focus();
					return false;
				} if(recInterval==""){
					alert("Select Record Interaval ");
					document.getElementById("recInterval").focus();
					return false;
				}
				// time checking
				var frmPeriod =  timepicker1.split(" ");
				var toPeriod =  timepicker2.split(" ");
				var frmTime	=	frmPeriod[0].split(":");
				var frmHr	=	frmTime[0];
				var frmMin	=	frmTime[1];
				var toTime	=	toPeriod[0].split(":");
				var toHr	=	toTime[0];
				var toMin	=	toTime[1];
				if(frmPeriod[1] == "pm" && toPeriod[1] =="am" ) {
					alert("Recording To Time should be Greater than From Time");
					document.getElementById("timepicker2").value	=	"";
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
								document.getElementById("timepicker2").value	=	"";
								document.getElementById("recInterval").value	=	"";
								return false;
							}						
						}
					} else {
						alert("Recording To Hour should be Greater than From Hour");
						document.getElementById("timepicker2").value	=	"";
						document.getElementById("recInterval").value	=	"";
						return false;
					}
				}				
				return true;	
			}

			//Function for caliculating Time intervals.i.e by giving From ,To time nd interval this function will caliculate no of intervals 
			function timeValidation(fTime,tTime,recIntr,patid,epid,nursid,conid,deptid,wardid,bedno,recdate,dept,ward,count,bed,doctor){
				document.getElementById("FromTime").value=fTime;
				document.getElementById("ToTime").value=tTime;
				fromtime	=	fTime;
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
				var toTim=thour+"."+tsecond;
				var url="creatio.do?dispatch=displayInterval&frmTime="+frmTime+'&toTim='+toTim+'&recIntr='+recIntr+'&patid='+patid+'&epid='+epid+'&nursid='+nursid+'&conid='+conid+'&deptid='+deptid+'&wardid='+wardid+'&bedno='+bedno+'&recdate='+recdate+'&dept='+dept+'&ward='+ward+'&count='+count+'&bed='+bed+'&doctor='+doctor +'&FromTime123='+fromtime+'&ToTime123='+totime ;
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
				document.insertForm.dispatch.value=target;
			}
		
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
				var main_vol=0;
				var oral_vol=0;
				var blood_vol=0;
				// outtake
				var drn_vol=0;
				var rtasp_vol=0;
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
					var mainvol=document.getElementById('mantVol'+i).value;
					if(mainvol!=''){
						main_vol = parseInt(mainvol);
					} else {
						main_vol=0;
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
					Inptotvol=inf_vol+feed_vol+main_vol+oral_vol+blood_vol;//'Inptotvol' Contains the total input
					queryString = queryString + "TI"+i+"="+Inptotvol+"&"; //Appending the 'Inptotvol' to query string that can be accesed in iochart jsps.
					input[i] = Inptotvol;
					<!--For Output-->
					var OuptotVol=0;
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
					OuptotVol=drn_vol+rtasp_vol;//'Outputvol' Contains the total Output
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
				MM_openBrWindow('iotable.jsp?'+queryString,'a','width=740,height=600,toolbar=no,location=no,status=no,menubar=no,scrollbars=yes,resizable=yes');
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
				var main_vol=0;
				var oral_vol=0;
				var blood_vol=0;
				// outtake
				var drn_vol=0;
				var rtasp_vol=0;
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
					var mainvol=document.getElementById('mantVol'+i).value;
					if(mainvol!=''){
						main_vol = parseInt(mainvol);
					} else {
						main_vol=0;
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
					Inptotvol=inf_vol+feed_vol+main_vol+oral_vol+blood_vol;//'Inptotvol' Contains the total input
					queryString = queryString + "TI"+i+"="+Inptotvol+"&"; //Appending the 'Inptotvol' to query string that can be accesed in iochart jsps.
					input[i] = Inptotvol;
					<!--For Output-->
					var OuptotVol=0;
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
					OuptotVol=drn_vol+rtasp_vol;//'Outputvol' Contains the total Output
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
				MM_openBrWindow('iochart.jsp?'+queryString,'b','width=900,height=500');
			}
			
			function MM_openBrWindowpatient(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function clearInterval() {
				document.getElementById("recInterval").value	=	"";
			}
			
			window.onload = function() {
			<%  if(request.getAttribute("Status") != null) {
					String status 	=	(String) request.getAttribute("Status");  
					if(status=="UP"){
						status=" Update Sucessfully ";
					} else if(status=="SA"){
						status=" Saved Sucessfully ";
					}%>
					jQuery.blockUI( { 	
						theme:     true, 
						title:    'Nursing IO ', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} %>
				loadValues();
			<% 	if(al!=null){%>
					jQuery.unblockUI();
			<%	}	%>
			}
			
			function loadValues() {
			<%	if(request.getAttribute("nurseio")!=null){
					bean =(PatientIoDetailsTbl)request.getAttribute("nurseio");
				}	
				String userId 					= 	"";
				HttpSession session1			=	request.getSession(false);
				DateFormat timeFormatter		=	new SimpleDateFormat("hh:mm:ss");
				if(session1.getAttribute("LoginUser")!=null)
					userId 			=	session1.getAttribute("LoginUser").toString(); 
					String userdesc	=	userId;  
					if(bean.getEpisodeDetailsTbl()!=null) {  %> 
						$("#episodeId").val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>') ;	
		   <%		} if(bean.getPatientDetailsTbl()!=null) {   %> 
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
		   <%		}if(userdesc!=null) {   %> 
						$("#nurseId").val('<%=userdesc%>') ;	
		   <%		}if( bean.getRecordingDate()!=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");		%> 
						$("#recDate").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;	
		   <%		}if( bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#dept").val('<%=bean.getMasterDepartmentTbl().getDeptId() %>') ;	
		   <%		}if( bean.getMasterWardTbl() !=null) {   %> 
						$("#ward").val('<%=bean.getMasterWardTbl().getWardId()  %>') ;	
		   <%		}if( bean.getMasterBedTbl() !=null) {   %> 
						$("#bed").val('<%=bean.getMasterBedTbl().getBedId() %>') ;	
		   <%		}if( bean.getEmpDetailsTblByDoctorId() !=null) {   %> 
						$("#doctor").val('<%=bean.getEmpDetailsTblByDoctorId().getEmployeeId()  %>') ;	
		   <%		}if( bean.getGeneratedDate() !=null) {   %> 
						$("#createdDate").val('<%=bean.getGeneratedDate() %>') ;	
		   <%		}if( bean.getGeneratedBy() !=null) {   %> 
						$("#createdBy").val('<%=bean.getGeneratedBy()  %>') ;	
		   <%		}if( bean.getGeneratedTime()  !=null) {   %> 
						$("#createdTime").val('<%=timeFormatter.format(bean. getGeneratedTime()) %>') ;	
		   <%		}if( bean.getRecordingInterval()  !=null) {   %> 
						$("#interval").val('<%=bean.getRecordingInterval() %>') ;	 
		   <%		}if( bean.getIoId() !=null) {   %> 
						$("#nursingID").val('<%=bean.getIoId() %>') ;	  
		   <%		}if( bean.getRecordingDate() !=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");	%> 
						$("#recDate1").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;
		   <%		}if( bean.getComments() !=null) {   %> 
						$("#comments").val('<%=bean.getComments() %>') ;	 
		   <%		}if( bean.getFromTime() !=null) {   %> 
						$("#timepicker1").val('<%=bean.getFromTime() %>') ;	 
		   <%		}if( bean.getToTime() !=null) {   %> 
						$("#timepicker2").val('<%=bean.getToTime() %>') ;	 
		   <%		}   %>
			} 
			
			function displayStatusMessage(status,id) {
				if(status=="UP"){
					alert(" Update Sucessfully "+id);
				} if(status=="SA"){
					alert(" Save Successfully  "+id);
				} if(status=="NO"){
					alert("No Record Found ");
				} if(status=="NoBed"){
					alert("No Bed Details");
				} if(status=="NotOpen"){
					alert("Episode Not Open");
				} if(status=="Exist"){
					alert("Record Already Exist");
				}
			}
	
			function displayStatus(){
			<%	if(request.getAttribute("Status")!=null){
					String status =	(String)request.getAttribute("Status");
					String id 	  =	(String)request.getAttribute("ID");	%>		
					displayStatusMessage('<%=status%>','<%=id%>')
		 <% 	}   %>
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
	
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>I/O Chart</h3>    
				</div>
	<%			ArrayList bannerlist = null;
				if(request.getAttribute("Banner")!=null){
					String str = request.getAttribute("Banner").toString();
					javax.servlet.http.HttpSession sess = request.getSession(false);
					if(sess.getAttribute("BannerList")!=null){
						bannerlist =(ArrayList)sess.getAttribute("BannerList");
						if(str.equalsIgnoreCase("IOChart")&& bannerlist.size()>0){ 
						}
		   			}
				} 	
				String user		=	"";
				HttpSession session123=	request.getSession(false);	   
				if(session123.getAttribute("LoginUser")!=null){
					user 		= 	session123.getAttribute("LoginUser").toString();
				}
				if(!user.equals(""))
					user = "";//util.  getUserDescFromUserID(user);    
				if(request.getAttribute("nurseio")!=null){
					bean =(PatientIoDetailsTbl)request.getAttribute("nurseio");
				}	%>
				<FORM name="insertForm" id="insertForm" action="ionursing.do"  method="post">
					<input type="hidden" id="patientId1" size="11" name="patientId1" />
					<input type="hidden" id="ioId" name="ioId" value="<%=bean.getIoId()%>"/>
					<input type="hidden" id="dept" name="dept" />
					<input type="hidden" id="ward" name="ward"  readonly="readonly"/>
					<input type="hidden" id="bed" name="bed" value="<%="bean.getBedId()" %>"/>
					<input type="hidden" id="doctor" name="doctor" value="<%="bean.getEmpDetailsTblByDoctorId().getEmployeeId()"%>"/>
		<%			if(request.getAttribute("nurseioTim")!=null){
						bean1 =(PatientIoTimingTbl)request.getAttribute("nurseioTim");
					}		%>
					<table width="100%" border="0" colspan="4" >
						<tr>
							<td>
				 <%				if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){				%>
										<table width="100%">
											<tr>
												<td width="25%" align=right >Patient ID <span class="mandatory">*</span></td>
												<TD  width="25%" colspan=3 ><input type="text" id="patientId" name="patientId" maxlength="14"  onkeypress=" return validateAlphaNumericCharacters(event)"/><a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
														&nbsp;<img border="0" src="images/icon_sfs.gif" class="icon">
														</a>
													<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');"/>
													<input type="hidden" id="ioId" name="ioId" value="<%=bean.getIoId()%>"/>
												</td>
											</tr>
											<tr>
												<td   width="25%" align=right>Episode  ID <span class="mandatory">*</span></td>
												<td  width="25%"  ><input type="text"  id="episodeId" name="episodeId" readonly  /></td>
												<td  width="25%" align=right>Nurse  <span class="mandatory">*</span></td>
												<td  width="25%" ><input type="text"  id="nurseId" name="nurseId" readonly />  </td>
											</tr>
											<tr>
												<td width="25%"  align=right>Consultant <span class="mandatory">*</span></td>
												<td  width="25%" >
													<input type="text"  id="doctorName" name="doctorName"  readonly="readonly"/>
													<input type="hidden" id="doctorId" name="doctorId"  readonly="readonly"/>
												</td>
												<td   width="25%" align=right>Department <span class="mandatory">*</span></td>
												<td  width="25%" ><input type="text" id="deptDesc"  name="deptDesc"  readonly="readonly"/></td>
												<td  width="25%" >
													<input  type="hidden" id="deptId" name="deptId" readonly />
													<input type="hidden" id="dept" name="dept" value="<%="bean.getDept()"%>"/>
												</td>
											</tr>
											<tr>
												<td  width="25%"  align=right>Ward <span class="mandatory">*</span></td>
												<td  width="25%" >
													<input type="text"  id="wardName" name="wardName" readonly  />
													<input type="hidden"  id="wardId" name="wardId" readonly  />
												</td>
												<td  width="25%"  align=right>Bed No. <span class="mandatory">*</span></td>
												<td  width="25%" ><input type="text"  id="bedName" name="bedName" readonly  />
													<input type="hidden" id="bedNumber" name="bedNumber" readonly  />
												</td>
											</tr>
										</table>
				<%					}	
								} else { %>	
									<table width="100%">
										<tr>
										  <td  align=right>Patient ID <span class="mandatory">*</span></td>
											<TD  colspan=3"><input type="text"  id="patientId" name="patientId" maxlength="14"    onkeypress=" return validateAlphaNumericCharacters(event)"/><a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
												&nbsp;<img border="0" src="images/icon_sfs.gif" class="icon">
												</a>
												<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');return validateIOFields()"/>
											</td>
										</tr>
										<tr>
											<td width="25%"  align=right>Episode  ID <span class="mandatory">*</span></td>
											<td width="25%"  ><input type="text"  id="episodeId" name="episodeId"  readonly="readonly" />
											</td>
											<td  width="25%" align=right>Nurse  <span class="mandatory">*</span></td>
											<td  width="25%" ><input type="text"  id="nurseId" name="nurseId" value="<%=user%>" readonly="readonly"/>
											</td>
										</tr>
										<tr>
											<td width="25%" align=right>Consultant  <span class="mandatory">*</span></td>
											<td  width="25%" >
												<input type="text"  id="doctorName" name="doctorName"  readonly="readonly"/>
												<input type="hidden"  id="doctorId" name="doctorId"  readonly="readonly"/>
											</td>
											<input type="hidden" id="doctor123" name="doctor123" value="<%="bean.getDoctor()"%>"/>					
											<td  width="25%"  align=right>Department <span class="mandatory">*</span></td>
											<td  width="25%" ><input type="text" id="deptDesc"  name="deptDesc"  readonly="readonly"/></td>
											<td  width="25%" ><input  type="hidden" id="deptId" name="deptId" readonly />	</td>
										</tr>
										<tr>
											<td  width="25%"  align=right>Ward <span class="mandatory">*</span></td>
											<td  width="25%" >
												<input type="text"  id="wardName" name="wardName" readonly  />
												<input type="hidden"  id="wardId" name="wardId" readonly  />
											</td>
											<td width="25%" align=right>Bed No. <span class="mandatory">*</span></td>
											<td width="25%" ><input type="text"  id="bedName" name="bedName" readonly  />
														<input type="hidden"  id="bedNumber" name="bedNumber" readonly  />
											</td>
										</tr>
									</table>
						<%		} 	%>								
								<table width="100%">
									<tr align="left">
										<th height="27" colspan="4" align="left">Time Frame</th>
									</tr>
						<%			if(request.getAttribute("buttonText")!=null){	
										if(request.getAttribute("buttonText").equals("update")){		%>
											<tr>
												<td  width="25%" align=right>Recording Date<span class="mandatory">*</span></td>
												<td><input type="text"  id="recDate1"  name="recDate1" readonly /></td>
											</tr>
											<tr>
												<input type="hidden" id="processName" name="processName"  value="IO Nursing List"/>
												<td colspan="4" align=left><strong>Duration</strong></td>
											</tr>
											<TR>
												<TD align=right>Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</TD>
												<TD>
													<input type="text" id="timepicker1" size=8 maxlength=8 ONBLUR="validateDatePicker(this)" name="timepicker1" readonly />&nbsp;&nbsp;&nbsp;&nbsp;
													<input type="text" id="timepicker2" size=8 maxlength=8 ONBLUR="validateDatePicker(this)" name="timepicker2" readonly /></TD>
											</TR> 
											<tr>
											  <td align=right>Recording Interval<span class="mandatory">*</span><span class="mandatory"></span></td>
											  <td >
											  <select id="recInterval" name="recInterval" disabled="disabled"  onchange="return checkRequired();" > 
												  <option value=""></option>
												  <option value="15" <%if(bean.getRecordingInterval()==15){out.println("selected");}%> >15</option>
												  <option value="30" <%if(bean.getRecordingInterval()==30){out.println("selected");}%> >30</option>
												  <option value="45" <%if(bean.getRecordingInterval()==45){out.println("selected");}%> >45</option>
												  <option value="60" <%if(bean.getRecordingInterval()==60){out.println("selected");}%> >60</option>
												  <option value="75" <%if(bean.getRecordingInterval()==75){out.println("selected");}%> >75</option>
												  <option value="90" <%if(bean.getRecordingInterval()==90){out.println("selected");}%> >90</option>
												  <option value="105" <%if(bean.getRecordingInterval()==105){out.println("selected");}%> >105</option>
												  <option value="120" <%if(bean.getRecordingInterval()==120){out.println("selected");}%> >120</option>
											  </select></td>
											</tr>
				<%						}
									} else {%>		
										<tr>
										  <td  width="25%" align=right>Recording Date <span class="mandatory">*</span></td>
										  <td><input type="text"  id="recDate"  name="recDate" readonly="readonly"/></td>
										</tr>
										<tr>
											<input type="hidden" id="processName" name="processName"  value="IO Nursing List"/>
											<td colspan="2" align=left><strong>Duration</strong></td>
										</tr>
										<TR>
											<TD align=right>Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</TD>
											<TD>
											<input type="text"  id="timepicker1" size=8  maxlength=8 ONBLUR="validateDatePicker(this)" name="timepicker1" readonly="readonly"/> 
											<IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" ONCLICK="selectTime(this,timepicker1);clearInterval();">   &nbsp; 
											<input type="text"  id="timepicker2" size=8 maxlength=8  ONBLUR="validateDatePicker(this)" name="timepicker2" readonly="readonly" /> 
											<IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" ONCLICK="selectTime(this,timepicker2);clearInterval();">  </TD>
										</TR>	
										<tr>
											<td  width="25%" align=right>Recording Interval<span class="mandatory">*</span><span class="mandatory"></span></td>
											<td>
						 <%						String dis="";
												if(bean.getRecordingInterval()  !=null  ){
													dis="disabled";
												}else{
													dis="";
												}%>
												<select id="recInterval" name="recInterval" onchange="return checkRequired();" > 
													<option value=""></option>
													  <option value="15" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==15){out.println("selected");}%> >15</option>
													  <option value="30" <%if(bean.getRecordingInterval()!=null &&bean.getRecordingInterval() ==30){out.println("selected");}%> >30</option>
													  <option value="45" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval() ==45){out.println("selected");}%> >45</option>
													  <option value="60" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==60){out.println("selected");}%> >60</option>
													  <option value="75" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==75){out.println("selected");}%> >75</option>
													  <option value="90" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==90){out.println("selected");}%> >90</option>
													  <option value="105" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==105){out.println("selected");}%> >105</option>
													  <option value="120" <%if(bean.getRecordingInterval()!=null && bean.getRecordingInterval()==120){out.println("selected");}%> >120</option>
												</select>
											</td>
										</tr>
						<%			}	%>
								</table>
								<div  style="width:100%; height:250px; overflow:scroll; border:1px solid">
									<table width="130%" border=1 name="iotable" id="iotable">
										<tr align="left">
											<th height="20" colspan="6" align="center">Intake</th>
											<th height="20" colspan="3" align="center">Output</th>
										</tr>
										<tr>
											<td><b>Time</b></td>
											<td><b>Influsion/vol</b></td>
											<td><b>Feed/volume/vol</b></td>
											<td><b>Maintenance/vol</b></td>
											<td><b>OralIntake/vol</b></p></td>
											<td><b>BloodProducts/vol</b></td>
											<td width=1 border=1></td>
											<td><b>Drains/vol</b></td>
											<td><b>RT aspirate/vol</b> </td>
												<input type="hidden" name="count" id="count" value="<%=bean.getCount()%>"/>
										</tr>
				<%  					if(al!=null){ %>
											<input type="hidden" name="count1" id="count1" value="<%=al.size()%>"/>
				<%						}		 
										if(al!=null){
											int count=al.size();
											Iterator it=al.iterator();
											int k=1; 
											for(int j=0;j<al.size();j++)	{   
												PatientIoTimingTbl iovo =(PatientIoTimingTbl)al.get(j);
												String fusi = "" ; //util.getInflusionNameFromInflusionid(iovo.getInfusion());  %>
												<tr>
													<td><%=iovo.getIoTakenTime() %> <input type="hidden" name="fromTime<%=k%>" id="fromTime<%=k%>" value="<%=iovo.getIoTakenTime() %>"></td>
													<TD><select id="infusion<%=k%>" name="infusion<%=k%>">
															<option value selected=""></option>
					<% 										try{
																Hashtable ht		= 	util.getInfusionList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(iovo.getMasterIoItemsTblByInflusionId()  != null) {
																	deptId			=   iovo.getMasterIoItemsTblByInflusionId().getIoItemId(); 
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
											<%   		int  volumn =0;
														if(iovo.getInflusionVolume()!=null){
															volumn =iovo.getInflusionVolume();
														}		%>
														<input type="text" id="infVol<%=k%>" name="infVol<%=k%>" size="1" value="<%=volumn%>"/>
													</TD>
													<TD>
														<select id="feed<%=k%>" name="feed<%=k%>">
															<option value selected=""></option>
				  <% 										try{
																Hashtable ht		= 	util.getFeedList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(iovo.getMasterIoItemsTblByFeedId() != null) {
																	deptId			=   iovo.getMasterIoItemsTblByFeedId().getIoItemId(); 
																}
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%													} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
					<%													}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select>
									<% 					int feedVolume=0;
														if(iovo.getFeedVolume()!=null){
															feedVolume=iovo.getFeedVolume();
														}				%>
														<input type="text" id="feedVol<%=k%>" name="feedVol<%=k%>" size="1" value="<%=feedVolume%>"/>
													</TD>
													<TD>
														<select id="maintain<%=k%>" name="maintain<%=k%>">
															<option value selected=""></option>
				  <% 										try{
																Hashtable ht		= 	util.getMaintainList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(iovo.getMasterIoItemsTblByMaintenanceId()  != null) {
																	deptId			=   iovo.getMasterIoItemsTblByMaintenanceId().getIoItemId(); 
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
								  <% 					int manVol =0;
														if(iovo.getMaintenanceVolume()!=null){
															manVol=iovo.getMaintenanceVolume();
														}			  %>
														<input type="text" id="mantVol<%=k%>" name="mantVol<%=k%>" size="1" value="<%=manVol%>"/>
													</TD>
													<TD>
														<select id="oralIntake<%=k%>" name="oralIntake<%=k%>">
															<option value selected=""></option>
									<% 						try{
																Hashtable ht		= 	util.getOralIntakeList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(iovo.getMasterIoItemsTblByOralIntakeId()!= null) {
																	deptId			=   iovo. getMasterIoItemsTblByOralIntakeId() .getIoItemId(); 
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
									<% 					int oracleVol=0;
														if(iovo.getOralIntakeVolume()!=null){
															oracleVol=iovo.getOralIntakeVolume();
														}		   %>
														<input type="text" id="orlVol<%=k%>" name="orlVol<%=k%>" size="1" value="<%=oracleVol%>"/>
													</TD>
													<TD>
														<select id="bloodProd<%=k%>" name="bloodProd<%=k%>">
															<option value selected=""></option>
									<% 						try{
																Hashtable ht		= 	util.getBloodProdList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;	
																if(iovo.getMasterIoItemsTblByBloodProductsId()   != null) {
																	deptId			=   iovo.getMasterIoItemsTblByBloodProductsId().getIoItemId(); 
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
									 <%  				int bodval =0;
														if(iovo.getBloodProductsVolume()!=null){
															bodval=iovo.getBloodProductsVolume();
														}			 %>
														<input type="text" id="bldVol<%=k%>" name="bldVol<%=k%>" size="1" value="<%=bodval%>"/>
													</TD>
													<td width=1 border=1></td>
													<TD>
														<select id="drain<%=k%>" name="drain<%=k%>">
															<option value selected=""></option>
									<% 						try{
																Hashtable ht		= 	util.getDrainsList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(iovo.getMasterIoItemsTblByDrainsId()   != null) {
																	deptId			=   iovo.getMasterIoItemsTblByDrainsId().getIoItemId(); 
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
								   <%  					int drain =0;
														if(iovo.getDrainsVolume() !=null){
															drain=iovo.getDrainsVolume();
														}	 %>
														<input type="text" id="drnVol<%=k%>" name="drnVol<%=k%>" size="1" value="<%=drain%>"/>
													</TD>
													<TD>
														<select id="rtAspirate<%=k%>" name="rtAspirate<%=k%>">
															<option value selected=""></option>
									<% 						try{
																Hashtable ht		= 	util.getRtAspirateList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(iovo.getMasterIoItemsTblByRtAspirateId()   != null) {
																	deptId			=   iovo.getMasterIoItemsTblByRtAspirateId() .getIoItemId(); 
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
								 <%  					int respVol =0;
														if(iovo.getRtAspirateVolume()  !=null){
															respVol=iovo.getRtAspirateVolume();
														}  %>
														<input type="text" id="rtaspVol<%=k%>" name="rtaspVol<%=k%>" size="1" value="<%=respVol%>"/>
													</TD>			
												</tr>
								<% 				k++;
											}
										}	%>
									</table>
								</div>
								<table width=100% >
									<TR>
										<TD width="50%" align=right>Comments </TD>
										<TD width="50%">
											<textarea style="border: outset;overflow:auto;"  cols="30" rows="4" name="comments" id="comments"></textarea>
										</TD>
									</TR> 
									<TR>
										<TH class="tblFooters" align="right" colSpan="5">
							<%				if(request.getAttribute("buttonText")!=null){	
												if(request.getAttribute("buttonText").equals("update")){ %>
													<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
													<input type="button" value="View History" onClick="viewHistory()">
							<%					}
											}else{ %>
												<INPUT name="add" type="submit" id="add" value="Save" onclick="set('save');return mandatory();">					
							<% 				} 	%>
											<input name="reset" type="submit" value="Reset" onclick="set('reset');"/>
										</TH>
										<input type="hidden" name="dispatch" id="dispatch"/>
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										<input type="hidden" name="createdDate" id="createdDate"/>
										<input type="hidden" name="createdBy" id="createdBy"/>
										<input type="hidden" name="createdTime" id="createdTime"/>
										<input type="hidden" name="interval" id="interval"/>
										<input type="hidden" name="nursingID" id="nursingID"/>
										<input type="hidden" name="FromTime" id="FromTime"/>
										<input type="hidden" name="ToTime" id="ToTime"/>
									</TR>
								</table>
								<TABLE width=100% class="data" name="ReportIO" id="ReportIO">
									<tr align="left">
										<th height="27" align="left"><input name="report" type="button" value="I/O Chart (Table View)" onclick="IOReport();">
											<input name="graph" type="button" value="I/O Chart (Graphical View)" onClick="IOGraph();"></th>
									</tr>
								</TABLE>
							</td>
						</tr>
					</table>
				</FORM>
			</div>
		</div>
	</body>