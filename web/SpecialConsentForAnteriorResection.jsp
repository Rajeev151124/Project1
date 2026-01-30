<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>SPECIAL CONSENT FOR ANTERIOR RESECTION</title>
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
							<td colspan="2" align="center"><b><u>SPECIAL CONSENT FOR ANTERIOR RESECTION</u></b></td>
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
					<td><b><font size="4">MR NO :&nbsp;&nbsp;  <%=patientId%>.</font></b></td>
					<td><b><font size="4">IP NO :&nbsp; </font> </b></td>		
				</tr>
				</table>
                <td></td>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">I,&nbsp;&nbsp;&nbsp;&nbsp;<u><%=firstName%>&nbsp;&nbsp;<%= lastName%></u>&nbsp;&nbsp;&nbsp;&nbsp;,the undersigned, hereby declare that the following points have been explained to me and my relatives in the language we understand best, and in adequate detail, unto my satisfaction.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="5"><b>The Nature of the surgery:</b></font>&nbsp;&nbsp;Laparoscopic Assisted surgery will be done and if required will be opened, the lesion in the rectum will be excised along with its draining lymph nodes, with adequate superior and inferior margins. Intestinal continuity established by joining ends of intestine. Procedure may be converted to Abdomino-perineal resection with permanent stoma, if required.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN"><font size="5"><b>Inoperability:</b></font>&nbsp;&nbsp;On assessing, if the disease is found to be widespread, and adherent to major structures which cannot be removed, the operation will be aborted and other modalities of treatment will be used for management of the disease. Only diversion stoma may be done, which will be permanent.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;There may be a need for temporary diversion enterostomy (an artificial opening created in the anterior abdominal wall through which there will be incontinent passage of faeces to the exterior). In case of temporary enterostomy a second surgery will be required at a later date for closure of the stoma.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The chances of prolonged ICU stay and ventilatory support,need for parenteral nutrition,prolonged ryles tube placement.The chances of excessive bleeding, and need for blood transfusion and its attendant hazards. The chances of wound,respiratory,urinary infection,sepsis,thromboembolic episodes, wound dehiscence,burst abdomen in the post operative period.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The chances of leak or dehiscence from the Anastomotic site requiring <b>Emergency Re-Exploration.</b></font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The chances of injury to the ureters which may require primary repair of the defect or DJ stenting across the injury.  The chances of injury to the bladder requiring prolonged catheterization. There is a small chance of injury to major vessels and adjacent bowel requiring repair and in such case resulting into small bowel ischaemia.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Possibility of damage to the perirectal / presacral nerve plexus innervating the bladder and the penis. This may lead to postoperative impotence or erectile dysfunction (in males), bladder irritation, frequency or urinary retention requiring bladder training in the post operative period or prolonged urinary catheterization. Very rarely, patient may require intermittent self-catheterization for bladder dysfunction.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The need for prolonged regular follow up and possibility of radiotherapy or chemotherapy in future.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The higher morbidity like cerebrovascular and cardiovascular events associated with this procedure, especially if associated co morbidities like hypertension, diabetes, heart disease etc. which increase the risk of surgery and anaesthesia considerably</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;The rare chance of mortality.</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;That photography/videography may be taken during the surgery for documentation of the procedure or for presentations at a later date.,</font></p>
				<p align="justify"><font size="4" face="TIMES NEW ROMAN">&nbsp;&nbsp;&nbsp;&nbsp;Having understood all the above points we consent to the said surgery under appropriate anaesthesia.</font></p>
				<table style="width:100%">
				<tr>
				<td>
				<b><font size="4">Relative signature:&nbsp;&nbsp; </font></b><br></br><br></br>
				<b><font size="4">Date:&nbsp;&nbsp; </font></b>
				</td>
				<td>
				<b><font size="4">Patient Signature:&nbsp; </font></b><br></br><br></br>
		        <b><font size="4">Date :&nbsp; </font> </b>
				</td>
				</tr>
				</table>
			</form>
		</div>
    </div>
</div>
</body>
</html>
