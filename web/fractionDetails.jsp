<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.AllergyDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientMedicationVO" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ClinicalMenusUserAssgnTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   Date disDate=null;%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<!DOCTYPE html>
	<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    <script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
	<script type="text/javascript" src="webcam_files/jquery.js"></script>
	<script type="text/javascript" src="webcam_files/prettify.js"></script>
	<script src="webcam_files/default.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script src="js/descOTajax.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/dynamicNote.js"></script>
	<script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	<script>
	function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}				
			function loadValues() {
				//alert("hi");
				
				
			 	<%SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				if(request.getAttribute("episodeBean") != null && !request.getAttribute("episodeBean").equals("")) {
						epForm = (EpisodeDetailsTbl)request.getAttribute("episodeBean");
						String patFullName = "";
						String age="";
						String doctorName="";
						if(epForm.getPatientDetailsTbl()!=null) { %>
						//alert("id"+'<%=epForm.getPatientDetailsTbl().getPatientId()%>');
							document.getElementById("patId").innerHTML				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
				<%	if(epForm.getPatientDetailsTbl().getMasterTitleTbl()!=null){
						patFullName = epForm.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(epForm.getPatientDetailsTbl().getFirstName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getFirstName();
					}
					if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getMiddleName();
					}
					if(epForm.getPatientDetailsTbl().getLastName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
					}%>
					//alert("name"+'<%=patFullName%>');
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
					document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeId").value				=	'<%=epForm.getEpisodeId()%>';
				<%	if(epForm.getPatientDetailsTbl().getDob() != null) {
						//dob				=	sdf1.format(form.getDob());
						age				=	util.convertDatetoAgeForIDCard(sdf.format(epForm.getPatientDetailsTbl().getDob()));
					}%>
					document.getElementById("years").innerHTML		=	'<%=age%>';
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						alert("bloodGroup"+'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>');
						document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';


				<%	}}if(epForm.getMasterDepartmentTbl()!=null){%>
					//alert("Speciality"+'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>');
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';	
				
				<%}	if(epForm.getEmpDetailsTbl()!=null){
						doctorName=util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
						document.getElementById("doctor").innerHTML			=	'<%=doctorName%>';
				<%	}if(request.getAttribute("serviceRenderId") != null && !request.getAttribute("serviceRenderId").equals("")) { %>
						document.getElementById('serviceRenderId').value='<%=request.getAttribute("serviceRenderId").toString()%>';
						//alert("serviceRenderId"+document.getElementById('serviceRenderId').innerHTML);
			<%	 	}if(request.getAttribute("confirmQuantity") != null && !request.getAttribute("confirmQuantity").equals("")) { %>
						document.getElementById('confirmQuantity').value='<%=request.getAttribute("confirmQuantity").toString()%>';
						//alert("serviceRenderId"+document.getElementById('serviceRenderId').innerHTML);
			<%	 	}if(request.getAttribute("pendinQuantity") != null && !request.getAttribute("pendinQuantity").equals("")) { %>
						document.getElementById('pendingFraction').value='<%=request.getAttribute("pendinQuantity").toString()%>';
						//alert("serviceRenderId"+document.getElementById('serviceRenderId').innerHTML);
			<%	 	}if(request.getAttribute("radiotheraphyId") != null && !request.getAttribute("radiotheraphyId").equals("")) { %>
						document.getElementById('radiotheraphyId').value='<%=request.getAttribute("radiotheraphyId").toString()%>';
			//alert("serviceRenderId"+document.getElementById('serviceRenderId').innerHTML);
			<%	 	}
				
						
			     } %>
				 
		
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiotheraphy Fraction Details', 
						message:  '<%=status1%>', 
						timeout:   2000 
					});
		<%		}%>	
		<%	if(request.getAttribute("status1") != null ) {
			String status1 	=	(String) request.getAttribute("status1");   	%>
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Fraction Deatils', 
				message:  '<%=status1%>', 
				timeout:   2000 
			});
<%		}%>	



	window.opener.oTableOpd.fnDraw();
	window.opener.oTable.fnDraw();
				loadValues();
				getPatPaymentInfo()
			});
function getPatPaymentInfo(){
				
				var patId=document.getElementById('patientId').value;
				var epdId=document.getElementById('episodeId').value;
				var serviceRenderId=document.getElementById('serviceRenderId').value;
				 
	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo1&patientId="+patId+"&episodeId="+epdId+"&serviceRenderId="+serviceRenderId, {type: "data",success: function (data) {	}	})
											.done(function(responseText) {
						                        var rtext = responseText;
												var res = rtext.split("@");
												$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
												document.getElementById("marque").textContent = "Patient Total Amount:"+res[0]+" , Patient Due Amount:"+res[1]+" and Patient Paid Amount:"+res[2];
											     document.getElementById("pamount").value = res[0];
												document.getElementById("dueAmount").value = res[1];
											    document.getElementById("patType").value = res[4];
											    document.getElementById("charge").value = res[5];
												
											    document.getElementById("amount").value = res[6];
												
											    document.getElementById("ptot").value = res[2];
												$('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
												document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
											})
		
				
}
function validation(){
												/* if(document.getElementById("ptot").value==0){
												jQuery.blockUI( { 
												theme:     true, 
												title:    'Fraction Deatils', 
												message:  'Patient TotalPaid Amount is  0. Cannot confirm Service', 
												timeout:   2000 
												});
												return false;
												}
												if((((document.getElementById("charge").value)+(document.getElementById("pamount").value)) <= (document.getElementById("ptot").value)) ){
												}
												(document.getElementById("charge").value)+(document.getElementById("pamount").value) 
												else{ */
												if((document.getElementById("patType").value!="pkg")){
												//alert("charge"+document.getElementById("charge").value);
												//alert("pamount"+document.getElementById("pamount").value);
												//alert("amount"+document.getElementById("ptot").value);
												//alert("a"+document.getElementById("charge").value);
												//alert("b"+document.getElementById("pamount").value);
												//alert("c"+document.getElementById("ptot").value);
												
												var a=parseFloat(document.getElementById("charge").value);
												var b=parseFloat(document.getElementById("pamount").value);
												var c=parseFloat(document.getElementById("ptot").value);
												var d=a+b;
												//alert("d"+d);
												if(d<=c){
												}
												else{
												jQuery.blockUI( { 
												theme:     true, 
												title:    'Fraction Deatils', 
												/* message:  'Patient Due Amount is more than 0. Cannot confirm Service',  */
												message:  'Service Amount is more than PatientAmount. Cannot confirm Service',
												timeout:   2000 
												});
												return false;
												}
												}
												/* } */
											

}

			
	</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper1">
            <form id="saveForm" name="saveForm" action="fractionDetailsAction.do" method="post">
				<table width="100%" border="1">
					<tr width="100%">
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
													<td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" name="patName"></label></strong></td>
													<td width="10%" align="left">Patient ID</td>
													<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" name="patId"></label></strong></a></td>
													<td width="10%" align="left">Encounter ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" name="visit" ></label></strong></td>
													<td rowspan="3" align="left"><input type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
													<td align="left">Age</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
													<td align="left">Gender </td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
													<td align="left">Blood Group</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" name="bloodGroup"></label></strong></td>
													<td align="left"></td>
									</tr>
									<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" name="speciality"></label></strong></td>
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
													

									</tr>
									
								</table>
							</div>
						</td>
					</tr>
					 <div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
  <div id="remarksId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(0, 255, 255); font-weight: 700; font-size: small;"></div>
 
					<tr width="100%">
						<td>
							<table>
								<tr>
									<td>
										<div style="" id="titletxt">
											<h3>Fraction Details</h3>    
										</div>
									</td>
								</tr>
							
									<tr>
										<td align="right" >RT No.<span class="mandatory">*</span></td>
										<td><input type="text" id="radiotheraphyId" name="radiotheraphyId" class="input_field_medium validate[required]" value=" " maxlength="40" readOnly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" >Pending Fractions<span class="mandatory">*</span></td>
										<td><input type="text" id="pendingFraction" name="pendingFraction"  class="input_field_medium validate[required]" maxlength="40" value="" readOnly /></td>
										<td></td>
										<td></td>
									</tr>		
									<tr>
										<td  width="25%" align="right">Issue quantity <span class="mandatory">*</span></td>
										<td><input type="text" id="issueQuantity" name="issueQuantity"  class="input_field_medium validate[required]" maxlength="40" value=1 readOnly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
									</tr>
								 	<tr>
										<td  width="25%" align="right">Remarks </td>
										<td><input type="text" id="remarks" name="remarks"   maxlength="40" /></td>
										<td></td>
										<td></td>

									</tr>
									
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td width="75%"align="right">
											<input type="hidden" name="confirmQuantity" id="confirmQuantity">	
											<input type="hidden" name="patientId" id="patientId">
											<input type="hidden" name="episodeId" id="episodeId">
											<input type="hidden" name="serviceRenderId" id="serviceRenderId">
											<input type="submit" name="save" id="save" value="Save" onClick="set('save'); return validation();">
											<input type="hidden" name="status" id="status" value="Unscreened">
											<input type="hidden" name="dueAmount" id="dueAmount" value="">
											<input type="hidden" name="patType" id="patType" value="">
											<input type="hidden" name="charge" id="charge" value="">
											<input type="hidden" name="amount" id="amount" value="">
											<input type="hidden" name="pamount" id="pamount" value="">
											<input type="hidden" name="ptot" id="ptot" value="">
											<input type="hidden" name="dispatch" id="dispatch">
										</td>
									</tr>
							</table>
						</td>
					</tr>
				</table>
			</form>
        </div>		
	</body>