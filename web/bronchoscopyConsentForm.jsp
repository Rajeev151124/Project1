<%  String patientFullname	=	"";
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
					<b>CONSENT FOR ANAESTHESIA</b></br></br>
					I  ____________________acknowledge that my Doctors (Physician , Surgeon & Anesthesiologist) have explained 
					to me in detail about my operation, diagnostic or therapeutic procedure. My doctor has explained the cost, 
					risks of the procedure, advised me of alternative treatments, with the expected outcome and what could happen 
					if my condition remains untreated in a language that I understand.</br>
					It has been explained to me that all forms of anesthesia involve some risks and no guarantees or promises can be
					made concerning the results of my procedure of treatment. Although rare, unexpected severe complications with 
					anesthesia can occur and include the remote possibility of infection, bleeding, drug reactions, blood clots
					loss of sensation, loss of limb function, paralysis, stroke, brain damage, heart attack or death.
					I understand that these risks apply to all forms of anesthesia and that additional or specific risks have been
					identified below as they may apply to a specific type of anesthesia. I understand that the type(s) of Anesthesia
					service checked below will be used for my procedure and that the anesthesia technique to be used is determined
					by many factors including my physical condition, the type of procedure my doctor is to do, his or her
					preferences, as well as my own desire. It has been explained to me that sometimes an anesthesia technique which 
					involves the use of local anesthetics, with or without sedation, may not succeed completely and therefore 
					another technique may have to be used including general anesthesia.</br>
					A. General Anesthesia </br>
					&nbsp;&nbsp; &nbsp;&nbsp;1. Expected Result - Total unconscious state, possible placement of a tube into 
						 windpipe, or other device to secure airway.</br>
					 &nbsp;&nbsp; &nbsp;&nbsp;2. Technique - Drug injected into the bloodstream, breathed into the lungs, or by other
						 route, eg: IM(Intra Muscular)</br>
					&nbsp;&nbsp; &nbsp;&nbsp;3. Risks - Possibility of mouth or throat pain, hoarseness, injury to mouth or teeth,
						 awareness under anesthesia, injury to blood vessels, </br>
						&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp; aspirations, pneumonia</br>
				B. Spinal or Epidural Analgesia / Anesthesia</br>
				&nbsp;&nbsp; &nbsp;&nbsp;   (a) With Sedation(Monitored  Anesthesia Care)</br>
				 &nbsp;&nbsp; &nbsp;&nbsp;  (b) Without Sedation(Monitored Anesthesia Care) </br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	1. Expected Result - Temporary decrease or loss of feeling and / or movement to lower
							part of the body</br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	 2. Technique - Drug injected through needle / catheter places either directly or in to
							 the spinal canal or immediately outside the spinal canal</br>
								&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp; &nbsp;(epidural space)</br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	 3. Risks - Possibility of headache, backache, buzzing in the ears, convulsions infection,
							 persistent weakness, numbness, residual pain, injury</br>&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp; &nbsp; to blood vessels.</br>
				C. Major /Minor Nerve Block</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	(a) With Sedation</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	(b) Without Sedation(Monitored Anesthesia Care)</br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	1. Expected Result - Temporary loss of feeling and / or movement of a specific limb or
							area.</br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	 2. Technique - Drug injected near nerves providing loss of sensation to the area of
							 the operation.</br>
					&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	 3. Risks - Infection, swelling, persistent numbness, fits, residual pain, injury to blood
							 vessels / lung injury / collapse.</br>
				D. Intravenous Regional Anesthesia</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	(a) With Sedation</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	(b) Without Sedation</br>
				&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;	 1. Expected Result - Temporary loss of feeling and / or movement of a limb.</br>
				&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;		 2. Technique - Drug injected into vein of arm or leg while using tourniquet</br>
				&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;		 3. Risks - Infection, fits, weakness, persistent numbness, residual pain, injury to blood
							 vessels.</br>
				E.  Monitored Anesthesia with Sedation</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	 1.Expected Result - Reduced anxiety and pain, partial or total amnesia.</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	  2.Technique - Drug injected into the bloodstream, breathed in to lungs, or by other
						 routes producing a semi- conscious state.</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	 3. Risks - An unconscious state, depressed breathing, injury to blood vessels.</br>
				F. Monitored Anesthesia without Sedation</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	 1. Expected Result - Measurement of vital signs, availability of anesthesia provider for
						 further intervention</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	 2. Technique - None</br>
				&nbsp;&nbsp; &nbsp;&nbsp;	 3. Risks - Increase awareness anxiety and / or discomfort</br></br>

					</li>
					<li>
					Patient Authorization:</br>
					I acknowledge that I have had an opportunity to discuss and understand this procedure, as stated above,
					with my anesthetist or his / her designees, and hereby consent to the use of the anesthesia discussed.</br></br>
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
					The patient is unable of consent because:  _______________________________________ and I  ______________________________ (Name / Relationship to the patient), 
					therefore for the patient I acknowledge that I have had an opportunity to discuss  and understand this procedure, 
					as stated above, with my anesthetist or his / her designees, and hereby consent to the use of the anesthesia discussed.</br></br>
					Guardian / Attendant Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 268px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 370px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Thumb impression<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Doctor Sign:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					Date / Time:<div style="border-bottom:1px solid #000000; display: inline-block;width: 335px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					</br></br></br>
					</li>
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>