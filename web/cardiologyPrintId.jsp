	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	<%@ page import	=	"com.cgsl.neura.clinical.CardiologyDAO" %>
	<%@ page import	=	"com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl" %>
	<%@ page import	=	"java.text.SimpleDateFormat" %>
	<%@ page import	=	"java.util.Date" %>
	<%@ page import="org.apache.commons.codec.binary.Base64" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<% SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat()); %>
	<% SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
	<!DOCTYPE html>
	<html>
		<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Cardiology Print Acknowledgement ::..</title>
				<!--<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">-->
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
						CardiologyDAO dao    =   new  CardiologyDAO();
						String pid          =  "" ;
						String pFullName	=	"";
						String dFullName     =   "";
						String gender        =  "";
						String category      =  "";
						Date pDate         = new Date();
						Date pDob          = null;
						int age3=0;
						String service    = "";
						byte[] barImage = null;
						if(srenid!=null){
							list1			=	 dao.getPatientAckDetails(srenid);
						}
						HttpSession ss		=	request.getSession();
						ss.setAttribute("srenid",srenid);
							if(list1!=null && list1.size()>0 ){
								Iterator it1  = list1.iterator();
									CardiologyPatientAcknowledgementTbl radioVO= (CardiologyPatientAcknowledgementTbl)it1.next();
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


