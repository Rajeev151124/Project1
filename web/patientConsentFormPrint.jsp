<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<% String patientFullname	=	"";
 if(request.getParameter("patientFullname") != null){
		patientFullname	=	request.getParameter("patientFullname");
   } %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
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
	/*	div.options{
			height:24px;
			width:80px;
			float:left;
		}
		div.options > label > input {
			visibility: hidden;
		}
		div.options > label {
			display: block;
			margin: 0 0 0 -20px;
			height: 20px;
			width: 100px;
		}
		div.options > label > img {
			display: inline-block;
			padding: 0px;
			height:20px;
			width:40px;
			background: none;
			border: 2px solid #ccc;
			border-radius: 4px;
		}
		div.options > label > input:checked +img {  
			background: url(../images/onebit_34.png);
			background-repeat: no-repeat;
			background-position:center center;
			background-size:16px 16px;
		}
		div.options > label span{ 
			vertical-align:super;
		} */
		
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
		window.onload = function() {
			window.print();
		}
	</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper" style="margin: 5px;font-family: Cambria,Georgia,serif;">
			<table width="100%" style="display;">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
									<p style="text-align:center;background: #ccc;font-size:28px;"><b>Consent form for Admission</b></p>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<div style="font-family:'Times New Roman', Georgia, Serif;">
					<p style="text-align: justify;">
					
					I, voluntarily consent for my patient<span width="450px"><u>&nbsp;&nbsp;&nbsp;&nbsp;<%=patientFullname%>&nbsp;&nbsp;&nbsp;&nbsp;</u></span>,
					<span style="width:600px;"><u>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</u></span></br></p>
					<p style="text-align: justify;">Relation with the patient_____________________admission to <%=util.getHospitals()%>, Hyderabad and I hereby request </br> 
					and authorize the Hospital, the physicians and Medical Staff, the members of its house staff and Nursing Staff assisted by the employees of
					Hospitals to provide care.	
					</p>
					
					<ul type="disc">
					<li style="text-align: justify;">	I also here by authorize and direct <%=util.getHospitals()%>s and/or its representative having treated me to release
						government agencies, insurance carriers, or others who are financially payable for my hospitalization and medical care,
						all information needed to substantiate payment for such hospitalization and medical care and to permit representatives
						thereof to examine and make copies of all records relating to such care and treatment.
					</li>
					<li style="text-align: justify;">
						I have been explained about the approximation cost of treatment / package. I have also been explained that the cost of
						medical treatment depends on the number of days if hospitalization, area of hospitalization, investigations performed,
						drugs and consumables used, procedures and surgeries performed, professional free charged, nature of illness severity,
						severity of illness and variety of others factors.
					</li>
					<li style="text-align: justify;">
						I undertake full responsibility of clearing all dues payable to the hospital authorities during my / patient's stay here
						in case of any eventually occurring. I promise to arrange full payment of dues either by me or immediate legal heirs or
						others responsible for payment immediately. In event of my failure to clear off all dues to the hospital, at the time of
						my / patient's discharge, it shall be open to the hospital authorities to take civil and criminal action against me.
					</li>
					<li style="text-align: justify;">
						I release <%=util.getHospitals()%>s from responsibility of my valuables and belongings which I choose to keep at my beside or
						my person. The items include but are not limited to: Money, wallets, purses, jewellery, Mobile, Eye glasses, Clothing, Luggage, 
						Prosthesis like  artificial pumps, Hair pins, dentures etc.
					</li>
					<li style="text-align: justify;">
						I acknowledge that I have had an opportunity to discuss and understand my clarification of the above in the language that
						that I understand.
					</li>
									
					</ul>
					</br></br></br></br></br>
					
					<div style="border:2px solid #a1a1a1; padding:10px 40px 0px 40px; height:80px; width:20%;border-radius:25px; float:right; text-align:center;">Patient Label</div>
					
					<table width="100%" style="display;">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
					
					<div style="border:2px solid #a1a1a1; padding:10px 20px 0px 20px;margin: 20px 10px 0px 10px; width:90%;border-radius:25px; float:center; text-align:left;">I have been explained the following:</br></br>
					<tr>
						<!-- room CategoryCosts -->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="roomCategoryCosts" name="check" style="visibility: hidden;"/>
								<label for="roomCategoryCosts"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Room category and treatment costs / package (as applicable)</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- room Upgradation -->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="roomUpgradation" name="check" style="visibility: hidden;"/>
								<label for="roomUpgradation"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Room up gradation, charge difference to be paid</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Attendant policy -->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="attendantPolicy" name="check" style="visibility: hidden;"/>
								<label for="attendantPolicy"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Attendant policy</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Visiting hours explained -->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="visitingHoursExplained" name="check" style="visibility: hidden;"/>
								<label for="visitingHoursExplained"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Visiting hours explained (Children below 12 years are not allowed as visitors)</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Double occupancy policy -->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="doubleOccupancyPolicy" name="check" style="visibility: hidden;"/>
								<label for="doubleOccupancyPolicy"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Double occupancy policy</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Hospital patient guide book issued-->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="hospitalPatientGuideBookIssued" name="check" style="visibility: hidden;"/>
								<label for="hospitalPatientGuideBookIssued"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Hospital patient guide book issued</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Attendant pass, issued-->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="attendantPassIssued" name="check" style="visibility: hidden;"/>
								<label for="attendantPassIssued"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Attendant pass, issued</td>
							</tr>
						</table>
					</tr>
					<tr>
						<!-- Eligibility and Non Eligibility of Health Insurance Schemes-->
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="eligibilityAndNonEligibility" name="check" style="visibility: hidden;"/>
								<label for="eligibilityAndNonEligibility"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Eligibility and Non Eligibility of Health Insurance Schemes</td>
							</tr>
						</table>
					</tr>
					
					<p style="margin-left: 100px;">________________________________</p> 
					<p style="margin-left: 100px;">________________________________</p> 
					<p style="margin-left: 100px;">________________________________</p> 
					</div>	<br />
					
					<table style="margin: 0px 20px 0px 20px;">
					<tr width="100%">
					<td width="50%" height="20" >Patient Sign:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 240px;">&nbsp;</div></td>
					<td width="30%">Date/Time:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 70px;">&nbsp;</div></td>
					 
				  </tr>
				  <tr width="100%">
					<td width="50%" height="20" >Guardian / Attendant Sign:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 160px;">&nbsp;</div></td>
					<td width="30%">Date/Time:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 70px;">&nbsp;</div></td>
					
				  </tr>
				  <tr width="100%">
					<td height="20" width="50%">Admission Personnel Sign:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 60px;">&nbsp;</div>
						Emp Code:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 45px;">&nbsp;</div></td>
					<td width="30%">Date/Time:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 70px;">&nbsp;</div></td>
				  </tr>
				</table>
				<table style="margin: 0px 20px 0px 20px;">
				<tr width="100%">
					<td width="45%">Initial Deposit collected:
						<div style="border-bottom:1px solid #000000; display: inline-block;width: 100px;">&nbsp;</div>by
					</td>
					<td width="10%">
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="cash" name="check" style="visibility: hidden;"/>
								<label for="cash"></label>
								</div>
								</td>
								<td style="padding-left: 50px;padding-top: 10px;">Cash</td>
							</tr>
						</table>
					</td>
					<td width="25%">
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="creditOrDebit" name="check" style="visibility: hidden;"/>
								<label for="creditOrDebit"></label>
								</div>
								</td>
								<td style="padding-left: 50px;padding-top: 10px;">Credit / Debit Card</td>
							</tr>
						</table>
					</td>
					
				</tr>
				  
				<tr width="50%">
					<td width="15%">
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="creditLetter" name="check" style="visibility: hidden;"/>
								<label for="creditLetter"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Credit letter</td>
							</tr>
						</table>
					</td>
					<td width="25%">
						<table>
							<tr>
								<td>
								<div class="squaredFour">
								<input type="checkbox" value="None" id="insurance" name="check" style="visibility: hidden;"/>
								<label for="insurance"></label>
								</div>
								</td>
								<td style="padding-left: 60px;padding-top: 10px;">Insurance</td>
							</tr>
						</table>
					</td>
				</tr>
				</table>					
				</div>
			</form>
			</div>
        </div>		
	</body>