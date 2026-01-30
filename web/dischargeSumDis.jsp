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
<%@ page import	=	"com.cgsl.neura.bean.FinancialDischargeTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import	=	"java.util.Date" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@ page import="org.hibernate.Session" %>
<%! @SuppressWarnings("rawtypes") %>

<% Utility util 	= Utility.getInstance(); 
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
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
String username			=	"";	
String   userid = "";
String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
int port			=	request.getLocalPort();
String empCode = "";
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
					background-color: white;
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
					
		        }
			</style>
	<script> 
	    window.onload = function() {
			<%	String resValue="";
				String Date		=	"";
				String generatedBy = "";
				Integer DeptId =0;
				String medStatus="";
				String medDeathDate="";
				Long EmployeeId =0l;
				Long EmployeeId1 =0l;
				String EmployeeId2 ="";
				String fdDate="";
				//Integer unit=0;
				String unit="";
				String updatedby = "";
				byte[] barImage = null;	
                				
				if(user != null) {
					username 				=	user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
				}
				if(userid != null) {
					userid 				=	user.getEmpDetailsTbl().getEmpCode();
				}
	         form = (DischargeSummaryTbl)util.getObject("DischargeSummaryTbl", "disSummaryId", "", Integer.parseInt(request.getParameter("disSummaryId")), 0l);
				 if(form.getMasterDepartmentTbl()!=null && form.getMasterDepartmentTbl().getDeptId()!=null && !form.getMasterDepartmentTbl().equals("") && !form.getMasterDepartmentTbl().getDeptId().equals("")){
				       DeptId = form.getMasterDepartmentTbl().getDeptId();
				   } 
				  if(form.getMasterDepartmentTbl1()!=null && form.getMasterDepartmentTbl1().getDeptId()!=null && !form.getMasterDepartmentTbl1().equals("") && !form.getMasterDepartmentTbl1().getDeptId().equals("")){
				       DeptId = form.getMasterDepartmentTbl1().getDeptId();
				   }
				    if(form.getMasterDepartmentTbl2()!=null && form.getMasterDepartmentTbl2().getDeptId()!=null && !form.getMasterDepartmentTbl2().equals("") && !form.getMasterDepartmentTbl2().getDeptId().equals("")){
				       DeptId = form.getMasterDepartmentTbl2().getDeptId();
				   } 
				if(form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null && !form.getEmpDetailsTbl().equals("") && !form.getEmpDetailsTbl().getEmployeeId().equals("")){
				       EmployeeId = form.getEmpDetailsTbl().getEmployeeId();	
						   
				   }
				  
				 if(form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getEmployeeId()!=null && !form.getEmpDetailsTbl1().equals("") && !form.getEmpDetailsTbl1().getEmployeeId().equals("")){
				       EmployeeId = form.getEmpDetailsTbl1().getEmployeeId();					  
				   }
				 if(form.getEmpDetailsTbl2()!=null && form.getEmpDetailsTbl2().getEmployeeId()!=null && !form.getEmpDetailsTbl2().equals("") && !form.getEmpDetailsTbl2().getEmployeeId().equals("")){
				       EmployeeId = form.getEmpDetailsTbl2().getEmployeeId();
				   } 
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
								 if(form.getUpdatedBy()!=null &&!form.getUpdatedBy().equals(""))
									{
										updatedby = form.getUpdatedBy();
									}
								if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getPatientId()!=null)
								{
								   patientId = form.getPatientDetailsTbl().getPatientId();
								}
								
								if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEpisodeId()!=null)
								{
								   episodeId = form.getEpisodeDetailsTbl().getEpisodeId();
								}
								if( form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null){
								form4 = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", "",0, Long.parseLong(form.getEmpDetailsTbl().getEmployeeId().toString()));
								}
								if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&form.getEpisodeDetailsTbl().getEmpDetailsTbl().getQualification()!=null){
									qualification = form.getEpisodeDetailsTbl().getEmpDetailsTbl().getQualification();
									if( form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&  form.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation().equals("")){
												qualification	=	qualification+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getDesigation();
											}
								}
								if(form.getEmpDetailsTbl()!=null &&form.getEmpDetailsTbl().getQualification()!=null){
									qualification1 = form.getEmpDetailsTbl().getQualification();
									if(form.getEmpDetailsTbl()!=null &&  form.getEmpDetailsTbl().getDesigation()!=null && !form.getEmpDetailsTbl().getDesigation().equals("")){
												qualification1	=	qualification1+" "+form.getEmpDetailsTbl().getDesigation();
											}
								}
								if(form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getQualification()!=null){
									qualification2 = form.getEmpDetailsTbl1().getQualification();
									if( form.getEmpDetailsTbl1()!=null &&  form.getEmpDetailsTbl1().getDesigation()!=null && !form.getEmpDetailsTbl1().getDesigation().equals("")){
												qualification2	=	qualification2+" "+form.getEmpDetailsTbl1().getDesigation();
											}
								}
								
								if(form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getEmployeeId()!=null){
								form5 = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", "",0, form.getEmpDetailsTbl1().getEmployeeId());
								}
								if(form.getEpisodeDetailsTbl().getEmpDetailsTbl().getUnit()!=null){
									unit=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getUnit();
								}
								
								if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl() !=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if( form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&  form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")){
												dFullName	=	dFullName+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if( form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	form.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+dFullName+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
											System.out.println("--------0--------"+dFullName);
											EmployeeId1	=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId();	
											EmployeeId2	=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString();	
							    }
								
								if(form4!=null &&   form4.getFirstName()!=null && !form4.getFirstName().equals("") ){
											dFullName1	=	form4.getFirstName();
											if(form4.getMiddleName()!=null && !form4.equals("")){
												dFullName1	=	dFullName1+" "+form4.getMiddleName();
											}
											if(form4.getLastName()!=null && !form4.getLastName().equals("")){
												dFullName1	=	form4.getMasterTitleTbl().getTitleDesc()+" "+dFullName1+" "+form4.getLastName();
											}System.out.println("--------1--------"+dFullName1);
							    }
								if(form5!=null &&   form5.getFirstName()!=null && !form5.getFirstName().equals("") ){
											dFullName2	=   form5.getFirstName();
											if(form5.getMiddleName()!=null && !form5.equals("")){
												dFullName2	=	dFullName2+" "+form5.getMiddleName();
											}
											if(form5.getLastName()!=null && !form5.getLastName().equals("")){
												dFullName2	=	form5.getMasterTitleTbl().getTitleDesc()+" "+dFullName2+" "+form5.getLastName();
											}	System.out.println("--------2--------"+dFullName2);											
							    }
				
									
								if(form.getPatientDetailsTbl()!=null ){%>
									document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(form.getPatientDetailsTbl())%>';
								<%}
								if(form.getMasterDepartmentTbl()!=null && form.getMasterDepartmentTbl().getDeptId()!=null && !form.getMasterDepartmentTbl().equals("") && !form.getMasterDepartmentTbl().getDeptId().equals("")){ %>
								<%  }else{ %>	
								<% }if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getDob()!=null){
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
									String patId="";
									 String epid="";
									 patId= form.getPatientDetailsTbl().getPatientId();
									  epid=form.getEpisodeDetailsTbl().getEpisodeId();
									  String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
										 medStatus = util.getmedStatus(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
										 fdDate=util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epid);
											//////System.out.println("--fdDate-ss-"+fdDate);
										  if(medStatus!=null && medStatus.equals("Death") ){
											  //////System.out.println("-----medStatus--------"+medStatus+"----44444444444-------"+medStatus);
										  medDeathDate = util.getSingleColumnFromTblWithTwoConditions("deathTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
										  //////System.out.println("-----medDeathDate--------"+medDeathDate);
										}
										if(medDeathDate!=null && !medDeathDate.equals("") && form.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd") ){ //////System.out.println("---------medDeathDate-------------------");%>
											document.getElementById("disDatebanner").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDeathDate))%>';
										<%}else if(medDisDate!=null && !medDisDate.equals("") ){ //////System.out.println("---------medcal-------------------");%>
											document.getElementById("disDatebanner").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate))%>';
										<%}else if(fdDate!=null && !fdDate.equals("")){ //////System.out.println("--fdDate--"+fdDate);%>
											document.getElementById("disDatebanner").innerHTML = '<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fdDate))%>';
										<%}
										else{ //////System.out.println("--------------current-------------");%>
											var stamp = new Date();
											var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
											document.getElementById("disDatebanner").innerHTML		=	currentDate;
									<%	}
									
								}
								if(form.getPatientDetailsTbl()!=null && form.getEpisodeDetailsTbl()!=null){	
										 String	epp =	util.getPatientPayerType(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
										if(epp!=null && !epp.equals("")){	%>
										document.getElementById("category").innerHTML	='<%=epp%>';
									<%	}	
								}
								if( form.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("rtd")){
									String	rt =	util.getRTNo(form.getPatientDetailsTbl().getPatientId());
										if(rt!=null && !rt.equals("")){%>
											document.getElementById("rtNo").innerHTML	='<%=rt%>';
										<%	}
								}
									String bedDetails	=	util.getBedDetailsForDietitianWL(form.getPatientDetailsTbl().getPatientId(), form.getEpisodeDetailsTbl().getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("room").innerHTML			=	temp[0];
										document.getElementById("nurseStation").innerHTML	=	temp[1];
								<%	}if(userid != null && !userid.equals("")){%>
										var request1 = new XMLHttpRequest();
										var empCodeVal = '<%=userid%>';
									  	request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCodeVal+'.jpg', true);
								     	request1.send();
								     	request1.onload = function() {
											if (request1.status == 200) 
											{  
										          document.getElementById('dsignature').style.display='block';
												  document.getElementById("dsignature").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCodeVal+'.jpg" alt="Photo" height="80" width="80">';
											}
										}
										<%}			
								
								
	
					if(form.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(form.getPatientDetailsTbl().getPhotoIdCard());%>
						//document.getElementById('photoCard').style.display='block';
						//createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						if(form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}}
					}
					if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getBarcode()!=null){
									barImage=Base64.encodeBase64(form.getPatientDetailsTbl().getBarcode());%>
											createThumbNailForBarCode('<%=new String(barImage)%>')
											System.out.println(barImage);
						<%		}	
					
					}%>
				<%	if(form.getEpisodeDetailsTbl().getGeneratedTime()!= null) { %>
						document.getElementById("admDate").innerHTML				=	'<%=sdfv1.format(form.getEpisodeDetailsTbl().getGeneratedTime())%>';
				<%	}
				if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
					
					document.getElementById("specialitymain").innerHTML			=	'<%=form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';	
				<% }
				if(form.getMasterDepartmentTbl()!=null && form.getEmpDetailsTbl()!=null && !form.getEmpDetailsTbl().equals("") && form.getEmpDetailsTbl().getEmployeeId()!=null && !form.getEmpDetailsTbl().getEmployeeId().equals("")){%>
					
					document.getElementById("speciality").innerHTML			=	'<%=form.getMasterDepartmentTbl().getDepartmentDesc()%>';	
				<% } if(form!=null && form.getMasterDepartmentTbl1()!=null){%>
					document.getElementById("speciality1").innerHTML			=	'<%=form.getMasterDepartmentTbl1().getDepartmentDesc()%>';
				<% }%>
						//var unit  =	"<%=unit%>";
						
						//document.getElementById("unit").innerHTML		=	'<%=unit%>';
				       var resVal = "<%=resValue%>";
					  document.getElementById("finalRadResult").innerHTML = resVal;	
                       // alert("================"+resVal);					  
			          window.print(); 		 
		}
				 function createThumbNailForPhoto1(imag){
				   imag = 'data:image/png;base64,'+imag;
				   dsignature.setAttribute("src", imag);
			    } 
				function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
		function loadValues() {
		    document.getElementById("patientId").innerHTML='<%=patientId%>';
			document.getElementById("visit").innerHTML='<%=episodeId%>';
			
			<%if(form!=null && form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null && !form.getEmpDetailsTbl().equals("") && !form.getEmpDetailsTbl().getEmployeeId().equals("")){ %>
				document.getElementById("doctorName").innerHTML='<%=dFullName1%>';
				document.getElementById("qualification1").innerHTML='<%=qualification1%>';
				//document.getElementById("qualification").innerHTML='<%=qualification%>';
			<%}%>
			<%if(form!=null && form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getEmployeeId()!=null && !form.getEmpDetailsTbl1().equals("") && !form.getEmpDetailsTbl1().getEmployeeId().equals("")){ %>
				document.getElementById("qualification2").innerHTML='<%=qualification2%>';
				document.getElementById("doctorName1").innerHTML='<%=dFullName2%>';
			<%}%>
			<%if(form!=null &&   form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){%>
				document.getElementById("doctor").innerHTML='<%=dFullName%>';
				document.getElementById("qualification").innerHTML='<%=qualification%>';
			<%}%>
			
		}
		$(document).ready(function () {
			//alert("abcc");
			//getunitwiseDoctors();
		loadValues();
		
		});
		
	</script>
</head>
<body>
	<div id="content"> 
	 <div id="wrapper1">
	  <form>
		<table style="border:0px solid #000;" width="100%" >
		<thead>
			<th>
				<div width="100%" style="height:100px;"></div>
			</th>
		</thead>
						<tr align="left">
							<tr>
								<th width="100%" colspan="1"> 
									<%if(form!=null && medStatus!=null && medStatus!="" && medStatus.equals("Death") && medDeathDate!=null && !medDeathDate.equals("")  ){%>
									<div width="100%" style="height:40px;text-align:center;font-size: 20px;">DEATH SUMMARY</div> 
									<%}else{%>
									<div width="100%" style="height:40px;text-align:center;font-size: 20px;">DISCHARGE SUMMARY</div> 
									<%}%>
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
													<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD>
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
													<%if(form!=null && medStatus!=null && medStatus!="" && medStatus.equals("Death") && medDeathDate!=null && !medDeathDate.equals("") &&  form.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd") ){%>
										<TD align="left">Death Date</TD>
										<%}else{%>
										<TD align="left">Discharge Date</TD>
										<%}%>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD></TD>
												</TR>
											<%}
											}%>
										    </TBODY>
										</TABLE>

									</th>	
							</tr>
						</tr>
						<tr align="left">
							<tr>
								<th width="100%" colspan="1"> 
									<table  style="border:2px solid #000; font-size:8px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
												<tr>
													<td align="left"><strong>Consultant(s):</strong></td>
												</tr>
												<%if(form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()==1097){%>
												<tr width="100%">
												<%if(form!=null &&   form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){//////System.out.println("-- doctr--if-");%>
													<td width="35%" align="left"><strong> <label id="doctor" ><%=dFullName%></label></strong></td> 
													<td width="70%" >
												<strong><label id="qualification" value=""></label></strong></td>
												<td >
												<strong><label id="specialitymain" value="" style="display:none"></label></strong></td>
												<% }%>
												</tr>
												<tr width="100%">
												<%if(form!=null && form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null && !form.getEmpDetailsTbl().equals("") && !form.getEmpDetailsTbl().getEmployeeId().equals("")){ //////System.out.println("-- doctr1-if--");%>
													<td  width="35%" align="left"><strong> <label id="doctorName" ><%=dFullName1%></label></strong></a></td>
													<td width="70%">
												<strong><label id="qualification1" value=""></label></strong></td>
													<td ><strong><label id="speciality" value="" style="display:none"></label></strong></td>
												<% } %> 
												</tr>
												<tr width="100%">
												<%if(form!=null && form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getEmployeeId()!=null && !form.getEmpDetailsTbl1().equals("") && !form.getEmpDetailsTbl1().getEmployeeId().equals("")){ %>
													<td width="35%" align="left"><strong> <label id="doctorName1" ><%=dFullName2%></label></strong></td>
													<td width="70%">
												<strong><label id="qualification2" value=""></label></strong></td>
												<td ><strong><label id="speciality1" value="" style="display:none"></label></strong></td>
												<% }%>
												</tr>
												<%if(form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()==1097){%>
												<%		Session session2=HibernateUtil.getSessionFactory().openSession();
													ArrayList<EmpDetailsTbl> list = null;
													try{
															session2.beginTransaction();						
															list=(ArrayList<EmpDetailsTbl>)session2.createQuery("from EmpDetailsTbl e where e.unit='"+unit+"' and e.masterDepartmentTblByDeptId='"+1097+"' ").list();
															session2.getTransaction().commit();
														}catch (Exception e) {	
															util.printStackTraceMessage(e);
															//log.error(e);
															session2.getTransaction().rollback();
														}finally{
															if(session2.isOpen()){session2.clear();session2.close();}
														}
												if(list!=null){
															for(EmpDetailsTbl route:list){
																String empid=route.getEmployeeId().toString();
														        String roasterId=util.getRoasterDetailsByDoctor(route.getEmployeeId(),util.getCurrentServerDate());
																	if(!EmployeeId2.equals(empid)){															
																		if(roasterId!=null && !roasterId.equals("")){
																			String Nme="";
																			String Desg="";
																			if(route.getMasterTitleTbl().getTitleDesc()!=null){																
																					Nme=route.getMasterTitleTbl().getTitleDesc();
																				}
																				if(route.getFirstName()!=null){																
																					Nme=Nme+" "+route.getFirstName();
																				}
																				if(route.getMiddleName()!=null ){
																					Nme=Nme+""+route.getMiddleName();
																				}
																				if(route.getLastName()!=null){
																					Nme=Nme+" "+route.getLastName();
																				}
																				if(route.getQualification()!=null){
																					Desg=route.getQualification();
																				}
																				if(route.getDesigation()!=null){
																					Desg=Desg+""+route.getDesigation();
																				}
													
														if(form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()==1097){
																								
														if(form!=null &&   form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){//////System.out.println("-- doctr--if-");%>
													<tr width="100%">
													<td width="35%" align="left"><strong> <label id="doctor" ><%=Nme%></label></strong></td> 
													<td width="70%"><strong><label id="qualification" ><%=Desg%></label></strong></td>
													<td><strong><label id="specialitymain" style="display:none"></label></strong></td>
													</tr>
												
																<% }%>												
												
															<%}	
						
															}
														}						
													}
													list.clear();
												}%>
												
												<%}}else{%>
												<tr width="100%">
												<%if(form!=null &&   form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){//////System.out.println("-- doctr--if-");%>
													<td width="35%" align="left"><strong> <label id="doctor" ><%=dFullName%></label></strong></td> 
													<td width="70%">
												<strong><label id="qualification" value=""></label></strong></td>
												<td  >
												<strong><label id="specialitymain" value="" style="display:none"></label></strong></td>
												<% }%>
												</tr>
												<tr width="100%">
												<%if(form!=null && form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null && !form.getEmpDetailsTbl().equals("") && !form.getEmpDetailsTbl().getEmployeeId().equals("")){ //////System.out.println("-- doctr1-if--");%>
													<td  width="35%" align="left"><strong> <label id="doctorName" ><%=dFullName1%></label></strong></a></td>
													<td width="70%">
												<strong><label id="qualification1" value=""></label></strong></td>
													<td ><strong><label id="speciality" value="" style="display:none"></label></strong></td>
												<% } %> 
												</tr>
												<tr width="100%">
												<%if(form!=null && form.getEmpDetailsTbl1()!=null && form.getEmpDetailsTbl1().getEmployeeId()!=null && !form.getEmpDetailsTbl1().equals("") && !form.getEmpDetailsTbl1().getEmployeeId().equals("")){ %>
													<td width="35%" align="left"><strong> <label id="doctorName1" ><%=dFullName2%></label></strong></td>
													<td width="70%">
												<strong><label id="qualification2" value=""></label></strong></td>
												<td ><strong><label id="speciality1" value="" style="display:none"></label></strong></td>
												<% }%>
												</tr>
												<%}%>
											
												
										</table>
										</th>	
									</tr>
								</tr>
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
												<td  align="left" width="33%">Typed Date : <%=Date%></td>
												  <% String result = "";
                                                if (form.getGeneratedBy() != null && !form.getGeneratedBy().equals("")) {
                                                    result =  form.getGeneratedBy();  
                                                }
                                                if (form.getUpdatedBy() != null && !form.getUpdatedBy().equals("")) {
                                                if (!result.isEmpty()) {
                                                result += " | ";  
                                                }
                                                result = form.getUpdatedBy();
                                                }%>                                  
                                                <td align="left" width="39%">Typed By : <%= result %></td>
												<td align="left" width="40%"  >Doctor Sign : </td>
												<td  align="left"width="60%">
												<div style="display:none;" id="dsignature" align="center">
													<img id="photoCard" width="104" height="127">
												</div>
												</td>
											</tr>
											<tr>
												<td  align="left" width="33%">Printed By : <%=username%> - <%=userid%></td>
											</tr>
										</table>
										<!--<table align="center" style="font-size: 12px;">
			                            <tr>
		                               	<td  align="center">&nbsp;&nbsp;<%=patientId%></td>
			                            </tr>
			                            <tr>
			                            <td align="center" valign="bottom"><img id="bCode" height="18" width="160"/></td> 
		                               	</tr>
		                                </table>-->
									</td>
								</tr>
			                </tbody>
							<input type="hidden" id="doctorName" name="doctorName"/>
							<input type="hidden" id="speciality" name="speciality"/>
							<input type="hidden" id="qualification1" name="qualification1"/>
							<input type="hidden" id="doctorName" name="doctorName"/>
							<input type="hidden" id="doctorName1" name="doctorName1"/>
							<input type="hidden" id="qualification2" name="qualification2"/>
							<input type="hidden" id="doctor" name="doctor"/>
							<input type="hidden" id="qualification" name="qualification"/>
							<input type="hidden" id="speciality1" name="speciality1"/>
							<input type="hidden" id="speciality" name="speciality"/>
							<input type="hidden" id="specialitymain" name="specialitymain"/>
							<input type="hidden" name="disSummaryId" id="disSummaryId" value='<%=form.getDisSummaryId()%>'/>
		</table>
		</form>
		</div>
		</div>
	</body>
</html>


