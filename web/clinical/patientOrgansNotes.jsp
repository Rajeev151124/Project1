<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganLeftNippleDischargeTbl" %>

<%@ page import="com.cgsl.neura.bean.OrganPatientHistoryTakenTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganPresentingComplaintsTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganDiagCancerOutsideTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganTreatIndexCancerTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientCoMorbidTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatMenstrualHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatContraceptionHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatHrtHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatObstetricHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientGeneralExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientChildBirthDtlsTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatBoneSoftExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatAbdomenSpeciExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientRectalSpeciExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientRegionalLymphodalExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientSystemicExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientRectalBimanualExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientGenitalExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientAbdominalExamTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientHeadNeckExamTbl" %>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreastTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreastLumpTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreRegiNodesTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreastTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreastLumpTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreRegiNodesTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientNeurologyTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientThoracicExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientAbdomenExternalTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientVaginalUrologyExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRectalUrologyExamTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganPatientCoMorbidTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientPastHistoryTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganLeftNippleDischargeTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganRightNippleDischargeTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientInitialAssesmentTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganDifferntialDiagnosisTbl" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientOrgansTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientLifestyleHistoryTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientFinalDignosisTbl" %>
<%@ page import="com.cgsl.neura.bean.OrganPatientMensturalStatusTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganPatientMensturalStatusTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsClobBlobTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<% Utility util = Utility.getInstance(); 
ArrayList<OrganPatientPastHistoryTbl> pastHistoryList        	=   new ArrayList<OrganPatientPastHistoryTbl>();
ArrayList<OrganPatientHistoryTakenTbl> orgHisBeanList			=	new ArrayList<OrganPatientHistoryTakenTbl>();
ArrayList<OrganPresentingComplaintsTbl> orgPreComBeanList		=	new ArrayList<OrganPresentingComplaintsTbl>();
ArrayList<OrganDiagCancerOutsideTbl> orgDiaCanBeanList			=	new ArrayList<OrganDiagCancerOutsideTbl>(); 
ArrayList<OrganTreatIndexCancerTbl>	orgTreatIndBeanList			=	new ArrayList<OrganTreatIndexCancerTbl>(); 
ArrayList<OrganDifferntialDiagnosisTbl>	orgPatDiffList			=	new ArrayList<OrganDifferntialDiagnosisTbl>(); 
ArrayList<OrganPatientHistoryTbl>	orgPatHisBeanList			=	new ArrayList<OrganPatientHistoryTbl>(); 
ArrayList<OrganPatientCoMorbidTbl>	coMorbidList		        =	new ArrayList<OrganPatientCoMorbidTbl>(); 
ArrayList<OrganPatMenstrualHistoryTbl> menstrualHistoryList 	=	new ArrayList<OrganPatMenstrualHistoryTbl>(); 
ArrayList<OrganPatContraceptionHistoryTbl> contraceptionalExaList =	new ArrayList<OrganPatContraceptionHistoryTbl>(); 
ArrayList<OrganPatHrtHistoryTbl> hrtHistoryList 				=	new ArrayList<OrganPatHrtHistoryTbl>(); 
ArrayList<OrganPatObstetricHistoryTbl> obstetricHisList 			=	new ArrayList<OrganPatObstetricHistoryTbl>(); 
ArrayList<OrganPatientGeneralExaminationTbl> genExaminationList	=	new ArrayList<OrganPatientGeneralExaminationTbl>(); 
ArrayList<OrganPatientChildBirthDtlsTbl> patBirthList 			=	new ArrayList<OrganPatientChildBirthDtlsTbl>(); 
ArrayList<OrganPatBoneSoftExamTbl> bonesndsoftList        =   new ArrayList<OrganPatBoneSoftExamTbl>();
ArrayList<OrganPatAbdomenSpeciExamTbl> perAbdominalSpeExaList        =   new ArrayList<OrganPatAbdomenSpeciExamTbl>();
ArrayList<OrganPatientRectalSpeciExamTbl> perRectalSpeExaList        =   new ArrayList<OrganPatientRectalSpeciExamTbl>();
ArrayList<OrganPatientRegionalLymphodalExamTbl> reginalLymphodList        =   new ArrayList<OrganPatientRegionalLymphodalExamTbl>();
ArrayList<OrganPatientSystemicExaminationTbl> sysExaminationList        =   new ArrayList<OrganPatientSystemicExaminationTbl>();
ArrayList<OrganPatientRectalBimanualExamTbl> rectalBimanualExaList        =   new ArrayList<OrganPatientRectalBimanualExamTbl>();
ArrayList<OrganPatientGenitalExamTbl> genitalExaList        =   new ArrayList<OrganPatientGenitalExamTbl>();
ArrayList<OrganPatientAbdominalExamTbl> abdominalExaList        =   new ArrayList<OrganPatientAbdominalExamTbl>();
ArrayList<OrganPatientHeadNeckExamTbl> headNeckExaList        =   new ArrayList<OrganPatientHeadNeckExamTbl>();
ArrayList<OrganPatientLeftBreastTbl>	leftBreastTblList			=	null;		
ArrayList<OrganPatientLeftBreastLumpTbl>	leftBreastLumpTblList	=	null;		
ArrayList<OrganPatientLeftBreRegiNodesTbl>	leftBrstRegNodesList	=	null;		
ArrayList<OrganPatientRightBreastTbl>	rightBreastTblList			=	null;	
ArrayList<OrganPatientRightBreastLumpTbl>	rightBreastLumpTblList	=	null;		
ArrayList<OrganPatientRightBreRegiNodesTbl>	rightBrstRegNodesList	=	null;	
ArrayList<OrganPatientNeurologyTbl>	neurologicalExaList	=	null;
ArrayList<OrganPatientThoracicExamTbl>	thoracicExaList	=	null;
ArrayList<OrganPatientAbdomenExternalTbl>	abdominalExtList	=	null;
ArrayList<OrganPatientVaginalUrologyExamTbl>	veginalUrologyList	=	null;
ArrayList<OrganPatientRectalUrologyExamTbl>	rectalUrologyExaList	=	null;
ArrayList<OrganLeftNippleDischargeTbl>	leftNippleList	=	null;		
ArrayList<OrganRightNippleDischargeTbl>	rightNippleList	=	null;		
ArrayList<OrganPatientLifestyleHistoryTbl>	lifeStyleList	=	null;	

SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");%>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="epiReqForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" /> 

<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreAnesthesiaNotesTbl" scope="page" />
<jsp:useBean id="otShedulingForm" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" /> 
<jsp:useBean id="boneBean" class="com.cgsl.neura.bean.PatientOrgansTbl" scope="page" />
<jsp:useBean id="patInitialBean" class="com.cgsl.neura.bean.PatientInitialAssesmentTbl" scope="page" />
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
		#patientBannerTable{
					color:#000;
					background:#f3acac;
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
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		$(function() {
				$('#lmpDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			});
			$(function() {
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#startTime').timepicker();
			});
			function set(target){
					var formStatus=$('#saveForm').validationEngine('validate');	
					if(formStatus) {
						document.getElementById("preComp").disabled	=	false;
						document.getElementById("diaCheck").disabled	=	false;
						document.getElementById("treatCheck").disabled	=	false;
						document.getElementById("famHisCheck").disabled	=	false;
						document.getElementById("coMorCheck").disabled	=	false;
						document.getElementById("lhCheck").disabled	=	false;
						document.getElementById("mochCheck").disabled	=	false;
						document.getElementById("genExaCheck").disabled	=	false;
						document.saveForm.dispatch.value=target;
						$("input").removeAttr("disabled");
					}
				
			}
			
			var pc=0;
			var dc=0;
			var to=0;
			var fh=0;
			var cc=0;
			var ll=0;
			var lr=0;
			var rl=0;
			var ms=0;
			var gt=0;
			var pr=0;
			var ge=0;
			var hn=0;
			var te=0;
			var paeg=0;
			var pre=0;
			var pve=0;
			var dd=0;
			function loadValues() {
			
			<%	SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				String ObstetricHis	=	"";
				String menHis		=	"";
				PatientDetailsClobBlobTbl beanBlob= null;
				if(request.getAttribute("epibean")!=null){
					epiReqForm 	=	(EpisodeDetailsTbl)request.getAttribute("epibean");
					String PatientId=epiReqForm.getPatientDetailsTbl().getPatientId();
                    String EpisodeId=epiReqForm.getEpisodeId();				
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getPatientId()!=null){
						beanBlob			=	(PatientDetailsClobBlobTbl)util.getObject("PatientDetailsClobBlobTbl", "patientId", epiReqForm.getPatientDetailsTbl().getPatientId(), 0, 0l); %>
						document.getElementById("patientId").innerHTML		=	'<%=epiReqForm.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patId").value	=	'<%=epiReqForm.getPatientDetailsTbl().getPatientId()%>';
						
				<%	}
					if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(epiReqForm.getPatientDetailsTbl())%>';
						document.getElementById("patientName").value		=	'<%=util.getPatientFullName(epiReqForm.getPatientDetailsTbl())%>';
				<%	}
					if(epiReqForm!=null && epiReqForm.getEpisodeId()!=null){%>
					    //document.getElementById('visit').innerHTML	=	'<%=epiReqForm.getEpisodeId()%>';
						document.getElementById("episodeId").value		=	'<%=epiReqForm.getEpisodeId()%>';
						
				<%	}
				if(epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getMaritalStatus()!=null){%>
					    document.getElementById('maritalStatus').innerHTML	=	'<%=epiReqForm.getPatientDetailsTbl().getMaritalStatus()%>';
						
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
							document.getElementById("MenstrualId").style		=	"table-row";
					<%	}%>						
						document.getElementById("gender").innerHTML		=	'<%=epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}if(epiReqForm!=null && epiReqForm.getPatientDetailsTbl()!=null && epiReqForm.getPatientDetailsTbl().getMaritalStatus()!=null){%>
						document.getElementById("maritalStatus").innerHTML		=	'<%=epiReqForm.getPatientDetailsTbl().getMaritalStatus()%>';
				<%	}if(epiReqForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=upSdf.format(epiReqForm.getPatientDetailsTbl().getGeneratedDate())%>';	
				<%	}if(beanBlob != null && beanBlob.getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(beanBlob.getPhotoIdCard());%>
						
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(epiReqForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}%>
			<%	}%>
			
			<%	if(request.getAttribute("patInitialBean")!=null){
					patInitialBean 	=	(PatientInitialAssesmentTbl)request.getAttribute("patInitialBean");%>
					document.getElementById("save").disabled	=	true;
					document.getElementById('update').disabled	=	false;
			<%	}%>
			
			<%	if(request.getAttribute("patFinDiagTbl")!=null){
				PatientFinalDignosisTbl patFinDiagBean 	=	(PatientFinalDignosisTbl)request.getAttribute("patFinDiagTbl");%>
				document.getElementById("icdcodeiddesc").value	=	'<%=patFinDiagBean.getDiagnosisIcdCodesTbl().getMinorcode()%>';
				document.getElementById("icdcodeajax").value	=	'<%=patFinDiagBean.getDiagnosisIcdCodesTbl().getMinordescription()%>';
				document.getElementById("tnm").value	=	'<%=patFinDiagBean.getTnmstage()%>';
				document.getElementById("icdcodeid").value	=	'<%=patFinDiagBean.getDiagnosisIcdCodesTbl().getIcdcodeid()%>';
		<%	}%>
		
		<%	if(request.getAttribute("patMensTbl")!=null){
			OrganPatientMensturalStatusTbl patMensStatusTbl 	=	(OrganPatientMensturalStatusTbl)request.getAttribute("patMensTbl");%>
			document.getElementById("breatstatus").style		=	"table-row";
			document.getElementById("mensstatus").value	=	'<%=patMensStatusTbl.getStatus()%>';
			document.getElementById("organMensturalStatusId").value	=	'<%=patMensStatusTbl.getOrganMensturalStatusId()%>';
			<%if(patMensStatusTbl.getMensremarks()!=null){%>
			document.getElementById("remarksForMensstatus").value	=	'<%=patMensStatusTbl.getMensremarks()%>';
			
			<%}%>
		<%	}%>
		
		
		<%	if(patInitialBean!=null){	
					if(patInitialBean.getPatientAssessmentId()!=null && patInitialBean.getPatientAssessmentId()!=null){%>
						document.getElementById("patientAssessmentId").value	=	'<%=patInitialBean.getPatientAssessmentId()%>';
				<%	}
					if(patInitialBean.getHistoryFrom()!=null){
						String historyFrom 	=	patInitialBean.getHistoryFrom();
						if(historyFrom.equals("0")){%>
							document.getElementById("patientCheck").checked	=	true;
							document.getElementById("patientCheck").disabled	=	true;
							document.getElementById("otherCheck").disabled	=	true;
							document.getElementById("reasonCheck").disabled	=	true;
				<%		}else if(historyFrom.equals("1")){%>
							document.getElementById("otherCheck").checked	=	true;
							document.getElementById("otherVal").style		=	"table-row";
							document.getElementById("patientCheck").disabled	=	true;
							document.getElementById("otherCheck").disabled	=	true;
							document.getElementById("reasonCheck").disabled	=	true;
						<%	if(patInitialBean.getHistoryRemarks()!=null){%>
							document.getElementById("otherVal").value	=	'<%=patInitialBean.getHistoryRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	}%>
				<%		}else if(historyFrom.equals("2")){%>
							document.getElementById("reasonCheck").checked	=	true;
							document.getElementById("reasonVal").style		=	"table-row";
							document.getElementById("patientCheck").disabled	=	true;
							document.getElementById("otherCheck").disabled	=	true;
							document.getElementById("reasonCheck").disabled	=	true;
						<%	if(patInitialBean.getHistoryRemarks()!=null){%>
							document.getElementById("reasonVal").value	=	'<%=patInitialBean.getHistoryRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%	}%>
				<%		}%>
				<%	}%>
				<%	if(patInitialBean.getPresentingComplaints()!=null){	
						if(request.getAttribute("presComplaintsList")!=null){
							int ep = 1;
							orgPreComBeanList 	=	(ArrayList<OrganPresentingComplaintsTbl>)request.getAttribute("presComplaintsList");%>
							document.getElementById("prCmpltsTbl").style		=	"table-row";
							document.getElementById("preComp").checked	=	true;
							document.getElementById("preComp").readonly	=	true;
							document.getElementById("preComp").disabled	=	true;
							document.getElementById('add1').style				=	'table-row';
							<%for(OrganPresentingComplaintsTbl orgPreComBeanList1:orgPreComBeanList){%>
								addRowToPrCmpltsTable();
							<%	if(orgPreComBeanList1.getComplaint()!=null){%>	
									document.getElementById("precomplaint<%=ep%>").value		=	'<%=orgPreComBeanList1.getComplaint().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}
							    if(orgPreComBeanList1.getLaterality()!=null){%>	
							        document.getElementById("preCmpltsLaterality<%=ep%>").value		=	'<%=orgPreComBeanList1.getLaterality()%>';
					      <%	}
								if(orgPreComBeanList1.getDuration()>0){%>	
									document.getElementById("preCmpltsDuration<%=ep%>").value		=	'<%=orgPreComBeanList1.getDuration()%>';
							<%	}
								if(orgPreComBeanList1.getDurationUom()!=null){%>	
									document.getElementById("preCmpltsDurationUom<%=ep%>").value		=	'<%=orgPreComBeanList1.getDurationUom()%>';
							<%	}if(orgPreComBeanList1!=null){%>	
									document.getElementById("organPreId<%=ep%>").value		=	'<%=orgPreComBeanList1.getOrganPreId()%>';
							<%	}ep++;
							}
						}
					}if(patInitialBean.getNegHistory()!=null){%>
						document.getElementById("neghis").value	=	'<%=patInitialBean.getNegHistory().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%	}if(patInitialBean.getHisOfPresentIllnes()!=null){%>
						document.getElementById("hopi").value	=	'<%=patInitialBean.getHisOfPresentIllnes().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%	}if(patInitialBean.getPastHistory()!=null){
						if(patInitialBean.getPastHistory()==1){%>
							document.getElementById("pasthis").checked	=	true;
							document.getElementById("pasthis").disabled	=	true;
							document.getElementById("pasthisno").disabled	=	true;
				<%			if(request.getAttribute("pastHistoryList")!=null){
								pastHistoryList 	=	(ArrayList<OrganPatientPastHistoryTbl>)request.getAttribute("pastHistoryList");%>
								document.getElementById("pasthisyes").style		=	"table-row";
				<%				for(OrganPatientPastHistoryTbl pastHistoryList1:pastHistoryList){
									if(pastHistoryList1.getHisSurgeryPast()!=null){%>	
										document.getElementById("surgpast").checked	=	true;
										document.getElementById("surgpasttext").style		=	"table-row";
										document.getElementById("surgpasttext").value	=	'<%=pastHistoryList1.getHisSurgeryPast().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%					}if(pastHistoryList1.getHisMajorIllPast()!=null){%>	
										document.getElementById("majorpastsurg").checked	=	true;
										document.getElementById("majorsurgpasttext").style		=	"table-row";
										document.getElementById("majorsurgpasttext").value	=	'<%=pastHistoryList1.getHisMajorIllPast().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%					}if(pastHistoryList1.getHisSimilarComplaintsPast()!=null){%>	
										document.getElementById("comppast").checked	=	true;
										document.getElementById("complaintspast").style		=	"table-row";
										document.getElementById("complaintspast").value	=	'<%=pastHistoryList1.getHisSimilarComplaintsPast().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%					}if(pastHistoryList1.getHisOthersComplaintsPast()!=null){%>	
										document.getElementById("pastothers").checked	=	true;
										document.getElementById("pastotherstext").style		=	"table-row";
										document.getElementById("pastotherstext").value	=	'<%=pastHistoryList1.getHisOthersComplaintsPast().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%					}if(pastHistoryList1!=null){%>	
										document.getElementById("organPatientPastHistoryId").value = '<%=pastHistoryList1.getOrganPatientPastHistoryId()%>';
				<%					}
								}%>
				<%			}
						}else if(patInitialBean.getPastHistory()==0){%>
							document.getElementById("pasthisno").checked	=	true;
						<%}
					}%>	
				<%if(patInitialBean.getHisOfDrugAlrg()!=null){
					if(patInitialBean.getHisOfDrugAlrg()==1){%>
						document.getElementById("hisOfDrugAlrgYes").checked	=	true;
						document.getElementById("hisOfDrugAlrgYes").disabled	=	true;
						document.getElementById("hisOfDrugAlrgNo").disabled	=	true;
					<%	if(patInitialBean.getHisOfDrugAlrgRemarks()!=null){%>
							document.getElementById("hisOfDrugAlrgRemarks").style		=	"table-row";
							document.getElementById("hisOfDrugAlrgRemarks").value		=	'<%=patInitialBean.getHisOfDrugAlrgRemarks()%>';
					<%	}
					}else if(patInitialBean.getHisOfDrugAlrg()==0){%>
						document.getElementById("hisOfDrugAlrgNo").checked	=	true;
				<%	}
				}%>
				<%	if(patInitialBean.getDiagnosisCancerOutSide()!=null){	
						if(request.getAttribute("diaCancerList")!=null){
							int ep = 1;
							orgDiaCanBeanList 	=	(ArrayList<OrganDiagCancerOutsideTbl>)request.getAttribute("diaCancerList");%>
							document.getElementById("diagnosisCancerTbl").style		=	"table-row";
							document.getElementById("diaCheck").checked	=	true;
							document.getElementById("diaCheck").disabled	=	true;
							document.getElementById('add2').style				=	'table-row';
							<%for(OrganDiagCancerOutsideTbl orgDiaCanBeanList1:orgDiaCanBeanList){%>
								addRowTodiagnosisCancerTbl();
							<%	if(orgDiaCanBeanList1.getInvestigation()!=null){%>	
									document.getElementById("diagCanInvestigation<%=ep%>").value	=	'<%=orgDiaCanBeanList1.getInvestigation().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgDiaCanBeanList1.getDiagcancerdate()!=null){%>	
									document.getElementById("diagCanDate<%=ep%>").value		=	'<%=sdf1.format(orgDiaCanBeanList1.getDiagcancerdate())%>';
							<%	}if(orgDiaCanBeanList1.getImpression()!=null){%>	
									document.getElementById("diagCanImpression<%=ep%>").value		=	'<%=orgDiaCanBeanList1.getImpression().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}
								if(orgDiaCanBeanList1.getHospitalLaboratory()!=null){%>	
									document.getElementById("diagCanHosOrLab<%=ep%>").value		=	'<%=orgDiaCanBeanList1.getHospitalLaboratory()%>';
							<%	}if(orgDiaCanBeanList1.getDescription()!=null){%>	
									document.getElementById("diagCanDescription<%=ep%>").value		=	'<%=orgDiaCanBeanList1.getDescription().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgDiaCanBeanList1!=null){%>	
									document.getElementById("organdiaId<%=ep%>").value		=	'<%=orgDiaCanBeanList1.getOrgandiaId()%>';
							<%	}ep++;
							}
						}
					}%>	
				<%	if(patInitialBean.getTreatmentCancerOutSide()!=null){	
						if(request.getAttribute("treatmentCancerList")!=null){
							int ep = 1;
							orgTreatIndBeanList 	=	(ArrayList<OrganTreatIndexCancerTbl>)request.getAttribute("treatmentCancerList");%>
							document.getElementById("treatCheckTblLength").style		=	"table-row";
							document.getElementById("treatCheck").checked	=	true;
							document.getElementById("treatCheck").disabled	=	true;
							document.getElementById('add3').style				=	'table-row';
							<%for(OrganTreatIndexCancerTbl orgTreatIndBeanList1:orgTreatIndBeanList){%>
								addRowToTreatCheckTbl();
							<%	if(orgTreatIndBeanList1.getSurgery()!=null){		%>
									document.getElementById("treatmentType<%=ep%>").value		=	'<%=orgTreatIndBeanList1.getSurgery()%>';
							<%	}if(orgTreatIndBeanList1.getSurgerydesc()!=null){		%>
									document.getElementById("treatmentDesc<%=ep%>").value		=	'<%=orgTreatIndBeanList1.getSurgerydesc().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgTreatIndBeanList1!=null){		%>
									document.getElementById("organTreatId<%=ep%>").value		=	'<%=orgTreatIndBeanList1.getOrganTreatId()%>';
							<%	}ep++;
							}
						}
					}%>	
							<%if(request.getAttribute("patDiffList")!=null){
							int dp = 1;
							orgPatDiffList 	=	(ArrayList<OrganDifferntialDiagnosisTbl>)request.getAttribute("patDiffList");%>
							document.getElementById("diagnosticreferals").style			=	"table-row";
							document.getElementById("differentialDiagnosis").checked	=	true;
							document.getElementById("diagnosisplan").checked	=	true;
							document.getElementById("differentialDiagnosis").disabled	=	true;
							document.getElementById("diagnosisplan").disabled	=	true;
							document.getElementById('addDD').style				=	'table-row';
							<%for(OrganDifferntialDiagnosisTbl orgPatDiffList1:orgPatDiffList){%>
							addRowToDifferentialDiagnosisTable();
							<%	if(orgPatDiffList1.getDignosis()!=null){		%>
									document.getElementById("diffdiagnosis<%=dp%>").value		=	'<%=orgPatDiffList1.getDignosis().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%	}if(orgPatDiffList1.getLaterality()!=null){		%>
									document.getElementById("difflaterality<%=dp%>").value		=	'<%=orgPatDiffList1.getLaterality().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%	}if(orgPatDiffList1!=null){		%>
									document.getElementById("differntialid<%=dp%>").value		=	'<%=orgPatDiffList1.getDifferntialid()%>';
							<%	}dp++;
							}
						}%>	
				<%		if(patInitialBean.getFamilyHistory()!=null && patInitialBean.getFamilyHistory()==0){%>
							document.getElementById("famHisCheckno").checked	=	true;
				<%		}%>		
				<%	if(patInitialBean.getFamilyHistory()!=null && patInitialBean.getFamilyHistory()==1){	
						if(request.getAttribute("familyHistoryList")!=null){
							int ep = 1;
							orgPatHisBeanList 	=	(ArrayList<OrganPatientHistoryTbl>)request.getAttribute("familyHistoryList");%>
							document.getElementById("famHisCheckTblLength").style		=	"table-row";
							document.getElementById("famHisCheck").checked	=	true;
							document.getElementById("famHisCheck").disabled = true;
							document.getElementById("famHisCheckno").disabled = true;
							document.getElementById('add4').style				=	'table-row';
							<%for(OrganPatientHistoryTbl orgPatHisBeanList1:orgPatHisBeanList){%>
								addRowTofamHisCheckTbl();
							<%	if(orgPatHisBeanList1!=null && orgPatHisBeanList1.getRelationship()!=null){%>	
									document.getElementById("relationship<%=ep%>").value		=	'<%=orgPatHisBeanList1.getRelationship().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgPatHisBeanList1.getDisease()!=null){%>	
									document.getElementById("famHisDisease<%=ep%>").value		=	'<%=orgPatHisBeanList1.getDisease().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgPatHisBeanList1.getCancerSite()!=null){%>	
									document.getElementById("cancerSite<%=ep%>").value		=	'<%=orgPatHisBeanList1.getCancerSite().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(orgPatHisBeanList1.getAgeAtOnsetOfDisease()!=0){%>	
									document.getElementById("famHisAge<%=ep%>").value		=	'<%=orgPatHisBeanList1.getAgeAtOnsetOfDisease()%>';
							<%	}if(orgPatHisBeanList1!=null){%>	
									document.getElementById("famDuration<%=ep%>").value		=	'<%=orgPatHisBeanList1.getDuration()%>';
							<%	}if(orgPatHisBeanList1.getDurationUom()!=null){%>	
									document.getElementById("famDuratonUom<%=ep%>").value		=	'<%=orgPatHisBeanList1.getDurationUom()%>';
							<%	}if(orgPatHisBeanList1.getStatus()!=null){%>	
									document.getElementById("famStatus<%=ep%>").value		=	'<%=orgPatHisBeanList1.getStatus()%>';
							<%	}if(orgPatHisBeanList1.getCaseNoIfRegAtTmh()!=null){%>	
									document.getElementById("caseNo<%=ep%>").value		=	'<%=orgPatHisBeanList1.getCaseNoIfRegAtTmh()%>';
							<%	}if(orgPatHisBeanList1!=null){%>	
									document.getElementById("organPatHisId<%=ep%>").value		=	'<%=orgPatHisBeanList1.getOrganPatHisId()%>';
							<%	}ep++;
							}
						}
					}%>	
				<%	if(patInitialBean.getComorbidConditions()!=null && patInitialBean.getComorbidConditions()==0){%>
						document.getElementById("coMorCheckNo").checked	=	true;
				<%	}%>
				<%	if(patInitialBean.getComorbidConditions()!=null && patInitialBean.getComorbidConditions()==1){
						if(request.getAttribute("coMorbidList")!=null){
							int ep = 1;
							coMorbidList 	=	(ArrayList<OrganPatientCoMorbidTbl>)request.getAttribute("coMorbidList");%>
							document.getElementById("coMorCheckTblLength").style		=	"table-row";
							document.getElementById("coMorCheck").checked	=	true;
							document.getElementById("coMorCheck").disabled = true;
							document.getElementById("coMorCheckNo").disabled = true;
							document.getElementById('add5').style				=	'table-row';
							<%for(OrganPatientCoMorbidTbl coMorbidList1:coMorbidList){%>
								addRowToCoMorCheckTblLength();
							<%	if(coMorbidList1!=null && coMorbidList1.getCondition()!=null){%>
									document.getElementById("comorbidConditionInCon<%=ep%>").value		=	'<%=coMorbidList1.getCondition()%>';
							<%	}if(coMorbidList1.getAgeOnsetDisease()!=null && coMorbidList1.getAgeOnsetDisease()!=0){%>
									document.getElementById("comorbidAgeInCon<%=ep%>").value		=	'<%=coMorbidList1.getAgeOnsetDisease()%>';
							<%	}if(coMorbidList1.getDuration()!=null && coMorbidList1.getDuration()>0){%>
									document.getElementById("cormorbidDurationInCon<%=ep%>").value		=	'<%=coMorbidList1.getDuration()%>';
							<%	}if(coMorbidList1.getDurationUom()!=null){%>
									document.getElementById("cormorbidDurationUomInCon<%=ep%>").value		=	'<%=coMorbidList1.getDurationUom()%>';
							<%	}if(coMorbidList1.getDetailsTreatement()!=null){%>
									document.getElementById("cormorbidDetailsInCon<%=ep%>").value		=	'<%=coMorbidList1.getDetailsTreatement().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
							<%	}if(coMorbidList1!=null){%>
									document.getElementById("organPatIllId<%=ep%>").value		=	'<%=coMorbidList1.getOrganCoMorbidId()%>';
							<%	}ep++;
							}
						}
					}
					if(patInitialBean.getGeneralExamination()!=null){
						if(request.getAttribute("patGenitalExaList")!=null){
							genExaminationList 	=	(ArrayList<OrganPatientGeneralExaminationTbl>)request.getAttribute("patGenitalExaList");%>
							document.getElementById("genExaRow").style	=	"table-row";
							document.getElementById("genExaCheck").checked	=	true;
							document.getElementById("genExaCheck").disabled	=	true;
					<%		for(OrganPatientGeneralExaminationTbl genExaminationList1:genExaminationList){%>
					<%			if(genExaminationList1.getGeneralcondition()!=null){	%>	
									document.getElementById("generalCondition").value	=	'<%=genExaminationList1.getGeneralcondition()%>';
					<%			}if(genExaminationList1.getVitalDate()!=null){	%>	
									document.getElementById("date").value	=	'<%=sdf1.format(genExaminationList1.getVitalDate())%>';
					<%			}if(genExaminationList1.getVitalTime()!=null){	%>	
									document.getElementById("hh").value	=	'<%=genExaminationList1.getVitalTime()%>';									
					<%			}if(genExaminationList1.getHeartRate()!=null){	%>	
									document.getElementById("heartRate").value	=	'<%=genExaminationList1.getHeartRate()%>';
					<%			}if(genExaminationList1.getTemperatureFrom()!=null){	%>	
									document.getElementById("temperatureFrom").value	=	'<%=genExaminationList1.getTemperatureFrom()%>';
					<%			}if(genExaminationList1.getTemperature()!=null){	%>	
									document.getElementById("temperatureF").value	=	'<%=genExaminationList1.getTemperature()%>';
					<%			}if(genExaminationList1.getRespiratoryRate()!=null){	%>	
									document.getElementById("respiration").value	=	'<%=genExaminationList1.getRespiratoryRate()%>';
					<%			}if(genExaminationList1.getSpo()!=null){	%>	
									document.getElementById("spo2").value	=	'<%=genExaminationList1.getSpo()%>';
					<%			}if(genExaminationList1.getHeight()!=null){	%>	
									document.getElementById("height").value	=	'<%=genExaminationList1.getHeight()%>';
					<%			}if(genExaminationList1.getHeightFeet()!=null){	%>	
									document.getElementById("heightFeet").value	=	'<%=genExaminationList1.getHeightFeet()%>';
					<%			}if(genExaminationList1.getHeightInches()!=null){	%>	
									document.getElementById("heightInches").value	=	'<%=genExaminationList1.getHeightInches()%>';
					<%			}if(genExaminationList1.getWeight()!=null){	%>	
									document.getElementById("weight").value	=	'<%=genExaminationList1.getWeight()%>';
					<%			}if(genExaminationList1.getWeightPounds()!=null){	%>	
									document.getElementById("weightPounds").value	=	'<%=genExaminationList1.getWeightPounds()%>';
					<%			}if(genExaminationList1.getBmi()!=null){%>	
									document.getElementById("bmi").value	=	'<%=genExaminationList1.getBmi()%>';
					<%			}if(genExaminationList1.getPainScore()!=null){	%>	
									document.getElementById("painScore").value	=	'<%=genExaminationList1.getPainScore()%>';
					<%			}if(genExaminationList1.getBpSbp()!=null){	%>	
									document.getElementById("bloodPressureSBP").value	=	'<%=genExaminationList1.getBpSbp()%>';
					<%			}if(genExaminationList1.getBpDbp()!=null){	%>	
									document.getElementById("bloodPressureDBP").value	=	'<%=genExaminationList1.getBpDbp()%>';
					<%			}if(genExaminationList1.getComments()!=null){	%>	
									document.getElementById("comments").value	=	'<%=genExaminationList1.getComments().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%			}if(genExaminationList1!=null){	%>	
									document.getElementById("genId").value	=	'<%=genExaminationList1.getId()%>';
					<%			}if(genExaminationList1.getPallor()!=null){	%>	
									document.getElementById("pallor").checked		=	true;
					<%			}if(genExaminationList1.getIcterus()!=null){	%>	
									document.getElementById("icterus").checked	=	true;
					<%			}if(genExaminationList1.getCyanosis()!=null){	%>	
									document.getElementById("cyanosis").checked	=	true;
					<%			}if(genExaminationList1.getClubbing()!=null){	%>	
									document.getElementById("clubbing").checked	=	true;
					<%			}if(genExaminationList1.getOedema()!=null){	%>	
									document.getElementById("oedema").checked		=	true;
					<%			}if(genExaminationList1.getObesity()!=null){	%>	
									document.getElementById("obesity").checked	=	true;
					<%			}if(genExaminationList1.getPurpura()!=null){	%>	
									document.getElementById("purpura").checked	=	true;
					<%			}if(genExaminationList1.getNutrition()!=null){	%>	
									document.getElementById("nutrition").value	=	'<%=genExaminationList1.getNutrition().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%			}if(genExaminationList1.getHydration()!=null){	%>	
									document.getElementById("hydration").value	=	'<%=genExaminationList1.getHydration().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%			}if(genExaminationList1.getMasterEcogTbl()!=null){	%>	
					document.getElementById("ecogId").value	=	'<%=genExaminationList1.getMasterEcogTbl().getEcogId()%>';
			<%			}
							}
						}%>
				<%	}
					if(patInitialBean.getMasterOrganTbl()!=null){%>
						document.getElementById("organ").value	=	'<%=patInitialBean.getMasterOrganTbl().getOrganId()%>';
						$("#organ option[value!='"+document.getElementById("organ").value+"']").attr("disabled","disabled");
						getDisplayTable(document.getElementById("organ").value);
				<%	}
				}%>
				<%if(request.getAttribute("menstrualHistoryList")!=null || request.getAttribute("contraceptionalExaList")!=null || request.getAttribute("hrtHistoryList")!=null || request.getAttribute("obstetricHisList")!=null || patInitialBean.getMenstrualhistoryremarks()!=null || patInitialBean.getObstetrichistoryremarks()!=null){%>
					document.getElementById("mochCheck").checked	=	true;
					document.getElementById("mochCheck").disabled	=	true;
					document.getElementById('menstrualH').style		=	"table-row";
					document.getElementById('tblMenstrual').style	=	"table-row";
					document.getElementById('obstreticHry').style	=	"table-row";
					document.getElementById('tblObstretic').style	=	"table-row";
				<%}
				if(patInitialBean.getMenstrualhistoryremarks()!=null){
						menHis	=	"1008";
						StringTokenizer menstOther 	= 	new StringTokenizer(menHis,",");
						while(menstOther.hasMoreTokens()) {	%>							
							$("select[name='menstrualHistory'] option[value='<%=menstOther.nextToken()%>']").attr("selected", true);			
					<%	}%>
						document.getElementById("menstrualHistory").value	=	1008;
						addRowToMenstrualTableInOrganicForm1('2','');
						document.getElementById("msdescription1").value	=	'<%=patInitialBean.getMenstrualhistoryremarks()%>';
				<%	}
					if(patInitialBean.getObstetrichistoryremarks()!=null){
						ObstetricHis	=	"Others";
						StringTokenizer obstt 	= 	new StringTokenizer(ObstetricHis,",");
						while(obstt.hasMoreTokens()) {	%>							
							$("select[name='obstreticHistory'] option[value='<%=obstt.nextToken()%>']").attr("selected", true);			
					<%	}%>
						addRowToObstreticTableInOrganicForm('0');
						document.getElementById("remarks1").value	=	'<%=patInitialBean.getObstetrichistoryremarks()%>';
				<%	}%>
			<%	if(request.getAttribute("menstrualHistoryList")!=null){
					menstrualHistoryList 	=	(ArrayList<OrganPatMenstrualHistoryTbl>)request.getAttribute("menstrualHistoryList");
					int ep=1;%>
					document.getElementById("menstrualHistory").style	=	"table-row";
					document.getElementById("MenstrualHis").style	=	"table-row";
			<%		for(OrganPatMenstrualHistoryTbl menstrualHistoryList1:menstrualHistoryList){%>
			<%			if(menstrualHistoryList1.getMenstrualstatus()!=null){	%>							  
							<%if(menHis==""){
								menHis	=	"1001";
							}else{
								menHis	=	menHis.concat(",").concat("1001");
							}
							StringTokenizer menst 	= 	new StringTokenizer(menHis,",");
							while(menst.hasMoreTokens()) {	%>							
								$("select[name='menstrualHistory'] option[value='<%=menst.nextToken()%>']").attr("selected", true);			
						<%	}
							if(menstrualHistoryList1.getPatmenstrualhistoryid()!=null){	%>	
								document.getElementById("menstrualId").value	=	'<%=menstrualHistoryList1.getPatmenstrualhistoryid()%>';
			<%				}if(menstrualHistoryList1.getMenstrualstatus()!=null){	%>	
								document.getElementById("menstrualHistoryStatus").value	=	'<%=menstrualHistoryList1.getMenstrualstatus()%>';
			<%				}if(menstrualHistoryList1.getLumpdate()!=null){	%>	
								document.getElementById("lmpDate").value	=	'<%=sdf1.format(menstrualHistoryList1.getLumpdate())%>';							
			<%				}if(menstrualHistoryList1.getAgeatmenarche()!=null){	%>	
								document.getElementById("ageAtMenarche").value	=	'<%=menstrualHistoryList1.getAgeatmenarche()%>';
			<%				}if(menstrualHistoryList1.getAgeAtMenoPause()!=null){	%>	
								document.getElementById("ageAtMenopause").value	=	'<%=menstrualHistoryList1.getAgeAtMenoPause()%>';
			<%				}%>
			<%			}
						ep++;
					}
				}%>
				<%	if(request.getAttribute("contraceptionalExaList")!=null){
					contraceptionalExaList 	=	(ArrayList<OrganPatContraceptionHistoryTbl>)request.getAttribute("contraceptionalExaList");
					int ep=1;%>
					document.getElementById("ContraceptionHis").style	=	"table-row";
					document.getElementById("menstrualHistory").style	=	"table-row";
			<%		for(OrganPatContraceptionHistoryTbl contraceptionalExaList1:contraceptionalExaList){%>
			<%			if(contraceptionalExaList1.getMenstrualstatus()!=null){	%>							  
			<%				if(menHis==""){
								menHis	=	"1002";
							}else{
								menHis	=	menHis.concat(",").concat("1002");
							}
							StringTokenizer contrac 	= 	new StringTokenizer(menHis,",");
							while(contrac.hasMoreTokens()) {	%>							
								$("select[name='menstrualHistory'] option[value='<%=contrac.nextToken()%>']").attr("selected", true);			
						<%	}
							if(contraceptionalExaList1.getPatientcontraceptionhistoryid()!=null){	%>	
								document.getElementById("contraceptionId").value	=	'<%=contraceptionalExaList1.getPatientcontraceptionhistoryid()%>';
			<%				}if(contraceptionalExaList1.getMenstrualstatus()!=null){	%>	
								document.getElementById("contraceptionMethod").value	=	'<%=contraceptionalExaList1.getMenstrualstatus()%>';
			<%				}if(contraceptionalExaList1.getAgeatmenarche()!=null){	%>	
								document.getElementById("contraceptionAge").value	=	'<%=contraceptionalExaList1.getAgeatmenarche()%>';							
			<%				}if(contraceptionalExaList1.getDurationUom()!=null){	%>	
			                    document.getElementById("contraceptionMM").value	=	'<%=contraceptionalExaList1.getDurationUom()%>';							
			<%				}if(contraceptionalExaList1.getContraceptionDesc()!=null){	%>	
								document.getElementById("contraceptionDesc").value	=	'<%=contraceptionalExaList1.getContraceptionDesc()%>';
			<%				}%>
			<%			}
						ep++;
					}
				}%>
				<%	if(request.getAttribute("hrtHistoryList")!=null){
					hrtHistoryList 	=	(ArrayList<OrganPatHrtHistoryTbl>)request.getAttribute("hrtHistoryList");
					int hp=1;
					if(menHis==""){
						menHis	=	"1009";
					}else{
						menHis	=	menHis.concat(",").concat("1009");
					}
					StringTokenizer hrt 	= 	new StringTokenizer(menHis,",");
					while(hrt.hasMoreTokens()) {%>
						$("select[name='menstrualHistory'] option[value='<%=hrt.nextToken()%>']").attr("selected", true);	
					<%	}%>
					addRowToMenstrualTableInOrganicForm1('5',1009);
					document.getElementById("tblHrt").style	=	"table-row";
					document.getElementById("menstrualHistory").style	=	"table-row";
			<%		for(OrganPatHrtHistoryTbl hrtHistoryList1:hrtHistoryList){%>
		<%					%>
						addRowForHrt();
					<%	if(hrtHistoryList1.getPatienthrthistoryid()!=null){	%>	
							document.getElementById("hrtId<%=hp%>").value	=	'<%=hrtHistoryList1.getPatienthrthistoryid()%>';
		<%				}if(hrtHistoryList1.getHormone()!=null){	%>	
							document.getElementById("hormone<%=hp%>").value	=	'<%=hrtHistoryList1.getHormone()%>';
		<%				}if(hrtHistoryList1.getFrom()!=null){	%>	
							document.getElementById("hrtfromDate<%=hp%>").value	=	'<%=sdf1.format(hrtHistoryList1.getFrom())%>';							
		<%				}if(hrtHistoryList1.getTo()!=null){	%>	
							document.getElementById("hrttoDate<%=hp%>").value	=	'<%=sdf1.format(hrtHistoryList1.getTo())%>';
		<%				}if(hrtHistoryList1.getRouteofadmin()!=null){	%>	
							document.getElementById("hrtrouteOfAdmin<%=hp%>").value	=	'<%=hrtHistoryList1.getRouteofadmin()%>';
		<%				}if(hrtHistoryList1.getForindexcancer()!=null){	%>	
							document.getElementById("hrtindexCancer<%=hp%>").value	=	'<%=hrtHistoryList1.getForindexcancer()%>';
		<%				}
					hp++;
					}
				}%>
				<%	if(request.getAttribute("obstetricHisList")!=null){
					obstetricHisList 	=	(ArrayList<OrganPatObstetricHistoryTbl>)request.getAttribute("obstetricHisList");
					int ep=1;%>
					document.getElementById("obstreticRow").style	=	"table-row";
					document.getElementById("obstreticHistory").style	=	"table-row";
			<%		for(OrganPatObstetricHistoryTbl obstetricHisList1:obstetricHisList){
						ObstetricHis	=	ObstetricHis.concat(",").concat("Obstetric History Details");%>							  
		<%				if(obstetricHisList1.getPatientobstetrichistoryid()!=null){	%>	
							document.getElementById("obstricId").value	=	'<%=obstetricHisList1.getPatientobstetrichistoryid()%>';
		<%				}if(obstetricHisList1.getGravida()!=null){	%>	
							document.getElementById("gravida").value	=	'<%=obstetricHisList1.getGravida()%>';
		<%				}if(obstetricHisList1.getPara()!=null){	%>	
							document.getElementById("para").value	=	'<%=obstetricHisList1.getPara()%>';
		<%				}if(obstetricHisList1.getAbortions()!=null){	%>	
							document.getElementById("abortions").value	=	'<%=obstetricHisList1.getAbortions()%>';
		<%				}if(obstetricHisList1.getChildren()!=null){	%>	
							document.getElementById("children").value	=	'<%=obstetricHisList1.getChildren()%>';
		<%				}if(obstetricHisList1.getPregnant()!=null){	%>	
							document.getElementById("pregnant").value	=	'<%=obstetricHisList1.getPregnant()%>';
		<%				}if(obstetricHisList1.getLactating()!=null){	%>	
							document.getElementById("Lactating").value	=	'<%=obstetricHisList1.getLactating()%>';
		<%				}if(obstetricHisList1.getAgeatfirstdelivery()!=null){	%>	
							document.getElementById("ageatfirst").value	=	'<%=obstetricHisList1.getAgeatfirstdelivery()%>';
		<%				}if(obstetricHisList1.getAgeatlastdelivery()!=null){	%>	
							document.getElementById("ageatlast").value	=	'<%=obstetricHisList1.getAgeatlastdelivery()%>';
		<%				}if(obstetricHisList1.getBreastfeeding()!=null){	%>	
							document.getElementById("breastfeeding").value	=	'<%=obstetricHisList1.getBreastfeeding()%>';
		<%				}if(obstetricHisList1.getDuration()!=null){	%>	
							document.getElementById("durationobstetric").value	=	'<%=obstetricHisList1.getDuration()%>';
		<%				}if(obstetricHisList1.getDurationUom()!=null){	%>	
							document.getElementById("durationobstetricMM").value	=	'<%=obstetricHisList1.getDurationUom()%>';
		<%				}if(obstetricHisList1.getMolarpregnancy()!=null){	%>	
							document.getElementById("molarpregnancy").value	=	'<%=obstetricHisList1.getMolarpregnancy().replaceAll("\\s+"," ")%>';
		<%				}%>
			<%			ep++;
					}
				}
				StringTokenizer obst 	= 	new StringTokenizer(ObstetricHis,",");
				while(obst.hasMoreTokens()) {	%>							
					$("select[name='obstreticHistory'] option[value='<%=obst.nextToken()%>']").attr("selected", true);			
			<%	}
				if(request.getAttribute("organSpecificationObject")!=null){
				  boneBean    = (PatientOrgansTbl)request.getAttribute("organSpecificationObject");
				}
				if(boneBean.getBonesOfTbl()!=null && boneBean.getBonesOfTbl()==1){  
					if(request.getAttribute("boneSoftList")!=null){					
						bonesndsoftList 	=	(ArrayList<OrganPatBoneSoftExamTbl>)request.getAttribute("boneSoftList");
						int ep=1;%>	
						document.getElementById("bonesoft").checked	=	true;
						document.getElementById("bonesoft").readonly = true;
						document.getElementById("bonesoft").disabled = true;
						document.getElementById("bonesoftAbsent").disabled = true;
						document.getElementById("bonesoftmornormal").disabled = true;
						document.getElementById("organBoneSoftTbl").style			=	"table-row";
						document.getElementById("bonesofttblremarks").style				=	"table-row";
						document.getElementById('addBS').style				=	'table-row';
				<%		for(OrganPatBoneSoftExamTbl bonesndsoftList1:bonesndsoftList){%>
							addRowToBoneSoftable();
				<%			if(bonesndsoftList1.getSite()!=null){	%>							  
								document.getElementById("bonesoftSite<%=ep%>").value	=	'<%=bonesndsoftList1.getSite().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}if(bonesndsoftList1.getLaterality()!=null){	%>	
								document.getElementById("bonesoftLaterality<%=ep%>").value	=	'<%=bonesndsoftList1.getLaterality()%>';
				<%			}if(bonesndsoftList1.getSize()!=null){	%>	
								document.getElementById("bonesoftSize<%=ep%>").value	=	'<%=bonesndsoftList1.getSize()%>';							
				<%			}if(bonesndsoftList1.getTypeOfGrowth()!=null){	%>	
								document.getElementById("bonesoftTypeofgrowth<%=ep%>").value	=	'<%=bonesndsoftList1.getTypeOfGrowth()%>';
				<%			}if(bonesndsoftList1.getConsistency()!=null){	%>	
								document.getElementById("bonesoftConsistency<%=ep%>").value	=	'<%=bonesndsoftList1.getConsistency()%>';
				<%			}if(bonesndsoftList1.getMargins()!=null){	%>	
								document.getElementById("bonesoftMargins<%=ep%>").value	=	'<%=bonesndsoftList1.getMargins()%>';
				<%			}if(bonesndsoftList1.getSkin()!=null){	%>	
								document.getElementById("boneskin<%=ep%>").value	=	'<%=bonesndsoftList1.getSkin()%>';
				<%			}if(bonesndsoftList1.getVascularity()!=null){	%>	
								document.getElementById("bonesoftVasularityoflimb<%=ep%>").value	=	'<%=bonesndsoftList1.getVascularity()%>';
				<%			}if(bonesndsoftList1.getNeurodeficiet()!=null){	%>	
								document.getElementById("bonesoftNeurasurgicaloflimb<%=ep%>").value	=	'<%=bonesndsoftList1.getNeurodeficiet()%>';
				<%			}if(bonesndsoftList1.getMobility()!=null){	%>	
								document.getElementById("bonemobility<%=ep%>").value	=	'<%=bonesndsoftList1.getMobility()%>';
				<%			}if(bonesndsoftList1.getJoint()!=null){	%>	
								document.getElementById("bonesoftJointinvolve<%=ep%>").value	=	'<%=bonesndsoftList1.getJoint()%>';
				<%			}if(bonesndsoftList1.getFracture()!=null){	%>	
								document.getElementById("bonesoftFractures<%=ep%>").value	=	'<%=bonesndsoftList1.getFracture()%>';
				<%			}if(bonesndsoftList1.getOrganBoneSoftExamId()!=null){	%>	
								document.getElementById("organBoneSoftExamId<%=ep%>").value	=	'<%=bonesndsoftList1.getOrganBoneSoftExamId()%>';
				<%			}
							ep++;
						}
					}
				}else if(boneBean.getBonesOfTbl()!=null && boneBean.getBonesOfTbl()==0){%>
					document.getElementById("organBoneSoftTbl").style			=	"table-row";
					document.getElementById("bonesoftAbsent").checked	=	true;
					document.getElementById("bonesofttblremarks").style				=	"table-row";
				<%}else if(boneBean.getBonesOfTbl()!=null && boneBean.getBonesOfTbl()==2){%>
					 document.getElementById("organBoneSoftTbl").style			=	"table-row";
					document.getElementById("bonesoftmornormal").checked	=	true;
					document.getElementById("bonesofttblremarks").style				=	"table-row";
				<%}if(boneBean.getBonesOfRemarks()!=null){%>
					  document.getElementById("bonesoftcomments").value='<%=boneBean.getBonesOfRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(boneBean.getPerAbdomenSpecificExamTbl()!=null && boneBean.getPerAbdomenSpecificExamTbl()==1){	
				     if(request.getAttribute("perAbdominalSpeExaList")!=null){					
					perAbdominalSpeExaList 	=	(ArrayList<OrganPatAbdomenSpeciExamTbl>)request.getAttribute("perAbdominalSpeExaList");
					int ep=1;%>	
					document.getElementById("gastrotumor").checked	=	true;
					document.getElementById("gastrotumor").readonly	=	true;
					document.getElementById("gastrotumor").disabled	=	true;
					document.getElementById("gastrotumorAbsent").disabled	=	true;
					document.getElementById("gastrotumornormal").disabled	=	true;
					document.getElementById("organGastroTbl").style			=	"table-row";
					document.getElementById("perabdominremarks").style				=	"table-row";
					document.getElementById('addGT').style				=	'table-row';
				   
					
			<%		for(OrganPatAbdomenSpeciExamTbl perAbdominalSpeExaList1:perAbdominalSpeExaList){%>
						addRowToGastroTumortable();
			<%			if(perAbdominalSpeExaList1.getLumpQuadrant()!=null){	%>							  
							document.getElementById("gastroPerAbdosite<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getLumpQuadrant().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
			<%			}if(perAbdominalSpeExaList1.getSize()!=null){	%>	
							document.getElementById("gastroPerabdomensize<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getSize()%>';
			<%			}if(perAbdominalSpeExaList1.getNatureOfLump()!=null){	%>	
							document.getElementById("gastroPerAbdtypeofgrowth<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getNatureOfLump()%>';							
			<%			}if(perAbdominalSpeExaList1.getConsistency()!=null){	%>	
							document.getElementById("gastroPerAbdconsistency<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getConsistency()%>';
			<%			}if(perAbdominalSpeExaList1.getTenderness()!=null){	%>	
							document.getElementById("gastroPerAbdtenderness<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getTenderness()%>';
			<%			}if(perAbdominalSpeExaList1.getMobility()!=null){	%>	
							document.getElementById("gastroPerAbdmobility<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getMobility()%>';
			<%			}if(perAbdominalSpeExaList1.getOthers()!=null){	%>	
							document.getElementById("gastroPerAbdothers<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getOthers()%>';
			<%			}if(perAbdominalSpeExaList1.getOrganAbdomenSpeciExamId()!=null){	%>	
							document.getElementById("organAbdomenSpeciExamId<%=ep%>").value	=	'<%=perAbdominalSpeExaList1.getOrganAbdomenSpeciExamId()%>';
			<%			}
						
						ep++;
					}
				}}else if(boneBean.getPerAbdomenSpecificExamTbl()!=null && boneBean.getPerAbdomenSpecificExamTbl()==0){%>
					document.getElementById("organGastroTbl").style			=	"table-row";
					document.getElementById("gastrotumorAbsent").checked	=	true;
					document.getElementById("perabdominremarks").style				=	"table-row";
				<%}else if(boneBean.getPerAbdomenSpecificExamTbl()!=null && boneBean.getPerAbdomenSpecificExamTbl()==2){%>
					 document.getElementById("organGastroTbl").style			=	"table-row";
					document.getElementById("gastrotumornormal").checked	=	true;
					document.getElementById("perabdominremarks").style				=	"table-row";
				<%}
				if(boneBean.getPerAbdomenSpecificExamRemarks()!=null){%>
					  document.getElementById("perabdominspecificcomments").value='<%=boneBean.getPerAbdomenSpecificExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%} 	
				if(boneBean.getPerRectalSpecificExamTbl()!=null && boneBean.getPerRectalSpecificExamTbl()==1){	
				     if(request.getAttribute("perRectalSpeExaList")!=null){	
                    			 
					perRectalSpeExaList 	=	(ArrayList<OrganPatientRectalSpeciExamTbl>)request.getAttribute("perRectalSpeExaList");
					int ep=1;%>	
					document.getElementById("perrectal").checked	=	true;
					document.getElementById("perrectal").readonly	=	true;
					document.getElementById("perrectal").disabled	=	true;
					document.getElementById("perrectalAbsent").disabled	=	true;
					document.getElementById("perrectalNormal").disabled	=	true;
					document.getElementById("organPerRectalTbl").style			=	"table-row";
					document.getElementById("perrectalremarks").style				=	"table-row";
					document.getElementById('addPR').style				=	'table-row';
				    
					
			<%		for(OrganPatientRectalSpeciExamTbl perRectalSpeExaList1:perRectalSpeExaList){%>
						addRowToPerRectalTable();
			<%			if(perRectalSpeExaList1.getTypeOfGrowth()!=null){	%>							  
							document.getElementById("gastroRectypeofgrowth<%=ep%>").value	=	'<%=perRectalSpeExaList1.getTypeOfGrowth()%>';						
			<%			}if(perRectalSpeExaList1.getDistanceFromAnalVerge()!=null){	%>	
							document.getElementById("gastroRecDistancefromanalverge<%=ep%>").value	=	'<%=perRectalSpeExaList1.getDistanceFromAnalVerge()%>';
			<%			}if(perRectalSpeExaList1.getExtentOfGrowth()!=null){	%>	
							document.getElementById("gastroRecExtentofgrowth<%=ep%>").value	=	'<%=perRectalSpeExaList1.getExtentOfGrowth().replaceAll("'"," " )%>';							
			<%			}if(perRectalSpeExaList1.getMobility()!=null){	%>	
							document.getElementById("gastroRecmobility<%=ep%>").value	=	'<%=perRectalSpeExaList1.getMobility()%>';
			<%			}if(perRectalSpeExaList1.getAnalTone()!=null){	%>	
							document.getElementById("gastroRecAnaltone<%=ep%>").value	=	'<%=perRectalSpeExaList1.getAnalTone()%>';
			<%			}if(perRectalSpeExaList1.getInvolvement()!=null){	%>	
							<%		String str 			= 	perRectalSpeExaList1.getInvolvement().trim();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>							
								$("select[name='gastroRecInvolvement<%=ep%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
			<%			    }
						}if(perRectalSpeExaList1.getOthers()!=null){	%>	
							document.getElementById("gastroRecOthers<%=ep%>").value	=	'<%=perRectalSpeExaList1.getOthers().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%			}if(perRectalSpeExaList1.getOrganRectalSpeciExamId()!=null){	%>	
							document.getElementById("organRectalSpeciExamId<%=ep%>").value	=	'<%=perRectalSpeExaList1.getOrganRectalSpeciExamId()%>';
			<%			}
						ep++;
					}
				}}else if(boneBean.getPerRectalSpecificExamTbl()!=null && boneBean.getPerRectalSpecificExamTbl()==0){%>
					document.getElementById("organPerRectalTbl").style			=	"table-row";
					document.getElementById("perrectalAbsent").checked	=	true;
					document.getElementById("perrectalremarks").style				=	"table-row";
				<%}else if(boneBean.getPerRectalSpecificExamTbl()!=null && boneBean.getPerRectalSpecificExamTbl()==2){%>
					 document.getElementById("organPerRectalTbl").style			=	"table-row";
					document.getElementById("perrectalNormal").checked	=	true;
					document.getElementById("perrectalremarks").style				=	"table-row";
				<%}
				if(boneBean.getPerRectalSpecificExamRemarks()!=null){%>
					  document.getElementById("perrectalspecificcomments").value='<%=boneBean.getPerRectalSpecificExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(boneBean.getRegionalLymphosalTbl()!=null && boneBean.getRegionalLymphosalTbl()==1){	
				     if(request.getAttribute("reginalLymphodList")!=null){	
                    			 
					reginalLymphodList 	=	(ArrayList<OrganPatientRegionalLymphodalExamTbl>)request.getAttribute("reginalLymphodList");
					int ep=1;%>	
					document.getElementById("regLymphodal").checked	=	true;
					document.getElementById("regLymphodal").readonly	=	true;
					document.getElementById("regLymphodal").disabled	=	true;
					document.getElementById("regLymphodalAbsent").disabled	=	true;
					document.getElementById("regLymphodalNormal").disabled	=	true;
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById('addRL').style				=	'table-row';
				    
					
			<%		for(OrganPatientRegionalLymphodalExamTbl reginalLymphodList1:reginalLymphodList){%>
						addRowToRegLymphodalTable();
			<%			if(reginalLymphodList1.getNodeGroup()!=null){	%>							  
							document.getElementById("regLymNodegroup<%=ep%>").value	=	'<%=reginalLymphodList1.getNodeGroup()%>';						
			<%			}if(reginalLymphodList1.getLaterality()!=null){	%>	
							document.getElementById("regLymLaterality<%=ep%>").value	=	'<%=reginalLymphodList1.getLaterality()%>';
			<%			}if(reginalLymphodList1.getNumberOfNodes()!=null){	%>	
							document.getElementById("regLympNoofnodes<%=ep%>").value	=	'<%=reginalLymphodList1.getNumberOfNodes()%>';							
			<%			}if(reginalLymphodList1.getSizeOfNode()!=null){	%>	
							document.getElementById("regLymSizeoflargestnode<%=ep%>").value	=	'<%=reginalLymphodList1.getSizeOfNode()%>';
			<%			}if(reginalLymphodList1.getMobility()!=null){	%>	
							document.getElementById("regLympMobility<%=ep%>").value	=	'<%=reginalLymphodList1.getMobility()%>';
			<%			}if(reginalLymphodList1.getConsistency()!=null){	%>	
							document.getElementById("regLymConsistency<%=ep%>").value	=	'<%=reginalLymphodList1.getConsistency()%>';
			<%			}if(reginalLymphodList1.getNodalLevel()!=null){	
							String str 			= 	reginalLymphodList1.getNodalLevel().trim();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>							
								$("select[name='regLympNodallevel<%=ep%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
			<%				}
						}if(reginalLymphodList1.getSkin()!=null){	%>	
							document.getElementById("regLymSkin<%=ep%>").value	=	'<%=reginalLymphodList1.getSkin()%>';
			<%			}if(reginalLymphodList1.getOrganRegiLymphodalExamId()!=null){	%>	
							document.getElementById("organRegiLymphodalExamId<%=ep%>").value	=	'<%=reginalLymphodList1.getOrganRegiLymphodalExamId()%>';
			<%			}
						ep++;
					}
				}}else if(boneBean.getRegionalLymphosalTbl()!=null && boneBean.getRegionalLymphosalTbl()==0){%>
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("regLymphodalAbsent").checked	=	true;
					document.getElementById("regionallyremarks").style				=	"table-row";
				<%}else if(boneBean.getRegionalLymphosalTbl()!=null && boneBean.getRegionalLymphosalTbl()==2){%>
					 document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("regLymphodalNormal").checked	=	true;
					document.getElementById("regionallyremarks").style				=	"table-row";
				<%}
				if(boneBean.getRegionalLymphosalRemarks()!=null){%>
					  document.getElementById("regionallycomments").value='<%=boneBean.getRegionalLymphosalRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%	}if(boneBean.getSystemicExamTbl()!=null && boneBean.getSystemicExamTbl()==1){	
				    if(request.getAttribute("systemicExaList")!=null){	                    			 
						sysExaminationList 	=	(ArrayList<OrganPatientSystemicExaminationTbl>)request.getAttribute("systemicExaList");
						int ep=1;%>	
						document.getElementById("systemicExa").checked	=	true;
						document.getElementById("systemicExa").readonly	=	true;
						document.getElementById("systemicExa").disabled	=	true;
						document.getElementById("systemicExaAbsent").disabled	=	true;
						document.getElementById("systemicExaTable").style			=	"table-row";
						document.getElementById("systemicExaRemarks").style				=	"table-row";
						document.getElementById('addM').style				=	'table-row';
				<%		for(OrganPatientSystemicExaminationTbl sysExaminationList1:sysExaminationList){%>
							addRowToSystemicExaTable();
				<%			if(sysExaminationList1.getCardioVascularSystem()!=null){	%>							  
								document.getElementById("cardioVascularSystem<%=ep%>").value	=	'<%=sysExaminationList1.getCardioVascularSystem().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}if(sysExaminationList1.getRespiratorySystem()!=null){	%>							  
								document.getElementById("respiratorySystem<%=ep%>").value	=	'<%=sysExaminationList1.getRespiratorySystem().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}if(sysExaminationList1.getCentralNervousSystem()!=null){	%>							  
								document.getElementById("centralNervousSystem<%=ep%>").value	=	'<%=sysExaminationList1.getCentralNervousSystem().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}if(sysExaminationList1.getAbdominalExamination()!=null){	%>							  
								document.getElementById("abdominalExamination<%=ep%>").value	=	'<%=sysExaminationList1.getAbdominalExamination().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}
							if(sysExaminationList1.getSystemicId()!=null){	%>							  
								document.getElementById("systemicId<%=ep%>").value	=	'<%=sysExaminationList1.getSystemicId()%>';						
				<%			}
							ep++;
						}
					}
				}else if(boneBean.getSystemicExamTbl()!=null && boneBean.getSystemicExamTbl()==0){%>
					document.getElementById("systemicExaTable").style			=	"table-row";
					document.getElementById("systemicExaAbsent").checked	=	true;
					document.getElementById("systemicExaAbsent").readonly	=	true;
					document.getElementById("systemicExaRemarks").style				=	"table-row";
				<%}
				if(boneBean.getSystemicExamTblRemarks()!=null){%>
					  document.getElementById("systemicExaComments").value='<%=boneBean.getSystemicExamTblRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(boneBean.getGenitalExamTbl()!=null && boneBean.getGenitalExamTbl()==1){	
				     if(request.getAttribute("genitalExaList")!=null){	
                    			 
					genitalExaList 	=	(ArrayList<OrganPatientGenitalExamTbl>)request.getAttribute("genitalExaList");
					int ep=1;%>	
					document.getElementById("genitalGayne").checked	=	true;
					document.getElementById("genitalGayne").readonly	=	true;
					document.getElementById("genitalGayne").disabled	=	true;
					document.getElementById("genitalGynaecologyAbsent").disabled	=	true;
					document.getElementById("genitalGynaecologyNormal").disabled	=	true;
					document.getElementById("gynaecologyTable").style			=	"table-row";
					document.getElementById("gynaecologyremarks").style				=	"table-row";
					document.getElementById('addGLT').style				=	'table-row';
					
			<%		for(OrganPatientGenitalExamTbl genitalExaList1:genitalExaList){%>
						addRowToGenitalGayneocologyTable();
			<%			if(genitalExaList1.getVulva()!=null){	%>							  
							document.getElementById("genitalvulva<%=ep%>").value	=	'<%=genitalExaList1.getVulva()%>';						
			<%			}if(genitalExaList1.getPervaginal()!=null){	%>	
							document.getElementById("genitalpervaginal<%=ep%>").value	=	'<%=genitalExaList1.getPervaginal().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%			}if(genitalExaList1.getPerspeculam()!=null){	%>	
							document.getElementById("genitalperspeculam<%=ep%>").value	=	'<%=genitalExaList1.getPerspeculam()%>';							
			<%			}if(genitalExaList1.getGrowth()!=null){	%>	
							document.getElementById("genitalgrowth<%=ep%>").value	=	'<%=genitalExaList1.getGrowth()%>';
			<%			}if(genitalExaList1.getFornices()!=null){	%>	
							<%	String str 			= 	genitalExaList1.getFornices().trim();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>							
								$("select[name='genitalfornices<%=ep%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
			<%			    }
						}if(genitalExaList1.getVaginalInvolvement()!=null){	%>	
							<%	String str 			= 	genitalExaList1.getVaginalInvolvement().trim();
							StringTokenizer st 	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {	%>							
								$("select[name='genitalvaginalinvolve<%=ep%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
			<%			    }
						}if(genitalExaList1.getOthers()!=null){	%>	
							document.getElementById("genitalothers<%=ep%>").value	=	'<%=genitalExaList1.getOthers().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%			}if(genitalExaList1.getOrganGenitalExamId()!=null){	%>	
							document.getElementById("organGenitalExamId<%=ep%>").value	=	'<%=genitalExaList1.getOrganGenitalExamId()%>';
			<%			}
						ep++;
					}
				}}else if(boneBean.getGenitalExamTbl()!=null && boneBean.getGenitalExamTbl()==0){%>
					document.getElementById("gynaecologyTable").style			=	"table-row";
					document.getElementById("genitalGynaecologyAbsent").checked	=	true;
					document.getElementById("gynaecologyremarks").style				=	"table-row";
				<%}else if(boneBean.getGenitalExamTbl()!=null && boneBean.getGenitalExamTbl()==2){%>
					 document.getElementById("gynaecologyTable").style			=	"table-row";
					document.getElementById("genitalGynaecologyNormal").checked	=	true;
					document.getElementById("gynaecologyremarks").style				=	"table-row";
				<%}
				if(boneBean.getGenitalExamTblRemarks()!=null){%>
					  document.getElementById("gynaecologycomments").value='<%=boneBean.getGenitalExamTblRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}
				if(request.getAttribute("rectalBimanualExaList")!=null){
					rectalBimanualExaList 	=	(ArrayList<OrganPatientRectalBimanualExamTbl>)request.getAttribute("rectalBimanualExaList");
					for(OrganPatientRectalBimanualExamTbl rectalBimanualExaList1:rectalBimanualExaList){%>
					<%if(rectalBimanualExaList1.getRightSide()!=null){%>
					  document.getElementById("rightpara").value=  '<%=rectalBimanualExaList1.getRightSide()%>';
				<%}if(rectalBimanualExaList1.getLeftSide()!=null){%>
					  document.getElementById("leftpara").value=  '<%=rectalBimanualExaList1.getLeftSide()%>';
				<%}if(rectalBimanualExaList1.getRectoVaginalSeptum()!=null){%>
					  document.getElementById("rectovaginal").value=  '<%=rectalBimanualExaList1.getRectoVaginalSeptum()%>';
				<%}if(rectalBimanualExaList1.getFigoStage()!=null){%>
					  document.getElementById("figostage").value=  '<%=rectalBimanualExaList1.getFigoStage().replaceAll("'"," " )%>';
				<%}if(rectalBimanualExaList1.getOrganRectalBimanualExam()!=null){%>
					  document.getElementById("organRectalBimanualExam").value=  '<%=rectalBimanualExaList1.getOrganRectalBimanualExam()%>';
				<%}
				}
			  }	if(request.getAttribute("abdominalExaList")!=null){%>
				   document.getElementById("luchemiasglobaltbl").style			=	"table-row"; 
				   document.getElementById("splemomegalySizeTbl").style			=	"table-row";
				    document.getElementById("luchemiassizeTbl").style			=	"table-row";
				   document.getElementById("luchemiastblremarks").style			=	"table-row"; 
				   document.getElementById("regLymphodalTbl").style			=	"table-row";
				   document.getElementById("regionallyremarks").style			=	"table-row";
				   document.getElementById("systemicExaRemarks").style			=	"table-row";
				   document.getElementById("regionallymphodal").style			=	"table-row";
				<%   abdominalExaList 	=	(ArrayList<OrganPatientAbdominalExamTbl>)request.getAttribute("abdominalExaList");
					for(OrganPatientAbdominalExamTbl abdominalExaList1:abdominalExaList){%>
					<%if(abdominalExaList1.getHepatomegaly()!=null){
					       if(abdominalExaList1.getHepatomegaly()==1){%>
					           document.getElementById("hepatomegaly").checked=  true;
					     <%   }
					       else{%>
							document.getElementById("hepatomegalyAbsent").checked=  true; 
						 <%  } 						   
					}
				  if(abdominalExaList1.getHepatomegalySize()!=null){%>
					  document.getElementById("luchemiassizeTblcomments").value=  '<%=abdominalExaList1.getHepatomegalySize().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(abdominalExaList1.getHepatomegalySize()!=null){%>
					  document.getElementById("luchemiassize").value=  '<%=abdominalExaList1.getHepatomegalySize()%>';
				<%}if(abdominalExaList1.getOrganAbdominalExamId()!=null){%>
					  document.getElementById("organAbdominalExamId").value=  '<%=abdominalExaList1.getOrganAbdominalExamId()%>';
				<%}
				    if(abdominalExaList1.getSplenomegaly()!=null){
					       if(abdominalExaList1.getSplenomegaly()==1){%>
					           document.getElementById("splemomegaly").checked=  true;
					   <%   }
					     else{%>
							document.getElementById("splemomegalyAbsent").checked=  true; 
						<% }  
					}%>
				   <%if(abdominalExaList1.getSplenomegalyRemarks()!=null){%>
					  document.getElementById("splemomegalySizeTblcomments").value=  '<%=abdominalExaList1.getSplenomegalyRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				   <%}if(abdominalExaList1.getSplenomegalySize()!=null){%>
					  document.getElementById("splemomegalysize").value=  '<%=abdominalExaList1.getSplenomegalySize()%>';
				<%} if(abdominalExaList1.getAscites()!=null){
					       if(abdominalExaList1.getAscites()==1){%>
					           document.getElementById("ascites").checked=  true;
					   <%   }
					     else{%>
							document.getElementById("ascitesAbsent").checked=  true; 
						<% }  
					}if(boneBean.getAbdominalExamRemarks()!=null){%>
					  document.getElementById("luchemiastcomments").value=  '<%=boneBean.getAbdominalExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				   <%}					
			  }}if(boneBean.getHeadneckExamTbl()!=null && boneBean.getHeadneckExamTbl()==1){	
				   if(request.getAttribute("headNeckExaList")!=null){	
                    			 
					headNeckExaList 	=	(ArrayList<OrganPatientHeadNeckExamTbl>)request.getAttribute("headNeckExaList");
					int ep=1;%>	
					document.getElementById("headNeck").checked	=	true;
					document.getElementById("headNeck").readonly	=	true;
					document.getElementById("headNeck").disabled	=	true;
					document.getElementById("headNeckAbsent").disabled	=	true;
					document.getElementById("headNeckNormal").disabled	=	true;
					document.getElementById("headNeckglobaltbl").style			=	"table-row";
					document.getElementById("headneckremarks").style				=	"table-row";
					document.getElementById('addH').style				=	'table-row';					
			<%		for(OrganPatientHeadNeckExamTbl headNeckExaList1:headNeckExaList){%>
						addRowToHeadNeckTable();
			<%			if(headNeckExaList1.getHeadNeckSiteTbl().getHeadneckDesc()!=null){	%>							  
							document.getElementById("mainSite<%=ep%>").value	=	'<%=headNeckExaList1.getHeadNeckSiteTbl().getHeadneckId()%>';						
			<%			}if(headNeckExaList1.getOrganHeadNeckId()!=null){	%>							  
							document.getElementById("organHeadNeckId<%=ep%>").value	=	'<%=headNeckExaList1.getOrganHeadNeckId()%>';						
			<%			}if(headNeckExaList1.getHeadNeckSubsiteTbl()!=null && headNeckExaList1.getHeadNeckSubsiteTbl().getHeadneckSubDesc()!=null){	%>							  
							document.getElementById("subSite<%=ep%>").value	=	'<%=headNeckExaList1. getHeadNeckSubsiteTbl().getHeadneckSubId()%>';						
			<%			}if(headNeckExaList1.getLaterily()!=null){	%>	
							document.getElementById("headnecklaterility<%=ep%>").value	=	'<%=headNeckExaList1.getLaterily().replaceAll("'"," " )%>';
			<%			}if(headNeckExaList1.getHeadNeckSize()!=null){	%>	
							document.getElementById("headnecksizeincm<%=ep%>").value	=	'<%=headNeckExaList1.getHeadNeckSize()%>';							
			<%			}if(headNeckExaList1.getTypeOfGrowth()!=null){	%>	
							document.getElementById("headnecktypeofgrowth<%=ep%>").value	=	'<%=headNeckExaList1.getTypeOfGrowth()%>';
			<%			}if(headNeckExaList1.getConsistency()!=null){	%>	
							document.getElementById("headneckconsistency<%=ep%>").value	=	'<%=headNeckExaList1.getConsistency()%>';
			<%			}if(headNeckExaList1.getExtentOfGrowthMucosa()!=null){		
			                   if(headNeckExaList1.getExtentOfGrowthMucosa()==1){ %> 
							   document.getElementById("headneckmucosa<%=ep%>").checked	=true;
			            <%}
			            }if(headNeckExaList1.getExtentOfGrowthSoftTissue()!=null){	
						     if(headNeckExaList1.getExtentOfGrowthSoftTissue()==1){ %> 
							   document.getElementById("headnecksofttissue<%=ep%>").checked	=true;
			            <%}%>	
			<%			}if(headNeckExaList1.getExtentOfGrowthBone()!=null){	
			                  if(headNeckExaList1.getExtentOfGrowthBone()==1){ %> 
							   document.getElementById("headneckbone<%=ep%>").checked	=true;
			            <%}%>	
			<%			}if(headNeckExaList1.getExtentOfGrowthSkin()!=null){	
			                 if(headNeckExaList1.getExtentOfGrowthSkin()==1){ %> 
							   document.getElementById("headneckskin<%=ep%>").checked	=true;
			            <%}%>	
			<%			}if(headNeckExaList1.getExtentOfGrowthMuscle()!=null){	
			                if(headNeckExaList1.getExtentOfGrowthMuscle()==1){ %> 
							   document.getElementById("headneckmuscle<%=ep%>").checked	=true;
			            <%}%>	
			<%			}
						ep++;
					}
				}}else if(boneBean.getGenitalExamTbl()!=null && boneBean.getGenitalExamTbl()==0){%>
					document.getElementById("headNeckglobaltbl").style			=	"table-row";
					document.getElementById("headNeckAbsent").checked	=	true;
					document.getElementById("headneckremarks").style				=	"table-row";
				<%}else if(boneBean.getGenitalExamTbl()!=null && boneBean.getGenitalExamTbl()==2){%>
					 document.getElementById("headNeckglobaltbl").style			=	"table-row";
					document.getElementById("headNeckNormal").checked	=	true;
					document.getElementById("headneckremarks").style				=	"table-row";
				<%}
				if(boneBean.getHeadneckExamRemarks()!=null){%>
					  document.getElementById("headneckcomments").value='<%=boneBean.getHeadneckExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}
			  %>
				<%if(boneBean!=null){	
					if(boneBean.getLeftBreastTbl()!=null && boneBean.getLeftBreastTbl()==1){%>	
						document.getElementById("breatstatus").style			=	"table-row";
						document.getElementById("systemicExaTable").style				=	"table-row";
						document.getElementById("systemicExaRemarks").style				=	"table-row";
				<%		if(request.getAttribute("leftBreastTblList")!=null){			 
							leftBreastTblList 	=	(ArrayList<OrganPatientLeftBreastTbl>)request.getAttribute("leftBreastTblList");
							int ep=1;%>	
							document.getElementById("organleftbreast").checked	=	true;
							document.getElementById("leftbreastorgan").style		=	"table-row";
							document.getElementById("breastorganLeft").style			=	"table-row";
							document.getElementById("regionallymphodal").style			=	"display:none";
							
					<%		for(OrganPatientLeftBreastTbl leftBreastTblList1:leftBreastTblList){%>
								document.getElementById("organLeftBreastId").value	=	'<%=leftBreastTblList1.getOrganLeftBreastId()%>';
					<%			if(leftBreastTblList1.getNormal()!=null && leftBreastTblList1.getNormal()==0){%>
									document.getElementById("leftbreastnormal").checked	=	true;
					<%			}%>
					<%			if(leftBreastTblList1.getNormal()!=null && leftBreastTblList1.getNormal()==1){	%>	
									document.getElementById("leftbreastabnormal").checked	=	true;
									document.getElementById("leftbreastabnormal").disabled	=	true;
									document.getElementById("leftbreastnormal").disabled	=	true;
									document.getElementById("leftBreastAbnormalTbl").style		=	"table-row";
						<%			if(leftBreastTblList1.getLump()!=null){	%>
										document.getElementById("leftbreastlump").checked	=	true;
						<%				if(request.getAttribute("leftBreastLumpTblList")!=null){	
											leftBreastLumpTblList 	=	(ArrayList<OrganPatientLeftBreastLumpTbl>)request.getAttribute("leftBreastLumpTblList");
											int sp=1;%>	
											document.getElementById("lumpLeftBreastAddRowTbl").style		=	"table-row";
											document.getElementById("lumpLeftBreastTbl").style		=	"table-row";
											document.getElementById('addLLR').style				=	'table-row';
									<%		for(OrganPatientLeftBreastLumpTbl leftBreastLumpTblList1:leftBreastLumpTblList){%>
												addRowToLumpLeftBreastable();
									<%			if(leftBreastLumpTblList1.getOrganLeftBreastLumpId()!=null){	%>							  
													document.getElementById("organLeftBreastLumpId<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getOrganLeftBreastLumpId()%>';						
									<%			}if(leftBreastLumpTblList1.getLumpSize()!=null){	%>							  
													document.getElementById("leftlumpsize<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpSize()%>';						
									<%			}if(leftBreastLumpTblList1.getLumpQuadrant()!=null){	%>	
													<%		String str 			= 	leftBreastLumpTblList1.getLumpQuadrant().trim();
														StringTokenizer st 	= 	new StringTokenizer(str,",");
														while(st.hasMoreTokens()) {	%>							
														$("select[name='leftlumpquadrant<%=sp%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
									<%			    }
												}if(leftBreastLumpTblList1.getLumpConsistency()!=null){	%>	
													document.getElementById("leftlumpconsistency<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpConsistency()%>';							
									<%			}if(leftBreastLumpTblList1.getLumpMobility()!=null){	%>	
													document.getElementById("leftlumpmobility<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpMobility()%>';
									<%			}if(leftBreastLumpTblList1.getLumpSkin()!=null){	%>	
													document.getElementById("leftlumpskin<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpSkin()%>';
									<%			}if(leftBreastLumpTblList1.getLumpNippleAreolarComplex()!=null){	%>	
													document.getElementById("leftlumpnipplecomplex<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpNippleAreolarComplex()%>';
									<%			}if(leftBreastLumpTblList1.getLumpRemarks()!=null){	%>	
													document.getElementById("leftlumpremarks<%=sp%>").value	=	'<%=leftBreastLumpTblList1.getLumpRemarks().replaceAll("'"," " )%>';
									<%			}
												sp++;
											}%>
						<%				}
									}
								}
								if(leftBreastTblList1.getNippleDischarge()!=null){%>
									document.getElementById("leftbreastnipple").checked	=	true;
									document.getElementById("leftBreastNippleDischargeTbl").style		=	"table-row";
						<%			if(request.getAttribute("leftNippleList")!=null){			 
										leftNippleList 	=	(ArrayList<OrganLeftNippleDischargeTbl>)request.getAttribute("leftNippleList");
										for(OrganLeftNippleDischargeTbl leftNippleList1:leftNippleList){%>
											document.getElementById("leftNippleId").value	=	'<%=leftNippleList1.getLeftNippleId()%>';
							<%				if(leftNippleList1!=null && leftNippleList1.getOrganfree()!=null){
												if(leftNippleList1.getOrganfree().equals("1")){%>
													document.getElementById("leftbreastfree").checked	=	true;
								<%				}
											}if(leftNippleList1.getRetracted()!=null && leftNippleList1.getRetracted().equals("1")){%>
												document.getElementById("leftbreastretracted").checked	=	true;
							<%				}if(leftNippleList1.getInfiltrated()!=null && leftNippleList1.getInfiltrated().equals("1")){%>
												document.getElementById("leftbreastinfiltrated").checked	=	true;
							<%				}if(leftNippleList1.getPagets()!=null && leftNippleList1.getPagets().equals("1")){%>
												document.getElementById("leftbreastpagets").checked	=	true;
							<%				}if(leftNippleList1.getNippleareolarcomplex()!=null && leftNippleList1.getNippleareolarcomplex().equals("1")){%>
												document.getElementById("leftbreastnippledischarge").checked	=	true;
							<%				}if(leftNippleList1.getSerous()!=null && leftNippleList1.getSerous()==1){%>
												document.getElementById("leftbreastserous").checked	=	true;
						<%					}if(leftNippleList1.getGrumous()!=null && leftNippleList1.getGrumous()==1){%>
												document.getElementById("leftbreastgrumous").checked	=	true;
						<%					}if(leftNippleList1.getBloodStained()!=null && leftNippleList1.getBloodStained()==1){%>
												document.getElementById("leftbreastbloodstaned").checked	=	true;
						<%					}if(leftNippleList1.getSingle()!=null && leftNippleList1.getSingle()==1){%>
												document.getElementById("leftbreastsingle").checked	=	true;
						<%						if(leftNippleList1.getSingleRemarks()!=null){%>
													document.getElementById("leftbreastsingletextremarks").style	=	"table-row";
													document.getElementById("leftbreastsingletextremarks").value	=	'<%=leftNippleList1.getSingleRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%						}%>
						<%					}if(leftNippleList1.getMultiple()!=null && leftNippleList1.getMultiple()==1){%>
												document.getElementById("leftbreastmultiple").checked	=	true;
						<%							if(leftNippleList1.getMultipleRemarks()!=null){%>
													document.getElementById("leftbreastmultipletextremarks").style	=	"table-row";
													document.getElementById("leftbreastmultipletextremarks").value	=	'<%=leftNippleList1.getMultipleRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%		}%>
						
										<% }
									}%>
								<%		} %>
						<%		}
								if(leftBreastTblList1.getPain()!=null){%>
									document.getElementById("leftbreastpain").checked	=	true;
									document.getElementById("leftBreastPainTbl").style		=	"table-row";
						<%			if(leftBreastTblList1.getCyclical()!=null){
										if(leftBreastTblList1.getCyclical()==0){%>
											document.getElementById("leftbreastcyclical").checked	=	true;
						<%				}else if(leftBreastTblList1.getCyclical()==1){%>
											document.getElementById("leftbreastnoncyclical").checked	=	true;
											document.getElementById("leftBreastPainNoncyclicTbl").style		=	"table-row";
						<%					if(leftBreastTblList1.getNcDuration()!=null){	%>
												document.getElementById("leftbreastduration").value	=	'<%=leftBreastTblList1.getNcDuration()%>';
						<%					}if(leftBreastTblList1.getNcUom()!=null){	%>
												document.getElementById("leftbreastuom").value	=	'<%=leftBreastTblList1.getNcUom()%>';
						<%					}if(leftBreastTblList1.getNcRemarks()!=null){	%>
												document.getElementById("leftbreastpainremarks").value	=	'<%=leftBreastTblList1.getNcRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%					}
										}
									}
								}
								if(leftBreastTblList1.getRegionalNodes()!=null){
									if(leftBreastTblList1.getRegionalNodes()==1){%>
										document.getElementById("leftbreastnodesyes").checked	=	true;
										document.getElementById("leftbreastnodesyes").disabled	=	true;
										document.getElementById("leftbreastnodesNo").disabled	=	true;
										document.getElementById("leftBreastNodesTbl").style		=	"table-row";
							<%			if(request.getAttribute("leftBrstRegNodesList")!=null){			 
											leftBrstRegNodesList 	=	(ArrayList<OrganPatientLeftBreRegiNodesTbl>)request.getAttribute("leftBrstRegNodesList");
											for(OrganPatientLeftBreRegiNodesTbl leftBrstRegNodesList1:leftBrstRegNodesList){%>
												document.getElementById("organLeftBreRegiNodesId").value	=	'<%=leftBrstRegNodesList1.getOrganLeftBreRegiNodesId()%>';
							<%					if(leftBrstRegNodesList1.getOrganLeftBreRegiNodesId()!=null){%>
													document.getElementById("leftBrstregiId").value	=	'<%=leftBrstRegNodesList1.getOrganLeftBreRegiNodesId()%>';
							<%					}if(leftBrstRegNodesList1.getAxilla()!=null){	%>
													document.getElementById("leftbreastaxila").checked	=	true;
													document.getElementById("leftBreastAxilaTbl").style		=	"table-row";
							<%						if(leftBrstRegNodesList1.getAxillaSize()!=null){%>	
														document.getElementById("leftbreastaxilasize").value	=	'<%=leftBrstRegNodesList1.getAxillaSize()%>';
							<%						}if(leftBrstRegNodesList1.getAxillaMatted()!=null){
														if(leftBrstRegNodesList1.getAxillaMatted()==1){%>	
															document.getElementById("leftbreastaxilamaltredyes").checked	=	true;
													<%	}else if(leftBrstRegNodesList1.getAxillaMatted()==0){%>
															document.getElementById("leftbreastaxilamaltredno").checked	=	true;
													<%	}%>
							<%						}if(leftBrstRegNodesList1.getAxillaMobile()!=null){
														if(leftBrstRegNodesList1.getAxillaMobile()==1){%>	
															document.getElementById("leftbreastaxilamobileyes").checked	=	true;
													<%	}else if(leftBrstRegNodesList1.getAxillaMobile()==0){%>
															document.getElementById("leftbreastaxilamobileno").checked	=	true;
													<%	}%>
							<%						}if(leftBrstRegNodesList1.getAxillaRemarks()!=null){%>	
														document.getElementById("leftbreastaxilaremarks").value	=	'<%=leftBrstRegNodesList1.getAxillaRemarks().replaceAll("'"," " )%>';
							<%						}
												}
												if(leftBrstRegNodesList1.getSupraClavicular()!=null){	%>
													document.getElementById("leftbreastsupramicular").checked	=	true;
													document.getElementById("leftBreastSupraTbl").style		=	"table-row";
							<%						if(leftBrstRegNodesList1.getSupraClavicularSize()!=null){%>	
														document.getElementById("leftbreastsuprasize").value	=	'<%=leftBrstRegNodesList1.getSupraClavicularSize()%>';
							<%						}if(leftBrstRegNodesList1.getSupraClavicularRemarks()!=null){%>	
														document.getElementById("leftbreastsupraremarks").value	=	'<%=leftBrstRegNodesList1.getSupraClavicularRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(leftBrstRegNodesList1.getCervical()!=null){	%>
													document.getElementById("leftbreastcervical").checked	=	true;
													document.getElementById("leftBreastSupraTbl").style		=	"table-row";
							<%						if(leftBrstRegNodesList1.getCervicalSize()!=null){%>	
														document.getElementById("leftbreastsuprasize").value	=	'<%=leftBrstRegNodesList1.getCervicalSize()%>';
							<%						}if(leftBrstRegNodesList1.getCervicalRemarks()!=null){%>	
														document.getElementById("leftbreastcervicalremarks").value	=	'<%=leftBrstRegNodesList1.getCervicalRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(leftBrstRegNodesList1.getInternalMammary()!=null){	%>
													document.getElementById("leftbreastmammay").checked	=	true;
													document.getElementById("leftbreastmammaytbl").style		=	"table-row";
							<%						if(leftBrstRegNodesList1.getInternalMammaryRemarks()!=null){%>	
														document.getElementById("leftbreastmammayremarks").value	=	'<%=leftBrstRegNodesList1.getInternalMammaryRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(leftBrstRegNodesList1.getOthersRemarks()!=null){	%>
													document.getElementById("leftbreastothers").checked	=	true;
													document.getElementById("leftbreastregothremarks").style		=	"table-row";
													document.getElementById("leftbreastregothremarks").value	=	'<%=leftBrstRegNodesList1.getOthersRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						
												}
											}
										}
									}else if(leftBreastTblList1.getRegionalNodes()==0){%>
										document.getElementById("leftbreastnodesNo").checked	=	true;
							<%		}
								}
							}
						}
						
					}
					if(boneBean.getLeftBreastRemarks()!=null){%>
							document.getElementById("leftbreastcomments").value =  '<%=boneBean.getLeftBreastRemarks()%>';
						<%}
					
					if(boneBean.getRightBreastTbl()!=null && boneBean.getRightBreastTbl()==1){	
						if(request.getAttribute("rightBreastTblList")!=null){			 
							rightBreastTblList 	=	(ArrayList<OrganPatientRightBreastTbl>)request.getAttribute("rightBreastTblList");
							int ep=1;%>	
							document.getElementById("organrightbreast").checked	=	true;
							document.getElementById("rightbreastOrgan").style		=	"table-row";
							document.getElementById("breastorganRight").style			=	"table-row";
							
					<%		for(OrganPatientRightBreastTbl rightBreastTblList1:rightBreastTblList){%>
								document.getElementById("organRightBreastId").value	=	'<%=rightBreastTblList1.getOrganRightBreastId()%>';
					<%			if(rightBreastTblList1.getNormal()!=null && rightBreastTblList1.getNormal()==0){%>
									document.getElementById("rightbreastnormal").checked	=	true;
					<%			}%>
					<%			if(rightBreastTblList1.getNormal()!=null && rightBreastTblList1.getNormal()==1){	%>	
									document.getElementById("rightbreastabnormal").checked	=	true;
									document.getElementById("rightbreastabnormal").disabled	=	true;
									document.getElementById("rightbreastnormal").disabled	=	true;
									document.getElementById("rightBreastAbnormalTbl").style		=	"table-row";
						<%			if(rightBreastTblList1.getLump()!=null){	%>
										document.getElementById("rightbreastLump").checked	=	true;
						<%				if(request.getAttribute("rightBreastLumpTblList")!=null){	
											rightBreastLumpTblList 	=	(ArrayList<OrganPatientRightBreastLumpTbl>)request.getAttribute("rightBreastLumpTblList");
											int sp=1;%>	
											document.getElementById("lumpRightBreastAddRowTbl").style		=	"table-row";
											document.getElementById("lumpRightBreastTbl").style		=	"table-row";
											document.getElementById('addLRR').style				=	'table-row';
									<%		for(OrganPatientRightBreastLumpTbl rightBreastLumpTblList1:rightBreastLumpTblList){%>
												addRowToLumpRightBreastable();
									<%			if(rightBreastLumpTblList1.getOrganRightBreastLumpId()!=null){	%>							  
													document.getElementById("organRightBreastLumpId<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getOrganRightBreastLumpId()%>';						
									<%			}if(rightBreastLumpTblList1.getLumpSize()!=null){	%>							  
													document.getElementById("lumpRightSize<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpSize()%>';						
									<%			}if(rightBreastLumpTblList1.getLumpQuadrant()!=null){	%>	
													<%		String str 			= 	rightBreastLumpTblList1.getLumpQuadrant().trim();
														StringTokenizer st 	= 	new StringTokenizer(str,",");
														while(st.hasMoreTokens()) {	%>							
														$("select[name='lumpRightQuadrant<%=sp%>'] option[value='<%=st.nextToken()%>']").attr("selected", true);			
									<%			    }
											}if(rightBreastLumpTblList1.getLumpConsistency()!=null){	%>	
													document.getElementById("lumpRightConsistency<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpConsistency()%>';							
									<%			}if(rightBreastLumpTblList1.getLumpMobility()!=null){	%>	
													document.getElementById("lumpRightMobility<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpMobility()%>';
									<%			}if(rightBreastLumpTblList1.getLumpSkin()!=null){	%>	
													document.getElementById("lumpRightSkin<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpSkin().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
									<%			}if(rightBreastLumpTblList1.getLumpNippleAreolarComplex()!=null){	%>	
													document.getElementById("lumpRightNipplecomplex<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpNippleAreolarComplex()%>';
									<%			}if(rightBreastLumpTblList1.getLumpRemarks()!=null){	%>	
													document.getElementById("lumpRightRemarks<%=sp%>").value	=	'<%=rightBreastLumpTblList1.getLumpRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
									<%			}
												sp++;
											}%>
						<%				}
									}
								}
								if(rightBreastTblList1.getNippleDischarge()!=null){%>
									document.getElementById("rightbreastnipple").checked	=	true;
									document.getElementById("rightBreastNippleDischargeTbl").style		=	"table-row";
						<%			if(request.getAttribute("rightNippleList")!=null){			 
										rightNippleList 	=	(ArrayList<OrganRightNippleDischargeTbl>)request.getAttribute("rightNippleList");
										for(OrganRightNippleDischargeTbl rightNippleList1:rightNippleList){%>
											document.getElementById("rightNippleId").value	=	'<%=rightNippleList1.getRightNippleId()%>';
								<%			if(rightNippleList1!=null && rightNippleList1.getOrganfree()!=null){
												if(rightNippleList1.getOrganfree().equals("1")){%>
													document.getElementById("rightbreastfree").checked	=	true;
								<%				}
											}if(rightNippleList1.getRetracted()!=null && rightNippleList1.getRetracted().equals("1")){%>
												document.getElementById("rightbreastretracted").checked	=	true;
							<%				}if(rightNippleList1.getInfiltrated()!=null && rightNippleList1.getInfiltrated().equals("1")){%>
												document.getElementById("rightbreastinfiltrated").checked	=	true;
							<%				}if(rightNippleList1.getPagets()!=null && rightNippleList1.getPagets().equals("1")){%>
												document.getElementById("rightbreastpagets").checked	=	true;
							<%				}if(rightNippleList1.getNippleareolarcomplex()!=null && rightNippleList1.getNippleareolarcomplex().equals("1")){%>
												document.getElementById("rightbreastnippledischarge").checked	=	true;
							<%				}if(rightNippleList1.getSerous()!=null && rightNippleList1.getSerous()==1){%>
												document.getElementById("rightbreastserous").checked	=	true;
						<%					}if(rightNippleList1.getGrumous()!=null && rightNippleList1.getGrumous()==1){%>
												document.getElementById("rightbreastgrumous").checked	=	true;
						<%					}if(rightNippleList1.getBloodStained()!=null && rightNippleList1.getBloodStained()==1){%>
												document.getElementById("rightbreastbloodstaned").checked	=	true;
						<%					}if(rightNippleList1.getSingle()!=null && rightNippleList1.getSingle()==1){%>
												document.getElementById("rightbreastsingle").checked	=	true;
						<%						if(rightNippleList1.getSingleRemarks()!=null){%>
													document.getElementById("rightbreastsingletextremarks").style	=	"table-row";
													document.getElementById("rightbreastsingletextremarks").value	=	'<%=rightNippleList1.getSingleRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
						<%						}%>
						<%					}if(rightNippleList1.getMultiple()!=null && rightNippleList1.getMultiple()==1){%>
												document.getElementById("rightbreastmultiple").checked	=	true;
						<%					 if(rightNippleList1.getMultipleRemarks()!=null){%>
													document.getElementById("rightbreastmultipletextremarks").style	=	"table-row";
													document.getElementById("rightbreastmultipletextremarks").value	=	'<%=rightNippleList1.getMultipleRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
										<%		}%>
						
										<% }
									}%>
								<%		} %>
						<%		}
								if(rightBreastTblList1.getPain()!=null){%>
									document.getElementById("rightbreastpain").checked	=	true;
									document.getElementById("rightBreastPainTbl").style		=	"table-row";
						<%			if(rightBreastTblList1.getCyclical()!=null){
										if(rightBreastTblList1.getCyclical()==0){%>
											document.getElementById("rightbreastcyclical").checked	=	true;
						<%				}else if(rightBreastTblList1.getCyclical()==1){%>
											document.getElementById("rightbreastnoncyclical").checked	=	true;
											document.getElementById("rightBreastPainNoncyclicTbl").style		=	"table-row";
						<%					if(rightBreastTblList1.getNcDuration()!=null){	%>
												document.getElementById("rightbreastduration").value	=	'<%=rightBreastTblList1.getNcDuration()%>';
						<%					}if(rightBreastTblList1.getNcUom()!=null){	%>
												document.getElementById("rightbreastuom").value	=	'<%=rightBreastTblList1.getNcUom()%>';
						<%					}if(rightBreastTblList1.getNcRemarks()!=null){	%>
												document.getElementById("rightbreastpainremarks").value	=	'<%=rightBreastTblList1.getNcRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
						<%					}
										}
									}
								}
								if(rightBreastTblList1.getRegionalNodes()!=null){
									if(rightBreastTblList1.getRegionalNodes()==1){%>
										document.getElementById("rightbreastnodesyes").checked	=	true;
										document.getElementById("rightbreastnodesyes").disabled	=	true;
										document.getElementById("rightbreastnodesNo").disabled	=	true;
										document.getElementById("rightBreastNodesTbl").style		=	"table-row";
							<%			if(request.getAttribute("rightBrstRegNodesList")!=null){			 
											rightBrstRegNodesList 	=	(ArrayList<OrganPatientRightBreRegiNodesTbl>)request.getAttribute("rightBrstRegNodesList");
											for(OrganPatientRightBreRegiNodesTbl rightBrstRegNodesList1:rightBrstRegNodesList){%>
												document.getElementById("organRighttBreRegiNodesId").value	=	'<%=rightBrstRegNodesList1.getOrganRighttBreRegiNodesId()%>';
							<%					if(rightBrstRegNodesList1.getOrganRighttBreRegiNodesId()!=null){%>
													document.getElementById("rightBrstregiId").value	=	'<%=rightBrstRegNodesList1.getOrganRighttBreRegiNodesId()%>';
							<%					}if(rightBrstRegNodesList1.getAxilla()!=null){	%>
													document.getElementById("rightbreastaxila").checked	=	true;
													document.getElementById("rightBreastAxilaTbl").style		=	"table-row";
							<%						if(rightBrstRegNodesList1.getAxillaSize()!=null){%>	
														document.getElementById("rightbreastaxilasize").value	=	'<%=rightBrstRegNodesList1.getAxillaSize()%>';
							<%						}if(rightBrstRegNodesList1.getAxillaMatted()!=null){
														if(rightBrstRegNodesList1.getAxillaMatted()==1){%>	
															document.getElementById("rightbreastaxilamaltredyes").checked	=	true;
													<%	}else if(rightBrstRegNodesList1.getAxillaMatted()==0){%>
															document.getElementById("rightbreastaxilamaltredno").checked	=	true;
													<%	}%>
							<%						}if(rightBrstRegNodesList1.getAxillaMobile()!=null){
														if(rightBrstRegNodesList1.getAxillaMobile()==1){%>	
															document.getElementById("rightbreastaxilamobileyes").checked	=	true;
													<%	}else if(rightBrstRegNodesList1.getAxillaMobile()==0){%>
															document.getElementById("rightbreastaxilamobileno").checked	=	true;
													<%	}%>
							<%						}if(rightBrstRegNodesList1.getAxillaRemarks()!=null){%>	
														document.getElementById("rightbreastaxillaremarks").value	=	'<%=rightBrstRegNodesList1.getAxillaRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(rightBrstRegNodesList1.getSupraClavicular()!=null){	%>
													document.getElementById("rightbreastsupramicular").checked	=	true;
													document.getElementById("rightBreastSupraTbl").style		=	"table-row";
							<%						if(rightBrstRegNodesList1.getSupraClavicularSize()!=null){%>	
														document.getElementById("rightbreastsuprasize").value	=	'<%=rightBrstRegNodesList1.getSupraClavicularSize()%>';
							<%						}if(rightBrstRegNodesList1.getSupraClavicularRemarks()!=null){%>	
														document.getElementById("rightbreastsupraremarks").value	=	'<%=rightBrstRegNodesList1.getSupraClavicularRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(rightBrstRegNodesList1.getCervical()!=null){	%>
													document.getElementById("rightbreastcervical").checked	=	true;
													document.getElementById("rightBreastSupraTbl").style		=	"table-row";
							<%						if(rightBrstRegNodesList1.getCervicalSize()!=null){%>	
														document.getElementById("rightbreastsuprasize").value	=	'<%=rightBrstRegNodesList1.getCervicalSize()%>';
							<%						}if(rightBrstRegNodesList1.getCervicalRemarks()!=null){%>	
														document.getElementById("rightbreastsupraremarks").value	=	'<%=rightBrstRegNodesList1.getCervicalRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(rightBrstRegNodesList1.getInternalMammary()!=null){	%>
													document.getElementById("rightbreastmammay").checked	=	true;
													document.getElementById("rightbreastmammaytbl").style		=	"table-row";
							<%						if(rightBrstRegNodesList1.getInternalMammaryRemarks()!=null){%>	
														document.getElementById("rightbreastmammayremarks").value	=	'<%=rightBrstRegNodesList1.getInternalMammaryRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						}
												}
												if(rightBrstRegNodesList1.getOthersRemarks()!=null){	%>
													document.getElementById("rightbreastregothers").checked	=	true;
													document.getElementById("rightbreastregotherstext").style		=	"table-row";
													document.getElementById("rightbreastregotherstext").value	=	'<%=rightBrstRegNodesList1.getOthersRemarks().replaceAll("\\s+"," ").replaceAll("'"," " )%>';
							<%						
												}
											}
										}
									}else if(rightBreastTblList1.getRegionalNodes()==0){%>
										document.getElementById("rightbreastnodesNo").checked	=	true;
							<%		}
								}
							}
						}
					}if(boneBean.getRightBreastRemarks()!=null){%>
							document.getElementById("rightbreastcomments").value =  '<%=boneBean.getRightBreastRemarks()%>';
						<%}
				}if(request.getAttribute("neurologicalExaList")!=null){%>
					document.getElementById("neurologicalTbl").style			=	"table-row";
				<%	neurologicalExaList 	=	(ArrayList<OrganPatientNeurologyTbl>)request.getAttribute("neurologicalExaList");
					for(OrganPatientNeurologyTbl neurologicalExaList1:neurologicalExaList){%>
					
					<%if(neurologicalExaList1.getgCS()!=null){%>
					  document.getElementById("cgs").value=  '<%=neurologicalExaList1.getgCS().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			       	<%}if(neurologicalExaList1.getOrganNeurologyId()!=null){%>
					  document.getElementById("organNeurologyId").value=  '<%=neurologicalExaList1.getOrganNeurologyId()%>';
			       	<%}if(neurologicalExaList1.getCranialNervesExamination()!=null){%>
					  document.getElementById("cranialnervous").value=  '<%=neurologicalExaList1.getCranialNervesExamination().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getUpperLimbs()!=null){%>
						  document.getElementById("cranialnervousupperlimbs").value=  '<%=neurologicalExaList1.getUpperLimbs().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getLowerLimbs()!=null){%>
						  document.getElementById("cranialnervouslowerlimbs").value=  '<%=neurologicalExaList1.getLowerLimbs().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getBiceps()!=null){%>
					  document.getElementById("biceps").value=  '<%=neurologicalExaList1.getBiceps().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			       	<%}if(neurologicalExaList1.getTriceps()!=null){%>
					  document.getElementById("triceps").value=  '<%=neurologicalExaList1.getTriceps().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getKneeJoint()!=null){%>
						  document.getElementById("kneejoin").value=  '<%=neurologicalExaList1.getKneeJoint().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getAnkleJoint()!=null){%>
						  document.getElementById("anclejoin").value=  '<%=neurologicalExaList1.getAnkleJoint().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getPlantar()!=null){%>
					  document.getElementById("plantr").value=  '<%=neurologicalExaList1.getPlantar().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			       	<%}if(neurologicalExaList1.getSensoryExamination()!=null){%>
					  document.getElementById("sensorstext").value=  '<%=neurologicalExaList1.getSensoryExamination().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}if(neurologicalExaList1.getCerebellarExamination()!=null){%>
						  document.getElementById("cerebellartext").value=  '<%=neurologicalExaList1.getCerebellarExamination().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
					<%}
				}
			   }if(boneBean.getNeurologicalExamRemarks()!=null){%>
			      document.getElementById("neurologicalremarks").style			=	"table-row";
				  document.getElementById("neurologicalcomments").value='<%=boneBean.getNeurologicalExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%}
			   if(boneBean.getThoracicExamTbl()!=null && boneBean.getThoracicExamTbl()==1){	
				   if(request.getAttribute("thoracicExaList")!=null){	
                    			 
						thoracicExaList 	=	(ArrayList<OrganPatientThoracicExamTbl>)request.getAttribute("thoracicExaList");
						int ep=1;%>	
						document.getElementById("thoracic").checked	=	true;
						document.getElementById("thoracic").readonly	=	true;
						document.getElementById("thoracic").disabled	=	true;
						document.getElementById("thoracicAbsent").disabled	=	true;
						document.getElementById("thoracicNormal").disabled	=	true;
						document.getElementById("organThoracicTbl").style			=	"table-row";
						document.getElementById("thoracicremarks").style				=	"table-row";
						document.getElementById('addT').style				=	'table-row';					
				<%		for(OrganPatientThoracicExamTbl thoracicExaList1:thoracicExaList){%>
							addRowToThoracicTable();
				<%			if(thoracicExaList1.getThoracicExamSite()!=null){	%>							  
								document.getElementById("thoracicsite<%=ep%>").value	=	'<%=thoracicExaList1.getThoracicExamSite().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
				<%			}if(thoracicExaList1.getLaterality()!=null){	%>							  
								document.getElementById("thoraciclaterality<%=ep%>").value	=	'<%=thoracicExaList1.getLaterality()%>';						
				<%			}if(thoracicExaList1.getSize()!=null){	%>	
								document.getElementById("thoracicsize<%=ep%>").value	=	'<%=thoracicExaList1.getSize()%>';
				<%			}if(thoracicExaList1.getLesion()!=null){	%>	
								document.getElementById("thoracictypeofgrowth<%=ep%>").value	=	'<%=thoracicExaList1.getLesion().replaceAll("\\s+", " ").replaceAll("'"," " )%>';							
				<%			}if(thoracicExaList1.getConsistency()!=null){	%>	
								document.getElementById("thoracicconsistency<%=ep%>").value	=	'<%=thoracicExaList1.getConsistency()%>';
				<%			}if(thoracicExaList1.getExtentOfLesion()!=null){	%>	
								document.getElementById("thoracicextentofgrowth<%=ep%>").value	=	'<%=thoracicExaList1.getExtentOfLesion().replaceAll("\\s+", " ").replaceAll("'"," " )%>';							
				<%			}if(thoracicExaList1.getSvco()!=null){	%>	
								document.getElementById("thoracicsvco<%=ep%>").value	=	'<%=thoracicExaList1.getSvco()%>';
				<%			}if(thoracicExaList1.getPleuralEffusion()!=null){	%>	
								document.getElementById("thoracicplural<%=ep%>").value	=	'<%=thoracicExaList1.getPleuralEffusion()%>';							
				<%			}if(thoracicExaList1.getPericardialEffusion()!=null){	%>	
								document.getElementById("thoracicpericardial<%=ep%>").value	=	'<%=thoracicExaList1.getPericardialEffusion()%>';
				<%			}if(thoracicExaList1.getOthersSites()!=null){	%>	
								document.getElementById("thoracicotherssites<%=ep%>").value	=	'<%=thoracicExaList1.getOthersSites()%>';
				<%			}if(thoracicExaList1.getOrganThoracicId()!=null){	%>	
								document.getElementById("organThoracicId<%=ep%>").value	=	'<%=thoracicExaList1.getOrganThoracicId()%>';
				<%			}
							ep++;%>	
				<%		}
					}
				 }else if(boneBean.getThoracicExamTbl()!=null && boneBean.getThoracicExamTbl()==0){%>
					document.getElementById("organThoracicTbl").style			=	"table-row";
					document.getElementById("thoracicAbsent").checked	=	true;
					document.getElementById("thoracicremarks").style				=	"table-row";
				<%}else if(boneBean.getThoracicExamTbl()!=null && boneBean.getThoracicExamTbl()==2){%>
					 document.getElementById("organThoracicTbl").style			=	"table-row";
					document.getElementById("thoracicNormal").checked	=	true;
					document.getElementById("thoracicremarks").style				=	"table-row";
				<%}
				if(boneBean.getThoracicExamRemarks()!=null){%>
					  document.getElementById("thoraciccomments").value='<%=boneBean.getThoracicExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(boneBean.getPerAbdomenExterGentaliaExamTbl()!=null && boneBean.getPerAbdomenExterGentaliaExamTbl()==1){	
				   if(request.getAttribute("abdominalExtList")!=null){	
                    			 
					abdominalExtList 	=	(ArrayList<OrganPatientAbdomenExternalTbl>)request.getAttribute("abdominalExtList");
					int ep=1;%>	
					document.getElementById("genito").checked	=	true;
					document.getElementById("genito").readonly	=	true;
					document.getElementById("genito").disabled	=	true;
					document.getElementById("genitoExtAbsent").disabled	=	true;
					document.getElementById("genitoExtNormal").disabled	=	true;
					document.getElementById("organGenitoTbl").style			=	"table-row";
					document.getElementById("perabdominextremarks").style				=	"table-row";
					document.getElementById('addG').style				=	'table-row';					
			<%		for(OrganPatientAbdomenExternalTbl abdominalExtList1:abdominalExtList){%>
						addRowToGenitoTable();
			<%			if(abdominalExtList1.getSite()!=null){	%>							  
							document.getElementById("genitoPerAbdExtsite<%=ep%>").value	=	'<%=abdominalExtList1.getSite()%>';						
			<%			}if(abdominalExtList1.getLaterality()!=null){	%>							  
							document.getElementById("genitoPerAbdExtLaterality<%=ep%>").value	=	'<%=abdominalExtList1.getLaterality()%>';						
			<%			}if(abdominalExtList1.getAbdomenSize()!=null){	%>	
							document.getElementById("genitoPerAbdExtSize<%=ep%>").value	=	'<%=abdominalExtList1.getAbdomenSize()%>';
			<%			}if(abdominalExtList1.getTypeOfGrowth()!=null){	%>	
							document.getElementById("genitoPerAbdextTypeofgrowth<%=ep%>").value	=	'<%=abdominalExtList1.getTypeOfGrowth()%>';							
			<%			}if(abdominalExtList1.getConsistency()!=null){	%>	
							document.getElementById("genitoPerAbdExtconsistency<%=ep%>").value	=	'<%=abdominalExtList1.getConsistency()%>';
			<%			}if(abdominalExtList1.getTenderness()!=null){	%>	
							document.getElementById("genitoPerAbdExttenderness<%=ep%>").value	=	'<%=abdominalExtList1.getTenderness()%>';
			<%			}if(abdominalExtList1.getMobility()!=null){	%>	
							document.getElementById("genitoPerAbdExtMobility<%=ep%>").value	=	'<%=abdominalExtList1.getMobility()%>';							
			<%			}if(abdominalExtList1.getOthers()!=null){	%>	
							document.getElementById("genitoPerAbdExtOthers<%=ep%>").value	=	'<%=abdominalExtList1.getOthers().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%			}if(abdominalExtList1.getOrganAbdomenId()!=null){	%>	
							document.getElementById("organAbdomenId<%=ep%>").value	=	'<%=abdominalExtList1.getOrganAbdomenId()%>';
			<%			}ep++;%>	
			<%			}
					}
				 }else if(boneBean.getPerAbdomenExterGentaliaExamTbl()!=null && boneBean.getPerAbdomenExterGentaliaExamTbl()==0){%>
					document.getElementById("organGenitoTbl").style			=	"table-row";
					document.getElementById("genitoExtAbsent").checked	=	true;
					document.getElementById("perabdominextremarks").style				=	"table-row";
				<%}else if(boneBean.getPerAbdomenExterGentaliaExamTbl()!=null && boneBean.getPerAbdomenExterGentaliaExamTbl()==2){%>
					 document.getElementById("organGenitoTbl").style			=	"table-row";
					document.getElementById("genitoExtNormal").checked	=	true;
					document.getElementById("perabdominextremarks").style				=	"table-row";
				<%}
				if(boneBean.getPerAbdomenExterGentaliaExamRemarks()!=null){%>
					  document.getElementById("perabdominextcomments").value='<%=boneBean.getPerAbdomenExterGentaliaExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}
				if(boneBean.getPerRectalExamTbl()!=null && boneBean.getPerRectalExamTbl()==1){	
				   if(request.getAttribute("rectalUrologyExaList")!=null){	
                    			 
					rectalUrologyExaList 	=	(ArrayList<OrganPatientRectalUrologyExamTbl>)request.getAttribute("rectalUrologyExaList");
					int ep=1;%>	
					document.getElementById("genitoperrectal").checked	=	true;
					document.getElementById("genitoperrectal").readonly	=	true;
					document.getElementById("genitoperrectal").disabled	=	true;
					document.getElementById("genitoPerrectalAbsent").disabled	=	true;
					document.getElementById("genitoPerrectalnormal").disabled	=	true;
					document.getElementById("organGenitoPerRectalTbl").style			=	"table-row";
					document.getElementById("organgenitoperrectalremarks").style				=	"table-row";
					document.getElementById('addGPR').style				=	'table-row';					
			<%		for(OrganPatientRectalUrologyExamTbl rectalUrologyExaList1:rectalUrologyExaList){%>
						addRowToGenitoPerRectalTable();
			<%			if(rectalUrologyExaList1.getFindings()!=null){	%>							  
							document.getElementById("genitoPerRecfindings<%=ep%>").value	=	'<%=rectalUrologyExaList1.getFindings().replaceAll("\\s+", " ").replaceAll("'"," " )%>';						
			<%			}if(rectalUrologyExaList1.getOrganRectalUrologyId()!=null){	%>							  
							document.getElementById("organAbdomenSpeciExamId<%=ep%>").value	=	'<%=rectalUrologyExaList1.getOrganRectalUrologyId()%>';						
			<%			}ep++;%>	
			<%			}
						
					}
				 }else if(boneBean.getPerRectalExamTbl()!=null && boneBean.getPerRectalExamTbl()==0){%>
					document.getElementById("organGenitoPerRectalTbl").style			=	"table-row";
					document.getElementById("genitoPerrectalAbsent").checked	=	true;
					document.getElementById("organgenitoperrectalremarks").style				=	"table-row";
				<%}else if(boneBean.getPerRectalExamTbl()!=null && boneBean.getPerRectalExamTbl()==2){%>
					 document.getElementById("organGenitoPerRectalTbl").style			=	"table-row";
					document.getElementById("genitoPerrectalnormal").checked	=	true;
					document.getElementById("organgenitoperrectalremarks").style				=	"table-row";
				<%}
				if(boneBean.getPerRectalExamRemarks()!=null){%>
					 document.getElementById("organgenitoperrectalcomments").value='<%=boneBean.getPerRectalExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}if(boneBean.getPerVaginalExamTbl()!=null && boneBean.getPerVaginalExamTbl()==1){	
				   if(request.getAttribute("veginalUrologyList")!=null){	
                    			 
					veginalUrologyList 	=	(ArrayList<OrganPatientVaginalUrologyExamTbl>)request.getAttribute("veginalUrologyList");
					int ep=1;%>	
					document.getElementById("genitovaginal").checked	=	true;
					document.getElementById("genitovaginal").readonly	=	true;
					document.getElementById("genitovaginal").disabled	=	true;
					document.getElementById("genitovaginalAbsent").disabled	=	true;
					document.getElementById("genitovaginalnormal").disabled	=	true;
					document.getElementById("organGenitoVaginalTbl").style			=	"table-row";
					document.getElementById("pervaginalremarks").style				=	"table-row";
					document.getElementById('addV').style				=	'table-row';					
			<%		for(OrganPatientVaginalUrologyExamTbl veginalUrologyList1:veginalUrologyList){%>
						addRowToGenitoVaginalTable();
			<%			if(veginalUrologyList1.getFindings()!=null){	%>							  
							document.getElementById("genitoVagfindings<%=ep%>").value	=	'<%=veginalUrologyList1.getFindings().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
									
			<%			}if(veginalUrologyList1.getOrganRectalVaginalId()!=null){	%>					  
							document.getElementById("organRectalVaginalId<%=ep%>").value	=	'<%=veginalUrologyList1.getOrganRectalVaginalId()%>';
									
			<%			}ep++;%>	
			<%			}
					}
				 }else if(boneBean.getPerVaginalExamTbl()!=null && boneBean.getPerVaginalExamTbl()==0){%>
					document.getElementById("organGenitoVaginalTbl").style			=	"table-row";
					document.getElementById("genitovaginalAbsent").checked	=	true;
					document.getElementById("pervaginalremarks").style				=	"table-row";
				<%}else if(boneBean.getPerVaginalExamTbl()!=null && boneBean.getPerVaginalExamTbl()==2){%>
					 document.getElementById("organGenitoVaginalTbl").style			=	"table-row";
					document.getElementById("genitovaginalnormal").checked	=	true;
					document.getElementById("pervaginalremarks").style				=	"table-row";
				<%}
				if(boneBean.getPerVaginalExamRemarks()!=null){%>
					  document.getElementById("pervaginalcomments").value='<%=boneBean.getPerVaginalExamRemarks().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
				<%}
				if(patInitialBean.getLifestylHabits()!=null && patInitialBean.getLifestylHabits()==1){
				 if(request.getAttribute("lifeStyleList")!=null){%>
					  document.getElementById("lhRow").style			=	"table-row";
					<% lifeStyleList 	=	(ArrayList<OrganPatientLifestyleHistoryTbl>)request.getAttribute("lifeStyleList");
					 int ep=1;%>
					 document.getElementById("lhCheck").checked	=	true;
					 document.getElementById("lhCheck").disabled = true;
					 document.getElementById("lhCheckNo").disabled = true;
					 <%	for(OrganPatientLifestyleHistoryTbl lifeStyleList1:lifeStyleList){%>
					     addRowToPersonalTable('','');
			<%	        if(lifeStyleList1.getMasterPersonalHistoryTbl().getPersonalHistoryId()!=null){	%>							  
							document.getElementById("hpersonalHistorys<%=ep%>").value	=	'<%=lifeStyleList1.getMasterPersonalHistoryTbl().getPersonalHistoryId()%>';	                         							
			<%			}
                  		if(lifeStyleList1.getDescription()!=null){	%>							  
							document.getElementById("pdescription<%=ep%>").value	=	'<%=lifeStyleList1.getDescription()%>';	                         							
			<%			}
						ep++; 
					}%>
				<% }
				}else if(patInitialBean.getLifestylHabits()!=null && patInitialBean.getLifestylHabits()==0){%>
					 document.getElementById("lhCheckNo").checked	=	true;
			<%  }
				%>
			<%if(patInitialBean.getPlanOfCare()!=null){%>
				document.getElementById("planOfCare").value	=	'<%=patInitialBean.getPlanOfCare().replaceAll("\\s+", " ").replaceAll("'"," " )%>';
			<%}%>				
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
				var url='tnm.do?dispatch=fetch&patientId='+document.getElementById('patId').value+'&episodeId='+document.getElementById('episodeId').value;
				var targetWin = window.open(url,'_blank','scrollbars=yes,dialogWidth:900,dialogHeight:650;');
				
			}
			function rx(type){
				var url='rx.do?dispatch=fetchForRx&patientId='+document.getElementById('patId').value+'&episodeId='+document.getElementById('episodeId').value+'&payrCategory='+document.getElementById("payrCategory").innerHTML;
				var targetWin = window.open(url,'_blank','scrollbars=yes,dialogWidth:900,dialogHeight:650;');
			}
			function PR(type){
				var url='patientreferalls.do?dispatch=fetchForRx&patientId='+document.getElementById('patId').value+'&episodeId='+document.getElementById('episodeId').value+'&payrCategory='+document.getElementById("payrCategory").innerHTML;
				var targetWin = window.open(url,'_blank','scrollbars=yes,width:900,hight:650;');
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#icdcodeajax" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIcdCode",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #icdcodeid ").val( ui.item.id );
						document.getElementById("icdcodeid").readOnly=true;
						$(" #icdcodeajax").val( ui.item.desc );
						document.getElementById("icdcodeajax").readOnly=true;
						getIcdCode(ui.item.id);
						return false;
						},
					
						change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("icdcodeid").value='';
							document.getElementById("icdcodeajax").value='';
							return false;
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
					.append( "<a>" + item.minorcode +"-"+item.majordescription+"</a>"+"-"+item.desc+"</a>")
					.appendTo( ul );
					
				};	
				
			});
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
			var targetWin = window.open(url,'_blank','overflow:auto,scrollbars=yes,dialogWidth:500,dialogHeight:500;');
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
		function addRowToPrCmpltsTable() {
				var mlastRow=document.getElementById('prCmpltsTbl').rows.length-1;
				var tbl = document.getElementById('prCmpltsTbl');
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
					var textNode = document.createTextNode('Complaint');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Duration');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Duration UOM');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Delete');
					cell5.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('prCmpltsTblLength').value=iteration;
				if(mlastRow>=0){
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
									
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="precomplaint"+ iteration;
					el1h.name="precomplaint"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					el1h.onclick = function(){testForComplaints(iteration)};
					var el1h1 = document.createElement('input');
					el1h1.type = 'hidden';
					el1h1.name = 'organPreId' + iteration;
					el1h1.id = 'organPreId' + iteration;
					cell1.appendChild(el1h);
					cell1.appendChild(el1h1);			
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.type="text";
					multiple="multiple"
					el2.id="preCmpltsLaterality"+ iteration;
					el2.name="preCmpltsLaterality"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="RIGHT"; 
					objOption1.value="RIGHT";
					el2.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LEFT"; 
					objOption2.value="LEFT";
					el2.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="BOTH"; 
					objOption3.value="BOTH";
					el2.options.add(objOption3) 
					cell2.appendChild(el2);
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="preCmpltsDuration"+ iteration;
					el3.name="preCmpltsDuration"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2"; 
					objOption2.value="2";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3"; 
					objOption3.value="3";
					el3.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="4"; 
					objOption4.value="4";
					el3.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="5"; 
					objOption5.value="5";
					el3.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="6"; 
					objOption6.value="6";
					el3.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="7"; 
					objOption7.value="7";
					el3.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="8"; 
					objOption8.value="8";
					el3.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="9"; 
					objOption9.value="9";
					el3.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="10"; 
					objOption10.value="10";
					el3.options.add(objOption10)
					var objOption11 = document.createElement('option') ;  
					objOption11.text="11"; 
					objOption11.value="11";
					el3.options.add(objOption11)
					var objOption12 = document.createElement('option') ;  
					objOption12.text="12"; 
					objOption12.value="12";
					el3.options.add(objOption12)
					var objOption13 = document.createElement('option') ;  
					objOption13.text="13"; 
					objOption13.value="13";
					el3.options.add(objOption13)
					var objOption14 = document.createElement('option') ;  
					objOption14.text="14"; 
					objOption14.value="14";
					el3.options.add(objOption14)
					var objOption15 = document.createElement('option') ;  
					objOption15.text="15"; 
					objOption15.value="15";
					el3.options.add(objOption15)
					
					var objOption16 = document.createElement('option') ;  
					objOption16.text="16"; 
					objOption16.value="16";
					el3.options.add(objOption16)
					var objOption17 = document.createElement('option') ;  
					objOption17.text="17"; 
					objOption17.value="17";
					el3.options.add(objOption17)
					var objOption18 = document.createElement('option') ;  
					objOption18.text="18"; 
					objOption18.value="18";
					el3.options.add(objOption18)
					var objOption19 = document.createElement('option') ;  
					objOption19.text="19"; 
					objOption19.value="19";
					el3.options.add(objOption19)
					var objOption20 = document.createElement('option') ;  
					objOption20.text="20"; 
					objOption20.value="20";
					el3.options.add(objOption20)
					var objOption21 = document.createElement('option') ;  
					objOption21.text="21"; 
					objOption21.value="21";
					el3.options.add(objOption21)
					var objOption22 = document.createElement('option') ;  
					objOption22.text="22"; 
					objOption22.value="22";
					el3.options.add(objOption22)
					var objOption23 = document.createElement('option') ;  
					objOption23.text="23"; 
					objOption23.value="23";
					el3.options.add(objOption23)
					var objOption24 = document.createElement('option') ;  
					objOption24.text="24"; 
					objOption24.value="24";
					el3.options.add(objOption24)
					var objOption25 = document.createElement('option') ;  
					objOption25.text="25"; 
					objOption25.value="25";
					el3.options.add(objOption25)
					var objOption26 = document.createElement('option') ;  
					objOption26.text="26"; 
					objOption26.value="26";
					el3.options.add(objOption26)
					var objOption27 = document.createElement('option') ;  
					objOption27.text="27"; 
					objOption27.value="27";
					el3.options.add(objOption27)
					var objOption28 = document.createElement('option') ;  
					objOption28.text="28"; 
					objOption28.value="28";
					el3.options.add(objOption28)
					var objOption29 = document.createElement('option') ;  
					objOption29.text="29"; 
					objOption29.value="29";
					el3.options.add(objOption29)
					var objOption30 = document.createElement('option') ;  
					objOption30.text="30"; 
					objOption30.value="30";
					el3.options.add(objOption30)
					
					var el3h = document.createElement('input');
					el3h.type = 'hidden';
					el3h.name = 'organPreId' + iteration;
					el3h.id = 'organPreId' + iteration;
					cell3.appendChild(el3);
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('SELECT');
					el4h.className	=	"input_field_mdropdown validate[optional]";	
					el4h.id="preCmpltsDurationUom"+ iteration;
					el4h.name="preCmpltsDurationUom"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Day/s"; 
					objOption1.value="Day/s";
					el4h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Week/s"; 
					objOption2.value="Week/s";
					el4h.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="Month/s"; 
					objOption3.value="Month/s";
					el4h.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="Year/s"; 
					objOption4.value="Year/s";
					el4h.options.add(objOption4)
					cell4.appendChild(el4h);
					var cell5 = row.insertCell(5);
					var el5h = document.createElement('img');
					el5h.id = iteration;
					el5h.name = 'preCmpltsDel'+iteration;
					el5h.src="images/delete.png";
					el5h.onclick = function(event){deleteRecordFromPrCmpltsTable(event.target.id)};
					cell5.appendChild(el5h);
				}
			}
			function deleteRecordFromPrCmpltsTable(event) {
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
								var tbl 		= 	document.getElementById('prCmpltsTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("prCmpltsTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('precomplaint' + i).id				=	'precomplaint' + j;
											document.getElementById('precomplaint' + j).name			=	'precomplaint' + j;
											
											document.getElementById('preCmpltsLaterality' + i).id				=	'preCmpltsLaterality' + j;
											document.getElementById('preCmpltsLaterality' + j).name			=	'preCmpltsLaterality' + j;
											
											document.getElementById('preCmpltsDuration' + i).id		=	'preCmpltsDuration' + j;
											document.getElementById('preCmpltsDuration' + j).name	=	'preCmpltsDuration' + j;
											
											document.getElementById('preCmpltsDurationUom' + i).id	=	'preCmpltsDurationUom' + j;
											document.getElementById('preCmpltsDurationUom' + j).name=	'preCmpltsDurationUom' + j;											
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'preCmpltsDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromPrCmpltsTable(event.target.id)};
										}(i));
									}
									document.getElementById('prCmpltsTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('prCmpltsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromPrCmpltsTable(event.target.id)};
							}
						}
					});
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
				el2.className	=	'input_field_mdropdown validate[optional]' ;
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
				el4.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSpCross]]');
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
				objOption1.text="ULCERO-PROLIFERATIVE"; 
				objOption1.value="ULCERO-PROLIFERATIVE";
				el5.options.add(objOption1)
				var objOption2 = document.createElement('option') ;  
				objOption2.text="ULCERATIVE"; 
				objOption2.value="ULCERATIVE";
				el5.options.add(objOption2)
				var objOption3 = document.createElement('option') ;  
				objOption3.text="VERRUCOUS"; 
				objOption3.value="VERRUCOUS";
				el5.options.add(objOption3)
				var objOption4 = document.createElement('option') ;  
				objOption4.text="INFILTRATIVE"; 
				objOption4.value="INFILTRATIVE";
				el5.options.add(objOption4)
				var objOption5 = document.createElement('option') ;  
				objOption5.text="NON-ULCERATIVE"; 
				objOption5.value="NON-ULCERATIVE";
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
				objOption1.text="HARD"; 
				objOption1.value="HARD";
				el6.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="FIRM"; 
				objOption2.value="FIRM";
				el6.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="SOFT"; 
				objOption3.value="SOFT";
				el6.options.add(objOption3) 
				cell6.appendChild(el6);
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type="checkbox";
				el7.id="headneckmucosa"+ iteration;
				el7.name="headneckmucosa"+ iteration;
				el7.value="1";
				cell7.appendChild(el7);
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('input');
				el8.type="checkbox";
				el8.id="headnecksofttissue"+ iteration;
				el8.name="headnecksofttissue"+ iteration;
				el8.value="1";
				cell8.appendChild(el8);
				var cell9 = row.insertCell(9);
				var el9 = document.createElement('input');
				el9.type="checkbox";
				el9.id="headneckbone"+ iteration;
				el9.name="headneckbone"+ iteration;
				el9.value="1";
				cell9.appendChild(el9);
				var cell10 = row.insertCell(10);
				var el10 = document.createElement('input');
				el10.type="checkbox";
				el10.id="headneckskin"+ iteration;
				el10.name="headneckskin"+ iteration;
				el10.value="1";
				cell10.appendChild(el10);
				var cell11 = row.insertCell(11);
				var el11 = document.createElement('input');
				el11.type="checkbox";
				el11.id="headneckmuscle"+ iteration;
				el11.name="headneckmuscle"+ iteration;
				el11.value="1";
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
			var desc;
			var ii;
			function testForComplaints(i){
				ii	=	i;
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#precomplaint"+i ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchComplaints", 
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						desc	=	ui.item.desc;
						abc(ui.item.desc);
						return false;
						},
					
						change: function( event, ui ) {
						if(ui.item==null){
							return false;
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
					.append( "<a>" + item.id +"-"+item.desc+"</a>")
					.appendTo( ul );
					
				};	
				
			}
			function abc(val){
				document.getElementById("precomplaint"+ii).value	=	val;
			}
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3 id="titletxt1">Patient Organs</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="PatientOrgans.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td>
								<div id="sidr">
									<ul>
										<li class="labMainClass">Laboratory
											<ul>
												<li><a id ="Biochemistry" class="labClass" onclick ="openGridForServices(this.id)" href="#">Biochemistry</a></li>
												<li><a id="Hematology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Hematology & Hemostasis</a></li>
												<li><a id="Immunohistochemistry" class="labClass" onclick ="openGridForServices(this.id)" href="#">Immunohistochemistry</a></li>
												<li><a id="Microbiology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Microbiology</a></li>
												<li><a id="Histopathology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Histopathology</a></li>
											</ul>
										</li>
										<li class="radMainClass">Radiology
											<ul>
												<li><a id="XRay" class="radClass" onclick ="openGridForServices(this.id)" href="#">XRay</a></li>
												<li><a id="Sonogram" class="radClass" onclick ="openGridForServices(this.id)" href="#">Ultrasonography</a></li>
												<li><a id="CT" class="radClass" onclick ="openGridForServices(this.id)" href="#">CT Scan</a></li>
												<li><a id="MRI" class="radClass" onclick ="openGridForServices(this.id)" href="#">MRI</a></li>
												<li><a id="Nuclear" class="radClass" onclick ="openGridForServices(this.id)" href="#">Nuclear Medicine</a></li>
												<li><a id="PET" class="radClass" onclick ="openGridForServices(this.id)" href="#">PET CT</a></li>
												<li><a id="MammoGraphy" class="radClass" onclick ="openGridForServices(this.id)" href="#">Mammography</a></li>
												<li><a id="BMD" class="radClass" onclick ="openGridForServices(this.id)" href="#">BMD</a></li>
												
												<li><a id="Other" class="radClass" onclick ="openGridForServices(this.id)" href="#">Other Radiology</a></li>
											</ul>
										</li>
										<li><a id="cardVasc" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Cardio Vascular</a></li>
										<li><a id="Pulmonary" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Pulmonary</a></li>
										<li><a id="NeuroDiag" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Neuro Diagnostics</a></li>
										<li class="rehabMainClass">Rehabilitation
											<ul>
												<li><a id="Ortho" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Ortho</a></li>
												<li><a id="Neuro" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Neuro</a></li>
												<li><a id="Cardiac" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Cardiac</a></li>
											</ul>
										</li>
									</ul>
								</div>
							</td>								
							<td>
								<table width="100%" border="0">
								<%	if(epiReqForm!=null && epiReqForm.getEpisodeType()!=null){
									    	if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd"))&& category.equalsIgnoreCase("CASH")){%>
									<table width="100%" border="0">
										<tr>
											<td> 
												<div id="patientBanner1" class="patientBanner1">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
									</table>
								<%}else if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd") )&& (category.equalsIgnoreCase("ARS") || category.equalsIgnoreCase("ARSAP") || category.equalsIgnoreCase("ARSTG") ))  {%>
									<table width="100%" border="0">
										<tr>
											<td> 
												<div id="patientBanner2" class="patientBanner2">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
									</table>
									<%			}
           	                 else if((epiReqForm.getEpisodeType().equalsIgnoreCase("opd") || epiReqForm.getEpisodeType().equalsIgnoreCase("hlck") || epiReqForm.getEpisodeType().equalsIgnoreCase("proc") || epiReqForm.getEpisodeType().equalsIgnoreCase("rtd")) && category!="ARS" && category!="ARSAP" && category!="ARSTG" && category!="CASH"  )   {%>
				                     <table width="100%" border="0">
										<tr>
											<td> 
												<div id="patientBanner3" class="patientBanner3">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
									</table>
							 <%			}	}%>	
							 <%	if(epiReqForm!=null && epiReqForm.getEpisodeType()!=null){
						        if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg")) && category.equalsIgnoreCase("CASH")){
								    %>
							  <table width="100%" border="0">
										<tr>
											<td> 
												<div id="patientBanner1" class="patientBanner1">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
								</table>
					      <%}else if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg"))&& (category.equalsIgnoreCase("ARS") || category.equalsIgnoreCase("ARSAP") || category.equalsIgnoreCase("ARSTG") ))  {
							   %>
                                <table width="100%" border="0">
										<tr>
											<td> 
												<div id="patientBanner2" class="patientBanner2">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
								</table>
						    <%   }  
                      	    else if((epiReqForm.getEpisodeType().equalsIgnoreCase("ipd") || epiReqForm.getEpisodeType().equalsIgnoreCase("dac") || epiReqForm.getEpisodeType().equalsIgnoreCase("emg"))  && category!="ARS" && category!="ARSAP" && category!="ARSTG" && category!="CASH"  )   {
								 %>
                                 <table width="100%" border="0">
 										<tr>
											<td> 
												<div id="patientBanner3" class="patientBanner3">
													<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
													<tr>
														<td width="10%">Patient Name</td>
														<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
														<td width="10%">Patient ID</td>
														<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
														<td width="10%" align="left">Marital Status</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="maritalStatus" value=""></label></strong></td>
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
											</td>
										</tr>
								</table>
							<%	}} %>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>History From:</h3>
											</td>
										</tr>
										<tr width="100%">
											<td width="7%">									
												&nbsp;&nbsp;<input type="checkbox" name="patientCheck" id="patientCheck" onChange="displayPatient()">&nbsp;Patient &nbsp;&nbsp;
												<input type="hidden" name="patientAssessmentId" id="patientAssessmentId">
											</td>
											<td width="13%">
												<input type="checkbox" name="otherCheck" id="otherCheck" onChange="displayOther();">&nbsp;Others&nbsp;(Please Specify)<textarea  id="otherVal" size="11" name="otherVal"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
											</td>
											
										</tr>
										<tr width="100%">
											<td width="25%">									
												&nbsp;&nbsp;<input type="checkbox" name="reasonCheck" id="reasonCheck" onChange="displayReason();">&nbsp;History Not Assessed (Please Specify Reason)
											</td>
											<td width="75%">
												<textarea   id="reasonVal" size="11" name="reasonVal"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>PRESENTING COMPLAINTS: &nbsp;<input type="checkbox" name="preComp" id="preComp" onchange="hidePrCmpltsTbl()" ><input type="hidden" name="organPatHisId" id="organPatHisId"></h3>
											</td>
										</tr>						
										<tr>
											<td>
												<table  id="prCmpltsTbl" border="0" width="100%"></table>
												<input type="hidden" name="prCmpltsTblLength" id="prCmpltsTblLength" />
												<input type="button" id="add1" name="add1" value="Add Row" onclick="addRowToPrCmpltsTable();" style="display:none" />
											</td>
										</tr>	
									</table>
									<table>
										<tr>
											<td>									
												<h3>NEGATIVE HISTORY:&nbsp;</h3>
											</td>
											<td>
												<textarea cols=20  id="neghis" size="11" name="neghis"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
										</tr>
									</table>	
									
									<table>
										<tr>
											<td>									

												<h3>H/O PRESENT ILLNESS:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</h3>
											</td>
											<td>
												<textarea cols=20  id="hopi" size="11" name="hopi"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
										</tr>
									</table>
									<table>
										<tr>
											<td>									

												<h3>PAST HISTORY: &nbsp;YES<input type="checkbox" name="pasthis" id="pasthis" onchange="hidePasthisTbl()">NO&nbsp;<input type="checkbox" name="pasthisno" id="pasthisno" onchange="hidePasthisTbl1()">
											</td>
											</tr>
										<tr>
											<td>
												<table name="pasthisyes" id="pasthisyes" style="display:none" class="test">
													<tr>
														<td>									
															<h3>H/O of Surgeries in the Past &nbsp;<input type="checkbox" name="surgpast" id="surgpast" onChange="displayPastsurgery();">
														</td>
														<td>
																<textarea cols=20  id="surgpasttext" size="11" name="surgpasttext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>		
													</tr>
													<tr>
														<td>									
															<h3>H/O of Any major illness in the Past: &nbsp;<input type="checkbox" name="majorpastsurg" id="majorpastsurg" onChange="displayMajorPastsurgery();">
														</td>
														<td>
																<textarea cols=20  id="majorsurgpasttext" size="11" name="majorsurgpasttext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
													<tr>
														<td>									
															<h3>H/O of Similar complaints in the Past&nbsp;<input type="checkbox" name="comppast" id="comppast" onChange="displayComplaintsPast();">
														</td>
														<td>
																<textarea cols=20  id="complaintspast" size="11" name="complaintspast"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
													<tr>
														<td>									
															<h3>Others&nbsp;<input type="checkbox" name="pastothers" id="pastothers" onChange="displayOthers();">
														</td>
														<td>
																<textarea cols=20  id="pastotherstext" size="11" name="pastotherstext"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>DIAGNOSIS CANCER OUTSIDE: &nbsp;<input type="checkbox" name="diaCheck" id="diaCheck" onchange="hideDiaCanTbl()" ></h3>
											</td>
										</tr>
										<tr>
											<td>
												<table  id="diagnosisCancerTbl" border="0" width="100%"></table>
												<input type="hidden" name="diagnosisCancerTblLength" id="diagnosisCancerTblLength" />
												<input type="button" id="add2" name="add2" value="Add Row" onclick="addRowTodiagnosisCancerTbl();" style="display:none" />
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>TREATMENT OF INDEX CANCER OUTSIDE BIACH &nbsp;<input type="checkbox" name="treatCheck" id="treatCheck" onchange="hideTreatCheckTbl()" ></h3>
											</td>
										</tr>
										<tr>
											<td>
												<table  id="treatCheckTbl" border="0" width="100%"></table>
												<input type="hidden" name="treatCheckTblLength" id="treatCheckTblLength" />
												<input type="button" id="add3" name="add3" value="Add Row" onclick="addRowToTreatCheckTbl();" style="display:none" />
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>								
												<h3>FAMILY HISTORY &nbsp;&nbsp;&nbsp;&nbsp; SIGNIFICANT&nbsp;<input type="checkbox" name="famHisCheck" id="famHisCheck" value="1" onchange="hideFamHisCheckTbl()">NOT SIGNIFICANT&nbsp;<input type="checkbox" name="famHisCheckno" id="famHisCheckno"  value="0" onchange="hideFamHisCheckTbl1();">
											</td>
										
										</tr>
										<tr>
											<td>
												<table  id="famHisCheckTbl" border="0" width="100%"></table>
												<input type="hidden" name="famHisCheckTblLength" id="famHisCheckTblLength" />
												<input type="button" id="add4" name="add4" value="Add Row" onclick="addRowTofamHisCheckTbl();" style="display:none" />
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>CO-MORBID CONDITIONS: &nbsp;YES&nbsp;<input type="checkbox" name="coMorCheck" id="coMorCheck" value="1" onchange="hideCoMorCheckTbl()">NO&nbsp;<input type="checkbox" name="coMorCheckNo" id="coMorCheckNo" value="0" onchange="hideCoMorCheckTbl1();">
											</td>
										</tr>
										<tr>
											<td>
												<table  id="coMorCheckTbl" border="0" width="100%"></table>
												<input type="hidden" name="coMorCheckTblLength" id="coMorCheckTblLength" />
												<input type="button" id="add5" name="add5" value="Add Row" onclick="addRowToCoMorCheckTblLength();" style="display:none" />
											</td>
										</tr>
									</table>
									<table>
										<td>									
											<h3>History Of Drug Allergies &nbsp;PRESENT&nbsp;<input type="checkbox" name="hisOfDrugAlrgYes" value="1" id="hisOfDrugAlrgYes" onchange="hidehisOfDrugAlrgTbl()" >&nbsp;ABSENT&nbsp;<input type="checkbox" name="hisOfDrugAlrgNo" value="0" id="hisOfDrugAlrgNo" onchange="hidehisOfDrugAlrgTbl1()"></h3>
										</td>
										<td >									
											<textarea cols=20 rows=3 name="hisOfDrugAlrgRemarks" id="hisOfDrugAlrgRemarks" size="11"  value= "1"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
										</td>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>LIFESTYLE HABITS &nbsp;YES&nbsp;<input type="checkbox" name="lhCheck" value="1" id="lhCheck" onchange="hidelhCheckTbl()" >&nbsp;NO ADDICTIONS&nbsp;<input type="checkbox" name="lhCheckNo" value="0" id="lhCheckNo" onchange="hidelhCheckTbl1()"></h3>
											</td>
										</tr>
										<tr id="lhRow" style="display:none">
											<td width="100%">
												<table width="100%">
													<tr>
														<td width="14%" align="left"><h3>Social History</h3></h3></td>
														<td width="24%" align="left" style="padding-left:10px">
															<select name="personalHistory" id="personalHistory" class="input_field_color" onChange="showAdditionalOption(this.value)" >
																<option value=""></option>
																<% 	try{
																		Hashtable ht		= 	util.getPersonalHistoryList();
																		ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																		Integer id			=	0;
																		String desc			=	"";
																		int deptId 			= 	0;
																		if(listOfIds != null) {
																			for(int i=0;i<listOfIds.size();i++) {
																					
																					id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																					desc 		= 	ht.get(id).toString();
																					 if(id<1018){%>
																					  <option value="<%=id%>" > <%=desc%></option>
															 <%						}
																			}
																		}
																	}catch (Exception e){
																		e.printStackTrace();
																	}	%>
															</select>
														</td>
													</tr>
													<tr align="center" width="100%">
														<td  width="50%" colspan="2">
															<table width="100%"  id="sh1015" style="display:none">
																<tr>
																	<td colSpan="4" align="right">Others:</td>
																</tr>
															</table>
															<table width="100%"  id="sh1016" style="display:none">
																<tr>
																	<td colSpan="4" align="right">Family Income:</td>
																</tr>
															</table>
															<table width="100%" border="1" id="sh1001" style="display:none">
																<tr>
																	<td valign="top"><input type="radio" name="smokingCond" id="smokingCond1" value="1" onChange="showSmoking(this.value)" checked="true"/>
																	Yes
																		<input type="radio" name="smokingCond" id="smokingCond2" value="0" onChange="showSmoking(this.value)"/>
																	No 
																	</td>
																	<td id="smokeTable">
																		<table>
																			<tr>
																			  <td align="left"><input type="radio" name="smokeTime" id="smokeTime1" value="1" onChange="hideSmokeLong(this.value)" checked="true"/>
																				Previous
																				<input type="radio" name="smokeTime" id="smokeTime2" value="0" onChange="hideSmokeLong(this.value)"/>
																				Current </td>
																			</tr>
																			<tr>
																			<td align="left"><input type="checkbox" name="bd" id="bd" value="Beedi" onChange="smokevalidation()">Beedi
																			<td align="left"><input type="checkbox" name="cigar" id="cigar" value="Cigarette" onChange="smokevalidation1()">Cigarette
																			<td align="left"><input type="checkbox" name="chutta" id="chutta" value="Chutta" onChange="smokevalidation2()">Chutta
																			</tr>
																			<tr>
																			  <td align="left">No Of Cigarettes</td>
																			  <td align="left"><input type="text" name="smokePack" id="smokePack" size="2" value="1">
																				<select name="smokeTimes" id="smokeTimes">
																				  <option value="Hour">Hour</option>
																				  <option value="Day">Day</option>
																				  <option value="Week">Week</option>
																				</select>
																			  </td>
																			</tr>
																			<tr>
																			  <td align="left">No Of Years</td>
																			  <td align="left"><input type="text" name="smokeYear" id="smokeYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr id="smokePrevrow">
																			  <td align="left">Quit From How Long Ago</td>
																			  <td align="left"><input type="text" name="smokeQuit" id="smokeQuit" size="2" value="1">
																			  </td>
																			</tr>
																			<tr id="smokePrevrow">
																			  <td align="left">Tobacco</td>
																			  <td align="left"><input type="radio" name="tobacooCond" id="tobacooCond1" value="1" />
																								Yes
																							  <input type="radio" name="tobacooCond" id="tobacooCond2" value="0" />
																							  No 
																							  
																			  </td>
																			</tr>
																		</table>
																	</td>
																	<td><input type="button" name="add" value="Add" onClick="addRowFromSmoke();"/>
																	</td>
																</tr>
															</table>
															<table width="100%" border="1" id="sh1017" style="display:none">
																<tr>
																	<td valign="top"><input type="radio" name="gutkaCond" id="gutkaCond1" value="1" onChange="showGutka(this.value)" checked="true"/>
																	Yes
																		<input type="radio" name="gutkaCond" id="gutkaCond2" value="0" onChange="showGutka(this.value)"/>
																	No 
																	</td>
																	<td id="gutkaTable">
																		<table>
																			<tr>
																			  <td align="left"><input type="radio" name="gutkaTime" id="gutkaTime1" value="1" onChange="hideGutkaLong(this.value)" checked="true"/>
																				Previous
																				<input type="radio" name="gutkaTime" id="gutkaTime2" value="0" onChange="hideGutkaLong(this.value)"/>
																				Current </td>
																			</tr>
																			<tr>
																			<td align="left">Type</td>
																			<td>
																			<select name="gutkaType" id="gutkaType">
																				  <option value="Gutka">Gutka</option>
																				  <option value="Paan">Paan</option>
																				  <option value="Jarda">Jarda</option>
																			</select>
																			</td>
																			</tr>
																			<tr>
																			  <td align="left">No Of Packs</td>
																			  <td align="left"><input type="text" name="gutkaPack" id="gutkaPack" size="2" value="1">
																				<select name="gutkaTimes" id="gutkaTimes">
																				  <option value="Hour">Hour</option>
																				  <option value="Day">Day</option>
																				  <option value="Week">Week</option>
																				</select>
																			  </td>
																			</tr>
																			<tr>
																			  <td align="left">No Of Years</td>
																			  <td align="left"><input type="text" name="gutkaYear" id="gutkaYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr id="gutkaPrevrow">
																			  <td align="left">Quit From How Long Ago</td>
																			  <td align="left"><input type="text" name="gutkaQuit" id="gutkaQuit" size="2" value="1">
																			  </td>
																			</tr>
																			<tr id="gutkaPrevrow">
																			  <td align="left">Tobacco</td>
																			  <td align="left"><input type="radio" name="gutkatobacooCond" id="gutkatobacooCond1" value="1" />
																								Yes
																							  <input type="radio" name="gutkatobacooCond" id="gutkatobacooCond2" value="0" />
																							  No 
																							  
																			  </td>
																			</tr>
																		</table>
																	</td>
																	<td><input type="button" name="add" value="Add" onClick="addRowFromGutka();"/>
																	</td>
																</tr>
															</table>
															<table width="100%" border="1" id="sh1003" style="display:none">
																<tr>
																	<td valign="top"><input type="radio" name="alcoholCond" id="alcoholCond1" value="1" onChange="showAlcohol(this.value)" checked="true"/>
																	  Yes
																	  <input type="radio" name="alcoholCond" id="alcoholCond2" value="0" onChange="showAlcohol(this.value)"/>
																	  No </td>
																	<td id="alcoholTable">
																		<table>
																			<tr>
																			  <td align="left"><input type="radio" name="alcoholTime" id="alcoholTime1" value="1" onChange="hideAlcoholLong(this.value)" checked="true"/>
																				Previous
																				<input type="radio" name="alcoholTime" id="alcoholTime2" value="0" onChange="hideAlcoholLong(this.value)"/>
																				Current </td>
																			</tr>
																			<tr>
																			  <td align="left"> Cans/Pint </td>
																			  <td align="left"> Per Week </td>
																			</tr>
																			<tr>
																			  <td align="left"><input type="checkbox" name="beerAlc" id="beerAlc" size="1">
																				Beer </td>
																			  <td align="left"><input type="text" name="beerYear" id="beerYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr>
																			  <td align="left"><input type="checkbox" name="wineAlc" id="wineAlc" size="1">
																				Wine </td>
																			  <td align="left"><input type="text" name="wineYear" id="wineYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr>
																			  <td align="left"><input type="checkbox" name="liqAlc" id="liqAlc" size="1">
																				Liqour </td>
																			  <td align="left"><input type="text" name="liqYear" id="liqYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr>
																			  <td align="left">No Of Years</td>
																			  <td align="left"><input type="text" name="drinkYear" id="drinkYear" size="2" value="1">
																			  </td>
																			</tr>
																			<tr id="alcPrevrow">
																			  <td align="left">How Long Ago</td>
																			  <td align="left"><input type="text" name="drinkQuit" id="drinkQuit" size="2" value="1">
																			  </td>
																			</tr>
																		</table>
																	</td>
																	<td><input type="button" name="add" value="Add" onClick="addRowFromAlcohol();"/>
																	</td>
																</tr>
															</table>
															<table width="100%" border="1" id="sh1006" style="display:none">
															  <tr>
																<td>No. Per Day</td>
																<td valign="top"><input type="text" name="aspPerDay" id="aspPerDay" value="" />
																</td>
																<td> Others </td>
																<td><input type="text" name="aspOthers" id="aspOthers" value="" />
																</td>
															  </tr>
															  <tr>
																<td>No. of Years</td>
																<td valign="top"><input type="text" name="aspPerYear" id="aspPerYear" value="" />
																</td>
																<td colspan="2"><input type="button" name="add" value="Add" onClick="addRowFromAspirin();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1007" style="display:none">
															  <tr>
																<td valign="top"><input type="radio" name="caffeineCond" id="caffeineCond1" value="1" onChange="showCaffeine(this.value)" checked="true"/>
																  Yes
																  <input type="radio" name="caffeineCond" id="caffeineCond2" value="0" onChange="showCaffeine(this.value)"/>
																  No </td>
																<td id="caffeineTable"><table>
																	<tr>
																	  <td align="left"><input type="radio" name="caffeineTime" id="caffeineTime1" value="1" onChange="hideCaffeineLong(this.value)" />
																		Previous
																		<input type="radio" name="caffeineTime" id="caffeineTime2" value="0" onChange="hideCaffeineLong(this.value)"/>
																		Current </td>
																	</tr>
																	<tr>
																	  <td align="left"><input type="checkbox" name="coffee" id="coffee" size="1">
																		Coffee </td>
																	  <td align="left"><input type="checkbox" name="tea" id="tea" size="1">
																		Tea </td>
																	</tr>
																	<tr>
																	  <td align="left"><input type="checkbox" name="soda" id="soda" size="1">
																		Soda </td>
																	  <td align="left"><input type="checkbox" name="caffOthers" id="caffOthers" size="1" onClick="displayCaffOthers()">
																		Others
																		<input type="hidden" id="caffOthersText" >
																	  </td>
																	</tr>
																	<tr>
																	  <td align="left"> No. Of Cups </td>
																	  <td align="left"><input type="text" name="caffCup" id="caffCup" size="2" value="">
																	  </td>
																	</tr>
																	<tr>
																	  <td align="left">No Of Years</td>
																	  <td align="left"><input type="text" name="caffYear" id="caffYear" size="2" value="">
																	  </td>
																	</tr>
																	<tr id="caffPrevrow">
																	  <td align="left">Stopped Drinking</td>
																	  <td align="left"><input type="text" name="caffQuit" id="caffQuit" size="2" value="">
																		Years ago </td>
																	</tr>
																  </table></td>
																<td><input type="button" name="add" value="Add" onClick="addRowFromCaffeine();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1008" style="display:none">
															  <tr>
																<td width="25%">Heavy
																  <input type="radio" name="mentalWork" id="mentalHeavy" /></td>
																<td width="48%"> Moderate
																  <input type="radio" name="mentalWork" id="mentalMod" /></td>
																<td> Light
																  <input type="radio" name="mentalWork" id="mentalLight" /></td>
															  </tr>
															  <tr>
																<td>No. of hours per day</td>
																<td valign="top"><input type="text" name="mentalWorkHour" id="mentalWorkHour" value="" />
																</td>
																<td align="right"><input type="button" name="add" value="Add" onClick="addRowFromMentalWork();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1002" style="display:none">
															  <tr>
																<td><input type="checkbox" name="mentalWork" id="diet1" />
																  Non Vegetarian Diet</td>
																<td><input type="checkbox" name="mentalWork" id="diet2" />
																  Vegan Diet</td>
															  </tr>
															  <tr>
																<td><input type="checkbox" name="mentalWork" id="diet3" />
																  Vegetarian Diet</td>
																<td><input type="checkbox" name="mentalWork" id="diet4" />
																  Diabetic Diet</td>
															  </tr>
															  <tr>
																<td><input type="checkbox" name="breakfast" id="breakfastNT" />
																  BreakFast
																  <input type="text" name="breakfastText" id="breakfastText" value="" />
																</td>
																<td valign="top"><input type="checkbox" name="lunch" id="lunchNT" />
																  Lunch
																  <input type="text" name="lunchText" id="lunchText" value="" />
																</td>
															  </tr>
															  <tr>
																<td><input type="checkbox" name="dinner" id="dinnerNT" />
																  Dinner
																  <input type="text" name="dinnerText" id="dinnerText" value="" />
																</td>
																<td valign="top"><input type="checkbox" name="snacks" id="snacksNT" />
																  Snacks
																  <input type="text" name="snacksText" id="snacksText" value="" />
																</td>
															  </tr>
															  <tr>
																<td><input type="checkbox" name="othersDiet" id="othersDiet" />
																  Others
																  <input type="text" name="othersDietText" id="othersDietText" value="" />
																</td>
																<td align="right"><input type="button" name="add" value="Add" onClick="addRowFromNutrition();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1005" style="display:none">
															  <tr>
																<td width="25%">Heavy
																  <input type="radio" name="exercise" id="exerciseHeavy" /></td>
																<td width="48%"> Moderate
																  <input type="radio" name="exercise" id="exerciseMod" /></td>
																<td> Light
																  <input type="radio" name="exercise" id="exerciseLight" /></td>
															  </tr>
															  <tr>
																<td>No. of hours per day</td>
																<td valign="top"><input type="text" name="exerciseHour" id="exerciseHour" value="" />
																</td>
																<td align="right"><input type="button" name="add" value="Add" onClick="addRowFromExercise();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1009" style="display:none">
															  <tr>
																<td width="25%"><input type="radio" name="phyWork" id="phyWorkHeavy" />
																  Heavy</td>
																<td width="26%"><input type="radio" name="phyWork" id="phyWorkMod" />
																  Moderate</td>
																<td width="26%"><input type="radio" name="phyWork" id="phyWorkLight" />
																  Light</td>
																<td><input type="radio" name="phyWork" id="phyWorkNone" />
																  None</td>
															  </tr>
															  <tr>
																<td>No. of hours per day</td>
																<td valign="top" colspan="2"><input type="text" name="phyWorkHour" id="phyWorkHour" value="" />
																</td>
																<td align="right"><input type="button" name="add" value="Add" onClick="addRowFromPhyWork();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1010" style="display:none">
															  <tr>
																<td><input type="checkbox" id="diffSleep" />
																  Difficulty falling asleep</td>
																<td><input type="text" id="diffSleepText" value="" /></td>
															  </tr>
															  <tr>
																<td><input type="checkbox" id="snoring" />
																  Snoring</td>
																<td><input type="text" id="snoringText" value="" /></td>
															  </tr>
															  <tr>
																<td><input type="checkbox" id="dayDrowsy" />
																  Daytime drowsiness</td>
																<td><input type="text" id="dayDrowsyText" value="" /></td>
															  </tr>
															  <tr>
																<td><input type="checkbox" id="contDist" />
																  Continuity disturbances</td>
																<td><input type="text" id="contDistText" value="" /></td>
															  </tr>
															  <tr>
																<td><input type="checkbox"  id="morngAwake" />
																  Early morning awakening</td>
																<td><input type="text"  id="morngAwakeText" value="" /></td>
															  </tr>
															  <tr>
																<td><input type="checkbox" id="othersSleep" />
																  Others</td>
																<td><input type="text" id="othersSleepText" value="" /></td>
															  </tr>
															  <tr>
																<td colspan="2" align="right"><input type="button" name="add" value="Add" onClick="addRowFromSleep();"/></td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1011" style="display:none">
															  <tr>
																<td width="25%"><input type="radio" name="bloodTrans" id="bloodTrans1" value="1" onChange="hideBloodRow(this.value)"/>
																  Yes</td>
																<td width="48%"><input type="radio" name="bloodTrans" id="bloodTrans2" value="0" onChange="hideBloodRow(this.value)"/>
																  No</td>
															  </tr>
															  <tr id="bloodRow">
																<td width="25%"><input type="radio" name="bloodTime" id="bloodTime1" />
																  Prior to 1991</td>
																<td width="48%"><input type="radio" name="bloodTime" id="bloodTime2" />
																  After 1991</td>
															  </tr>
															  <tr>
																<td align="right" colspan="2"><input type="button" name="add" value="Add" onClick="addRowFromBloodTrans();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1012" style="display:none">
															  <tr>
																<td>Born In</td>
																<td align="left"><input type="text" name="bornIn" id="bornIn" value=""/></td>
																<td>Living In</td>
																<td align="left"><input type="text" name="livingIn" id="livingIn" value=""/></td>
															  </tr>
															  <tr>
																<td>Marital Status</td>
																<td align="left"><input type="text" name="maritalStat" id="maritalStat" value=""/></td>
																<td>No. of children</td>
																<td align="left"><input type="text" name="noOfChild" id="noOfChild" value=""/></td>
															  </tr>
															  <tr>
																<td>Past Occupation</td>
																<td align="left"><input type="text" name="pastOccup" id="pastOccup" value=""/></td>
																<td>Present Occupation</td>
																<td align="left"><input type="text" name="presntOccup" id="presntOccup" value=""/></td>
															  </tr>
															  <tr>
																<td>Sexually Active</td>
																<td align="left"><input type="radio" name="activeYes" id="activeYes1" value="1" onChange="showSexuallyActiveGrid(this.value)"/>
																  Yes </td>
																<td><input type="radio" name="activeYes" id="activeYes2" value="0" onChange="showSexuallyActiveGrid(this.value)"/>
																  No </td>
															  </tr>
															  <tr id="sexuallyActRow">
																<td colspan="4"><table>
																	<tr>
																	  <td width="58%"><input type="radio" name="diffSex" id="diffSex1" value="1"/>
																		Hetrosexual</td>
																	</tr>
																	<tr>
																	  <td><input type="radio" name="diffSex" id="diffSex2" value="2"/>
																		Homosexual</td>
																	  <td>Partner
																		<input type="text" name="partner" id="partner" value="" class="input_field_medium"/></td>
																	</tr>
																	<tr>
																	  <td><input type="radio" name="diffSex" id="diffSex3" value="12"/>
																		Both</td>
																	</tr>
																  </table></td>
															  </tr>
															  <tr>
																<td><input type="checkbox" id="tatoo" name="tatoo"/>
																  Tatoo</td>
																<td align="left" colspan="3"><input type="text" name="tatooText" id="tatooText" value="" class="input_field_large"/>
																</td>
															  </tr>
															  <tr>
																<td>Immunization</td>
																<td align="left" colspan="3"><input type="text" name="immunText" id="immunText" value="" class="input_field_large"/>
																</td>
															  </tr>
															  <tr>
																<td align="right" colspan="4"><input type="button" name="add" value="Add" onClick="addRowFromPersonal();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1004" style="display:none">
															  <tr>
																<td><input type="radio" name="drugsCond" id="drugsCond1" value="1" onChange="toggleDrugsOption(this.value)">
																  Yes</td>
																<td><input type="radio" name="drugsCond" id="drugsCond2" value="0" onChange="toggleDrugsOption(this.value)">
																  No</td>
																<td><input type="radio" name="drugsCond" id="drugsCond3" value="1" onChange="toggleDrugsOption(this.value)">
																  Drugs Used by sexual contact</td>
															  </tr>
															  <tr id="drugsOption" style="display:none">
																<td colspan="3"><table width="100%">
																	<tr>
																	  <td><select name="drugsUsed" id="drugsUsed" multiple="true">
																		  <option value="" selected>Select</option>
																		  <option value="Vitamins">Vitamins</option>
																		  <option value="Laxatives">Laxatives</option>
																		  <option value="Sleeping(Pills)">Sleeping(Pills)</option>
																		  <option value="Antacids">Antacids</option>
																		  <option value="Marijuana">Marijuana</option>
																		  <option value="IV Drugs">IV Drugs</option>
																		  <option value="Cocaine">Cocaine</option>
																		  <option value="Sharing Needles">Sharing Needles</option>
																		</select>
																	  </td>
																	  <td align="right"> When
																		<input type="text" name="drugsWhen" id="drugsWhen" value=""/>
																	  </td>
																	</tr>
																	<tr>
																	  <td colspan="2" align="right"> How Long
																		<input type="text" name="drugsLong" id="drugsLong" value=""/>
																	  </td>
																	</tr>
																  </table></td>
															  </tr>
															  <tr>
																<td colspan="3" align="right"><input type="button" name="add" value="Add" onClick="addRowFromDrugs();"/></td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1013" style="display:none">
															  <tr>
																<td align="left"> Any Barrier to Learning? </td>
																<td><input type="radio" name="learnCond" id="learnCond1" value="0" onChange="hideLearnCond(this.value)">
																  No</td>
																<td><input type="radio" name="learnCond" id="learnCond2" value="1" onChange="hideLearnCond(this.value)">
																  Yes</td>
															  </tr>
															  <tr id="learnCondRow">
																<td colspan="3"><table width="100%">
																	<tr>
																	  <td><input type="checkbox" id="language" onClick="displayLangOthers();"/>
																		Language
																		<input type="hidden" id="langText" value=""></td>
																	  <td><input type="checkbox" id="cultural"/>
																		Cultural</td>
																	</tr>
																	<tr>
																	  <td><input type="checkbox" id="cognitive"/>
																		Cognitive</td>
																	  <td><input type="checkbox" id="behavioural"/>
																		Behavioural</td>
																	</tr>
																	<tr>
																	  <td><input type="checkbox" id="postProc"/>
																		Post Procedure Care</td>
																	  <td><input type="checkbox" id="preOpIns"/>
																		Pre-Op/Post-Op Instructions</td>
																	</tr>
																	<tr>
																	  <td><input type="checkbox" id="medReaction" onClick="hideMedReactOptions()"/>
																		Medication Reaction</td>
																	  <td id="medoptionsRow" style="display:none"><table>
																		  <tr>
																			<td><input type="checkbox" id="infConsent"/>
																			  Informed Consent</td>
																		  </tr>
																		  <tr>
																			<td><input type="checkbox" id="medOthers" onClick="displayMROthers();"/>
																			  Other
																			  <input type="hidden" id="medOthersText" value=""></td>
																		  </tr>
																		</table></td>
																	</tr>
																  </table></td>
															  </tr>
															  <tr id="learnCondRow1" >
																<td>Education Provided To:</td>
																<td colspan="2"><table>
																	<tr>
																	  <td><input type="checkbox" id="edPatient"/>
																		Patient</td>
																	  <td><input type="checkbox" id="edSpouse"/>
																		Spouse</td>
																	  <td><input type="checkbox" id="edHomeCare"/>
																		Home Care Nurse</td>
																	  <td><input type="checkbox" id="edOther" onClick="displayEDOthers();"/>
																		Other:
																		<input type="hidden" id="edOtherText" value=""></td>
																	</tr>
																  </table></td>
															  </tr>
															  <tr>
																<td align="right" colspan="3"><input type="button" name="add" value="Add" onClick="addRowFromEducational();"/>
																</td>
															  </tr>
															</table>
															<table width="100%" border="1" id="sh1014" style="display:none">
															  <tr>
																<td><select id="abuseOpt">
																	<option value="" selected>Select</option>
																	<option value="Domestic Abuse">Domestic Abuse</option>
																	<option value="Sexual Abuse">Sexual Abuse</option>
																	<option value="Child Abuse">Child Abuse</option>
																  </select>
																</td>
															  </tr>
															  <tr>
																<td align="right"><input type="button" name="add" value="Add" onClick="addRowFromPhysicalAbuse();"/>
																</td>
															  </tr>
															</table>
														</td>
														<td width="100%">
															<table width="100%">
																<tr>
																	<td width="15%"></td>
																	<td width="85%">
																		<div id="socialHistoryStyle">
																			<table class="odd" id="tblPersonal" border="0" width="100%">
																			</table>
																			<input type="hidden" name="personaltablelength" id="personaltablelength" />
																		</div>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="lsDisplayRow" style="display:none">
											<td>
												<table class="odd" id="lifeStyleDisplayTbl" border="0" width="100%">
												</table>
												<input type="hidden" name="lifeStyleDisplayTblLength" id="lifeStyleDisplayTblLength" />
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr id="MenstrualId" style="display:none">
											<td>									
												<h3>MENSTRUAL/OBSTETRIC/CONTRACEPTIVE HISTORY &nbsp;<input type="checkbox" name="mochCheck" id="mochCheck" onchange="hideMochCheckCheckTbl()"></h3>
											</td>
										</tr>
										<tr id="menstrualH" style="display:none;">
											<td width="100%">
												<table width="100%">
													<tr>
														<td width="15%" align="left">Menstrual History</td>
														<td width="85%" align="left">
															<select name="menstrualHistory" id="menstrualHistory" multiple="multiple">
															  <option value="">Select</option>
															  <option value="1001">MENSTRUAL HISTORY</option>
															  <option value="1002">CONTRACEPTION</option>
															  <option value="1009">HRT</option>
															  <option value="1008">OTHERS</option>
															</select>
															&nbsp;
															<input type="button" name="add" value="Add" onClick="addRowToMenstrualTableInOrganicForm('0','');"/>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="MenstrualHis"style="display:none;" colspan="2">
											<td>
												<table width="100%"class="test">
													<tr>
														<td><h3>MENSTRUAL HISTORY</h3></td>
													</tr>
													<tr width="100%">
														<td align="right" width="10%">Status</td>
														<td align="left" width="15%">
															<select name="menstrualHistoryStatus" id="menstrualHistoryStatus" >
																<option value="">Select</option>
																<option value="Pre-Menarcheal" >Pre-Menarcheal</option>
																<option value="Pre-Menopausal" >Pre-Menopausal</option>
																<option value="Peri-Menopausal" >Peri-Menopausal</option>
																<option value="Post-Menopausal" >Post-Menopausal</option>
																<option value="Post-Hysterectomy" >Post-Hysterectomy</option>
															</select>
														</td>
														<td align="right" width="10%">LMP Date</td>
														<td align="left"25 width="15%"">
															<input type="text" class="input_field_medium [required , custom[custdate]] text-input datepicker" id="lmpDate" size="11" name="lmpDate" />
															<input type="hidden" id="menstrualId" name="menstrualId" value="">
															
														</td>
														<td align="right" width="10%">Age at Menarche:</td>
														<td align="left" width="15%">
															<select name="ageAtMenarche" id="ageAtMenarche" >
																<option value=""></option>
																<option value="8">8</option>
																<option value="9">9</option>
																<option value="10">10</option>
																<option value="11">11</option>
																<option value="12">12</option>
																<option value="13">13</option>
																<option value="14">14</option>
																<option value="15">15</option>
																<option value="16">16</option>
															</select>&nbsp;&nbsp;
															<select name="menstrualHistory" id="menstrualHistory" >
																<option value="1001">Years</option>
															</select>
														</td>
														<td align="right" width="10%">Age at Menopause:</td>
														<td align="left" width="15%">
															<select name="ageAtMenopause" id="ageAtMenopause" >
																<option value=""></option>
																<option value="40">40</option>
																<option value="41">41</option>
																<option value="42">42</option>
																<option value="43">43</option>
																<option value="44">44</option>
																<option value="45">45</option>
																<option value="46">46</option>
																<option value="47">47</option>
																<option value="48">48</option>
																<option value="49">49</option>
																<option value="50">50</option>
																<option value="51">51</option>
																<option value="52">52</option>
																<option value="53">53</option>
																<option value="54">54</option>
																<option value="55">55</option>
																<option value="56">56</option>
																<option value="57">57</option>
																<option value="58">58</option>
																<option value="59">59</option>
																<option value="60">60</option>
															</select>&nbsp;&nbsp;
															<select name="ageAtMenopauseHistory" id="ageAtMenopauseHistory" >
																<option value="1001">Years</option>
															</select>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="ContraceptionHis" style="display:none;">
											<td>
												<table width="100%"class="test">
													<tr>
														<td><h3>CONTRACEPTION</h3></td>
													</tr>
													<tr width="100%">
														<td align="right" width="10%">Contraception Method</td>
														<td align="left" width="15%">
															<select name="contraceptionMethod" id="contraceptionMethod" >
																<option value="">Select</option>
																<option value="Barrier Method">Barrier Method</option>
																<option value="Contraceptive Pill">Contraceptive Pill</option>
																<option value="IUD">IUD</option>
																<option value="Natural Method">Natural Method</option>
															</select>
														</td>
														<td align="right" width="10%">Duration</td>
														<td align="left" width="15%">
															<select name="contraceptionAge" id="contraceptionAge" >
																<option value=""></option>
																<option value="1">01</option>
																<option value="2">02</option>
																<option value="3">03</option>
															</select>&nbsp;&nbsp;
															<select name="contraceptionMM" id="contraceptionMM" >
																<option value="">Select</option>
																<option value="Years">YEARS</option>
																<option value="Months">MONTHS</option>
																<option value="Days">DAYS</option>
															</select>
														</td>
														<td align="right" width="10%">Description</td>
														<td align="left" width="40%">
															<textarea id="contraceptionDesc" name="contraceptionDesc"  cols="10"></textarea>
															<input type="hidden" id="contraceptionId" name="contraceptionId" value="">
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table class="odd" id="tblHrt" border="0" width="100%" class="test">
												</table>
												<input type="hidden" name="tblHrtTablelength" id="tblHrtTablelength" />
												<input type="button" id="addHrt" name="addHrt" value="Add Row" onclick="addRowForHrt();" />
											</td>
										</tr>
										<tr>
											<td>
												<table class="odd" id="tblMenstrual" border="0" width="100%" class="test">
												</table>
												<input type="hidden" name="menstrualtablelength" id="menstrualtablelength" />
											</td>
										</tr>
										<tr id="obstreticHry" style="display:none;">
											<td width="100%">
												<table width="100%">
													<tr>
														<td width="15%" align="left">Obstetric History</td>
														<td width="85%" align="left"><select name="obstreticHistory" id="obstreticHistory" multiple="multiple">
														  <option value="">Select</option>
														  <option value="Obstetric History Details" >Obstetric History Details</option>
														  <option value="Others">Others</option>
														</select>
														&nbsp;
														<input type="button" name="add" value="Add" onClick="addRowToObstreticTableInOrganicForm('0');"/>
													  </td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="obstreticRow" style="display:none;">
											<td>
												<table width="100%"class="test">
													<tr width="100%">
														<td align="right">Gravida:</td>
														<td align="left" >

															<select id="gravida" name="gravida">
																<option value="">Select</option>
																<option value="Nulligravida">Nulligravida</option>
																<option value="Primigravida">Primigravida</option>
																<option value="Elderly primi">Elderly primi</option>
																<option value="Multigravida">Multigravida</option>
															</select>
														</td>
														<td align="right">Para:</td>
														<td align="left">
															<select id="para" name="para">
																<option value="">Select</option>
																<option value="Nulliparous">Nulliparous</option>
																<option value="Primiparous">Primiparous</option>
																<option value="Mutiparous">Mutiparous</option>
															</select>
														</td>
														<td align="right">Abortions:</td>
														<td align="left">
															<select id="abortions" name="abortions">
																<option value="">Select</option>
																<option value="1">01</option>
																<option value="2">02</option>
																<option value="3">03</option>
																<option value="4">04</option>
																<option value="5">05</option>
																<option value="6">06</option>
																<option value="7">07</option>
																<option value="8">08</option>
																<option value="9">09</option>
																<option value="10">10</option>
															</select>
														</td>
													</tr>
													<tr>
														<td align="right">Children:</td>
														<td align="left" >
															<select id="children" name="children">
																<option value="">Select</option>
																<option value="1">01</option>
																<option value="2">02</option>
																<option value="3">03</option>
																<option value="4">04</option>
																<option value="5">05</option>
																<option value="6">06</option>
																<option value="7">07</option>
																<option value="8">08</option>
																<option value="9">09</option>
																<option value="10">10</option>
															</select>
														</td>
														<td align="right">Pregnant:</td>
														<td align="left">
															<select id="pregnant" name="pregnant">
																<option value="">Select</option>
																<option value="Yes">Yes</option>
																<option value="No">No</option>
															</select>
														</td>
														<td align="right">Lactating:</td>
														<td align="left">
															<select id="Lactating" name="Lactating">
																<option value="">Select</option>
																<option value="Yes">Yes</option>
																<option value="No">No</option>
															</select>
														</td>
													</tr>
													<tr>
														<td align="right">Age at First Delivery:</td>
														<td align="left" >
															<select id="ageatfirst" name="ageatfirst"  >
																<option value="">select</option>
																<option value="15">15</option>
																<option value="16">16</option>
																<option value="17">17</option>
																<option value="18">18</option>
																<option value="19">19</option>
																<option value="20">20</option>
																<option value="21">21</option>
																<option value="22">22</option>
																<option value="23">23</option>
																<option value="24">24</option>
																<option value="25">25</option>
																<option value="26">26</option>
																<option value="27">27</option>
																<option value="28">28</option>
																<option value="29">29</option>
																<option value="30">30</option>
																<option value="31">31</option>
																<option value="32">32</option>
																<option value="33">33</option>
																<option value="34">34</option>
																<option value="35">35</option>
																<option value="36">36</option>
																<option value="37">37</option>
																<option value="38">38</option>
																<option value="39">39</option>
																<option value="40">40</option>
															</select>&nbsp;&nbsp;
														</td>
														<td align="right">Age at Last Delivery:</td>
														<td align="left">
															<select id="ageatlast" name="ageatlast" >
																<option value="">select</option>
																<option value="15">15</option>
																<option value="16">16</option>
																<option value="17">17</option>
																<option value="18">18</option>
																<option value="19">19</option>
																<option value="20">20</option>
																<option value="21">21</option>
																<option value="22">22</option>
																<option value="23">23</option>
																<option value="24">24</option>
																<option value="25">25</option>
																<option value="26">26</option>
																<option value="27">27</option>
																<option value="28">28</option>
																<option value="29">29</option>
																<option value="30">30</option>
																<option value="31">31</option>
																<option value="32">32</option>
																<option value="33">33</option>
																<option value="34">34</option>
																<option value="35">35</option>
																<option value="36">36</option>
																<option value="37">37</option>
																<option value="38">38</option>
																<option value="39">39</option>
																<option value="40">40</option>
																<option value="41">41</option>
																<option value="42">42</option>
																<option value="43">43</option>
																<option value="44">44</option>
																<option value="45">45</option>
																<option value="46">46</option>
																<option value="47">47</option>
																<option value="48">48</option>
																<option value="49">49</option>
																<option value="50">50</option>
															</select>&nbsp;&nbsp;
														</td>
														<td align="right">Breast Feeding</td>
														<td align="left">
															<select id="breastfeeding" name="breastfeeding">
																<option value="">Select</option>
																<option value="Yes">Yes</option>
																<option value="No">No</option>
															</select>
														</td>
													</tr>
													<tr>
														<td align="right">Duration:</td>
														<td align="left">
															<select id="durationobstetric" name="durationobstetric">
																<option value="">Select</option>
																<option value="1">01</option>
																<option value="2">02</option>
																<option value="3">03</option>
																<option value="4">04</option>
																<option value="5">05</option>
																<option value="6">06</option>
																<option value="7">07</option>
																<option value="8">08</option>
																<option value="9">09</option>
																<option value="10">10</option>
																<option value="11">11</option>
																<option value="12">12</option>
																<option value="13">13</option>
																<option value="14">14</option>
																<option value="15">15</option>
																<option value="16">16</option>
																<option value="17">17</option>
																<option value="18">18</option>
																<option value="19">19</option>
																<option value="20">20</option>
																<option value="21">21</option>
																<option value="22">22</option>
																<option value="23">23</option>
																<option value="24">24</option>
																<option value="25">25</option>
																<option value="26">26</option>
																<option value="27">27</option>
																<option value="29">28</option>
																<option value="29">29</option>
																<option value="30">30</option>
															</select>
															<select id="durationobstetricMM" name="durationobstetricMM">
															<option value="" >Select</option>
															<option value="weeks" >WEEKS</option>
															<option value="months" >MONTHS</option>
															<option value="years" >YEARS</option>
															</select>
														</td>
														<td align="right">Molar Pregnancy:</td>
														<td align="left">
															<textarea id="molarpregnancy" name="molarpregnancy" cols="25"></textarea>
														</td>
													</tr>
												</table>	
												<input type="hidden" name="obstricId" id="obstricId"/>
												<input type="hidden" name="maritalStatus" id="maritalStatus"/>
											</td>
										</tr>
										<tr>
											<td>
												<table class="odd" id="tblObstretic" border="0" width="100%" class="test"></table>
												<input type="hidden" name="obstretictablelength" id="obstretictablelength" />
											</td>
										</tr>
									</table>
									<table width="100%" border="0">
										<tr>
											<td>									
												<h3>GENERAL EXAMINATION &nbsp;<input type="checkbox" name="genExaCheck" id="genExaCheck" onchange="hideGenExaCheckTbl()" ></h3>
											</td>
										</tr>
										<tr id="genExaRow" style="display:none;">
											<td>
												<table  width="100%" border="0">
													<tr>
														<td>GENERAL CONDITION: &nbsp;&nbsp
															<select id="generalCondition"  name="generalCondition" class="input_field_mdropdown validate[optional]">
																<option  value="">Select</option>
																<option value="Good">GOOD</option>
																<option value="Fair">FAIR</option>
																<option value="Poor">POOR</option>
																<option value="Moribund">MORIBUND</option>
															</select>
															<input type="hidden" name="genId" id="genId" />
														</td>
													</tr>
													<tr>
														<td>	
															<table border="1">	
																
																<tr>
																	<td align=right >Heart Rate </td>
																	<td>
																	<select id="heartRate" name="heartRate"  class="input_field_mdropdown validate[optional]">
																			<option  value="">Select</option>
																			<option value="NORMAL">NORMAL</option>
																			<option value="TACHYCARDIA">TACHYCARDIA</option>
																			<option value="BRADYCARDIA">BRADYCARDIA</option>
																</select>
																	</td>
																	<td   align="right">Temperature</td>
																	<td>
																		<select id="temperatureFrom" name="temperatureFrom">
																			<option  value="">Select</option>
																			<option value="FEBRILE">FEBRILE</option>
																			<option value="AFEBRILE">AFEBRILE</option>
																			
																		</select>
																	</td>
																</tr>
																<tr>
																	<td  align=right >Respiration Rate </td>
																	<td>
																	<select id="respiration" name="respiration">
																			<option  value="">Select</option>
																			<option value="NORMAL">NORMAL</option>
																			<option value="TACHYPNOEA">TACHYPNOEA</option>
																		</select>
																	</td>	
																</tr>
																<tr>
																	<td  align=right >Height </td>
																	<td>
																		<input type="text" id="height" size="3" maxlength="5" name="height" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateFeetInchesFromCms1(this.value,'heightFeet','heightInches');"/>Cms- &nbsp;
																		<input type="text" id="heightFeet" size="3" maxlength="5" name="heightFeet" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateCmsFromFeets1('heightFeet','heightInches','height');"/>Feet &nbsp;
																		<input type="text" id="heightInches" size="3" maxlength="5" name="heightInches" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateCmsFromInches1('heightFeet','heightInches','height');"/>Inches 
																	</td>
																	<td  align=right >Weight </td>
																	<td ><input type="text" id="weight" size="3" maxlength="5" name="weight" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculatePounds1(this.value,'weightPounds');"/>Kg's &nbsp;
																		<input type="text" id="weightPounds" size="3" maxlength="5" name="weightPounds" class="input_field validate[custom[amount],maxSize[5]]" onblur="calculateWeightinKgs1(this.value,'weight');"/>Pound's &nbsp;
																	</td>
																</tr>
																<tr>
																	<td  align=right >BMI</td>
																	<td><input type="text" id="bmi" maxlength="5" name="bmi" class="input_field validate[custom[amount],maxSize[20]]"/> </td>
																	<td  align=right >Pain Score </td>
																	<td>
																		<select name="painScore" id="painScore">
																			<option  value="0" selected="true">0-NO PAIN</option>
																			<option  value="1">1-JUST NOTICEABLE</option>
																			<option  value="2">2-MILD PAIN</option>
																			<option  value="3">3-UNCOMFORTABLE PAIN</option>
																			<option  value="4">4-ANNOYING PAIN</option>
																			<option  value="5">5-MODERATE PAIN</option>
																			<option  value="6">6-JUST BEAREBLE</option>
																			<option  value="7">7-STRONG PAIN</option>
																			<option  value="8">8-SEVERE PAIN</option>
																			<option  value="9">9-HORRIBLE PAIN</option>
																			<option  value="10">10-WORST PAIN</option>
																			<option  value="cannotbeAssessed">11-CANNOT BE ASSESSED</option>
																		</select>
																	</td>
																</tr>
																<tr>
																	<td align=right > Blood Pressure</td>
																	<td>
																		<input type="text" id="bloodPressureSBP" size="11" maxlength="6" name="bloodPressureSBP" class="input_field validate[custom[amount],maxSize[6]]"/> Systolic Blood Pressure (mmhg) / 
																		<input type="text" id="bloodPressureDBP" size="11" name="bloodPressureDBP" maxlength="6" class="input_field validate[custom[amount],maxSize[6]]"/>Diastolic Blood Pressure (mmhg)
																	</td>
																	<td align=right> Remarks</td>
																	<td><textarea  id="comments" size="11" name="comments"  textarea style="overflow:auto" maxlength="300"></textarea> </td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td>
															<table border="1">
																<tr>
																	<td width="56%">
																		<input type="checkbox" name="pallor" id="pallor">&nbsp;Pallor &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="icterus" id="icterus">&nbsp;Icterus &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="cyanosis" id="cyanosis">&nbsp;Cyanosis &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="clubbing" id="clubbing">&nbsp; Clubbing &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="oedema" id="oedema">&nbsp;Oedema &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="obesity" id="obesity">&nbsp;Obesity &nbsp;&nbsp;&nbsp;&nbsp;<input type="checkbox" name="purpura" id="purpura">&nbsp;Purpura
																	</td>
																</tr>
																<tr>
																	<td>Nutrition:&nbsp;<textarea id=nutrition name=nutrition rows=1 cols=50></textarea></td>														
																	<td>Hydration:&nbsp;<textarea id=hydration name=hydration rows=1 cols=50></textarea></td>														
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td>
															<table border="1">
																<tr>
																	<td align="left" width="32.8%">
																		PERFORMANCE STATUS (ECOG):&nbsp;&nbsp
																		<select name="ecogId" id="ecogId" class="input_field_mdropdown validate[optional]" >
																			<option  value="">Select</option>
																		<% 	try {	    
																				Hashtable ht		= 	util.getEcogList();
																				ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																				Integer id			=	0; 
																				String desc			=	"";
																				for(int i=0;i<listOfIds.size();i++) {
																					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																					desc 			= 	ht.get(id).toString();%>
																					<option value="<%=id%>" > <%=desc%></option>
																			<%	}
																			} catch (Exception e) {
																				e.printStackTrace();
																			} 	%>
														
																		</select>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<table>
										<tr>
											<td>
												<h3>Organ Specification</h3>
											</td>
											<td align="center">
												<select id="organ" name="organ"  onchange="getDisplayTable(this.value)">
													<option value="" >Select</option>
													<%
													try {
														Hashtable ht = util.getOrganList();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														int id = 0;
														String desc = "";
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();%>
														<option  value="<%=id%>"><%=desc%></option>
											<%			}
													} catch (Exception ex) {
														ex.printStackTrace();
													}%>
												</select>
											</td>
										</tr>
									</table>
									<table id="headNeckglobaltbl" style="display:none" class="test">
										<tr width="100%">
										<td width="100%">
										<table width="100%" border="0">
											<tr>
												<td>									
													<h3>HEAD & NECK EXAMINATION: &nbsp;<input type="checkbox" name="headNeck" id="headNeck" value="1" onchange="hideHeadNeckTbl()">Assessed<input type="checkbox" name="headNeckAbsent" value="0" id="headNeckAbsent" onchange="checkheadneck()">Not Assessed&nbsp;<input type="checkbox" name="headNeckNormal" id="headNeckNormal" value="2" onchange="checkheadneck1()">Normal 
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="headNeckTbl" border="0" width="100%"></table>
													<input type="hidden" name="headNeckTblLength" id="headNeckTblLength" />
													<input type="button" id="addH" name="addH" value="Add Row" onclick="addRowToHeadNeckTable();" style="display:none" />
												</td>
											</tr>
										</table>
										</td>
										</tr>
									</table>
									<table id="headneckremarks" name="headneckremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="headneckcomments" size="11" name="headneckcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test"  id="organThoracicTbl" style="display:none">
											<tr>
												<td>									
													<h3>THORACIC EXAMINATION: &nbsp;<input type="checkbox" name="thoracic" id="thoracic" value="1" onchange="hideThoracicTbl()">Assessed<input type="checkbox" name="thoracicAbsent" value="0" id="thoracicAbsent" onchange="checkthoracic()">Not Assessed&nbsp;<input type="checkbox" name="thoracicNormal" value="2"  id="thoracicNormal" onchange="checkthoracic1()">Normal 
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="thoracicTbl" border="0" width="100%"></table>
													<input type="hidden" name="thoracicTblLength" id="thoracicTblLength" />
													<input type="button" id="addT" name="addT" value="Add Row" onclick="addRowToThoracicTable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="thoracicremarks" name="thoracicremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="thoraciccomments" size="11" name="thoraciccomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test"  id="organGenitoTbl"  style="display:none">
											<tr>
												<td>									
													<h3>PER ABDOMEN & EXTERNAL GENITALIA: &nbsp;<input type="checkbox" name="genito" id="genito" value= "1" onchange="hideGenitoTbl()">Assessed<input type="checkbox" name="genitoExtAbsent" value= "0" id="genitoExtAbsent" onchange="checkgenito()">Not Assessed&nbsp;<input type="checkbox" name="genitoExtNormal" value= "2"  id="genitoExtNormal" onchange="checkgenito1()">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="genitoTbl" border="0" width="100%"></table>
													<input type="hidden" name="genitoTblLength" id="genitoTblLength" />
													<input type="button" id="addG" name="addG" value="Add Row" onclick="addRowToGenitoTable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="perabdominextremarks" name="perabdominextremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="perabdominextcomments" size="11" name="perabdominextcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test"  id="organGastroTbl"  style="display:none">
											<tr>
												<td>									
													<h3>PER ABDOMEN  SPECIFIC EXAMINATION: &nbsp;<input type="checkbox" name="gastrotumor" id="gastrotumor" value="1" onchange="hideGastroTumorTbl()">Assessed<input type="checkbox" name="gastrotumorAbsent" value="0" id="gastrotumorAbsent" onchange="checkgastro()">Not Assessed&nbsp;<input type="checkbox" name="gastrotumornormal" value="2" id="gastrotumornormal" onchange="checkgastro1()">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="gastroTumorTbl" border="0" width="100%"></table>
													<input type="hidden" name="gastroTumorTblLength" id="gastroTumorTblLength" />
													<input type="button" id="addGT" name="addGT" value="Add Row" onclick="addRowToGastroTumortable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="perabdominremarks" name="perabdominremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="perabdominspecificcomments" size="11" name="perabdominspecificcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test" id="organPerRectalTbl"  style="display:none">
											<tr>
												<td>									
													<h3>PER RECTAL  SPECIFIC EXAMINATION: &nbsp;<input type="checkbox" name="perrectal" id="perrectal" value="1" onchange="hidePerRectalTbl();">Assessed<input type="checkbox" value="0"  name="perrectalAbsent" id="perrectalAbsent" onchange="hidePerRectalTbl1();">Not Assessed&nbsp;<input type="checkbox" name="perrectalNormal" value= "2"  id="perrectalNormal" onchange="hidePerRectalTbl2();">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="perRectalTbl" border="0" width="100%"></table>
													<input type="hidden" name="perRectalTblLength" id="perRectalTblLength" />
													<input type="button" id="addPR" name="addPR" value="Add Row" onclick="addRowToPerRectalTable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="perrectalremarks" name="perrectalremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="perrectalspecificcomments" size="11" name="perrectalspecificcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test" id="organGenitoPerRectalTbl"  style="display:none">
											<tr>
												<td>									
													<h3> PER RECTAL  EXAMINATION: &nbsp;<input type="checkbox" name="genitoperrectal" value="1" id="genitoperrectal" onchange="hideGenitoPerRectalTbl()">Assessed<input type="checkbox" name="genitoPerrectalAbsent" value="0" id="genitoPerrectalAbsent" onchange="checkgenitoperrectal()">Not Assessed&nbsp;<input type="checkbox" name="genitoPerrectalnormal"  value="2 "id="genitoPerrectalnormal" onchange="checkgenitoperrectal1()">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="genitoPerRectalTbl" border="0" width="100%"></table>
													<input type="hidden" name="genitoPerRectalTblLength" id="genitoPerRectalTblLength" />
													<input type="button" id="addGPR" name="addGPR" value="Add Row" onclick="addRowToGenitoPerRectalTable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="organgenitoperrectalremarks" name="organgenitoperrectalremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="organgenitoperrectalcomments" size="11" name="organgenitoperrectalcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test"  id="organGenitoVaginalTbl"  style="display:none">
											<tr>
												<td>									
													<h3> PER VAGINAL EXAMINATION: &nbsp;<input type="checkbox" name="genitovaginal" id="genitovaginal" value="1" onchange="hideGenitoVaginalTbl()">Assessed<input type="checkbox" name="genitovaginalAbsent"  value="0" id="genitovaginalAbsent" onchange="checkgenitovaginal()">Not Assessed&nbsp;<input type="checkbox" name="genitovaginalnormal"  value="2" id="genitovaginalnormal" onchange="checkgenitovaginal1()">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="genitoVaginalTbl" border="0" width="100%"></table>
													<input type="hidden" name="genitoVaginalTblLength" id="genitoVaginalTblLength" />
													<input type="button" id="addV" name="addV" value="Add Row" onclick="addRowToGenitoVaginalTable();" style="display:none" />
												</td>
											</tr>
									</table>
									<table id="pervaginalremarks" name="pervaginalremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="pervaginalcomments" size="11" name="pervaginalcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test" id="organBoneSoftTbl" style="display:none" >
											<tr>
												<td>									
													<h3>BONE & SOFT TISSUE  EXAMINATION: &nbsp;<input type="checkbox" name="bonesoft" id="bonesoft" value="1" onchange="hideBoneSoftTbl()">Assessed<input type="checkbox" name="bonesoftAbsent" id="bonesoftAbsent" value="0" onchange="checkvalidations()">Not Assessed&nbsp;<input type="checkbox" name="bonesoftmornormal" id="bonesoftmornormal" value="2" onchange="checkvalidations1()">Normal
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="boneSoftTbl" border="0" width="100%"></table>
													<input type="hidden" name="boneSoftTblLength" id="boneSoftTblLength" />
													<input type="button" id="addBS" name="addBS" value="Add Row" onclick="addRowToBoneSoftable();" style="display:none" />
												</td>
											</tr>
											
									</table>
									<table id="bonesofttblremarks" name="bonesofttblremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="bonesoftcomments" size="11" name="bonesoftcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table id="pediatricglobaltbl" style="display:none">
										<tr width="100%">
										<td width="100%">
										<table width="100%" border="0">
											<tr>
												<td>									
													<h3>DYSMORPHIC FEATURES: &nbsp;<input type="checkbox" name="pediatric" id="pediatric" onchange="hidePediatricTbl()">Assessed<input type="checkbox" name="pediatricAbsent" id="pediatricAbsent">Not Assessed
												</td>
											</tr>						
											<tr>
												<td>
													<table  id="pediatricTbl" border="0" width="100%"></table>
													<input type="hidden" name="pediatricTblLength" id="pediatricTblLength" />
													<input type="button" id="addPRT" name="addPRT" value="Add Row" onclick="addRowToPediatricTable();" style="display:none" />
												</td>
											</tr>
										</table>
										</td>
										</tr>
									</table>
									<table id="luchemiasglobaltbl"  class="test" style="display:none" class="test">
										<tr width="100%">
										<td width="100%">
										<table width="100%" border="0">
											<tr>
												<td>									
													<h3>ABDOMINAL EXAMINATION: &nbsp;
												</td>
											</tr>						
											<tr id="luchemiaspresentTbl" name="luchemiaspresentTbl">
												<td>									
													<h3>Hepatomegaly: &nbsp;<input type="checkbox" name="hepatomegaly" id="hepatomegaly" onchange="hideHepatomegalyTbl()">Present<input type="checkbox" name="hepatomegalyAbsent" id="hepatomegalyAbsent" onchange="hideHepatomegalyTbl1()">Absent
												<input type="hidden" name="organAbdominalExamId" id="organAbdominalExamId" value="">
												</td>
											</tr>
											<tr id="splemomegalyTbl" name="splemomegalyTbl">
												<td>									
													<h3>Splenomegaly: &nbsp;<input type="checkbox" name="splemomegaly" id="splemomegaly" onchange="hideSplemomegalyTbl()">Present<input type="checkbox" name="splemomegalyAbsent" id="splemomegalyAbsent" onchange="hideSplemomegalyTbl1()">Absent
												</td>
											</tr>
											<tr id="ascitesTbl" name="ascitesTbl">
												<td>									
													<h3>Ascites: &nbsp;<input type="checkbox" name="ascites" id="ascites" onchange="hideAscites()">Present<input type="checkbox" name="ascitesAbsent" id="ascitesAbsent" onchange="hideAscites1()">Absent
												</td>
											</tr>
											<tr id="luchemiassizeTbl" name="luchemiassizeTbl" style="display:none" width="100%">
												<td>									
													<h3>Size: &nbsp;
														<select id="luchemiassize" name="luchemiassize"  >
															<option value="" >Select</option>
															<option value="mild" >MILD</option>
															<option value="moderate" >MODERATE</option>
															<option value="massive" >MASSIVE</option>
													</select>
												</td>
												<td>
												Remarks:
												</td>
												<td>
												<textarea cols=20 rows=3 id="luchemiassizeTblcomments" size="11" name="luchemiassizeTblcomments"  textarea style="overflow:auto" maxlength="300"></textarea>
												</td>
											</tr>
											<tr id="splemomegalySizeTbl" name="splemomegalySizeTbl" style="display:none" width="100%">
												<td>									
													<h3>Size: &nbsp;<select id="splemomegalysize" name="splemomegalysize"  >
																		<option value="" >Select</option>
																		<option value="mild" >Mild</option>
																		<option value="moderate" >Moderate</option>
																		<option value="massive" >Massive</option>
												</select>
												</td>
												<td>
												Remarks:
												</td>
												<td>
												<textarea cols=20 rows=3 id="splemomegalySizeTblcomments" size="11" name="splemomegalySizeTblcomments"  textarea style="overflow:auto" maxlength="300"></textarea>
												</td>
											</tr>
										</table>
										</td>
										</tr>
									</table>
									
									<table id="luchemiastblremarks" name="luchemiastblremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea cols=20 rows=3 id="luchemiastcomments" size="11" name="luchemiastcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test" id="neurologicalTbl"  name="neurologicalTbl" style="display:none">
										<tr>
											<td>									
												<h3>G.C.S&nbsp;
												<input type="hidden" name="organNeurologyId" id="organNeurologyId" value="" >
											</td>
										<td>
											<textarea  name="cgs" id="cgs" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
										</td>
										</tr>						
										<tr>
											<td>									
												<h3>Cranial Nerves Examination&nbsp;
											</td>
											<td>
											<textarea  name="cranialnervous" id="cranialnervous" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
										</td>
										</tr>
										<tr>
											<td>									
												<h2><u>Power&nbsp;
											</td>
										</tr>						
										<tr>
											<td>									
												<h3>Upper Limbs&nbsp;
											</td>
											<td>
											<textarea  name="cranialnervousupperlimbs" id="cranialnervousupperlimbs" size="11"   textarea style="overflow:auto maxlength="300"></textarea>
											</td>
											<td>									
												<h3>Lower Limbs&nbsp;
											</td>
											<td>
											<textarea  name="cranialnervouslowerlimbs" id="cranialnervouslowerlimbs" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
										</tr>
										<tr>
											<td>									
												<h2><u>D.T.R Upper Limbs&nbsp;
											</td>
										</tr>						
										<tr>
											<td>									
												<h3>Biceps&nbsp;
											</td>
											<td>
											<textarea  name="biceps" id="biceps" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
											<td>									
												<h3>Triceps&nbsp;
											</td>
											<td>
											<textarea  name="triceps" id="triceps" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
										</tr>
										<tr>
											<td>									
												<h2><u>Lower Limbs&nbsp;
											</td>
										</tr>						
										<tr>
											<td>									
												<h3>Knee Joint&nbsp;
											</td>
											<td>
											<textarea  name="kneejoin" id="kneejoin" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
											<td>									
												<h3>Ankle Joint&nbsp;
											</td>
											<td>
											<textarea  name="anclejoin" id="anclejoin" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
											<td>									
												<h3>Plantar&nbsp;
											</td>
											<td>
											<textarea  name="plantr" id="plantr" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
										</tr>
										<tr>
											<td>									
												<h3>Sensory Examination&nbsp;
											</td>
											<td>
												<textarea  name="sensorstext" id="sensorstext" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
											</td>
										</tr>	
										<tr>
												<td>									
													<h3>Cerebellar Examination&nbsp;
												</td>
												<td>
												<textarea  name="cerebellartext" id="cerebellartext" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
												</td>
										</tr>						
									</table>
									<table id="neurologicalremarks" name="neurologicalremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="neurologicalcomments" size="11" name="neurologicalcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table width="100%" class="test" name="gynaecologyTable" id="gynaecologyTable" style="display:none">
										<tr>
											<td>									
												<h3>GENITAL EXAMINATION: &nbsp;<input type="checkbox" name="genitalGayne" value="1" id="genitalGayne" onchange="hideGenitalTble()">Assessed<input type="checkbox" name="genitalGynaecologyAbsent" value="0" id="genitalGynaecologyAbsent" onchange="checkgenitalGayne()">Not Assessed&nbsp;<input type="checkbox" name="genitalGynaecologyNormal" id="genitalGynaecologyNormal" onchange="checkgenitalGayne1()">Normal  
											</td>
										</tr>						
										<tr>
											<td>
												<table  id="genitalGayneocologyTbl" border="0" width="100%"></table>
												<input type="hidden" name="genitalGayneocologyTblLength" id="genitalGayneocologyTblLength" />
												<input type="button" id="addGLT" name="addGLT" value="Add Row" onclick="addRowToGenitalGayneocologyTable();" style="display:none" />
											</td>
										</tr>
										<tr>
										<td>
										<table id="gynaecologyremarks" name="gynaecologyremarks" style="display:none">
										<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="gynaecologycomments" size="11" name="gynaecologycomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
										</tr>
									</table>
									</td>
									</tr>
										<tr>
											<td>									
												<h3>PER RECTAL/BIMANUAL EXAMINATION: &nbsp;
											</td>
										</tr>
										<tr>
											<td>									
												<h3>PARA INVOLVED: &nbsp;
												<input type="hidden" name="organRectalBimanualExam" id="organRectalBimanualExam" />
											</td>
										</tr>
										<tr>	
											<td>									
												<h3>Right Side &nbsp;
												<select id="rightpara" name="rightpara"  >
													<option value="" >Select</option>
													<option value="NO" >NO</option>
													<option value="1/3" >1/3</option>
													<option value="1/2" >1/2</option>
													<option value="total" >TOTAL</option>
												</select>
											</td>
										</tr>
										<tr>
											<td>									
												<h3>LEFT Side &nbsp;
												<select id="leftpara" name="leftpara"  >
													<option value="" >Select</option>
													<option value="NO" >NO</option>
													<option value="1/3" >1/3</option>
													<option value="1/2" >1/2</option>
													<option value="total" >TOTAL</option>
												</select>
											</td>
										</tr>
										<tr>
											<td>									
												<h3>RECTO VAGINAL SEPTUM: &nbsp;
												<select id="rectovaginal" name="rectovaginal"  >
													<option value="" >Select</option>
													<option value="involved" >INVOLVED</option>
													<option value="notinvolved" >NOT INVOLVED</option>
												</select>
											</td>
										</tr>
										<tr>
										<td>
										<h3>FIGO STAGE:<input type="text"  name="figostage" id="figostage" size="20"   maxlength="300">
										</td>
										
										</tr>
									</table>
									
									<table width="100%" border="0"  name="regionallymphodal" id="regionallymphodal" style="display:none">
										<tr>
											<td>									
												<h3>REGIONAL LYMPH NODAL EXAMINATION: &nbsp;<input type="checkbox" name="regLymphodal" id="regLymphodal" value="1" onchange="hideRegLymphodalTbl()">Assessed<input type="checkbox" name="regLymphodalAbsent" value="0" id="regLymphodalAbsent" onchange="checkregLymphodal()">Not Assessed&nbsp;<input type="checkbox" name="regLymphodalNormal" value= "2"  id="regLymphodalNormal" onchange="checkregLymphodalForNormal()">Normal
											</td>
										</tr>						
										<tr>
											<td>
												<table  id="regLymphodalTbl" border="0" width="100%"></table>
												<input type="hidden" name="regLymphodalTblLength" id="regLymphodalTblLength" />
												<input type="button" id="addRL" name="addRL" value="Add Row" onclick="addRowToRegLymphodalTable();" style="display:none" />
											</td>
										</tr>
									</table>
									<table id="regionallyremarks" name="regionallyremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="regionallycomments" size="11" name="regionallycomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table id="breatstatus" name="breatstatus" style="display:none">
									<tr width="10%">
											<td>									
												<h3>Menstrual Status&nbsp;
												<select id="mensstatus" name="mensstatus"  >
													<option value="" >Select</option>
													<option value="Pre-Menarcheal" >Pre-Menarcheal</option>
													<option value="Pre-Menopausal" >Pre-Menopausal</option>
													<option value="Peri-Menopausal" >Peri-Menopausal</option>
													<option value="Post-Menopausal" >Post-Menopausal</option>
													<option value="Post-Hysterectomy" >Post-Hysterectomy</option>
												</select>
											</td>
											<td><h3>Remarks&nbsp;</td>
											<td>
												<textarea  id="remarksForMensstatus" size="11" name="remarksForMensstatus"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table id="breastorganLeft" name="breastorganLeft" width="100%" style="display:none" class="test">
										<tr width="100%">
											<td width="100%">	
												<table width="100%" >
													<tr width="100%">
														<td>
															<h3>LEFT BREAST &nbsp;<input type="checkbox" name="organleftbreast"  value= "1" id="organleftbreast" onchange="hideOrganLeftBreastTable()"></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftbreastorgan" name="leftbreastorgan" style="display:none" class="border" width="100%">
														<td width="25%" >									
															<h3>NORMAL &nbsp;<input type="checkbox" value= "0"  name="leftbreastnormal" id="leftbreastnormal" onchange="hideLeftBreastNormalTbl();"></h3>
														</td>
														<td width="75%">									
															<h3>ABNORMAL &nbsp;<input type="checkbox" name="leftbreastabnormal" value= "1"  id="leftbreastabnormal" onchange="hideLeftBreastAbnormalTbl()"></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastAbnormalTbl" name="leftBreastAbnormalTbl" style="display:none" class="border" width="100%">									
														<td width="15%">									
															<h3>LUMP &nbsp;<input type="checkbox" name="leftbreastlump"  value= "1"  id="leftbreastlump" onChange="hidelumpLeftTbl()"></h3>
														</td>
														<td width="25%">									
															<h3>NIPPLE DISCHARGE &nbsp;<input type="checkbox" name="leftbreastnipple" value= "1"  id="leftbreastnipple" onChange="hideLeftBreastNippleDischargeTbl()" ></h3>
														</td>
														<td width="60%">									
															<h3>PAIN &nbsp;<input type="checkbox" name="leftbreastpain" id="leftbreastpain" value= "1"  onchange="hideLeftBreastPainTbl()" ></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="lumpLeftBreastAddRowTbl" name="lumpLeftBreastAddRowTbl" style="display:none" class="border" width="100%">
														<td width="100%">	
															<table  id="lumpLeftBreastTbl" border="0" width="100%"></table>
															<input type="hidden" name="lumpLeftBreastTblLength" id="lumpLeftBreastTblLength" />
															<input type="button" id="addLLR" name="addLLR" value="Add Row" onclick="addRowToLumpLeftBreastable();" style="display:none" />
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastPainTbl" name="leftBreastPainTbl" style="display:none" class="border" width="100%">
														<td>									
															<h3>CYCLICAL &nbsp;<input type="checkbox" name="leftbreastcyclical" value= "0"  id="leftbreastcyclical" onClick="hideLeftCyclical();"></h3>
														</td>
														<td>									
															<h3>NON CYCLICAL &nbsp;<input type="checkbox" name="leftbreastnoncyclical" value= "1"  id="leftbreastnoncyclical" onchange="hideLeftBreastNoncyclicTbl()" ></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastPainNoncyclicTbl" name="leftBreastPainNoncyclicTbl" style="display:none" class="border">
														<td>									
															<h3>DURATION &nbsp;<input type="text" name="leftbreastduration" id="leftbreastduration" class="input_field_medium validate[optional,custom[onlyNumbers], maxSize[5]]" ></h3>
														</td>
														<td>									
															<h3>UOM &nbsp;
																<select id="leftbreastuom" name="leftbreastuom"  >
																	<option value="" >Select</option>
																	<option value="days" >DAYS</option>
																	<option value="weeks" >WEEKS</option>
																	<option value="months" >MONTHS</option>
																	<option value="years" >YEARS</option>
																</select>
															</h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="leftbreastpainremarks" name="leftbreastpainremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastNippleTbl" name="leftBreastNippleTbl" style="display:none" class="border">
														<td>									
															<h3>FREE &nbsp;<input type="checkbox" name="leftbreastfree" value= "1"  id="leftbreastfree" ></h3>
														</td>
														<td>									
															<h3>RETRACTED &nbsp;<input type="checkbox" name="leftbreastretracted" value= "1"  id="leftbreastretracted"></h3>
														</td>
														<td>									
															<h3>INFILTRATED &nbsp;<input type="checkbox" name="leftbreastinfiltrated"  value= "1"  id="leftbreastinfiltrated"></h3>
														</td>
														<td>									
															<h3>PAGETS &nbsp;<input type="checkbox" name="leftbreastpagets" value= "1"  id="leftbreastpagets"></h3>
														</td>
														<td>									
															<h3>NIPPLE AREOLAR COMPLEX &nbsp;<input type="checkbox" name="leftbreastnippledischarge" value= "1"  id="leftbreastnippledischarge" onchange="hideLeftBreastNippleDischargeTbl()"></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastNippleDischargeTbl" name="leftBreastNippleDischargeTbl" style="display:none" class="border">
														<td>									
															<h3>SEROUS &nbsp;<input type="checkbox" name="leftbreastserous" value= "1"  id="leftbreastserous" ></h3>
														</td>
														<td>									
															<h3>GRUMOUS &nbsp;<input type="checkbox" name="leftbreastgrumous" value= "1"  id="leftbreastgrumous"></h3>
														</td>
														<td>									
															<h3>BLOOD STAINED &nbsp;<input type="checkbox" name="leftbreastbloodstaned" value= "1"  id="leftbreastbloodstaned"></h3>
														</td>
														<td>									
															<h3>SINGLE &nbsp;<input type="checkbox" name="leftbreastsingle" id="leftbreastsingle" value= "1"  onchange="hideLeftBreastSingleFreeTextTbl()"></h3>
														</td>
														<td >									
															<textarea cols=20 rows=3 name="leftbreastsingletextremarks" id="leftbreastsingletextremarks" size="11"  value= "1"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
														<td>									
															<h3>MULTIPLE &nbsp;<input type="checkbox" name="leftbreastmultiple" value= "1"  id="leftbreastmultiple"  onchange="hideLeftBreastMultipleFreeTextTbl()"></h3>
														</td>
														<td >									
															<textarea cols=20 rows=3 name="leftbreastmultipletextremarks" id="leftbreastmultipletextremarks" size="11"  value= "1"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr>
														<td>									
															<h3>REGIONAL NODES &nbsp;<input type="checkbox" name="leftbreastnodesNo" id="leftbreastnodesNo" value= "0"  onClick="hideLeftBreastregionalNodesTbl1()">NO &nbsp;<input type="checkbox" name="leftbreastnodesyes" value= "1"  id="leftbreastnodesyes" onchange="hideLeftBreastregionalNodesTbl()">YES &nbsp;</h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" >
													<tr id="leftBreastNodesTbl" name="leftBreastNodesTbl" style="display:none" class="border">
														<td>									
															<h3>AXILLA &nbsp;<input type="checkbox" name="leftbreastaxila" value= "1"  id="leftbreastaxila" onchange="hideOrganLeftAxilaTbl()"><input type="hidden" id="leftBrstregiId" name="leftBrstregiId"></h3>
														</td>
														<td>									
															<h3>SUPRACLAVICULAR &nbsp;<input type="checkbox" name="leftbreastsupramicular"  value= "1"  id="leftbreastsupramicular" onchange="hideOrganLeftSupramicularTbl()"></h3>
														</td>
														<td>									
															<h3>CERVICAL &nbsp;<input type="checkbox" name="leftbreastcervical" id="leftbreastcervical" value= "1"  onchange="hideOrganLeftCervicalTbl()"></h3>
														</td>
														<td>									
															<h3>INTERNAL MAMMARY &nbsp;<input type="checkbox" name="leftbreastmammay" id="leftbreastmammay" value= "1"  onchange="hideOrganLeftMammyTbl()">
														</td>
														<td>									
															<h3>OTHERS &nbsp;<input type="checkbox" name="leftbreastothers" id="leftbreastothers" value= "1"  onchange="hideLeftOtherstext()">
														</td>
														<td>									
															<textarea cols=20 rows=3 name="leftbreastregothremarks" id="leftbreastregothremarks" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
														</td>
														
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="leftBreastAxilaTbl" name="leftBreastAxilaTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="leftbreastaxilasize" id="leftbreastaxilasize" class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>MATTED &nbsp;<input type="checkbox" name="leftbreastaxilamaltredyes" id="leftbreastaxilamaltredyes" value= "1" onClick="hideLeftMattedYes()">YES<input type="checkbox" name="leftbreastaxilamaltredno" value= "0" id="leftbreastaxilamaltredno" onClick="hideLeftMattedNo()">NO</h3>
														</td>
														<td>									
															<h3>MOBILE&nbsp;<input type="checkbox" name="leftbreastaxilamobileyes" value= "1"  id="leftbreastaxilamobileyes" onClick="hideLeftMobileYes()">YES<input type="checkbox" name="leftbreastaxilamobileno" value= "0"  id="leftbreastaxilamobileno" onClick="hideLeftMobileNo()">NO</h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;
														</td>
														<td>									
															<textarea cols=20 rows=3 name="leftbreastaxilaremarks" id="leftbreastaxilaremarks" size="11"   textarea style="overflow:auto" maxlength="300"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="leftBreastSupraTbl" name="leftBreastSupraTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="leftbreastsuprasize" id="leftbreastsuprasize"  class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="leftbreastsupraremarks" name="leftbreastsupraremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
												<table width="100%">
													<tr id="leftBreastCervicalTbl" name="leftBreastCervicalTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="leftbreastcervicalsize" id="leftbreastcervicalsize"  class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="leftbreastcervicalremarks" name="leftbreastcervicalremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="leftbreastmammaytbl" name="leftbreastmammaytbl" style="display:none" class="border">
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="leftbreastmammayremarks" name="leftbreastmammayremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<table id="leftbreastremarks" name="leftbreastremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="leftbreastcomments" size="11" name="leftbreastcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<br></br>
									<table id="breastorganRight" name="breastorganRight" width="100%" style="display:none" class="test">
										<tr width="100%">
											<td width="100%">		
												<table width="100%">
													<tr>
														<td>
															<h3>RIGHT BREAST &nbsp;<input type="checkbox" name="organrightbreast" value= "1"  id="organrightbreast" onchange="hideOrganRightBreastTable()">
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightbreastOrgan" name="rightbreastOrgan" style="display:none" class="border">
														<td width="25%" >									
															<h3>NORMAL &nbsp;<input type="checkbox" name="rightbreastnormal" value= "0"  id="rightbreastnormal" onchange="hideRightBreastNormalTbl()">
														</td>
														<td width="75%">									
															<h3>ABNORMAL &nbsp;<input type="checkbox" name="rightbreastabnormal" value= "1"  id="rightbreastabnormal" onchange="hideRightBreastAbnormalTbl()">
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastAbnormalTbl" name="rightBreastAbnormalTbl" style="display:none" class="border">
														<td width="15%">									
															<h3>LUMP &nbsp;<input type="checkbox" name="rightbreastLump" value= "1"  id="rightbreastLump" onChange="hidelumpRightTbl()"></h3>
														</td>
														<td width="25%">									
															<h3>NIPPLE DISCHARGE &nbsp;<input type="checkbox" name="rightbreastnipple" value= "1"  id="rightbreastnipple"  onChange="hideRightBreastNippleDischargeTbl()"></h3>
														</td>
														<td width="60%">									
															<h3>PAIN &nbsp;<input type="checkbox" name="rightbreastpain" value= "1"  id="rightbreastpain" onchange="hideRightBreastPainTbl()" ></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="lumpRightBreastAddRowTbl" name="lumpRightBreastAddRowTbl" style="display:none" class="border" width="100%" class="border">
														<td width="100%">	
															<table width="100%">
																<tr width="100%">
																	<td width="100%">
																		<table  id="lumpRightBreastTbl" border="0" width="100%"></table>
																		<input type="hidden" name="lumpRightBreastTblLength" id="lumpRightBreastTblLength" />
																		<input type="button" id="addLRR" name="addLRR" value="Add Row" onclick="addRowToLumpRightBreastable();" style="display:none" />
																	</td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastPainTbl" name="rightBreastPainTbl" style="display:none" class="border">
														<td>									
															<h3>CYCLICAL &nbsp;<input type="checkbox" name="rightbreastcyclical" value= "0"  id="rightbreastcyclical" onchange="hideRightBreastNoncyclicTbl1()"></h3>
														</td>
														<td>									
															<h3>NON CYCLICAL &nbsp;<input type="checkbox" name="rightbreastnoncyclical" value= "1"  id="rightbreastnoncyclical" onchange="hideRightBreastNoncyclicTbl()"></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastPainNoncyclicTbl" name="rightBreastPainNoncyclicTbl" style="display:none" class="border">
														<td>									
															<h3>DURATION &nbsp;<input type="text" name="rightbreastduration" id="rightbreastduration" class="input_field_medium validate[optional,custom[onlyNumbers], maxSize[5]]"></h3>
														</td>
														<td>									
															<h3>UOM &nbsp;
																<select id="rightbreastuom" name="rightbreastuom"  >
																	<option value="" >Select</option>
																	<option value="days" >DAYS</option>
																	<option value="weeks" >WEEKS</option>
																	<option value="months" >MONTHS</option>
																	<option value="years" >YEARS</option>
																</select>
															</h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="rightbreastpainremarks" name="rightbreastpainremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastNippleTbl" name="rightBreastNippleTbl" style="display:none" class="border">
														<td>									
															<h3>FREE &nbsp;<input type="checkbox" name="rightbreastfree" value= "1"  id="rightbreastfree"></h3>
														</td>
														<td>									
															<h3>RETRACTED &nbsp;<input type="checkbox" name="rightbreastretracted" value= "1"  id="rightbreastretracted"></h3>
														</td>
														<td>									
															<h3>INFILTRATED &nbsp;<input type="checkbox" name="rightbreastinfiltrated" value= "1"  id="rightbreastinfiltrated"></h3>
														</td>
														<td>									
															<h3>PAGETS &nbsp;<input type="checkbox" name="rightbreastpagets" value= "1"  id="rightbreastpagets"></h3>
														</td>
														<td>									
															<h3>NIPPLE AREOLAR COMPLEX &nbsp;<input type="checkbox" name="rightbreastnippledischarge" value= "1"  id="rightbreastnippledischarge" onchange="hideRightBreastNippleDischargeTbl()"></h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastNippleDischargeTbl" name="rightBreastNippleDischargeTbl" style="display:none" class="border">
														<td>									
															<h3>SEROUS &nbsp;<input type="checkbox" name="rightbreastserous" value= "1"  id="rightbreastserous" ></h3>
														</td>
														<td>									
															<h3>GRUMOUS &nbsp;<input type="checkbox" name="rightbreastgrumous" value= "1"  id="rightbreastgrumous"></h3>
														</td>
														<td>									
															<h3>BLOOD STAINED &nbsp;<input type="checkbox" name="rightbreastbloodstaned" value= "1"  id="rightbreastbloodstaned"></h3>
														</td>
														<td>									
															<h3>SINGLE &nbsp;<input type="checkbox" name="rightbreastsingle" value= "1"  id="rightbreastsingle" onchange="hideRightBreastSingleFreeTextTbl()"></h3>
														</td>
														<td >									
															<textarea cols=20 rows=3 name="rightbreastsingletextremarks" value= "1"  id="rightbreastsingletextremarks" size="11"   textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
														<td>									
															<h3>MULTIPLE &nbsp;<input type="checkbox" name="rightbreastmultiple" value= "1"  id="rightbreastmultiple"  onchange="hideRightBreastMultipleFreeTextTbl()"></h3>
														</td>
														<td >									
															<textarea cols=20 rows=3 name="rightbreastmultipletextremarks" id="rightbreastmultipletextremarks" size="11"  value= "1"  textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr>
														<td>									
															<h3>REGIONAL NODES &nbsp;<input type="checkbox" name="rightbreastnodesNo" value= "0" id="rightbreastnodesNo" onClick="hideRightBreastregionalNodesTbl1()">NO &nbsp;<input type="checkbox" name="rightbreastnodesyes" value= "1" id="rightbreastnodesyes" onchange="hideRightBreastregionalNodesTbl()">YES &nbsp;</h3>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastNodesTbl" name="rightBreastNodesTbl" style="display:none" class="border">
														<td>									
															<h3>AXILLA &nbsp;<input type="checkbox" name="rightbreastaxila" value= "1"  id="rightbreastaxila" onchange="hideOrganRightAxilaTbl()"><input type="hidden" id="rightBrstregiId" name="rightBrstregiId"></h3>
														</td>
														<td>									
															<h3>SUPRACLAVICULAR &nbsp;<input type="checkbox" name="rightbreastsupramicular" value= "1"  id="rightbreastsupramicular" onchange="hideOrganRightSupramicularTbl()"></h3>
														</td>
														<td>									
															<h3>CERVICAL &nbsp;<input type="checkbox" name="rightbreastcervical" value= "1"  id="rightbreastcervical" onchange="hideOrganRightCervicalTbl()"></h3>
														</td>
														<td>									
															<h3>INTERNAL MAMMARY &nbsp;<input type="checkbox" name="rightbreastmammay" value= "1"  id="rightbreastmammay" onchange="hideOrganRightMammyTbl()"></h3>
														</td>
														<td>									
															<h3>OTHERS &nbsp;<input type="checkbox" name="rightbreastregothers" value= "1"  id="rightbreastregothers" onchange="hideRightregtext()"></h3>
														</td>
														<td>									
															<textarea cols=20 rows=3 name="rightbreastregotherstext" id="rightbreastregotherstext" size="11"   textarea style="overflow:auto;display:none" maxlength="300"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastAxilaTbl" name="rightBreastAxilaTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="rightbreastaxilasize" id="rightbreastaxilasize"  class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>MATTED &nbsp;<input type="checkbox" name="rightbreastaxilamaltredyes" value= "1"  id="rightbreastaxilamaltredyes" onClick="hideRightMattedYes();">YES<input type="checkbox" name="rightbreastaxilamaltredno" value= "0"  id="rightbreastaxilamaltredno" onClick="hideRightMattedNo();">NO</h3>
														</td>
														<td>									
															<h3>MOBILE&nbsp;<input type="checkbox" name="rightbreastaxilamobileyes" value= "1"  id="rightbreastaxilamobileyes" onClick="hideRightMobileYes();">YES<input type="checkbox" name="rightbreastaxilamobileno" value= "0" id="rightbreastaxilamobileno" onClick="hideRightMobileNo();">NO</h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="rightbreastaxillaremarks" name="rightbreastaxillaremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightBreastSupraTbl" name="rightBreastSupraTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="rightbreastsuprasize" id="rightbreastsuprasize"  class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="rightbreastsupraremarks" name="rightbreastsupraremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
												<table width="100%">
													<tr id="rightBreastCervicalTbl" name="rightBreastCervicalTbl" style="display:none" class="border">
														<td>									
															<h3>SIZE &nbsp;<input type="text" name="rightbreastcervicalsize" id="rightbreastcervicalsize"  class="input_field_text validate[optional,custom[onlyNumberSpCross]]"></h3>
														</td>
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="rightbreastcervicalremarks" name="rightbreastcervicalremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%">
													<tr id="rightbreastmammaytbl" name="rightbreastmammaytbl" style="display:none" class="border">
														<td>									
															<h3>REMARKS &nbsp;</h3>
														</td>
														<td>
															<textarea id="rightbreastmammayremarks" name="rightbreastmammayremarks" rows="2" cols="50"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<table id="rightbreastremarks" name="rightbreastremarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="rightbreastcomments" size="11" name="rightbreastcomments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table  id="globalbreast"style="display:none">
										<tr>
											<td>
												<h3>BREAST EXAMINATION: &nbsp;<input type="checkbox" name="breastExa" id="breastExa" onchange="hideOrganRightBreastTbl()" style="display:none" >
											</td>
										</tr>
									</table>
									<table width="100%">	
										<tr>
											<td>
												<table id="rightBreast" style="display:none" width="100%" class="test">
													<tr >
														<td>									
															<h3>RIGHT BREAST &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">&nbsp; Normal &nbsp;&nbsp;&nbsp;<input type="checkbox" name="involved" id="involved" value="involved">&nbsp; Involved &nbsp;&nbsp;&nbsp;<input type="checkbox" name="notassessed" id="notassessed" value="notassessed" >&nbsp; Not assessed
														</td>
													</tr>
													<tr>
														<td width="100%">	
															<table border=1 width="100%">
																<tr width="100%">
																	<td width="100%">
																		<table  id="organRightBreastTbl" border="0" width="100%"></table>
																		<input type="hidden" name="organRightBreastTblLength" id="organRightBreastTblLength" />
																		<input type="button" id="addBRR" name="addBRR" value="Add Row" onclick="addRowToRightBreasttable();" style="display:none" />
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr >
														<td width="100%">
															<div>
																<h3>Local Skin &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">&nbsp;&nbsp;Normal<input type="checkbox" name="involved" id="involved" value="involved">&nbsp;&nbsp;Involved  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Skin Signs &nbsp;<input type="textbox" name="skinsign" id="skinsign"></h3>
															</div>
														</td>
													</tr>
													<tr>
														<td>
															<h3><input type="checkbox" name="page" id="page" value="Page"> Paget's Disease</h3>
														</td>
													</tr>
													<tr>
														<td>
															<div>
																<h3>Nipple: &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">Normal &nbsp;&nbsp;&nbsp;<input type="checkbox" name="involved" id="involved" value="involved">Involved &nbsp;&nbsp;&nbsp;<input type="checkbox" name="distracted" id="distracted" value="distracted" >Distorted/Retracted  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Chest wall: &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">Normal &nbsp;&nbsp;&nbsp;<input type="checkbox" name="involved" id="involved" value="involved">Involved</h3>
															</div>
														</td>
													</tr>
												</table>
											</td>
											<td>
												<table id="leftBreast" style="display:none" width="100%" class="test">
													<tr>
														<td>									
															<h3>LEFT BREAST &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">&nbsp; Normal<input type="checkbox" name="involved" id="involved" value="involved"> &nbsp;Involved<input type="checkbox" name="notassessed" id="notassessed" value="notassessed" >&nbsp; Not assessed
														</td>
													</tr>
													<tr >
														<td width="100%">	
															<table border=1 width="100%">
																<tr width="100%">
																	<td width="100%">
																		<table  id="organLeftBreastTbl" border="0" width="100%"></table>
																		<input type="hidden" name="organLeftBreastTblLength" id="organLeftBreastTblLength" />
																		<input type="button" id="addBRL" name="addBRL" value="Add Row" onclick="addRowToLeftBreasttable();" style="display:none" />
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td>
															<div>
																<h3>Local Skin &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">&nbsp;&nbsp;Normal<input type="checkbox" name="involved" id="involved" value="involved">&nbsp;&nbsp;Involved  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Skin Signs &nbsp;<input type="textbox" name="skinsign" id="skinsign"></h3>
															</div>
														</td>
													</tr>
													<tr>
														<td>
															<h3><input type="checkbox" name="page" id="page" value="Page">  Paget's Disease</h3>
														</td>
													</tr>
													<tr>
														<td>
															<div>
																<h3>Nipple: &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">Normal &nbsp;&nbsp;&nbsp;<input type="checkbox" name="involved" id="involved" value="involved">Involved &nbsp;&nbsp;&nbsp;<input type="checkbox" name="distracted" id="distracted" value="distracted" >Distorted/Retracted  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Chest wall: &nbsp;<input type="checkbox" name="normal" id="normal" value="normal">Normal &nbsp;&nbsp;&nbsp;<input type="checkbox" name="involved" id="involved" value="involved">Involved</h3>
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<table>
										<tr>
											<td>
											</td>
											<td>
											</td>
										</tr>
									</table>
									<table width="100%" border="0" name="systemicExaTable" id="systemicExaTable" style="display:none">
										<tr>
											<td>									
												<h3>SYSTEMIC EXAMINATION: &nbsp;<input type="checkbox" name="systemicExa" id="systemicExa" value="1" onchange="hideSystemicExaTbl()">Assessed<input type="checkbox" name="systemicExaAbsent" value="0" id="systemicExaAbsent"  onchange="checkSystemicExa()">Not Assessed 
											</td>
										</tr>						
										<tr>
											<td>
												<table  id="systemicExaTbl" border="0" width="100%"></table>
												<input type="hidden" name="systemicExaTblLength" id="systemicExaTblLength" />
												<input type="button" id="addM" name="addM" value="Add Row" onclick="addRowToSystemicExaTable();" style="display:none" />
											</td>
										</tr>
									</table>
									<table id="systemicExaRemarks" name="systemicExaRemarks" style="display:none">
									<tr width="10%">
											<td width="1">
											<h3>Remarks:&nbsp;&nbsp;
											</td>
											<td width="3">
											<textarea  id="systemicExaComments" size="11" name="systemicExaComments"  textarea style="overflow:auto;" maxlength="300"></textarea>
											</td>
									</tr>
									</table>
									<table>
										<tr>
										
						             	<td width="5px" ><a id="simple-menu" href="#sidr" ><img id ="toggleMenu" src="images/fastforward.png" onClick="changeIcon()"/></a>
								       <input type="hidden" id="imgVal" value="1"></td>
											<td>									
												<h3>DIAGNOSIS & MANAGEMENT PLAN: &nbsp;<input type="checkbox" name="diagnosisplan" id="diagnosisplan" onchange="hideDiagnosisPlanTbl()" >&nbsp;&nbsp;&nbsp;&nbsp;
											</td>
											<td>
												<a href="javascript:rx('');"  title="View All"><font color="red">RX</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
											</td>
											<td>
												<a href="javascript:PR('');"  title="View All"><font color="red">REFERALS</a>
											</td>
										</tr>
									</table>
									<table width="100%" border="0" id="diagnosticreferals" name="diagnosticreferals" style="display:none">
										<tr>
											<td>
												<table width="100%" border="0">
													<tr>
														<td>									
															<h3>DIFFERENTIAL DIAGNOSIS: &nbsp;<input type="checkbox" name="differentialDiagnosis" id="differentialDiagnosis" onchange="hideDifferentialDiagnosisTbl()" >
														</td>
													</tr>						
													<tr>
														<td>
															<table  id="differentialDiagnosisTbl" border="0" width="100%"></table>
															<input type="hidden" name="differentialDiagnosisTblLength" id="differentialDiagnosisTblLength" />
															<input type="button" id="addDD" name="addDD" value="Add Row" onclick="addRowToDifferentialDiagnosisTable();" style="display:none" />
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<table>	
										<tr>
											<td>
												Diagnosis:<input type="text"  id="icdcodeajax" maxlength="50"  name="icdcodeajax" value="" class="input_field_large validate[optional]" />
												<input type="hidden"  id="icdcodeid" maxlength="14" size="20" name="icdcodeid" value="" />
											</td>
											<td>
												<input type="text"  id="icdcodeiddesc" maxlength="14" size="20" name="icdcodeiddesc" value="" />
											</td>
											<td>
												<input type="button" name="clear" id="clear" value="Clear" onClick="ClearPatId();">
											</td>
											<td>
												&nbsp;STAGE:<input type="text" name="tnm" id="tnm">
											</td>
											<td>
												<a href="javascript:tnm('');"  title="View All">TNM</a>
											</td>
										</tr>
									</table>
									<table>
										<tr>
											<td><h3>Plan Of Care:</h3></td>
											<td align="left"><textarea  id="planOfCare" size="11" name="planOfCare"  textarea style="overflow:auto;" maxlength="300"></textarea></td>
										</tr><tr></tr><tr></tr>
										<tr>
											<th align="right" colspan="5">
												<input name="save" type="submit" id="save" value="Save" onclick="set('savePatientOrgans');"/>
												<input name="update" type="submit" id="update" name="update" value="Update" onclick="set('updatePatientOrgans');" disabled="true"/>				
												<input type="hidden" id="dispatch" name="dispatch"/>
												<input type="hidden" id="patId" name="patId"/>
												<input type="hidden" id="episodeId" name="episodeId"/>
												<input type="hidden" id="patientName" name="patientName"/>
												<input type="hidden" id="payrCategory" name="payrCategory"/>
												<input type="hidden" id="organLeftBreastId" name="organLeftBreastId"/>
												
												<input type="hidden" id="organLeftBreRegiNodesId" name="organLeftBreRegiNodesId"/>
												<input type="hidden" id="leftNippleId" name="leftNippleId"/>
												<input type="hidden" id="organRightBreastId" name="organRightBreastId"/>
												<!--<input type="hidden" id="organRightBreastLumpId" name="organRightBreastLumpId"/>-->
												<input type="hidden" id="organRighttBreRegiNodesId" name="organRighttBreRegiNodesId"/>
												<input type="hidden" id="rightNippleId" name="rightNippleId"/>												
												<input type="hidden" id="organPatientPastHistoryId" name="organPatientPastHistoryId"/>
												<input type="hidden" id="organMensturalStatusId" name="organMensturalStatusId"/>
												<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
											</th>
										</tr>
									</table>
								</table>
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
		
		
		