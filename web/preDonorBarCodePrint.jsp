<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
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

<jsp:useBean id="episodeForm" class="com.cgsl.neura.bean.PreDonorDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

<html>
	<head>
		<style>
			img{
                margin-left: -20px;
			}
			body{
				margin:0;
				padding:0;
				font-family: arial;
				text-transform: uppercase;
			}
			.main{
				width:192px;
				height:96px;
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
				String typeOfDonation = "";
				String preDnrId		=	request.getParameter("preDonorId");
				Date pDate         =  new Date();
				PreDonorDetailsTbl preDnrTbl = null;
				preDnrTbl = (PreDonorDetailsTbl)util.getObject("PreDonorDetailsTbl","preDonorId",preDnrId,0,0);
				if(preDnrTbl!=null){
					if(preDnrTbl.getDonorRegTbl()!=null && preDnrTbl.getDonorRegTbl().getFirstName()!=null && !preDnrTbl.getDonorRegTbl().getFirstName().equals("") ){
						pFullName   =   preDnrTbl.getDonorRegTbl().getMasterTitleTbl().getTitleDesc();
						pFullName	=	pFullName+". "+preDnrTbl.getDonorRegTbl().getFirstName();
						if(preDnrTbl.getDonorRegTbl().getMiddleName()!=null && !preDnrTbl.getDonorRegTbl().getMiddleName().equals("")){
							pFullName	=	pFullName+" "+preDnrTbl.getDonorRegTbl().getMiddleName();
						}
						if(preDnrTbl.getDonorRegTbl().getLastName()!=null && !preDnrTbl.getDonorRegTbl().getLastName().equals("")){
							pFullName	=	pFullName+" "+preDnrTbl.getDonorRegTbl().getLastName();
						}/* if(preDnrTbl.getDonorRegTbl().getDonorId()!=null&&!preDnrTbl.getDonorRegTbl().getDonorId().equals("")){
							pFullName = pFullName+"("+preDnrTbl.getDonorRegTbl().getDonorId()+")";
						} */
					}if(preDnrTbl.getDonorRegTbl()!=null&&preDnrTbl.getDonorRegTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf2.format(preDnrTbl.getDonorRegTbl().getDob()));
					}if(preDnrTbl.getDonorRegTbl()!=null && preDnrTbl.getDonorRegTbl().getMasterGenderTbl()!=null && preDnrTbl.getDonorRegTbl().getMasterGenderTbl().getGenderDesc()!=null && !preDnrTbl.getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equals("")){
					    gender  = preDnrTbl.getDonorRegTbl().getMasterGenderTbl().getGenderDesc();
						if(gender.equalsIgnoreCase("Male"))
							gender = "M";
						else 
							gender = "F";
					}if(preDnrTbl.getTypeOfBloodCollect()!=null && !preDnrTbl.getTypeOfBloodCollect().equals("")){
						typeOfDonation	=	preDnrTbl.getTypeOfBloodCollect();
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
				//String unitNo			=	request.getParameter("preDonorId");
				String bloodSeries			=	request.getParameter("preDonorId");
				String bloodType			=	request.getParameter("wholeblood");
				System.out.println("=======Venky======BloodType="+bloodType);
				System.out.println("=======Venky======BloodType="+bloodSeries);
					//Barcode Generation...
					BitMatrix bitMatrix;
					bitMatrix = new Code128Writer().encode(bloodSeries, BarcodeFormat.CODE_128, 300, 30, null);
					MatrixToImageWriter.toBufferedImage(bitMatrix);
					ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
					ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
					barCodeS.flush();
					byte[] barCodeInByte = barCodeS.toByteArray();
					barCodeS.close();
					//bar.setBarcode(barCodeInByte);
					//End of Barcode Generation...
				
				//String orderId				=	request.getParameter("orderId");
				//String episodeId			=	request.getParameter("episodeId");
				byte[] barImage;
				
				if(bloodSeries != null) {	
						barImage=Base64.encodeBase64(barCodeInByte);%>
						createThumbNailForBarCode('<%=new String(barImage)%>')
		<%			 
				}	%>
				window.print();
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
			<div id="printdiv" style="font-size: 11px;">
				<p><%=pFullName%></p>
				<p><%=age3%>Y/<%=gender%> <span style="margin-left: 5px;">DonationType : <%=typeOfDonation%></span></p>
			   <p><span style="margin-left: 5px;font-size: 12px">Blood Series : <%=bloodSeries%></span></p>
				<p><img id="bCode" height="30" width="220"/></p>
			</div>
        </div>
        </div>
	</body>
</html>
