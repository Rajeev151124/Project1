<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.BloodBankIssueTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.BloodBankCrossMatchTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
HttpSession session1				=	request.getSession(false);
int port			=	request.getLocalPort();
String ipaddress	=	request.getServerName();
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
String genBy = "";
Long loginEmpId = 0l;
if(user.getEmpDetailsTbl()!=null){
	genBy =	util.getDoctorFullName(user.getEmpDetailsTbl());
	loginEmpId = user.getEmpDetailsTbl().getEmployeeId();
	
}%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.BloodBankIssueTbl" scope="page" />
<jsp:useBean id="epSerForm" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="bloodReactionForm" class="com.cgsl.neura.bean.BloodBankCrossMatchTbl" scope="page" />
<html>
<head>
	<script language="javaScript" type="text/javaScript" src="js/episodeajax.js"></script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
</head>
<style>
.ui-dialog .ui-dialog-titlebar-close span {
    display: block !important;
    margin: 1px !important;
}

</style>
<script>
	$(document).ready(function() {
$("#bloodReactionForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight); 
			document.getElementById('loginUserId').value = '<%=loginEmpId%>';
			document.getElementById('loginUserName').value = '<%=genBy%>';
	<%		String patientId 		=	"";
			String age1				=	"";
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat timeFormatter1 =	new SimpleDateFormat("HH:mm");
			String patFullName = "";
			if(request.getAttribute("issueBean") != null) {
				epForm 				=	(BloodBankIssueTbl) request.getAttribute("issueBean");	
				if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%			if(epForm.getPatientDetailsTbl()!=null){
						patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());
					}%>
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) {
						String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	%>
						document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%			}
					if(epForm.getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor()!= null) { 
						String admtngDocName = "";
						if(epForm.getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor()!=null ){
							admtngDocName = util.getDoctorFullName(epForm.getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor());
						}%>
						document.getElementById("admittingDoctor").innerHTML		=	'<%=admtngDocName%>';
		<%			}
					if(epForm.getEpisodeDetailsTbl()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getEpisodeDetailsTbl().getGeneratedTime())%>';
						document.getElementById("admDate").innerHTML				=	'<%=sdfv.format(epForm.getEpisodeDetailsTbl().getGeneratedTime())%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';					
		<%			if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroupLbl").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
		<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
			<%	
				if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl()!=null){
						doctorName = util.getDoctorFullName(epForm.getEmpDetailsTbl());
					}%>
					document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
					document.getElementById("reportedBy").value				=	'<%=doctorName%>';					
		<%		}if(epForm.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}
				if(epForm.getComponent()!=null){%>
					document.getElementById("issueItem").value			=	'<%=epForm.getComponent()%>';		
		<%		}
				if(epForm.getGeneratedDate()!=null){%>
					document.getElementById("issueDate").value			=	'<%=sdf2.format(epForm.getGeneratedDate())%>';		
		<%		}
				if(epForm.getBbComponentSplittingTbl().getDonationDetailsTbl().getPreDonorDetailsTbl()!=null){%>
					document.getElementById("unitNo").value			=	'<%=epForm.getBbComponentSplittingTbl().getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';		
		<%		}
				if(epForm.getBbComponentSplittingTbl()!=null && epForm.getBbComponentSplittingTbl().getComments()!=null && epForm.getBbComponentSplittingTbl().getComments()!="null"){%>
					document.getElementById("comments").value			=	'<%=epForm.getBbComponentSplittingTbl().getComments()%>';		
		<%		}else{%>
		            document.getElementById("comments").value='';
        <%      }
				if(epForm.getBbComponentSplittingTbl().getCompSplitId()!=null){%>
				document.getElementById("splitId").value			=	'<%=epForm.getBbComponentSplittingTbl().getCompSplitId()%>';		
		<%		}
				if(epForm.getBbComponentSplittingTbl().getDonationDetailsTbl().getMasterBloodGroupTbl()!=null){%>
					$("select[name='bloodGrpType'] option[value='<%=epForm.getBbComponentSplittingTbl().getDonationDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
					$("select[name='bloodGrpType'] option[value!='<%=epForm.getBbComponentSplittingTbl().getDonationDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("disabled", true);
	<%			}else{%>
					$("select[name='bloodGrpType'] option[value='']").attr("disabled", true);
	<%			}%>
				
		<%	}%>	
		var patientIdValue = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getPatientId() != null) ? epForm.getPatientDetailsTbl().getPatientId() : "" %>';
		var gender1 = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getMasterGenderTbl() != null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() != null) ? epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() : "" %>';

		
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById('pic').innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
					if(gender1=='Female'){
						photoCard.setAttribute("src", "images/femaleImage.jpeg");
					}else{
						photoCard.setAttribute("src", "images/maleImage.jpeg");
					}
				}
			}
		<%		if(request.getAttribute("status") != null) {
			String status1 	=	(String) request.getAttribute("status");   	%>
			$('<div></div>').appendTo('body').html('<div><h5><%=status1%></h5></div>').dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					Ok: function () {
						$(this).dialog("close");
						window.close();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					window.close();
				}
			});
<%		}%>	
	});
	function createThumbNailForPhoto(imag){
		imag = 'data:image/png;base64,'+imag;
		photoCard.setAttribute("src", imag);
	}
	function set(target) {
		document.bloodReactionForm.dispatch.value	=	target;	
	}
	function checkQuote(event) {
		if (event.keyCode == 13) { 
			event.preventDefault(); 
			return false; 
		}
	}
	function restrictInput(textarea) {
		    textarea.value = textarea.value.replace(/['\\]/g, '');
		  }
	function closeWindow(){
		window.close();
	}
</script>
<style>
.patientBanner {
        height: auto !important;
    background-color: #ffbfbb !important;
    padding: 5px !important;
    margin-top: -4px !important;
    width: 100% !important;
    margin-left: -3px;
}
.patientbannerRight {
    height: auto !important;
    background-color: #ffbfbb !important;
    padding: 5px !important;
    margin-top: -10px !important;
}
</style>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Blood Reaction</h3>    
		</div>
		<form name="bloodReactionForm"  id="bloodReactionForm" method="post" action="reactionDetailsAction.do" onkeydown="checkQuote(event)">
	<%	if(epForm!=null && epForm.getEpisodeDetailsTbl()!=null){
				if(epForm.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc")){%>
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="10%" align="left">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%" align="left">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%" align="left">Encounter ID</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td align="left">Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td align="left">Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td align="left">Blood Group</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Speciality</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td align="left">Consulting Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td align="left">Visit Date</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
											<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
											<td><label id="dischargeDate" value="" style="display:none"></label></td>
											<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
	<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%" align="left">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%" align="left">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%" align="left">Encounter ID</td>
										<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="30" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
									</tr>
									<tr>
										<td align="left">Age</td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td align="left">Gender </td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td align="left">Blood Group</td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
										<td align="left"></td>
									</tr>
									<tr>
										<td align="left">Speciality</td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td align="left">Consulting Doctor</td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td align="left">Visit Date</td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td align="left"></td>
									</tr>
									<tr>
										<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
										<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
										<td><label id="dischargeDate" value="" style="display:none"></label></td>
										<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
			<%}
	}%>
			<table width="100%" border="0" style="display:table">
				<tr align="center">
					<td colspan="4" align="left"><fieldset class="step"><legend>Blood Bag Details</legend></fieldset></td>
				</tr>
				<tr>
					<td align="right"><label>Unit Number</label>
						<input  type="text" id="unitNo" name="unitNo" class="input_field_medium" readOnly />
					</td>
					<td></td><td></td>
					<td align="left"><label>Issued Item</label>
						<input  type="text" id="issueItem" name="issueItem" class="input_field_medium" readOnly />
					</td>
				</tr>
				<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
				<tr>
					<td align="right"><label>Issued Date</label>
						<input  type="text" id="issueDate" name="unitNo" class="input_field_medium" readOnly />
					</td>
					<td></td><td></td>
					<td align="left"><label>Blood Group</label>
						<select name="bloodGrpType" id="bloodGrpType" class="input_field_mdropdown validate[required]">
							<option  value="">Select</option>
							<% try{
								Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								Integer id=0;
								String desc="";
								int bloodGroupId=0;
								 if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null) {
									bloodGroupId		=	epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId(); 
								}
								for(int i=0;i<listOfIds.size();i++){
									id = Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString();
									if(id==bloodGroupId){ %>
									<option selected="true" value="<%=id%>" > <%=desc%></option>
								<%  	}	else {  %>
									   <option value="<%=id%>" > <%=desc%></option>
								 <%     }	
								 } 
								 }catch(Exception ex){ex.printStackTrace();} %>
						</select>
					</td>
				</tr>
			</table>
			<table width="100%" border="0" style="display:table">
				<tr align="center">
					<td colspan="4" align="left"><fieldset class="step"><legend>Reaction Details</legend></fieldset></td>
				</tr>
				<tr width="100%">
					<td align="center">
						<table>
							<tr>
								<td align="right" > Reaction Type<span class="mandatory">*</span></td>
								<td>	<select name="reactionType" id="reactionType" class="input_field_mdropdown validate[required]">
									<option  value="">Select</option>
									<% 			try {
													Hashtable ht			=	util.getMasterReactionType();
													ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
													int id					=	0; 
													String desc				=	"";
													int distId=0;
													if(epForm.getBbComponentSplittingTbl().getMasterReactionTypeTbl()!= null) {
														distId				=	Integer.parseInt(epForm.getBbComponentSplittingTbl().getMasterReactionTypeTbl().getReactionId().toString());
													}
													for(int i=0;i<listOfIds.size();i++) {
														id 					= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 				= 	ht.get(id).toString();	
													if(id==distId){ %>
												 		<option selected="true" value="<%=id%>"> <%=desc%></option>
												  <% }else {  %>
													  <option value="<%=id%>"> <%=desc%></option>
												  <%    }											
											} }catch(Exception ex){ex.printStackTrace();}%>
								</td>
								<td></td>
								<td></td>
							</tr>
							<tr></tr><tr>
							<tr>
								<td align="right" > Comments<span class="mandatory">*</span></td>
								<td><textarea id="comments" name="comments" rows="3" cols="15" class="input_field_mdropdown validate[required]" maxlength="500" oninput="restrictInput(this)" ></textarea></td>
								<td></td>
								<td></td>
							</tr>
							<tr></tr><tr>
							<tr>
								<td align="right" > Reported By<span class="mandatory">*</span></td>
								<td>
									<input  type="text" id="reportedBy" name="reportedBy" class="input_field_medium" readOnly />
								</td>
							</tr>
							<tr>
								<td>
									<th class="tblFooters" align="right" colspan="2"> 
			<%						if(request.getAttribute("buttonText")!=null) {	
											if(request.getAttribute("buttonText").equals("close")) {   	%>
												<input type="button"  name="close" id="close" value="Close" onclick="closeWindow()" />
			<%								}
										}else {	  %>
											<input type="submit" name="save" id="save" value="Save" onClick="set('saveReaction');"/>
			<%	 						}  	%>										
									</th>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<input type="hidden" id="splitId" name="splitId" />
			<input type="hidden" id="episodeId" name="episodeId" />
			<input type="hidden" id="serviceRenderedId" name="serviceRenderedId"/> 
			<input type="hidden" id="bloodGroup" name="bloodGroup" />
			<input type="hidden" id="episodeType" name="episodeType"/>
			<input type="hidden" id="loginUserId" name="loginUserId" />
			<input type="hidden" id="loginUserName" name="loginUserName"/>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>	
	</div>
</div>
</body>