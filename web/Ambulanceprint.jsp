<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="java.util.Iterator"%>
<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<html>
	<head>	
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/jquery-1.8.3.js"></script>
	<%
			    String username 		 	=  ""; 
			 UserProfilesTbl user1	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			 username	=	util.getDoctorFullNameWithoutQualification(user1.getEmpDetailsTbl());
            
			
			long username1 = 0;
			if(user1!=null && !user1.equals("")){
				if(user1.getUserId()!=null && !user1.getUserId().equals("")){
					 username1 = user1.getEmpDetailsTbl().getEmployeeId();
				}
			}
			
			%>
	<style>
		@page 	{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 15mm 10mm 15mm 20mm; 
		}		
		body{
			font-family:Tahoma !important;
			font-size: 12px !important;
		}
		h3{
			font-size:18px;
		}
		
		#wrapper1 form legend {
			padding: 0px 0px 0px 0px;
			opacity:1;
			font-size: 14px;
			border-top:0px !important;
			background-color: transparent !important;
		}
		.prntHder {
			font-size: 14px !important;
			width: 40%;
		}
		.prntNml {
			font-family: Tahoma !important;	
			font-size: 13px !important;
			width: 40%;
		}
		.prntSign {
			font-size:13px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}
		.footer{
        position: absolute;
        bottom: 0;
        width: 100%;
    }
	.footer {
        position: fixed;
        bottom: 0;
        width: 100%;
    }
	.footer {
    position: fixed;
    bottom: 0;
    width: 100%;
    text-align: center;
    padding-top: 10px;
    padding-bottom: 10px;
    border-top: 2px solid #000;
    background-color: #fff;
    z-index: 1000;
}
@media print {
    .footer {
        position: absolute;
        bottom: 0;
        width: 100%;
        text-align: center;
        padding-top: 10px;
        padding-bottom: 10px;
        border-top: 2px solid #000;
        background-color: #fff; 
        z-index: 1000; 
    }
}
body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 0;
    height: 100%;
    display: flex;
    flex-direction: column;
}
.printByleft{
float: left;
    }
	</style>
	<script type="text/javascript">
		<% int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }%>
		function onLoad()
		{	
		//alert(window.opener.document.getElementById('essMedId').value);
			document.getElementById('dateBox').innerHTML=window.opener.document.getElementById('dateBox').value;
			if(window.opener.document.getElementById('OKL1').checked){
			
				document.getElementById('aed').innerHTML="Okay,"+window.opener.document.getElementById('okLT1').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL1').checked){
					document.getElementById('aed').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT1').value;
				}else{
					document.getElementById('aed').innerHTML=window.opener.document.getElementById('okLT1').value;
				}
			}
			//document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('Nebulization').value;
			if(window.opener.document.getElementById('OKL2').checked){
				document.getElementById('Nebulization').innerHTML="Okay,"+window.opener.document.getElementById('okLT2').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL2').checked){
					document.getElementById('Nebulization').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT2').value;
				}else{
					document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('okLT2').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			if(window.opener.document.getElementById('OKL4').checked){
				document.getElementById('Cardiac').innerHTML="Okay,"+window.opener.document.getElementById('okLT4').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL4').checked){
					document.getElementById('Cardiac').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT4').value;
				}else{
					document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('okLT4').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			//document.getElementById('Steam').innerHTML=window.opener.document.getElementById('Steam').value;
			if(window.opener.document.getElementById('OKL5').checked){
				document.getElementById('Steam').innerHTML="Okay,"+window.opener.document.getElementById('okLT5').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL5').checked){
					document.getElementById('Steam').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT5').value;
				}else{
					document.getElementById('Steam').innerHTML=window.opener.document.getElementById('okLT5').value;
				}
			}
			//document.getElementById('Suction').innerHTML=window.opener.document.getElementById('Suction').value;
			if(window.opener.document.getElementById('OKL6').checked){
				document.getElementById('Suction').innerHTML="Okay,"+window.opener.document.getElementById('okLT6').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL6').checked){
					document.getElementById('Suction').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT6').value;
				}else{
					document.getElementById('Suction').innerHTML=window.opener.document.getElementById('okLT6').value;
				}
			}
			//document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('Glucometer').value;
			if(window.opener.document.getElementById('OKL7').checked){
				document.getElementById('Glucometer').innerHTML="Okay,"+window.opener.document.getElementById('okLT7').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL7').checked){
					document.getElementById('Glucometer').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT7').value;
				}else{
					document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('okLT7').value;
				}
			}
			//document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('Laryngoscope').value;
			if(window.opener.document.getElementById('OKL8').checked){
				document.getElementById('Laryngoscope').innerHTML="Okay,"+window.opener.document.getElementById('okLT8').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL8').checked){
					document.getElementById('Laryngoscope').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT8').value;
				}else{
					document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('okLT8').value;
				}
			}
			//document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('Weighing').value;
			if(window.opener.document.getElementById('OKL9').checked){
				document.getElementById('Weighing').innerHTML="Okay,"+window.opener.document.getElementById('okLT9').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL9').checked){
					document.getElementById('Weighing').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT9').value;
				}else{
					document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('okLT9').value;
				}
			}
			//document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('Oximeter').value;
			if(window.opener.document.getElementById('OKL10').checked){
				document.getElementById('Oximeter').innerHTML="Okay,"+window.opener.document.getElementById('okLT10').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL10').checked){
					document.getElementById('Oximeter').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT10').value;
				}else{
					document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('okLT10').value;
				}
			}
			//document.getElementById('Portable').innerHTML=window.opener.document.getElementById('Portable').value;
			if(window.opener.document.getElementById('OKL11').checked){
				document.getElementById('Portable').innerHTML="Okay,"+window.opener.document.getElementById('okLT11').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL11').checked){
					document.getElementById('Portable').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT11').value;
				}else{
					document.getElementById('Portable').innerHTML=window.opener.document.getElementById('okLT11').value;
				}
			}
			//document.getElementById('Fumigator').innerHTML=window.opener.document.getElementById('Fumigator').value;
			if(window.opener.document.getElementById('OKL12').checked){
				document.getElementById('Fumigator').innerHTML="Okay,"+window.opener.document.getElementById('okLT12').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL12').checked){
					document.getElementById('Fumigator').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT12').value;
				}else{
					document.getElementById('Fumigator').innerHTML=window.opener.document.getElementById('okLT12').value;
				}
			}
			//remarks
			if(window.opener.document.getElementById('OKLR19').checked){
				document.getElementById('remarks').innerHTML="Okay,"+window.opener.document.getElementById('okLTR19').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkLR19').checked){
					document.getElementById('remarks').innerHTML="Not Okay,"+window.opener.document.getElementById('okLTR19').value;
				}else{
					document.getElementById('remarks').innerHTML=window.opener.document.getElementById('okLTR19').value;
				}
			}
			
			document.getElementById('ambulanceDriver').innerHTML=window.opener.document.getElementById('temBox').value;
			document.getElementById('medicalOfficer').innerHTML=window.opener.document.getElementById('temBox1').value;
			
		}
		
		
		
	</script>
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1">
				<form>
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
							<tr>
							<br><table id="receiptWithlogoTbl"width="100%">
								<td width="100%"><div align="left" id="innerOpdDiv">
								<% if(selectedLoc==1001){%>
										<img src="images/Print_logos/logoAndAddress.png" align="left" style="width:100%;height: 120px;" />
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Header.jpg" style="margin:5px  5px 0; width:100%;"><%}%></div></td>
								</table>
									
								</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td width="100%" colSpan="1">
									
									<table width="100%" cellpadding="0" cellspacing="12"><!--style="margin-top:10px;" -->
										<tr>
											<td align="center">
												<u><h3 id="mainTitle">Ambulance Condition Status Register</h3> </u>   
											</td>
										</tr>
										<tr id="ccRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Date</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="dateBox" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="illRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of Break (brake)System</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="aed" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="illRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of Emergency Siren/Horn</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Nebulization" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="painScoreRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of Battery</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Cardiac" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="examinationRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%"><fieldset class="step"> <legend valign="top">Condition of Head lights ,brake lights, indicator lights & tail lights</legend> </fieldset></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%"><table id ="Steam" style="border-spacing: 0px 0px;" width="100%"></table></td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="allergiesRow" >
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of Air pressure in the 4 tyres</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Suction" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="medicalRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of spare tyre</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Glucometer" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="surgRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Condition of wipers</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Laryngoscope" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="immunRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Diesel in tank full /half/quarter</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Weighing" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="famRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Engine Oil level/indicator</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Oximeter" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="persRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Water/coolant level in Radiator</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Portable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>AC</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Fumigator" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="medRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Remarks</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="remarks" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="occupRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Ambulance Driver</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="ambulanceDriver" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="menstRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Medical Officer</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="medicalOfficer" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												
											</td>
										</tr>
						</tbody>
						
					</table>	
					<table>
				<tfoot>
					<!-- <td width="100%">
					 <div align="left" id="footer">
										<% if(selectedLoc==1001){%>
										<img  align="left" src="images/pdf/MRPL-Footer.jpg" style="margin:5px  5px 0; width:100%;">
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Footer.jpg" style="margin:5px  5px 0; width:100%;">
										<%}%> 
					</div></td> -->
					<div class="footer">
					<div class="printByleft">Printed by :<%=username1%> - <%=username%></div>
					</div>
					</tfoot>
					</table>	
				</form>
			</div>
		</div>
	</body>
</html> 