<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>Stoma Questionnaire</title>
	<style>	
		@page{ 
			size: auto;   /* auto is the initial value */ 
			/* this affects the margin in the printer settings */ 
			margin: 35mm 10mm 25mm 10mm;  
		}
		.tblcell{
			text-align:justify;
		}
		p {
		line-height: 1.5;
		}
	</style>
</head>
	<script>
			window.onload = function() {
	<%			Utility util = Utility.getInstance();
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
				String patientId		=	request.getParameter("patientId");
				String patType			=	"";
				String title			=	"";
				String patCat			=	"";
				String firstName		=	"";
				String middleName		=	"";
				String lastName			=	"";
				String fatherName       =   "";
				String alias			=	"";
				String gender			=	"";
				String bloodGroup		=	"";
				String dob				=	"";
				String age				=	"";
				String maritalStatus	=	"";
				String pHoNo			=	"";
				String pLoc				=	"";
				String pCity			=	"";
				String pCountry			=	"";
				String pState			=	"";
				String pPinCode			=	"";
				String pPhone			=	"";
				String choosenFor		=	"";
				
				
				
				
				form					=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0);
				if(form != null) {
					if(form.getMasterPatientTypeTbl() != null) {
						patType			=	form.getMasterPatientTypeTbl().getPatientTypeDesc();;
					} if(form.getMasterPatientcategoryTbl() != null) {
						patCat			=	form.getMasterPatientcategoryTbl().getPatientCategoryDesc();;
					} if(form.getMasterTitleTbl() != null) {
						title			=	form.getMasterTitleTbl().getTitleDesc();;
					} if(form.getFirstName() != null && !form.getFirstName().equals("")) {
						firstName		=	form.getFirstName();
					} if(form.getMiddleName() != null && !form.getMiddleName().equals("")) {
						middleName		=	form.getMiddleName();
					} if(form.getLastName() != null && !form.getLastName().equals("")) {
						lastName		=	form.getLastName();
					} if(form.getAlias() != null && !form.getAlias().equals("")) {
						alias			=	form.getAlias();
					} if(form.getMasterGenderTbl() != null) {
						gender			=	form.getMasterGenderTbl().getGenderDesc();
					} if(form.getMasterBloodGroupTbl() != null) {
						bloodGroup			=	form.getMasterBloodGroupTbl().getBloodGroupDesc();
					} if(form.getDob() != null) {
						dob				=	sdf1.format(form.getDob());
						age				=	util.convertDatetoAgeForIDCard(sdf.format(form.getDob()));
					} if(form.getMaritalStatus() != null && !form.getMaritalStatus().equals("")) {
						maritalStatus	=	form.getMaritalStatus();
					}if(form.getFatherName() != null && !form.getFatherName().equals("")) {
						fatherName	=	form.getFatherName();
					}
				}	
				perForm					=	(PermanentAddressTbl)util.getObject("PermanentAddressTbl","patientDetailsTbl.patientId",patientId,0,0);
				if(perForm!=null){
					if(perForm.getPerHsno() != null && !perForm.getPerHsno().equals("")) {
						pHoNo			=	perForm.getPerHsno();
					} if(perForm.getPerStreet() != null && !perForm.getPerStreet().equals("")) {
						pLoc			=	perForm.getPerStreet();
					} if(perForm.getPerCity() != null && !perForm.getPerCity().equals("")) {
						pCity			=	perForm.getPerCity();
					} if(perForm.getPerPincode() != null && !perForm.getPerPincode().equals("")) {
						pPinCode		=	perForm.getPerPincode();
					} if(perForm.getPerPhone() != null && !perForm.getPerPhone().equals("")) {
						pPhone		=	perForm.getPerPhone();
					} if(perForm.getMasterCountryTbl() != null) {
						pCountry		=	perForm.getMasterCountryTbl().getCountryDesc();
					} if(perForm.getMasterStateTbl() != null) {
						pState		=	perForm.getMasterStateTbl().getStateDesc();
					}	
				}%>
			}
		</script>
<body>
	<div id="content">            
        <div id="wrapper">
			<form>	
			<table width="100%">
					<tr>
						<td><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  /></td>
						
					</tr>
				</table>
					<table width="100%" >
						<tr>
							<td colspan="2"><div><font size="5"><b></b></font></div></td>
						</tr>
						<tr>
							<td colspan="2" align="center"><b><u>STOMA QUESTIONNAIRE</u></b></td>
						</tr>
						<tr>
							<td colspan="2">&nbsp;</td>
						</tr>
						<tr>
							<td colspan="2">&nbsp;</td>
						</tr>
						
				  </table>
		<table style="width:100%">
			<tr>
					<td><b><font size="4">Name:&nbsp;&nbsp;<%=firstName%> <%=lastName%> </td> 
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td><b><font size="4">Age/Sex:&nbsp;&nbsp;<%=age%> <%=gender%>&nbsp; </font> </b></td>		
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td><b><font size="4">MR NO :&nbsp;&nbsp;  <%=patientId%></font></b></td>
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td><b><font size="4">Address 1:&nbsp;</td>                                       
					<td><b><font size="4">Address 2:&nbsp; </font> </b></td>		
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td></td>
			</tr>
			<tr>
					<td><b><font size="4">Telephone No1: &nbsp;</td>                                       
					<td><b><font size="4">Telephone No2: &nbsp; </font> </b></td>		
			</tr>
		</table>
			<td></td>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">1) Primary Cancer:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4">2) Type of surgery:  a) Laproscopic &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                  b) Open</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">3) Surgery performed:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">4) Stoma:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; a) Colostomy&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;b) Ileostomy&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;c) Urostomy</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">5) Type:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;a) End stoma&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;b) Loop Stoma&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;c) Hartmans/Double barrel</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">6) Site of stoma:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; a) Ileum&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;b)Transverse colon    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;c) Sigmoid colon</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">7) Adhesion barrier used:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; a) Yes&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;b) No</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">8) Any post operative stoma complication: a) Yes&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    b) No</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">i) Early :</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">a) Prolapse&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;b) Retraction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;c) Sinking&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;d) Darkening&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    e) Bleeding</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">f) Infection&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;g) Parastomal hernia&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;h) Skin excoriation&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;i) metabolic imbalance</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">j) Detachment</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">ii) Late complication:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">a) Parastomal hernia&nbsp;&nbsp;&nbsp;&nbsp;b) Prolapse&nbsp;&nbsp;&nbsp;&nbsp;c) Retraction&nbsp;&nbsp;&nbsp;&nbsp;d) Metabolic imbalance</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">iii) Any hospitalisation or Re surgery required</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">a) Yes&nbsp;&nbsp;&nbsp;&nbsp; b) No</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">9) Any extra assistance required for stoma care on daily basis</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">a) Yes&nbsp;&nbsp;&nbsp;&nbsp;b) No</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">10) Date of completion of adjuvant therapy:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">11) Total duration of stoma:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">12) Approximate no. of bag changes per month:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">13) Appropriate cost of stoma care per month:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">14) Date of stoma closure surgery:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">15) Grade of peristomal adhesions:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">16) Any post operative complications:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">a) Leak &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; b) SSI&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;c) Sinking&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  c) Obstruction due to adhesions</font></p>
			</form>
		</div>
    </div>
</body>
</html>
