	<%@page import="com.cgsl.neura.clinical.NecularMedicineDAO"%>
	<%@page import="com.cgsl.neura.bean.NuclearMedPatAckTbl"%>
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"java.util.Date" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Nuclear Medicine Print Acknoledgement ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<!--<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
				<style>
					#contentn {
					height: 100%;
					margin: 0 auto;
					position: relative;
					width: 40%;
                    }
				</style>	
			<script> 
			    window.onload = function() {
				<%	ArrayList list1		=	new ArrayList();
					String srenid		=	request.getParameter("srenid");
					NecularMedicineDAO dao    =   new  NecularMedicineDAO();
					if(srenid!=null){
						list1			=	 dao.getPatientAckDetails(srenid);
					}
					HttpSession ss		=	request.getSession();
					ss.setAttribute("srenid",srenid);
					String username 		= 	""; 
					UserProfilesTbl user	=	null;
					HttpSession userSession	=	request.getSession(false);
					if(userSession.getAttribute("LoginDetails")!=null){
					  user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					}	%>
					window.print(); 
				}
			</script>
	</head>
	<body>
		<div id="content">
					<TABLE width="98%" border="1">
						<TBODY>
						<%	if(list1!=null && list1.size()>0 ){
								Iterator it1  = list1.iterator();
								String patientID     = "";
								String pFullName	 = "";
								String dFullName     = "";
								String gender        = "";
								String category      = "";
								String history       = "";
								String service       = "";
								String orderID       = "";
								Date pDate         =  new Date();
									NuclearMedPatAckTbl nuclearMedicineBO= (NuclearMedPatAckTbl)it1.next();
									if(nuclearMedicineBO!=null && nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") ){
										    pFullName   =   nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											pFullName	=	pFullName+". "+nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
											if(nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
												pFullName	=	pFullName+" "+nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
											}
											if(nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null && !nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
												pFullName	=	pFullName+" "+nuclearMedicineBO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
											}
									}if(nuclearMedicineBO!=null && nuclearMedicineBO.getEpisodeDetailsTbl()!=null && nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									}if(nuclearMedicineBO.getPatientDetailsTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										gender  = nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}if(nuclearMedicineBO.getPatientDetailsTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null&&!nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
										category =  nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc();
									}if(nuclearMedicineBO.getMasterCancerHistoryTbl()!=null){
										history = nuclearMedicineBO.getMasterCancerHistoryTbl().getCancerDesc();
									}if(nuclearMedicineBO.getEpisodeServiceRenderedTbl()!=null&&nuclearMedicineBO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
										service = nuclearMedicineBO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
									}if(nuclearMedicineBO.getEpisodeServiceRenderedTbl()!=null){
										orderID = nuclearMedicineBO.getEpisodeServiceRenderedTbl().getOrderId();
									}if(nuclearMedicineBO.getPatientDetailsTbl()!=null){
										patientID = nuclearMedicineBO.getPatientDetailsTbl().getPatientId();
									}
									%>
							<TR>
								<TD width="19%"><strong>User ID</strong> </TD>
								<TD width="30%"><%=user.getUserName()%></TD> 
								<TD width="25%"><strong>Category </strong></TD>
								<TD width="26%"><%=category%></TD>
							</TR>			
							<TR>
								<TD width="19%"><strong>Patient Name</strong> </TD>
								<TD width="30%"><%=pFullName%></TD> 
								<TD width="25%"><strong>Mr NO. </strong></TD>
								<TD width="26%"><%=patientID%></TD>
							</TR>
							<TR>
								<TD width="19%"><strong>Gender</strong> </TD>
								 <TD width="30%"><%=gender%></TD>
								<TD width="25%"><strong>Age </strong></TD>
						    <% 
							    int age3=0;
							    if(nuclearMedicineBO!=null && nuclearMedicineBO.getPatientDetailsTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getDob()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getFirstName().equals("")){
							       String age = util.convertDatetoAge(sdf2.format((Date)(nuclearMedicineBO.getPatientDetailsTbl().getDob())));
								
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
								} %>						
								<TD width="26%"><%=age3+"Y"%></TD>
							</TR>
                            <TR>
								<TD width="19%"><strong>Order No</strong> </TD>
								<TD width="30%"><%=orderID%></TD> 
								<TD width="25%"><strong>Print Time </strong></TD>
								<TD width="26%"><%=sdf1.format(pDate)%></TD>
							</TR>
							<TR>
							    <TD width="19%"><strong>Ref.Doctor</strong> </TD> 
								<TD width="30%">DR. <%=dFullName%></TD>
								<TD width="25%"><strong>History:</strong></TD>
								<TD width="26%"><%=history%></TD>
							</TR>
						</TBODY>
					</TABLE>
				   <br/>
				   <div id="contentn">
					   <h2><u><%=service%></u></h2>
				   </div>
			<%		} %>
		</div>
	</body>
</html>

