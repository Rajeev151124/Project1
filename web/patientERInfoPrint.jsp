<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
	<head>
		<style>
		 fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:3px;text-transform: capitalize;}
		 td.no-transform {text-transform: none !important;}
		 @page  
			{ 
		size: auto;   /* auto is the initial value */ 

		/* this affects the margin in the printer settings */ 
		margin: 20mm 10mm 25mm 10mm;  
		} 
		body{
					font-family:Tahoma !important;
					font-size: 12px !important;
				}
				h3{
					font-size:18px;
				}
		
				#wrapper1 form legend {
					padding: 0px 0px 0px 0px;
					opacity:1;
					font-size: 14px;
					border-top:0px !important;
					background-color: transparent !important;
				}
				@media print {
					thead {
						display: table-header-group;
					}
		        }
			    p,h3{
					padding: 0px;
					margin: 0px;
			   }
		</style>
		
			   
			   
		<script>
			window.onload = function() {
	<%			Utility util = Utility.getInstance();
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				long serverTime 			    =	System.currentTimeMillis();
				java.util.Date	resultDate 	=	new java.util.Date(serverTime);	
				String currentDate		 	= 	sdf1.format(resultDate);	
				String patientId		=	request.getParameter("patientId");
				String episodeId		=	request.getParameter("episodeId");
				String patType			=	"";
				String title			=	"";
				String patCat			=	"";
				String firstName		=	"";
				String middleName		=	"";
				String lastName			=	"";
				String alias			=	"";
				String gender			=	"";
				String bloodGroup		=	"";
				String dob				=	"";
				String age				=	"";
				String maritalStatus	=	"";
				String spouseName		=	"";
				String fatherName		=	"";
				String religion			=	"";
				String nationality		=	"";
				String language			=	"";
				String emgNo			=	"";
				String emgRelation		=	"";
				String primConNo		=	"";
				String secConno			=	"";
				String email			=	"";
				String occDetail		=	"";
				String insDetail		=	"";
				String patSource		=	"";
				String nexKinName		=	"";
				String nexKinRel		=	"";
				String ambulane			=	"";
				String ambName			=	"";
				String cHoNo			=	"";
				String cLoc				=	"";
				String cCity			=	"";
				String cCountry			=	"";
				String cState			=	"";
				String cPinCode			=	"";
				String cPhone			=	"";
				String genDate			=	"";
				String pHoNo			=	"";
				String pLoc				=	"";
				String pCity			=	"";
				String pCountry			=	"";
				String pState			=	"";
				String pPinCode			=	"";
				String pPhone			=	"";
				String chosenFor		=	"";
				EpisodeDetailsTbl formEpi					=	null;
				String dateTimeForEpisode="";
				if(episodeId!=null && !episodeId.equalsIgnoreCase("")){
				formEpi					=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0);
				}
				if(formEpi!=null){
					if(formEpi.getGeneratedTime()!=null){
						dateTimeForEpisode=sdf2.format(formEpi.getGeneratedTime());
					}
				}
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
					} if(form.getSpouseName() != null && !form.getSpouseName().equals("")) {
						spouseName		=	form.getSpouseName();
					} if(form.getFatherName() != null && !form.getFatherName().equals("")) {
						fatherName		=	form.getFatherName();
					} if(form.getMasterReligionTbl() != null) {
						religion		=	form.getMasterReligionTbl().getReligionDesc();
					} if(form.getMasterNationalityTbl() != null) {
						nationality		=	form.getMasterNationalityTbl().getNationalityDesc();
					} if(form.getMasterLanguageTbl() != null) {
						language		=	form.getMasterLanguageTbl().getLanguageDesc();
					} if(form.getEmergencyNo() != null && !form.getEmergencyNo().equals("")) {
						emgNo			=	form.getEmergencyNo();
					} if(form.getMasterRelationTbl() != null ) {
						emgRelation		=	form.getMasterRelationTbl().getRelationDesc();
					} if(form.getMobile() != null && !form.getMobile().equals("")) {
						primConNo		=	form.getMobile();
					} if(form.getSecContactNo() != null && !form.getSecContactNo().equals("")) {
						secConno		=	form.getSecContactNo();
					} if(form.getEmail() != null && !form.getEmail().equals("")) {
						email			=	form.getEmail();
					} else{
						email			=	"Not Specified";
					}
					if(form.getOccupationDesc() != null && !form.getOccupationDesc().equals("")) {
						occDetail		=	form.getOccupationDesc();
					} if(form.getMasterInsuranceCompanyTbl() != null) {
						insDetail		=	form.getMasterInsuranceCompanyTbl().getInsuranceCompanyType();
					} if(form.getMasterPatientSourceTbl() != null) {
						patSource		=	form.getMasterPatientSourceTbl().getPatientSourceDesc();
					} if(form.getNextkinName() != null && !form.getNextkinName().equals("")) {
						nexKinName		=	form.getNextkinName();
					} if(form.getMasterRelationTblByNextkinRelationId() != null) {
						nexKinRel		=	form.getMasterRelationTblByNextkinRelationId().getRelationDesc();
					} if(form.getAmbulanceDetails() != null && !form.getAmbulanceDetails().equals("")) {
						ambulane		=	form.getAmbulanceDetails();
					} if(form.getOtherAmbulanceDesc() != null && !form.getOtherAmbulanceDesc().equals("")) {
						ambName			=	form.getOtherAmbulanceDesc();
					} if(form.getCorrHsno() != null && !form.getCorrHsno().equals("")) {
						cHoNo			=	form.getCorrHsno();
					} if(form.getCorrStreet() != null && !form.getCorrStreet().equals("")) {
						cLoc			=	form.getCorrStreet();
					} if(form.getCorrCity() != null && !form.getCorrCity().equals("")) {
						cCity			=	form.getCorrCity();
					} if(form.getCorrPincode() != null && !form.getCorrPincode().equals("")) {
						cPinCode			=	form.getCorrPincode();
					} if(form.getMasterCountryTbl() != null) {
						cCountry		=	form.getMasterCountryTbl().getCountryDesc();
					} if(form.getMasterStateTbl() != null) {
						cState			=	form.getMasterStateTbl().getStateDesc();
					} if(form.getCorrPhone() != null && !form.getCorrPhone().equals("")) {
						cPhone			=	form.getCorrPhone();
					} if(form.getGeneratedDate() != null) {
						genDate			=	sdf2.format(form.getGeneratedDate());
					}if(form.getChosenFor() != null) {
						chosenFor			=	form.getChosenFor();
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
				window.print();
			}
			
		</script>		
	</head>
	<body>	
	<div id="content">            
            <div >
			<div style="" id="titletxt">
              <!-- <img src="images/outpatientregistrationform.jpg" height="100" width="640">-->
            </div>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<table width="100%" border="0">
				<div style="header jimsHeadLogo" id="">
               <img src="images/Print_logos/logoAndAddress.png" height="15%" width="100%" align="center">	
			</div>
					<tr>
						<td colspan="2"> 
							<table width="100%">
								<tbody>
								<% if(episodeId!=null && !episodeId.equalsIgnoreCase("")){%>
								
									<tr align="center">
										<td>										
										<fieldset class="step">
										<legend align="center">ER Registration Form</legend>
										</fieldset>
										</td>
									</tr>
									<%}else{%>
										<tr align="left">
										<td>										
										<fieldset class="step">
										<legend>Personal Details</legend>
										</fieldset>
										</td>
									</tr>
									<%}%>
								</tbody>
							</table>    
							<table width="100%" border="0">
								<tr >
									
									<% if(dateTimeForEpisode!=null && !dateTimeForEpisode.equalsIgnoreCase("")){%>
									<td  width="25%" align="left" >Visit Date</td>
									<td  width="25%" ><label>:&nbsp;<%=dateTimeForEpisode%></label></td>
									<%}else{%>
									<td  width="25%" align="left" >Start Time</td>
									<td  width="25%" ><label>:&nbsp;<%=genDate%></label></td>
									<% } %>
									<% if(episodeId!=null && !episodeId.equalsIgnoreCase("")){%>
										<td  width="25%" align=left> Episode Id </td>
										<td  width="25%" ><label>:&nbsp;<%=episodeId%></label></td>
									<%}%>
								</tr>
								<tr >
									<td width="25%" align="left">Patient Id</td>
									<td>:&nbsp;<%=form.getPatientId()%></td>
									<td width="25%" align="left">Patient Type</td>
									<td width="25%" >
									   <label>:&nbsp;<%=patType%></label>
									</td>
									
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Title</td>
									<td width="25%"><label>:&nbsp;<%=title%></label></td>
									<td width="25%" align="left" class="md">Patient Category</td>
									<td width="25%"><label>:&nbsp;<%=patCat%></label></td>
								</tr>  
								<tr >
									<td  width="25%" align="left" class="md">First Name</td>
									<td  width="25%" ><label>:&nbsp;<%=firstName%></label></td>
									<td  width="25%" align=left>Middle Name</td>
									<td  width="25%"> <label>:&nbsp;<%=middleName%></label></td>
								</tr>
								<tr > 
									<td  width="25%" align="left" class="md">Last Name</td>
									<td  width="25%" ><label>:&nbsp;<%=lastName%></label></td>
									<td  width="25%" align=left>Alias</td>
									<td  width="25%" ><label>:&nbsp;<%=alias%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left">Gender</td>
									<td  width="25%" ><label>:&nbsp;<%=gender%></label></td>
									<td  width="25%" align=left>Blood Group</td>
									<td  width="25%"><label>:&nbsp;<%=bloodGroup%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Date of Birth</td>
									<td width="25%" ><label>:&nbsp;<%=dob%></label>
									</td>
									<td width="25%" align=left>Age</td>
									<td width="25%" ><label>:&nbsp;<%=age%></label></td>
								</tr>
								<tr >
									<td width="25%" align=left>Marital Status</td>
									<td width="25%" ><label>:&nbsp;<%=maritalStatus%></label></td>
									<td width="25%" align=left>Spouse Name</td>
									<td width="25%"><label>:&nbsp;<%=spouseName%></label></td>
								</tr>
								<tr >
									<td width="25%" align=left>Father Name</td>
									<td width="25%" ><label>:&nbsp;<%=fatherName%></label></td>
									<td width="25%" align=left>Religion</td>
									<td width="25%" ><label>:&nbsp;<%=religion%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Nationality</td>
									<td width="25%"><label>:&nbsp;<%=nationality%></label></td>
									<td width="25%" align="left" class="md">Language</td>
									<td width="25%" ><label>:&nbsp;<%=language%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Emergency Number</td>
									<td width="25%" ><label>:&nbsp;<%=emgNo%></label></td>
									<td width="25%" align="left" class="md">	Relationship</td>
									<td width="25%" ><label>:&nbsp;<%=emgRelation%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Primary Contact Number</td>
									<td width="25%" ><label>:&nbsp;<%=primConNo%></label></td>
									<td width="25%" align="left" class="md">Secondary Contact Number</td>
									<td width="25%" ><label>:&nbsp;<%=secConno%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">E-mail</td>
									<td width="25%" class="no-transform" ><label>:&nbsp;<%=email%></label></td>
									<td width="25%" align="left" class="md">Occupation Details</td>
									<td width="25%" ><label>:&nbsp;<%=occDetail%></label></td>
								</tr>
								<tr >
									<td width="25%" align="left" class="md">Insurance Details</td>
									<td width="25%"><label>:&nbsp;<%=insDetail%></label></td>
									<td width="25%" align="left" class="md">Patient source</td>
									<td width="25%" ><label>:&nbsp;<%=patSource%></label></td>
								</tr>
								<tr style="display:none;">
									<td width="25%" align=left>Next to Kin Name</td>
									<td width="25%" ><label>:&nbsp;<%=nexKinName%></label></td>
									<td width="25%" align=left>Next to Kin Relationship</td>  
									<td width="25%"><label>:&nbsp;<%=nexKinRel%></label></td>
								</tr>
								<tr style="display:none;" >
									<td width="25%" align="left" >Ambulance</td>
									<td width="25%"><label>:&nbsp;<%=ambulane%></label></td>
									<td width="25%" align=left>Details</td>  
									<td width="25%"><label>:&nbsp;<%=ambName%></label></td>
								</tr>
								<tr style="display:none;" >
									<td width="25%" align="left" >Chosen For</td>
									<td width="25%"><label>:&nbsp;<%=chosenFor%></label></td>
									<td width="25%" align=left></td>  
									<td width="25%"></td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
					<td width="50%" align="left">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td colspan="2" align="left">
										<fieldset class="step">
										<legend>Mailing Address </legend>
										</fieldset></td>
									</tr>
									<tr >
										<td width="35%" align="left" class="md">House No / Street</td>
										<td ><label>:&nbsp;<%=cHoNo%></label></td>
									</tr>
									<tr >
										<td width="50%" align="left" class="md">Location</td>
										<td ><label>:&nbsp;<%=cLoc%></label></td>
									</tr>
									<tr >
										<td width="50%" align="left" class="md">City</td>
										<td ><label>:&nbsp;<%=cCity%></label></td>
									</tr>
									<tr >
										<td width="50%" align="left" >Country</td>
										<td><label>:&nbsp;<%=cCountry%></label></td>
									</tr>
									<tr >
										<td width="50%" align="left" class="md">State</td>
										<td ><label>:&nbsp;<%=cState%></label></td>
									</tr> 
									<tr >
										<td align=left>Pincode</td>
										<td ><label>:&nbsp;<%=cPinCode%></label></td>
									</tr>
									<tr style="display:none;">
										<td align=left>Phone</td>
										<td ><label>:&nbsp;<%=cPhone%></label></td>
									</tr>
								</tbody>
							</table>
						</td>
						<td width="50%" align="left">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td width="50%" align="left"><fieldset class="step">
											<legend>Permanent Address</legend>
											</fieldset> </td>
									</tr>
									<tr >
										<input type="hidden" id="permanentAddressId" name="permanentAddressId" />
										<td width="40%"  align=left>House No / Street</td>
										<td ><label>:&nbsp;<%=pHoNo%></label></td>
									</tr>
									<tr >
										<td  align=left>Location</td>
										<td ><label>:&nbsp;<%=pLoc%></label></td>
									</tr>
									<tr >
										<td align=left>City</td>
										<td ><label>:&nbsp;<%=pCity%></label></td>
									</tr>
									<tr >
										<td align=left>Country</td>
										<td><label>:&nbsp;<%=pCountry%></label></td>
									</tr>
									<tr >
										<td  align=left>State</td>
										<td ><label>:&nbsp;<%=pState%></label></td>
									</tr>
									<tr >
										<td align=left>Pincode</td>
										<td ><label>:&nbsp;<%=pPinCode%></label></td>
									</tr>
									<tr style="display:none;" >
										<td align=left>Phone</td>
										<td ><label>:&nbsp;<%=pPhone%></label></td>
									</tr>
								</tbody>
							</table>
						</td>
						
					</tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr><td colspan="2">Speciality/Practitioner:-______________________________/_________________________________________</td></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr><td colspan="2">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;I hereby declare that the above information provided by me is accurate</td></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr></tr>
					<tr><td></td><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Signature &nbsp;&nbsp;</td></tr>
				</table>
			</form>
			</div>
        </div>		
	</body>