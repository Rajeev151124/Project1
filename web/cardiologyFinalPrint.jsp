	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyResultTbl" %>
	<%@ page import	=	"java.util.Date" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<% SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MM-yyyy hh:mm"); %>
	<% SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm:ss"); %>
	<% SimpleDateFormat sdf			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<% SimpleDateFormat  sdf4 	=   new SimpleDateFormat("dd-MM-yyyy "); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Cardiology print ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<!--<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
			<script> 
			    window.onload = function() {
					<%
						ArrayList list1		=	new ArrayList();
						String cardiologyResultId		=	request.getParameter("cardiologyResultId");
						String fullName		 = "";
						String dFullName     = "";
						String patientID	 = "";
						//String testType = "";
						String testName 	 = "";
						String orderID		 = "";
						String episodeID 	 = "";
						String resValue		 = "";
						String gender        = "";
						String speciality	 = "";
						String resultentDoc  = "";
						Date reportedDate	 = new Date();
						Date pDate         	 =  new Date();
						if(cardiologyResultId!=null){
							list1			=	 util.tableDetailsList("CardiologyResultTbl","cardiologyResultId",cardiologyResultId,"","","","");
						}
						CardiologyResultTbl radioVO = new CardiologyResultTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
								  radioVO= (CardiologyResultTbl)it1.next();
								  reportedDate = radioVO.getGeneratedDate();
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
									    }if(radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										   gender  = radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									    }if(radioVO.getEpisodeDetailsTbl()!=null&&radioVO.getEpisodeDetailsTbl().getEpisodeId()!=null){
											episodeID = radioVO.getEpisodeDetailsTbl().getEpisodeId();
										}if(radioVO.getEpisodeDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									    }if(radioVO.getEpisodeServiceRenderedTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											testName = radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}if(radioVO.getResultDesc()!=null&!radioVO.getResultDesc().equals("")){
											resValue = radioVO.getResultDesc().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}
										if(radioVO.getEmpDetailsTblByCardiology()!=null){
											resultentDoc	=	util.getDoctorFullName(radioVO.getEmpDetailsTblByCardiology());
										}
										if(radioVO.getMasterDepartmentTblByCardiology()!=null && radioVO.getMasterDepartmentTblByCardiology().getDepartmentDesc()!=null && !radioVO.getMasterDepartmentTblByCardiology().getDepartmentDesc().equals("")){
											speciality      =   radioVO.getMasterDepartmentTblByCardiology().getDepartmentDesc();
										}	
                                    }						
						} %>
						       var resVal = "<%= resValue %>";
							  document.getElementById("finalCardResult").innerHTML = resVal;		
					          window.print(); 
				}
			</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
			   <h3>Cardiology Print</h3>    
			</div>
			<div id="details" >
			<table width="98%" >
					<TABLE width="98%" border="1">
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
							    if(radioVO!=null && radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getDob()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("")){
							       String age = util.convertDatetoAge(sdf.format((Date)(radioVO.getPatientDetailsTbl().getDob())));
								
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
								} %>
								<TD><%=age3+"Yrs"%></TD>  
							</TR>
							<TR>
								<TD><strong>Order Id</strong> </TD>
								<TD><%=orderID%></TD> 
								<TD><strong>Episode Id</strong></TD>
								<TD><%=episodeID%></TD>  
							</TR>
							<TR>
								<TD><strong>Consultant Dr</strong> </TD>
								<TD>DR. <%=dFullName%></TD> 
								<TD><strong>Test Name</strong></TD>
								<TD><%=testName%></TD>  
							</TR>
							<TR>
								<TD><strong>Speciality</strong> </TD>
								<TD><%=speciality%></TD> 
								<TD><strong>Result Entered Doctor</strong></TD>
								<TD>DR.<%=resultentDoc%></TD>  
							</TR>
						</TBODY>
					</TABLE>
				   <br/><br />
				   <h2 align="center"><u>Department of Cardiology</u></h2>
				<TABLE width="98%">
					<tbody>
						<TR>
						  <td align="left"><div name="finalCardResult" id="finalCardResult"></div></td>
						</TR>
					</TBODY>
				</TABLE>
			</table>
		<br />
		<br />
			<table width="98%">
                <tr>
					<td align="left"> <strong>Reported On : </strong><%=sdf4.format(reportedDate)%></td>
				</tr>			
				<tr>
					<td align="left"> <strong>Printed ON : </strong><%=sdf1.format(pDate)%></td>
					<td align="right"> <strong>Authorised Signatory</strong> </td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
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


