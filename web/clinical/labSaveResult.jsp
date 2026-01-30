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
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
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
          int port                =        request.getLocalPort();%>
			function set(target) {
				/*$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 7000)*/
				if(target=="recordResult"){
					document.saveForm.recordStatus.value="1";
					target="saveResult";
				}else if(target=="saveResult"){
					document.saveForm.recordStatus.value="0";
					target="saveResult";
				}
				document.saveForm.dispatch.value	=	target;	
				calculateForCBPAndHaemogram('','submit');
				
			}
			
			function getTemplateData(testId,index){
				$.ajax({
							type: "POST",
							url: "labajax.do?dispatch=getEditorTemplateData&testparamid="+testId,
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
				$('.addPointerEvents').on('click', function() {
					var formStatus = $('#saveForm').validationEngine('validate');
					if(formStatus){	
        // Disable the button
        $(this).prop('disabled', true).addClass('pointerEvents');

        // Remove the pointerEvents class after 7 seconds
        setTimeout(() => {
            $(this).removeClass('pointerEvents').prop('disabled', false);
        }, 7000);
					}
    });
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
				<%	if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
					ArrayList labList	=	(ArrayList)request.getAttribute("resultlabList");%>
					listSize = '<%=labList.size()%>';
			<%	}%>
			
				if(listSize>0){
					for (i=1;i<=listSize;i++){
						while(document.getElementById("manualresult"+i) != null && document.getElementById("manualresult"+i).value.indexOf('?') != -1){
							document.getElementById("manualresult"+i).value = document.getElementById("manualresult"+i).value.replace('?', '&nbsp;');
						}
					}
				}
				$('.jqte-test').jqte();
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				for(var i=1;i<=totalTest;i++){
					resultTest1(i);
				}
				
			});
			
			// START Newly Added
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
			
			function calculateLDLBYHDLResult(j,val){
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var hdlResult = "";
				var ldlResult = "";
				for(var i=1;i<=totalTest;i++){
				    var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=="LAB21000025"){ //HDL cholestrol
						hdlResult  =   document.getElementById("manualresult"+i).value;
					}
					if(testName=="LAB21000119"){ //LDL Cholesterol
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
					if(finalResult<100){
						document.getElementById('manualresult'+j).style.color="red";
					}
					resultTest1(j);
				}
			}
			
			function calculateForCBPAndHaemogram(j,val){
			
				var totalTest  =   document.getElementById('containerDetailsTblLength').value;
				var finalResult = 0;
				var sumTestVal = 0;
				var testNameForCBPAndHaemogram  =   "";
				if(j != null && j != ''){
					resultTest1(j);
					testNameForCBPAndHaemogram = document.getElementById("testMatID"+j).value;
				}
				var formStatus = false;
				if(val == 'submit' || testNameForCBPAndHaemogram=='LAB23000006' || testNameForCBPAndHaemogram=='LAB23000015' || testNameForCBPAndHaemogram=='LAB23000007' || testNameForCBPAndHaemogram=='LAB23000008' || testNameForCBPAndHaemogram=='LAB24000016'){
					
				for(var i=1;i<=totalTest;i++){
					var  testName  =   document.getElementById("testMatID"+i).value;
					if(testName=='LAB23000006' || testName=='LAB23000015' || testName=='LAB23000007' || testName=='LAB23000008' || testName=='LAB24000016'){
						if(document.getElementById("manualresult"+i).value != ''){
					
					//  parseFloat to allow decimals
					var inputVal = parseFloat(document.getElementById("manualresult"+i).value);

					if(isNaN(inputVal) || inputVal < 0){
						jQuery.blockUI({ 
							theme: true, 
							title: 'Lab', 
							message: 'Invalid value entered.', 
							timeout: 3000 
						});
						document.getElementById("manualresult" + i).value = '';
						return false;
					}

					sumTestVal = sumTestVal + inputVal;

					// Block if sum exceeds 100
					if(sumTestVal > 100){
						jQuery.blockUI({ 
							theme: true, 
							title: 'Lab', 
							message: 'Differentiate count should be 100', 
							timeout: 3000 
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
				
			/* function dfCount(i,val) {
				var count = 0;
				var a     = 0;	
				if(document.getElementById("diffCount").value == " " ) {
				}else {
				  a =  document.getElementById("diffCount").value;
				}
				count = document.getElementById("manualresult"+i).value;
				count = Number(a)+Number(count);
							
				if(count >100) {
				  var str = document.getElementById("diffCount").value;
				  var result = str.fontcolor("red");
				  document.getElementById("demo").innerHTML  = result;	
				  
				}else {
				  document.getElementById("diffCount").value= count;	
				  var str = document.getElementById("diffCount").value;
				  var result = str.fontcolor("black");
				  document.getElementById("demo").innerHTML  = result;			  
				}
			}  */
			
			
			function dfCount(i,val) {
				console.log("====>i1##"+i+"val??"+val);
				var count = 0;
				var a     = 0;	
				if(document.getElementById("diffCount").value == " " ) {
				}else {
				  a =  document.getElementById("diffCount").value;
				}
				if (i<=13) {
				 // count5 = document.getElementById("manualresult"+5).value;
				  count6 = document.getElementById("manualresult"+6).value;
				  count7 = document.getElementById("manualresult"+7).value;
				  count8 = document.getElementById("manualresult"+8).value;
				  count9 = document.getElementById("manualresult"+9).value;
				  count10= document.getElementById("manualresult"+10).value;
				  count11= document.getElementById("manualresult"+11).value;
				  count12= document.getElementById("manualresult"+12).value;
				  count13= document.getElementById("manualresult"+13).value;
				  
				  count  = Number(count6)+Number(count7)+Number(count8)+Number(count9)+Number(count10)+Number(count11)+Number(count12)+Number(count13);
				  document.getElementById("diffCount").value=count;
				  console.log("====>i2##"+i+"val??"+val);
				}
							
				if(count >100) {
				  var str = document.getElementById("diffCount").value;
				  var result = str.fontcolor("red");
				  document.getElementById("demo").innerHTML  = result;	
				}else {
				  document.getElementById("diffCount").value= count;	
				  var str = document.getElementById("diffCount").value;
				  var result = str.fontcolor("black");
				  document.getElementById("demo").innerHTML  = result;			  
				}
			} 
			
			function difCount(i,pos) {				
				if((i== 6 && pos==2607) || (i== 7 && pos==2608) || (i== 8 && pos==2609) || (i== 9 && pos==2610) || (i== 10 && pos==2611)|| (i== 11 && pos==2648) || (i== 12 && pos==2615) || (i== 13 && pos==2649) ) {
				  dfCount(i,'pos');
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
				calculateBilrubinIndirect(i,'');
				calculateCellsCounted(i,'');
				calculateForCBPAndHaemogram(i,'onLoad');
				calculateBunCreatatinineRatioResult(i,'');
				resultTest(i,pos);
				 /* if((i== 5 && pos==2072)|| (i== 6 && pos==2607) || (i== 7 && pos==2608) || (i== 8 && pos==2609) || (i== 9 && pos==2610) || (i== 10 && pos==2611)|| (i== 11 && pos==2648) || (i== 12 && pos==2615) || (i== 13 && pos==2649) ) {
				   dfCount(i,'pos');
				}  */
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

				if(document.getElementById("testMatID"+j).value=="LAB24000015" && bunresult!="" && createnine!="" && parseFloat(createnine) !== 0){ //BUN/Creatinine
					document.getElementById("manualresult"+j).value=(parseFloat(bunresult)/parseFloat(createnine)).toFixed(2);
					resultTest1(j);
				}
				
			}
			function resultTest1(i){
				var paramValue  =   "";
				var result	    =	"";
				if(document.getElementById('paramLength'+i)!=null)
			    	paramValue  =   document.getElementById('paramLength'+i).value;
				if(document.getElementById('manualresult'+i)!=null)
			    	result	    =	document.getElementById('manualresult'+i).value;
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
			// END Newly Added
			function resultTest(i,pos){
				var paramValue  =   "";
				var result	    =	"";
				if(document.getElementById('paramLength'+i)!=null)
			    	paramValue  =   document.getElementById('paramLength'+i).value;
				if(document.getElementById('manualresult'+i)!=null)
			    	result	    =	document.getElementById('manualresult'+i).value;
				
				//alert(result);				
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
							if(document.getElementById('prefix'+i+""+z).innerHTML == null || document.getElementById('prefix'+i+""+z).innerHTML == ''){
								document.getElementById('prefix'+i+""+z).innerHTML = "normal";
							}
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
									if(!(operators[op1](Number(result), Number(value1)))){
										document.getElementById('manualresult'+i).style.color="red";
										document.getElementById('prefixtype1'+i).value = "L";
										return alert("Critical Lower");
									}else if(!(operators[op2](Number(result), Number(value2)))){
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
				}           
		    }
			
			function validationCheck(){
				var formStatus = $('#saveForm').validationEngine('validate');
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				var flag		=	false;
				var finalResult = 0;
				for(var i=1;i<=tbllen;i++){
				    var  testId  =   document.getElementById("testMatID"+i).value;
					if(testId=='PA0651'){ //No of cells counted 
						finalResult	=	document.getElementById("manualresult"+i).value;
						if(finalResult>100){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Lab', 
								message:  'no of cells counted should not be more than 100', 
								timeout:   3000 
							});
							return flag;
						}
					}
				}
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckID'+i).checked) {
						$('#manualresult'+i).addClass('validate[required]');
						flag	=	true;
					}else{
						$('#manualresult'+i).removeClass('validate[required]');
					}
				}
				if(flag && formStatus){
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
			function removeQuotes(input){
				input.value = input.value.replace(/[\\"']/g,'');
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Lab Result Save</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labresultentrysave.do" method="post">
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
									<th>
										<table width="100%" border="0">
											<tr>Ref.Ranges</tr>
												<tr>
													<th style="display:none" width="20%">Prefix</th>
													<th style="display:none" width="10%">FromAge</th>
													<th style="display:none" width="10%">ToAge</th>
													<th width="30%">Low</th>
													<th width="30%">High</th>
													<!--<th width="10%">Suffix</th>-->
												</tr>
										</table>
									</th>
									<th>Units</th>
									<th style="display:none">Parameter</th> 
									<th style="display:none">Machine Result<span class="mandatory" >*</span></th>
									<th width="16%">Generated By</th> 
								</tr>
			<%					String comments		=	"";
			                    String remarks      =   "";
			                    String sampleStatus = "";
								String specimen     = "";
								String impression   = "";
				 String serviceRenderedId="";
				 String serviceRenId="";
				 if(request.getAttribute("serviceRenId")!=null) serviceRenId=request.getAttribute("serviceRenId").toString();
    EpisodeServiceRenderedTbl pdtt = (EpisodeServiceRenderedTbl) util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", serviceRenId, 0, 0L);
	
    String patientCat = "";
    if (pdtt != null && pdtt.getMsMatServiceHeaderSpTbl().getInterpretation() != null) {
        patientCat = pdtt.getMsMatServiceHeaderSpTbl().getInterpretation();
    }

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
											String value1		=	"";
											String value2		=	"";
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
											if(resultVO.getMasterTestParametersTbl()!=null){
												paramName	=	resultVO.getMasterTestParametersTbl().getParameterLongDesc();
											}
											if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
												resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
												//System.out.println("************************resultType***********************"+resultType);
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
														<div id="tempIdPre<%=i%>" style="display:none;position:absolute;margin-top:-33px;margin-left:-500px;">	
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
																		<textarea  rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" class="validate[required]" onBlur="difCount('<%=i%>','<%=testId%>');" oninput="removeQuotes(this)"></textarea>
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
																		<textarea rows="5" cols="40"  name="manualresult<%=i%>" id ="manualresult<%=i%>" class="validate[required]" onBlur="difCount('<%=i%>','<%=testId%>');" oninput="removeQuotes(this)"></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
														<script>
															var tempHistory2 = '<%=quyRest%>';
															//while(tempHistory2.contains('<br/>') ) {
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
																		<textarea rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" class="validate[required]" oninput="removeQuotes(this)" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>	
								<%					}
												}else if(resultType.equalsIgnoreCase("Editor")){ 
													if(resultVO.getManualResult()!= null){ %>
								                        <a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>                
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-20px;margin-left:-500px;">	
															<table id="templateTable" width="100%">
																
																<tr>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"  oninput="removeQuotes(this)"><%=manualresult%></textarea>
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
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test" onBlur="difCount('<%=i%>','<%=testId%>');" oninput="removeQuotes(this)"></textarea>
																	</td>
																	<%}else{%>
																	<td>
																	    <textarea name="manualresult<%=i%>" id ="manualresult<%=i%>"  class="jqte-test" onBlur="difCount('<%=i%>','<%=testId%>');" oninput="removeQuotes(this)"><%=qualitativeResult.replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "")%></textarea>	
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
								<%					} else{System.out.println("********varssss***---else***"); %>
								                        <a href="#" onclick="$(tempId<%=i%>).toggle();">Result Entry</a>
														<div id="tempId<%=i%>" style="display:none;position:absolute;margin-top:-33px;margin-left:-500px;">	
															<table id="templateTable" width="100%">
																<tr>
																	<td>
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test" onBlur="difCount('<%=i%>','<%=testId%>');" oninput="removeQuotes(this)"></textarea>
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
													<input type="text" size="5" maxlength="10"  name="manualresult<%=i%>" id="manualresult<%=i%>"   value="<%=manualresult%>" onkeyup="genericFun('<%=i%>','<%=testId%>'),difCount('<%=i%>','<%=testId%>');" onchange="validateResults('<%=i%>');" class="validate[required]" oninput="removeQuotes(this)" />
													<input type="hidden" name="prefixtype1<%=i%>" id="prefixtype1<%=i%>" value=""/>
								<%				} 	%>
											</td>
											<% if(resultType.equalsIgnoreCase("Value")){ %>
											<td>
												<table width="100%" border="0">
							<%	             	ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
													if(finalParamList!=null){
														Iterator finalItr =	finalParamList.iterator();
														int z = 0;
														while (finalItr.hasNext()) {
															ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();
															if(paramObj.getValue1()!=null && !paramObj.getValue1().equals("") && paramObj.getValue1() > 0)
																value1 = paramObj.getValue1().toString();
															if(paramObj.getValue2()!=null && !paramObj.getValue2().equals("") && paramObj.getValue2() > 0)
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
																<%	if(paramObj.getValue1()!=null && (paramObj.getValue1() > 0 || paramObj.getValue2() > 0)){	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"><%=paramObj.getOperator3()%></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ><%=paramObj.getValue1()%></label>
																<%	}else{	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ></label>
																<%	}%>
																</td>
																<td align="center" width="30%">
																<%	if(paramObj.getValue2()!=null && (paramObj.getValue1() > 0 || paramObj.getValue2() > 0)){	%>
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
											<td><%=generatedBy%><p id="demo"></p></td>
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
										<%-- <td align="right" width="80%">Comments<input type="text" size="70"   placeholder="This Comments will not display any where..Just for Internal Purpose" name="comments" id="comments" value="<%=comments%>"/></td> --%>
										<td align="right" width="38%">Comments</td><td> <textarea rows="5" cols="41"  placeholder="This Comments will not display any where..Just for Internal Purpose" name="comments" id="comments" maxlength="100" /><%=comments%></textarea>
										
										<% 	if(request.getAttribute("authDisp")!= null && request.getAttribute("authDisp").toString().equalsIgnoreCase("Result Authorized")){  
											} else if(request.getAttribute("resultRecord")!= null && request.getAttribute("resultRecord").toString().equalsIgnoreCase("Acknowledged")){ %>
										        <input type="button" id="recordResult" name="recordResult" class="addPointerEvents" value="Record Result" onclick="set('recordResult');return validationCheck();" />
										<%	}else{ %>
												<input type="button" id="saveResult" name="saveResult" value="Save Result" class="addPointerEvents" onclick="set('saveResult');return validationCheck();" />
												<input type="button" id="cancelResult" name="cancelResult" value="Cancel Result" onclick="set('cancelResult');return validationCheck();" /> 
										<%  } %>
										</td>
										
									</tr>
								<%  //Only for Cytology & Immuno histochemistry departments
								    if(deptId==1125 || deptId==1126){ %>
										<tr>
											<td align="left"  width="95%">Specimen :<textarea name="specimen" id="specimen" rows="5" cols="25" ><%=specimen%></textarea></td>
										</tr>
										<tr>
											<td align="left"  width="95%">Impression :<textarea name="impression" id="impression" rows="5" cols="25" ><%=impression%></textarea></td>
										</tr>
								<%  } %>
									<tr>
								<% if(request.getAttribute("interprettedlabList") != null && !request.getAttribute("interprettedlabList").equals("")) {%>
									    <td  align="right"> Interpretation </td><td><textarea name="remarks" maxlength="1000" id="remarks" rows="5" cols="41" placeholder="This Interpretation will display in Printouts"><%=remarks %></textarea></td>
								<%	}else{ %>
										  <td  align="right"> Interpretation </td><td><textarea name="remarks" maxlength="1000" id="remarks" rows="5" cols="41" placeholder="This Interpretation will display in Printouts"><%= patientCat%></textarea></td>
								<%	} %>
									</tr>
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="recordStatus"  name="recordStatus" />
								<input type="hidden" id="diffCount"  name="diffCount" />								
								<input type="hidden" id="serviceRenId" name="serviceRenId" value='<%=request.getAttribute("serviceRenId")%>' />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>