<%@page import="java.util.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Collection"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.bean.PatientScreeningTbl"%>
<%@page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.PatientMedicalBackgroundTbl"%>
<%@page import="com.cgsl.neura.bean.PatientVitalsTbl"%>
<%@page import="com.cgsl.neura.bean.PatientFamilyHistoryTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientScreeningTbl" scope="page" />
<jsp:useBean id="mbean" class="com.cgsl.neura.bean.PatientMedicalBackgroundTbl" scope="page" />
<jsp:useBean id="vital" class="com.cgsl.neura.bean.PatientVitalsTbl" scope="page" />
	<head>
		<title>..:: Neura - Patient Screening ::..</title>
		<style>
			#translated{
				color:#6A5ACD;
			}
			#rendered{
				color:#6A5ACD;
			}
			#digitalImg{
				color:#6A5ACD;
			}
		</style>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
			function PopupClinicalCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	"http://form.this-tel.com/Document/GetPDFRendered/?transactionID="+pageURL
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	"http://form.this-tel.com/Document/GetPDFTranslated/?transactionID="+pageURL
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
				   <h3>Patient Screening</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="addnurseadmissioncheck.do" method="post">
					<table width="100%" border="0">
					<%	String ethinic 		= "";
						String riskFor 		= "";
						String patientid 	= "";
						String episodeid 	= "";
						String previousScreening = "";
						String riskLevel  	= "";
						String counselling	=	"";
						String investigationDone = "";
						String prevInvestigationDone="";
						String followUpdate	=	"";
						if(request.getAttribute("patientScreeningBean")!=null){
							bean =(PatientScreeningTbl)request.getAttribute("patientScreeningBean");
							if(bean!=null){
								if(bean.getPatientDetailsTbl() != null) { 
									patientid	=	bean.getPatientDetailsTbl().getPatientId();
								}
								if(bean.getEpisodeDetailsTbl()!= null) { 
									episodeid	=	bean.getEpisodeDetailsTbl().getEpisodeId();
								}
								if(bean.getRisk()!=null && !bean.getRisk().equals("")){
										riskLevel	=	bean.getRisk();
								}
								if(bean.getRiskFor()!=null){ 
									riskFor	=	bean.getRiskFor();
								}
								if(bean.getEthnicScreening()!=null){ 
									ethinic	=	bean.getEthnicScreening();
								}
								if(bean.getIsPrevScreening()!=null) {	
									if(bean.getIsPrevScreening()==1) {	
										previousScreening	=	"Yes";
									}else if(bean.getIsPrevScreening()==0){
										previousScreening	=	"No";
									}
								}
								if(bean.getCounsellingNeed()!=null) {
									if(bean.getCounsellingNeed()==1) { 
										counselling	=	"Yes";
									} else if(bean.getCounsellingNeed()==0) {	
										counselling	=	"No";
									}
								}
								if(bean.getIsPrevInvestigationDone()!=null){	
									if(bean.getIsPrevInvestigationDone()==1) {
										investigationDone	=	"Yes";
									} else if(bean.getIsPrevInvestigationDone()==0) {
										investigationDone	=	"No";
									}
								}
								if(bean.getPreInvestigationDone()!=null){	
									prevInvestigationDone=bean.getPreInvestigationDone();
								}
								if(bean.getReviewDate()!=null) {
									SimpleDateFormat sdf 	=	new SimpleDateFormat("dd/MM/yyyy");
									followUpdate	=	sdf.format(bean.getReviewDate());
								} 
							}
						}
					%>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>GENERAL INFORMATION</legend></fieldset></td>
						</tr>
						<tr>
							<td width="30%" align="right">REGISTRATION NO : </td>
							
							<td colspan="3"><%=patientid%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								<%	if(bean.getTransactionId()!=null){%>
									<a id="rendered" href="javascript:PopupClinicalCenter('<%=bean.getTransactionId()%>','111',835,650,'search'); ">Rendered Soft Copy</a>&nbsp;
									<a id="translated" href="javascript:PopupCenter('<%=bean.getTransactionId()%>','111',835,650,'search'); ">Translated Soft Copy</a>&nbsp;
									<a href="#" id="digitalImg">Image</a>
									<input type="hidden"  name="transId" id="transId" value="<%=bean.getTransactionId()%>"/>
								<%	}%>
							</td>
						</tr>
						<tr>
							<td  width="30%" align="right">EPISODE ID : </td>
							<td colspan="3"><%=episodeid%></td>
						</tr> 						
						<tr>
							<td  width="30%" align="right">ANY PREVIOUS SCREENING DONE BEFORE : </td>
							<td  colspan="3"><%=previousScreening%></td>
							
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>PERSONAL HISTORY</legend></fieldset></td>
						</tr>
						<%  if(request.getAttribute("patientScreeningBean")!= null){
								ArrayList listP =(ArrayList)request.getAttribute("personalHistoryList");
								Iterator it = listP.iterator();
								while(it.hasNext()){
									String personalHistory = " ";
									PatientPersonalHistoryTbl ph	=	(PatientPersonalHistoryTbl)it.next();
									if(ph.getDescription()!=null){
										personalHistory					=	ph.getDescription();
									}else{
										personalHistory					=	"Yes";
									}%>
									<tr>
										<td align="right"><%=ph.getMasterPersonalHistoryTbl().getPersonalHistoryDesc()%> :</td>
										<td align="left" colspan="3"><%=personalHistory%></td>
									</tr>
						<%      }
							}
							String breastProb 	= "";
							String mamogram 	= "";
							String smear 		= "";
							String habit 		= "";
							String cough 		= "";
							String coutus		= "";
							
							if(request.getAttribute("medicalLBean")!=null){
								mbean =(PatientMedicalBackgroundTbl)request.getAttribute("medicalLBean");
								if(mbean!=null){
									if(mbean.getHasBreastProblem()!=null) {
										if(mbean.getHasBreastProblem()==1) { 
											breastProb	=	"Yes";
										} else if(mbean.getHasBreastProblem()==0){
											breastProb	=	"No";
										}
									}
									if(mbean.getMammogramDone()!=null) {
										if(mbean.getMammogramDone()==1) {
											mamogram	=	"Yes";
										} else if(mbean.getMammogramDone()==0){
											mamogram	=	"No";
										}
									}
									if(mbean.getHadPapsSmear()!=null) {
										if(mbean.getHadPapsSmear()==1) {
											smear	=	"Yes";
										} else if(mbean.getHadPapsSmear()==0){
											smear	=	"No";
										}
									}
									if(mbean.getIrregularBowelHabit()!=null) {	
										if(mbean.getIrregularBowelHabit()==1) {
											habit	=	"Yes";
										} else if(mbean.getIrregularBowelHabit()==0){
											habit	=	"No";
										}
									}
									if(mbean.getChronicCough()!=null) {	
										if(mbean.getChronicCough()==1) {
											cough	=	"Yes";
										} else if(mbean.getChronicCough()==0){
											cough	=	"No";
										}
									}
									if(mbean.getAgeOfFirstCoitus() != null) { 
										coutus	=	mbean.getAgeOfFirstCoitus().toString();
								    }     
								}	
							}
						%>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>MEDICAL BACKGROUND</legend></fieldset></td>
						</tr>
						<tr>
							<td  width="30%" align="right">ANY BREAST PROBLEM : </td>
							<td colspan="3"><%=breastProb%></td>
						</tr>
						<tr>
							
							<td width="30%" align="right">DID YOU EVER HAD MAMMOGRAM : </td>
							<td colspan="3"><%=mamogram%></td>
						</tr>
						<tr>
							<td width="30%" align="right">HAVE YOU EVER HAD PAP'S SMEAR : </td>
							<td colspan="3"><%=smear%></td>
						</tr>
						<tr>   
							<td width="30%" align="right">ANY IRREGULAR BOWEL HABIT : </td>
							<td colspan="3"><%=habit%></td>
						</tr>   
						<tr>
							<td width="30%" align="right">ANY CHRONIC COUGH : </td>
							<td colspan="3"><%=cough%></td>
						</tr>
						<tr>
							<td width="30%" align="right">AGE OF 1 COITUS : </td>
							<td colspan="3"><%=coutus%></td>
						</tr>
						<tr>
							<td colspan="4" align="left"><fieldset class="step"><legend>ETHNIC BACKGROUND : </legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="4"  align="left">&nbsp;&nbsp;&nbsp;<%=ethinic%></td>
						</tr>
					<%	
						String pulse	=	"";
						String bp		=	"";
						String bpd		=	"";
						String rr		=	"";
						String hrate	=	"";
						String temp		=	"";
						
						if(request.getAttribute("vitalsBean")!=null){
							vital =(PatientVitalsTbl)request.getAttribute("vitalsBean");
							if(vital!=null){
								 if(vital.getPulseRate()!=null) {
									pulse	=	vital.getPulseRate().toString();
								} if(vital.getBpSbp()!=null) {
									bp		=	vital.getBpSbp().toString();
								} if(vital.getBpDbp()!=null) {
									bpd		=	vital.getBpDbp().toString();
								}if(vital.getRespiratoryRate()!=null) { 
									rr		=	vital.getRespiratoryRate().toString();
								} if(vital.getHeartRate()!=null) { 
									hrate	=	vital.getHeartRate().toString();
								} if(vital.getTemperature() != null) {
									temp	=	vital.getTemperature().toString();
							    }     
							}	
						}
						%>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>VITAL DETAILS</legend></fieldset></td>
						</tr>
						<tr>
							<td width="30%" align="right" >PULSE : </td>
							<td colspan="3"><%=pulse%></td>
						</tr>
						<tr>
							<td width="30%" align="right">B. P : </td>
							<td colspan="3"><%=bp%>/<%=bpd%></td>
						</tr>
						<tr>
							<td width="30%" align="right">R. R : </td>
							<td colspan="3"><%=rr%></td >
						</tr>
						<tr>
							<td width="30%" align="right">HEART RATE : </td>
							<td colspan="3"><%=hrate%></td>
						</tr>
						<tr>
							<td width="30%" align="right">TEMPERATURE : </td>
							<td colspan="3"><%=temp%></td>
						</tr>
						<tr align="center">
							<td  colspan="3"align="left"><fieldset class="step"><legend>FAMILY HISTORY</legend></fieldset></td>
							<td colspan="1" align="left"><fieldset class="step"><legend>RELATIONSHIP</legend></fieldset></td>
						</tr>
						<%  if(request.getAttribute("familyHistoryList")!= null){
								Collection listPf =(Collection)request.getAttribute("familyHistoryList");
								Iterator it = listPf.iterator();
								while(it.hasNext()){
									String shortdesc = " ";
									String longdesc = " ";
									String rHistory = " ";
									PatientFamilyHistoryTbl pf	=	(PatientFamilyHistoryTbl)it.next();
									if(pf.getRelation()!=null){
										rHistory					=	pf.getRelation();
									}
						%>
									<tr>
										<td align="right" style="padding-right:20px;"><%=pf.getMasterIcdCodesTbl().getIcdCodeShortDesc()%></td>
										<td align="left" colspan="2"><%=pf.getMasterIcdCodesTbl().getIcdCodeLongDesc()%></td>
										<td align="left" ><%=rHistory%></td>
									</tr>
						<%      }
							}
						%>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>INVESTIGATION DETAILS</legend></fieldset></td>
						</tr>
						<tr align="center">
							<td width="30%" align="right">ANY PREVIOUS INVESTIGATION DONE BEFORE : </td>
							<td colspan="3" align="left"><%=investigationDone%></td>
						</tr>
						<tr align="center">
							<td width="30%" align="right">INVESTIGATION DONE : </td>
							<td colspan="3" align="left"><%=prevInvestigationDone%></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>RISK DETAILS</legend></fieldset></td>
						</tr>
						<tr align="center">
							<td width="30%" align="right">RISK LEVEL : </td>
							<td colspan="3" align="left"><%=riskLevel%></td>
						</tr>
						<tr align="center">
							<td  width="30%" align="right">RISK FOR : </td>
							<td colspan="3" align="left"><%=riskFor%></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>INVESTIGATIONS ADVICED</legend></fieldset></td>
						</tr>
						<tr align="center">
							<%	String investigationAdvised="";
								if(request.getAttribute("serviceList")!=null){
								ArrayList serviceList=(ArrayList)request.getAttribute("serviceList");
								Iterator sit=serviceList.iterator();
								while(sit.hasNext()){
									EpisodeServiceRenderedTbl epd=(EpisodeServiceRenderedTbl)sit.next();
									if(investigationAdvised.equals("")){
										investigationAdvised=epd.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc();
									}else{
										investigationAdvised=investigationAdvised+","+epd.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc();;
									}
								}
							}%>
							<td  width="30%" align="right">INVESTIGATIONS ADVICED : </td>
							<td colspan="3" align="left"><%=investigationAdvised%></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>FOLLOW UP</legend></fieldset></td>
						</tr>
						<tr align="center">
							<td width="30%" align="right">COUNSELLING NEEDED : </td>
							<td colspan="3" align="left"><%=counselling%></td>
						</tr>
						<tr align="center">
							<td width="30%" align="right">FOLLOW UP DATE : </td>
							<td colspan="3" align="left"><%=followUpdate%></td>
						</tr>
					</table>
				</form>
			</div>
		</div>
		<div id="basic-image-content" class="basic-image-content"></div>
	</body>