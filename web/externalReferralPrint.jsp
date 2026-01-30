	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"com.cgsl.neura.bean.ExternalReferralHeaderTbl" %>
	<%@ page import	=	"java.util.Date" %>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
	<% SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat()); %>
	<%String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
	int port			=	request.getLocalPort();
	String empCode = "";%>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - External Referral Print ::..</title>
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
			    	history.forward(-1);
					<%
						ArrayList list1		=	new ArrayList();
						String uniqueID		=	request.getParameter("uniqueID");
						String speciality		=	request.getParameter("speciality");
						String doctor		=	request.getParameter("doctor");
						String phoneNo		=	request.getParameter("phoneNo");
						String payrCategory		=	request.getParameter("payrCategory");
						String admissionDateTime		=	request.getParameter("admissionDateTime");
						String referalTo	=	"";
						String hospital     = "";
						String reason = "";
						String name = "";
						int age = 0;
						String gender = "";
						String cardNo="";
						String degination        = "";
						String note="";
						String attachment="";
						String patientId="";
						String epsiodeId="";
						String generatedBy="";
						String authDate = null;
						String formType = "";
						if(uniqueID!=null){
							list1			=	 util.tableDetailsList("ExternalReferralHeaderTbl","externalReferralId",uniqueID,"","","","");
						}
						/* HttpSession ss		=	request.getSession();
						ss.setAttribute("uniqueID",uniqueID); */
						ExternalReferralHeaderTbl extRef = new ExternalReferralHeaderTbl();
						if(list1!=null && list1.size()>0 ){
						        Iterator it1  = list1.iterator();
								  extRef= (ExternalReferralHeaderTbl)it1.next();
									if(extRef!=null){
										if(extRef.getReferralTo()!=null){
											referalTo = extRef.getReferralTo();
										}
										if(extRef.getHospital()!=null){
											hospital = extRef.getHospital();
										}
										if(extRef.getReferralReason()!=null){
											reason = extRef.getReferralReason();
										}if(extRef.getName()!=null){
											name = extRef.getName();
										}if(extRef.getAge() > 0){
											age = extRef.getAge();
										}
										if(extRef.getGender()!=null){
											gender = extRef.getGender();
										}
										if(extRef.getCardNumber()!=null){
											cardNo = extRef.getCardNumber();
										}
										if(extRef.getDesignation()!=null){
											degination = extRef.getDesignation();
										}
										if(extRef.getInvestigationsAttached()!=null){
											attachment = extRef.getInvestigationsAttached();
										}
										if(extRef.getClinicalNotes()!=null){
											note = extRef.getClinicalNotes();
										}
										if(extRef.getPatientDetailsTbl().getPatientId()!=null){
											patientId = extRef.getPatientDetailsTbl().getPatientId();
										}
										if(extRef.getEpisodeDetailsTbl().getEpisodeId()!=null){
											epsiodeId = extRef.getEpisodeDetailsTbl().getEpisodeId();
										}
										if(extRef.getUpdatedBy()!=null && !extRef.getUpdatedBy().equals("")){
											generatedBy = extRef.getUpdatedBy();
										}else if(extRef.getGeneratedBy()!=null && !extRef.getGeneratedBy().equals("")){
											generatedBy = extRef.getGeneratedBy();
										}
										if(extRef.getUpdatedTime()!=null && !extRef.getUpdatedTime().equals("")){
											authDate = sdf1.format(extRef.getUpdatedTime());
										}else if(extRef.getGeneratedTime()!=null && !extRef.getGeneratedTime().equals("")){
											authDate = sdf1.format(extRef.getGeneratedTime());
										}
										if(extRef.getFormType()!=null && !extRef.getFormType().equals("")){
											if(extRef.getFormType().equals("forAdmission")){
												formType = "For Admission";
											}else if(extRef.getFormType().equals("splAdvice")){
												formType = "Spl. Advice";
											}else if(extRef.getFormType().equals("investigation")){
												formType = "Investigation";
											}
										}
                                    }						
						}
						String fullName = util.getPatientNameFromId(patientId);
						%>
					          window.print(); 
				}
			</script>
	</head>
	<body>
	
		<div id="content">            
			<div id="wrapper1">
			
			<div id="details" >
			<table width="100%" >
			 <tr>
              	<table width="100%">
              	<TR height="60px"></TR>
					<tr>
						<td><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
						
					</tr>
					<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
										<tr >
											<td width="20%" align="left" ><b>Patient ID</b></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=patientId%></td>
											<td width="20%" align="left" ><b>Patient Name</b></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=fullName%></td>
										</tr>
										<tr >	
											<td width="20%" align="left"><b>Encounter ID</b></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=epsiodeId%></td>
											<td width="20%" align="left"><b>Age/Gender</b></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=age+" Yrs"%>/<%=gender%></td>
										</tr>
										<tr >	
											<td width="20%" align="left"><b>Speciality</b></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=speciality%></td>
											<td width="20%" align="left"><strong><label id="attendingDoctorLbl">Consultant</label></strong></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=doctor%></td>
										</tr>
										<tr >
											<td width="20%" align="left"><strong><label id="admsnDateTilte">Date Of Visit</label></strong></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=admissionDateTime%></td>
											<td width="20%" align="left"><strong><label>Category</label></strong></td>
											<td width="5%" >:</td>
											<td width="20%" align="left"><%=payrCategory%></td>
										</tr>
									</table>
					<TABLE width="100%">
						<TBODY>
							<tr align="right">
								<TD align="right"><strong><%=formType%></strong></TD> 
							</tr>
							<tr>
								<TD align="center"><h3><u><strong>EXTERNAL REFERRAL</strong></u></h3></TD> 
							</tr>
						</TBODY>
					</TABLE>	
					<tr>
						<td>
						<TABLE width="100%">
						<TBODY>
							<TR height="20px"></TR>
							<tr>
								<td valign="top" width="25%" align="left"><strong>Referral To</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=referalTo%></div>
								</td>
							</tr>
							<tr>
								<td valign="top" width="25%" align="left"><strong>Hospital</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=hospital%></div>
								</td>
							</tr>
							<tr>
								<td valign="top" width="25%" align="left"><strong>Reason for Referral</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=reason%></div>
								</td>
							</tr>
							<%-- <TR>
								<TD align="left" width="25%"><strong>Card No.</strong></TD>
								<TD width="2%"><b>:</b></TD>
								<TD align="left" width="73%"><%=cardNo%></TD> 
							</TR>
							<tr>
								<td valign="top" width="25%" align="left"><strong>Designation</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=degination%></div>
								</td>
							</tr> --%>
							<tr>
								<td valign="top" width="25%" align="left"><strong>Clinical Notes</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=note%></div>
								</td>
							</tr>
							<TR>
								<TD valign="top" width="25%" align="left"><strong>Referred by Doctor</strong></TD>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=generatedBy%></div>
								</td> 
							</TR>
							<%-- <tr>
								<td valign="top" width="25%" align="left"><strong>Investigations Attached</strong></td>
								<td width="2%" valign="top"><b>:</b></td>
								<td width="73%" valign="top">
									<div align="left" style="width:100%;"><%=attachment%></div>
								</td>
							</tr> --%>
							<TR height="40px"></TR>
						</TBODY>
					</TABLE>
					<table width="100%">
						<tbody>
							<TR width="100%">
								<TD align="right"><%=authDate%></TD> 
							</TR>
						</tbody>
					</table>
						</td>
					</tr>		</table>
				
					
				
				</table>
			</div>
			</div>
		</div>
		
	</body>
</html>


