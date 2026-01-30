<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>SPECIAL CONSENT FOR MAXILLA SURGERY </title>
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
							<td colspan="2" align="center"><b><u>SPECIAL CONSENT FOR MAXILLA SURGERY</u></b></td>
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
					<td><b><font size="4">Name:&nbsp;&nbsp;<%=firstName%> <%= lastName%></font></b></td>
					<td><b><font size="4">Reg No:&nbsp; </font> </b></td>		
			</tr>
		</table>
		<tr>
			<td></td>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">I, the undersigned, hereby declare that the following points have been explained to me in the language I understand best, and in adequate detail, unto my satisfaction.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The Nature of the surgery (Total excision of the lesion in the oral cavity with removal of a segment / half of the upper  jaw bone. In case of the latter, along with the bone, the overlying teeth will also be removed. The resulting defect will be closed by using a local/locoregional tissue/free tissue flaps from distant sites and/or implants/prosthesis according to the need).</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;This surgery will be accompanied change in contour of the cheek,difficulty in swallowing in post operative period,and a change in voice. An obturator may be placed to close the resultant palatal defect in the post operative period. Chances of loss of vision on same side/double vision, malposition of the eye ball and permanent loss of smell.</b></font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">I have been explained the following possibilities:</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>R+ Resection :</b></font>&nbsp;&nbsp;The chances that after removal of all visible disease, microscopic disease may be left behind, or in some cases, where the disease is infiltrating some major structures, some disease may be left behind on the same. In case of such an R+ resection, post operatively, an additional modality of treatment will be required to control the disease.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>Inoperability:</b></font>&nbsp;&nbsp;On opening, if the disease is found to be widespread, and adherent to major structures which cannot be removed, the operation will be aborted and other modalities of treatment will be used for management of the disease.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>Tracheostomy:</b></font>&nbsp;&nbsp;An artificial opening into the windpipe, made in the neck, for breathing purpose may be required in some cases. Till the tracheostomy tube is present, voice will be completely gone, and will come back once the tube is removed. This tracheostomy may be temporary or permanent, depending on the condition for which it was done.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>Disfigurement of face and neck-</b></font> Resection and reconstruction will result in face and neck deformity</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>Surgical Morbidity :</b></font> Resection and reconstruction will result in speech and swallowing dysfunction(temporary/permanent),shoulder dysfunction along with donor site morbidity,</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">The chances of a prolonged ICU stay and ventilatory support.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">The chances of wound infection in the post operative period</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">The higher morbidity associated with this procedure, especially if associated co morbidities like hypertension, diabetes, heart disease etc. which increase the risk of surgery and anaesthesia considerably</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">The rare chance of mortality</font></p>
				
			</tr>
			<tr>
				<td><font size="4"><b>Relative Signature</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font size="4"><b>Patient Signature</b></font></td>
			</tr>
			</table>
			</form>
		</div>
    </div>
</body>
</html>
