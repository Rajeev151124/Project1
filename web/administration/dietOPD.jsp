<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.net.InetAddress"%> 
<%@page import="com.cgsl.neura.bean.DieticianWorklistOpdTbl"%>
<%@page import="com.cgsl.neura.bean.MasterDietConfTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.JCOUtility"%>
<% Utility util = Utility.getInstance(); %>
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.DieticianWorklistOpdTbl" scope="page" />
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/validations.js"></script>  
		
		
		<script>
		
		function set(target){
			document.insertForm.dispatch.value=target;
		}
	  
		function loadValues(){
			/*-------------------------For Patient Dashborad-----------------------*/
		<%	String patientId 		=	"";
			//InetAddress ownIP		=	InetAddress.getLocalHost();
			//String ipaddress		=	ownIP.getHostAddress();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
			if(request.getAttribute("formBean") != null) {
				epForm 				=	(DieticianWorklistOpdTbl) request.getAttribute("formBean");%>
				document.getElementById("dietitianOPDId").value	=	"<%=epForm.getDieticianWorklistOpdId()%>";
		<%		if(epForm.getMasterDepartmentTbl()!=null){	%>
					document.getElementById("hdept").value			=	"<%=epForm.getMasterDepartmentTbl().getDeptId()%>";
		<%		}	%>
				document.getElementById("hdiagnosis").value		=	"<%=epForm.getDiagnosis()%>";
		<%		if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patientId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("hpatientId").value		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patName").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getFirstName()%>'+" "+'<%=epForm.getPatientDetailsTbl().getLastName()%>';
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) { %>
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf1.format(epForm.getPatientDetailsTbl().getDob()))%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById("hvisit").value					=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%	if(epForm.getEmpDetailsTbl()!=null){		%>
					document.getElementById("doctor").innerHTML			=	'<%=epForm.getEmpDetailsTbl().getFirstName()+" "+epForm.getEmpDetailsTbl().getLastName()%>';
					document.getElementById("hdoctor").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
			<%	}
				if(epForm.getComments()!=null){		%>
					document.getElementById("comments").innerHTML		=	'<%=epForm.getComments()%>';
			<%	}
				
			} %>
			
		}
		
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		
		$(document).ready(function() {
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Diet Reference', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	}	%>	
			loadValues();
		});
		
		</script>
	</head>
	<body>	   
	   <div id="content">            
            <div id="wrapper">
				<form name="insertForm" id="insertForm" action="dietitianWorkListAction.do" method="post">
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="3" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Visit ID</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>Consulting Doctor</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<div style="" id="titletxt">
					   <h3>Diet Prescription</h3>    
					</div> 
					<table width="100%">								
						<tr>
							<td align="right" width="50%">Comments<span class="mandatory">*</span></td>
							<td align="left" width="50%">
								<textarea name="comments" id="comments"  class="input_field_medium" style="overflow:auto" maxlength="1000" rows="4" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width ="100%">
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
									<!--	<input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="submit" id="update" name="update" value="Update" onclick="removeAssignValidations();set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveDietOPD');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietitianOPDId" name="dietitianOPDId" />
								<input type="hidden" id="hpatientId" name="hpatientId" />
								<input type="hidden" id="hvisit" name="hvisit" />
								<input type="hidden" id="hdoctor" name="hdoctor" />
								<input type="hidden" id="hdept" name="hdept" />
								<input type="hidden" id="hdiagnosis" name="hdiagnosis" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>