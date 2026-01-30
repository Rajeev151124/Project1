<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.DecontaminationZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import	=	"java.util.Date" %>
<jsp:useBean id="decontaminationForm" class="com.cgsl.neura.bean.DecontaminationZoneTbl" scope="page" />
<jsp:useBean id="inspectionForm" class="com.cgsl.neura.bean.InspectionAssemblyZoneTbl" scope="page" />



<%Utility util = Utility.getInstance();%>
<html>
	<head>
		<style>	
		#contentn {
					margin: 0 auto;
					position: fixed;
					width:380px;
					height:40px;
		}
		#wrapper {
					border: 2px solid #FFFFFF;
					border-radius: 10px 10px 10px 10px;
					box-shadow: 0 0 3px #AAAAAA;
		}
                
		h1,h2,h3,h4,h5{
					padding: 0px;
					margin: 0px;
		}
		#fonts{
			font-size: 14px;
		}	
				

	</style>
	<script>
	
			window.onload = function() {
				//InetAddress ownIP		=	InetAddress.getLocalHost();
				//String ipaddress		=	request.getServerName();//ownIP.getHostAddress();
				//int port				=	request.getLocalPort();
		<%		SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd-MMM-yyyy HH:mm"); 
				String setName			=	"";
				String setCode			=	"";
				String batchNo			=	"";
				Date date				=	new Date();
				String expiryDate		=	"";
				String qtyIndicator		=	"";
				String packagingType	=	"";
				byte[] barImage			=	null;
				String inspectionId		=	request.getParameter("inspectionId");
				
				inspectionForm					=	(InspectionAssemblyZoneTbl)util.getObject("InspectionAssemblyZoneTbl","inspId",inspectionId,0,0);
				if(inspectionForm!=null){
					if(inspectionForm.getCssdSendSetDetailsTbl()!=null && inspectionForm.getCssdSendSetDetailsTbl().getMasterSetTbl()!=null){
						if(inspectionForm.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc()!=null && !inspectionForm.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc().toString().equals("")){
							setName		=	inspectionForm.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc().toString();
							setCode				=inspectionForm.getMasterSetTbl().getSetCode().toString();
						}
					}
					if(inspectionForm.getBatchNo()!=null && !inspectionForm.getBatchNo().toString().equals("")){
						batchNo			=	inspectionForm.getBatchNo().toString();
					}	
					if(inspectionForm.getExpiryDate()!=null && !inspectionForm.getExpiryDate().equals("")){
						expiryDate			=sdf.format(inspectionForm.getExpiryDate());
					}
					if(inspectionForm.getMasterIndicatorsTbl()!=null){
						if(inspectionForm.getMasterIndicatorsTbl().getIndicatorDesc()!=null && !inspectionForm.getMasterIndicatorsTbl().getIndicatorDesc().toString().equals("")){
							qtyIndicator		=inspectionForm.getMasterIndicatorsTbl().getIndicatorDesc().toString();
						}
					}
					if(inspectionForm.getMasterPackagingTbl()!=null){
						if(inspectionForm.getMasterPackagingTbl().getPackDesc()!=null && !inspectionForm.getMasterPackagingTbl().getPackDesc().toString().equals("")){
							packagingType		=inspectionForm.getMasterPackagingTbl().getPackDesc().toString();
						}
					}
					if(inspectionForm.getMasterSetTbl()!=null && inspectionForm.getMasterSetTbl().getSetCode() !=null ){
						barImage			=util.getInspectionBarCode(inspectionForm.getMasterSetTbl().getSetCode());
					}
					if(barImage != null) {	
						barImage=Base64.encodeBase64(barImage);%>
						createThumbNailForBarCode('<%=new String(barImage)%>')
		   <%       }
					
				}%>
				window.print();
				
				
		
			}	
			function createThumbNailForBarCode(imag){
				//alert("Bar code");
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
	</script>
<body>
<div id="contentn">            
			<div id="wrapper">
					<TABLE >
						<TBODY>
							<TR><TD><h5>Set Name	:<%=setName %></h5></TD>
							<TR><TD><h5>Set Code	:<%=setCode%></h5></TD></TR>
							<TR><TD><h4>Batch No	:<%=batchNo%></h4></TD></TR>
							<TR><TD><h5>Expiry Date	:<%=expiryDate%>	</h5></TD></TR>							
							<TR><TD><b>Qty Indicator:<%=qtyIndicator%></b></TD></TR>											
							<TR><TD><h4>Packaging Type:<%=packagingType%></h4></TD></TR>
							<TR>
							<td "align="right" valign="bottom" ><img id="bCode" height="28" width="210"/> </td><TR>

                          
						</TBODY>
					</TABLE>
				   <br/>
			</div>
		</div>	
		<br />
	</body>
</html>



</body>
</html>