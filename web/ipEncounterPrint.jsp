<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="episodeForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

<%Utility util = Utility.getInstance();%>
<html>
	<head>
		<style>	
			</style>
		<script>
		window.onload = function() {
				//InetAddress ownIP		=	InetAddress.getLocalHost();
				//String ipaddress		=	request.getServerName();//ownIP.getHostAddress();
				//int port				=	request.getLocalPort();
		<%		SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
				String patientId		=	request.getParameter("patientId");
				String episodeId		=	request.getParameter("episodeId");
				String doctorName		=   "";
				String consultingName   =   "";
				String fullName			=   "";
				String firstName		=	"";
				String lastName			=	"";
				String gender			=	"";
				String dob				=	"";
				String age				=	"";
				String maritalStatus    =   "";
				String mobile			=	"";
				String des				=	"";
				String religionDesc     =   "";
				String occupationDesc   =   "";
				String genDate     		=   "";
				String episodeType      =   "";
				String corrHsno         =   "";
				String corrCity         =   "";
				String corrStreet       =   "";
				String fullAddress      =   "";
				String WardName         =	"";
				String bedName          =	"";
				String roomNo           =	"";
				String coName           =	"";
				String emgContact       =	"";
				String aadharCardNum    =	"";
				byte[] barImage 		= 	null;
				//String wapNo            =	"";
 				String patientCategoryDesc   =   "";
				//String mlcNumber="";
			//	PatientDetailsTbl bean	     =	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0);
				episodeForm					 =	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0);
				patientCategoryDesc 		 = 	 util.getPatientPayerType(patientId,episodeId);
				String threeColumns          =   util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.bedName","masterRateTypeTbl.rateTypeDesc","masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc","BookBedTbl","episodeDetailsTbl.episodeId",episodeId,"","");
				if(threeColumns!=null && !threeColumns.equals("")){
				String[] splited = threeColumns.split(",");
					if(splited.length>=3 && splited[0]!=null && splited[1]!=null && splited[2]!=null){
					 bedName  = splited[0];
					 roomNo   = splited[1];
					 WardName = splited[2];
					}
				}
				 
				if(episodeForm != null) {
					bean = episodeForm.getPatientDetailsTbl();
					if(bean.getMasterTitleTbl() != null && bean.getMasterTitleTbl().getTitleDesc()!=null && !bean.getMasterTitleTbl().getTitleDesc().equals("")) {
						fullName		=	bean.getMasterTitleTbl().getTitleDesc();
					}if(bean.getDob() != null) {
						age				=	util.convertDatetoAgeForIDCard(sdf.format(bean.getDob()));
					}if(bean.getFirstName() != null && !bean.getFirstName().equals("")) {
						fullName		=	fullName+" "+bean.getFirstName();
					} if(bean.getLastName() != null && !bean.getLastName().equals("")) {
						fullName		=	fullName+" "+bean.getLastName();
					} if(bean.getMasterGenderTbl() != null) {
						gender			=	bean.getMasterGenderTbl().getGenderDesc();
					} if(bean.getOccupationDesc() != null) { 
						occupationDesc			=	bean.getOccupationDesc();
					} if(episodeForm.getEpisodeType() != null) {
						episodeType			=	episodeForm.getEpisodeType();
					} if(episodeForm.getGeneratedTime() != null) {
						genDate			=	sdf2.format(episodeForm.getGeneratedTime());
					} if(bean.getMasterReligionTbl() != null) {
						religionDesc			=	bean.getMasterReligionTbl().getReligionDesc();
					} if(bean.getMaritalStatus() != null) { 
						maritalStatus			=	bean.getMaritalStatus();
					} if(bean.getMobile() != null) { 
						mobile			=	bean.getMobile();
					}if(bean.getCorrStreet() != null && !bean.getCorrStreet().equals("")) {
						fullAddress		=	fullAddress+" "+bean.getCorrStreet();
					} if(bean.getCorrHsno() != null && !bean.getCorrHsno().equals("")) {
						fullAddress		=	fullAddress+" "+bean.getCorrHsno();
					} if(bean.getCorrCity() != null && !bean.getCorrCity().equals("")) {
						fullAddress		=	fullAddress+" "+bean.getCorrCity();
					} if(bean.getFatherName() != null && !bean.getFatherName().equals("")) {
						 coName = bean.getFatherName();
				    } if(bean.getSpouseName() != null && !bean.getSpouseName().equals("")){
						 coName = bean.getSpouseName();
		        	} if(episodeForm.getEmpDetailsTbl()!=null){
						doctorName	=util.getDoctorFullName(episodeForm.getEmpDetailsTbl());
					}if(bean.getAadharCard() != null && !bean.getAadharCard().equals("")){
						 aadharCardNum = bean.getAadharCard();
		        	}
					if(bean.getPatientId()!=null){
					    barImage       =util.getRadBarcode(bean.getPatientId());
					}
					if(bean.getEmergencyNo() != null && !bean.getEmergencyNo().equals("")){
						 emgContact = bean.getEmergencyNo();
		        	}
					
		        	if(episodeForm.getEmpDetailsTblAdmitingDoctor()!=null){
					    consultingName	=util.getDoctorFullName(episodeForm.getEmpDetailsTblAdmitingDoctor());
					}
					/*if(episodeForm.getMlcNumber()!=null){
						mlcNumber	=episodeForm.getMlcNumber();
					}
					
		        	if(episodeForm.getPatientDetailsTbl()!=null && episodeForm.getPatientDetailsTbl().getWapNo()!=null){
					    wapNo	=episodeForm.getPatientDetailsTbl().getWapNo();
					 } */
				}	
				if(barImage != null) {	
				barImage=Base64.encodeBase64(barImage);%>
				createThumbNailForBarCode('<%=new String(barImage)%>')
			   
			  
		    <%  }%> 
				/*if("<%=patientCategoryDesc%>" == "CASH"){
					
									 document.getElementById("cash").checked = true;
								}else if(<%=patientCategoryDesc%> == "Credit Card"){
								}*/
				window.print();
			}
			function createThumbNailForBarCode(imag){
				 //System.out.println(imag);
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
		</script>
	</head>
	<body>
	
	<table class="mainTbl" width="100%" >
	<tr>
	<td>
	
								<table id="deathWithLogoTbl" width="100%" >
									<tr>
										<td width="100%"><div align="left" id="">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
										<td width="74%">
										</td>
										<td width="13%"><div align="left" id="innerOpdDiv">
										<!--<img src="images/CHARNOCKLOGO1.jpg" height="auto" width="90px" align="left"  style="margin: 5px;"/></div></td> -->
										</tr>
										<tr><td align="middle" colspan="3"><h2 style="margin:5px 0 5px 0 ;">ADMISSION RECORD</h2></td></tr>
								</table>
								
								
								
								<table  width="100%" class="detailstable">
								<tr>
								<td>Patient Full name </td>
								<td class="dotted">: </td>
								<td><%=fullName%></td>
								<td colspan="3">
								<table   width="75%" class="insideTable">
								<tr><td>Age</td><td class="dotted">: </td><td><%=age%></td><td>Sex</td><td class="dotted">:</td><td><%=gender%></td></tr></table></td></tr>
								<tr><td>S/O, D/O, W/O</td><td class="dotted">: </td><td><%=coName%></td><td>IP No</td><td class="dotted">: </td><td><%=episodeForm.getEpisodeId()%></td></tr>
								</table>
								<table  width="100%" class="addDetailstable">
								
								
								<tr><td>Address</td><td class="dotted">: </td><td><%=fullAddress%></td><td>Emergency Contact No</td><td class="dotted">: </td><td><%=emgContact%></td></tr>
									<tr><td>Contact No.</td><td class="dotted">: </td><td><%=mobile%></td>
									<td>Ward/Floor</td><td class="dotted">: </td><td><%=WardName%></td></tr>
									<tr><td rowspan="3">Admission Category</td><td  rowspan="3" class="dotted">: </td><td class="btmBorder">Presented with labor pain <input type="checkbox" id="presentedWithLaborPain" name="presentedWithLaborPain" class="checkboxdeg"></td><td>Room/Bed No</td><td class="dotted">: </td><td><%=roomNo%> / <%=bedName%></td></tr>
									<tr class="rowspanTr">
									<td >Referred in from other facility  <input type="checkbox" id="referredFromOtherFacility" name="referredFromOtherFacility"></td>
									<td>Aadhaar Card No</td><td class="dotted">: </td><td><%=aadharCardNum%></td></tr>
								<tr class="rowspanTr">
																
								<tr ><td>Consultant Doctor</td><td class="dotted">: </td><td><%=doctorName%></td><td>UHID / MR No</td><td class="dotted">: </td><td><%=bean.getPatientId()%></td></tr>
								
								<tr><td >TYPE OF PAYMENT  </td><td class="dotted">: </td><td colspan="4"><input type="checkbox" id="cash" name="cash">Cash  <input type="checkbox" id="cashLess" name="cashLess">Cash Less <input type="checkbox" id="specify" name="specify">Specify <!--<input type="text" id="specifyTxt" name="specifyTxt">--></td></tr>
								
								<tr><td>Date of Discharge </td><td class="dotted">: </td><td></td><td>Gate Pass No</td><td class="dotted">: </td><td></td></tr>
								
								<tr><td colspan="6">I hereby declare that the above information is true to the best of my knowledge. I acknowledge that patient right and responsibilities and hospital tariff information explained to me in my own understandable language.</td></tr>	
								</table>
								<table  width="100%" class="nameAttendant">
								<tr><td>Name of Attendant :<td></td><td>F.O.Executive : </td><td></td></tr>
								<tr><td>Relation to patient : </td><td></td><td></td><td class="dotted"> </td><td></td></tr>
								<table class="signTr">
								<tr ><td>Sign.</td><td class="dotted"> </td><td></td><td>Sign.</td></tr>
								</table>
								<table width="100%" class="detailsDiagnosis">
								<tr><td>The Following section is to be filled at discharge</td><td class="dotted">:</td><td><!--<input id="filledAtDischarge" name="filledAtDischarge" type="text">--></td></tr>
								<tr><td>Provisional Diagnosis</td><td class="dotted">:</td><td><!--<input id="provisionalDaignosis" name="provisionalDaignosis" type="text">--></td></tr>
								<tr><td>Final Diagnosis</td><td class="dotted">:</td><td><!--<input id="finalDaignosis" name="finalDaignosis" type="text">--></td></tr>
								<tr><td>Name of the Surgery</td><td class="dotted">:</td><td><!--<input id="nameOfTheSurgery" name="nameOfTheSurgery" type="text">--></td></tr>
								<tr><td>Date of Surgery</td><td class="dotted">:</td><td><!--<input id="dateOfSurgery" name="dateOfSurgery" type="text">--></td></tr>
								<tr><td>Discharge Status</td><td class="dotted">:</td><td>Discharge / Death / DAMA /Referred</td></tr>
								<tr><td>Referral Status</td><td class="dotted">:</td><td>Referral before Surgery</td></tr>
								<tr><td></td><td class="dotted"></td><td>Referral After Surgery</td></tr>
								</table>
								<table class="mainIcdCodeNo">
								<tr><td>
								<table  class="icdCodeNo">
								<tr><td>ICD Code No </td><td class="dotted">:</td><td><!--<input id="dateOfSurgery" name="dateOfSurgery" type="text">--></td></tr>
								</table>
								</tr></td>
								</table>
								
								<table width="100%"  class="lastTbl">
								<tr><td>The information Contained in this case record is confidential & should not be disclosed to any person other than treating doctor or other healthcare provides.</td></tr>	
								<td  align="center">&nbsp;&nbsp;<%=bean.getPatientId()%></td>
						       <tr>
						       </tr>
						        <tr>
						 	    <td align="center" valign="bottom"><img id="bCode" height="18" width="160"/></td> 
						        </tr>
								</table>
								<!-- <table width="100%">
									<tr><td align="center"><img src="images/Admission form_page-0002.jpg" alt="detailsImage" name="detailsImage" style="width:95%; margin:0 auto;"> </td></tr>	
								</table> -->
								</td>
								</tr>
								</table>
								
								
   <!--  <table width="100%" border="0">
		<table width="100%">
		<tr>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
		</tr>
		<tr>
			<td></td>
			<td></td>
			<td align="center"><b>IP NO :</b> <%=episodeForm.getEpisodeId()%></td>
			<td></td>
		</tr>
		<tr>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
			<td>&nbsp;</td>
		</tr>	
		</table>
	 </table>
	  <table width="100%" border="0">
	  
		 <tr><td width=10%></td>
		   <td align="left" valign="middle"><b>Name </b></td>
		   <td>:</td>
		   <td align="left" valign="middle"><%=fullName%></td>
		   <td align="left" valign="middle"><b>Patient ID </b></td> 
		   <td>:</td>
		   <td valign="middle" align="left"><%=bean.getPatientId()%></td>
		</tr>
		<tr><td></td> 
		   <td align="left" valign="middle"><b>C/O </b></td>
		   <td>:</td>
		   <td valign="middle" align="left"></td>
		   <td align="left" valign="middle"><b>Adm Type </b></td>
		   <td>:</td>
		   <td valign="middle" align="left"><%=episodeType.toUpperCase()%></td>
		</tr>
		<tr><td></td> 
            <td align="left" valign="middle"><b>Address </b></td>
			<td>:</td>
			<td valign="middle" align="left"><%=fullAddress%></td>
			<td align="left" valign="middle"><b>Adm Dt/Time</b></td>
			<td>:</td>
			<td valign="middle" align="left"><%=genDate%></td>
			
		</tr>
		<tr><td></td> 
            <td align="left" valign="middle"><b>Phone No</b></td>
			<td>:</td>
			<td valign="middle" align="left"><%=mobile%></td>
			<td align="left" valign="middle"><b>Ward Type</b></td>
			<td>:</td>
			<td valign="middle" align="left"><%=WardName%></td>
		</tr>
		<tr><td></td> 
            <td	align="left" valign="middle"><b>Prov.dia</b></td>
			<td>:</td>
			<td>
			<td align="left" valign="middle"><b>Room / Bed</b></td>
			<td>:</td>
			<td valign="middle" align="left"><%=roomNo%> / <%=bedName%></td>
		</tr>
		<tr><td></td> 
		    <td align="left" valign="middle"><b>Final Diag</b></td>
		    <td>:</td>
			<td>
			<td align="left" valign="middle"><b>Category</b></td>
			<td>:</td>
			<td align="left" valign="middle"><%=patientCategoryDesc%></td>
		</tr>
		<tr><td></td> 
			<td align="left" valign="left"><b>Attending Doctor</td>
			<td>:</td>	
			<td align="left" valign="middle"><%=doctorName%></td>
			
			<td align="left" valign="left"><b>Admitting Doctor</td>
			<td>:</td>
			<td align="left" valign="middle"><%=consultingName%></td>
			<td></td>
		</tr>
	</table>
	</div>
	<table  width="100%" border="0">
	    <tr width="100%">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		   	<td width="3%"></td>		  
			<td align="center" valign="right" width="17%"><b>Religion</td>
			<td align="center" valign="right" width="20%"><b>Martial Status</td>
			<td align="center" valign="right" width="10%"><b>Age</td>
			<td align="center" valign="right" width="15%"><b>Gender</td>
			<td align="center" valign="right" width="22%"><b>Occupation</td>
		</tr>
		<tr>
			<td></td>
			<td align="center" valign="middle"><%=religionDesc%></td>
			<td align="center" valign="middle"><%=maritalStatus%></td>
			<td align="center" valign="middle"><%=occupationDesc%></td>
		</tr>
	</table> -->
	
	<style>
	td{
		padding:2px;
	}
	 #deathWithLogoTbl,.insideTable {
  border-collapse: collapse;
}
#deathWithLogoTbl  th, #deathWithLogoTbl td {
  border: 1px solid;
  
}

#deathWithLogoTbl  td:nth-child(1) ,#deathWithLogoTbl  td:nth-child(2){
	 border-right:0;
}
#deathWithLogoTbl  td:nth-child(2) ,#deathWithLogoTbl  td:nth-child(3){
	 border-left:0;
}
#deathWithLogoTbl  tr:last-child  td:nth-child(1),.addDetailstable tr:last-child  td:nth-child(1){
	  border-right:1px solid;
}
	.detailstable{
		width:100%;
		 border-collapse: collapse;
	}
	.detailstable  td{
		 border: 1px solid;
	}
	.detailstable tr:nth-child(1) td{
		 border-top: 0px solid;
	}
	.detailstable td:nth-child(1),.detailstable td:nth-child(2),.detailstable td:nth-child(4),.detailstable td:nth-child(5){
		 border-right: 0px solid;
	}
	.detailstable td:nth-child(2),.detailstable td:nth-child(3),.detailstable td:nth-child(5),.detailstable td:nth-child(6){
		 border-left: 0px solid;
	}

	.detailstable tr td:first-child,.detailstable td:nth-child(4){
		width: 116px;
	}
	
	
		.detailstable tr:first-child td:nth-child(4){
		 border-right: 1px solid;
	}
		.detailstable .insideTable tr:first-child td:nth-child(4){
		 border-right: 0px solid;
	}
	.detailstable .insideTable tr td:nth-child(3),.detailstable td:nth-child(4) {
    width: auto !important;
		}
	
	.detailstable tr td.dotted{
		width:10px;
		text-align:center;
	}
	.insideTable td{
		 border: 0px !important;
		 padding:0px !important;
	}
	.detailstable .insideTable tr td:first-child {
    width: auto !important;
	
}
.detailsDiagnosis,.mainIcdCodeNo{
	width:100%;
	border:1px solid;
	border-top:0px solid;
	border-bottom:0px solid;
}
.signTr{
	width:100%;
	border:1px solid;
}
.signTr tdL:nth-child(1),.signTr tdL:nth-child(2),.signTr tdL:nth-child(3),.signTr tdL:nth-child(4),.signTr tdL:nth-child(5){
	border-right:0px none;
}

	.detailsDiagnosis tr td:first-child{
		width:300px !important;
	}
.detailsDiagnosis  tr td.dotted{
		width:10px;
		text-align:center;
	}
	
.icdCodeNo{
	float:right;
}
.icdCodeNo tr td:last-child{
	width:300px;
}
.rowspanTr td:nth-child(1){
	border: 0px !important;
	border-right:1px solid !important;
}
.rowspanTr td:nth-child(3){
	border-left:0px none  !important;
	border-right:0px none  !important;
}
.rowspanTr td:nth-child(4){
	border-left:0px none  !important;
	border-right:1px solid !important;
}
.btmBorder{
	border: 0px none !important;
}
.nameAttendant{
	border:1px solid;
	border-top:0px solid;
	border-bottom:0px solid;
}
.lastTbl{
width:100%;
	border:1px solid;
	border-top:0px solid;
}

.addDetailstable{
		width:100%;
		 border-collapse: collapse;
	}
	.addDetailstable  td{
		 border: 1px solid;
	}
	.addDetailstable tr:nth-child(1) td{
		 border-top: 0px solid;
	}
	.addDetailstable td:nth-child(1),.addDetailstable td:nth-child(2),.addDetailstable td:nth-child(4),.addDetailstable td:nth-child(5){
		 border-right: 0px solid;
	}
	.addDetailstable td:nth-child(2),.addDetailstable td:nth-child(3),.addDetailstable td:nth-child(5),.addDetailstable td:nth-child(6){
		 border-left: 0px solid;
	}

	.addDetailstable tr td:first-child,.addDetailstable td:nth-child(4){
		width:150px;
	}
	.addDetailstable td:nth-child(4){
		width:260px;
		border-right:0px none;
	}
	.addDetailstable td:nth-child(3){
		width: 350px;
	}
	.addDetailstable  td.dotted{
		width:10px;
	}
	
		

	</style>
</body>
</html>
