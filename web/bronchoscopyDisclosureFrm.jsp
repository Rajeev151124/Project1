<%@page import="com.cgsl.neura.utility.Utility"%>
<%  Utility util = new Utility();
	String patientFullname	=	"";
	String procedureName	=	"";
	String doctorName	=	"";
	if(request.getParameter("patientFullname") != null){
		patientFullname	=	request.getParameter("patientFullname");
	} 
	if(request.getParameter("procedureName") != null){
		procedureName	=	request.getParameter("procedureName");
	} 
	if(request.getParameter("doctorName") != null){
		doctorName	=	request.getParameter("doctorName");
	}%>
	<head>
		<style>
		body{
			margin:0px auto;
			/*width:880px;*/
		}
		 fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:3px;}
		 ul{
		 margin:0px;
		 padding:0px;
		 }
		  ul li{
		  padding:0px;
		  margin:0px;
		  list-style:none;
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
					<b>DISCLOSURE CONSENT FORM BRONCHOSCOPY</b></br></br>
					This form is designed to comply with the requirements promulgated by <%=util.getHospitals()%>.</br>
					TO THE PATIENT: You have the right, as a patient, to be informed about your condition and the recommended 
					surgical, medical, diagnostic or therapeutic procedure to be used so that you may make the decision whether or 
					not to undergo the procedure   ______________________________after knowing the risks and hazards involved.
					The disclosure is not meant to scare or alarm you; it is simply an effort to make you better informed so you may
					give or withhold request to the procedure.</br>
					I / We __________________voluntarily request Dr.___________________ Consultant Pulmonologist as my physician and 
					such associates, technical assistants and other healthcare providers as they may deem necessary to treat my 
					condition  ______________________________ which has explained to me in the language I understand.</br>
					I have been advised of the benefits and reasons of the procedure(s) as indicated by the clinical observations
					and / or diagnostics performed. I recognize that the practice of medicine is as much an art as a science and 
					therefore acknowledge that no guarantees have been or can be made regarding the likelihood of success or 
					outcomes.</br>
					The benefits and risks of this surgery / procedure have been explained to me. I have also been told about 
					the alternatives available for this procedure / surgery including the advantages and disadvantages of the 
					alternatives. As with any procedure, I am aware that risks such as blood loss, infection, heart failure, 
					cardiac arrest, change in blood pressure, anesthetic allergic reactions, paralysis, perforation, pneumothorax 
					etc. may arise necessitating attention. Therefore, in addition to consenting to the performance of the particular
					procedure(s),  I also consent and authorize the rendering of such other care and treatment as my physician or 
					his designee reasonably believes necessary should one or more of these and or other unforeseeable events occur.</br>
					Consent For Photography/Video recording of the Procedure</br>
					Photography: I consent to the photography or televising of the procedure, to be performed for the purpose of 
					advancing medical education, or its publication in scientific journals providing the patient is not revealed by
					the pictures or description in the accompanying texts. In an effort to further medical science and education, 
					I consent to and authorize the presence of and observation of this procedure by qualified observers as may be
					authorized by <%=util.getHospitals()%>, Hyderabad and its regulatory laws and agencies.</br>
					</li>
					<li>
					Patient Authorization:</br>
					I acknowledge that I have had an opportunity to discuss and understand this procedure, as stated above, with my
					physician or physician designee, and hereby consent to this procedure.</br></br>
					Patient Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 270px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 316px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Thumb impression <div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> </br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 375px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Patient Guardian / Attendant / Surrogate
					</br></br>
					The patient is unable of consent because_______________ and I ________________ (Name / Relationship to the patient),
					therefore for the patient I acknowledge that I have had an opportunity to discuss  and understand this procedure,
					as stated above, with my physician or physician designee, and hereby consent to this procedure.</br></br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 268px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 370px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					</br></br></br>
					This note is electronically signed by  _______________________ 
					</br></br>
					</li>
					
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>