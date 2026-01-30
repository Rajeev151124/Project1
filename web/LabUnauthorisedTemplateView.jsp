<%@ page import		=	"java.util.Iterator"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%@ page import		=	"java.util.HashMap"%>
	<%@page import="java.util.HashSet"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.LabResultMcTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.LabOrganResultTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.BookBedTbl" %>
	<%@ page import	=	"java.util.Date" %>
	<%HashSet<String> tset = new HashSet<String>();%>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<% SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MM-yyyy hh:mm"); %>
	<% SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm:ss"); %>
	<% SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Lab Print ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<!--<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
			<style>
				@page 	{ 
				    size: auto;   /* auto is the initial value */ 

				    /* this affects the margin in the printer settings */ 
				    margin: 25mm 10mm 15mm 10mm;
		        } 
				body{
					background-image: url("images/unauthorized_watermark.jpg");
					background-position: center;
					background-size: 500px;
					background-repeat: no-repeat;
					font-family:Tahoma !important;
					font-size: 12px !important;
					
				}
				h3{
					font-size:18px;
				}
		
				#wrapper1 form legend {
					padding: 0px 0px 0px 0px;
					opacity:1;
					font-size: 14px;
					border-top:0px !important;
					background-color: transparent !important;
				}
				@media print {
					thead {
						display: table-header-group;
					}
		        }
			    p,h3{
					padding: 0px;
					margin: 0px;
			   }
			</style>
			<script> 
			    window.onload = function() {
				      //alert("hi");
					<%
						ArrayList list1		=	new ArrayList();
						String resultID		=	request.getParameter("resultId");
						String fullName	=	"";
						String authBy     = "";
						String authRole = "";
						String secondAuthRole = "";
						String secondAuthBy = "";
						String secondAuthTime = "";
						String dFullName     = "";
						String regNum = "";
						String secAuthRegNum = "";
						String patientID = "";
						String location = "";
						String deptName = "";
						String deptId = "";
						//String testName = "";
						String orderID = "";
						String episodeID = "";
						String resValue="";
						String reportedDate = "";
						String bedName  = "";
						String gender        = "";
						String authDate ="";
						String ammendDate = "";
						String orderedDate = "";
						String collectedDate = "";
						String category      =  "";
						String resultEBy  = "";
						String ammendum  = "";
						String ammendumBy = "";
						String ammendByDesig = "";
						String ammendBySig = "";
						String ammendByRegNum = "";
						String finalRemarks  = "";
						String receivedDate = "";
						String drQualification="";
						String checkedBy  = "";
						Date pDate         =  new Date();
						ArrayList<LabOrganResultTbl> labOrganList = null;
						String epType	= "IP,ER,DC";
						if(resultID!=null){
							list1			=	 util.tableDetailsList("LabResultMcTbl","resultId",resultID,"","","","");
						}
						LabResultMcTbl radioVO = new LabResultMcTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
								  radioVO= (LabResultMcTbl)it1.next();
								  authDate = sdf1.format(radioVO.getGeneratedTime());
									if(radioVO!=null){
										if(radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getFirstName()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("") ){
											fullName    = radioVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											fullName	= fullName+". "+radioVO.getPatientDetailsTbl().getFirstName();
											if(radioVO.getPatientDetailsTbl().getMiddleName()!=null && !radioVO.getPatientDetailsTbl().getMiddleName().equals("")){
												fullName	=	fullName+" "+radioVO.getPatientDetailsTbl().getMiddleName();
											}
											if(radioVO.getPatientDetailsTbl().getLastName()!=null && !radioVO.getPatientDetailsTbl().getLastName().equals("")){
												fullName	=	fullName+" "+radioVO.getPatientDetailsTbl().getLastName();
											}
										}if(radioVO.getAmmendumTime()!=null){
											ammendDate = "Date: "+sdf1.format(radioVO.getAmmendumTime());
										}
                                        if(radioVO.getFinalRemarks()!=null){
											finalRemarks = radioVO.getFinalRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}										
										if(radioVO.getPatientDetailsTbl()!=null){
											patientID = radioVO.getPatientDetailsTbl().getPatientId();
										}if(radioVO.getEpisodeServiceRenderedTbl()!=null){
										   orderID = radioVO.getEpisodeServiceRenderedTbl().getOrderId();
									    }if(radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										   gender  = radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									    }if(radioVO.getEpisodeDetailsTbl()!=null&&radioVO.getEpisodeDetailsTbl().getEpisodeId()!=null){
											episodeID = radioVO.getEpisodeDetailsTbl().getEpisodeId();
										}if(radioVO.getUserProfilesTblByUserAuthorizedBy()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName().equals("") ){
											authBy	=	"Dr. "+radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
											if(radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().equals("")){
												authBy	=	authBy+" "+radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null && !radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName().equals("")){
												authBy	=	authBy+" "+radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
											}
									    }if(radioVO.getUserProfilesTblByUserSecondAuthBy()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName().equals("") ){
											secondAuthBy	=	"Dr. "+radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName();
											if(radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().equals("")){
												secondAuthBy	=	secondAuthBy+" "+radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName()!=null && !radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName().equals("")){
												secondAuthBy	=	secondAuthBy+" "+radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName();
											}
									    }if(radioVO.getUserProfilesTblByUserAmmendumBy()!=null&&radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName().equals("") ){
											ammendumBy	=	"Dr. "+radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName();
											if(radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().equals("")){
												ammendumBy	=	ammendumBy+" "+radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName()!=null && !radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName().equals("")){
												ammendumBy	=	ammendumBy+" "+radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName();
											}
									    }
										if(radioVO.getEpisodeDetailsTbl().getRefDoctor()!=null &&  !radioVO.getEpisodeDetailsTbl().getRefDoctor().equals("")){
											dFullName	=	radioVO.getEpisodeDetailsTbl().getRefDoctor();
										}else if(radioVO.getEpisodeDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									    }
										if(radioVO.getEpisodeServiceRenderedTbl()!=null &&  radioVO.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null){
												reportedDate	=	sdf1.format(radioVO.getGeneratedTime());
										}
										if(radioVO.getLabSampleMcTbl()!=null && radioVO.getLabSampleMcTbl().getDateOfAck()!=null){
										    receivedDate	=	sdf1.format(radioVO.getLabSampleMcTbl().getDateOfAck());
										}
										if(radioVO.getUserProfilesTblByUserAuthorizedBy()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation()!=null){
											authRole = radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation();
										}if(radioVO.getUserProfilesTblByUserAuthorizedBy()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum()!=null){
											regNum = "Regn.No:"+radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum().toString();
										}if(radioVO.getUserProfilesTblByUserSecondAuthBy()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum()!= null){
											secAuthRegNum = "Regn.No:"+radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum().toString();
										}if(radioVO.getUserProfilesTblByUserAmmendumBy()!=null&&radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation()!=null){
											ammendByDesig = radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation();
										}if(radioVO.getUserProfilesTblByUserAmmendumBy()!=null&&radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum()!=null){
											ammendByRegNum = radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum().toString();
										}
										if(radioVO.getUserProfilesTblByUserSecondAuthBy()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation()!=null){
											secondAuthRole = radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation();
										}if(radioVO.getSecondAuthTime()!=null){
											secondAuthTime  = sdf1.format(radioVO.getSecondAuthTime());
										}
										if(!patientID.equals("") && !episodeID.equals("")){
											BookBedTbl bed 	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientID,"episodeDetailsTbl.episodeId",episodeID);
											if(bed!=null){
												if(bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
													location	=	bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
													bedName		=	bed.getMasterBedTbl().getBedName();
												}
											}
										}if(radioVO.getPatientDetailsTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null&&!radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
										    category =  radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc();
									    }
										if(radioVO.getEpisodeServiceRenderedTbl()!=null &&  radioVO.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null){
												orderedDate	=	sdf1.format(radioVO.getEpisodeServiceRenderedTbl().getGeneratedTime());
										}
										if(radioVO.getLabSampleMcTbl()!=null){
											collectedDate	=	sdf1.format(radioVO.getLabSampleMcTbl().getTimeOfCollection());
										}
										/*if(radioVO.getEpisodeServiceRenderedTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											testName = radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}*/
										if(radioVO.getEpisodeServiceRenderedTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null&&!radioVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
											deptName = radioVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
											deptId = radioVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDeptId().toString();
											if(deptId.equals("1226")){
											    labOrganList = util.tableDetails("LabOrganResultTbl", "labResultMcTbl.resultId", resultID);
											}
										}if(radioVO.getAmmendumResult()!=null&&!radioVO.getAmmendumResult().equals("")){
											ammendum = radioVO.getAmmendumResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}
										if(radioVO.getManualResult()!=null&&!radioVO.getManualResult().equals("")){
											resValue = radioVO.getManualResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}if(radioVO.getGeneratedBy()!=null){
											resultEBy = radioVO.getGeneratedBy();
										}if(radioVO.getUserProfilesTblByUserAuthorizedBy()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature()!= null) { 
						                    byte[] patIdCardImage;
											patIdCardImage=Base64.encodeBase64(radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature());%>
											createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			                        <%  }if(radioVO.getUserProfilesTblByUserSecondAuthBy()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature()!= null){ 
									        byte[] patIdCardImage;
											patIdCardImage=Base64.encodeBase64(radioVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature());%>
											createThumbNailForPhoto1('<%=new String(patIdCardImage)%>')
								  <% }if(radioVO.getUserProfilesTblByUserAmmendumBy()!=null && radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature()!=null){
									       byte[] patIdCardImage;
										   patIdCardImage=Base64.encodeBase64(radioVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature());%>
										   createThumbNailForPhoto2('<%=new String(patIdCardImage)%>')
								 <% }if(radioVO.getUserProfilesTblByUserAuthorizedBy()!=null && radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null && !radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification().equals("")){
										drQualification	=	radioVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification();
									}
									else{
									drQualification="";
									}
									 if (radioVO.getUserProfilesTblByUserGeneratedBy() != null && radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl() != null && radioVO.getIsRecord()!=null && radioVO.getIsRecord().equals("0")) {
										if (radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName() != null) {
											checkedBy = radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName();
											checkedBy = Character.toUpperCase(checkedBy.charAt(0))+ checkedBy.substring(1);
										}
										if (radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName() != null) {
											checkedBy = checkedBy + " " + radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName();
										}
										if (radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl() != null) {
											checkedBy = radioVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+ " " + checkedBy;
										}
									}
                                 }						
						} %>
						       var resVal = "<%=resValue%>";
							   while(resVal.indexOf('?') != -1){
									resVal = resVal.replace('?', '&nbsp;');
								}
							  document.getElementById("finalLabResult").innerHTML = resVal;	
                               var resVal1 = "<%=ammendum%>";
							   while(resVal1.indexOf('?') != -1){
									resVal1 = resVal1.replace('?', '&nbsp;');
								}
								if(document.getElementById("ammendumResult")!=null){
									document.getElementById("ammendumResult").innerHTML = resVal1;	
								}
                              	window.print(); 
				}
				function createThumbNailForPhoto(imag){
				   imag = 'data:image/png;base64,'+imag;
				   dsignature.setAttribute("src", imag);
			    }
				function createThumbNailForPhoto1(imag){
				   imag = 'data:image/png;base64,'+imag;
				   dsignature1.setAttribute("src", imag);
			    }
				function createThumbNailForPhoto2(imag){
				   imag = 'data:image/png;base64,'+imag;
				   dsignature2.setAttribute("src", imag);
			    }
			</script>
	</head>
	
	<body>
	    <div id="content">            
            <div id="wrapper1">
				<form>
					<table style="border:0px ;" width="100%" border="0" cellspacing="0" cellpadding="4">
						<tr>
							<td colspan="11"  style="text-align:left">
								<img width="100%" src="images/Print_logos/logoAndAddress.png" style="margin-left:10px; margin-bottom10px;">
							</td>
						</tr>
					</table>
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group;">
							<tr>
								<th width="100%" colspan="1">
								    <!-- <div width="100%" style="text-align:center;">
									    <br/><br/><br/><br/><br/>
									    <!--<div style="display:inline-block;">
									        <img src="./images/idcard_logo.png" alt="Mountain View">
										</div>
										-->
									</div>
									<table style="border:2px solid #000; font-size:8px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									    	<TR>
												<TD width="19%"><strong>Patient Name</strong> </TD>
												<TD width="30%"><%=fullName%></TD> 
												<TD width="25%"><strong>MR No </strong></TD>
												<TD width="26%"><%=patientID%></TD>
											</TR>
											<TR>
												<TD><strong>Age/Sex</strong></TD>
												 <% 
												//int age3=0;
												String age = "";
												if(radioVO!=null && radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getDob()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("")){
												   age = util.convertDatetoAge(sdf.format((Date)(radioVO.getPatientDetailsTbl().getDob())));
													if(age.length()>6){
														age = age.substring(0, 6);
													}
													/*if(age.contains("Yrs")){
													String age2[]= age.split("Yrs");
													age3=Integer.parseInt(age2[0].trim());
													}else if(age.contains("Yr")){
													String age2[]= age.split("Yr");
													age3=Integer.parseInt(age2[0].trim());
													}*/	
												} %>
												<TD><%=age%>/<%=gender%></TD> 
												<TD><strong>Category</strong> </TD>
												<TD><%=category%></TD> 								
											</TR>
											<TR>
												<TD><strong>Ref.Doctor</strong></TD>
												<TD>DR. <%=dFullName%></TD>
												<TD><strong>Episode Id</strong></TD>
												<TD><%=episodeID%></TD>  
											</TR>
											<% if(epType.contains(episodeID.substring(0, 2))) { %>
											<TR>
												<TD><strong>Location</strong> </TD>
												<TD><%=location%></TD> 
												<TD><strong>Bed No</strong></TD>
												<TD><%=bedName%></TD>  
											</TR>
											<% } %>
											<TR>
											    <TD><strong>Collected On</strong></TD>
												<TD><%=collectedDate%></TD>
												<TD><strong>Sample Received</strong> </TD>
												<TD><%=receivedDate%></TD>  
											</TR>
											<TR>
											    <TD></TD>
												<TD></TD>	
											    <TD><strong>Reported On</strong></TD>
												<TD><%=reportedDate%></TD>
											</TR>
									</table>
								</th>
                            </tr>
                        </thead>
                        <tbody align="left">
                            <tr>
								<td width="100%" colSpan="1">
                                    <table width="100%" cellpadding="0" cellspacing="12">
                                        <tr>
										    <td align="center">
												<strong><u><h3><%=deptName%></h3></u></strong>   
											</td>
                                        </tr>
                                        <tr>
											<td><div name="finalLabResult" id="finalLabResult"></div>
											</td>
										</tr>
										<tr>
                                            <td>
											<% if(labOrganList != null && labOrganList.size()>0) {
												    String organismName	=	""; 
												    if(labOrganList!=null && labOrganList.size()>0){%>
														<table width="100%" cellpadding="0" cellspacing="0">
															<tr>
																<td width="100%" colSpan="1">
																<%	for(LabOrganResultTbl labOrganH : labOrganList) {
																		if(tset.add(labOrganH.getMasterOrganismTbl().getOrganismDesc())){
																			if(organismName.equals("") || (!organismName.equals("") && !organismName.equals(labOrganH.getMasterOrganismTbl().getOrganismDesc()))){
																				if(labOrganH.getMasterOrganismTbl()!=null){ %>
																					<b>Susceptibility report for : </b><%=labOrganH.getMasterOrganismTbl().getOrganismDesc()%><br/>
																				<%   organismName = labOrganH.getMasterOrganismTbl().getOrganismDesc();																
																				} %>
																			<table border="1px" cellspacing="0" cellpadding="0" width="100%"><tr><th>Antibiotics</th><th>Susceptibility</th><th>MIC Value</th></tr>
																			 <% for(LabOrganResultTbl labOrgan : labOrganList) {
																					String subOrgName = labOrgan.getMasterOrganismTbl().getOrganismDesc();
																					if(subOrgName.equalsIgnoreCase(organismName)) {
																						out.print("<tr>");
																						if(labOrgan.getMasterAntibioticsTbl()!=null){
																							out.print("<td>"+labOrgan.getMasterAntibioticsTbl().getAntibioticsDesc()+"</td>");
																						}
																						if(labOrgan.getResult()!=null){
																							String str =  "";
																							if(labOrgan.getResult().equalsIgnoreCase("S")){
																								str = "<b>Sensitive</b>";
																							}else if(labOrgan.getResult().equalsIgnoreCase("MS")){
																								str = "Moderately Sensitive";
																							}else if(labOrgan.getResult().equalsIgnoreCase("R")){
																								str="Resistant";
																							}
																							out.print("<td>"+str+"</td>");
																						}
																						if(labOrgan.getMic()!=null){
																							out.print("<td>"+labOrgan.getMic()+"</td>");
																						}
																						out.print("</tr>");
																					}
																				}%>
																			</table>
																	<%      }
																		}
																	}%>
																</td>
															</tr>
														</table>
									  <%            }
											    }   %>
                                            </td>											
										</tr>
									<%  if(!finalRemarks.equals("")){ %>
										<tr>
										    <td width="100%" colSpan="1">
											    <table width="100%">
												    <tr><td width="10%">Remarks :</td>
													    <td><%=finalRemarks%></td>
													</tr>	
                                                </table>												
											</td>
										</tr>
									<%  } %>
										<tr>
										    <td align="center">
												<strong>-------End of Report-----</strong>   
											</td> 
										</tr>
										<tr>
										    <td>
												<table width="100%">
													<tr>
														<td align="left">
															<div style="font-size: 12px;">
															<p><img id="dsignature1" width="104" height="40"></p>
															<p><span style="margin-left: 0px;font-size: 12px;"><%=secondAuthTime%></span></p>
															<p><b><%=secondAuthBy%></b></p>
															<p><span style="margin-left: 0px;"><b><%=secondAuthRole%></b></span></p>
															<p><span style="margin-left: 0px;font-size: 12px;"><b><%=secAuthRegNum%></b></span></p>
															</div>
														</td>
														<td align="right">
															<div style="font-size: 12px;">
															<p><img id="dsignature" width="104" height="40"></p>
															
															<p><b><%=authBy%></b></p>
															<p><b><%=drQualification%></b></p>
															<p><span style="margin-right: 0px;"><b><%=authRole%></b></span></p>
															
															</div>
														</td>
													</tr>
												</table>
                                            </td>											
										</tr>
										<tr>
										    <td>
											    <div style="font-size: 10px;">
													<p>Note:Clinically correlate.Kindly discuss if necessary.</p>
													<p>Typed By : <%=resultEBy%>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Checked By : <%=checkedBy%></p>
													<p>This report relates to the material submitted in the Lab Authorized by  :  contact No. Ext : </p>
													
												</div>
											</td>
										</tr>
										<%if(!ammendum.equalsIgnoreCase("")){ %>
										<tr>
										    <td align="center">
												<strong><u><h3>ADDENDUM</h3></u></strong>   
											</td>
                                        </tr>
										<tr>
										    <td aligh="left"><div name="ammendumResult" id="ammendumResult"></div></td>
										</tr>
										<tr>
										   <td align="right">
												<div style="font-size: 15px;">
												<p><img id="dsignature2" width="104" height="40"></p>
												<p><span style="margin-right: 0px;font-size: 12px;"><%=ammendDate%></span></p>
												<p><b><%=ammendumBy%></b></p>
												<p><span style="margin-right: 0px;"><b><%=ammendByDesig%></b></span></p>
												<p><span style="margin-right: 0px;font-size: 12px;"><b>Regn.No:<%=ammendByRegNum%></b></span></p>
												</div>
											</td>
										</tr>
											
									<%  } %>
								    </table>
								</td>
							</tr>
						</tbody>
				    </table>
		        </form>
		    </div>
		</div>
	</body>
</html>