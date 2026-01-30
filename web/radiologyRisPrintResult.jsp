	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.HashMap"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.RadiologyDAO" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.RadiologyPatResTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.EmpDetailsTbl" %>
	<%@ page import	=	"java.util.Date" %>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<% SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<% SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm:ss"); %>
	<% SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<!DOCTYPE html>
		<html>
		
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Radiology Result Entry ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<!--<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
				<style>
				@page 	{ 
				    size: auto;   /* auto is the initial value */ 

				    /* this affects the margin in the printer settings */ 
				    margin: 25mm 10mm 15mm 10mm;
		        } 
				body{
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
			    p{
					padding: 0px;
					margin: 0px;
			   }
			</style>
			<script> 
			    window.onload = function() {
					
					<%
						ArrayList list1		=	new ArrayList();
						String uniqueID		=	request.getParameter("uniqueID");
						String result		=	request.getParameter("result");
						RadiologyDAO dao    =   new  RadiologyDAO();
						String fullName	=	"";
						String dFullName     = "";
						String patientID = "";
						//String testType = "";
						String testName = "";
						String orderID = "";
						String episodeID = "";
						String resValue="";
						String gender        = "";
						String autherizedBy="";
						String designation="";
						String[] 	authby=null;
						byte[] RISSignature=null;
						byte[] Signature=null;
						Date authDate = new Date();
						Date pDate         =  new Date();
						RadiologyPatResTbl radObj=null;
						EmpDetailsTbl	empObj=null;
						String doctorSign  ="";
						String design  ="";
						String docName  ="";
						
						if(uniqueID!=null){
							list1			=	 util.tableDetailsList("RadiologyPatResTbl","patientResultId",uniqueID,"","","","");// util.getPatientResultDetails(uniqueID);
							 dao.updateServiceConfirmation(uniqueID);
						}
						HttpSession ss		=	request.getSession();
						ss.setAttribute("uniqueID",uniqueID);
						RadiologyPatResTbl radioVO = new RadiologyPatResTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
								  radioVO= (RadiologyPatResTbl)it1.next();
									 authDate = radioVO.getGeneratedTime();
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
										}	
										if(radioVO.getPatientDetailsTbl()!=null){
											patientID = radioVO.getPatientDetailsTbl().getPatientId();
										}if(radioVO.getEpisodeServiceRenderedTbl()!=null){
										   orderID = radioVO.getEpisodeServiceRenderedTbl().getOrderId();
										   radObj=(RadiologyPatResTbl) util.getObject("RadiologyPatResTbl","patientResultId",uniqueID,0,0);
										  //radObj=	(RadiologyPatResTbl) util.getObjectWithTwoConditions("RadiologyPatResTbl","patientResultId",uniqueID,"episodeServiceRenderedTbl.serviceRenderedId",orderID);
									    }if(radioVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										   gender  = radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									    }if(radioVO.getEpisodeDetailsTbl()!=null&&radioVO.getEpisodeDetailsTbl().getEpisodeId()!=null){
											episodeID = radioVO.getEpisodeDetailsTbl().getEpisodeId();
										}if(radioVO!=null && radioVO.getEpisodeDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
											}
											dFullName	=	radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
											//designation
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation().equals("")){
												design	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation();
											}
									
									    }
										/*if(radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc()!=null&&!radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc().equals("")){
											testType = radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc();
										}*/
										if(radioVO.getEpisodeServiceRenderedTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											testName = radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}if(!radioVO.getResult().equals("")){
											resValue = radioVO.getResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("Impression","<b>Impression</b>").replaceAll("BIRADS", "<h5>BIRADS</h5>").replaceAll("\'", "");
										}
										if(radObj!=null && !radObj.equals("")){
											
											if(radObj.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature()!=null && !radObj.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature().equals("") ){
												doctorSign=radObj.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString();
												 empObj=(EmpDetailsTbl) util.getObject("EmpDetailsTbl","employeeId",doctorSign,0,0);
												 if(empObj!=null && empObj.getDigitalSignature()!=null){
														Signature=Base64.encodeBase64(empObj.getDigitalSignature());
												 }
												 if(empObj!=null && empObj.getFirstName()!=null){
														autherizedBy="Dr. "+empObj.getFirstName();
												 }
												 if(empObj!=null && empObj.getMiddleName()!=null){
														autherizedBy=autherizedBy+" "+empObj.getMiddleName();
												 }
												 if(empObj!=null && empObj.getLastName()!=null){
														autherizedBy=autherizedBy+" "+empObj.getLastName();
												 }
												 if(empObj!=null && empObj.getDesigation()!=null){
														designation=designation+" "+empObj.getDesigation();
												 }
												if(Signature!=null){
												%>
												createThumbNailForPhoto('<%=new String(Signature)%>')
												<%}
											}
											/* if(radObj.getDocName()!=null && !radObj.equals("")){
												docName=radObj.getDocName();
											}else{
												System.out.println("doctor name");
												docName="";
											} */
										}
	
                                    }						
						} %>
						       var resVal = "<%=resValue%>";
							  // alert("Gopi");
							  document.getElementById("finalRadResult").innerHTML = resVal;		
					          window.print(); 
				}
				function createThumbNailForPhoto(imag){
					imag = 'data:image/png;base64,'+imag;
					photoCard.setAttribute("src", imag);
			}
			</script>
	</head>
	<body>
	    <div id="content">            
            <div id="wrapper1">
				<form>
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="right" >
							<tr>
								<th width="100%" colspan="1">
								    <div width="100%"><br/><br/><br/><br/><br/><br/>
									    <span style="float:right"></span>
									</div>
									<table style="border:2px solid #000; font-size:8px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									       <TR>
												<TD width="19%"><strong>Patient Name</strong> </TD>
												<TD width="30%"><%=fullName%></TD> 
												<TD width="25%"><strong>Patient ID </strong></TD>
												<TD width="26%"><%=patientID%></TD>
											</TR>
											<TR>
												<TD align="left"><strong>Gender</strong> </TD>
												<TD><%=gender%></TD> 
												<TD width="25%"><strong>Age   </strong></TD>
												 <% 
												int age3=0;
												if(radioVO!=null && radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getDob()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("")){
												   String age = util.convertDatetoAge(sdf.format((Date)(radioVO.getPatientDetailsTbl().getDob())));
												
													if(age.indexOf("Yrs")!=-1){
													String age2[]= age.split("Yrs");
													age3=Integer.parseInt(age2[0].trim());
													}else if(age.indexOf("Yr")!=-1){
													String age2[]= age.split("Yr");
													age3=Integer.parseInt(age2[0].trim());
													}	
												} %>
												<TD><%=age3+"Y"%></TD>  
											</TR>
											<TR>
												<TD align="left"><strong>Order Id</strong> </TD>
												<TD><%=orderID%></TD> 
												<TD><strong>Visit Id</strong></TD>
												<TD><%=episodeID%></TD>  
											</TR>
											<TR>
												<TD align="left"><strong>Ref.Doctor</strong> </TD>
												<TD>DR. <%=dFullName%></TD> 
												<TD><strong>Test Name</strong></TD>
												<TD><%=testName%></TD>  
											</TR>
											
									</table>
								</th>
                            </tr>
                        </thead>
						
						
                        <tbody align="left">
						
							<TR >
								<TH height="20" colspan="4" style="height:40px;text-align:center;font-size: 20px;"><strong>Department of Radiology</strong></TH>
							</TR>
							<TR>
								<td align="left"><div name="finalRadResult" id="finalRadResult"></div></td>
							</TR>
					
										<tr>
										    <td>
												<table width="100%">
													<tr>
															<tr>
														<td colspan="2">&nbsp;</td>
														</tr>
														
														<%
														
														if(empObj!=null && autherizedBy!=null && empObj.getDigitalSignature()!=null) {
														if(empObj!=null && empObj.getDigitalSignature()!=null) {%>
														<tr>
																<td></td>
															   <td align="right" colspan="2" width="25%" ><div style="display1" id="imagePath" align="Right"><img id="photoCard" width="70" height="80"></div></td>
														</tr>
														<%} %>
														<%if(autherizedBy!=null && !autherizedBy.equals("")) {%>
														<tr>
														<td colspan="2">&nbsp;</td>
														<td align="right" width="30%"><%=autherizedBy%></td> 
														</tr>
														<%} 
														 if(empObj!=null && empObj.getDesigation()!=null){%>
														<tr>
														<td colspan="2">&nbsp;</td>
														<td align="right" width="30%"><%=designation%></td> 
														</tr>
														 <%}
														 if(empObj!=null && empObj.getDigitalSignature()!=null) {%>
														<tr>
															<td colspan="2">&nbsp;</td>
															<td align="right"> <strong>Doctor Name & Sign</strong> </td>
														</tr>
														<tr>
															<td colspan="2">&nbsp;</td>
														</tr>
														 <%}
														}else { if(docName!=null && !docName.equals("")) {%> <!-- doctor name and designation with out authorization -->
														<tr>
														<td colspan="2">&nbsp;</td>
														<td align="right" width="30%"><strong><%=docName%><strong></td> 
														</tr>
														<%}else if(docName!=null && docName.equalsIgnoreCase("NULL")){%>
															<td></td>
													<%	}else {%>
													<td></td>
											<%	} 
														 if(design!=null && !design.equals("")){%>
														<tr>
														<td colspan="2">&nbsp;</td>
														<td align="right" width="30%"><strong><%=design%></strong></td> 
														</tr>
														<tr>
														 <td colspan="2">&nbsp;</td>
														 <td align="right"> <strong>Authorised Signature</strong> </td>
														 </tr>
														 <%}else{%>
															 <tr>
														 <td colspan="2">&nbsp;</td>
														 <td align="right"> <strong>Authorised Signature</strong> </td>
														 </tr>
														<% }
														 
														 }%>
														 
													</tr>
												</table>
                                            </td>											
										</tr>
									<tr>
									 <TD><strong></br>
									</strong></TD>
							</tr>
						</tbody>
				    </table>
		        </form>
		    </div>
		</div>
	</body>
</html>
