<%@page import="com.cgsl.neura.utility.Utility"%>
<%
Utility util = new Utility();
%>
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
                <img src="images/consentformforadmission.jpg" height="100" width="640">    
            </div>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<div>
					<ul type="disc">
					</br>
					</br>
					</br>
					<li>
						<center><b>This form is designed to comply with the requirements promulgated by <%=util.getHospitals()%></b></center>
					</li>
					<li>
					TO THE PATIENT: You have the right, as a patient, to be informed about your condition and the recommended surgical, Medical, or diagnostic procedure to be used so that you may make the decision whether or not to undergo the procedure after knowing the risks and hazards involved. The disclosure is not meant to scare or alarm you; it is simply an effort to make you better informed so you may give or withhold request to the procedure.
					</li>
					<li>
					I (We) voluntarily request Dr.<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>, consultant <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					as my physician, and such associates, technical assistants and other healthcare providers as they may deem necessary, to treat my condition which has explained to me in the language  
					I understand as : </br>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 870px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 870px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 870px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					</br>
					I have been advised of the benefits and reasons of the procedure(s) as indicated by the clinical observations and / or diagnostics performed. I recognize that the practice of medicine is as much an art as a science and therefore acknowledge that no guarantees have been or can be made regarding the likelihood of success or outcomes.
					The benefits and risks of this surgery / procedure have been explained to me. I have also been told about the alternatives available for this procedure / surgery including the advantages and disadvantages of the alternatives.
					As with any procedure, I am aware that risks such as blood loss, infection, heart failure, Cardiac arrest, change in blood pressure, Anesthetic allergic reactions, paralysis etc. may arise necessitating attention. Therefore, in addition to consenting to the performance of the particular procedure(s). I also consent and authorize the rendering of such other care and treatment as my physician or his designee reasonably believes necessary should one or more of these and or other unforeseeable events occur.
					</li>
					<li>
					<b>Blood product transfusions:</b> This consent includes the administration of Blood or product transfusion during this accordance with national and international regulations, there are rare instances of life threatening infections such as AIDS. Hepatitis and other viruses or diseases as yet unknown for which screenings do not exist. I also understand that unpredictable reactions may occur which include but are limited to fever, rash and shortness of breath, shock and in rare cases death.</br>
					Expected benefits of the transfusion include minimizing shock, brain and other organ damage, hastening recovery and limiting blood loss. However, I understand that there are no guarantees offered as to the expected benefits of the transfusion.
					</li>
					</br>
					<li>
					 <p style="text-align:right">Patient Name:______________________________________</p>
					</li>
					<li>
					Photography: I consent to the photography or televising of the procedure(s) to be performed for the purpose 
					of advancing medical education, or its publication in scientific journals providing my / the patient is not
					revealed by the pictures or description in the accompanying texts. In an effort to further medical science and 
					education. I consent to and authorize the presence of and observation of this procedure by qualified observers
					as may be authorized by <%=util.getHospitals()%>, Hyderabad and its regulatory laws and agencies.
					</li>
					</br>
					<center><b>Patient Authorization:</b></center>
					</br>
					<li>
					I acknowledge that I have had an opportunity to discuss and understand this procedure, as stated above, 
					with my physician or physician designee, and hereby consent to this procedure.</br>
					Patient Sign: <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br>
					</br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date / Time: <div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 160px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br>
					</br>
					Doctor Sign: <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> 
					</li>
					</br>
					<center><b>Patient Guardian / Attendant / Surrogate</b></center>
					</br>
					<li>
					The patient is unable of consent because:<div style="border-bottom:1px solid #000000; display: inline-block;width: 605px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>and I<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> (Name / Relationship to the patient), therefore for the patient I acknowledge that I have had an opportunity to discuss  and understand this procedure, as stated above, with my physician or physician designee, and hereby consent to this procedure.</br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date / Time: <div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 160px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br>
					</br>
					Doctor Sign: <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> 
					</li>
					</br>
					<center><b>High Risk Consent Indemnity statement</b></center>
					</br>
					<li>
					I ______________________________________________________ have been explained about the surgery, I have been explained by the Doctors that the cause of my / my patient being High Risk are due to the following:
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;1.	
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;2.
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;3.
					</br>
					I have also been explained that the possible complications of surgery / anesthesia are as follows
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;1.	
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;2.
					</br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;3.
					</br>
					I also state that I or my family shall not hold <%=util.getHospitals()%> or its Doctors for any consequences whatsoever.</br>
					</br>
					Patient Sign: <div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br>
					</br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date / Time: <div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 160px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br>
					</br>
					Doctor Sign: <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> 
					</li>
					</br>
					</br>
					</br>
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>