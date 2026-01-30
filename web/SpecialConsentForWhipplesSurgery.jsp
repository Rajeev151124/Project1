<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>SPECIAL CONSENT FOR WHIPPLES SURGERY</title>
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
							<td colspan="2" align="center"><b><u>SPECIAL CONSENT FOR WHIPPLES SURGERY</u></b></td>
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
		<tr>
			<td></td>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">I,&nbsp;&nbsp;&nbsp;&nbsp;<u><%=firstName%>&nbsp;&nbsp;<%= lastName%></u>&nbsp;&nbsp;&nbsp;&nbsp;the undersigned, hereby declare that the following points have been explained to me and my relatives in the language we understand best, and in adequate detail, unto my satisfaction.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>The Nature of the surgery:</b></font>&nbsp;&nbsp;: Diagnostic Laparoscopic Assessment surgery will be done. The abdomen will be opened and the lesion assessed. The lesion along with duodenum (a part of small intestine), a part of pancreas and bile ducts along with gallbladder will be excised along with its draining lymph nodes, with adequate margins. The continuity will be established by joining the pancreas, bile ducts and stomach to a segment of small intestine by three anastamoses.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The risk of dehiscence or leak at site of anastomosis leading to higher risk of morbidity(around 30%) and mortality(5-10%). Also it may require <b>emergency re-exploration.</b></font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The chances of excessive bleeding during and after the surgery. It may require blood transfusion with its attendant hazards.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>Inoperability:</b></font>&nbsp;&nbsp;On opening, if the disease is found to be widespread, and adherent to major structures which cannot be removed, the operation will be aborted and other modalities of treatment will be used for management of the disease</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="4"><b>R+ Resection :</b></font>&nbsp;&nbsp;The chances that after removal of all visible disease, microscopic disease or in some cases, where the disease is infiltrating some major structures macroscopic disease may be left behind. In case of such an R+ resection, post operatively, an additional modality of treatment will be required to control the disease.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The chances of prolonged ICU stay and ventilatory support,need for parenteral nutrition,prolonged ryles tube placement.The chances of excessive bleeding, and need for blood transfusion and its attendant hazards. The chances of wound,respiratory,urinary infection,sepsis,thromboembolic episodes, wound dehiscence,burst abdomen in the post operative period.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;There is a small chance of injury to major vessels and adjacent bowel requiring repair and in such case resulting into small bowel ischaemia.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The need for prolonged regular follow up and possibility of radiotherapy or chemotherapy in future.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The higher morbidity like cerebrovascular and cardiovascular events associated with this procedure, especially if associated co morbidities like hypertension, diabetes, heart disease etc. which increase the risk of surgery and anaesthesia considerably.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of Deep Vein Thrombosis, pulmonary thromboembolism, cardiac ischemia/infarction, cardiac arrhythmia, Renal failure, pulmonary infections, etc in the perioperative or postoperative period, each of which may increase the  morbidity.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Chance of there being no cancer in the tissue removed.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;That photography/videography may be taken during the surgery for documentation of the procedure or for presentations at a later date.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of the disease recurring at a later date, despite complete removal during this surgery.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Having understood all the above points we consent to the said surgery under appropriate anaesthesia.</font></p>
			</tr>
			<tr>
				<td><font size="4"><b>Relative Signature</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font size="4"><b>Patient Signature</b></font></td>
			</tr>
			<tr>
			   <br></br>
				<td align="right"><b><font size="4">Date: </font></b></td>
				<td align="left"><b><font size="4">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Time : </font></b></td>
            </tr>
			</table>
			</form>
		</div>
    </div>
</body>
</html>
