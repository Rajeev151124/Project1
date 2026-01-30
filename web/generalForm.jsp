<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.informix.msg.util_en_US"%>
<%
	Utility util = Utility.getInstance();
	String patientFullname = "";
	if (request.getParameter("patientFullname") != null) {
		patientFullname = request.getParameter("patientFullname");
	}
%>
		<head>
		<style>
		fieldset {
			border: none;
			font-weight: bold;
		}
		
		td {
			font-size: 10pt;
			font-family: tahoma;
			padding: 3px;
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
			<div id="wrapper"
				style="margin: 20px; font-family: Cambria, Georgia, serif;">
				<table width="100%" style="display;">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
					<div style="" id="titletxt">
					
				<p style="text-align: center; background: #ccc; font-size: 28px;">
					<b>General Consent Form</b>
				</p>
			</div>
			<div>
				<form id="saveForm" name="saveForm"
					action="patientRegistrationAction.do" method="post"
					enctype="multipart/form-data">
					<div>
						<p style="text-align: center;">
							<b>AUTHORIZATION FOR INVESTIGATIONS, PROCEDURE, TREATMENT </br>
								RELEASE OF INFORMATION AND PAYMENTS </br>
							</br> (The contents of this form have been explained in the language I
								understand)
							</b>
						</p>
						<div style="font-family: 'Times New Roman', Georgia, Serif;">
							<p style="text-align: justify;">
								<!-- FuturaBT-LightCondensed font is used here will apply on client request -->
								I, the undersigned, do hereby agree and give my consent for my <span><u>&nbsp;&nbsp;&nbsp;&nbsp;<%=patientFullname%>&nbsp;&nbsp;&nbsp;&nbsp;
								</u></span>, (name of patient) Admission to
								<%=util.getHospitals()%>, Hyderabad and I hereby request and
								authorize the above Hospital, the physicians and Medical Staff,
								the members of its House Staff and Nursing Staff, assisted by
								the employees of the Hospital, to provide such care and
								administer such diagnostic, radiological and/or therapeutic
								procedures and treatments as, in the judgment of the above
								physician(s) is deemed necessary or advisable in my/the above
								patient's care or (in the case of obstetrical patient) in care
								of my new born. This includes all routine diagnostics tests and
								procedures, including diagnostic X-Rays, the administration
								and/or injection of pharmaceutical products and medications, and
								withdrawal of blood for laboratory examinations including HIV
								testing. I acknowledge the fact that the Hospital has the
								authority to dispose off specimens taken for laboratory or
								pathology examination. In addition, I hereby authorize any and
								all persons caring of me to review and/or release my personal
								health information to other health care providers treating me
								during this hospitalization. I certify that I have read and
								understand this form and that no guarantees have been made to me
								as to the results of treatments or examinations done in the
								Hospital.
							</p>
							<p style="text-align: justify;">
								I also hereby authorize and direct
								<%=util.getHospitals()%>
								and/or its representative having treated me to release to
								government agencies, insurance carriers, or others who are
								financially liable for my hospitalization and medical care, all
								information needed to substantiate payment for such
								hospitalization and medical care and to permit representatives
								thereof to examine and make copies of all records relating to
								such care and treatment.
							</p>
							<p style="text-align: justify;">I have been explained about
								the approximate cost of treatment / package. I have also been
								explained that the cost of medical treatment depends on the
								number of days of hospitalization, area of hospitalization,
								investigations performed, drugs and consumables used, procedures
								and surgeries performed, professional fee charged, nature of
								illness, severity of illness and variety of other factors.
								Therefore the estimate given to me is only rough indication of
								the approximate costs towards hospitalization. The final bill
								may therefore vary significantly from the estimate, and the
								amount mentioned in the final bill shall be the final amount
								payable to the hospital.</p>
							</br>
							</br>
							<div
								style="border: 2px solid #a1a1a1; padding: 10px 40px; height: 80px; width: 20%; border-radius: 25px; float: right; text-align: center;">Patient
								Label</div>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							</br>
							<!-- Add Patient Label at right side-->
							<table width="100%" style="display;">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>
									</table>
							<p style="text-align: justify;">I also understand that
								interim intimation of the will be presented on a regular basis.
								Payment shall be made by cash/ credit/ Dd. I understand that for
								credit cases (TPA covered or corporate patients), authorization
								letter is essential at the time of admission. In case the
								authorization letter is not available I / patient shall be
								treated as cash patient and advance deposits shall be made. Once
								authorization is obtained, the amount paid as advances shall be
								refunded to me / patient and if there is no authorization till
								discharge the bill shall be settled in by me / patient.</p>
							<p style="text-align: justify;">It has been explained that a
								certain fixed amount will be required to be paid at the time of
								admission. In case of package the entire amount needs to be paid
								on admission.</p>
							<p style="text-align: justify;">I undertake full
								responsibility of clearing all dues payable to the hospital
								authorities during my / patient's stay here in case of any
								eventuality occurring. I promise to arrange the full payment of
								dues either by me or immediate legal heirs of the patient
								immediately. In the event of my failure to clear off all dues to
								the hospital, at the time of my / patient's discharge, it shall
								be open to the hospital authorities to take civil and criminal
								action against me.</p>
							<p style="text-align: justify;">I acknowledge the receipt of
								the IP Guide of the hospital, which includes Patient's Rights and
								Responsibilities and agree to abide by them. All cash, jewellery
								and other valuables shall be removed by me to a place of safety.
								I shall not hold the hospital authorities responsible for any
								kind if loss sustained by me or my family.</p>
							</br>
							</br>
							<table width="100%">
								<tr width="100%">
									<td height="20">Patient Sign:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 145px;">&nbsp;</div>
									</td>
									<td>Date / Time:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 60px;">&nbsp;</div>
									</td>
									<td>Thumb Impression
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 60px;">&nbsp;</div>
									</td>
								</tr>
								<tr width="100%">
									<td height="20">Guardian / Attendant Sign:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 60px;">&nbsp;</div>
									</td>
									<td>Date / Time:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 60px;">&nbsp;</div>
									</td>
									<td>Thumb Impression
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 60px;">&nbsp;</div>
									</td>
								</tr>
								<tr>
									<td height="20">Admission PRA Sign:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 100px;">&nbsp;</div>
									</td>
									<td>Emp Code:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 70px;">&nbsp;</div>
									</td>
									<td>Date / Time:
										<div
											style="border-bottom: 1px solid #000000; display: inline-block; width: 95px;">&nbsp;</div>
									</td>
								</tr>
							</table>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</body>