	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.RadiologyDAO" %>
	<%@ page import	=	"com.cgsl.neura.bean.EpisodeDetailsTbl" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"java.util.Date" %>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Radiotheraphy Print Acknoledgement ::..</title>
				<!--<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
				<style>
					#contentn {
					margin: 0 auto;
					position: relative;
					width: 325px;
					height:210px;
                    }

					#wrapper {
						background-color: #FFF;
						background-image:url(./images/cgsl_logo_watermark.jpg); 
						background-repeat: no-repeat;
						background-position: center;
						border: 2px solid #FFFFFF;
						border-radius: 10px 10px 10px 10px;
						box-shadow: 0 0 3px #AAAAAA;
						overflow: hidden;
						width: 100%;
						height:100%;
					}
                    h1,h2,h3,h4,h5{
						padding: 0px;
                        margin: 0px;
					}			
			    </style>
				
				<script> 
					window.onload = function() {
			        <%  ArrayList list1		=	new ArrayList();
						String srenid		=	request.getParameter("srenid");
						RadiologyDAO dao    =   new  RadiologyDAO();
						String pid          =  "" ;
						String pFullName	=	"";
						String dFullName     =   "";
						String gender        =  "";
						String category      =  "";
						Date pDate         = new Date();
						Date pDob          = null;
						String service    = "";
						byte[] barImage = null;
						if(srenid!=null){
							list1			=	 dao.getPatientAckDetails(srenid);
						}
						HttpSession ss		=	request.getSession();
						ss.setAttribute("srenid",srenid);
							if(list1!=null && list1.size()>0 ){
								Iterator it1  = list1.iterator();
								EpisodeDetailsTbl radioVO= (EpisodeDetailsTbl)it1.next();
									if(radioVO.getEpisodeServiceRenderedTbl().getOrderId()!=null){
									    barImage=util.getRadBarcode(radioVO.getEpisodeServiceRenderedTbl().getOrderId());	
									}if(radioVO.getPatientDetailsTbl()!=null&&radioVO.getPatientDetailsTbl().getPatientId()!=null&&!radioVO.getPatientDetailsTbl().getPatientId().equals("")){
										pid = radioVO.getPatientDetailsTbl().getPatientId();
									}if(radioVO.getPatientDetailsTbl()!=null&&radioVO.getPatientDetailsTbl().getDob()!=null){
										pDob = radioVO.getPatientDetailsTbl().getDob();
									}if(radioVO!=null && radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getFirstName()!=null && !radioVO.getPatientDetailsTbl().getFirstName().equals("") ){
										    pFullName   =   radioVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
											pFullName	=	pFullName+". "+radioVO.getPatientDetailsTbl().getFirstName();
											if(radioVO.getPatientDetailsTbl().getMiddleName()!=null && !radioVO.getPatientDetailsTbl().getMiddleName().equals("")){
												pFullName	=	pFullName+" "+radioVO.getPatientDetailsTbl().getMiddleName();
											}
											if(radioVO.getPatientDetailsTbl().getLastName()!=null && !radioVO.getPatientDetailsTbl().getLastName().equals("")){
												pFullName	=	pFullName+" "+radioVO.getPatientDetailsTbl().getLastName();
											}
									}if(radioVO!=null && radioVO.getEpisodeDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
											dFullName	=	radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
											}
											if(radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
												dFullName	=	dFullName+" "+radioVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
											}
									}if(radioVO.getPatientDetailsTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
										gender  = radioVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}if(radioVO.getPatientDetailsTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null&&radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null&&!radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
										category =  radioVO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc();
									}if(radioVO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
										service = radioVO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
									}
									if(barImage != null) {	
						                barImage=Base64.encodeBase64(barImage);%>
						                createThumbNailForBarCode('<%=new String(barImage)%>')
		   <%                       }
						    }   							 %>
				        window.print(); 
			        }
					function createThumbNailForBarCode(imag){
						imag = 'data:image/png;base64,'+imag;
						bCode.setAttribute("src", imag);
					}
				</script>	
	</head>
	<body>
		<div id="contentn">            
			<div id="wrapper">
					<TABLE width="98%">
						<TBODY>
							<TR><TD><strong><h3> <%=pid%> <%=category%></h3> </strong></TD></TR>
							
                            <TR>
							    <% 
							    int age3=0;
							    if(pDob!=null){
							       String age = util.convertDatetoAge(sdf2.format(pDob));
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
								} %>
							    <TD><strong>Age/Sex : <%=age3%>Y / <%=gender%></strong></TD>
							</TR>
                            <TR><TD><strong><h5>Name: <%=pFullName%> </h5></strong></TD></TR>
                            <TR><TD><strong>Test : <%=service%></strong></TD></TR>
							<TR><TD>Date Time : <%=sdf1.format(pDate)%></TD></TR>
                            <TR><TD><strong><h5>Consultant : Dr. <%=dFullName%></h5></TD></TR>
							<TR><td align="left" valign="bottom" colspan="2"><img id="bCode" height="28" width="210"/> </td><TR>
						</TBODY>
					</TABLE>
				   <br/>
			</div>
		</div>	
		<br />
	</body>
</html>

