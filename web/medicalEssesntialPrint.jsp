<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%
			Utility util = Utility.getInstance();
%>
<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/jquery-1.8.3.js">
	<%int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  } %>
	</script>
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
		
		function onLoad()
		{	
		//alert(window.opener.document.getElementById('essMedId').value);
			document.getElementById('dateBox').innerHTML=window.opener.document.getElementById('dateBox').value;
			if(window.opener.document.getElementById('OKL1').checked){
				document.getElementById('aed').innerHTML="Okay,"+window.opener.document.getElementById('aed').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL1').checked){
					document.getElementById('aed').innerHTML="Not Okay,"+window.opener.document.getElementById('aed').value;
				}else{
					document.getElementById('aed').innerHTML=window.opener.document.getElementById('aed').value;
				}
			}
			//document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('Nebulization').value;
			if(window.opener.document.getElementById('OKL2').checked){
				document.getElementById('Nebulization').innerHTML="Okay,"+window.opener.document.getElementById('Nebulization').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL2').checked){
					document.getElementById('Nebulization').innerHTML="Not Okay,"+window.opener.document.getElementById('Nebulization').value;
				}else{
					document.getElementById('Nebulization').innerHTML=window.opener.document.getElementById('Nebulization').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			if(window.opener.document.getElementById('OKL4').checked){
				document.getElementById('Cardiac').innerHTML="Okay,"+window.opener.document.getElementById('Cardiac').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL4').checked){
					document.getElementById('Cardiac').innerHTML="Not Okay,"+window.opener.document.getElementById('Cardiac').value;
				}else{
					document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
				}
			}
			//document.getElementById('Cardiac').innerHTML=window.opener.document.getElementById('Cardiac').value;
			//document.getElementById('Steam').innerHTML=window.opener.document.getElementById('Steam').value;
			if(window.opener.document.getElementById('OKL5').checked){
				document.getElementById('Steam').innerHTML="Okay,"+window.opener.document.getElementById('Steam').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL5').checked){
					document.getElementById('Steam').innerHTML="Not Okay,"+window.opener.document.getElementById('Steam').value;
				}else{
					document.getElementById('Steam').innerHTML=window.opener.document.getElementById('Steam').value;
				}
			}
			//document.getElementById('Suction').innerHTML=window.opener.document.getElementById('Suction').value;
			if(window.opener.document.getElementById('OKL6').checked){
				document.getElementById('Suction').innerHTML="Okay,"+window.opener.document.getElementById('Suction').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL6').checked){
					document.getElementById('Suction').innerHTML="Not Okay,"+window.opener.document.getElementById('Suction').value;
				}else{
					document.getElementById('Suction').innerHTML=window.opener.document.getElementById('Suction').value;
				}
			}
			//document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('Glucometer').value;
			if(window.opener.document.getElementById('OKL7').checked){
				document.getElementById('Glucometer').innerHTML="Okay,"+window.opener.document.getElementById('Glucometer').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL7').checked){
					document.getElementById('Glucometer').innerHTML="Not Okay,"+window.opener.document.getElementById('Glucometer').value;
				}else{
					document.getElementById('Glucometer').innerHTML=window.opener.document.getElementById('Glucometer').value;
				}
			}
			//document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('Laryngoscope').value;
			if(window.opener.document.getElementById('OKL8').checked){
				document.getElementById('Laryngoscope').innerHTML="Okay,"+window.opener.document.getElementById('Laryngoscope').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL8').checked){
					document.getElementById('Laryngoscope').innerHTML="Not Okay,"+window.opener.document.getElementById('Laryngoscope').value;
				}else{
					document.getElementById('Laryngoscope').innerHTML=window.opener.document.getElementById('Laryngoscope').value;
				}
			}
			//document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('Weighing').value;
			if(window.opener.document.getElementById('OKL9').checked){
				document.getElementById('Weighing').innerHTML="Okay,"+window.opener.document.getElementById('Weighing').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL9').checked){
					document.getElementById('Weighing').innerHTML="Not Okay,"+window.opener.document.getElementById('Weighing').value;
				}else{
					document.getElementById('Weighing').innerHTML=window.opener.document.getElementById('Weighing').value;
				}
			}
			//document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('Oximeter').value;
			if(window.opener.document.getElementById('OKL10').checked){
				document.getElementById('Oximeter').innerHTML="Okay,"+window.opener.document.getElementById('Oximeter').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL10').checked){
					document.getElementById('Oximeter').innerHTML="Not Okay,"+window.opener.document.getElementById('Oximeter').value;
				}else{
					document.getElementById('Oximeter').innerHTML=window.opener.document.getElementById('Oximeter').value;
				}
			}
			//document.getElementById('Portable').innerHTML=window.opener.document.getElementById('Portable').value;
			if(window.opener.document.getElementById('OKL11').checked){
				document.getElementById('Portable').innerHTML="Okay,"+window.opener.document.getElementById('Portable').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL11').checked){
					document.getElementById('Portable').innerHTML="Not Okay,"+window.opener.document.getElementById('Portable').value;
				}else{
					document.getElementById('Portable').innerHTML=window.opener.document.getElementById('Portable').value;
				}
			}
			//document.getElementById('Fumigator').innerHTML=window.opener.document.getElementById('Fumigator').value;
			if(window.opener.document.getElementById('OKL12').checked){
				document.getElementById('Fumigator').innerHTML="Okay,"+window.opener.document.getElementById('Fumigator').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL12').checked){
					document.getElementById('Fumigator').innerHTML="Not Okay,"+window.opener.document.getElementById('Fumigator').value;
				}else{
					document.getElementById('Fumigator').innerHTML=window.opener.document.getElementById('Fumigator').value;
				}
			}
			//document.getElementById('Autoclave').innerHTML=window.opener.document.getElementById('Autoclave').value;
			if(window.opener.document.getElementById('OKL13').checked){
				document.getElementById('Autoclave').innerHTML="Okay,"+window.opener.document.getElementById('Autoclave').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL13').checked){
					document.getElementById('Autoclave').innerHTML="Not Okay,"+window.opener.document.getElementById('Autoclave').value;
				}else{
					document.getElementById('Autoclave').innerHTML=window.opener.document.getElementById('Autoclave').value;
				}
			}
			//document.getElementById('Infra').innerHTML=window.opener.document.getElementById('Infra').value;
			if(window.opener.document.getElementById('OKL14').checked){
				document.getElementById('Infra').innerHTML="Okay,"+window.opener.document.getElementById('Infra').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL14').checked){
					document.getElementById('Infra').innerHTML="Not Okay,"+window.opener.document.getElementById('Infra').value;
				}else{
					document.getElementById('Infra').innerHTML=window.opener.document.getElementById('Infra').value;
				}
			}
			//document.getElementById('cylinder').innerHTML=window.opener.document.getElementById('cylinder').value;
			//alert(window.opener.document.getElementById('OKL15').checked);
			if(window.opener.document.getElementById('OKL15').checked){
				document.getElementById('cylinder').innerHTML="Okay,"+window.opener.document.getElementById('cylinder').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL15').checked){
					document.getElementById('cylinder').innerHTML="Not Okay,"+window.opener.document.getElementById('cylinder').value;
				}else{
					document.getElementById('cylinder').innerHTML=window.opener.document.getElementById('cylinder').value;
				}
			}
			//document.getElementById('Instrument').innerHTML=window.opener.document.getElementById('Instrument').value;
			if(window.opener.document.getElementById('OKL16').checked){
				document.getElementById('Instrument').innerHTML="Okay,"+window.opener.document.getElementById('Instrument').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL16').checked){
					document.getElementById('Instrument').innerHTML="Not Okay,"+window.opener.document.getElementById('Instrument').value;
				}else{
					document.getElementById('Instrument').innerHTML=window.opener.document.getElementById('Instrument').value;
				}
			}
			//document.getElementById('Resuscitation').innerHTML=window.opener.document.getElementById('Resuscitation').value;
			if(window.opener.document.getElementById('OKL17').checked){
				document.getElementById('Resuscitation').innerHTML="Okay,"+window.opener.document.getElementById('Resuscitation').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL17').checked){
					document.getElementById('Resuscitation').innerHTML="Not Okay,"+window.opener.document.getElementById('Resuscitation').value;
				}else{
					document.getElementById('Resuscitation').innerHTML=window.opener.document.getElementById('Resuscitation').value;
				}
			}
			//document.getElementById('Dressing').innerHTML=window.opener.document.getElementById('Dressing').value;
			if(window.opener.document.getElementById('OKL18').checked){
				document.getElementById('Dressing').innerHTML="Okay,"+window.opener.document.getElementById('Dressing').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL18').checked){
					document.getElementById('Dressing').innerHTML="Not Okay,"+window.opener.document.getElementById('Dressing').value;
				}else{
					document.getElementById('Dressing').innerHTML=window.opener.document.getElementById('Dressing').value;
				}
			}
			//document.getElementById('Remarks').innerHTML=window.opener.document.getElementById('Remarks').value;
			if(window.opener.document.getElementById('OKL19').checked){
				document.getElementById('Remarks').innerHTML="Okay,"+window.opener.document.getElementById('Remarks').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL19').checked){
					document.getElementById('Remarks').innerHTML="Not Okay,"+window.opener.document.getElementById('Remarks').value;
				}else{
					document.getElementById('Remarks').innerHTML=window.opener.document.getElementById('Remarks').value;
				}
			}
			document.getElementById('nursingOfficer').innerHTML=window.opener.document.getElementById('nursingOfficer').value;
			document.getElementById('cmoMd').innerHTML=window.opener.document.getElementById('cmoMd').value;
			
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
												<u><h3 id="mainTitle">Essential Medical Ware</h3> </u>   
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
															<fieldset class="step"> <legend>AED</legend> </fieldset>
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
															<fieldset class="step"> <legend>Nebulization machine</legend> </fieldset>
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
															<fieldset class="step"> <legend>Cardiac Monitor</legend> </fieldset>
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
														<td valign="top" width="25%"><fieldset class="step"> <legend valign="top">Steam inhaler</legend> </fieldset></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%"><table id ="Steam" style="border-spacing: 0px 0px;" width="100%"></table></td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="allergiesRow" style="display:none"; >
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Suction apparatus</legend> </fieldset>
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
															<fieldset class="step"> <legend>Glucometer Kit</legend> </fieldset>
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
															<fieldset class="step"> <legend>Laryngoscope</legend> </fieldset>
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
															<fieldset class="step"> <legend>Weighing Machine</legend> </fieldset>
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
															<fieldset class="step"> <legend>Pulse Oximeter</legend> </fieldset>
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
															<fieldset class="step"> <legend>Portable Oxygen kit</legend> </fieldset>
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
															<fieldset class="step"> <legend>Fumigator</legend> </fieldset>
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
															<fieldset class="step"> <legend>Autoclave</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Autoclave" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Infra Red lamp</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Infra" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Oxygen cylinder, flow meter, humidifier, face mask</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="cylinder" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												<table width="100%" id="othersMenstrualTbl" >
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Instrument sterilizer</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Instrument" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="obsRow">
											<td>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Resuscitation Kit</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Resuscitation" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Dressing, Suturing set</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Dressing" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Remarks</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="Remarks" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Nursing Officer</legend> </fieldset>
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
															<fieldset class="step"> <legend>CMO/MD</legend> </fieldset>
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