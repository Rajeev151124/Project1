<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.informix.msg.util_en_US"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<%Utility util = Utility.getInstance();%>
<html>
<head>
		<style>
		 fieldset{border:none;font-weight:bold;}
		 td {font-size:10pt;font-family:tahoma;padding:3px;}
		 
		 .second_div{
		 position:relative;
		 top:-1.3em;
		 left:11.3em;
		
		 }
		 .a{
		 width:65em;
		 font-size:15px;
		 }
		 @media print {
			.print{
				margin-top:110px;				
			}
			div{
				font-size:20px;
				
			}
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
	        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<thead  align="left" style="display: table-header-group;">
							<tr>
										<th><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></th>
										
									</tr>
					</thead>
					</table>
            <div id="wrapper" style="margin: 20px;font-family: Cambria,Georgia,serif;">
			<div style="header" id="titletxt">
			<p><b><u><h2><center>IMPORTANT INFORMATIONS REGARDING HOSPITAL RULES</center></h2></u></b></p>
			</div>
			<div>
             <form id="saveForm" name="saveForm" action="patientRegistrationAction.do" method="post" enctype="multipart/form-data">
				<table>
					<tbody>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Essential Documents </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Apart from the required documents for Corporate/ Insurance approvals(details given later), patient families will have to submit One Govt. approved  Photo ID proof of the responsible next of kin/ guardian who will be admitting the patient, mandatorily during admission.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Visiting Hours </b></td>
							<td width="80%" valign="top" style="text-align: justify;"><b>Critical Care Units : Evening 5:30pm to 6:30pm <br>Wards : Evening 5pm to 6:30pm</b></td>
						</tr>
						<tr>Only 1 visitor for MICU/ RCU/ CCU/ CTVS ITU/ N.ITU/ NICU and 2 visitors each for Wards will be allowed at a time (With Visiting Cards). However, the Medical Officer on duty has the right to restrict any patient party from visiting his/ her patient even during the visiting hours on medical grounds. Children are not allowed to visit the Indoor department for their own safety. However, they are allowed only on Sundays.</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Medical Bulletin </b></td>
							<td width="80%" valign="top" style="text-align: justify;">One Medical Bulletin for each patient is issued every evening, during Visiting Hours, towards informing the latest Medical status of the patient to his/ her family.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Meeting the Visiting<br> Consultants </b></td>
							<td width="80%" valign="top" style="text-align: justify;">The Consultant usually visits a patient once a day or more depending Consultants on the condition of the patient. Patient families are requested to keep in touch with their Consultant's regularly to be updated regarding the patient's medical status. However, the Registrar and/ or the Residential Medical Officer on duty is always available over phone for discussing the patient's health.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Patient Family<br>Meet </b></td>
							<td width="80%" valign="top" style="text-align: justify;">The respective Medical Officer and the Sister In charge and/or the Meet Floor Manager will be available to meet the patient families and answer to their queries, if any, during the Evening Visiting hours every day. Patients' families are, therefore, requested to inform their respective Buddies about their queries so that they can arrange for the Meet accordingly. Apart from this, MS or any of his deputies will be available towards meeting of patient families regarding any of their concerns/ queries between 12noon and 2pm from Monday to Saturday.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Medical Board </b></td>
							<td width="80%" valign="top" style="text-align: justify;">If any patient family opts for having a Medical Board formed for his/ her patient for supervision and formation of opinion regarding the treatment protocol of the said patient, the same will be formed which will consist of the respective Consultant and other Specialist Doctors from different streams related to the disease of the particular patient. The charge of this facility will be Rs.3000/- per sitting. Patient families are requested to inform the Medical Superintendent in case they are interested to avail of this facility.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Consents </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Consents for admission and all operative/ special investigative Procedures are to be signed before admission/ operation/ special investigation, as the case might be, without any fail, preferably by the patient and/ or the next of kin (Parents/ Spouse/ Son/ Daughter).</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Food </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Diet is usually provided by the Hospital. As a routine, no outside food is allowed unless the Dietician permits/ asks for. Patient's families, who are allowed to staying the Cabins with the patients are charged Rs.400/- each per day extra as Food Charges.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Private Attendant </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Special Nurse/ Attendant is allowed only in the Wards as per the Consultants  advice and your consent. The amount for this service will be charged separately in the final bill.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Deposits </b></td>
							<td width="80%" valign="top" style="text-align: justify;">The below mentioned amount is to be deposited for patients, on <br>admission or at the most within 24 hours' of admission: <br>Rs.10000/- for Ward/ NICU <br>Rs.30000/- for MICU/ RCU/ CCU/ CTVS ITU/ N.ITU<br>Rs.25000/- Cabins/ Operative cases</td>
						</tr>
						<p style="text-align: justify;">Patients' families are issued a copy of the Interim Bill every day during the Visiting hours. Families or the person/responsible are requested to make payments accordingly. Payments for Operative cases are also to be made before the operation.</p>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Refund </b></td>
							<td width="80%" valign="top" style="text-align: justify;">All refunds (less than Rs.10, 000/-) of the excess bill amounts will be made in cash. In cases of refunds (amounting to more thanRs.10,000/-), payments will be through Cheque in the name of the patient/ next of kin [Conditions applicable].For Corporate payments only, refunds are made by Cheques. In Outstation cases of Cheque payments, the refunds will be made only after clearance of the Cheques.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Bed Charges </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Bed charges are calculated automatically as per calendar dates. In cases of transfer to a different category of bed, charges will be calculated on the basis of the physical stay of the patient during that night. However, the normal discharge time of patients is betwee10am and 12noon.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Medicines/<br>Consumables </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Medicines and/or consumables are requisitioned by the respective Nursing Staff as per the Consultants  advice, usually on daily basis. <b>Patient Families are requested to clear the Pharmacy dues on regular basis.</b></td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Corporate/ Insurance/<br>Re-imbursement </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Patient families are requested to mention the type of patients clearly, while admitting and produce necessary documents as proofs. For Corporate patients, we will deal as per the contract and advice from the respective corporate bodies. For patients having Medical Insurance, the cashless facilities will be requested for from the particular PA (Third Party Administrators) after consulting the Consultant regarding the line of treatment at an earliest. Patient families are, therefore, requested to give 'Proper History' of the patient while admission, based on which the Approval will be sought for. Credit facility will only be offered following the written confirmation of the authorized amount and for the Items from the respective TPA before the discharge of the patient. The patient families will be liable to pay the non-admissible extra amount, if any and the charges for the HBs Ag, HIV -I & II and Anti-HCV tests which are mandatory as Pre-Op investigations but not covered by the Insurance Co., at the time of discharge. However, for any kind of clarification regarding refusal of the required amount you can consult your Agent/ TPA. For patients entitled for official reimbursement, we will arrange and provide all necessary documents at the time of discharge.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Permission for<br>Overnight stay </b></td>
							<td width="80%" valign="top" style="text-align: justify;">Patient families of critically ill patients are allowed to stay back inside the hospital premises only if the Consultant asks for the same.</td>
						</tr>
						<tr>
							<td width="20%" valign="top" class="first_div"><b>Mobile phones </b></td>
							<td width="80%" valign="top" style="text-align: justify;">No valuables are to be left with the patient. Mobile phones are not allowed during the tenure of the indoor stay. Management will not be responsible for any event of loss/ theft even for the belongings of the patient families staying overnight.</td>
						</tr>
						<div style="text-align: justify;" >For any clarifications regarding the Hospital services, please contact 'Nodal Officer' at : <a href="#">contact@jimshospital.org</a></div><br><br>
						<div style="text-align: justify;"><b>Wishing your patient a speedy recovery and good health always.</b></div>
					</tbody>
				</table>
			</form>
			</div>
			</div>
        </div>		
	</body>