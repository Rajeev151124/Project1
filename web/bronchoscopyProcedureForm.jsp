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
					<b>Disclosure Consent - Bronchoscopy</b></br></br>
					A. Excision of lesion of larynx, vocal cords, trachea.Risks discussed with my physician <input type="checkbox"> </br>
					B. Rhinoplasty or nasal reconstruction with or without septoplasty <input type="checkbox"> </br> 
					&nbsp;&nbsp;&nbsp;	1. Deformity of skin, bones or cartilage</br>
					&nbsp;&nbsp;&nbsp;	2. Creation of new problems, such as septal perforation or breathing difficulty</br>
					C. Sub mucous resection of nasal septum or nasal septoplasty <input type="checkbox"></br> 
					&nbsp;&nbsp;&nbsp;	1. Persistence, recurrence or worsening of the obstruction</br>
					&nbsp;&nbsp;&nbsp;	2. Perforation of nasal septum with dryness and crusting</br>
					&nbsp;&nbsp;&nbsp;	3. External deformity of the nose</br></br></br>

					Bronchoscopy/ Endobronchial Ultrasound <input type="checkbox"></br></br> 

					1. Nasal Bleed</br>
					2. Hoarseness of Voice</br>
					3. Blood in Sputum (Hemoptysis)</br>
					4. Decrease in Oxygen Levels (Hypoxemia)</br>
					5. Heart Rhythm Abnormalities (Arrhythmias)</br>
					6. Accumulation of Air around Lungs (Pneumothorax)</br>
					7. Infection</br>
					8. Fever</br>
					9. Bleeding in the Airway</br></br></br>
					Remarks<div style="border-bottom:1px solid #000000; display: inline-block;width: 680px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>




					</li>
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>