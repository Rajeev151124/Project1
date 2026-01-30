<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<style>
		@page 	{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		body{
			font-family:Tahoma !important;
			font-size: 12px !important;
		}
		h3{
			font-size:18px;
		}
		
		#wrapper1 form legend {
			padding: 0px 0px 0px 0px;
			opacity:1;
			font-size: 14px;
			border-top:0px !important;
			background-color: transparent !important;
		}
		.prntHder {
			font-size: 14px !important;
			width: 40%;
		}
		.prntNml {
			font-family: Tahoma !important;	
			font-size: 13px !important;
			width: 40%;
		}
		.prntSign {
			font-size:13px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}
		
		
	</style>
	<script type="text/javascript">
		var ccCount=0;
		var illCount=0;
		var painScoreCount=0;
		var examinationCount=0;
		var allergiesCount=0;
		var medHisCount=0;
		var surHisCount=0;
		var immunCount=0;
		var famHistCount=0;
		var persHistCount=0;
		var coMorbidCount=0;
		var medicatnHisCount=0;
		var occupCount=0;
		var menstCount=0;
		var obstCount=0;
		var birthCount=0;
		var rosCount=0;
		var genExamCount=0;
		var pdCount=0
		var fdCount=0;
		var serviceCount=0;
		var drugsCount=0;
		var dietCount=0;
		var genInstCount=0;
		var procCount=0;
		var reffCount=0;
		var appointmentCount=0;
		var nextAppointmentCount=0;
		var vitalsCount=0;
		var physicianAdvCount=0;
		var MedicalLeaveCount=0;
		var admissionAdvCount=0;
		var pendingInvestCount=0;
		var followupAdviceCount=0;
		var labServ = "";
		var radServ = "";
		var otherServ = "";
		var str="";
		var l=0;
		var r=0;
		var o=0;
		function onLoad(){	
		 //alert(window.opener.document.getElementById('payrCategory').innerHTML);
			document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientID').value;
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeID').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patNamePP').value;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('patAgePP').value;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('patGenderPP').value;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('patAttndDocPP').value;
			//document.getElementById('category').innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
	if (window.opener && window.opener.document) {
    var phoneNoElement = window.opener.document.getElementById('phoneNo');
    if (phoneNoElement && phoneNoElement.value) {
      document.getElementById('phoneNo').innerHTML = phoneNoElement.value;
    } else {
      console.log("Element with id 'phoneNo' not found in opener document or it has no value.");
    }
    var categoryElement = window.opener.document.getElementById('payrCategory');
    if (categoryElement && categoryElement.value && categoryElement.value != "undefined" && categoryElement.value != undefined) {
        document.getElementById('category').innerHTML = categoryElement.value;
      } else {
    	document.getElementById('category').innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
        console.log("Element with id 'category' not found in opener document or it has no value.");
      }
  } else {
    console.log("window.opener or window.opener.document is null.");
  }
			//document.getElementById('attndDoc1').innerHTML = window.opener.document.getElementById('patAttndDocPP').value;
			
			document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			var name	=	window.opener.document.getElementById('noteSignOfUser1').value.split("-");
			/* if(name.length>1 && (name[1]!='undefined' || name[1]!=undefined)){
				document.getElementById('noteSignOfUserPrt').innerHTML = name[1];
				document.getElementById('attndDoc1').innerHTML 		   = name[1];
			}
			//document.getElementById('noteSignOfUserPrt').innerHTML = name[1];
			document.getElementById('noteSignOftimePrt').innerHTML = window.opener.document.getElementById('noteSignOftime1').value;
			 */
			var epType	=	window.opener.document.getElementById('episodeType').value;
			if(epType=='opd' || epType=='tc' || epType=='hlck' || epType=='proc'){
				document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
				document.getElementById('mainTitle').innerHTML =	'OP Consult Note';
				document.getElementById('dischargeDateTilte').style.display = 'none';
				document.getElementById('dischargeDateColaon').style.display = 'none';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
				document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				if(window.opener.document.getElementById('attendingDoctorLbl')!=null && window.opener.document.getElementById('attendingDoctorLbl').innerHTML ==	'Consulting Doctor'){
					document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
					document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('attndDoc').innerHTML;
					//document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				}
			}else{
				document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
				document.getElementById('mainTitle').innerHTML =	'Admission Note';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
				document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
			}
			
			//chief complaints
			var cclength=window.opener.document.getElementById('ccTblPPL').value;
			for(var k=1;k<=cclength;k++){
				if(window.opener.document.getElementById('ccCheckPP'+k).checked){
					let episodeContent = document.getElementById('episodeId').innerHTML;
						if (episodeContent.startsWith('OP') || episodeContent.startsWith('TC')) {
						addRowToChiefTable(k);
						} else {
						addRowToChiefTableIP(k);
					}
				}
			}
				
			if(ccCount==0){
				document.getElementById('ccRow').style="display:none";
			}
			//Illness History
			var illlength=window.opener.document.getElementById('presentIllnessTblPPL').value;
			for(var k=1;k<=illlength;k++){
				if(window.opener.document.getElementById('prsntIllCheckPP'+k).checked){
					addRowToIllnessHistoryTable(k);
				}
			}
			if(illCount==0){
				document.getElementById('illRow').style="display:none";
			}
			//Pain Score
			var painScorelength=window.opener.document.getElementById('painScoreTblPPL').value;
			for(var k=1;k<=painScorelength;k++){
				if(window.opener.document.getElementById('painScoreCheckPP'+k).checked){
					addRowTopainScoreTable(k);
				}
			}
			if(painScoreCount==0){
				document.getElementById('painScoreRow').style="display:none";
			}
			//Examination
			var examinationlength=window.opener.document.getElementById('examinationTblPPL').value;
			for(var k=1;k<=examinationlength;k++){
				if(window.opener.document.getElementById('exmCheckPP'+k).checked){
					addRowToExaminationTable(k);
				}
			}
			if(examinationCount==0){
				document.getElementById('examinationRow').style="display:none";
			}
			//Allergies
			var allergiesLength=window.opener.document.getElementById('patientAllergiesTblPPL').value;
			for(var k=1;k<=allergiesLength;k++){
				if(window.opener.document.getElementById('allergyCheckPP'+k).checked){
					addRowToAllergiesTable(k);
				}
			}
			if(allergiesCount==0){
				document.getElementById('allergiesRow').style="display:none";
			}
			//Medical History
			var medHistlength=window.opener.document.getElementById('medHistTblPPL').value;
			for(var k=1;k<=medHistlength;k++){
				if(window.opener.document.getElementById('medHistCheckPP'+k).checked){
					addRowToMedicalHistoryTable(k);
				}
			}
			if(medHisCount==0){
				document.getElementById('medicalRow').style="display:none";
			}
			//Surgical History
			var surgHistlength=window.opener.document.getElementById('surgHistTblPPL').value;
			for(var k=1;k<=surgHistlength;k++){
				if(window.opener.document.getElementById('surgHistCheckPP'+k).checked){
					addRowToSurgicalHistoryTable(k);
				}
			}
			if(surHisCount==0){
				document.getElementById('surgRow').style="display:none";
			}
			//Immunization
			var immunlength=window.opener.document.getElementById('immunizationTblPPL').value;
			for(var k=1;k<=immunlength;k++){
				if(window.opener.document.getElementById('immunizationCheckPP'+k).checked){
					addRowToImmunizationTable(k);
				}
			}
			if(immunCount==0){
				document.getElementById('immunRow').style="display:none";
			}
			//Family History
			var flength=window.opener.document.getElementById('famHistTblPPL').value;
			for(var k=1;k<=flength;k++){
				if(window.opener.document.getElementById('famHistCheckPP'+k).checked){
					addRowToFamHistoryTable(k);
				}
			}
			if(famHistCount==0){
				document.getElementById('famRow').style="display:none";
			}
			//Personal History
			var plength=window.opener.document.getElementById('persHistTblPPL').value;
			for(var k=1;k<=plength;k++){
				if(window.opener.document.getElementById('persHistCheckPP'+k).checked){
					addRowToPersonalTable(k);
				}
			}
			if(persHistCount==0){
				document.getElementById('persRow').style="display:none";
			} 
			//Co Morbid History
			/*var coMorblength=window.opener.document.getElementById('coMorbidTblPPL').value;
			for(var k=1;k<=coMorblength;k++){
				if(window.opener.document.getElementById('coMorbidCheckPP'+k).checked){
					addRowToCoMorbidTable(k);
				}
			}*/
			if(coMorbidCount==0){
				document.getElementById('coMorbidRow').style="display:none";
			}
			//Medication History
			var medHislength=window.opener.document.getElementById('medicationTblPPL').value;
			for(var k=1;k<=medHislength;k++){
				if(window.opener.document.getElementById('medicationCheckPP'+k).checked){
					addRowToMedicationHistTable(k);
				}
			}
			if(medicatnHisCount==0){
				document.getElementById('medRow').style="display:none";
			}
			//Occupational History
			var olength=window.opener.document.getElementById('occupationalTblPPL').value;
			for(var k=1;k<=olength;k++){
				if(window.opener.document.getElementById('occupationalCheckPP'+k).checked){
					addRowToOccupationalTable(k);
				}
			}
			if(occupCount==0){
				document.getElementById('occupRow').style="display:none";
			}
			//Menstrual History
			var menstlength=window.opener.document.getElementById('menstrualTblPPL').value;
			for(var k=1;k<=menstlength;k++){
				if(window.opener.document.getElementById('menHistCheckPP'+k).checked){
					addRowToMenstualTable(k);
				}
			}
			if(menstCount==0){
				document.getElementById('menstRow').style="display:none";
			}
			//Obstetric History
			var obstrclength=window.opener.document.getElementById('obstetricTblPPL').value;
			for(var k=1;k<=obstrclength;k++){
				if(window.opener.document.getElementById('obsHistCheckPP'+k).checked){
					addRowToObstetricTable(k);
				}
			}
			if(obstCount==0){
				document.getElementById('obsRow').style="display:none";
			}
			//Child Birth History
			var birthlength=window.opener.document.getElementById('birthTblPPL').value;
			for(var k=1;k<=birthlength;k++){
				if(window.opener.document.getElementById('birthCheckPP'+k).checked){
					addRowToBirthTable(k);
				}
			}
			if(birthCount==0){
				document.getElementById('childRow').style="display:none";
			}
			
			//Vitals
			var vitalslength=window.opener.document.getElementById('vitalsTblPPL').value;
			for(var k=1;k<=vitalslength;k++){
				if(window.opener.document.getElementById('vitalsCheckPP'+k).checked){
					addRowToVitalsTable(k);
				}
			}
			if(vitalsCount==0){
				document.getElementById('vitalsRow').style="display:none";
			}
			
			//Review Of System
			var roslength=window.opener.document.getElementById('rosTblPPL').value;
			for(var k=1;k<=roslength;k++){
				if(window.opener.document.getElementById('rosCheckPP'+k).checked){
					addRowToRosTable(k);
				}
			}
			if(rosCount==0){
				document.getElementById('rosRow').style="display:none";
			}
			//General Examination
			var genExamlength=window.opener.document.getElementById('genExamTblPPL').value;
			for(var k=1;k<=genExamlength;k++){
				if(window.opener.document.getElementById('genExamCheckPP'+k).checked){
					addRowToGeneralExamTable(k);
				}
			}
			if(genExamCount==0 && vitalsCount==0){
				document.getElementById('genExamRow').style="display:none";
			}
			//Provisional Diagnosis
			var pdlength=window.opener.document.getElementById('provDiagnosisTblPPL').value;
			for(var k=1;k<=pdlength;k++){
				if(window.opener.document.getElementById('provDiagCheckPP'+k).checked){
					addRowToProvisionalDiagnosisTable(k);
				}
			}
			if(pdCount==0){
				document.getElementById('pdRow').style="display:none";
			}
			//Final Diagnosis
			var fdlength=window.opener.document.getElementById('finalDiagnosisTblPPL').value;
			for(var k=1;k<=fdlength;k++){
				if(window.opener.document.getElementById('finalDiagCheckPP'+k).checked){
					addRowToFinalDiagnosisTable(k);
				}
			}
			if(fdCount==0){
				document.getElementById('fdRow').style="display:none";
			}
			if(pdCount==0 && fdCount==0){
				document.getElementById('impressionRow').style="display:none";
			}
			//Services
			var servicelength=window.opener.document.getElementById('servicesTblPPL').value;
			for(var k=1;k<=servicelength;k++){
				if(window.opener.document.getElementById('servicesCheckPP'+k).checked){
					addRowToServiceTable(k);
				}
			}
			if(serviceCount==0){
				document.getElementById('servicesRow').style="display:none";
			}
			if(l<=0){
				document.getElementById('laboratoryRow').style="display:none";
			}
			if(r<=0){
				document.getElementById('radiologyRow').style="display:none";
			}
			if(o<=0){
				document.getElementById('othersRow').style="display:none";
			}
			//Drugs
			var drugslength=window.opener.document.getElementById('drugsTblPPL').value;
			for(var k=1;k<=drugslength;k++){
				if(window.opener.document.getElementById('drugsTblTyp').value=='opd'){
					if(window.opener.document.getElementById('opdDrugCheckPP'+k).checked){
						addRowToOPDDrugsTable(k);
					}
				}else if(window.opener.document.getElementById('drugsTblTyp').value=='ipd'){
					if(window.opener.document.getElementById('ipdDrugCheckPP'+k).checked){
						addRowToIPDDrugsTable(k);
					}
				}
			}
			if(drugsCount==0){
				document.getElementById('drugsRow').style="display:none";
			}
			//Diet
			/*var dietlength=window.opener.document.getElementById('dietTblPPL').value;
			for(var k=1;k<=dietlength;k++){
				if(window.opener.document.getElementById('dietCheckPP'+k).checked){
					addRowToDietTable(k);
				}
			}
			if(dietCount==0){
				document.getElementById('dietRow').style="display:none";
			}*/
			//General Instructions
			var genInstlength=window.opener.document.getElementById('genInstTblPPL').value;
			for(var k=1;k<=genInstlength;k++){
				if(window.opener.document.getElementById('genInstCheckPP'+k).checked){
					addRowToGenInstTable(k);
				}
			}
			if(genInstCount==0){
				document.getElementById('genInstRow').style="display:none";
			}
			//Record Procedure
			var proclength=window.opener.document.getElementById('procTblPPL').value;
			for(var k=1;k<=proclength;k++){
				if(window.opener.document.getElementById('procCheckPP'+k).checked){
					addRowToProcedureTable(k);
				}
			}
			if(procCount==0){
				document.getElementById('procRow').style="display:none";
			}
			//Referral
			var crossreflength=window.opener.document.getElementById('reffTblPPL').value;
			for(var k=1;k<=crossreflength;k++){
				if(window.opener.document.getElementById('reffCheckPP'+k).checked){
					addRowToCrossReffTable(k);
				}
			}
			if(reffCount==0){
				document.getElementById('refRow').style="display:none";
			}
			
			//Next Appointments
			var appreflength=window.opener.document.getElementById('appointmentTableLengthPP').value;
			for(var k=1;k<=appreflength;k++){
				if(window.opener.document.getElementById('nextappPP'+k).checked){
					addRowToAppTable(k);
				}
			}
			if(appointmentCount==0){
				document.getElementById('appRow').style="display:none";
			}
			
		//	if(appreflength=="" || parseInt(appreflength)==0){
				var nextApptDateLength	=	window.opener.document.getElementById('nextAppointmentTableLengthPP').value;
				for(var k=1;k<=nextApptDateLength;k++){
					if(window.opener.document.getElementById('nextApptDatePP'+k).checked){
						document.getElementById('nextAppointmentDate').innerHTML	=	window.opener.document.getElementById('nextApptDateTextPP'+k).innerHTML;
						nextAppointmentCount	=	k;
					}
				}
		//	}
			
			if(nextAppointmentCount==0){
				document.getElementById('nextAppRow').style="display:none";
			}
			 // Medical Leave Added By anilkumar 
				var MedicalLeavelength= window.opener.document.getElementById('MedicalLeaveRecommendationsPPL').value;
				for(var k=1;k<=MedicalLeavelength;k++){
				 if(window.opener.document.getElementById('MedicalLeaveCheckPP'+k).checked){
					  addRowToMedicalLeaveTable(k);
					}
			  }
			if(MedicalLeaveCount==0){
				document.getElementById('MedicalLeaveRow').style="display:none";
			}
			//Physician Advice
			var phyAdvicelength=window.opener.document.getElementById('adviceTblPPL').value;
			for(var k=1;k<=phyAdvicelength;k++){
				if(window.opener.document.getElementById('adviceCheckPP'+k).checked){
					addRowToPhyAdviceTable(k);
				}
			}
			if(physicianAdvCount==0){
				document.getElementById('phyAdviceRow').style="display:none";
			}
			//Admission Advice
			var admAdvicelength=window.opener.document.getElementById('adviceAdmissionTblPPL').value;
			for(var k=1;k<=admAdvicelength;k++){
				if(window.opener.document.getElementById('adviceAdmissionCheckPP'+k).checked){
					addRowToAdmissionAdviceTable(k);
				}
			}
			if(admissionAdvCount==0){
				document.getElementById('admissionAdviceRow').style="display:none";
			}
			//Pending Investigations
			var pendInvestlength=window.opener.document.getElementById('pendingIvestigationsTblPPL').value;
			for(var k=1;k<=pendInvestlength;k++){
				if(window.opener.document.getElementById('pendingInvestPP'+k).checked){
					addRowToPendingInvestigationTable(k);
				}
			}
			if(pendingInvestCount==0){
				document.getElementById('pendingInvestRow').style="display:none";
			} 
			
			//Followup Advice
			
			var followupAdvicelength=window.opener.document.getElementById('followupAdviceTblPPL').value;
			for(var k=1;k<=followupAdvicelength;k++){  //alert("folloupTable length -----"+window.opener.document.getElementById('followupAdvicePPten'+k).checked);
				var advicePPtenElement = window.opener.document.getElementById('followupAdvicePPten' + k);
				var advicePPElement = window.opener.document.getElementById('followupAdvicePP' + k);
			if (advicePPtenElement && advicePPtenElement.checked) {
			  addRowToFollowUPAdviceTable(k); 
				}
			if (advicePPElement && advicePPElement.checked) {
			addRowToFollowUPAdviceTable(k); // Handle the second case
			}
           }
			if(followupAdviceCount==0){
				document.getElementById('followUPAdviceRow').style="display:none";
			} 

			// Added by Anil Kumar to retrieve the sign-off user and Date & time.
			var epdId = document.getElementById('episodeId').innerHTML;
			var patId = document.getElementById('patientId').innerHTML;

		$.ajax({
		type: "GET",
    url: "ajaxAction.do?dispatch=getSignOffUserAndTime&patientID=" + patId + "&episodeId=" + epdId,
    dataType: "json",
    success: function (data) {
        if (data.Messages.length) {
            var j = 1;
            $.each(data.Messages, function (i, message) {
                if (message.signOffUser != null && message.signOffUser != "") {
                    document.getElementById("noteSignOfUserPrt").innerHTML = message.signOffUser;
                    document.getElementById('attndDoc1').innerHTML = message.signOffUser;
                }
                if (message.signOffTime != null && message.signOffTime != "") {
                    document.getElementById("noteSignOftimePrt").innerHTML = message.signOffTime;
                }
            });
		setTimeout(function () {
                window.print();
            }, 100); 
        }
    }
});

}
		function addRowToChiefTable(k){
			if(str=="" || str!=window.opener.document.getElementById('ccDescPP'+k).innerHTML){
				str = window.opener.document.getElementById('ccDescPP'+k).innerHTML;
				if(str != "Others" && str != ""){
				k1="<tr class=prntNml><td colspan=2><b>"+window.opener.document.getElementById('ccDescPP'+k).innerHTML+"</b></td></tr>";
				$("#chief").append(k1);
				k1="";
				document.getElementById('ccRow').style="display";
				}else{
					document.getElementById('ccRow').style="display:none";
				} 
			} 
			if(window.opener.document.getElementById('level3DescPP'+k)!=null && window.opener.document.getElementById('level3DescPP'+k).innerHTML!="Others"){
			k1="<tr class=prntNml><td width=2%></td><td>"+window.opener.document.getElementById('level3DescPP'+k).innerHTML+"</td></tr>";
			document.getElementById('ccRow').style="display";
			$("#chief").append(k1);
			k1="";
			}
			
			if(window.opener.document.getElementById('ccDescPP'+k).innerHTML!="Others")
			ccCount	=	ccCount+1;
		}
		// Added by Anilkumar to display the chief complaints in the search note.
		function addRowToChiefTableIP(k){
		    var ChiefComplaint	 ="";
		let element = window.opener.document.getElementById('ccNamePP' + k);
		if (element && element.innerHTML) {
		ChiefComplaint =element.innerHTML;
		} if(str=="" || str!=window.opener.document.getElementById('ccDescPP'+k).innerHTML){
				str = window.opener.document.getElementById('ccDescPP'+k).innerHTML;
				if(str != "Others" && str != ""){
				k1="<tr class=prntNml><td colspan=2>"+ChiefComplaint +":"+window.opener.document.getElementById('ccDescPP'+k).innerHTML+"</td></tr>";
				$("#chief").append(k1);
				k1="";
				document.getElementById('ccRow').style="display";
				}else{
					document.getElementById('ccRow').style="display:none";
				} 
			} 
			if(window.opener.document.getElementById('level3DescPP'+k)!=null && window.opener.document.getElementById('level3DescPP'+k).innerHTML!="Others"){
			k1="<tr class=prntNml><td width=2%></td><td>"+window.opener.document.getElementById('level3DescPP'+k).innerHTML+"</td></tr>";
			document.getElementById('ccRow').style="display";
			$("#chief").append(k1);
			k1="";
			}
			
			if(window.opener.document.getElementById('ccDescPP'+k).innerHTML!="Others")
			ccCount	=	ccCount+1;
		}
		
		
		// Added by Anilkumar to display the chief complaints in the search note.
		function addRowToChiefTableIP(k){
		    var ChiefComplaint	 ="";
		let element = window.opener.document.getElementById('ccNamePP' + k);
		if (element && element.innerHTML) {
		ChiefComplaint =element.innerHTML;
		} if(str=="" || str!=window.opener.document.getElementById('ccDescPP'+k).innerHTML){
				str = window.opener.document.getElementById('ccDescPP'+k).innerHTML;
				if(str != "Others" && str != ""){
				k1="<tr class=prntNml><td colspan=2>"+ChiefComplaint +":"+window.opener.document.getElementById('ccDescPP'+k).innerHTML+"</td></tr>";
				$("#chief").append(k1);
				k1="";
				document.getElementById('ccRow').style="display";
				}else{
					document.getElementById('ccRow').style="display:none";
				} 
			} 
			if(window.opener.document.getElementById('level3DescPP'+k)!=null && window.opener.document.getElementById('level3DescPP'+k).innerHTML!="Others"){
			k1="<tr class=prntNml><td width=2%></td><td>"+window.opener.document.getElementById('level3DescPP'+k).innerHTML+"</td></tr>";
			document.getElementById('ccRow').style="display";
			$("#chief").append(k1);
			k1="";
			}
			
			if(window.opener.document.getElementById('ccDescPP'+k).innerHTML!="Others")
			ccCount	=	ccCount+1;
		}
		function addRowToIllnessHistoryTable(k){
			var tbl = document.getElementById('presentIllness');
			/*if(illCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				illCount	=	1;
				
			}*/
			var row = tbl.insertRow(illCount);
			$(row).addClass('prntNml');
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';  
			if(window.opener.document.getElementById('prsntIllDescPP'+k).innerHTML!='Others' && window.opener.document.getElementById('prsntIllDescPP'+k).innerHTML!=''){
            var historyOfHillness=  window.opener.document.getElementById('prsntIllDescPP'+k).innerHTML;
			historyOfHillness = historyOfHillness.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(historyOfHillness);
            cell1.appendChild(textNode);
			illCount	=	illCount+1;
			}
		}
		function addRowTopainScoreTable(k){
			var tbl = document.getElementById('painScore');
			var row = tbl.insertRow(painScoreCount);
			$(row).addClass('prntNml');
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
			var paincorsvalue =window.opener.document.getElementById('painScoreValuePP'+k).innerHTML;
			var painscroeRemarks=window.opener.document.getElementById('painScoreRemarksPP'+k).innerHTML;
			paincorsvalue    =  paincorsvalue.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
            painscroeRemarks =  painscroeRemarks.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(paincorsvalue+":-"+painscroeRemarks);
			cell1.appendChild(textNode);
			painScoreCount	=	painScoreCount+1;
		}
		function addRowToExaminationTable(k){/// alert(k);
			if(str=="" || str!=window.opener.document.getElementById('exmDescPP'+k).innerHTML){
				str = window.opener.document.getElementById('exmDescPP'+k).innerHTML;
				k1="<tr class=prntNml><td colspan=2><b>"+window.opener.document.getElementById('exmDescPP'+k).innerHTML+"</b></td></tr>";
				$("#examination").append(k1);
				k1="";
			}
			k1="<tr class=prntNml><td width=2%></td><td>"+window.opener.document.getElementById('exmLevel3DescPP'+k).innerHTML+"</td></tr>";
			$("#examination").append(k1);
			k1="";
			examinationCount	=	examinationCount+1;
		}
		function addRowToAllergiesTable(k){
			var tbl = document.getElementById('allergies');
			/*if(allergiesCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode = document.createTextNode('Allergy');
				cell1.appendChild(textNode);
				var cell2 = row1.insertCell(1);
				var textNode = document.createTextNode('Allergen');
				cell2.appendChild(textNode);
				var cell3 = row1.insertCell(2);
				var textNode = document.createTextNode('Reaction');
				cell3.appendChild(textNode);
				allergiesCount	=	1;
				
			}*/
			var row = tbl.insertRow(allergiesCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var str	  =	window.opener.document.getElementById('allergyPP'+k).innerHTML + " - " +window.opener.document.getElementById('allergenPP'+k).innerHTML+" - "+window.opener.document.getElementById('reactionPP'+k).innerHTML; 
			var textNode = document.createTextNode(str);
			cell1.appendChild(textNode);
			
			/*var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergenPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('reactionPP'+k).innerHTML);
			cell3.appendChild(textNode);*/
			
			allergiesCount	=	allergiesCount+1;
		}
		function addRowToMedicalHistoryTable(k){
			var tbl = document.getElementById('pmedicalHistory');
			/*if(surHisCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell3 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				surHisCount=1;
			}*/
			var row = tbl.insertRow(medHisCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
             var medHistDesc = window.opener.document.getElementById('medHistDescPP'+k).innerHTML;
             medHistDesc = medHistDesc.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&');
			var textNode = document.createTextNode(medHistDesc);
			cell1.appendChild(textNode);
			
			medHisCount	=	medHisCount+1;
		}
		function addRowToSurgicalHistoryTable(k){
			var tbl = document.getElementById('pmHistory');
			/*if(surHisCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell3 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				surHisCount=1;
			}*/
			var row = tbl.insertRow(surHisCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
             var  surgHistDesc = window.opener.document.getElementById('surgHistDescPP'+k).innerHTML;
             surgHistDesc = surgHistDesc.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&');;
			var textNode = document.createTextNode(surgHistDesc);
			cell1.appendChild(textNode);
			
			surHisCount	=	surHisCount+1;
		}
		
		function addRowToImmunizationTable(k){
			var tbl = document.getElementById('immunTbl');
			/*if(immunCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell3 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				immunCount=1;
			}*/
			var row = tbl.insertRow(immunCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
            var immunizationDesc=  window.opener.document.getElementById('immunizationDescPP'+k).innerHTML;
             immunizationDesc = immunizationDesc.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(immunizationDesc);
			cell1.appendChild(textNode);
			
			immunCount	=	immunCount+1;
		}
		
		function addRowToFamHistoryTable(k){
			var tbl = document.getElementById('fHistory');
			/*if(famHistCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				famHistCount=1;
			}*/
			var row = tbl.insertRow(famHistCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
            var famHistDesc = window.opener.document.getElementById('famHistDescPP'+k).innerHTML;
			famHistDesc = famHistDesc.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&');;
			var textNode = document.createTextNode(famHistDesc);
			cell1.appendChild(textNode);
			famHistCount	=	famHistCount+1;
		}
		
		function addRowToPersonalTable(k){
			var tbl = document.getElementById('pHistory');
			// if(persHistCount==0){
				// var row1 = tbl.insertRow(0);
				// $(row1).addClass('prntHder');
				// var cell2 = row1.insertCell(0);
				// var textNode = document.createTextNode('Personal History');
				// cell2.appendChild(textNode);
				// var cell3 = row1.insertCell(1);
				// var textNode = document.createTextNode('Description');
				// cell3.appendChild(textNode);
				/*var cell4 = row1.insertCell(2);
				var textNode = document.createTextNode('Year');
				cell4.appendChild(textNode);
				var cell5 = row1.insertCell(3);
				var textNode = document.createTextNode('Month');
				cell5.appendChild(textNode);
				var cell6 = row1.insertCell(4);
				var textNode = document.createTextNode('Qunatity(ml)');
				cell6.appendChild(textNode);
				var cell7 = row1.insertCell(5);
				var textNode = document.createTextNode('Diet');
				cell7.appendChild(textNode);*/
				// persHistCount=1;
			// }
			var row = tbl.insertRow(persHistCount);
			$(row).addClass('prntNml');
			/* var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistPP'+k).innerHTML);
			cell1.appendChild(textNode); */
			var cell3 = row.insertCell(0);
			cell3.style='text-align:left;white-space: pre-line;';
			
			if(window.opener.document.getElementById('persHistPP'+k)!=null && window.opener.document.getElementById('persHistPP'+k).innerHTML=="Others"){
			var perhist= window.opener.document.getElementById('persHistDescPP'+k).innerHTML;
			perhist = perhist.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(perhist);
			}else{
                var persHistPP= window.opener.document.getElementById('persHistPP'+k).innerHTML;
				var perhist1= window.opener.document.getElementById('persHistDescPP'+k).innerHTML;
				perhist1 = perhist1.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
				persHistPP = persHistPP.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
				var textNode = document.createTextNode(persHistPP+":"+perhist1);
			}
			cell3.appendChild(textNode);
			/*var cell4 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistYrPP'+k).innerHTML);
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistMnthPP'+k).innerHTML);
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(4);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistQuantPP'+k).innerHTML);
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(5);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistDietPP'+k).innerHTML);
			cell7.appendChild(textNode);*/
			persHistCount=persHistCount+1;
		}
		
		function addRowToCoMorbidTable(k){
			var tbl = document.getElementById('coMrbdHistory');
			/*if(coMorbidCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				coMorbidCount	=	1;
			}*/
			var row = tbl.insertRow(coMorbidCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('coMorbidDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
			coMorbidCount	=	coMorbidCount+1;
		}
		
		function addRowToMedicationHistTable(k){
			var tbl = document.getElementById('medctnHistory');
			/*if(medicatnHisCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				medicatnHisCount	=	1;
			}*/
			var row = tbl.insertRow(medicatnHisCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
            var medicationDescPP= window.opener.document.getElementById('medicationDescPP'+k).innerHTML;
             medicationDescPP = medicationDescPP.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&');;
			var textNode = document.createTextNode(medicationDescPP);
			cell1.appendChild(textNode);
			medicatnHisCount	=	medicatnHisCount+1;
		}
		
		function addRowToOccupationalTable(k){
			var tbl = document.getElementById('oHistory');
			/*if(occupCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell4 = row1.insertCell(0);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				occupCount=1;
			}*/
			var row = tbl.insertRow(occupCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style='text-align:left;white-space: pre-line;';
             var occupational =window.opener.document.getElementById('occupationalDescPP'+k).innerHTML;
              occupational = occupational.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&');;
			var textNode = document.createTextNode(occupational);
			cell1.appendChild(textNode);
			occupCount=occupCount+1;
		}
		
		function addRowToMenstualTable(k){
			if(window.opener.document.getElementById('menHistPP'+k)!=null && window.opener.document.getElementById('menHistPP'+k).innerHTML == "Others"){
				document.getElementById('normalMenstrualTbl').style.display="none";
				document.getElementById('othersMenstrualTbl').style.display="table";
				var tbl = document.getElementById('othersMenstHistory');
				var row = tbl.insertRow(menstCount);
				$(row).addClass('prntNml');
				
				var cell1 = row.insertCell(0);
				cell1.style='text-align:left;white-space: pre-line;';
				var textNode = document.createTextNode(window.opener.document.getElementById('menHistDescPP'+k).innerHTML);
				cell1.appendChild(textNode);
				menstCount=menstCount+1;
			}else{
				document.getElementById('normalMenstrualTbl').style.display="table";
				document.getElementById('othersMenstrualTbl').style.display="none";
				var tbl = document.getElementById('menstHistory');
				if(menstCount==0){
					var row1 = tbl.insertRow(0);
					$(row1).addClass('prntHder');
					var cell2 = row1.insertCell(0);
					var textNode = document.createTextNode('Menstrual History');
					cell2.appendChild(textNode);
					var cell3 = row1.insertCell(1);
					var textNode = document.createTextNode('Months');
					cell3.appendChild(textNode);
					var cell4 = row1.insertCell(2);
					var textNode = document.createTextNode('Year');
					cell4.appendChild(textNode);
					var cell5 = row1.insertCell(3);
					var textNode = document.createTextNode('Date');
					cell5.appendChild(textNode);
					var cell6 = row1.insertCell(4);
					var textNode = document.createTextNode('Contraception');
					cell6.appendChild(textNode);
					var cell7 = row1.insertCell(5);
					var textNode = document.createTextNode('Menstrual Cycle');
					cell7.appendChild(textNode);
					var cell8 = row1.insertCell(6);
					var textNode = document.createTextNode('EDD');
					cell8.appendChild(textNode);
					var cell9 = row1.insertCell(7);
					var textNode = document.createTextNode('Days cycle');
					cell9.appendChild(textNode);
					var cell10 = row1.insertCell(8);
					var textNode = document.createTextNode('Period of gestation');
					cell10.appendChild(textNode);
					var cell11 = row1.insertCell(9);
					var textNode = document.createTextNode('Description');
					cell11.appendChild(textNode);
					menstCount=1;
				}
				var row = tbl.insertRow(menstCount);
				$(row).addClass('prntNml');
				
				var cell1 = row.insertCell(0);
				var textNode = document.createTextNode(window.opener.document.getElementById('menHistPP'+k).innerHTML);
				cell1.appendChild(textNode);
				var cell3 = row.insertCell(1);
				var textNode = document.createTextNode(window.opener.document.getElementById('menHistMnthPP'+k).innerHTML);
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode(window.opener.document.getElementById('menHistYrPP'+k).innerHTML);
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode(window.opener.document.getElementById('menHistDatePP'+k).innerHTML);
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode(window.opener.document.getElementById('contraceptionPP'+k).innerHTML);
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(5);
				var textNode = document.createTextNode(window.opener.document.getElementById('mensCyclePP'+k).innerHTML);
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(6);
				var textNode = document.createTextNode(window.opener.document.getElementById('eddPP'+k).innerHTML);
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(7);
				var textNode = document.createTextNode(window.opener.document.getElementById('daysCyclePP'+k).innerHTML);
				cell9.appendChild(textNode);
				var cell10 = row.insertCell(8);
				var textNode = document.createTextNode(window.opener.document.getElementById('persOfGestPP'+k).innerHTML);
				cell10.appendChild(textNode);
				var cell11 = row.insertCell(9);
				cell11.style='text-align:left;white-space: pre-line;';
                 var menHistDesc = window.opener.document.getElementById('menHistDescPP'+k).innerHTML;
                   menHistDesc = menHistDesc.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
				var textNode = document.createTextNode(menHistDesc);
				cell11.appendChild(textNode);
				menstCount=menstCount+1;
			}
		}
		
		function addRowToObstetricTable(k){
			if(window.opener.document.getElementById('obsHistPP'+k)!=null && window.opener.document.getElementById('obsHistPP'+k).innerHTML == "Others"){
				document.getElementById('normalObstetricTbl').style.display="none";
				document.getElementById('othersObstetricTbl').style.display="table";
				var tbl = document.getElementById('othersObstHistory');
				var row = tbl.insertRow(obstCount);
				$(row).addClass('prntNml');
				
				var cell1 = row.insertCell(0);
				cell1.style='text-align:left;white-space: pre-line;';
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistDescPP'+k).innerHTML);
				cell1.appendChild(textNode);
				obstCount=obstCount+1;
			}else{
				document.getElementById('normalObstetricTbl').style.display="table";
				document.getElementById('othersObstetricTbl').style.display="none";
				var tbl = document.getElementById('obstHistory');
				if(obstCount==0){
					var row1 = tbl.insertRow(0);
					$(row1).addClass('prntHder');
					var cell2 = row1.insertCell(0);
					var textNode = document.createTextNode('Obstretic History');
					cell2.appendChild(textNode);
					var cell3 = row1.insertCell(1);
					var textNode = document.createTextNode('Marital Status');
					cell3.appendChild(textNode);
					var cell4 = row1.insertCell(2);
					var textNode = document.createTextNode('Duration of marriage [Years - Months]');
					cell4.appendChild(textNode);
					var cell5 = row1.insertCell(3);
					var textNode = document.createTextNode('Gravida');
					cell5.appendChild(textNode);
					var cell6 = row1.insertCell(4);
					var textNode = document.createTextNode('Parity');
					cell6.appendChild(textNode);
					var cell7 = row1.insertCell(5);
					var textNode = document.createTextNode('G/P/L/A');
					cell7.appendChild(textNode);
					obstCount=1;
				}
				var row = tbl.insertRow(obstCount);
				$(row).addClass('prntNml');
				
				var cell1 = row.insertCell(0);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistPP'+k).innerHTML);
				cell1.appendChild(textNode);
				var cell3 = row.insertCell(1);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistMarStatPP'+k).innerHTML);
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistMarDurPP'+k).innerHTML);
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistGravidaPP'+k).innerHTML);
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistParityPP'+k).innerHTML);
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(5);
				var textNode = document.createTextNode(window.opener.document.getElementById('obsHistGPLAPP'+k).innerHTML);
				cell7.appendChild(textNode);
				obstCount=obstCount+1;
			}
		}
		
		function addRowToBirthTable(k){
			var tbl = document.getElementById('birthHistory');
			if(birthCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Month / Year');
				cell2.appendChild(textNode);
				var cell3 = row1.insertCell(1);
				var textNode = document.createTextNode('Method of delivery');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(2);
				var textNode = document.createTextNode('Baby Gender');
				cell4.appendChild(textNode);
				birthCount=1;
			}
			var row = tbl.insertRow(birthCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('birthMnthYrPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell3 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('birthDelMthdPP'+k).innerHTML);
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('babyGndrPP'+k).innerHTML);
			cell4.appendChild(textNode);
			birthCount=birthCount+1;
		}
		
		function addRowToRosTable(k){
			var tbl = document.getElementById('ros');
			/*if(rosCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell0 = row1.insertCell(0);
				var textNode = document.createTextNode('System');
				cell0.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Remarks');
				cell1.appendChild(textNode);
				rosCount=1;
			}*/
			var row = tbl.insertRow(rosCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.width="25%";
			cell1.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(window.opener.document.getElementById('rsoSysPP'+k).innerHTML);
			bold.appendChild(textNode);
			cell1.appendChild(bold);
			
			var cell13 = row.insertCell(1);
			cell13.width="2%";
			cell13.style.verticalAlign='top';
			var bold = document.createElement("b");
			bold.appendChild(document.createTextNode(":"));
			cell13.appendChild(bold);
			
			var cell02 = row.insertCell(2);
			cell02.width="73%";
			cell02.style='text-align:left;white-space: pre-line;';
            var rosComments =window.opener.document.getElementById('rosCommentsPP'+k).innerHTML;
             rosComments = rosComments.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
             rosComments=rosComments.replaceAll("&amp;","&");
			var textNode = document.createTextNode(rosComments);
			cell02.appendChild(textNode);
			
			rosCount=rosCount+1;
		}
		
		function addRowToGeneralExamTable(k){
			var tbl = document.getElementById('genExamination');
			/*if(genExamCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell01 = row1.insertCell(0);
				var textNode = document.createTextNode('System');
				cell01.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Comment');
				cell1.appendChild(textNode);
				genExamCount=1;
			}*/
			var row = tbl.insertRow(genExamCount);
			$(row).addClass('prntNml');
			
			var cell01 = row.insertCell(0);
			cell01.width="25%";
			cell01.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(window.opener.document.getElementById('genExamPP'+k).innerHTML);
			bold.appendChild(textNode);
			cell01.appendChild(bold);
			
			var cell13 = row.insertCell(1);
			cell13.width="2%";
			cell13.style.verticalAlign='top';
			var bold = document.createElement("b");
			bold.appendChild(document.createTextNode(":"));
			cell13.appendChild(bold);
			
			var cell1 = row.insertCell(2);
			cell1.width="73%";
			cell1.style='text-align:left;white-space: pre-line;';
             var genExamRmrk = window.opener.document.getElementById('genExamRmrkPP'+k).innerHTML;
             genExamRmrk = genExamRmrk.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(genExamRmrk);
			cell1.appendChild(textNode);
			
			genExamCount=genExamCount+1;
		}
		
		function addRowToProvisionalDiagnosisTable(k){
			var tbl = document.getElementById('pDiagnosis');
			/*if(pdCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('ICD Code');
				cell2.appendChild(textNode);
				var cell4 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				pdCount=1;
			}*/
			var row = tbl.insertRow(pdCount);
			$(row).addClass('prntNml');
			
			/*var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			var textNode = document.createTextNode(window.opener.document.getElementById('provDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);*/
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(window.opener.document.getElementById('provDiagPP'+k).innerHTML!=""){
				str	=	window.opener.document.getElementById('provDiagPP'+k).innerHTML+": ";
			}
            var provRmrk =window.opener.document.getElementById('provRmrkPP'+k).innerHTML;
              provRmrk = provRmrk.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(str+provRmrk);
			cell3.appendChild(textNode);
			pdCount=pdCount+1;
		}
		
		function addRowToFinalDiagnosisTable(k){
			var tbl = document.getElementById('fDiagnosis');
			/*if(fdCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('ICD Code');
				cell2.appendChild(textNode);
				var cell4 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				fdCount=1;
			}*/
			var row = tbl.insertRow(fdCount);
			$(row).addClass('prntNml');
			
			/*var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			var textNode = document.createTextNode(window.opener.document.getElementById('finalDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);*/
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(window.opener.document.getElementById('finalDiagPP'+k).innerHTML!=""){
				str	=	window.opener.document.getElementById('finalDiagPP'+k).innerHTML+": ";
			}
              var finalRmrk =window.opener.document.getElementById('finalRmrkPP'+k).innerHTML;
                finalRmrk = finalRmrk.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(str+finalRmrk);
			cell3.appendChild(textNode);
			fdCount=fdCount+1;
		}
		
		function addRowToServiceTable(k){
			if(window.opener.document.getElementById('servGrpIdPP'+k).value=="29"){
				if(l==0){
					labServ = window.opener.document.getElementById('servNamePP'+k).innerHTML;
					l=1;
				}else{
					labServ = labServ+"</br>"+window.opener.document.getElementById('servNamePP'+k).innerHTML;
				}
				document.getElementById('laboratoryTbl').innerHTML = labServ;
			}else if(window.opener.document.getElementById('servGrpIdPP'+k).value=="38"){
				if(r==0){
					radServ = window.opener.document.getElementById('servNamePP'+k).innerHTML;
					r=1;
				}else{
					radServ = radServ+"</br>"+window.opener.document.getElementById('servNamePP'+k).innerHTML;
				}
				document.getElementById('radiologyTbl').innerHTML = radServ;
			}else{
				if(o==0){
					otherServ = window.opener.document.getElementById('servNamePP'+k).innerHTML;
					o=1;
				}else{
					otherServ = otherServ+"</br>"+window.opener.document.getElementById('servNamePP'+k).innerHTML;
				}
				document.getElementById('othersTbl').innerHTML = otherServ;
			}
			serviceCount++;
			/*var tbl = document.getElementById('serviceTable');
			if(serviceCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				
				var cell0 = row1.insertCell(0);
				cell0.style =	'display:none';
				var textNode = document.createTextNode('Service Group');
				cell0.appendChild(textNode);
				
				var cell1 = row1.insertCell(1);
				cell1.style =	'display:none';
				var textNode = document.createTextNode('Department');
				cell1.appendChild(textNode);
				
				var cell2 = row1.insertCell(2);
				cell2.style =	'display:none';
				var textNode = document.createTextNode('Service');
				cell2.appendChild(textNode);
				
				var cell3 = row1.insertCell(3);
				cell3.style =	'display:none';
				var textNode = document.createTextNode('Frequency');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(4);
				cell4.style =	'display:none';
				var textNode = document.createTextNode('UOM');
				cell4.appendChild(textNode);
				var cell5 = row1.insertCell(5);
				cell5.style =	'display:none';
				var textNode = document.createTextNode('Duration');
				cell5.appendChild(textNode);
				var cell6 = row1.insertCell(6);
				cell6.style =	'display:none';
				var textNode = document.createTextNode('Reason For Procedure');
				cell6.appendChild(textNode);
				var cell7 = row1.insertCell(7);
				cell7.style =	'display:none';
				var textNode = document.createTextNode('Comments');
				cell7.appendChild(textNode);
				serviceCount=1;
			}
			var row = tbl.insertRow(serviceCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.width="25%";
			var textNode = document.createTextNode(window.opener.document.getElementById('servGrpPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell2 = row.insertCell(1);
			cell2.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servDeptPP'+k).innerHTML);
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			cell3.width="66%";
			var textNode = document.createTextNode(window.opener.document.getElementById('servNamePP'+k).innerHTML);
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(3);
			cell4.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servFreqPP'+k).innerHTML);
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(4);
			cell5.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servUOMPP'+k).innerHTML);
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(5);
			cell6.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servDurationPP'+k).innerHTML);
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(6);
			cell7.style='text-align:left;white-space: pre-line;';
			cell7.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servReasnPP'+k).innerHTML);
			cell7.appendChild(textNode);
			var cell8 = row.insertCell(7);
			cell8.style='text-align:left;white-space: pre-line;';
			cell8.style =	'display:none';
			var textNode = document.createTextNode(window.opener.document.getElementById('servCommntsPP'+k).innerHTML);
			cell8.appendChild(textNode);
			
			serviceCount=serviceCount+1;*/
			
		}
		
		function addRowToOPDDrugsTable(k){
			var tbl = document.getElementById('drugsTable');
			/*if(drugsCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell0 = row1.insertCell(0);
				var textNode = document.createTextNode('Drugs');
				cell0.appendChild(textNode);
				drugsCount=1;
			}*/
			var row = tbl.insertRow(drugsCount);
			$(row).addClass('prntNml');
			
			drugsCount=drugsCount+1;
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			const encodedStr = window.opener.document.getElementById('opdDrgNamePP'+k).innerHTML;
			const decodedStr = decodeHtmlEntities(encodedStr);
			var textNode = document.createTextNode(decodedStr);
			cell1.appendChild(textNode);
			
			
		}
		function decodeHtmlEntities(str) {
  // A map of common HTML entities and their corresponding characters
  const entities = {
    '&amp;': '&',
    '&lt;': '<',
    '&gt;': '>',
    '&quot;': '"',
    '&#39;': "'",
    // Add more entities as needed
  };

  // Replace HTML entities with their corresponding characters
  return str.replace(/&[a-zA-Z0-9#]+;/g, match => entities[match] || match);
}
		function addRowToIPDDrugsTable(k){
			var tbl = document.getElementById('drugsTable');
			/*if(drugsCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell0 = row1.insertCell(0);
				var textNode = document.createTextNode('Drugs');
				cell0.appendChild(textNode);
				drugsCount=1;
			}*/
			var row = tbl.insertRow(drugsCount);
			$(row).addClass('prntNml');
			
			drugsCount=drugsCount+1;
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('ipdDrgNamePP'+k).innerHTML);
			cell1.appendChild(textNode);
			
		}
		
		function addRowToDietTable(k){
			var tbl = document.getElementById('dietTable');
			if(dietCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Meal Timings');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Diet Type');
				cell1.appendChild(textNode);
				dietCount=1;
			}
			var row = tbl.insertRow(dietCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('mealTymPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('dietTypePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			dietCount=dietCount+1;
		}
		
		function addRowToGenInstTable(k){
			var tbl = document.getElementById('genInstTable');
			if(genInstCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode = document.createTextNode('Instuction');
				cell1.appendChild(textNode);
				var cell2 = row1.insertCell(1);
				var textNode = document.createTextNode('Interval (in hrs)');
				cell2.appendChild(textNode);
				var cell3 = row1.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(3);
				var textNode = document.createTextNode('Instructed Date');
				cell4.appendChild(textNode);
				genInstCount=1;
			}
			var row = tbl.insertRow(genInstCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			var textNode = document.createTextNode(window.opener.document.getElementById('genInstPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('genInstIntrvlPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			cell3.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('genInstDescPP'+k).innerHTML);
			cell3.appendChild(textNode);
			
			var cell4 = row.insertCell(3);
			cell4.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('instDatePP'+k).innerHTML);
			cell4.appendChild(textNode);
			
			genInstCount=genInstCount+1;
		}
		
		function addRowToProcedureTable(k){
			var tbl = document.getElementById('procTable');
			/*if(procCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('CPT Code');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell1.appendChild(textNode);
				procCount=1;
			}*/
			var row = tbl.insertRow(procCount);
			$(row).addClass('prntNml');
			
			/*var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			var textNode = document.createTextNode(window.opener.document.getElementById('procDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);*/
			
			var cell2 = row.insertCell(0);
			cell2.style.verticalAlign='top';
			cell2.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(window.opener.document.getElementById('procDiagPP'+k).innerHTML!=""){
				str	=	window.opener.document.getElementById('procDiagPP'+k).innerHTML+": ";
			}
			var textNode = document.createTextNode(str+window.opener.document.getElementById('procDescPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			procCount=procCount+1;
		}
		
		function addRowToCrossReffTable(k){
			var tbl = document.getElementById('crossReffTable');
			if(reffCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('From Speciality');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('From Doctor');
				cell1.appendChild(textNode);
				var cell3 = row1.insertCell(2);
				var textNode = document.createTextNode('To Speciality');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(3);
				var textNode = document.createTextNode('To Doctor');
				cell4.appendChild(textNode);
				var cell5 = row1.insertCell(4);
				var textNode = document.createTextNode('Remarks');
				cell5.appendChild(textNode);
				reffCount=1;
			}
			var row = tbl.insertRow(reffCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('frmSpclPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('fromDocPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('toSpclPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('toDocPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('reffRemrksPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			reffCount=reffCount+1;
		}
		
		function addRowToAppTable(k){
			var tbl = document.getElementById('appTable');
			if(appointmentCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode1 = document.createTextNode('ScheduleID');
				cell1.appendChild(textNode1);
				var cell2 = row1.insertCell(1);
				var textNode2 = document.createTextNode('PatientId');
				cell2.appendChild(textNode2);
				var cell3 = row1.insertCell(2);
				var textNode3 = document.createTextNode('Schedule Date');
				cell3.appendChild(textNode3);
				var cell4 = row1.insertCell(3);
				var textNode4 = document.createTextNode('From Time');
				cell4.appendChild(textNode4);
				var cell5 = row1.insertCell(4);
				var textNode5 = document.createTextNode('To Time');
				cell5.appendChild(textNode5);
				var cell6 = row1.insertCell(5);
				var textNode6 = document.createTextNode('Doctor Name');
				cell6.appendChild(textNode6);
				appointmentCount=1;
			}
			var row = tbl.insertRow(appointmentCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('schPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('patPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('scdatePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('scfrtimePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			var textNode = document.createTextNode(window.opener.document.getElementById('sctotimePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(5);
			var textNode = document.createTextNode(window.opener.document.getElementById('docPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			
			appointmentCount=appointmentCount+1;
		}
		
		function addRowToNextAppTable(k){
			var tbl = document.getElementById('appTable');
			if(appointmentCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode1 = document.createTextNode('ScheduleID');
				cell1.appendChild(textNode1);
				var cell2 = row1.insertCell(1);
				var textNode2 = document.createTextNode('PatientId');
				cell2.appendChild(textNode2);
				var cell3 = row1.insertCell(2);
				var textNode3 = document.createTextNode('Schedule Date');
				cell3.appendChild(textNode3);
				var cell4 = row1.insertCell(3);
				var textNode4 = document.createTextNode('From Time');
				cell4.appendChild(textNode4);
				var cell5 = row1.insertCell(4);
				var textNode5 = document.createTextNode('To Time');
				cell5.appendChild(textNode5);
				var cell6 = row1.insertCell(5);
				var textNode6 = document.createTextNode('Doctor Name');
				cell6.appendChild(textNode6);
				appointmentCount=1;
			}
			var row = tbl.insertRow(appointmentCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('schPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('patPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('scdatePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('scfrtimePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			var textNode = document.createTextNode(window.opener.document.getElementById('sctotimePP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(5);
			var textNode = document.createTextNode(window.opener.document.getElementById('docPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			
			appointmentCount=appointmentCount+1;
		}
		
		
		function addRowToVitalsTable(k){
			var tbl = document.getElementById('vitalsTable');
			
			/*if(vitalsCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cellHeadrCount	=	0;
				
				if(window.opener.document.getElementById('vitTempPP'+k).innerHTML!=""){
					var cell2 = row1.insertCell(parseInt(cellHeadrCount));
					cell2.id='tempVitIDPP';
					var textNode = document.createTextNode('Temperature');
					cell2.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitPulseRatePP'+k).innerHTML!=""){
					var cell3 = row1.insertCell(parseInt(cellHeadrCount));
					cell3.id='pulseRateIDPP';
					var textNode = document.createTextNode('Pulse Rate');
					cell3.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitRespPP'+k).innerHTML!=""){
					var cell31 = row1.insertCell(parseInt(cellHeadrCount));
					cell31.id='respRateIDPP';
					var textNode = document.createTextNode('Resp. Rate');
					cell31.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitBpPP'+k).innerHTML!=""){
					var cell32 = row1.insertCell(parseInt(cellHeadrCount));
					cell32.id='bpIDPP';
					var textNode = document.createTextNode('BP');
					cell32.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitSpo2PP'+k).innerHTML!=""){
					var cell33 = row1.insertCell(parseInt(cellHeadrCount));
					cell33.id='spo2IDPP';
					var textNode = document.createTextNode('SPO2');
					cell33.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitWeightPP'+k).innerHTML!=""){
					var cell34 = row1.insertCell(parseInt(cellHeadrCount));
					cell34.id='weightIDPP';
					var textNode = document.createTextNode('Weight');
					cell34.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('vitHeightPP'+k).innerHTML!=""){
					var cell35 = row1.insertCell(parseInt(cellHeadrCount));
					cell35.id='heightIDPP';
					var textNode = document.createTextNode('Height');
					cell35.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				if(window.opener.document.getElementById('bmiVitPP'+k).innerHTML!=""){
					var cell36 = row1.insertCell(parseInt(cellHeadrCount));
					cell36.id='bmiIDPP';
					var textNode = document.createTextNode('BMI');
					cell36.appendChild(textNode);
					cellHeadrCount	=	cellHeadrCount+1;
				}
				vitalsCount=1;
			}*/
			
			//var row = tbl.insertRow(vitalsCount);
			//$(row).addClass('prntNml');
			var cellRowCount	=	0;
			
			//Added by srikar vitals.
			if(window.opener.document.getElementById('pulseRatePP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell1 = row.insertCell(parseInt(0));//cellRowCount
				var textNode = document.createTextNode('Pulse Rate'+' :'+window.opener.document.getElementById('pulseRatePP'+k).innerHTML);
				cell1.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			//End here
			if(window.opener.document.getElementById('vitTempPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell1 = row.insertCell(parseInt(0));//cellRowCount
				var textNode = document.createTextNode('Temperature'+' :'+window.opener.document.getElementById('vitTempPP'+k).innerHTML);
				cell1.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('vitPulseRatePP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('Heart Rate'+' :'+window.opener.document.getElementById('vitPulseRatePP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}

			if(window.opener.document.getElementById('vitRespPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('Resp. Rate'+' :'+window.opener.document.getElementById('vitRespPP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('vitBpPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('BP'+' :'+window.opener.document.getElementById('vitBpPP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('vitSpo2PP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('SPO2'+' :'+window.opener.document.getElementById('vitSpo2PP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('vitWeightPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('Weight'+' :'+window.opener.document.getElementById('vitWeightPP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('vitHeightPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('Height'+' :'+window.opener.document.getElementById('vitHeightPP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			
			if(window.opener.document.getElementById('bmiVitPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell2 = row.insertCell(parseInt(0));
				var textNode = document.createTextNode('BMI'+' :'+window.opener.document.getElementById('bmiVitPP'+k).innerHTML);
				cell2.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
            
            //Added by srikar vitals.
			if(window.opener.document.getElementById('VitcbgPP'+k).innerHTML!=""){
				var row = tbl.insertRow(cellRowCount);
				$(row).addClass('prntNml');
				var cell1 = row.insertCell(parseInt(0));//cellRowCount
				var textNode = document.createTextNode('CBG'+' :'+window.opener.document.getElementById('VitcbgPP'+k).innerHTML);
				cell1.appendChild(textNode);
				cellRowCount	=	cellRowCount+1;
			}
			//End here			
			vitalsCount=vitalsCount+1;
		}
		  //Medical Leave Added By anilkumar 
		function addRowToMedicalLeaveTable(k) {
		var tbl = document.getElementById('MedicalLeaveTable');
		while (tbl.rows.length > 0) {
        tbl.deleteRow(0);
		}
		MedicalLeaveCount = 0;
		var row = tbl.insertRow(MedicalLeaveCount);
		$(row).addClass('prntNml');
		var cell1 = row.insertCell(0);
    cell1.style.verticalAlign = 'top';
    cell1.style = 'text-align:left;white-space: pre-line;';
	var textContent = window.opener.document.getElementById('MedicalLeaveTextPP' + k).innerHTML + "\n\n";  // Adding two new lines
var textNode = document.createTextNode(textContent);

if(window.opener.document.getElementById('MedicalLeaveTextPP' + k).innerHTML !== 'No'){
    cell1.appendChild(textNode);
}
else{
		
		document.getElementById('MedicalLeaveRow').style="display:none";
	}
	MedicalLeaveCount = MedicalLeaveCount + 1;
}

		
		function addRowToPhyAdviceTable(k){
			var tbl = document.getElementById('phyAdviceTable');
			var row = tbl.insertRow(physicianAdvCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('adviceTextPP'+k).innerHTML);
			cell1.appendChild(textNode);
			physicianAdvCount=physicianAdvCount+1;
		}
		//Advice admission
		function addRowToAdmissionAdviceTable(k){
			var tbl = document.getElementById('admissionAdviceTable');
			var row = tbl.insertRow(admissionAdvCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(window.opener.document.getElementById('adviceAdmissionTextPP'+k).innerHTML);
			cell1.appendChild(textNode);
			admissionAdvCount=admissionAdvCount+1;
		}
		
		function addRowToPendingInvestigationTable(k){
		   var tbl = document.getElementById('pendingInvestTable');
			var row = tbl.insertRow(pendingInvestCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
            var pendingInvest = window.opener.document.getElementById('pendingInvestTextPP'+k).innerHTML;
             pendingInvest = pendingInvest.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(pendingInvest);
			cell1.appendChild(textNode);
			pendingInvestCount=pendingInvestCount+1;
		}
		
		function addRowToFollowUPAdviceTable(k){
		   var tbl = document.getElementById('followupAdivceTable');
			/*if(physicianAdvCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Advice');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell1.appendChild(textNode);
				physicianAdvCount=1;
			}*/
			var row = tbl.insertRow(followupAdviceCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
             var followupAdvicePPText = window.opener.document.getElementById('followupAdvicePPTextPP'+k).innerHTML;
               followupAdvicePPText = followupAdvicePPText.replace(/&lt;/g, '<').replace(/&gt;/g, '>');
			var textNode = document.createTextNode(followupAdvicePPText);
			cell1.appendChild(textNode);
			
			followupAdviceCount=followupAdviceCount+1;
		
		}
		
	</script>
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1">
				<form>
					<table style="border:0px solid #000;" width="100%">
						<thead  align="left" style="display: table-header-group">
							<tr>
								<th width="100%" colspan="1">
									<table width="100%">
										<tr>
											<td><div align="left" id="innerOpdDiv">
											<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  />
</div></td>										
										</tr>
                                    </table>
									<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
										<tr >
											<td width="14%" ><b>Patient ID</b></td>
											<td width="1%" >:</td>
											<td><label id="patientId">-</label></td>
											
											<td width="16%" ><b>Patient Name</b></td>
											<td width="1%" >:</td>
											<td><label id="patientName">-</label></td>
										</tr>
										<tr >	
											<td><b>Age/Gender</b></td>
											<td>:</td>
											<td><label id="age">-</label> / <label id="gender">-</label></td>
											
											<td><b>Encounter ID</b></td>
											<td>:</td>
											<td><label id="episodeId">-</label></td>
										</tr>
										<tr >	
											<td><b>Speciality</b></td>
											<td>:</td>
											<td><label id="attndDocDept"></b></label></td>
											<!-- <td><b>Attending Doctor</b></td> -->
											<td><strong><label id="attendingDoctorLbl">Consultant</label></strong></td>
											<td>:</td>
											<td><label id="attndDoc"></label></td>
										</tr>
										<tr >	
											<td><b>Phone No</b></td>
											<td>:</td>
											<td><label id="phoneNo"></b></label></td>
											<td><strong><label>Category</label></strong></td>
											<td>:</td>
											<td><label id="category"></label></td>
										</tr>
										<tr >	
											<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
											<td>:</td>
											<td><label id="admsnDate">-</label></td>
											<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
											<td id="dischargeDateColaon">:</td>
											<td><label id="dischargeDate">-</label></td>
										</tr>
									</table>
								</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td width="100%" colSpan="1">
									<table width="100%" cellpadding="0" cellspacing="12" style="margin-top:10px;"><!--style="margin-top:10px;" -->
										<tr>
											<td align="center">
												<u><h3 id="mainTitle">Clinical Record</h3> </u>   
											</td>
										</tr>
										<tr id="ccRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Chief complaints</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="chief" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<!--<tr>
											<td>
												<table id ="chief" style="border-spacing: 0px 0px;">
												</table>
											</td>
										</tr>-->
										<tr id="illRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>History Of Presenting Illness</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="presentIllness" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="painScoreRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Pain Score</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="painScore" style="border-spacing: 0px 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="examinationRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%"><fieldset class="step"> <legend valign="top">Examination</legend> </fieldset></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%"><table id ="examination" style="border-spacing: 0px 0px;" width="100%"></table></td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="allergiesRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Allergies</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="allergies" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="medicalRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Past Medical History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pmedicalHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="surgRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Past Surgical History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pmHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="immunRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Immunizations</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="immunTbl" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="famRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Family History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="fHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="persRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Social History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="coMorbidRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Co-Morbid History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="coMrbdHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="medRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Medication History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="medctnHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="occupRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Occupational History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="oHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="menstRow">
											<td>
												<table width="100%" id="normalMenstrualTbl" >
													<tr>
														<td valign="top" width="100%">
															<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="menstHistory" style="border-spacing:0px;" width="100%">
															</table>	
														</td>
													</tr>
												</table>
												<table width="100%" id="othersMenstrualTbl" style="display:none">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="othersMenstHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="obsRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="100%" id="normalObstetricTbl" >
															<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="obstHistory" style="border-spacing:0px;" width="100%">
															</table>	
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl" style="display:none">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="othersObstHistory" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="childRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="100%">
															<fieldset class="step"> <legend>Child Birth History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="birthHistory" style="border-spacing:0px;" width="100%">
															</table>	
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="rosRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Review Of System</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="ros" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="genExamRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Physical Examination</legend> </fieldset>
														</td>
													</tr>
													<tr id="vitalsRow">
														<td>
															<table width="100%">
																<tr>
																	<td valign="top" width="25%" style="font-size: 13px;"><b>Vitals</b></td>
																	<td width="2%" valign="top" style="font-size: 12px;"><b>:</b></td>
																	<td width="73%">
																		<table id ="vitalsTable" style="border-spacing:0px;" width="100%">
																		</table>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="genExamination" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="impressionRow">
											<td valign="top" width="25%">
												<fieldset class="step"> <legend>Impressions</legend> </fieldset>
											</td>
										</tr>
										<tr id="pdRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%" style="font-size: 13px;" ><b>Provisional Diagnosis</b>
															
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pDiagnosis" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="fdRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%" style="font-size: 13px;"><b>Final Diagnosis</b>
															
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="fDiagnosis" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="servicesRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Plan Of Care</legend> </fieldset>
														</td>
													</tr>
													<tr id="laboratoryRow">
														<td valign="top" width="25%" style="font-size: 12px;"><b>Laboratory</b></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%"  style="font-family:Tahoma;font-size:13px"><div id ="laboratoryTbl"   style="white-space: pre-line" ></div></td>
													</tr>
													<tr id="radiologyRow">
														<td valign="top" width="25%" style="font-size: 12px;"><b>Radiology</b></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%" style="font-family:Tahoma;font-size:13px"><div id ="radiologyTbl"  style="white-space: pre-line" ></div></td>
													</tr>
													<tr id="othersRow" >
														<td valign="top" width="25%" style="font-size: 12px;"><b>Others</b></td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%" style="font-family:Tahoma;font-size:13px"><div id ="othersTbl"  style="white-space: pre-line"></div></td>
													</tr>
													<!-- <tr>
														<td>
															<table id ="serviceTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr> -->
												</table>
											</td>
										</tr>
										<tr id="drugsRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Medications</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="drugsTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<!--<tr id="dietRow">
											<td>
												<fieldset class="step"> <legend>Diet</legend> </fieldset>
											</td>
										</tr>
										<tr>
											<td>
												<table id ="dietTable" style="border-spacing: 0px;">
												</table>
											</td>
										</tr>-->
										<tr id="genInstRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>General Instruction</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="genInstTable" width="100%" style="border-spacing: 0px;">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="procRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Record Procedure</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="procTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr><tr id="MedicalLeaveRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
											<fieldset class="step"> <legend>Medical Leave Recommendations</legend> </fieldset>						</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="MedicalLeaveTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="phyAdviceRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Recommendations</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="phyAdviceTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="admissionAdviceRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Advice Admission</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="admissionAdviceTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="pendingInvestRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Pending Investigation</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pendingInvestTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="refRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>Referral</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="crossReffTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>

										
										<tr id="appRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>Follow Up Date</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="appTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="nextAppRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Next Appointment Date</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<label id ="nextAppointmentDate" style=" font-size:13px;"></label>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="followUPAdviceRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Follow Up Advice</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="followupAdivceTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>

										
										<tr class="prntSign">
											<td style=" padding:0px 5px; font-size:13px; margin-top:-3px;">
												<i>This document is electronically signed by <label id="attndDoc1"></label></i>
											</td>
										</tr>
										<tr align="right">
											<td>
												<table width="100%">
													<tr>
														<td id="noteSignOfUserPrt" align="right" width="75%"></td>
														<td id="noteSignOftimePrt" align="right"></td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</tbody>
						<!--<tfoot>
							<tr><td width="100%" colspan="3">
							<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
							</td></tr>
						</tfoot>-->
					</table>	
					
				</form>
			</div>
		</div>
	</body>
</html> 