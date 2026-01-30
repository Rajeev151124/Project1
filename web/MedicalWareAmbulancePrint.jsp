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
		<%int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }%>
		function onLoad()
		{	
		//alert(window.opener.document.getElementById('essMedId').value);
			document.getElementById('dateBox').innerHTML=window.opener.document.getElementById('mwaDate').value;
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
			if(window.opener.document.getElementById('OKL13').checked){
				document.getElementById('steelBasin').innerHTML="Okay,"+window.opener.document.getElementById('okLT13').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL13').checked){
					document.getElementById('steelBasin').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT13').value;
				}else{
					document.getElementById('steelBasin').innerHTML=window.opener.document.getElementById('okLT13').value;
				}
			}
			//Gopi  print logic starts
			if(window.opener.document.getElementById('OKL14').checked){
				document.getElementById('a1').innerHTML="Okay,"+window.opener.document.getElementById('okLT14').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL14').checked){
					document.getElementById('a1').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT14').value;
				}else{
					document.getElementById('a1').innerHTML=window.opener.document.getElementById('okLT14').value;
				}
			}
			if(window.opener.document.getElementById('OKL15').checked){
				document.getElementById('a2').innerHTML="Okay,"+window.opener.document.getElementById('okLT15').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL15').checked){
					document.getElementById('a2').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT15').value;
				}else{
					document.getElementById('a2').innerHTML=window.opener.document.getElementById('okLT15').value;
				}
			}
			if(window.opener.document.getElementById('OKL16').checked){
				document.getElementById('steelBasin').innerHTML="Okay,"+window.opener.document.getElementById('okLT16').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL16').checked){
					document.getElementById('a3').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT16').value;
				}else{
					document.getElementById('a3').innerHTML=window.opener.document.getElementById('okLT16').value;
				}
			}
			if(window.opener.document.getElementById('OKL17').checked){
				document.getElementById('a4').innerHTML="Okay,"+window.opener.document.getElementById('okLT17').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL17').checked){
					document.getElementById('a4').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT17').value;
				}else{
					document.getElementById('a4').innerHTML=window.opener.document.getElementById('okLT17').value;
				}
			}
			if(window.opener.document.getElementById('OKL18').checked){
				document.getElementById('a5').innerHTML="Okay,"+window.opener.document.getElementById('okLT18').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL18').checked){
					document.getElementById('a5').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT18').value;
				}else{
					document.getElementById('a5').innerHTML=window.opener.document.getElementById('okLT18').value;
				}
			}
			if(window.opener.document.getElementById('OKL19').checked){
				document.getElementById('a6').innerHTML="Okay,"+window.opener.document.getElementById('okLT19').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL19').checked){
					document.getElementById('a6').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT19').value;
				}else{
					document.getElementById('a6').innerHTML=window.opener.document.getElementById('okLT19').value;
				}
			}
			if(window.opener.document.getElementById('OKL20').checked){
				document.getElementById('a7').innerHTML="Okay,"+window.opener.document.getElementById('okLT20').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL20').checked){
					document.getElementById('a7').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT20').value;
				}else{
					document.getElementById('a7').innerHTML=window.opener.document.getElementById('okLT20').value;
				}
			}
			if(window.opener.document.getElementById('OKL21').checked){
				document.getElementById('a8').innerHTML="Okay,"+window.opener.document.getElementById('okLT21').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL21').checked){
					document.getElementById('a8').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT21').value;
				}else{
					document.getElementById('a8').innerHTML=window.opener.document.getElementById('okLT21').value;
				}
			}
			if(window.opener.document.getElementById('OKL22').checked){
				document.getElementById('a9').innerHTML="Okay,"+window.opener.document.getElementById('okLT22').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL22').checked){
					document.getElementById('a9').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT22').value;
				}else{
					document.getElementById('a9').innerHTML=window.opener.document.getElementById('okLT22').value;
				}
			}
			if(window.opener.document.getElementById('OKL23').checked){
				document.getElementById('a10').innerHTML="Okay,"+window.opener.document.getElementById('okLT23').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL23').checked){
					document.getElementById('a10').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT23').value;
				}else{
					document.getElementById('a10').innerHTML=window.opener.document.getElementById('okLT23').value;
				}
			}
			if(window.opener.document.getElementById('OKL24').checked){
				document.getElementById('a11').innerHTML="Okay,"+window.opener.document.getElementById('okLT24').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL24').checked){
					document.getElementById('a11').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT24').value;
				}else{
					document.getElementById('a11').innerHTML=window.opener.document.getElementById('okLT24').value;
				}
			}
			if(window.opener.document.getElementById('OKL25').checked){
				document.getElementById('a12').innerHTML="Okay,"+window.opener.document.getElementById('okLT25').value;
			}else{
				
				if(window.opener.document.getElementById('Not_OkL25').checked){
					document.getElementById('a12').innerHTML="Not Okay,"+window.opener.document.getElementById('okLT25').value;
				}else{
					document.getElementById('a12').innerHTML=window.opener.document.getElementById('okLT25').value;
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
			
			document.getElementById('ambulanceDriver').innerHTML=window.opener.document.getElementById('nOfficer').value;
			document.getElementById('medicalOfficer').innerHTML=window.opener.document.getElementById('mOfficer').value;
			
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
												<u><h3 id="mainTitle">Medical Ware In Ambulance</h3> </u>   
											</td>
										</tr>
										<tr id="ccRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Medical Ware Date</legend> </fieldset>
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
															<fieldset class="step"> <legend>Oxygen cylinder, Flow meter, humidifier, face mask</legend> </fieldset>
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
															<fieldset class="step"> <legend>AMBU Bag</legend> </fieldset>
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
															<fieldset class="step"> <legend>Suction Apparatus</legend> </fieldset>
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
														<td valign="top" width="25%"><fieldset class="step"> <legend valign="top">Dressing Materials</legend> </fieldset></td>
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
															<fieldset class="step"> <legend>Water Gel Blanket	</legend> </fieldset>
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
															<fieldset class="step"> <legend>Stretcher(2)</legend> </fieldset>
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
															<fieldset class="step"> <legend>Crape Bandage / Splint	</legend> </fieldset>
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
															<fieldset class="step"> <legend>Spine Board / Cervical Collar</legend> </fieldset>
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
															<fieldset class="step"> <legend>Torch</legend> </fieldset>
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
															<fieldset class="step"> <legend>Drinking Water 5 Liters</legend> </fieldset>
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
															<fieldset class="step"> <legend>Blanket, Sheets, Pillow, Towel</legend> </fieldset>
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
										<tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Steel Basin, Urinals, Bed Pan	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="steelBasin" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<!--Gopi -->
										<tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>First Aid Box	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a1" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>BP Apparatus & Stethoscope	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a2" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Hydrocortisone	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a3" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Avil	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a4" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr><tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Inj. Adrinalline</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a5" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr><tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Inj. Atropine</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a6" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Dexamethasone	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a7" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Emeset	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a8" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Diazepam	</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a9" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Inj. Fortwin</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a10" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>IV Fluids DNS, NS. RL 25% Dextrose, 5D</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a11" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>IV Cannula, Scalp Vein Set</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="a12" style="border-spacing:0px;" width="100%">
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
															<fieldset class="step"> <legend>Nursing Officer</legend> </fieldset>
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
					
				</form>
			</div>
		</div>
	</body>
</html> 