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
               <!-- <img src="images/consentformforadmission.jpg" height="100" width="640">  -->   
            </div>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<div>
					<ul type="disc">
					<br/>
					<br/>
					<br/>
					<li>
						I,<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> S/D/W of<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp; </div> have been informed of the details 
						about my/my patients condition and the plan of management . besides other things , the following issues 
						have been discussed to my full satisfaction.
					</li>
					<br/>
					<br/>
					<li>
						1. The technique and nature of the hemodialysis procedure<br/>
						2. The alternatives to hemodialysis<br/>
						3. The necessity for undergoing hemodialysis<br/>
						4. The risks of / or / from the procedure like reaction to dialysis membranes, irregular heart beat, blood clotting, access problems<br/>
						5. The possible side effects of the procedure, some of them can be life-threatening and even fatal like heart attacks, cardiac arrhythmias, cerebrovascular accidents, intractable hypotension and infection<br/>
						6. The medication that might be required during and after the treatment<br/>
						7. The consequences of refusing/irregular  hemodialysis treatment<br/>
						8. The advantages and disadvantages of re-use of dialyser<br/>
						9. The need for  blood transfusion and the risks involved<br/>
						10. The risks of getting viral  hepatitis in hemodialysis unit despite immunization (where applicable) and in spite of all precautions taken by the dialysis staff<br/>
						11. The need for temporary vascular access such as femoral / internal jugular catheterization in the event of fistula failure  and complications thereof (e.g. local hematomas, pneumothorax etc.)<br/>
						12. I understand that I must arrive as per my appointment. If I am late by twenty minutes or more or if I miss an appointment, I must call the hemodialysis unit as soon as possible; preferably one hour before the scheduled time. <br/>
					</li>
					</br>
					<li>
						&nbsp;&nbsp;&nbsp;&nbsp;I understand these aspects of the procedure and believe that I have been well-informed. I hereby give my consent<br/>                             
						For hemodialysis treatment in the dialysis unit of <%=util.getHospitals()%> on me/my patient.<br/><br/>
						The above rules are understood by me and I agree to abide by them.</br> 
					</li>
					</br>
					<li>
						Patient Signature<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Name<div style="border-bottom:1px solid #000000; display: inline-block;width: 406px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>     
					</li>
					</br>
					<li>
						Witness Signature<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Name <div style="border-bottom:1px solid #000000; display: inline-block;width: 406px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Date<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>      
					</li>
					</br>
					<li>
						Address<div style="border-bottom:1px solid #000000; display: inline-block;width: 805px;">
					</li>
					</br>
					</br>
					<li>
						Relationship<div style="border-bottom:1px solid #000000; display: inline-block;width: 785px;">
					</li>
					<li>
						Doctor Signature<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Name <div style="border-bottom:1px solid #000000; display: inline-block;width: 406px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>Date<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>      
					</li>
					</br>
					</br>
					IF PATIENT IS NOT COMPETENT TO GIVE CONSENT, RELATIVE TO GIVE THE SAME:-</br></br>
					<li>
						Relative Signature<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Name<div style="border-bottom:1px solid #000000; display: inline-block;width: 406px;">&nbsp;&nbsp;&nbsp;&nbsp;</div> Date <div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>     
					</li>
					</br>
					<li>
						Address<div style="border-bottom:1px solid #000000; display: inline-block;width: 805px;">
					</li>
					</br>
					</br>
					<li>
						Relationship<div style="border-bottom:1px solid #000000; display: inline-block;width: 785px;">
					</li>
					</br>
					Reason for patientest incompetency to give consent<div style="border-bottom:1px solid #000000; display: inline-block;width: 556px;">
					</br></br>
					</ul>
				</div>
			</form>
			</div>
        </div>		
	</body>