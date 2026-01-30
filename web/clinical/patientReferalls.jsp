<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" %>

<%@ page import="com.cgsl.neura.bean.OrganPatientHistoryTakenTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganPresentingComplaintsTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganDiagCancerOutsideTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganTreatIndexCancerTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientPastIllnessTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientLifestyleHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientMenstrualHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientObstetricHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientGeneralExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientChildBirthDtlsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodePayerPlanTbl" %>
 
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<% Utility util = Utility.getInstance(); 
ArrayList<OrganPatientHistoryTakenTbl> orgHisBeanList			=	new ArrayList<OrganPatientHistoryTakenTbl>();
ArrayList<OrganPresentingComplaintsTbl> orgPreComBeanList		=	new ArrayList<OrganPresentingComplaintsTbl>();
ArrayList<OrganDiagCancerOutsideTbl> orgDiaCanBeanList			=	new ArrayList<OrganDiagCancerOutsideTbl>(); 
ArrayList<OrganTreatIndexCancerTbl>	orgTreatIndBeanList			=	new ArrayList<OrganTreatIndexCancerTbl>(); 
ArrayList<OrganPatientHistoryTbl>	orgPatHisBeanList			=	new ArrayList<OrganPatientHistoryTbl>(); 
ArrayList<OrganPatientPastIllnessTbl>	orgPatPastillBeanList	=	new ArrayList<OrganPatientPastIllnessTbl>(); 
ArrayList<OrganPatientLifestyleHistoryTbl> lifeStyleList		=	new ArrayList<OrganPatientLifestyleHistoryTbl>(); 
ArrayList<OrganPatientMenstrualHistoryTbl> pmhList 				=	new ArrayList<OrganPatientMenstrualHistoryTbl>(); 
ArrayList<OrganPatientObstetricHistoryTbl> pobList 				=	new ArrayList<OrganPatientObstetricHistoryTbl>(); 
ArrayList<OrganPatientGeneralExaminationTbl> genExaminationList	=	new ArrayList<OrganPatientGeneralExaminationTbl>(); 
ArrayList<OrganPatientChildBirthDtlsTbl> patBirthList 			=	new ArrayList<OrganPatientChildBirthDtlsTbl>(); 
SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");%>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="epiReqForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" /> 

<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" scope="page" />
<jsp:useBean id="otShedulingForm" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" />
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" /> 
<jsp:useBean id="epPlan" class="com.cgsl.neura.bean.EpisodePayerPlanTbl" scope="page" /> 
	<head>
	<style>
		.underline {
			text-decoration: underline;
		}
		.test {
			border: 1px solid #000000;
		}
		tr.border{
			outline: thin solid;
		}
	</style>
		
		<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/patientorgans.js"></script>		
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script type="text/javascript" src="js/jquery2.min.js" ></script>		
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script src="js/clinicalScript.js"></script>		
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	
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
		<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
		<script language="javaScript" type="text/javascript" src="js/doctorClinicalRecordDashboardScript.js"></script>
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
		
		
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
					$(function() {
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#startTime').timepicker();
			});
			$(function() {
				$('#datecomp').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#startTime').timepicker();
			});
			function dynCalendar(i) {
				$('#diagCanDate'+i).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			}
			function mycalendar(i) {
				$('#reportdate'+i).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			 }
			 function mycalendar1(i) {
				$('#priordate'+i).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			 }
			function set(target){
				var formStatus=$('#saveForm').validationEngine('validate');	
				if(formStatus) {
					document.saveForm.dispatch.value=target;
				}
			}
			
			var pc=0;
			var dc=0;
			var to=0;
			var fh=0;
			var cc=0;
			function loadValues() {
				
			<%	SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("epibean")!=null){
					epiReqForm 	=	(EpisodeDetailsTbl)request.getAttribute("epibean");
						
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=epiReqForm.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patId").value	=	'<%=epiReqForm.getPatientDetailsTbl().getPatientId()%>';
						
				<%	}
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(epiReqForm.getPatientDetailsTbl())%>';
						document.getElementById("patientName").value		=	'<%=util.getPatientFullName(epiReqForm.getPatientDetailsTbl())%>';
				<%	}
					if(epiReqForm!=null && epiReqForm.getEpisodeId()!=null){%>
					    document.getElementById('visit').innerHTML	=	'<%=epiReqForm.getEpisodeId()%>';
						document.getElementById("episodeId").value		=	'<%=epiReqForm.getEpisodeId()%>';
						
				<%	}
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
						String completeAge = util.convertDatetoAge(sdfDate2.format(epiReqForm.getPatientDetailsTbl().getDob()));
						String yearsAge = "";
						String[] splited = completeAge.split("\\s+");
						if(splited.length>=2){
							yearsAge = splited[0]+" "+splited[1];
						}else {
							yearsAge = "0 Years";
						}%>		
						document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
				<%	}	
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						String gender	=	epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						if(!gender.equals("Male")){%>
					<%	}%>						
						document.getElementById("gender").innerHTML		=	'<%=epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}if(epiReqForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=upSdf.format(epiReqForm.getPatientDetailsTbl().getGeneratedDate())%>';	
				<%}	%>
					
						
			<%	}String category="";
				 if(request.getAttribute("payrCategory")!= null && !request.getAttribute("payrCategory").equals("")){
				  category = request.getAttribute("payrCategory").toString();%>
				  document.getElementById("payrCategory").innerHTML       =   '<%=category%>';				
			<%  }%>
			}
			
		
		
			<%
	Integer departIdOfEncounter=0;%>
	$(document).ready(function() {
		
	
	<%			
	if(request.getAttribute("epsBean") != null) {
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("epsBean");	
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getPatientId()!=null){	 %>
					document.getElementById("patientId").value	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patId").innerHTML	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
			<%	}if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl().getMasterTitleTbl()!=null && epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						doctorName = epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(epForm.getEmpDetailsTbl().getFirstName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getFirstName();
					}
					if(epForm.getEmpDetailsTbl().getMiddleName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getMiddleName();
					}
					if(epForm.getEmpDetailsTbl().getLastName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getLastName();
					}%>
					document.getElementById("fromDoctorName").value		    =	'<%=doctorName%>';
					document.getElementById("fromDoctorId").value		    =	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("fromSpecialityName").value		=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';
					document.getElementById("fromSpecialityId").value		=	'<%=epForm.getMasterDepartmentTbl().getDeptId()%>';
					document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
				<%}if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null ){%>	
					document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
					//document.getElementById("patientName").value		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
			<%	}
				if(epForm!=null && epForm.getEpisodeId()!=null){%>
					document.getElementById('visit').innerHTML	=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeId").value		=	'<%=epForm.getEpisodeId()%>';
					
			<%	}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
					String completeAge = util.convertDatetoAge(sdfDate2.format(epForm.getPatientDetailsTbl().getDob()));
					String yearsAge = "";
					String[] splited = completeAge.split("\\s+");
					if(splited.length>=2){
						yearsAge = splited[0]+" "+splited[1];
					}else {
						yearsAge = "0 Years";
					}%>		
					document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
			<%	}	
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
					String gender	=	epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					%>						
					document.getElementById("gender").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
			<%	}if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMaritalStatus()!=null){%>
					//document.getElementById("maritalStatus").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMaritalStatus()%>';
			<%	} %>
			<%-- if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						//document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
	<%			}else{
					if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
						//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
						photoCard.setAttribute("src", "images/femaleImage.jpeg");
	<%				} else {%>
						photoCard.setAttribute("src", "images/maleImage.jpeg");
	<%				}
				} --%>	
				document.getElementById("episodeType").value	=	'<%=epForm.getEpisodeType()%>';
		<%	}%>
		refferalSearch();
	});
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			$('#referralSave').live('click', function (event) {
								var flag = $("#refferalSaveForm").validationEngine('validate');
								if(flag){
									var consDocFeeVal ="";
									if(document.getElementById("consDocFee").checked){
										consDocFeeVal = "1";
									}
									if(document.getElementById('toSpecialityId').value!="" && document.getElementById('toDoctorId').value!="" && document.getElementById('fromSpecialityId').value!="" && document.getElementById('fromDoctorId').value!=""){
										document.getElementById("referralSave").disabled = true;
										var patId=document.getElementById('patientId').value;
										var epdId=document.getElementById('episodeId').value;
										var tatId=document.getElementById('tatId').value;
										var epdType=document.getElementById('episodeType').value;	
											 var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveReferralData&patientId="+patId+"&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId+"&patientName="+document.getElementById("patName").innerHTML+"&primarySpeciality="+document.getElementById("speciality").innerHTML+"&consltDocFee="+consDocFeeVal,$( "#refferalSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	$('#refferalSaveForm')[0].reset();
																	$( "#fromDoctorName" ).attr( "disabled",true);
																	$( "#toDoctorName" ).attr( "disabled",true);
																	refferalSearch();
																	getReferralData();
																	jQuery.blockUI( { 
																		theme:     true, 
																		title:    'Referral Save', 
																		message:  responseText, 
																		timeout:   2000 
																	});
																	document.getElementById("referralSave").disabled = false;
																})  
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Referral Save', 
											message:  'Please select speciality and doctor', 
											timeout:   2000 
										});
									}
								}
									
							});
				$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
							
								$( "#fromSpecialityName" ).autocomplete({
									minLength: 3,
									source: "ajaxAction.do?dispatch=searchSpecialities",
									select: function( event, ui ) {
										$( "#fromSpecialityName" ).val( ui.item.name);
										$( "#fromSpecialityId" ).val( ui.item.id);
										$( "#fromDoctorName" ).attr( "disabled",false);
										document.getElementById("fromSpecialityName").readOnly=true;
										return false;
									},
									change: function( event, ui ) {
										if(ui.item==null){
											document.getElementById("fromSpecialityName").value='';
											document.getElementById("fromSpecialityId").value='';
											return false;
										}else{
											document.getElementById("fromSpecialityName").readOnly=true;
										}
									}
								}).keyup(function() {
									var isValid = false;
									for (i in validOptions) {
										if (this.value.includes(validOptions[i])) {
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
									.append( "<a>" + item.code +"-"+item.name+"</a>" )
									.appendTo( ul );
									
								};	
							});
							

				$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
								$( "#fromDoctorName" ).focus(function() {
									$( "#fromDoctorName" ).autocomplete({
										minLength: 3,
										source: "ajaxAction.do?dispatch=searchDoctorBySpecialityId&specialityId="+$( "#fromSpecialityId" ).val()+"",
										select: function( event, ui ) {
											$( "#fromDoctorName" ).val( ui.item.name);
											$( "#fromDoctorId" ).val( ui.item.id);
											document.getElementById("fromDoctorName").readOnly=true;
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("fromDoctorName").value='';
												document.getElementById("fromDoctorId").value='';
												return false;
											}else{
												document.getElementById("fromDoctorName").readOnly=true;
											}
										}
									}).keyup(function() {
										var isValid = false;
										for (i in validOptions) {
											if (this.value.includes(validOptions[i])) {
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
										.append( "<a>" +item.name+"</a>" )
										.appendTo( ul );
										
									};
								});
							});
							$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
								$( "#toSpecialityName" ).autocomplete({
									minLength: 3,
									source: "ajaxAction.do?dispatch=searchSpecialities",
									select: function( event, ui ) {
										$( "#toSpecialityName" ).val( ui.item.name);
										$( "#toSpecialityId" ).val( ui.item.id);
										$( "#toDoctorName" ).attr( "disabled",false);
										document.getElementById("toSpecialityName").readOnly=true;
										return false;
									},
									change: function( event, ui ) {
										if(ui.item==null){
											document.getElementById("toSpecialityName").value='';
											document.getElementById("toSpecialityId").value='';
											return false;
										}else{
											document.getElementById("toSpecialityName").readOnly=true;
										}
									}
								}).keyup(function() {
									var isValid = false;
									for (i in validOptions) {
										if (this.value.includes(validOptions[i])) {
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
									.append( "<a>" + item.code +"-"+item.name+"</a>" )
									.appendTo( ul );
									
								};	
							});


							$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
								$( "#toDoctorName" ).focus(function() {
									$( "#toDoctorName" ).autocomplete({
										minLength: 3,
										source: "ajaxAction.do?dispatch=searchDoctorBySpecialityId&specialityId="+$( "#toSpecialityId" ).val()+"",
										select: function( event, ui ) {
											$( "#toDoctorName" ).val( ui.item.name);
											$( "#toDoctorId" ).val( ui.item.id);
											document.getElementById("toDoctorName").readOnly=true;
											getDoctorAvailStatus(ui.item.id);
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("toDoctorName").value='';
												document.getElementById("toDoctorId").value='';
												return false;
											}else{
												document.getElementById("toDoctorName").readOnly=true;
											}
										}
									}).keyup(function() {
										var isValid = false;
										for (i in validOptions) {
											if (this.value.includes(validOptions[i])) {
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
										.append( "<a>" +item.name+"</a>" )
										.appendTo( ul );
										
									};
								});
							});		

							function getDoctorAvailStatus(empId){
							}
							var reffTable;
							function refferalSearch(){
								var patId=document.getElementById('patientId').value;
								var reffTable1 = $("#referralDetails").dataTable();
								reffTable1.fnDestroy();
								reffTable	=	$("#referralDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchRefferals&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": false,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
										
									}],
									"fnInitComplete"  : function () {$('#check_all_ref').click( function() {$('input', reffTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								reffTable.fnSetColumnVis( 7, false );
								reffTable.fnSetColumnVis( 8, false );
								reffTable.fnSetColumnVis( 9, false );
								reffTable.fnSetColumnVis( 10, false );
								reffTable.fnSetColumnVis( 11, false );
							}
							
							$('#referralSummaryId').live('click', function (event) {
								refferalSearch();
							});
							$('#fromSpecialityBtn').live('click', function (event) {
								document.getElementById('fromSpecialityId').value="";
								document.getElementById('fromSpecialityName').value="";
								document.getElementById('fromSpecialityName').readOnly=false;
								document.getElementById('fromDoctorId').value="";
								document.getElementById('fromDoctorName').value="";
								document.getElementById('fromDoctorName').readOnly=false;
								$( "#fromDoctorName" ).attr( "disabled",true);
							});
							
							$('#fromDoctorBtn').live('click', function (event) {
								document.getElementById('fromDoctorId').value="";
								document.getElementById('fromDoctorName').value="";
								document.getElementById('fromDoctorName').readOnly=false;
							});
							
							$('#toSpecialityBtn').live('click', function (event) {
								document.getElementById('toSpecialityId').value="";
								document.getElementById('toSpecialityName').value="";
								document.getElementById('toSpecialityName').readOnly=false;
								document.getElementById('toDoctorId').value="";
								document.getElementById('toDoctorName').value="";
								document.getElementById('toDoctorName').readOnly=false;
								$( "#toDoctorName" ).attr( "disabled",true);
							});
							
							$('#toDoctorBtn').live('click', function (event) {
								document.getElementById('toDoctorId').value="";
								document.getElementById('toDoctorName').value="";
								document.getElementById('toDoctorName').readOnly=false;
							});
							$('#extraNotes').live('click', function (event) {
								var patId=document.getElementById('patientId').value;
								var epdId=document.getElementById('episodeId').value;	
								var url='bannerNotes.jsp?patientId='+patId+'&episodeId='+epdId;
										var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
							});




							
	</script>
	</head>
	<body>
	 	<div id="content">            
           <div>
				<table width="100%">
					<tr>
						<td height="10%" valign="top">
						<input type="hidden" name="patientId" id="patientId"/>
						<input type="hidden" id="episodeId" name="episodeId"/>
						<input type="hidden" id="tatId" name="tatId"/>
						<input type="hidden" name="encounterStatus" id="encounterStatus" value=""/>
						<input type="hidden" name="encounterDeptId" id="encounterDeptId" value=""/>
						<input type="hidden" id="episodeType" name="episodeType"/>
						<input type="hidden" id="consDoctorId" name="consDoctorId"/>
						<input type="hidden" id="consDoctorName" name="consDoctorName"/>
						<input type="hidden" id="dischargeDateTime" name="dischargeDateTime" value=""/>
						<input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/>
						<input type="hidden" id="admissionDateTime" name="admissionDateTime" value=""/>
						<input type="hidden" id="signOfUser" name="signOfUser" value=""/>
						<input type="hidden" id="signOftime" name="signOftime" value=""/>
						<input type="hidden" id="dispatch" name="dispatch">
						<input type="hidden" id="openingFrom" name="openingFrom" value="Clinical Record">
						<%	if(epForm!=null && epForm.getEpisodeType()!=null){
						if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc") || epForm.getEpisodeType().equalsIgnoreCase("rtd")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%" align="left">Patient Name</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td><td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Visit ID</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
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
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Visit Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
												<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" value=""></label></strong></td>
												</tr>
												<tr>
													<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
													<td><label id="dischargeDate" value="" style="display:none"></label></td>
													<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
													<td></td><td></td><td></td>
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
													<td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Visit ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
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
													<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" value=""></label></strong></td>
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
				<div id="container">
									<div id="demo_jui">
										<table id="referralDetails" class="display" width="100%">
											<thead>
												<tr>
													<th width="10%"><input type="checkbox" name="check_all_ref" id="check_all_ref" class="mainchecked"/></th>
													<th>Visit ID</th><th>From Speciality</th><th>From Doctor</th><th>To Speciality</th>
													<th>To Doctor </th><th>Remarks</th><th>Acknowledgement</th><th>From Speciality ID</th>
													<th>From Doctor ID</th><th>To Speciality ID</th><th>To Doctor ID</th><th>Recorded By</th><th>Recorded Date</th>
												</tr>
											</thead>
											<tbody> </tbody>
										</table>
									</div>
								</div>
				<form name="refferalSaveForm" id="refferalSaveForm">
				<TABLE>
									<tr>
										<td width="50%" valign="top">
											<table width="100%">
												<tr>
													<td colspan="2" align="center">From</td>
												</tr>
												<tr>
													<td align="right">Speciality</td>
													<td >
														<input type="text" class="input_field_medium" name="fromSpecialityName" id="fromSpecialityName" class="input_field_medium validate[required]"/>
														<input type="hidden" name="fromSpecialityId"  id="fromSpecialityId">
														<input type="button" id="fromSpecialityBtn" name="fromSpecialityBtn" value="Clear" />
													</td>
												</tr>
												<tr>
													<td align="right">Doctor</td>
													<td >
														<input type="text" class="input_field_medium" name="fromDoctorName"  id="fromDoctorName" class="input_field_medium validate[required]"/>
														<input type="hidden" name="fromDoctorId"  id="fromDoctorId">
														<input type="button" id="fromDoctorBtn" name="fromDoctorBtn" value="Clear" />
													</td>
												</tr>
												<tr>
													<td align="right">Referral Notes</td>
													<td ><textarea name="referralRemarks" id="referralRemarks" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
												</tr>
											</table>
										</td>
										<td width="50%" valign="top">
											<table width="100%">
												<tr >
													<td colspan="2" align="center">To</td>
												</tr>
												<tr>
													<td align="right">Speciality</td>
													<td >
														<input type="text" class="input_field_medium" name="toSpecialityName" id="toSpecialityName" class="input_field_medium validate[required]"/>
														<input type="hidden" name="toSpecialityId"  id="toSpecialityId">
														<input type="button" id="toSpecialityBtn" name="toSpecialityBtn" value="Clear" />	
													</td>
												</tr>
												<tr>
													<td align="right">Doctor</td>
													<td >
														<input type="text" class="input_field_medium" name="toDoctorName"  id="toDoctorName" class="input_field_medium validate[required]"/>
														<input type="hidden" name="toDoctorId"  id="toDoctorId">
														<input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" />
													</td>
												</tr>
												<tr id='referralRowID'>
												    <td align="right">With Fee (Uncheck Means No Fee)<input type="checkbox" id="consDocFee" name="consDocFee" ></td>
												</tr>
												<TR>
												<td align="center"><input type="button" name="referralSave" id="referralSave" value="Save"/></td>	
												</tr>
											</table>
										</td>
									</tr>
			</table>
			</form>
			</div>
			</div>
		</body>