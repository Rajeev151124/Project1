<%@ page import		=	"java.util.Iterator"%>
<%@ page import		=	"java.util.HashMap"%>
<%@ page import		=	"java.util.Hashtable"%>		
<%@ page import		=	"java.util.Iterator"%>
<%@ page import		=	"java.util.ArrayList"%>
<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
<%@ page import	=	"java.text.SimpleDateFormat" %>
<%@ page import	=	"com.cgsl.neura.bean.DischargeSummaryTbl" %>
<%@ page import	=	"com.cgsl.neura.bean.MasterDepartmentTbl" %>
<%@ page import	=	"com.cgsl.neura.bean.EpisodePayerPlanTbl" %>
<%@ page import	=	"com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import	=	"java.util.Date" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util 	= Utility.getInstance(); %>
<% SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
 SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm:ss");
 SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy ");
 SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat()); 
String patientId = "";
String episodeId = "";
String dFullName     = "";
String dFullName1     = "";
String dFullName2     = "";
String qualification = "";
String qualification1 = "";
String qualification2 = "";
String dFullName3     = "";
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.DischargeSummaryTbl" scope="page" />
<jsp:useBean id="form4" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
<jsp:useBean id="form5" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
<jsp:useBean id="form6" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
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
			    p{
					padding: 0px;
					margin: 0px;
			   }
			   @media print {
					thead {
						display: table-header-group;
					}
		        }
			</style>
	<script> 
	    window.onload = function() {
			<%	String resValue="";
				String Date		=	"";
				String generatedBy = "";
				Integer DeptId =0;
				
				Long EmployeeId =0l;
								form = (DischargeSummaryTbl)util.getObject("DischargeSummaryTbl", "disSummaryId", "", Integer.parseInt(request.getParameter("disSummaryId")), 0l);
					if(form!=null){
								if(form.getEditorData()!=null&&!form.getEditorData().equals("")){
									resValue = form.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
								}
								if(form.getUpdateDate()!=null&&!form.getUpdateDate().equals(""))
								{
									Date = sdft.format(form.getUpdateDate());
								} 
								else if(form.getGeneratedDate()!=null && !form.getGeneratedDate().equals(""))
								{
									Date = sdft.format(form.getGeneratedDate());
								}
								if(form.getGeneratedBy()!=null &&!form.getGeneratedBy().equals(""))
								{
									generatedBy = form.getGeneratedBy();
								}
								else if(form.getUpdatedBy()!=null &&!form.getUpdatedBy().equals(""))
								{
									generatedBy = form.getUpdatedBy();
								}
								if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getPatientId()!=null)
								{
								   patientId = form.getPatientDetailsTbl().getPatientId();
								}
								
								if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEpisodeId()!=null)
								{
								   episodeId = form.getEpisodeDetailsTbl().getEpisodeId();
								}
						
								
								
								if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl() !=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if( form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&  form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")){
												dFullName	=	dFullName+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if( form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
							    }
								
								if(form4!=null &&   form4.getFirstName()!=null && !form4.getFirstName().equals("") ){
											dFullName1	=	form4.getFirstName();
											if(form4.getMiddleName()!=null && !form4.equals("")){
												dFullName1	=	dFullName1+" "+form4.getMiddleName();
											}
											if(form4.getLastName()!=null && !form4.getLastName().equals("")){
												dFullName1	=	dFullName1+" "+form4.getLastName();
											}
							    }
								if(form5!=null &&   form5.getFirstName()!=null && !form5.getFirstName().equals("") ){
											dFullName2	=   form5.getFirstName();
											if(form5.getMiddleName()!=null && !form5.equals("")){
												dFullName2	=	dFullName2+" "+form5.getMiddleName();
											}
											if(form5.getLastName()!=null && !form5.getLastName().equals("")){
												dFullName2	=	dFullName2+" "+form5.getLastName();
											}
							    }
								
								if(form.getPatientDetailsTbl()!=null ){%>
									document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(form.getPatientDetailsTbl())%>';
								<%}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getDob()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
								String completeAge = util.convertDatetoAge(sdfDate2.format(form.getPatientDetailsTbl().getDob()));
								String yearsAge = "";
								String[] splited = completeAge.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									yearsAge = splited[0]+" "+splited[1];
								}else {
									yearsAge = "0 Years";
								}%>		
									document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
								<%	}	
								if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
									document.getElementById("gender").innerHTML		=	'<%=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
								<%	}
								
								if(form.getEpisodeDetailsTbl()!=null ){ 
									String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
										if(medDisDate!=null && !medDisDate.equals("") ){%>
											document.getElementById("disDate").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate))%>';
										<%}else{%>
											var stamp = new Date();
											var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
											
											document.getElementById("disDate").innerHTML		=	currentDate;
									<%	}
									
								}
								if(form.getPatientDetailsTbl()!=null && form.getEpisodeDetailsTbl()!=null){	
										 String	epp =	util.getPatientPayerType(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
										if(epp!=null && !epp.equals("")){	%>
										document.getElementById("category").innerHTML	='<%=epp%>';
									<%	}	
								}
								
									String bedDetails	=	util.getBedDetailsForDietitianWL(form.getPatientDetailsTbl().getPatientId(), form.getEpisodeDetailsTbl().getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("room").innerHTML			=	temp[0];
										document.getElementById("nurseStation").innerHTML	=	temp[1];
								<%	}					
								if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature()!=null){
									 byte[] patIdCardImageDctr;
											patIdCardImageDctr=Base64.encodeBase64(form.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature());%>
											createThumbNailForPhoto1('<%=new String(patIdCardImageDctr)%>')
						<%		}	
					if(form.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(form.getPatientDetailsTbl().getPhotoIdCard());%>
						//document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						if(form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}}
					}	}%>
				<%	if(form.getEpisodeDetailsTbl().getGeneratedTime()!= null) { %>
						document.getElementById("admDate").innerHTML				=	'<%=sdfv1.format(form.getEpisodeDetailsTbl().getGeneratedTime())%>';
				<%	}
				if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
					
					document.getElementById("specialitymain").innerHTML			=	'<%=form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
				<% }%>
				       var resVal = "<%=resValue%>";
					  document.getElementById("finalRadResult").innerHTML = resVal;	
                       // alert("================"+resVal);					  
			          window.print(); 		 
		}
				 function createThumbNailForPhoto1(imag){
				   imag = 'data:image/png;base64,'+imag;
				   dsignature.setAttribute("src", imag);
			    } 
		function loadValues() {
		    document.getElementById("patientId").innerHTML='<%=patientId%>';
			document.getElementById("visit").innerHTML='<%=episodeId%>';
			document.getElementById("qualification").innerHTML='<%=qualification%>';
			document.getElementById("qualification1").innerHTML='<%=qualification1%>';
			document.getElementById("qualification2").innerHTML='<%=qualification2%>';
			document.getElementById("doctor").innerHTML='<%=dFullName%>';
			document.getElementById("doctorName").innerHTML='<%=dFullName1%>';
			document.getElementById("doctorName1").innerHTML='<%=dFullName2%>';
		}
		$(document).ready(function () {
		loadValues();
		
		});
	</script>
</head>
<body>
	<div id="content"> 
	 <div id="wrapper1">
	  <form>
		<table style="border:0px solid #000;" width="100%" >
						<thead align="left" style="display: table-header-group;">
							<tr>
								<th width="100%" colspan="1"> 
									<div width="100%" style="height:100px;"></div>
									<div width="100%" style="height:40px;text-align:center;font-size: 20px;">DIET SUMMARY</div> 
										<TABLE  style="border:2px solid #000; font-size:8px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
										    <TBODY>
											<%	if(form!=null ){
												if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEpisodeType()!=null && form.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("rtd")){%>
												<TR>
													<TD width="10%" align="left" >Patient Name</TD>
													<TD width="11%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></TD>
													<TD width="10%" align="left">Patient ID</TD>
													<TD width="11%" align="left">:&nbsp;&nbsp;<strong><label id="patientId" value=""></label></strong></a></TD>
													<TD width="10%" align="left">Visit ID</TD>
													<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></TD>
												</TR>
												 <TR>
												    <TD align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
												    <TD align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></TD>
												   <TD align="left">RT No</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="rtNo" value=""></label></strong></TD>
												</TR>
												<TR>
													<TD align="left">Date of Admission</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="admDate" value=""></label></strong></TD>
													<TD align="left">Patient Category</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="category" value=""></label></strong></TD>
													<TD align="left">Discharge Date</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="disDate" value=""></label></strong></TD>
												</TR>
												
											<%			}else{%>
												<TR>
													<TD width="10%" align="left" >Patient Name</TD>
													<TD width="11%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></TD>
													<TD width="10%" align="left">Patient ID</TD>
													<TD width="11%" align="left">:&nbsp;&nbsp;<strong><label id="patientId" value=""></label></strong></a></TD>
													<TD width="10%" align="left">Visit ID</TD>
													<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></TD>
												</TR>
												 <TR>
												    <TD align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
												    <TD align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></TD>
												    <TD align="left" width="11%">Bed/Nursing Station</TD>
												    <TD align="left">:&nbsp;&nbsp;<strong><label id="room" value=""></label></strong> / <strong><label id="nurseStation" value=""></label></strong></TD>
												</TR>
												<TR>
													<TD align="left">Date of Admission</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="admDate" value=""></label></strong></TD>
													<TD align="left">Patient Category</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="category" value=""></label></strong></TD>
													<TD align="left">Discharge Date</TD>
													<TD align="left">:&nbsp;&nbsp;<strong><label id="disDate" value=""></label></strong></TD>
												</TR>
											<%}
											}%>
										    </TBODY>
										</TABLE>

									</th>	
							</tr>
						</thead>
						<thead align="left" style="display: table-header-group;">
							<tr>
								<th width="100%" colspan="1"> 
									<table   width="100%" border="0" cellspacing="0" cellpadding="4" >
												
												<tr width="100%">
												<%if(form!=null &&   form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){System.out.println("-- doctr--if-");%>
												<strong><label id="qualification" value=""></label></strong></td>
												<td  >
												<strong><label id="specialitymain" value="" style="display:none"></label></strong></td>
												<% }%>
												</tr>
												
										</table>


									</th>	
							</tr>
						</thead>
						    <tbody>	
								<tr>
								 <td width="100%" colSpan="1">
									<TABLE width="100%" cellpadding="0" cellspacing="12">
										<tbody>
											<TR>
											  <td align="left"><div name="finalRadResult" id="finalRadResult"></div></td>
											</TR>
										</tbody>
									</TABLE>
								 </td>
								</tr>
			                </tbody>
							<tbody>	
								<tr>
									<td width="100%" colSpan="1">
										<table>
											<tr>
												<td  align="left" width="33%">Diet Summary Date : <%=Date%></td>
												<td align="left" width="39%">Generated By : <%=generatedBy%></td>
											</tr>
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


