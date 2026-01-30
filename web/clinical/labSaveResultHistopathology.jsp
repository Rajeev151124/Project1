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
<%@ page import="org.apache.commons.codec.binary.Base64"%>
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
		<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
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
					target="saveResultHistopathology";
				}else if(target=="saveResultHistopathology"){
					document.saveForm.recordStatus.value="0";
					target="saveResultHistopathology";
				}
				document.saveForm.dispatch.value	=	target;	
			}
			
			function getTemplateData(testId,index){
				$.ajax({
							type: "POST",
							url: "labajaxhisto.do?dispatch=getEditorTemplateData&testparamid="+testId,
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
								System.out.println("+++++++++++photo++++++++++"+epiBean.getPatientDetailsTbl().getPhotoIdCard());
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
										<%//System.out.println("+++bed name++++"+bookBedBean.getMasterBedTbl().getBedName());
									}
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
										floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();%>
										document.getElementById("floor").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()%>';
										<%//System.out.println("+++floor name++++"+bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc());
									}
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null ){
										nursingStn	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();%>
										document.getElementById("nurstn").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
										<%//System.out.println("+++stn name++++"+bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
									}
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
					if(urea=="LMBC000090"){//urea
						ureaResult  =   document.getElementById("manualresult"+i).value;
					}
					if(urea=="LMBC000015"){
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000015" && ureaResult!=""){ //BUN
					document.getElementById("manualresult"+j).value=(parseFloat(ureaResult)/2.14).toFixed(2);
				}
			}
			
			function calculateGlobulinResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var tpResult = "";
				var ablResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000187"){ //Total Protein
						tpResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000002"){ //Albumin
						ablResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000165"){ //result test Globulin
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000165" && tpResult!="" && ablResult!=""){ //BUN
					document.getElementById("manualresult"+j).value = (parseFloat(tpResult)-parseFloat(ablResult)).toFixed(2);
				}
			}
			
			function calculateVLDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var triResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000087"){ //Triglycerides 
						triResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000193"){ //VLDL
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000193" && triResult!=""){ //VLDL
					document.getElementById("manualresult"+j).value = (parseFloat(triResult)/5).toFixed(2);
				}
			}
			
			function calculateCHOLBYHDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var cholResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000108"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000023"){ //Cholesterol
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000194"){ //result test CHOL/HDL Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000194" && hdlResult!="" && cholResult!=""){ //CHOL/HDL Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)/parseFloat(hdlResult)).toFixed(2);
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
				}
			}
			
			function calculateAGRatioResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var albResult = "";
				var gloResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000002"){ //Albumin
						albResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000165"){ //Globulin (Calculated)
						gloResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000190"){ //result test A/G Ratio
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000190" && albResult!="" && gloResult!=""){ //A/G Ratio
					document.getElementById("manualresult"+j).value = (parseFloat(albResult)/parseFloat(gloResult)).toFixed(2);
				}
			}
			
			function calculateLDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var cholResult = "";
				var vldlResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LMBC000023"){ //Cholesterol[Cholesterol Serum]
						cholResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000108"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000193"){ //VLDL
						vldlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LMBC000109"){ //result test LDL 
						j	=	i;
					}
				}
				if(document.getElementById("testMatID"+j).value=="LMBC000109" && hdlResult!="" && vldlResult!="" && cholResult!=""){ //LDL
					document.getElementById("manualresult"+j).value = (parseFloat(cholResult)-parseFloat(hdlResult)- parseFloat(vldlResult)).toFixed(2);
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
			
			function refresh(){
				location.reload();
			}
			function validateSize(file, fileID) {	
				var fileExtension = ['jpg', 'png', 'pdf'];
                if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) {
                	alert("Only jpg, png, pdf formats are allowed.");
                    document.getElementById(fileID).value=""; 
				}else {                       				
					var sizeInKB = file.files[0].size/1024; //Normally files are in bytes but for KB divide by 1024.
					var sizeLimit= 1000;
					if (sizeInKB >= sizeLimit) {
						alert("File size should not Exceeds more than 1 MB");
						document.getElementById(fileID).value="";
					} 			  
				}
			}
			
		</script>
		<script>
			function createThumbNailForDisplayImages(imag){
				alert(imag);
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
					<h3>Lab Result Save</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labresultentrysave.do" method="post" enctype="multipart/form-data">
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
									<%if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")){ %>
									<th>Repeats</th>
									<%}%>
									<th width="10%">Previous Result Date</th> 
									<th>Previous Result</th> 
									<th>Results<span class="mandatory" >*</span></th> 
									<th>Reference<label style="font-size:12">(Slide1)</label></th>
									<th>Reference<label style="font-size:12">(Slide2)</label></th>
									<th style="display:none">Parameter</th> 
									<th style="display:none">Machine Result<span class="mandatory" >*</span></th>
									<th width="16%">Generated By</th> 
								</tr>
								
			<%					String comments		=	"";
			                    String sampleStatus = "";
								String remarks      =   "";
								String specimen     = "";
								String impression   = "";
								int deptId          = 0 ;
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
											String preResult	=	"";
											String preResultDate=	"";
											String testMatID	=	"";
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
											if(resultVO.getSpecimen()!=null){
												specimen	 =	resultVO.getSpecimen();
											}
											if(resultVO.getImpression()!=null){
												impression	 =	resultVO.getImpression();
											}
											if(resultVO.getPreviousResult()!=null){
												preResult =	resultVO.getPreviousResult();
											}
											if(resultVO.getPreviousDate()!=null){
												preResultDate =	resultVO.getPreviousDate();
											}
											if(resultVO.getGeneratedBy()!=null){
												generatedBy	 =	resultVO.getGeneratedBy();
											} %>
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
											<%if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")){ %>
											 <td width="2%"><input type="radio"  name="retestID<%=i%>" id="retestID<%=i%>" onclick="retestDetails('<%=i%>','<%=resultId%>')"/></td>
											<%}%>
											<td><%=preResultDate%></td>
											<td>
								<% 				if(resultType.equalsIgnoreCase("Editor") && resultVO.getPreviousResult()!= null ){ %>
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
															while(tempHistory1.contains('<br') ) {
																tempHistory1 = tempHistory1.replace('<br/>', '\n');
																tempHistory1 = tempHistory1.replace('<br>', '\n');
															}
															document.getElementById('preresult<%=i%>').value =	tempHistory1;
														</script>
							    <%					} 
												}else { 	%>
													<%=preResult%>
								<%				} 	%>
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
													<select name="manualresult<%=i%>"  id="manualresult<%=i%>" class="input_field_mdropdown validate[required]" onBlur="resultTest('<%=i%>','onload');">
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
								                        <a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>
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
													<input type="text" size="5" maxlength="10"  name="manualresult<%=i%>" id="manualresult<%=i%>"   value="<%=manualresult%>" onBlur="genericFun('<%=i%>','');" class="validate[required]" />
													<input type="hidden" name="prefixtype1<%=i%>" id="prefixtype1<%=i%>" value=""/>
								<%				} 	%>
											</td>
								<%           if(resultVO.getImage1()!=null){
												byte[] imgd=Base64.encodeBase64(resultVO.getImage1()); %>
											<td width='20%' class='uploaddisp1' align="center"><a href='' title="Click To Zoom" class='disp'><img src="data:image/jpeg;base64,<%=new String(imgd)%>" alt='' /></a></td>
								<%			 }else{ %>
											 <td><input type="file" id="file<%=i-1%>" name ="uploads[<%=i-1%>]" onchange="validateSize(this, 'file<%=i-1%>')"/></td>
								<%			 } %>
								<%           if(resultVO.getImage2()!=null){
												byte[] imgd=Base64.encodeBase64(resultVO.getImage2()); %>
											<td width='20%' class='uploaddisp1' align="center"><a href='' title="Click To Zoom" class='disp'><img src="data:image/jpeg;base64,<%=new String(imgd)%>" alt='' /></a></td>
								<%			 }else{ %>
											<td><input type="file" id="fileZ<%=i-1%>" name ="imageUploads[<%=i-1%>]" onchange="validateSize(this, 'fileZ<%=i-1%>')"/></td>
								<%			 } %>
											<td style="display:none"><%=paramName%></td> 
							      
											<td style="display:none"><%=machineResult%>
												<input type="hidden" value="<%=machineResult%>" name="machineResult<%=i%>" id="machineResult<%=i%>">
											</td>
											<td><%=generatedBy%></td>
										</tr>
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
										<td align="right"  width="79%">Comments<input type="text" size="50" maxlength="100"  name="comments" id="comments" value="<%=comments%>"/></td>
										<td>
										<% 	if(request.getAttribute("authDisp")!= null && request.getAttribute("authDisp").toString().equalsIgnoreCase("Result Authorized")){
											}else if(request.getAttribute("resultRecord")!= null && request.getAttribute("resultRecord").toString().equalsIgnoreCase("Acknowledged")){ %>
									        <input type="submit" id="recordResult" name="recordResult" class="addPointerEvents" value="Record Result" onclick="set('recordResult');return validationCheck();" />
										<%	}else{ %>
												<input type="submit" id="saveResult" name="saveResult" class="addPointerEvents" value="Save Result" onclick="set('saveResultHistopathology');return validationCheck();" />
												<input type="submit" id="cancelResult" name="cancelResult" class="addPointerEvents" value="Cancel Result" onclick="set('cancelResult');return validationCheck();" /> 
										<%  } %>
										</td>
									</tr>
									<tr>
										<td align="left"  width="95%">Specimen :<textarea name="specimen" id="specimen" rows="5" cols="25" ><%=specimen%></textarea></td>
									</tr>
									<tr>
										<td align="left"  width="95%">Impression :<textarea name="impression" id="impression" rows="5" cols="25" ><%=impression%></textarea></td>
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