<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<html>
	<head>
		<style>
			@page 	{ 
				margin: 4mm 5mm 1mm 5mm;  
			}
			body{
				//margin:0;
				//padding:0;
				font-family: arial;
				width:650px;
				height:250px;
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
			td{
				font-size:19px;
				font-weight:bold;
			}
			.main{
				//width:325px;
				width:650px;
				height:250px;
				/* background:url(images/high_risk_drug.jpg) no-repeat; */
				display:inline-block;
				border: 1px solid;
			}
			.mainHR{
				//width:325px;
				width:650px;
				height:250px;
				background:url(images/high_risk_drug.jpg) no-repeat;
				display:inline-block;
				border: 1px solid;
			}
			
			.left{
				width:55%;
				height:250px;
				margin:0 auto;
				float:left;
			}
			.inleft{
				position:relative;
				left: 6px;
				top: 10px;
				font-weight:600;
			}
			.right{
				width:45%;
				height:250px;
				margin:0 auto;
				float:right;
			}
			.inright{
				position:relative;
				left:0px;
				//top:16px;
				top:10px;
				font-size:19px;
			}
			
			#image {
				/* the image you want to 'watermark' */
				height: 200px; /* or whatever, equal to the image you want 'watermarked' */
				width: 200px; /* as above */
				background-image: url(path/to/image/to/be/watermarked.png);
				background-position: 0 0;
				background-repeat: no-repeat;
				position: relative;
			}

			div.main {page-break-after: always}
			div.mainHR {page-break-after: always}
			
		</style>
		
		<script>
		
			window.onload = function() {
	<%			
				SimpleDateFormat  sdf  	=   new SimpleDateFormat("dd/MM/yyyy");	
				String stockIssueId		=	request.getParameter("stockIssueId");%>
				window.print();
			}
			
		</script>
	</head>
	<body>
	<%	String name				=	"";
		String chId				=	"";
		String brandName		=	"";
		String genericName		=	"";
		String expDate			=	"";
		String batchNo			=	"";
		String dosage			=	"";
		String route			=	"";
		String highlyRisk		=	"";
		ArrayList<PharmacyStockIssueItemTbl> itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
		if(itemPrintList != null && itemPrintList.size()>0) {
			for(PharmacyStockIssueItemTbl bean:itemPrintList){
				chId="";brandName="";genericName="";expDate="";batchNo="";dosage="";route="";highlyRisk="";
				if(bean.getPharStockIssueHeaderTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl() != null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && !bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc().equals("")) {
					name		=	bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(bean.getPharStockIssueHeaderTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName() != null && !bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName().equals("")) {
					name		=	name+" "+bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName();
				} 
				if(bean.getPharStockIssueHeaderTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName() != null && !bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName().equals("")) {
					name		=	name+" "+bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName();
				} 
				if(bean.getPharStockIssueHeaderTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null && bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId()!=null) {
					chId			=	bean.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
				}
				if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null ) {
					brandName		=	bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				}
				if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!=null) {
					genericName		=	bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc();
				} 
				if(bean.getExpDate() != null) {
					expDate			=	sdf.format(bean.getExpDate());
				} 
				if(bean.getBatchNo() != null) {
					batchNo			=	bean.getBatchNo();
				} 
				if(bean.getEpisodeServiceRenderedTbl() != null && bean.getEpisodeServiceRenderedTbl().getDosage() != null) {
					dosage			=	bean.getEpisodeServiceRenderedTbl().getDosage();
				}
				if(bean.getMsMatServiceHeaderSpTbl() != null) {
					route			=	util.getIDFromDesc("msMatServiceHeaderSpTbl.materialServiceSpId","masterRouteTbl.routeShortDesc","MatRouteAssgnTbl",bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				}
				if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null ) {
					highlyRisk		=	"HR";
				}
				if(highlyRisk.equals("HR")){	%>
					<div class="mainHR" >
						<div class="left">
							<div class="inleft">
								<table width="100%" border="0">
									<tr>
										<td width="34%" height="50" align="left" valign="middle">Pat Name</td>
										<td width="4" align="left" valign="middle">:</td>
										<td width="68%" height="50" align="left" valign="middle"><%=name%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Brand Name</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=brandName%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Expiry Date</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=expDate%></td>
									</tr>
									<tr>
										<td valign="middle" height="50" align="left">Dosage</td>
										<td valign="middle" align="left">:</td>
										<td height="50" align="left" valign="middle"><%=dosage%></td>
									</tr>
								</table>
							</div>
						</div>
						<div class="right">
							<div class="inright">
								<table width="100%" border="0">
									<tr>
										<td width="50%" height="50" align="left" valign="middle">Patient ID</td>
										<td width="4" align="left" valign="middle">:</td>
										<td width="72%" height="50" align="left" valign="middle"><%=chId%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Generic</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=genericName%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Batch No</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=batchNo%></td>
									</tr>
									  
									<tr>
										<td valign="middle" height="50" align="left">Route</td>
										<td valign="middle" align="left">:</td>
										<td height="50" align="left" valign="middle"><%=route%></td>
									</tr>
								</table>
							</div>
						</div>
					</div>
			<%	}else{%>
					<div class="main" >
						<div class="left">
							<div class="inleft">
								<table width="100%" border="0">
									<tr>
										<td width="34%" height="50" align="left" valign="middle">Name</td>
										<td width="4" align="left" valign="middle">:</td>
										<td width="68%" height="50" align="left" valign="middle"><%=name%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Brand Name</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=brandName%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Expiry Date</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=expDate%></td>
									</tr>
									<tr>
										<td valign="middle" height="50" align="left">Dosage</td>
										<td valign="middle" align="left">:</td>
										<td height="50" align="left" valign="middle"><%=dosage%></td>
									</tr>
								</table>
							</div>
						</div>
						<div class="right">
							<div class="inright">
								<table width="100%" border="0">
									<tr>
										<td width="50%" height="50" align="left" valign="middle">Patient ID</td>
										<td width="4" align="left" valign="middle">:</td>
										<td width="72%" height="50" align="left" valign="middle"><%=chId%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Generic</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=genericName%></td>
									</tr>
									<tr>
										<td height="50" align="left" valign="middle">Batch No</td>
										<td align="left" valign="middle">:</td>
										<td height="50" align="left" valign="middle"><%=batchNo%></td>
									</tr>
									  
									<tr>
										<td valign="middle" height="50" align="left">Route</td>
										<td valign="middle" align="left">:</td>
										<td height="50" align="left" valign="middle"><%=route%></td>
									</tr>
								</table>
							</div>
						</div>
					</div>
			<%	}%>	
		<%	}
		}	%>
		
	</body>
</html>