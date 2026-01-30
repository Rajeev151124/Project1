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
<%@ page import="com.cgsl.neura.bean.LabOrganResultTbl"%>
<%@ page import="java.util.Arrays"%>
<head>
<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%	
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 		= 	new SimpleDateFormat("dd/MM/yyyy");
			EpisodeDetailsTbl epiBean = null;
			Hashtable<String,String> hts=new Hashtable<String,String>();
			hts.put("preserved", "preserved");
			hts.put("discarded", "discarded");
			hts.put("A/E", "A/E");
			hts.put("slides issued", "slides issued");
			hts.put("block issued", "block issued");
			String ipaddress        =        request.getServerName();//ownIP.getHostAddress();        
	        int port                =        request.getLocalPort();
		%>
			
			
			
			
			function set(target) {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 7000)
				}
				if(target=="recordResult"){
					document.saveForm.recordStatus.value="1";
					target="saveResultMicro";
				}else if(target=="saveResultMicro"){
					document.saveForm.recordStatus.value="0";
					target="saveResultMicro";
				}
				document.saveForm.dispatch.value	=	target;	
			}
			
            function getTemplateData(testId,index){
				$.ajax({
						type: "POST",
						url: "labajaxmicro.do?dispatch=getEditorTemplateData&testparamid="+testId,
						dataType:"json",
						success: function(data){
					        document.getElementById("manualresult"+index).value = data.Messages.result;
						}
				});
			}
			
            function retestDetails(iteration,resultID){
				if(document.getElementById("labcheckID"+iteration).checked){
				   var url = window.open('repeateLabTest.jsp?resultID='+resultID,'','resizable=yes,height=400, width=700');
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Check Coresponding CheckBox', 
						timeout:   3000 
				    });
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
				<%			ptntId		=	epiBean.getPatientDetailsTbl().getPatientId();
							if(epiBean.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}if(epiBean.getPatientDetailsTbl().getMiddleName()!=null){
								mName	=	epiBean.getPatientDetailsTbl().getMiddleName();
							}if(epiBean.getPatientDetailsTbl().getLastName()!=null){
								lName	=	epiBean.getPatientDetailsTbl().getLastName();
							} %>
							document.getElementById("patName").innerHTML		=	'<%=fName+"  "+mName+"  "+lName%>';
				<%			if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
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
							<%	    }
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
										floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();%>
										document.getElementById("floor").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()%>';
							 <%     }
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
								//document.getElementById("docphoneno").value		=	'<%=epiBean.getEmpDetailsTbl().getEmergencyNo()%>';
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
					{  
				            document.getElementById('imagePath').style.display='block';
							document.getElementById("imagePath").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="80" width="80">';
					 } else {
					 
					}
				}
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					opener.document.getElementById("searchResult").click();
					self.close();
		<%		}
				if(request.getAttribute("resStatus") != null) {
					String status1 	=	(String) request.getAttribute("resStatus");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab Result', 
						message:  '<%=status1%>', 
						timeout:   3000 
					});
		<%		}%>		
				loadValues();
				$('.jqte-test').jqte();
			});
			
			// START Newly Added
		    function calculateBUNResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var ureaResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  urea  =   document.getElementById("testMatID"+i).value;
					if(urea=="LAB24000463"){//urea
						ureaResult  =   document.getElementById("manualresult"+i).value;
					}
					if(urea=="LAB24000128"){
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000128" && ureaResult!=""){ //BUN
					document.getElementById("manualresult"+j).value=(parseFloat(ureaResult)/2.14).toFixed(2);
					resultTest1(j);
				}
			}
			
			function calculateGlobulinResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var tpResult = "";
				var ablResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB24000443"){ //Total Protein
						tpResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000417"){ //Albumin
						ablResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000242"){ //result test Globulin
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000242" && tpResult!="" && ablResult!=""){ //BUN
					document.getElementById("manualresult"+j).value = (parseFloat(tpResult)-parseFloat(ablResult)).toFixed(2);
					resultTest1(j);
				}
			}
			
			function calculateVLDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var triResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB24000453"){ //Triglycerides 
						triResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000173"){ //VLDL
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000193" && triResult!=""){ //VLDL
					document.getElementById("manualresult"+j).value = (parseFloat(triResult)/5).toFixed(2);
					resultTest1(j);
				}
			}
			
			function calculateCHOLBYHDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var cholResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB24000170"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000172"){ //Cholesterol
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24001656"){ //result test CHOL/HDL Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000194" && hdlResult!="" && cholResult!=""){ //CHOL/HDL Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)/parseFloat(hdlResult)).toFixed(2);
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
			
			function calculateAGRatioResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var albResult = "";
				var gloResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB24000417"){ //Albumin
						albResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000242"){ //Globulin (Calculated)
						gloResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24001670"){ //result test A/G Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24001670" && albResult!="" && gloResult!=""){ //A/G Ratio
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
					if(testName=="LAB24000172"){ //Cholesterol[Cholesterol Serum]
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000170"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000173"){ //VLDL
						vldlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB24000171"){ //result test LDL 
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LAB24000171" && hdlResult!="" && vldlResult!="" && cholResult!=""){ //LDL
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)-parseFloat(hdlResult)- parseFloat(vldlResult)).toFixed(2);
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
			function genericFun(i,pos){
				calculateBUNResult(i,'');
				calculateGlobulinResult(i,'');
				calculateLDLResult(i,'');
				calculateAGRatioResult(i,'');
				calculateVLDLResult(i,'');
				calculateCHOLBYHDLResult(i,'');
				calculateLDLBYHDLResult(i,'');
				resultTest(i,pos);
			}
			
			// END Newly Added
			function resultTest(i,pos){
			    var paramValue  =   document.getElementById('paramLength'+i).value;
			    var result	    =	document.getElementById('manualresult'+i).value;
				//alert($.isNumeric(result));				
				if(result!=""){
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
							//alert("--value1---"+value1);
							//alert("--value2---"+value2);
							//alert(document.getElementById('prefix'+i+""+z).innerHTML);
							if(document.getElementById('prefix'+i+""+z).innerHTML == "Normal" || document.getElementById('prefix'+i+""+z).innerHTML == "normal"){
								if(value1!="" && value2!=""){
									if(operators[op1](Number(result), Number(value1)) && operators[op2](Number(result), Number(value2))){
										document.getElementById('manualresult'+i).style.color="black";
										document.getElementById('prefixtype1'+i).value = "N";
										if(pos==''){
											//alert("Normal Result");
										}
										
									}else{
										document.getElementById('manualresult'+i).style.color="red";
										if(pos==''){
											//alert("Abnormal Result");
										}	
									}
								}else {
									if(value1!="" && value2==""){
										if(operators[op1](Number(result), Number(value1))){
											document.getElementById('manualresult'+i).style.color="green";
											document.getElementById('prefixtype1'+i).value = "N";
										} else {
											document.getElementById('manualresult'+i).style.color="red";
											if(pos==''){
												//alert("Abnormal Result");
											}	
										}
									}
								}
							}else if(document.getElementById('prefix'+i+""+z).innerHTML == "critical"){
								if(value1!="" && value2!=""){
									if(operators[op1](Number(result), Number(value1))){
										document.getElementById('manualresult'+i).style.color="red";
										document.getElementById('prefixtype1'+i).value = "L";
										return alert("Critical Lower");
									}else if(operators[op2](Number(result), Number(value2))){
										document.getElementById('manualresult'+i).style.color="red";
										document.getElementById('prefixtype1'+i).value = "H";
										return alert("Critical Higher");
									}
								} else {
									if(value1!="" && value2==""){
										if(operators[op1](Number(result), Number(value1))){
											document.getElementById('manualresult'+i).style.color="green";
											document.getElementById('prefixtype1'+i).value = "N";
										} else {
											document.getElementById('manualresult'+i).style.color="red";
											if(pos==''){
												alert("Critical Result");
											}	
										}
									}
								}
							}
						} 
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Enter Result', 
						timeout:   3000 
					});
				}           
		    }
			
			function validationCheck(){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				var flag		=	false;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckID'+i).checked) {
						$('#manualresult'+i).addClass('validate[required]');
						flag	=	true;
					}else{
						$('#manualresult'+i).removeClass('validate[required]');
					}
				}
				if(flag){
					return true;
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One Service', 
			        timeout:   3000 
			    });
				return false;
			}
			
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
			
			function microFun(ival){
				if(document.getElementById('checkStatus'+ival).checked){
					document.getElementById(ival+'orgAntiBioID').style.display	=	'table-row';
				}else{
					document.getElementById(ival+'orgAntiBioID').style.display	=	'none';
				}
			}
			
			function labTemplateResult(labResultId){
			    var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			    var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		    }
			
			//referece code taken from ipdPackagePayerRate.jsp for ajax call
			function getAntibiotics(itr){
				var len = document.getElementById('orgaAntiTblLength'+itr).value;
				organCodeVar = document.getElementById("organismId"+itr).value;
				var flag=true;
				if(organCodeVar == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Select Organism', 
						timeout:   3000 
					});
					return false;
				}
				for(var i=1;i<=len;i++){
					if(document.getElementById("organCode"+itr+""+i).value==organCodeVar){
					    flag=false;
					}
				}
				if(flag){
					$.ajax({
							type: "POST",
							url: "labajaxmicro.do?dispatch=getOrgAntibioticsList&organismCode="+organCodeVar,
							dataType:"json",
							success: function(data){
								if(data.Messages.length){
									var flag=true;
									$.each(data.Messages, function(s,mainData){
										document.getElementById("antibioticId"+itr).value=mainData.antibioticsCode;
										document.getElementById("antidesc"+itr).value=mainData.antibioticsDesc;
										addOrganismAntibiotic(itr,"fectch");
																			
									});
								}
							}
					});
			    }else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Antibiotics Already Fetched For This Organism', 
						timeout:   3000 
					});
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
                    
                    var len = document.getElementById('orgaAntiTblLength'+itr).value;
				    var flag=true;
					for(var i=1;i<=len;i++){
						if(document.getElementById("organCode"+itr+""+i).value==organCodeVar && document.getElementById("antiID"+itr+""+i).value==antiCodeVar){
							flag=false;
							break;
						}
				    }
					if(!flag){
					    jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab', 
							message:  'Antibiotic Already Mapped to this Organism', 
							timeout:   3000 
						});
						return false;
					}
				}
				
				if(saveVal=="fectch"){
				    organCodeVar = document.getElementById("organismId"+itr).value;
					var organCodeVar1 = document.getElementById("organismId"+itr);
					organCodeDesc	= 	organCodeVar1.options[organCodeVar1.selectedIndex].text; 
                    
                    antiCodeVar = document.getElementById("antibioticId"+itr).value;
					antiCodeDesc	= 	document.getElementById("antidesc"+itr).value;					
				}
				
				var tbl 		= 	document.getElementById('organismAntibioTbl'+itr);
				var lastRow 	= 	document.getElementById('orgaAntiTblLength'+itr).value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				//alert(iteration);
				var cell11 		= 	row.insertCell(0);
				var el111 		= 	document.createElement('input');
				el111.type 		= 	'checkbox';
				el111.name 		= 	'labcheckIDMicro' +itr +''+ iteration;
				el111.id 		= 	'labcheckIDMicro' +itr +''+ iteration;
			    el111.checked 	= true;
				cell11.appendChild(el111);
				
				var cell0 		= 	row.insertCell(1);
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
				
				var cell1 		=	row.insertCell(2);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'hidden';
				el1.name 		= 	'antiID'+itr +''+iteration;
				el1.id 			= 	'antiID' +itr+''+iteration;
				el1.value		=	antiCodeVar;
				cell1.appendChild(el1);	
				
				var el10A 		= 	document.createElement('label');
				el10A.name 		= 	'antibioticDesc' +itr +''+ iteration;
				el10A.id 		= 	'antibioticDesc' +itr +''+ iteration;
				el10A.innerHTML	=	antiCodeDesc;
				cell1.appendChild(el10A);
				
				/* var cell5 		= 	row.insertCell(3);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'antibioResult'+itr  + iteration;
				el5.id 			= 	'antibioResult'+itr  + iteration;
				el5.size		=	50;
				el5.className	=	'input_field_mdropdown validate[required]' ;
				cell5.appendChild(el5); */
				//added by varshini for Result dropdown field
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('SELECT') ;
				el5.name = 'antibioResult'+itr + iteration;
				el5.id = 'antibioResult'+itr + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption) 
				var objOption = document.createElement('option') ;  
				objOption.text="Sensitive"; 
				objOption.value="S";
				el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ; 
				objOption1.text="Moderately Sensitive"; 
				objOption1.value="MS";
				el5.options.add(objOption1) 
				var objOption2 = document.createElement('option') ; 
				objOption2.text="Resistant"; 
				objOption2.value="R";
				el5.options.add(objOption2) 
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(4);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'micResult'+itr  + iteration;
				el6.id 			= 	'micResult' +itr + iteration;
				el6.size		=	50;
				el6.className	=	'input_field_mdropdown validate[optional]' ;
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
			function refresh(){
				location.reload();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Lab Result Save</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labresultentrysave.do" method="post"  enctype="multipart/form-data">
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
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 1px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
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
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 1px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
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
									<th width="2%">Check All<input type="checkbox"  name="labcheckAll" id="labcheckAll" onclick="checkAll();" checked /></th>
									<th style="display:none">OrderID</th>
									<th style="display:none" >Barcode</th>
									<th style="display:none">Panel Name</th>
									<th style="display:none">Group Name</th> 
									<th>Test Name</th>
									<%if(request.getAttribute("finalStatus")!=null && request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")){ %>
									<th>Repeats</th>
									<%}%>
									<th width="10%">Previous Result Date</th> 
									<th>Previous Result</th>
									<th>Results<span class="mandatory" >*</span></th> 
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
									<th>Units</th>
									<th style="display:none">Parameter</th> 
									<th style="display:none">Machine Result<span class="mandatory" >*</span></th>
									<th>Y/N<br><label style="font-size:11">for Microbiology</label></th>
									<th>Generated By</th> 
								</tr>
								
			<%					String comments		=	"";
			                    String remarks      =   "";
			                    String sampleStatus = "";
								if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
									ArrayList	labList	=	(ArrayList)request.getAttribute("resultlabList");	
									if(labList.size()>0){
										int i = 1;
										Iterator it = labList.iterator();
										while(it.hasNext()){
											String orderId	=	"";
											String barcodeId=	"";
											String panel	=	"";
											String group	=	"";
											String test		=	"";
											String sampleId =	"";
											String resultId =	"";
											String paramName=	"";
											String resultType=	"";
											String machineResult=	"";
											String manualresult =	"";
											String qualitativeResult = "";
											String generatedBy  =	"";
											String uomDesc		=	"";
											String value1		=	"";
											String value2		=	"";
											String preResult	=	"";
											String testMatID	=	"";
											String preResultDate=	"";
											String preResultId  =   "";
											int testId          = 0;
											LabResultMcTbl resultVO= (LabResultMcTbl)it.next(); 
											if(resultVO.getResultId()!= null){
												resultId	=	resultVO.getResultId().toString();
											}
											if(resultVO.getLabSampleMcTbl()!= null){
												sampleId	=	resultVO.getLabSampleMcTbl().getSampleId().toString();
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
											if(resultVO.getManualResult()!=null){
												manualresult =	resultVO.getManualResult();
											}else if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){
												qualitativeResult = resultVO.getMasterTestParametersTbl().getQualitativeResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
											}
											if(resultVO.getComments()!=null){
												comments	 =	resultVO.getComments();
											}
											if(resultVO.getRemarks()!=null){
												remarks	 =	resultVO.getRemarks();
											}
											if(resultVO.getPreviousResult()!=null){
												preResult =	resultVO.getPreviousResult();
											}
											if(resultVO.getPreResultId()!=null){
											    preResultId = resultVO.getPreResultId();
											}
											if(resultVO.getPreviousDate()!=null){
												preResultDate =	resultVO.getPreviousDate();
											}
											if(resultVO.getGeneratedBy()!=null){
												generatedBy	 =	resultVO.getGeneratedBy();
											}%>
										<tr>
											<td width="2%"><input type="checkbox"  name="labcheckID<%=i%>" id="labcheckID<%=i%>" checked />
												<input type="hidden"    name="sampleId<%=i%>" id="sampleId<%=i%>" value="<%=sampleId%>"/>
												<input type="hidden"    name="resultId<%=i%>" id="resultId<%=i%>" value="<%=resultId%>"/>
												<input type="hidden"    name="testMatID<%=i%>" id="testMatID<%=i%>" value="<%=testMatID%>"/>
											</td>
											<td style="display:none"><%=orderId%></td>
											<td style="display:none"><%=barcodeId%></td>
											<td style="display:none"><%=panel%></td>
											<td style="display:none"><%=group%></td> 
											<td><%=test%></td>
											<%if(request.getAttribute("finalStatus")!=null && request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")){ %>
											 <td width="2%"><input type="radio"  name="retestID<%=i%>" id="retestID<%=i%>" onclick="retestDetails('<%=i%>','<%=resultId%>')"/></td>
											<%}%>
											<td><%=preResultDate%></td>
											<td><a href=javascript:labTemplateResult('<%=preResultId%>')>PreResult</a></td>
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
																		<textarea  rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" ></textarea>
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
																		<textarea rows="5" cols="40"  name="manualresult<%=i%>" id ="manualresult<%=i%>" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
														<script>
															var tempHistory2 = '<%=quyRest%>';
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
																		<textarea rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
								<%					}
												}else if(resultType.equalsIgnoreCase("Editor")){ 
													if(resultVO.getManualResult()!= null){ %>
								                        <a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>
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
							    <%					} else if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){
								                         Hashtable ht1		= 	util.getAllLabParamList(testId);
														ArrayList listOfIds =	(ArrayList)ht1.get("Ids");
														if(listOfIds.size()>1){ %>
															<table >
																<tr><td>
																	<select id="testId" name="testId" class="input_field_mdropdown validate[required]" onchange="getTemplateData(this.value,'<%=i%>')">
																		<option value="">Select</option>
																		<% try {
																			int id				=	0; 
																			String desc			=	"";
																			if(listOfIds != null) {
																				for(int k=0;k<listOfIds.size();k++) {
																					id 			= 	Integer.parseInt(listOfIds.get(k).toString());
																					desc 		= 	ht1.get(id).toString();	%>
																					<option value="<%=id%>"> <%=desc%></option>					 
													<%							}
																			} 
																		} catch(Exception ex) {
																			ex.printStackTrace();
																		} 	%>
																	</select></td>
																	<td><a href="javascript:refresh();" ><b>Refresh</b></a></td>
																</tr>
															</table>									
													<%  } %>
														<a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-33px;">	
															<table id="templateTable" width="100%">
																<tr>
																    <% if(listOfIds.size()>1){ %>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"></textarea>
																	</td>
																	<%}else{ %>
																	<td>
																	    <textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"><%=qualitativeResult%></textarea>	
																	</td>	
																<%  } %>
																</tr>
																<tr>
																    <td>
																	  <input type="button" value="Draft" onclick="$(tempId<%=i%>).hide()" />
																    </td>
															    </tr>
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
													<input type="text" size="5" maxlength="10"  name="manualresult<%=i%>" id="manualresult<%=i%>"   value="<%=manualresult%>" onkeyup="genericFun('<%=i%>','');" onBlur="resultTest('<%=i%>','onload');" class="validate[required]" />
													<input type="hidden" name="prefixtype1<%=i%>" id="prefixtype1<%=i%>" value=""/>
								<%				} 	%>
											</td>
											<% if(resultType.equalsIgnoreCase("Value")){ %>
											<td>
												<table width="100%" border="0">
							<%						ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
													if(finalParamList!=null){
														Iterator finalItr =	finalParamList.iterator();
														int z = 0;
														while (finalItr.hasNext()) {
															ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();
															if(paramObj.getValue1()!=null && !paramObj.getValue1().equals(""))
																value1 = paramObj.getValue1().toString();
															if(paramObj.getValue2()!=null && !paramObj.getValue2().equals(""))
																value2 = paramObj.getValue2().toString();
															%>
															<tr border="1" id="criticalHide<%=i%><%=z%>">
																<td style="display:none" align="center" width="20%">
																	<% if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){ %>
																		<label id="prefixDesc<%=i%><%=z%>" name="prefixDesc<%=i%><%=z%>"  value="" ><%=paramObj.getPrefixDesc()%></label>
																	<% }else{ %>  
																		<label id="prefixDesc<%=i%><%=z%>" name="prefixDesc<%=i%><%=z%>"  value="" ></label> 
																	<% } %>
																	<label id="prefix<%=i%><%=z%>" style="display:none" name="prefix<%=i%><%=z%>"  ><%=paramObj.getPrefix()%></label>
																</td>
																<td style="display:none" align="center" width="10%">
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
																<td style="display:none" align="center" width="10%">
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
																
																<td align="center" width="30%">
																<%	if(paramObj.getValue1()!=null){	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"><%=paramObj.getOperator3()%></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ><%=paramObj.getValue1()%></label>
																<%	}else{	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ></label>
																<%	}%>
																</td>
																<td align="center" width="30%">
																<%	if(paramObj.getValue2()!=null){	%>
																		<label id="oper2<%=i%><%=z%>"  name="oper2<%=i%><%=z%>"   value="" style="display:none" ><%=paramObj.getOperator4()%></label>
																		<label id="value2<%=i%><%=z%>" name="value2<%=i%><%=z%>"  value="" ><%=paramObj.getValue2()%></label>
																<%	}else{	%>
																		<label id="oper2<%=i%><%=z%>"  name="oper2<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value2<%=i%><%=z%>" name="value2<%=i%><%=z%>"  value="" ></label>
																<%	}%>	
																</td>
															</tr>
															<% if(paramObj.getPrefix()!=null && paramObj.getPrefix().equals("critical")){ %>
																<script>
																	document.getElementById("criticalHide<%=i%><%=z%>").style.display		=	"none";
																</script>
														<%		} 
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
											<td style="display:none"><%=paramName%></td> 
											<td style="display:none"><%=machineResult%>
												<input type="hidden" value="<%=machineResult%>" name="machineResult<%=i%>" id="machineResult<%=i%>">
											</td>
											<td>
											<%if(resultVO.getMicrocheck()!=null && (byte)resultVO.getMicrocheck()==1){%>
												<input type="checkbox"  name="checkStatus<%=i%>" id="checkStatus<%=i%>"  checked="true" onclick="microFun('<%=i%>');"/>
											<%}else{ %>
												<input type="checkbox"  name="checkStatus<%=i%>" id="checkStatus<%=i%>" onclick="microFun('<%=i%>');"/>
											<%}%>
											</td>
										<!-- <td><input type="text"    name="comments<%=i%>" id="comments<%=i%>"/></td> -->
											<td><%=generatedBy%></td>
										</tr>
										<tr id="<%=i%>orgAntiBioID" style="display:none">
											<td colspan="13">
												<div>
													<table width="100%">
														<tr>
															<td>Organism <select class="input_field_mdropdown" id="organismId<%=i%>" name="organismId<%=i%>">            
																	<option value="">Select</option>
																	<% 	try{
																			Hashtable ht = util.getOrganismCodeList();  
																			ArrayList listOfIds =(ArrayList)ht.get("Ids");
																			String id=""; 
																			String desc="";
																			for(int j=0;j<listOfIds.size();j++){
																				id 			= 	listOfIds.get(j).toString();
																				desc = ht.get(id).toString(); %>
																				<option value="<%=id%>"> <%=desc%></option>
																	<%      }	
																		}catch(Exception ex){
																			ex.printStackTrace();
																		}	 %>									  
																</select>
																<input type="button" id="search" name="search" value="GetAntibiotics" onClick="getAntibiotics('<%=i%>')">
															</td>
														</tr>
														<tr>
															<td>Antibiotic  <select class="input_field_mdropdown" id="antibioticId<%=i%>" name="antibioticId<%=i%>">            
																	<option value="">Select</option>
																	<% 	try{
																			Hashtable ht = util.getAntibioticCodeList();  
																			ArrayList listOfIds =(ArrayList)ht.get("Ids");
																			String id=""; 
																			String desc="";
																			for(int j=0;j<listOfIds.size();j++){
																				id 			= 	listOfIds.get(j).toString();
																				desc = ht.get(id).toString(); %>
																				<option value="<%=id%>"> <%=desc%></option>
																	<%      }	
																		}catch(Exception ex){
																			ex.printStackTrace();
																		}	 %>									  
																</select>
																<input type="hidden" name="antidesc<%=i%>" id="antidesc<%=i%>" value="" />
															</td>
														</tr>
														<tr>
															<td><input type="button" name="addButton<%=i%>" id="addButton<%=i%>" value="ADD" onclick="addOrganismAntibiotic('<%=i%>','save');"/><td/>
														</tr>
														<tr>
															<td width="100%">
																<table width="100%" id="organismAntibioTbl<%=i%>" border="1">
																	<tr class="hder">
																		<td>Check</td>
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
															LabOrganResultTbl labObj = (LabOrganResultTbl) finalLabItr.next(); %>
															addOrganismAntibiotic('<%=i%>','');
														<%  if(labObj.getLabOrganResultId()!=null){ %>
																document.getElementById("labOrgAntiID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getLabOrganResultId()%>';
																document.getElementById("labcheckIDMicro<%=i%><%=z%>").checked = true;
														<%  }if(labObj.getLabResultMcTbl()!=null){ %>
																document.getElementById("labOrgResultID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getLabResultMcTbl().getResultId()%>';
														<%  }if(labObj.getMasterOrganismTbl()!=null){ %>
																document.getElementById("organCode<%=i%><%=z%>").value	 	 = 	'<%=labObj.getMasterOrganismTbl().getOrganismCode()%>';
																document.getElementById("organDesc<%=i%><%=z%>").innerHTML	 = 	'<%=labObj.getMasterOrganismTbl().getOrganismDesc()%>';
														<%  }if(labObj.getMasterAntibioticsTbl()!=null){ %>
																document.getElementById("antiID<%=i%><%=z%>").value	 	 = 	'<%=labObj.getMasterAntibioticsTbl().getAntibioticsCode()%>';
																document.getElementById("antibioticDesc<%=i%><%=z%>").innerHTML	 = 	'<%=labObj.getMasterAntibioticsTbl().getAntibioticsDesc()%>';
														<%  }if(labObj.getResult()!=null){ %>
																document.getElementById("antibioResult<%=i%><%=z%>").value	 	 = 	'<%=labObj.getResult()%>';
														<%  }if(labObj.getMic()!=null){ %>
																document.getElementById("micResult<%=i%><%=z%>").value	 	 = 	'<%=labObj.getMic()%>';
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
						<tr>
							<td align="right">
								<table width="100%">
								    <tr>
									   <td align="right">Sample Status</td>
										<td><select name="sampleStatus" id="sampleStatus">
												<%
												   String id=""; String desc="";
												  Enumeration en = hts.keys();
                                                   while(en.hasMoreElements()){
													 id = en.nextElement().toString();
											         desc = hts.get(id).toString();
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
										<td align="right"  width="79%">Comments<input type="text" size="50" maxlength="100"  name="comments" id="comments" value="<%=comments%>"/></td>
										<td>
										<% 	if(request.getAttribute("authDisp")!= null && request.getAttribute("authDisp").toString().equalsIgnoreCase("Result Authorized")){  
											} else if(request.getAttribute("resultRecord")!= null && request.getAttribute("resultRecord").toString().equalsIgnoreCase("Acknowledged")){ %>
										        <input type="submit" id="recordResult" name="recordResult" class="addPointerEvents" value="Record Result" onclick="set('recordResult');return validationCheck();" />
										<%	}else{ %>
												<input type="submit" id="saveResult" name="saveResult" class="addPointerEvents" value="Save Result" onclick="set('saveResultMicro');return validationCheck();" />
												<input type="submit" id="cancelResult" name="cancelResult" class="addPointerEvents" value="Cancel Result" onclick="set('cancelResult');return validationCheck();" /> 
										<%  } %>
										</td>
										
									</tr>
									
									<tr>
									    <td align="left"> <textarea name="remarks" id="remarks" rows="10" maxlength="1000" cols="50" placeholder="Enter Remarks here..." ><%=remarks%></textarea></td>
									</tr>
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="recordStatus"  name="recordStatus" />
								<input type="hidden" id="serviceRenId" name="serviceRenId" value='<%=request.getAttribute("serviceRenId")%>' />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>