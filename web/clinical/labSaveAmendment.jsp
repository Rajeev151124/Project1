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
<%@ page import="javax.servlet.http.HttpSession"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">	
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script src="autocompleteManager/jquery-1.8.3.js"></script>
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script type="text/javascript" src="js/jquery-te-1.4.0.min.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-te-1.4.0.css">
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
		<script>
		<%	
		    String empCode ="";
		    HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user.getEmpDetailsTbl()!=null&&user.getEmpDetailsTbl().getMasterRoleTbl()!=null){
			    empCode = user.getEmpDetailsTbl().getEmpCode();
			}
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
			
			Hashtable<String,String> sampType = new Hashtable<String,String>();
			sampType.put("", "SELECT");
			sampType.put("URINE", "URINE");
			sampType.put("SWAB", "SWAB");
			sampType.put("BLOOD", "BLOOD");
			sampType.put("PUS", "PUS");
			sampType.put("STOOL", "STOOL");
			sampType.put("CATHETER TIP", "CATHETER TIP");
			sampType.put("SPUTUM", "SPUTUM");
			sampType.put("FNAC", "FNAC");
			sampType.put("FLUID", "FLUID");
			sampType.put("SLIDES", "SLIDES");
			sampType.put("TISSUE", "TISSUE");
			sampType.put("SERUM", "SERUM");
			sampType.put("PAP SMEAR", "PAP SMEAR");
			sampType.put("VAGINAL SMEAR", "VAGINAL SMEAR");
			sampType.put("VAULT SMEAR", "VAULT SMEAR");
			sampType.put("BRUSH AND WASH", "BRUSH AND WASH");
			sampType.put("IMPRINT", "IMPRINT");
			sampType.put("SCRAPINGS", "SCRAPINGS");
			sampType.put("SQUASH", "SQUASH");
			sampType.put("PLASMA", "PLASMA");
			sampType.put("WHOLE BLOOD(EDTA)", "WHOLE BLOOD(EDTA)");
			sampType.put("BMA", "BMA");
			sampType.put("BMBx", "BMBx");
			sampType.put("IPT-BONE MARROW", "IPT-BONE MARROW");
			sampType.put("FRESH TISSUE", "FRESH TISSUE");
			sampType.put("TISSUE IN FORMALIN", "TISSUE IN FORMALIN");
			sampType.put("TISSUE IN NS", "TISSUE IN NS");
			sampType.put("FFPE  BLOCKS", "FFPE  BLOCKS");
			sampType.put("UNSTAINED SLIDES", "UNSTAINED SLIDES");
			sampType.put("UNSTAINED SMEARS", "UNSTAINED SMEARS");
			sampType.put("CSF", "CSF");
			sampType.put("SEMEN", "SEMEN");
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			function labTemplateResult(labResultId){
			    var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			    var targetWin = window.open(url,'_blank','scrollbars=yes,width=700,height=600,left=150px,top=70px;');
		    }
			
			function loadValues() {
		<%		if(request.getAttribute("epBean") != null && !request.getAttribute("epBean").equals("")) {
					 epiBean = (EpisodeDetailsTbl)request.getAttribute("epBean");
					String fName	=	"";
					String lName	=	"";
					String episodeId=	"";
					String ptntId	=	"";
					String floorName="";
					String bedNo="";
					String nursingStn="";
					if(epiBean!=null){
						if(epiBean.getPatientDetailsTbl()!=null){ %>
							document.getElementById("patientId").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patId").value			=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
				<%			ptntId		=	epiBean.getPatientDetailsTbl().getPatientId();
						if(epiBean.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}
							if(epiBean.getPatientDetailsTbl().getLastName()!=null){
								lName	=	epiBean.getPatientDetailsTbl().getLastName();
							} %>
							document.getElementById("patName").innerHTML		=	'<%=fName+"  "+lName%>';
							document.getElementById("pName").value		=	'<%=fName+"  "+lName%>';
							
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
			}
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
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
				$('.jqte-test').jqte();
			});
			
			function resultTest(i){
			    var paramValue  =   document.getElementById('paramLength'+i).value;
			    var result	    =	document.getElementById('manualresult'+i).value;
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
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Enter Result', 
						timeout:   3000 
					});
				}           
		    }
			
			function validationCheck(pcount,state,empCode){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				var flag		=	false;
				// if(pcount>0 && state=="De-Authorize"&&(empCode!='01763'||empCode!='02908')){ 
				if(empCode=='02908' || empCode=='00023' || empCode=='01742'){
					//alert("----empCode----"+empCode);
				}else{
					 if(state!="De-Authorize"){ 
					// alert("----empCode----"+empCode);
							jQuery.blockUI( { 
										theme:     true, 
										title:    'Lab', 
										message:  'Print Already Issued', 
										timeout:   5000 
							});
							return flag;
						}
				}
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
					<h3>Lab Amendment Save</h3>    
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
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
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
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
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
									<th>Check All<input type="checkbox"  name="labcheckAll" id="labcheckAll" onclick="checkAll();" checked /></th>
									<th style="display:none">OrderID</th>
									<th style="display:none">Barcode</th>
									<th style="display:none">Panel Name</th>
									<th style="display:none">Group Name</th> 
									<th>Test Name</th>
									<th width="4%">Previous Result Date</th> 
									<th width="4%">Previous Result</th> 
									<th>Results</th>
                                    <th>Critical</th>									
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
									<th>De-Authorize<span class="mandatory" >*</span></th> 
									<th>Authorized By</th> 
								</tr>
								
			<%					String comments		=	"";
			                    String remarks      =  "";
			                    String sampleStatus = "";
								String sampleType = "";
			                    String ammendumresult = "";
								String resultType	=	"";
								String specimen     = "";
								String impression   = "";
								int deptId          = 0 ;
								Long printCount     = 0l;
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
											String qualitativeResult = ""; 
											String preResultDate=	"";
											String authorizedBy =	"";
											String uomDesc		=	"";
											String preResult	=	"";
											String preResultId  =   "";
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
												test 		=	resultVO.getMasterTestTbl().getTestDesc();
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
											}else if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getQualitativeResult()!=null){
												qualitativeResult = resultVO.getMasterTestParametersTbl().getQualitativeResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
											}
											if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")&&resultVO.getComments()!=null){
												comments	 =	resultVO.getComments();
											}else if(resultVO.getFinalComments()!=null){
												comments	 =	resultVO.getFinalComments();
											}
											if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Entered")&&resultVO.getRemarks()!=null){
												remarks	 =	resultVO.getRemarks();
											}else if(resultVO.getFinalRemarks()!=null){
												remarks	 =	resultVO.getFinalRemarks();
											}else if(resultVO.getRemarks()!=null){
											    remarks	 =	resultVO.getRemarks();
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
											} %>
										<tr>
											<td width="2%"><input type="checkbox"  name="labcheckID<%=i%>" id="labcheckID<%=i%>" checked />
												<input type="hidden"    name="sampleId<%=i%>" id="sampleId<%=i%>" value="<%=sampleId%>"/>
												<input type="hidden"    name="resultId<%=i%>" id="resultId<%=i%>" value="<%=resultId%>"/>
												<input type="hidden"    name="testName<%=i%>" id="testName<%=i%>" value="<%=test%>"/>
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
															while(tempHistory1.indexOf('<br')!=-1 ) {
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
																		<textarea  rows="5" cols="40" name="manualresult<%=i%>" id ="manualresult<%=i%>" ></textarea>
																	</td>
																</tr>
															</table>	
														</div>
														<script>
															var tempHistory = '<%=manRest%>';
															while(tempHistory.indexOf('<br')!=-1 ) {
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
															while(tempHistory2.indexOf('<br')!=-1) {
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
																		<textarea name="manualresult<%=i%>" id ="manualresult<%=i%>" class="jqte-test"><%=qualitativeResult%></textarea>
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
													<input type="text" size="5" maxlength="10"  name="manualresult<%=i%>" id="manualresult<%=i%>"   value="<%=manualresult%>" onBlur="genericFun('<%=i%>','');" />
													<input type="hidden" name="prefixtype<%=i%>" id="prefixtype<%=i%>" value=""/>
								<%				} 	%>
											</td>
											<% if(resultType.equalsIgnoreCase("Value")){ %>
												<td align="center">
													<input type="checkbox"  name="criticalCheck<%=i%>" id="criticalCheck<%=i%>" />
												</td>
								<%		    }if(resultType.equalsIgnoreCase("Value")){ %>
											<td>
												<table width="100%" border="0">
							<%						ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
													if(finalParamList!=null && finalParamList.size()>0){
														Iterator finalItr =	finalParamList.iterator();
														int z = 0;
														while (finalItr.hasNext()) {
															ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();%>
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
																<%	if(paramObj.getValue1()!=null){	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"><%=paramObj.getOperator3()%></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ><%=paramObj.getValue1()%></label>
																<%	}else{	%>
																		<label id="oper1<%=i%><%=z%>"  name="oper1<%=i%><%=z%>"   value="" style="display:none"></label>
																		<label id="value1<%=i%><%=z%>" name="value1<%=i%><%=z%>"  value="" ></label>
																<%	}%>
																</td>
																<td align="center" width="25%">
																<%	if(paramObj.getValue2()!=null){	%>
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
											<td><%=uomDesc%></td>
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
											<!--<td>
								<%			if(resultVO.getAuthorization()==1l){ %>
												<input type="radio"  checked="true" name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize"/>Authorize<input type="radio"   name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize"/>De-Authorize
								<%			} else if(resultVO.getDeAuthorization()==1l){ %>	
												<input type="radio"  name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize"/>Authorize<input type="radio"  checked="true" name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize"/>De-Authorize
								<%			} else { %>	
												<input type="radio" checked="true" name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize"/>Authorize<input type="radio"   name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize"/>De-Authorize
								<%			} %>
											</td> -->
											<td> 
												<!--<input type="radio" checked="true" name="authorizeId<%=i%>" id="authorizeI1d<%=i%>" value="Authorize"/>Authorize-->
												<input type="radio" checked="true"  name="authorizeId<%=i%>" id="authorizeI2d<%=i%>" value="De-Authorize"/>De-Authorize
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
							<td align="left"> <textarea name="remarks" id="remarks" rows="10" cols="90" ><%=remarks%></textarea></td>
						</tr>
						<tr>							
							<td>
								<table width="100%">
								    <tr>
									    <td width="25%" style="display:none">Sample Type:<select name="sampleType" id="sampleType">
												<%
												   String id=""; String desc="";
												  Enumeration en = sampType.keys();
                                                    while(en.hasMoreElements()){
													 id = en.nextElement().toString();
											         desc = sampType.get(id).toString();
                                                     if(id.equalsIgnoreCase(sampleType)){ %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option> 
													<% }else{ %>
														<option value="<%=id%>"> <%=desc%></option> 
												<%	   }													 
												    } %>
											</select>
										</td>
										<td width="25%">Sample Status:<select name="sampleStatus" id="sampleStatus">
												<%
												   String stid=""; String stdesc="";
												  Enumeration sten = ht.keys();
                                                   while(sten.hasMoreElements()){
													 stid = sten.nextElement().toString();
											         stdesc = ht.get(stid).toString();
                                                     if(stid.equalsIgnoreCase(sampleStatus)){ %>
														<option value="<%=stid%>" selected="selected"> <%=stdesc%></option> 
													<% }else{ %>
														<option value="<%=stid%>"> <%=stdesc%></option> 
												<%	 }													 
												   } %>
											</select>
										</td>
										<td width="25%">Amendment Reason:<span class="mandatory">*</span>
											<select id="amendmentReason" name="amendmentReason" class="input_field_mdropdown validate[required]"  >
												<option value="">Select</option>
									<% 				try {
														Hashtable amht		= 	util.getLabAmendmentReasonList();
														ArrayList listOfIds = 	(ArrayList)amht.get("Ids");
														String amid				=	""; 
														String amdesc			=	"";
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																amid 			= 	listOfIds.get(i).toString();
																amdesc 		= 	amht.get(amid).toString();%>
																<option value="<%=amid%>"><%=amdesc%></option>
									<%					  	}
														}
													} catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										
										</td>
										<td width="25%">
											Amendment Raised By:<span class="mandatory ">*</span><input type="text" id="amendmentRaisedBy" name="amendmentRaisedBy" value="" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" />
										</td>
									</tr>
									</table>
									<table width="100%">
									<tr>
									    <td>
									    <%  if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
												<input type="submit" id="saveAmmendum" name="saveAmmendum" value="Save Addendum" onclick="set('saveAmmendum');return validationCheck('','','');"/>
										<%  } %>
										</td>
										<td>Comments<input type="text" size="50"   name="comments" id="comments" value="<%=comments%>"/></td>
									<!--	<td  style="white-space:nowrap">
										<%      if(request.getAttribute("finalStatus")!=null&&request.getAttribute("finalStatus").toString().equalsIgnoreCase("Result Authorised")){ %>
												<!--<input type="submit" id="saveResult" name="saveResult" value="SecondLevAuth" onclick="set('saveSecondAuth');return validationCheck('','','');"/>
												<input type="submit" id="saveResult" name="saveResult" value="De-Auth" onclick="set('saveAuthorize');return validationCheck('<%=printCount%>','De-Authorize','<%=empCode%>');"/>
										<%  }else{ %>
											<input type="submit" id="saveResult" name="saveResult" value="Save" onclick="set('saveAuthorize');return validationCheck('','','');"/>
										<%  } %>
										</td> -->
										<td>
										<!-- <input type="submit" id="saveResult" name="saveResult" value="De-Auth" onclick="set('saveAuthorize');return validationCheck('<%=printCount%>','De-Authorize','<%=empCode%>');"/> -->
										<input type="submit" id="saveAmendment" name="saveAmendment" value="De-Authorize" onclick="set('saveAmendment');return validationCheck('<%=printCount%>','De-Authorize','<%=empCode%>');"/>
										</td>
									</tr>
									</table>
									
									<tr>
										<td align="left"  width="25%" style="display:none">Specimen :<textarea name="specimen" id="specimen" rows="5" cols="25" ><%=specimen%></textarea></td>
										<!--<td align="right" width="95%">*(Need second level authorization)<input type="checkbox"  name="reqSecondAuth" id="reqSecondAuth" /></td>-->
									</tr>
									<tr>
										<td align="left"  width="25%" style="display:none" >Summary :<textarea name="impression" id="impression" rows="5" cols="25" ><%=impression%></textarea></td>
									</tr>
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden"    name="pName" id="pName" value=""/>
								<input type="hidden"    name="patId" id="patId" value=""/>
								<input type="hidden"    name="mobileNo" id="mobileNo" value=""/>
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