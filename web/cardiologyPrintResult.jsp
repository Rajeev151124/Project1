	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.CardiologyDAO" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyPatientResultAuthorizationTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyPatientResultTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl" %>
	<%@ page import	=	"com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
	
	<%@ page import	=	"java.util.Date" %>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
	<% SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat()); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Cardiology Result Entry ::..</title>
				<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
				<link href="css/style.css " type="text/css" rel="stylesheet">
				<!--<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
			<style>	
			@page  
			{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 5mm 10mm 30mm 10mm; 
			}
			</style>
			<script> 
			
			    window.onload = function() {
					
					<%
						ArrayList list1		=	new ArrayList();
						String uniqueID		=	request.getParameter("uniqueID");
						String result		=	request.getParameter("result");
						CardiologyDAO dao    =   new  CardiologyDAO();
						String fullName	=	"";
						String dFullName     = "";
						String patientID = "";
						//String testType = "";
						String testName = "";
						String orderID = "";
						String episodeID = "";
						String resValue="";
						String gender        = "";
						String autherizedBy1="";
						String autherizedBy="";
						String[] 	authby=null;
						String[] 	authby1=null;
						byte[] autherizedSignature=null;
						Date authDate = null;
						Date pDate     =  new Date();
						Date testedOn = null;
						String refDoctor="";
						String drQalification="";
						byte[] barImage = null;
						String category         =    "";
						
						if(uniqueID!=null){
							list1			=	 util.tableDetailsList("CardiologyPatientResultAuthorizationTbl","radiologyPatientResultTbl.patientResultId",uniqueID,"","","","");// util.getPatientResultDetails(uniqueID);
							 dao.updateServiceConfirmation(uniqueID);
						}
						HttpSession ss		=	request.getSession();
						ss.setAttribute("uniqueID",uniqueID);
						CardiologyPatientResultAuthorizationTbl radioVO = new CardiologyPatientResultAuthorizationTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
								  radioVO= (CardiologyPatientResultAuthorizationTbl)it1.next();
									 authDate = radioVO.getGeneratedTime();
									if(radioVO!=null){
										
										if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId().toString()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId().toString().equals("")){
										   category  = radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId().toString();
										   System.out.println(category);
									    }

										if(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getFirstName()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getFirstName().equals("") ){
											fullName    = radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											fullName	= fullName+". "+radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getFirstName();
											if(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMiddleName()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMiddleName().equals("")){
												fullName	=	fullName+" "+radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMiddleName();
											}
											if(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getLastName()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getLastName().equals("")){
												fullName	=	fullName+" "+radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getLastName();
											}
										}	
										if(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null){
											patientID = radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getPatientId();
										}if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null){
										   orderID = radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getOrderId();
									    }if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										   gender  = radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									    }if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){
											episodeID = radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEpisodeId();
											
										}if(radioVO!=null &&radioVO.getRadiologyPatientResultTbl()!=null&& radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									    }
										if(radioVO!=null &&radioVO.getRadiologyPatientResultTbl()!=null && radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getRefDoctor()!=null &&  !radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getRefDoctor().equals("") ){
											refDoctor=radioVO.getRadiologyPatientResultTbl().getEpisodeDetailsTbl().getRefDoctor();
										}
										/*if(radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc()!=null&&!radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc().equals("")){
											testType = radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc();
										}*/
										if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											testName = radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}if(radioVO.getRadiologyPatientResultTbl()!=null&&radioVO.getRadiologyPatientResultTbl().getFinalRadResult()!=null&!radioVO.getRadiologyPatientResultTbl().getFinalRadResult().equals("")){
											resValue = radioVO.getRadiologyPatientResultTbl().getFinalRadResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}
										
										
										//added by venky
										if(radioVO.getGeneratedBy()!=null&!radioVO.getGeneratedBy().equals("")){
											autherizedBy=radioVO.getGeneratedBy();
											authby=autherizedBy.split("-");
										    autherizedBy=authby[1];
										}
										if(radioVO.getRadiologyPatientResultTbl().getGeneratedBy()!=null&!radioVO.getRadiologyPatientResultTbl().getGeneratedBy().equals("")){
											autherizedBy1=radioVO.getRadiologyPatientResultTbl().getGeneratedBy();
											authby1=autherizedBy1.split("-");
										    autherizedBy1=authby1[1];
										}
										//added by sagar testedOn
										if(radioVO.getRadiologyPatientResultTbl()!=null && radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null && radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null  && radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getGeneratedTime()!=null && !radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getGeneratedTime().equals("")){
											
											testedOn = radioVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getGeneratedTime();
										}
										   
										   if(radioVO.getUserProfilesTbl()!=null && !radioVO.getUserProfilesTbl().equals("") && radioVO.getUserProfilesTbl().getEmpDetailsTbl()!=null && !radioVO.getUserProfilesTbl().getEmpDetailsTbl().equals("") && radioVO.getUserProfilesTbl().getEmpDetailsTbl().getQualification()!=null && !radioVO.getUserProfilesTbl().getEmpDetailsTbl().getQualification().equals("")){
											
											drQalification = radioVO.getUserProfilesTbl().getEmpDetailsTbl().getQualification();
										   } 
										   if(radioVO.getUserProfilesTbl()!=null && radioVO.getUserProfilesTbl().getEmpDetailsTbl()!=null && radioVO.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature()!=null){
											
											autherizedSignature=Base64.encodeBase64(radioVO.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature());%>
											
											
												
												createThumbNailForPhoto('<%=new String(autherizedSignature)%>')
											
											
											
										<%}else{%>
										
											document.getElementById('digisign').style.display='none';
									<%	}
									
									if(radioVO.getRadiologyPatientResultTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getBarcode()!=null){
											System.out.println(barImage);
											barImage=Base64.encodeBase64(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getBarcode());%>
											//System.out.println(barImage);
											createThumbNailForBarCode('<%=new String(barImage)%>')
											
										<%}else{%>
										    document.getElementById('bCode').style.display='none';
									<%	}

                                    }						
						} %>
						       var resVal = "<%=resValue%>";
							  document.getElementById("finalRadResult").innerHTML = resVal;		
					          window.print(); 
				}
				function createThumbNailForPhoto(imag){
					//alert("createThumbNailForPhoto");
					imag = 'data:image/png;base64,'+imag;
					digisign.setAttribute("src", imag);
			}
			   function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
			</script>
	</head>
	<body>
	
		<div id="content">            
			<div id="wrapper1">
			
			<div id="details" >

				<table width="100%" style="display;">
					<tr>
						<td><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
					</tr>
				</table>
			<tr>
			 <td> 
					<TABLE width="100%" border="1">
						<TBODY>
						
							<TR>
								<TD width="10%"><strong>Patient Name</strong> </TD>
								<TD width="30%"><%=fullName%></TD> 
								<TD width="10%"><strong>Patient ID </strong></TD>
								<TD width="30%"><%=patientID%></TD>
							</TR>
							<TR>
								<TD><strong>Gender/Age</strong> </TD>
								<% 
							    int age3=0;
							    if(radioVO!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl()!=null && radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getDob()!=null && !radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getFirstName().equals("")){
							       String age = util.convertDatetoAge(sdf.format((Date)(radioVO.getRadiologyPatientResultTbl().getPatientDetailsTbl().getDob())));
								
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
								} %>
								<TD><%=gender%>/<%=age3+"Y"%></TD> 
								<TD><strong>Ref.Doctor</strong> </TD>
							<%if(refDoctor!=null && !refDoctor.equals("")){ %>
								<TD>DR. <%=refDoctor%></TD> 
							 <%}else  {%>
								<TD>DR. <%=dFullName%></TD>
							 
							 <%}%>  
							</TR>
							<TR>
								<TD><strong>Order Id</strong> </TD>
								<TD><%=orderID%></TD> 
								<TD><strong>Episode Id</strong></TD>
								<TD><%=episodeID%></TD>  
							</TR>
							<TR>
								<TD><strong>Tested On</strong></TD>
								<%if(testedOn!=null){%>
								<TD><%=sdf1.format(testedOn)%></TD> 
								<%}else{%>
								<TD></TD>
								<%}%>
								<TD><strong>Authorised On</strong></TD>
								<%if(authDate!=null){%>
								<TD><%=sdf1.format(authDate)%></TD>  
								<%}else{%>
								<TD></TD>
								<%}%>
							</TR>
						</TBODY>
					</TABLE>
				   <br/><br />
				<TABLE width="100%">
					<tbody>
					  
						<TR>
						  <td align="left"><div name="finalRadResult" id="finalRadResult"></div></td>
						</TR>
					</TBODY>
				</TABLE>
				</table>
		<br />
		<br />
			<table width="98%">	
				<tr>
				<%if(radioVO.getRadiologyPatientResultTbl().getComments()!=null && !radioVO.getRadiologyPatientResultTbl().getComments().equals("")){%>	
					<td colspan="2" style="text-align:left"> <strong>Comments : </strong><%= radioVO.getRadiologyPatientResultTbl().getComments()%></td>
				<%}else{%>	
			                <td></td>
				<%}%>
				</tr>
				<!-- <tr>
					<td align="left"><strong>Note &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; : </strong>Clinically correlate.Kindly discuss if necessary</td>
				</tr> -->
				<tr>
					<td colspan="2" style="text-align:left"><strong>Typed By &nbsp;: </strong><%=autherizedBy1%></td>
				</tr>
				<!-- <tr>
					<td align="left">This report relates to the material submitted in the Lab</td>
				</tr> -->
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr style="display:none;">
			        <%if(testedOn!=null){ %>	
					  <td align="left"> <strong>Tested on &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; : &nbsp;&nbsp;</strong><%=sdf1.format(testedOn)%></td>
					  <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="Right"><img id="photoCard" width="104" height="127"></div></td>
					<%}else{ %>
					  <td align="left"> <strong>Tested on &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; : &nbsp;&nbsp; </strong></td>
					   <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="Right"><img id="photoCard" width="104" height="127"></div></td>
					<%} %> 
				</tr>
				<tr style="display:none;">
			        <%if(authDate!=null){ %>	
					  <td align="left"> <strong>Authorised on &nbsp;&nbsp; : &nbsp;&nbsp;</strong><%=sdf1.format(authDate)%></td>
					   <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="Right"><img id="photoCard" width="104" height="127"></div></td>
					<%}else{ %>
					  <td align="left"> <strong>Authorised ON &nbsp;&nbsp; : &nbsp;&nbsp;</strong></td>
					   <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="Right"><img id="photoCard" width="104" height="127"></div></td>
					<%} %> 
				</tr>
				<tr>
					<td colspan="2" style="text-align:left"> <strong>Printed on :</strong><%=sdf1.format(pDate)%></td>
					
					<td colspan="2" align="right">
					<img id="digisign" src=" "  height= "126" ></br>
					</td>
					
				</tr>
				
				<tr>
				<td></td>
				<td  colspan="2"  align="right"> <strong>Authorised Signature</strong></br></td>
				</tr>
				<tr>
					<td></td>
					<td colspan="2"  style="text-align:right"> <strong><%=autherizedBy%></strong></td>
				</tr>
				<tr>
				<td colspan="2">&nbsp;</td>
				<td colspan="2" align="right"> <strong><%=drQalification%>
				</tr>
				<!-- <tr>
				<td></td>
				<td colspan="2" style="text-align:right"><strong>Cardiologist</strong></td>
				</tr> -->
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				
			</table>
			<table align="center" style="font-size: 12px;">
			<tr>
			<td  align="center">&nbsp;&nbsp;<%=patientID%></td>
			</tr>
			<tr>
			<td align="center" valign="bottom"><img id="bCode" height="18" width="160"/></td> 
			</tr>
		</table>
			</div>
			</div>
		</div>
		
	</body>
</html>


