<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.BloodBankCrossMatchTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
int port			=	request.getLocalPort();
String ipaddress	=	request.getServerName();
SimpleDateFormat sdf3=new SimpleDateFormat("HH:mm");
SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
long serverTime 					=	System.currentTimeMillis(); // Get current server time.
java.util.Date resultdate 			=	new java.util.Date(serverTime);
String currentDate					=	sdf1.format(resultdate);
String currentTime					=	sdf3.format(serverTime);
String genBy = "";
Long loginEmpId = 0l;
if(user.getEmpDetailsTbl()!=null){
	genBy =	util.getDoctorFullName(user.getEmpDetailsTbl());
	loginEmpId = user.getEmpDetailsTbl().getEmployeeId();
	
}%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="epSerForm" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="crossMatchForm" class="com.cgsl.neura.bean.BloodBankCrossMatchTbl" scope="page" />
<html>
<head>
	<script language="javaScript" type="text/javaScript" src="js/episodeajax.js"></script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script>
<style>
.pointerEvents{
                pointer-events:none !important;
 }
.ui-dialog .ui-dialog-titlebar-close span {
    display: block !important;
    margin: 1px !important;
}
</style>
</head>
	<script>
		/*$(function() {
			$('#issueDate1').datepicker({ 
				maxDate: new Date,
				changeMonth: true,
				changeYear: true,
				dateFormat: 'dd/mm/yy'
			});
			$('#issueTime1').timepicker();
		});*/
		function saveCheckVal(target) {
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			var len	=	document.getElementById('issueTblLength').value;
			var checkVal	=	0;
			var reqComponent = $('#patPendingQty').val();
			for(var i=1;i<=parseInt(len);i++){
				if(document.getElementById("crossMatchCheck"+i).checked == true){
					 checkVal	=	checkVal+1;
				}
			}
			if(parseInt(checkVal)>parseInt(reqComponent)){
				jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Blood', 
						message:  'Required Quantity should be less than Total Selected Quantity ', 
						timeout:   2000 
					});
					return false;
			}else{
				document.issueForm.dispatch.value =	target;
			}
		}
		
		$(document).ready(function() {
			//window.moveTo(0,0); 
			//window.resizeTo(screen.availWidth ,screen.availHeight); 
			document.getElementById('loginUserId').value = '<%=loginEmpId%>';
			document.getElementById('loginUserName').value = '<%=genBy%>';
			document.getElementById('issueDate1').value = '<%=currentDate%>';
			document.getElementById('issueTime1').value = '<%=currentTime%>';
	<%		String patientId 		=	"";
			String age1				=	"";
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat timeFormatter1 =	new SimpleDateFormat("HH:mm");
			String patFullName = "";
			if(request.getAttribute("episodeServBean") != null) {
				epSerForm 				=	(EpisodeServiceRenderedTbl) request.getAttribute("episodeServBean");%>
				document.getElementById("serviceRenderedId").value = '<%=epSerForm.getServiceRenderedId()%>';
		<%		if(epSerForm.getServiceAlias()!= null) {%>
					document.getElementById("bloodComponent").value = '<%=epSerForm.getServiceAlias()%>';
		<%		}
				if(epSerForm.getEpisodeDetailsTbl()!=null){
					epForm = epSerForm.getEpisodeDetailsTbl();
				}if(epSerForm.getQuantity()!= null) {%>
					document.getElementById("patPendingQty").value = '<%=epSerForm.getQuantity()-epSerForm.getConfirmedQty()%>';
		<%		}
				if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%			if(epForm.getPatientDetailsTbl()!=null){
						patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());
					}%>
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) {
						String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	%>
						document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%			}
					if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { 
						String admtngDocName = "";
						if(epForm.getEmpDetailsTblAdmitingDoctor()!=null ){
							admtngDocName = util.getDoctorFullName(epForm.getEmpDetailsTblAdmitingDoctor());
						}%>
						document.getElementById("admittingDoctor").innerHTML		=	'<%=admtngDocName%>';
		<%			}
					if(epForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
						document.getElementById("admDate").innerHTML				=	'<%=sdfv.format(epForm.getGeneratedTime())%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroupLbl").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
						document.getElementById("bloodGroup").value		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
		<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
			<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
						document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
						document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
					<%	if(epForm.getFinanceDischargeDate()!= null) {%>
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getFinanceDischargeDate())%>';
					<%	}if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("medDischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					}
			<%	}
				if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl()!=null){
						doctorName = util.getDoctorFullName(epForm.getEmpDetailsTbl());
					}%>
					document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
		<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>
				
		<%	}if(request.getAttribute("crossMatchBean") != null && !request.getAttribute("crossMatchBean").equals("")) {
				ArrayList crossList	=	(ArrayList)request.getAttribute("crossMatchBean");
				if(crossList.size()>0){ 
					Iterator crossMatchIt =	crossList.iterator();	
					int ep = 1;
					while(crossMatchIt.hasNext()){
						crossMatchForm =	(BloodBankCrossMatchTbl)crossMatchIt.next();%>
						addRowToCrossMatchTbl();
						document.getElementById("crossMatchId<%=ep%>").value = '<%=crossMatchForm.getBbCrossMatchId()%>';
		<%				if(crossMatchForm.getUnitNum() != null) { 	%>
							document.getElementById("unitNumber<%=ep%>").value = '<%=crossMatchForm.getUnitNum()%>';
							document.getElementById("unitNumber<%=ep%>").readOnly = true;
		<%				}
						if(crossMatchForm.getBbComponentSplittingTbl() != null) { 	%>
						document.getElementById("componentSplitId<%=ep%>").value = '<%=crossMatchForm.getBbComponentSplittingTbl().getCompSplitId()%>';
		<%				}
						if(crossMatchForm.getMasterBloodGroupTbl() != null) { 	%>
							document.getElementById("bloodGrpId<%=ep%>").value = '<%=crossMatchForm.getMasterBloodGroupTbl().getBloodGroupDesc()%>';
							document.getElementById("bloodGrpId<%=ep%>").readOnly=true;
		<%				}
						if(crossMatchForm.getCrossMatchResult() != null) { 	%>
							document.getElementById("crossMatchResult<%=ep%>").value = '<%=crossMatchForm.getCrossMatchResult()%>';
							if(document.getElementById("crossMatchResult<%=ep%>").value=="inCompatible"){
								document.getElementById("crossMatchCheck<%=ep%>").checked = false;
							}
							$("#crossMatchResult<%=ep%> option[value='<%=crossMatchForm.getCrossMatchResult()%>']").attr("selected",true);
							$("#crossMatchResult<%=ep%> option[value!='<%=crossMatchForm.getCrossMatchResult()%>']").attr("disabled","disabled");
		<%				}
						if(crossMatchForm.getCrossMatchDate() != null) { 	%>
							document.getElementById("crossMarchDate<%=ep%>").value = '<%=sdfv.format(crossMatchForm.getCrossMatchDate())%>';
							document.getElementById("crossMarchDate<%=ep%>").readOnly = true;
							$('#crossMarchDate<%=ep%>').attr('readonly',true).datepicker("destroy");
		<%				}
						if(crossMatchForm.getCrossMatchTime() != null) { 	%>
							document.getElementById("crossMarchTime<%=ep%>").value = '<%=timeFormatter1.format(crossMatchForm.getCrossMatchTime())%>';
							document.getElementById("crossMarchTime<%=ep%>").readOnly = true;
							$('#crossMarchTime<%=ep%>').attr('readonly',true).timepicker("destroy");
		<%				}
						ep++;
					}%>
					
		<%		}
			}if(request.getAttribute("status")!=null){
				String status=(String)request.getAttribute("status");%>
				$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Ok: function () {
							$(this).dialog("close");
							window.opener.bbwlTable.fnDraw();
							window.opener.bbwlTablee.fnDraw();
							window.close();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.opener.bbwlTable.fnDraw();
						window.opener.bbwlTablee.fnDraw();
						window.close();
					}
				});
		<%	}%>
			
		});
		var patientIdValue = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getPatientId() != null) ? epForm.getPatientDetailsTbl().getPatientId() : "" %>';
		var gender1 = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getMasterGenderTbl() != null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() != null) ? epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() : "" %>';
		
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById('pic').innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
					if(gender1=='Female'){
						photoCard.setAttribute("src", "images/femaleImage.jpeg");
					}else{
						photoCard.setAttribute("src", "images/maleImage.jpeg");
					}
				}
			}
		
	function createThumbNailForPhoto(imag){
		imag = 'data:image/png;base64,'+imag;
		photoCard.setAttribute("src", imag);
	}
	function addRowToCrossMatchTbl(){
		var mlastRow=document.getElementById('issueTbl').rows.length-1;
		var tbl = document.getElementById('issueTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('');
			cell0.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var sp2 = document.createElement("span");
			sp2.className="mandatory";
			var sptxt2 = document.createTextNode("*");
			sp2.appendChild(sptxt2);
			var textNode = document.createTextNode('Unit No.');
			cell2.className	=	"hder";
			cell2.appendChild(textNode);
			cell2.appendChild(sp2);
		  
			var cell3 = row.insertCell(2);
			var sp3 = document.createElement("span");
			sp3.className="mandatory";
			var sptxt3 = document.createTextNode("*");
			sp3.appendChild(sptxt3);
			var textNode = document.createTextNode('ABO/RH');
			cell3.className	=	"hder";
			cell3.appendChild(textNode);
			cell3.appendChild(sp3);
		  
			var cell4 = row.insertCell(3);
			var sp4 = document.createElement("span");
			sp4.className="mandatory";
			var sptxt4 = document.createTextNode("*");
			sp4.appendChild(sptxt4);
			var textNode = document.createTextNode('Component');
			cell4.className	=	"hder";
			cell4.appendChild(textNode);
			cell4.appendChild(sp4);
		  
			var cell5 = row.insertCell(4);
			var sp5 = document.createElement("span");
			sp5.className="mandatory";
			var sptxt5 = document.createTextNode("*");
			sp5.appendChild(sptxt5);
			var textNode = document.createTextNode('Compatible');
			cell5.className	=	"hder";
			cell5.appendChild(textNode);
			cell5.appendChild(sp5);
		  
			var cell6 = row.insertCell(5);
			var sp6 = document.createElement("span");
			sp6.className="mandatory";
			var sptxt6 = document.createTextNode("*");
			sp6.appendChild(sptxt6);
			var textNode = document.createTextNode('Cross Matched By');
			cell6.className	=	"hder";
			cell6.appendChild(textNode);
			cell6.appendChild(sp6);
		  
			var cell7 = row.insertCell(6);
			var sp7 = document.createElement("span");
			sp7.className="mandatory";
			var sptxt7 = document.createTextNode("*");
			sp7.appendChild(sptxt7);
			var textNode = document.createTextNode('Cross Matched Date');
			cell7.className	=	"hder";
			cell7.appendChild(textNode);
			cell7.appendChild(sp7);
			
			var cell8 = row.insertCell(7);
			var sp8 = document.createElement("span");
			sp8.className="mandatory";
			var sptxt8 = document.createTextNode("*");
			sp8.appendChild(sptxt8);
			var textNode = document.createTextNode('Cross Matched Time');
			cell8.className	=	"hder";
			cell8.appendChild(textNode);
			cell8.appendChild(sp8);
			
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('issueTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el1 = document.createElement('input');
			el1.type = 'checkbox';
			el1.name = 'crossMatchCheck' + iteration;
			el1.id = 'crossMatchCheck' + iteration;
			el1.checked = true;
			el1.onclick= function(){checkCompatability(iteration)};
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'crossMatchId' + iteration;
			el0h.id = 'crossMatchId' + iteration;
			
			var el0hh = document.createElement('input');
			el0hh.type = 'hidden';
			el0hh.name = 'componentSplitId' + iteration;
			el0hh.id = 'componentSplitId' + iteration;
			cell0.appendChild(el1);
			cell0.appendChild(el0h);
			cell0.appendChild(el0hh);
			
			// create a new cell  --2
			var cell2 = row.insertCell(1);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'unitNumber' + iteration;
			el2.id = 'unitNumber' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			// create a new cell   --3
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'bloodGrpId' + iteration;
			el3.id = 'bloodGrpId' + iteration;
			//var el3 =	document.createTextNode(document.getElementById('bloodGrpId'+iteration).innerHTML);
			cell3.appendChild(el3); 
			
			// create a new cell   --4
			var cell4 = row.insertCell(3);
			var patBloodCmpnt = document.getElementById('bloodComponent').value;
			var el4 = document.createTextNode(patBloodCmpnt);
			var el4h = document.createElement('input');
			el4h.type = 'hidden';
			el4h.name = 'bloodComponent'+iteration;
			el4h.id = 'bloodComponent'+iteration;
			cell4.appendChild(el4);
			cell4.appendChild(el4h);
			
			
			// create a new cell   --5
			var cell5 = row.insertCell(4);
			var el5=document.createElement('SELECT');
			el5.name = 'crossMatchResult' + iteration;
			el5.id = 'crossMatchResult' + iteration;
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el5.options.add(objOption)
			var objOption1 = document.createElement('option') ;  
			objOption1.text="Compatible"; 
			objOption1.value="compatible";
			el5.options.add(objOption1); 
			var objOption2 = document.createElement('option') ;  
			objOption2.text="In - Compatible"; 
			objOption2.value="inCompatible";
			el5.options.add(objOption2) 
			var objOption3 = document.createElement('option') ;  
			objOption3.text="Least Compatible"; 
			objOption3.value="leastCompatible";
			el5.options.add(objOption3) 
			el5.setAttribute('class','validate[required]');
			cell5.appendChild(el5); 
			
			// create a new cell   --6
			var cell6 = row.insertCell(5);
			var el6 = document.createElement('input');
			el6.type = 'text';
			el6.name = 'crossMatchedBy' + iteration;
			el6.id = 'crossMatchedBy' + iteration;
			el6.setAttribute("value",document.getElementById('loginUserName').value);
			el6.setAttribute('class','validate[required]');
			el6.readOnly = true;
			cell6.appendChild(el6);
			var el6h = document.createElement('input');
			el6h.type = 'hidden';
			el6h.name = 'crossMatchedById' + iteration;
			el6h.id = 'crossMatchedById' + iteration;
			el6h.value = document.getElementById('loginUserId').value;
			cell6.appendChild(el6h);
			
			// create a new cell   --7
			var cell7 = row.insertCell(6);
			var el7 = document.createElement('input');
			el7.type = 'text';
			el7.name = 'crossMarchDate' + iteration;
			el7.id = 'crossMarchDate' + iteration;
			el7.setAttribute('class','input_field_medium validate[required,custom[custdate]] text-input datepicker ');
			cell7.appendChild(el7);
			
			// create a new cell  --8
			var cell8 = row.insertCell(7);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'crossMarchTime' + iteration;
			el8.id = 'crossMarchTime' + iteration;
			el8.setAttribute('class','input_field_medium validate[required] text-input timepicker ');
			cell8.appendChild(el8);
			
			//create new cell for delete
				
			$("#issueForm").validationEngine();
		}
	}
	function checkCompatability(i){
		if(document.getElementById("crossMatchResult"+i).value=="inCompatible"){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Issue', 
				message:  'Since the result is incompatible, Hence this transaction is not possible.', 
				timeout:   3000 
			});
			document.getElementById("crossMatchCheck"+i).checked = false;
		}
	}
	
	</script>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Blood Issue</h3>    
		</div>
		<form name="issueForm"  id="issueForm" method="post" action="bloodBankIssueAction.do">
		<%	if(epForm!=null && epForm.getEpisodeType()!=null){
				if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc")){%>
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="10%" align="left">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%" align="left">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%" align="left">Encounter ID</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td align="left">Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td align="left">Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td align="left">Blood Group</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Speciality</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td align="left">Consulting Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td align="left">Visit Date</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
											<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
											<td><label id="dischargeDate" value="" style="display:none"></label></td>
											<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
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
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%" align="left">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%" align="left">Encounter ID</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td align="left">Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td align="left">Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td align="left">Blood Group</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Speciality</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td align="left">Attending Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td align="left">Admitting Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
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
											<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
											<td><label id="admDate" value="" style="display:none" ></label></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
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
			<table width="100%" border="0" style="display:table">
				<tr>
					<td align="right"><label>Blood Component<span class="mandatory">*</span></label></td>
					<td><input  type="text" id="bloodComponent" name="bloodComponent" class="input_field_medium" readOnly /></td>
				</tr>
				
			<!-- 	<tr>
					<td align="right"><label>Issue Status<span class="mandatory">*</span></label></td>
					<td>
						<select name="issueStatus" id="issueStatus" class="input_field_mdropdown validate[required]">
							<option  value="">Select</option>
							<option  value="available">Available</option>
							<option  value="issue">Issue</option>
						</select>
					</td>
				</tr>-->
				<tr>
					<td align="right"><label>Issue By<span class="mandatory">*</span></label></td>
					<td><input type="text" id="loginUserName" name="loginUserName" /><input type="hidden" id="loginUserId" name="loginUserId" />
					</td>
				</tr>
				<tr>
					<td align="right"><label>Issue Date/Time<span class="mandatory">*</span></label></td>
					<td><input type="text" id="issueDate1" name="issueDate1" class="input_field validate[required]" />
						<input type="text" id="issueTime1" name="issueTime1" class="input_field validate[required]" />
					</td>
				</tr>
				
				
				<input type="hidden" id="patPendingQty" name="patPendingQty"/>
				<input type="hidden" id="patientId" name="patientId"/> 
				<input type="hidden" id="episodeId" name="episodeId" />
				<input type="hidden" id="serviceRenderedId" name="serviceRenderedId"/> 
				<input type="hidden" id="bloodGroup" name="bloodGroup" />
				<input type="hidden" id="bloodGroupId" name="bloodGroupId" />
				<input type="hidden" id="bloodGroupId" name="bloodGroupId" />
				<input type="hidden" id="episodeType" name="episodeType"/>
				<input type="hidden" id="loginUserId" name="loginUserId" />
				<input type="hidden" id="loginUserName" name="loginUserName"/>
				<input type="hidden" id="dispatch" name="dispatch"/>
			</table>
			<table  id="issueTbl" border="0" width="100%"></table>
			<input type="hidden" name="issueTblLength" id="issueTblLength" />
			<input type="hidden" name="issueStatus" id="issueStatus" value="issue">
			<table width="100%">
				<tr align="right">
					<td><input type="submit"  name="save" id="save" class="addPointerEvents" value="Save" onClick=" return saveCheckVal('saveIssue');"/></td>
				</tr>
			</table>
		</form>	
	</div>
</div>