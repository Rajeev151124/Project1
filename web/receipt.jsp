<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="com.cgsl.neura.bean.MasterPatientSourceTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<% String isLogo="";%>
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
			margin: 10mm 10mm 25mm 10mm;  
			} 
			tr.spaceUnder > td
			{
			  padding-bottom: 1em;
			}
			.verticalTopTd td{
				vertical-align:top;
			}
			.logoFix{
				position: absolute;
				top: 10px;
			}
		</style>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>
			window.onload = function() {
	<%		HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");

             	String duplicate="";
				if(request.getParameter("duplicate")!=null && !request.getParameter("duplicate").equals("")){
					duplicate="duplicate";
				}
				if(request.getParameter("isLogo")!=null && !request.getParameter("isLogo").equals("") && request.getParameter("isLogo").equals("yes")){
					isLogo="yes";
				}
				
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
				String currentTime		=	util.getCurrentDate();
				Date   date				=	new Date();
				String cuddDate         =	sdf2.format(date);
				String fullName		    =	"";
				String paymentDate		=	"";
				String address			=	"";
				String pay				=	"";
				String genBy			=	"";
				String des				=	"";
				String mode				=	"";
				String bank				=	" ";
				String Patientsource		=	"";
				String num				=	"";
				double amt				=	0;
				String mobile			=	"";
				long   id				=	0;
				String gender			=	"";
				String receiptNo		=	"";
				String age				=	"";
				String payDate			=	"";
				String fatherName       =   "";
				String spouseName       =   "";
				Double disAmnt			=	0.0;
				Double netPay			=	0.0;
				String registrationId	=   "";
				PatientDetailsTbl  bean	=	null; 
				String uname			=	null;
				byte[] barImage 		= 	null;
				String generatedDate 	=	null;
				String category         =    "";
				String doctorName       =    "";
				String   userid = "";
				String PatientSourceName=    "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					String patientId		=	request.getParameter("patientId");
					bean	=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0);
					if(bean != null) {
							if(bean.getMasterPatientcategoryTbl().getPatientCategoryId()!=null && !bean.getMasterPatientcategoryTbl().getPatientCategoryId().equals("")){
					    category		=	bean.getMasterPatientcategoryTbl().getPatientCategoryId().toString();
						System.out.println(category);
					}
		          }
				}
				if(request.getParameter("receiptNo")!=null && !request.getParameter("receiptNo").equals("")){
					receiptNo			=	request.getParameter("receiptNo");
					id					=	Long.parseLong(receiptNo);
				}
				if(bean != null) {
					pay					=	"Registration";
					
					 userid=user.getEmpDetailsTbl().getEmpCode();
					 System.out.println("------" +userid);
					if(bean.getGeneratedBy()!=null){
						genBy			=	userid;
					}
					if(bean.getGeneratedDate()!=null){
						generatedDate	=	sdf1.format(bean.getGeneratedDate());
					}
					if(bean!= null) {
						fullName		=	util.getPatientFullName(bean);
					} 
					if(bean.getGeneratedTime() != null) {
						paymentDate		=	sdf2.format(bean.getGeneratedTime());
						payDate			=	sdf1.format(bean.getGeneratedDate());
					}if(bean.getCorrHsno()!=null && !bean.getCorrHsno().equals("")){
						address			=	bean.getCorrHsno();
					}if(bean.getCorrStreet()!=null && !bean.getCorrStreet().equals("")){
						if(address.equals("")){
							address		=	bean.getCorrStreet();
						}else{
							address		=	address+", "+bean.getCorrStreet();
						}
					}if(bean.getCorrCity()!=null && !bean.getCorrCity().equals("")){
						if(address.equals("")){
							address		=	bean.getCorrCity();
						}else{
							address		=	address+", "+bean.getCorrCity();
						}
					}if(bean.getCorrPincode()!=null && !bean.getCorrPincode().equals("")){
						if(address.equals("")){
							address		=	bean.getCorrPincode();
						}else{
							address		=	address+", "+bean.getCorrPincode();
						}
					}if(bean.getMasterStateTbl()!=null){
						if(address.equals("")){
							address		=	bean.getMasterStateTbl().getStateDesc();
						}else{
							address		=	address+", "+bean.getMasterStateTbl().getStateDesc();
						}
					}if(bean.getMasterCountryTbl()!=null){
						if(address.equals("")){
							address		=	bean.getMasterCountryTbl().getCountryDesc();
						}else{
							address		=	address+", "+bean.getMasterCountryTbl().getCountryDesc();
						}
					}if(bean.getMasterPatientSourceTbl() != null) {
						Patientsource			=	bean.getMasterPatientSourceTbl().getPatientSourceDesc();
					}if(bean.getMasterTitleTbl() != null) {
						des				=	bean.getMasterTitleTbl().getTitleDesc();
					}if(bean.getMasterPaymentModeTbl()!= null) {
						mode			=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
					}if(bean.getMasterGenderTbl()!= null) {
						gender			=	bean.getMasterGenderTbl().getGenderDesc();
						
					}
					
					
					if(bean.getPatientSourceName()!=null){
						PatientSourceName=bean.getPatientSourceName();
					}
					
					
					if(bean.getPatientId()!= null) {
						num				=	bean.getPatientId();
					}if(bean.getRegistrationFee() != null) {
						amt				=	Math.round(bean.getRegistrationFee());
					}if(bean.getMobile()!=null){
						mobile			=	bean.getMobile();
					}if(bean.getDob()!=null){
						age				=	util.convertDatetoAge(sdf.format(bean.getDob()));
					}if(bean.getFatherName()!=null && !bean.getFatherName().equals("") ){
					    fatherName		=	bean.getFatherName();
					}if(bean.getSpouseName()!=null && !bean.getSpouseName().equals("") ){
					   spouseName		=	bean.getSpouseName();
					}
					if(bean.getDiscAmount()!=null && !bean.getDiscAmount().equals("") ){
					   disAmnt			=	bean.getDiscAmount();
					}
					/*if(bean.getNetAmount()!=null){
						netPay			=	bean.getNetAmount();
					}else{
						netPay			=	bean.getRegistrationFee();
					}*/
					netPay = amt-disAmnt;
					if(bean.getPatientId()!=null){
					    registrationId  = bean.getPatientId();	
					}
					if(bean.getPatientId()!=null){
					    barImage       =util.getRadBarcode(bean.getPatientId());	
					}
				}
				String username 		= 	""; 
				
				//username	=	userSession.getAttribute("LoginUser")+"";
				username	=	util.getDoctorFullName(user.getEmpDetailsTbl());
				if(bean.getGeneratedBy()!=null){
					genBy			=	bean.getGeneratedBy();
					String [] genBy2=genBy.split("-");
					genBy			=genBy2[1];
				}
				if(barImage != null) {	
				barImage=Base64.encodeBase64(barImage);%>
			   createThumbNailForBarCode('<%=new String(barImage)%>')
		<%   }%>
		
				window.print();
			}
					
			function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				bCode.setAttribute("src", imag);
			}
			function makeArray0() {
				for (i = 0; i<makeArray0.arguments.length; i++)
				this[i] = makeArray0.arguments[i];
			}
			var numbers = new makeArray0('','One','Two','Three','Four','Five','Six','Seven','Eight','Nine','Ten','Eleven','Twelve','Thirteen','Fourteen','Fifthteen','Sixteen','Seventeen','Eighteen','Nineteen');
			var numbers10 = new makeArray0('Zero','Ten','Twenty','Thirty','Fourty','Fifty','Sixty','Seventy','Eighty','Ninety');
			function chequeAmount(input) {
				var rupees = Math.floor(input);
				var paise = Math.round((input*100 - rupees*100));
				var thousands = (rupees - rupees % 1000) / 1000;
				var lakhs = 0;
				var crores = 0;
				rupees -= thousands * 1000;
				if(thousands > 99) {
					lakhs = Math.floor(thousands / 100) ;
					thousands = thousands - lakhs*100;
				}
				if(lakhs > 99) {
					crores = Math.floor(lakhs / 100) ;
					lakhs = lakhs - crores*100;
				}
				if(crores > 99) {
					alert ("Amount Too Long");
					return '';
				}
				var hundreds = (rupees - rupees % 100) / 100;
				rupees -= hundreds * 100;
				var output = '';
				output += (crores > 0 ? fN(crores) + ' Crores ' : '') +
						((( lakhs > 0 || thousands > 0 || hundreds > 0 || rupees > 0 ||	paise > 0) && crores > 0) ? 'And ' : '') +
							(lakhs > 0 ? fN(lakhs) + ' Lakhs ' : '') +
							(thousands > 0 ? fN(thousands) + ' Thousand ' : '') +
							(hundreds > 0 ? fN(hundreds) + ' Hundred ' : '') +
							((lakhs >0 || thousands > 0 || hundreds > 0) ? 'And ' : '') +
							(rupees > 0 ? fN(rupees) + ' ' : '') +
							((Math.floor(input) > 0 && paise > 0) ? 'Rupees ' : '') +
							(paise > 0 ? fN(paise) + ' paise' : '');
							var next=output.substring(3);
							//alert("-----next------"+next)
							//var concat=next.substring(0,1).toUpperCase() + next.substring(1)
							var concat=next.substring(0,1) + next.substring(1)
							//alert("-----concat------"+concat)
							//alert("---output-----"+output)
							//alert("---substring-----"+output.substring(0,3) + concat)
					return output.substring(0,3) + concat + ' Rupees  ' /* + fN1(paise) + ' Paise Only' */;
			}
			function fN(i) {
				if (i<20) return numbers[i];
				var tens = (i - i % 10) / 10, units = i - (i - i % 10);
				return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
			function fN1(i) {
				var tens = (i - i % 10) / 10, units = i - (i - i % 10);
				return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
							
		</script>
	</head>
	<body class="<%=duplicate%>">
		<div id="content">            
			<div id="wrapper1">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<thead  align="left" style="display: table-header-group">
					<tr>
						<th width="100%" colspan="3">
						<%	if(!isLogo.equals("")){%>
								
								<table id="receiptWithOutLogoTbl" style="height:100px">
									<tr></tr>
								</table>
						<%	}else{%>
						<table id="receiptWithlogoTbl" width="100%">
						<tr>
								<td><div align="left" id="innerOpdDiv">
								<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
								
							</tr>
						</table>
				<%	}%>
						<br>
							<table width="100%" style="font-size: 12px;" class="verticalTopTd">
							 <col width="150">
							 <col width="150">
							 <col width="150">
							 <col width="150">
								<tr >
									<td width="100px"><b>UHID</b></td>
									<td >: <%=num%></td>
									<td ><b>Bill No</b></td>
									<td >: <%=receiptNo%></td>
									
								</tr>
								<tr>
									<td><b>Patient Name</b></td>
									<td>: <%=fullName%></td>
									<td><b>Bill Date</b></td>
									<td>: <%=paymentDate%></td>
								</tr>
								<tr>
									<td><b>Age/Gender</b></td>
									<td>: <%=age%>/<%=gender%></td>
									<td><b>Patient Phone</b></td>
									<td>: <%=mobile%></td>
								</tr>
								<tr>
									<td><b>Address</b></td>
									<td>: <%=address%></td>
									<td><b>Payment Mode</b></td>
									<td>: <%=mode%></td>
								</tr>
								<tr>
									<td><b>Patient source</b></td>
									<td>: <%=Patientsource%></td>
									<td><b>Patient Source Name</b></td>
									<td>: <%=PatientSourceName%></td>
									
								</tr>
						   </table>
					    </th>
					</tr>
				</thead>
				<tr>
						<td colspan="4">
							<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 12px;">
								<tr>
									<td width="67%" style="border-top:1px solid #000"><div></div></td>
									<td width="13%" style="border-top:1px solid #000"><div align="left"><b>Rate</b></div></td>
									<td width="12%" style="border-top:1px solid #000"><div align="center"></div>
									<td width="8%" style="border-top:1px solid #000"><div align="Right"><b>Total</b></div></td>
									
								</tr>
								
								<tr>
									<td><b>REGISTRATION FEE</b></td>
									<td align="left"><%=df.format(amt)%></td>
									<td>&nbsp;</td>
									<td align="right"><%=df.format(amt)%></td>
								</tr>
								<tr>
									<td colspan="4" style="border-top:1px solid #000">
										<table width="100%" border="0" cellpadding="0" cellspacing="0" style="font-size: 12px;">
											<tr>
												<td align="right"><b>Gross Amount</b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(amt)%></b></td>
											</tr>
											<tr>
												<td align="right"><b> Less Discount</b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(disAmnt)%></b></td>
											</tr>
											<tr>
												<td align="right"><b>Net Payable</b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(netPay)%></b></td>
											</tr>
											<tr>
												<td align="right"><b>Patient Paid</b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(netPay)%></b></td>
											</tr>
											 <!--<tr>
												<td align="right"><b> Payment Mode  <%=payDate%>By <%=mode%></b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(netPay)%></b></td>
											</tr>-->
											<tr>
												<td align="right"><b>Bill Outstanding</b></td>
												<td>&nbsp;</td>
												<td align="right"><b>0.00</b></td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				
					<table style="font-size: 12px;">
							<td colspan="4" ><font size="2mm">Received with thanks from <%=fullName%> an amount of Rupees <%=df.format(netPay)%>/-</font></td>
						</tr>
						<tr>
							<td colspan="4" ><font size="2mm">In Words :     <script language="JavaScript">
														var value1=<%=df.format(netPay)%>;
														var amount=document.write(chequeAmount(value1-0));
														</script>Only</font></td>
						</tr>
					</table>
					<table width="100%" style="font-size: 12px;">
						<tr>
							<td align="left"><b>Printed By: </b><%=userid%></td>
							<td align="right"><b>Generated By: </b><%=userid%></td>
						</tr>
						<tr>
							<td align="left"><b>Printed Date: </b><%=cuddDate%></td>
							<td align="right"><b>Generated Date: </b><%=payDate%></td>
						</tr>
					</table>
				   <table align="center" style="font-size: 12px;">
						<tr>
							<td  align="center">&nbsp;&nbsp;<%=registrationId%></td>
						</tr>
						<tr>
						 	<td align="center" valign="bottom"><img id="bCode" height="18" width="160"/></td> 
						</tr>
					</table>
			</div>
		</div>
	</body>
</html>