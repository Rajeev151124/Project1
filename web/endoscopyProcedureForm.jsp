<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Date d = new Date();
	String patientFullname	=	"";
	if(request.getParameter("patientFullname") != null){
		patientFullname	=	request.getParameter("patientFullname");
	} 
	%>
	<head>
		<style>
		body{
			margin:0px auto;
			/*width:880px;*/
		}
		/* fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:3px;}*/
		 ul{
			margin:0px;
			padding:0px;
		 }
		ul li{
			padding:0px;
			margin:0px;
			font-size:12pt;
			list-style:none;
			text-align:justify;
		}
		ul li.1 {
			list-style-type: square; !impotant
		}
		
		</style>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
			$('#print').live('click', function (event) {
				$('#print').hide();
				$('li.1').hide();
				$('li.2').hide();
				$('li.3').hide();
				$('li.4').hide();
				$('li.5').hide();
				$('li.6').hide();
				if(document.getElementById('colonoscopy').checked ||document.getElementById('egd').checked ||document.getElementById('sigmoidoscopy').checked ){
					$('li.1').show();
					$('li.2').show();
					$('li.3').show();
				}if(document.getElementById('ercp').checked || document.getElementById('eus').checked){
					$('li.1').show();
					$('li.2').show();
					$('li.3').show();
					$('li.4').show();
					$('li.5').show();
				}if(document.getElementById('manometry').checked){
					$('li.1').show();
					$('li.2').show();
				}
				if(document.getElementById('capsuleEndoscopy').checked){
					$('li.1').show();
					$('li.6').show();
				}
				window.print();
			});
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#print').hide();
					$('li.1').hide();
					$('li.2').hide();
					$('li.3').hide();
					$('li.4').hide();
					$('li.5').hide();
					$('li.6').hide();
					if(document.getElementById('colonoscopy').checked ||document.getElementById('egd').checked ||document.getElementById('sigmoidoscopy').checked ){
						$('li.1').show();
						$('li.2').show();
						$('li.3').show();
					}if(document.getElementById('ercp').checked || document.getElementById('eus').checked){
						$('li.1').show();
						$('li.2').show();
						$('li.3').show();
						$('li.4').show();
						$('li.5').show();
					}if(document.getElementById('manometry').checked){
						$('li.1').show();
						$('li.2').show();
					}
					if(document.getElementById('capsuleEndoscopy').checked){
						$('li.1').show();
						$('li.6').show();
					}
				}
			});
		</script>	
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
             <!--   <img src="images/consentformforadmission.jpg" height="100" width="640">-->     
            </div>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<div>
					<ul type="disc">
					</br></br>
					</br></br>
					</br></br>
					<li>
					<b>DISCLOSURE OF PROCEDURAL REACTION</b></br></br>
					<b>Endoscopic Procedures</b></br></br>
					Procedures</br></br>

					<input type="checkBox" id="egd">1). EGD</br>
					<input type="checkBox" id="colonoscopy">2). Colonoscopy</br>
					<input type="checkBox" id="sigmoidoscopy">3). Sigmoidoscopy</br>
					<input type="checkBox" id="ercp">4). ERCP</br>
					<input type="checkBox" id="eus">5). EUS</br>
					<input type="checkBox" id="manometry">6). Manometry</br>
					<input type="checkBox" id="capsuleEndoscopy">7). Capsule Endoscopy</br></br>

					Complications</br></br></li>

					<li class="1" style="list-style-type: square;">Bleeding, Gaseous Distention, Perforation</br></li>
					<li class="2" style="list-style-type: square;">Aspiration, Phlebitis, Infection</br></li>
					<li class="3" style="list-style-type: square;">Sedation related, hematoma, Pneumomediastenum/ Pneumoperitoneum</br></li>
					<li class="4" style="list-style-type: square;">Impaction of therapeutic devices like balloon, basket, etc</br></li>
					<li class="5" style="list-style-type: square;">Pancreatitis, cholangitis, Cholecystitis.</br></li>
					<li class="6" style="list-style-type: square;">Pain abdomen, impaction of capsule requiring surgery.</li></br></br>
					<li>
					Remarks</br>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 815px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 815px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 815px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					</li>
					<li>
					</br>
					I acknowledge that I have had an opportunity to discuss and understand this procedure, as stated above, 
					with my physician or physician designee, 
					and hereby consent to this procedure.</br>
					Patient Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf.format(d)%></div></br></br>
					Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 250px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 315px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf.format(d)%></div>
					Thumb impression:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> </br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf.format(d)%></div></br></br>
					Patient Guardian / Attendant / Surrogate:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					</br></br>
					The Patient is unable of consent because:  __________________ and I   _____________________________  (Name/ Relationship to the patient), 
					therefore for the patient I acknowledge that I have had an opportunity to discuss and understand this procedure, 
					as stated above, with my physician or physician designee, and hereby consent to this procedure.</br></br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 316px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf.format(d)%></div>
					Thumb impression <div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> </br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf.format(d)%></div></br></br>
					</br></br></br>
					</li>
					<li><span style="float:right;">
						<input type="button" name="print" id="print" value="Print"></span>
					</li>
					
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>