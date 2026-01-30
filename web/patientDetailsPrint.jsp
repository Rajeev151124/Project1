<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterPatientSourceTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

<%Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();	
int port			=	request.getLocalPort();



%>
<html>
	<head>
		<style>
		
			#photo{
				width:125px;
				height:140px;
				position:relative;
			}

			img{
				position:relative;
			}
			body{
				margin:0;
				padding:0;
				font-family: arial;
				/*text-transform: uppercase;*/	
				
				}
		@font-face {
				font-family: 'TrajanPro-Regular';
				src: url('fonts/TrajanPro-Regular.eot?') format('eot'), 
				 url('fonts/TrajanPro-Regular.otf')  format('opentype'),
				 url('fonts/TrajanPro-Regular.woff') format('woff'), 
				 url('fonts/TrajanPro-Regular.ttf')  format('truetype'),
				 url('fonts/TrajanPro-Regular.svg#TrajanPro-Regular') format('svg');
		}
				td{font-size:10px;}
				.main{
				width:325px;
				height:205px;
				display:inline-block;
				}
				.left{
				width:60%;
				height:205px;
				margin:0 auto;
				float:left;
				}
				.inleft{
				position:relative;
				left: 6px;
				// top: 67px;
				font-weight:600;
				}
				.right{
				width:36%;
				height:205px;
				margin:0 auto;
				float:right;
				}
				.inright {
    position: relative;
    right: -18px;
    top: 145px;
    font-size: 10px;
}
				.photo{
				 border: 1px solid #999;
			     height: 100px;
			     margin-left: 0;
			     width: 89px;
				}		
				.insideTab tr:nth-child(2) td{
					min-height:105px !important;
				}		
				
			</style>
		
		<script>
		
			window.onload = function() {
	<%			//InetAddress ownIP		=	InetAddress.getLocalHost();
				String episodeId	= "";
				//String ipaddress		=	request.getServerName();//ownIP.getHostAddress();
				//int port				=	request.getLocalPort();
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				
				//SimpleDateFormat  sdf  	=   new SimpleDateFormat("dd-MM-yyyy");	
				//SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				String patientId		=	request.getParameter("patientId");
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId		=	request.getParameter("episodeId");
				}
				String doctorName		=   "";
				String fullName			=   "";
				String firstName		=	"";
				String lastName			=	"";
				String gender			=	"";
				String dob				=	"";
				String age				=	"";
				String bGroup			=	"";
				String EmgMobileNo		=	"";
				String Patientsource		=	"";
				String des				=	"";
				String primaryMobileNo	=	"";
				String generatedDate      = "";
				String cardValidUpto		=	null;
				byte[] qrImage;
				byte[] barImage;
				byte[] patIdCardImage;
				EpisodeDetailsTbl episodeForm = null;
				if(episodeId!=null && !episodeId.equals("")){
					episodeForm = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0);
				}else{
					bean					=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0);
				}
				if(episodeForm != null) {
					bean = episodeForm.getPatientDetailsTbl();
					if(bean.getMasterTitleTbl() != null && bean.getMasterTitleTbl().getTitleDesc()!=null && !bean.getMasterTitleTbl().getTitleDesc().equals("")) {
						fullName		=	bean.getMasterTitleTbl().getTitleDesc();
					}
					if(bean.getFirstName() != null && !bean.getFirstName().equals("")) {
						fullName		=	fullName+" "+bean.getFirstName();
					}
					if(bean.getMiddleName() != null && !bean.getMiddleName().equals("")) {
						fullName		=	fullName+" "+bean.getMiddleName();
					}
					if(bean.getLastName() != null && !bean.getLastName().equals("")) {
						fullName		=	fullName+" "+bean.getLastName();
					} if(bean.getMasterGenderTbl() != null) {
						gender			=	bean.getMasterGenderTbl().getGenderDesc();
					} if(bean.getDob() != null) {
						age				=	util.convertDatetoAge(sdf.format(bean.getDob()));
					} if(bean.getMasterBloodGroupTbl() != null) {
						bGroup			=	bean.getMasterBloodGroupTbl().getBloodGroupDesc();
					} if(bean.getEmergencyNo() != null) {
						EmgMobileNo			=	bean.getEmergencyNo();
					}if(bean.getMasterPatientSourceTbl() != null) {
						Patientsource			=	bean.getMasterPatientSourceTbl().getPatientSourceDesc();
					} if(bean.getMobile() != null) {
						primaryMobileNo		=	bean.getMobile();
					} if(bean.getPatientImagePath() != null && !bean.getPatientImagePath().equals("")) {	%>
						
		<%			} if(bean.getMasterTitleTbl() != null) {
						des		=	bean.getMasterTitleTbl().getTitleDesc();;
					} if(bean.getQrcode() != null) {	
						qrImage=Base64.encodeBase64(bean.getQrcode());%>
						createThumbNailForQrCode('<%=new String(qrImage)%>')
		<%			} if(bean.getBarcode() != null) {	
						barImage=Base64.encodeBase64(bean.getBarcode());%>
						createThumbNailForBarCode('<%=new String(barImage)%>')
		<%			} if(bean.getPhotoIdCard() != null) {	
						patIdCardImage=Base64.encodeBase64(bean.getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			} else{%>
						//document["photoCard"].src = "images/no_photo.jpg";
		<%			}if(episodeForm.getEmpDetailsTbl()!=null){
						doctorName	=	util.getDoctorFullName(episodeForm.getEmpDetailsTbl());
					}if(bean.getCardValidUpto() != null){
						cardValidUpto = new SimpleDateFormat("dd-MM-yyyy").format(bean.getCardValidUpto());
					}
				}else if(bean != null){
					if(bean.getMasterTitleTbl() != null && bean.getMasterTitleTbl().getTitleDesc()!=null && !bean.getMasterTitleTbl().getTitleDesc().equals("")) {
						fullName		=	bean.getMasterTitleTbl().getTitleDesc();
					}
					if(bean.getFirstName() != null && !bean.getFirstName().equals("")) {
						fullName		=	fullName+" "+bean.getFirstName();
					}
					if(bean.getMiddleName() != null && !bean.getMiddleName().equals("")) {
						fullName		=	fullName+" "+bean.getMiddleName();
					}
					if(bean.getLastName() != null && !bean.getLastName().equals("")) {
						fullName		=	fullName+" "+bean.getLastName();
					} if(bean.getMasterGenderTbl() != null) {
						gender			=	bean.getMasterGenderTbl().getGenderDesc();
					} if(bean.getDob() != null) {
						age				=	util.convertDatetoAgeForIDCard(sdf.format(bean.getDob()));
					} if(bean.getMasterBloodGroupTbl() != null) {
						bGroup			=	bean.getMasterBloodGroupTbl().getBloodGroupDesc();
					} if(bean.getEmergencyNo() != null) {
						EmgMobileNo			=	bean.getEmergencyNo();
					} if(bean.getMobile() != null) {
						primaryMobileNo		=	bean.getMobile();
					}if(bean.getMasterPatientSourceTbl() != null) {
						Patientsource			=	bean.getMasterPatientSourceTbl().getPatientSourceDesc();
					} if(bean.getCardValidUpto() != null){
						cardValidUpto = new SimpleDateFormat("dd-MM-yyyy").format(bean.getCardValidUpto());
					}if(bean.getPatientImagePath() != null && !bean.getPatientImagePath().equals("")) {	%>
						
		<%			} if(bean.getMasterTitleTbl() != null) {
						des		=	bean.getMasterTitleTbl().getTitleDesc();;
					} if(bean.getQrcode() != null) {	
						qrImage=Base64.encodeBase64(bean.getQrcode());%>
						createThumbNailForQrCode('<%=new String(qrImage)%>')
		<%			} if(bean.getBarcode() != null) {	
						barImage=Base64.encodeBase64(bean.getBarcode());%>
						createThumbNailForBarCode('<%=new String(barImage)%>')
		<%			}if(bean.getGeneratedDate() != null) {
						generatedDate			=	sdf1.format(bean.getGeneratedDate());
					} 
				} %>
setTimeout(function () {
                 window.print();
                   }, 750)
				
			}
			
			 var patientIdForFetchImage= '<%=bean.getPatientId()%>';
			   //alert()
			    var request1 = new XMLHttpRequest();
			    request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdForFetchImage+'.jpg', true);
			    request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{
					    document.getElementById('photoCard').style.display='block';
						//document.getElementById("photoCard").innerHTML                ='<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdForFetchImage+'.jpg" alt="Photo" height="80" width="80">';
						document.getElementById("photoCard").innerHTML = 
									'<div style="text-align: center;">' +
										'<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/' + patientIdForFetchImage + '.jpg" alt="Photo" height="80" width="80"><br>' +
										'<span style="display: block; font-weight: bold; margin-top: 5px;"><%=bean.getPatientId()%></span>' +
									'</div>';

				 } else {
					 <%if(gender.equalsIgnoreCase("Female")){%>
						//document.getElementById("photoCard").innerHTML = '<img src="images/femaleImage.jpeg">';
						document.getElementById("photoCard").innerHTML = 
									'<div style="text-align: center;">' +
										'<img src="images/femaleImage.jpeg" height="80" width="80"><br>' +
										'<span style="display: block; font-weight: bold; margin-top: 5px;"><%=bean.getPatientId()%></span>' +
									'</div>';
					 <%}else{%>
						//document.getElementById("photoCard").innerHTML = '<img src="images/maleImage.jpeg">';
						document.getElementById("photoCard").innerHTML = 
								'<div style="text-align: center;">' +
									'<img src="images/maleImage.jpeg" height="80" width="80"><br>' +
									'<span style="display: block; font-weight: bold; margin-top: 5px;"><%=bean.getPatientId()%></span>' +
								'</div>';
					 <%}%>
				}
			  }
			   var request11 = new XMLHttpRequest();
			    request11.open("GET", 'https://<%=ipaddress%>:<%=port%>/QRcode/'+patientIdForFetchImage+'', true);
			    request11.send();
			    request11.onload = function() {
				var status = request11.status;
				var bCodeContainer = document.getElementById("bCode");

				if (status == 200) {
					// Barcode exists
					bCodeContainer.style.display = "table-cell";
					bCodeContainer.innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/QRcode/' + patientIdForFetchImage + '" alt="Barcode"  style="margin-left: -60px;">';
					//bCodeContainer.innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/QRcode/' + patientIdForFetchImage + '" alt="Barcode"   style="display: block; margin: 0 auto; image-rendering: pixelated;">';
				
				} else {
					// Barcode does not exist
					bCodeContainer.style.display = "none";
					bCodeContainer.innerHTML = ""; // Optional: ensure it's fully cleared
				}
			}

				function createThumbNailForQrCode(imag){
				//imag = 'data:image/png;base64,'+imag;
				//qrCode.setAttribute("src", imag);
			}
			/* function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			} */
			
		</script>
	</head>
	<body>
		<div class="main">
			<div class="left">
				<div align="left">
					<img  src="images/Print_logos/idLogo.png" style="width:400px;height:auto;" />
				</div>
				<div class="inleft">
					<table width="100%" border="0">
						<tr>
							<td width="38%" height="18" align="left" valign="middle"><b> Name</b></td>
							<td width="2" align="left" valign="middle">:</td>
							<td width="60%" height="18" align="left" valign="middle" colspan="2"><%=fullName%></td>
						</tr>
						<tr style="display:none" >
							<td height="18" align="left" valign="middle"><b>Doctor Name</b></td>
							<td align="left" valign="middle">:</td>
							<td height="18" align="left" valign="middle" colspan="2"><%=doctorName%></td>
						</tr>
						<tr>
							<td height="18" align="left" valign="middle"><b>Gender</b></td>
							<td align="left" valign="middle">:</td>
							<td height="18" align="left" valign="middle" colspan="2"><%=gender%></td>
						</tr>
						<tr>
							<td height="18" align="left" valign="middle"><b>Age</b></td>
							<td align="left" valign="middle">:</td>
							<td height="18" align="left" valign="middle" colspan="2" width="250"><%=age%></td>
						</tr>
						<tr>
							<td valign="middle" height="15" align="left"><b>Primary-No</b></td>
							<td valign="middle" align="left">:</td>
							<td width="132" valign="middle" height="18" colspan="2" align="left"><%=primaryMobileNo%></td>
							
						</tr>
						<tr>
							<td valign="middle" height="18" align="left"><b>Regn Date</b></td>
							<td valign="middle" align="left">:</td>
							<td width="132" valign="middle" height="18" colspan="2" align="left"><%=generatedDate%></td>
						</tr>
						<%-- <tr>
							<td valign="middle" height="18" align="left"><b>Emergency-No</b></td>
							<td valign="middle" align="left">:</td>
							<td width="132" valign="middle" height="18" colspan="2" align="left"><%=EmgMobileNo%></td>
						</tr>
						<tr>
							<td valign="middle" height="18" align="left"><b>Patient source</b></td>
							<td valign="middle" align="left">:</td>
							<td width="132" valign="middle" height="18" colspan="2" align="left"><%=Patientsource%></td>
						</tr> --%>
					  	<tr  height="28">
							<!--<td align="left" valign="bottom" colspan="2"><img height="30" width="30" src="https://api.qrserver.com/v1/create-qr-code/?size=35x35&data=<%=bean.getPatientId()%>&color=00827b" /></td>
							<td align="left" valign="bottom" colspan="2"><img  id="qrCode" height="28" width="30" /></td>-->
							
							<td align="left" id="bCode" valign="bottom" colspan="4"><img height="25" width="140"/> </td> 
						</tr>
					</table>
				</div>
			</div>
			<table style="text-align: left;font-weight: bold; position:relative; top:60px;" class="insideTab">
					 <tr>
					 <td align="center" >Patient Card</td>
					 </tr>
					 <tr>
					 <td width="10%" colspan="4" align="left" id="photoCard"></td>
					 
					 </tr>
					<!-- <tr>
					 <td  align="left"><b><%=bean.getPatientId()%></b></td>
					 </tr> -->
					 </table> 
			<%-- <div class="right"><div class="inright">
				<div align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Patient Card</div>
				<div id="photoCard" align="center">
				<img id="photoCard" width="104" height="127">
				</div>
				<div><td valign="middle" align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=bean.getPatientId()%></td></div></br></br></br>
				<div style="display:none"><td align="right" valign="bottom"  id="valid_to" >Valid till : <%=cardValidUpto%></td></div>
				</div>
			</div> --%>
		</div>
	</body>
</html>