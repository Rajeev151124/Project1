	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.CardiologyDAO" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"java.util.Date" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Radiology Print Acknoledgement ::..</title>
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
					CardiologyDAO dao    =   new  CardiologyDAO();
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
									CardiologyPatientAcknowledgementTbl radioVO= (CardiologyPatientAcknowledgementTbl)it1.next();
									if(radioVO!=null && radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") ){
										    pFullName   =   radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											pFullName	=	pFullName+". "+radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
											if(radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
												pFullName	=	pFullName+" "+radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null && !radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
												pFullName	=	pFullName+" "+radioVO.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
											}
									}if(radioVO!=null && radioVO.getEpisodeDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									}if(radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										gender  = radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}if(radioVO.getPatientDetailsTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null&&!radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
										category =  radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc();
									}if(radioVO.getMasterCancerHistoryTbl()!=null){
										history = radioVO.getMasterCancerHistoryTbl().getCancerDesc();
									}if(radioVO.getEpisodeServiceRenderedTbl()!=null&&radioVO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
										service = radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
									}if(radioVO.getEpisodeServiceRenderedTbl()!=null){
										orderID = radioVO.getEpisodeServiceRenderedTbl().getOrderId();
									}if(radioVO.getPatientDetailsTbl()!=null){
										patientID = radioVO.getPatientDetailsTbl().getPatientId();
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
								<TD width="25%"><strong>Patient ID </strong></TD>
								<TD width="26%"><%=patientID%></TD>
							</TR>
							<TR>
								<TD width="19%"><strong>Gender</strong> </TD>
								 <TD width="30%"><%=gender%></TD>
								<TD width="25%"><strong>Age </strong></TD>
						    <% 
							    int age3=0;
							    if(radioVO!=null && radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getDob()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("")){
							       String age = util.convertDatetoAge(sdf2.format((Date)(radioVO.getPatientDetailsTbl().getDob())));
								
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

