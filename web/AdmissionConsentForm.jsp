<%@page import="com.cgsl.neura.utility.Utility"%>
<%Utility util = Utility.getInstance();%>

<head>
		<style>
		 fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:3px;}
		 
		 .second_div {
		left: 1em;
		position: relative;
		top: 2.3em;
		}
		 .a{
		 width:65em;
		 font-size:20px;
		 }
		 p{
			font-size:20px; 
			text-align:justify;
			text-justify:inter-word;
		 }
		 div p{
			position:relative;
			left:85px;
		 }
		
		 @media print {
    p {
        font-size: 2em;
		padding-top:10px;
    }
	}
		.wrapword {
				    white-space: -moz-pre-wrap !important;  /* Mozilla, since 1999 */
				    white-space: -webkit-pre-wrap;          /* Chrome & Safari */ 
				    white-space: -pre-wrap;                 /* Opera 4-6 */
				    white-space: -o-pre-wrap;               /* Opera 7 */
				    white-space: pre-wrap;                  /* CSS3 */
				    word-wrap: break-word;                  /* Internet Explorer 5.5+ */
				    word-break: break-all;
				    white-space: normal;
				} 
		</style>
		
		<script>
			window.onload = function() {
				window.print();
			}
		</script>	
</head>

	<body>	
		<table width="100%" style="display;">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="90%" align="left"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
		<div style="text-align:center;font-size:28px;"><b>ADMISSION CONSENT FORM</b></div>
		<%-- <p >&nbsp;&nbsp;&nbsp;&nbsp;I ______________________________________ do hereby give full consent, knowingly, for any diagnostic, therapeutic or operative procedure to be performed on me/my patient by the Doctors / Nurses or any medical personnel of <%=util.getHospitals()%>. I have been explained, in a language that is clearly understood by me, the procedures to be performed on me / my patient in my full conscious state.  I fully understand the result / risk of such procedures including any form of anaesthesia, as deemed fit by the doctors in this hospital. I shall not hold responsible the hospital, doctors or any staff of the hospital responsible for any consequences arising out of hand in the course of such operation, administration of anaesthesia / drugs or of any investigation / treatment applied to myself / my patient. </p>
		<br><br><br>
		<div>
		<p style="text-align: justify;">I have also been explained regarding the financial implications (in details) and hereby, agree to pay all bills (as and when required / asked for) before discharge of my patient.</P>
		<p style="text-align: justify;">I also agree to make the initial deposit and give my consent to following:</P>
		<p style="text-align: justify;">(i).   Any deposit required to be made as and when on demand or on interim basis, in addition to the initial deposit.</p>	
		<p style="text-align: justify;">(ii).  Any due amount, during emergency admission shall be paid by me within 12 hours of admission.</p>
		<p style="text-align: justify;">(iii). The patient and the guardian are jointly and separately liable for payment of all bills.</p>
		<p style="text-align: justify;">(iv).  I do hereby give my full consent to carry out Serology Investigations by <%=util.getHospitals()%> and / any Interventional or Surgical Procedures on me/my patient.</p>
		<p style="text-align: justify;">(v).   For all surgical operation cases FULL ADVANCE DEPOSIT is mandatory.</p>
		<p style="text-align: justify;">1.     I am liable to deposit copies of my and my patient valid ID proof during admission.</p>
		<p style="text-align: justify;">2.     Patient parties are only allowed upstairs during the Visiting Hours specified by <%=util.getHospitals()%> Management.The Nos. of people are also restricted as per Hospital policy and/of the instruction of the treating consultant.</p>
		<p style="text-align: justify;">3.     Hospital will not be responsible for any loss of valuables belonging to the patient.</p>
		</div><br><br> --%>
		 <br><br>
		
		<table width='100%'>
			<tbody>
				<tr width='100%'><div style="width:100%;font-size:25px;" class="wrapword">&nbsp;&nbsp;&nbsp;&nbsp;I ______________________________________ do hereby give full consent, knowingly, for any diagnostic, therapeutic or operative procedure to be performed on me/my patient by the Doctors / Nurses or any medical personnel of <%=util.getHospitals()%>. I have been explained, in a language that is clearly understood by me, the procedures to be performed on me / my patient in my full conscious state.  I fully understand the result / risk of such procedures including any form of anaesthesia, as deemed fit by the doctors in this hospital. I shall not hold responsible the hospital, doctors or any staff of the hospital responsible for any consequences arising out of hand in the course of such operation, administration of anaesthesia / drugs or of any investigation / treatment applied to myself / my patient. <o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">I have also been explained regarding the financial implications (in details) and hereby, agree to pay all bills (as and when required / asked for) before discharge of my patient.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">I also agree to make the initial deposit and give my consent to following:<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">(i).   Any deposit required to be made as and when on demand or on interim basis, in addition to the initial deposit.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">(ii).  Any due amount, during emergency admission shall be paid by me within 12 hours of admission.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">(iii). The patient and the guardian are jointly and separately liable for payment of all bills.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">(iv).  I do hereby give my full consent to carry out Serology Investigations by <%=util.getHospitals()%> and / any Interventional or Surgical Procedures on me/my patient.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">(v).   For all surgical operation cases FULL ADVANCE DEPOSIT is mandatory.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">1.     I am liable to deposit copies of my and my patient valid ID proof during admission.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">2.     Patient parties are only allowed upstairs during the Visiting Hours specified by <%=util.getHospitals()%> Management.The Nos. of people are also restricted as per Hospital policy and/of the instruction of the treating consultant.<o:p></o:p></div></tr>
				<tr width='100%'><br><br><br><div style="width:100%;font-size:25px;" class="wrapword">3.     Hospital will not be responsible for any loss of valuables belonging to the patient.<o:p></o:p></div></tr>
				<tr>
					<td width='33.3%'><br><br><br>
						<div style="width:100%;text-align:center;">_____________________________________<o:p></o:p></div>
						<div style="width:100%;text-align:center;">Signature of Next Kin / Guardian/Party responsible for making payment<o:p></o:p></div>
						<!-- <div style="clear:both"></div> -->
					</td>
					<td width='33.3%'>
						<div style="width:100%;text-align:center;">_____________________________________<o:p></o:p></div>
						<div style="width:100%;text-align:center;">Signature of Patient<o:p></o:p></div>
					</td>
					<td width='33.3%'>
						<div style="width:100%;text-align:center;">_____________________________________<o:p></o:p></div>
						<div style="width:100%;text-align:center;">Signature of EMO / Admitting Officer Party responsible<o:p></o:p></div>
					</td>
				</tr>
			</tbody>
		</table>
		<!-- <br><br><br><br>
		<div class="a">
			<div class="second_div" style="font-size:35px;">_____________________________________&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;___________________&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;_________________________________________</div>
			<div class="second_div" style="font-size:35px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Signature of Next Kin / Guardian/ &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbspSignature of Patient &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Signature of EMO / Admitting Officer Party responsible<br>&nbsp;&nbsp;&nbsp;&nbsp;Party responsible for making payment</div>
		</div><br><br><br><br> -->
	</body>