<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.google.zxing.common.BitMatrix" %>
<%@ page import="com.google.zxing.oned.Code128Writer" %>
<%@ page import="com.google.zxing.BarcodeFormat" %>
<%@ page import="java.io.ByteArrayOutputStream"%>
<%@ page import="javax.imageio.ImageIO"%>
<%@ page import="com.google.zxing.client.j2se.MatrixToImageWriter" %>
<%@ page import	=	"java.util.Date" %>
<%Utility util = Utility.getInstance();%>
<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss"); %>
<% SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat()); %>

<jsp:useBean id="episodeForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

<html>
	<head>
		<style>
			img{
                margin-left: -70px;
			}
			body{
				margin:0;
				padding:0;
				font-family: arial;
				text-transform: uppercase;
			}
			.main{
				width:188px;
				height:94px;
				background:url(images/pid_bg.png) no-repeat;
				display:inline-block;
			}
			.inleft{
				position:relative;
				font-weight:600;
			}
			p{
				padding: 0px;
                margin: 0px;
			}
			</style>
		
		<script>
		
			window.onload = function() {
				//InetAddress ownIP		=	InetAddress.getLocalHost();
				//String ipaddress		=	request.getServerName();//ownIP.getHostAddress();
				//int port				=	request.getLocalPort();
		<%		String pFullName	=	"";
				String gender        =  "";
				String age          = "";
				String pid          =  "" ;
				String container    =  "";
				String epsId		=	request.getParameter("episodeId");
				String containerName =  request.getParameter("containerName");
				Date pDate         =  new Date();
				EpisodeDetailsTbl esdTbl = null;
				esdTbl = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",epsId,0,0);
				if(esdTbl!=null){
					if(esdTbl.getPatientDetailsTbl()!=null && esdTbl.getPatientDetailsTbl().getFirstName()!=null && !esdTbl.getPatientDetailsTbl().getFirstName().equals("") ){
						pFullName   =   esdTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						pFullName	=	pFullName+". "+esdTbl.getPatientDetailsTbl().getFirstName();
						if(esdTbl.getPatientDetailsTbl().getMiddleName()!=null && !esdTbl.getPatientDetailsTbl().getMiddleName().equals("")){
							pFullName	=	pFullName+" "+esdTbl.getPatientDetailsTbl().getMiddleName();
						}
						if(esdTbl.getPatientDetailsTbl().getLastName()!=null && !esdTbl.getPatientDetailsTbl().getLastName().equals("")){
							pFullName	=	pFullName+" "+esdTbl.getPatientDetailsTbl().getLastName();
						}if(esdTbl.getPatientDetailsTbl().getPatientId()!=null&&!esdTbl.getPatientDetailsTbl().getPatientId().equals("")){
							pFullName = pFullName+"("+esdTbl.getPatientDetailsTbl().getPatientId()+")";
						}
					}if(esdTbl.getPatientDetailsTbl()!=null&&esdTbl.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf2.format(esdTbl.getPatientDetailsTbl().getDob()));
					}if(esdTbl.getPatientDetailsTbl()!=null && esdTbl.getPatientDetailsTbl().getMasterGenderTbl()!=null && esdTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !esdTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
					    gender  = esdTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						if(gender.equalsIgnoreCase("Male"))
							gender = "M";
						else 
							gender = "F";
					}
				}
					int age3=0;
					if(age.contains("Yrs")){
						String age2[]= age.split("Yrs");
						age3=Integer.parseInt(age2[0].trim());
					}else if(age.contains("Yr")){
						String age2[]= age.split("Yr");
						age3=Integer.parseInt(age2[0].trim());
					}
				String barCodeId			=	request.getParameter("barCodeId");
					//Barcode Generation...
					BitMatrix bitMatrix;
					bitMatrix = new Code128Writer().encode(barCodeId, BarcodeFormat.CODE_128, 260, 30, null);
					MatrixToImageWriter.toBufferedImage(bitMatrix);
					ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
					ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
					barCodeS.flush();
					byte[] barCodeInByte = barCodeS.toByteArray();
					barCodeS.close();
					//bar.setBarcode(barCodeInByte);
					//End of Barcode Generation...
				
				String orderId				=	request.getParameter("orderId");
				String episodeId			=	request.getParameter("episodeId");
				byte[] barImage;
				
				if(barCodeId != null) {	
						barImage=Base64.encodeBase64(barCodeInByte);%>
						createThumbNailForBarCode('<%=new String(barImage)%>')
		<%			 
				}	%>
				window.print();
				//window.close();
			}
			function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
		</script>
	</head>
	<body>
		<div class="main">
		<div class="inleft">
			<div id="printdiv" style="font-size: 8px;">
				<p><%=pFullName%></p>
				<p><%=age3%>Y/<%=gender%> <span style="margin-left: 5px;"></span></p>
				<p><img id="bCode" height="30" width="300"/></p>
				<p style="margin-left: 40px; font-size: 7px;"><%=barCodeId%></p>
				<%if(containerName!=null&&!containerName.equals("")){ %>
				<p>(<%=containerName%>)</p>
				<%}%>
			</div>
        </div>
        </div>
	</body>
</html>
