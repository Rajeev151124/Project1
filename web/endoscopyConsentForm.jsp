<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%  Utility util	=	Utility.getInstance();
	String patientFullname	=	"";
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Date d = new Date();
	if(request.getParameter("patientFullname") != null){
		patientFullname	=	request.getParameter("patientFullname");
	}
	HttpSession userSession			=	request.getSession(false);
	UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
	String userBy				=	"";
	if(user.getEmpDetailsTbl()!=null){
		userBy = util.getDoctorFullName(user.getEmpDetailsTbl());
	}
	%>
	<head>
		<style>
		body{
			margin:0px auto;
			/*width:880px;*/
		}
		 /*fieldset{border:none;font-weight:bold;}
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
		</style>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
			$('#print').live('click', function (event) {
				$('#print').hide();
				$('li.A').hide();
				$('li.B').hide();
				$('li.C').hide();
				if(document.getElementById('withOut').checked){
					$('li.A').show();
				}if(document.getElementById('with').checked){
					$('li.B').show();
				}if(document.getElementById('generalAnesthesia').checked){
					$('li.C').show();
				}
				window.print();
			});
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#print').hide();
					$('li.A').hide();
					$('li.B').hide();
					$('li.C').hide();
					if(document.getElementById('withOut').checked){
						$('li.A').show();
					}if(document.getElementById('with').checked){
						$('li.B').show();
					}if(document.getElementById('generalAnesthesia').checked){
						$('li.C').show();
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
					<b>CONSENT FOR ANAESTHESIA GASTRO</b></br></br>
					I <div style="border-bottom:1px solid #000000; display: inline-block;width: 250px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=patientFullname%></div>
					acknowledge that my Doctors (Physician , Surgeon & Anesthesiologist)
					have explained to me in detail about my operation, diagnostic or therapeutic procedure. My doctor has explained
					the cost, risks of the procedure, advised me of alternative treatments, with the expected outcome and what could
					happen if my condition remains untreated in a language that I understand.</br>
					It has been explained to me that all forms of anesthesia involve some risks and no guarantees or promises 
					can be made concerning the results of my procedure of treatment. Although rare, unexpected severe complications 
					with anesthesia can occur and include the remote possibility of infection, bleeding, drug reactions, 
					blood clots loss of sensation, loss of limb function, paralysis, stroke, brain damage, heart attack or death. 
					I understand that these risks apply to all forms of anesthesia and that additional or specific risks have been
					identified below as they may apply to a specific type of anesthesia. I understand that the type(s) of Anesthesia
					service checked below will be used for my procedure and that the anesthesia technique to be used is determined by
					many factors including my physical condition, the type of procedure my doctor is to do, his or her preferences, 
					as well as my own desire. It has been explained to me that sometimes an anesthesia technique which involves the 
					use of local anesthetics, with or without sedation, may not succeed completely and therefore another technique
					may have to be used including general anesthesia.</br>
					</li>
					<li class="A">
					<input type="checkBox" id="withOut"/>A. Monitored Anesthesia without Sedation </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	 1. Expected Result - Measurement of vital signs, availability of anesthesia provider for
							 further intervention </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	 2. Technique - None </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	 3. Risks - Increase awareness anxiety and / or discomfort 
					</br></li>
					<li class="B">
					<input type="checkBox" id="with" />B.  Monitored Anesthesia with Sedation </br>
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 1.Expected Result - Reduced anxiety and pain, partial or total amnesia. </br>
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  2.Technique - Drug injected into the bloodstream, breathed in to lungs, or by other
							 routes producing a semi- conscious state. </br>
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 3. Risks - An unconscious state, depressed breathing, injury to blood vessels. 
					</br></li>
					<li class="C">
					<input type="checkBox" id="generalAnesthesia"/>C. General Anesthesia </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 1. Expected Result - Total unconscious state, possible placement of a tube into 
							 windpipe, or other device to secure airway. </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	 2. Technique - Drug injected into the bloodstream, breathed into the lungs, or by other
							 route, eg: IM(Intra Muscular) </br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	 3. Risks - Possibility of mouth or throat pain, hoarseness, injury to mouth or teeth,
							 awareness under anesthesia, injury to blood vessels, &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;aspirations, pneumonia </br>
					</br></li>
					<li>
						Patient Authorization:</br>
							I acknowledge that I have had an opportunity to discuss and understand this procedure, as stated above,
							with my anesthetist or his / her designees, and hereby consent to the use of the anesthesia discussed.</br></br>
						Patient Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf1.format(d)%></div></br></br>
					Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 250px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 315px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf1.format(d)%></div>
					Thumb impression <div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> </br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf1.format(d)%></div></br></br>
					Patient Guardian / Attendant / Surrogate
					</br></br>
						The patient is unable of consent because ___________________ and I ______________________ 
						(Name / Relationship to the patient), therefore for the patient I acknowledge that I have
						had an opportunity to discuss  and understand this procedure, as stated above, with my anesthetist
						or his / her designees, and hereby consent to the use of the anesthesia discussed.</br></br>

						Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 316px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf1.format(d)%></div>
					Thumb impression <div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> </br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=sdf1.format(d)%></div></br></br>
					</br></br></br>
					This note is electronically signed by<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=userBy%></div>
					</br></br>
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