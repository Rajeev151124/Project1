<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import	=	"java.util.Date" %>
<jsp:useBean id="episodeForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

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
				
				//SimpleDateFormat  sdf  	=   new SimpleDateFormat("dd-MM-yyyy");	
				//SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				String patientId		=	request.getParameter("patientId");
				String episodeId		=	request.getParameter("episodeId");
				String doctorName		=   "";
				String fullName			=   "";
				String firstName		=	"";
				String lastName			=	"";
				String gender			=	"";
				String dob				=	"";
				String age				=	"";
				String bGroup			=	"";
				String mobile			=	"";
				String phoneNo			=	"";
				String des				=	"";
				String address			=	"";
				String emergencyNo		=   "";
				int age3				=	0;
				char genders			=	' ';
				Date date				=new Date();
				byte[] barImage			=null	;
			
				episodeForm					=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0);

				if(episodeForm != null) {
					bean = episodeForm.getPatientDetailsTbl();
					if(bean.getRtNo() !=null ){
						System.out.println("***********Radiotheraphy No"+bean.getRtNo());
						barImage			=util.getRadiotheraphyBarCode(bean.getRtNo());
					}
					if(bean.getMasterTitleTbl() != null && bean.getMasterTitleTbl().getTitleDesc()!=null && !bean.getMasterTitleTbl().getTitleDesc().equals("")) {
						fullName		=	bean.getMasterTitleTbl().getTitleDesc();
					}
					if(bean.getFirstName() != null && !bean.getFirstName().equals("")) {
						fullName		=	fullName+" "+bean.getFirstName();
					} if(bean.getLastName() != null && !bean.getLastName().equals("")) {
						fullName		=	fullName+" "+bean.getLastName();
					} if(bean.getMasterGenderTbl() != null) {
						gender			=	bean.getMasterGenderTbl().getGenderDesc();
						genders=			gender.charAt(0);
					} if(bean.getDob() != null) {						
						age				=	util.convertDatetoAgeForIDCard(sdf.format(bean.getDob()));
						if(age.contains("Yrs")){
							String age2[]= age.split("Yrs");
							age3=Integer.parseInt(age2[0].trim());
							}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
							}
					}if(bean.getMasterBloodGroupTbl() != null) {
						bGroup			=	bean.getMasterBloodGroupTbl().getBloodGroupDesc();
					} if(bean.getEmergencyNo() != null) {
						emergencyNo			=	bean.getEmergencyNo();
					}if(bean.getCorrPhone() !=null){
						phoneNo			=bean.getCorrPhone();
					}if(bean.getMobile()!=null){
						mobile=bean.getMobile();
					}if(bean.getCorrHsno()!=null){
						address			=bean.getCorrHsno();
					}if(bean.getCorrStreet()!=null){
						address			=address+" "+bean.getCorrStreet();
					}if(bean.getCorrCity()!=null){
						address			=address+" "+bean.getCorrCity();
					}if(bean.getMasterStateTbl()!=null){
						address			=address+" "+bean.getMasterStateTbl().getStateDesc();
					}if(bean.getPatientImagePath() != null && !bean.getPatientImagePath().equals("")) {					
					} if(bean.getMasterTitleTbl() != null) {
						des		=	bean.getMasterTitleTbl().getTitleDesc();;
					} if(episodeForm.getEmpDetailsTbl()!=null){
						System.out.println("***************************EmpDetail Tbl");
   					     doctorName	=util.getDoctorFullName(episodeForm.getEmpDetailsTbl());
						System.out.println("**************************Doctor Name"+doctorName);
					}if(barImage != null) {	
						                barImage=Base64.encodeBase64(barImage);%>
						                createThumbNailForBarCode('<%=new String(barImage)%>')
		   <%                       }
				}	%>
				window.print();
			}
			
			
			function createThumbNailForBarCode(imag){
			//	alert("Bar code");
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
			
		</script>
	</head>
	<body>
		<div id="contentn">            
			<div id="wrapper">
					<TABLE >
						<TBODY>
							<TR><TD><h3>MR No:<%=bean.getPatientId()%></h3></TD>
							<td><td>
								<TD id="fonts"><%=age3%>Y/<%=genders%> <%=sdf2.format(date)%> </TD>
							</TR>
							<TR><TD><h3>RT NO:<%= (bean.getRtNo() != null && !bean.getRtNo().isEmpty()) ? bean.getRtNo() : "" %></h3></TD></TR>
							<TR><TD><h4>Name:<%=fullName%></h4></TD></TR>
							<TR><TD><h5>Address:<%=address%></h5></TD></TR>							
							<TR><TD><b>Phone :<%=phoneNo%>/<%=mobile%></b></TD></TR>											
							<TR><TD><h4><%=doctorName%></h4></TD></TR>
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


		
