<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<head>	
		<LINK href="css/style.css" type=text/css rel=stylesheet>
		<LINK href="css/mainstyle.css" type=text/css rel=stylesheet>
		<LINK href="css/generic.css" type=text/css rel=stylesheet>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>		
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="timer/jquery.timer.js"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
			ArrayList list1=new ArrayList();
			String sampleID=request.getParameter("sampleID");
			String testType=request.getParameter("type");
			String readonly="";
			String disabled="";
			if(sampleID!=null){
				readonly="disabled";
				disabled="disabled";
				list1=util.getSampleViewDetails(sampleID);
			}
			HttpSession session1=request.getSession(false);
			if((session1.getAttribute("sampleSearchList")!=null) && (request.getParameter("uniqueID")!=null)){	
				list1 =(ArrayList)session1.getAttribute("sampleSearchList");
			}
			UserProfilesTbl user		=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			function validateVolume(){
				var volReq = document.getElementById('').value;
				var volCol = document.getElementById('').value;
				if(volReq!=volCol){
					alert(" Volume Collected Should be equal to Volume Required");
					return false;
				}
				return true;
			}
			function fastingEnable(){
				if(document.getElementById('fasting').checked){
					document.getElementById('fastingHours').value="";
					document.getElementById('fastingHours').disabled=false;
					$('#fastingHours').addClass('input_field_small validate[required,custom[onlyNumbers],maxSize[2],max[24]] validate[required]');
					$("#labSample").validationEngine();
				}else{
					document.getElementById('fastingHours').value="";
					document.getElementById('fastingHours').disabled=true;
					$('#fastingHours').removeClass();
				}
			}
			function onSave(){
				currDateNTime();
				set('saveSample'); 	
			}
			function set(target){
				document.labSample.dispatch.value=target;
			}
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
				var currHH = new Date().getHours();
				var currSS = new Date().getSeconds();
				var currMM = new Date().getMinutes();
			<%	if(sampleID==null){%>
					document.getElementById("date").value = currDay+"/"+(currMonth+1)+"/"+currYear ;
					document.getElementById("time").value = currHH+":"+currMM+":"+currSS;
			<%	}%>
			}	
			function printLabel(){
				var patientID=document.labSample.patientID.value;
				var a=document.labSample.patientName.value;
				var pat= new Array();
				pat=a.split(' ');
				var patientName=pat[0];
				var age='22';
				var gender='M';
				var labName=document.labSample.labName.value;
				var testName=document.labSample.testName.value;
				var date=document.labSample.date.value;
				var ctime=document.labSample.time.value;
				var url='bottlelabel.jsp?patientID='+patientID+'&patientName='+patientName+'&age='+age+'&gender='+gender+'&labName='+labName
				+'&testName='+testName+'&date='+date+'&time='+ctime;
				//alert(url);
				targetWin = window.open(url,'123','height=50, width=50');
				targetWin.focus();
			}
			/* function valiVolume(val){
				if(document.getElementById("volumeRequired").value > val){
					alert('Collected Volume Should be Greater then or equal to required volume');
					document.getElementById("volumeCollected").focus();
				}
			} */
			/*function fastHours(val){
				if(val>24){
					alert('fasting hours should not be greater than 24 hours');
					document.getElementById("fastingHours").value='0';
					document.getElementById("fastingHours").focus();
				}
			}*/
			function displayErrorMessage(val){
				alert(val);
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
		
								$(document).ready(function() {
				
									$("#labSample").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	<%								String uniqueID=""; String testName=""; String volume="",tid="";;
									if(list1.size()>0 ){
										String patId="";
										String patFirstName="";
										String patLastName="";
										String patAge="";
										String patGender="";
										String patVisitId="";
										String patConsDoc="";
										String remarks="";
										String floorName="";
										String bedNo="";
										String nursingStn="";
										String episodeId="";
									
									Iterator it1  = list1.iterator();
									if(request.getParameter("uniqueID")!=null){
										String arr[]=request.getParameter("uniqueID").split(",");
										uniqueID=arr[0];
									}
									if(request.getParameter("sampleID")!=null){
										uniqueID=sampleID;
									}
									if(request.getParameter("tid")!=null){
										tid = request.getParameter("tid");
									}
									
									SimpleDateFormat sdfDate1 		= 	new SimpleDateFormat("dd/MM/yyyy");
									SimpleDateFormat sdfDate2 		= 	new SimpleDateFormat(util.getDateFormat());
									while(it1.hasNext()){
										SampleCollectionSearchOutputVO sampleCollection= (SampleCollectionSearchOutputVO)it1.next();
										if((sampleCollection.getUniqueID()).equals(uniqueID))	{
										    String patientId	=	sampleCollection.getPatientID();
											
											if(request.getParameter("sampleID")!=null){
												testName=sampleCollection.getTestName();
												//volume=String.valueOf(sampleCollection.getVolumeRequired());
												volume=sampleCollection.getVolumeRequired();
											}else{
												testName=request.getParameter("testName");
												volume=request.getParameter("volume");
											}
										    EpisodeDetailsTbl epiBean = null;
											if(sampleCollection.getEpisodeID()!=null && !sampleCollection.getEpisodeID().equals("")){
												epiBean	=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",sampleCollection.getEpisodeID(),0,0);
											}
											
											if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
											   	byte[] patIdCardImage;
												patIdCardImage=Base64.encodeBase64(epiBean.getPatientDetailsTbl().getPhotoIdCard());%>
												document.getElementById('imagePath').style.display='block';
												createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
								<%			}else{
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
											if(patientId!=null && !patientId.equals("") && episodeId!=null && !episodeId.equals("")){										
												bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
												
											}
											if(bookBedBean!=null){
												if(bookBedBean.getMasterBedTbl()!=null){
													if(bookBedBean.getMasterBedTbl().getBedCode()!=null){
														bedNo	=	bookBedBean.getMasterBedTbl().getBedCode();
													}
													if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
														floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
													}
													if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null ){
														nursingStn	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
													}
												}
											}
											if(epiBean!=null && epiBean.getPatientDetailsTbl()!=null){
												if(epiBean.getPatientDetailsTbl().getPatientId()!=null){ 
													patId =epiBean.getPatientDetailsTbl().getPatientId();
											    }
												if(epiBean.getPatientDetailsTbl().getDob()!=null){ 
													patAge =util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()));%>
													document.getElementById("age").value='<%=patAge%>';
											    <%}
												if(epiBean.getPatientDetailsTbl().getFirstName()!=null){ 
													patFirstName =epiBean.getPatientDetailsTbl().getFirstName();
											    }
												if(epiBean.getPatientDetailsTbl().getLastName()!=null){
													patLastName=epiBean.getPatientDetailsTbl().getLastName();
											    }
												if(epiBean.getEpisodeId()!=null){
													patVisitId=epiBean.getEpisodeId();
												}
												if(epiBean.getEmpDetailsTbl()!= null && epiBean.getEmpDetailsTbl().getFirstName()!=null){
													patConsDoc=epiBean.getEmpDetailsTbl().getFirstName();
												}
												if(epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
													patGender=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
												}	
												if(sampleCollection.getRemarks()!=null){
													remarks=sampleCollection.getRemarks();
												}	
													
											}%>
								});					
												      
		</script> 
	</head>

	<body onload="currDateNTime()">
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Sample Collection</h3>    
				</div>
		<FORM name="labSample" id="labSample" action="savesampledetail.do" method="post">
			<table width="100%" border="0">
				<tr>
					<td>
						<table width=100%>
							
								<%if(epiBean!=null && epiBean.getEpisodeType()!=null){
										if(epiBean.getEpisodeType().equalsIgnoreCase("ipd")  || epiBean.getEpisodeType().equalsIgnoreCase("dac") || epiBean.getEpisodeType().equalsIgnoreCase("emg")){%>
											<table width="100%">
												<tr>
													<td>
													<div id="patientBanner" class="patientBanner">
														<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
															<tr>
																<td width="13%">Patient Name</td>
																<td width="15%">:&nbsp;&nbsp;<strong><label id="patName" name="patName" ><%=patFirstName+"  "+patLastName%></label></strong></td>
																<td width="13%">Patient ID</td>
																<td width="13%">:&nbsp;&nbsp;<strong><label id="patientId" name="patientId"><%=patId %></label></strong></td>
																<td width="15%">Age</td>
																<td width="20%">:&nbsp;&nbsp;<strong><label id="years" name="years"><%=patAge %></label></strong></td>
																<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
															</tr>
															<tr>
																<td>Visit ID</td>
																<td>:&nbsp;&nbsp;<strong><label id="visit" name="visit"><%=patVisitId %></label></strong></td>
																<td>Gender </td>
																<td>:&nbsp;&nbsp;<strong><label id="gender" name="gender"><%=patGender %></label></strong></td>
																<td>Consulting Doctor</td>
																<td>:&nbsp;&nbsp;<strong><label id="doctor" name="doctor"><%=patConsDoc %></label></strong></td>
																<td></td>
															</tr>
															<tr>
																<td>Floor </td>
																<td>:&nbsp;&nbsp;<strong><label id="floor" name="floor"><%=floorName %></label></strong></td>
																<td>Nursing station</td>
																<td>:&nbsp;&nbsp;<strong><label id="nurstn" name="nurstn"><%=nursingStn %></label></strong></td>
																<td>Bed Number </td>
																<td>:&nbsp;&nbsp<strong><label id="bedno" name="bedno"><%=bedNo %></label></strong></td>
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
																<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" ><%=patFirstName+"  "+patLastName%></label></strong></td>
																<td width="15%">Patient ID</td>
																<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"><%=patId %></label></strong></td>
																<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="70" height="70"></div></td>
															</tr>
															<tr>
																<td>Age</td>
																<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years"><%=patAge %></label></strong></td>
																<td>Visit ID</td>
																<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit"><%=patVisitId %></label></strong></td>
																<td></td>
															</tr>
															<tr>
																<td>Gender </td>
																<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender"><%=patGender %></label></strong></td>
																<td>Consulting Doctor</td>
																<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor"><%=patConsDoc %></label></strong></td>
																<td></td>
															</tr>
													    </table>
													</div>
													<div id="patientbannerRight" class="patientbannerRight"></div>
												</td>
											</tr>
								    </table>
									
						  <%}
						 }%>
								
								<tr>
									<td>
										<table width="100%" border="0" id="tblSearch">
											<tr>
												<input type="hidden" name="uniqueID" id="uniqueID" value="<%= request.getParameter("uniqueID")%>" /></td>
												<td align="right">Patient ID</td>
												<td align="left"><input type="text" name="patientID" id="patientID" class="input_field_medium" readonly <%=disabled%> value="<%=sampleCollection.getPatientID()%>" /></td>
												<td align="right">Sample Type</td>
												<td align="left">	<input type="hidden"  name="sampleTypeID" id="sampleTypeID" class="input_field_medium" value="<%=sampleCollection.getSampleTypeID()%>"/>
													<input type="text" readonly <%=disabled%> name="sampleType" id="sampleType" class="input_field_medium" value="<%=sampleCollection.getSampleType()%>"/></td>
												<td align="right">Fasting</td>
												<td align="left">
										<% 			//if (sampleCollection.isFasting()!=null){
														if(sampleCollection.isFasting()){%>
													<input type="checkbox" checked <%=disabled%> id="fasting" name="fasting" />
										<%	//		}
										}else{%>
													<input type="checkbox" <%=disabled%>  onclick="fastingEnable()" id="fasting" name="fasting" />
										<%			}%>
												</td>
											</tr>
											<tr>
												<td align="right">Patient Name</td>
												<td align="left"><input type="text" id="patientName" name="patientName" <%=disabled%>  readonly class="input_field_medium" value="<%=sampleCollection.getPatientName()%>"/></td>
													<input type="hidden" name="gender" id="gender" class="input_field_small" value="<%=sampleCollection.getGender()%>"/>
													<input type="hidden" name="age" id="age" class="input_field_small" value="<%=sampleCollection.getDOB()%>"/>
												<td align="right">Container Type</td>
												<input type="hidden" name="containerType" id="containerType"   value="<%=sampleCollection.getContainerTypeID()%>"/>
												<td align="left"><input type="text" readonly <%=disabled%> class="input_field_medium" value="<%=sampleCollection.getContainerTypeDesc()%>"/> </td>
												<td align="right">Fasting Hours</td>
												<td align="left"><input type="text" size="4" maxlength="2" disabled value="<%= sampleCollection.getFastingHours()%>" <%=readonly%> id="fastingHours" name="fastingHours" /></td>
											</tr>
											<tr>
												<td align="right">Episode ID</td>
												<td align="left"><input type="text" readonly <%=disabled%> id="episodeID" name="episodeID" class="input_field_medium" value="<%=sampleCollection.getEpisodeID()%>"/></td>
												<td align="right">Volume Required</td>
												<td align="left"><input type="text" readonly <%=disabled%> size="20" id="volumeRequired" name="volumeRequired" class="input_field_small" value="<%=sampleCollection.getVolumeRequired()%>"/></td>
												<td align="right">Collection Site</td>
												<td align="left">
													<select name="collectionSiteID" id="collectionSiteID" class="input_field_mdropdown" <%=disabled%> >
														<option value="">Select...</option>
												<% 		try{
															Hashtable ht= util.getCollectionSite();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															String id=""; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = listOfIds.get(i).toString();
																	desc = ht.get(Integer.parseInt(id)).toString();
																	if(sampleCollection.getCollectionSiteID().equals(id)){%>
																<option selected value="<%=id%>" > <%=desc%></option>
												<%					}else{ %>
																<option value="<%=id%>" > <%=desc%></option>
												<%					}
																} 
															}
														}catch(Exception ex){ex.printStackTrace();}%>
													</select>
												</td>
											</tr>
											<tr>
												<td align="right">Test Name</td>
														<input type="hidden" id="testID" name="testID" readonly value="<%=request.getParameter("testID")%>"/>
														<input type="hidden" id="tname" name="tname" readonly value="<%=request.getParameter("testName")%>"/>
												<td align="left"><input type="text" id="testName" name="testName" size="20" class="input_field_medium" readonly <%=disabled%> value="<%=request.getParameter("testName")%>"/></td>
												<td align="right">Sample Collected By</td><input type="hidden" id="personID" class="input_field_medium" value="<%=user.getEmpDetailsTbl().getEmployeeId()%>" name="personID" <%=disabled%>/></td>
												<td align="left"><input type="text" id="person" readonly class="input_field_medium" value="<%=user.getEmpDetailsTbl().getFirstName()%>" name="person"/></td>
												<td align="right">Collection Route</td>
												<td align="left">
													<select name="collectionRouteID" id="collectionRouteID" class="input_field_mdropdown" <%=disabled%>>
														<option value="">Select...</option>
													<% 	try{
															Hashtable ht= util.getCollectionRoute();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															String id=""; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = listOfIds.get(i).toString();
																	desc = ht.get(Integer.parseInt(id)).toString();
																	if(sampleCollection.getCollectionRouteID().equals(id)){%>
																<option selected value="<%=id%>" > <%=desc%></option>
													<%				}else{%>
																<option value="<%=id%>" > <%=desc%></option>
													<%				}
																} 
															}
														}catch(Exception ex){ex.printStackTrace();}%>
													</select>
												</td>
											</tr>
											<tr>
												<%String priority="";
												if(sampleCollection.getPriority()!=null){
													priority=sampleCollection.getPriority();
												}%>
												<td align="right">Priority</td>
												<td align="left">
													<select id="priority" name="priority" class="input_field_mdropdown" <%=disabled%>>
												<%	if(priority.equalsIgnoreCase("Low")){%>
														<option selected value="Low">Low</option>
												<%	}
													if(priority.equalsIgnoreCase("Medium")){%>
														<option selected value="Medium">Medium</option>
												<%	}if(priority.equalsIgnoreCase("High")){%>
														<option selected value="High">High</option>
												<%	}else{%>
														<option value="">Select...</option>
														<option value="Low">Low</option>
														<option value="Medium">Medium</option>
														<option value="High">High</option>
													</select>
												</td>
												<%	}%>
												<td align="right">Collection Method</td>
												<td align="left">
													<select name="collectionMethodID" id="collectionMethodID" class="input_field_mdropdown" <%=disabled%>>
														<option value="">Select...</option>
													<%	 try{
															Hashtable ht= util.getCollectionMethod();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															String id=""; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = listOfIds.get(i).toString();
																	desc = ht.get(Integer.parseInt(id)).toString();
																	if(!id.equals("1002") && sampleCollection.getCollectionMethodID().equals(id)){%>
															<option value="<%=id%>" selected="true" > <%=desc%></option>
													<%				}else{%>
															<option value="<%=id%>"  > <%=desc%></option>
															
													<%				}
																} 
															}
														}catch(Exception ex){ex.printStackTrace();}%>
													</select>
												</td>
												<td align="right">Date of Collection</td>
												<%	String cdate="";
													String ctime="";
													SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
													if(sampleID!=null){
														String arr2[]=sampleCollection.getTime().split(" ");
														if(arr2.length==2){
															cdate=arr2[0];
															//sampleCollection.setDateOfCollection(util.convertDateFormat(sdf.format(sampleCollection.getDateOfCollection()),"yyyy-mm-dd","dd/mm/yyyy"));
															sampleCollection.setDateOfCollection(sampleCollection.getDateOfCollection());
															sampleCollection.setTime(arr2[1]);
														}
													}%>		 
												 
												<td align="left"><input type="text" readonly <%=disabled%> id="date" name="date" class="input_field_small" value="<%=sampleCollection.getDateOfCollection()%>"/></td>
											</tr>
											<tr>
												
												<td align="right">Consent Taken</td>
												<td align="left">
												<%	 if (sampleCollection.isConsentTaken()){%>
													<input type="checkbox" checked <%=disabled%> id="consentTaken" name="consentTaken"/>
												<%	}else{%>
													 <input type="checkbox" <%=disabled%>  id="consentTaken" name="consentTaken"/>
												<%	}%>
												</td>
												<td align="right">Volume Collected<span class="mandatory">*</span></td>
												<td align="left"><input maxlength="3" type="text"  size="5" class="input_field_small validate[required,custom[number]]" value="<%= sampleCollection.getVolumeCollected()%>" <%=readonly%>  id="volumeCollected" name="volumeCollected" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[40]]"/> ml</td>
												<td align="right">Time of Collection</td>
												<td align="left"><input type="text" readonly  <%=disabled%> id="time" name="time" class="input_field_small" value="<%=sampleCollection.getTime()%>" /></td>
											</tr>
											<tr>
												
												<td align="right">Remarks </td>
												<td align="left">
													<textarea name="remarks" id="remarks" <%=readonly%> rows="5" cols="25" style="overflow:auto" ><%=remarks%></textarea>
												</td>
												
												<td>&nbsp;</td>
												<td>&nbsp;</td>
											</tr>
										</table>
									</td>
								</tr>  
	  <%	 							}
									}
								} %>
								<TR>
		<% 						if(sampleID==null){	%>	
									<TH colspan="2" class=tblFooters align=right >   <input type="hidden" name="tid" value="<%=tid%>"/>   
										<input type="submit" onclick="onSave() " name="save" id="save" value="Save & Print" >
										<input type="reset"  value="Reset" >
									</TH> 
		<%						}else{%>
									<TH colspan="2" class=tblFooters align=right >
										<input type="button"  value="Close" onclick='window.close()'>
									</TH>
		<%						}%>
								</tr>
									<input type="hidden" name="dispatch" />
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
									<input type="hidden" id="sampleId" name="sampleId" value="<%=request.getParameter("sampleID")%>"/>
									<input type="hidden" name="testype" id="testype" value="<%=testType%>"/>
									<input type="hidden" name="age" id="age" value=""/>
									
						</table>
					</td>		
				</tr>			
			</table>
		</FORM>
	</div>
</div>
</body>