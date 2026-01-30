<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.DeathCertificateTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.DeathCertificateTbl" scope="page" />
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	        <script>
		window.onload = function() {
	<%
	SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				
				String sno		=	request.getParameter("dcId");
				String date1 = "";
				String patName="";
				String location="";
				String fromDate="";
				String ward="";
				String sufferingFrom="";
				String expiredAt="";
				String expiredDate="";
				DeathCertificateTbl dctl =null;
				dctl= (DeathCertificateTbl)util.getObject("DeathCertificateTbl","dcId",sno,0,0);
				if(dctl!=null){
					if(dctl.getDate() != null && !dctl.getDate().equals("")) {
						date1			=	sdf1.format(dctl.getDate());
					}
					if(dctl.getPatName() != null && !dctl.getPatName().equals("")) {
						patName			=	dctl.getPatName();
					}
					if(dctl.getLocation() != null && !dctl.getLocation().equals("")) {
						location			=	dctl.getLocation();
					}
					if(dctl.getFromDate() != null && !dctl.getFromDate().equals("")) {
						fromDate			=	sdf1.format(dctl.getFromDate());
					}
					if(dctl.getWard() != null && !dctl.getWard().equals("")) {
						ward			=	dctl.getWard();
					}
					if(dctl.getSufferingFrom() != null && !dctl.getSufferingFrom().equals("")) {
						sufferingFrom			=	dctl.getSufferingFrom();
					}
					if(dctl.getExpiredAt() != null && !dctl.getExpiredAt().equals("")) {
						expiredAt			=	dctl.getExpiredAt();
					}
					if(dctl.getExpiredDate() != null && !dctl.getExpiredDate().equals("")) {
						expiredDate			=	sdf1.format(dctl.getExpiredDate());
					}
				}%>
				//window.print();
		}
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				
				</div>
				<form id="lettersForm" name="lettersForm" action="deathCertificateAction.do" method="post">
					<div id="container">
						<div>
					<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;">
										</div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
							<table >
								<tbody>
									
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr><td><h4 align = 'center'><u>DEATH CERTIFICATE</u></h4></td></tr>
				</table>
				<table width="100%"">
					<tr>
					<td align = 'right'>Date :<%=date1%></td>
					</tr>
					</table>
					<table width="100%">
					
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;" align="left">This is to certify that Mr./Mrs./Miss <%=patName%> was admitted to the RCF Hospital at <%=location%> on
							<%=fromDate%> to the <%=ward%> ward. He/She was diagnosed to be suffering from
							<%=sufferingFrom%>. He/She expired at <%=expiredAt%> on <%=expiredDate%>
							</td>
							</tr>
							<tr><td align ="left" style="padding-top:70px;">Hospital Seal</td><td align = "right" style="padding-top:70px;"><span style="border-top:1px solid #000000">Signature and name of examining doctor</span></td></tr>
						
						
					</table>
								</tbody>
							</table>
									
						</div>
						
					</div>						

				</form>
			</div>
		</div>
			
	</body>