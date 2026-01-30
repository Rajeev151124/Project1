<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>CONSENT FOR SURGICAL PROCEDURE – STOMA CLOSURE </title>
	<style>	
		@page{ 
			size: auto;  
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
							<td colspan="2" align="center"><b><u>CONSENT FOR SURGICAL PROCEDURE -STOMA CLOSURE</u></b></td>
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
					<td><b><font size="4">MR NO :&nbsp;&nbsp;  <%=patientId%></font></b></td>
					<td><b><font size="4">IP NO :&nbsp; </font> </b></td>		
			</tr>
		</table>
			<td></td>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">I,&nbsp;&nbsp;&nbsp;&nbsp;<u><%=firstName%>&nbsp;&nbsp;<%= lastName%></u>&nbsp;&nbsp;&nbsp;&nbsp;,the undersigned, hereby declare that I and my relatives have been explained in detail and in the language we understand best, the nature of the disease / problem and the surgical procedure being performed as the best mean / option to correct the condition.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>The Nature of the surgery:</b></font>&nbsp;&nbsp;: The stoma (bowel opening in the abdomen) will be closed by suturing the two open ends of the bowel together followed by closing the abdomen.  If at any time the bowel doesn’t seem appropriate for suturing the procedure will be abandoned.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of intra of postoperative excessive bleeding and need for blood transfusion with its attendant hazards, or even emergency re-surgery</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4">&nbsp;&nbsp;The bowel closure may leak and infection develop, and the bowel may open up or need to be re-opened and the stoma be reformed. Damage of the bowel may occur which may cause leakage of bowel fluid. This may need further surgery.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4">&nbsp;&nbsp;Infections such as pus collections can occur in the abdominal cavity.  This may need surgical drainage.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of wound infection/burst abdomen in the post operative period, which may need repeated dressing/ re-surgery/prolonged antibiotics</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Pulmonary or Abdominal sepsis may occur in the post-operative period, requiring prolonged ICU stay, ventilatory support and prolonged hospitalization, with need for costly medications and multiple diagnostic / therapeutic procedures.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The higher morbidity may be associated with this procedure, especially if associated with conditions like hypertension, diabetes, heart disease etc. This can increase the risk of surgery and anaesthesia considerably.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of Deep Vein Thrombosis, pulmonary thromboembolism, cardiac ischemia/infarction, cardiac arrhythmia, Renal failure, pulmonary infections, etc in the perioperative or postoperative period, each of which may increase the  morbidity.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;There is a rare but definite possibility of mortality associated with the procedure.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;There is a need to follow up at regular intervals even after the primary surgery / treatment is over.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Having understood all the above mentioned points, I / we consent to the said surgery under appropriate anaesthesia at our own free will</font></p>
				<table style="width:100%" cellspacing="10">
				<tr>
				
				<td><font size="4"><b>Patient Signature & Name</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font size="4"><b>Witness</b></font></td>
				</tr>
				<tr>
				<td>
				<br></br><b><font size="4">Date :________________________Time : _____________________</font></b>
				</td>
                </tr>
				<tr>
				<br></br>
				<td><font size="4"><b>Consent signed in the presence of: ______________________</b></font>
				<font size="4"><b>&nbsp;&nbsp;&nbsp;&nbsp;(Signature with CC no.)</b></font></td>
				</tr>
			</table>
			</form>
		</div>
    </div>
</body>
</html>
