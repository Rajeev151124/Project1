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
							<td colspan="2" align="center"><b>CONSENT FORM FOR SURGERY</b></td>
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
								width: 140px;">&nbsp;&nbsp;&nbsp;<%=age%></div>SEX :&nbsp;<%=gender%>,<font size="3"> 
								</font></div><br>
							</td>
						</tr>
						<tr> 
							<td  width="20%" colspan="2" height="30" align="left">
							I Unreservedly and in my full senses agree to undergo the Operation
							<p>_______________________________________________________________</p>
							<p>and any other surgical procedure like<p>
							<p>1)_____________________________________________________________</p>
							<p>2)_____________________________________________________________</p>
							<p>3)_____________________________________________________________</p>
							<p>Dr_____________________________________________________________</p>
							</p>I Solemnly affirm that risks versus benefits, potential complications arising out of operation and anaesthesia as stated in
standard text books and/or idiosyncratic, were explained to me. I also affirm that I was informed about the alternatives</p>
							<p>I have also been explained about specific complications related to this procedure like</p>
							<p>1)______________________________________________________________</p>
							<p>2)______________________________________________________________</p>
							<p>3)______________________________________________________________</p>
							</td>
						</tr>		 
				  </table>
				<table width="100%"  >
						<tr>
						<td>I have been explained that this surgery is major surgery and carries high risk of perioperative</td>
						</tr>
						<tr>
						<td><p>Complications/Morbidity/Mortality.</p></td>
						</tr>
					<tr>
						<td font-size="4" align="left">Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 130px;">&nbsp;</div></td><br><br><br>	
						<td></td>
					</tr>
					<tr>
						<td font-size="4" align="right">Signature of the Patient/Patient's Representative</td><br><br><br>	
						<td></td>
					</tr>
					<tr>
						<td font-size="4" align="right"><p>Witness:_________________</p></td>		
					</tr>
					
				</table>
				<table>
				<tr>
				<td>I Doctor __________________________________________ have explained to the above patient about the Surgical
procedure and its complications.</td>
				</tr>
				</table>
				<table width="100%" >
				 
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
