<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
<html>
	<head>
		<style>
		 fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:0px;}
		 @page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 2mm;  
		
		}
		tr.break td {
			padding-top:0px;
			font-size: 11px !important;
		}
		table{
			width: 9cm;
			height: 2cm;
		}
		div.line-item{
			display:outline;
			margin-bottom: 4px;
		}
		.address-data{
			display:outline;
			margin-left:4px;
		}
		.address{
			display: flex;
		}
		.address-label{
			flex-shrink:0;
		}
		.wrap-container{
			display:flex;
		}
		.wrap-label{
			flex-shrink:0;
		}
		.wrap-data{
			flex: 1;
			word-wrap:break-word;
			padding-left: 5px;
			text-indent:-5px;
			margin-left: 5px;
		}
		</style>
		
		<script>
			window.onload = function() {
	<%			Utility util = Utility.getInstance();
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
				String patientId		=	request.getParameter("patientId");
				String patType			=	"";
				String title			=	"";
				String firstName		=	"";
				String middleName		=	"";
				String lastName			=	"";
				String gender			=	"";
				String dob				=	"";
				String age				=	"";
				String primConNo		=	"";
				String houseNo		    =	"";
				String street		    =	"";
				String city		        =	"";
				String pincode		    =	"";
				
				form					=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0);
				if(form != null) {
					if(form.getMasterPatientTypeTbl() != null) {
						patType			=	form.getMasterPatientTypeTbl().getPatientTypeDesc();;
					} if(form.getMasterTitleTbl() != null) {
						title			=	form.getMasterTitleTbl().getTitleDesc();;
					} if(form.getFirstName() != null && !form.getFirstName().equals("")) {
						firstName		=	form.getFirstName();
					} if(form.getMiddleName() != null && !form.getMiddleName().equals("")) {
						middleName		=	form.getMiddleName();
					} if(form.getLastName() != null && !form.getLastName().equals("")) {
						lastName		=	form.getLastName();
					}  if(form.getMasterGenderTbl() != null) {
						gender			=	form.getMasterGenderTbl().getGenderDesc();
					} if(form.getDob() != null) {
						dob				=	sdf1.format(form.getDob());
						age				=	util.convertDatetoAgeForIDCard(sdf.format(form.getDob()));
					}  if(form.getMobile() != null && !form.getMobile().equals("")) {
						primConNo		=	form.getMobile();
					}if(form.getCorrHsno() != null && !form.getCorrHsno().equals("")) {
						houseNo		=	form.getCorrHsno();
					}if(form.getCorrStreet() != null && !form.getCorrStreet().equals("")) {
						street		=	form.getCorrStreet();
					}if(form.getCorrCity() != null && !form.getCorrCity().equals("")) {
						city		=	form.getCorrCity();
					}if(form.getCorrPincode() != null && !form.getCorrPincode().equals("")) {
						pincode		=	form.getCorrPincode();
					}
				}%>
				window.print();
			}
		</script>	
</head>

<body>

<div class=Section1>
<table>
				<tr width="500" class="break">
					<td width="500" style="text-transform:uppercase"  >
						<div style='line-height: 100%;padding-left:15px' class="line-item wrap-container" ><b class="wrap-label" > UMR NO     :  <o:p></o:p></b>
						<div class="wrap-data" ><b>  <%=patientId%></b></div>
						</div>
						<div style='line-height: 100%;padding-left:15px' class="line-item wrap-container" ><b class="wrap-label">PT.NAME:  <o:p></o:p></b>
						<div style='line-height: 100%;' class="address-data"><b><%=title%> <%=firstName%> <%=middleName%> <%=lastName%></b></div>
						</div>
						<div style='line-height: 100%;padding-left:15px' class="line-item" ><b class="wrap-label">AGE/SEX: <%=age%> /<%=gender%> <o:p></o:p></b></div>
						<div style='line-height: 100%;padding-left:15px' class="line-item"><b class="wrap-label">MOB. NO: <%=primConNo%> <o:p></o:p></b></div>
						<div style='line-height: 100%;padding-left:15px' class="line-item wrap-container"><b class="wrap-label">ADDRESS:</b>
						<div style='line-height: 100%;' class="address-data"><b> <%=houseNo%> <%=street%> <%=city%> <%=pincode%> <o:p></o:p></b></div>
						
						</div>
					</td>
				</tr>
</table>

</div>

</body>

</html>
