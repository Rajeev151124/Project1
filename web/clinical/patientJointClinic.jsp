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

<%@ page import="com.cgsl.neura.bean.JointPatientCancerStagingTbl"%>
<%@ page import="com.cgsl.neura.bean.JointPatientInvestigationTreatmentReviewTbl"%>
<%@ page import="com.cgsl.neura.bean.JointPatientPlanOfCareTbl" %>
<%@ page import="com.cgsl.neura.bean.JointPatientPriorTreatmentTbl" %>
<%@ page import="com.cgsl.neura.bean.JointPatientTreatmentSummaryTbl" %>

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
<%@ page import="com.cgsl.neura.bean.PatientJointClinicTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsClobBlobTbl"%>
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


ArrayList<JointPatientCancerStagingTbl>	cancerStagingList	                  =	new ArrayList<JointPatientCancerStagingTbl>();
ArrayList<JointPatientInvestigationTreatmentReviewTbl>	treatmentReviewList	  = new ArrayList<JointPatientInvestigationTreatmentReviewTbl>();
ArrayList<JointPatientPlanOfCareTbl>	planOfCareList						  =	new ArrayList<JointPatientPlanOfCareTbl>();
ArrayList<JointPatientPriorTreatmentTbl>	priorTreatmentList				  =	new ArrayList<JointPatientPriorTreatmentTbl>();
ArrayList<JointPatientTreatmentSummaryTbl>	treatmentSummaryList			  =	new ArrayList<JointPatientTreatmentSummaryTbl>();	
SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");%>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="epiReqForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" /> 

<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" scope="page" />
<jsp:useBean id="otShedulingForm" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" /> 
<jsp:useBean id="boneBean" class="com.cgsl.neura.bean.PatientOrgansTbl" scope="page" />
<jsp:useBean id="patjointBean" class="com.cgsl.neura.bean.PatientJointClinicTbl" scope="page" />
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
		<script type="text/javascript" src="js/jquery-1.6.min.js" ></script>		
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script src="js/clinicalScript.js"></script>		
		<script src="autocompleteManager/jquery-1.8.3.js"></script>    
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
		<script src="autocompleteManager/jquery-1.8.3.js"></script>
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
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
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
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			 }
			 function mycalendar1(i) {
				$('#priordate'+i).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			 }
			function set(target){
				var formStatus=$('#saveForm').validationEngine('validate');
				$("input").removeAttr("disabled");
				if(formStatus) {
					document.saveForm.dispatch.value=target;
				}
			}
			
			var pc=0;
			var dc=0;
			var to=0;
			var fh=0;
			var cc=0;
			var it=0;
			function loadValues() {
				
			<%	SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				PatientDetailsClobBlobTbl beanBlob= null;
				if(request.getAttribute("epibean")!=null){
					epiReqForm 	=	(EpisodeDetailsTbl)request.getAttribute("epibean");
						
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getPatientId()!=null){	
						beanBlob			=	(PatientDetailsClobBlobTbl)util.getObject("PatientDetailsClobBlobTbl", "patientId", epiReqForm.getPatientDetailsTbl().getPatientId(), 0, 0l);
						%>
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
				<%	}if(beanBlob != null && beanBlob.getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(beanBlob.getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		        <%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		          <%}
					    }%>
				
			        <%	}%>
					
					<%	if(request.getAttribute("patjointBean")!=null ){
					patjointBean 	=	(PatientJointClinicTbl)request.getAttribute("patjointBean");%>
					document.getElementById("patientJointId").value	=	'<%=patjointBean.getPatientJointId()%>';
					document.getElementById("save").disabled	=	true;
					document.getElementById("update").disabled	=	false;
			<%	}%>
			<%	if(patjointBean.getInvestigationTreatmentReview()!=null){%>	
						<%if(request.getAttribute("treatmentReviewList")!=null){
							int ep = 1;
							treatmentReviewList 	=	(ArrayList<JointPatientInvestigationTreatmentReviewTbl>)request.getAttribute("treatmentReviewList");%>
							document.getElementById("invesTreatTbl").style		=	"table-row";
							document.getElementById("investreat").checked	=	true;
							document.getElementById("investreat").readonly	=	true;
							document.getElementById("investreat").disabled	=	true;
							document.getElementById('addIT').style				=	'table-row';
							document.getElementById("invesTreatTblLength").style		=	"table-row";
							<%for(JointPatientInvestigationTreatmentReviewTbl jointComplaintBeanList1:treatmentReviewList){%>
								addRowToInvesTreatTbl();
							<%	if(jointComplaintBeanList1.getInvestigation()!=null){%>	
									document.getElementById("investigation<%=ep%>").value		=	'<%=jointComplaintBeanList1.getInvestigation().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}
							    if(jointComplaintBeanList1.getReportDate()!=null){
									String DATE_FORMAT      =   "dd/MM/yyyy";
									java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
							        document.getElementById("reportdate<%=ep%>").value		=	'<%=sdf.format(jointComplaintBeanList1.getReportDate())%>';
					      <%	}
								if(jointComplaintBeanList1.getImpressionSignificantFindings()!=null){%>	
									document.getElementById("impression<%=ep%>").value		=	'<%=jointComplaintBeanList1.getImpressionSignificantFindings().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%}if(jointComplaintBeanList1.getJointPatientInvestigationId()!=null){%>	
										document.getElementById("jointPatientInvestigationId<%=ep%>").value = '<%=jointComplaintBeanList1.getJointPatientInvestigationId()%>';
							<%	}ep++;
								}
							}
						 } %>
					<% if(patjointBean.getCancerStaging()!=null && patjointBean.getCancerStaging()==1){%>
							document.getElementById("canceryes").checked	=	true;
							document.getElementById("canceryes").disabled	=	true;
							document.getElementById("cancerno").disabled	=	true;
				<%			if(request.getAttribute("cancerStagingList")!=null){
								cancerStagingList 	=	(ArrayList<JointPatientCancerStagingTbl>)request.getAttribute("cancerStagingList");%>
								document.getElementById("canceryes").style		=	"table-row";
				<%				for(JointPatientCancerStagingTbl cancerStagingList1:cancerStagingList){
									if(cancerStagingList1.getClinicalStaging()==1){%>	
										document.getElementById("clinclstaging").checked	=	true;
										document.getElementById("clinclstaging").disabled	=	true;
										document.getElementById("cancertbl").style			=	"table-row";
										document.getElementById("clinstaging").style		=	"table-row";
										document.getElementById("postsstaging").style		=	"table-row";
										document.getElementById("pathologystaging").style	=	"table-row";
										<%if(cancerStagingList1.getCt()!=null){%>
										document.getElementById("ct").value	=	'<%=cancerStagingList1.getCt().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
										<%if(cancerStagingList1.getCn()!=null){%>
										document.getElementById("cn").value	=	'<%=cancerStagingList1.getCn().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
										<%if(cancerStagingList1.getCm()!=null){%>
										document.getElementById("cm").value	=	'<%=cancerStagingList1.getCm().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
								<%}if(cancerStagingList1.getPostTreatmentStaging()==1 ){%>	
										document.getElementById("poststaging").checked	=	true;
										document.getElementById("poststaging").disabled	=	true;
										document.getElementById("cancertbl").style			=	"table-row";
										document.getElementById("clinstaging").style		=	"table-row";
										document.getElementById("postsstaging").style		=	"table-row";
										document.getElementById("pathologystaging").style	=	"table-row";
										<%if(cancerStagingList1.getYt()!=null){%>
										document.getElementById("yt").value	=	'<%=cancerStagingList1.getYt().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									    <%if(cancerStagingList1.getYn()!=null){%>
										document.getElementById("yn").value	=	'<%=cancerStagingList1.getYn().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
										<%if(cancerStagingList1.getYm()!=null){%>
										document.getElementById("ym").value	=	'<%=cancerStagingList1.getYm().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
								<%	}if(cancerStagingList1.getPathologyStaging()==1){%>	
										document.getElementById("pathstaging").checked		=	true;
										document.getElementById("pathstaging").disabled	=	true;
										document.getElementById("cancertbl").style			=	"table-row";
										document.getElementById("pathstaging").style		=	"table-row";
										document.getElementById("clinstaging").style		=	"table-row";
										document.getElementById("postsstaging").style		=	"table-row";
										document.getElementById("pathologystaging").style	=	"table-row";
										document.getElementById("pathologystaging1").style	=	"table-row";
									<%if(cancerStagingList1.getPt()!=null){%>
										document.getElementById("pt").value	='<%=cancerStagingList1.getPt().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%if(cancerStagingList1.getPn()!=null){%>
										document.getElementById("pn").value	='<%=cancerStagingList1.getPn().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%if(cancerStagingList1.getPm()!=null){%>
										document.getElementById("pm").value	='<%=cancerStagingList1.getPm().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%if(cancerStagingList1.getYpt()!=null){%>
										document.getElementById("ypt").value='<%=cancerStagingList1.getYpt().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%if(cancerStagingList1.getYpn()!=null){%>
										document.getElementById("ypn").value='<%=cancerStagingList1.getYpn().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%if(cancerStagingList1.getYpm()!=null){%>
										document.getElementById("ypm").value='<%=cancerStagingList1.getYpm().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%}%>
									<%}if(cancerStagingList1!=null){%>	
										document.getElementById("jointCancerStagingId").value = '<%=cancerStagingList1.getJointCancerStagingId()%>';
										<%	}
								}%>
				<%}
			    }else if(patjointBean.getCancerStaging()!=null && patjointBean.getCancerStaging()==0){%>
                  document.getElementById("cancerno").checked	=	true;
				<%}%>
		<%	if(patjointBean.getPriorTreatment()!=null){%>
						<% if(request.getAttribute("priorTreatmentList")!=null){
							int pp = 1;
							priorTreatmentList 	=	(ArrayList<JointPatientPriorTreatmentTbl>)request.getAttribute("priorTreatmentList");%>
							document.getElementById("priorTreatTbl").style		=	"table-row";
							document.getElementById("priortreat").checked	=	true;
							document.getElementById('priorTreatTblLength').style				=	'table-row';
							document.getElementById("priortreat").checked	=	true;
							document.getElementById("priortreat").readonly	=	true;
							document.getElementById("priortreat").disabled	=	true;
							document.getElementById('addPT').style				=	'table-row';
							<%for(JointPatientPriorTreatmentTbl priorTreatmentList1:priorTreatmentList){%>
								addRowToPriorTreatTbl();
							<%	if(priorTreatmentList1.getTreatmentModality()!=null){%>	
									document.getElementById("priormodality<%=pp%>").value		=	'<%=priorTreatmentList1.getTreatmentModality().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(priorTreatmentList1.getTreatmentDate()!=null){
									String DATE_FORMAT      =   "dd/MM/yyyy";
									java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
							        document.getElementById("priordate<%=pp%>").value		=	'<%=sdf.format(priorTreatmentList1.getTreatmentDate())%>';
					      <%	}if(priorTreatmentList1.getTreatmentDetails()!=null){%>	
									document.getElementById("priortreatmentdetails<%=pp%>").value		=	'<%=priorTreatmentList1.getTreatmentDetails().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
								<%}if(priorTreatmentList1.getJointPriorTreatmentId()!=null){%>	
									document.getElementById("jointPriorTreatmentId<%=pp%>").value = '<%=priorTreatmentList1.getJointPriorTreatmentId()%>';
							<%	}pp++;
								}
							}%>
				<%}	if(request.getAttribute("planOfCareList")!=null){
							planOfCareList 	=	(ArrayList<JointPatientPlanOfCareTbl>)request.getAttribute("planOfCareList");%>
					<% for(JointPatientPlanOfCareTbl planOfCareList1:planOfCareList){%>	
				<% if(planOfCareList1.getPlanOfCare()!=null){%>
						document.getElementById("jointplanofcare").value	=	'<%=planOfCareList1.getPlanOfCare().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%	}if(planOfCareList1.getRemarks()!=null){%>
						document.getElementById("plancaretext").value	=	'<%=planOfCareList1.getRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<% }if(planOfCareList1.getNewTreatmentPlan()==1){%>
								document.getElementById("newtreatplan").checked	=	true;
								document.getElementById("newtreatplan").disabled	=	true;
								document.getElementById("newtreatplan").style		=	"table-row";
								document.getElementById("newtreatplantext").style		=	"table-row";
								document.getElementById("newtreatplan").value	=	'<%=planOfCareList1.getNewTreatmentPlan()%>';
						<% }if(planOfCareList1.getNewTreatmentPlanReason()!=null){%>
								document.getElementById("newtreatplantext").style		=	"table-row";
						        document.getElementById("newtreatplantext").value	=	'<%=planOfCareList1.getNewTreatmentPlanReason()%>';
						<%	}if(planOfCareList1.getModificationOfExisting()==1){%>
								document.getElementById("modiftreat").checked	=	true;
								document.getElementById("modiftreat").disabled	=	true;
								document.getElementById("modiftreat").style		=	"table-row";
								document.getElementById("modiftreattext").style		=	"table-row";
								document.getElementById("modiftreat").value	=	'<%=planOfCareList1.getModificationOfExisting()%>';
						<%	}if(planOfCareList1.getModificationofExistingReason()!=null){%>
								document.getElementById("modiftreattext").style		=	"table-row";
								document.getElementById("modiftreattext").value	=	'<%=planOfCareList1.getModificationofExistingReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<% }if(planOfCareList1.getContinueExistingTreatment()==1){%>
								document.getElementById("contitreat").checked	=	true;
								document.getElementById("contitreat").disabled	=	true;
								document.getElementById("contitreat").style		=	"table-row";
								document.getElementById("contitreattext").style		=	"table-row";
								document.getElementById("contitreat").value	=	'<%=planOfCareList1.getContinueExistingTreatment()%>';
						<% }if(planOfCareList1.getContinueExistingTreatmentReason()!=null){%>	
								document.getElementById("contitreattext").style		=	"table-row";	
								document.getElementById("contitreattext").value	=	'<%=planOfCareList1.getContinueExistingTreatmentReason()%>';
						<%	}if(planOfCareList1.getTreatmentTobeStopped()==1){%>
								document.getElementById("treatstop").checked	=	true;
								document.getElementById("treatstop").disabled	=	true;
								document.getElementById("treatstop").style		=	"table-row";
								document.getElementById("treatstoptext").style		=	"table-row";
								document.getElementById("treatstop").value	=	'<%=planOfCareList1.getTreatmentTobeStopped()%>';
						<%	}if(planOfCareList1.getTreatmentTobeStoppedReason()!=null){%>
								document.getElementById("treatstoptext").style		=	"table-row";
								document.getElementById("treatstoptext").value	=	'<%=planOfCareList1.getTreatmentTobeStoppedReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	}if(planOfCareList1.getNoTreatment()==1){%>
								document.getElementById("notreat").checked	=	true;
								document.getElementById("notreat").disabled	=	true;
								document.getElementById("notreat").style		=	"table-row";
								document.getElementById("notreattext").style		=	"table-row";
								document.getElementById("notreat").value	=	'<%=planOfCareList1.getNoTreatment()%>';
						<%	}if(planOfCareList1.getNoTreatmentReason()!=null){%>
								document.getElementById("notreattext").style		=	"table-row";
								document.getElementById("notreattext").value	=	'<%=planOfCareList1.getNoTreatmentReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	} if(planOfCareList1.getTreatmentCompleted()==1){%>
								document.getElementById("treatcomp").checked	=	true;
								document.getElementById("treatcomp").disabled	=	true;
								document.getElementById("notreatcomp").disabled	=	true;
								document.getElementById("treatcomp").style		=	"table-row";
								document.getElementById("treatcomp").value	=	'<%=planOfCareList1.getTreatmentCompleted()%>';					
						<%	} if(planOfCareList1.getTreatmentCompleted()==2 && planOfCareList1.getTreatmentCompletedReason()!=null){%>
								document.getElementById("notreatcomp").checked	=	true;
								document.getElementById("notreatcomp").style		=	"table-row";
								document.getElementById("notreatcomptext").style		=	"table-row";
								document.getElementById("notreatcomp").value	=	'<%=planOfCareList1.getTreatmentCompleted()%>';
								document.getElementById("notreatcomptext").style		=	"table-row";		
								document.getElementById("notreatcomptext").value	=	'<%=planOfCareList1.getTreatmentCompletedReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	}else if(planOfCareList1.getTreatmentCompleted()==2 && planOfCareList1.getTreatmentCompletedReason()==null){%>
								document.getElementById("notreatcomp").checked	=	true;
								document.getElementById("notreatcomp").style		=	"table-row";
								document.getElementById("notreatcomptext").style		=	"table-row";
								document.getElementById("notreatcomp").value	=	'<%=planOfCareList1.getTreatmentCompleted()%>';
								document.getElementById("notreatcomptext").style		=	"table-row";
						<%	}if(planOfCareList1.getRadicalCurative()==1){%>
								document.getElementById("radicalcurative").checked	=	true;
								document.getElementById("radicalcurative").disabled	=	true;
								document.getElementById("radicalcurative").style		=	"table-row";
								document.getElementById("radicalcurativetext").style		=	"table-row";
								document.getElementById("radicalcurative").value	=	'<%=planOfCareList1.getRadicalCurative()%>';
						<%	}if(planOfCareList1.getRadicalCurativeReason()!=null){%>
								document.getElementById("radicalcurativetext").style		=	"table-row";		
								document.getElementById("radicalcurativetext").value	=	'<%=planOfCareList1.getRadicalCurativeReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	}if(planOfCareList1.getPalliativeSymptomatic()==1){%>
								document.getElementById("palliasympto").checked	=	true;
								document.getElementById("palliasympto").disabled	=	true;
								document.getElementById("palliasympto").style		=	"table-row";
								document.getElementById("palliasymptotext").style		=	"table-row";
								document.getElementById("palliasympto").value	=	'<%=planOfCareList1.getPalliativeSymptomatic()%>';
						<%	}if(planOfCareList1.getPalliativeSymptomaticReason()!=null){%>
								document.getElementById("palliasymptotext").style		=	"table-row";
								document.getElementById("palliasymptotext").value	=	'<%=planOfCareList1.getPalliativeSymptomaticReason().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%}if(planOfCareList1.getJointPlanOfCareId()!=null){%>	
								document.getElementById("jointPlanOfCareId").value = '<%=planOfCareList1.getJointPlanOfCareId()%>';
							<%	}
						}%>
				<%}	if(request.getAttribute("treatmentSummaryList")!=null){
							treatmentSummaryList 	=	(ArrayList<JointPatientTreatmentSummaryTbl>)request.getAttribute("treatmentSummaryList");%>
				<% for(JointPatientTreatmentSummaryTbl treatmentSummaryList1:treatmentSummaryList){%>	
				<% if(treatmentSummaryList1.getChemotherapy()!=null){%>
						document.getElementById("chemotherapytype").style		=	"table-row";
						document.getElementById("Chemotherapyname").style		=	"table-row";
						document.getElementById("chemotherapytype").value	=	'<%=treatmentSummaryList1.getChemotherapy()%>';
				<%if(treatmentSummaryList1.getChemotherapyRemarks()!=null){%>
						document.getElementById("Chemotherapyname").value	=	'<%=treatmentSummaryList1.getChemotherapyRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%}%>
				<%} if(treatmentSummaryList1.getSurgeryRemarks()!=null){%>
						document.getElementById("surgeryname").style		=	"table-row";
						document.getElementById("surgeryname").value	=	'<%=treatmentSummaryList1.getSurgeryRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%} if(treatmentSummaryList1.getRadiotherapy()!=null){%>
						document.getElementById("radiotherapytype").style		=	"table-row";
						document.getElementById("Radiotherapyname").style		=	"table-row";
						document.getElementById("radiotherapytype").value	=	'<%=treatmentSummaryList1.getRadiotherapy()%>';
				<%if(treatmentSummaryList1.getRadiotherapyRemarks()!=null){%>		
						document.getElementById("Radiotherapyname").value	=	'<%=treatmentSummaryList1.getRadiotherapyRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%}%>
				<%} if(treatmentSummaryList1.getAdditional()!=null){%>
						document.getElementById("additionaltype").style		=	"table-row";
						document.getElementById("additionalext").style		=	"table-row";
						document.getElementById("additionaltype").value	=	'<%=treatmentSummaryList1.getAdditional()%>';
				<% if(treatmentSummaryList1.getAdditionalRemarks()!=null){%>		
						document.getElementById("additionalext").value	=	'<%=treatmentSummaryList1.getAdditionalRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%}%>
				<%} if(treatmentSummaryList1.getTreatmentDetails()!=null){%>
						document.getElementById("treatdetails").style		=	"table-row";
						document.getElementById("treatdetails").value	=	'<%=treatmentSummaryList1.getTreatmentDetails().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%} if(treatmentSummaryList1.getDateOfCompletion()!=null){
						String DATE_FORMAT      =   "dd/MM/yyyy";
						java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
						document.getElementById("datecomp").value		=	'<%=sdf.format(treatmentSummaryList1.getDateOfCompletion())%>';
					
				<%} if(treatmentSummaryList1.getTumor()!=null){%>
						document.getElementById("tumor").style		=	"table-row";
						document.getElementById("tumor").value	=	'<%=treatmentSummaryList1.getTumor().replaceAll("'"," " )%>';
				<%}if(treatmentSummaryList1.getJointTreatmentSummaryId()!=null){%>	
								document.getElementById("jointTreatmentSummaryId").value = '<%=treatmentSummaryList1.getJointTreatmentSummaryId()%>';
							<%	}
				 } 
				 } %>
				
		}
		
			$(document).ready(function () {
					loadValues();
				$('#simple-menu').sidr();
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pre Anaesthesia Notes', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					self.close();
			<%	}String category="";
				 if(request.getAttribute("payrCategory")!= null && !request.getAttribute("payrCategory").equals("")){
				category = request.getAttribute("payrCategory").toString();%>
				document.getElementById("payrCategory").innerHTML       =   '<%=category%>';	
			<%  } %>
			});
			
			function tnm(type){
				var url='tnm.do?dispatch=fetch&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
				var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			}
			function rx(type){
				var url='rx.do?dispatch=fetchForRx&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
				var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			}
			function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		    }
			
		function getIcdCode(value){
			var id = "";
			var jqxhr = $.post("ajaxAction.do?dispatch=getIcdCodeMinorCode&icdcodeid="+value, {type: "data", success: function (data){} })
				.done(function(responseText) {
					if(responseText!= null && responseText !="") {
						var columns = responseText.split(",");
						id=columns[0];
						document.getElementById("icdcodeiddesc").value = columns[1];
					}
				})
		}	
		
		function openGridForServices(id){
			var url='orderGridSFS.jsp?serviceCat='+id+'&patientID='+$('#patientID').val()+'&episodeID='+$('#episodeID').val();
			var targetWin = showModalDialog(url,'123','overflow:auto;scrollbars=yes;dialogWidth:500; dialogHeight:500;');
		}
		
		function changeIcon(){
			if(document.getElementById('imgVal').value=="1"){
				document.getElementById('toggleMenu').src="images/rewind.png";
				document.getElementById('imgVal').value="0";
			}	
			else{
				document.getElementById('toggleMenu').src="images/fastforward.png";
				document.getElementById('imgVal').value="1";
			}	
		}
		
		function addRowToHeadNeckTable() {
			var mlastRow=document.getElementById('headNeckTbl').rows.length-1;
			var tbl = document.getElementById('headNeckTbl');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
			$(row).addClass('hder'); 
			
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No');
				cell0.appendChild(textNode);
				
				var cell1 = row.insertCell(1);
				var textNode = document.createTextNode('Site');
				cell1.appendChild(textNode);
				
				var cell2 = row.insertCell(2);
				var textNode = document.createTextNode('Sub Site');
				cell2.appendChild(textNode);
				
				var cell3 = row.insertCell(3);
				var textNode = document.createTextNode('Laterility');
				cell3.appendChild(textNode);
				
				var cell4 = row.insertCell(4);
				var textNode = document.createTextNode('Size (in cm)');
				cell4.appendChild(textNode);
				
				var cell5 = row.insertCell(5);
				var textNode = document.createTextNode('Type Of growth');
				cell5.appendChild(textNode);
				
				var cell6 = row.insertCell(6);
				var textNode = document.createTextNode('Consistency');
				cell6.appendChild(textNode);
				
				var cell7 = row.insertCell(7);
				var textNode = document.createTextNode('Extent Of growth-Mucosa');
				cell7.appendChild(textNode);
				
				var cell8 = row.insertCell(8);
				var textNode = document.createTextNode('Extent Of growth-Soft Tissue');
				cell8.appendChild(textNode);
				
				var cell9 = row.insertCell(9);
				var textNode = document.createTextNode('Extent Of growth-Bone');
				cell9.appendChild(textNode);
				
				var cell10 = row.insertCell(10);
				var textNode = document.createTextNode('Extent Of growth-Skin');
				cell10.appendChild(textNode);
				
				var cell11 = row.insertCell(11);
				var textNode = document.createTextNode('Extent Of growth-Muscle');
				cell11.appendChild(textNode);
				
				var cell12 = row.insertCell(12);
				var textNode = document.createTextNode('Delete');
				cell12.appendChild(textNode);
				
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('headNeckTblLength').value=iteration;
			if(mlastRow>=0){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(iteration);
				cell0.appendChild(textNode);					
						
				var cell1 = row.insertCell(1);
				var el1h 		= 	document.createElement('SELECT');
				el1h.name 		= 	'mainSite' + iteration;
				el1h.id 		= 	'mainSite' + iteration;
				el1h.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1h.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getHeadNeckSiteList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1h.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				el1h.onchange=function(){getSites(this.value,'subSite'+iteration)};
				cell1.appendChild(el1h);

				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'organHeadNeckId' + iteration;
				el2h.id = 'organHeadNeckId' + iteration;
				cell1.appendChild(el2h);

				var cell2 = row.insertCell(2);
				var el2 = document.createElement('SELECT');
				el2.name 		= 	'subSite' + iteration;
				el2.id 			= 	'subSite' + iteration;
				el2.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getHeadNeckSubSiteList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el2.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
				el3.type="text";
				el3.id="headnecklaterility"+ iteration;
				el3.name="headnecklaterility"+ iteration;
				el3.value="";
				cell3.appendChild(el3);	
				
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('input');
				el4.type="text";
				el4.id="headnecksizeincm"+ iteration;
				el4.name="headnecksizeincm"+ iteration;
				el4.value="";
				cell4.appendChild(el4);	
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT');
				el5.id="headnecktypeofgrowth"+ iteration;
				el5.name="headnecktypeofgrowth"+ iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="Ulcero-Proliferative"; 
				objOption1.value="ulceroproliferative";
				el5.options.add(objOption1)
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Ulcerative"; 
				objOption2.value="ulcerative";
				el5.options.add(objOption2)
				var objOption3 = document.createElement('option') ;  
				objOption3.text="Verrucous"; 
				objOption3.value="verrucous";
				el5.options.add(objOption3)
				var objOption4 = document.createElement('option') ;  
				objOption4.text="Infiltrative"; 
				objOption4.value="infiltrative";
				el5.options.add(objOption4)
				var objOption5 = document.createElement('option') ;  
				objOption5.text="Non-Ulcerative"; 
				objOption5.value="nonulcerative";
				el5.options.add(objOption5)
				cell5.appendChild(el5);
				
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('SELECT');
				el6.id="headneckconsistency"+ iteration;
				el6.name="headneckconsistency"+ iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="Hard"; 
				objOption1.value="hard";
				el6.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Firm"; 
				objOption2.value="firm";
				el6.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="Soft"; 
				objOption3.value="soft";
				el6.options.add(objOption3) 
				cell6.appendChild(el6);
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type="checkbox";
				el7.id="headneckmucosa"+ iteration;
				el7.name="headneckmucosa"+ iteration;
				el7.value="";
				cell7.appendChild(el7);
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('input');
				el8.type="checkbox";
				el8.id="headnecksofttissue"+ iteration;
				el8.name="headnecksofttissue"+ iteration;
				el8.value="";
				cell8.appendChild(el8);
				var cell9 = row.insertCell(9);
				var el9 = document.createElement('input');
				el9.type="checkbox";
				el9.id="headneckbone"+ iteration;
				el9.name="headneckbone"+ iteration;
				el9.value="";
				cell9.appendChild(el9);
				var cell10 = row.insertCell(10);
				var el10 = document.createElement('input');
				el10.type="checkbox";
				el10.id="headneckskin"+ iteration;
				el10.name="headneckskin"+ iteration;
				el10.value="";
				cell10.appendChild(el10);
				var cell11 = row.insertCell(11);
				var el11 = document.createElement('input');
				el11.type="checkbox";
				el11.id="headneckmuscle"+ iteration;
				el11.name="headneckmuscle"+ iteration;
				el11.value="";
				cell11.appendChild(el11);
				var cell12 = row.insertCell(12);
				var el12h = document.createElement('img');
				el12h.id = iteration;
				el12h.name = 'headNeckDel'+iteration;
				el12h.src="images/delete.png";
				el12h.onclick = function(event){deleteRecordFromHeadNeckTable(event.target.id)};
				cell12.appendChild(el12h);
			}
		}
		function deleteRecordFromHeadNeckTable(event) {
			var index= event;
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
						},
						Yes: function () {
							var tbl 		= 	document.getElementById('headNeckTbl');
							var length  	= 	tbl.rows.length;
							if(length>1){
								document.getElementById("headNeckTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										
										document.getElementById('rateTypeId' + i).id				=	'rateTypeId' + j;
										document.getElementById('rateTypeId' + j).name			=	'rateTypeId' + j;
										document.getElementById('rateTypeId' + i).id		=	'rateTypeId' + j;
										document.getElementById('rateTypeId' + j).name	=	'rateTypeId' + j;
										
										document.getElementById('headnecklaterility' + i).id	=	'headnecklaterility' + j;
										document.getElementById('headnecklaterility' + j).name=	'headnecklaterility' + j;											
										
										document.getElementById('headnecksizeincm' + i).id	=	'headnecksizeincm' + j;
										document.getElementById('headnecksizeincm' + j).name=	'headnecksizeincm' + j;		
										
										document.getElementById('headnecktypeofgrowth' + i).id	=	'headnecktypeofgrowth' + j;
										document.getElementById('headnecktypeofgrowth' + j).name=	'headnecktypeofgrowth' + j;		
										
										document.getElementById('headneckconsistency' + i).id	=	'headneckconsistency' + j;
										document.getElementById('headneckconsistency' + j).name=	'headneckconsistency' + j;		
										
										document.getElementById('headneckmucosa' + i).id	=	'headneckmucosa' + j;
										document.getElementById('headneckmucosa' + j).name=	'headneckmucosa' + j;		
										
										document.getElementById('headnecksofttissue' + i).id	=	'headnecksofttissue' + j;
										document.getElementById('headnecksofttissue' + j).name=	'headnecksofttissue' + j;		
										
										document.getElementById('headneckbone' + i).id	=	'headneckbone' + j;
										document.getElementById('headneckbone' + j).name=	'headneckbone' + j;		
										
										document.getElementById('headneckskin' + i).id	=	'headneckskin' + j;
										document.getElementById('headneckskin' + j).name=	'headneckskin' + j;		
										
										
										document.getElementById('headneckmuscle' + i).id	=	'headneckmuscle' + j;
										document.getElementById('headneckmuscle' + j).name=	'headneckmuscle' + j;		
										
										document.getElementById(i).id							=	j;
										document.getElementById(j).name							=	'headNeckDel' + j;
										document.getElementById(j).onclick						=	function(event){deleteRecordFromHeadNeckTable(event.target.id)};
									}(i));
								}
								document.getElementById('headNeckTblLength').value				=	length-2;
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('headNeckTblLength').value != 0){
							document.getElementById(index).onclick			=	function(event){deleteRecordFromHeadNeckTable(event.target.id)};
						}
					}
				});
			}
		
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3 id="titletxt1">Joint Clinic Form</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="PatientOrgans.do" method="post">
				<table width="100%" border="0">
				<% if(epiReqForm!=null && epiReqForm.getEpisodeType()!=null){
					                   	if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd"))&& category.equals("CASH")){%>
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner1" class="patientBanner1">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<%}else if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd") )&& (category.equalsIgnoreCase("ARS") || category.equalsIgnoreCase("ARSAP") || category.equalsIgnoreCase("ARSTG") ))  {%>
                       <table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner2" class="patientBanner2">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>	
		           <%			}
           	                 else if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd")) && category!="ARS" && category!="ARSAP" && category!="ARSTG" && category!="CASH"  )   {%>					
		         	  <table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner3" class="patientBanner3">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
						 <%			}	}%>	
							 <%	if(epiReqForm!=null && epiReqForm.getEpisodeType()!=null){
			                   if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg")) && category.equals("CASH")){%>
                     <table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner1" class="patientBanner1">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					 <%}else if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg"))&& (category.equalsIgnoreCase("ARS") ||category.equalsIgnoreCase("ARSAP") || category.equalsIgnoreCase("ARSTG") ))  {%>
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner2" class="patientBanner2">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					   <%   }  
                      	    else if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg"))  && category!="ARS" && category!="ARSAP" && category!="ARSTG" && category!="CASH"  )   {%>
						<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner3" class="patientBanner3">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										
										<td></td><td><input type="hidden" id="visit"></td>
										<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>Registration Date </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dateOfAdmission" name="dateOfAdmission" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<%	}} %>
						<table width="100%" border="0">
						<tr>
							<td>									
								<h3>INVESTIGATION/TREATMENT REVIEW &nbsp;<input type="checkbox" name="investreat" id="investreat" onchange="hideInvesTreatTbl()" ></h3>
							</td>
						</tr>
						<tr>
							<td>
								<table  id="invesTreatTbl" border="0" width="100%"></table>
								<input type="hidden" name="invesTreatTblLength" id="invesTreatTblLength" />
								<input type="button" id="addIT" name="addIT" value="Add Row" onclick="addRowToInvesTreatTbl();" style="display:none" />
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td>									
								<h3>CANCER &nbsp;<input type="checkbox" name="cancerno" id="cancerno" onchange="hideCancerTbl1()">No<input type="checkbox" name="canceryes" id="canceryes" onchange="hideCancerTbl()">Yes
							</td>
						</tr>
					</table>
					<table width="100%" class="test" id="cancertbl" name="cancertbl" style="display:none">
						<tr>
							<td>									
								<h3>CLINICAL STAGING &nbsp;</hr><input type="checkbox" name="clinclstaging" id="clinclstaging" value ="1" onchange="hideClinicalstaging()">
							</td>
						</tr>
						<tr  id="clinstaging" style="display:none" >
							<td>									
								<h3>cT&nbsp;<input type="text" id="ct"  name="ct"  maxlength="300"/>
							</td>
							<td>									
								<h3>N&nbsp;<input type="text" id="cn"  name="cn"   maxlength="300"/>
							</td>
							<td>									
								<h3>M&nbsp;<input type="text"  id="cm"  name="cm"  maxlength="300"/>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>POST TREATMENT STAGING &nbsp;</hr><input type="checkbox" name="poststaging" id="poststaging" value ="1" onchange="hidePoststaging()">
							</td>
						</tr>
						<tr  id="postsstaging" style="display:none" >
							<td>									
								<h3>yT&nbsp;<input type="text"  id="yt"  name="yt"   maxlength="300"/>
							</td>
							<td>									
								<h3>N&nbsp;<input type="text"  name="yn" id="yn"   maxlength="300"/>
							</td>
							<td>									
								<h3>M&nbsp;<input type="text" name="ym" id="ym"    maxlength="300"/>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>PATHOLOGY&nbsp;
							</td>
						</tr>
						<tr>
							<td>									
								<h3>PATHOLOGY STAGING &nbsp;</hr><input type="checkbox" name="pathstaging" id="pathstaging" value ="1" onchange="hidePathstaging()">
							</td>
						</tr>
						<tr id="pathologystaging" style="display:none" >
							<td>									
								<h3>pT&nbsp;<input type="text" name="pt" id="pt"  maxlength="300"/>
							</td>
							<td>									
								<h3>N&nbsp;<input type="text" name="pn" id="pn"   maxlength="300"/>
							</td>
							<td>									
								<h3>M&nbsp;<input type="text" name="pm" id="pm" maxlength="300"/>
							</td>
						</tr>
						<tr id="pathologystaging1" style="display:none" >
							<td>									
								<h3>ypT&nbsp;<input type="text" name="ypt" id="ypt" maxlength="300"/>
							</td>
							<td>									
								<h3>N&nbsp;<input type="text" name="ypn" id="ypn"  maxlength="300"/>
							</td>
							<td>									
								<h3>M&nbsp;<input type="text" name="ypm" id="ypm" maxlength="300"/>
							</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<td>									
								<h3>PRIOR TREATMENT &nbsp;<input type="checkbox" name="priortreat" id="priortreat" onchange="hidePriorTreatTbl()"></h3>
							</td>
						</tr>
						<tr>
							<td>
								<table  id="priorTreatTbl" border="0" width="100%"></table>
								<input type="hidden" name="priorTreatTblLength" id="priorTreatTblLength" />
								<input type="button" id="addPT" name="addPT" value="Add Row" onclick="addRowToPriorTreatTbl();" style="display:none" />
							</td>
						</tr>
					</table>
					<table width="100%" class="test">
						<tr>
							<td>									
								<h3>PLAN OF CARE &nbsp;<textarea  id="jointplanofcare" size="11" name="jointplanofcare"  textarea style="overflow:auto;" maxlength="300"></textarea></h3>
							</td>
							<td>									
								<h3>REMARKS &nbsp;</h3>
							</td>
							<td>									
								<textarea  id="plancaretext" size="11" name="plancaretext"  textarea style="overflow:auto" maxlength="300"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" class="test">
						<tr>
							<td>									
								<h3>Treatment Plan &nbsp;</h3>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>New Treatment Plan &nbsp;<input type="checkbox" value ="1" name="newtreatplan" id="newtreatplan" onChange="displayNewtreat();"></h3>
							</td>
							<td>									
									<textarea  id="newtreatplantext" size="11"  name="newtreatplantext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Modification of Existing Treatment Plan (Please Document Reason)&nbsp;<input type="checkbox" value="1" name="modiftreat" id="modiftreat" onChange="displayModiftreat();"></h3>
							</td>
							<td>									
									<textarea  id="modiftreattext" size="11"  name="modiftreattext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Continue Existing Treatment &nbsp;<input type="checkbox"  value ="1"  name="contitreat" id="contitreat" onchange="displayExttreat();"></h3>
							</td>
							<td>									
								<textarea  id="contitreattext" size="11" name="contitreattext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Treatment to be Stopped (Please Document Reason)&nbsp;<input type="checkbox"  value ="1" name="treatstop" id="treatstop" onChange="displayTreatstop();"></h3>
							</td>
							<td>									
								<textarea  id="treatstoptext" size="11" name="treatstoptext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>No Treatment (Please Document Reason)&nbsp;<input type="checkbox" value ="1" name="notreat" id="notreat" onChange="displayNotreat();"></h3>
							</td>	
						
							<td>									
								<textarea  id="notreattext" size="11" name="notreattext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Treatment Completed&nbsp;Yes<input type="checkbox" value ="1" name="treatcomp" id="treatcomp" onChange="displayNotreatComp1();">No&nbsp;<input type="checkbox"  value ="2"  name="notreatcomp" id="notreatcomp" onChange="displayNotreatComp();"></h3>
							</td>
							<td>									
								<textarea  id="notreatcomptext" size="11" name="notreatcomptext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" class="test">
						<tr>
							<td>									
								<h3>INTENT OF TREATMENT &nbsp;</h3>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Radical/Curative (Please Mention Treatment Protocol, if any) &nbsp;<input type="checkbox" value ="1" name="radicalcurative" id="radicalcurative" onChange="displayRadical();"></h3>
							</td>
							<td>									
								<textarea  id="radicalcurativetext" size="11" name="radicalcurativetext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>Palliative/Symptomatic (Please Mention Treatment Protocol, if any)&nbsp;<input type="checkbox"  value ="1" name="palliasympto" id="palliasympto" onChange="displayPallia();"></h3>
							</td>
							<td>									
								<textarea  id="palliasymptotext" size="11" name="palliasymptotext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" class="test">
						<tr>
							<td>									
								<h3>TREATMENT SUMMARY &nbsp;</h3>
							</td>
						</tr>
						<tr width="100%">
							<td>									
								<h3>Chemotherapy&nbsp;</h3>
								<select id="chemotherapytype" name="chemotherapytype"  >
								<option value="" >Select</option>
								<option value="hormonaltherapy" >HORMONAL THERAPY</option>
								<option value="targetedtherapy" >TARGETED THERAPY</option>
								<option value="adjuvant" >ADJUVANT</option>
								<option value="nact" >NACT</option>
								<option value="palliative" >PALLIATIVE</option>
								</select>
							</td>
							<td>									
								<textarea  id="Chemotherapyname" size="11" name="Chemotherapyname"  textarea style="overflow:auto" maxlength="300"></textarea>
							</td>
						</tr>
						<tr width="100%">
							<td width="20">									
								<h3>Surgery&nbsp;</h3>
							</td>
							<td>									
								<textarea  id="surgeryname" size="11" name="surgeryname"  textarea style="overflow:auto" maxlength="300"></textarea>
							</td>
						</tr>
						<tr width="100%">
							<td>									
								<h3>Radiotherapy&nbsp;</h3>
								<select id="radiotherapytype" name="radiotherapytype"  >
									<option value="" >Select</option>
									<option value="radical" >RADICAL</option>
									<option value="nart" >NART</option>
									<option value="nact/rt" >NACT/RT</option>
									<option value="adjuvant" >ADJUVANT</option>
									<option value="brachytherapy" >BRACHYTHERAPY</option>
									<option value="sbrt" >SBRT</option>
									<option value="palliative" >PALLIATIVE</option>
									<option value="wbrt" >WBRT</option>
								    <option value="srs" >SRS</option>
								</select>
							</td>
							<td>									
								<textarea  id="Radiotherapyname" size="11" name="Radiotherapyname"  textarea style="overflow:auto" maxlength="300"></textarea>
							</td>
						</tr>
						<tr width="100%">
							<td>									
								<h3>Additional&nbsp;</h3>
								<select id="additionaltype" name="additionaltype"  >
									<option value="" >Select</option>
									<option value="radioiodinetherapy" >RADIO IODINE THERAPY</option>
									<option value="therapeuticprocedures" >THERAPEUTIC PROCEDURES</option>
									<option value="pleurodesis" >PLEURODESIS</option>
									<option value="intravesicaltherapy" >INTRAVESICAL THERAPY</option>
									<option value="mibg" >MIBG</option>
									<option value="dotatoc" >DOTATOC</option>
									<option value="others" >OTHERS</option>
								</select>
							</td>
							<td>									
								<textarea  id="additionalext" size="11" name="additionalext"  textarea style="overflow:auto" maxlength="300"></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" class="test">
						<tr>
							<td>									
								<h3>TREATMENT DETAILS &nbsp;<textarea  id="treatdetails" size="11" name="treatdetails"  textarea style="overflow:auto" maxlength="300"></textarea></h3>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>DATE OF COMPLETION &nbsp;<input type="text" name="datecomp" id="datecomp"></h3>
							</td>
						</tr>
						<tr>
							<td>									
								<h3>TUMOR BOARD OPINION &nbsp;<input type="text" name="tumor" id="tumor"></h3>
							</td>
						</tr>
					</table>
					<table>			
						<tr>
							<th align="right" colspan="5">
								<input name="save" type="submit" id="save" value="Save" onclick="set('savePatientJointClinic');"/>
								<input name="update" type="submit" id="update" value="Update" onclick="set('updatePatientJointClinic');" disabled="true"/>				
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="patId" name="patId"/>
								<input type="hidden" id="episodeId" name="episodeId"/>
								<input type="hidden" id="patientName" name="patientName"/>
								<input type="hidden" id="payrCategory" name="payrCategory"/>
								<input type="hidden" id="patientJointId" name="patientJointId"/>
								<input type="hidden" id="jointCancerStagingId" name="jointCancerStagingId"/>
								<input type="hidden" id="jointPlanOfCareId" name="jointPlanOfCareId"/>
								<input type="hidden" id="jointTreatmentSummaryId" name="jointTreatmentSummaryId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</table>
				</form>
			</div>
		</div>
	</body>