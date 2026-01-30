	//	Adding rows to medical history table
	function addRowToMedicalTable() {
		var flag="false";
		if(document.getElementById('surgicalHistory').value == "default"){
			alert("Select Past Medical / Surgical History");
			flag = "true";
		}
		if (document.getElementById('medicaltablelength').value>=1)	{
			var a=document.getElementById('medicaltablelength').value;
			var b;
			for(b=1;b<=a;b++){
				if( (document.getElementById('hsurgicalHistorys'+b).value) == 	(document.getElementById('surgicalHistory').value) ) {
					alert('Record Already there, Update that Record');
					flag="true";
				}
			}
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblMedical').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblMedical');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var cheif= document.getElementById('surgicalHistory').value;
			var flag="flase";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Medical History');
				cell2.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				//Delete button
				var cell9 = row.insertCell(3);
				var textNode = document.createTextNode('Delete');
				cell9.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('medicaltablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="medSno"+iteration;
				el0.name="medSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'hsurgicalHistorys' + iteration;
				el2h.id = 'hsurgicalHistorys' + iteration;
				el2h.value = document.getElementById('surgicalHistory').value;
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'surgicalHistorys' + iteration;
				el2.id = 'surgicalHistorys' + iteration;
				el2.setAttribute('class','input_field_medium');
				el2.size = 30;
				el2.readOnly=true;
				el2.disabled=true;
				getClinicalDescriptionFromId(document.getElementById('surgicalHistory').value,'surgicalHistorys','surgicalHistorys',iteration);
				cell2.appendChild(el2);
				cell2.appendChild(el2h); 
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('textarea');
				el4.name = 'mdescription' + iteration;
				el4.id = 'mdescription' + iteration;
				el4.cols = 8;
				cell4.appendChild(el4); 
				el4.style.width ='178px';
				el4.style.height= '27px';
				el4.style.overflow="auto";
				el4.setAttribute('class','input_field_color');
				//create a cell for delete
				var cell9 = row.insertCell(3);
				var el9 = document.createElement('img');
				el9.name = 'mdel' + iteration;
				el9.id = 'mdel' + iteration;
				el9.src="images/delete.png";
				el9.onclick = function(){deleteRecordFromMedicalTable(iteration)};
				cell9.appendChild(el9);
			}
		}
		$("#patientHistory").validationEngine();
	}

	//Deleting Record From Medical Table
	function deleteRecordFromMedicalTable(index) {
		document.getElementById('mdel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('mdel' + index).onclick			=	function(){deleteRecordFromMedicalTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('medicaltablelength').value;
						document.getElementById("tblMedical").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('medSno' + i).id			=	'medSno' + j;
								document.getElementById('medSno' + j).name			=	'medSno' + j;
								document.getElementById('medSno' + j).innerHTML 	=	j;
								document.getElementById('hsurgicalHistorys'+i).id	=	'hsurgicalHistorys' + j;
								document.getElementById('hsurgicalHistorys'+j).name	=	'hsurgicalHistorys' + j;
								document.getElementById('surgicalHistorys'+i).id	=	'surgicalHistorys' + j;
								document.getElementById('surgicalHistorys'+j).name	=	'surgicalHistorys' + j;
								document.getElementById('mdescription' + i).id		=	'mdescription' + j;
								document.getElementById('mdescription' + j).name	=	'mdescription' + j;
								document.getElementById('mdel' + i).id				=	'mdel' + j;
								document.getElementById('mdel' + j).name			=	'mdel' + j;
								document.getElementById('mdel' + j).onclick			=	function(){deleteRecordFromMedicalTable(j)};
								mreArangeId(j);
								mDynCalendar(j);
							}(i));	
						}
						document.getElementById('medicaltablelength').value				=	length-1;
						if(document.getElementById('medicaltablelength').value == 0) {
							document.getElementById("tblMedical").deleteRow(0);
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('medicaltablelength').value != 0){
						document.getElementById('mdel' + index).onclick			=	function(){deleteRecordFromMedicalTable(index)};
					}
				}
			});
	}


	//	Adding rows to family history table
	function addRowToFamilyTable() {
		var flag="false";
		if(document.getElementById('familyHistory').value == ""){
			alert("Select Family History");
			flag = "true";
		}
		if (document.getElementById('familytablelength').value>=1){
			var a=document.getElementById('familytablelength').value;
			var b;
			for(b=1;b<=a;b++){
				if( (document.getElementById('hfamilyHistorys'+b).value) == (document.getElementById('familyHistoryID').value) ){
					alert('Record Already there, Update that Record');
					flag="true";
				}
			}
		}
		if (flag!="true") {
			var mlastRow=document.getElementById('tblFamily').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblFamily');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			var cheif= document.getElementById('familyHistory').value;
			var flag="flase";
			if(mlastRow==-1){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Family History');
				cell2.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode('Relation');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Description');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode('Delete');
				cell6.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('familytablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="famSno"+iteration;
				el0.name="famSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'hfamilyHistorys' + iteration;
				el2h.id = 'hfamilyHistorys' + iteration;
				el2h.value = document.getElementById('familyHistoryID').value;
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'familyHistorys' + iteration;
				el2.id = 'familyHistorys' + iteration;
				el2.setAttribute('class','input_field_medium');
				el2.size = 15;
				el2.readonly=true;
				el2.disabled=true;
				el2.value= document.getElementById('familyHistory').value;
				cell2.appendChild(el2);
				cell2.appendChild(el2h);
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('select');
				el4.name = 'relation' + iteration;
				el4.id = 'relation' + iteration;
				el4.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el4.options.add(objOption0)
				var objOption = document.createElement('option');
				objOption.text="Brother";
				objOption.value="Brother";
				el4.options.add(objOption)
				var objOption1 = document.createElement('option');
				objOption1.text="Daughter";
				objOption1.value="Daughter";
				el4.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="Father";
				objOption2.value="Father";
				el4.options.add(objOption2)
				var objOption3 = document.createElement('option');
				objOption3.text="Father in law";
				objOption3.value="Father in law";
				el4.options.add(objOption3)
				var objOption3 = document.createElement('option');
				objOption3.text="Grand Father";
				objOption3.value="Grand Father";
				el4.options.add(objOption3)
				var objOption4 = document.createElement('option');
				objOption4.text="Grand Mother";
				objOption4.value="Grand Mother";
				el4.options.add(objOption4)
				var objOption5 = document.createElement('option');
				objOption5.text="Mother";
				objOption5.value="Mother";
				el4.options.add(objOption5)
				var objOption6 = document.createElement('option');
				objOption6.text="Mother in law";
				objOption6.value="Mother in law";
				el4.options.add(objOption6)
				var objOption7 = document.createElement('option');
				objOption7.text="Self";
				objOption7.value="Self";
				el4.options.add(objOption7)
				var objOption8 = document.createElement('option');
				objOption8.text="Sister";
				objOption8.value="Sister";
				el4.options.add(objOption8)
				var objOption9 = document.createElement('option');
				objOption9.text="Son"; 
				objOption9.value="Son";
				el4.options.add(objOption9)
				cell4.appendChild(el4);
				// create a new cell   --4
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('textarea');
				el5.name = 'fdescription' + iteration;
				el5.id = 'fdescription' + iteration;
				el5.style.width ='400px';
				el5.style.height= '32px';
				el5.style.overflow="auto";
				el5.setAttribute('class','input_field_color');
				el5.style.overflow="auto";
				cell5.appendChild(el5);
				// create a new cell for delete
				var cell6 = row.insertCell(4);
				var el6 = document.createElement('img');
				el6.name = 'fdel' + iteration;
				el6.id = 'fdel' + iteration;
				el6.src="images/delete.png";
				el6.onclick = function(){deleteRecordFromFamilyTable(iteration)};
				cell6.appendChild(el6);
			}
		}
	}

	//Delete Row from family table
	function deleteRecordFromFamilyTable(index) {
		document.getElementById('fdel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('fdel' + index).onclick			=	function(){deleteRecordFromFamilyTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('familytablelength').value;
						document.getElementById("tblFamily").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('hfamilyHistorys'+i).id		=	'hfamilyHistorys' + j;
								document.getElementById('hfamilyHistorys'+j).name	=	'hfamilyHistorys' + j;
								document.getElementById('familyHistorys'+i).id		=	'familyHistorys' + j;
								document.getElementById('familyHistorys'+j).name	=	'familyHistorys' + j;
								document.getElementById('relation' + i).id			=	'relation' + j;
								document.getElementById('relation' + j).name		=	'relation' + j;
								document.getElementById('fdescription' + i).id		=	'fdescription' + j;
								document.getElementById('fdescription' + j).name	=	'fdescription' + j;
								document.getElementById('fdel' + i).id				=	'fdel' + j;
								document.getElementById('fdel' + j).name			=	'fdel' + j;
								document.getElementById('famSno' + i).id			=	'famSno' + j;
								document.getElementById('famSno' + j).name			=	'famSno' + j;
								document.getElementById('famSno' + j).innerHTML 	=	j;
								document.getElementById('fdel' + j).onclick			=	function(){deleteRecordFromFamilyTable(j)};
							}(i));	
						}
						document.getElementById('familytablelength').value				=	length-1;
						if(document.getElementById('familytablelength').value == 0) {
							document.getElementById("tblFamily").deleteRow(0);
						}										
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('familytablelength').value != 0){
						document.getElementById('fdel' + index).onclick			=	function(){deleteRecordFromFamilyTable(index)};
					}
				}
			});
		}

	function showSmoking(val){
		if(val==1){
			document.getElementById("smokeTable").style="table-row";
		}else{
			document.getElementById("smokeTable").style="display:none";
		}
		
	}
	
	function hideSmokeLong(val){
		if(val==1){
			document.getElementById('smokePrevrow').style='table-row';
		}else{
			document.getElementById('smokePrevrow').style='display:none';
		}
	}
	function addRowFromOthers(){
		str=""
		addRowToPersonalTable('1015',str);
	}
	function addRowFromSmoke(){
		var str="";
		if(document.getElementById("smokingCond1").checked){
			str="Quit Smoking "
			if(document.getElementById("smokeTime2").checked){
				str="Smokes "+document.getElementById("smokePack").value+" packs per "+document.getElementById("smokeTimes").value+" from "+document.getElementById("smokeYear").value+" year";
			}else{
				str=str+document.getElementById("smokeQuit").value+" years ago. Used to smoke "+document.getElementById("smokePack").value+" packs per "+document.getElementById("smokeTimes").value+" for "+document.getElementById("smokeYear").value+" year"
			}
		}else{
			str="Patient Doesn't Smoke."
		}
		if(document.getElementById("tobacooCond1").checked){
			str	=	str+". Chew Tobacco";
		}else if(document.getElementById("tobacooCond2").checked){
			str	=	str+". Doesn't Chew Tobacco";
		}
		addRowToPersonalTable('1001',str);
		//alert(str);
	}
	
	function showAlcohol(val){
		if(val==1){
			document.getElementById("alcoholTable").style="table-row";
		}else{
			document.getElementById("alcoholTable").style="display:none";
		}
		
	}
	
	function hideAlcoholLong(val){
		if(val==1){
			document.getElementById('alcPrevrow').style='table-row';
		}else{
			document.getElementById('alcPrevrow').style='display:none';
		}
	}
	
	function addRowFromAlcohol(){
		var str="";
		if(document.getElementById("alcoholCond1").checked){
			if(document.getElementById("beerAlc").checked || document.getElementById("wineAlc").checked || document.getElementById("liqAlc").checked){
				if(document.getElementById("beerAlc").checked){
					str="Beer "+document.getElementById("beerYear").value+" cans per week. "
				}
				if(document.getElementById("wineAlc").checked){
					str=str+""+"Wine "+document.getElementById("wineYear").value+" glasses per week. "
				}
				if(document.getElementById("liqAlc").checked){
					str=str+""+"Liquor "+document.getElementById("liqYear").value+" pints per week. "
				}
				if(document.getElementById("drinkYear").value!="" && document.getElementById("drinkYear").value>0){
					str=str +"for "+  document.getElementById("drinkYear").value+" year(s). "
				}
				if(document.getElementById("alcoholTime1").checked){
					str=str+" Stopped drinking "+document.getElementById("drinkQuit").value+" years ago. "
				}
			}else{
				alert('Please Select Any Drink');
				return;
			}	
		}else{
			str="Patient denies drinking Alcohol."
		}
		addRowToPersonalTable('1003',str);
		//alert(str);
	}
	
	function addRowFromAspirin(){
		var str="ASPIRIN:";
		var flag=1;
		if(document.getElementById('aspPerDay').value!=""){
			str=str+""+	document.getElementById('aspPerDay').value+" per day";
			flag=0;
		}
		if(document.getElementById('aspPerYear').value!=""){
			str=str+" for "+	document.getElementById('aspPerYear').value+" year";
			flag=0;
		}
		if(flag==1){
			if(document.getElementById('aspOthers').value!=""){
				str	=	str+" "+document.getElementById('aspOthers').value;
			}else{
				alert("Please Enter any Data");
				return;
			}
		}else{
			//alert(str);
			addRowToPersonalTable('1006',str);
		}
	}
	
	function showCaffeine(val){
		if(val==1){
			document.getElementById("caffeineTable").style="table-row";
		}else{
			document.getElementById("caffeineTable").style="display:none";
		}
		
	}
	
	function hideCaffeineLong(val){
		if(val==1){
			document.getElementById('caffPrevrow').style='table-row';
		}else{
			document.getElementById('caffPrevrow').style='display:none';
		}
	}
	
	function displayCaffOthers(){
		if(document.getElementById('caffOthersText').type=="hidden"){
			document.getElementById('caffOthersText').type="text"
		}else{
			document.getElementById('caffOthersText').type="hidden"
		}
	}
	
	function addRowFromCaffeine(){
		var str="",str1="";
		if(document.getElementById("caffeineCond1").checked){
			str="CAFFEINE: Drinks Caffeine."
			if(document.getElementById("caffeineTime1").checked){
				str1	=	"Stopped drinking "+document.getElementById("caffQuit").value+" year(s) ago."
			}
			if(document.getElementById("coffee").checked || document.getElementById("tea").checked || document.getElementById("soda").checked){
				str="CAFFEINE:"
				if(document.getElementById("coffee").checked){
					str=str+" "+"Coffee, ";
				}
				if(document.getElementById("tea").checked){
					str=str+""+"Tea, ";
				}
				if(document.getElementById("soda").checked){
					str=str+""+"Soda. ";
				}
				if(document.getElementById("caffCup").value!=""){
					str=str +""+  document.getElementById("caffCup").value+" cups per day "
				}
				if(document.getElementById("caffYear").value!=""){
					str=str+" for "+document.getElementById("caffYear").value+" years. "
				}
				if(document.getElementById("caffOthers").checked){
					if(document.getElementById("caffOthersText").value!="")
						str=str+" "+document.getElementById("caffOthersText").value+";"
				}
			}str	=	str+str1;	
		}else{
			str="Patient denies drinking Caffeine."
		}
		addRowToPersonalTable('1007',str);
		//alert(str);
	}
	
	function addRowFromMentalWork(){
		var str="MENTAL WORK:",str1="";
		
		if(document.getElementById('mentalWorkHour').value!=""){
			str1	=	" for " + document.getElementById('mentalWorkHour').value+" hour(s) per day";
		}
		if(document.getElementById('mentalHeavy').checked){
			str	=	str+" Heavy";
		}else if(document.getElementById('mentalMod').checked){
			str	=	str+" Moderate";
		}else if(document.getElementById('mentalLight').checked){
			str	=	str+" Light";
		}else{
			str	=	str+" Light";
		}
		str	=	str+str1;
		//alert(str);
		addRowToPersonalTable('1008',str);
	}
	
	function addRowFromNutrition(){
		var str="NUTRITION:",str1="";
		
		if(document.getElementById('diet1').checked){
			str1	=	"Non Vegetarian Diet; ";
		}
		if(document.getElementById('diet2').checked){
			str1	=	str1+""+"Vegan Diet; ";
		}
		if(document.getElementById('diet3').checked){
			str1	=	str1+""+"Vegetarian Diet; ";
		}
		if(document.getElementById('diet4').checked){
			str1	=	str1+""+"Diabetic Diet; ";
		}
		if(document.getElementById('breakfastNT').checked){
			str1	=	str1+""+"Breakfast "+document.getElementById('breakfastText').value+"; ";
		}
		if(document.getElementById('lunchNT').checked){
			str1	=	str1+""+"Lunch "+document.getElementById('lunchText').value+"; ";
		}
		if(document.getElementById('dinnerNT').checked){
			str1	=	str1+""+"Dinner "+document.getElementById('dinnerText').value+"; ";
		}
		if(document.getElementById('snacksNT').checked){
			str1	=	str1+""+"Snacks "+document.getElementById('snacksText').value+"; ";
		}
		if(document.getElementById('othersDiet').checked){
			str1	=	str1+""+"Other "+document.getElementById('othersDietText').value+"; ";
		}
		if(str1==""){
			alert('Please enter some data');
			return;
		}else{
			str	=	str+str1;
			alert(str);
			addRowToPersonalTable('1002',str);
		}
	}
	
	function addRowFromExercise(){
		var str="EXERCISE:",str1="";
		
		if(document.getElementById('exerciseHour').value!=""){
			str1	=	" for " + document.getElementById('exerciseHour').value+" hour(s) per day";
		}
		if(document.getElementById('exerciseHeavy').checked){
			str	=	str+" Heavy";
		}else if(document.getElementById('exerciseMod').checked){
			str	=	str+" Moderate";
		}else if(document.getElementById('exerciseLight').checked){
			str	=	str+" Light";
		}
		str	=	str+str1;
		if(str!="EXERCISE:"){
			//alert(str);
			addRowToPersonalTable('1005',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function addRowFromPhyWork(){
		var str="PHYSICAL WORK:",str1="";
		
		if(document.getElementById('phyWorkHour').value!=""){
			str1	=	" for " + document.getElementById('phyWorkHour').value+" hour(s) per day";
		}
		if(document.getElementById('phyWorkHeavy').checked){
			str	=	str+" Heavy";
		}else if(document.getElementById('phyWorkMod').checked){
			str	=	str+" Moderate";
		}else if(document.getElementById('phyWorkLight').checked){
			str	=	str+" Light";
		}else if(document.getElementById('phyWorkNone').checked){
			str	=	str+" None";
			str1="";
		}
		str	=	str+str1;
		if(str!="PHYSICAL WORK:"){
			//alert(str);
			addRowToPersonalTable('1009',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function addRowFromSleep(){
		var str="SLEEP:",str1="";
		
		if(document.getElementById('diffSleep').checked){
			str	=	str+" Difficulty falling asleep "+document.getElementById('diffSleepText').value+";";
		}
		if(document.getElementById('snoring').checked){
			str	=	str+" Snoring "+document.getElementById('snoringText').value+";";
		}
		if(document.getElementById('dayDrowsy').checked){
			str	=	str+" Daytime drowsiness "+document.getElementById('dayDrowsyText').value+";";
		}
		if(document.getElementById('contDist').checked){
			str	=	str+" Continuity disturbances "+document.getElementById('contDistText').value+";";
		}
		if(document.getElementById('morngAwake').checked){
			str	=	str+" Early morning awakening "+document.getElementById('morngAwakeText').value+";";
		}
		if(document.getElementById('othersSleep').checked){
			str	=	str+" Others "+document.getElementById('othersSleepText').value+";";
		}
		if(str!="SLEEP:"){
			//alert(str);
			addRowToPersonalTable('1010',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function hideBloodRow(val){
		if(val==1){
			document.getElementById("bloodRow").style="table-row";
		}else{
			document.getElementById("bloodRow").style="display:none";
		}
	}
	
	function addRowFromBloodTrans(){
		var str="BLOOD TRANSFUSION:",str1="";
		
		if(document.getElementById('bloodTrans1').checked){
			if(document.getElementById('bloodTime1').checked){
				str	=	str+" had blood transfusion before 1991";	
			}else if(document.getElementById('bloodTime2').checked){
				str	=	str+" has blood transfusion after 1991";
			}else{
				str	=	str+" had blood transfusion";
			}
		}else if(document.getElementById('bloodTrans2').checked){
			str	=	str+" didn't had blood transfusion";
		}
		
		if(str!="BLOOD TRANSFUSION:"){
			//alert(str);
			addRowToPersonalTable('1011',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function showSexuallyActiveGrid(val){
		if(val==1){
			document.getElementById("sexuallyActRow").style="table-row";
		}else{
			document.getElementById("sexuallyActRow").style="display:none";
		}
	}
	
	function addRowFromPersonal(){
		var str="PERSONAL: ",str1="";
		
		if(document.getElementById('bornIn').value!=""){
			str1	=	"Born in: "+document.getElementById('bornIn').value+".";
		}
		if(document.getElementById('livingIn').value!=""){
			str1	=	str1+" Living in: "+document.getElementById('livingIn').value+".";
		}
		if(document.getElementById('maritalStat').value!=""){
			str1	=	str1+" Marital Status: "+document.getElementById('maritalStat').value+".";
		}
		if(document.getElementById('pastOccup').value!=""){
			str1	=	str1+" Past Occupation: "+document.getElementById('pastOccup').value+".";
		}
		if(document.getElementById('presntOccup').value!=""){
			str1	=	str1+" Present Occupation: "+document.getElementById('presntOccup').value+".";
		}
		if(document.getElementById('noOfChild').value!=""){
			str1	=	str1+" Number of child:"+document.getElementById('noOfChild').value+".";
		}
		if(document.getElementById('activeYes1').checked){
			str1	=	str1+" Sexually Active";
			if(document.getElementById('diffSex1').checked){
				str1	=	str1+" ,Hetrosexual";	
			}else if(document.getElementById('diffSex2').checked){
				str1	=	str1+" ,Homosexual";
			}else if(document.getElementById('diffSex3').checked){
				str1	=	str1+" ,Hetrosexual and Homosexual";
			}
			if(document.getElementById('partner').value!=""){
				str1	=	str1+" with "+document.getElementById('partner').value+" partner";
			}
			str1	=	str1+".";
		}
		if(document.getElementById('tatoo').checked){
			str1	=	str1+" Patient has tattoo(s)";
			if(document.getElementById('tatooText').value!=""){
				str1	=	str1+" -"+document.getElementById('tatooText').value;
			}
		}
		if(document.getElementById('immunText').value!=""){
			str1	=	str1+" Immunization:"+document.getElementById('immunText').value+".";
		}
		str	=	str+str1;
		if(str!="PERSONAL: "){
			//alert(str);
			addRowToPersonalTable('1012',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function toggleDrugsOption(val){
		if(val==1){
			document.getElementById("drugsOption").style="table-row";
		}else{
			document.getElementById("drugsOption").style="display:none";
		}
	}
	
	function addRowFromDrugs(){
		var str="DRUGS:",str1="";
		
		if(document.getElementById('drugsCond3').checked){
			str1=" Drugs Used by sexual contacts:"
			var x=document.getElementById("drugsUsed");
			for (var i = 0; i < x.options.length; i++) {
				if(x.options[i].selected ==true && x.options[i].value!=""){
					str1=str1+" "+(x.options[i].value)+",";
				}
			}
			if(str1!=""){
				if(document.getElementById('drugsWhen').value!=""){
					str1	=	str1+" "+document.getElementById('drugsWhen').value;
				}
				if(document.getElementById('drugsLong').value!=""){
					str1	=	str1+" for "+document.getElementById('drugsLong').value+".";
				}
			}
		}else if(document.getElementById('drugsCond1').checked){
			var x=document.getElementById("drugsUsed");
			for (var i = 0; i < x.options.length; i++) {
				if(x.options[i].selected ==true && x.options[i].value!=""){
					str1=str1+" "+(x.options[i].value)+",";
				}
			}
			if(str1!=""){
				if(document.getElementById('drugsWhen').value!=""){
					str1	=	str1+" "+document.getElementById('drugsWhen').value;
				}
				if(document.getElementById('drugsLong').value!=""){
					str1	=	str1+" for "+document.getElementById('drugsLong').value+".";
				}
			}
		}else if(document.getElementById('drugsCond2').checked){
			str1	=	" Patient denies using drugs";
		}
		
		str	=	str+str1;
		if(str!="DRUGS:"){
			//alert(str);
			addRowToPersonalTable('1004',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function hideLearnCond(val){
		if(val==1){
			document.getElementById("learnCondRow").style="table-row";
			document.getElementById("learnCondRow1").style="table-row";
		}else{
			document.getElementById("learnCondRow").style="display:none";
			document.getElementById("learnCondRow1").style="display:none";
		}
	}
	
	function displayLangOthers(){
		if(document.getElementById('language').checked){
			document.getElementById("langText").type="text";
		}else{
			document.getElementById("langText").type="hidden";
		}
	}
	
	function displayMROthers(){
		if(document.getElementById('medOthers').checked){
			document.getElementById("medOthersText").type="text";
		}else{
			document.getElementById("medOthersText").type="hidden";
		}
	}
	
	function displayEDOthers(){
		if(document.getElementById('edOther').checked){
			document.getElementById("edOtherText").type="text";
		}else{
			document.getElementById("edOtherText").type="hidden";
		}
	}
	
	function hideMedReactOptions(){
		if(document.getElementById('medReaction').checked){
			document.getElementById("medoptionsRow").type="table-row";
		}else{
			document.getElementById("medoptionsRow").type="display:none";
		}
	}
	
	function addRowFromEducational(){
		var str="EDUCATIONAL NEEDS:",str1="",str2="Education Provided To:";
		
		if(document.getElementById('learnCond2').checked){
			str1="Barrier to learning:";
			if(document.getElementById('language').checked){
				if(document.getElementById('langText').value!=""){
					str1	=	str1+" "+document.getElementById('langText').value+"," ;	
				}else{
					str1	=	str1+" language, ";	
				}
			}
			if(document.getElementById('cultural').checked){
				str1	=	str1+" Cultural,";
			}
			if(document.getElementById('cognitive').checked){
				str1	=	str1+" Cognitive,";
			}
			if(document.getElementById('behavioural').checked){
				str1	=	str1+" Behavioural,";
			}
			if(document.getElementById('postProc').checked){
				str1	=	str1+" Post Procedure Care,";
			}
			if(document.getElementById('preOpIns').checked){
				str1	=	str1+" Pre-Op/Post-Op Instructions,";
			}
			if(document.getElementById('medReaction').checked){
				str1	=	str1+" Medication Reaction";
				if(document.getElementById('infConsent').checked){
					str1	=	str1+"- Informed Consent";
				}
				if(document.getElementById('medOthers').checked){
					str1	=	str1+"- Others";
					if(document.getElementById('medOthersText').value!=""){
						str1	=	str1+"-"+document.getElementById('medOthersText').value;
					}
				}
			}
			if(document.getElementById('edPatient').checked){
				str2	=	str2+"Patients";
			}
			if(document.getElementById('edSpouse').checked){
				str2	=	str2+",Spouse";
			}
			if(document.getElementById('edHomeCare').checked){
				str2	=	str2+", Home Care Nurse";
			}
			if(document.getElementById('edOther').checked){
				str2	=	str2+", Others";
				if(document.getElementById('edOtherText').value!=""){
					str2	=	str2+"-"+document.getElementById('edOtherText').value;
				}
			}
			if(str2!="Education Provided To:"){
				str1=str1+","+str2;
			}
		}else{
			str1	=	" Patient denies barrier to learning.";
		}
		str	=	str+str1;
		if(str!="EDUCATIONAL NEEDS:"){
			//alert(str);
			addRowToPersonalTable('1013',str);
		}else{
			alert('Please enter/choose some data');
			return;
		}
	}
	
	function addRowFromPhysicalAbuse(){
		var str="ABUSE:";
		if(document.getElementById('abuseOpt').value!=""){
			str	=	str	+	document.getElementById('abuseOpt').value;	
		}
		if(str!="ABUSE:"){
			//alert(str);
			addRowToPersonalTable('1014',str);
		}else{
			alert('Please select some option');
			return;
		}
	}
	
	function addRowToPersonalTable(ids,desc){
		var flag="false";
		if (document.getElementById('personaltablelength').value>=1)	{
			var a=document.getElementById('personaltablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if(ids!=""){
					if( (document.getElementById('hpersonalHistorys'+b).value) == ids ) {
						//alert('Record Already there, Update that Record');
						document.getElementById('pdescription'+b).value=desc;
						flag="true";
					}
				}
			}
		}
		if (flag!="true") {
			var mlastRow=document.getElementById('tblPersonal').rows.length-1;
			var tbl = document.getElementById('tblPersonal');
			var lastRow = tbl.rows.length;
			var iteration = lastRow+1;
			var row = tbl.insertRow(lastRow);
			
			//create a cell for Favourite
			
			var cell11 = row.insertCell(0);
			cell11.style.width="80%";
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'hpersonalHistorys' + iteration;
			el11h.id = 'hpersonalHistorys' + iteration;
			el11h.value=ids;
			
			var elid = document.createElement('input');
			elid.type = 'hidden';
			elid.name = 'personalHistoryId' + iteration;
			elid.id = 'personalHistoryId' + iteration;
			
			cell11.appendChild(el11h);
			cell11.appendChild(elid);
			
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'pdescription' + iteration;
			el3.id = 'pdescription' + iteration;
			el3.value=desc;
			//el3.size='126';
			el3.size='87';
			el3.setAttribute('class','underLine');
			cell11.appendChild(el3);
			
			// create a new cell for delete
			var cell5 = row.insertCell(1);
			var el5 = document.createElement('img');
			el5.name = 'pdel' + iteration;
			el5.id = 'pdel' + iteration;
			el5.src="images/delete.png";
			el5.onclick = function(){deleteRecordFromPersonalTable(iteration)};
			cell5.appendChild(el5);
			
			document.getElementById('personaltablelength').value=iteration;
		}
	}
	
	function deleteRecordFromPersonalTable(event) {
		var index= event;
		document.getElementById('pdel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('pdel' + index).onclick			=	function(){deleteRecordFromPersonalTable(index)};
					},
					Yes: function () {
						var tbl 		= 	document.getElementById('tblPersonal');
						var length  	= 	tbl.rows.length;
						if(length>0){
							var phId		=	document.getElementById('personalHistoryId'+index).value;
							document.getElementById("tblPersonal").deleteRow(index-1);
							if(phId!=""){
								$.ajax({
									type: "GET",
									url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientPersonalHistoryTbl&column=id&id="+phId,
									success: function(data){ }
								});
							}
							for(var i=parseInt(index)+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('personalHistoryId'+i).id			=	'personalHistoryId' + j;
									document.getElementById('personalHistoryId'+j).name			=	'personalHistoryId' + j;
									document.getElementById('hpersonalHistorys'+i).id			=	'hpersonalHistorys' + j;
									document.getElementById('hpersonalHistorys'+j).name			=	'hpersonalHistorys' + j;
									document.getElementById('pdescription'+i).id				=	'pdescription' + j;
									document.getElementById('pdescription'+j).name				=	'pdescription' + j;
									document.getElementById('pdel'+i).id						=	'pdel'+j;
									document.getElementById('pdel'+j).name						=	'pdel' + j;
									document.getElementById('pdel'+j).onclick					=	function(event){deleteRecordFromPersonalTable(j)};
								}(i));
							}
							document.getElementById('personaltablelength').value				=	length-1;
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('personaltablelength').value != 0){
						document.getElementById('pdel' + index).onclick			=	function(){deleteRecordFromPersonalTable(index)};
					}
				}
			});
	}
	

	//	Adding rows to occupational history table
	function addRowToOccupationalTable(){
		var flag="false";
		if(document.getElementById('occupationalHistory').value == "default"){
			alert("Select Occupational History");
			flag = "true";
		}
		if (document.getElementById('occupationaltablelength').value>=1){
			var a=document.getElementById('occupationaltablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if( (document.getElementById('hoccupationalHistorys'+b).value) == (document.getElementById('occupationalHistory').value) ) {
					alert('Record Already there, Update that Record');
					flag="true";
				}
			}
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblOccupational').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblOccupational');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var cheif= document.getElementById('occupationalHistory').value;
			var flag="flase";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Occupational History');
				cell2.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Delete');
				cell5.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('occupationaltablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="oSno"+iteration;
				el0.name="oSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'hoccupationalHistorys' + iteration;
				el2h.id = 'hoccupationalHistorys' + iteration;
				el2h.value = document.getElementById('occupationalHistory').value;
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'occupationalHistorys' + iteration;
				el2.id = 'occupationalHistorys' + iteration;
				el2.setAttribute('class','input_field_medium');
				el2.size = 75;
				el2.readonly=true;
				el2.disabled=true;
				getClinicalDescriptionFromId(document.getElementById('occupationalHistory').value,'occupationalHistorys','occupationalHistorys',iteration);
				cell2.appendChild(el2); 
				cell2.appendChild(el2h); 
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('textarea');
				el4.name = 'ocdescription' + iteration;
				el4.id = 'ocdescription' + iteration;
				el4.style.width ='300px';
				el4.style.height= '32px';
				el4.style.overflow="auto";
				el4.setAttribute('class','input_field_color');
				el4.cols = 8;
				el4.style.overflow="auto";
				cell4.appendChild(el4); 
				// create a new cell for delete
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('img');
				el5.name = 'odel' + iteration;
				el5.id = 'odel' + iteration;
				el5.src="images/delete.png";
				el5.onclick = function(){deleteRecordFromOccupationalTable(iteration)};
				cell5.appendChild(el5);
			}
		}
	}

	//Delete record from occupational table
	function deleteRecordFromOccupationalTable(index) {
		document.getElementById('odel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('odel' + index).onclick			=	function(){deleteRecordFromOccupationalTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('occupationaltablelength').value;
						document.getElementById("tblOccupational").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('hoccupationalHistorys'+i).id		=	'hoccupationalHistorys' + j;
								document.getElementById('hoccupationalHistorys'+j).name		=	'hoccupationalHistorys' + j;
								document.getElementById('occupationalHistorys'+i).id		=	'occupationalHistorys' + j;
								document.getElementById('occupationalHistorys'+j).name		=	'occupationalHistorys' + j;
								document.getElementById('ocdescription' + i).id				=	'ocdescription' + j;
								document.getElementById('ocdescription' + j).name			=	'ocdescription' + j;
								document.getElementById('odel' + i).id						=	'odel' + j;
								document.getElementById('odel' + j).name					=	'odel' + j;
								document.getElementById('oSno' + i).id						=	'oSno' + j;
								document.getElementById('oSno' + j).name					=	'oSno' + j;
								document.getElementById('oSno' + j).innerHTML 				=	j;
								document.getElementById('odel' + j).onclick					=	function(){deleteRecordFromOccupationalTable(j)};
							}(i));	
						}
						document.getElementById('occupationaltablelength').value			=	length-1;
						if(document.getElementById('occupationaltablelength').value == 0) {
							document.getElementById("tblOccupational").deleteRow(0);
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('occupationaltablelength').value != 0){
						document.getElementById('odel' + index).onclick			=	function(){deleteRecordFromOccupationalTable(index)};
					}
				}
			});
	}

	//	Adding rows to menstrual history table
	function addRowToMenstrualTable(val,meHistory) {
		if(document.getElementById('menstrualHistory').value == 1008 || val==2){
			$('#tblMenstrual').empty();
			flag = "true";
			var s = "<tr><td align=right  width=8% >Others</td><td><input type=hidden id=hmenstrualHistorys1 name=hmenstrualHistorys1 value="+document.getElementById('menstrualHistory').value+"></td><td><input type=hidden id=menstualHistoryId1 name=menstualHistoryId1 ></td><td><textarea id=msdescription1 name=msdescription1 rows=3 cols=122></textarea></td></tr>"
			$("#tblMenstrual").append(s);
			document.getElementById('menstrualtablelength').value = 1;
			s="";
		}else{
			if(document.getElementById('menstrualtablelength')!=null && document.getElementById('menstrualtablelength').value==1 && document.getElementById('hmenstrualHistorys1')!=null && document.getElementById('hmenstrualHistorys1').value==1008){
				$('#menstrualtablelength').val('');
				$('#tblMenstrual').empty();
				var flag="false";
				if(val!="1" && document.getElementById('menstrualHistory').value == ""){
					alert("Select Menstrual History");
					flag = "true";
				}
				if (val!="1" &&  document.getElementById('menstrualtablelength').value>=1){
					var a=document.getElementById('menstrualtablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('hmenstrualHistorys'+b).value) == 	(document.getElementById('menstrualHistory').value)  ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
			}else{
				var flag="false";
				if(val!="1" && document.getElementById('menstrualHistory').value == ""){
					alert("Select Menstrual History");
					flag = "true";
				}
				if (val!="1" &&  document.getElementById('menstrualtablelength').value>=1){
					var a=document.getElementById('menstrualtablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('hmenstrualHistorys'+b).value) == 	(document.getElementById('menstrualHistory').value)  ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
			}
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblMenstrual').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblMenstrual');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var cheif= document.getElementById('menstrualHistory').value;
			var flag="flase";
			if(mlastRow==-1){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Menstrual History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Months');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Years');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Date');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('Contraception');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Menstrual Cycle');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(7);
				var textNode = document.createTextNode('EDD');
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(8);
				var textNode = document.createTextNode('Days cycle');
				cell9.appendChild(textNode);
				var cell10 = row.insertCell(9);
				var textNode = document.createTextNode('Period of gestation');
				cell10.appendChild(textNode);
				var cell11 = row.insertCell(10);
				var textNode = document.createTextNode('Description');
				cell11.appendChild(textNode);
				var cell12 = row.insertCell(11);
				var textNode = document.createTextNode('Delete');
				cell12.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('menstrualtablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="menSno"+iteration;
				el0.name="menSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var menHis = "";
				if(meHistory!=""){
					menHis=meHistory;
				}else{
					menHis=document.getElementById('menstrualHistory').value;
				}
				
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'hmenstrualHistorys' + iteration;
				el2h.id = 'hmenstrualHistorys' + iteration;
				el2h.value = document.getElementById('menstrualHistory').value;	
				var elidh = document.createElement('input');
				elidh.type = 'hidden';
				elidh.name = 'menstualHistoryId' + iteration;
				elidh.id = 'menstualHistoryId' + iteration;
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'menstrualHistorys' + iteration;
				el2.id = 'menstrualHistorys' + iteration;
				el2.setAttribute('class','input_field_medium');
				el2.size = 15;
				el2.readonly=true;
				el2.disabled=true;
				//getClinicalDescriptionFromId(document.getElementById('menstrualHistory').value,'menstrualHistorys','menstrualHistorys',iteration);
				el2.value=$("#menstrualHistory option:selected").text();
				cell2.appendChild(el2);
				cell2.appendChild(el2h);
				cell2.appendChild(elidh);
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('select');
				el4.name = 'menmonths' + iteration;
				el4.id = 'menmonths' + iteration;
				el4.setAttribute('class','input_field_color');
				for(i=0;i<12;i++){
					var objOption0 = document.createElement('option') ;  
					objOption0.text=i;
					objOption0.value=i;
					el4.options.add(objOption0)
				}	
				if(menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1007"){
					el4.readonly = true;
					el4.disabled = true;
				}
				cell4.appendChild(el4);
				// create a new cell   --4
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('select');
				el5.name = 'menyears' + iteration;
				el5.id = 'menyears' + iteration;
				el5.setAttribute('class','input_field_color');
				for(i=0;i<20;i++){
					var objOption0 = document.createElement('option');
					objOption0.text=i; 
					objOption0.value=i;
					el5.options.add(objOption0)
				}	
				if(menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1007"){
					el5.readonly = true;
					el5.disabled = true;
				}
				cell5.appendChild(el5);
				// create a new cell   --5
				var cell6 = row.insertCell(4);
				var el6 = document.createElement('input') ;
				el6.type = 'text';
				el6.name = 'date' + iteration;
				el6.id = 'date' + iteration;
				el6.setAttribute('class','input_field_small');
				el6.size=10;
				el6.onblur = function(){calculateEDD(this.value,'edd'+iteration)};
				if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1006" || menHis=="1007"){
				}
				cell6.appendChild(el6);
				// create a new cell   --6
				var cell7 = row.insertCell(5);
				var el7 = document.createElement('select');
				el7.name = 'contraception' + iteration;
				el7.id = 'contraception' + iteration;
				el7.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option') ;
				objOption0.text="";
				objOption0.value="";
				el7.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Barrier Method";
				objOption1.value="Barrier Method";
				el7.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="Contraceptive Pill";
				objOption2.value="Contraceptive Pill";
				el7.options.add(objOption2)
				var objOption3 = document.createElement('option');
				objOption3.text="IUD";
				objOption3.value="IUD";
				el7.options.add(objOption3)
				var objOption4 = document.createElement('option');
				objOption4.text="Natural Method";
				objOption4.value="Natural Method";
				el7.options.add(objOption4)
				if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
					el7.readonly = true;
					el7.disabled = true;
				}
				cell7.appendChild(el7);
				// create a new cell   --7
				var cell8 = row.insertCell(6);
				var el8 = document.createElement('select') ;
				el8.name = 'menstrualCycle' + iteration;
				el8.id = 'menstrualCycle' + iteration;
				el8.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el8.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Regular";
				objOption1.value="Regular";
				el8.options.add(objOption1)
				var objOption2 = document.createElement('option') ;
				objOption2.text="Irregular";
				objOption2.value="Irregular";
				el8.options.add(objOption2)
				el8.onchange = function(){disableDaysCycle(this.value,'daysCycle' + iteration)}; 
				if(menHis=="1001" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
					el8.readonly = true;
					el8.disabled = true;
				}
				cell8.appendChild(el8);
				// create a new cell   --8
				var cell9 = row.insertCell(7);
				var el9 = document.createElement('input') ;
				el9.type = 'text';
				el9.name = 'edd' + iteration;
				el9.id = 'edd' + iteration;
				el9.setAttribute('class','input_field_medium');
				el9.size = 11;
				if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007" || menHis=="1008" || menHis=="1009"){
					el9.readonly = true;
					el9.disabled = true;
				}
				cell9.appendChild(el9 );
				// create a new cell   --9
				var cell10 = row.insertCell(8);
				var el10 = document.createElement('select') ;
				el10.name = 'daysCycle' + iteration;
				el10.id = 'daysCycle' + iteration;
				el10.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el10.options.add(objOption0)
				var objOption1 = document.createElement('option') ;
				objOption1.text="20";
				objOption1.value="20";
				el10.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="28";
				objOption2.value="28";
				el10.options.add(objOption2) 
				var objOption3 = document.createElement('option');
				objOption3.text="30";
				objOption3.value="30";
				el10.options.add(objOption3)
				if(menHis=="1001" || menHis=="1003" || menHis=="1004" || menHis=="1005" || menHis=="1006" || menHis=="1007"){
					el10.readonly = true;
					el10.disabled = true;
				}
				cell10.appendChild(el10 );
				// create a new cell   --10
				var cell11 = row.insertCell(9);
				var el11 = document.createElement('select') ;
				el11.name = 'periodOfGestation' + iteration;
				el11.id = 'periodOfGestation' + iteration;
				el11.setAttribute('class','input_field_color');
				for(i=0;i<=40;i++){
					var objOption0 = document.createElement('option') ;
					objOption0.text=i;
					objOption0.value=i;
					el11.options.add(objOption0)
				}
				if(menHis=="1001" || menHis=="1002" || menHis=="1003" || menHis=="1004" || menHis=="1006" || menHis=="1007"){
					el11.readonly = true;
					el11.disabled = true;
				}
				cell11.appendChild(el11);
				// create a new cell   --11
				var cell12 = row.insertCell(10);
				var el12 = document.createElement('textarea') ;
				el12.name = 'msdescription' + iteration;
				el12.id = 'msdescription' + iteration;
				el12.style.width ='178px';
				el12.style.height= '27px';
				el12.style.overflow="auto";
				el12.setAttribute('class','input_field_color');
				el12.cols = 8;
				el12.style.overflow="auto";
				cell12.appendChild(el12 );
				//create a cell for delete
				var cell13 = row.insertCell(11);
				var el13 = document.createElement('img');
				el13.name = 'menDel' + iteration;
				el13.id = 'menDel' + iteration;
				el13.src="images/delete.png";
				el13.onclick = function(){deleteRecordFromMenstrualTable(iteration)};
				cell13.appendChild(el13);
			}
		}
		menstrualDynCalendar(iteration);
		$("#patientHistory").validationEngine();
	}

	//Delete Record from Menstrual table
	function deleteRecordFromMenstrualTable(index) {
		document.getElementById('menDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('menDel' + index).onclick			=	function(){deleteRecordFromMenstrualTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('menstrualtablelength').value;
						var menHisID		=	document.getElementById('menstualHistoryId'+index).value;
						document.getElementById("tblMenstrual").deleteRow(index);
						if(menHisID!=""){
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientMenstrualHistoryTbl&column=id&id="+menHisID,
								success: function(data){ }
							});
						}
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('menstualHistoryId'+i).id		=	'menstualHistoryId' + j;
								document.getElementById('menstualHistoryId'+j).name		=	'menstualHistoryId' + j;
								document.getElementById('hmenstrualHistorys'+i).id		=	'hmenstrualHistorys' + j;
								document.getElementById('hmenstrualHistorys'+j).name	=	'hmenstrualHistorys' + j;
								document.getElementById('menstrualHistorys'+i).id		=	'menstrualHistorys' + j;
								document.getElementById('menstrualHistorys'+j).name		=	'menstrualHistorys' + j;
								document.getElementById('menmonths' + i).id				=	'menmonths' + j;
								document.getElementById('menmonths' + j).name			=	'menmonths' + j;
								document.getElementById('menyears' + i).id				=	'menyears' + j;
								document.getElementById('menyears' + j).name			=	'menyears' + j;
								document.getElementById('date' + i).id					=	'date' + j;
								document.getElementById('date' + j).name				=	'date' + j;
								document.getElementById('contraception' + i).id			=	'contraception' + j;
								document.getElementById('contraception' + j).name		=	'contraception' + j;
								document.getElementById('menstrualCycle' + i).id		=	'menstrualCycle' + j;
								document.getElementById('menstrualCycle' + j).name		=	'menstrualCycle' + j;
								document.getElementById('menstrualCycle' + j).onchange 	= function(){disableDaysCycle(this.value,'daysCycle' + j)}; 
								document.getElementById('edd' + i).id					=	'edd' + j;
								document.getElementById('edd' + j).name					=	'edd' + j;
								document.getElementById('daysCycle' + i).id				=	'daysCycle' + j;
								document.getElementById('daysCycle' + j).name			=	'daysCycle' + j;
								document.getElementById('periodOfGestation' + i).id		=	'periodOfGestation' + j;
								document.getElementById('periodOfGestation' + j).name	=	'periodOfGestation' + j;
								document.getElementById('msdescription' + i).id			=	'msdescription' + j;
								document.getElementById('msdescription' + j).name		=	'msdescription' + j;
								document.getElementById('menDel' + i).id				=	'menDel' + j;
								document.getElementById('menDel' + j).name				=	'menDel' + j;
								document.getElementById('menSno' + i).id				=	'menSno' + j;
								document.getElementById('menSno' + j).name				=	'menSno' + j;
								document.getElementById('menSno' + j).innerHTML			=	j;
								document.getElementById('menDel' + j).onclick			=	function(){deleteRecordFromMenstrualTable(j)};
								menstrualReArangeId(j);
								menstrualDynCalendar(j);
							}(i));	
						}
						document.getElementById('menstrualtablelength').value			=	length-1;
						if(document.getElementById('menstrualtablelength').value == 0) {
							document.getElementById("tblMenstrual").deleteRow(0);
						}										
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('menstrualtablelength').value != 0){
						document.getElementById('menDel' + index).onclick			=	function(){deleteRecordFromMenstrualTable(index)};
					}
				}
			});
		}
	//Detaching calender from the row.
	function menstrualReArangeId(num){
		$('#date'+num).datepicker("destroy");										
	}
	function menstrualDynCalendar(num) {
		$('#date'+num).datepicker({
			maxDate: new Date,
			dateFormat: 'dd/mm/yy',
		});
	}

	//	Adding rows to obstretic history table
	function addRowToObstreticTable(val){
		if(document.getElementById('obstreticHistory').value == "Others" || val==2){
			$('#tblObstretic').empty();
			$('#tblPreBirth').empty();
			flag = "true";
			var s = "<tr><td align=right  width=8% >Others</td><td><input type=hidden id=obstreticHistoryId1 name=obstreticHistoryId1 value=Others></td><td><input type=hidden id=obsId1 name=obsId1 ></td><td><textarea id=remarks1 name=remarks1 rows=3 cols=122></textarea></td></tr>"
			$("#tblObstretic").append(s);
			document.getElementById('obstretictablelength').value = 1;
			document.getElementById('pbirthtablelength').value = 0;
			s="";
		}else{
			if(document.getElementById('obstretictablelength')!=null && document.getElementById('obstretictablelength').value==1 && document.getElementById('obstreticHistoryId1')!=null && document.getElementById('obstreticHistoryId1').value=="Others"){
				$('#obstretictablelength').val('');
				$('#tblObstretic').empty();
				var flag="false";
				if(val!="1" && document.getElementById('obstreticHistory').value == "default"){
					alert("Select Obstretic History");
					flag = "true";
				}
				if (val!="1" && document.getElementById('obstretictablelength').value>=1){
					var a=document.getElementById('obstretictablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('obstreticHistorys'+b).value) == 	(document.getElementById('obstreticHistory').value)  )	{
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
			}else{
				var flag="false";
				if(val!="1" && document.getElementById('obstreticHistory').value == "default"){
					alert("Select Obstretic History");
					flag = "true";
				}
				if (val!="1" && document.getElementById('obstretictablelength').value>=1){
					var a=document.getElementById('obstretictablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('obstreticHistorys'+b).value) == 	(document.getElementById('obstreticHistory').value)  )	{
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
			}
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblObstretic').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblObstretic');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var cheif= document.getElementById('obstreticHistory').value;
			var flag="flase";
			if(mlastRow==-1){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Obstretic History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Marital Status');
				cell3.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Duration of marriage [Years - Months]');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode('Gravida');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(5);
				var textNode = document.createTextNode('Parity');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(6);
				var textNode = document.createTextNode('G/P/L/A');
				cell8.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('obstretictablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(iteration);
				cell0.appendChild(textNode);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'obstreticHistorys' + iteration;
				el2.id = 'obstreticHistorys' + iteration;
				el2.size = 15;
				el2.readonly=true;
				el2.disabled=true;
				el2.value= document.getElementById('obstreticHistory').value;
				
				var elid = document.createElement('input');
				elid.type = 'hidden';
				elid.name = 'obsId' + iteration;
				elid.id = 'obsId' + iteration;
				
				cell2.appendChild(el2); 
				cell2.appendChild(elid); 
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'maritalStatus' + iteration;
				el4.id = 'maritalStatus' + iteration;
				el4.value= document.getElementById('maritalStatus').value;
				el4.size = 11;
				el4.readonly=true;
				el4.disabled=true;
				cell4.appendChild(el4); 
				// create a new cell   --5
				var cell6 = row.insertCell(3);
				var el6 = document.createElement('select') ;
				el6.name = 'obsyears' + iteration;
				el6.id = 'obsyears' + iteration;
				for(i=0;i<20;i++){
					var objOption0 = document.createElement('option') ;
					objOption0.text=i; 
					objOption0.value=i;
					el6.options.add(objOption0)
				}
				var el5 = document.createElement('select');
				el5.name = 'obsmonths' + iteration;
				el5.id = 'obsmonths' + iteration;
				for(i=0;i<12;i++){
					var objOption0 = document.createElement('option') ;
					objOption0.text=i; 
					objOption0.value=i;
					el5.options.add(objOption0)
				}	
				cell6.appendChild(el6);
				cell6.appendChild(el5);
				// create a new cell   --6
				var cell7 = row.insertCell(4);
				var el7 = document.createElement('select');
				el7.name = 'gravida' + iteration;
				el7.id = 'gravida' + iteration;
				var objOption0 = document.createElement('option');
				objOption0.text=""; 
				objOption0.value="";
				el7.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Nulligravida";
				objOption1.value="Nulligravida";
				el7.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="Primigravida";
				objOption2.value="Primigravida";
				el7.options.add(objOption2) 
				var objOption3 = document.createElement('option');
				objOption3.text="Elderly primi"; 
				objOption3.value="Elderly primi";
				el7.options.add(objOption3)
				var objOption3 = document.createElement('option');
				objOption3.text="Multigravida"; 
				objOption3.value="Multigravida";
				el7.options.add(objOption3)
				cell7.appendChild(el7);
				// create a new cell   --7
				var cell8 = row.insertCell(5);
				var el8 = document.createElement('select') ;
				el8.name = 'parity' + iteration;
				el8.id = 'parity' + iteration;
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el8.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Nulliparous";
				objOption1.value="Nulliparous";
				el8.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="Primiparous";
				objOption2.value="Primiparous";
				el8.options.add(objOption2)
				var objOption3 = document.createElement('option');
				objOption3.text="Mutiparous";
				objOption3.value="Mutiparous";
				el8.options.add(objOption3)
				cell8.appendChild(el8);
				// create a new cell   --8
				var cell9 = row.insertCell(6);
				var el9 = document.createElement('input') ;
				el9.type = 'text';
				el9.name = 'gpla' + iteration;
				el9.id = 'gpla' + iteration;
				el9.size = 11;
				cell9.appendChild(el9 );
			}
			addRowToPreBirthTable('');
		}
	}

	//	Adding rows to previous birth details table
	function addRowToPreBirthTable(val){
		var flag="false";
		if(val!="1" && document.getElementById('obstreticHistory').value == "default"){
			flag = "true";
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblPreBirth').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblPreBirth');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			var cheif= document.getElementById('obstreticHistory').value;
			var flag="flase";
			if(mlastRow==-1){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Month / Year');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Method of delivery');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Baby Gender');
				cell4.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode('Delete');
				cell6.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('pbirthtablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="pbSno"+iteration;
				el0.name="pbSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				
				var elid = document.createElement('input');
				elid.type = 'hidden';
				elid.name = 'pbcId' + iteration;
				elid.id = 'pbcId' + iteration;
				
				var el2 = document.createElement('select');
				el2.name = 'mths' + iteration;
				el2.id = 'mths' + iteration;
				for(i=0;i<12;i++){
					var objOption0 = document.createElement('option');
					objOption0.text=i; 
					objOption0.value=i;
					el2.options.add(objOption0)
				}
				var el3 = document.createElement('select') ;
				el3.name = 'yrs' + iteration;
				el3.id = 'yrs' + iteration;
				for(i=0;i<20;i++){
					var objOption0 = document.createElement('option');
					objOption0.text=i; 
					objOption0.value=i;
					el3.options.add(objOption0)
				}
				cell2.appendChild(elid);
				cell2.appendChild(el2);
				cell2.appendChild(el3);
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('select');
				el4.name = 'methodOfDelivery' + iteration;
				el4.id = 'methodOfDelivery' + iteration;
				var objOption0 = document.createElement('option');
				objOption0.text=""; 
				objOption0.value="";
				el4.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Abortion"; 
				objOption1.value="Abortion";
				el4.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="NVD";
				objOption2.value="NVD";
				el4.options.add(objOption2)
				var objOption3 = document.createElement('option');
				objOption3.text="LSCS"; 
				objOption3.value="LSCS";
				el4.options.add(objOption3)
				cell4.appendChild(el4);
				// create a new cell   --4
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('select');
				el5.name = 'babyGender' + iteration;
				el5.id = 'babyGender' + iteration;
				var objOption0 = document.createElement('option') ;
				objOption0.text=""; 
				objOption0.value="";
				el5.options.add(objOption0)
				var objOption1 = document.createElement('option') ;
				objOption1.text="Male"; 
				objOption1.value="Male";
				el5.options.add(objOption1)
				var objOption2 = document.createElement('option') ;
				objOption2.text="Female";
				objOption2.value="Female";
				el5.options.add(objOption2)
				var objOption3 = document.createElement('option') ;
				objOption3.text="Intermediate";
				objOption3.value="Intermediate";
				el5.options.add(objOption3)
				var el5a = document.createElement('input');
				el5a.type ="button";
				el5a.value = "Add";
				el5a.onclick=function (){ addRowToPreBirthTable('') };
				cell5.appendChild(el5);
				cell5.appendChild(el5a);
				// create a new cell for delete
				var cell6 = row.insertCell(4);
				var el6 = document.createElement('img');
				el6.name = 'pbDel' + iteration;
				el6.id = 'pbDel' + iteration;
				el6.src="images/delete.png";
				el6.onclick = function(){deleteRecordFromPreBirthTable(iteration)};
				cell6.appendChild(el6);
			}
			return false;
		}
	}

	//Deleting Row from PreBirthTable.
	function deleteRecordFromPreBirthTable(index) {
		document.getElementById('pbDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('pbDel' + index).onclick			=	function(){deleteRecordFromPreBirthTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('pbirthtablelength').value;
						var pcbHisID		=	document.getElementById('pbcId'+index).value;
						document.getElementById("tblPreBirth").deleteRow(index);
						if(pcbHisID!=""){
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientChildBirthDetailsTbl&column=id&id="+pcbHisID,
								success: function(data){ }
							});
						}
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('pbcId'+i).id					=	'pbcId' + j;
								document.getElementById('pbcId'+j).name					=	'pbcId' + j;
								document.getElementById('mths'+i).id					=	'mths' + j;
								document.getElementById('mths'+j).name					=	'mths' + j;
								document.getElementById('yrs'+i).id						=	'yrs' + j;
								document.getElementById('yrs'+j).name					=	'yrs' + j;
								document.getElementById('methodOfDelivery' + i).id		=	'methodOfDelivery' + j;
								document.getElementById('methodOfDelivery' + j).name	=	'methodOfDelivery' + j;
								document.getElementById('babyGender' + i).id			=	'babyGender' + j;
								document.getElementById('babyGender' + j).name			=	'babyGender' + j;
								document.getElementById('pbDel' + i).id					=	'pbDel' + j;
								document.getElementById('pbDel' + j).name				=	'pbDel' + j;
								document.getElementById('pbSno' + i).id					=	'pbSno' + j;
								document.getElementById('pbSno' + j).name				=	'pbSno' + j;
								document.getElementById('pbSno' + j).innerHTML 			=	j;
								document.getElementById('pbDel' + j).onclick			=	function(){deleteRecordFromPreBirthTable(j)};
							}(i));	
						}
						document.getElementById('pbirthtablelength').value				=	length-1;
						if(document.getElementById('pbirthtablelength').value == 0) {
							document.getElementById("tblPreBirth").deleteRow(0);
							var obsChID=document.getElementById('obsId1').value;
							if(obsChID!=""){
								$.ajax({
									type: "GET",
									url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientObstetricHistoryTbl&column=id&id="+obsChID,
									success: function(data){ }
								});
							}
							
							document.getElementById("tblObstretic").deleteRow(1);
							document.getElementById("tblObstretic").deleteRow(0);
							document.getElementById('obstretictablelength').value		=	0;
						
							
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('pbirthtablelength').value != 0){
						document.getElementById('pbDel' + index).onclick			=	function(){deleteRecordFromPreBirthTable(index)};
					}
				}
			});
	}

	//	Adding rows to general examination table
	var h = "";
	var w = "";
	function addRowToGeneralTable()	{
		var flag="false";
		if(document.getElementById('generalExam').value == "default"){
			alert("Select General Examination");
			flag = "true";
		}
		if (document.getElementById('generaltablelength').value>=1) {
			var a=document.getElementById('generaltablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if(  (document.getElementById('hgeneralExams'+b).value) == 	(document.getElementById('generalExam').value)  ) {
					alert('Record Already there, Update that Record');
					flag="true";
				}
			}
		}
		if (flag!="true"){
			var mlastRow=document.getElementById('tblGeneral').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblGeneral');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var cheif= document.getElementById('generalExam').value;
			var flag="flase";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('General Examination');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Built');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Edema');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Decubitus/Thyromegaly');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('Description');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Height [ fts-inches-cms ]');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(7);
				var textNode = document.createTextNode('Weight [ kg(s)./ pnd(s).]');
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(8);
				var textNode = document.createTextNode('BMR');
				cell9.appendChild(textNode);
				var cell10 = row.insertCell(9);
				var textNode = document.createTextNode('BMI');
				cell10.appendChild(textNode);
				var cell11 = row.insertCell(10);
				var textNode = document.createTextNode('Head Circumference [ Cm ]');
				cell11.appendChild(textNode);
				var cell11 = row.insertCell(11);
				var textNode = document.createTextNode('Others');
				cell11.appendChild(textNode);
				var cell12 = row.insertCell(12);
				var textNode = document.createTextNode('Delete');
				cell12.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('generaltablelength').value=iteration;
			if(mlastRow>=0) {
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="gSno"+iteration;
				el0.name="gSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				// create a new cell  --2
				var genExa = document.getElementById('generalExam').value;
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'hgeneralExams' + iteration;
				el2h.id = 'hgeneralExams' + iteration;
				el2h.value = document.getElementById('generalExam').value;
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'generalExams' + iteration;
				el2.id = 'generalExams' + iteration;
				el2.setAttribute('class','input_field_color');
				el2.size = 15;
				el2.readonly=true;
				el2.disabled=true;
				getClinicalDescriptionFromId(document.getElementById('generalExam').value,'generalExams','generalExams',	iteration);
				cell2.appendChild(el2);
				cell2.appendChild(el2h);
				// create a new cell   --3
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('select');
				el4.name = 'built' + iteration;
				el4.id = 'built' + iteration;
				el4.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option') ;
				objOption0.text="";
				objOption0.value="";
				el4.options.add(objOption0)
				var objOption1 = document.createElement('option') ;
				objOption1.text="Normal";
				objOption1.value="Normal";
				el4.options.add(objOption1)
				var objOption2 = document.createElement('option') ;
				objOption2.text="Short";
				objOption2.value="Short";
				el4.options.add(objOption2)
				var objOption3 = document.createElement('option') ;
				objOption3.text="Tall Stature";
				objOption3.value="Tall Stature";
				el4.options.add(objOption3)
				if(genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el4.readonly = true;
					el4.disabled = true;
				}
				cell4.appendChild(el4);
				// create a new cell   --4
				var cell5 = row.insertCell(3);
				var el5 = document.createElement('select');
				el5.name = 'edema' + iteration;
				el5.id = 'edema' + iteration;
				el5.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el5.options.add(objOption0)
				var objOption1 = document.createElement('option') ;
				objOption1.text="Pedal";
				objOption1.value="Pedal";
				el5.options.add(objOption1)
				var objOption2 = document.createElement('option') ;
				objOption2.text="Generalized";
				objOption2.value="Generalized";
				el5.options.add(objOption2)
				var objOption3 = document.createElement('option') ;
				objOption3.text="Localized";
				objOption3.value="Localized";
				el5.options.add(objOption3)
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el5.readonly = true;
					el5.disabled = true;
				}
				cell5.appendChild(el5);
				// create a new cell   --5
				var cell6 = row.insertCell(4);
				var el6 = document.createElement('select') ;
				el6.name = 'decuThyr' + iteration;
				el6.id = 'decuThyr' + iteration;
				el6.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option');
				objOption0.text="";
				objOption0.value="";
				el6.options.add(objOption0)
				var objOption1 = document.createElement('option');
				objOption1.text="Yes";
				objOption1.value="Yes";
				el6.options.add(objOption1)
				var objOption2 = document.createElement('option');
				objOption2.text="No";
				objOption2.value="No";
				el6.options.add(objOption2)
				if(genExa=="1001" || genExa=="1002" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el6.readonly = true;
					el6.disabled = true;
				}
				cell6.appendChild(el6); 
				// create a new cell   --6
				var cell7 = row.insertCell(5);
				var el7 = document.createElement('select');
				el7.name = 'gedescription' + iteration;
				el7.id = 'gedescription' + iteration;
				el7.setAttribute('class','input_field_color');
				if(genExa=='1002' || genExa=='1006' ){
					var objOption0 = document.createElement('option');
					objOption0.text=""; 
					objOption0.value="";
					el7.options.add(objOption0)
					var objOption1 = document.createElement('option');
					objOption1.text="Present";
					objOption1.value="Present";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option');
					objOption2.text="Not Present"; 
					objOption2.value="Not Present";
					el7.options.add(objOption2)
				}
				if(genExa == '1004'){
					var objOption0 = document.createElement('option');
					objOption0.text="";
					objOption0.value="";
					el7.options.add(objOption0)
					var objOption1 = document.createElement('option');
					objOption1.text="Central";
					objOption1.value="Central";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option');
					objOption2.text="Peripheral"; 
					objOption2.value="Peripheral";
					el7.options.add(objOption2)
					var objOption3 = document.createElement('option');
					objOption3.text="Mixed";
					objOption3.value="Mixed";
					el7.options.add(objOption3)
				}
				if(genExa == '1007'){
					var objOption0 = document.createElement('option');
					objOption0.text="";
					objOption0.value="";
					el7.options.add(objOption0)
					var objOption1 = document.createElement('option');
					objOption1.text="Supraclavicular fossa";
					objOption1.value="Supraclavicular fossa";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option');
					objOption2.text="Axillary glands";
					objOption2.value="Axillary glands";
					el7.options.add(objOption2)
					var objOption3 = document.createElement('option');
					objOption3.text="Supratraochlear lymph nodes";
					objOption3.value="Supratraochlear lymph nodes";
					el7.options.add(objOption3)
					var objOption4 = document.createElement('option');
					objOption4.text="Inquinal nodes";
					objOption4.value="Inquinal nodes";
					el7.options.add(objOption4)
					var objOption5 = document.createElement('option');
					objOption5.text="Scalene nodes";
					objOption5.value="Scalene nodes";
					el7.options.add(objOption5)
				}
				if(genExa == '1008'){
					var objOption0 = document.createElement('option');
					objOption0.text="";
					objOption0.value="";
					el7.options.add(objOption0)
					var objOption1 = document.createElement('option');
					objOption1.text="Grade I";
					objOption1.value="Grade I";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option');
					objOption2.text="Grade II";
					objOption2.value="Grade II";
					el7.options.add(objOption2)
					var objOption3 = document.createElement('option');
					objOption3.text="Grade III";
					objOption3.value="Grade III";
					el7.options.add(objOption3)
					var objOption4 = document.createElement('option');
					objOption4.text="Grade IV";
					objOption4.value="Grade IV";
					el7.options.add(objOption4)
				}
				if(genExa == '1013'){
					var objOption0 = document.createElement('option');
					objOption0.text="";
					objOption0.value="";
					el7.options.add(objOption0)
					var objOption1 = document.createElement('option');
					objOption1.text="Normal";
					objOption1.value="Normal";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option');
					objOption2.text="Abnormal";
					objOption2.value="Abnormal";
					el7.options.add(objOption2)
				}
				if(genExa=="1001" || genExa=="1003" || genExa=="1005" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1014" ){
					el7.readonly = true;
					el7.disabled = true;
				}
				cell7.appendChild(el7);
				// create a new cell   --7
				var cell8 = row.insertCell(6);
				var el8 = document.createElement('input') ;
				el8.type = 'text';
				el8.name = 'heightFeet' + iteration;
				el8.id = 'heightFeet' + iteration;
				el8.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker');
				el8.maxLength = 1;
				el8.size = 1;
				el8.onblur=function(){calculateCmsFromFeets('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};			  
				var el81 = document.createElement('input') ;
				el81.type = 'text';
				el81.name = 'heightInches' + iteration;
				el81.id = 'heightInches' + iteration;
				el81.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
				el81.maxLength = 2;
				el81.size = 2;
				el81.onblur=function(){calculateCmsFromInches('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};	
				var el82 = document.createElement('input') ;
				el82.type = 'text';
				el82.name = 'height' + iteration;
				el82.id = 'height' + iteration;
				el82.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
				el82.maxLength = 3;
				el82.size = 3;
				el82.onblur=function(){calculateFeetInchesFromCms(this.value,'heightFeet'+iteration,'heightInches'+iteration)};
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el8.readonly = true;
					el8.disabled = true;
					el81.readonly = true;
					el81.disabled = true;
					el82.readonly = true;
					el82.disabled = true;
				}
				cell8.appendChild(el8);
				cell8.appendChild(el81);
				cell8.appendChild(el82);
				// create a new cell   --8
				var cell9 = row.insertCell(7);
				var el9 = document.createElement('input') ;
				el9.type = 'text';
				el9.name = 'weight' + iteration;
				el9.id = 'weight' + iteration;
				el9.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
				el9.maxLength = 3;
				el9.size = 3;
				el9.onblur=function(){calculatePounds(this.value,'weightPounds'+iteration)};
				var el91 = document.createElement('input') ;
				el91.type = 'text';
				el91.name = 'weightPounds' + iteration;
				el91.id = 'weightPounds' + iteration;
				el91.setAttribute('class','input_field_medium validate[custom[integer]] text-input datepicker ');
				el91.maxLength = 3;
				el91.size = 3;
				el91.onblur=function(){calculateWeightinKgs(this.value,'weight'+iteration)};
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1013" || genExa=="1014"){
					el9.readonly = true;
					el9.disabled = true;
					el91.readonly = true;
					el91.disabled = true;
				}
				cell9.appendChild(el9); 
				cell9.appendChild(el91);
				// create a new cell   --9
				var cell10 = row.insertCell(8);
				var el10 = document.createElement('input') ;
				el10.type = 'text';
				el10.name = 'bmr' + iteration;
				el10.id = 'bmr' + iteration;
				el10.setAttribute('class','input_field_color');
				el10.size = 6;
				// el10.disabled = true;
				el10.readOnly = true;
				if(genExa=="1011" || genExa=="1012"){
					h = document.getElementById('height' + iteration).value;
					el10.disabled = false;
				}else{
					el10.disabled = true;
				}
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el10.readonly = true;
				}
				cell10.appendChild(el10 );
				// create a new cell   --10
				var cell11 = row.insertCell(9);
				var el11 = document.createElement('input') ;
				el11.type = 'text';
				el11.name = 'bmi' + iteration;
				el11.id = 'bmi' + iteration;
				el11.setAttribute('class','input_field_color');
				el11.size = 6;
				// el11.disabled = true;
				el11.readOnly = true;
				if(genExa=="1011" || genExa=="1012"){
					h = document.getElementById('height' + iteration).value;
					el11.disabled = false;
				}else{
					el11.disabled = true;
				}
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el11.readonly = true;
				}
				cell11.appendChild(el11);
				// create a new cell   --11
				var cell12 = row.insertCell(10);
				var el12 = document.createElement('input') ;
				el12.type = 'text';
				el12.name = 'headCircum' + iteration;
				el12.id = 'headCircum' + iteration;
				el12.setAttribute('class','input_field_color');
				el12.maxLength = 4;
				el12.size = 11;
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013"){
					el12.readonly = true;
					el12.disabled = true;
				}
				cell12.appendChild(el12);
				// create a new cell   --12
				var cell13 = row.insertCell(11);
				var el13 = document.createElement('input') ;
				el13.type = 'text';
				el13.name = 'others' + iteration;
				el13.id = 'others' + iteration;
				el13.setAttribute('class','input_field_color');
				el13.size = 11;
				if(genExa=="1001" || genExa=="1002" || genExa=="1003" || genExa=="1004" || genExa=="1005" || genExa=="1006" || genExa=="1007" || genExa=="1008" || genExa=="1009" || genExa=="1010" || genExa=="1011" || genExa=="1012" || genExa=="1013" || genExa=="1014"){
					el13.readonly = true;
					el13.disabled = true;
				}
				cell13.appendChild(el13);
				// Create a cell for delete button
				var cell14 = row.insertCell(12);
				var el14 = document.createElement('img');
				el14.name = 'gdel' + iteration;
				el14.id = 'gdel' + iteration;
				el14.src="images/delete.png";
				el14.onclick = function(){deleteRecordFromGeneralTable(iteration)};
				cell14.appendChild(el14);
			}
		}
		$("#patientHistory").validationEngine();
	}

	//Deleting row from GeneralTable
	function deleteRecordFromGeneralTable(index) {
		document.getElementById('gdel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('gdel' + index).onclick			=	function(){deleteRecordFromGeneralTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('generaltablelength').value;
						document.getElementById("tblGeneral").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('hgeneralExams'+i).id			=	'hgeneralExams' + j;
								document.getElementById('hgeneralExams'+j).name			=	'hgeneralExams' + j;
								document.getElementById('generalExams'+i).id			=	'generalExams' + j;
								document.getElementById('generalExams'+j).name			=	'generalExams' + j;
								document.getElementById('built' + i).id					=	'built' + j;
								document.getElementById('built' + j).name				=	'built' + j;
								document.getElementById('edema' + i).id					=	'edema' + j;
								document.getElementById('edema' + j).name				=	'edema' + j;
								document.getElementById('decuThyr' + i).id				=	'decuThyr' + j;
								document.getElementById('decuThyr' + j).name			=	'decuThyr' + j;
								document.getElementById('gedescription' + i).id			=	'gedescription' + j;
								document.getElementById('gedescription' + j).name		=	'gedescription' + j;
								document.getElementById('heightFeet' + i).id			=	'heightFeet' + j;
								document.getElementById('heightFeet' + j).name			=	'heightFeet' + j;
								document.getElementById('heightFeet' + j).onblur		=	function(){calculateCmsFromFeets('heightFeet'+j,'heightInches'+j,'height'+j)};			  
								document.getElementById('heightInches' + i).id			=	'heightInches' + j;
								document.getElementById('heightInches' + j).name		=	'heightInches' + j;
								document.getElementById('heightInches' + j).onblur		=	function(){calculateCmsFromInches('heightFeet'+j,'heightInches'+j,'height'+j)};
								document.getElementById('height' + i).id				=	'height' + j;
								document.getElementById('height' + j).name				=	'height' + j;
								document.getElementById('height' + j).onblur			=	function(){calculateFeetInchesFromCms(this.value,'heightFeet'+j,'heightInches'+j)};
								document.getElementById('weight' + i).id				=	'weight' + j;
								document.getElementById('weight' + j).name				=	'weight' + j;
								document.getElementById('weight' + j).onblur			=	function(){calculatePounds(this.value,'weightPounds'+j)};
								document.getElementById('weightPounds' + i).id			=	'weightPounds' + j;
								document.getElementById('weightPounds' + j).name		=	'weightPounds' + j;
								document.getElementById('weightPounds' + j).onblur		=	function(){calculateWeightinKgs(this.value,'weight'+j)};
								document.getElementById('bmr' + i).id					=	'bmr' + j;
								document.getElementById('bmr' + j).name					=	'bmr' + j;
								document.getElementById('bmi' + i).id					=	'bmi' + j;
								document.getElementById('bmi' + j).name					=	'bmi' + j;
								document.getElementById('headCircum' + i).id			=	'headCircum' + j;
								document.getElementById('headCircum' + j).name			=	'headCircum' + j;
								document.getElementById('others' + i).id				=	'others' + j;
								document.getElementById('others' + j).name				=	'others' + j;
								document.getElementById('gdel' + i).id					=	'gdel' + j;
								document.getElementById('gdel' + j).name				=	'gdel' + j;
								document.getElementById('gSno' + i).id					=	'gSno' + j;
								document.getElementById('gSno' + j).name				=	'gSno' + j;
								document.getElementById('gSno' + j).innerHTML 			=	j;
								document.getElementById('gdel' + j).onclick				=	function(){deleteRecordFromGeneralTable(j)};
							}(i));	
						}
						document.getElementById('generaltablelength').value				=	length-1;
						if(document.getElementById('generaltablelength').value == 0) {
							document.getElementById("tblGeneral").deleteRow(0);
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('generaltablelength').value != 0){
						document.getElementById('gdel' + index).onclick			=	function(){deleteRecordFromGeneralTable(index)};
					}
				}
			});
	}
	
	
	function addRowAppointmentDetails(scheData) {
		var mlastRow=document.getElementById('appointmentTable').rows.length-1;
		var tbl = document.getElementById('appointmentTable');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
		$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell1 = row.insertCell(0);
			var textNode1 = document.createTextNode('ScheduleID');
			cell1.appendChild(textNode1);
			var cell2 = row.insertCell(1);
			var textNode2 = document.createTextNode('PatientId');
			cell2.appendChild(textNode2);
			var cell3 = row.insertCell(2);
			var textNode3 = document.createTextNode('Schedule Date');
			cell3.appendChild(textNode3);
			var cell4 = row.insertCell(3);
			var textNode4 = document.createTextNode('From Time');
			cell4.appendChild(textNode4);
			var cell5 = row.insertCell(4);
			var textNode5 = document.createTextNode('To Time');
			cell5.appendChild(textNode5);
			var cell6 = row.insertCell(5);
			var textNode6 = document.createTextNode('Doctor Name');
			cell6.appendChild(textNode6);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('appointmentTableLength').value=iteration;
		if(mlastRow>=0){
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 		= 	row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'text';
			el0.name = 'sch' + iteration;
			el0.id = 'sch' + iteration;
			el0.readOnly=true;
			el0.value = scheData.scheId;
			cell0.appendChild(el0); 
			
			var cell1 		= 	row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'pat' + iteration;
			el1.id = 'pat' + iteration;
			el1.readOnly=true;
			el1.value = scheData.PatId;
			cell1.appendChild(el1); 
			//changes
			var cell2 		= 	row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'scdate' + iteration;
			el2.id = 'scdate' + iteration;
			el2.readOnly=true;
			el2.value = scheData.scheDate;
			cell2.appendChild(el2);
			
			var cell3 		= 	row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'scfrtime' + iteration;
			el3.id = 'scfrtime' + iteration;
			el3.readOnly=true;
			el3.value = scheData.scFromtime;
			cell3.appendChild(el3);
			
			var cell4 		= 	row.insertCell(4);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'sctotime' + iteration;
			el4.id = 'sctotime' + iteration;
			el4.readOnly=true;
			el4.value = scheData.scTotime;
			cell4.appendChild(el4);
			
			var cell5 		= 	row.insertCell(5);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.name = 'doc' + iteration;
			el5.id = 'doc' + iteration;
			el5.readOnly=true;
			el5.value = scheData.docName;
			cell5.appendChild(el5);
			
		}
	}
	$('#tab6').live('click', function (event){
	   	var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var patId=document.getElementById('patientID').value;
		var tatId=document.getElementById('tatId').value;
		var docId=document.getElementById('consDoctorId').value;
	 
	   		if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){		    
		    //document.getElementById('chkros_All').style ='display:none';
			//document.getElementById('chkge_All').style ='display:none';
			document.getElementById('pendingInvestigaionRow').style='display:none';
			document.getElementById('followupadviceRow').style='display:none';
		}
	});
	
	$('#tab7').live('click', function (event){
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var patId=document.getElementById('patientID').value;
		var tatId=document.getElementById('tatId').value;
		var docId=document.getElementById('consDoctorId').value;
		
		document.getElementById("patNamePP").value=window.opener.document.getElementById('patName').innerHTML;
		document.getElementById("patGenderPP").value=window.opener.document.getElementById('gender').innerHTML;
		document.getElementById("patAgePP").value=window.opener.document.getElementById('years').innerHTML;
		document.getElementById("patAttndDocPP").value=window.opener.document.getElementById('doctor').innerHTML;
		
		if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){		    
		    document.getElementById('chkros_All').style ='display:none';
			document.getElementById('chkge_All').style ='display:none';
			document.getElementById('pendingInvestigaionRow').style='display:none';
			document.getElementById('followupadviceRow').style='display:none';
		}
		if(document.getElementById("ccTblPPL").value>0){
			$("#ccTblPP tr").remove();
			document.getElementById("ccTblPPL").value=0;
		}if(document.getElementById("presentIllnessTblPPL").value>0){
			$("#presentIllnessTblPP tr").remove();
			document.getElementById("presentIllnessTblPPL").value=0;
		}if(document.getElementById("painScoreTblPPL").value>0){
			$("#painScoreTblPP tr").remove();
			document.getElementById("painScoreTblPPL").value=0;
		}
		/* if(document.getElementById("examinationTblPPL").value>0){
			$("#examinationTblPP tr").remove();
			document.getElementById("examinationTblPPL").value=0;
		} */
		if(document.getElementById("patientAllergiesTblPPL").value>0){
			$("#patientAllergiesTblPP tr").remove();
			document.getElementById("patientAllergiesTblPPL").value=0;
		}if(document.getElementById("medHistTblPPL").value>0){
			$("#medHistTblPP tr").remove();
			document.getElementById("medHistTblPPL").value=0;
		}if(document.getElementById("surgHistTblPPL").value>0){
			$("#surgHistTblPP tr").remove();
			document.getElementById("surgHistTblPPL").value=0;
		}if(document.getElementById("immunizationTblPPL").value>0){
			$("#immunizationTblPP tr").remove();
			document.getElementById("immunizationTblPPL").value=0;
		}if(document.getElementById("famHistTblPPL").value>0){
			$("#famHistTblPP tr").remove();
			document.getElementById("famHistTblPPL").value=0;
		}if(document.getElementById("persHistTblPPL").value>0){
			$("#persHistTblPP tr").remove();
			document.getElementById("persHistTblPPL").value=0;
		}/*if(document.getElementById("coMorbidTblPPL").value>0){
			$("#coMorbidTblPP tr").remove();
			document.getElementById("coMorbidTblPPL").value=0;
		}*/if(document.getElementById("medicationTblPPL").value>0){
			$("#medicationTblPP tr").remove();
			document.getElementById("medicationTblPPL").value=0;
		}if(document.getElementById("occupationalTblPPL").value>0){
			$("#occupationalTblPP tr").remove();
			document.getElementById("occupationalTblPPL").value=0;
		}if(document.getElementById("obstetricTblPPL").value>0){
			$("#obstetricTblPP tr").remove();
			document.getElementById("obstetricTblPPL").value=0;
		}if(document.getElementById("menstrualTblPPL").value>0){
			$("#menstrualTblPP tr").remove();
			document.getElementById("menstrualTblPPL").value=0;
		}if(document.getElementById("birthTblPPL").value>0){
			$("#birthTblPP tr").remove();
			document.getElementById("birthTblPPL").value=0;
		}if(document.getElementById("vitalsTblPPL").value>0){
			$("#vitalsTblPP tr").remove();
			document.getElementById("vitalsTblPPL").value=0;
		}if(document.getElementById("rosTblPPL").value>0){
			$("#rosTblPP tr").remove();
			document.getElementById("rosTblPPL").value=0;
		}if(document.getElementById("genExamTblPPL").value>0){
			$("#genExamTblPP tr").remove();
			document.getElementById("genExamTblPPL").value=0;
		}if(document.getElementById("finalDiagnosisTblPPL").value>0){
			$("#finalDiagnosisTblPP tr").remove();
			document.getElementById("finalDiagnosisTblPPL").value=0;
		}if(document.getElementById("provDiagnosisTblPPL").value>0){
			$("#provDiagnosisTblPP tr").remove();
			document.getElementById("provDiagnosisTblPPL").value=0;
		}if(document.getElementById("dietTblPPL").value>0){
			$("#dietTblPP tr").remove();
			document.getElementById("dietTblPPL").value=0;
		}if(document.getElementById("drugsTblPPL").value>0){
			$("#drugsTblPP tr").remove();
			document.getElementById("drugsTblPPL").value=0;
		}if(document.getElementById("servicesTblPPL").value>0){
			$("#servicesTblPP tr").remove();
			document.getElementById("servicesTblPPL").value=0;
		}if(document.getElementById("genInstTblPPL").value>0){
			$("#genInstTblPP tr").remove();
			document.getElementById("genInstTblPPL").value=0;
		}if(document.getElementById("procTblPPL").value>0){
			$("#procTblPP tr").remove();
			document.getElementById("procTblPPL").value=0;
		}if(document.getElementById("reffTblPPL").value>0){
			$("#reffTblPP tr").remove();
			document.getElementById("reffTblPPL").value=0;
		}if(document.getElementById("adviceTblPPL").value>0){
			$("#adviceTblPP tr").remove();
			document.getElementById("adviceTblPPL").value=0;
		}if(document.getElementById("adviceAdmissionTblPPL").value>0){
			$("#adviceAdmissionTblPP tr").remove();
			document.getElementById("adviceAdmissionTblPPL").value=0;
		}if(document.getElementById("pendingIvestigationsTblPPL").value>0){
			$("#pendingIvestigationsTblPP tr").remove();
			document.getElementById("pendingIvestigationsTblPPL").value=0;
		}if(document.getElementById("followupAdviceTblPPL").value>0){
			$("#followupAdviceTblPP tr").remove();
			document.getElementById("followupAdviceTblPPL").value=0;
		}if(document.getElementById("nextAppointmentTableLengthPP").value>0){
			$("#nextAppointmentTablePP tr").remove();
			document.getElementById("nextAppointmentTableLengthPP").value=0;
		}
		//getSignOffUser(epdId,tatId);
		$.ajax({
			type: "get",
			url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.doctorDetails.length){
					$.each(data.doctorDetails, function(i,data){
						if(document.getElementById("noteSignOftime1").value=="" || document.getElementById("noteSignOfUser1").value==""){
							document.getElementById("noteSignOftime1").value	=	data.signOffDate;
							document.getElementById("noteSignOfUser1").value	=	data.userName+"-"+data.doctorFullName;
						}
						if(data.tatDoctorFullName!=""){
							document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
							document.getElementById('attndDoc').innerHTML = data.tatDoctorFullName;
							document.getElementById('speciality').innerHTML = data.tatDocDeptDesc;
						}
					});
				}
				getChiefComplaintsForPP(epdId,epdType,tatId);
				//getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId);
				//getLevelWiseExaminationsForPP(epdId,epdType,tatId);
				getPatHistPresentIllnessForPP(epdId,epdType,tatId);
				getPatAllergiesForPP(epdId,epdType);
				getSurgicalHistoryForPP(epdId,epdType,tatId);
				getImmunizationForPP(epdId,epdType,tatId);
				getFamilyHistoryForPP(epdId,epdType,tatId);
				getPersonalHistoryForPP(epdId,epdType,tatId);
				getPatPainScoreForPP(epdId,epdType,tatId);
				//getCoMorbidForPP(epdId,epdType);
				getMedicationHistForPP(epdId,epdType,tatId);
				getOccupationalHistForPP(epdId,epdType,tatId);
				getMenstrualHistForPP(epdId,epdType,tatId);
				getObstetricHistForPP(epdId,epdType,tatId);
				getChildBirthForPP(epdId,epdType,tatId);
				getVitalsForPP(epdId,epdType);
				getROSForPP(epdId,epdType,tatId);
				getGenExaminationForPP(epdId,epdType,tatId);
				getDiagnosisForPP(epdId,epdType,tatId);
				getServicesForPP(epdId,epdType,docId,tatId);
				getOpdDrugsForPP(epdId,epdType,docId,tatId);
				getIpdDrugsForPP(epdId,epdType,tatId);
				getDietForPP(epdId,epdType);
				getGenInstructionsForPP(epdId,epdType);
				getProceduresForPP(epdId,epdType,tatId);
				getCrossReferenceForPP(epdId,epdType,tatId);
				getScheduleDetailsOfPatientPP(patId,tatId);
				getPhysicianAdviceForPP(epdId,epdType,docId,tatId);
				getPendingInvestigationForPP(epdId,epdType,docId,tatId);
				getFollowUpAdviceForPP(epdId,epdType,docId,tatId);	
			}
		});
		
		
	});
	
	function getSignOffUser(epdId,tatId){
		
	}
	
	function getChiefComplaintsForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){if(data.ccNameId!='others' && data.ccNameId!='' ){
								document.getElementById('ccRowPP').style="display:table-row";
								addRowToChiefComplaintPP(data);
							}else{
								if(data.ccDesc!='others' && data.ccDesc!='' ){
								document.getElementById('ccRowPP').style="table-row";
								addRowToChiefComplaintPP(data);
								}else{
									document.getElementById('ccRowPP').style="display:none";
								}
							}
							}else{
								if(data.ccDesc!='others' && data.ccName!='' || data.ccDesc!=''  ){
								document.getElementById('ccRowPP').style="display:table-row";
								addRowToChiefComplaintPP(data);
								}else{
									document.getElementById('ccRowPP').style="display:none";
								}
							}
						}else{
							if(data.ccDesc!='others' || data.ccDesc!='' && data.ccName!='' ){
								document.getElementById('ccRowPP').style="display:table-row";
								addRowToChiefComplaintPP(data);
								}else{
									document.getElementById('ccRowPP').style="display:none";
								}
						}
					});
				}else{
					document.getElementById('ccRowPP').style="display:none";
				}
			}
		});
		
	}
	
	function addRowToChiefComplaintPP(data){
		var mlastRow=document.getElementById('ccTblPP').rows.length-1;
		var tbl = document.getElementById('ccTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Chief Complaint');
			cell2.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell5.appendChild(textNode);
			var cell51 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell51.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('ccTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'ccCheckPP' + iteration;
			el0.id 		= 	'ccCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="ccNamePP"+iteration;
			el1.name="ccNamePP"+iteration;
			if(data.ccName==''){
				var textNode = document.createTextNode('Others');
				el1.appendChild(textNode);
			}else{
				var textNode = document.createTextNode(data.ccName);
				el1.appendChild(textNode);
			}
			cell1.appendChild(el1);
			// create a new cell   --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="ccDescPP"+iteration;
			el2.name="ccDescPP"+iteration;
			var textNode = document.createTextNode(data.ccDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			// create a new cell   --3
			var cell21 = row.insertCell(3);
			var el21=document.createElement("div");
			el21.id="ccUserPP"+iteration;
			el21.name="ccUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el21.appendChild(textNode);
			cell21.appendChild(el21);
		}
	}
		
	
	function getPatHistPresentIllnessForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToPatHistoryIllnessPP(data);
							}else{
								addRowToPatHistoryIllnessPP(data);
							}
						}else{
							addRowToPatHistoryIllnessPP(data);
						}
					});
				}else{
					document.getElementById('patHistRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToPatHistoryIllnessPP(data){
		var mlastRow=document.getElementById('presentIllnessTblPP').rows.length-1;
		var tbl = document.getElementById('presentIllnessTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell21 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell21.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('presentIllnessTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'prsntIllCheckPP' + iteration;
			el0.id 		= 	'prsntIllCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="prsntIllDescPP"+iteration;
			el1.name="prsntIllDescPP"+iteration;
			var textNode = document.createTextNode(data.illnessDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="prsntIllUserPP"+iteration;
			el12.name="prsntIllUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	//PainScore
	function getPatPainScoreForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPainScoreForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToPatPainScorePP(data);
							}else{
								addRowToPatPainScorePP(data);
							}
						}else{
							addRowToPatPainScorePP(data);
						}
					});
				}else{
					document.getElementById('patPainScoreRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToPatPainScorePP(data){
		var mlastRow=document.getElementById('painScoreTblPP').rows.length-1;
		var tbl = document.getElementById('painScoreTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Pain Score');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Remarks');
			cell3.appendChild(textNode);
			var cell21 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell21.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('painScoreTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'painScoreCheckPP' + iteration;
			el0.id 		= 	'painScoreCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="painScoreValuePP"+iteration;
			el1.name="painScoreValuePP"+iteration;
			var textNode = document.createTextNode(data.painScoreValue);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="painScoreRemarksPP"+iteration;
			el12.name="painScoreRemarksPP"+iteration;
			var textNode = document.createTextNode(data.painScoreRemarks);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
			// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el12=document.createElement("div");
			el12.id="painScoreUserPP"+iteration;
			el12.name="painScoreUserPP"+iteration;
			var textNode = document.createTextNode(data.painScoreUser);
			el12.appendChild(textNode);
			cell3.appendChild(el12);
		}
	}
	function getPatAllergiesForPP(epdId,epdType){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPatAllergiesForPP&episodeId="+epdId+"&episodeType="+epdType,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToPatAllergiesForPP(data);
					});
				}else{
					document.getElementById('allergiesPP').style="display:none";
				}
			}
		});
		
	}
	
	function addRowToPatAllergiesForPP(data){
		var mlastRow=document.getElementById('patientAllergiesTblPP').rows.length-1;
		var tbl = document.getElementById('patientAllergiesTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode('Allergy');
			cell1.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Allergen');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Reaction');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(4);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('patientAllergiesTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'allergyCheckPP' + iteration;
			el0.id 		= 	'allergyCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="allergyPP"+iteration;
			el1.name="allergyPP"+iteration;
			var textNode = document.createTextNode(data.allergy);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell   --2
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id="allergenPP"+iteration;
			el2.name="allergenPP"+iteration;
			var textNode = document.createTextNode(data.allergen);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			// create a new cell   --3
			var cell3 = row.insertCell(3);
			var el3=document.createElement("div");
			el3.id="reactionPP"+iteration;
			el3.name="reactionPP"+iteration;
			var textNode = document.createTextNode(data.reaction);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			// create a new cell   --4
			var cell34 = row.insertCell(4);
			var el34=document.createElement("div");
			el34.id="allUserPP"+iteration;
			el34.name="allUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el34.appendChild(textNode);
			cell34.appendChild(el34);
		}
	}
	function getSurgicalHistoryForPP(epdId,epdType,tatId){
		var medFlag	=	"0";
		var surFlag	=	"0";
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.historyType!="" && data.historyType=="S"){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}else{
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}
							}else{
								addRowToSurgicalHistoryTblPP(data);
								surFlag	=	"1";
							}
							
						}else if(data.historyType!="" && data.historyType=="M"){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}else{
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}
							}else{
								addRowToMedicalHistoryTblPP(data);
								medFlag	=	"1";
							}
							
						}
					});
				}else{
					document.getElementById('surgRowPP').style="display:none";
					document.getElementById('mediRowPP').style="display:none";
				}
				if(medFlag	==	"0"){
					document.getElementById('mediRowPP').style="display:none";
				}if(surFlag	==	"0"){
					document.getElementById('surgRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToMedicalHistoryTblPP(data){
		var mlastRow=document.getElementById('medHistTblPP').rows.length-1;
		var tbl = document.getElementById('medHistTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell21 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell21.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('medHistTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'medHistCheckPP' + iteration;
			el0.id 		= 	'medHistCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="medHistDescPP"+iteration;
			el1.name="medHistDescPP"+iteration;
			var textNode = document.createTextNode(data.surHistDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="medHistUserPP"+iteration;
			el12.name="medHistUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	
	function addRowToSurgicalHistoryTblPP(data){
		var mlastRow=document.getElementById('surgHistTblPP').rows.length-1;
		var tbl = document.getElementById('surgHistTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell21 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell21.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('surgHistTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'surgHistCheckPP' + iteration;
			el0.id 		= 	'surgHistCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="surgHistDescPP"+iteration;
			el1.name="surgHistDescPP"+iteration;
			var textNode = document.createTextNode(data.surHistDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="surgHistUserPP"+iteration;
			el12.name="surgHistUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
			
		}
	}
	
	function getImmunizationForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getImmunizationForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToImmunizationTblPP(data);
							}
						}else{
							addRowToImmunizationTblPP(data);
						}
					});
				}else{
					document.getElementById('immunRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToImmunizationTblPP(data){
		var mlastRow=document.getElementById('immunizationTblPP').rows.length-1;
		var tbl = document.getElementById('immunizationTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('immunizationTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'immunizationCheckPP' + iteration;
			el0.id 		= 	'immunizationCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="immunizationDescPP"+iteration;
			el1.name="immunizationDescPP"+iteration;
			var textNode = document.createTextNode(data.patImmunDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="immunizationUserPP"+iteration;
			el12.name="immunizationUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
			
			
		}
	}
	
	function getFamilyHistoryForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToFamilyHistoryTblPP(data);
							}else{
								addRowToFamilyHistoryTblPP(data);
							}
						}else{
							addRowToFamilyHistoryTblPP(data);
						}
					});
				}else{
					document.getElementById('famHistRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToFamilyHistoryTblPP(data){
		var mlastRow=document.getElementById('famHistTblPP').rows.length-1;
		var tbl = document.getElementById('famHistTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('famHistTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'famHistCheckPP' + iteration;
			el0.id 		= 	'famHistCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="famHistDescPP"+iteration;
			el1.name="famHistDescPP"+iteration;
			var textNode = document.createTextNode(data.famHistDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --1
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="famHistUserPP"+iteration;
			el12.name="famHistUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	
	function getPersonalHistoryForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPersonalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToPersonalHistoryTblPP(data);
							}else{
								addRowToPersonalHistoryTblPP(data);
							}
						}else{
							addRowToPersonalHistoryTblPP(data);
						}
					});
				}else{
					document.getElementById('perHistRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToPersonalHistoryTblPP(data){
		var mlastRow=document.getElementById('persHistTblPP').rows.length-1;
		var tbl = document.getElementById('persHistTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Personal History');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell3.appendChild(textNode);
			var cell32 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell32.appendChild(textNode);
			/*var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Year');
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(4);
			var textNode = document.createTextNode('Month');
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(5);
			var textNode = document.createTextNode('Qunatity(ml)');
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(6);
			var textNode = document.createTextNode('Diet');
			cell7.appendChild(textNode);*/
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('persHistTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'persHistCheckPP' + iteration;
			el0.id 		= 	'persHistCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="persHistPP"+iteration;
			el1.name="persHistPP"+iteration;
			var textNode = document.createTextNode(data.persHistory);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="persHistDescPP"+iteration;
			el2.name="persHistDescPP"+iteration;
			var textNode = document.createTextNode(data.histDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --3
			var cell23 = row.insertCell(3);
			var el23=document.createElement("div");
			el23.id="persHistUserPP"+iteration;
			el23.name="persHistUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
			
			/*// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el3=document.createElement("div");
			el3.id="persHistYrPP"+iteration;
			el3.name="persHistYrPP"+iteration;
			var textNode = document.createTextNode(data.histYear);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			
			// create a new cell  --3
			var cell4 = row.insertCell(4);
			var el4=document.createElement("div");
			el4.id="persHistMnthPP"+iteration;
			el4.name="persHistMnthPP"+iteration;
			var textNode = document.createTextNode(data.histMonths);
			el4.appendChild(textNode);
			cell4.appendChild(el4);
			
			// create a new cell  --3
			var cell5 = row.insertCell(5);
			var el5=document.createElement("div");
			el5.id="persHistQuantPP"+iteration;
			el5.name="persHistQuantPP"+iteration;
			var textNode = document.createTextNode(data.histQuant);
			el5.appendChild(textNode);
			cell5.appendChild(el5);
			
			// create a new cell  --3
			var cell6 = row.insertCell(6);
			var el6=document.createElement("div");
			el6.id="persHistDietPP"+iteration;
			el6.name="persHistDietPP"+iteration;
			var textNode = document.createTextNode(data.histDiet);
			el6.appendChild(textNode);
			cell6.appendChild(el6);*/
		}
	}
	
	/*function getCoMorbidForPP(epdId,epdType){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getCoMorbidForPP&episodeId="+epdId+"&episodeType="+epdType,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToCoMorbidTblPP(data);
					});
				}else{
					document.getElementById('coMorbidRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToCoMorbidTblPP(data){
		var mlastRow=document.getElementById('coMorbidTblPP').rows.length-1;
		var tbl = document.getElementById('coMorbidTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('coMorbidTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'coMorbidCheckPP' + iteration;
			el0.id 		= 	'coMorbidCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="coMorbidDescPP"+iteration;
			el1.name="coMorbidDescPP"+iteration;
			var textNode = document.createTextNode(data.coMorbidDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
		}
	}*/
	
	function getMedicationHistForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getMedicationHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToMedicationTblPP(data);
							}else{
								addRowToMedicationTblPP(data);
							}
						}else{
							addRowToMedicationTblPP(data);
						}
					});
				}else{
					document.getElementById('medicationRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToMedicationTblPP(data){
		var mlastRow=document.getElementById('medicationTblPP').rows.length-1;
		var tbl = document.getElementById('medicationTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('medicationTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'medicationCheckPP' + iteration;
			el0.id 		= 	'medicationCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="medicationDescPP"+iteration;
			el1.name="medicationDescPP"+iteration;
			var textNode = document.createTextNode(data.medHistDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --1
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="medicationUserPP"+iteration;
			el12.name="medicationUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	
	function getOccupationalHistForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getOccupationalHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToOccupationTblPP(data);
							}else{
								addRowToOccupationTblPP(data);
							}
						}else{
							addRowToOccupationTblPP(data);
						}
					});
				}else{
					document.getElementById('occupRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToOccupationTblPP(data){
		var mlastRow=document.getElementById('occupationalTblPP').rows.length-1;
		var tbl = document.getElementById('occupationalTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Description');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('occupationalTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'occupationalCheckPP' + iteration;
			el0.id 		= 	'occupationalCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="occupationalDescPP"+iteration;
			el1.name="occupationalDescPP"+iteration;
			var textNode = document.createTextNode(data.occupDesc);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			// create a new cell  --2
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="occupationalUserPP"+iteration;
			el12.name="occupationalUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	
	function getMenstrualHistForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToMenstrualTablePP(data);
							}else{
								addRowToMenstrualTablePP(data);
							}
						}else{
							addRowToMenstrualTablePP(data);
						}
					});
				}else{
					document.getElementById('menstRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToMenstrualTablePP(data){
		var mlastRow=document.getElementById('menstrualTblPP').rows.length-1;
		var tbl = document.getElementById('menstrualTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			if(data.menstHistory == 1008){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Menstrual History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
			}else{
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Menstrual History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Months');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(3);
				var textNode = document.createTextNode('Years');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(4);
				var textNode = document.createTextNode('Date');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(5);
				var textNode = document.createTextNode('Contraception');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(6);
				var textNode = document.createTextNode('Menstrual Cycle');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(7);
				var textNode = document.createTextNode('EDD');
				cell8.appendChild(textNode);
				var cell9 = row.insertCell(8);
				var textNode = document.createTextNode('Days cycle');
				cell9.appendChild(textNode);
				var cell10 = row.insertCell(9);
				var textNode = document.createTextNode('Period of gestation');
				cell10.appendChild(textNode);
				var cell11 = row.insertCell(10);
				var textNode = document.createTextNode('Description');
				cell11.appendChild(textNode);
				var cell12 = row.insertCell(11);
				var textNode = document.createTextNode('Generated By');
				cell12.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
			}
			mlastRow=0;
		}
		document.getElementById('menstrualTblPPL').value=iteration;
		if(mlastRow>=0){
			if(data.menstHistory == 1008){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'menHistCheckPP' + iteration;
				el0.id 		= 	'menHistCheckPP' + iteration;
				el0.checked	=	true;
				cell0.appendChild(el0);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="menHistPP"+iteration;
				el1.name="menHistPP"+iteration;
				var textNode = document.createTextNode(data.menstHistoryDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				// create a new cell  --3
				var cell2 = row.insertCell(2);
				cell2.style='text-align:left;white-space: pre-line;';
				var el2=document.createElement("div");
				el2.id="menHistDescPP"+iteration;
				el2.name="menHistDescPP"+iteration;
				var textNode = document.createTextNode(data.menstDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}else{
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'menHistCheckPP' + iteration;
				el0.id 		= 	'menHistCheckPP' + iteration;
				el0.checked	=	true;
				cell0.appendChild(el0);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="menHistPP"+iteration;
				el1.name="menHistPP"+iteration;
				var textNode = document.createTextNode(data.menstHistoryDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="menHistMnthPP"+iteration;
				el2.name="menHistMnthPP"+iteration;
				var textNode = document.createTextNode(data.menstMonths);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="menHistYrPP"+iteration;
				el3.name="menHistYrPP"+iteration;
				var textNode = document.createTextNode(data.menstYear);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				// create a new cell  --3
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="menHistDatePP"+iteration;
				el4.name="menHistDatePP"+iteration;
				var textNode = document.createTextNode(data.menstDate);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				// create a new cell  --3
				var cell5 = row.insertCell(5);
				var el5=document.createElement("div");
				el5.id="contraceptionPP"+iteration;
				el5.name="contraceptionPP"+iteration;
				var textNode = document.createTextNode(data.contraceptive);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				// create a new cell  --3
				var cell6 = row.insertCell(6);
				var el6=document.createElement("div");
				el6.id="mensCyclePP"+iteration;
				el6.name="mensCyclePP"+iteration;
				var textNode = document.createTextNode(data.menstCycle);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(7);
				var el6=document.createElement("div");
				el6.id="eddPP"+iteration;
				el6.name="eddPP"+iteration;
				var textNode = document.createTextNode(data.menstEdd);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(8);
				var el6=document.createElement("div");
				el6.id="daysCyclePP"+iteration;
				el6.name="daysCyclePP"+iteration;
				var textNode = document.createTextNode(data.mestDayCycle);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(9);
				var el6=document.createElement("div");
				el6.id="persOfGestPP"+iteration;
				el6.name="persOfGestPP"+iteration;
				var textNode = document.createTextNode(data.periodOfGest);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell6 = row.insertCell(10);
				cell6.style='text-align:left;white-space: pre-line;';
				var el6=document.createElement("div");
				el6.id="menHistDescPP"+iteration;
				el6.name="menHistDescPP"+iteration;
				var textNode = document.createTextNode(data.menstDesc);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
				
				// create a new cell  --3
				var cell61 = row.insertCell(11);
				var el61=document.createElement("div");
				el61.id="menHistUserPP"+iteration;
				el61.name="menHistUserPP"+iteration;
				var textNode = document.createTextNode(data.ccUser);
				el61.appendChild(textNode);
				cell61.appendChild(el61);
			}
		}
	}
	
	function getObstetricHistForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getObstetricHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToObstetricHistTablePP(data);
							}else{
								addRowToObstetricHistTablePP(data);
							}
						}else{
							addRowToObstetricHistTablePP(data);
						}
					});
				}else{
					document.getElementById('obsRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToObstetricHistTablePP(data){
		var mlastRow=document.getElementById('obstetricTblPP').rows.length-1;
		var tbl = document.getElementById('obstetricTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			if(data.obsHistory=="Others"){
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Obstretic History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Descrption');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
			}else{
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Print');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Obstretic History');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Marital Status');
				cell3.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Duration of marriage [Years - Months]');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(4);
				var textNode = document.createTextNode('Gravida');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(5);
				var textNode = document.createTextNode('Parity');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(6);
				var textNode = document.createTextNode('G/P/L/A');
				cell8.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
			}
			mlastRow=0;
		}
		document.getElementById('obstetricTblPPL').value=iteration;
		if(mlastRow>=0){
			if(data.obsHistory=="Others"){
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'obsHistCheckPP' + iteration;
				el0.id 		= 	'obsHistCheckPP' + iteration;
				el0.checked	=	true;
				cell0.appendChild(el0);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="obsHistPP"+iteration;
				el1.name="obsHistPP"+iteration;
				var textNode = document.createTextNode(data.obsHistory);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="obsHistDescPP"+iteration;
				el2.name="obsHistDescPP"+iteration;
				var textNode = document.createTextNode(data.obsHistDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
			}else{
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'checkbox';
				el0.name 	= 	'obsHistCheckPP' + iteration;
				el0.id 		= 	'obsHistCheckPP' + iteration;
				el0.checked	=	true;
				cell0.appendChild(el0);
				// create a new cell  --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="obsHistPP"+iteration;
				el1.name="obsHistPP"+iteration;
				var textNode = document.createTextNode('');
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="obsHistMarStatPP"+iteration;
				el2.name="obsHistMarStatPP"+iteration;
				var textNode = document.createTextNode(data.maritialStat);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="obsHistMarDurPP"+iteration;
				el3.name="obsHistMarDurPP"+iteration;
				var textNode = document.createTextNode(data.obsHistYear+' Yrs '+data.obsHistMonths+' Mnths' );
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				// create a new cell  --3
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="obsHistGravidaPP"+iteration;
				el4.name="obsHistGravidaPP"+iteration;
				var textNode = document.createTextNode(data.obsHistGravida);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				// create a new cell  --3
				var cell5 = row.insertCell(5);
				var el5=document.createElement("div");
				el5.id="obsHistParityPP"+iteration;
				el5.name="obsHistParityPP"+iteration;
				var textNode = document.createTextNode(data.obsHistParity);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				// create a new cell  --3
				var cell6 = row.insertCell(6);
				var el6=document.createElement("div");
				el6.id="obsHistGPLAPP"+iteration;
				el6.name="obsHistGPLAPP"+iteration;
				var textNode = document.createTextNode(data.obsHistGPLA);
				el6.appendChild(textNode);
				cell6.appendChild(el6);
			}
		}
	}
	
	function getChildBirthForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getChildBirthForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToChildBirthTablePP(data);
							}else{
								addRowToChildBirthTablePP(data);
							}
						}else{
							addRowToChildBirthTablePP(data);
						}
					});
				}else{
					document.getElementById('childBirthRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToChildBirthTablePP(data){
		var mlastRow=document.getElementById('birthTblPP').rows.length-1;
		var tbl = document.getElementById('birthTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Month / Year');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Method of delivery');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Baby Gender');
			cell4.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('birthTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'birthCheckPP' + iteration;
			el0.id 		= 	'birthCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="birthMnthYrPP"+iteration;
			el1.name="birthMnthYrPP"+iteration;
			var textNode = document.createTextNode(data.chldMnthYear);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id="birthDelMthdPP"+iteration;
			el2.name="birthDelMthdPP"+iteration;
			var textNode = document.createTextNode(data.mthdOfDel);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el3=document.createElement("div");
			el3.id="babyGndrPP"+iteration;
			el3.name="babyGndrPP"+iteration;
			var textNode = document.createTextNode(data.babyGender);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			
		}
	}
	
	function getVitalsForPP(epdId,epdType){
		var patId = document.getElementById("patientID").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getVitalsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(i==0){
							addRowToVitalsTablePP(data);
						}else{
							var j	=	0;
							if((data.bps!="" || data.bpd!="") && document.getElementById("vitBpPP1").innerHTML==""){
								document.getElementById("vitBpPP1").innerHTML=data.bps+'/'+data.bpd+ " mmhg";
								j++;
							}else if (document.getElementById("vitBpPP1").innerHTML!=""){
								j++;
							}
							if(data.heart!="" && document.getElementById("vitPulseRatePP1").innerHTML==""){
								document.getElementById("vitPulseRatePP1").innerHTML=data.heart+ "/Min";
								j++;
							}else if (document.getElementById("vitPulseRatePP1").innerHTML!=""){
								j++;
							}
							if(data.tempc!="" && document.getElementById("vitTempPP1").innerHTML==""){
								//var xx	=	data.tempc*1.8+32;
								document.getElementById("vitTempPP1").innerHTML=data.tempc+ "\u00B0F";
								j++;
							}else if (document.getElementById("vitTempPP1").innerHTML!=""){
								j++;
							}
							if(data.weight!="" && document.getElementById("vitWeightPP1").innerHTML==""){
								document.getElementById("vitWeightPP1").innerHTML=data.weight+" Kgs";
								j++;
							}else if (document.getElementById("vitWeightPP1").innerHTML!=""){
								j++;
							}
							if(data.height!="" && document.getElementById("vitHeightPP1").innerHTML==""){
								document.getElementById("vitHeightPP1").innerHTML=data.height+" Cms";
								j++;
							}else if (document.getElementById("vitHeightPP1").innerHTML!=""){
								j++;
							}
							if(data.resp!="" && document.getElementById("vitRespPP1").innerHTML==""){
								document.getElementById("vitRespPP1").innerHTML=data.resp+ "/Min";
								j++;
							}else if (document.getElementById("vitRespPP1").innerHTML!=""){
								j++;
							}
							if(data.spo!="" && document.getElementById("vitSpo2PP1").innerHTML==""){
								document.getElementById("vitSpo2PP1").innerHTML=data.spo+"%";
								j++;
							}else if (document.getElementById("vitSpo2PP1").innerHTML!=""){
								j++;
							}
							if(data.bmi!="" && document.getElementById("bmiVitPP1").innerHTML==""){
								document.getElementById("bmiVitPP1").innerHTML=data.bmi;
								j++;
							}else if (document.getElementById("bmiVitPP1").innerHTML!=""){
								j++;
							}
							const pulseRateElement = document.getElementById("pulseRatePP1");
							if (pulseRateElement) { // Check if the element exists
							    if (data.pulseRate !== "" && pulseRateElement.innerHTML === "") {
							        pulseRateElement.innerHTML = data.pulseRate +"/min";
							        j++;
							    } else if (pulseRateElement.innerHTML !== "") {
							        j++;
							    }
							} else {
							    console.warn("Element with id 'pulseRateVitPP1' not found.");
							}

							const cbgElement = document.getElementById("VitcbgPP1");
							if (data.cbg !== "" && cbgElement && cbgElement.innerHTML === "") {
							    cbgElement.innerHTML = data.cbg+ " mg/dl";
							    j++;
							} else if (cbgElement && cbgElement.innerHTML !== "") {
							    j++;
							}
							if(j>=10){
								return false;
							}
						}
						
					});
				}else{
					document.getElementById('vitalsRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToVitalsTablePP(data){
		var mlastRow=document.getElementById('vitalsTblPP').rows.length-1;
		var tbl = document.getElementById('vitalsTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			cell2.id='pulseRateIDPP';
			var textNode = document.createTextNode('Pulse Rate');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			cell3.id='tempVitIDPP';
			var textNode = document.createTextNode('Temperature');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			cell31.id='pulseRateIDPP';
			var textNode = document.createTextNode('Heart Rate');
			cell31.appendChild(textNode);
			var cell32 = row.insertCell(4);
			cell32.id='respRateIDPP';
			var textNode = document.createTextNode('Resp. Rate');
			cell32.appendChild(textNode);
			var cell33 = row.insertCell(5);
			cell33.id='bpIDPP';
			var textNode = document.createTextNode('BP');
			cell33.appendChild(textNode);
			var cell34 = row.insertCell(6);
			cell34.id='spo2IDPP';
			var textNode = document.createTextNode('SPO2');
			cell34.appendChild(textNode);
			var cell35 = row.insertCell(7);
			cell35.id='weightIDPP';
			var textNode = document.createTextNode('Weight');
			cell35.appendChild(textNode);
			var cell36 = row.insertCell(8);
			cell36.id='heightIDPP';
			var textNode = document.createTextNode('Height');
			cell36.appendChild(textNode);
			var cell37 = row.insertCell(9);
			cell37.id='bmiIDPP';
			var textNode = document.createTextNode('BMI');
			cell37.appendChild(textNode);
			var cell38 = row.insertCell(10);
			cell38.id='cbgIDPP';
			var textNode = document.createTextNode('CBG');
			cell38.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('vitalsTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'vitalsCheckPP' + iteration;
			el0.id 		= 	'vitalsCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell2 = row.insertCell(1);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="pulseRatePP"+iteration;
			el2.name="pulseRatePP"+iteration;
			if(data.pulseRate!=""){
				var textNode = document.createTextNode(data.pulseRate + "/min");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell1 = row.insertCell(2);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="vitTempPP"+iteration;
			el1.name="vitTempPP"+iteration;
			var xx="";
			if(data.tempc!=""){
				//xx	=	data.tempc*1.8+32;
				xx	=	data.tempc+  "   F";
			}
			var textNode = document.createTextNode(xx);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --3
			var cell1 = row.insertCell(3);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="vitPulseRatePP"+iteration;
			el1.name="vitPulseRatePP"+iteration;
			if(data.heart!=""){
				var textNode = document.createTextNode(data.heart + "/min");
				el1.appendChild(textNode);
			}
			cell1.appendChild(el1);
			
			// create a new cell  --4
			var cell2 = row.insertCell(4);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitRespPP"+iteration;
			el2.name="vitRespPP"+iteration;
			if(data.resp!=""){
				var textNode = document.createTextNode(data.resp + "/min");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --5
			var cell2 = row.insertCell(5);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitBpPP"+iteration;
			el2.name="vitBpPP"+iteration;
			if(data.bps!="" || data.bpd!=""){
				var textNode = document.createTextNode(data.bps +"/"+ data.bpd + " mmHg");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --6
			var cell2 = row.insertCell(6);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitSpo2PP"+iteration;
			el2.name="vitSpo2PP"+iteration;
			if(data.spo!=""){
				var textNode = document.createTextNode(data.spo+"%");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --7
			var cell2 = row.insertCell(7);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitWeightPP"+iteration;
			el2.name="vitWeightPP"+iteration;
			if(data.weight!=""){
				var textNode = document.createTextNode(data.weight+" kgs");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --8
			var cell2 = row.insertCell(8);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitHeightPP"+iteration;
			el2.name="vitHeightPP"+iteration;
			if(data.height!=""){
				var textNode = document.createTextNode(data.height+" cms");
				el2.appendChild(textNode);
			}
			
			cell2.appendChild(el2);
			
			// create a new cell  --9
			var cell2 = row.insertCell(9);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="bmiVitPP"+iteration;
			el2.name="bmiVitPP"+iteration;
			if(data.bmi!=""){
				var textNode = document.createTextNode(data.bmi);
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			// create a new cell  --10
			var cell2 = row.insertCell(10);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="VitcbgPP"+iteration;
			el2.name="VitcbgPP"+iteration;
			if(data.cbg!=""){
				var textNode = document.createTextNode(data.cbg + " mg/dl");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
		}
	}
	
	function getROSForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getROSForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToROSTablePP(data);
							}else{
								addRowToROSTablePP(data);
							}
						}else{
							addRowToROSTablePP(data);
						}
					});
				}else{
					document.getElementById('rosRowPP').style="display:none";
				}
			}
		});
	}
	function checkALLforROSPP(){	
		var cAll = document.getElementById('chkros_All').checked;
		var len = document.getElementById('rosTblPP').rows.length-1;
		if(cAll){
			for (var i=1; i<=len; i++)  {
				document.getElementById('rosCheckPP'+i).checked = true;
			}
		}else{
			for (var i=1; i<=len; i++)  {
				document.getElementById('rosCheckPP'+i).checked = false;
			}
		}
	
	}
	
	function addRowToROSTablePP(data){
		var mlastRow=document.getElementById('rosTblPP').rows.length-1;
		var tbl = document.getElementById('rosTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('System');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Comments');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('rosTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'rosCheckPP' + iteration;
			el0.id 		= 	'rosCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="rsoSysPP"+iteration;
			el1.name="rsoSysPP"+iteration;
			var textNode = document.createTextNode(data.rosName);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="rosCommentsPP"+iteration;
			el2.name="rosCommentsPP"+iteration;
			var textNode = document.createTextNode(data.rosDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell23 = row.insertCell(3);
			cell23.align="left";
			var el23=document.createElement("div");
			el23.id="rosUserPP"+iteration;
			el23.name="rosUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
			
		}
	}
	
	function getGenExaminationForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								addRowToGenExaminationTablePP(data);
							}else{
								addRowToGenExaminationTablePP(data);
							}
						}else{
							addRowToGenExaminationTablePP(data);
						}
					});
				}else{
					document.getElementById('genExaminationRowPP').style="display:none";
				}
			}
		});
	}
	
	function checkALLforGEPP(){
		var cAll = document.getElementById('chkge_All').checked;
		var len = document.getElementById('genExamTblPP').rows.length-1;
		if(cAll){
			for (var i=1; i<=len; i++)  {
			    document.getElementById('genExamCheckPP'+i).checked = true;
			}
		}else{
           for (var i=1; i<=len; i++)  {
		      document.getElementById('genExamCheckPP'+i).checked = false;
			}
         }			
  }
	function addRowToGenExaminationTablePP(data){
		var mlastRow=document.getElementById('genExamTblPP').rows.length-1;
		var tbl = document.getElementById('genExamTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('System');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Comments');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('genExamTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'genExamCheckPP' + iteration;
			el0.id 		= 	'genExamCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="genExamPP"+iteration;
			el1.name="genExamPP"+iteration;
			var textNode = document.createTextNode(data.genExamName);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="genExamRmrkPP"+iteration;
			el2.name="genExamRmrkPP"+iteration;
			var textNode = document.createTextNode(data.genExamDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell21 = row.insertCell(3);
			cell21.align="left";
			var el21=document.createElement("div");
			el21.id="genExamUserPP"+iteration;
			el21.name="genExamUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el21.appendChild(textNode);
			cell21.appendChild(el21);
			
		}
	}
	
	function getDiagnosisForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){ //alert("-----"+JSON.stringify(data));
				if(data.Messages.length){
					if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
						$.each(data.Messages, function(i,data){
							if(data.capturedFrom=="" || data.capturedFrom=="ClinicalRecord" ){
								if(data.diagType=='Final'){ 
									if(time!=""){alert("=time==");
										if(data.signOff=="1"){alert("signOff");
											addRowToFinalDiagnosisTablePP(data);
										}else{
											addRowToFinalDiagnosisTablePP(data);
										}
									}else{
										addRowToFinalDiagnosisTablePP(data);
									}
								}else{
									if(time!=""){
										if(data.signOff=="1"){
											addRowToProvDiagnosisTablePP(data);
										}
									}else{
										addRowToProvDiagnosisTablePP(data);
									}
								}
							}
						});
					}else{
						alert();
						$.each(data.Messages, function(i,data){
							if(data.diagType=='Final'){
								if(time!=""){
									if(data.signOff=="1"){
										addRowToFinalDiagnosisTablePP(data);
									}else{
										addRowToFinalDiagnosisTablePP(data);
									}
								}else{
									addRowToFinalDiagnosisTablePP(data);
								}
							}else{
								if(time!=""){
									if(data.signOff=="1"){
										addRowToProvDiagnosisTablePP(data);
									}
								}else{
									addRowToProvDiagnosisTablePP(data);
								}
							}
						});
					}
					
				}
			}
		});
	}
	function addRowToProvDiagnosisTablePP(data){
		var mlastRow=document.getElementById('provDiagnosisTblPP').rows.length-1;
		var tbl = document.getElementById('provDiagnosisTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Diagnosis');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('provDiagnosisTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'provDiagCheckPP' + iteration;
			el0.id 		= 	'provDiagCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="provDiagPP"+iteration;
			el1.name="provDiagPP"+iteration;
			var textNode = document.createTextNode(data.icdId);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="provRmrkPP"+iteration;
			el2.name="provRmrkPP"+iteration;
			var textNode = document.createTextNode(data.diagDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell21 = row.insertCell(3);
			var el21=document.createElement("div");
			el21.id="provUserPP"+iteration;
			el21.name="provUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el21.appendChild(textNode);
			cell21.appendChild(el21);
			
		}
	}
	function addRowToFinalDiagnosisTablePP(data){
		///alert("==addRowToFinalDiagnosisTablePP==");
		var mlastRow=document.getElementById('finalDiagnosisTblPP').rows.length-1;
		//alert("mlastRow"+ mlastRow);
		var tbl = document.getElementById('finalDiagnosisTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			//alert("inner loop");
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Diagnosis');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('finalDiagnosisTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'finalDiagCheckPP' + iteration;
			el0.id 		= 	'finalDiagCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="finalDiagPP"+iteration;
			el1.name="finalDiagPP"+iteration;
			var textNode = document.createTextNode(data.icdId);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="finalRmrkPP"+iteration;
			el2.name="finalRmrkPP"+iteration;
			var textNode = document.createTextNode(data.diagDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell21 = row.insertCell(3);
			var el21=document.createElement("div");
			el21.id="finalUserPP"+iteration;
			el21.name="finalUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el21.appendChild(textNode);
			cell21.appendChild(el21);
		}
	}
	
	function getServicesForPP(epdId,epdType,docId,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
						$.each(data.Messages, function(i,data){
							if(data.capturedFrom=="ClinicalRecord" || data.capturedFrom=="ClinicalDashboard"){
								addRowToServicesTablePP(data);
							}
						});
					}else{
						$.each(data.Messages, function(i,data){
							addRowToServicesTablePP(data);
						});
					}
				}else{
					document.getElementById('servicesRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToServicesTablePP(data){
		var mlastRow=document.getElementById('servicesTblPP').rows.length-1;
		var tbl = document.getElementById('servicesTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	"checkbox";
			el0.id 		= 	"servicesCheckAll";
			el0.name 	= 	"servicesCheckAll";
			el0.checked	=	true;
			el0.onclick = function(){checkOrUnCheckAll()};
			cell0.appendChild(el0);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Service Group');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Department');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Service');
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(4);
			cell5.style	=	'display:none';
			var textNode = document.createTextNode('Frequency');
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(5);
			cell6.style	=	'display:none';
			var textNode = document.createTextNode('UOM');
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(6);
			cell7.style	=	'display:none';
			var textNode = document.createTextNode('Duration');
			cell7.appendChild(textNode);
			var cell8 = row.insertCell(7);
			var textNode = document.createTextNode('Reason For Procedure');
			cell8.appendChild(textNode);
			var cell9 = row.insertCell(8);
			var textNode = document.createTextNode('Comments');
			cell9.appendChild(textNode);
			var cell10 = row.insertCell(9);
			var textNode = document.createTextNode('Generated By');
			cell10.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('servicesTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'servicesCheckPP' + iteration;
			el0.id 		= 	'servicesCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="servGrpPP"+iteration;
			el1.name="servGrpPP"+iteration;
			var textNode = document.createTextNode(data.serMatGrp);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			//hidden
			var el1h = 	document.createElement('input') ;
			el1h.type =	'hidden';
			el1h.name =	'servGrpIdPP'+iteration;
			el1h.id =	'servGrpIdPP'+iteration;
			el1h.value = data.serMatGrpId;
			cell1.appendChild(el1h);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id="servDeptPP"+iteration;
			el2.name="servDeptPP"+iteration;
			var textNode = document.createTextNode(data.serDept);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(3);
			var el2=document.createElement("div");
			el2.id="servNamePP"+iteration;
			el2.name="servNamePP"+iteration;
			var textNode = document.createTextNode(data.serName);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(4);
			cell2.style	=	'display:none';
			var el2=document.createElement("div");
			el2.id="servFreqPP"+iteration;
			el2.name="servFreqPP"+iteration;
			var textNode = document.createTextNode(data.serDosage);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(5);
			cell2.style	=	'display:none';
			var el2=document.createElement("div");
			el2.id="servUOMPP"+iteration;
			el2.name="servUOMPP"+iteration;
			var textNode = document.createTextNode(data.serDurationUOM);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(6);
			cell2.style	=	'display:none';
			var el2=document.createElement("div");
			el2.id="servDurationPP"+iteration;
			el2.name="servDurationPP"+iteration;
			var textNode = document.createTextNode(data.serPhDuration);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(7);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="servReasnPP"+iteration;
			el2.name="servReasnPP"+iteration;
			var textNode = document.createTextNode(data.serReasnFrProc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(8);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="servCommntsPP"+iteration;
			el2.name="servCommntsPP"+iteration;
			var textNode = document.createTextNode(data.serRemarks);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell29 = row.insertCell(9);
			var el29=document.createElement("div");
			el29.id="servUserPP"+iteration;
			el29.name="servUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el29.appendChild(textNode);
			cell29.appendChild(el29);
		}
	}
	function checkOrUnCheckAll(){
		var serTblLen = document.getElementById('servicesTblPPL').value;
		if(document.getElementById("servicesCheckAll").checked){
			for(var i=1;i<=serTblLen;i++){
				document.getElementById('servicesCheckPP'+i).checked = true;
			}
		}else{
			for(var i=1;i<=serTblLen;i++){
				document.getElementById('servicesCheckPP'+i).checked = false;
			}
		}
	}
	function getOpdDrugsForPP(epdId,epdType,docId,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getOpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToOPDDrugsTablePP(data);
					});
				} 
			}
		});
	}
	function addRowToOPDDrugsTablePP(data){
		var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
		var tbl = document.getElementById('drugsTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Drug');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugsTblPPL').value=iteration;
		document.getElementById('drugsTblTyp').value='opd';
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var str = "";
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'opdDrugCheckPP' + iteration;
			el0.id 		= 	'opdDrugCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			if(data.opdDrgDosage == "ADVBYDOC"){
				str		=	data.opdDrgName +" "+data.opdDrgDesc;
			}else{
				str		=	data.opdDrgDosageQuan+" Dose(s) "+data.opdDrgDosage+" time(s) *  "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
				str		=	data.opdDrgName +" "+str+" "+data.opdDrgDesc;
			}
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="opdDrgNamePP"+iteration;
			el1.name="opdDrgNamePP"+iteration;
			var textNode = document.createTextNode(str);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --1
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="opdDrgUserPP"+iteration;
			el12.name="opdDrgUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	function getIpdDrugsForPP(epdId,epdType,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToIpdDrugsTablePP(data);
					});
				}  
			}
		});
	}
	function addRowToIpdDrugsTablePP(data){
		var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
		var tbl = document.getElementById('drugsTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Drug');
			cell2.appendChild(textNode);
			var cell22 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell22.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugsTblTyp').value='ipd';
		document.getElementById('drugsTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'ipdDrugCheckPP' + iteration;
			el0.id 		= 	'ipdDrugCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			
			var str1	=	data.dosesPeriod+" * "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
			str1		=	data.ipdDrgName +" * "+str1;
			
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="ipdDrgNamePP"+iteration;
			el1.name="ipdDrgNamePP"+iteration;
			var textNode = document.createTextNode(str1);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --1
			var cell12 = row.insertCell(2);
			var el12=document.createElement("div");
			el12.id="ipdDrgUserPP"+iteration;
			el12.name="ipdDrgUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
		}
	}
	
	function getDietForPP(epdId,epdType){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getDietForPP&episodeId="+epdId+"&episodeType="+epdType,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToDietTablePP(data);
					});
				}else{
					document.getElementById('dietRowPP').style="display:none";
				}  
			}
		});
	}
	function addRowToDietTablePP(data){
		var mlastRow=document.getElementById('dietTblPP').rows.length-1;
		var tbl = document.getElementById('dietTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Meal Timings');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Diet Type');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell31.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('dietTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'dietCheckPP' + iteration;
			el0.id 		= 	'dietCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="mealTymPP"+iteration;
			el1.name="mealTymPP"+iteration;
			var textNode = document.createTextNode(data.mealType);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id="dietTypePP"+iteration;
			el2.name="dietTypePP"+iteration;
			var textNode = document.createTextNode(data.dietType);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --2
			var cell23 = row.insertCell(3);
			var el23=document.createElement("div");
			el23.id="dietUserPP"+iteration;
			el23.name="dietUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
	}
	
	function getGenInstructionsForPP(epdId,epdType){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getGenInstructionsForPP&episodeId="+epdId+"&episodeType="+epdType,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToGenInstructTablePP(data);
					});
				}else{
					document.getElementById('genInstructionRowPP').style="display:none";
				} 
			}
		});
	}
	function addRowToGenInstructTablePP(data){
		var mlastRow=document.getElementById('genInstTblPP').rows.length-1;
		var tbl = document.getElementById('genInstTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Instruction');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Interval ( in Hrs)');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Description');
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(4);
			var textNode = document.createTextNode('Instructed Date');
			cell5.appendChild(textNode);
			var cell41 = row.insertCell(5);
			var textNode = document.createTextNode('Generated By');
			cell41.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('genInstTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'genInstCheckPP' + iteration;
			el0.id 		= 	'genInstCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="genInstPP"+iteration;
			el1.name="genInstPP"+iteration;
			var textNode = document.createTextNode(data.genInst);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2  genInstIntrvl
			var cell21 = row.insertCell(2);
			cell21.style='text-align:center;white-space: pre-line;';
			var el21=document.createElement("div");
			el21.id="genInstIntrvlPP"+iteration;
			el21.name="genInstIntrvlPP"+iteration;
			var textNode = document.createTextNode(data.genInstIntrvl);
			el21.appendChild(textNode);
			cell21.appendChild(el21);
			
			var cell2 = row.insertCell(3);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="genInstDescPP"+iteration;
			el2.name="genInstDescPP"+iteration;
			var textNode = document.createTextNode(data.genInstDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --3
			var cell2 = row.insertCell(4);
			var el2=document.createElement("div");
			el2.id="instDatePP"+iteration;
			el2.name="instDatePP"+iteration;
			var textNode = document.createTextNode(data.genInstStrtDate);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --3
			var cell24 = row.insertCell(5);
			var el24=document.createElement("div");
			el24.id="instUserPP"+iteration;
			el24.name="instUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el24.appendChild(textNode);
			cell24.appendChild(el24);
		}
	}
	
	function getProceduresForPP(epdId,epdType,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getProceduresForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToProcedureTablePP(data);
					});
				}else{
					document.getElementById('recProcedureRowPP').style="display:none";
				}
			}
		});
	} 
	function addRowToProcedureTablePP(data){
		var mlastRow=document.getElementById('procTblPP').rows.length-1;
		var tbl = document.getElementById('procTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Diagnosis');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell3.appendChild(textNode);
			var cell33 = row.insertCell(3);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('procTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'procCheckPP' + iteration;
			el0.id 		= 	'procCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="procDiagPP"+iteration;
			el1.name="procDiagPP"+iteration;
			var textNode = document.createTextNode(data.cptCode);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="procDescPP"+iteration;
			el2.name="procDescPP"+iteration;
			var textNode = document.createTextNode(data.procDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell23 = row.insertCell(3);
			var el23=document.createElement("div");
			el23.id="procDescUserPP"+iteration;
			el23.name="procDescUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
	}
	
	function getCrossReferenceForPP(epdId,epdType,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getCrossReferenceForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToReffernceTablePP(data);
					});
				}else{
					document.getElementById('referralRowPP').style="display:none";
				}
			}
		});
	}
	function addRowToReffernceTablePP(data){
		var mlastRow=document.getElementById('reffTblPP').rows.length-1;
		var tbl = document.getElementById('reffTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('From Speciality');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('From Doctor');
			cell3.appendChild(textNode);
			var cell1 = row.insertCell(3);
			var textNode = document.createTextNode('To Speciality');
			cell1.appendChild(textNode);
			var cell4 = row.insertCell(4);
			var textNode = document.createTextNode('To Doctor');
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(5);
			var textNode = document.createTextNode('Remarks');
			cell5.appendChild(textNode);
			var cell55 = row.insertCell(6);
			var textNode = document.createTextNode('Generated By');
			cell55.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('reffTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'reffCheckPP' + iteration;
			el0.id 		= 	'reffCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id="frmSpclPP"+iteration;
			el1.name="frmSpclPP"+iteration;
			var textNode = document.createTextNode(data.frmSpeciality);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id="fromDocPP"+iteration;
			el2.name="fromDocPP"+iteration;
			var textNode = document.createTextNode(data.frmDocName);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --3
			var cell1 = row.insertCell(3);
			var el1=document.createElement("div");
			el1.id="toSpclPP"+iteration;
			el1.name="toSpclPP"+iteration;
			var textNode = document.createTextNode(data.toSpeciality);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --4
			var cell2 = row.insertCell(4);
			var el2=document.createElement("div");
			el2.id="toDocPP"+iteration;
			el2.name="toDocPP"+iteration;
			var textNode = document.createTextNode(data.toDocName);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --5
			var cell2 = row.insertCell(5);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="reffRemrksPP"+iteration;
			el2.name="reffRemrksPP"+iteration;
			var textNode = document.createTextNode(data.reffNotes);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			// create a new cell  --5
			var cell22 = row.insertCell(6);
			var el22=document.createElement("div");
			el22.id="reffUserPP"+iteration;
			el22.name="reffUserPP"+iteration;
			var textNode = document.createTextNode(data.ccUser);
			el22.appendChild(textNode);
			cell22.appendChild(el22);
		}
	}
	
	function getPhysicianAdviceForPP(epdId,epdType,docId,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPhysicianAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){ 

				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.advice!=""){
							addRowToPhysicianAdvTablePP(data);
						}
						//if(data.isAdmAdvice==1 && data.admissionAdvice!= null){
							//addRowToAdmissionAdviceTablePP(data);
						//}
					});
				}else{
					document.getElementById('adviceRowPP').style="display:none";
					document.getElementById('adviceAdmissionRowPP').style="display:none";
				}
			}
		});
	}
	// Recommendations 
	function addRowToPhysicianAdvTablePP(data) {
    var tbl = document.getElementById('adviceTblPP');
    var lastRow = tbl.rows.length;
    var iteration = lastRow;
    var mlastRow = lastRow - 1;
	if (mlastRow == -1) {
        var headerRow = tbl.insertRow(0);
        $(headerRow).addClass('hder');

        var cell0 = headerRow.insertCell(0);
        var textNode0 = document.createTextNode('Print');
        cell0.appendChild(textNode0);

        var cell1 = headerRow.insertCell(1);
        var textNode1 = document.createTextNode('Advice');
        cell1.appendChild(textNode1);

        var cell2 = headerRow.insertCell(2);
        var textNode2 = document.createTextNode('Generated By');
        cell2.appendChild(textNode2);

        mlastRow = 0;
        iteration = 1;
    }
	while (tbl.rows.length > 1) {
        tbl.deleteRow(1);
    }
	var row = tbl.insertRow(tbl.rows.length);
    document.getElementById('adviceTblPPL').value = iteration;
	var cell0 = row.insertCell(0);
    var el0 = document.createElement('input');
    el0.type = 'checkbox';
    el0.name = 'adviceCheckPP' + (tbl.rows.length - 1);
    el0.id = 'adviceCheckPP' + (tbl.rows.length - 1);
    el0.checked = true;
    cell0.appendChild(el0);
	var cell1 = row.insertCell(1);
    cell1.style = 'text-align:left;white-space: pre-line;';
    var el1 = document.createElement("div");
    el1.id = "adviceTextPP" + (tbl.rows.length - 1);
    el1.name = "adviceTextPP" + (tbl.rows.length - 1);
    var textNode1 = document.createTextNode(data.advice);  
    el1.appendChild(textNode1);
    cell1.appendChild(el1);
    var cell2 = row.insertCell(2);
    var el2 = document.createElement("div");
    el2.id = "adviceUserPP" + (tbl.rows.length - 1);
    el2.name = "adviceUserPP" + (tbl.rows.length - 1);
    var textNode2 = document.createTextNode(data.adviceBy);
    el2.appendChild(textNode2);
    cell2.appendChild(el2);

    document.getElementById('adviceTblPPL').value = tbl.rows.length - 1;
}

	//Advice Admission
	function addRowToAdmissionAdviceTablePP(data){
		var mlastRow=document.getElementById('adviceAdmissionTblPP').rows.length-1;
		var tbl = document.getElementById('adviceAdmissionTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Advice Admission');
			cell2.appendChild(textNode);
			var cell33 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('adviceAdmissionTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'adviceAdmissionCheckPP' + iteration;
			el0.id 		= 	'adviceAdmissionCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="adviceAdmissionTextPP"+iteration;
			el1.name="adviceAdmissiontyTextPP"+iteration;
			var textNode = document.createTextNode(data.admissionAdvice);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			var cell23 = row.insertCell(2);
			var el23=document.createElement("div");
			el23.id="adviceAdmissionUserPP"+iteration;
			el23.name="adviceAdmissionUserPP"+iteration;
			var textNode = document.createTextNode(data.adviceBy);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
	}
	function getPendingInvestigationForPP(epdId,epdType,docId,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPendingInvestigationForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToPendingInvestigationTablePP(data);
					});
				}else{
					document.getElementById('pendingIvestigationsPP').style="display:none";
				}
			}
		});
	}
	function addRowToPendingInvestigationTablePP(data){
		var mlastRow=document.getElementById('pendingIvestigationsTblPP').rows.length-1;
		var tbl = document.getElementById('pendingIvestigationsTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Pending Investigatons');
			cell2.appendChild(textNode);
			var cell33 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('pendingIvestigationsTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'pendingInvestPP' + iteration;
			el0.id 		= 	'pendingInvestPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="pendingInvestTextPP"+iteration;
			el1.name="pendingInvestTextPP"+iteration;
			var textNode = document.createTextNode(data.PendingInvestigations);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			var cell23 = row.insertCell(2);
			var el23=document.createElement("div");
			el23.id="pendingInvestUserPP"+iteration;
			el23.name="pendingInvestUserPP"+iteration;
			var textNode = document.createTextNode(data.adviceBy);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
	}
	
	function getFollowUpAdviceForPP(epdId,epdType,docId,tatId){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getFollowUpAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.followupAdvice==""){
							if(data.nextAppointmentDate!=""){
								addRowToNextAppointmentDateTablePP(data);
							}
						}else{
							addRowToFollowUpAdviceTablePP(data);
						}
					});
				}else{
					document.getElementById('followupAdvicePP').style="display:none";
				}
			}
		});
	}
	function addRowToFollowUpAdviceTablePP(data){
		
		var mlastRow=document.getElementById('followupAdviceTblPP').rows.length-1;
		var tbl = document.getElementById('followupAdviceTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Followup Advice');
			cell2.appendChild(textNode);
			var cell33 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('followupAdviceTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'followupAdvicePP' + iteration;
			el0.id 		= 	'followupAdvicePP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="followupAdvicePPTextPP"+iteration;
			el1.name="followupAdvicePPTextPP"+iteration;
			var textNode = document.createTextNode(data.followupAdvice);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			var cell23 = row.insertCell(2);
			var el23=document.createElement("div");
			el23.id="followupAdvicePPUserPP"+iteration;
			el23.name="followupAdvicePPUserPP"+iteration;
			var textNode = document.createTextNode(data.followedupBy);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
		
	}
	
	function addRowToNextAppointmentDateTablePP(data){
		var mlastRow=document.getElementById('nextAppointmentTablePP').rows.length-1;
		var tbl = document.getElementById('nextAppointmentTablePP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Next Appointment Date');
			cell2.appendChild(textNode);
			var cell33 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('nextAppointmentTableLengthPP').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'nextApptDatePP' + iteration;
			el0.id 		= 	'nextApptDatePP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			cell1.style='text-align:left;white-space: pre-line;';
			var el1=document.createElement("div");
			el1.id="nextApptDateTextPP"+iteration;
			el1.name="nextApptDateTextPP"+iteration;
			var textNode = document.createTextNode(data.nextAppointmentDate);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			var cell23 = row.insertCell(2);
			var el23=document.createElement("div");
			el23.id="nextApptDateUserPP"+iteration;
			el23.name="nextApptDateUserPP"+iteration;
			var textNode = document.createTextNode(data.followedupBy);
			el23.appendChild(textNode);
			cell23.appendChild(el23);
		}
		
	}
	
	function getScheduleDetailsOfPatientPP(patVal,tatId){
		if(document.getElementById("appointmentTableLengthPP").value!="" && document.getElementById("appointmentTableLengthPP").value>0){
			$("#appointmentTablePP tr").remove();
			document.getElementById("appointmentTableLengthPP").value=0;
		}
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,small){
						$.each(small, function(property, cheif) {
							if(property=="scheArray"){
								if(cheif.length){
									$.each(cheif, function(s,scheData){
										addRowAppointmentDetailsPP(scheData);
									});	
								}
							}
						});	
					});
				}else{
					document.getElementById('nextAppointRowPP').style="display:none";
				}
			}
		});
	}
	
	function addRowAppointmentDetailsPP(scheData) {
		var mlastRow=document.getElementById('appointmentTablePP').rows.length-1;
		var tbl = document.getElementById('appointmentTablePP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
		$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell11 = row.insertCell(0);
			var textNode11 = document.createTextNode('Print');
			cell11.appendChild(textNode11);
			var cell1 = row.insertCell(1);
			var textNode1 = document.createTextNode('ScheduleID');
			cell1.appendChild(textNode1);
			var cell2 = row.insertCell(2);
			var textNode2 = document.createTextNode('PatientId');
			cell2.appendChild(textNode2);
			var cell3 = row.insertCell(3);
			var textNode3 = document.createTextNode('Schedule Date');
			cell3.appendChild(textNode3);
			var cell4 = row.insertCell(4);
			var textNode4 = document.createTextNode('From Time');
			cell4.appendChild(textNode4);
			var cell5 = row.insertCell(5);
			var textNode5 = document.createTextNode('To Time');
			cell5.appendChild(textNode5);
			var cell6 = row.insertCell(6);
			var textNode6 = document.createTextNode('Doctor Name');
			cell6.appendChild(textNode6);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('appointmentTableLengthPP').value=iteration;
		if(mlastRow>=0){
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell01 	= 	row.insertCell(0);
			var el01 	= 	document.createElement('input');
			el01.type 	= 	'checkbox';
			el01.name 	= 	'nextappPP' + iteration;
			el01.id 	= 	'nextappPP' + iteration;
			el01.checked	=	true;
			cell01.appendChild(el01);
			
			var cell0 = row.insertCell(1);
			var el0=document.createElement("div");
			el0.id="schPP"+iteration;
			el0.name="schPP"+iteration;
			var textNode = document.createTextNode(scheData.scheId);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell10 = row.insertCell(2);
			var el10=document.createElement("div");
			el10.id="patPP"+iteration;
			el10.name="patPP"+iteration;
			var textNode = document.createTextNode(scheData.PatId);
			el10.appendChild(textNode);
			cell10.appendChild(el10);
			
			var cell30 = row.insertCell(3);
			var el30=document.createElement("div");
			el30.id="scdatePP"+iteration;
			el30.name="scdatePP"+iteration;
			var textNode = document.createTextNode(scheData.scheDate);
			el30.appendChild(textNode);
			cell30.appendChild(el30);
			
			var cell40 = row.insertCell(4);
			var el40=document.createElement("div");
			el40.id="scfrtimePP"+iteration;
			el40.name="scfrtimePP"+iteration;
			var textNode = document.createTextNode(scheData.scFromtime);
			el40.appendChild(textNode);
			cell40.appendChild(el40);
			
			var cell50 = row.insertCell(5);
			var el50=document.createElement("div");
			el50.id="sctotimePP"+iteration;
			el50.name="sctotimePP"+iteration;
			var textNode = document.createTextNode(scheData.scTotime);
			el50.appendChild(textNode);
			cell50.appendChild(el50);
			
			var cell60 = row.insertCell(6);
			var el60=document.createElement("div");
			el60.id="docPP"+iteration;
			el60.name="docPP"+iteration;
			var textNode = document.createTextNode(scheData.docName);
			el60.appendChild(textNode);
			cell60.appendChild(el60);
		}
	}
	function addRowToDrugsTable(data,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,ttt,addedNew,anewdataIp) {
										var epdType=document.getElementById('episodeType').value;
										var mlastRow=document.getElementById('tblDrugs').rows.length-1;
										var aRow1 = document.getElementById('txtRow1'+mlastRow);
										var tbl = document.getElementById('tblDrugs');
										var lastRow = tbl.rows.length;
										var iteration = lastRow;
										var row = tbl.insertRow(lastRow);
										if(lastRow ==0)
											$(row).addClass('hder');
										var flag="flase";
										if(mlastRow==-1){
											var cell0 = row.insertCell(0);
											var textNode = document.createTextNode('S.No.');
											cell0.appendChild(textNode);
											var cell11 = row.insertCell(1);
											var textNode = document.createTextNode('');
											cell11.appendChild(textNode);
var cell11M = row.insertCell(2);
			var textNodeM = document.createTextNode('Repeat Medicine(Check All)');
			var checkAllElement=document.createElement('input');
			checkAllElement.type='checkbox';
			//checkAllElement.disabled='true';
			//checkAllElement.checked='false';
			checkAllElement.id='checkAllMed';
			checkAllElement.name='checkAllMed';
			checkAllElement.onclick=function() {checkAllMed()};
			cell11M.appendChild(textNodeM);
			cell11M.appendChild(checkAllElement);
			
											
											var cell2 = row.insertCell(3);
											var textNode = document.createTextNode('Drugs');
											cell2.appendChild(textNode);
											var cell3 = row.insertCell(4);
											var textNode = document.createTextNode('Generic');
											cell3.appendChild(textNode);
											var cell4 = row.insertCell(5);
											var textNode = document.createTextNode('Category');
											cell4.appendChild(textNode);
											
											
											var cell5 = row.insertCell(6);
											var el55=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Frequency');
											el55.appendChild(textNode);
											el55.appendChild(sp);
											cell5.appendChild(el55);
											var cell10 = row.insertCell(7);
											var textNode = document.createTextNode('Dosage Quantity');
											cell10.appendChild(textNode);
											var cell6 = row.insertCell(8);
											var el66=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Duration (Days)');
											el66.appendChild(textNode);
											el66.appendChild(sp);
											cell6.appendChild(el66);
											
											var cell7TQ = row.insertCell(9);
											var el77TQ=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNodeTQ = document.createTextNode('Total Quantity');
											el77TQ.appendChild(textNodeTQ);
											el77TQ.appendChild(sp);
											cell7TQ.appendChild(el77TQ);
											
											var cell8 = row.insertCell(10);
											var textNode = document.createTextNode('Strength');
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(textNode);
											
											var cell9 = row.insertCell(11);
											var textNode = document.createTextNode('I/E');
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(textNode);
											
											var cell11 = row.insertCell(12);
											//var textNode = document.createTextNode('Dosage Period');
											//cell11.setAttribute("style","min-width: 250px;");
											


								var newRow1 = row.parentNode.insertRow(row.rowIndex + 1);
								var newRow2 = row.parentNode.insertRow(row.rowIndex + 2);

								// Create and append cells to the first new row
								var cell1 = newRow1.insertCell(0);
								cell1.colSpan = 4; // Span across four columns if you want to combine into one large cell
								var textNode1 = document.createTextNode('Dosage Period');
											cell1.setAttribute("style","min-width: 150px;");
								cell1.appendChild(textNode1);

								    var cellMorning = newRow2.insertCell(0);
								    var textNode = document.createTextNode('M');
								    cellMorning.style.fontWeight = 'bold';
								    cellMorning.appendChild(textNode);
											var cellAfterNoon = newRow2.insertCell(1);
								    var textNode = document.createTextNode('A');
								    cellAfterNoon.style.fontWeight = 'bold';
								    cellAfterNoon.appendChild(textNode);
											var cellEven = newRow2.insertCell(2);
								    var textNode = document.createTextNode('E');
								    cellEven.style.fontWeight = 'bold';
								    cellEven.appendChild(textNode);
											var cellNign = newRow2.insertCell(3);
								    var textNode = document.createTextNode('N');
								    cellNign.style.fontWeight = 'bold';
								    cellNign.appendChild(textNode);
								cell11.appendChild(newRow1);
											cell11.appendChild(newRow2);
											
											var cell11D = row.insertCell(13);
											var textNodeD = document.createTextNode('Remarks');
											cell11D.appendChild(textNodeD);
											
											var cell11 = row.insertCell(14);
											var textNode = document.createTextNode('');//Medical Instructions
											cell11.appendChild(textNode);

											var cell15 = row.insertCell(15);
											var el155=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Start Time');
											el155.appendChild(textNode);
											if(epdType=="ipd" || epdType=="dac" || epdType=="emg"){
												el155.appendChild(sp);
											}
											cell15.appendChild(el155);
											
											var cell13 = row.insertCell(16);
											var textNode = document.createTextNode('Build MAR');
											cell13.appendChild(textNode);
											
											var cell12 = row.insertCell(17);
											var textNode = document.createTextNode('Delete');
											cell12.appendChild(textNode);
											
											var iteration = 1;
											var row = tbl.insertRow(1);
											mlastRow=0;
										}
										document.getElementById('drugstablelength').value=iteration;
										if(mlastRow>=0) {
											var cell0 = row.insertCell(0);
											var el0=document.createElement("div");
											el0.id="drugsSno"+iteration;
											el0.name="drugsSno"+iteration;
											var textNode = document.createTextNode(iteration);
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											//create a cell for Favourite
											//checkFavDrug(document.getElementById('drugsID').value,document.getElementById("favUser").value,iteration);
											var cell11 = row.insertCell(1);
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'isFavDrug' + iteration;
											el11h.id = 'isFavDrug' + iteration;
											cell11.appendChild(el11h);
											/*var el11 = document.createElement('img');
											el11.name = 'fav' + iteration;
											el11.id = document.getElementById('drugsID').value;
											if(document.getElementById("favImage").value == "1" ) {
												el11.src="images/favourite_icon.png";
												el11.onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											} else {
												el11.src="images/unfavourite_icon.png";
												el11.onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											}
											cell11.appendChild(el11);	*/

											var cell11M = row.insertCell(2);
											var el11hM = document.createElement('input');
											el11hM.type = 'hidden';
											el11hM.name = 'isMontlyMedicine' + iteration;
											el11hM.id = 'isMontlyMedicine' + iteration;
											cell11M.appendChild(el11hM);
											var el11M = document.createElement('input');
											el11M.type = 'checkbox';
											//el11M.disabled='true';
											el11M.name = 'monthMedicine' + iteration;
											el11M.id =  'monthMedicine' + iteration;
											el11M.onclick = function(event){saveUpdateMonthlyMedicine(data.id,document.getElementById("patientID").value,document.getElementById('dosagePerid'+iteration).value,
											document.getElementById('dsgQty'+iteration).value,document.getElementById('dosages'+iteration).value,document.getElementById('duration'+iteration).value,document.getElementById('durationUom'+iteration).value,
											document.getElementById('medInsts'+iteration).value)};
											cell11M.appendChild(el11M);
											
											// create a new cell  --2
											var cell2 = row.insertCell(3);
											
											var eldh = document.createElement('input');
											eldh.type = 'hidden';
											eldh.name = 'hDeptId' + iteration;
											eldh.id = 'hDeptId' + iteration;
											eldh.value = data.dept;
											
											var elsh = document.createElement('input');
											elsh.type = 'hidden';
											elsh.name = 'hSerGrpId' + iteration;
											elsh.id = 'hSerGrpId' + iteration;
											elsh.value = data.serviceGroup;
											
											var el2h = document.createElement('input');
											el2h.type = 'hidden';
											el2h.name = 'hdrugss' + iteration;
											el2h.id = 'hdrugss' + iteration;
											el2h.value = data.id;
											var el2 = document.createElement('input');
											el2.type = 'text';
											el2.name = 'drugss' + iteration;
											el2.id = 'drugss' + iteration;
											el2.setAttribute('class','input_field_color');
											el2.style="color:black";
											el2.size = 15;
											el2.readonly=true;
											el2.disabled=true;
											el2.value= data.name;
											cell2.appendChild(el2);
											cell2.appendChild(el2h);
											cell2.appendChild(eldh);
											cell2.appendChild(elsh);
											// create a new cell   --3
											var cell3 = row.insertCell(4);
											var el3 = document.createElement('div');
											el3.type = 'text';
											el3.name = 'molecules' + iteration;
											el3.id = 'molecules' + iteration;
											var gene;
											if(data.generic.length>10){
												el3.value = data.generic.substring(0, 10) + '...'; 
												el3.title = data.generic;
											}else{
												el3.value = data.generic;
												el3.title = data.generic;
											}
											var textNode 	= 	document.createTextNode(el3.value);
											el3.appendChild(textNode);
											cell3.appendChild(el3);
											// create a new cell   --4
											var cell4 = row.insertCell(5);
											var el4 = document.createElement('div');
											el4.type = 'text';
											el4.name = 'laboratory' + iteration;
											el4.id = 'laboratory' + iteration;
											var textNode 	= 	document.createTextNode(data.laboratory);
											el4.appendChild(textNode);
											
											
											var el5i = document.createElement('input');
											el5i.name = 'route' + iteration;
											el5i.id = 'route' + iteration;
											el5i.type='hidden';
											
											var el2hF = document.createElement('input');
											el2hF.type = 'hidden';
											el2hF.name = 'formOfDosage' + iteration;
											el2hF.id = 'formOfDosage' + iteration;
											el2hF.value = data.formOfDosage;
											
											cell4.appendChild(el5i);
											cell4.appendChild(el2hF);
											cell4.appendChild(el4);
											
											// create a new cell   --5
											var cell5 = row.insertCell(6);
											var el5 = document.createElement('select');
											el5.name = 'dosages' + iteration;
											el5.id = 'dosages' + iteration;
											el5.setAttribute('class','input_field_color');
											var objOption0 = document.createElement('option') ;
											objOption0.text="Select"; 
											objOption0.value="";
											el5.options.add(objOption0)
											var objOption1 = document.createElement('option') ;
											objOption1.text="OD";
											objOption1.value="OD";
											el5.options.add(objOption1)
											var objOption2 = document.createElement('option') ;
											objOption2.text="BD";
											objOption2.value="BD";
											el5.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="TID"; 
											objOption3.value="TD";
											el5.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="QID"; 
											objOption4.value="QD";
											el5.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="HS"; 
											objOption5.value="HS";
											el5.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="SOS"; 
											objOption6.value="SOS";
											el5.options.add(objOption6)
											var objOption7 = document.createElement('option') ;
											objOption7.text="STAT"; 
											objOption7.value="STAT";
											el5.options.add(objOption7)
											if(!(epdType =='ipd' || epdType=='dac' || epdType=='emg')){
												var objOption8 = document.createElement('option') ;
												objOption8.text="As Advised by Dr"; 
												objOption8.value="ADVBYDOC";
												el5.options.add(objOption8)
											}
											el5.onchange = function() { checkDosage(this.value,iteration),getTotalQuantityDynamically(iteration)};
											el5.className	=	"validate[required]";
											cell5.appendChild(el5);
											
											var cell10 = row.insertCell(7);
											var el10 = document.createElement('select');
											el10.name = 'dsgQty' + iteration;
											el10.id = 'dsgQty' + iteration;
											el10.setAttribute('class','input_field_color');
											var objOption2 = document.createElement('option') ;
											objOption2.text="1";
											objOption2.value="1";
											el10.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="2";
											objOption3.value="2";
											el10.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="3";
											objOption4.value="3";
											el10.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="4";
											objOption5.value="4";
											el10.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="5";
											objOption6.value="5";
											el10.options.add(objOption6)
											var objOption9 = document.createElement('option') ;
											objOption9.text="1/2"; 
											objOption9.value="0.5";
											el10.options.add(objOption9)
											el10.onchange = function() {getTotalQuantityDynamically(iteration),checkDosage(this.value,iteration)};
											el10.className	=	"validate[required]"
											cell10.appendChild(el10);
											// create a new cell   --7
											var cell7 = row.insertCell(8);
											var el7 = document.createElement('select');
											el7.name = 'duration' + iteration;
											el7.id = 'duration' + iteration;
											el7.setAttribute('class','input_field_color');
											for(i=1;i<=31;i++){
												var objOption0 = document.createElement('option') ;
												objOption0.text=i; 
												objOption0.value=i;
												el7.options.add(objOption0)
											}
											var objOption0 = document.createElement('option') ;
											objOption0.text=35; 
											objOption0.value=35;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=40; 
											objOption0.value=40;
											el7.options.add(objOption0)
										 var objOption0 = document.createElement('option') ;
											objOption0.text=45; 
											objOption0.value=45;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=50; 
											objOption0.value=50;
											el7.options.add(objOption0)	
											var objOption0 = document.createElement('option') ;
											objOption0.text=55; 
											objOption0.value=55;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=60; 
											objOption0.value=60;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=65; 
											objOption0.value=65;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=70; 
											objOption0.value=70;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=75; 
											objOption0.value=75;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=80; 
											objOption0.value=80;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=85; 
											objOption0.value=85;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=90; 
											objOption0.value=90;
											el7.options.add(objOption0)
											el7.onchange = function() { calQuantity(this.value,iteration),getTotalQuantityDynamically(iteration)};
											el7.className	=	"validate[required]";
											cell7.appendChild(el7);
			
											var el6 = document.createElement('input');
											el6.name = 'durationUom' + iteration;
											el6.id = 'durationUom' + iteration;
											el6.type='hidden';
											el6.value="Day(s)";
											cell7.appendChild(el6);
			
											
											var cell8tq = row.insertCell(9);
											var el8tq = document.createElement('input');
											el8tq.type = 'text';
											el8tq.name = 'totalQuantity' + iteration;
											el8tq.id = 'totalQuantity' + iteration;
											el8tq.setAttribute('class','input_field_color');
											el8tq.onblur = function() { getTotalQuantityDynamically(iteration)};
											el8tq.size = 3;
											el8tq.readOnly=true;
											el8tq.className	=	"validate[required]";
											el8tq.addEventListener('input', function(event) {
												var regex = /[^0-9\s]/g;
													this.value = this.value.replace(regex, '');
													if(this.value.length>2){
														this.value=this.value.slice(0, 2);
													}
												});
											cell8tq.appendChild(el8tq);
											
											var cell8 = row.insertCell(10);
											var el8 = document.createElement('input');
											el8.type = 'text';
											el8.name = 'strength' + iteration;
											el8.id = 'strength' + iteration;
											el8.setAttribute('class','input_field_color');
											el8.size = 3;
											el8.value = document.getElementById('strength').value;
											el8.readOnly=true;
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(el8);
											// create a new cell   --10
											var cell9 = row.insertCell(11);
											var el9 = document.createElement('input');
											el9.type = 'text';
											el9.name = 'ie' + iteration;
											el9.id = 'ie' + iteration;
											el9.setAttribute('class','input_field_color');
											el9.size = 3;
											el9.readOnly=true;
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(el9);
											
											var cell10Period = row.insertCell(12);
			
											var fDosage = document.createElement('input');
											fDosage.name = 'fDosage' + iteration;
											fDosage.id = 'fDosage' + iteration;
											fDosage.maxLength  = '5';
											fDosage.setAttribute('class','input_field_color  filedDesign');
											fDosage.onblur  =  function() {getTotQty(iteration)};
											fDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var hyphen1  = document.createTextNode('-');
											var hyphen2  = document.createTextNode('-');
											var hyphen3  = document.createTextNode('-');
											var hyphen4  = document.createTextNode('-');
										
											
											var sDosage = document.createElement('input');
											sDosage.name = 'sDosage' + iteration;
											sDosage.id = 'sDosage' + iteration;
											sDosage.maxLength  = '5';
											sDosage.setAttribute('class','input_field_color filedDesign');
											sDosage.onblur = function() {getTotQty(iteration)};
											sDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var tDosage = document.createElement('input');
											tDosage.name = 'tDosage' + iteration;
											tDosage.id = 'tDosage' + iteration;
											tDosage.maxLength  = '5';
											tDosage.setAttribute('class','input_field_color  filedDesign');
											tDosage.onblur = function() {getTotQty(iteration)};
											tDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var foDosage = document.createElement('input');
											foDosage.name = 'foDosage' + iteration;
											foDosage.id = 'foDosage' + iteration;
											foDosage.maxLength  = '5';
											foDosage.setAttribute('class','input_field_color  filedDesign');
											foDosage.onblur = function() { getTotQty(iteration)};
											foDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var fiDosage = document.createElement('input');
											fiDosage.name = 'fiDosage' + iteration;
											fiDosage.maxLength  = '5';
											fiDosage.id = 'fiDosage' + iteration;
											fiDosage.type='hidden';
											fiDosage.setAttribute('class','input_field_color  filedDesign');
											fiDosage.onblur = function() { getTotQty(iteration)};
											fiDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var hideData = document.createElement('input');
											hideData.type = 'text';
											hideData.name = 'dosagePerid' + iteration;
											hideData.id = 'dosagePerid' + iteration;
											hideData.setAttribute('class','input_field_color');
											hideData.readOnly=true;
											hideData.setAttribute("style","display:none;");

											var errorMsg = document.createElement('input');
											errorMsg.type = 'text';
											errorMsg.value = 'Value should be less than 100';
											errorMsg.name = 'errorMsg' + iteration;
											errorMsg.id = 'errorMsg' + iteration;
											errorMsg.setAttribute('class','input_field_color errorMsg');
											errorMsg.readOnly=true;
											errorMsg.setAttribute("style","display:none;");
											
											
											cell10Period.appendChild(fDosage);
											cell10Period.appendChild(hyphen1);
											cell10Period.appendChild(sDosage);
											cell10Period.appendChild(hyphen2);
											cell10Period.appendChild(tDosage);
											cell10Period.appendChild(hyphen3);
											cell10Period.appendChild(foDosage);
											//cell10Period.appendChild(hyphen4);
											cell10Period.appendChild(fiDosage);
											cell10Period.appendChild(errorMsg);
											cell10Period.appendChild(hideData);
											
											
											var cell11 = row.insertCell(13);
											var el11 = document.createElement('textarea');
											el11.name = '' + iteration;
											el11.id = 'predescription' + iteration;
											el11.maxlength='10';
											el11.style.width ='200px';
											el11.style.height= '27px';
											el11.style.overflow="auto";
											el11.setAttribute('class','input_field_color');
											el11.cols= 8;
											el11.style.overflow="auto";
											el11.onkeyup 	= 	function(){mycharcount(this.value,iteration)};
											el11.addEventListener('input', function(event) {
											var regex = /[^a-zA-Z0-9.,@#$&*()\s]/g;
												this.value = this.value.replace(regex, '');
											});
											cell11.appendChild(el11);
											
											var cell10medInst		= 	row.insertCell(14);
			var el10m 		= 	document.createElement('input');
			el10m.name 		= 	'medInsts' + iteration;
		    el10m.id 			= 	'medInsts' + iteration;
		    el10m.type='hidden';
			el10m.setAttribute("style","width:150px");
			el10m.setAttribute('class','input_field_color');
			el10m.className	=	'input_field_mdropdown validate[optional]' ;
			var objOption	=	document.createElement('option') ;  
			//alert(monthlyMedMedInsts);
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MasterMedicalInstructionTbl",
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!="" && monthlyMedMedInsts==data.Desc){
								$('#medInsts'+iteration).append($('<option selected value="'+data.Desc+'">'+data.Desc+'</option>'));
							}else{
							 $('#medInsts'+iteration).append($('<option>', { 
								value: data.Desc,
								text : data.Desc 
							}));
							}
						});
					}
				}
			});
			
			cell10medInst.appendChild(el10m);
											var cell15 		= 	row.insertCell(15);
			var el15 		= 	document.createElement('input');
			el15.type 		= 	'text';
			el15.size 		= 	5;
			el15.name 		= 	'startTime' + iteration;
			el15.id 		= 	'startTime' + iteration;
			if(epdType=='ipd' || epdType=='emg' || epdType=='dac' || epdType=='opd' ){
				var d = new Date();// alert(d.getMinutes());
				el15.className	=	"validate[required]";
				el15.value      =   d.getHours()+":"+d.getMinutes();
				el15.readOnly	=	true;
			}
			cell15.appendChild(el15);
											
											var cell13 		= 	row.insertCell(16);
											var el13 		= 	document.createElement('input');
											el13.type 		= 	'checkbox';
											el13.name 		= 	'buildMar' + iteration;
											el13.id 		= 	'buildMar' + iteration;
											if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
												el13.checked	=	true;
											}
											el13.onclick 	= 	function(){removeTimeValidation(iteration)};
											
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'hQuantity' + iteration;
											el11h.id = 'hQuantity' + iteration;
											
											cell13.appendChild(el13);
											cell13.appendChild(el11h);
											var cell12 = row.insertCell(17);
											var el12 = document.createElement('img');
											el12.name = 'DrugsDel' + iteration;
											el12.id = 'DrugsDel' + iteration;
											el12.src="images/delete.png";
											el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
											cell12.appendChild(el12);
											
											dynamicTimeForDrug(iteration);
										}
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
										document.getElementById('drugsID').value="";

										var j=iteration;
		
												if(monthlyMedicine!="null" && monthlyMedicine!="" &&  monthlyMedicine!=undefined){
										
											document.getElementById('monthMedicine'+j).checked='true';
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												document.getElementById('dosagePerid'+j).value=monthlyMedDosagePerid;
											}else{
												document.getElementById('dosagePerid'+j).value='';
											}
											if(monthlyMedDosageQty!="null" && monthlyMedDosageQty!=""){											
												document.getElementById('dsgQty'+j).value=monthlyMedDosageQty; 
											}else{
												document.getElementById('dsgQty'+j).value='';
											}
											
											if(monthlyMedDosages!='null' && monthlyMedDosages!=""){
												
												document.getElementById('dosages'+j).value=monthlyMedDosages;
											}else{
												
												document.getElementById('dosages'+j).value='';
											}
											if(monthlyMedDuration!="null" && monthlyMedDuration!=""){
												document.getElementById('duration'+j).value=monthlyMedDuration;
											}else{
												document.getElementById('duration'+j).value='';
											}
											if(monthlyMedDurationUom!="null" && monthlyMedDurationUom!=""){
												document.getElementById('durationUom'+j).value=monthlyMedDurationUom;
											}else{
												document.getElementById('durationUom'+j).value='';
											}
											if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!=""){
												document.getElementById('medInsts'+j).value=monthlyMedMedInsts;
											}else{
												document.getElementById('medInsts'+j).value='';
											}
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												let  perd=monthlyMedDosagePerid;
                                                const 	perd2=perd.split("-");
												var hyphen1  = document.createTextNode('-');
												var hyphen2  = document.createTextNode('-');
												var hyphen3  = document.createTextNode('-');
												var hyphen4  = document.createTextNode('-');
												if(perd2[0]!=null && perd2[0]!=""){
																$( "#fDosage"+j ).val(perd2[0]);	
																document.getElementById('dosagePerid'+j).value=perd2[0];
														}else{
																$( "#sDosage"+j ).val("");	
													}
												if(perd2[1]!=null && perd2[1]!=""){
															$( "#sDosage"+j ).val(perd2[1]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1];
													}else{
															$( "#sDosage"+j ).val("");	
												}
												if(perd2[2]!=null && perd2[2]!=""){
															$( "#tDosage"+j ).val(perd2[2]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2];
													}else{
															$( "#tDosage"+j ).val("");	
												}
												if(perd2[3]!=null && perd2[3]!=""){
															$( "#foDosage"+j ).val(perd2[3]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3];
													}else{
															$( "#foDosage"+j ).val("");	
												}
												if(perd2[4]!=null && perd2[4]!=""){
															$( "#fiDosage"+j ).val(perd2[4]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3]+"-"+perd2[4];
													}else{
															$( "#fiDosage"+j ).val("");	
												}
											}
										}else{
											
											document.getElementById('durationUom'+j).value='Day(s)';
										}
										getTotalQuantityDynamically(j);
									/*if(addedNew!="" && addedNew!="undefined"){
									

										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAuto&term="+addedNew,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								
										
									$( "#dsgQty"+j ).val(data.dosQuan);	
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
									
								

						});}}});

}*/
/*if(anewdataIp!="" && anewdataIp!="undefined"){		
										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAutoIp&term="+anewdataIp,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								console.log(data.frequency);	
								console.log(data.dosQuan);	
								console.log(data.duration);	

								console.log(data.medInst);	
								console.log(data.dosperiod);	
	
									$( "#dsgQty"+j ).val(data.dosQuan);	
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
										
						});}}});
										
									if(!document.getElementById('monthMedicine'+j).checked){
										$.ajax({
											type: "GET",
											url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientID').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
											dataType:"json",
											success: function(data){
												if(data.Routes.length){
													$.each(data.Routes, function(i,data){
														if(data!="null" && data!=""){
															$('#monthMedicine'+j).checked=true;
															document.getElementById('monthMedicine'+j).checked=true;
														}
													});
												}
											}
										});
									}

}*/
if(!document.getElementById('monthMedicine'+j).checked){
	$.ajax({
		type: "GET",
		url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientID').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
		dataType:"json",
		success: function(data){
			if(data.Routes.length){
				$.each(data.Routes, function(i,data){
					if(data!="null" && data!=""){
						$('#monthMedicine'+j).checked=true;
						document.getElementById('monthMedicine'+j).checked=true;
					}
				});
			}
		}
	});
}
										$("#orderForm").validationEngine();
									}
									
									function deleteRecordFromDrugsTable(index) {
										document.getElementById('DrugsDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('drugstablelength').value;
														document.getElementById("tblDrugs").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).innerHTML	=	j;
																document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
																document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
																//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
																document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
																document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
																document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
																document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
																document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
																document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
																document.getElementById('drugss'+i).id				=	'drugss' + j;
																document.getElementById('drugss'+j).name			=	'drugss' + j;
																document.getElementById('molecules' + i).id			=	'molecules' + j;
																document.getElementById('molecules' + j).name		=	'molecules' + j;
																document.getElementById('laboratory' + i).id		=	'laboratory' + j;
																document.getElementById('laboratory' + j).name		=	'laboratory' + j;
																document.getElementById('route' + i).id				=	'route' + j;
																document.getElementById('route' + j).name			=	'route' + j;
																document.getElementById('durationUom' + i).id		=	'durationUom' + j;
																document.getElementById('durationUom' + j).name		=	'durationUom' + j;
																document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
																document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
																document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
																document.getElementById('duration' + i).id			=	'duration' + j;
																document.getElementById('duration' + j).name		=	'duration' + j;
																document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
																document.getElementById('strength' + i).id			=	'strength' + j;
																document.getElementById('strength' + j).name		=	'strength' + j;
																document.getElementById('ie' + i).id				=	'ie' + j;
																document.getElementById('ie' + j).name				=	'ie' + j;
																document.getElementById('dosages' + i).id			=	'dosages' + j;
																document.getElementById('dosages' + j).name			=	'dosages' + j;
																document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
																document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
																document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
																document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
																document.getElementById('fDosage' + i).id			=	'fDosage' + j;
																document.getElementById('fDosage' + j).name		=	'fDosage' + j;
																document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('sDosage' + i).id			=	'sDosage' + j;
																document.getElementById('sDosage' + j).name		=	'sDosage' + j;
																document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('tDosage' + i).id			=	'tDosage' + j;
																document.getElementById('tDosage' + j).name		=	'tDosage' + j;
																document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
																document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
																document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('foDosage' + i).id			=	'foDosage' + j;
																document.getElementById('foDosage' + j).name		=	'foDosage' + j;
																document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
																document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
																document.getElementById('predescription' + i).id	=	'predescription' + j;
																document.getElementById('predescription' + j).name	=	'predescription' + j;
																document.getElementById('medInsts' + i).id			=	'medInsts' + j;
																document.getElementById('medInsts' + j).name		=	'medInsts' + j;
																document.getElementById('dosagePerid' + i).id	=	'dosagePerid' + j;
																document.getElementById('dosagePerid' + j).name	=	'dosagePerid' + j;
																document.getElementById('buildMar' + i).id			=	'buildMar' + j;
																document.getElementById('buildMar' + j).name		=	'buildMar' + j;
																document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
																document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
																document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
																document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
																document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
																document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
									document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
									document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
									document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
									document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
																document.getElementById('startTime' + i).id			=	'startTime' + j;
																document.getElementById('startTime' + j).name		=	'startTime' + j;
																document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
															}(i));	
														}
														document.getElementById('drugstablelength').value			=	length-1;
														if(document.getElementById('drugstablelength').value == 0) {
															document.getElementById("tblDrugs").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('drugstablelength').value != 0){
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													}
												}
											});
										}
	function addMonthlyMedicine(val) {//alert("=========");
									if(val) {
										var patId = document.getElementById('patientID').value;
										if(patId.length !=0  && patId!='undefined'){
											$.ajax({
												type: "POST",
												url: "ajaxAction.do?dispatch=getMonthlyMedicineList&patientId="+patId,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															//patIdFromAjax=data.pcId;
															//alert("Employee Id Already Exists! ");
															
															
															if(data.dosagePerid!="null" && data.dosagePerid!=""){
																//document.getElementById('dosagePerid'+i).value=data.dosagePerid;
																monthlyMedDosagePerid=data.dosagePerid;
															}else{
																monthlyMedDosagePerid='';
															}
															if(data.dosageQty!="null" && data.dosageQty!=""){
																//document.getElementById('dosageQty'+i).value=data.dosageQty;
																monthlyMedDosageQty=data.dosageQty;
															}else{
																monthlyMedDosageQty='';
															}
															//alert(data.dosages);
															if(data.dosages!="null" && data.dosages!=""){
																//document.getElementById('dosages'+i).value=data.dosages;
																monthlyMedDosages=data.dosages;
															}else{
																monthlyMedDosages='';
															}
															if(data.duration!="null" && data.duration!=""){
																//document.getElementById('duration'+i).value=data.duration;
																monthlyMedDuration=data.duration;
															}else{
																monthlyMedDuration='';
															}
															if(data.durationUom!="null" && data.durationUom!=""){
																//document.getElementById('durationUom'+i).value=data.durationUom;
																monthlyMedDurationUom=data.durationUom;
															}else{
																monthlyMedDurationUom='';
															}
															if(data.medInsts!="null" && data.medInsts!=""){
																//document.getElementById('medInsts'+i).value=data.medInsts;
																monthlyMedMedInsts=data.medInsts;
															}else{
																monthlyMedMedInsts='';
															}
															//alert(data.route);
															if(data.route!="null" && data.route!=""){
																//document.getElementById('route'+i).value=data.route;
																monthlyMedMedRoute=data.route;
															}else{
																monthlyMedMedRoute='';
															}
															addElementsFromSearchGrid(data.materialServiceSpId,'MonthlyMedicine',monthlyMedDosagePerid,monthlyMedDosageQty,
															monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,'','');
														});
													}else{
														document.getElementById('monthlyMedAdd').checked=false;
														alert("Repeat Medicine Not Saved For This Patient");
													}
												}
											});
										}
									}else{
										if(!val){
											var i;	
											var	drugstablelength =document.getElementById('drugstablelength').value;
											for(i=drugstablelength;i>=1;i--){
												if(document.getElementById('monthMedicine'+i).checked){
													//alert("Hii");
													deleteRecordFromDrugsTableWithOutYesNo(i);
												}
											}
										}
									}
								}
							function deleteRecordFromDrugsTableWithOutYesNo(index) {
								
								document.getElementById('DrugsDel' + index).onclick			=	"";
								var length  = 	document.getElementById('drugstablelength').value;
								document.getElementById("tblDrugs").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).innerHTML	=	j;
										document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
										document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
										//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
										document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
										document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
										document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
										document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
										document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
										document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
										document.getElementById('drugss'+i).id				=	'drugss' + j;
										document.getElementById('drugss'+j).name			=	'drugss' + j;
										document.getElementById('molecules' + i).id			=	'molecules' + j;
										document.getElementById('molecules' + j).name		=	'molecules' + j;
										document.getElementById('laboratory' + i).id		=	'laboratory' + j;
										document.getElementById('laboratory' + j).name		=	'laboratory' + j;
										document.getElementById('route' + i).id				=	'route' + j;
										document.getElementById('route' + j).name			=	'route' + j;
										document.getElementById('durationUom' + i).id		=	'durationUom' + j;
										document.getElementById('durationUom' + j).name		=	'durationUom' + j;
										document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										document.getElementById('duration' + i).id			=	'duration' + j;
										document.getElementById('duration' + j).name		=	'duration' + j;
										document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
										document.getElementById('dosages' + i).id			=	'dosages' + j;
										document.getElementById('dosages' + j).name			=	'dosages' + j;
										document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										document.getElementById('strength' + i).id			=	'strength' + j;
										document.getElementById('strength' + j).name		=	'strength' + j;
										document.getElementById('ie' + i).id				=	'ie' + j;
										document.getElementById('ie' + j).name				=	'ie' + j;
										document.getElementById('buildMar' + i).id			=	'buildMar' + j;
										document.getElementById('buildMar' + j).name		=	'buildMar' + j;
										document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
										document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
										document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
										document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
										document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
										document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
										document.getElementById('fDosage' + i).id			=	'fDosage' + j;
										document.getElementById('fDosage' + j).name		=	'fDosage' + j;
										document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('sDosage' + i).id			=	'sDosage' + j;
										document.getElementById('sDosage' + j).name		=	'sDosage' + j;
										document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('tDosage' + i).id			=	'tDosage' + j;
										document.getElementById('tDosage' + j).name		=	'tDosage' + j;
										document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('foDosage' + i).id			=	'foDosage' + j;
										document.getElementById('foDosage' + j).name		=	'foDosage' + j;
										document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
										document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
										document.getElementById('predescription' + i).id	=	'predescription' + j;
										document.getElementById('predescription' + j).name	=	'predescription' + j;
										document.getElementById('medInsts' + i).id			=	'medInsts' + j;
										document.getElementById('medInsts' + j).name		=	'medInsts' + j;
										document.getElementById('dosagePerid' + i).id			=	'dosagePerid' + j;
										document.getElementById('dosagePerid' + j).name		=	'dosagePerid' + j;
										document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
										document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
										document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
										document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
										document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
										document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
										document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
										document.getElementById('startTime' + i).id			=	'startTime' + j;
										document.getElementById('startTime' + j).name		=	'startTime' + j;
										document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
									}(i));	
								}
								document.getElementById('drugstablelength').value			=	length-1;
								if(document.getElementById('drugstablelength').value == 0) {
									document.getElementById("tblDrugs").deleteRow(0);
								}
							}
							function saveUpdateMonthlyMedicine(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,route) {
										//alert(drug);
										var drugId			=	drug;
										var userId			=	user;
										fieldName2			= 	drug;
										xmlHttp				=	GetXmlHttpObject();
										if (xmlHttp == null) {
											alert ("Your browser does not support AJAX!");
											return;
										} else {
											var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
											+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts+"&route="+route;
											xmlHttp.onreadystatechange	=	matChangedForMontlyMedicine;
											xmlHttp.open("GET",url,true);		
											xmlHttp.send(null);
											jQuery.blockUI({ css: { border: 'none', 
																	padding: '10px', 
																	backgroundColor: '#000', 
																	'-webkit-border-radius': '10px', 
																	'-moz-border-radius': '10px', 
																	opacity: .5, 
																	color: '#fff'
																} });
										}
									}
	function matChangedForMontlyMedicine() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1=="Drug Removed From Repeat Medicine"){
				document.getElementById('checkAllMed').checked=false;
			}
			if(results1 != null && results1 != "") {$('<div></div>').appendTo('body')
			    .html('<div><h6>' + results1 + '</h6></div>')
			    .dialog({
			        modal: true, // Ensures modal behavior (blocks background interaction)
			        title: 'Message',
			        zIndex: 10000, // Dialog stays on top
			        autoOpen: true,
			        width: 'auto',
			        resizable: false,
			        closeOnEscape: false, // Prevents closing with Esc key
			        draggable: false, // Prevent dragging
			        open: function(event, ui) {
			            // Add overlay to block background interaction, but allow modal interaction
			            $("body").append('<div id="dialog-overlay"></div>');
			            $("#dialog-overlay").css({
			                position: "fixed",
			                top: 0,
			                left: 0,
			                width: "100%",
			                height: "100%",
			                background: "rgba(0, 0, 0, 0.5)", // Semi-transparent background
			                zIndex: 9998 // Below the dialog
			            });

			            // Ensure dialog remains interactive (above the overlay)
			            $(".ui-dialog").css("z-index", 10000);

			            // Optionally hide the close button on the dialog (optional)
			            $(".ui-dialog-titlebar-close").hide();
			        },
			        buttons: {
			            OK: function () {
			                $(this).dialog("close"); // Close dialog on OK
			            }
			        },
			        close: function (event, ui) {
			            // Remove overlay and dialog when closing
			            $("#dialog-overlay").remove(); // Remove overlay
			            $(this).remove(); // Remove the dialog itself
			        }
			    });
}
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	var countEquals='';
	function saveUpdateMonthlyMedicineForCheckAll(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,countEs) {

		var drugId			=	drug;
		var userId			=	user;
		fieldName2			= 	drug;
		countEquals			=	countEs;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
			+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts;
		xmlHttp.onreadystatechange	=	matChangedForMontlyMedicineForCheckAll;
			xmlHttp.open("GET",url,true);		
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none', 
									padding: '10px', 
									backgroundColor: '#000', 
									'-webkit-border-radius': '10px', 
									'-moz-border-radius': '10px', 
									opacity: .5, 
									color: '#fff'
								} });
		}
		
	}
	function matChangedForMontlyMedicineForCheckAll() {
		if (xmlHttp.readyState == 4) {

			var results1		=	xmlHttp.responseText;

			if(countEquals=='End' && results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			countEquals='';
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	function checkAllMed(){
							//alert('Hi'+document.getElementById('checkAllMed').checked);
							
		var tbllen 		= 	document.orderForm.drugstablelength.value;
		var countEquals='';
		var falseRet='false';
		var alertVar=1;
			for (i1=1;i1<=tbllen;i1++){
				if(!document.getElementById('monthMedicine'+i1).checked){
					falseRet='true';
					alertVar=i1;
				}
			}	
		
			for (i=1;i<=tbllen;i++){
				if(i==tbllen || !document.getElementById('monthMedicine'+1).checked  || i==alertVar){
											countEquals='End';
										}
										if(document.getElementById('checkAllMed').checked){
											if(!document.getElementById('monthMedicine'+i).checked){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
											document.getElementById('monthMedicine'+i).checked=true;
										}else{
											document.getElementById('monthMedicine'+i).checked=false;
											//alert(falseRet);
											if(falseRet=='false'){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
										}
										
										
									}
								
							}
	function mycharcount(value,i){
		var maxLength=1000;
		var chrlen=value.length;
		if(chrlen>maxLength){
			 document.getElementById('predescription'+i).value = document.getElementById('predescription'+i).value.substring(0, maxLength);
		}
	}
	function getTotalQuantityDynamically(iterValue){
			    var storeId;
				var dosages=0;
				var dosageQty;
				var duration;
				var durationUom;
				var quantityOnHand;
				var totQty;
				var totalQty= document.getElementById("totalQuantity"+iterValue).value;
			//	alert("==totalQty="+totalQty);
				if(document.getElementById("episodeType").value=="opd"){
					    storeId = 0;
		        }else if(document.getElementById("episodeType").value=="ipd"){
				        
				}
				if(document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" ){
					
					if(document.getElementById('dosages'+iterValue).value!="ADVBYDOC"){
						$('#predescription'+iterValue).removeClass("input_field_color validate[required]");
						$('#predescription'+iterValue).addClass("input_field_color validate[optional]");
					}else{
						$('#predescription'+iterValue).removeClass("input_field_color validate[optional]");
						$('#predescription'+iterValue).addClass("input_field_color validate[required]");
					}
					if(document.getElementById('dosages'+iterValue).value=="OD"){
						document.getElementById('fDosage'+iterValue).value="";
						document.getElementById('sDosage'+iterValue).value="";
						document.getElementById('tDosage'+iterValue).value="";
						document.getElementById('foDosage'+iterValue).value="";
						document.getElementById('dosagePerid'+iterValue).value="";
						dosages=1;
					}else if(document.getElementById('dosages'+iterValue).value=="BD"){
						dosages=2;
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="0";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-0-0-1";
					}else if(document.getElementById('dosages'+iterValue).value=="TD"){
						dosages=3;
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="1";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-1-0-1";
					}else if(document.getElementById('dosages'+iterValue).value=="QD"){
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="1";
						document.getElementById('tDosage'+iterValue).value="1";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-1-1-1";
						dosages=4;
					}else if(document.getElementById('dosages'+iterValue).value=="HS"){
						
						document.getElementById('fDosage'+iterValue).value="0";
						document.getElementById('sDosage'+iterValue).value="0";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="0-0-0-1";
						dosages=1;
					}else{
						document.getElementById('fDosage'+iterValue).value="";
						document.getElementById('sDosage'+iterValue).value="";
						document.getElementById('tDosage'+iterValue).value="";
						document.getElementById('foDosage'+iterValue).value="";
						document.getElementById('dosagePerid'+iterValue).value="";
						dosages=1;
					}
				}else{
					document.getElementById('fDosage'+iterValue).value="";
					document.getElementById('sDosage'+iterValue).value="";
					document.getElementById('tDosage'+iterValue).value="";
					document.getElementById('foDosage'+iterValue).value="";
					document.getElementById('dosagePerid'+iterValue).value="";
				}
				  dosageQty=document.getElementById('dsgQty'+iterValue).value;
				duration=document.getElementById('duration'+iterValue).value;
				if(document.getElementById('durationUom'+iterValue).value=="Day(s)"){
					durationUom=1;
				}else if(document.getElementById('durationUom'+iterValue).value=="Week(s)"){
					durationUom=7;
				}else if(document.getElementById('durationUom'+iterValue).value=="Month(s)"){
					durationUom=30;
				}else if(document.getElementById('durationUom'+iterValue).value=="Year(s)"){
					durationUom=365;
				}
				
				if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" && 
				document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" && dosages>0  &&
						(document.getElementById('formOfDosage'+iterValue).value=="Capsule" || document.getElementById('formOfDosage'+iterValue).value=="Tablet"
						|| document.getElementById('formOfDosage'+iterValue).value=="Not Applicable")){
						
						if(dosages>0){
					
							totQty=dosages*dosageQty*duration*durationUom;
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
						}
				}else{
					//AKT-3 TAB	
					//document.getElementById('totalQuantity'+iterValue).value=1;
					if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" ){
						//$('#totalQuantity'+iterValue).removeClass("validate[required]");
						//$('#totalQuantity'+iterValue).addClass("validate[optional]");
						if(document.getElementById('formOfDosage'+iterValue).value!="Capsule" && document.getElementById('formOfDosage'+iterValue).value!="Tablet" && document.getElementById('formOfDosage'+iterValue).value!="Not Applicable"){
							
							document.getElementById('totalQuantity'+iterValue).value=1;
							document.getElementById('totalQuantity'+iterValue).readOnly=false;
						//	alert("Hissi"+totalQty);
							if(totalQty!=""){
							}else{
								totalQty = 1;
							}
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totalQty);
						
						}
					}else{
						if(dosages>0){
					
							totQty=dosages*dosageQty*duration*durationUom;
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
						}
					}
				}
			}
function getTotQty(j){
				
				var quantity1="";var quantity2="";var quantity3="";var quantity4="";
		          if(document.getElementById('fDosage'+j).value!=null && document.getElementById('fDosage'+j).value!=""){
				     quantity1 =  document.getElementById('fDosage'+j).value;
		          }
		          if(document.getElementById('sDosage'+j).value!=null && document.getElementById('sDosage'+j).value!=""){
				     quantity2 =  document.getElementById('sDosage'+j).value;
		          }	
		          if(document.getElementById('tDosage'+j).value!=null && document.getElementById('tDosage'+j).value!=""){	
				     quantity3 =  document.getElementById('tDosage'+j).value;	
		          }	
		          if(document.getElementById('foDosage'+j).value!=null && document.getElementById('foDosage'+j).value!=""){	
				     quantity4 =  document.getElementById('foDosage'+j).value;	
		          }
		          /*if(document.getElementById('fiDosage'+j).value!=null && document.getElementById('fiDosage'+j).value!=""){	 
				     quantity5 =  document.getElementById('fiDosage'+j).value;
		          }*/	
				
				//quantity1						
				if(quantity1 != "" ) {
				
				if(quantity1 <=99.99){
				var FirstFiled1 = quantity1;	
				document.getElementById('errorMsg'+j).style.display="none";
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('fDosage'+j).value = "";	
				}	
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled1 = "0";
				}else{
				FirstFiled1 = "";
				}
				}				
				
				//quantity2
				if(quantity2 != ""  ) {
				if(quantity2 <=99.99){
				var FirstFiled2 = "-"+quantity2;
				
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('sDosage'+j).value =""
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled2 ="-0";
				}else{
				FirstFiled2 = "";
				}
				}
				//quantity3
				if(quantity3 != "" ) {
				if(quantity3 <=99.99 ){
				var FirstFiled3 = "-"+quantity3;
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('tDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled3 = "-0";
				}else{
				FirstFiled3 = "";
				}
				}
				//quantity4
				if(quantity4 != "") {
				if(quantity4 <=99.99 ){
				var FirstFiled4 = "-"+quantity4;	
				document.getElementById('errorMsg'+j).style.display="none";
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('foDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled4 = "-0";
				}else{
				FirstFiled4 = "";
				}
				}
					
			if(FirstFiled1==undefined){
				FirstFiled1="0";
			}
			if(FirstFiled2==undefined){
				FirstFiled2="-0";
			}
			if(FirstFiled3==undefined){
				FirstFiled3="-0";
			}
			if(FirstFiled4==undefined){
				FirstFiled4="-0";
			}
			var n = FirstFiled1 + FirstFiled2  + FirstFiled3 + FirstFiled4;
			if(n=="undefined"){
				n="";
			}
			document.getElementById('dosagePerid'+j).value=n;
			return false; 
		}
		function addElementsFromSearchGrid(elementId,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp){
								
											//document.getElementById('drugId').value=elementId;
										 				$.ajax({
														type: "GET",
														url: "ajaxAction.do?dispatch=searchDrugs&term="+elementId+"&episodeId=opd",
														dataType:"json",
														 //success:function( event, ui ) {
														success: function(data){
															if(data[0]!="null"){
																
															//alert("--"+data[0].id);	
															//const txt= JSON.stringify(data[0]);
															//const obj = JSON.parse(txt);
															//alert(obj.id);
															document.getElementById('drugsID').value=data[0].id;
																checkDrugForOrder(data[0],monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
													monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
																
															}
														}
													});
									}