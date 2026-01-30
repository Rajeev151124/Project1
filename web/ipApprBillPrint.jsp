<%@page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import= "java.util.List"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@page import="java.util.Date"%>
<%@ page import= "java.util.List"%>	
<%@ page import="com.cgsl.neura.administration.IpApproximateBillDAO"%>
<%IpApproximateBillDAO dao     =   new IpApproximateBillDAO(); %>
<%Utility util = Utility.getInstance();%>

<html>
	<head>
		<style>
			.duplicate{
				background-image:url('images/duplicate_watermark.jpg');
				background-size: 750px 650px;
				background-repeat: no-repeat;
			}
			 @page  
			{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 35mm 10mm 25mm 10mm;  
			} 
			tr.spaceUnder > td
			{
			  padding-bottom: 1em;
			}
		</style>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>
			
			<%
			   String admissDate 	 	=  "";
			   String patientId	     	=  "";
			   String episodeId	     	=  "";
			   String patientName	 	=  "";
			   String roomName		 	=  "";
			   String bedName		 	=  "";
			   String wardName		 	=  "";
			   String wardName1			=  "";
			   String genBy			 	=  "";
			   String str            	=  "";
			   String username 		 	=  ""; 
			   BookBedTbl bean   	 	=  null;
			   DecimalFormat df     	= 	new DecimalFormat("#0.00");
			   SimpleDateFormat  sdf2	=  new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			   Date   date			 	=  new Date();
			   String cuddDate       	=  sdf2.format(date);
			   HttpSession userSession	=  request.getSession(false);
			   UserProfilesTbl user	 	=  (UserProfilesTbl)session.getAttribute("LoginDetails");
			   username	             	=  util.getDoctorFullName(user.getEmpDetailsTbl());
			   patientId		     	=  request.getParameter("patientId");
			   patientName	   		 	=  request.getParameter("patientName");
			   admissDate	   		 	=  request.getParameter("admissionTime");
			   str		        		=  request.getParameter("episodeId");
			   String mobile			=  request.getParameter("mobile");
			   String amount         	=  dao.getIpPatientTotalAmount(str,patientId);
			   String[] res             =  amount.split("@");
			   Double billAmt			=  Double.parseDouble(res[0].toString());
			   Double advAmt			=  Double.parseDouble(res[1].toString());
			   Double cgstAmt			=  Double.parseDouble(res[2].toString());
			   Double sgstAmt			=  Double.parseDouble(res[3].toString());
			   Double ipPharBillAmt		=  Double.parseDouble(res[4].toString());
			   Double ipPharPatPaidBillAmt	=  Double.parseDouble(res[5].toString());
			   Double ipPharTotDueAmt = ipPharBillAmt-ipPharPatPaidBillAmt;
			 //Double dueAmt			=  billAmt-advAmt;
			   Double dueAmt = billAmt+cgstAmt+sgstAmt-advAmt-ipPharPatPaidBillAmt;
				
			 
			   if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				   episodeId		=	request.getParameter("episodeId");
				   bean	=	(BookBedTbl)util.getObject("BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, 0, 0);
			   }
			   if(bean!=null){
				   if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeDesc()!=null){
					   roomName =  bean.getMasterRateTypeTbl().getRateTypeDesc();
				   }
				   if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					  if(bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
					    bedName =  bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				      } 
				   }
				   if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getBedName()!=null){
					   wardName =  bean.getMasterBedTbl().getBedName();
				   }
				   wardName1 = roomName +"/"+ wardName ;
			   }
			   
			%>	
			window.onload = function() {	
				window.print();
			}
		</script>
	</head>
	<body class="">
		<div id="content">            
			<div id="wrapper1">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<table width="100%">
						<tr>
							<td><div align="left" id="innerOpdDiv">
							<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
							
						</tr>		
								</table>
					<tr>
						<table width="100%">
							<tr>
								<td colspan="4" align="center" style="font-size: 20px;"><b>IP Approximate Bill Information</b></td>
							</tr>
							<tr><td colspan="4"></td></tr>
							<tr>
								<td width="15%"><b>Patient Id</b></td>
								<td width="40%">:&nbsp;<%=patientId%></td>
								<td><b>Episode Id</b></td>
								<td>:&nbsp;<%=episodeId%> </td>
							</tr>
							<tr>
								<td width="15%"><b>Patient Name </b> </td>
								<td width="40%">:&nbsp;<%=patientName%></td>
								<td><b>Date Of Admission</b></td>
								<td>:&nbsp;<%=admissDate%></td>
							</tr>
							<tr>
								<td><b>Ward Name</b></td>
								<td>:&nbsp;<%=wardName1%></td>
								<td></td>
								<td></td>
							</tr>
							
						</table>
					</tr>
					
					<tr>
						<table width="100%">
							 <tr>	
								<td colspan="4" style="border-top:1px solid #000"/>
							 </tr>	
							 <tr>
								 <table width="100%">
									 <tr>
										 <td width="30%"><b>Approximate Bill Amount in RS. </b> </td>
										 <td width="15%">:&nbsp;<%=billAmt+(cgstAmt+sgstAmt)%></td>
										 <td width="22%"><b>Approximate Bill As On </b></td>
										 <td width="20%">:&nbsp;<%=cuddDate%></td>
									 </tr>
									 <tr>
									   <td width="36%"><b>Total Advance Paid</b></td>
									   <td width="20%">:&nbsp;<%=advAmt+ipPharPatPaidBillAmt%></td>
									   <td width="10%"><b>Bill Amount Due</b></td>
									   <td width="20%">:&nbsp; <%=df.format(dueAmt)%> </td>
									</tr>
								</table>
							</tr>
						</table>
					</tr>
					<br><br>
					<table width="100%">
						<tr>
							<td width="50%" style="font-size: 15px;"><b>Billing In charge Signature</b></td>
							<td>&nbsp;</td>
							<td width="35%" style="font-size: 15px;"><b>Patient Attendant Signature</b></td>
							<td>&nbsp;</td>
						</tr>
					</table>
				</table>
				<table>
				  <br>
				  <tr>
				     <td width="100%">
				       <b>(The above amount may vary according to case sheet updates at the final bill )
                             Professional fees Included/Excluded</b>
                      </td>
                  </tr>
				  </table>
				  <br>
				  <table width="100%">
							 <tr>
								 <table width="100%">
									 <tr>
										 <td width="10%"><b>Printed By </b> </td>
										 <td width="30%">:&nbsp;<%=username%></td>
										 <td width="11%"><b>Printed Date</b></td>
										 <td width="19%">:&nbsp;<%=cuddDate%></td>
									 </tr>
								</table>
							</tr>
						</table>
			    <br>
				<table width="100%">
				           <td colspan="4" style="border-top:1px solid #000"></td>
					        <tr>
							    <td colspan="4" align="center" style="font-size: 20px;"><b>Acknowledgement</b></td>
						    </tr>
							<tr><td colspan="4"></td></tr>
							<tr>
								<td width="30%"><b>Patient Name</b></td>
								<td width="30%">:&nbsp;<%=patientName%></td>
								<td><b>Bill Amount Due</b></td>
								<td>:&nbsp;<%=df.format(dueAmt)%></td>
							</tr>
							<tr>
								<td width="30%"><b>Approximated Bill As On Date</b> </td>
								<td width="30%">:&nbsp;<%=cuddDate%></td>
								<td><b>Date Of Admission</b></td>
								<td>:&nbsp;<%=admissDate%></td>
							</tr>
							<tr>
								<td width="30%"><b>Attenders Signature</b></td>
								<td width="30%">:&nbsp;</td>
								<td></td>
								<td></td>
							</tr>
							<tr>
								<td width="30%"><b>Phone</b></td>
								<td width="30%">:&nbsp;<%=mobile %></td>
								<td></td>
								<td></td>
							</tr>
							
				 </table><br><br><br>
					 <table width="100%">
							 <tr>
								 <table width="100%">
									 <tr>
										 <td width="10%"><b>Printed By </b> </td>
										 <td width="30%">:&nbsp;<%=username%></td>
										 <td width="11%"><b>Printed Date</b></td>
										 <td width="19%">:&nbsp;<%=cuddDate%></td>
									 </tr>
								</table>
							</tr>
						</table>
			</div>
		</div>
	</body>
</html>