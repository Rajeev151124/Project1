	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.NecularMedicineDAO" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.NuclearMedPatResultAuthTbl" %>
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
				<title>..:: Neura - Necular Medicine Result Entry ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<!--<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
			<script> 
			    window.onload = function() {
					<%
						ArrayList list1		=	new ArrayList();
						String uniqueID		=	request.getParameter("uniqueID");
						String result		=	request.getParameter("result");
						NecularMedicineDAO dao    =   new  NecularMedicineDAO();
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
						String[] authby=null;
						byte[] autherizedSignature=null;
						Date authDate = new Date();
						Date pDate         =  new Date();
						if(uniqueID!=null){
							list1			=	 util.tableDetailsList("NuclearMedPatResultAuthTbl","nuclearMedPatientResultTbl.patientResultId",uniqueID,"","","","");// util.getPatientResultDetails(uniqueID);
							 dao.updateServiceConfirmation(uniqueID);
						}
						HttpSession ss		=	request.getSession();
						ss.setAttribute("uniqueID",uniqueID);
						NuclearMedPatResultAuthTbl nuclearMdVO = new NuclearMedPatResultAuthTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
						        nuclearMdVO= (NuclearMedPatResultAuthTbl)it1.next();
									 authDate = nuclearMdVO.getGeneratedTime();
									if(nuclearMdVO!=null){
										if(nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getFirstName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getFirstName().equals("") ){
											fullName    = nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											fullName	= fullName+". "+nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getFirstName();
											if(nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMiddleName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMiddleName().equals("")){
												fullName	=	fullName+" "+nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMiddleName();
											}
											if(nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getLastName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getLastName().equals("")){
												fullName	=	fullName+" "+nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getLastName();
											}
										}	
										if(nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl()!=null){
											patientID = nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getPatientId();
										}if(nuclearMdVO.getNuclearMedPatientResultTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl()!=null){
										   orderID = nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl().getOrderId();
									    }if(nuclearMdVO.getNuclearMedPatientResultTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										   gender  = nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									    }if(nuclearMdVO.getNuclearMedPatientResultTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){
											episodeID = nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEpisodeId();
										}if(nuclearMdVO!=null &&nuclearMdVO.getNuclearMedPatientResultTbl()!=null&& nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+nuclearMdVO.getNuclearMedPatientResultTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									    }
										/*if(nuclearMdVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl()!=null&&nuclearMdVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl()!=null&&nuclearMdVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc()!=null&&!nuclearMdVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc().equals("")){
											testType = nuclearMdVO.getRadiologyPatientResultTbl().getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc();
										}*/
										if(nuclearMdVO.getNuclearMedPatientResultTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											testName = nuclearMdVO.getNuclearMedPatientResultTbl().getNuclearMedPatAckTbl().getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}if(nuclearMdVO.getNuclearMedPatientResultTbl()!=null&&nuclearMdVO.getNuclearMedPatientResultTbl().getFinalRadResult()!=null&!nuclearMdVO.getNuclearMedPatientResultTbl().getFinalRadResult().equals("")){
											resValue = nuclearMdVO.getNuclearMedPatientResultTbl().getFinalRadResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}
										//added by venky
										if(nuclearMdVO.getGeneratedBy()!=null&!nuclearMdVO.getGeneratedBy().equals("")){
										 autherizedBy=nuclearMdVO.getGeneratedBy();
										 authby=autherizedBy.split("-");
										 autherizedBy=authby[1];
										}
										if(nuclearMdVO.getUserProfilesTbl()!=null && nuclearMdVO.getUserProfilesTbl().getEmpDetailsTbl()!=null && nuclearMdVO.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature()!=null){
											autherizedSignature=Base64.encodeBase64(nuclearMdVO.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature());%>
											//alert("venky");
											document.getElementById('imagePath').style.display='block';
											createThumbNailForPhoto('<%=new String(autherizedSignature)%>')
										<%}
                                    }						
						} %>
						       var resVal = "<%=resValue%>";
							  document.getElementById("finalRadResult").innerHTML = resVal;		
					          window.print(); 
				}
				function createThumbNailForPhoto(imag){
					//alert("venky");
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
			   <h3>Print</h3>    
			</div>
			<div id="details" >
			<table width="100%" >
			 <tr>
			 <table width="100%">
								
				<tr>
					<td><div align="left" id="innerOpdDiv">
					<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
					
				</tr>				
								</table>
			 <td> 
					<TABLE width="100%" border="1">
						<TBODY>
							<TR>
								<TD width="19%"><strong>Patient Name</strong> </TD>
								<TD width="30%"><%=fullName%></TD> 
								<TD width="25%"><strong>Patient ID </strong></TD>
								<TD width="26%"><%=patientID%></TD>
							</TR>
							<TR>
								<TD><strong>Gender</strong> </TD>
								<TD><%=gender%></TD> 
								<TD><strong>Age</strong></TD>
								 <% 
							    int age3=0;
							    if(nuclearMdVO!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl()!=null && nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getDob()!=null && !nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getFirstName().equals("")){
							       String age = util.convertDatetoAge(sdf.format((Date)(nuclearMdVO.getNuclearMedPatientResultTbl().getPatientDetailsTbl().getDob())));
								
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
								} %>
								<TD><%=age3+"Y"%></TD>  
							</TR>
							<TR>
								<TD><strong>Order Id</strong> </TD>
								<TD><%=orderID%></TD> 
								<TD><strong>episode Id</strong></TD>
								<TD><%=episodeID%></TD>  
							</TR>
							<TR>
								<TD><strong>Ref.Doctor</strong> </TD>
								<TD>DR. <%=dFullName%></TD> 
								<TD><strong>Test Name</strong></TD>
								<TD><%=testName%></TD>  
							</TR>
						</TBODY>
					</TABLE>
				   <br/><br />
				<TABLE width="100%">
					<tbody>
					    <TR >
							<TH height="21" colspan="4"><strong>Department of Nuclear Medicine</strong></TH>
						</TR>
						<TR>
						  <td align="left"><div name="finalRadResult" id="finalRadResult"></div></td>
						</TR>
					</TBODY>
				</TABLE>
				</table>
		<br />
		<br />
			<table width="100%">	
				<tr>
					<td align="left"> <strong>Comments : </strong><%= nuclearMdVO.getNuclearMedPatientResultTbl().getComments()%></td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
					
				</tr>
				<tr>
			        <%if(authDate!=null){ %>	
					  <td align="left"> <strong>Authorised ON : </strong><%=sdf2.format(authDate)%></td>
					  <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="Right"><img id="photoCard" width="104" height="127"></div></td>
					<%}else{ %>
					  <td align="left"> <strong>Authorised ON : </strong></td>
					  </td>
					   <td align="right" colspan="2" width="25%" ><div style="display:none;" id="imagePath" align="center"><img id="photoCard" width="104" height="127"></div></td>
					<%} %> 
				</tr>
				<tr>
					<td align="left"> <strong>Printed ON : </strong><%=sdf1.format(pDate)%></td>
					<td colspan="2" align="right"> <strong><%=autherizedBy%></strong> </td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
					<td align="right"> <strong>Authorised Signature</strong> </td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
			</table>
			</div>
			</div>
		</div>
	</body>
</html>


