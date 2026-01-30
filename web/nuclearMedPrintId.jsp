	<%@page import="com.cgsl.neura.clinical.NecularMedicineDAO"%>
	<%@page import="com.cgsl.neura.bean.NuclearMedPatAckTbl"%>
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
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
			<title>..:: Neura - Nuclear Medicine Print Acknoledgement ::..</title>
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
					width:378px;
					height:226px;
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
				<%  ArrayList list1		=	new ArrayList();
					String srenid		=	request.getParameter("srenid");
					NecularMedicineDAO dao    =   new  NecularMedicineDAO();
					String pid          =  "" ;
					String pFullName	=	"";
					String dFullName     =   "";
					String gender        =  "";
					String category      =  "";
					Date pDate         = new Date();
					Date pDob          = null;
					String service    = "";
					byte[] barImage = null;
					int age3=0;
					if(srenid!=null){
						list1			=	 dao.getPatientAckDetails(srenid);
					}
					HttpSession ss		=	request.getSession();
					ss.setAttribute("srenid",srenid);
						if(list1!=null && list1.size()>0 ){
							Iterator it1  = list1.iterator();
								NuclearMedPatAckTbl nuclearMedicineBO= (NuclearMedPatAckTbl)it1.next();
								if(nuclearMedicineBO.getEpisodeServiceRenderedTbl().getOrderId()!=null){
									barImage=util.getRadBarcode(nuclearMedicineBO.getEpisodeServiceRenderedTbl().getOrderId());	
								}if(nuclearMedicineBO.getPatientDetailsTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getPatientId()!=null&&!nuclearMedicineBO.getPatientDetailsTbl().getPatientId().equals("")){
									pid = nuclearMedicineBO.getPatientDetailsTbl().getPatientId();
								}if(nuclearMedicineBO.getPatientDetailsTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getDob()!=null){
									pDob = nuclearMedicineBO.getPatientDetailsTbl().getDob();
								}if(nuclearMedicineBO!=null && nuclearMedicineBO.getPatientDetailsTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getFirstName()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getFirstName().equals("") ){
										pFullName   =   nuclearMedicineBO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
										pFullName	=	pFullName+". "+nuclearMedicineBO.getPatientDetailsTbl().getFirstName();
										if(nuclearMedicineBO.getPatientDetailsTbl().getMiddleName()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getMiddleName().equals("")){
											pFullName	=	pFullName+" "+nuclearMedicineBO.getPatientDetailsTbl().getMiddleName();
										}
										if(nuclearMedicineBO.getPatientDetailsTbl().getLastName()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getLastName().equals("")){
											pFullName	=	pFullName+" "+nuclearMedicineBO.getPatientDetailsTbl().getLastName();
										}
								}if(nuclearMedicineBO!=null && nuclearMedicineBO.getEpisodeDetailsTbl()!=null && nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") ){
										dFullName	=	nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
										if(nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
											dFullName	=	dFullName+" "+nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
										}
										if(nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
											dFullName	=	dFullName+" "+nuclearMedicineBO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
										}
								}if(nuclearMedicineBO.getPatientDetailsTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl()!=null && nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
									gender  = nuclearMedicineBO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								}if(nuclearMedicineBO.getPatientDetailsTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null&&nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null&&!nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
									category =  nuclearMedicineBO.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc();
								}if(nuclearMedicineBO.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
									service = nuclearMedicineBO.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
								}
								if(pDob!=null){
								   String age = util.convertDatetoAge(sdf2.format(pDob));
									if(age.contains("Yrs")){
									String age2[]= age.split("Yrs");
									age3=Integer.parseInt(age2[0].trim());
									}else if(age.contains("Yr")){
									String age2[]= age.split("Yr");
									age3=Integer.parseInt(age2[0].trim());
									}	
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
			<div class="main">
				<div class="inleft">
					<div id="printdiv" style="font-size: 16px;">
						<p><strong>MR No : <%=pid%> <%=category%></strong></p>
						<p>Name: <%=pFullName%></p>
						<p>Age/Gender : <%=age3%>/<%=gender%><p>
						<p>Test : <%=service%></p>
						<p>Date Time : <%=sdf1.format(pDate)%></p>
						<p>Consultant : Dr. <%=dFullName%></p>
						<p><img id="bCode" height="30" width="300"/></p>
					</div>
				</div>
			</div>
	    </body>
    </html>

