<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MlcIntimationCertificateTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MlcIntimationCertificateTbl" scope="page" />
	<% Utility util = Utility.getInstance();%>
<html>
	<head>
	<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
		<script>
		window.onload=function(){
			<%
			SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf3 = new SimpleDateFormat("HH:mm");
			int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
			
			String sno = request.getParameter("mlcId");
			String employeeId ="";
			String deathDate="";
			String deathTime="";
			String patName="";
			String age="";
			String reason="";
			String wardTo="";
			String sufferingWith="";
			String expiredAt ="";
			String expiredDate ="";
			String generatedBy="";
			String generatedDate="";
			String generatedTime="";
			String policeStation="";
			String srNo="";
			String hospBy="";
			String at="";
			String hoursOn="";
			String patAdmit="";
			String briefHistory="";
			String woundDesc="";
			MlcIntimationCertificateTbl mict=null;
			mict=(MlcIntimationCertificateTbl)util.getObject("MlcIntimationCertificateTbl","mlcId",sno,0,0);
			if(mict!=null){
				
				if(mict.getDeathDate()!=null && !mict.getDeathDate().equals("")){
					deathDate = sdf1.format(mict.getDeathDate());
				}
				if(mict.getDeathTime()!=null && !mict.getDeathTime().equals("")){
					deathTime = sdf3.format(mict.getDeathTime());
				}
				if(mict.getPatName()!=null && !mict.getPatName().equals("")){
					patName = mict.getPatName();%>
					document.getElementById("patName").innerHTML ='<%=patName%>';
				<%}
				if(mict.getAge()!=null && !mict.getAge().equals("")){
					age = mict.getAge();
				}
				if(mict.getReason()!=null && !mict.getReason().equals("")){
					reason = mict.getReason();
				}
				if(mict.getWardTo()!=null && !mict.getWardTo().equals("")){
					wardTo = mict.getWardTo();
				}
				if(mict.getSufferingWith()!=null && !mict.getSufferingWith().equals("")){
					sufferingWith = mict.getSufferingWith();
				}
				if(mict.getExpiredAt()!=null && !mict.getExpiredAt().equals("")){
					expiredAt = mict.getExpiredAt();
				}
				if(mict.getExpiredDate()!=null && !mict.getExpiredDate().equals("")){
					expiredDate = sdf1.format(mict.getExpiredDate());
				}
				if(mict.getGeneratedBy() != null && !mict.getGeneratedBy().equals("")) {
						generatedBy			=	mict.getGeneratedBy();
				}
				if(mict.getGeneratedDate() != null && !mict.getGeneratedDate().equals("")) {
						generatedDate			=	sdf1.format(mict.getGeneratedDate());
				}
				if(mict.getGeneratedTime() != null && !mict.getGeneratedTime().equals("")) {
						generatedTime			=	sdf2.format(mict.getGeneratedTime());
				}
				if(mict.getPoliceStation()!=null && !mict.getPoliceStation().equals("")){
					policeStation = mict.getPoliceStation();%>
					document.getElementById("pstation").innerHTML ='<%=policeStation%>';
				<%}
				if(mict.getSrNo()!=null && !mict.getSrNo().equals("")){
					srNo = mict.getSrNo();%>
					document.getElementById("srNo").innerHTML ='<%=srNo%>';
				<%}
				if(mict.getHospBy()!=null && !mict.getHospBy().equals("")){
					hospBy = mict.getHospBy();%>
					document.getElementById("hospBy").innerHTML ='<%=hospBy%>';
				<%}
				if(mict.getAt()!=null && !mict.getAt().equals("")){
					at = mict.getAt();%>
					document.getElementById("at").innerHTML ='<%=at%>';
				<%}
				if(mict.getHoursOn()!=null && !mict.getHoursOn().equals("")){
					hoursOn = mict.getHoursOn();%>
					document.getElementById("hoursOn").innerHTML ='<%=hoursOn%>';
				<%}
				if(mict.getPatAdmit()!=null && !mict.getPatAdmit().equals("")){
					patAdmit = mict.getPatAdmit();%>
					document.getElementById("patAdmit").innerHTML ='<%=patAdmit%>';
				<%}
				if(mict.getBriefHistory()!=null && !mict.getBriefHistory().equals("")){
					briefHistory = mict.getBriefHistory();%>
					//alert('<%=briefHistory%>');
					document.getElementById("briefHistory").innerHTML ='<%=briefHistory%>';
				<%}
				if(mict.getWoundDesc()!=null && !mict.getWoundDesc().equals("")){
					woundDesc = mict.getWoundDesc();%>
					//alert('<%=briefHistory%>');
					document.getElementById("woundDesc").innerHTML ='<%=woundDesc%>';
				<%}
			}%>
			//window.print();
			
		}
		</script>
	<body >
		<div id="content">
			<div id="wrapper">
				
				<form id="saveForm" name="saveForm" action="mLCIntimationCertificateAction.do" method="post">
					<div id="container">
						<div>
								<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				
			
				</table>
				<table width="100%" id="t1" style="display;">
					<tr>
						<td align = 'left'>To</td><tr><td>The Police Inspector</td></tr><tr><td><span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:left; margin-right:5px;" id="pstation"></span>Police Station</td></tr><tr><td>Sr.No<span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:; margin-left:5px;" id="srNo"></span></td></tr>
				
						<td style="display:none" align = 'right'>Date : <%=deathDate%></td>
					<tr><td style="display:none" align = 'right'>Time : <%=deathTime%></td></tr>
					</tr>
				</table>
					
					<table width="100%" id="t2" style="display;padding-left:50px">
						<tr  style="display;"><td><h4 align = 'center'><u>SUBJECT : M.L.C REGISTRATION</u></h4></td></tr>
						<tr align="right" class="inputFeild">
							<tr><td>Sir,</td></tr>
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> This is to inform you that <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="patName"></span> </td></tr>
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> Has been brought to our Hospital by <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="hospBy"></span></td></tr>
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> at <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="at"></span> hours <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="hoursOn"> on in a conscious/semi conscious/collapsed/bad state  </td></tr>
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> The patient is admitted in CGSL Hospital in ward with the alleged history of <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="patAdmit"></span> </td></tr>
							
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> Brief History : <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="briefHistory"></span></td></tr>
							<tr><td></td></tr>
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> Examination Findings/wound description: <span style="width:auto; border-bottom:1px solid #000000;height: 15px;float:" id="woundDesc"></span></td></tr>
							
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> You are requested to do the needful</td></tr>
							
							<tr><td colspan="2"  style="padding-top:15px;" align="left"> Thank you</td></tr>
							
							<tr width="100%">
							<td>
							<table width="100%">
							
							<td width="50%"></td>
							<td  width="50%" style="padding-top:15px;" align="right"> Yours sincerely </td></tr>
							
							<tr><td   style="padding-top:15px;" align="left"> For Police Use </td></tr>
							 
							 <tr width="100%">
							 <td width="50%"   style="padding-top:15px;" align="left"> Name & Sign Of On Duty Official </td>
							 <td width="50%" style="padding-top:15px;" align="right"> Name & Sign Of On Duty Doctor </td>
							 </tr>
							<tr width="100%">
							<td width="50%"  style="padding-top:15px;" align="left"> (BADGE NO. AND DATE) </td>
							<td width="50%"  style="padding-top:15px;" align="right"> (REGISTRATION NO.)</td>
							</tr>
							
							<tr>
							<td  style="padding-top:15px;" align="left"> SEAL/STAMP OF POLICESTATION </td>
							<td   style="padding-top:15px;" align="right"> SEAL/STAMP OF HOSPITAL</td>
							</tr>
							<tr style="display:none"><td align ="left" style="padding-top:70px;">Hospital Seal</td><td align = "right" style="padding-top:70px;"><span style="border-top:1px solid #000000">Signature and name of examining doctor</span></td></tr>
					</table>
					</td></tr>
					
					
					
								
							</table>
									
						</div>
						
					</div>						
					
				</form>
			</div>
		</div>
			
	</body>