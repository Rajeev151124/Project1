<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl "%>
<%@page import="com.cgsl.neura.bean.LabResultMcTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.LaboratoryVO"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl"%>
<%@ page import="java.util.Arrays"%>
<%@ page import="com.cgsl.neura.bean.LabOrganResultTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64"%>
<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">	
		<script src="autocompleteManager/cgslJquery.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>

		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>
		<script>
		<%	
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 		= 	new SimpleDateFormat("dd/MM/yyyy");
			EpisodeDetailsTbl epiBean = null;
			Hashtable<String,String> ht=new Hashtable<String,String>();
			ht.put("preserved", "preserved");
			ht.put("discarded", "discarded");
			ht.put("A/E", "A/E");
			ht.put("slides issued", "slides issued");
			ht.put("block issued", "block issued");
			Long printCount     = 0l;
		 String ipaddress        =        request.getServerName();//ownIP.getHostAddress();        
          int port                =        request.getLocalPort();%>
		 window.linked = false;
async function linkLab(target) {
	if (window.linked) return false;
	window.linked = true;
	if(document.getElementById('BooleanFlag').value != "true" && (document.getElementById("abhaAddress").innerHTML !='' ||  document.getElementById("abhaNumber").innerHTML !='')){
	if(document.getElementById("adbmM2Link").checked == true )
	{
		const records = [
		{
			id: "DG"+document.getElementById("serRenID").value,
			title: document.getElementById("matDesc").value,
		}
		]
		const patient = {
			id: document.getElementById("patientId").innerHTML,
			name: document.getElementById("patName").innerHTML,
			gender: document.getElementById("gender").innerHTML,
			birthYear: document.getElementById("FullYear").value,
			abhaAddress: document.getElementById("abhaAddress").innerHTML,
			abhaNumber: document.getElementById("abhaNumber").innerHTML
		}

		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'DiagnosticReport');
    
		if (link.status === false) {
			alert("Unable to link Record");
		}

	} else{
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("mobileAppend").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
		}
	}
	}
	document.saveForm.dispatch.value	=	target;	
	calculateForCBPAndHaemogram('','submit');
	window.linked=false;
}

			function set(target) {
				linkLab(target);
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			function labTemplateResult(labResultId){
			    var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			    var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		    }
			function genericFun(i,pos){
				calculateBUNResult(i,'');
				calculateGlobulinResult(i,'');
				calculateLDLResult(i,'');
				calculateAGRatioResult(i,'');
				calculateVLDLResult(i,'');
				calculateCHOLBYHDLResult(i,'');
				calculateLDLBYHDLResult(i,'');
				
				calculateBilrubinIndirect(i,'');
				calculateCellsCounted(i,'');
				calculateForCBPAndHaemogram(i,'onLoad');
				calculateBunCreatatinineRatioResult(i,'');
				resultTest(i,pos);
			}
			function calculateCellsCounted(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var finalResult = 0;
				for(var i=1;i<=totalTest;i++){
				    var  testId  =   document.getElementById("testMatID"+i).value;
					if(testId=='PA0589' || testId=='PA0590' || testId=='PA0591' || testId=='PA0592' || testId=='PA0593' || testId=='PA0650' || testId=='PA0642' || testId=='PA0643' || testId=='PA0644' || testId=='PA0645'){
						var testVal = document.getElementById("manualresult"+i).value;
						if(testVal!='' && !(isNaN(testVal))){
						    finalResult = parseFloat(finalResult)+parseFloat(testVal);
						}
						
					}
					if(testId=='PA0651'){ //No of cells counted 
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=='PA0651' && finalResult!=0){	
				    document.getElementById("manualresult"+j).value = parseFloat(finalResult).toFixed(0);
				    resultTest1(j);
					if(finalResult<100){
						document.getElementById('manualresult'+j).style.color="red";
					}
				}
			}
			function calculateBunCreatatinineRatioResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var bunresult = "";
				var createnine="";
				for(var i=1;i<=totalTest;i++){
				    var  testResult  =   document.getElementById("testMatID"+i).value;
					if(testResult=="LAB21000011"){//bun
						bunresult  =   document.getElementById("manualresult"+i).value;
					}
					if(testResult=="LAB21000036"){//createnine
						createnine  =   document.getElementById("manualresult"+i).value;
					}
					if(testResult=="LAB24000015"){
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000015" && bunresult!="" && createnine!=""){ //BUN/Creatinine
					document.getElementById("manualresult"+j).value=(parseFloat(bunresult)/parseFloat(createnine)).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateForCBPAndHaemogram(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var finalResult = 0;
				var sumTestVal = 0;
				var formStatus = false;
				var testNameForCBPAndHaemogram  =   "";
				if(j != null && j != ''){
					resultTest1(j);
					testNameForCBPAndHaemogram = document.getElementById("testMatID"+j).value;
				}
				if(val == 'submit' || testNameForCBPAndHaemogram=='LAB23000006' || testNameForCBPAndHaemogram=='LAB23000015' || testNameForCBPAndHaemogram=='LAB23000007' || testNameForCBPAndHaemogram=='LAB23000008' || testNameForCBPAndHaemogram=='LAB24000016'){
				for(var i=1;i<=totalTest;i++){
					var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=='LAB23000006' || testName=='LAB23000015' || testName=='LAB23000007' || testName=='LAB23000008' || testName=='LAB24000016'){
						if(document.getElementById("manualresult"+i).value != ''){
							sumTestVal = parseInt(sumTestVal) + parseInt(document.getElementById("manualresult"+i).value);
							if(sumTestVal > 100){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab', 
									message:  'Differentiate count should be 100', 
									timeout:   3000 
								});
								document.getElementById("manualresult" + i).value = '';
								return false;
							}
						}
					}else{
						if(val == 'submit'){
							formStatus = $('#saveForm').validationEngine('validate');
							if(formStatus)
							$('#saveForm').trigger('submit');
						}
					}
				}
				}
				if(val == 'submit'){
					formStatus = $('#saveForm').validationEngine('validate');
					if(formStatus)
					$('#saveForm').trigger('submit');
				}
			}
			function calculateBilrubinIndirect(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var tpResult = "";
				var ablResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000044"){ //BILIRUBIN TOTAL
						tpResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000015"){ //Bilirubin Direct
						ablResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000010"){ //Bilirubin Indirect
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000010" && tpResult!="" && ablResult!=""){ //Bilirubin Indirect
					document.getElementById("manualresult"+j).value = (parseFloat(tpResult)-parseFloat(ablResult)).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateLDLBYHDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var ldlResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000108"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000109"){ //LDL Cholesterol
						ldlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000195"){ //result test LDL/HDL Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000195" && hdlResult!="" && ldlResult!=""){ //CHOL/HDL Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(ldlResult)/parseFloat(hdlResult)).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateCHOLBYHDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var cholResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000025"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000008"){ //Cholesterol
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000009"){ //result test CHOL/HDL Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000009" && hdlResult!="" && cholResult!=""){ //CHOL/HDL Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)/parseFloat(hdlResult)).toFixed(2);
					resultTest1(j);
				}
			}
			function resultTest1(i){
			    var paramValue  =   document.getElementById('paramLength'+i).value;
			    let result	    =	document.getElementById('manualresult'+i).value;
				if(result!=""){
					if($.isNumeric(result)){
						for(var z=0;z<paramValue;z++){
							let val1  =   document.getElementById('value1'+i+""+z).innerHTML;
							let val2  =   document.getElementById('value2'+i+""+z).innerHTML;
							if(val1!="" && val2!=""){
								
								if(parseFloat(result)<val1){
									document.getElementById('manualresult'+i).style.color="red";
								}else if (parseFloat(result)>=val1 && val2>=parseFloat(result)){
									document.getElementById('manualresult'+i).style.color="black";
								}else{
									document.getElementById('manualresult'+i).style.color="red";
								}
							}else{
								document.getElementById('manualresult'+i).style.color="black";
							}
						}	
					}	
				}
			}
			function calculateVLDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var triResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000246"){ //Triglycerides 
						triResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000273"){ //VLDL
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB21000273" && triResult!=""){ //VLDL
					document.getElementById("manualresult"+j).value = (parseFloat(triResult)/5).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateAGRatioResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var albResult = "";
				var gloResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000003"){ //Albumin
						albResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000158"){ //Globulin (Calculated)
						gloResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB23000003"){ //result test A/G Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB23000003" && albResult!="" && gloResult!=""){ //A/G Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(albResult)/parseFloat(gloResult)).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateLDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var cholResult = "";
				var vldlResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB24000008"){ //Cholesterol[Cholesterol Serum]
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000025"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000273"){ //VLDL
						vldlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000119"){ //result test LDL 
						j	=	i;
					}
				}
				
				if(document.getElementById("testMatID"+j).value=="LAB21000119" && hdlResult!="" && vldlResult!="" && cholResult!=""){ //LDL
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)-(parseFloat(hdlResult) + parseFloat(vldlResult))).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateGlobulinResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var tpResult = "";
				var ablResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000046"){ //Total Protein
						tpResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000003"){ //Albumin
						ablResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000158"){ //result test Globulin
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB21000158" && tpResult!="" && ablResult!=""){ //BUN
					document.getElementById("manualresult"+j).value = (parseFloat(tpResult)-parseFloat(ablResult)).toFixed(2);
					resultTest1(j);
				}
			}
			function calculateBUNResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var ureaResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  urea  =   document.getElementById("testMatID"+i).value;
					if(urea=="LAB21000048"){
						ureaResult  =   document.getElementById("manualresult"+i).value;
					}
					if(urea=="LAB21000011"){
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB21000011" && ureaResult!=""){ //BUN
					document.getElementById("manualresult"+j).value=(parseFloat(ureaResult)/2.172).toFixed(2);
					resultTest1(j);
				}
			}
			function loadValues() {

		<%		if(request.getAttribute("epBean") != null && !request.getAttribute("epBean").equals("")) {
					 epiBean = (EpisodeDetailsTbl)request.getAttribute("epBean");
					String fName	=	"";
					String mName	=	"";
					String lName	=	"";
					String episodeId=	"";
					String ptntId	=	"";
					String floorName="";
					String bedNo="";
					String nursingStn="";
					if(epiBean!=null){
						if(epiBean.getPatientDetailsTbl()!=null){ %>
							document.getElementById("patientId").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
                          var  patientIdValue = 	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patId").innerHTML			=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
				<%			ptntId		=	epiBean.getPatientDetailsTbl().getPatientId();
						if(epiBean.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}if(epiBean.getPatientDetailsTbl().getMiddleName()!=null){
								mName	=	epiBean.getPatientDetailsTbl().getMiddleName();
							}if(epiBean.getPatientDetailsTbl().getLastName()!=null){
								lName	=	epiBean.getPatientDetailsTbl().getLastName();
							} %>
							document.getElementById("patName").innerHTML		=	'<%=fName+"  "+mName+"  "+lName%>';
							document.getElementById("pName").innerHTML		=	'<%=fName+"  "+lName%>';
					<% if(epiBean.getPatientDetailsTbl().getAbhaNumber()!=null){%>
								//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaNumber").innerHTML		= '<%=epiBean.getPatientDetailsTbl().getAbhaNumber()%>';
							<%} %>
<% if(epiBean.getPatientDetailsTbl().getAbhaAddress()!=null){%>
								//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaAddress").innerHTML		= '<%=epiBean.getPatientDetailsTbl().getAbhaAddress()%>';
							<%} %>

<% if(epiBean.getPatientDetailsTbl().getMobile()!=null){%>
								//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
//alert('<%=epiBean.getPatientDetailsTbl().getMobile()%>');
					document.getElementById("mobileAppend").value		= '<%=epiBean.getPatientDetailsTbl().getMobile()%>';
							
<%} %>
 
 



							
			<%				if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(epiBean.getPatientDetailsTbl().getPhotoIdCard());%>
								document.getElementById('imagePath').style.display='block';
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%				} else {
								if(epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%					} else {%>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%					}		
							}
							episodeId = epiBean.getEpisodeId();
							BookBedTbl bookBedBean	= null;
							if(ptntId!=null && !ptntId.equals("") && episodeId!=null && !episodeId.equals("")){										
								bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", ptntId, "episodeDetailsTbl.episodeId", episodeId);
							}
							if(bookBedBean!=null){
								if(bookBedBean.getMasterBedTbl()!=null){
									if(bookBedBean.getMasterBedTbl().getBedCode()!=null){
										bedNo	=	bookBedBean.getMasterBedTbl().getBedCode(); %>
										document.getElementById("bedno").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getBedName()%>';
							   <%   }
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
										floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();%>
										document.getElementById("floor").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()%>';
								<%  }
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null ){
										nursingStn	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();%>
										document.getElementById("nurstn").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
								<%  }
								}
							}
							if(epiBean.getPatientDetailsTbl().getDob()!=null){
								SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()))%>';
							var dateSplit='<%=sdfDate2.format(epiBean.getPatientDetailsTbl().getDob())%>';
 dateSplit = dateSplit.split('-');
//alert(dateSplit[0]);
document.getElementById("FullYear").value		=	dateSplit[0];


					    <%	}if(epiBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
								document.getElementById("gender").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
						<%	}if(epiBean.getEpisodeId()!=null){%>
								document.getElementById("visit").innerHTML		=	'<%=epiBean.getEpisodeId()%>';
						<%	}if(epiBean.getEmpDetailsTbl()!=null){
							   String fName1="";
							   String lName1="";
						   	   if(epiBean.getEmpDetailsTbl().getFirstName()!=null){
							   		fName1=epiBean.getEmpDetailsTbl().getFirstName();
						   	   }if(epiBean.getEmpDetailsTbl().getLastName()!=null){
							   		lName1=epiBean.getEmpDetailsTbl().getLastName();
						   	   } %>
						   		document.getElementById("doctor").innerHTML		=	'<%=fName1+"  "+lName1%>';
					  <%    }if(epiBean.getEmpDetailsTbl()!=null && epiBean.getEmpDetailsTbl().getEmergencyNo() != null){ %>
								document.getElementById("mobileNo").value		=	'<%=epiBean.getEmpDetailsTbl().getEmergencyNo()%>';
					  <%    }	
						}
					} 
				}
				   %>
				   var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  document.getElementById('imagePath').style.display='block';
				   document.getElementById("imagePath").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
document.getElementById("serRenID").value = '<%=request.getAttribute("serRenID")%>';
document.getElementById("matDesc").value = '<%=request.getAttribute("matDesc")%>';




if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('adbmM2Link').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						return false;
					}else{
						document.getElementById('adbmM2Link').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 


			}
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				$("#saveForm").submit(function () {//emergencybookbed is id of form.
			        $(".submitSaveBtn").attr("disabled", true);// add class="submitBtn" class to button.
			        return true;
			    });
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Result Authorization', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					alert('<%=status%>');
					opener.document.getElementById("searchAuth").click();
					self.close();
		<%		}	%>		
				loadValues();
			<%	if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
					ArrayList labList	=	(ArrayList)request.getAttribute("resultlabList");%>
					listSize = '<%=labList.size()%>';
			<%	}%>
				if(listSize>0){
					for (i=1;i<=listSize;i++){
						while(document.getElementById("manualresult"+i).value.indexOf('?') != -1){
							document.getElementById("manualresult"+i).value = document.getElementById("manualresult"+i).value.replace('?', '&nbsp;');
						}
					}
				}
				$('.jqte-test').jqte();
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				for(var i=1;i<=totalTest;i++){
					resultTest1(i);
				}
				
				if(document.getElementById('BooleanFlag').value != "true"){
					document.getElementById('adbmM2Link').disabled=false;
				}else{
					document.getElementById('adbmM2Link').disabled=true;
					document.getElementById('adbmM2Link').checked=true;
				}
				
			});
			function validateResults(i){
				var paramValue  =   "";
				var result	    =	"";
				if(document.getElementById('paramLength'+i)!=null)
			    	paramValue  =   document.getElementById('paramLength'+i).value;
				if(document.getElementById('manualresult'+i)!=null)
			    	result	    =	document.getElementById('manualresult'+i).value;
				if(result==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Enter Result', 
						timeout:   3000 
					});
				}
			}
			
			function resultTest(i,pos){
			    var paramValue  =   document.getElementById('paramLength'+i).value;
			    var result	    =	document.getElementById('manualresult'+i).value;
					if($.isNumeric(result)){
						for(var z=0;z<paramValue;z++){
							var value1  =   document.getElementById('value1'+i+""+z).innerHTML;
							var value2  =   document.getElementById('value2'+i+""+z).innerHTML;
							var operators = {
									'>':  function(a, b) { return a > b},
									'<':  function(a, b) { return a < b },
									'>=': function(a, b) { return a >= b },
									'<=': function(a, b) { return a <= b },
									'=':  function(a, b) { return a = b},											 
							};
							var op1  =  document.getElementById('oper1'+i+""+z).textContent;
							var op2  =  document.getElementById('oper2'+i+""+z).textContent;
							if(document.getElementById('prefix'+i+""+z).innerHTML == null || document.getElementById('prefix'+i+""+z).innerHTML == ''){
								document.getElementById('prefix'+i+""+z).innerHTML = "normal";
							}
							//alert("-----prefix---"+document.getElementById('prefix'+i+""+z).innerHTML == "normal");
							if(document.getElementById('prefix'+i+""+z).innerHTML == "normal"){
								if(value1!="" && value2!=""){
									if(operators[op1](Number(result), Number(value1)) && operators[op2](Number(result), Number(value2))){
										document.getElementById('manualresult'+i).style.color="black";
										document.getElementById('prefixtype'+i).value = "N";
										//alert("Normal Result");
									}else{
										document.getElementById('manualresult'+i).style.color="red";
										if(!(operators[op1](Number(result), Number(value1)))){
											document.getElementById('prefixtype'+i).value = "LA";
										}else if(!(operators[op2](Number(result), Number(value2)))){
											document.getElementById('prefixtype'+i).value = "HA";
										}
										//	alert("Abnormal Result");
									}
								}else {
									if(value1!="" && value2==""){
										if(operators[op1](Number(result), Number(value1))){
											document.getElementById('manualresult'+i).style.color="green";
										} else {
											document.getElementById('manualresult'+i).style.color="red";
											if(op1=='>' || op1=='>=' ){
												document.getElementById('prefixtype'+i).value = "LA";
											}else if(op1=='<' || op1=='<='){
												document.getElementById('prefixtype'+i).value = "HA";
											}
										//	alert("Abnormal Result");
										}
									}
								}
							}else if(document.getElementById('prefix'+i+""+z).innerHTML == "critical"){
								if(value1!="" && value2!=""){
									if(operators[op1](Number(result), Number(value1))){
										document.getElementById('manualresult'+i).style.color="red";
										document.getElementById('prefixtype'+i).value = "L";
										return alert("Critical Lower");
									}else if(operators[op2](Number(result), Number(value2))){
										document.getElementById('manualresult'+i).style.color="red";
										document.getElementById('prefixtype'+i).value = "H";
										return alert("Critical Higher");
									}
								} else {
									if(value1!="" && value2==""){
										if(operators[op1](Number(result), Number(value1))){
											document.getElementById('manualresult'+i).style.color="black";
										} else {
											document.getElementById('manualresult'+i).style.color="red";
											document.getElementById('prefixtype'+i).value = "H";
											alert("Critical Result");
										}
									}
								}
							}
						} 
					}        
		    }
			
			function validationCheck(pcount,state){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				var flag		=	false;
				/* if(pcount>0 && state=="De-Authorize"){
					jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab', 
								message:  'Print Already Issued', 
								timeout:   5000 
					});
					return flag;
				} */
				for (i=1;i<=tbllen;i++){
					var authVal		=	"";
					var deauthVal	=	"";
					if(document.getElementById('labcheckID'+i).checked) {
						if(!document.getElementById("authorizeI1d"+i).checked &&  !document.getElementById("authorizeI2d"+i).checked){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab', 
								message:  'Please Select Authorize OR De-Authorize', 
								timeout:   5000 
							});
							return false;
						}else{
							flag	=	true;
							
						}
					}
				}
				if(flag){
					return true;
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One Service', 
			        timeout:   5000 
			    });
				return false;
			}
			
			 
			
			
			function NOtLinkwithABHA(){
				var containerDetailsTblLength =document.getElementById('containerDetailsTblLength').value;
				for(var li = 1; li<=containerDetailsTblLength;li++){
					//alert(document.getElementById("authorizeId1"+li).checked);
					 if(document.getElementById("authorizeI2d"+li).checked ==true){
						document.getElementById('adbmM2Link').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						return false;
					}else{
						document.getElementById('adbmM2Link').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 
				}
			//alert(val.title);
			/* 	document.getElementById('adbmM2Link').style.display="none";
				document.getElementById('linkAbha').style.display="none"; */
			}
			/* function LinkwithABHA(){
				document.getElementById('adbmM2Link').style.display="inline-block";
				document.getElementById('linkAbha').style.display="inline-block";
			} */
			
			
			function checkAll(){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				if(document.getElementById('labcheckAll').checked) {
					for (i=1;i<=tbllen;i++){
						document.getElementById('labcheckID'+i).checked = true;
					}
				}else{
					for (i=1;i<=tbllen;i++){
							document.getElementById('labcheckID'+i).checked = false;
					}
				}
			}
			
			function addOrganismAntibiotic(itr,saveVal) {
				var organCodeVar	=	"";
				var organCodeDesc	=   "";
				var antiCodeVar = "";
				var antiCodeDesc	= 	"";
			    if(saveVal=="save"){
					organCodeVar = document.getElementById("organismId"+itr).value;
					var organCodeVar1 = document.getElementById("organismId"+itr);
					organCodeDesc	= 	organCodeVar1.options[organCodeVar1.selectedIndex].text; 
					antiCodeVar = document.getElementById("antibioticId"+itr).value;
					var antiCodeVar1 = document.getElementById("antibioticId"+itr);
					antiCodeDesc	= 	antiCodeVar1.options[antiCodeVar1.selectedIndex].text; 
					if(organCodeVar == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab', 
							message:  'Please Select Organism', 
							timeout:   3000 
						});
						return false;
					}if(antiCodeVar == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab', 
							message:  'Please Select Antibiotic', 
							timeout:   3000 
						});
						return false;
					} 
				}
				var tbl 		= 	document.getElementById('organismAntibioTbl'+itr);
				var lastRow 	= 	document.getElementById('orgaAntiTblLength'+itr).value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				var cell0 		= 	row.insertCell(0);
				var el10 		= 	document.createElement('input');
				el10.type 		= 	'hidden';
				el10.name 		= 	'organCode' +itr +''+ iteration;
				el10.id 		= 	'organCode'+itr  +''+ iteration;
				el10.value		=	organCodeVar;
				cell0.appendChild(el10);	
				
				var el10h 		= 	document.createElement('label');
				el10h.name 		= 	'organDesc' +itr +''+ iteration;
				el10h.id 		= 	'organDesc' +itr +''+ iteration;
				el10h.innerHTML	=	organCodeDesc;
				cell0.appendChild(el10h);
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'hidden';
				el1.name 		= 	'antiID'+itr + iteration;
				el1.id 			= 	'antiID' +itr+ iteration;
				el1.value		=	antiCodeVar;
				cell1.appendChild(el1);	
				
				var el10A 		= 	document.createElement('label');
				el10A.name 		= 	'antibioticDesc' +itr +''+ iteration;
				el10A.id 		= 	'antibioticDesc' +itr +''+ iteration;
				el10A.innerHTML	=	antiCodeDesc;
				cell1.appendChild(el10A);
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createElement('label');
				//el5.type		= 	'text';
				el5.name 		= 	'antibioResult'+itr  + iteration;
				el5.id 			= 	'antibioResult'+itr  + iteration;
				el5.size		=	50;
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(3);
				var el6 		= 	document.createElement('label');
				//el6.type 		= 	'text';
				el6.name 		= 	'micResult'+itr  + iteration;
				el6.id 			= 	'micResult' +itr + iteration;
				el6.size		=	50;
				cell6.appendChild(el6);	
				
				var el11R 		= 	document.createElement('input');
				el11R.type 		= 	'hidden';
				el11R.name 		= 	'labOrgResultID'+itr  + iteration;
				el11R.id 		= 	'labOrgResultID'+itr  + iteration;
				el11R.readOnly	=	true;
				cell6.appendChild(el11R);
				
				var el11R1 		= 	document.createElement('input');
				el11R1.type 	= 	'hidden';
				el11R1.name 	= 	'labOrgAntiID'+itr  + iteration;
				el11R1.id 		= 	'labOrgAntiID'+itr  + iteration;
				el11R1.readOnly	=	true;
				cell6.appendChild(el11R1);
				
				document.getElementById('orgaAntiTblLength'+itr).value	=	iteration;
				$("#saveForm").validationEngine();
			}
			function removeQuotes(input){
				input.value = input.value.replace(/[\\"']/g,'');
			}
			
			
		</script>
		<script>
			function createThumbNailForDisplayImages(imag){
				imag = 'data:image/png;base64,'+ imag;																	
				var a="<a href='' class='disp'><img src="+imag+" alt='' /></a>";
				$('#imgg').append( a );
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Lab Result Authorize</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labrAuthsave.do" method="post">			
					<table width="100%">
						<tr>
							<td>
							<%	if(epiBean!=null && epiBean.getEpisodeType()!=null){
									if(epiBean.getEpisodeType().equalsIgnoreCase("ipd") || epiBean.getEpisodeType().equalsIgnoreCase("dac") || epiBean.getEpisodeType().equalsIgnoreCase("emg")){%>
										<table width="100%">
											<tr>
												<td>
													<div id="patientBanner" class="patientBanner">
													<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
														<tr>
															<td width="13%" align="left">Patient Name</td>
															<td width="15%" align="left">:&nbsp;&nbsp;<strong><label id="patName" name="patName" ></label></strong></td>
															<td width="13%" align="left">Patient ID</td>
															<td width="13%" align="left">:&nbsp;&nbsp;<strong><label id="patientId" name="patientId"></label></strong></td>
															<td width="15%" align="left">Age</td>
															<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 1px;" id="imagePath" ><img id="photoCard" width="80" height="80"></div></td>
														</tr>
														<tr>
															<td align="left">Visit ID</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="visit" name="visit"></label></strong></td>
															<td align="left">Gender </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
															<td align="left">Consulting Doctor</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td align="left">Floor </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="floor" name="floor"></label></strong></td>
															<td align="left">Nursing station</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="nurstn" name="nurstn"></label></strong></td>
															<td align="left">Bed Number </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="bedno" name="bedno"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td>ABHA Address </td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress" ></label></strong></td>
															<td>ABHA Number</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber" ></label></strong></td>
															<td></td>

														</tr>
														
													</table>
												</div>
												<div id="patientbannerRight" class="patientbannerRight"></div>
											</td>
										</tr>
									</table>
									
							  <%	}else{%>	
								    <table width="100%">
										<tr>
											<td>
												<div id="patientBanner" class="patientBanner">
													<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
														<tr>
															<td width="15%">Patient Name</td>
															<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" ></label></strong></td>
															<td width="15%">Patient ID</td>
															<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"></label></strong></td>
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 1px;" id="imagePath" ><img id="photoCard" width="80" height="80"></div></td>
														</tr>
														<tr>
															<td>Age</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
															<td>Visit ID</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td>Gender </td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
															<td>Consulting Doctor</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td>ABHA Address </td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress" ></label></strong></td>
															<td>ABHA Number</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber" ></label></strong></td>
															<td></td>

														</tr>
													</table>
												</div>
											</td>
										</tr>
									</table>
					          <%	}
								}		%>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%">
								<tr class="hder">
									<th>Check All<input type="checkbox"  name="labcheckAll" id="labcheckAll" onclick="checkAll();" checked /></th>
									<th style="display:none">OrderID</th>
									<th style="display:none">Barcode</th>
									<th style="display:none">Panel Name</th>
									<th style="display:none">Group Name</th> 
									<th>Test Name</th>
									<th width="4%">Previous Result Date</th> 
									<th width="4%">Previous Result</th> 
									<th>Results</th> 
									<th>
										<table width="100%" border="0">
											<tr>Ref.Ranges</tr>
												<tr>
													<th style="display:none" width="20%">Prefix</th>
													<th style="display:none" width="10%">FromAge</th>
													<th style="display:none" width="10%">ToAge</th>
													<th width="30%">Low</th>
													<th width="30%">High</th>
												</tr>
										</table>
									</th>
									<th>UOM</th>
									<th>Ref.<label style="font-size:11">(Slide1)</label></th>
									<th>Ref.<label style="font-size:11">(Slide2)</label></th>
									<th style="display:none">Parameter</th>
									<th style="display:none">Machine Result</th>
									<th>Y/N<br><label style="font-size:11">for Microbiology</label></th>
									<th>Authorize/De-Authorize<span class="mandatory" >*</span></th> 
									<th>Authorized By</th> 
								</tr>
								
			<%					String comments		=	"";
			                    String remarks      =  "";
			                    String sampleStatus = "";
			                    String ammendumresult = "";
								String resultType	=	"";
								String specimen     = "";
								String impression   = "";
								int deptId          = 0 ;
								String Flag     = "";
								if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
									ArrayList	labList	=	(ArrayList)request.getAttribute("resultlabList");	
									if(labList.size()>0){
										int i = 1;
										Iterator it = labList.iterator();
										while(it.hasNext()){
											String orderId		=	"";
											String barcodeId	=	"";
											String panel		=	"";
											String group		=	"";
											String test			=	"";
											String sampleId 	=	"";
											String resultId 	=	"";
											String paramName	=	"";
											String machineResult=	"";
											String manualresult =	"";
											String preResultDate=	"";
											String authorizedBy =	"";
											String uomDesc		=	"";
											String value1		=	"";
											String value2		=	"";
											String preResult	=	"";
											String preResultId  =   "";
											int testId          = 0;
											//String test		=	"";
											String testMatID	=	"";
											LabResultMcTbl resultVO	  = (LabResultMcTbl)it.next();
                                            if(resultVO.getResultId()!= null){
												resultId	=	resultVO.getResultId().toString();
											}
											if(resultVO.getPrintCount()!= null){
												printCount	=	resultVO.getPrintCount();
											}
											if(resultVO.getLabSampleMcTbl()!= null){
												sampleId	=	resultVO.getLabSampleMcTbl().getSampleId().toString();
											}
											if(resultVO.getEpisodeServiceRenderedTbl()!= null && resultVO.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){

												deptId	=	resultVO.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId();
											}
											if(resultVO.getOrderId()!=null){
												orderId		=	resultVO.getOrderId();
											}
											if(resultVO.getBarcodeId()!=null){
												barcodeId	=	resultVO.getBarcodeId();
											}
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!= null){
												group		=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
											}if(resultVO.getSampleStatus()!=null){
												sampleStatus = resultVO.getSampleStatus();
											}
											if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!= null){
												panel		=	resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getMaterialDesc();
											}
											if(resultVO.getMasterTestTbl()!=null){
												testId      =   resultVO.getMasterTestTbl().getTestId();
												test 		=	resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null){
													testMatID =	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												}
											}
                                            if (resultVO.getEpisodeServiceRenderedTbl().getAbhaLinked().equals("true")) {
                                                 Flag="true";
                                            }else{
												Flag="false";
                                            } 
                                             
											if(resultVO.getMasterTestParametersTbl()!=null){
												paramName	=	resultVO.getMasterTestParametersTbl().getParameterLongDesc();
											}
											if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
												resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
											}
											if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
												uomDesc		=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
											}
											if(resultVO.getResult()!=null){
												machineResult=	resultVO.getResult();
											}
											if(resultVO.getPreviousResult()!=null){
												preResult =	resultVO.getPreviousResult();
											}
											if(resultVO.getPreviousDate()!=null){
												preResultDate =	resultVO.getPreviousDate();
											}
											if(resultVO.getPreResultId()!=null){
											    preResultId = resultVO.getPreResultId();
											}
											if(resultVO.getManualResult()!=null){
												manualresult =	resultVO.getManualResult();
											}if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")&&resultVO.getComments()!=null){
												comments	 =	resultVO.getComments();
											}else if(resultVO.getFinalComments()!=null){
												comments	 =	resultVO.getFinalComments();
											}
											if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")&&resultVO.getRemarks()!=null){
												remarks	 =	resultVO.getRemarks();
											}else if(resultVO.getFinalRemarks()!=null){
												remarks	 =	resultVO.getFinalRemarks();
											}
											if(resultVO.getSpecimen()!=null){
												specimen	 =	resultVO.getSpecimen();
											}
											if(resultVO.getImpression()!=null){
												impression	 =	resultVO.getImpression();
											}
											if(resultVO.getAmmendumResult()!=null){
												ammendumresult =	resultVO.getAmmendumResult();
											}
											if(resultVO.getAuthorizedBy()!=null){
												authorizedBy	 =	resultVO.getAuthorizedBy();
											}
											%>
										<tr>
											<td width="2%"><input type="checkbox"  name="labcheckID<%=i%>" id="labcheckID<%=i%>" checked />
												<input type="hidden"    name="sampleId<%=i%>" id="sampleId<%=i%>" value="<%=sampleId%>"/>
												<input type="hidden"    name="resultId<%=i%>" id="resultId<%=i%>" value="<%=resultId%>"/>
												<input type="hidden"    name="testName<%=i%>" id="testName<%=i%>" value="<%=test%>"/>
												<input type="hidden"    name="testMatID<%=i%>" id="testMatID<%=i%>" value="<%=testMatID%>"/>
												<!--<input type="hidden" name="printCount" id="printCount" value="<%=resultVO.getPrintCount()%>" />-->
											</td>
											<td style="display:none"><%=orderId%></td>
											<td style="display:none"><%=barcodeId%></td>
											<td style="display:none"><%=panel%></td>
											<td style="display:none"><%=group%></td> 
											<td><%=test%></td>
											<td width="10%"><%=preResultDate%></td>
											<td align="center">
								<% 			if(resultVO.getPreResultMicroCheck()!=null && (byte)resultVO.getPreResultMicroCheck()==1){ %>
									            <a href=javascript:labTemplateResult('<%=preResultId%>')>PreResult</a> 
								<%          }else{									
								                if(resultType.equalsIgnoreCase("Editor") && resultVO.getPreviousResult()!= null ){ %>
													<a href="#" onclick="$(tempIdPre<%=i%>).toggle();">Result Entry</a>	
								<%					if(resultVO.getPreviousResult()!= null){ %>
														<div id="tempIdPre<%=i%>" style="display:none;position:absolute;margin-top:-33px;">	
															<table id="templateTable" width="100%">
																
																<tr>
																	<td>
																		<textarea name="preresult<%=i%>" id ="preresult<%=i%>" class="jqte-test"><%=preResult%></textarea>
																	</td>
																</tr>
																<tr>
																<td>
																	<input type="button" value="Draft" onclick="$(tempIdPre<%=i%>).hide()" />
																</td></tr>
															</table>	
														</div>
							    <%					}	
												}else if(resultType.equalsIgnoreCase("Template") && resultVO.getPreviousResult()!= null){
													if(resultVO.getPreviousResult()!= null){
														String preRest		=	resultVO.getPreviousResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">");	%>
														<div id="tempIdPre<%=i%>" >	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea  rows="5" cols="40"  name="preresult<%=i%>" id ="preresult<%=i%>" readonly ></textarea>
																	</td>
																</tr>
															</table>	
														</div>
														<script>
															var tempHistory1 = '<%=preRest%>';
															//while(tempHistory1.contains('<br') ) {
															while(tempHistory1.indexOf('<br') != -1) {
																tempHistory1 = tempHistory1.replace('<br/>', '\n');
																tempHistory1 = tempHistory1.replace('<br>', '\n');
															}
															document.getElementById('preresult<%=i%>').value =	tempHistory1;
														</script>
							    <%					} 
												}else { 	%>
													<%=preResult%>
								<%				} 	
										    }   %>
											</td>
											<td>
								<% 				if(resultType.equalsIgnoreCase("Fixed")){ 
													String listitem	=	"";
													if(resultVO.getResult()!=null){
														 listitem	=	resultVO.getResult();
													}else{
														if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){
															listitem	=  resultVO.getMasterTestParametersTbl().getQualitativeResult();
														}
													}
													List listdata	=	new ArrayList();
													if(listitem!=null && listitem.length()!=0){
														String listdata1[]=listitem.split("/");
														listdata=Arrays.asList(listdata1);
													}  
													Iterator it22 = listdata.iterator();%>
													<select name="manualresult<%=i%>"  id="manualresult<%=i%>" class="input_field_mdropdown validate[required]">
														<option value=""></option>
								<%						while(it22.hasNext()){
															String data=(String)it22.next();%>
															<option value="<%=data%>" <%if(resultVO.getResult()!=null && resultVO.getResult().equals(data)){out.println("selected");}else if(resultVO.getManualResult()!=null && resultVO.getManualResult().equals(data)){out.println("selected");} %>><%=data%></option>
		 						<%						} %>
													</select>
								<%				} else if(resultType.equalsIgnoreCase("Template")){ 
													if(resultVO.getManualResult()!= null){
														String manRest	=	resultVO.getManualResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">");	%>
														<div id="tempId<%=i%>" >
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea  rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" oninput="removeQuotes(this)" class="validate[required]"></textarea>
																	</td>
																</tr>
															</table>	
														</div>
														<script>
															var tempHistory = '<%=manRest%>';
															//while(tempHistory.contains('<br') ) {
															while(tempHistory.indexOf('<br') != -1) {	
																tempHistory = tempHistory.replace('<br/>', '\n');
																tempHistory = tempHistory.replace('<br>', '\n');
															}
															document.getElementById('manualresult<%=i%>').value =	tempHistory;
														</script>
							    <%					} else if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){
														String quyRest	=	resultVO.getMasterTestParametersTbl().getQualitativeResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">");	%>
														<div id="tempId<%=i%>" >	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea rows="5" cols="40"  name="manualresult<%=i%>" id ="manualresult<%=i%>" oninput="removeQuotes(this)" class="validate[required]" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
														<script>
															var tempHistory2 = '<%=quyRest%>';
															//while(tempHistory2.contains('<br') ) {
																while(tempHistory2.indexOf('<br') != -1) {
																tempHistory2 = tempHistory2.replace('<br/>', '\n');
																tempHistory2 = tempHistory2.replace('<br>', '\n');
															}
															document.getElementById('manualresult<%=i%>').value =	tempHistory2;
														</script>
								<%					} else { %>
														<div id="tempId<%=i%>">	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" oninput="removeQuotes(this)" class="validate[required]" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
								<%					}
												}else if(resultType.equalsIgnoreCase("Editor")){ %>
													<a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>	
								<%					if(resultVO.getManualResult()!= null){ %>
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-20px;">	
															<table id="templateTable" width="100%">
																
																<tr>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"><%=manualresult%></textarea>
																	</td>
																</tr>
																<tr>
																<td>
																	<input type="button" value="Draft" onclick="$(tempId<%=i%>).hide()" />
																</td></tr>
															</table>	
														</div>
							    <%					} else if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){%>
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-33px;">	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"><%=resultVO.getMasterTestParametersTbl().getQualitativeResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "")%></textarea>
																	</td>
																</tr>
																<tr>
																<td>
																	<input type="button" value="Draft" onclick="$(tempId<%=i%>).hide()" />
																</td></tr>
															</table>	
														</div>	
								<%					} else{ %>
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-33px;">	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"></textarea>
																	</td>
																</tr>
																<tr>
																<td>
																	<input type="button" value="Draft" onclick="$(tempId<%=i%>).hide()" />
																</td></tr>
															</table>	
														</div>	
								<%					}
												} else { %>
													<input type="text" size="5" maxlength="10"  name="manualresult<%=i%>" id="manualresult<%=i%>"   value="<%=manualresult%>" onkeyup="resultTest('<%=i%>');genericFun('<%=i%>','');" onchange="validateResults('<%=i%>');" class="validate[required]" />
													<input type="hidden" name="prefixtype<%=i%>" id="prefixtype<%=i%>" value=""/>
								<%				} 	%>
											</td>
								<%		    if(resultType.equalsIgnoreCase("Value")){ %>
											<td>
												<table width="100%" border="0">
							<%						ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
													if(finalParamList!=null && finalParamList.size()>0){
														Iterator finalItr =	finalParamList.iterator();
														int z = 0;
														while (finalItr.hasNext()) {
															ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();
															if(paramObj.getValue1()!=null && !paramObj.getValue1().equals("") && paramObj.getValue1() > 0)
																value1 = paramObj.getValue1().toString();
															if(paramObj.getValue2()!=null && !paramObj.getValue2().equals("") && paramObj.getValue2() > 0)
																value2 = paramObj.getValue2().toString();
															%>
															<tr  id="criticalHide<%=i%><%=z%>">
																<td  style="display:none" align="center" width="20%">
																	<% if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){ %>
																		<label id="prefixDesc<%=i%><%=z%>" name="prefixDesc<%=i%><%=z%>"  value="" ><%=paramObj.getPrefixDesc()%></label>
																	<% }else{ %>  
																		<label id="prefixDesc<%=i%><%=z%>" name="prefixDesc<%=i%><%=z%>"  value="" ></label> 
																	<% } %>
																	<label id="prefix<%=i%><%=z%>" style="display:none" name="prefix<%=i%><%=z%>"  ><%=paramObj.getPrefix()%></label>
																</td>
																<td style="display:none" align="center" width="15%">
																	<% 	if(paramObj.getFromAge()!=null){ %>
																			<label id="frmAgeOfParam<%=i%><%=z%>"  name="frmAgeOfParam<%=i%><%=z%>"   value="" ><%=paramObj.getFromAge()%></label>
																	<% 	}else{ %>  
																			<label id="frmAgeOfParam<%=i%><%=z%>"  name="frmAgeOfParam<%=i%><%=z%>"   value="" ></label>
																	<% 	} 
																		if(paramObj.getUnitFromAge()!=null && !paramObj.getUnitFromAge().equals("")){ %>
																			<label id="frmAgeOfParamv<%=i%><%=z%>" name="frmAgeOfParamv<%=i%><%=z%>"  value="" ><%=paramObj.getUnitFromAge()%></label>
																	<% 	}else{ %>  
																			<label id="frmAgeOfParamv<%=i%><%=z%>" name="frmAgeOfParamv<%=i%><%=z%>"  value="" ></label>
																	<% 	} %>
																</td>
																<td style="display:none" align="center" width="15%">
																	<% 	if(paramObj.getToAge()!=null){ %>
																			<label id="toAgeOfParam<%=i%><%=z%>"  name="toAgeOfParam<%=i%><%=z%>"   value="" ><%=paramObj.getToAge()%></label>
																	<% 	}else{ %>  
																			<label id="toAgeOfParam<%=i%><%=z%>"  name="toAgeOfParam<%=i%><%=z%>"   value="" ></label>
																	<% 	} if(paramObj.getUnitToAge()!=null && !paramObj.getUnitToAge().equals("")){ %>
																			<label id="toAgeOfParamv<%=i%><%=z%>" name="toAgeOfParamv<%=i%><%=z%>"  value="" ><%=paramObj.getUnitToAge()%></label>
																	<%	}else{ %>  
																			<label id="toAgeOfParamv<%=i%><%=z%>" name="toAgeOfParamv<%=i%><%=z%>"  value="" ></label>
																	<% 	} %>	
																</td>
																<td align="center" width="25%">
																<%	if(paramObj.getValue1()!=null && paramObj.getValue1() > 0){	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"><%=paramObj.getOperator3()%></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ><%=paramObj.getValue1()%></label>
																<%	}else{	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ></label>
																<%	}%>
																</td>
																<td align="center" width="25%">
																<%	if(paramObj.getValue2()!=null && paramObj.getValue2() > 0){	%>
																		<label id="oper2<%=i%><%=z%>"  name="oper2<%=i%><%=z%>"   value="" style="display:none"><%=paramObj.getOperator4()%></label>
																		<label id="value2<%=i%><%=z%>" name="value2<%=i%><%=z%>"  value="" ><%=paramObj.getValue2()%></label>
																<%	}else{	%>
																		<label id="oper2<%=i%><%=z%>"  name="oper2<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value2<%=i%><%=z%>" name="value2<%=i%><%=z%>"  value="" ></label>
																<%	}%>
																</td>
															</tr>
															<%  if(paramObj.getPrefix()!=null && paramObj.getPrefix().equals("critical")){ %>
																	<script>
																		document.getElementById("criticalHide<%=i%><%=z%>").style.display		=	"none";
																	</script>
														  <%	} 
															z=z+1;
														}%>
														<input type="hidden" id="paramLength<%=i%>" name="paramLength<%=i%>" value="<%=finalParamList.size()%>">
														<script>
														if('<%=manualresult%>'!=""){
															resultTest('<%=i%>','onload');
														}
														</script>
										<%		}	%>
												</table>
											</td>
								<%			}else{ //except vaules %>
												<td></td>
								<%			} %>
								<%			if((value1!=null && !value1.equals("")) || (value2!=null && !value2.equals(""))){	%>
												<td><%=uomDesc%></td>
								<%			}else{	%>
												<td></td>
								<%			}  %>	
								<%           if(resultVO.getImage1()!=null){
												byte[] imgd=Base64.encodeBase64(resultVO.getImage1()); %>
											<td width='20%' class='uploaddisp1' align="center"><a href='' title="Click To Zoom" class='disp'><img src="data:image/jpeg;base64,<%=new String(imgd)%>" alt='' /></a></td>
								<%			 }else{ %>
											 <td></td>
								<%			 } %>
								<%           if(resultVO.getImage2()!=null){
												byte[] imgd=Base64.encodeBase64(resultVO.getImage2()); %>
											<td width='20%' class='uploaddisp1' align="center"><a href='' title="Click To Zoom"  class='disp'><img src="data:image/jpeg;base64,<%=new String(imgd)%>" alt='' /></a></td>
								<%			 }else{ %>
											<td></td>
								<%			 } %>
											<td style="display:none" ><%=paramName%></td> 
								
											<td  style="display:none"><%=machineResult%></td>
											<td>
											<%if(resultVO.getMicrocheck()!=null && (byte)resultVO.getMicrocheck()==1){%>
												<input type="checkbox"  name="checkStatus<%=i%>" id="checkStatus<%=i%>"  checked="true" disabled="true"/>
											<%}else{ %>
												<input type="checkbox"  name="checkStatus<%=i%>" id="checkStatus<%=i%>" disabled="true"/>
											<%}%>
											</td>
											<td>
								<%			if(resultVO.getAuthorization()==1l){ %>
												<input type="radio"  checked="true" name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize" onclick="NOtLinkwithABHA()"/>Authorize<input type="radio"   name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize"  onclick="NOtLinkwithABHA()"/>De-Authorize
								<%			} else if(resultVO.getDeAuthorization()==1l){   %>	
								
												<input type="radio"  name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize"  onclick="NOtLinkwithABHA()"/>Authorize<input type="radio" class="deAuthCheck" checked="true" name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize" onclick="NOtLinkwithABHA()"/>De-Authorize
												<script>
												 setTimeout(function () {
													document.getElementById('adbmM2Link').style.display="none";
													document.getElementById('linkAbha').style.display="none";
												  }, 5);
												</script>
								<%			} else { %>	
								
												<input type="radio" checked="true" name="authorizeId<%=i%>" id="authorizeI1d<%=i%>"  value="Authorize" onclick="NOtLinkwithABHA()"/>Authorize<input type="radio"   name="authorizeId<%=i%>"  id="authorizeI2d<%=i%>" value="De-Authorize" onclick="NOtLinkwithABHA()"/>De-Authorize
								<%			} %>
											</td>
											<td><%=authorizedBy%></td>
										</tr>
										<tr id="<%=i%>orgAntiBioID" style="display:none">
											<td colspan="13">
												<div>
													<table width="100%">
														<tr>
															<td width="100%">
																<table width="100%" id="organismAntibioTbl<%=i%>">
																	<tr class="hder">
																		<td>Organism</td>
																		<td>Antibiotic</td>
																		<td>Result</td>
																		<td>MIC</td>
																	</tr>
																</table>
																<input type="hidden" name="orgaAntiTblLength<%=i%>" id="orgaAntiTblLength<%=i%>" value="0" />
															</td>
														</tr>														
													</table>
												</div>
											</td>
										</tr>
										<script>
										<%  if(resultVO.getMicrocheck()!=null && (byte)resultVO.getMicrocheck()==1){ %>
												document.getElementById('<%=i%>orgAntiBioID').style.display = "table-row";
											<%	ArrayList<LabOrganResultTbl> finalLabList	= 	resultVO.getOrganAntiResultList();
													if(finalLabList!=null){
														Iterator finalLabItr =	finalLabList.iterator();
														int z = 1;
														while (finalLabItr.hasNext()) {
															String orgResult="";
															LabOrganResultTbl labObj = (LabOrganResultTbl) finalLabItr.next(); %>
															addOrganismAntibiotic('<%=i%>','');
															//added by varshini for Result dropdown field
													    <% if(labObj.getResult()!=null){%>
																 <% if(labObj.getResult().equalsIgnoreCase("S")){
																	 orgResult="Sensitive"; %>
																 <% }else if(labObj.getResult().equalsIgnoreCase("MS")){
																	 orgResult="Moderately Sensitive"; %>
																  <% }else if(labObj.getResult().equalsIgnoreCase("R")){
																		orgResult="Resistant";%>
													    <%	}	} %> 
														<%  if(labObj.getLabOrganResultId()!=null){ %>
																document.getElementById("labOrgAntiID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getLabOrganResultId()%>';
														<%  }if(labObj.getLabResultMcTbl()!=null){ %>
																document.getElementById("labOrgResultID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getLabResultMcTbl().getResultId()%>';
														<%  }if(labObj.getMasterOrganismTbl()!=null){ %>
																document.getElementById("organCode<%=i%><%=z%>").value	 	 = 	'<%=labObj.getMasterOrganismTbl().getOrganismCode()%>';
																document.getElementById("organDesc<%=i%><%=z%>").innerHTML	 = 	'<%=labObj.getMasterOrganismTbl().getOrganismDesc()%>';
														<%  }if(labObj.getMasterOrganismTbl()!=null){ %>
																document.getElementById("antiID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getMasterAntibioticsTbl().getAntibioticsCode()%>';
																document.getElementById("antibioticDesc<%=i%><%=z%>").innerHTML	 = 	'<%=labObj.getMasterAntibioticsTbl().getAntibioticsDesc()%>';
														<%  }if(labObj.getResult()!=null){ %>
																document.getElementById("antibioResult<%=i%><%=z%>").innerHTML	 	 = 	'<%=orgResult%>';
														<%  }if(labObj.getMic()!=null){ %>
																document.getElementById("micResult<%=i%><%=z%>").innerHTML	 	 = 	'<%=labObj.getMic()%>';
														<%  }	
														z++;
														}
													} %>
										<%  } %>
										</script>
								<%			i++;
										}
									} %>
									<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" value="<%=labList.size()%>" />
							<%	}	%>
								</table>
								
							</td>								
						</tr>
						<%  if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
						<tr>
						   <td>
								<a href="#" onclick="$(tempId).toggle();">Addendum Entry</a>
									<div id="tempId" style="display:none;position:absolute;">	
										<table id="templateTable" width="100%">
											<tr>
											    <% if(resultType.equalsIgnoreCase("Editor")){ %>
												<td>
													<textarea name="ammendumResult" id ="ammendumResult" class="jqte-test"><%=ammendumresult%></textarea>
												</td>
											<%  }else{ %>
												<td>
													<textarea name="ammendumResult" id ="ammendumResult" cols="25" rows="10" ><%=ammendumresult%></textarea>
												</td>	
											<%  } %>
											</tr>
											<tr>
											<td>
												<input type="button" value="Draft" onclick="$(tempId).hide()" />
											</td></tr>
										</table>	
									</div>
                            </td>
						</tr>
						<% } %>
						<tr>							
							<td>
								<table width="100%">
								    <tr align="right">
									   <td></td>
										<td>Sample Status<select name="sampleStatus" id="sampleStatus">
												<%
												   String id=""; String desc="";
												  Enumeration en = ht.keys();
                                                   while(en.hasMoreElements()){
													 id = en.nextElement().toString();
											         desc = ht.get(id).toString();
                                                     if(id.equalsIgnoreCase(sampleStatus)){ %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option> 
													<% }else{ %>
														<option value="<%=id%>"> <%=desc%></option> 
												<%	 }													 
												   } %>
											</select>
										</td>
									</tr>
									<tr>
									    <td align="left">
									    <% if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
									    		<input type="button" id="saveAmmendum" name="saveAmmendum" value="Save Addendum" onclick="set('saveAmmendum');return validationCheck('','');"/>
									    <% }else if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
												<input type="button" id="saveAmmendum" name="saveAmmendum" value="Save Addendum" disabled="disabled" onclick="set('saveAmmendum');return validationCheck('','');"/>
										<%  } %>
										</td>
										<td align="right"  width="95%">Comments<input type="text" size="50" maxlength="100"  name="comments" id="comments" value="<%=comments%>"/></td>
										<td  style="white-space:nowrap">
<!-- Abdm Check box start here -->

<input type="checkbox" name="adbmM2Link" id="adbmM2Link"><lable id="linkAbha">Link with ABHA</lable>

<!-- Abdm Check box end here -->



										<%      if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
												<input type="button" id="saveResult" name="saveResult" value="SecondLevAuth" class="submitSaveBtn" onclick="set('saveSecondAuth');return validationCheck('','');"/>
												<input type="button" id="saveResult" name="saveResult" value="De-Authorize" onclick="set('saveAuthorize');return validationCheck('<%=printCount%>','De-Authorize');"/>
										<%   }else { %>
												<input type="button" id="saveResult" name="saveResult" value="Save" class="submitSaveBtn" onclick="set('saveAuthorize');return validationCheck('','');"/>
											<% 
										} %>
										</td>
									</tr>
									<%  //Only for Cytology , Immuno histochemistry & histopathology departments
								    if(deptId==1125 || deptId==1126 || deptId==1222){ %>
										<tr>
											<td align="left"  width="95%">Specimen :<textarea name="specimen" id="specimen" rows="5" cols="25" ><%=specimen%></textarea></td>
										</tr>
										<tr>
											<td align="left"  width="95%">Impression :<textarea name="impression" id="impression" rows="5" cols="25" ><%=impression%></textarea></td>
										</tr>
								<%  } %>
									<tr>
									    <td align="left"> <textarea name="remarks" id="remarks" rows="10" cols="50" maxlength="1000" placeholder="Enter Remarks here..." ><%=remarks%></textarea></td>
									</tr>
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden"    name="pName" id="pName" value=""/>
								<input type="hidden"    name="patId" id="patId" value=""/>
								<input type="hidden"    name="mobileNo" id="mobileNo" value=""/>
								<input type="hidden" id="FullYear" name="FullYear" value="">
								<input type="hidden" id="serRenID" name="serRenID" value="">
								<input type="hidden" id="matDesc" name="matDesc" value="">
								<input type="hidden" id="BooleanFlag" name="BooleanFlag" value="<%=Flag%>">
								<input type="hidden" id="mobileAppend" name="mobileAppend" value="">
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
						<div id="left">
							<div><table ><tr id="dispImgHolder" class='gallery'></tr></table></div>
							<div class="modal-bg1"></div>
							<div class="modal1">
							<a href="" class="close"></a>
							<img class="enlarged-img">
							<span class="image-title"></span>
							</div>
							<span class="loader"><img  alt="Loading..."></span>
						</div>
					</table>
				</form>
			</div>
		</div>
	</body>