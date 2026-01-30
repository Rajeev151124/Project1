<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.google.zxing.common.BitMatrix" %>
<%@ page import="com.google.zxing.oned.Code128Writer" %>
<%@ page import="com.google.zxing.BarcodeFormat" %>
<%@ page import="java.io.ByteArrayOutputStream"%>
<%@ page import="javax.imageio.ImageIO"%>
<%@ page import	=	"java.util.Date" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Arrays"%>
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
			      <%   
			    	 String patientId		=	request.getParameter("patientId");
					 String patientName		=	request.getParameter("patientName");
					 String drugName		=	request.getParameter("drugName");
					 String batchNo		    =	request.getParameter("batchNo");
					 String expiryDate		=	request.getParameter("expiryDate");
					 String stock		    =	request.getParameter("stock");
					
				  %>
				   window.print();	
			}
	
		</script>
	</head>
	<body>
	<div class="main">
		<div class="inleft">
			<div id="printdiv" style="font-size: 12px;">
				<p>PatientId:<%=patientId%></p>
				<p>PatientName:<%=patientName%></p>
				<p>Drug Name:<%=drugName%></p>
				<p>Batch No:<%=batchNo%></p>
				<p>Expiry Date:<%=expiryDate%></p>
				<p>Issued Qty:<%=stock%></p>	
			</div>
        </div>
        </div>
	</body>
</html>
