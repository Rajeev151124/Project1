<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />

<html>
<head>
	<title>CONSENT FOR CHEMOTHERAPY</title>
	<style>	
		@page{ 
			size: auto;   /* auto is the initial value */ 
			/* this affects the margin in the printer settings */ 
			margin: 35mm 10mm 25mm 10mm;  
		}
		.tblcell{
			text-align:justify;
		}
		
		p.small {
			line-height: 0.5;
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
				<!-- <table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell"> -->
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
							<td colspan="2" align="center"><b>HIGH RISK CONSENT FORM FOR ANAESTHESIA</b></td>
						</tr>
						<tr>
							<td align="center" colspan="2"><b>(TO BE FILLED BY THE PATIENT OR HIS/HER REPRESENTATIVE)</td>
						</tr>
						<tr>
							<td colspan="2">&nbsp;</td>
						</tr>
						
				  </table>
				  <table align="left" style="font-size: 17px;" width="100%" >
					  <tr align="left">
						  <td height="50" colspan="2" >MR NO:&nbsp;
							<div style="border-bottom:1px solid #000000; display: inline-block;
							width: 120px;"><%=patientId%></div>
							IP NO<div style="border-bottom:1px solid #000000; display: inline-block;
							width: 120px;"></div>Ward:&nbsp;
							<div style="border-bottom:1px solid #000000; display: inline-block;
							width: 120px;"></div>
							Bed NO:<div style="border-bottom:1px solid #000000; display: inline-block;
							width: 120px;"></div>
						</td>
					  </tr>
						<tr align="left">
							<td height="50" colspan="2" >I Mr/Mrs/Miss:&nbsp;
								<div style="border-bottom:1px solid #000000; display: inline-block;
								width: 308px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=firstName%> <%= lastName%></div>
								Age:<div style="border-bottom:1px solid #000000; display: inline-block;
								width: 140px;">&nbsp;&nbsp;&nbsp;<%=age%></div>S / D / W / Of :______________________________________SEX :&nbsp;<%=gender%>,<font size="3"> 
								</font></div><br>
								<p>Permanent Address :____________________________________________________________<br><br>
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;____________________________________________________________
								</p><br>
							</td>
						</tr>
						<tr> 
							<td  width="20%" colspan="2" height="30" align="center">
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;I/We unreservedly and in my/our full consciousness give my/our willing consent for undergoing the<br>
							<p>procedure ___________________________________________________ under Anaesthesia ( General, Regional, Local),</p>
							<p>I am/We have been fully explained to and are aware of the complications during preoperative interventional monitoring<p>
							<p>procedures and untoward reactions to Anaesthetic drug, Bronchospasm, cardiac arrhythmias leading to sudden</p>
							<p>cardiovascular collapse and cardiac arrest, prolonged unconsciousness, delayed postoperative recovery, immediate or</p>
							<p>delayed neurological complications, reactions to transfusion of I.V fluids, blood and many other unforeseen complications</p>
							</p>E.g. Massive thrombosis leading to embolism, Jaundice, anuria and death.</p>
							<p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;The above complications and risks have been fully explained in detail by the treating doctors in a language<br>
							I/We understand. Hence no responsibility will be attached to the Anaesthesiologist</p>
							</td>
						</tr>		 
						<tr> 
							<td height="30" colspan="2" >
								
							</td>
						</tr>
				  </table>
				<table width="100%"  >
						<tr>
						<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;I/We abide to undertake them however grave they may be and will not be enabled for any claim whatsoever.</td>
						</tr>
					<tr>
						<td font-size="4" align="left">Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 130px;">&nbsp;</div></td><br><br><br>	
						<td></td>
					</tr>
					<tr>
						<td font-size="4" align="left"><u>Witness:</u></td>		
					</tr>
					<tr>
						<td font-size="4" align="left">1)</td>
					</tr>
					<tr>
						<td font-size="4" align="left">2)</td>
					</tr>
				</table>
				<table width="100%" >
				  <tr>
					<td  width="20%" height="30" align="right"><br>Patient Sign:
						<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				  </tr>
				  <tr>
					<td  width="20%" height="30" align="right">Name & Signature Of Relative:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				  </tr>
				  <tr>
					<td width="20%" height="30" align="right">Relationship:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;</div></td>
				</tr>
				<tr>
					<td  height="80" width="50%" height="80" align="right"> 
					  Signature of the Doctor
					</td>
			  </tr>
			</table>
		</form>
		</div>
    </div>
</div>
</body>
</html>
