<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.EmergencyCallDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl"%>
<% Utility util = Utility.getInstance();%>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmergencyCallDetailsTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		window.onload = function() {
		<%
			SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());
		    SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm");
			int locaId=0;
										   int selectedLoc=0;
										   String loc="";
										   String loc1="";
										   String locoh="";
										    
										  UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
										  if(selectedLoc==1004){
											locaId=1005;
											loc1=util.getLocationNameFromLocationId(locaId);
											locoh = loc1+"(3444)";
											
										  }else if(selectedLoc==1005){
											  locaId=1004;
											  loc1=util.getLocationNameFromLocationId(locaId);
											  locoh=loc1+"(2666)";
										  }
           
			String ecdid=request.getParameter("ecdId");
			String currDate="";
			String currTime="";
			String location="";
			String patientName="";
			String mobileNo="";
			String emrgncyType="";
			String numbCslties="";
			String natInjury="";
			String locSite="";
			String dnStaff="";
			String ambDeprt="";
			String infoMrpl="";
			String ambreachSite="";
			String info="";
			String ambreachOhc="";
			String infoFire="";
			String safeDept="";
			String infoHosDoc="";
			String stableInfo="";
			
			EmergencyCallDetailsTbl ecdbl	=null;
				ecdbl=	(EmergencyCallDetailsTbl)util.getObject("EmergencyCallDetailsTbl","ecdId",ecdid,0,0);
				
				if(ecdbl!=null){
					if(ecdbl.getCallRecvDate() != null && !ecdbl.getCallRecvDate().equals("")) {
						currDate			=	sdf1.format(ecdbl.getCallRecvDate());
						if(currDate!=null){%>
							document.getElementById('callRecieved').style.display='table-row';
						<%}else{%>
						document.getElementById('callRecieved').style.display='none';
						<%}
					}
					if(ecdbl.getCallRecvTime() != null && !ecdbl.getCallRecvTime().equals("")) {
						currTime			=	sdf3.format(ecdbl.getCallRecvTime());
						
					}
					if(ecdbl.getLocation() != null && !ecdbl.getLocation().equals("")) {
						location			=	ecdbl.getLocation();
						if(location!=null){%>
							document.getElementById('loc12').style.display='table-row';
						<%}else{%>
						document.getElementById('loc12').style.display='none';
						<%}
					}					
					if(ecdbl.getPatName() != null && !ecdbl.getPatName().equals("")) {
						patientName			=	ecdbl.getPatName();
						if(patientName!=null){%>
							document.getElementById('patName').style.display='table-row';
						<%}else{%>
						document.getElementById('patName').style.display='none';
						<%}
					}
					if(ecdbl.getMobileNo() != null && !ecdbl.getMobileNo().equals("")) {
						mobileNo			=	ecdbl.getMobileNo();
						if(mobileNo!=null){%>
							document.getElementById('mobNo').style.display='table-row';
						<%}else{%>
						document.getElementById('mobNo').style.display='none';
						<%}
						
					}
					if(ecdbl.getEmrgncyType() != null && !ecdbl.getEmrgncyType().equals("")) {
						emrgncyType			=	ecdbl.getEmrgncyType();
						if(emrgncyType!=null){%>
							document.getElementById('emgType').style.display='table-row';
						<%}else{%>
						document.getElementById('emgType').style.display='none';
						<%}
					}
					if(ecdbl.getNumbCslties() != null && !ecdbl.getNumbCslties().equals("")) {
						numbCslties			=	ecdbl.getNumbCslties();
						if(numbCslties!=null){%>
							document.getElementById('numofcaslites').style.display='table-row';
						<%}else{%>
						document.getElementById('numofcaslites').style.display='none';
						<%}
					}
					if(ecdbl.getNatInjury() != null && !ecdbl.getNatInjury().equals("")) {
						natInjury			=	ecdbl.getNatInjury();
						if(natInjury!=null){%>
							document.getElementById('natureOfInjury').style.display='table-row';
						<%}else{%>
						document.getElementById('natureOfInjury').style.display='none';
						<%}
					}
					if(ecdbl.getLocSite() != null && !ecdbl.getLocSite().equals("")) {
						if(locSite!=null)
						locSite			=	ecdbl.getLocSite();
					if(locSite!=null){%>
							document.getElementById('loc').style.display='table-row';
						<%}else{%>
						document.getElementById('loc').style.display='none';
						<%}
					}
					if(ecdbl.getDnStaff() != null && !ecdbl.getDnStaff().equals("")) {
						dnStaff			=	sdf3.format(ecdbl.getDnStaff());
						if(dnStaff!=null){%>
							document.getElementById('infoDocNurs').style.display='table-row';
						<%}else{%>
						document.getElementById('infoDocNurs').style.display='none';
						<%}
						
					}
					if(ecdbl.getAmbDeprt() != null && !ecdbl.getAmbDeprt().equals("")) {
						ambDeprt			=	sdf3.format(ecdbl.getAmbDeprt());
						if(infoMrpl!=null){%>
							document.getElementById('ambulanceDepart').style.display='table-row';
						<%}else{%>
						document.getElementById('ambulanceDepart').style.display='none';
						<%}
						
					}
					if(ecdbl.getInfoMrpl() != null && !ecdbl.getInfoMrpl().equals("")) {
						infoMrpl			=	sdf3.format(ecdbl.getInfoMrpl());
						if(infoMrpl!=null){%>
							document.getElementById('info1').style.display='table-row';
						<%}else{%>
						document.getElementById('info1').style.display='none';
						<%}
						
					}
					if(ecdbl.getAmbreachSite() != null && !ecdbl.getAmbreachSite().equals("")) {
						ambreachSite			=	sdf3.format(ecdbl.getAmbreachSite());
						if(ambreachSite!=null){%>
							document.getElementById('ambulanceReachingSite').style.display='table-row';
						<%}else{%>
						document.getElementById('ambulanceReachingSite').style.display='none';
						<%}
						
					}
					if(ecdbl.getInfo() != null && !ecdbl.getInfo().equals("")) {
						info			=	sdf3.format(ecdbl.getInfo());
						if(info!=null){%>
							document.getElementById('infoLoc').style.display='table-row';
						<%}else{%>
						document.getElementById('infoLoc').style.display='none';
						<%}
					}
					if(ecdbl.getAmbreachOhc() != null && !ecdbl.getAmbreachOhc().equals("")) {
						ambreachOhc			=	sdf3.format(ecdbl.getAmbreachOhc());
						if(info!=null){%>
							document.getElementById('ambulanceReach').style.display='table-row';
						<%}else{%>
						document.getElementById('ambulanceReach').style.display='none';
						<%}
						
					}
					if(ecdbl.getInfoFire() != null && !ecdbl.getInfoFire().equals("")) {
						infoFire			=	sdf3.format(ecdbl.getInfoFire());
						if(info!=null){%>
							document.getElementById('informFire').style.display='table-row';
						<%}else{%>
						document.getElementById('informFire').style.display='none';
						<%}
						
					}
					if(ecdbl.getSafeDept() != null && !ecdbl.getSafeDept().equals("")) {
						safeDept			=	sdf3.format(ecdbl.getSafeDept());
						if(info!=null){%>
							document.getElementById('safetyDept').style.display='table-row';
						<%}else{%>
						document.getElementById('safetyDept').style.display='none';
						<%}
						
					}
					if(ecdbl.getInfoHosDoc() != null && !ecdbl.getInfoHosDoc().equals("")) {
						infoHosDoc			=	ecdbl.getInfoHosDoc();
						if(infoHosDoc!=null){%>
							document.getElementById('infoHospitalByDoctor').style.display='table-row';
						<%}else{%>
						document.getElementById('infoHospitalByDoctor').style.display='none';
						<%}
						
					}
					if(ecdbl.getStableInfo() != null && !ecdbl.getStableInfo().equals("")) {
						stableInfo			=	ecdbl.getStableInfo();
						if(infoHosDoc!=null){%>
							document.getElementById('stableInform').style.display='table-row';
						<%}else{%>
						document.getElementById('stableInform').style.display='none';
						<%}
						
					}
				}
		%>
			window.print();
					
		}	 
		</script>
		<style>
		.midTable tr td{
			padding:5px;
		}
		.midTable tr td:first-child{
			width:346px;
		}
		body{
			width:100%;
		}
		form{
			width:95%;
			margin:0 auto;
		}
		</style>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveCsdAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left">
						        <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<br>
				<h3 align="center"><u>Emergency Call Details</u></h3>
			 	<table>

					<table align="center" width="100%" border="1" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr id="callRecieved" style="display:none">
							<td>Call Recieved Date & Time</td>
							<td><%=currDate%> & <%=currTime%></td>
						</tr>
						<tr id="loc12" style="display:none">
							<td>Location</td>	
							<td><%=location%></td>
						</tr>
						<tr id="patName" style="display:none">
							<td> Name</td>	
							<td><%=patientName%></td>
						</tr>
						
						<tr id="mobNo" style="display:none">
							<td>Mobile No</td>
							<td><%=mobileNo%></td>
			
						</tr>
						<tr id="emgType" style="display:none">
							<td>Type of Emergency</td>
							<td><%=emrgncyType%></td>
						</tr>
	
						<tr id="numofcaslites" style="display:none">
							<td>Number of Causalties</td>
							<td><%=numbCslties%></td>
						</tr>
						<tr id="natureOfInjury" style="display:none">
							<td>Nature of Injury</td>
							<td><%=natInjury%></td>
						</tr>
						<tr id="loc" style="display:none">
							<td>Location/Site where ambulance has to be sent</td>
							<td><%=locSite%></td>
						</tr>
                        <tr id="infoDocNurs" style="display:none">
							<td>Inform the doctor/nursing staff at <%=loc1%></td>
							<td><%=dnStaff%></td>
						</tr>
                        <tr id="info1" style="display:none">
							<td>Inform CGSL Hospital (444)</td>
							<td><%=infoMrpl%></td>
						</tr>
						 <tr id="infoLoc" style="display:none">
							<td>Inform <%=locoh%></td>
							<td><%=info%></td>
						</tr>
						<tr id="informFire" style="display:none">
							<td> Inform Fire (2883)</td>
							<td><%=infoFire%></td>
						</tr>
						<tr id="safetyDept" style="display:none">
							<td> Safety Dept (2333)</td>
							<td><%=safeDept%></td>
						</tr>
						<tr id="ambulanceDepart" style="display:none">
							<td> Time of ambulance departure</td>
							<td><%=ambDeprt%></td>
						</tr> 
						<tr id="ambulanceReachingSite" style="display:none">
							<td> Time of ambulance reaching to the site</td>
							<td><%=ambreachSite%></td>
						</tr> 
						<tr id="ambulanceReach" style="display:none">
							<td> Time of ambulance reaching <%=loc1%></td>
							<td><%=ambreachOhc%></td>
						</tr> 
						<tr id="infoHospitalByDoctor" style="display:none">
							<td> If necessary inform nearby hospitals if directed by doctor </td>
							<td><%=infoHosDoc%></td>
						</tr> 
						<tr id="stableInform" style="display:none">
							<td> After casualty is stable inform CGSL hospital/,<%=loc1%> F&S </td>
							<td><%=stableInfo%></td>
						</tr> 
					</table>						
			    </table>
				</form>
				
			</div>
		</div>
	</body>
</html>