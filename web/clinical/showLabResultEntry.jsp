<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Lab Result Entry ::..</title>
		<LINK href="css/style.css" type=text/css rel=stylesheet>
		<LINK href="css/mainstyle.css" type=text/css rel=stylesheet>
		<LINK href="css/generic.css" type=text/css rel=stylesheet>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target){
				  document.resultSample.dispatch.value=target;
			}
			function openResult(pid,eid,uid){
				var result=document.getElementById('result'+uid).value;
				if(result==""){	
					alert('Result Should be Entered Before');
					document.getElementById('result'+uid).focus();
					return false;
				}else{
					var id=pid+'_'+eid+'_'+uid; 
					var url='uploadLabImages.jsp?id='+id;
					window.open(url,'123','height=200, width=400');
				}
			}
			function GetValue(){
				document.getElementById('ressearch').click();
			}
			function mess(msg){
				if(msg!=""){
				alert(msg);
				}
			<%	if(request.getAttribute("empty")!=null) {%>
					alert('No result found');
			<% 	} %>
			}
			$(document).ready(function (){
				<%	String msg = "";
				if(request.getAttribute("Message")!=null){
				  msg = (String)request.getAttribute("Message");
				}
				String uID = ""; 
				ArrayList list=new ArrayList();
				ArrayList list1=new ArrayList();
				EpisodeDetailsTbl epiBean = null;
				HttpSession session1=request.getSession();
				if(request.getAttribute("ResultSaveList")!=null){	
					list =(ArrayList)request.getAttribute("ResultSaveList");
					list1 =(ArrayList)request.getAttribute("ResultSaveList");
					session1.setAttribute("ResultSaveList",list);
					
				}
				UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
				if(request.getAttribute("searchCriteria")!=null){
				   form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
				} 
				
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
							if(epiBean.getPatientDetailsTbl().getFirstName()!=null && !epiBean.getPatientDetailsTbl().getFirstName().equals("")){
							fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}
							if(epiBean.getPatientDetailsTbl().getLastName()!=null && !epiBean.getPatientDetailsTbl().getLastName().equals("")){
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
							//document.getElementById('patientName').value		=	'<%=epiBean.getPatientDetailsTbl().getFirstName()+"  "+epiBean.getPatientDetailsTbl().getLastName()%>'; 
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
				}%>
				
			});
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
		</script>
	</head>
	<body onload='mess("<%=msg%>")'>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Result Entry</h3>    
				</div>
			<FORM name="resultSample"  enctype="multipart/form-data" action="resultentryaction.do" method="post">
				<table width="100%" border="0">
					<TR>
						<td>
						<table width="100%">
							<%
								if(epiBean!=null && epiBean.getEpisodeType()!=null){
									if(epiBean.getEpisodeType().equalsIgnoreCase("ipd")  || epiBean.getEpisodeType().equalsIgnoreCase("dac") || epiBean.getEpisodeType().equalsIgnoreCase("emg")){%>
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
	<%  int i = 1; %>
					<tr>
						<td> 
							<div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
								<table border="0" width="100%" id="tableOne">
									<tr>
										<th  colspan=16 align="left">Lab Result </th>
									</tr>
									<tbody>
										<TR >
											<th>panel/Package</th>
											<th>Test Name</th>
											<th>Parameter</th>
											<th>Result</th>
											<th>UOM</th>
											<th>Comments</th> 
										</TR>
	<%									if(list.size()>0 ){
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
											String comments="";
											String bomName="";
											String resultType="";
											Iterator it = list.iterator();
											int ii=0;
											while(it.hasNext()){
												LabResultTbl resultVO= (LabResultTbl)it.next();
												if(resultVO.getPatientDetailsTbl()!=null){
													patId=resultVO.getPatientDetailsTbl().getPatientId();
													patName=resultVO.getPatientDetailsTbl().getFirstName()+" "+resultVO.getPatientDetailsTbl().getLastName();
												}
												if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
													bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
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
												if(resultVO.getComments()!=null){
													comments=resultVO.getComments();
												}
												
												if(resultVO.getResult()!=null){
												    result=resultVO.getResult();
												}
												if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
													resultType=resultVO.getMasterTestParametersTbl().getResultType();
													
												}
												if(resultVO.getMasterTestParametersTbl()!=null){
													paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
													if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
												}%>
										<TR >
											<% if(testGroupname!=null && !testGroupname.equals("")){ %>
												<td><%=testGroupname%></td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
												<td><%=bomName%></td>
												<%}else{%>
												<td>--</td>
									        <%}%>
											<td><%=testname%></td>
											<td><%=paramName%></td>
											<td><%=result%></td>
											<%if(resultType.equalsIgnoreCase("Value")){%>
												<td><%=uom%></td>
											<%}else{%>
												<td></td>
											<%}%>
											<td><%=comments%></td>
										</TR>
  
	<%										}
										}%>
									</tbody>
								</table>
							</div>
						</td>
						<input type="hidden" id="currentDate" value="" name="currentDate">
						<input type="hidden" id="currentTime" value="" name="currentTime">
						<input type="hidden" name="testgroupID" id="testgroupID">
						<input type="hidden" name="testID" id="testID">
						<input type="hidden" name="patientID" id="patientID">
						<input type="hidden" name="sampleID" id="sampleID">
						<input type="hidden" name="episodeID" id="episodeID">
					</tr>
					<input type="hidden" name="dispatch" value="error"/>
				</table>
			</form>
		</div>
		</div>	
	</body>
</html>