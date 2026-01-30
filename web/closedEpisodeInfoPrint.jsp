<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<script type="text/javascript">
		var ccCount=0;
		var illCount=0;
		var allergiesCount=0;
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
		var radResultCount=0;
		function onLoad()
		{	
			document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientID').innerHTML;
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeID').innerHTML;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patientName').innerHTML;
			//document.getElementById('age').innerHTML = window.opener.document.getElementById('patAgePP').value;
			//document.getElementById('gender').innerHTML = window.opener.document.getElementById('patGenderPP').value;
			//document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('patAttndDocPP').value;
			//chief complaints
			var cclength=window.opener.document.getElementById('ccTblPPL').value;
			for(var k=1;k<=cclength;k++){
				if(window.opener.document.getElementById('ccCheckPP'+k).checked){
					addRowToChiefTable(k);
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
			if(genExamCount==0){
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
			var dietlength=window.opener.document.getElementById('dietTblPPL').value;
			for(var k=1;k<=dietlength;k++){
				if(window.opener.document.getElementById('dietCheckPP'+k).checked){
					addRowToDietTable(k);
				}
			}
			if(dietCount==0){
				document.getElementById('dietRow').style="display:none";
			}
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
			/*var appreflength=window.opener.document.getElementById('appointmentTableLengthPP').value;
			for(var k=1;k<=appreflength;k++){
				if(window.opener.document.getElementById('nextappPP'+k).checked){
					addRowToAppTable(k);
				}
			}*/
			if(appointmentCount==0){
				document.getElementById('appRow').style="display:none";
			}
			//Referral
			var radResultlength=window.opener.document.getElementById('radResultTblPPL').value;
			for(var k=1;k<=radResultlength;k++){
				if(window.opener.document.getElementById('radProcCheckPP'+k).checked){
					addRowToRadiologyResultTable(k);
				}
			}
			if(radResultCount==0){
				document.getElementById('radResultRow').style="display:none";
			}
			
			window.print();
		}
		
		function addRowToChiefTable(k){
			var tbl = document.getElementById('chief');
			if(ccCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode = document.createTextNode('Chief Complaints');
				cell1.appendChild(textNode);
				var cell2 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell2.appendChild(textNode);
				ccCount	=	1;
				
			}
			var row = tbl.insertRow(ccCount);
			$(row).addClass('prntNml');
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('ccNamePP'+k).innerHTML);
			
			cell0.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('ccDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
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
			var textNode = document.createTextNode(window.opener.document.getElementById('prsntIllDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
			illCount	=	illCount+1;
		}
		function addRowToAllergiesTable(k){
			var tbl = document.getElementById('allergies');
			if(allergiesCount==0){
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
				
			}
			var row = tbl.insertRow(allergiesCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergyPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergenPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('reactionPP'+k).innerHTML);
			cell3.appendChild(textNode);
			
			allergiesCount	=	allergiesCount+1;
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
			var textNode = document.createTextNode(window.opener.document.getElementById('surgHistDescPP'+k).innerHTML);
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
			var textNode = document.createTextNode(window.opener.document.getElementById('immunizationDescPP'+k).innerHTML);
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
			var textNode = document.createTextNode(window.opener.document.getElementById('famHistDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
			famHistCount	=	famHistCount+1;
		}
		
		function addRowToPersonalTable(k){
			var tbl = document.getElementById('pHistory');
			if(persHistCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Personal History');
				cell2.appendChild(textNode);
				var cell3 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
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
				persHistCount=1;
			}
			var row = tbl.insertRow(persHistCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell3 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('persHistDescPP'+k).innerHTML);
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
			var textNode = document.createTextNode(window.opener.document.getElementById('medicationDescPP'+k).innerHTML);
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
			var textNode = document.createTextNode(window.opener.document.getElementById('occupationalDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
			occupCount=occupCount+1;
		}
		
		function addRowToMenstualTable(k){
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
			var textNode = document.createTextNode(window.opener.document.getElementById('menHistDescPP'+k).innerHTML);
			cell11.appendChild(textNode);
			menstCount=menstCount+1;
		}
		
		function addRowToObstetricTable(k){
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
			if(rosCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell0 = row1.insertCell(0);
				var textNode = document.createTextNode('System');
				cell0.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Remarks');
				cell1.appendChild(textNode);
				rosCount=1;
			}
			var row = tbl.insertRow(rosCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('rsoSysPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell02 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('rosCommentsPP'+k).innerHTML);
			cell02.appendChild(textNode);
			
			rosCount=rosCount+1;
		}
		
		function addRowToGeneralExamTable(k){
			var tbl = document.getElementById('genExamination');
			if(genExamCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell01 = row1.insertCell(0);
				var textNode = document.createTextNode('System');
				cell01.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Comment');
				cell1.appendChild(textNode);
				genExamCount=1;
			}
			var row = tbl.insertRow(genExamCount);
			$(row).addClass('prntNml');
			
			var cell01 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('genExamPP'+k).innerHTML);
			cell01.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('genExamRmrkPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			genExamCount=genExamCount+1;
		}
		
		function addRowToProvisionalDiagnosisTable(k){
			var tbl = document.getElementById('pDiagnosis');
			if(pdCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('ICD Code');
				cell2.appendChild(textNode);
				var cell4 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				pdCount=1;
			}
			var row = tbl.insertRow(pdCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('provDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell3 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('provRmrkPP'+k).innerHTML);
			cell3.appendChild(textNode);
			pdCount=pdCount+1;
		}
		
		function addRowToFinalDiagnosisTable(k){
			var tbl = document.getElementById('fDiagnosis');
			if(fdCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('ICD Code');
				cell2.appendChild(textNode);
				var cell4 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				fdCount=1;
			}
			var row = tbl.insertRow(fdCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('finalDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell3 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('finalRmrkPP'+k).innerHTML);
			cell3.appendChild(textNode);
			fdCount=fdCount+1;
		}
		
		function addRowToServiceTable(k){
			var tbl = document.getElementById('serviceTable');
			if(serviceCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell0 = row1.insertCell(0);
				var textNode = document.createTextNode('Service Group');
				cell0.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Department');
				cell1.appendChild(textNode);
				var cell2 = row1.insertCell(2);
				var textNode = document.createTextNode('Service');
				cell2.appendChild(textNode);
				var cell3 = row1.insertCell(3);
				var textNode = document.createTextNode('Frequency');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(4);
				var textNode = document.createTextNode('UOM');
				cell4.appendChild(textNode);
				var cell5 = row1.insertCell(5);
				var textNode = document.createTextNode('Duration');
				cell5.appendChild(textNode);
				var cell6 = row1.insertCell(6);
				var textNode = document.createTextNode('Reason For Procedure');
				cell6.appendChild(textNode);
				var cell7 = row1.insertCell(7);
				var textNode = document.createTextNode('Comments');
				cell7.appendChild(textNode);
				serviceCount=1;
			}
			var row = tbl.insertRow(serviceCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('servGrpPP'+k).innerHTML);
			cell1.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('servDeptPP'+k).innerHTML);
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('servNamePP'+k).innerHTML);
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('servFreqPP'+k).innerHTML);
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(4);
			var textNode = document.createTextNode(window.opener.document.getElementById('servUOMPP'+k).innerHTML);
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(5);
			var textNode = document.createTextNode(window.opener.document.getElementById('servDurationPP'+k).innerHTML);
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(6);
			var textNode = document.createTextNode(window.opener.document.getElementById('servReasnPP'+k).innerHTML);
			cell7.appendChild(textNode);
			var cell8 = row.insertCell(7);
			var textNode = document.createTextNode(window.opener.document.getElementById('servCommntsPP'+k).innerHTML);
			cell8.appendChild(textNode);
			
			serviceCount=serviceCount+1;
			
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
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('opdDrgNamePP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			drugsCount=drugsCount+1;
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
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('ipdDrgNamePP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			drugsCount=drugsCount+1;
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
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Instuction');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell1.appendChild(textNode);
				var cell3 = row1.insertCell(2);
				var textNode = document.createTextNode('Instructed Date');
				cell3.appendChild(textNode);
				genInstCount=1;
			}
			var row = tbl.insertRow(genInstCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('genInstPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('genInstDescPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('instDatePP'+k).innerHTML);
			cell3.appendChild(textNode);
			
			genInstCount=genInstCount+1;
		}
		
		function addRowToProcedureTable(k){
			var tbl = document.getElementById('procTable');
			if(procCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('CPT Code');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Description');
				cell1.appendChild(textNode);
				procCount=1;
			}
			var row = tbl.insertRow(procCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('procDiagPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('procDescPP'+k).innerHTML);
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
		
		function addRowToRadiologyResultTable(k){
			var tbl = document.getElementById('radResultTable');
			if(radResultCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('Procedure');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('Result');
				cell1.appendChild(textNode);
				radResultCount=1;
			}
			var row = tbl.insertRow(radResultCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('radProcDescPP'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('radProcRemarksPP'+k).innerHTML);
			cell2.appendChild(textNode);
			
			radResultCount=radResultCount+1;
		}
		
	</script>
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1" style="overflow:scroll;">
				<div style="" id="titletxt">
					<h3>Clinical Record</h3>    
				</div>
				<form>
					<table width="100%" border="1">
						<tr>
							<td>
								Patient ID:  <strong><label id="patientId">-</label></strong>
							</td>
							<td>
								Patient Name:  <strong><label id="patientName">-</label></strong>
							</td>
						</tr>
						<!--<tr>	
							<td>
								Age:  <strong><label id="age">-</label></strong>
							</td>
							<td>
								Gender:  <strong><label id="gender">-</label></strong>
							</td>
						</tr>-->
						<tr>	
							<td colspan="2">
								Encounter ID:  <strong><label id="episodeId">-</label></strong>
							</td>
							<!--<td>
								Attending Doctor:  <strong><label id="attndDoc">-</label></strong>
							</td>-->
						</tr>
					</table>
					<table width="100%">
						<tr id="ccRow">
							<td>
								<fieldset class="step"> <legend>Chief complaints</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="chief" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="illRow"> 
							<td>
								<fieldset class="step"> <legend>History Of Presenting Illness</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="presentIllness">
								</table>
							</td>
						</tr>
						<tr id="allergiesRow">
							<td>
								<fieldset class="step"> <legend>Allergies</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="allergies" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="surgRow">
							<td>
								<fieldset class="step"> <legend>Past medical/Surgery History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="pmHistory">
								</table>
							</td>
						</tr>
						<tr id="immunRow">
							<td>
								<fieldset class="step"> <legend>Immunizations</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="immunTbl">
								</table>
							</td>
						</tr>
						<tr id="famRow">
							<td>
								<fieldset class="step"> <legend>Family History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="fHistory">
								</table>
							</td>
						</tr>
						<tr id="persRow">
							<td>
								<fieldset class="step"> <legend>Social History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="pHistory" style="border-spacing: 12px 0px;">
								</table>
							</td>
						</tr>
						<tr id="coMorbidRow">
							<td>
								<fieldset class="step"> <legend>Co-Morbid History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="coMrbdHistory">
								</table>
							</td>
						</tr>
						<tr id="medRow">
							<td>
								<fieldset class="step"> <legend>Medication History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="medctnHistory">
								</table>
							</td>
						</tr>
						<tr id="occupRow">
							<td>
								<fieldset class="step"> <legend>Occupational History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="oHistory">
								</table>
							</td>
						</tr>
						<tr id="menstRow">
							<td>
								<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="menstHistory">
								</table>
							</td>
						</tr>
						<tr id="obsRow">
							<td>
								<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="obstHistory">
								</table>
							</td>
						</tr>
						<tr id="childRow">
							<td>
								<fieldset class="step"> <legend>Child Birth History</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="birthHistory">
								</table>	
							</td>
						</tr>
						<tr id="rosRow">
							<td>
								<fieldset class="step"> <legend>Review Of System</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="ros" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="genExamRow">
							<td>
								<fieldset class="step"> <legend>Physical Examination</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="genExamination">
								</table>	
							</td>
						</tr>	
						<tr id="pdRow">
							<td>
								<fieldset class="step"> <legend>Provisional Diagnosis</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="pDiagnosis" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="fdRow">
							<td>
								<fieldset class="step"> <legend>Final Diagnosis</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="fDiagnosis" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="servicesRow">
							<td>
								<fieldset class="step"> <legend>Services</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="serviceTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="drugsRow">
							<td>
								<fieldset class="step"> <legend>Drugs</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="drugsTable">
								</table>
							</td>
						</tr>
						<tr id="dietRow">
							<td>
								<fieldset class="step"> <legend>Diet</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="dietTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="genInstRow">
							<td>
								<fieldset class="step"> <legend>General Instruction</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="genInstTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="procRow">
							<td>
								<fieldset class="step"> <legend>Record Procedure</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="procTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="refRow">
							<td>
								<fieldset class="step"> <legend>Referral</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="crossReffTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="appRow">
							<td>
								<fieldset class="step"> <legend>Next Appointment Details</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="appTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
						<tr id="radResultRow">
							<td>
								<fieldset class="step"> <legend>Radiology Result</legend> </fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table id ="radResultTable" style="border-spacing: 10px 0px;">
								</table>
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html> 