<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.LabResultTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.SampleCollectionSearchInputVO"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Lab Result Authorization ::..</title>
		<link href="css/style.css" type=text/css rel=stylesheet>
		<link href="css/mainstyle.css" type=text/css rel=stylesheet>
		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight);
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			String finalComments = "";
		%>
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
				document.getElementById("currentDate").value = currDay+"/"+(currMonth+1)+"/"+currYear ;
				var currHH = new Date().getHours();
				var currSS = new Date().getSeconds();
				var currMM = new Date().getMinutes();
				document.getElementById("currentTime").value = currHH+":"+currMM+":"+currSS;
			}	
			function setDefaultVal(patientid,sampleid,testgroupid,testid,episodeid){
				document.getElementById('patientID').value=patientid;
				document.getElementById('testID').value=testid;
				document.getElementById('sampleID').value=sampleid;
				document.getElementById('testgroupID').value=testgroupid;
				document.getElementById('episodeID').value=episodeid;
			}
			function set(target){
				document.resultSample.dispatch.value=target;
			}
			function Enter(e){
				if(e.keyCode==13)
				return false;
			}
			function setAuthVal(val){
			   var auth =0;
			   //alert("-val--"+val);
			   if(val==0){
				  auth= document.getElementById('auth3').value;
				}else if(val==2){
				  auth= document.getElementById('auth4').value;
				}else{
				  auth= document.getElementById('auth2').value;
				}
			   document.getElementById('authorize').value = auth;
			}
			function checkAll(len){
				var i =0;
				var flag = false;
				//alert(i+" "+len);
				for(i = 0; i<len; i++){
					if(document.getElementById('check' +i).checked){
						flag = true;
						break;
					}
				}
				if(flag == false){
					alert(" chek atleast one row for authorize");
				}
				return flag;
			}
			function validateNumericCharacters(e){
				var validchars='1234567890.';
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				if(validchars.indexOf(keychar)==-1) {
					return false;
				}else{
					return true;
				}
			}
			window.onload = function() {
				<%	String msg = "";
					if(request.getAttribute("Message")!=null){
						msg = (String)request.getAttribute("Message");%>
						alert('<%=msg%>'); 
				<%	}
					if(request.getAttribute("resetPage")!=null){%>
						opener.document.getElementById("reset").click();
						self.close();
				<%}
					String uID = ""; 
					ArrayList list=new ArrayList();
					ArrayList list1=new ArrayList();
					HttpSession session1=request.getSession(true);
					UserProfilesTbl user						=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
					if(request.getAttribute("ResultSaveList")!=null){	
						list =(ArrayList)request.getAttribute("ResultSaveList");
						list1 =(ArrayList)request.getAttribute("ResultSaveList");
						session1.setAttribute("resultAuthSearchList",list);
						
					}
					EpisodeDetailsTbl epiBean = null;
					if(list.size()>0 ){
					Iterator itr = list.iterator();
					while(itr.hasNext()){
						String floorName="";
						String bedNo="";
						String nursingStn="";
						String episodeId="";
						String fName="";
						String lName="";
						LabResultTbl resultVOItr= (LabResultTbl)itr.next(); 
						String ptntId = resultVOItr.getPatientDetailsTbl().getPatientId();
						epiBean = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "patientDetailsTbl.patientId", ptntId, 0, 0);
						if(epiBean!=null && epiBean.getPatientDetailsTbl()!=null){
							if(epiBean.getPatientDetailsTbl().getFirstName()!=null){
							fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}
							if(epiBean.getPatientDetailsTbl().getLastName()!=null){
							lName	=	epiBean.getPatientDetailsTbl().getLastName();
							}
						}
						if(epiBean.getPatientDetailsTbl().getPatientId()!=null){%>
							document.getElementById("patientId").innerHTML		=	'<%=resultVOItr.getPatientDetailsTbl().getPatientId()%>';
					  <%}
					    if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
							
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(epiBean.getPatientDetailsTbl().getPhotoIdCard());%>
							document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%			}else{
							if(epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
								document.getElementById('imagePath').style.display='block';
								photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%				} else {%>
								document.getElementById('imagePath').style.display='block';
								photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%				}		
						}
						episodeId = epiBean.getEpisodeId();
						
						BookBedTbl bookBedBean	= null;
						if(ptntId!=null && !ptntId.equals("") && episodeId!=null && !episodeId.equals("")){										
							bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", ptntId, "episodeDetailsTbl.episodeId", episodeId);
						}
						if(bookBedBean!=null){
							if(bookBedBean.getMasterBedTbl()!=null){
								if(bookBedBean.getMasterBedTbl().getBedCode()!=null){
									bedNo	=	bookBedBean.getMasterBedTbl().getBedCode();%>
									document.getElementById("bedno").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getBedName()%>';
									<%
								}
								if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
									floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();%>
										document.getElementById("floor").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()%>';
										<%
								}
								if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null ){
									nursingStn	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();%>
									document.getElementById("nurstn").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
									<%
								}
							}
						}
					  	if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getFirstName()!=null ){%>	
							document.getElementById("patName").innerHTML		=	'<%=fName+"  "+lName%>';
							//document.getElementById('patientName').value		=	'<%=fName+"  "+lName%>'; 
				 	 	<%}
					    if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getDob()!=null){
							
							SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());%>
							document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()))%>';
					    <%}	
						  if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
							document.getElementById("gender").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
						<%}	
						  if(epiBean.getEpisodeId()!=null){%>
							document.getElementById("visit").innerHTML		=	'<%=epiBean.getEpisodeId()%>';
						<%}
						   if(epiBean.getEmpDetailsTbl()!=null){
							   String fName1="";
							   String lName1="";
						   	   if(epiBean.getEmpDetailsTbl().getFirstName()!=null){
							   		fName1=epiBean.getEmpDetailsTbl().getFirstName();
						   	   }
							   if(epiBean.getEmpDetailsTbl().getLastName()!=null){
							   		lName1=epiBean.getEmpDetailsTbl().getLastName();
						   	   }%>
						   		document.getElementById("doctor").innerHTML		=	'<%=fName1+"  "+lName1%>';
					  <%  }
						   
					}
				}
					if(request.getAttribute("searchCriteria")!=null){
					   form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
					}%>
				<%	if(request.getAttribute("empty")!=null) {%>
					alert('No result found');
				<% 	} %>
			
			}
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			function viewHistory(value){
				window.open('changeHistory.jsp?name=Result ID&id='+value,'127','width=500,height=300')
			}
		</script>
	</head>
	
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Lab Result Authorization</h3>    
				</div>
			<FORM name="resultSample"  action="labresultauth.do" method="post">
				<table width="100%" border="0">
	  <%		 	int i = 1;
					int ii=0; %>
					<TR>
						<td>
						<table width="100%">
							<%
								if(epiBean!=null && epiBean.getEpisodeType()!=null){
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
									
							  <%}else{%>	
								    <table width="100%">
										<tr>
											<td>
												<div id="patientBanner" class="patientBanner">
													<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
														<tr>
															<td width="15%">Patient Name</td>
															<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" ></label></strong></td>
															<td width="15%">Patient ID</td>
															<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"></label></strong></td>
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
					          <%}}%>
						</table>  	
						</td>
						
					</TR>
					<tr>
						<td> 
							<!--<div style="height:300px;width:100%;overflow:hidden; border:solid;border-width:thin;border-color:#99B8CA">-->
								<table border="0" width="100%" id="tableOne">
									<tr>
										<th  colspan=16 align="left">Lab Result </th>
									</tr>
									<tbody>
										<TR class="hder">
											<th>&nbsp;</th>
											<th>Patient ID</th>
											<th>Sample ID</th>
											<th>panel/Package</th>
											<th>Test Name</th>
											<th>Parameter</th>
											<th>Result Entered By</th>
											<th>UOM</th>
										    <th>
													<table width="100%" border="0">
														<tr>Range</tr>
															<tr>
																<th width="25%">PrefixDesc</th>
																<th width="25%">Low</th>
																<th width="25%">High</th>
																<th width="25%">Suffix</th>
															</tr>
													</table>
												</th>
											<th>Result</th>
											<th>Authorize/De authorize</th>
											<th>History</th>
										</TR>
	  
	                                    <%if(list.size()>0 ){
											String patId="";
											String patName="";
											String episodeId="";
											String labName="";
											String testGroupname="";
											int testGroupId=0;
											String testname="";
											int testId=0;
											String sampleId="";
											String paramName="";
											String uom="";
											String result="";
											String quResult="";
											String resultType="";
											String bomName="";
											boolean isQualitative= false;
											String auchecked="";
											String duchecked="";
											Iterator it = list.iterator();
											while(it.hasNext()){
												LabResultTbl resultVO= (LabResultTbl)it.next(); 
												if(resultVO.getPatientDetailsTbl()!=null){
													patId=resultVO.getPatientDetailsTbl().getPatientId();
													patName=resultVO.getPatientDetailsTbl().getFirstName()+" "+resultVO.getPatientDetailsTbl().getLastName();
												}
												if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
													bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
												}
												if(resultVO.getFinalComments()!=null){
												    finalComments  =  resultVO.getFinalComments();
													
											    }
												if(resultVO.getEpisodeDetailsTbl()!=null){
													episodeId=resultVO.getEpisodeDetailsTbl().getEpisodeId();
												}
												if(resultVO.getLabSampleTbl()!=null){
													sampleId=resultVO.getLabSampleTbl().getSampleId();
												}
												if(resultVO.getMasterTestgroupTbl()!=null){
													testGroupname=resultVO.getMasterTestgroupTbl().getTestGroupDesc();
													testGroupId=resultVO.getMasterTestgroupTbl().getTestgroupId();
												}
												if(resultVO.getMasterTestTbl()!=null){
													testname=resultVO.getMasterTestTbl().getTestDesc();
													testId=resultVO.getMasterTestTbl().getTestId();
												}
												if(resultVO.getResult()!=null){
													result=resultVO.getResult();
													
												}
												if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
													resultType=resultVO.getMasterTestParametersTbl().getResultType();
													
												}
												if(resultVO.getAuthorization()){
													auchecked="checked";
												}else if(resultVO.getReVerification()){
												}else{
													duchecked="checked";
												}
												if(resultVO.getMasterTestParametersTbl()!=null){
													paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
													//quResult=resultVO.getMasterTestParametersTbl().getQualitativeResult();
													
													if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
												}%>
												<TR>
													<td>
														<input type="checkbox" id="check<%=ii%>" name="check<%=ii%>" onclick="setDefaultVal('<%=patId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=episodeId%>')">
														<input type="hidden" name="resultID<%=ii%>" id="resultID<%=ii%>" value="<%=resultVO.getResultId()%>">
													</td>
													<td><%=patId%> </td>
													<td><%=sampleId%></td>
													<% if(testGroupname!=null && !testGroupname.equals("")){ %>
													<td><%=testGroupname%></td>
													<%}else if(bomName!=null && !bomName.equals("")){%>
													<td><%=bomName%></td>
													<%}else{%>
													<td>--</td>
													<%}%>
													<td><%=testname%><input type="hidden" name="test_ID<%=ii%>" id="test_ID<%=ii%>" value="<%=testId%>"></td>
													<td> <%=paramName%></td>
													<td> <%=resultVO.getGeneratedBy()%></td>
													<%if(resultType.equalsIgnoreCase("Value")){%>
														<td><%=uom%></td>
													<%}else{%>
														<td></td>
													<%}%>
													<%  if(resultVO.isQualitative()){	%>
														<td></td>
														<%}else{%>
														<td>
															<table width="100%" border="0">
																			
																				<%ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
																				
																				Iterator finalItr =	finalParamList.iterator();
																				int z=0;
																				while (finalItr.hasNext()) {
																					ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();%>
																					<tr>
																						<td align="center" width="25%">
																							 <%if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){%>
																						    	<label id="prefixDesc<%=z%>" name="prefixDesc<%=z%>"  value="" ><%=paramObj.getPrefixDesc()%></label>
																						   <% }else{%>  
																								<label id="prefixDesc<%=z%>" name="prefixDesc<%=z%>"  value="" ></label> 
																							<% }%>
																							<label id="prefix<%=z%>" style="display:none" name="prefix<%=z%>"  value="" ><%=paramObj.getPrefix()%></label>
																						</td>
																						<td align="center" width="25%"><label id="oper1<%=z%>"  name="oper1<%=z%>"   value="" ><%=paramObj.getOperator3()%></label><label id="value1<%=z%>" name="value1<%=z%>"  value="" ><%=paramObj.getValue1()%></label></td>
																						<!--<td><label id="value1<%=z%>" name="value1<%=z%>"  value="" ><%=paramObj.getValue1()%></label></td>-->
																						<td align="center" width="25%"><label id="oper2<%=z%>"  name="oper2<%=z%>"   value="" ><%=paramObj.getOperator4()%></label><label id="value2<%=z%>" name="value2<%=z%>"  value="" ><%=paramObj.getValue2()%></label></td>
																						<td>
																							<%if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){%>
																							    	<label id="sufix<%=z%>" name="sufix<%=z%>"  value="" ><%=paramObj.getSuffix()%></label>
																							   <% }else{%>  
																									<label id="sufix<%=z%>" name="sufix<%=z%>"  value="" ></label> 
																								<% }%>
																						</td>
																						
																					</tr>
																		<%z=z+1;}%>
																			
																		</table>
														</td>
														<input type="hidden" id="paramLength" name="paramLength" value="<%=finalParamList.size()%>">
													<%}%>
														<td>
															<%if(resultVO.isQualitative()){ %>
																<label id="result<%=ii%>" name="result<%=ii%>"  value="" ><%=result%></label>
															<%}else{%>
																<label id="result<%=ii%>" name="result<%=ii%>"  value="" ><%=result%></label>
															<%}%>
														</td>
														<td><input type="radio" name="auth1<%=ii%>" id="auth2" <%=auchecked%> value="authorize" checked  /> Authorize
														<input type="radio" name="auth1<%=ii%>" id="auth3" <%=duchecked%> value ="deauthorize"  /> De-Authorize	
														<td>
															<input type="button" name="history<%=ii%>" onClick="viewHistory('<%=resultVO.getResultId()%>')">
														</td>
												</TR>
													<%ii++;
											}
										}%>
									</tbody>
								</table>
								<table border="0" width="100%" id="tablex">
									<br />	 <br />
									<TR align="center">
										<td>Authorized By  :<input type="text" name="authoriseBy" readOnly id="authoriseBy" value="<%=user.getUserName()%>"></td>
										<td>Final Comments :<textarea id="comment" name="comment" onkeypress="return Enter(event)" value="" rows=2 cols=25 style="overflow:auto"><%=finalComments%></textarea></td>
										<!--<td><input type="radio" name="auth1" id="auth2" value="authorize" checked onclick="setAuthVal(1);" /> Authorize
											<input type="radio" name="auth1" id="auth3" value ="deauthorize"  onclick="setAuthVal(0);"/> De-Authorize-->
											<!--<input type="radio" name="auth1" id="auth4" value ="ReVerification"  onclick="setAuthVal(2);"/> Re-Verification</td></td>-->
									</TR>
								</table>
							<!--</div>-->
							<input type="submit" name="save" value="Save" algin="left" onclick="set('resultAuthorisedSave');return checkAll('<%=ii%>');">
							
						</td>
						<input type="hidden" id="currentDate" value="" name="currentDate">
						<input type="hidden" id="currentTime" value="" name="currentTime">
						<input type="hidden" name="testgroupID" id="testgroupID">
						<input type="hidden" name="testID" id="testID">
						<input type="hidden" name="patientID" id="patientID">
						<input type="hidden" name="sampleID" id="sampleID">
						<input type="hidden" name="episodeID" id="episodeID">
						<input type="hidden" name="authorize" id="authorize" />
						<input type="hidden" name="len" value="<%=ii%>" />
					</tr>
	  				<input type="hidden" name="dispatch" id="dispatch"/>
	  				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</table>
			</FORM>
		</div>
		</div>	
	</body>
</html>
