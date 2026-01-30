<%@ page import="com.cgsl.neura.bean.MasterDischargeSummaryTbl" %>
<%@ page import="com.cgsl.neura.bean.DischargeSummaryTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.FinancialDischargeTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.*"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>

 <jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterDischargeSummaryTbl" scope="page" />
 <jsp:useBean id="bean1" class="com.cgsl.neura.bean.DischargeSummaryTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
Hashtable dList		= 	util.getDepartmentListByCondition();
Hashtable empList		= 	util.getEmployeeList();
SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
String ipaddress	=	request.getServerName();int port =	request.getLocalPort();
%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="js/clinicalScript.js"></script>
		<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>
		<link rel="stylesheet" href="autocompleteManager/jquery-ui.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="js/jquery.min.js"></script>
	    <script src="autocompleteManagerjquery-ui.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script src="autocompleteManager/jquery-1.11.3.min.js"></script>
		<script src="autocompleteManager/jquery-migrateCGSL.js"></script>
	<!--	<link rel="stylesheet" href="/resources/demos/style.css">-->
		<script>
		   
  </script>
  
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<link type="text/css" rel="stylesheet" href="css/template.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
<script src="autocompleteManager/cgslJquery.js"></script>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="js/jquery.ui.timepicker.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">
</script>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/jquery.session.js"></script>
<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>
<script src="js/descOTajax.js"></script>

<script src="plugins/tinymce/tinymce.min.js"></script>
<script src="plugins/tinymce/init-tinymce.js"></script>
	
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8">
		</script>
		<script>
		  $(function() {
				$( "#appointmentDate" ).datepicker({
					 minDate: 0,
					 dateFormat : 'dd/mm/yy',
					 maxDate: "+1y"
				});
			});
		<%
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			EpisodeDetailsTbl  form =null;
			if(request.getAttribute("episodeId1")!=null)
			{
			    form = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId",request.getAttribute("episodeId1").toString(),0, 0l);
			}
			Long consultDocId=0l;
			String patientId="";
			String episodeId="";
			String shedulingId="";
			if(form!=null && form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getPatientId()!=null)
				{
				      patientId=form.getPatientDetailsTbl().getPatientId();
				}
				if(form!=null && form.getEpisodeId()!=null)
				{
				      episodeId=form.getEpisodeId();
				}
			if(form!=null && form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null )
					{
					   consultDocId = form.getEmpDetailsTbl().getEmployeeId();
					}
			ShedulingDetailsTbl sd=	(ShedulingDetailsTbl)util.getObjectWithTwoConditions("ShedulingDetailsTbl","empDetailsTbl.employeeId",Long.toString(consultDocId), "patientDetailsTbl.patientId", patientId);
			if(sd!=null)
			{
			
				shedulingId = sd.getShedulingId();
			}
			else{
			      shedulingId ="";
			}
		
		%>
		var request1 = new XMLHttpRequest();var patientValue='<%=patientId%>';
	    request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
		 request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
		 document.getElementById('photoCard1').style.display='block';
		 document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="75" width="80">';				 } else {}}
		  function fetchData(idval) {
				document.getElementById("disSummaryId").value = idval;
				document.saveForm.dispatch.value				=	'fetch';
				$('#saveForm').trigger('submit');
			}
			function fetchPreviousData() {
				//document.getElementById("patientId").value = latestidval;
				
				document.saveForm.dispatch.value				=	'fetchPreviousData';
				$('#saveForm').trigger('submit');
			}
			
			function set(target) {
				if(document.getElementById("status").value!=null && document.getElementById("status").value!="" && document.getElementById("status").value=="Death"){
					$('#appointmentDate').addClass("validate[optional]");	
				}else{
					$('#appointmentDate').addClass("validate[required]");	
				}	
				document.saveForm.dispatch.value				=	target;
			}
			
			$(function() {
					getScheduleDetailsOfPatient('<%=patientId%>');
				});
			function getScheduleDetailsOfPatient(patVal){
				if(document.getElementById("appointmentTableLength").value!="" && document.getElementById("appointmentTableLength").value>0){
					$("#appointmentTable tr").remove();
					document.getElementById("appointmentTableLength").value=0;
				}
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,small){
								$.each(small, function(property, cheif) {
									if(property=="scheArray"){
										if(cheif.length){
											$.each(cheif, function(s,scheData){
												addRowAppointmentDetails(scheData);
											});	
										}
									}
								});	
							});
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    ' Clinical Notes ', 
								message:  'No Next Appointments', 
								timeout:   2000 
							});
						}
					}
				});
			}
		function addRowAppointmentDetails(scheData) {
		var mlastRow=document.getElementById('appointmentTable').rows.length-1;
		var tbl = document.getElementById('appointmentTable');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
		$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell1 = row.insertCell(0);
			var textNode1 = document.createTextNode('ScheduleID');
			cell1.appendChild(textNode1);
			var cell2 = row.insertCell(1);
			var textNode2 = document.createTextNode('PatientId');
			cell2.appendChild(textNode2);
			var cell3 = row.insertCell(2);
			var textNode3 = document.createTextNode('Schedule Date');
			cell3.appendChild(textNode3);
			var cell4 = row.insertCell(3);
			var textNode4 = document.createTextNode('From Time');
			cell4.appendChild(textNode4);
			var cell5 = row.insertCell(4);
			var textNode5 = document.createTextNode('To Time');
			cell5.appendChild(textNode5);
			var cell6 = row.insertCell(5);
			var textNode6 = document.createTextNode('Doctor Name');
			cell6.appendChild(textNode6);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('appointmentTableLength').value=iteration;
		if(mlastRow>=0){
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 		= 	row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'text';
			el0.name = 'sch' + iteration;
			el0.id = 'sch' + iteration;
			el0.readOnly=true;
			el0.value = scheData.scheId;
			cell0.appendChild(el0); 
			
			var cell1 		= 	row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'pat' + iteration;
			el1.id = 'pat' + iteration;
			el1.readOnly=true;
			el1.value = scheData.PatId;
			cell1.appendChild(el1); 
			//changes
			var cell2 		= 	row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'scdate' + iteration;
			el2.id = 'scdate' + iteration;
			el2.readOnly=true;
			el2.value = scheData.scheDate;
			cell2.appendChild(el2);
			
			var cell3 		= 	row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'scfrtime' + iteration;
			el3.id = 'scfrtime' + iteration;
			el3.readOnly=true;
			el3.value = scheData.scFromtime;
			cell3.appendChild(el3);
			
			var cell4 		= 	row.insertCell(4);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'sctotime' + iteration;
			el4.id = 'sctotime' + iteration;
			el4.readOnly=true;
			el4.value = scheData.scTotime;
			cell4.appendChild(el4);
			
			var cell5 		= 	row.insertCell(5);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.name = 'doc' + iteration;
			el5.id = 'doc' + iteration;
			el5.readOnly=true;
			el5.value = scheData.docName;
			cell5.appendChild(el5);
			
		}
	}
			
			function MM_openBrWindowBook(theURL,winName,features) { 				
				window.open(theURL,winName,features);				 	
			}
			function getBooKAppointment(doctorIdRTr,patId,epiId) { 
				var	rosDate	=	document.getElementById("appointmentDate").value;
				if(doctorIdRTr !="" && rosDate!=""){
					  $.ajax({
						type: "POST",
						url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&epiId='+epiId+'&slotDate='+rosDate,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'Roaster Not Created', 
									timeout:   2000 
								});		
							}
						}
					});
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cinical Note', 
						message:  'Plz Select Date', 
						timeout:   2000 
					});
					return false;
				}
			}
			
			// Added By Anil kumar for the discharge summary print
		function closeMainAndOpenPrint(disSummaryId) {
			if (window.opener) {
				window.close(); 
				} else {
					 document.body.style.display = 'none'; 
			    }
				openre(disSummaryId);
		 }
	function openre(disSummaryId) {
    document.getElementById("disSummaryId").value = disSummaryId;
    var url = 'dischargeSumDis.jsp?disSummaryId=' + disSummaryId;
    window.open(url, '_blank', 'scrollbars=yes,width=1300,height=650;');
		}
	    // END discharge summary print
			function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
			}	
		
			$(document).ready(function(){
				$("#deptId option[value='1525']").hide();
				var stamp = new Date();
				var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
				
				//document.getElementById("appointmentDate").value = currentDate;
				<% String medStatus="";
				String medDeathDate="";
				String fdDate="";
				
				 	if(request.getAttribute("patientId1")!=null){
					String pat = request.getAttribute("patientId1").toString();%>
					document.getElementById("patientId").value='<%=pat%>';
				<%	}if(request.getAttribute("episodeId1")!=null){
						String epi = request.getAttribute("episodeId1").toString(); //System.out.println("----epi-----"+epi);%>
						document.getElementById("episodeId").value='<%=epi%>';
						//banner start
					<%
						EpisodeDetailsTbl epiBean =(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",epi,0,0l);
						String patName	=	"";
						if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(epiBean.getPatientDetailsTbl().getPhotoIdCard());%>
						  createThumbNailForPhoto('<%=new String(patIdCardImage)%>');
						<%			}else{%>
							
							 if(document.getElementById("photoCard1").innerHTML==null){
							<%if(epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}%>
							}
							
							<%}%>
							
							
						<%long diffDays	=	0;
						if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getFirstName()!=null){
							patName=epiBean.getPatientDetailsTbl().getFirstName();
						}if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getLastName()!=null){
							patName=patName+" "+epiBean.getPatientDetailsTbl().getLastName();
						}%>
						document.getElementById("visitbanner").innerHTML				=	'<%=epiBean.getEpisodeId()%>';
						document.getElementById("patientId").value				=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patNamebanner").innerHTML			=	'<%=patName%>';
						 
						document.getElementById("patIdbanner").innerHTML				=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
					<%	if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getDob()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
								String completeAge = util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()));
								String yearsAge = "";
								String[] splited = completeAge.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									yearsAge = splited[0]+" "+splited[1];
								}else {
									yearsAge = "0 Years";
								}%>		
									document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
					<%	}	
						if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
							document.getElementById("genderbanner").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					<%	}if(epiBean.getPatientDetailsTbl()!=null && epiBean!=null){	
										 String	epp =	util.getPatientPayerType(epiBean.getPatientDetailsTbl().getPatientId(),epiBean.getEpisodeId());
										if(epp!=null && !epp.equals("")){	%>
										document.getElementById("categorybanner").innerHTML	='<%=epp%>';
									<%	}	
						}if(epiBean.getGeneratedTime()!= null) { %>
						document.getElementById("admDatebanner").innerHTML				=	'<%=sdfv1.format(epiBean.getGeneratedTime())%>';
				<%	}
				if( epiBean.getEpisodeType().equalsIgnoreCase("rtd")){
					String	rt =	util.getRTNo(epiBean.getPatientDetailsTbl().getPatientId());
										if(rt!=null && !rt.equals("")){%>
											document.getElementById("rtNo").innerHTML	='<%=rt%>';
										<%	}
				}
					String bedDetails	=	util.getBedDetailsForDietitianWL(epiBean.getPatientDetailsTbl().getPatientId(), epiBean.getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("roombanner").innerHTML			=	temp[0];
										document.getElementById("nurseStationbanner").innerHTML	=	temp[1];
								<%	}
								
								if(epiBean!=null ){ 
									   String patId="";
									   String epid="";
									   patId= epiBean.getPatientDetailsTbl().getPatientId();
									   epid=epiBean.getEpisodeId();
									   //System.out.println("--patient-"+patId);
									   //System.out.println("--episode-"+epid);
									
									String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
									 medStatus = util.getmedStatus(epiBean.getPatientDetailsTbl().getPatientId(),  epiBean.getEpisodeId());
									 fdDate=util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epid);
										//System.out.println("--fdDate-ss-"+fdDate);
									  if(medStatus!=null && medStatus.equals("Death") ){%>
											document.getElementById("status").value	=	'<%=medStatus%>';
									<%	  //System.out.println("-----medStatus--------"+medStatus+"----44444444444-------"+medStatus);
									  medDeathDate = util.getSingleColumnFromTblWithTwoConditions("deathDate", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
									  //System.out.println("-----medDeathDate--------"+medDeathDate);
									}									  
									 if(medDeathDate!=null && !medDeathDate.equals("") && epiBean.getEpisodeType().equalsIgnoreCase("ipd") ){ //System.out.println("---------medDeathDate-------------------");%>
											document.getElementById("disDatebanner").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDeathDate))%>';
										<%}else if(medDisDate!=null && !medDisDate.equals("") ){ //System.out.println("---------medcal-------------------");%>
											document.getElementById("disDatebanner").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate))%>';
										<%}else if(fdDate!=null && !fdDate.equals("")){ //System.out.println("--fdDate--"+fdDate);%>
											document.getElementById("disDatebanner").innerHTML = '<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fdDate))%>';
										<%}
										else{ //System.out.println("--------------current-------------");%>
											var stamp = new Date();
											var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
											document.getElementById("disDatebanner").innerHTML		=	currentDate;
									<%	}
									
								}
					}if(request.getAttribute("dischargeSummaryId")!=null){
				String disId = request.getAttribute("dischargeSummaryId").toString();%>
				document.getElementById("disSummaryId").value='<%=disId%>';	
				<%	}if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					//openre(document.getElementById("disSummaryId").value);
					closeMainAndOpenPrint(document.getElementById("disSummaryId").value);
					//window.opener.location.reload();
			<%	} 	String date="";
				//System.out.println("-------uu"+request.getAttribute("appointmentDate"));
					if(request.getAttribute("appointmentDate")!=null){
					
						 date=request.getAttribute("appointmentDate").toString();
					}%>
			
		              	document.getElementById("appointmentDate").value	=	'<%=date%>';
					 
		
				loadValues("");
				//$('.jqte-test').jqte();
			});
			function loadValues(text){
			<%	String resValue="";
				String resValue1="";
				if(request.getAttribute("savedDSBean")!=null){
					bean1 = (DischargeSummaryTbl)request.getAttribute("savedDSBean");
					if(bean1.getGeneratedDate()!=null){%>	
							document.getElementById("genDate").value		=	'<%=sdft.format(bean1.getGeneratedDate())%>';
					<% 	}if(bean1.getDisSummaryId()!=null){%>	
							document.getElementById("discdesc").value		=	'<%=bean1.getDiscdesc()%>';
					<% 	}if(bean1.getEpisodeDetailsTbl().getEpisodeId()!=null){%>	
							document.getElementById("episodeId").value		=	'<%=bean1.getEpisodeDetailsTbl().getEpisodeId()%>';
					
					<% 	}if(bean1.getGeneratedBy()!=null && !bean1.getGeneratedBy().equals("")){ %>
							document.getElementById("genBy").value=	'<%=bean1.getGeneratedBy()%>';
					<%  }else{ %>
							document.getElementById("genBy").value='';
					<% 	}if(bean1.getEmpDetailsTbl()!=null && bean1.getEmpDetailsTbl().getEmployeeId()!=null){ %>
							document.getElementById("consultingDoctor").value=	'<%=bean1.getEmpDetailsTbl().getEmployeeId()%>';
					<%  }else{ %>
							document.getElementById("consultingDoctor").value='';
					<% 	}
					if(bean1.getEmpDetailsTbl1()!=null && bean1.getEmpDetailsTbl1().getEmployeeId()!=null){ %>
							document.getElementById("consultingDoctor1").value=	'<%=bean1.getEmpDetailsTbl1().getEmployeeId()%>';
					<%  }else{ %>
							document.getElementById("consultingDoctor1").value='';
					<% 	}if(bean1.getEmpDetailsTbl2()!=null && bean1.getEmpDetailsTbl2().getEmployeeId()!=null ){ %>
							document.getElementById("consultingDoctor2").value=	'<%=bean1.getEmpDetailsTbl2().getEmployeeId()%>';
					<%  }else{ %>
							document.getElementById("consultingDoctor2").value='';
					<% 	}if(bean1.getMasterDepartmentTbl()!=null && bean1.getMasterDepartmentTbl().getDeptId()!=null ){ %>
							document.getElementById("deptId").value=	'<%=bean1.getMasterDepartmentTbl().getDeptId()%>';
					<%  }else{ %>
							document.getElementById("deptId").value='';
					<% 	}if(bean1.getMasterDepartmentTbl1()!=null && bean1.getMasterDepartmentTbl1().getDeptId()!=null){ %>
							document.getElementById("deptId1").value=	'<%=bean1.getMasterDepartmentTbl1().getDeptId()%>';
					<%  }else{ %>
							document.getElementById("deptId1").value='';
					<% 	}if(bean1.getMasterDepartmentTbl2()!=null && bean1.getMasterDepartmentTbl2().getDeptId()!=null){ %>
							document.getElementById("deptId2").value=	'<%=bean1.getMasterDepartmentTbl2().getDeptId()%>';
					<%  }else{ %>
							document.getElementById("deptId2").value='';
					<%  }if(bean1.getEditorData()!= null  && !bean1.getEditorData().equals("")) {
							resValue1	=	bean1.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
						} %>
						var temp1 = '<%=resValue1%>';
						//alert('<%=resValue1%>');
						document.getElementById('editorData').value =	temp1;
						document.getElementById('editorTable').style.display="table";
				<% 	} else if(request.getAttribute("savedPreviousDSBean")!=null){
						bean1 = (DischargeSummaryTbl)request.getAttribute("savedPreviousDSBean");
						if(bean1.getDiscdesc()!=null){%>	
								document.getElementById("discdesc").value		=	'<%=bean1.getDiscdesc()%>';
						<% 	}if(bean1.getEditorData()!= null  && !bean1.getEditorData().equals("")) {
								resValue1	=	bean1.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							} %>
							var temp1 = '<%=resValue1%>';
							//alert('<%=resValue1%>');
							document.getElementById('editorData').value =	temp1;
							document.getElementById('editorTable').style.display="table";
						<%
					}else {  
						if(request.getAttribute("dischSummBean")!=null){
							bean = (MasterDischargeSummaryTbl)request.getAttribute("dischSummBean");
							if(bean.getDisSummaryId()!=null){%>	
								document.getElementById("discdesc").value		=	'<%=bean.getDisSummaryId()%>';	
						<% 	}if(bean.getEditorData() != null  && !bean.getEditorData().equals("")) {
								resValue	=	bean.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							} %>
								var tempHistory = '<%=resValue%>';
								document.getElementById('editorData').value =	tempHistory;
								document.getElementById('editorTable').style.display="table";
					<% 	} 
					} %>
					//alert(bean1.getEpisodeDetailsTbl().getPatientDetailsTbl().getPhotoIdCard() != null);
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			}	
		</script>
</head>
<body>
	<div id="content">            
           <div id="wrapper">
		   <%if(form!=null && form.getEpisodeType()!=null && form.getEpisodeType().equalsIgnoreCase("ipd") && medStatus!=null && medStatus!="" && medStatus.equals("Death") && medDeathDate!=null && !medDeathDate.equals("") ){%>
			<div style="" id="titletxt">
				<h3>Death Summary</h3>    
			</div>
		  <% }else{%>
			   <div style="" id="titletxt">
				<h3>Discharge Summary</h3>    
			</div>
		   <%}%>
			<form name="saveForm" id="saveForm" action="DischargeSummaryCli.do" method="post">	
			<%	
					if(form!=null && form.getEpisodeType()!=null && form.getEpisodeType().equalsIgnoreCase("rtd")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<TR>
										<TD width="10%" align="left" >Patient Name</TD>
										<TD width="21%" align="left">:&nbsp;&nbsp;<strong><label id="patNamebanner" value=""></label></strong></TD>
										<TD width="10%" align="left">Patient ID</TD>
										<TD width="14%" align="left">:&nbsp;&nbsp;<strong><label id="patIdbanner" value=""></label></strong></a></TD>
										<TD width="10%" align="left">Visit ID</TD>
										<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visitbanner" value=""></label></strong></TD>
										<td width="20%" rowspan="4" align="right"><div id="photoCard1"  align="center"><img id="photoCard" width="80" height="80">
									</TR>
									<TR>
										<TD align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
										<TD align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="genderbanner" value=""></label></strong></TD>
										 <TD align="left">RT No</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="rtNo" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD align="left">Date of Admission</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="admDatebanner" value=""></label></strong></TD>
										<TD align="left">Patient Category</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="categorybanner" value=""></label></strong></TD>
										<TD align="left">Discharge Date</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD></TD>
									</TR>
								</table>
							</div>
						</td>
					</tr>
				</table>
				<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<TR>
										<TD width="10%" align="left" >Patient Name</TD>
										<TD width="21%" align="left">:&nbsp;&nbsp;<strong><label id="patNamebanner" value=""></label></strong></TD>
										<TD width="10%" align="left">Patient ID</TD>
										<TD width="14%" align="left">:&nbsp;&nbsp;<strong><label id="patIdbanner" value=""></label></strong></a></TD>
										<TD width="10%" align="left">Visit ID</TD>
										<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visitbanner" value=""></label></strong></TD>
										<td width="20%" rowspan="4" align="right"><div  id="photoCard1" align="center"><img id="photoCard" width="80" height="80">
									</TR>
									<TR>
										<TD align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
										<TD align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="genderbanner" value=""></label></strong></TD>
										<TD align="left" width="11%">Bed/Nursing Station</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="roombanner" value=""></label></strong> / <strong><label id="nurseStationbanner" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD align="left">Date of Admission</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="admDatebanner" value=""></label></strong></TD>
										<TD align="left">Patient Category</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="categorybanner" value=""></label></strong></TD>
										<%if(form!=null  && medStatus!=null && medStatus!="" && medStatus.equals("Death") && medDeathDate!=null && !medDeathDate.equals("") ){ //System.out.println("----dearth banner-----");%>
										<TD align="left">Death Date</TD>
										<%}else{%>
										<TD align="left">Discharge Date</TD>
										<%}%>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD></TD>
									</TR>
								</table>
							</div>
						</td>
					</tr>
				</table>
				<%}
				%>
				<table width="100%" border="0">
					<tr>
						<td width="100%"> 
							<table width="100%">
								<tbody>									
									 
									<tr>
							<td  width="10%" align="right">Discharge desc<span class="mandatory">*</span></td>
							<td  width="12%" ><select id="discdesc" name="discdesc"class="input_field_mdropdown validate[optional]"onchange="fetchData(this.value);">
								<option value="">Select</option>
			
			<% 					try {
									Hashtable ht		= 	util.getDischargeDescList(1);
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int id				=	0; 
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();	%>
											<option value="<%=id%>"> <%=desc%></option>					 
			<%							}
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								} 	%>
								</select>
							</td>
							<%	if( request.getAttribute("savedDSBean")==null ){ %>
							<td width="70%" ><input type="button" id="fetchprevious" name="fetchprevious" value="Copy Last DischargeSummary" onclick="fetchPreviousData();"></td>
						<%	}%>
						</tr> 
						</table>
						<table>
							<tr id="appointment">
						<!--<td ><fieldset class="step"><legend>Follow up date</legend></fieldset></td>-->
					</tr>
					<tr id="appiontmentTblRow">
						<td>
							<table id="appointmentTable" border="0" width="100%">
								
							</table>
							<input type="hidden" name="appointmentTableLength" id="appointmentTableLength" />
						</td>
					</tr>
					<tr>
						<td>
							<table width="100%" border="0">
								<tr id="appointmentBookRow">
								     <td align="left" >FollowUp Date<span class="mandatory">*</span></td>
									<td align="left">  <input type="text" name="appointmentDate" id="appointmentDate" class="input_field_medium validate[optional,custom[custdate]] text-input datepicker" readOnly /><!--<input type="button" name="appointmentButn" id="appointmentButn" value="Book Appointment" onclick="getBooKAppointment('<%=consultDocId%>','<%=patientId%>','<%=episodeId%>');"/><input type="button" name="butn" id="butn" value="Get Appointment Info" onclick="getScheduleDetailsOfPatient('<%=patientId%>');" /></td>!-->
									</tr>
								
							</table>
						</td>
					</tr>	
								</tbody>
							</table >
							<table>
							<tr id="consultDocDeptId">
							  <td align="right"><label id="speDeptChange" >Speciality</label></td>
					 		<td>
								<select id="deptId" name="deptId" class="input_field_mdropdown validate" onchange="getRoasterDocotrsList('consultingDoctor',this.value)">
									<option value="">Select</option>
				<% 					try {
										ArrayList listOfIds =	(ArrayList)dList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	dList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right"><label id="speDocChange" >Doctor</label></td>
							<td>
								<select id="consultingDoctor" name="consultingDoctor" class="input_field_mdropdown validate" >
									<option value="">Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)empList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	empList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						</table>
						<table>
						<tr id="consultDocDeptId1">
							<td align="right">Speciality</td>
					 		<td>
								<select id="deptId1" name="deptId1" class="input_field_medium" onchange="getRoasterDocotrsList('consultingDoctor1',this.value)">
									<option value="">&nbsp;&nbsp;&nbsp;Select</option>
				<% 					try {
										ArrayList listOfIds =	(ArrayList)dList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	dList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Doctor</td>
							<td>
								<select id="consultingDoctor1" name="consultingDoctor1" class="input_field_medium" >
									<option value="">&nbsp;&nbsp;&nbsp;Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)empList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	empList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						</table>
						<table  style="display:none">
						<tr id="consultDocDeptId2" >
							<td align="right">Speciality</td>
					 		<td>
								<select id="deptId2" name="deptId2" class="input_field_medium" onchange="getRoasterDocotrsList('consultingDoctor2',this.value)">
									<option value="">&nbsp;&nbsp;&nbsp;Select</option>
				<% 					try {
										ArrayList listOfIds =	(ArrayList)dList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	dList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Doctor</td>
							<td>
								<select id="consultingDoctor2" name="consultingDoctor2" class="input_field_medium" >
									<option value="">&nbsp;&nbsp;&nbsp;Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)empList.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	empList.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
							</table>
							
							 <table id="editorTable" width="100%" style="display:none">
								<tr>
									<td>
										<textarea name="editorData" id ="editorData" class="tinymce" rows="12" cols="80"></textarea>
									</td>
								</tr> 
							</table> 
							<table width="100%" align="left">
								<tbody>
									<tr>
								<%	if(request.getAttribute("savedDSBean")!=null){ 
								bean1 = (DischargeSummaryTbl)request.getAttribute("savedDSBean");
								if(bean1.getDisSummaryId()!=null){
								%>       
								        <td><input type="submit" id="update" name="update" value="Update" onclick="set('update1')"><input type="button" id="print" name="print" value="Print" onclick="openre('<%=bean1.getDisSummaryId()%>')"/></td>
								<%	}
								}else if(request.getAttribute("dischSummBean")!=null || request.getAttribute("savedPreviousDSBean")!=null){	%>	
									<td> <input type="submit" align="center" id="save" name="save" value="Save" onclick="set('save1')"/></td>
								<%}%>
								</tr>
									<tr>
											<input type="hidden" name="dispatch" id="dispatch"/>
											<input type="hidden" name="disSummaryId" id="disSummaryId" value='<%=bean1.getDisSummaryId()%>'/>
											<input type="hidden" name="patientId" id="patientId"/>
											<input type="hidden" name="episodeId" id="episodeId"/>
											<input type="hidden" name="episodeType" id="episodeType" value="<%=form.getEpisodeType()%>"/>
											<input type="hidden" name="scheduleId" id="scheduleId" value='<%=shedulingId%>'/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
				                            <input type="hidden" id="genTime"  name="genTime" value=""/>
				                            <input type="hidden" id="genBy"  name="genBy" value=""/>
											<input type="hidden" name="consultingDoctor" id="consultingDoctor"/>
											<input type="hidden" name="deptId" id="deptId"/>
											<input type="hidden" name="deptId1" id="deptId1"/>
											<input type="hidden" name="deptId2" id="deptId2"/>
											<input type="hidden" name="consultingDoctor2" id="consultingDoctor2"/>
											<input type="hidden" name="consultingDoctor1" id="consultingDoctor1"/>
											<input type="hidden" name="status" id="status" value=""/>
											
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>			
			</form>
		</div>
	</div>
</body>
