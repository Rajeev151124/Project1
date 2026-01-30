<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import	=	"java.util.Date" %>
<% Utility util = Utility.getInstance(); %>
<%SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
<%SimpleDateFormat datef = new SimpleDateFormat("dd-MM-yyyy"); %>
<% SimpleDateFormat time 	= 	new SimpleDateFormat("HH:mm:ss");%>
<% String patientFullname	=	"";
   String patientId	=	"";
   String patAge	=	"";
   String patGender	=	"";
   String episodeId	=	"";
   String mobile="";
   String fullAddress="";
   String  bedName="";
   String roomNo="";
   String wardno="";
   Date genDateTime=null;
   String docname="";
   String catagory="";
   String genBy="";
   String updatedBy="";
   String nationlity="";
   String Religion="";
   String Occupation="";
   Date genDate=null;
   String updatedDate="";
   String pincode="";
   String flag="";
   String payerCode="";
   String groupCode="";
   String admittingDoctor="";
   String GuidenceName="";
   Date dateOfBirth=null;
   String babyBirthTime="";
   String paymentMode="";
   String buddyName="";
    String pattype="";
	 String catagory1="";
	
   
 if(request.getParameter("patientFullname") != null){
		patientFullname	=	request.getParameter("patientFullname");
 }
if(request.getParameter("patientId") != null){
		patientId	=	request.getParameter("patientId");
}if(request.getParameter("patAge") != null){
		patAge	=	request.getParameter("patAge");
}
if(request.getParameter("patGender") != null){
		patGender	=	request.getParameter("patGender");
}
if(request.getParameter("episodeId") != null){
		episodeId	=	request.getParameter("episodeId");
}
if(request.getParameter("episodeId") != null){
		episodeId	=	request.getParameter("episodeId");
   } 
if(request.getParameter("mobile") != null){
		mobile	=	request.getParameter("mobile");
 }
 if(request.getParameter("fullAddress") != null){
		fullAddress	=	request.getParameter("fullAddress");
 }
 if(request.getParameter("bedName") != null){
		bedName	=	request.getParameter("bedName");
 }if(request.getParameter("roomNo") != null){
		roomNo	=	request.getParameter("roomNo");
 }if(request.getParameter("wardno") != null){
		wardno	=	request.getParameter("wardno");
 }if(request.getParameter("genDate") != null && !request.getParameter("genDate").toString().equalsIgnoreCase("undefined") ){
		genDateTime	=	df.parse(request.getParameter("genDate"));
 }if(request.getParameter("docname") != null){
		docname	=	request.getParameter("docname");
 }if(request.getParameter("catagory") != null){
		catagory	=	request.getParameter("catagory");
 }
 if(request.getParameter("genBy") != null && !request.getParameter("genBy").equals("")){
		genBy	=	request.getParameter("genBy");
 }
 if(request.getParameter("updatedBy") != null && !request.getParameter("updatedBy").equals("")){
		updatedBy	=	request.getParameter("updatedBy");
		updatedDate = df.format(new Date(System.currentTimeMillis()));
 }
 if(request.getParameter("nationlity") != null){
		nationlity	=	request.getParameter("nationlity");
 }if(request.getParameter("genDate") != null){
		genDate	=	 df.parse(request.getParameter("genDate"));
 }if(request.getParameter("pincode") != null){
		pincode	=	request.getParameter("pincode");
 }
 if(request.getParameter("payertype") != null){
		payerCode	=	request.getParameter("payertype");
 }if(request.getParameter("flag") != null){
		flag	=	request.getParameter("flag");
 }
 if(request.getParameter("groupCode") != null){
		groupCode	=	request.getParameter("groupCode");
 }
 if(request.getParameter("Religion") != null){
		Religion	=	request.getParameter("Religion");
 }
 
 if(request.getParameter("Occupation") != null){
		Occupation	=	request.getParameter("Occupation");
 }
 if(request.getParameter("admittingDoctor") != null){
		admittingDoctor	=	request.getParameter("admittingDoctor");
 }
 if(request.getParameter("GuidenceName") != null){
		GuidenceName	=	request.getParameter("GuidenceName");
 }
 if(request.getParameter("birthDate") != null){
		dateOfBirth	=	df.parse(request.getParameter("birthDate"));
 }
 if(request.getParameter("birthTime") != null){
		babyBirthTime	=	request.getParameter("birthTime");
 }
  if(request.getParameter("paymentMode") != null){
		paymentMode	=	request.getParameter("paymentMode");
 }
 if(request.getParameter("buddyName") != null){
		buddyName	=	request.getParameter("buddyName");
 }
  if(request.getParameter("patientType") != null){
		pattype	=	request.getParameter("patientType");
 }
 
 
 
  
 %>
 
 
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="formep" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<head>
		<style>
		
		fieldset{
			border:none;
			font-weight:bold;
		}
		td {
			font-size:10pt;
			font-family:tahoma;
			padding:3px;
		}
	
		
		/* SQUARED FOUR */
.squaredFour {
	width: 20px;	
	
	position: relative;
}

.squaredFour label {
	cursor: pointer;
	position: absolute;
	width: 50px;
	height: 28px;
	top: 0;
	border-radius: 6px;

	-webkit-box-shadow: inset 0px 1px 1px white, 0px 1px 3px rgba(0,0,0,0.5);
	-moz-box-shadow: inset 0px 1px 1px white, 0px 1px 3px rgba(0,0,0,0.5);
	box-shadow: inset 0px 1px 1px white, 0px 1px 3px rgba(0,0,0,0.5);
	background: #fcfff4;

	background: -webkit-linear-gradient(top, #fcfff4 0%, #dfe5d7 40%, #b3bead 100%);
	background: -moz-linear-gradient(top, #fcfff4 0%, #dfe5d7 40%, #b3bead 100%);
	background: -o-linear-gradient(top, #fcfff4 0%, #dfe5d7 40%, #b3bead 100%);
	background: -ms-linear-gradient(top, #fcfff4 0%, #dfe5d7 40%, #b3bead 100%);
	background: linear-gradient(top, #fcfff4 0%, #dfe5d7 40%, #b3bead 100%);
	filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#fcfff4', endColorstr='#b3bead',GradientType=0 );
}

.squaredFour label:after {
	-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=0)";
	filter: alpha(opacity=0);
	opacity: 0;
	content: '';
	position: absolute;
	width: 15px;
	height: 5px;
	background: transparent;
	top: 8px;
	left: 18px;
	border: 3px solid #333;
	border-top: none;
	border-right: none;

	-webkit-transform: rotate(-45deg);
	-moz-transform: rotate(-45deg);
	-o-transform: rotate(-45deg);
	-ms-transform: rotate(-45deg);
	transform: rotate(-45deg);
}

.squaredFour label:hover::after {
	-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=30)";
	filter: alpha(opacity=30);
	opacity: 0.5;
}

.squaredFour input[type=checkbox]:checked + label:after {
	-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=100)";
	filter: alpha(opacity=100);
	opacity: 1;
}

	</style>
	<script>
	
	/* $(document).ready(function(){	
		var patientId = document.getElementById("patientId").value ;
		var episodeId = document.getElementById("episodeId").value ;
		var payertype=document.getElementById("payertype").value;
		var flag=document.getElementById("flag").value;
		alert("sagar"+payertype);
		alert("sagar123"+flag);
		//alert("patAge"+patientId);
		//alert("episodeId"+episodeId);
		getSurgicalDetailsForPP(episodeId,patientId);
	});
	
		function getSurgicalDetailsForPP(episodeId,patientId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getpayerType&episodeId="+episodeId+"&patientId="+patientId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							$('#payertype').val(data.payercode);
							
							
							alert(data.payercode);
							$('#flag').val(data.activeflag);
							
						});
					}
				}
			});
		}
		 */
		 window.onload = function() {
		 
			document.getElementById('dietVariable').innerHTML=window.opener.document.getElementById('dietVariable').value;
			var dietValue = document.getElementById('dietVariable').innerHTML
								
							if(document.getElementById('dietVariable').innerHTML == 1){
							
							document.getElementById('dietVariable').innerHTML = "Veg";
							}
							else if(document.getElementById('dietVariable').innerHTML == 0){
						
							document.getElementById('dietVariable').innerHTML = "Non-Veg";
							}
							else{
							document.getElementById('dietVariable').innerHTML = "Pure Veg";
							}
				window.print();
			}
			
	</script>		
	</head>
	
	<body>	
	<!-- <img src="images/CH_LogoJPG.jpg" height="auto" width="150px" align="right" /> -->	
	<div id="content">            
            <div id="wrapper" style="margin: 5px;font-family: Cambria,Georgia,serif;">
			<table width="100%" style="display;">
									<tr>
										<td><div align="center" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="80%" align="center"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
			<div style="" id="titletxt">
           <%  if(episodeId.startsWith("ER")){ %>  
             <p style="text-align:center;font-size:28px;"><b><u>EMERGENCY CUM CONSENT FORM</u></b> </p> 
			 <p style="text-align:center;font-size:18px;"> NMH/FM/01 </p> 
              <%  } else{%>
			 <p style="text-align:center;font-size:28px;"><b><u>ADMISSION CUM CONSENT FORM</u></b> </p> 
			 <p style="text-align:center;font-size:18px;"> NMH/FM/01 </p> 
			<% }%>
            </div>
				<table align=center frame="box" border="5" rules="NONE"  width="80%">
							<tr>
								<td><b>Patient Name</b></td>
								<td>:</td>
								<td><%=patientFullname%></td>
								<td><b>Patient Id</b></td>
								<td>:</td>
								<td><%=patientId%></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td><b>Episode Id</b></td>
								<td>:</td>
								<td><%=episodeId%></td>
							</tr>
							<tr>
								<td><b>Age</b></td>
								<td>:</td>
								<td><%=patAge%></td>
								<td><b>Bed Category</b></td>
								<td>:</td>
								<td><%=wardno%></td>
							</tr>
							<tr>
								<td><b>Gender</b></td>
								<td>:</td>
								<td><%=patGender%> </td>
								<td><b>Bed No/Type</b></td>
								<td>:</td>
								<td><%=bedName%> / <%=pattype%></td>
							</tr>
							<tr>
								<td><b>Religion</b></td>
								<td>:</td>
								<td><%=Religion%></td>
								<td><b>SRF ID</b></td>
								<td>:</td>
								<td><%=buddyName%></td>
							</tr>
							<tr>
								<td><b>Occupation</b></td>
								<td>:</td>
								<td><%=Occupation%></td>
								<td><b>Date of Admission</b></td>
								<td>:</td>
								<td><%=datef.format(genDate)%></td>
							</tr>
							<tr>
								<td><b>Nationality</b></td>
								<td>:</td>
								<td><%=nationlity%></td>
								<td><b>Time of Admission</b></td>
								<td>:</td>
								<td><%=time.format(genDateTime)%></td>
								
							</tr>
							<tr>
								<td><b>Address (in full)</b></td>
								<td>:</td>
								<td><%=fullAddress%></td>
								<td><b>Pin Code</b></td>
								<td>:</td>
								<td><%=pincode%></td>
							</tr>
							<tr>
								<td></b></td>
								<td></td>
								<td></td>
								<td><b>Phone</b></td>
								<td>:</td>
								<td><%=mobile%></td>
							</tr>
							
							
							<tr>
								<td><b>Guardian Name(Admitted by)</b> </td>
								<td>:</td>
								<td><%=GuidenceName%></td>
								<td><b>Relation</b></td>
								<td>:</td>
								<td><%=catagory%></td>
							</tr>
							
							<tr>
								<td><b>Diet Type</b> </td>
								<td>:</td>
								<td id="dietVariable" ></td>
								
							</tr>
							
							
							
							
							<% if(babyBirthTime!=null && !babyBirthTime.equals("")){%>
													
                            <tr>
                            <td><b>Birth Time</b> </td>
                            <td>:</td>
							<td><%=babyBirthTime%></td>
							<td><b>Date Of Birth</b> </td>
                            <td>:</td>
							<td><%=datef.format(dateOfBirth)%></td>
							</tr>
                            <%} %>
							
							<tr>
								<td><b> </b></td>
								<td></td>
								<td></td>
								<td></td>
								<td></td>
								<td></td>
							</tr>
						</table><br><br>
						<table align=center frame="box" border="5" rules="NONE" width="80%">
							<tr>
								<td><b>Admitted under Doctor</b></td>
								<td>:</td>
								<td><%=docname%></td>
							</tr>
							<tr>
								<td><b>2nd Admitting Doctor</b></td>
								<td>:</td>
								<td><%=admittingDoctor%></td>
							</tr>
						</table><br><br>
						<table align=center frame="box" border="5" rules="NONE"  width="80%">
							<tr>
							<script>
							</script>
								<td><b>Mediclaim (if any)</b></td>
								<td>:</td>
								<%if(request.getParameter("groupCode").equals("Z004")&& request.getParameter("flag").equals("1") ){%>
								<td>Yes</td>
								<%}else{%>
								<td>No</td>
								<%}%>
								<td><b>Corporate (if any)</b></td>
								<td>:</td>
								<%if(request.getParameter("groupCode").equals("Z003")&& request.getParameter("flag").equals("1") ){%>
								<td>Yes</td>
								<%}else{%>
								<td>NO</td>
								<%}%>
								</tr>
							<tr>
								<td><b>TPA Name (if any)</b></td>
								<td>:</td>
								<%if(request.getParameter("groupCode").equals("Z004")&& request.getParameter("flag").equals("1") ){%>
								<td><%=payerCode%></td>
								<%}else{%>
								<td>NA</td>
								<%}%>
								<td><b>Corporate Name (if any)</b></td>
								<td>:</td>
								<%if(request.getParameter("groupCode").equals("Z003")&& request.getParameter("flag").equals("1")) {%>
								<td><%=payerCode%></td>
								<%}else{%>
								<td>NA</td>
								<%}%>
							</tr>
							<tr>
							<td><b>Payment Mode</b></td>
								<td>:</td>	
                                <%if(!request.getParameter("paymentMode").equals("null")&& !request.getParameter("paymentMode").equals("") ){%>								
								<td><%=paymentMode%></td>						
								<%}else{%>
								<td>NA</td>
								<%}%>
								<td></td>
								<td></td>
								<td></td>								
								<td></td>
								
							</tr>
							
						</table><br><br>
					<table align=center frame="box" border="5" rules="NONE"  width="80%">
					<tr>
						<%if(request.getParameter("groupCode").equals("Z010") && request.getParameter("flag").equals("1") ){%>
						<td align=left ><b><%=payerCode%></b></td>
						<%}if(request.getParameter("groupCode").equals("Z004") && request.getParameter("flag").equals("1") ) {%>
						<td></td>
						<%}else{%>
						<%}%>
						
						<td>
						 <table align="right" frame="box" width="60%">
							<tr>
							<td align="center"><u><b>Operator's Name & Signature</b></u></td>
							</tr>
							<tr>
								<td><u><b>Generated By</b></u></td>
								<td><u><b>Updated By</b></u></td>
							</tr>
							<tr>
								<td><%=genBy%> - <%=df.format(genDate)%></td>
								<td><%=updatedBy%> - <%=updatedDate%></td>
							</tr>
						</table>
						</td>
					</tr>
					</table>
				</body>	