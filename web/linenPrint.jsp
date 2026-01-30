<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%
			Utility util = Utility.getInstance();
%>
<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/jquery-1.8.3.js"></script>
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
		
		
	</style>
	<script type="text/javascript">
	<% int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }%>
		
		$( document ).ready(function() {
		
		//alert(window.opener.document.getElementById('essMedId').value);
			document.getElementById('dateBox').innerHTML=window.opener.document.getElementById('dateBox').value;
			if(window.opener.document.getElementById('ChangedL1').checked){
				document.getElementById('aed').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT1').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL1').checked){
					document.getElementById('aed').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT1').value;
				}else{
					document.getElementById('aed').innerHTML=window.opener.document.getElementById('ChangedLT1').value;
				}
			}
			//document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('Nebulization').value;
			if(window.opener.document.getElementById('ChangedL2').checked){
				document.getElementById('Nebulization').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT2').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL2').checked){
					document.getElementById('Nebulization').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT2').value;
				}else{
					document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('ChangedLT2').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			if(window.opener.document.getElementById('ChangedL3').checked){
				document.getElementById('Cardiac').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT3').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL3').checked){
					document.getElementById('Cardiac').innerHTML="Not Chnaged,"+window.opener.document.getElementById('ChangedLT3').value;
				}else{
					document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('ChangedLT3').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			//document.getElementById('Steam').innerHTML=window.opener.document.getElementById('Steam').value;
			if(window.opener.document.getElementById('ChangedL10').checked){
				document.getElementById('Steam').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT10').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL10').checked){
					document.getElementById('Steam').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT10').value;
				}else{
					document.getElementById('Steam').innerHTML=window.opener.document.getElementById('ChangedLT10').value;
				}
			}
			//document.getElementById('Suction').innerHTML=window.opener.document.getElementById('Suction').value;
			if(window.opener.document.getElementById('ChangedL4').checked){
				document.getElementById('Suction').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT4').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL4').checked){
					document.getElementById('Suction').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT4').value;
				}else{
					document.getElementById('Suction').innerHTML=window.opener.document.getElementById('ChangedLT4').value;
				}
			}
			//document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('Glucometer').value;
			if(window.opener.document.getElementById('Changed5').checked){
				document.getElementById('Glucometer').innerHTML="Changed,"+window.opener.document.getElementById('Changed12').value;
			}else{
				
				if(window.opener.document.getElementById('Not_Changed5').checked){
					document.getElementById('Glucometer').innerHTML="Not Changed,"+window.opener.document.getElementById('Changed12').value;
				}else{
					document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('Changed12').value;
				}
			}
			//document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('Laryngoscope').value;
			if(window.opener.document.getElementById('Changed6').checked){
				document.getElementById('Laryngoscope').innerHTML="Changed,"+window.opener.document.getElementById('Changed13').value;
			}else{
				
				if(window.opener.document.getElementById('Not_Changed6').checked){
					document.getElementById('Laryngoscope').innerHTML="Not Changed,"+window.opener.document.getElementById('Changed13').value;
				}else{
					document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('Changed13').value;
				}
			}
			//document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('Weighing').value;
			if(window.opener.document.getElementById('Changed7').checked){
				document.getElementById('Weighing').innerHTML="Changed,"+window.opener.document.getElementById('Changed14').value;
			}else{
				
				if(window.opener.document.getElementById('Not_Changed7').checked){
					document.getElementById('Weighing').innerHTML="Not Changed,"+window.opener.document.getElementById('Changed14').value;
				}else{
					document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('Changed14').value;
				}
			}
			//document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('Oximeter').value;
			if(window.opener.document.getElementById('ChangedL17').checked){
				document.getElementById('Oximeter').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT17').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL17').checked){
					document.getElementById('Oximeter').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT17').value;
				}else{
					document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('ChangedLT17').value;
				}
			}
			//document.getElementById('Portable').innerHTML=window.opener.document.getElementById('Portable').value;
			if(window.opener.document.getElementById('ChangedL8').checked){
				document.getElementById('Portable').innerHTML="Changed,"+window.opener.document.getElementById('ChangedLT8').value;
			}else{
				
				if(window.opener.document.getElementById('Not_ChangedL8').checked){
					document.getElementById('Portable').innerHTML="Not Changed,"+window.opener.document.getElementById('ChangedLT8').value;
				}else{
					document.getElementById('Portable').innerHTML=window.opener.document.getElementById('ChangedLT8').value;
				}
			}
			
			document.getElementById('nursingOfficer').innerHTML=window.opener.document.getElementById('temBox').value;
			document.getElementById('cmoMd').innerHTML=window.opener.document.getElementById('temBox1').value;
			
		});
		
		
		
	</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper1">
				<form>
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
							<tr>
							<br><table id="receiptWithlogoTbl"width="100%">
								<td width="100%"><div align="left">
						        <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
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
												<u><h3 id="mainTitle">Linen Changing Register</h3> </u>   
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
															<fieldset class="step"> <legend>Manual Trauma Care Trolley</legend> </fieldset>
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
															<fieldset class="step"> <legend>Emergency Bed 1</legend> </fieldset>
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
															<fieldset class="step"> <legend>Emergency Bed 2</legend> </fieldset>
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
														<td valign="top" width="25%"><fieldset class="step"> <legend valign="top">Doctor Exam Table	</legend> </fieldset></td>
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
															<fieldset class="step"> <legend>Recovery Bed 1</legend> </fieldset>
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
															<fieldset class="step"> <legend>Recovery Bed 2</legend> </fieldset>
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
															<fieldset class="step"> <legend>OHC Trolley Stretcher	</legend> </fieldset>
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
															<fieldset class="step"> <legend>Ambulance Stretcher</legend> </fieldset>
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
															<fieldset class="step"> <legend>Any Other</legend> </fieldset>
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
															<fieldset class="step"> <legend>Remarks</legend> </fieldset>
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
										<tr id="persRow">
											<td>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Changed By</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="nursingOfficer" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Nsg. Supervisor Sign	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="cmoMd" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
						</tbody>
						
					</table>
<table>
				<!--<tfoot>
					<td width="100%"><div align="left" id="footer">
										<% if(selectedLoc==1001){%>
										<img  align="left" src="images/pdf/MRPL-Footer.jpg" style="margin:5px  5px 0; width:100%;">
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Footer.jpg" style="margin:5px  5px 0; width:100%;">
										<%}%></div></td>
					</tfoot> -->
					</table>					
					
				</form>
			</div>
		</div>
	</body>
</html> 