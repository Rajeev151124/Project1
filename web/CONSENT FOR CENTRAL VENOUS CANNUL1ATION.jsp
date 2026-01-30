<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>CONSENT FOR CENTRAL VENOUS CANNULATION</title>
	<style>	
		@page{ 
			size: auto;   /* auto is the initial value */ 
			/* this affects the margin in the printer settings */ 
			margin: 35mm 10mm 25mm 10mm;  
		}
		.tblcell{
			text-align:justify;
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
					<tr>
					<td colspan="2"><div><font size="5"><b></b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h2>CONSENT FOR CENTRAL VENOUS CANNULATION</b></h2></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <table align="left">
				  <tr align="left">
				  <td height="50" colspan="2" >MR NO:&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"><%=patientId%></div>
					IP NO<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"></div>Ward:&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"></div>
					Bed NO:<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"></div></td>
				  </tr>
				  <tr align="left">
				  <td height="50" colspan="2" >NAME:&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 308px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=firstName%> <%= lastName%></div>
					Aged:<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;<%=age%></div>SEX :&nbsp;<%=gender%><br></br>
					<div style="font-family:'Times New Roman', Georgia, Serif;">
					<p style="text-align: justify;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;I<span><u>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</u></span>, have been explained about the need for central venous cannulation and its complications like bleeding, pneumothorax, hemodynamic instability, heamothorax, injury to carotid artery, embolism,</br><br> arrhythmias, chylothorax and nerve injury clearly and in my own language.</p>
					<p style="text-align: justify;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;I hereby give my consent for the procedure after understanding all the complications. I will neither hold the doctor nor the hospital responsible for any untoward event.
					</p>
					</td>
					</table>
				  </tr>
				  <table>
					<tr>
					<td width="50%" height="80" align="left">Patient Sign:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
					<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Date:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				  </tr>
				  <tr>
				  <td height="80" align="left">Name of Patient:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
					<td>&nbsp;&nbsp;Name of the Doctor:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				  </tr>
				  <tr>
					<td height="80">Signature of the Relative:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
					<td>&nbsp;Signature of the Doctor:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				  </tr>
				  </table>
				</table>
			</form>
		</div>
    </div>
</div>
</body>
</html>
