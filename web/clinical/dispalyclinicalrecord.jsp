<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="com.cgsl.neura.bean.ClinicalRecordInputVO" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientSurgicalHistoryTbl" %>  
<%@ page import="com.cgsl.neura.bean.PatientFamilyHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientCheifComplaintsTbl" %>   
<%@ page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl" %>  
<%@ page import="com.cgsl.neura.bean.PatientOccupationalHistoryTbl" %>    
<%@ page import="com.cgsl.neura.bean.PatientMenstrualHistoryTbl" %>      
<%@ page import="com.cgsl.neura.bean.PatientObstetricHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientChildBirthDetailsTbl" %>  
<%@ page import="com.cgsl.neura.bean.PatientGeneralExaminationTbl" %>   
<%@ page import="com.cgsl.neura.bean.PatientReviewOfSystemsTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientDiagnosisTbl" %>   
<%@ page import="com.cgsl.neura.bean.NurseIpInstructionTbl" %> 
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientPrescribeDrugsTbl" %> 
<%@ page import="com.cgsl.neura.bean.PatientClinicalImagesTbl" %> 
<%@ page import="java.text.SimpleDateFormat" %> 
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<head>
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
<LINK href="css/tab.webfx.css " type=text/css rel=stylesheet>
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
</head>
<script>
	function set(target){
		document.patientHistory.dispatch.value=target;
	}
	$(document).ready(function(){
		document.getElementById('tab1').click();
	});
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
	function PopupCenterImage(pageURL, title,w,h,criteria) {
		var pageURL				=	"saveclinicalrecord.do?dispatch=getImageAttachment&transactionID="+pageURL
		var left 				= 	(screen.width/2)-(w/2)+85;
		var top 				= 	(screen.height/2)-(h/2)-32;
		var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
		targetWin.focus();
	}

	function getPat(){
		var patid= document.getElementById("patientID").value;
		var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+patid;
		MM_openBrWindow(url,'123','scrollbars=yes,width=1030,height=650')
	}
	function MM_openBrWindow(theURL,winName,features) {
		targetWin = window.open(theURL,winName,features);
		targetWin.focus();
	}
	
	function printpopup(patID,epiID,esrId) {
		var url='labPrintResultForCR.jsp?patientID='+patID+'&episodeID='+epiID+'&esrId='+esrId;
		targetWin = window.open(url,'123',"height=500, width=700");
		targetWin.focus();
	}
	
	function openResult(patID,epiID,esrId){
		var url		=	'radiologyPrintResultForCR.jsp?patientID='+patID+'&episodeID='+epiID+'&esrId='+esrId;
		targetWin = window.open(url,'983','height=500, width=700');
		targetWin.focus();
	}
			
</script>
<body>
<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Clinical Record</h3>    
				</div> 
  <FORM name="patientHistory"  action="saveclinicalrecord.do" method="post">
  <div class="webfx-main-body">
<!-- end WebFX Layout Includes -->
<!-- begin tab pane -->
<div class="tab-pane" id="article-tab">
<script type="text/javascript">
tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
</script>
<!--     BEGIN OF PATIENT HISTORY        -->
<div class="tab-page" id="usage-page">
<h2 id="tab1" class="tab">Patient History</h2>
<script type="text/javascript">
tabPane.addTabPage( document.getElementById( "usage-page" ) );
</script>
</head>
<%	ClinicalRecordInputVO inputvo = new ClinicalRecordInputVO();
	if(request.getAttribute("CRInputVO")!=null){
		inputvo = (ClinicalRecordInputVO)request.getAttribute("CRInputVO");
	}
	PatientClinicalRecordTbl hvo = inputvo.getPcr();%>
<table width="100%" border="0">
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
		<tr >
			<td width=20% align="right">Patient ID <span class="mandatory">*</span></td>
			<td width=80%>
            <input type="text" maxlength="10" name="patientID" id="patientID" value="<%=hvo.getPatientDetailsTbl().getPatientId()%>"/>
            &nbsp; <input type="button"  value="..." /> 
				<%	if(hvo.getTransactionId()!=null){%>
					<a id="rendered" href="javascript:PopupClinicalCenter('<%=hvo.getTransactionId()%>','111',835,650,'search'); ">Rendered Soft Copy</a>
					<a id="translated" href="javascript:PopupCenter('<%=hvo.getTransactionId()%>','111',835,650,'search'); ">Translated Soft Copy</a>
					<a href="#" id="digitalImg">Image</a>
					<input type="hidden"  name="transId" id="transId" value="<%=hvo.getTransactionId()%>"/>
				<%	}%></td>
		</tr>
		<tr >
			<td  width=20% align="right">Episode ID <span class="mandatory">*</span></td>
	    <td><input type="text" maxlength="10" name="episodeID" id="episodeID" value="<%=hvo.getEpisodeDetailsTbl().getEpisodeId()%>" /> &nbsp;</td>
	  </tr>
        </tbody>
        </table>     </td>
</tr>
<%	if(hvo.getIsChiefComplaints()!=null && hvo.getIsChiefComplaints()==1  ){	%>
<tr ><td colspan="2"><fieldset class="step"><legend>Chief Complaints</legend></fieldset></td></tr>
<tr>
  <td><table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th1>Chief Complaints</th>
        <th id=th2>History</th>
        <th id=th3>Description</th>
        <th id=th4>Start Date</th>
        <th id=th5>Start Time</th>
        <th id=th4>End Date</th>
        <th id=th5>End Time</th>        
      </tr>
    </thead>
    <tbody>
    <%  try{ 
       		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
             ArrayList list= inputvo.getChiefComList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
	                  PatientCheifComplaintsTbl addVO = (PatientCheifComplaintsTbl)it.next();
                 String chiefcom =  util.getCcNameFromCcId(addVO.getMasterCheifComplaintsTbl().getChiefComplaintId());
                 String  hchiefcom ="";
                  if(addVO.getMasterHistoryChiefComplaintsTbl()!=null){
				 	hchiefcom = util.getHccNameFromHccId(addVO.getMasterHistoryChiefComplaintsTbl().getHistoryChiefComplaintId());
				 }
				 String desc ="";
				 if(addVO.getDescription()!=null){
				 	desc =addVO.getDescription();
				 }
				   String sdate="";
				 	if(addVO.getStartDate()!=null){
				 	 sdate=util.convertDateFormat(addVO.getStartDate());
				 	}
				 	String edate ="";
				 	if(addVO.getEndDate()!=null){
				 	 edate=util.convertDateFormat(addVO.getEndDate());
				 	}
				 	String stime ="";
				 	if(addVO.getStartTime()!=null){
				 		stime =sdf.format(addVO.getStartTime());
				 	}
				 	String etime ="";
				 	if(addVO.getEndTime()!=null){
				 	  etime =sdf.format(addVO.getEndTime());
				 	}      %>
	    </tbody>	   
	    <tr>
	      <td><%=chiefcom%></td>
	      <td><%=hchiefcom%></td>
	      <td><%=desc%></td>
	      <td><%=sdate%></td>
	      <td><%=stime%></td>
	      <td><%=edate%></td>
	      <td><%=etime%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}	  %>
  </table></td>
</tr> 
<% 	}	
	if(hvo.getIsPastMedicalSurgicalHistory()!=null && hvo.getIsPastMedicalSurgicalHistory()==1){	%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr > <td colspan="2"><fieldset class="step"><legend>Past Medical / Surgical History</legend></fieldset></td>	</tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Medical History</th>
        <th id=th3>Description</th>
        <th id=th4>Start Date</th>
        <th id=th5>Start Time</th>
        <th id=th4>End Date</th>
        <th id=th5>End Time</th>        
      </tr>
    </thead>
    <tbody>
      <%   try{ 
       		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
             ArrayList list= inputvo.getMedicalHistoryList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientSurgicalHistoryTbl addVO = (PatientSurgicalHistoryTbl)it.next();
					String mhID = util.getMedicalDescFromId(addVO.getMasterPastMedicalSurgicalHistoryTbl().getPastMedicalSurgicalHistoryId()); 
      				String desc ="";
					 if(addVO.getDescription()!=null){
					 	desc =addVO.getDescription();
					 }
				   String sdate="";
				 	if(addVO.getStartDate()!=null){
				 		 sdate=util.convertDateFormat(addVO.getStartDate());
				 	}
				 	String edate ="";
				 	if(addVO.getEndDate()!=null){
				 	 edate=util.convertDateFormat(addVO.getEndDate());
				 	}
				 	String stime ="";
				 	if(addVO.getStartTime()!=null){
				 		stime =sdf.format(addVO.getStartTime());
				 	}
				 	String etime ="";
				 	if(addVO.getEndTime()!=null){
				 	etime =sdf.format(addVO.getEndTime());
				 	}     %>
	    </tbody>
	    <tr>
	      <td><%=mhID%></td>
	      <td><%=desc%></td>
	      <td><%=sdate%></td>
	      <td><%=stime%></td>
	      <td><%=edate%></td>
	      <td><%=etime%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}  %>
  </table> 
  </td>
</tr>
<%	} 
	if(hvo.getIsFamilyHistory()!=null && hvo.getIsFamilyHistory()==1){%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr ><td colspan="2"><fieldset class="step"><legend>Family History</legend></fieldset></td></tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Family History</th>
        <th id=th3>Relation</th>
        <th id=th4>Description</th>
      </tr>
    </thead>
    <tbody>
      <%  try{ 
             ArrayList list= inputvo.getFamilyHistoryList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientFamilyHistoryTbl addVO = (PatientFamilyHistoryTbl)it.next();
					String famHis = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId()) ;
					String relationShip ="";
					if(addVO.getRelation()!=null){
						relationShip=addVO.getRelation();
					}
					String desc ="";
					if(addVO.getDescription()!=null ){
						desc=addVO.getDescription();
					}     %>
	    </tbody>	   
	    <tr>
	      <td><%=famHis%></td>
	      <td><%=relationShip%></td>
	      <td><%=desc%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();} %>
  </table>
  </td>
</tr>
<%  }if(hvo.getIsPersonalHistory()!=null && hvo.getIsPersonalHistory()==1){%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr > <td colspan="2"><fieldset class="step"><legend>Personal History </legend></fieldset></td> </tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Personal History</th>
        <th id=th3>Description</th>
        <th id=th4>Months</th>
        <th id=th2>Years</th>
        <th id=th3>Quantity(ml)</th>
        <th id=th4>Diet</th>
      </tr>
    </thead>
    <tbody>
      <%     try{ 
             ArrayList list= inputvo.getPersonalHistoryList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientPersonalHistoryTbl addVO = (PatientPersonalHistoryTbl)it.next();
					String perHis = util.getPersonalHistoryDescFromId(addVO.getMasterPersonalHistoryTbl().getPersonalHistoryId()) ;
					String desc ="";
					if(addVO.getDescription()!=null ){
						desc=addVO.getDescription();
					}
					int  months =0;
					if(addVO.getMonths()!=null  ){
						months=addVO.getMonths();
					}
					int  years =0;
					if(addVO.getYears()!=null  ){
						years=addVO.getYears();
					}
					int  quentity =0;
					if(addVO.getQuantity()!=null  ){
						quentity=addVO.getQuantity();
					}
					String  dietType ="";
					if(addVO.getDietType()!=null  ){
						dietType=addVO.getDietType();
					}     %>
	    </tbody>	   
	    <tr>
	      <td><%=perHis%></td>
	      <td><%=desc%></td>
	      <td><%=months%></td>
	      <td><%=years%></td>
	      <td><%=quentity%></td>
	      <td><%=dietType%></td>
	    </tr>
	  <%			}
		         }
	       } catch(Exception e){e.printStackTrace();}	  %>
  </table>
  </td>
</tr>
<%	} if(hvo.getIsOccupationalHistory()!=null && hvo.getIsOccupationalHistory()==1){ %>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr ><td colspan="2"><fieldset class="step"><legend>Occupational History</legend></fieldset></td></tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Occupational History</th>
        <th id=th3>Description</th>
      </tr>
    </thead>
    <tbody>
      <% try{ 
             ArrayList list= inputvo.getOccHistoryList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientOccupationalHistoryTbl addVO = (PatientOccupationalHistoryTbl)it.next();
					String occHis = util.getOccuHistoryDescFromId(addVO.getMasterOccupationalHistoryTbl().getOccupationalHistoryId()) ;
					String desc ="";
					if(addVO.getDescription()!=null ){
						desc=addVO.getDescription();
					}     %>
	    </tbody>
	    <tr>
	      <td><%=occHis%></td>
	      <td><%=desc%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}	  %>
  </table>
  </td>
</tr>
<%	} 
	if(hvo.getIsMenstrualHistory()!=null && hvo.getIsMenstrualHistory()==1){%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr >
			 <td colspan="2"><fieldset class="step"><legend>Menstrual History</legend></fieldset></td>
	  </tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Menstrual History</th>
        <th id=th3>Months</th>
        <th id=th2>Years</th>
        <th id=th3>Date</th>
        <th id=th2>contraception</th>
        <th id=th3>Menstrual Cycle</th>        
        <th id=th2>EDD</th>
        <th id=th3>Days Cycle</th>      
        <th id=th2>Period of gestation</th>
        <th id=th3>Description</th>                
      </tr>
    </thead>
    <tbody>
      <%   try{ 
             ArrayList list= inputvo.getMenstrualHistoryList();
			 SimpleDateFormat sf	=	new SimpleDateFormat("dd/MM/yyyy");
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientMenstrualHistoryTbl addVO = (PatientMenstrualHistoryTbl)it.next();
					String menHis = util.getMenstrualDescFromId(addVO.getMasterMenstrualHistoryTbl().getMenstrualHistoryId()) ;
					int  months =0;
					if(addVO.getMonths()!=null  ){
						months=addVO.getMonths();
					}
					int  years =0;
					if(addVO.getYears()!=null  ){
						years=addVO.getYears();
					}
					String date="";
					if(addVO.getDate()!=null){
						date =sf.format(addVO.getDate()); 
					}
					String contrac="";
					if(addVO.getContraception()!=null){
						contrac=addVO.getContraception();
					}
					String menstrualCycle="";
					if(addVO.getMenstrualCyle()!=null){
						menstrualCycle= addVO.getMenstrualCyle();
					}
					String edd="";
					if(addVO.getEdd()!=null){
						edd=addVO.getEdd();	
					}
					int  daysCycle=0;
					if(addVO.getDaysCycle()!=null){
						daysCycle=addVO.getDaysCycle();
					}
					String periodOfGene="";
					if(addVO.getPeriodOfGestation()!=null){
						periodOfGene=addVO.getPeriodOfGestation();	
					}
					String desc ="";
					if(addVO.getDescription()!=null ){
						desc=addVO.getDescription();
					}     %>
	    </tbody>	   
	    <tr>
	      <td><%=menHis%></td>
	      <td><%=months%></td>
	      <td><%=years%></td>
	      <td><%=date%></td>
	      <td><%=contrac%></td>
	      <td><%=menstrualCycle%></td>
	      <td><%=edd%></td>
	      <td><%=daysCycle%></td>	      	      
	      <td><%=periodOfGene%></td>
	      <td><%=desc%></td>	      
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}	  %>
  </table>
  </td>
</tr>
<%	}
	if(hvo.getIsObstreticHistory()!=null && hvo.getIsObstreticHistory()==1){	%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr><td colspan="2"><fieldset class="step"><legend>Obstretic History</legend></fieldset></td></tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Obstretic History</th>
        <th id=th3>Marital Status</th>
        <th id=th2>Months</th>
        <th id=th3>Years</th>
        <th id=th2>Gravida</th>
        <th id=th3>Parity</th>        
        <th id=th2>G/P/L/A</th>
      </tr>
    </thead>
    <tbody>
      <%       try{ 
             ArrayList list= inputvo.getObstreticHistoryList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientObstetricHistoryTbl addVO = (PatientObstetricHistoryTbl)it.next();
					int  months =0;
					if(addVO.getMonths()!=null  ){
						months=addVO.getMonths();
					}
					String matrialStatus="";
					if(addVO.getMaritialStatus()!=null){
						matrialStatus =addVO.getMaritialStatus(); 
					}
					int  years =0;
					if(addVO.getYears()!=null  ){
						years=addVO.getYears();
					}
					String gravida="";
					if(addVO.getGravida()!=null){
						gravida=addVO.getGravida();
					}
					String party="";
					if(addVO.getParity()!=null){
						party=addVO.getGravida();
					}
					String gpla="";
					if(addVO.getGPLA()!=null){
						gpla=addVO.getGPLA();
					}      %>
	    </tbody>	   
	    <tr>
	      <td>Obstretic History Details</td>
	      <td><%=matrialStatus%></td>
	      <td><%=months%></td>
	      <td><%=years%></td>
	      <td><%=gravida%></td>
	      <td><%=party%></td>
	      <td><%=gpla%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}	  %>
  </table>
<%	if(hvo.getIsChildBirth()!=null && hvo.getIsChildBirth()==1 ){%>
  <table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Month / Year</th>
        <th id=th3>Method of delivery</th>
        <th id=th2>Baby Gender</th>
      </tr>
    </thead>
    <tbody>
      <%  try{ 
             ArrayList list= inputvo.getPreBirthList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientChildBirthDetailsTbl addVO = (PatientChildBirthDetailsTbl)it.next();
					int mon	=	0;
					int yr	=	0;
					int  years =0;
					if(addVO.getMonthYear()!=null  ){
						years=addVO.getMonthYear();
						yr	=	years/12;
						mon	=	years%12;
					}
					String methodOfDelivery="";
					if(addVO.getMethodOfDelivery()!=null){
						methodOfDelivery=addVO.getMethodOfDelivery();
					}
					String babyGender="";
					if(addVO.getBabyGender()!=null){
						babyGender=addVO.getBabyGender();
					}      %>
	    </tbody>	   
	    <tr>
	      <td><%=mon%>/<%=yr%></td>
	      <td><%=methodOfDelivery%></td>
	      <td><%=babyGender%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}  %>
  </table>
<%	}	%>
  </td>
</tr>
<%	}  %>
<tr>
	<td width="100%">
		<table width="100%">
			<tr>
				<td colspan="2"><fieldset class="step"><legend>Vitals</legend></fieldset></td>
			</tr>
			<tr>
				<td width="20%" align="right">Vitals</td>
				<td width="80%" >
					<input type="button" id ="addVitals" name="addVitals" value="Enter Add / Modify vitals" onclick="getPat();"/>
				</td>
			</tr>
		</table>
	</td>
</tr>
<%	if(hvo.getIsGeneralExaminations()!=null &&  hvo.getIsGeneralExaminations()==1){%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
			<tr>
				<td colspan="2"><fieldset class="step"><legend>General Examination</legend></fieldset></td>
			</tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>General Examination</th>
        <th id=th3>Built</th>
        <th id=th2>Edema</th>
        <th id=th3>Decubitus/Thyromegaly</th>
        <th id=th2>Description</th>
        <th id=th3>Height</th>        
        <th id=th2>Weight</th>
        <th id=th3>BMR</th>
		<th id=th3>BMI</th>		
        <th id=th2>Head Circumference</th>
        <th id=th3>Others</th>                
      </tr>
    </thead>
    <tbody>
      <%
       try{ 
             ArrayList list= inputvo.getGenExaList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					PatientGeneralExaminationTbl addVO = (PatientGeneralExaminationTbl)it.next();
					String genExam ="";
					if(addVO.getMasterGeneralExaminationTbl()!=null){
						genExam = util.getGeneralExamDescFromId(addVO.getMasterGeneralExaminationTbl().getGeneralExaminationId()) ;
					}
					String buildID="";
					if(addVO.getBuilt()!=null){
						buildID=addVO.getBuilt(); 
					}
					String edema="";
					if(addVO.getEdema()!=null){
						edema=addVO.getEdema(); 
					}
					String decubitus="";
					if(addVO.getDecubitusThyromegaly()!=null){
						decubitus=addVO.getDecubitusThyromegaly(); 
					}
					String desc="";
					if(addVO.getDescription()!=null){
						desc=addVO.getDescription(); 
					}
					Double height=0.0;
					if(addVO.getHeight()!=null){
						height =addVO.getHeight();				
					}
					Double  weight=0.0;
					if(addVO. getWeight() !=null){
						weight =addVO.getWeight();				
					}
					String  bmr=""; 
					if(addVO.getBmr()!=null){
						bmr=addVO.getBmr();
					}
					String  bmi=""; 
					if(addVO.getBmi()!=null){
						bmi=addVO.getBmi();
					}
					String  other=""; 
					if(addVO.getOthers() !=null){
						other=addVO.getOthers();
					}
					String  headCir=""; 
					if(addVO.getHeadCircumference() !=null){
						headCir=addVO.getHeadCircumference();
					}      %>
	    </tbody>	   
	    <tr>
	      <td><%=genExam%></td>
	      <td><%=buildID%></td>
	      <td><%=edema%></td>
	      <td><%=decubitus%></td>
	      <td><%=desc%></td>
	      <td><%=height%></td>
	      <td><%=weight%></td>
	      <td><%=bmr%></td>	 
		  <td><%=bmi%></td>		  
	      <td><%=headCir%></td>
	      <td><%=other%></td>	      
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}	  %>
  </table>
  </td>
</tr>
<%	}  %>
</table>
</div>					
<!--    END OF PATIENT HISTORY TAB    -->
<!-- 	BEGIN OF REVIEW OF SYSTEMS    -->
<div class="tab-page" id="api-page">
<h2 id="tab2" class="tab">Review Of Systems</h2>    
<script type="text/javascript">
tabPane.addTabPage( document.getElementById( "api-page" ) );
</script>
<table width="100%" border="0">
<%	if(hvo.getIsReviewOfSystems()!=null && hvo.getIsReviewOfSystems()==1 ){%>
<tr>
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr><td colspan="2"><fieldset class="step"><legend>Review Of Systems</legend></fieldset></td></tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Review of System</th>
        <th id=th3>Examination</th>
        <th id=th2>Assessment</th>
        <th id=th3>Finding1</th>
        <th id=th2>Finding2</th>
        <th id=th3>Finding3</th>        
        <th id=th2>Finding4</th>
        <th id=th3>Duration</th>      
        <th id=th2>Description</th>
      </tr>
    </thead>
    <tbody>
      <%  try{ 
             ArrayList list= inputvo.getRosList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					String ros ="";
					PatientReviewOfSystemsTbl addVO = (PatientReviewOfSystemsTbl)it.next();
					if(addVO.getMasterReviewSystemsTbl()!=null){
						 ros = util.getRosDescFromId(addVO.getMasterReviewSystemsTbl().getReviewSystemsId());
					}
					String exam ="";
					if(addVO.getMasterRosExaminationTbl()!=null){
						exam = util.getExaminationDescFromId(new Integer(addVO.getMasterRosExaminationTbl().getExaminationId()));
					}
					String assess ="";
					if(addVO.getMasterAssessmentTbl()!=null){
						assess = util.getAssessmentDescFromId(addVO.getMasterAssessmentTbl().getAssesssmentId());
					}
					String finding1="",finding2="",finding3="",finding4="";
					if(addVO.getMasterFinding1Tbl()!=null){
						if(addVO.getMasterFinding1Tbl().getFindingId1()!=0){			
							finding1 = util.getFinding1DescFromId( addVO.getMasterFinding1Tbl().getFindingId1());
						}
					}
					if(addVO.getMasterFinding2Tbl()!=null){
						if(addVO.getMasterFinding2Tbl().getFindingId2()!=0){
							finding2 = util.getFinding2DescFromId(addVO.getMasterFinding2Tbl().getFindingId2());
						}
					}
					if(addVO.getMasterFinding3Tbl()!=null){
						if(addVO.getMasterFinding3Tbl().getFindingId3()!=0){
							finding3 = util.getFinding3DescFromId(addVO.getMasterFinding3Tbl().getFindingId3());	
						}
					}
					if(addVO.getMasterFinding4Tbl()!=null){
						if(addVO.getMasterFinding4Tbl().getFindingId4()!=0){
							finding4 = util.getFinding4DescFromId(addVO.getMasterFinding4Tbl().getFindingId4());
						}	
					}
					String desc="";
					if(addVO.getDescription()!=null){
						desc=addVO.getDescription(); 
					}
					String Duration ="";
					if(addVO. getDuration()!=null){
						desc=addVO.getDescription(); 
					}	%>
	    </tbody>	   
	    <tr>
	      <td><%=ros%></td>
	      <td><%=exam%></td>
	      <td><%=assess%></td>
	      <td><%=finding1%></td>
	      <td><%=finding2%></td>
	      <td><%=finding3%></td>
	      <td><%=finding4%></td>
	      <td><%=Duration%></td>	      	      
	      <td><%=desc%></td>
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();}  %>
  </table>
  </td>
</tr>
<%	}  %>
</table>  
  </div>  
<!--  	END OF REVIEW OF SYSTEMS TAB	--><!-- 	START OF DIAGNOSIS TAB		 -->
<div class="tab-page" id="implementation-page">
<h2 id="tab3" class="tab">Diagnosis</h2>  
<script type="text/javascript">
tabPane.addTabPage( document.getElementById( "implementation-page" ) );
</script>
<table width="100%" border="0">
	<%	if(hvo.getIsDiagonisis()!=null && hvo.getIsDiagonisis()==1){ %>
		<tr >
		<td width="100%">
		<table width="100%">
			<tbody>
				<tr >
					 <td colspan="2"><fieldset class="step"><legend>Provisional Diagnosis</legend></fieldset></td>
				</tr>
			</tbody>
        </table>     </td>
		</tr>
		<tr>
		  <td> 
		<table width =100% class="data" id="tablestructure">
			<thead>
			  <tr class="hder">
				<th id=th2>Provisional Diagnosis</th>
				<th id=th2>Description</th>
			  </tr>
			</thead>
			<tbody>
			  <%  try{ 
					 ArrayList list= inputvo.getProDiagList();
					 if(list!=null && list.size()>0 ){
						  Iterator it = list.iterator();
						  while(it.hasNext()){
							PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)it.next();
							String proDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());	
								String desc="";
							if(addVO.getDescription()!=null){
								desc=addVO.getDescription(); 
							}		 %>
				</tbody>			   
				<tr>
				  <td><%=proDiag%></td>
				  <td><%=desc%></td>
				</tr>
			  <%			}
						 }
				   } catch(Exception e){e.printStackTrace();} %>
		  </table>
		  </td>
		</tr>
<%	}  
	if(hvo.getIsDiagonisis()!=null && hvo.getIsDiagonisis()==1){
		ArrayList list= inputvo.getFinDiagList();
		if(list!=null && list.size()>0 ){	%>
			<tr >
			<td width="100%">
				<table width="100%">
				<tbody>
			  <tr ><td colspan="2"><fieldset class="step"><legend>Final Diagnosis</legend></fieldset></td></tr>
				</tbody>
				</table>
			 </td>
		</tr>
			<tr>
			  <td> 
			<table width =100% class="data" id="tablestructure">
				<thead>
				  <tr class="hder">
					<th id=th2>Final Diagnosis</th>
					<th id=th2>Description</th>
				  </tr>
				</thead>
				<tbody>
				  <%  try{ 
						 if(list!=null && list.size()>0 ){
							  Iterator it = list.iterator();
							  while(it.hasNext()){
								PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)it.next();
								String finDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
								String desc="";
								if(addVO.getDescription()!=null){
									desc=addVO.getDescription(); 
								}	 %>
					</tbody>			   
					<tr>
					  <td><%=finDiag%></td>
					  <td><%=desc%></td>
					</tr>
				  <%			}
							 }
					   } catch(Exception e){e.printStackTrace();} %>
			  </table>
			  </td>
			</tr>
<%		}
	} if(hvo.getIsIpInstructions()!=null &&  hvo.getIsIpInstructions()==1){%>
	<tr >
		<td width="100%">
			<table width="100%">
			<tbody>
		  <tr ><td colspan="2"><fieldset class="step"><legend>IP Instruction to nurse</legend></fieldset></td></tr>
			</tbody>
			</table>
		 </td>
	</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <thead>
      <tr class="hder">
        <th id=th2>Instruction</th>
        <th id=th2>UOM</th>
        <th id=th2>Interval</th>
        <th id=th2>Start Date</th>
        <th id=th2>End Date</th>
        <th id=th2>Description</th>                        
      </tr>
    </thead>
    <tbody>
      <% try{ 
             ArrayList list= inputvo.getIpInstList();
	         if(list!=null && list.size()>0 ){
	              Iterator it = list.iterator();
	              while(it.hasNext()){
					NurseIpInstructionTbl addVO = (NurseIpInstructionTbl)it.next();
					String instrucion = util.getIPInstDescFromId(addVO.getMasterCareTypeTbl().getCareId());
					String Uom="";
					if(addVO.getMasterUomTbl()  !=null){
					   Uom	=  addVO.getMasterUomTbl().getUomDesc();
					}
					int interval =0;
					if(addVO.getIntervals()  !=null){
					   interval=  addVO.getIntervals();
					}
					String startdate  ="";
					if(addVO.getStartDate() !=null){
					   startdate=   util.convertDateFormat(addVO.getStartDate()); 
					}
					String endingdate  ="";
					if(addVO.getEndDate() !=null){
					   endingdate=   util.convertDateFormat(addVO.getEndDate());
					}
					String desc  ="";
					if(addVO.getDescription()   !=null){
					   desc=  addVO. getDescription();
					}     %>
	    </tbody>	   
	    <tr>
	      <td><%=instrucion%></td>
	      <td><%=Uom%></td>
	      <td><%=interval%></td>
	      <td><%=startdate%></td>
	      <td><%=endingdate%></td>
	      <td><%=desc%></td>	      	      
	    </tr>
	  <%			}
		         }
	       }catch(Exception e){e.printStackTrace();} %>
  </table>
  </td>
</tr>
<%	}  %>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	<%  String comment = "";
		if(hvo.getComments()!=null && !hvo.getComments().equals("")){
			comment	=	hvo.getComments();	%>
			<tr >
				<td width=20% >Comments<span class="mandatory"></span></td>
				<td width=80%><textarea name="comments" id="comments" cols="25" rows="3" ><%=comment%></textarea></td>
			</tr>
	<%	}	
		String advice = "";
		if(hvo.getAdvice()!=null && !hvo.getAdvice().equals("")){
			advice	=	hvo.getAdvice();  %>
			<tr>
				<td width=20%>Advice<span class="mandatory"></span></td>
				<td><textarea name="advice" id="advice" cols="25" rows="3"><%=advice%></textarea></td>
			</tr>
<%		}		
		try { 
			String  scheduleStr	=	util.getScheduleDetailsFromPatId(hvo.getPatientDetailsTbl().getPatientId());
			if(scheduleStr!=null && !scheduleStr.equals("")){ %>		
				<tr >
					<td width=20%>Follow Up</td>
					<!--  <td ><input name="nextAppointment" type="button" value="Next Appointment Scheduling" />&nbsp;
					<label>
					<input type="button" name="getDetails" id="getDetails" value="Get Details" />
					 </label></td>-->
					<td>
						<table width =100% class="data" id="tablestructure">
							<thead>
								<tr class="hder">
									<th id="th2">Doctor Name</th>
									<th id="th3">Schedule Time</th>
									<th id="th2">Schedule Date</th>
								</tr>
							</thead>		
	<%						String arr[]	=	scheduleStr.split("@");
							for (int i=0;i<arr.length;i++){
								String doctor	=	"";
								String time	=	"";
								String tdate	=	"";
								String val[] =arr[i].split(",");
								if(val.length>0){
									if(val[0]!=null){
										doctor	= 	val[0];
									} if(val[1]!=null && val[2]!=null){
										time	=	val[1]+" - "+val[2];
									} if(val[3]!=null){
										tdate	=	val[3];
									}%>
									<tr>
										<td><%=doctor%></td>
										<td><%=time%></td>
										<td><%=tdate%></td>
									</tr>
					<%			}
							} 	%>
						</table>
					</td>
				</tr>
	<%		}
		}catch(Exception e){
			e.printStackTrace();
		}	
		String appoinment = "";
		if(hvo.getAppointment()!=null  && !hvo.getAppointment().equals("")){
			appoinment	=	hvo.getAppointment(); %>
			<tr>
				<td width=20%>Appointment</td>
				<td>  <input type="text" name="appointment" id="appointment" value="<%=appoinment%>" /></td>
			</tr>
<%	   	} 
		String notes = "";
		if(hvo.getProgressNotes()!=null && !hvo.getProgressNotes().equals("")){
			notes	=	hvo.getProgressNotes(); %>
		    <tr>
				<td width=20%>Progress Note</td>
				<td ><textarea name="progressNote" id="progressNote" cols="25" rows="3"><%=notes%></textarea></td>
			</tr>
	<%	}	%>		
        </tbody>
        </table>     </td>
</tr>
</table>
</div>
<!--  	END OF DIAGNOSIS TAB   -->
<!--  	START OF UPLOADED IMAGES TAB   -->
<div class="tab-page" id="uploadtab">
		<h2 id="tab6" class="tab">Uploaded Images</h2>
		<script type="text/javascript">
			tabPane.addTabPage( document.getElementById( "uploadtab" ) );
			
			function createThumbNail(imag,i){
				imag = 'data:image/png;base64,'+imag;
				var divTag = document.createElement('div');												
				divTag.setAttribute("id", "imgThumb"+i);
				divTag.setAttribute("name", "imgThumb"+i);
				divTag.setAttribute("style", "border: 3px solid #CCCCCC;display:table;padding:4px;");
				var imgTag = document.createElement('img');
				imgTag.setAttribute("src", imag);
				imgTag.setAttribute("id", "img"+i);
				/*imgTag.setAttribute("width", "80");
				imgTag.setAttribute("height", "60");
				imgTag.onclick= function() {
									if(this.clientWidth==80 ) {
										document.getElementById("img"+i).width	=	320;
									} else {
										document.getElementById("img"+i).width	=	80;
									}
									if(this.clientHeight==60) {
										document.getElementById("img"+i).height	=	240;
									} else {
										document.getElementById("img"+i).height	=	60;
									}
								}; */
				divTag.appendChild(imgTag);
				imgHolder.appendChild(divTag);
			}
		</script>
		<table>
			<tr>
				<!--<h3>Click on Images for zoom</h3>-->
				<div id="left">
					<div id="imgHolder"></div>
	<% 				if(inputvo.getImageList()!=null) {		
						ArrayList list= inputvo.getImageList();
						if(list!=null && list.size()>0 ){
							Iterator it = list.iterator();
							int i=0;
							while(it.hasNext()){
								PatientClinicalImagesTbl pci = (PatientClinicalImagesTbl)it.next();
								byte[] clinicalImage;
								if(pci.getClinicalImage()!=null){
									clinicalImage=Base64.encodeBase64(pci.getClinicalImage());	%>
									<script>
										createThumbNail('<%=new String(clinicalImage)%>','<%=i%>')
									</script>
	<%							}
								i++;
							}
						}
					}	%>	
				</div>
			</tr>
		</table>
	</div>
	<!--  	END OF UPLAODED IMAGES TAB   -->
<!--  	START OF Rx TAB   -->
<div class="tab-page" id="rxtab">
<h2 id="tab4" class="tab">Rx</h2>  
<script type="text/javascript">
tabPane.addTabPage( document.getElementById( "rxtab" ) );
</script>
<table width="100%" border="0">
<%	if(hvo.getIsServices()!=null &&  hvo.getIsServices()==1 ){%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr > <td colspan="2"><fieldset class="step"><legend>Services</legend></fieldset></td></tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class="data" id="tablestructure">
    <thead>
      <tr class="hder">
        <th id=th2>Service Group</th>
        <th id=th2>Department</th>
        <th id=th2>Service</th>
        <th id=th2>Service Price</th>
		<th id=th2>Result</th>
      </tr>
    </thead>
   <%   try{ 
			ArrayList list= inputvo.getServicesList();
	        if(list!=null && list.size()>0 ){
				String service ="";
	            Iterator it = list.iterator();
	            while(it.hasNext()){
					EpisodeServiceRenderedTbl addVO = (EpisodeServiceRenderedTbl)it.next();
					if(addVO.getMasterServiceMaterialGroupTbl()!=null && addVO.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()!=1003){
						String serviceGroup = util.getServiceGroupDescFromId(addVO.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId());
						String dept = util.getDepartmentNameFromDepartmentId(addVO.getMasterDepartmentTbl().getDeptId());
						if(addVO.getMasterMaterialServiceHeaderTbl()!=null){
							service = util.getServiceDescFromId(addVO.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()); 
						}
						Double price  =0.00;
						if(addVO.getServicePrice()!=null){
							price =  addVO. getServicePrice();
						}    %>
						<tr>
							<td><%=serviceGroup%></td>
							<td><%=dept%></td>
							<td><%=service%></td>
							<td><%=price%></td>
							<%if(addVO.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()==1004) { %>
								<td><input type="button" value="Result" id="result" name="result" onclick="printpopup('<%=addVO.getPatientDetailsTbl().getPatientId()%>','<%=addVO.getEpisodeDetailsTbl().getEpisodeId()%>','<%=addVO.getServiceRenderedId()%>')" /></td>							
							<%} else if(addVO.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()==1002) { %>
								<td><input type="button" value="Result" id="result" name="result" onclick="openResult('<%=addVO.getPatientDetailsTbl().getPatientId()%>','<%=addVO.getEpisodeDetailsTbl().getEpisodeId()%>','<%=addVO.getServiceRenderedId()%>')" /></td>							
							<%}else {	%>	
							<td>&nbsp;</td>
							<%	}	%>
						</tr>
	  <%		   	}	
	  			}
		    }
	    }catch(Exception e){e.printStackTrace();}  %>
  </table>
  </td>
</tr>
<%	} if(hvo.getIsDrugs()!=null && hvo.getIsDrugs()==1){	%>
<tr >
	<td width="100%">
		<table width="100%">
		<tbody>
	  <tr><td colspan="2"><fieldset class="step"><legend>Drugs</legend></fieldset></td> </tr>
        </tbody>
        </table>     </td>
</tr>
<tr>
  <td> 
<table width =100% class=data id=tablestructure>
    <tbody>
    <%  try{ 
            ArrayList list= inputvo.getDrugsList();
			if(inputvo.getPcr().getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")) {
				if(list!=null && list.size()>0 ){
					Iterator it = list.iterator();
					String drug="";  %>
					 <tr class="hder">
						<th id=th2>Drugs</th>
						<th id=th2>Duration</th>
						<th id=th2>Duration UOM</th>
						<th id=th2>Description</th>
					  </tr>
	<%				while(it.hasNext()){
						PatientPrescribeDrugsTbl addVO = (PatientPrescribeDrugsTbl)it.next();
						if(addVO.getMasterMaterialServiceHeaderTbl()!=null){
							drug=util.getMaterialNameFromMaterialId(addVO.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
						}
						String  duration  ="";
						if(addVO.getDuration()!=null){
							duration =  addVO.getDuration();
						}
						String  desc  ="";
						if(addVO.getDescription()!=null){
							desc =  addVO.getDescription();
						}
						String  durationUom  ="";
						if(addVO.getDurationUom()!=null){
							durationUom =  addVO.getDurationUom();
						}     %>
						<tr>
							<td><%=drug%></td>
							<td><%=duration%></td>
							<td><%=durationUom%></td>
							<td><%=desc%></td>
						</tr>
	  <%			}
		        }
			} else {
				if(list!=null && list.size()>0 ){
					Iterator it = list.iterator();
					String drug="";  %>
					<tr class="hder">
						<th id=th2>Drugs</th>
						<th id=th2>Duration</th>
						<th id=th2>Duration UOM</th>
						<th id=th2>Dosage</th>
					  </tr>
		<%			while(it.hasNext()){
						EpisodeServiceRenderedTbl esr = (EpisodeServiceRenderedTbl)it.next();
						if(esr.getMasterMaterialServiceHeaderTbl()!=null){
							drug	=	util.getMaterialNameFromMaterialId(esr.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
						}
						String duration  ="";
						if(esr.getPharmacyDuration()!=null){
							duration =  esr.getPharmacyDuration();
						}
						String durationUom  ="";
						if(esr.getDurationUom()!=null){
							durationUom =  esr.getDurationUom();
						}
						String dosage  ="";
						if(esr.getDosage()!=null){
							dosage =  esr.getDosage();
						} %>
						<tr>
							<td><%=drug%></td>
							<td><%=duration%></td>
							<td><%=durationUom%></td>
							<td><%=dosage%></td>
						</tr>
	  <%			}
				}
			}	
	    }catch(Exception e){e.printStackTrace();}  %>
		</tbody>   
  </table>
  </td>
</tr>
<%	}  %>
<!-- <tr>
	<th class=tblFooters align=right colspan=5>
		<input name="reset" type="submit" onclick="set('reset')" id="reset" value="Reset">
        <input name="save" type="submit" onclick="set('saveClinicalRecord')" id="save" value="Save">
        <input name="dispatch" type="hidden">    </th>
</tr>  -->
</table>
</div>
<!--  	END OF Rx TAB   --><!--  	START OF Prescription TAB   -->
<div class="tab-page" id="prescriptiontab">
<h2 id="tab5" class="tab">Prescription</h2>
<script type="text/javascript">
tabPane.addTabPage( document.getElementById( "prescriptiontab" ) );
</script>
	<input type="hidden" id="tempId" name="tempId" value="<%=hvo.getDcId()%>" />
	<input name="prescription" type="submit" onclick="set('printPrescription');" id="prescription" value="Print Prescription">
	<input name="dispatch" type="hidden"> 
</div>
<!--   END OF Prescription TAB    -->
	<input type="button" name="back" value="Back" align="right" onclick="history.back()"/>
  </FORM>
</div>
</div>	
<div id="basic-image-content" class="basic-image-content"></div>		
</body>