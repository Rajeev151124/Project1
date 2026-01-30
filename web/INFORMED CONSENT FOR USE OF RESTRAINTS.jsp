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
		  table, th, td {
    border: 2px solid black;
    border-collapse: collapse;
    }
   th, td {
    padding: 5px;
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
				<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<table width="100%">
						<tr>
							<td><div align="left" id="innerOpdDiv">
							<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
							
						</tr>

				</table>
					<tr>
					<td colspan="2"><div><font size="5"><b></b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h3><u>INFORMED CONSENT FOR USE OF RESTRAINTS</u></b></h3></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <tr align="left">
				  <td height="50" colspan="2" >I&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"></div>
					Mr/Ms &nbsp;<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;"> &nbsp; <%=firstName%>  <%=lastName%>&nbsp;</div>S/D/W of &nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;"> &nbsp; <%=fatherName%>&nbsp;</div>
					aged:<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 80px;">&nbsp;  <%=age%>&nbsp;</div>,<br></br></td>
				  </tr>
				  <tr align="left">
				  <td height="50" colspan="2" >resident of &nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 250px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Acknowledge that Dr<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;</div>(Name of the in charge Doctor) has explained me that my<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;</div>(Relationship with the patient) Mr/Mrs/Miss/Master<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;</div>Name of the patient) has to be restrained as per following as a part of the treatment procedure at <%=util.getHospitalFullName()%>.<br></br>
					</td>
				  </tr>
				  <table  style="width:100%">
					<tr><td align="center"><b>Type of Restraint</b></td>
					<td align="center"><b>Purpose</b></td>
					<td align="center"><b>Effective From</b></td>
					<td align="center"><b>Effective To</b></td></tr>
					<tr><td align="center"></td>
					<td align="center"></td>
					<td align="center">Date &nbsp;&nbsp;&nbsp;&nbsp; Time</td>
					<td align="center">Date &nbsp;&nbsp;&nbsp;&nbsp; Time</td></tr>
					<tr><td></td>
					<td align="center"></td>
					<td align="center"></td>
					<td align="center"></td></tr>
				  </table>
				  <p><h4>I certify and acknowledgement that i have this complete form section - 1 same has been explained to me in a language understood by me. I have made aware about the pertinent and unexpected risks and complications that might be caused any other Risks particular to the individual patient (To be filled by treating doctor/deputed by him)</h4></p>
				  <tr align="left">
				  	<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 1300px;"></div><br></br>
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 1300px;"></div> <br></br>
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 1300px;"></div>
					<br></br>
				  </tr>
				  <p><h4>I also understood that i have the right to refuse the use of restraint after understanding the potential benefits, purposes and risks associated with the treatment <br></br>plan of my patient.</h4></p>
				  <p> <h3>&#10066; I hereby give my consent the consent to restrain my patient</h3></p>
				  <p> <h3>&#10066; I hereby 'Do not' give the restrain my patient</h3></p>
				  </table><table style="width:100%">
				  <tr><td align="left">Person</td>
				  <td align="left">Signature</td>
				  <td align="left">Name</td>
				  <td align="left">Date</td>
				  <td align="left">Time</td></tr>
				  <tr><td align="left">Patient's representative</td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td></tr>
				  <tr><td align="left">Witness</td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td></tr>
				  <tr><td align="left">Doctor</td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td></tr>
				  <tr><td align="left">Interpreter(if applicable)</td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td>
				  <td align="left"></td></tr><br></br>
				</table>
				<tr align="left">
				  <td height="50" colspan="2" ><h2>Patient Name:&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 200px;"></div>
					Age:<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 80px;"></div>MR NO:&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 120px;"></div></h2>
					</td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h2>RESTRAINT IN HOSPITAL</b></h2></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h3><u>SECTION 1 (To be handed over to the patient/Relatives)</u></b></h3></div></td>
				  </tr>
				  <td colspan="2"><div align="left"><b><h3>(PLEASE READ THIS SHEET BEFORE YOU CONSENT FOR YOUR TREATMENT)</b></h3></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="left"><b><h3>WHAT IS RESTRAINT?</b></h3></div></td>
				  <p><h4>"Restraint" means any method or device used to involuntarily limit freedom of movement, including, but not limited to bodily physical force, mechanical devices, or chemicals. "Restraints" includes a chemical restraint, a physical restraint.</h4></p></tr>
				  <tr>
					<td colspan="2"><div align="left"><b><h3>WHAT ARE THE TYPES OF RESTRAINTS USED AT CGSL?</b></h3></div></td>
				 <ul><li><h4>Physical: Bandages</li></h4><li><h4>Pharmacological: Mild sedation</li></h4><li><h4>Boxers</li></h4><li><h4>Restraint in the form of cloth</li></ul></h4></tr>
				 <tr>
					<td colspan="2"><div align="left"><b><h2>WHY MY PATIENT MUST RESTRAINED?</b></h2></div></td>
				 <ul><li><h4>It prevents injury from fall</li></h4><li><h4>Prevention of injury to self /other</li></h4><li><h4>Provision of necessary treatment</li></h4></ul></tr>
				  <tr>
					<td colspan="2"><div align="left"><b><h3>WHAT ARE THE RISKS ASSOCIATED WITH RESTRAINING THE PATIENT?</b></h3></div></td>
				 <ul><li><h4>Loss of Muscle tone</li></h4><li><h4>Decreased mobility</li></h4><li><h4>Frustration</li></h4><li><h4>Constipation due use of certain drugs. This is temporary</li></h4></ul></tr>
				 <p><h4>Note: The above stated risks and complications are illustrative in nature</h4></p>
				 <p><h4>The restrained individual will be under regular observation, and will have adequate opportunities for movement and toileting. A plan will be in place for eventually phasing out the use of restraints completely or at-least finding the less restrictive form of care that will meet the needs of that particular individual.</p></h4>
				 <p><h4>The staff will monitor the patients for common side effects of restraint use, such as increasing weakness, other physical effects, fear, agitation and depression. Staff will be prepared to address these problems if they occur.</p></h4>
				 <p><h4>Any other risk particular to individual patient (To be filled by treating doctor. deputed by him)</p></h4>
				 <tr align="left">
				  	<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 1300px;"></div><br></br>
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 1300px;"></div> <br></br>
				  </tr>
				
			</form>
		</div>
    </div>
</div>
</body>
</html>
