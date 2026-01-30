<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.MasterDataTbl"%>
<%@page import="java.util.ArrayList"%>
<%@ page import	=	"java.text.SimpleDateFormat" %>
<%@ page import="java.text.DateFormat"%>
<%@ page import	=	"com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="com.cgsl.neura.bean.PatientInitialAssesmentTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPresentingComplaintsTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientPastHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganDiagCancerOutsideTbl"%>
<%@page import="com.cgsl.neura.bean.OrganTreatIndexCancerTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientCoMorbidTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatMenstrualHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatContraceptionHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatHrtHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatObstetricHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientGeneralExaminationTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLifestyleHistoryTbl"%>

<%@page import="com.cgsl.neura.bean.PatientOrgansTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatBoneSoftExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRegionalLymphodalExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientMetastasisTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientSystemicExaminationTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatAbdomenSpeciExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRectalSpeciExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientAbdomenExternalTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRectalUrologyExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientVaginalUrologyExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientAbdominalExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientHeadNeckExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientNeurologyTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientThoracicExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientGenitalExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRectalBimanualExamTbl"%>
<%@page import="com.cgsl.neura.bean.OrganRightNippleDischargeTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreastTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreastLumpTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientLeftBreRegiNodesTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreastTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreastLumpTbl"%>
<%@page import="com.cgsl.neura.bean.OrganPatientRightBreRegiNodesTbl"%>
<%@page import="com.cgsl.neura.bean.OrganLeftNippleDischargeTbl"%>
<%@page import="com.cgsl.neura.bean.OrganRightNippleDischargeTbl"%>
<%@page import="com.cgsl.neura.bean.OrganDifferntialDiagnosisTbl"%>
<%@page import="com.cgsl.neura.bean.PatientFinalDignosisTbl"%>
<%@ page import="com.cgsl.neura.bean.OrganPatientMensturalStatusTbl" %>


<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy"); %>
<% SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MM-yyyy hh:mm"); %>
<% SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm:ss"); %>
<% SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat()); %>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/jquery-1.6.min.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<style>
		@page  
		{ 
			size: auto;  
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}
		.test {
			border: 1px solid #000000;
		}
		
	</style>
	<script>
		var templateDesc1 = '';
		var generatedId = '';
		var generatedBy='';
		$(document).ready(function () {
			<%
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					String username			=	"";	
					String name				=	"";
					String designation		=	"";
				PatientInitialAssesmentTbl	patInitialBean	=	null;
				ArrayList<OrganPresentingComplaintsTbl>	presComplaintsList	=	null;
				ArrayList<OrganPatientPastHistoryTbl>	pastHistoryList	=	null;
				ArrayList<OrganDiagCancerOutsideTbl>	diaCancerList	=	null;
				ArrayList<OrganTreatIndexCancerTbl>	treatmentCancerList	=	null;
				ArrayList<OrganPatientHistoryTbl>	familyHistoryList	=	null;	
				ArrayList<OrganPatientCoMorbidTbl>	coMorbidList		=	null;
				ArrayList<OrganPatMenstrualHistoryTbl>	menstrualHistoryList		=	null;	
				ArrayList<OrganPatContraceptionHistoryTbl>	contraceptionalExaList	=	null;	
				ArrayList<OrganPatHrtHistoryTbl>	hrtHistoryList					=	null;	
				ArrayList<OrganPatObstetricHistoryTbl>	obstetricHisList			=	null;	
				ArrayList<OrganPatientGeneralExaminationTbl>	patGenitalExaList	=	null;	
				ArrayList<OrganPatientLifestyleHistoryTbl>	patLifeStyleList	=	null;
				ArrayList<OrganDifferntialDiagnosisTbl>	DiffDiagnosisList	=	null;
				
				
				
				PatientOrgansTbl	organSpecificationObject			=	null;
				ArrayList<OrganPatBoneSoftExamTbl>	boneSoftList		=	null;
				ArrayList<OrganPatientRegionalLymphodalExamTbl>	reginalLymphodList	=	null;
				ArrayList<OrganPatientMetastasisTbl>	metaStasisList	=	null;			
				ArrayList<OrganPatientSystemicExaminationTbl>	systemicExaList	=	null;
				ArrayList<OrganPatAbdomenSpeciExamTbl>	perAbdominalSpeExaList	=	null;		
				ArrayList<OrganPatientRectalSpeciExamTbl>	perRectalSpeExaList	=	null;		
				ArrayList<OrganPatientAbdomenExternalTbl>	abdominalExtList	=	null;		
				ArrayList<OrganPatientRectalUrologyExamTbl>	rectalUrologyExaList	=	null;	
				ArrayList<OrganPatientVaginalUrologyExamTbl>	veginalUrologyList	=	null;	
				ArrayList<OrganPatientAbdominalExamTbl>	abdominalExaList	=	null;			
				ArrayList<OrganPatientHeadNeckExamTbl>	headNeckExaList	=	null;				
				ArrayList<OrganPatientNeurologyTbl>	neurologicalExaList	=	null;				
				ArrayList<OrganPatientThoracicExamTbl>	thoracicExaList		=	null;	
				ArrayList<OrganPatientGenitalExamTbl>	genitalExaList		=	null;			
				ArrayList<OrganPatientRectalBimanualExamTbl>	rectalBimanualExaList		=	null;
				
				ArrayList<OrganPatientLeftBreastTbl>	leftBreastTblList			=	null;		
				ArrayList<OrganPatientLeftBreastLumpTbl>	leftBreastLumpTblList	=	null;		
				ArrayList<OrganPatientLeftBreRegiNodesTbl>	leftBrstRegNodesList	=	null;	
				ArrayList<OrganLeftNippleDischargeTbl>	leftNippleList	=	null;
				ArrayList<OrganRightNippleDischargeTbl>	rightNippleList	=	null;
				ArrayList<OrganPatientRightBreastTbl>	rightBreastTblList			=	null;		
				ArrayList<OrganPatientRightBreastLumpTbl>	rightBreastLumpTblList	=	null;		
				ArrayList<OrganPatientRightBreRegiNodesTbl>	rightBrstRegNodesList	=	null;		
				
				if(request.getAttribute("patInitialBean") != null && !request.getAttribute("patInitialBean").equals("")) {
					patInitialBean = (PatientInitialAssesmentTbl)request.getAttribute("patInitialBean");					
				}
				if(patInitialBean!=null){
					if(patInitialBean.getEmpDetailsTbl() != null) {
						name 				=	patInitialBean.getEmpDetailsTbl().getFirstName()+" "+patInitialBean.getEmpDetailsTbl().getLastName();
						designation 		=	patInitialBean.getEmpDetailsTbl().getMasterRoleTbl().getRoleDesc();
					}
					if(patInitialBean.getEmpDetailsTbl()!=null && !patInitialBean.getEmpDetailsTbl().equals("") && patInitialBean.getEmpDetailsTbl().getDigitalSignature()!= null){ 
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(patInitialBean.getEmpDetailsTbl().getDigitalSignature());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			  <% 	}
					if(patInitialBean.getPatientDetailsTbl()!=null && patInitialBean.getPatientDetailsTbl().getMaritalStatus()!= null) {%>
						document.getElementById('maritalStatus').innerHTML	=	'<%=patInitialBean.getPatientDetailsTbl().getMaritalStatus()%>';
			<%		}
				}
				if(request.getAttribute("negativeHistory")!=null){%>
					document.getElementById('negativeHistoryTbl').style.display="table";
			<%	}
				if(request.getAttribute("presentillness")!=null){%>
					document.getElementById('presentillnessTbl').style.display="table";
				<%	}
				if(request.getAttribute("presComplaintsList")!=null){
					presComplaintsList	=	(ArrayList<OrganPresentingComplaintsTbl>)request.getAttribute("presComplaintsList");%>
					document.getElementById('presentingComplaintsTbl').style.display="table";
			<%	}
				if(request.getAttribute("pastHistoryList")!=null){
					pastHistoryList	=	(ArrayList<OrganPatientPastHistoryTbl>)request.getAttribute("pastHistoryList");%>
					document.getElementById('pastHistoryTbl').style.display="table";
			<%	}
				if(request.getAttribute("diaCancerList")!=null){
					diaCancerList	=	(ArrayList<OrganDiagCancerOutsideTbl>)request.getAttribute("diaCancerList");%>
					document.getElementById('diagCancerOutsideTbl').style.display="table";
			<%	}if(request.getAttribute("treatmentCancerList")!=null){
					treatmentCancerList	=	(ArrayList<OrganTreatIndexCancerTbl>)request.getAttribute("treatmentCancerList");%>
					document.getElementById('treatmentCncerTbl').style.display="table";
			<%	}if(patInitialBean.getFamilyHistory()==0){%>
					document.getElementById('familyHistoryTblForNo').style.display="table";
			<%	}if(request.getAttribute("familyHistoryList")!=null){
					familyHistoryList	=	(ArrayList<OrganPatientHistoryTbl>)request.getAttribute("familyHistoryList");%>
					document.getElementById('familyHistoryTbl').style.display="table";
			<%	}if(patInitialBean.getComorbidConditions()==0){%>
					document.getElementById('coMorbidTblForNo').style.display="table";
			<%	}if(request.getAttribute("coMorbidList")!=null){
					coMorbidList	=	(ArrayList<OrganPatientCoMorbidTbl>)request.getAttribute("coMorbidList");%>
					document.getElementById('coMorbidTbl').style.display="table";
			<%	}if(request.getAttribute("menstrualHistoryList")!=null){
					menstrualHistoryList	=	(ArrayList<OrganPatMenstrualHistoryTbl>)request.getAttribute("menstrualHistoryList");%>
					document.getElementById('menstrualHistoryTbl').style.display="table";
			<%	}if(request.getAttribute("contraceptionalExaList")!=null){
					contraceptionalExaList	=	(ArrayList<OrganPatContraceptionHistoryTbl>)request.getAttribute("contraceptionalExaList");%>
					document.getElementById('contraceptionalExaTbl').style.display="table";
			<%	}if(request.getAttribute("hrtHistoryList")!=null){
					hrtHistoryList	=	(ArrayList<OrganPatHrtHistoryTbl>)request.getAttribute("hrtHistoryList");%>
					document.getElementById('hrtHistoryTbl').style.display="table";
			<%	}if(request.getAttribute("obstetricHisList")!=null){
					obstetricHisList	=	(ArrayList<OrganPatObstetricHistoryTbl>)request.getAttribute("obstetricHisList");%>
					document.getElementById('obstetricHisTbl').style.display="table";
			<%	}if(patInitialBean.getLifestylHabits()==0){%>
					document.getElementById('lifestyleTblForNo').style.display="table";
			<%	}if(request.getAttribute("patLifeStyleList")!=null){
					patLifeStyleList	=	(ArrayList<OrganPatientLifestyleHistoryTbl>)request.getAttribute("patLifeStyleList");%>
					document.getElementById('lifestyleTbl').style.display="table";
			<%	}if(request.getAttribute("patGenitalExaList")!=null){
					patGenitalExaList	=	(ArrayList<OrganPatientGeneralExaminationTbl>)request.getAttribute("patGenitalExaList");%>
					document.getElementById('patGenitalExaTbl').style.display="table";
			<%	}if(request.getAttribute("boneSoftList")!=null){
					boneSoftList	=	(ArrayList<OrganPatBoneSoftExamTbl>)request.getAttribute("boneSoftList");%>
					document.getElementById('boneSoftTbl').style.display="table";
			<%	}if(request.getAttribute("reginalLymphodList")!=null){
					reginalLymphodList	=	(ArrayList<OrganPatientRegionalLymphodalExamTbl>)request.getAttribute("reginalLymphodList");%>
					document.getElementById('regionalLymphodTbl').style.display="table";
			<%	}if(request.getAttribute("metaStasisList")!=null){
					metaStasisList	=	(ArrayList<OrganPatientMetastasisTbl>)request.getAttribute("metaStasisList");%>
					document.getElementById('metastasisTbl').style.display="table";
			<%	}if(request.getAttribute("systemicExaList")!=null){
					systemicExaList	=	(ArrayList<OrganPatientSystemicExaminationTbl>)request.getAttribute("systemicExaList");%>
					document.getElementById('systemicExaTbl').style.display="table";
			<%	}if(request.getAttribute("perAbdominalSpeExaList")!=null){
					perAbdominalSpeExaList	=	(ArrayList<OrganPatAbdomenSpeciExamTbl>)request.getAttribute("perAbdominalSpeExaList");%>
					document.getElementById('perAbdominalSpeExaTbl').style.display="table";
			<%	}if(request.getAttribute("perRectalSpeExaList")!=null){
					perRectalSpeExaList	=	(ArrayList<OrganPatientRectalSpeciExamTbl>)request.getAttribute("perRectalSpeExaList");%>
					document.getElementById('perRectalSpeExaTbl').style.display="table";
			<%	}if(request.getAttribute("abdominalExtList")!=null){
					abdominalExtList	=	(ArrayList<OrganPatientAbdomenExternalTbl>)request.getAttribute("abdominalExtList");%>
					document.getElementById('abdominalExtTbl').style.display="table";
			<%	}if(request.getAttribute("rectalUrologyExaList")!=null){
					rectalUrologyExaList	=	(ArrayList<OrganPatientRectalUrologyExamTbl>)request.getAttribute("rectalUrologyExaList");%>
					document.getElementById('rectalUrologyExaTbl').style.display="table";
			<%	}if(request.getAttribute("veginalUrologyList")!=null){
					veginalUrologyList	=	(ArrayList<OrganPatientVaginalUrologyExamTbl>)request.getAttribute("veginalUrologyList");%>
					document.getElementById('veginalUrologyTbl').style.display="table";
			<%	}if(request.getAttribute("abdominalExaList")!=null){
					abdominalExaList	=	(ArrayList<OrganPatientAbdominalExamTbl>)request.getAttribute("abdominalExaList");%>
					document.getElementById('abdominalExaTbl').style.display="table";
			<%	}if(request.getAttribute("headNeckExaList")!=null){
					headNeckExaList	=	(ArrayList<OrganPatientHeadNeckExamTbl>)request.getAttribute("headNeckExaList");%>
					document.getElementById('headNeckExaTbl').style.display="table";
			<%	}if(request.getAttribute("neurologicalExaList")!=null){
					neurologicalExaList	=	(ArrayList<OrganPatientNeurologyTbl>)request.getAttribute("neurologicalExaList");%>
					document.getElementById('neurologicalExaTbl').style.display="table";
			<%	}if(request.getAttribute("thoracicExaList")!=null){
					thoracicExaList	=	(ArrayList<OrganPatientThoracicExamTbl>)request.getAttribute("thoracicExaList");%>
					document.getElementById('thoracicExaTbl').style.display="table";
			<%	}if(request.getAttribute("genitalExaList")!=null){
					genitalExaList	=	(ArrayList<OrganPatientGenitalExamTbl>)request.getAttribute("genitalExaList");%>
					document.getElementById('genitalExaTbl').style.display="table";
			<%	}if(request.getAttribute("rectalBimanualExaList")!=null){
					rectalBimanualExaList	=	(ArrayList<OrganPatientRectalBimanualExamTbl>)request.getAttribute("rectalBimanualExaList");%>
					document.getElementById('rectalBimanualExaTbl').style.display="table";
			<%	}if(request.getAttribute("leftBreastTblList")!=null){
					leftBreastTblList	=	(ArrayList<OrganPatientLeftBreastTbl>)request.getAttribute("leftBreastTblList");%>
			<%	}if(request.getAttribute("leftBreastLumpTblList")!=null){
					leftBreastLumpTblList	=	(ArrayList<OrganPatientLeftBreastLumpTbl>)request.getAttribute("leftBreastLumpTblList");%>
					document.getElementById('leftBreastLumpTbl').style.display="table";
			<%	}if(request.getAttribute("leftNippleList")!=null){
					leftNippleList	=	(ArrayList<OrganLeftNippleDischargeTbl>)request.getAttribute("leftNippleList");%>
					document.getElementById('leftBreastNippleTbl').style.display="table";
			<%	}if(request.getAttribute("rightNippleList")!=null){
					rightNippleList	=	(ArrayList<OrganRightNippleDischargeTbl>)request.getAttribute("rightNippleList");%>
					document.getElementById('rightBreastNippleTbl').style.display="table";
			<%	}if(request.getAttribute("leftBrstRegNodesList")!=null){
					leftBrstRegNodesList	=	(ArrayList<OrganPatientLeftBreRegiNodesTbl>)request.getAttribute("leftBrstRegNodesList");%>
					document.getElementById('leftBrstRegNodesTbl').style.display="table";
			<%	}if(request.getAttribute("rightBreastTblList")!=null){
					rightBreastTblList	=	(ArrayList<OrganPatientRightBreastTbl>)request.getAttribute("rightBreastTblList");%>
			<%	}if(request.getAttribute("rightBreastLumpTblList")!=null){
					rightBreastLumpTblList	=	(ArrayList<OrganPatientRightBreastLumpTbl>)request.getAttribute("rightBreastLumpTblList");%>
					document.getElementById('rightBreastLumpTbl').style.display="table";
			<%	}if(request.getAttribute("rightBrstRegNodesList")!=null){
					rightBrstRegNodesList	=	(ArrayList<OrganPatientRightBreRegiNodesTbl>)request.getAttribute("rightBrstRegNodesList");%>
					document.getElementById('rightBrstRegNodesTbl').style.display="table";
			<%	}if(request.getAttribute("patDiffDiagList")!=null){
					DiffDiagnosisList	=	(ArrayList<OrganDifferntialDiagnosisTbl>)request.getAttribute("patDiffDiagList");%>
					document.getElementById('differentialDiagnosisTbl').style.display="table";
			<%	}%>
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			
			document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientId').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
			document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			document.getElementById('category').innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
			var epType	=	window.opener.document.getElementById('episodeType').value;
			if(epType=='opd' || epType=='hlck' || epType=='proc'){
				document.getElementById('admsnDateTilte').innerHTML =	'Date';
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(patInitialBean.getGeneratedTime())%>';
			}else{
				document.getElementById('admsnDateTilte').innerHTML =	'Date';
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(patInitialBean.getGeneratedTime())%>';
			}
			$('#print').live('click', function (event) {
				$('#print').hide();
				window.print();
			});
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#print').hide();
				}
			});
		});
		function createThumbNailForPhoto(imag){
		   imag = 'data:image/png;base64,'+imag;
		   doctorSignature.setAttribute("src", imag);
		}
	</script>
</head>
<body id="dt_example">
	<div id="content">
	
		<div id="wrapper1">
		
			<form  name="patientOrganForm" id="patientOrganForm">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="10%"><div align="left" id="innerOpdDiv">
										<img src="images/logo.jpg" height="auto" width="100px" align="left"  style="margin: 5px;"/></div></td>
										<td colspan="14"><div align="center" style="font-size: 25px;">Basavatarakam Indo-American Cancer Hospital & Research Institute</div></td>
									</tr>
								</table>
								<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%"><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Marital Status</b></td>
										<td>:</td>
										<td><label id="maritalStatus">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr>	
										<td><strong><label id="admsnDateTilte">Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="categoryTilte">Category :</label></strong></td>
										<td>:</td>
										<td><label id="category"></label></td>
									</tr>
									
								</table>
							</th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td width="100%" colspan="1">
								<table width="100%">
									<tr width="100%">
										<td align="center"><h2><u><label>Initial Assessment Form</center></label></u></h2></td>
									</tr>
								</table>
								<table width="100%" border="0" id="historyFrom">
								<%	if(patInitialBean!=null){
										if(patInitialBean.getHistoryFrom()!=null){
											String historyFrom 	=	patInitialBean.getHistoryFrom().replaceAll("\\s+", " ");
											if(historyFrom.equals("0")){%>
												<tr>
													<td>
														<h3><font size="2">History Taken From Patient</font></h3>
													</td>
												</tr>
									<%		}else if(historyFrom.equals("1") && patInitialBean.getHistoryRemarks()!=null){%>
												<tr>
													<td>									
														<h3><font size="2">History Taken From:</font></h3><%=patInitialBean.getHistoryRemarks().replaceAll("\\s+", " ")%>
													</td>
												</tr>
									<%		}else if(historyFrom.equals("2") && patInitialBean.getHistoryRemarks()!=null){%>
												<tr>
													<td>									
														<h3><font size="2">History Not Assessed:</font></h3><%=patInitialBean.getHistoryRemarks().replaceAll("\\s+", " ")%>
													</td>
												</tr>
									<%		}
										}
									}%>
								</table>
								<table id="presentingComplaintsTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">PRESENTING COMPLAINTS:</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Complaint</font></th>
														<th><font size="2">Laterality</font></th>
														<th><font size="2">Duration</font></th>
														<th><font size="2">Duration UOM</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(presComplaintsList!=null && presComplaintsList.size()>0){ 
														OrganPresentingComplaintsTbl	preBean	=	null;	
														for(int i = 0; i < presComplaintsList.size(); i++){ 					    	  
															preBean	=	(OrganPresentingComplaintsTbl)presComplaintsList.get(i);		%>
															<tr>
															<%	if(preBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(preBean.getComplaint()!=null){%>
																	<td><center><%=preBean.getComplaint().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
															if(preBean.getLaterality()!=null){%>
																	<td><center><%=preBean.getLaterality()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(preBean!=null && preBean.getDuration()!=0){%>
																	<td><center><%=preBean.getDuration()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(preBean.getDurationUom()!=null){%>
																	<td><center><%=preBean.getDurationUom()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="negativeHistoryTbl" style="display:none">
									<tr>
										<td style="font-size: 14px;"><font size="2">NEGATIVE HISTORY:</font></td>
										<%if(request.getAttribute("negativeHistory")!=null){%>
											<td><%=request.getAttribute("negativeHistory")%></td>
										<%}else{%>
											<td></td>
										<%}%>										
									</tr>
								</table>
								<table id="presentillnessTbl" style="display:none">
									<tr>
										<td style="font-size: 14px;"><font size="2">H/O Present Illness:</font></td>
										<%if(request.getAttribute("presentillness")!=null){%>
											<td><%=request.getAttribute("presentillness")%></td>
										<%}else{%>
											<td></td>
										<%}%>										
									</tr>
								</table>
								<table id="pastHistoryTbl" style="display:none">
									<tr>
										<td style="font-size: 14px;"><font size="2">PAST HISTORY:</font></td>
									</tr>
									<% if(pastHistoryList!=null && pastHistoryList.size()>0){ 
										OrganPatientPastHistoryTbl	pastHistoryBean	=	null;	
										for(int i = 0; i < pastHistoryList.size(); i++){ 					    	  
											pastHistoryBean	=	(OrganPatientPastHistoryTbl)pastHistoryList.get(i);		%>
											<%if(pastHistoryBean.getHisSurgeryPast()!=null){%>
											<tr>
												<td><font size="2">H/O of Surgeries in The Past:</font></td>
												<td><center><%=pastHistoryBean.getHisSurgeryPast().replaceAll("\\s+", " ")%></center></td>
											</tr>
											<%	}%>
											<%if(pastHistoryBean.getHisMajorIllPast()!=null){%>
											<tr>
												<td><font size="2">H/O of Any major illness in the Past:</font></td>
												<td><center><%=pastHistoryBean.getHisMajorIllPast().replaceAll("\\s+", " ")%></center></td>
											</tr>
											<%	}%>
											<%if(pastHistoryBean.getHisSimilarComplaintsPast()!=null){%>
											<tr>
												<td><font size="2">H/O of Similar complaints in the Past:</font></td>
												<td><center><%=pastHistoryBean.getHisSimilarComplaintsPast().replaceAll("\\s+", " ")%></center></td>
											</tr>
											<%	}%>
											<%if(pastHistoryBean.getHisOthersComplaintsPast()!=null){%>
											<tr>
												<td><font size="2">Others:</font></td>
												<td><center><%=pastHistoryBean.getHisOthersComplaintsPast().replaceAll("\\s+", " ")%></center></td>
											</tr>
											<%	}%>
										<% 	}
										}%>
								</table>
								<table id="diagCancerOutsideTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">DIAGNOSIS CANCER OUTSIDE:</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Investigation</font></th>
														<th><font size="2">Date</font></th>
														<th><font size="2">Impression</font></th>
														<th><font size="2">Hospital/Laboratory</font></th>
														<th><font size="2">Description</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(diaCancerList!=null && diaCancerList.size()>0){ 
														OrganDiagCancerOutsideTbl	diaCancerBean	=	null;	
														for(int i = 0; i < diaCancerList.size(); i++){ 					    	  
															diaCancerBean	=	(OrganDiagCancerOutsideTbl)diaCancerList.get(i);		%>
															<tr>
															<%	if(diaCancerBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(diaCancerBean.getInvestigation()!=null){%>
																	<td><center><%=diaCancerBean.getInvestigation().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(diaCancerBean.getDiagcancerdate()!=null){%>
																	<td><center><%=sdf1.format(diaCancerBean.getDiagcancerdate())%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(diaCancerBean.getImpression()!=null){%>
																	<td><center><%=diaCancerBean.getImpression().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(diaCancerBean.getHospitalLaboratory()!=null){%>
																	<td><center><%=diaCancerBean.getHospitalLaboratory()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(diaCancerBean.getDescription()!=null){%>
																	<td><center><%=diaCancerBean.getDescription().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="treatmentCncerTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">TREATMENT OF INDEX CANCER OUTSIDE BIACH:</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Type Of Treatment</font></th>
														<th><font size="2">Description</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(treatmentCancerList!=null && treatmentCancerList.size()>0){ 
														OrganTreatIndexCancerTbl	treatmentCancerBean	=	null;	
														for(int i = 0; i < treatmentCancerList.size(); i++){ 					    	  
															treatmentCancerBean	=	(OrganTreatIndexCancerTbl)treatmentCancerList.get(i);		%>
															<tr>
															<%	if(treatmentCancerBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(treatmentCancerBean.getSurgery()!=null){%>
																	<td><center><%=treatmentCancerBean.getSurgery()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(treatmentCancerBean.getSurgerydesc()!=null){%>
																	<td><center><%=treatmentCancerBean.getSurgerydesc().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="familyHistoryTblForNo" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;"><b>FAMILY HISTORY</b>: Not Significant</td>
									</tr>
								</table>
								<table id="familyHistoryTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">FAMILY HISTORY</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Relationship</font></th>
														<th><font size="2">Disease</font></th>
														<th><font size="2">Cancer Site(if cancer)</font></th>
														<th><font size="2">Age at Onset of Disease</font></th>
														<th><font size="2">Duration</font></th>
														<th><font size="2">Duration UOM</font></th>
														<th><font size="2">Status(Value from 1 to 5)</font></th>
														<th><font size="2">Case No,. if Registered at<br>BIACH</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(familyHistoryList!=null && familyHistoryList.size()>0){ 
														OrganPatientHistoryTbl	familyHistoryBean	=	null;	
														for(int i = 0; i < familyHistoryList.size(); i++){ 					    	  
															familyHistoryBean	=	(OrganPatientHistoryTbl)familyHistoryList.get(i);		%>
															<tr>
															<%	if(familyHistoryBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(familyHistoryBean.getRelationship()!=null){%>
																	<td><center><%=familyHistoryBean.getRelationship().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(familyHistoryBean.getDisease()!=null){%>
																	<td><center><%=familyHistoryBean.getDisease().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(familyHistoryBean.getCancerSite()!=null){%>
																	<td><center><%=familyHistoryBean.getCancerSite().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(familyHistoryBean!=null){%>
																	<td><center><%=familyHistoryBean.getAgeAtOnsetOfDisease()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(familyHistoryBean!=null && familyHistoryBean.getDuration()!=0){%>
																	<td><center><%=familyHistoryBean.getDuration()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(familyHistoryBean!=null && familyHistoryBean.getDurationUom()!=null){%>
																	<td><center><%=familyHistoryBean.getDurationUom()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(familyHistoryBean.getStatus()!=null){%>
																	<td><center><%=familyHistoryBean.getStatus()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(familyHistoryBean.getCaseNoIfRegAtTmh()!=null){%>
																	<td><center><%=familyHistoryBean.getCaseNoIfRegAtTmh()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="coMorbidTblForNo" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;"> Co-Morbid Conditions Not Present</td>
									</tr>
								</table>
								<table id="coMorbidTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;"><b>CO-MORBID CONDITIONS</b></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Condition</font></th>
													    <th><font size="2">Age at Onset of Disease</font></th>
														<th><font size="2">Duration</font></th>
														<th><font size="2">Duration UOM</font></th>
														<th><font size="2">Details of Conditions & Treatment</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(coMorbidList!=null && coMorbidList.size()>0){ 
														OrganPatientCoMorbidTbl	coMorbidBean	=	null;	
														for(int i = 0; i < coMorbidList.size(); i++){ 					    	  
															coMorbidBean	=	(OrganPatientCoMorbidTbl)coMorbidList.get(i);		%>
															<tr>
															<%	if(coMorbidBean!=null){%>
																	<td style="font-size: 13px;"><center><%=i+1%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}
																if(coMorbidBean.getCondition()!=null){%>
																	<td style="font-size: 13px;"><center><%=coMorbidBean.getCondition()%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}
																if(coMorbidBean!=null){%>
																	<td style="font-size: 13px;"><center><%=coMorbidBean.getAgeOnsetDisease()%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}if(coMorbidBean!=null && coMorbidBean.getDuration()!=null){%>
																	<td style="font-size: 13px;"><center><%=coMorbidBean.getDuration()%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}if(coMorbidBean!=null && coMorbidBean.getDurationUom()!=null){%>
																	<td style="font-size: 13px;"><center><%=coMorbidBean.getDurationUom()%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}if(coMorbidBean.getDetailsTreatement()!=null){%>
																	<td style="font-size: 13px;"><center><%=coMorbidBean.getDetailsTreatement().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td style="font-size: 13px;"></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<tr>
										<%if(patInitialBean.getHisOfDrugAlrg()!=null){
											if(patInitialBean.getHisOfDrugAlrg()==1 && patInitialBean.getHisOfDrugAlrgRemarks()!=null){%>
												<td style="font-size: 14px;" width="16%" align="left">History Of Drug Allergies Remarks : <%=patInitialBean.getHisOfDrugAlrgRemarks()%></td>
										<%	}else if(patInitialBean.getHisOfDrugAlrg()==0){%>
												<td width="16%">History Of Drug Allergies : Absent</td>
										<%	}else{%>
												<td width="16%"></td>
										<%	}
										}%>
									</tr>
								</table>
								<table id="lifestyleTblForNo" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;"><b>Life Style Habits</b>: No Addictions</td>
									</tr>
								</table>
								<table id="lifestyleTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">Life Style Habits:</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Description</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(patLifeStyleList!=null && patLifeStyleList.size()>0){ 
														OrganPatientLifestyleHistoryTbl	lifystyleBean	=	null;	
														for(int i = 0; i < patLifeStyleList.size(); i++){ 					    	  
															lifystyleBean	=	(OrganPatientLifestyleHistoryTbl)patLifeStyleList.get(i);		%>
															<tr>
															<%	if(lifystyleBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(lifystyleBean.getDescription()!=null){%>
																	<td><%=lifystyleBean.getDescription()%></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="menstrualHeader" style="display:none">
									<tr><td style="font-size: 14px;">MENSTRUAL/OBSTETRIC/CONTRACEPTIVE HISTORY</td></tr>
								</table>
								<table id="menstrualHistoryTbl" width="100%" style="display:none" class="test">
									<thead>
										<tr>
										<td>
										<h3>Menstrual History</h3>
										</td>
										</tr>
										<tr>
											<th><font size="2">Status</font></th>
											<th><font size="2">LMP Date</font></th>
											<th><font size="2">Age at Menarche</font></th>
											<th><font size="2">Age at Menopause</font></th>
										</tr>
									</thead>
									<tbody>
									<% if(menstrualHistoryList!=null && menstrualHistoryList.size()>0){ 
										OrganPatMenstrualHistoryTbl	menstrualHistoryBean	=	null;	
										for(int i = 0; i < menstrualHistoryList.size(); i++){ 					    	  
											menstrualHistoryBean	=	(OrganPatMenstrualHistoryTbl)menstrualHistoryList.get(i);		%>
											<tr>
												<%if(menstrualHistoryBean.getMenstrualstatus()!=null){%>
													<td style="font-size: 13px;"><center><%=menstrualHistoryBean.getMenstrualstatus()%></center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
												<%if(menstrualHistoryBean.getLumpdate()!=null){%>
													<td style="font-size: 13px;"><center><%=sdf1.format(menstrualHistoryBean.getLumpdate())%></center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
												<%if(menstrualHistoryBean.getAgeatmenarche()!=null){%>
													<td style="font-size: 13px;"><center><%=menstrualHistoryBean.getAgeatmenarche()%> Years</center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
												<%if(menstrualHistoryBean.getAgeAtMenoPause()!=null){%>
													<td style="font-size: 13px;"><center><%=menstrualHistoryBean.getAgeAtMenoPause()%> Years</center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
											</tr>
									<% 	}
									}  %>
									</tbody>
								</table>
								<table id="contraceptionalExaTbl" width="100%" style="display:none" class="test">
									<thead>	
										<tr style="font-size: 13px;">
											<td><h3>CONTRACEPTION</h3></td>
										</tr>
										<tr>
											<th><font size="2">Contraception Method</font></th>
											<th><font size="2">Duration</font></th>
											<th><font size="2">Description</font></th>
										</tr>
									</thead>
									<tbody>
									<% if(contraceptionalExaList!=null && contraceptionalExaList.size()>0){ 
										OrganPatContraceptionHistoryTbl	contraceptionalExaBean	=	null;	
										for(int i = 0; i < contraceptionalExaList.size(); i++){ 					    	  
											contraceptionalExaBean	=	(OrganPatContraceptionHistoryTbl)contraceptionalExaList.get(i);		%>
											<tr>
												<%if(contraceptionalExaBean.getMenstrualstatus()!=null){%>
													<td style="font-size: 13px;"><center><%=contraceptionalExaBean.getMenstrualstatus()%></center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
												<%if(contraceptionalExaBean.getAgeatmenarche()!=null && contraceptionalExaBean.getDurationUom()!=null){%>
													<td style="font-size: 13px;"><center><%=contraceptionalExaBean.getAgeatmenarche()+" "+contraceptionalExaBean.getDurationUom()%></center></td>
												<%}else if(contraceptionalExaBean.getAgeatmenarche()!=null){%>
													<td style="font-size: 13px;"><center><%=contraceptionalExaBean.getAgeatmenarche()%></center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
												<%if(contraceptionalExaBean.getContraceptionDesc()!=null){%>
													<td style="font-size: 13px;"><center><%=contraceptionalExaBean.getContraceptionDesc()%></center></td>
												<%}else{%>
													<td style="font-size: 13px;"></td>
												<%}%>
											</tr>
									<% 	}
									}  %>
									</tbody>
								</table>
								<table id="hrtHistoryTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 13px;"><h3>HRT</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Hormone</font></th>
														<th><font size="2">From</font></th>
														<th><font size="2">To</font></th>
														<th><font size="2">Route Of Admin</font></th>
														<th><font size="2">For Index Cancer</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(hrtHistoryList!=null && hrtHistoryList.size()>0){ 
														OrganPatHrtHistoryTbl	hrtHistoryBean	=	null;	
														for(int i = 0; i < hrtHistoryList.size(); i++){ 					    	  
															hrtHistoryBean	=	(OrganPatHrtHistoryTbl)hrtHistoryList.get(i);		%>
															<tr>
															<%	if(hrtHistoryBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(hrtHistoryBean.getHormone()!=null){%>
																	<td><center><%=hrtHistoryBean.getHormone()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(hrtHistoryBean.getFrom()!=null){%>
																	<td><center><%=sdf1.format(hrtHistoryBean.getFrom())%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(hrtHistoryBean.getTo()!=null){%>
																	<td><center><%=sdf1.format(hrtHistoryBean.getTo())%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(hrtHistoryBean.getRouteofadmin()!=null){%>
																	<td><center><%=hrtHistoryBean.getRouteofadmin()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(hrtHistoryBean.getForindexcancer()!=null){%>
																	<td><center><%=hrtHistoryBean.getForindexcancer()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													} %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(patInitialBean.getMenstrualhistoryremarks()!=null){%>
											<tr>
												<td>Menstrual History others:  </td><td><%=patInitialBean.getMenstrualhistoryremarks()%></td>
											</tr>
									<%	}%>
								</table>
								<br></br>
								<table id="obstetricHisTbl" style="display:none" class="test">
									<tr>
										<td><h3>Obstetric History</h3></td>
									</tr>
									<% if(obstetricHisList!=null && obstetricHisList.size()>0){ 
										OrganPatObstetricHistoryTbl	obstetricHisBean	=	null;	
										for(int i = 0; i < obstetricHisList.size(); i++){ 					    	  
											obstetricHisBean	=	(OrganPatObstetricHistoryTbl)obstetricHisList.get(i);		%>
											<tr>
												<td width="16%" align="right">Gravida:</td>
												<%if(obstetricHisBean.getGravida()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getGravida()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Para:</td>
												<%if(obstetricHisBean.getPara()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getPara()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Abortions:</td>
												<%if(obstetricHisBean.getAbortions()!=null){%>
														<td width="20%" align="left"><%=obstetricHisBean.getAbortions()%></td>
												<%	}else{%>
														<td width="20%"></td>
												<%	}%>
											</tr>
											<tr>
												<td width="16%" align="right">Children:</td>
												<%if(obstetricHisBean.getChildren()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getChildren()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Pregnant:</td>
												<%if(obstetricHisBean.getPregnant()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getPregnant()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Lactating:</td>
												<%if(obstetricHisBean.getLactating()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getLactating()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
											</tr>
											<tr>
												<td width="16%" align="right">Age at First Delivery:</td>
												<%if(obstetricHisBean.getAgeatfirstdelivery()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getAgeatfirstdelivery()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Age at Last Delivery:</td>
												<%if(obstetricHisBean.getAgeatlastdelivery()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getAgeatlastdelivery()%></td>
												<%	}else{%>
														<td width="16%"></td>
												<%	}%>
												<td width="16%" align="right">Breast Feeding:</td>
												<%if(obstetricHisBean.getBreastfeeding()!=null){%>
														<td width="20%" align="left"><%=obstetricHisBean.getBreastfeeding()%></td>
												<%	}else{%>
														<td width="20%"></td>
												<%	}%>
											</tr>
											<tr>
												<td width="16%" align="right">Duration:</td>
												<%if(obstetricHisBean.getDuration()!=null && obstetricHisBean.getDurationUom()!=null){%>
														<td width="16%" align="left"><%=obstetricHisBean.getDuration()+" "+obstetricHisBean.getDurationUom()%></td>
												<%	}else if(obstetricHisBean.getDuration()!=null){%>
													<td width="16%" align="left"><%=obstetricHisBean.getDuration()%></td>
												<%}else{%>
														<td></td>
												<%	}%>
												<td width="16%" align="right">Molar Pregnancy:</td>
												<%if(obstetricHisBean.getMolarpregnancy()!=null){%>
														<td width="36%" align="left"><%=obstetricHisBean.getMolarpregnancy()%></td>
												<%	}else{%>
														<td width="36%"></td>
												<%	}%>
											</tr>
										<% 	}
										}%>
								</table>								
								<table>
									<%if(patInitialBean.getObstetrichistoryremarks()!=null){%>
											<tr>
												<td>Obstetric History others:  </td><td><%=patInitialBean.getObstetrichistoryremarks()%></td>
											</tr>
									<%	}%>
								</table>
								<br></br>
								<table id="patGenitalExaTbl" style="display:none" width="100%">
									<tr>
										<td>									
											<h3>GENERAL EXAMINATION &nbsp;</h3>
										</td>
									</tr>
								<%  if(patGenitalExaList!=null && patGenitalExaList.size()>0){ 
										OrganPatientGeneralExaminationTbl	patGenitalExaBean	=	null;	
										for(int i = 0; i < patGenitalExaList.size(); i++){									
											patGenitalExaBean	=	(OrganPatientGeneralExaminationTbl)patGenitalExaList.get(i);		%>
											<tr>
												<td>
													<table  width="100%" border="0" class="test">
														<tr width="100%">
															<td>
																<table width="100%">
																	<%if(patGenitalExaBean.getGeneralcondition()!=null){%>
																	<td width="15%">GENERAL CONDITION: </td>
																		<td width="85%"><%=patGenitalExaBean.getGeneralcondition()%></td>
																<%	}%>
																</table>
															</td>
														</tr>
														<tr width="100%">
															<td width="100%">	
																<table  width="100%">	
																	<tr width="100%">
																		<%if(patGenitalExaBean.getHeartRate()!=null){%>
																		<td align="right" width="15%">Heart Rate: </td>
																			<td align="left" width="15%"><%=patGenitalExaBean.getHeartRate()%></td>
																	<%	}%>
																		<%if(patGenitalExaBean.getTemperatureFrom()!=null){%>
																		<td align="right" width="15%">Temperature: </td>
																			<td align="left" width="55%"><%=patGenitalExaBean.getTemperatureFrom()%></td>
																	<%	}%>
																	</tr>
																	<tr>
																		<%if(patGenitalExaBean.getRespiratoryRate()!=null){%>
																		<td align="right">Respiration Rate: </td>
																			<td align="left"><%=patGenitalExaBean.getRespiratoryRate()%></td>
																	<%	}%>	
																	</tr>
																	<tr>
																	<%if(patGenitalExaBean.getHeight()!=null){%>
																		<td  align="right" >Height: </td>
																	<%	if(patGenitalExaBean.getHeightFeet()!=null && patGenitalExaBean.getHeightInches()!=null){%>
																			<td align="left"><%=patGenitalExaBean.getHeight()%> Cms (<%=patGenitalExaBean.getHeightFeet()%> Feet - <%=patGenitalExaBean.getHeightInches()%> Inches)</td>
																	<%	}else if(patGenitalExaBean.getHeightFeet()!=null){%>
																			<td align="left"><%=patGenitalExaBean.getHeight()%> Cms - <%=patGenitalExaBean.getHeightFeet()%> Feet</td>
																	<%	}else{%>
																			<td align="left"><%=patGenitalExaBean.getHeight()%> Cms</td>
																	<%	}%>
																<%  }%>	
																		<%if(patGenitalExaBean.getWeight()!=null){%>
																		<td  align="right" >Weight: </td>
																		<%	if(patGenitalExaBean.getWeightPounds()!=null){%>
																			<td align="left"><%=patGenitalExaBean.getWeight()%> Kg's - <%=patGenitalExaBean.getWeightPounds()%> Pound's </td>
																		<%	}else{%>
																				<td align="left"><%=patGenitalExaBean.getWeight()%> Kg's</td>
																		<%	}%>
																	<%	}%>	
																	</tr>
																	<tr>
																		<%if(patGenitalExaBean.getBmi()!=null){%>
																		<td  align="right" >BMI: </td>
																			<td align="left"><%=patGenitalExaBean.getBmi()%></td>
																	<%	}%>
																		<%if(patGenitalExaBean.getPainScore()!=null){%>
																		<td  align="right" >Pain Score: </td>
																			<td align="left"><%=patGenitalExaBean.getPainScore()%></td>
																	<%	}%>
																	</tr>
																	<tr>
																		<%if(patGenitalExaBean.getBpSbp()!=null){
																			if(patGenitalExaBean.getBpSbp()!=null){%>
																				<td align="right" > Blood Pressure: </td>
																				<td align="left"><%=patGenitalExaBean.getBpSbp()%>/<%=patGenitalExaBean.getBpDbp()%>(mmhg)</td>
																	<%		}else{%>
																				<td align="right" > Blood Pressure: </td>
																				<td align="left"><%=patGenitalExaBean.getBpDbp()%>(mmhg)</td>
																	<%		}
																		}%>
																		<%if(patGenitalExaBean.getComments()!=null){%>
																		<td align="right"> Remarks: </td>
																			<td align="left"><%=patGenitalExaBean.getComments().replaceAll("\\s+", " ")%></td>
																	<%	}%>
																	</tr>
																	<tr>
																	<%if(patGenitalExaBean.getPallor()!=null){%>
																	<td align="right">Pallor:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	<%if(patGenitalExaBean.getIcterus()!=null){%>
																	<td align="right" width="15%">Icterus:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	</tr>
																	<tr>
																	<%if(patGenitalExaBean.getCyanosis()!=null){%>
																	<td align="right">Cyanosis:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	<%if(patGenitalExaBean.getClubbing()!=null){%>
																	<td align="right">Clubbing:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	</tr>
																	<tr>
																	<%if(patGenitalExaBean.getOedema()!=null){%>
																	<td align="right">Oedema:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	<%if(patGenitalExaBean.getObesity()!=null){%>
																	<td align="right">Obesity:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	</tr>
																	<tr>
																	<%if(patGenitalExaBean.getPurpura()!=null){%>
																	<td align="right">Purpura:</td>
																			<td align="left">YES</td>
																	<%	}%>
																	</tr>
																	<tr>
																<%if(patGenitalExaBean.getNutrition()!=null){%>
																	<td align="right">Nutrition:</td>	
																		<td align="left"><%=patGenitalExaBean.getNutrition().replaceAll("\\s+", " ")%></td>
																	<%	}%>
																	<%if(patGenitalExaBean.getHydration()!=null){%>
																	<td align="right">Hydration:</td>		
																			<td align="left"><%=patGenitalExaBean.getHydration().replaceAll("\\s+", " ")%></td>
																	<%	}%>
																	</tr>
																</table>
															</td>
														</tr>
														<tr>
															<td>
																<table>
																	<tr>
																	<%if(patGenitalExaBean.getMasterEcogTbl()!=null){%>
																		<td align="right" width="40%">
																			PERFORMANCE STATUS (ECOG):  
																		</td>
																			<td align="left"><%=patGenitalExaBean.getMasterEcogTbl().getEcogno()%></td>
																	<%	}else{%>
																			<td></td>
																	<%	}%>
																	</tr>
																</table>
															</td>
														</tr>
													</table>
												</td>
											</tr>
									<% 	}
									}%>
								</table>
								
								<table>
									<tr>
										<td><h3>Organ Specification:</h3></td>
										<%if(request.getAttribute("organDesc")!=null){%>
											<td><h3><%=request.getAttribute("organDesc")%></h3></td>
										<%}else{%>
											<td></td>
										<%}%>
									</tr>
								</table>
								<table id="boneSoftTbl" width="100%" style="display:none">
									<tr>
										<td><h3>BONE & SOFT TISSUE EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Site</font></th>
														<th><font size="2">Laterality</font></th>
														<th><font size="2">Size(In Cm)</font></th>
														<th><font size="2">Type Of Growth</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Margins</font></th>
														<th><font size="2">Skin</font></th>
														<th><font size="2">Vascularity</font></th>
														<th><font size="2">Neurodeficiet</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Joint</font></th>
														<th><font size="2">Fracture</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(boneSoftList!=null && boneSoftList.size()>0){ 
														OrganPatBoneSoftExamTbl	boneSoftBean	=	null;	
														for(int i = 0; i < boneSoftList.size(); i++){ 					    	  
															boneSoftBean	=	(OrganPatBoneSoftExamTbl)boneSoftList.get(i);		%>
															<tr>
															<%	if(boneSoftBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(boneSoftBean.getSite()!=null){%>
																	<td><center><%=boneSoftBean.getSite().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(boneSoftBean.getLaterality()!=null){%>
																	<td><center><%=boneSoftBean.getLaterality()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getSize()!=null){%>
																	<td><center><%=boneSoftBean.getSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getTypeOfGrowth()!=null){%>
																	<td><center><%=boneSoftBean.getTypeOfGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getConsistency()!=null){%>
																	<td><center><%=boneSoftBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getMargins()!=null){%>
																	<td><center><%=boneSoftBean.getMargins()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getSkin()!=null){%>
																	<td><center><%=boneSoftBean.getSkin()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getVascularity()!=null){%>
																	<td><center><%=boneSoftBean.getVascularity()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getNeurodeficiet()!=null){%>
																	<td><center><%=boneSoftBean.getNeurodeficiet()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getMobility()!=null){%>
																	<td><center><%=boneSoftBean.getMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getJoint()!=null){%>
																	<td><center><%=boneSoftBean.getJoint()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(boneSoftBean.getFracture()!=null){%>
																	<td><center><%=boneSoftBean.getFracture()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("bonesOfRemarks")!=null){%>
											<tr>
												<td>Bone Soft Remarks: </td><td><%=request.getAttribute("bonesOfRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="perAbdominalSpeExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>PER ABDOMEN SPECIFIC EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Lump/Quadrant</font></th>
														<th><font size="2">Size(In Cm)</font></th>
														<th><font size="2">Nature Of Lump</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Tenderness</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Others</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(perAbdominalSpeExaList!=null && perAbdominalSpeExaList.size()>0){ 
														OrganPatAbdomenSpeciExamTbl	perAbdominalSpeExaBean	=	null;	
														for(int i = 0; i < perAbdominalSpeExaList.size(); i++){ 					    	  
															perAbdominalSpeExaBean	=	(OrganPatAbdomenSpeciExamTbl)perAbdominalSpeExaList.get(i);		%>
															<tr>
															<%	if(perAbdominalSpeExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getLumpQuadrant()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getLumpQuadrant().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getSize()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getNatureOfLump()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getNatureOfLump()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getConsistency()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getTenderness()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getTenderness()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getMobility()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perAbdominalSpeExaBean.getOthers()!=null){%>
																	<td><center><%=perAbdominalSpeExaBean.getOthers()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("perAbdominalSpeExaRemarks")!=null){%>
											<tr>
												<td>Per Abdominal Specific Examination Remarks: </td><td><%=request.getAttribute("perAbdominalSpeExaRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="perRectalSpeExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>PER RECTAL SPECIFIC EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Type of Growth</font></th>
														<th><font size="2">Distance From Anal Verge</font></th>
														<th><font size="2">Extent Of Growth</font></th>
														<th><font size="2">Involvement</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Anal Tone</font></th>
														<th><font size="2">Others</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(perRectalSpeExaList!=null && perRectalSpeExaList.size()>0){ 
														OrganPatientRectalSpeciExamTbl	perRectalSpeExaBean	=	null;	
														for(int i = 0; i < perRectalSpeExaList.size(); i++){ 					    	  
															perRectalSpeExaBean	=	(OrganPatientRectalSpeciExamTbl)perRectalSpeExaList.get(i);		%>
															<tr>
															<%	if(perRectalSpeExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getTypeOfGrowth()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getTypeOfGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getDistanceFromAnalVerge()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getDistanceFromAnalVerge()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getExtentOfGrowth()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getExtentOfGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getInvolvement()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getInvolvement()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getMobility()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getAnalTone()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getAnalTone()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(perRectalSpeExaBean.getOthers()!=null){%>
																	<td><center><%=perRectalSpeExaBean.getOthers().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("perRectalSpeExaRemarks")!=null){%>
											<tr>
												<td>Per Rectal Specific Examination Remarks: </td><td><%=request.getAttribute("perRectalSpeExaRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="abdominalExtTbl" width="100%" style="display:none">
									<tr>
										<td><h3>PER ABDOMEN & EXTERNAL GENITALIA</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Site</font></th>
														<th><font size="2">laterality</font></th>
														<th><font size="2">Size(In Cm)</font></th>
														<th><font size="2">Type Of Growth</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Tenderness</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Others</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(abdominalExtList!=null && abdominalExtList.size()>0){ 
														OrganPatientAbdomenExternalTbl	abdominalExtBean	=	null;	
														for(int i = 0; i < abdominalExtList.size(); i++){ 					    	  
															abdominalExtBean	=	(OrganPatientAbdomenExternalTbl)abdominalExtList.get(i);		%>
															<tr>
															<%	if(abdominalExtBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(abdominalExtBean.getSite()!=null){%>
																	<td><center><%=abdominalExtBean.getSite().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(abdominalExtBean.getLaterality()!=null){%>
																	<td><center><%=abdominalExtBean.getLaterality()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getAbdomenSize()!=null){%>
																	<td><center><%=abdominalExtBean.getAbdomenSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getTypeOfGrowth()!=null){%>
																	<td><center><%=abdominalExtBean.getTypeOfGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getConsistency()!=null){%>
																	<td><center><%=abdominalExtBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getTenderness()!=null){%>
																	<td><center><%=abdominalExtBean.getTenderness()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getMobility()!=null){%>
																	<td><center><%=abdominalExtBean.getMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExtBean.getOthers()!=null){%>
																	<td><center><%=abdominalExtBean.getOthers().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("perAbdominalExraGenRemarks")!=null){%>
											<tr>
											<% 	String perAbdominalExraGenRemarks 			=	(String) request.getAttribute("perAbdominalExraGenRemarks");%>
												<td>Per Abdomen & External Genital Remarks: </td><td><%=perAbdominalExraGenRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="rectalUrologyExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>PER RECTAL EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Findings</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(rectalUrologyExaList!=null && rectalUrologyExaList.size()>0){ 
														OrganPatientRectalUrologyExamTbl	rectalUrologyExaBean	=	null;	
														for(int i = 0; i < rectalUrologyExaList.size(); i++){ 					    	  
															rectalUrologyExaBean	=	(OrganPatientRectalUrologyExamTbl)rectalUrologyExaList.get(i);		%>
															<tr>
															<%	if(rectalUrologyExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rectalUrologyExaBean.getFindings()!=null){%>
																	<td><center><%=rectalUrologyExaBean.getFindings().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("perRectalExamRemarks")!=null){%>
											<tr>
											<% 	String perRectalExamRemarks 			=	(String) request.getAttribute("perRectalExamRemarks");%>
												<td>Per Rectal Examination Remarks: </td><td><%=perRectalExamRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="veginalUrologyTbl" width="100%" style="display:none">
									<tr>
										<td><h3>PER VAGINAL EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Findings</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(veginalUrologyList!=null && veginalUrologyList.size()>0){ 
														OrganPatientVaginalUrologyExamTbl	veginalUrologyBean	=	null;	
														for(int i = 0; i < veginalUrologyList.size(); i++){ 					    	  
															veginalUrologyBean	=	(OrganPatientVaginalUrologyExamTbl)veginalUrologyList.get(i);		%>
															<tr>
															<%	if(veginalUrologyBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(veginalUrologyBean.getFindings()!=null){%>
																	<td><center><%=veginalUrologyBean.getFindings().replaceAll("\\s+", "")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("perVaginalExamRemarks")!=null){%>
											<tr>
											<% 	String perVaginalExamRemarks 			=	(String) request.getAttribute("perVaginalExamRemarks");%>
												<td>Per Vaginal Examination Remarks: </td><td><%=perVaginalExamRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="abdominalExaTbl" style="display:none" width="100%">
									<tr>
										<td><h3><font size="2">ABDOMINAL EXAMINATION:</font></h3></td>
									</tr>
									<% if(abdominalExaList!=null && abdominalExaList.size()>0){ 
										OrganPatientAbdominalExamTbl	abdominalExaBean	=	null;	
										for(int i = 0; i < abdominalExaList.size(); i++){ 					    	  
											abdominalExaBean	=	(OrganPatientAbdominalExamTbl)abdominalExaList.get(i);		%>
											<tr width="100%">
												<%if(abdominalExaBean.getHepatomegaly()!=null){
													if(abdominalExaBean.getHepatomegaly()==1){%>
															<td><font size="2">Hepatomegaly: Present</font></td>
												<%	}else if(abdominalExaBean.getHepatomegaly()==0){%>
														<td><font size="2">Hepatomegaly: Absent </font></td>
												<%	}
												}%>	
											</tr>
											<tr width="100%">
												<td width="100%">
													<%if(abdominalExaBean.getHepatomegalySize()!=null || abdominalExaBean.getHepatomegalyRemarks()!=null){%>
													<table class="test" width="100%">
														<thead>
															<tr>
																<th><font size="2">Size</font></th>
																<th><font size="2">Remarks</font></th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<%if(abdominalExaBean.getHepatomegalySize()!=null){%>
																		<td><center><%=abdominalExaBean.getHepatomegalySize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}if(abdominalExaBean.getHepatomegalyRemarks()!=null){%>
																		<td><center><%=abdominalExaBean.getHepatomegalyRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
														</tbody>
													</table>
													<%}%>
												</td>
											</tr>
											<tr>
												<%if(abdominalExaBean.getSplenomegaly()!=null){
													if(abdominalExaBean.getSplenomegaly()==1){%>
															<td><font size="2">Splenomegaly: Present</font></td>
												<%	}else if(abdominalExaBean.getSplenomegaly()==0){%>
														<td><font size="2">Splenomegaly: Absent</font></td>
												<%	}
												}%>	
											</tr>
											<tr>
												<td>
													<%if(abdominalExaBean.getSplenomegalySize()!=null || abdominalExaBean.getSplenomegalyRemarks()!=null){%>
													<table class="test" width="100%">
														<thead>
															<tr>
																<th><font size="2">Size</font></th>
																<th><font size="2">Remarks</font></th>
															</tr>
														</thead>
														<tbody>
															<tr>
															<%if(abdominalExaBean.getSplenomegalySize()!=null){%>
																	<td><center><%=abdominalExaBean.getSplenomegalySize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(abdominalExaBean.getSplenomegalyRemarks()!=null){%>
																	<td><center><%=abdominalExaBean.getSplenomegalyRemarks().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>							
															</tr>
														</tbody>
													</table>
													<%	}%>	
												</td>
											</tr>
											<tr>
												<%if(abdominalExaBean.getAscites()!=null){
													if(abdominalExaBean.getAscites()==1){%>
														<td><font size="2">Ascites: Present</font></td>
												<%	}else if(abdominalExaBean.getAscites()==0){%>
														<td><font size="2">Ascites: Absent</font></td>
												<%	}
												}%>	
											</tr>
										<% 	}
										}if(request.getAttribute("abdominalExamRemarks")!=null){%>
											<tr>
											<% 	String abdominalExamRemarks 			=	(String) request.getAttribute("abdominalExamRemarks");%>
												<td>Abdominal Remarks: <%=abdominalExamRemarks.replaceAll("\\s+", " ")%></td>
										</tr>
									<%	}%>
								</table>
								<table id="headNeckExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>HEAD & NECK EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Site</font></th>
														<th><font size="2">Sub Site</font></th>
														<th><font size="2">Laterility</font></th>
														<th><font size="2">Size(In Cm)</font></th>
														<th><font size="2">Type Of Growth</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Extent Of growth-Mucosa</font></th>
														<th><font size="2">Extent Of growth-Soft Tissue</font></th>
														<th><font size="2">Extent Of growth-Bone</font></th>
														<th><font size="2">Extent Of growth-Skin</font></th>
														<th><font size="2">Extent Of growth-Muscle</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(headNeckExaList!=null && headNeckExaList.size()>0){ 
														OrganPatientHeadNeckExamTbl	headNeckExaBean	=	null;	
														for(int i = 0; i < headNeckExaList.size(); i++){ 					    	  
															headNeckExaBean	=	(OrganPatientHeadNeckExamTbl)headNeckExaList.get(i);		%>
															<tr>
															<%	if(headNeckExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(headNeckExaBean.getHeadNeckSiteTbl()!=null){%>
																	<td><center><%=headNeckExaBean.getHeadNeckSiteTbl().getHeadneckDesc()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(headNeckExaBean.getHeadNeckSubsiteTbl()!=null){%>
																	<td><center><%=headNeckExaBean.getHeadNeckSubsiteTbl().getHeadneckSubDesc()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(headNeckExaBean.getLaterily()!=null){%>
																	<td><center><%=headNeckExaBean.getLaterily()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(headNeckExaBean.getHeadNeckSize()!=null){%>
																	<td><center><%=headNeckExaBean.getHeadNeckSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(headNeckExaBean.getTypeOfGrowth()!=null){%>
																	<td><center><%=headNeckExaBean.getTypeOfGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(headNeckExaBean.getConsistency()!=null){%>
																	<td><center><%=headNeckExaBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(headNeckExaBean.getExtentOfGrowthMucosa()!=null && headNeckExaBean.getExtentOfGrowthMucosa()==1){%>
																	<td><center>Present</center></td>
															<%	}else{%>
																	<td><center>Not Present</center></td>
															<%	}if(headNeckExaBean.getExtentOfGrowthSoftTissue()!=null && headNeckExaBean.getExtentOfGrowthSoftTissue()==1){%>
																	<td><center>Present</center></td>
															<%	}else{%>
																	<td><center>Not Present</center></td>
															<%	}if(headNeckExaBean.getExtentOfGrowthBone()!=null && headNeckExaBean.getExtentOfGrowthBone()==1){%>
																	<td><center>Present</center></td>
															<%	}else{%>
																	<td><center>Not Present</center></td>
															<%	}if(headNeckExaBean.getExtentOfGrowthSkin()!=null && headNeckExaBean.getExtentOfGrowthSkin()==1){%>
																	<td><center>Present</center></td>
															<%	}else{%>
																	<td><center>Not Present</center></td>
															<%	}if(headNeckExaBean.getExtentOfGrowthMuscle()!=null && headNeckExaBean.getExtentOfGrowthMuscle()==1){%>
																	<td><center>Present</center></td>
															<%	}else{%>
																	<td><center>Not Present</center></td>
															<%	}%>								
															</tr>
													<% 	}
													}%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("headNeckExamRemarks")!=null){%>
											<tr>
											<% 	String headNeckExamRemarks 			=	(String) request.getAttribute("headNeckExamRemarks");%>
												<td>Head Neck Remarks: </td><td><%=headNeckExamRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="neurologicalExaTbl" style="display:none">
									<tr>
										<td><h3>NEUROLOGY:</h3></td>
									</tr>
									<% if(neurologicalExaList!=null && neurologicalExaList.size()>0){ 
										OrganPatientNeurologyTbl	neurologicalExaBean	=	null;	
										for(int i = 0; i < neurologicalExaList.size(); i++){ 					    	  
											neurologicalExaBean	=	(OrganPatientNeurologyTbl)neurologicalExaList.get(i);		%>
											<tr>
												<td><font size="2">G.C.S:</font></td>
												<%	if(neurologicalExaBean.getgCS()!=null){%>
														<td><center><%=neurologicalExaBean.getgCS().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Cranial Nerves Examination:</font></td>
												<%	if(neurologicalExaBean.getCranialNervesExamination()!=null){%>
														<td><center><%=neurologicalExaBean.getCranialNervesExamination().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Upper Limbs :</font></td>
												<%	if(neurologicalExaBean.getUpperLimbs()!=null){%>
														<td><center><%=neurologicalExaBean.getUpperLimbs().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<td><font size="2">Lower Limbs :</font></td>
												<%	if(neurologicalExaBean.getLowerLimbs()!=null){%>
														<td><center><%=neurologicalExaBean.getLowerLimbs().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Biceps :</font></td>
												<%	if(neurologicalExaBean.getBiceps()!=null){%>
														<td><center><%=neurologicalExaBean.getBiceps().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<td><font size="2">Triceps :</font></td>
												<%	if(neurologicalExaBean.getTriceps()!=null){%>
														<td><center><%=neurologicalExaBean.getTriceps().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Knee Joint :</font></td>
												<%	if(neurologicalExaBean.getKneeJoint()!=null){%>
														<td><center><%=neurologicalExaBean.getKneeJoint().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<td><font size="2">Ankle Joint :</font></td>
												<%	if(neurologicalExaBean.getAnkleJoint()!=null){%>
														<td><center><%=neurologicalExaBean.getAnkleJoint().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<td><font size="2">Plantar :</font></td>
												<%	if(neurologicalExaBean.getPlantar()!=null){%>
														<td><center><%=neurologicalExaBean.getPlantar().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Sensory Examination:</font></td>
												<%	if(neurologicalExaBean.getSensoryExamination()!=null){%>
														<td><center><%=neurologicalExaBean.getSensoryExamination().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr>
												<td><font size="2">Cerebellar Examination:</font></td>
												<%	if(neurologicalExaBean.getCerebellarExamination()!=null){%>
														<td><center><%=neurologicalExaBean.getCerebellarExamination().replaceAll("\\s+", " ")%></center></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
									<%	}
									}	%>
								</table>
								<table>
									<%if(request.getAttribute("neurologicalExaRemarks")!=null){%>
											<tr>
											<% 	String neurologicalExaRemarks 			=	(String) request.getAttribute("neurologicalExaRemarks");%>
												<td>Remarks: </td><td><%=neurologicalExaRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
									<table id="thoracicExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>THORACIC EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Site</font></th>
														<th><font size="2">Laterality</font></th>
														<th><font size="2">Size(In Cm)</font></th>
														<th><font size="2">Lesion</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Extent Of Lesion</font></th>
														<th><font size="2">SVCO</font></th>
														<th><font size="2">Pleural Effusion</font></th>
														<th><font size="2">Pericardial Effusion</font></th>
														<th><font size="2">Other Sites</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(thoracicExaList!=null && thoracicExaList.size()>0){ 
														OrganPatientThoracicExamTbl	thoracicExaBean	=	null;	
														for(int i = 0; i < thoracicExaList.size(); i++){ 					    	  
															thoracicExaBean	=	(OrganPatientThoracicExamTbl)thoracicExaList.get(i);		%>
															<tr>
															<%	if(thoracicExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(thoracicExaBean.getThoracicExamSite()!=null){%>
																	<td><center><%=thoracicExaBean.getThoracicExamSite().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getLaterality()!=null){%>
																	<td><center><%=thoracicExaBean.getLaterality()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getSize()!=null){%>
																	<td><center><%=thoracicExaBean.getSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getLesion()!=null){%>
																	<td><center><%=thoracicExaBean.getLesion().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getConsistency()!=null){%>
																	<td><center><%=thoracicExaBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getExtentOfLesion()!=null){%>
																	<td><center><%=thoracicExaBean.getExtentOfLesion().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getSvco()!=null){%>
																	<td><center><%=thoracicExaBean.getSvco()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getPleuralEffusion()!=null){%>
																	<td><center><%=thoracicExaBean.getPleuralEffusion()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getPericardialEffusion()!=null){%>
																	<td><center><%=thoracicExaBean.getPericardialEffusion()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(thoracicExaBean.getOthersSites()!=null){%>
																	<td><center><%=thoracicExaBean.getOthersSites()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("thoracicExamRemarks")!=null){%>
											<tr>
												<% 	String thoracicExamRemarks 			=	(String) request.getAttribute("thoracicExamRemarks");%>
												<td>Thoracic Remarks: </td><td><%=thoracicExamRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="genitalExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>GENITAL EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">VULVA</font></th>
														<th><font size="2">PER VAGINAL</font></th>
														<th><font size="2">PER SPECULAM</font></th>
														<th><font size="2">GROWTH</font></th>
														<th><font size="2">FORNICES</font></th>
														<th><font size="2">VAGINAL INVOLVEMENT</font></th>
														<th><font size="2">OTHERS</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(genitalExaList!=null && genitalExaList.size()>0){ 
														OrganPatientGenitalExamTbl	genitalExaBean	=	null;	
														for(int i = 0; i < genitalExaList.size(); i++){ 					    	  
															genitalExaBean	=	(OrganPatientGenitalExamTbl)genitalExaList.get(i);		%>
															<tr>
															<%	if(genitalExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(genitalExaBean.getVulva()!=null){%>
																	<td><center><%=genitalExaBean.getVulva()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(genitalExaBean.getPervaginal()!=null){%>
																	<td><center><%=genitalExaBean.getPervaginal().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(genitalExaBean.getPerspeculam()!=null){%>
																	<td><center><%=genitalExaBean.getPerspeculam()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(genitalExaBean.getGrowth()!=null){%>
																	<td><center><%=genitalExaBean.getGrowth()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(genitalExaBean.getFornices()!=null){%>
																	<td><center><%=genitalExaBean.getFornices()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(genitalExaBean.getVaginalInvolvement()!=null){%>
																	<td><center><%=genitalExaBean.getVaginalInvolvement()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(genitalExaBean.getOthers()!=null){%>
																	<td><center><%=genitalExaBean.getOthers().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("genitalExamRemarks")!=null){%>
											<tr>
												<% 	String genitalExamRemarks 			=	(String) request.getAttribute("genitalExamRemarks");%>
															<td>Genital Examination Remarks: </td><td><%=genitalExamRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="rectalBimanualExaTbl" width="100%" style="display:none">
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th>PER RECTAL/BIMANUAL EXAMINATION</th>
													</tr>
													<tr>
														<td><h3>PARA INVOLVED</h3></td>
													</tr>
												</thead>
												<tbody>
													<% if(rectalBimanualExaList!=null && rectalBimanualExaList.size()>0){ 
														OrganPatientRectalBimanualExamTbl	rectalBimanualExaBean	=	null;	
														for(int i = 0; i < rectalBimanualExaList.size(); i++){ 					    	  
															rectalBimanualExaBean	=	(OrganPatientRectalBimanualExamTbl)rectalBimanualExaList.get(i);		%>
															<tr>
																<td>Right Side</td>
															<%	if(rectalBimanualExaBean.getRightSide()!=null){%>
																	<td><%=rectalBimanualExaBean.getRightSide()%></td>
															<%	}else{%>
																	<td></td>
															<%	}%>
															</tr>
															<tr>
																<td>LEFT Side</td>
															<%	if(rectalBimanualExaBean.getLeftSide()!=null){%>
																	<td><%=rectalBimanualExaBean.getLeftSide()%></td>
															<%	}else{%>
																	<td></td>
															<%	}%>
															</tr>
															<tr>
																<td>RECTO VAGINAL SEPTUM</td>
															<%	if(rectalBimanualExaBean.getRectoVaginalSeptum()!=null){%>
																	<td><%=rectalBimanualExaBean.getRectoVaginalSeptum()%></td>
															<%	}else{%>
																	<td></td>
															<%	}%>
															</tr>
															<tr>
																<td>FIGO STAGE</td>
															<%	if(rectalBimanualExaBean.getFigoStage()!=null){%>
																	<td><%=rectalBimanualExaBean.getFigoStage()%></td>
															<%	}else{%>
																	<td></td>
															<%	}%>
															</tr>
													<%	}
													}%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="regionalLymphodTbl" width="100%" style="display:none">
									<tr>
										<td><h3>REGIONAL LYMPH NODAL EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Node group</font></th>
														<th><font size="2">Laterality</font></th>
														<th><font size="2">No.Of Nodes</font></th>
														<th><font size="2">Size of Node(In Cm)</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Nodal level</font></th>
														<th><font size="2">Skin</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(reginalLymphodList!=null && reginalLymphodList.size()>0){ 
														OrganPatientRegionalLymphodalExamTbl	reginalLymphodBean	=	null;	
														for(int i = 0; i < reginalLymphodList.size(); i++){ 					    	  
															reginalLymphodBean	=	(OrganPatientRegionalLymphodalExamTbl)reginalLymphodList.get(i);		%>
															<tr>
															<%	if(reginalLymphodBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(reginalLymphodBean.getNodeGroup()!=null){%>
																	<td><center><%=reginalLymphodBean.getNodeGroup()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(reginalLymphodBean.getLaterality()!=null){%>
																	<td><center><%=reginalLymphodBean.getLaterality()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getNumberOfNodes()!=null){%>
																	<td><center><%=reginalLymphodBean.getNumberOfNodes()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getSizeOfNode()!=null){%>
																	<td><center><%=reginalLymphodBean.getSizeOfNode()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getMobility()!=null){%>
																	<td><center><%=reginalLymphodBean.getMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getConsistency()!=null){%>
																	<td><center><%=reginalLymphodBean.getConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getNodalLevel()!=null){%>
																	<td><center><%=reginalLymphodBean.getNodalLevel()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(reginalLymphodBean.getSkin()!=null){%>
																	<td><center><%=reginalLymphodBean.getSkin()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("reginalLymphodRemarks")!=null){%>
											<tr>
												<% 	String reginalLymphodRemarks 			=	(String) request.getAttribute("reginalLymphodRemarks");%>
												<td>Regional Lymph Nodal Remarks: </td><td><%=reginalLymphodRemarks.replaceAll("\\s+", " ")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="metastasisTbl" width="100%" style="display:none">
									<tr>
										<td><h3>METASTASIS</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Metastasis</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(metaStasisList!=null && metaStasisList.size()>0){ 
														OrganPatientMetastasisTbl	metaStasisBean	=	null;	
														for(int i = 0; i < metaStasisList.size(); i++){ 					    	  
															metaStasisBean	=	(OrganPatientMetastasisTbl)metaStasisList.get(i);		%>
															<tr>
															<%	if(metaStasisBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(metaStasisBean.getMetastasis()!=null){%>
																	<td><center><%=metaStasisBean.getMetastasis().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("metaStasisRemarks")!=null){%>
											<tr>
												<td>Metasis Remarks: </td><td><%=request.getAttribute("metaStasisRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								
								<table>
								<%if(request.getAttribute("patMensTbl")!=null){%>
										<%OrganPatientMensturalStatusTbl patMensTbll	=	(OrganPatientMensturalStatusTbl)request.getAttribute("patMensTbl");%>
										<tr>
										<%if(request.getAttribute("patMensTbl")!=null){%>
											<td><h3>Menstrual Status:</h3></td>
											<td><h3><%=patMensTbll.getStatus()%></h3></td>
										<%}%>
										</tr>
										<tr>
										<%if(patMensTbll.getMensremarks()!=null && !patMensTbll.getMensremarks().equals("")){%>
											<td><h3>Remarks:</h3></td>
											<td><h3><%=patMensTbll.getMensremarks().replaceAll("\\s+", " ")%></h3></td>
										<%}else{%>
											<td></td>
										<%}%>
										</tr>
								<%}	%>
								</table>
								<table id="leftBreastLumpTbl" width="100%" style="display:none">
									<tr>
										<td><h3>LEFT BREAST</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Size</font></th>
														<th><font size="2">Quadrant</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Skin</font></th>
														<th><font size="2">Nipple Areolar Complex</font></th>
														<th><font size="2">Remarks</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(leftBreastLumpTblList!=null && leftBreastLumpTblList.size()>0){ 
														OrganPatientLeftBreastLumpTbl	leftBreastLumpBean	=	null;	
														for(int i = 0; i < leftBreastLumpTblList.size(); i++){ 					    	  
															leftBreastLumpBean	=	(OrganPatientLeftBreastLumpTbl)leftBreastLumpTblList.get(i);		%>
															<tr>
															<%	if(leftBreastLumpBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpSize()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpQuadrant()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpQuadrant()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpConsistency()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpMobility()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpSkin()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpSkin()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpNippleAreolarComplex()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpNippleAreolarComplex()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(leftBreastLumpBean.getLumpRemarks()!=null){%>
																	<td><center><%=leftBreastLumpBean.getLumpRemarks().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="leftBreastNippleTbl" width="100%" style="display:none">
									<tr>
										<td><h3>LEFT BREAST NIPPLE</h3></td>
									</tr>
									<tr>
										<td>
											<% if(leftNippleList!=null && leftNippleList.size()>0){ 
												OrganLeftNippleDischargeTbl	leftBreastNippleBean	=	null;	
												for(int i = 0; i < leftNippleList.size(); i++){ 					    	  
													leftBreastNippleBean	=	(OrganLeftNippleDischargeTbl)leftNippleList.get(i);		%>
											<table width="100%">
													<tr>
														<td><h3>NIPPLE DISCHARGE</h3></td>
													</tr>
													<tr>
														<td>
															<table class="test" width="100%">
																<tr>
																<%	if( leftBreastNippleBean.getSerous()!=null  &&  leftBreastNippleBean.getSerous()==1){%>
																		<td><center>serous</center></td>
																<%	}else{%>
																		<td></td>
																<%	}if( leftBreastNippleBean.getGrumous()!=null  &&  leftBreastNippleBean.getGrumous()==1){%>
																		<td><center>grumous</center></td>
																<%	}else{%>
																		<td></td>
																<%	}if( leftBreastNippleBean.getBloodStained()!=null  &&  leftBreastNippleBean.getBloodStained()==1){%>
																		<td><center>bloodStained</center></td>
																<%	}else{%>
																		<td></td>
																<%	}if( leftBreastNippleBean.getSingle()!=null  &&  leftBreastNippleBean.getSingle()==1 && leftBreastNippleBean.getSingleRemarks()!=null ){%>
																		<td><center>single:<%=leftBreastNippleBean.getSingleRemarks()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}if( leftBreastNippleBean.getMultiple()!=null  &&  leftBreastNippleBean.getMultiple()==1){%>
																		<td><center>multiple:<%=leftBreastNippleBean.getMultipleRemarks()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>
																</tr>
															</table>
														</td>
													</tr>
											</table>
											<% 	}
											}%>
										</td>
									</tr>
								</table>
								<table width="100%">
								<%if(request.getAttribute("patLeftbreastTbl")!=null){%>
										<%OrganPatientLeftBreastTbl patLeftbreastTbl	=	(OrganPatientLeftBreastTbl)request.getAttribute("patLeftbreastTbl");%>
										<tr>
										<%if(patLeftbreastTbl.getCyclical()!=null && patLeftbreastTbl.getCyclical()==0 ){%>
											<td><h3>Left Breast Pain: Cyclical</h3></td>
										<%}if(patLeftbreastTbl.getCyclical()!=null && patLeftbreastTbl.getCyclical()==1){%>
											<td><h3>Left Breast Pain: Non Cyclical</h3></td>
										<%}%>
										</tr>
									<%}%>
									</table>
									<table class="test" width="100%">
										<%if(request.getAttribute("patLeftbreastTbl")!=null){
											OrganPatientLeftBreastTbl patLeftbreastTbl	=	(OrganPatientLeftBreastTbl)request.getAttribute("patLeftbreastTbl");
											if(patLeftbreastTbl.getCyclical()!=null && patLeftbreastTbl.getCyclical()==1){
											if( patLeftbreastTbl.getNcDuration()!=null  &&  !patLeftbreastTbl.getNcDuration().equals("") || patLeftbreastTbl.getNcRemarks()!=null && !patLeftbreastTbl.getNcRemarks().equals("")){%>
												<thead>
													<tr>
														<th><font size="2">DURATION</font></th>
														<th><font size="2">REMARKS </font></th>
													</tr>
												</thead>
												<tbody>
													<tr>
													<%if( patLeftbreastTbl.getNcDuration()!=null  &&  !patLeftbreastTbl.getNcDuration().equals("")){%>
														<%if( patLeftbreastTbl.getNcUom()!=null && !patLeftbreastTbl.getNcUom().equals("")){%>
															<td><center><%=patLeftbreastTbl.getNcDuration().replaceAll("\\s+", " ")%> <%=patLeftbreastTbl.getNcUom().replaceAll("\\s+", " ")%></center></td>
														<%}else{%>
															<td><center><%=patLeftbreastTbl.getNcDuration().replaceAll("\\s+", " ")%></center></td>
														<%}%>
													<%}else{%>
														<td></td>
													<%}if( patLeftbreastTbl.getNcRemarks()!=null && !patLeftbreastTbl.getNcRemarks().equals("")){%>
														<td><center><%=patLeftbreastTbl.getNcRemarks().replaceAll("\\s+", " ")%></center></td>														
													<%}else{%>
														<td></td>
													<%}%>
													</tr>
												</tbody>
										<%	}
										}
										}	%>
									</table>
								<table id="leftBrstRegNodesTbl" width="100%" style="display:none">
									<tr width="100%">
										<td width="100%"><h3>REGIONAL NODES FOR LEFT BREAST</h3></td>
									</tr>
								<% if(leftBrstRegNodesList!=null && leftBrstRegNodesList.size()>0){ 
										OrganPatientLeftBreRegiNodesTbl	leftBrstRegNodesBean	=	null;	
										for(int i = 0; i <leftBrstRegNodesList.size(); i++){ 					    	  
											leftBrstRegNodesBean	=	(OrganPatientLeftBreRegiNodesTbl)leftBrstRegNodesList.get(i);		
											if(leftBrstRegNodesBean.getAxilla()!=null){%>
												<tr>
													<td><h3>Axilla</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th><font size="2">SIZE</font></th>
																	<th><font size="2">MATTED</font></th>
																	<th><font size="2">MOBILE</font></th>
																	<th><font size="2">REMARKS </font></th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(leftBrstRegNodesBean.getAxillaSize()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getAxillaSize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}
																	if(leftBrstRegNodesBean.getAxillaMatted()!=null){
																		if(leftBrstRegNodesBean.getAxillaMatted()==1){%>
																			<td><center>Yes</center></td>
																<%		}else if(leftBrstRegNodesBean.getAxillaMatted()==0){%>
																			<td><center>No</center></td>
																<%		}
																	}else{%>
																		<td><center></center></td>
																<%	}
																	if(leftBrstRegNodesBean.getAxillaMobile()!=null){
																		if(leftBrstRegNodesBean.getAxillaMobile()==1){%>
																			<td><center>Yes</center></td>
																<%		}else if(leftBrstRegNodesBean.getAxillaMobile()==0){%>
																			<td><center>No</center></td>
																<%		}
																	}else{%>
																		<td><center></center></td>
																<%	}
																	if(leftBrstRegNodesBean.getAxillaRemarks()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getAxillaRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%	}
											if(leftBrstRegNodesBean.getSupraClavicular()!=null){%>
												<tr>
													<td><h3>SUPRACLAVICULAR</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th><font size="2">SIZE</font></th>
																	<th><font size="2">REMARKS </font></th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(leftBrstRegNodesBean.getSupraClavicularSize()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getSupraClavicularSize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}
																	if(leftBrstRegNodesBean.getSupraClavicularRemarks()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getSupraClavicularRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%	}
											if(leftBrstRegNodesBean.getCervical()!=null){%>
												<tr>
													<td><h3>CERVICAL</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th><font size="2">SIZE</font></th>
																	<th><font size="2">REMARKS </font></th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(leftBrstRegNodesBean.getCervicalSize()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getCervicalSize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}
																	if(leftBrstRegNodesBean.getCervicalRemarks()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getCervicalRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%	}
											if(leftBrstRegNodesBean.getInternalMammaryRemarks()!=null){%>
												<tr>
													<td><h3>INTERNAL MAMMARY</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th>REMARKS </th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(leftBrstRegNodesBean.getInternalMammaryRemarks()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getInternalMammaryRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
											<%}if(leftBrstRegNodesBean.getOthersRemarks()!=null){%>	
												<tr>
													<td><h3>OTHERS</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th>REMARKS </th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(leftBrstRegNodesBean.getOthersRemarks()!=null){%>
																		<td><center><%=leftBrstRegNodesBean.getOthersRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
													
												</tr>
										<%	}
											
										}
									}%>
								</table>
								<table>
									<%if(request.getAttribute("leftBreastRemarks")!=null){%>
											<tr>
												<td>Left Breast Remarks:</td><td><%=request.getAttribute("leftBreastRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="rightBreastLumpTbl" width="100%" style="display:none">
									<tr>
										<td><h3>RIGHT BREAST</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Size</font></th>
														<th><font size="2">Quadrant</font></th>
														<th><font size="2">Consistency</font></th>
														<th><font size="2">Mobility</font></th>
														<th><font size="2">Skin</font></th>
														<th><font size="2">Nipple Areolar Complex</font></th>
														<th><font size="2">Remarks</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(rightBreastLumpTblList!=null && rightBreastLumpTblList.size()>0){ 
														OrganPatientRightBreastLumpTbl	rightBreastLumpBean	=	null;	
														for(int i = 0; i < rightBreastLumpTblList.size(); i++){ 					    	  
															rightBreastLumpBean	=	(OrganPatientRightBreastLumpTbl)rightBreastLumpTblList.get(i);		%>
															<tr>
															<%	if(rightBreastLumpBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpSize()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpQuadrant()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpQuadrant()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpConsistency()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpConsistency()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpMobility()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpMobility()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpSkin()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpSkin()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpNippleAreolarComplex()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpNippleAreolarComplex()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBreastLumpBean.getLumpRemarks()!=null){%>
																	<td><center><%=rightBreastLumpBean.getLumpRemarks().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="rightBreastNippleTbl" width="100%" style="display:none">
									<tr>
										<td><h3>RIGHT BREAST NIPPLE</h3></td>
									</tr>
									<tr>
										<td>
											<% if(rightNippleList!=null && rightNippleList.size()>0){ 
												OrganRightNippleDischargeTbl	rightBreastNippleBean	=	null;	
												for(int i = 0; i < rightNippleList.size(); i++){ 					    	  
													rightBreastNippleBean	=	(OrganRightNippleDischargeTbl)rightNippleList.get(i);		%>
											<table width="100%">
													<tr>
														<td><h3>NIPPLE DISCHARGE</h3></td>
													</tr>
													<tr>
														<td>
															<table class="test" width="100%">
																<tr>
																	<%	if( rightBreastNippleBean.getSerous()!=null  &&  rightBreastNippleBean.getSerous()==1){%>
																			<td><center>serous</center></td>
																	<%	}else{%>
																			<td></td>
																	<%	}if( rightBreastNippleBean.getGrumous()!=null  &&  rightBreastNippleBean.getGrumous()==1){%>
																			<td><center>grumous</center></td>
																	<%	}else{%>
																			<td></td>
																	<%	}if( rightBreastNippleBean.getBloodStained()!=null  &&  rightBreastNippleBean.getBloodStained()==1){%>
																			<td><center>bloodStained</center></td>
																	<%	}else{%>
																			<td></td>
																	<%	}if( rightBreastNippleBean.getSingle()!=null  &&  rightBreastNippleBean.getSingle()==1 && rightBreastNippleBean.getSingleRemarks()!=null ){%>
																		<td><center>single:<%=rightBreastNippleBean.getSingleRemarks()%></center></td>
																	<%	}else{%>
																			<td></td>
																	<%	}if( rightBreastNippleBean.getMultiple()!=null  &&  rightBreastNippleBean.getMultiple()==1){%>
																			<td><center>multiple:<%=rightBreastNippleBean.getMultipleRemarks()%></center></td>
																	<%	}else{%>
																			<td></td>
																	<%	}%>
																</tr>
															</table>
														</td>
													</tr>
											</table>
											<% 	}
													}%>
										</td>
									</tr>
								</table>
								<table>
								<%if(request.getAttribute("patRightbreastTbl")!=null){
									OrganPatientRightBreastTbl patRightbreastTbl	=	(OrganPatientRightBreastTbl)request.getAttribute("patRightbreastTbl");
									if(patRightbreastTbl.getCyclical()!=null && patRightbreastTbl.getCyclical()==0 ){%>
										<td><h3>Right Breast Pain: Cyclical</h3></td>
									<%}if(patRightbreastTbl.getCyclical()!=null && patRightbreastTbl.getCyclical()==1){%>
										<td><h3>Right Breast Pain: Non Cyclical</h3></td>
									<%}%>
							<%	}%>
								</table>
								<table class="test" width="100%">
									<%if(request.getAttribute("patRightbreastTbl")!=null){%>
										<%OrganPatientRightBreastTbl patRightbreastTbl	=	(OrganPatientRightBreastTbl)request.getAttribute("patRightbreastTbl");
										if(patRightbreastTbl.getCyclical()!=null && patRightbreastTbl.getCyclical()==1){
											if( patRightbreastTbl.getNcDuration()!=null  &&  !patRightbreastTbl.getNcDuration().equals("") ||  patRightbreastTbl.getNcRemarks()!=null && !patRightbreastTbl.getNcRemarks().equals("")){%>
											<thead>
												<tr>
													<th><font size="2">DURATION</font></th>
													<th><font size="2">REMARKS </font></th>
												</tr>
											</thead>
											<tbody>
												<tr>
												<%	if( patRightbreastTbl.getNcDuration()!=null  &&  !patRightbreastTbl.getNcDuration().equals("")){%>
													<%if( patRightbreastTbl.getNcUom()!=null && !patRightbreastTbl.getNcUom().equals("")){%>
														<td><center><%=patRightbreastTbl.getNcDuration().replaceAll("\\s+", " ")%> <%=patRightbreastTbl.getNcUom().replaceAll("\\s+", " ")%></center></td>
													<%}else{%>
														<td><center><%=patRightbreastTbl.getNcDuration().replaceAll("\\s+", " ")%></center></td>
													<%}%>
												<%}else{%>
													<td></td>
												<%}if( patRightbreastTbl.getNcRemarks()!=null && !patRightbreastTbl.getNcRemarks().equals("")){%>
													<td><center><%=patRightbreastTbl.getNcRemarks().replaceAll("\\s+", " ")%></center></td>														
												<%}else{%>
													<td></td>
												<%}%>
												</tr>
											</tbody>
									<%		}
									      }
										}	%>
								</table>
								<table id="rightBrstRegNodesTbl" width="100%" style="display:none">
									<tr>
										<td><h3>REGIONAL NODES FOR RIGHT BREAST</h3></td>
									</tr>
								<% if(rightBrstRegNodesList!=null && rightBrstRegNodesList.size()>0){ 
										OrganPatientRightBreRegiNodesTbl	rightBrstRegNodesBean	=	null;	
										for(int i = 0; i <rightBrstRegNodesList.size(); i++){ 					    	  
											rightBrstRegNodesBean	=	(OrganPatientRightBreRegiNodesTbl)rightBrstRegNodesList.get(i);		
											if(rightBrstRegNodesBean.getAxilla()!=null){%>
											<tr>
												<td><h3>Axilla</h3></td>
											</tr>
											<tr>
												<td>
													<table class="test" width="100%">
														<thead>
															<tr>
																<th><font size="2">SIZE</font></th>
																<th><font size="2">MATTED</font></th>
																<th><font size="2">MOBILE</font></th>
																<th><font size="2">REMARKS </font></th>
															</tr>
														</thead>
														<tbody>
															<tr>
															<%	if(rightBrstRegNodesBean.getAxillaSize()!=null){%>
																	<td><center><%=rightBrstRegNodesBean.getAxillaSize()%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(rightBrstRegNodesBean.getAxillaMatted()!=null){
																	if(rightBrstRegNodesBean.getAxillaMatted()==1){%>
																		<td><center>Yes</center></td>
															<%		}else if(rightBrstRegNodesBean.getAxillaMatted()==0){%>
																		<td><center>No</center></td>
															<%		}
																}else{%>
																	<td><center></center></td>
															<%	}
																if(rightBrstRegNodesBean.getAxillaMobile()!=null){
																	if(rightBrstRegNodesBean.getAxillaMobile()==1){%>
																		<td><center>Yes</center></td>
															<%		}else if(rightBrstRegNodesBean.getAxillaMobile()==0){%>
																		<td><center>No</center></td>
															<%		}
																}else{%>
																	<td><center></center></td>
															<%	}
																if(rightBrstRegNodesBean.getAxillaRemarks()!=null){%>
																	<td><center><%=rightBrstRegNodesBean.getAxillaRemarks().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
														</tbody>
													</table>
												</td>
											</tr>
										<%	}if(rightBrstRegNodesBean.getSupraClavicular()!=null){%>
												<tr>
													<td><h3>SUPRACLAVICULAR</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th><font size="2">SIZE</font></th>
																	<th><font size="2">REMARKS </font></th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(rightBrstRegNodesBean.getSupraClavicularSize()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getSupraClavicularSize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}
																	if(rightBrstRegNodesBean.getSupraClavicularRemarks()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getSupraClavicularRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%  }if(rightBrstRegNodesBean.getCervical()!=null){ %>
												<tr>
													<td><h3>CERVICAL</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th><font size="2">SIZE</font></th>
																	<th><font size="2">REMARKS </font></th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(rightBrstRegNodesBean.getCervicalSize()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getCervicalSize()%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}
																	if(rightBrstRegNodesBean.getCervicalRemarks()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getCervicalRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%  }if(rightBrstRegNodesBean.getInternalMammaryRemarks()!=null){ %>
												<tr>
													<td><h3>INTERNAL MAMMARY</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th>REMARKS </th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(rightBrstRegNodesBean.getInternalMammaryRemarks()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getInternalMammaryRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
												</tr>
										<%  }if(rightBrstRegNodesBean.getOthers()!=null){%>
												</tr><tr>
													<td><h3>OTHERS</h3></td>
												</tr>
												<tr>
													<td>
														<table class="test" width="100%">
															<thead>
																<tr>
																	<th>REMARKS </th>
																</tr>
															</thead>
															<tbody>
																<tr>
																<%	if(rightBrstRegNodesBean.getOthersRemarks()!=null){%>
																		<td><center><%=rightBrstRegNodesBean.getOthersRemarks().replaceAll("\\s+", " ")%></center></td>
																<%	}else{%>
																		<td></td>
																<%	}%>								
																</tr>
															</tbody>
														</table>
													</td>
													
												</tr>
												
										<%  }%>
									<%	}
									}%>
								</table>
								<table>
									<%if(request.getAttribute("rightBreastRemarks")!=null){%>
											<tr>
												<td>Right Breast Remarks: </td><td><%=request.getAttribute("rightBreastRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="systemicExaTbl" width="100%" style="display:none">
									<tr>
										<td><h3>SYSTEMIC EXAMINATION</h3></td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Cardio Vascular System</font></th>
														<th><font size="2">Respiratory System</font></th>
														<th><font size="2">Central Nervous System</font></th>
														<th><font size="2">Abdominal Examination</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(systemicExaList!=null && systemicExaList.size()>0){ 
														OrganPatientSystemicExaminationTbl	systemicExaBean	=	null;	
														for(int i = 0; i < systemicExaList.size(); i++){ 					    	  
															systemicExaBean	=	(OrganPatientSystemicExaminationTbl)systemicExaList.get(i);		%>
															<tr>
															<%	if(systemicExaBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(systemicExaBean.getCardioVascularSystem()!=null){%>
																	<td><center><%=systemicExaBean.getCardioVascularSystem().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(systemicExaBean.getRespiratorySystem()!=null){%>
																	<td><center><%=systemicExaBean.getRespiratorySystem().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(systemicExaBean.getCentralNervousSystem()!=null){%>
																	<td><center><%=systemicExaBean.getCentralNervousSystem().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}if(systemicExaBean.getAbdominalExamination()!=null){%>
																	<td><center><%=systemicExaBean.getAbdominalExamination().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  
													%>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
									<%if(request.getAttribute("systemicExaRemarks")!=null){%>
											<tr>
												<td>Systemic Examination Remarks: </td><td><%=request.getAttribute("systemicExaRemarks")%></td>
											</tr>
									<%	}%>
								</table>
								<table id="differentialDiagnosisTbl" width="100%" style="display:none">
									<tr>
										<td style="font-size: 14px;">Differential Diagnosis:</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th><font size="2">S.No</font></th>
														<th><font size="2">Diagnosis</font></th>
														<th><font size="2">Laterality</font></th>
													</tr>
												</thead>
												<tbody>
													<% if(DiffDiagnosisList!=null && DiffDiagnosisList.size()>0){ 
														OrganDifferntialDiagnosisTbl	preDBean	=	null;	
														for(int i = 0; i < DiffDiagnosisList.size(); i++){ 					    	  
															preDBean	=	(OrganDifferntialDiagnosisTbl)DiffDiagnosisList.get(i);		%>
															<tr>
															<%	if(preDBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(preDBean.getDignosis()!=null){%>
																	<td><center><%=preDBean.getDignosis().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
															if(preDBean.getLaterality()!=null){%>
																	<td><center><%=preDBean.getLaterality().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table>
								<%if(request.getAttribute("patFinDiagTbl")!=null){%>
										<%PatientFinalDignosisTbl patFinDiagTbll	=	(PatientFinalDignosisTbl)request.getAttribute("patFinDiagTbl");%>
										<tr>
										<%if(request.getAttribute("patFinDiagTbl")!=null){%>
											<td><h3>Diagnosis:</h3></td>
											<td><h3><%=patFinDiagTbll.getDiagnosisIcdCodesTbl().getMajordescription()%> - <%=patFinDiagTbll.getDiagnosisIcdCodesTbl().getMinordescription()%></h3></td>
										<%}%>
										</tr>
										<tr>
										<%if(request.getAttribute("patFinDiagTbl")!=null){%>
											<td><h3>ICD CODES:</h3></td>
											<td><h3><%=patFinDiagTbll.getDiagnosisIcdCodesTbl().getMinorcode()%></h3></td>
										<%}%>
										</tr>
										<tr>
										<%if(patFinDiagTbll.getTnmstage()!=null && !patFinDiagTbll.getTnmstage().equals("")){%>
											<td><h3>TNM Stage:</h3></td>
											<td><h3><%=patFinDiagTbll.getTnmstage()%></h3></td>
										<%}else{%>
											<td></td>
										<%}%>
										</tr>
								<%}	%>
								</table>
								<table>
									<tr>
										<%if(patInitialBean.getPlanOfCare()!=null){%>
												<td style="font-size: 14px;" width="16%" align="left"><h3>Plan Of Care : <%=patInitialBean.getPlanOfCare()%><h3></td>
										<%}else{%>
												<td width="16%"></td>
										<%}%>
									</tr>
								</table>
								<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
									<input type="hidden" id="epdId" name="epdId"/>
								</table>
							</td>
						</tr>
					</tbody>
					<tfoot>
						<tr>
							<td width="100%" colspan="3" align="right">
							
							<div style="font-size: 15px;">
							<p align="right"><img id="doctorSignature" width="104" height="40"></p>
							<p align="right"><b><%=name%></b></p>
							</div>
						</td>
						</tr>
						<tr>
						<td align="right"><input type="button" id="print" name="print" value="Print" /></td>
						</tr>
					</tfoot>
				</table>
			</form>			
		</div>
	</div>
</body>
</html>