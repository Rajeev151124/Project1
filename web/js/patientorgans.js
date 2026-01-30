			function dynCalendar(i) {
				$('#diagCanDate'+i).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			}
			function dynCalendarForPediatric(i) {
				$('#pediatricsize'+i).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			}
			
			function dynCalendarForHrt(i) {
				$('#hrtfromDate'+i).datepicker({
					dateFormat: 'dd/mm/yy',
				});
				$('#hrttoDate'+i).datepicker({
					dateFormat: 'dd/mm/yy',
				});
			} 
			function displayPatient(){
				if(document.getElementById("patientCheck").checked == 1){
					document.getElementById("otherCheck").checked	=	0;
					document.getElementById("reasonCheck").checked	=	0;
					document.getElementById("reasonVal").style		=	"display:none";
					document.getElementById("otherVal").style		=	"display:none";
				}
			}
			function displayOther(){
				if(document.getElementById("otherCheck").checked == 1){
					document.getElementById("patientCheck").checked	=	0;
					document.getElementById("reasonCheck").checked	=	0;
					document.getElementById("reasonVal").style		=	"display:none";
					document.getElementById("otherVal").style		=	"table-row";
				}else{
					document.getElementById("otherVal").style		=	"display:none";
				}
			}
			function displayReason(){
				if(document.getElementById("reasonCheck").checked == 1){
					document.getElementById("patientCheck").checked	=	0;
					document.getElementById("otherCheck").checked	=	0;
					document.getElementById("otherVal").style		=	"display:none";
					document.getElementById("reasonVal").style		=	"table-row";
				}else{
					document.getElementById("reasonVal").style		=	"display:none";
				}
			}
			function hidePrCmpltsTbl(){
				if(document.getElementById("preComp").checked == 1){
					document.getElementById("prCmpltsTbl").style		=	"table-row";
					document.getElementById('add1').style				=	'table-row';
					if(pc==0){
						pc=1;
						document.getElementById("prCmpltsTblLength").value	=	0;	
						addRowToPrCmpltsTable();					
					}
				}else{
					pc=0;
					if(document.getElementById("prCmpltsTblLength").value>0){
						var table	=	document.getElementById("prCmpltsTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("prCmpltsTbl").style		=	"display:none";
					document.getElementById("prCmpltsTblLength").value	=	0;
					document.getElementById('add1').style				=	'display:none';
				}
			}
			function hideDiaCanTbl(){
				if(document.getElementById("diaCheck").checked == true){
					document.getElementById("diagnosisCancerTbl").style			=	"table-row";
					document.getElementById('add2').style						=	'table-row';
					if(dc==0){
						dc=1;
						document.getElementById("diagnosisCancerTblLength").value	=	0;	
						addRowTodiagnosisCancerTbl();					
					}				
				}else{
					dc=0;
					if(document.getElementById("diagnosisCancerTblLength").value>0){
						var table	=	document.getElementById("diagnosisCancerTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("diagnosisCancerTbl").style			=	"display:none";
					document.getElementById("diagnosisCancerTblLength").value	=	0;
					document.getElementById('add2').style						=	'display:none';					
				}
			}
			
			function addRowTodiagnosisCancerTbl() {
				var mlastRow=document.getElementById('diagnosisCancerTbl').rows.length-1;
				var tbl = document.getElementById('diagnosisCancerTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Investigation');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Date');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Impression');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Hospital/Laboratory');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Description');
					cell5.appendChild(textNode);
					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Delete');
					cell6.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('diagnosisCancerTblLength').value=iteration;
				if(mlastRow>=0){
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('textarea');
					el1.type="text";
					el1.id="diagCanInvestigation"+ iteration;
					el1.name="diagCanInvestigation"+ iteration;
					el1.className	=	"input_field_medium validate[required]";
					el1.value="";
					el1.style.width ='178px';
					el1.style.height= '27px';
					el1.style.overflow="auto";
					el1.cols= 20;
					el1.style.overflow="auto";
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'organdiaId' + iteration;
					el1h.id = 'organdiaId' + iteration;
					cell1.appendChild(el1);		
					cell1.appendChild(el1h);					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('input');
					el2h.type="text";
					el2h.id="diagCanDate"+ iteration;
					el2h.name="diagCanDate"+ iteration;
					el2h.value="";
					cell2.appendChild(el2h);
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('textarea');
					el3h.type="text";
					el3h.id="diagCanImpression"+ iteration;
					el3h.name="diagCanImpression"+ iteration;
					el3h.value="";
					el3h.style.width ='178px';
					el3h.style.height= '27px';
					el3h.style.overflow="auto";
					el3h.cols= 20;
					el3h.style.overflow="auto";
					cell3.appendChild(el3h);
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('SELECT');
					el4h.className	=	"input_field_mdropdown validate[optional]";	
					el4h.id="diagCanHosOrLab"+ iteration;
					el4h.name="diagCanHosOrLab"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HOSPITAL"; 
					objOption1.value="HOSPITAL";
					el4h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LABORATORY"; 
					objOption2.value="LABORATORY";
					el4h.options.add(objOption2)
					cell4.appendChild(el4h);
					
					var cell6 = row.insertCell(5);
					var el6h = document.createElement('textarea');
					el6h.type="text";
					el6h.id="diagCanDescription"+ iteration;
					el6h.name="diagCanDescription"+ iteration;
					el6h.value="";
					el6h.style.width ='178px';
					el6h.style.height= '27px';
					el6h.style.overflow="auto";
					el6h.cols= 20;
					el6h.style.overflow="auto";
					cell6.appendChild(el6h);
					var cell5 = row.insertCell(6);
					var el5h = document.createElement('img');
					el5h.id = iteration;
					el5h.name = 'diaCncrDel'+iteration;
					el5h.src="images/delete.png";
					el5h.onclick = function(event){deleteRecordFromDiagCancerTable(event.target.id)};
					cell5.appendChild(el5h);
					dynCalendar(iteration);
				}
			}
			
			function deleteRecordFromDiagCancerTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('diagnosisCancerTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("diagnosisCancerTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('diagCanInvestigation' + i).id			=	'diagCanInvestigation' + j;
											document.getElementById('diagCanInvestigation' + j).name		=	'diagCanInvestigation' + j;
											
											document.getElementById('diagCanDate' + i).id			=	'diagCanDate' + j;
											document.getElementById('diagCanDate' + j).name			=	'diagCanDate' + j;
											
											document.getElementById('diagCanImpression' + i).id			=	'diagCanImpression' + j;
											document.getElementById('diagCanImpression' + j).name			=	'diagCanImpression' + j;		

											document.getElementById('diagCanHosOrLab' + i).id				=	'diagCanHosOrLab' + j;
											document.getElementById('diagCanHosOrLab' + j).name			=	'diagCanHosOrLab' + j;													
											
											document.getElementById('diagCanDescription' + i).id				=	'diagCanDescription' + j;
											document.getElementById('diagCanDescription' + j).name			=	'diagCanDescription' + j;													
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'diaCncrDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromDiagCancerTable(event.target.id)};
										}(i));
									}
									document.getElementById('diagnosisCancerTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('diagnosisCancerTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromDiagCancerTable(event.target.id)};
							}
						}
					});
			}
			function hideTreatCheckTbl(){
				if(document.getElementById("treatCheck").checked == true){
					document.getElementById("treatCheckTbl").style			=	"table-row";
					document.getElementById('add3').style					=	'table-row';
					if(to==0){
						to=1;
						document.getElementById("treatCheckTblLength").value	=	0;	
						addRowToTreatCheckTbl();					
					}					
				}else{					
					to=0;
					if(document.getElementById("treatCheckTblLength").value>0){
						var table	=	document.getElementById("treatCheckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("treatCheckTbl").style			=	"display:none";
					document.getElementById("treatCheckTblLength").value	=	0;
					document.getElementById('add3').style					=	'display:none';
				}
			}
			function addRowToTreatCheckTbl(){
				var mlastRow=document.getElementById('treatCheckTbl').rows.length-1;
				var tbl = document.getElementById('treatCheckTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Type Of Treatment');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Delete');
					cell3.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('treatCheckTblLength').value=iteration;
				if(mlastRow>=0){
				
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);					
					cell0.appendChild(textNode);					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('SELECT');
					el1.type="text";
					el1.id="treatmentType"+ iteration;
					el1.name="treatmentType"+ iteration;
					el1.className	=	"input_field_mdropdown validate[required]";
					
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SURGERY"; 
					objOption1.value="SURGERY";
					el1.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RADIOTHERAPY"; 
					objOption2.value="RADIOTHERAPY";
					el1.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="CHEMOTHERAPY"; 
					objOption3.value="CHEMOTHERAPY";
					el1.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="OTHERS"; 
					objOption4.value="OTHERS";
					el1.options.add(objOption4) 

					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'organTreatId' + iteration;
					el1h.id = 'organTreatId' + iteration;
					cell1.appendChild(el1);	
					cell1.appendChild(el1h);					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('TEXTAREA');
					el2h.id="treatmentDesc"+ iteration;
					el2h.name="treatmentDesc"+ iteration;
					el2h.value="";
					el2h.setAttribute('maxlength', 5000);
					el2h.setAttribute('cols',50);
					el2h.setAttribute('rows', 1);
					cell2.appendChild(el2h);					
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('img');
					el3h.id = iteration;
					el3h.name = 'treatDel'+iteration;
					el3h.src="images/delete.png";
					el3h.onclick = function(event){deleteRecordFromTreatCheckTable(event.target.id)};
					cell3.appendChild(el3h);

					
				}
			}
			function deleteRecordFromTreatCheckTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('treatCheckTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("treatCheckTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('treatmentType' + i).id		=	'treatmentType' + j;
											document.getElementById('treatmentType' + j).name	=	'treatmentType' + j;
											document.getElementById('treatmentDesc' + i).id		=	'treatmentDesc' + j;
											document.getElementById('treatmentDesc' + j).name	=	'treatmentDesc' + j;
											
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'treatDel' + j;
											document.getElementById(j).onclick					=	function(event){deleteRecordFromTreatCheckTable(event.target.id)};
										}(i));
									}
									document.getElementById('treatCheckTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('treatCheckTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromTreatCheckTable(event.target.id)};
							}
						}
					});
			}
			
			
			function hideFamHisCheckTbl(){
				if(document.getElementById("famHisCheck").checked == true){
					document.getElementById("famHisCheckTbl").style			=	"table-row";
					
					document.getElementById("famHisCheckno").checked=false;
					document.getElementById('add4').style					='table-row';
					if(fh==0){
						fh=1;
						document.getElementById("famHisCheckTblLength").value	=	0;	
						addRowTofamHisCheckTbl();					
					}					
				}else{
					fh=0;
					if(document.getElementById("famHisCheckTblLength").value>0){
						var table	=	document.getElementById("famHisCheckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("famHisCheckTbl").style			=	"display:none";
					document.getElementById("famHisCheckTblLength").value	=	0;
					document.getElementById('add4').style					=	'display:none';					
				}
			}
			function hideFamHisCheckTbl1(){
			  if(document.getElementById("famHisCheckno").checked==1){
				document.getElementById("famHisCheck").checked = 0;
				fh=0;
					if(document.getElementById("famHisCheckTblLength").value>0){
						var table	=	document.getElementById("famHisCheckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("famHisCheckTbl").style			=	"display:none";
					document.getElementById("famHisCheckTblLength").value	=	0;
					document.getElementById('add4').style					=	'display:none';
			   }
			}
			function addRowTofamHisCheckTbl(){
				var mlastRow=document.getElementById('famHisCheckTbl').rows.length-1;
				var tbl = document.getElementById('famHisCheckTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Relationship');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Disease');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Cancer Site (If Cancer)');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Age at Onset of Disease');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Duration');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Duration UOM');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Status (Value from 1 to 5)');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Case No.If Registered at BIACH');
					cell8.appendChild(textNode);
					
					var cell9 = row.insertCell(9);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('famHisCheckTblLength').value=iteration;
				if(mlastRow>=0){
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('textarea');
					el1.type="text";
					el1.id="relationship"+ iteration;
					el1.name="relationship"+ iteration;
					el1.className	=	"input_field_medium validate[required]";
					el1.value="";
					el1.style.width ='178px';
					el1.style.height= '27px';
					el1.style.overflow="auto";
					el1.cols= 20;
					el1.style.overflow="auto";
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'organPatHisId' + iteration;
					el1h.id = 'organPatHisId' + iteration;
					cell1.appendChild(el1);	
					cell1.appendChild(el1h);					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('textarea');
					el2.type="text";
					el2.id="famHisDisease"+ iteration;
					el2.name="famHisDisease"+ iteration;
					el2.value="";
					el2.style.width ='178px';
					el2.style.height= '27px';
					el2.style.overflow="auto";
					el2.cols= 20;
					el2.style.overflow="auto";
					cell2.appendChild(el2);
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('textarea');
					el3.type="text";
					el3.id="cancerSite"+ iteration;
					el3.name="cancerSite"+ iteration;
					el3.value="";
					el3.style.width ='178px';
					el3.style.height= '27px';
					el3.style.overflow="auto";
					el3.cols= 20;
					el3.style.overflow="auto";
					cell3.appendChild(el3);
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('input');
					el4.type="text";
					el4.id="famHisAge"+ iteration;
					el4.name="famHisAge"+ iteration;
					el4.value="";
					el4.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					cell4.appendChild(el4);
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="famDuration"+ iteration;
					el5.name="famDuration"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el5.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2"; 
					objOption2.value="2";
					el5.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3"; 
					objOption3.value="3";
					el5.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="4"; 
					objOption4.value="4";
					el5.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="5"; 
					objOption5.value="5";
					el5.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="6"; 
					objOption6.value="6";
					el5.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="7"; 
					objOption7.value="7";
					el5.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="8"; 
					objOption8.value="8";
					el5.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="9"; 
					objOption9.value="9";
					el5.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="10"; 
					objOption10.value="10";
					el5.options.add(objOption10)
					var objOption11 = document.createElement('option') ;  
					objOption11.text="11"; 
					objOption11.value="11";
					el5.options.add(objOption11)
					var objOption12 = document.createElement('option') ;  
					objOption12.text="12"; 
					objOption12.value="12";
					el5.options.add(objOption12)
					var objOption13 = document.createElement('option') ;  
					objOption13.text="13"; 
					objOption13.value="13";
					el5.options.add(objOption13)
					var objOption14 = document.createElement('option') ;  
					objOption14.text="14"; 
					objOption14.value="14";
					el5.options.add(objOption14)
					var objOption15 = document.createElement('option') ;  
					objOption15.text="15"; 
					objOption15.value="15";
					el5.options.add(objOption15)
					
					var objOption16 = document.createElement('option') ;  
					objOption16.text="16"; 
					objOption16.value="16";
					el5.options.add(objOption16)
					var objOption17 = document.createElement('option') ;  
					objOption17.text="17"; 
					objOption17.value="17";
					el5.options.add(objOption17)
					var objOption18 = document.createElement('option') ;  
					objOption18.text="18"; 
					objOption18.value="18";
					el5.options.add(objOption18)
					var objOption19 = document.createElement('option') ;  
					objOption19.text="19"; 
					objOption19.value="19";
					el5.options.add(objOption19)
					var objOption20 = document.createElement('option') ;  
					objOption20.text="20"; 
					objOption20.value="20";
					el5.options.add(objOption20)
					var objOption21 = document.createElement('option') ;  
					objOption21.text="21"; 
					objOption21.value="21";
					el5.options.add(objOption21)
					var objOption22 = document.createElement('option') ;  
					objOption22.text="22"; 
					objOption22.value="22";
					el5.options.add(objOption22)
					var objOption23 = document.createElement('option') ;  
					objOption23.text="23"; 
					objOption23.value="23";
					el5.options.add(objOption23)
					var objOption24 = document.createElement('option') ;  
					objOption24.text="24"; 
					objOption24.value="24";
					el5.options.add(objOption24)
					var objOption25 = document.createElement('option') ;  
					objOption25.text="25"; 
					objOption25.value="25";
					el5.options.add(objOption25)
					var objOption26 = document.createElement('option') ;  
					objOption26.text="26"; 
					objOption26.value="26";
					el5.options.add(objOption26)
					var objOption27 = document.createElement('option') ;  
					objOption27.text="27"; 
					objOption27.value="27";
					el5.options.add(objOption27)
					var objOption28 = document.createElement('option') ;  
					objOption28.text="28"; 
					objOption28.value="28";
					el5.options.add(objOption28)
					var objOption29 = document.createElement('option') ;  
					objOption29.text="29"; 
					objOption29.value="29";
					el5.options.add(objOption29)
					var objOption30 = document.createElement('option') ;  
					objOption30.text="30"; 
					objOption30.value="30";
					el5.options.add(objOption30)
					cell5.appendChild(el5);
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.className	=	"input_field_mdropdown validate[optional]";	
					el6.id="famDuratonUom"+ iteration;
					el6.name="famDuratonUom"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Month/s"; 
					objOption1.value="Month/s";
					el6.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Year/s"; 
					objOption2.value="Year/s";
					el6.options.add(objOption2)
					cell6.appendChild(el6);
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.className	=	"input_field_mdropdown validate[optional]";	
					el7.id="famStatus"+ iteration;
					el7.name="famStatus"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1.ALIVE,DISEASE FREE"; 
					objOption1.value="ALIVE,DISEASE FREE";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2.ALIVE, WITH DISEASE"; 
					objOption2.value="ALIVE, WITH DISEASE";
					el7.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3.DIED OF DISEASE"; 
					objOption3.value="DIED OF DISEASE";
					el7.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="4.DIED OF OTHER CAUSES"; 
					objOption4.value="DIED OF OTHER CAUSES";
					el7.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="5.UNKNOWN"; 
					objOption5.value="UNKNOWN";
					el7.options.add(objOption5)
					cell7.appendChild(el7);
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('input');
					el8.type="text";
					el8.id="caseNo"+ iteration;
					el8.name="caseNo"+ iteration;
					el8.value="";
					cell8.appendChild(el8);
					var cell9 = row.insertCell(9);
					var el9 = document.createElement('img');
					el9.id = iteration;
					el9.name = 'famHisDel'+iteration;
					el9.src="images/delete.png";
					el9.onclick = function(event){deleteRecordFromFamHisTable(event.target.id)};
					cell9.appendChild(el9);
				}
			}
			function deleteRecordFromFamHisTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('famHisCheckTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("famHisCheckTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('relationship' + i).id		=	'relationship' + j;
											document.getElementById('relationship' + j).name	=	'relationship' + j;
											
											document.getElementById('famHisDisease' + i).id		=	'famHisDisease' + j;
											document.getElementById('famHisDisease' + j).name	=	'famHisDisease' + j;
											
											document.getElementById('cancerSite' + i).id		=	'cancerSite' + j;
											document.getElementById('cancerSite' + j).name		=	'cancerSite' + j;		

											document.getElementById('famHisAge' + i).id			=	'famHisAge' + j;
											document.getElementById('famHisAge' + j).name		=	'famHisAge' + j;

											document.getElementById('famDuration' + i).id		=	'famDuration' + j;
											document.getElementById('famDuration' + j).name		=	'famDuration' + j;

											document.getElementById('famDuratonUom' + i).id		=	'famDuratonUom' + j;
											document.getElementById('famDuratonUom' + j).name	=	'famDuratonUom' + j;

											document.getElementById('famStatus' + i).id			=	'famStatus' + j;
											document.getElementById('famStatus' + j).name		=	'famStatus' + j;

											document.getElementById('caseNo' + i).id			=	'caseNo' + j;
											document.getElementById('caseNo' + j).name			=	'caseNo' + j;	
											
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'famHisDel' + j;
											document.getElementById(j).onclick					=	function(event){deleteRecordFromFamHisTable(event.target.id)};
										}(i));
									}
									document.getElementById('famHisCheckTblLength').value					=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('famHisCheckTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromFamHisTable(event.target.id)};
							}
						}
					});
			}
			function hideCoMorCheckTbl(){
				if(document.getElementById("coMorCheck").checked == true){
					document.getElementById("coMorCheckNo").checked	=	0;
					document.getElementById("coMorCheckTbl").style			=	"table-row";
					document.getElementById('add5').style					='table-row';
					if(cc==0){
						cc=1;
						document.getElementById("coMorCheckTblLength").value	=	0;	
						addRowToCoMorCheckTblLength();					
					}				
				}else{
					cc=0;
					if(document.getElementById("coMorCheckTblLength").value>0){
						var table	=	document.getElementById("coMorCheckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("coMorCheckTbl").style			=	"display:none";
					document.getElementById("coMorCheckTblLength").value	=	0;
					document.getElementById('add5').style					=	'display:none';					
				}
			}
			function hideCoMorCheckTbl1(){
				if(document.getElementById("coMorCheckNo").checked==1){
					document.getElementById("coMorCheck").checked	=	0;
					cc=0;
					if(document.getElementById("coMorCheckTblLength").value>0){
						var table	=	document.getElementById("coMorCheckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("coMorCheckTbl").style			=	"display:none";
					document.getElementById("coMorCheckTblLength").value	=	0;
					document.getElementById('add5').style					=	'display:none';					
				}
			}
			function addRowToCoMorCheckTblLength(){
				var mlastRow=document.getElementById('coMorCheckTbl').rows.length-1;
				var tbl = document.getElementById('coMorCheckTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Condition');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Age at Onset of Disease');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Duration');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Duration UOM');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Details of Conditions & Treatment');
					cell5.appendChild(textNode);					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Delete');
					cell6.appendChild(textNode);

					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('coMorCheckTblLength').value=iteration;
				if(mlastRow>=0){
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('SELECT');
					el1.id="comorbidConditionInCon"+ iteration;
					el1.name="comorbidConditionInCon"+ iteration;
					el1.className	=	"input_field_mdropdown validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="DIABETES MELLITUS"; 
					objOption1.value="DIABETES MELLITUS";
					el1.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="HYPERTENSION"; 
					objOption2.value="HYPERTENSION";
					el1.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="CORONARY ARTERY DISEASE"; 
					objOption3.value="CORONARY ARTERY DISEASE";
					el1.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="CHRONIC OBSTRUCTIVE PULMONARY"; 
					objOption4.value="CHRONIC OBSTRUCTIVE PULMONARY";
					el1.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="BRONCHIAL ASTHMA"; 
					objOption5.value="BRONCHIAL ASTHMA";
					el1.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="EPILEPSY"; 
					objOption6.value="EPILEPSY";
					el1.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="HYPOTHYROIDISM"; 
					objOption7.value="HYPOTHYROIDISM";
					el1.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="CEREBROVASCULAR EVENTS"; 
					objOption8.value="CEREBROVASCULAR EVENTS";
					el1.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="TUBERCULOSIS"; 
					objOption9.value="TUBERCULOSIS";
					el1.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="OTHERS"; 
					objOption10.value="OTHERS";
					el1.options.add(objOption10)
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'organPatIllId' + iteration;
					el1h.id = 'organPatIllId' + iteration;
					cell1.appendChild(el1);	
					cell1.appendChild(el1h);					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type="text";
					el2.id="comorbidAgeInCon"+ iteration;
					el2.name="comorbidAgeInCon"+ iteration;
					el2.size=15;
					el2.maxLength=3;
					el2.value="";
					el2.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					cell2.appendChild(el2);
					var cell3 = row.insertCell(3);
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="cormorbidDurationInCon"+ iteration;
					el3.name="cormorbidDurationInCon"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2"; 
					objOption2.value="2";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3"; 
					objOption3.value="3";
					el3.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="4"; 
					objOption4.value="4";
					el3.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="5"; 
					objOption5.value="5";
					el3.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="6"; 
					objOption6.value="6";
					el3.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="7"; 
					objOption7.value="7";
					el3.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="8"; 
					objOption8.value="8";
					el3.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="9"; 
					objOption9.value="9";
					el3.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="10"; 
					objOption10.value="10";
					el3.options.add(objOption10)
					var objOption11 = document.createElement('option') ;  
					objOption11.text="11"; 
					objOption11.value="11";
					el3.options.add(objOption11)
					var objOption12 = document.createElement('option') ;  
					objOption12.text="12"; 
					objOption12.value="12";
					el3.options.add(objOption12)
					var objOption13 = document.createElement('option') ;  
					objOption13.text="13"; 
					objOption13.value="13";
					el3.options.add(objOption13)
					var objOption14 = document.createElement('option') ;  
					objOption14.text="14"; 
					objOption14.value="14";
					el3.options.add(objOption14)
					var objOption15 = document.createElement('option') ;  
					objOption15.text="15"; 
					objOption15.value="15";
					el3.options.add(objOption15)
					
					var objOption16 = document.createElement('option') ;  
					objOption16.text="16"; 
					objOption16.value="16";
					el3.options.add(objOption16)
					var objOption17 = document.createElement('option') ;  
					objOption17.text="17"; 
					objOption17.value="17";
					el3.options.add(objOption17)
					var objOption18 = document.createElement('option') ;  
					objOption18.text="18"; 
					objOption18.value="18";
					el3.options.add(objOption18)
					var objOption19 = document.createElement('option') ;  
					objOption19.text="19"; 
					objOption19.value="19";
					el3.options.add(objOption19)
					var objOption20 = document.createElement('option') ;  
					objOption20.text="20"; 
					objOption20.value="20";
					el3.options.add(objOption20)
					var objOption21 = document.createElement('option') ;  
					objOption21.text="21"; 
					objOption21.value="21";
					el3.options.add(objOption21)
					var objOption22 = document.createElement('option') ;  
					objOption22.text="22"; 
					objOption22.value="22";
					el3.options.add(objOption22)
					var objOption23 = document.createElement('option') ;  
					objOption23.text="23"; 
					objOption23.value="23";
					el3.options.add(objOption23)
					var objOption24 = document.createElement('option') ;  
					objOption24.text="24"; 
					objOption24.value="24";
					el3.options.add(objOption24)
					var objOption25 = document.createElement('option') ;  
					objOption25.text="25"; 
					objOption25.value="25";
					el3.options.add(objOption25)
					var objOption26 = document.createElement('option') ;  
					objOption26.text="26"; 
					objOption26.value="26";
					el3.options.add(objOption26)
					var objOption27 = document.createElement('option') ;  
					objOption27.text="27"; 
					objOption27.value="27";
					el3.options.add(objOption27)
					var objOption28 = document.createElement('option') ;  
					objOption28.text="28"; 
					objOption28.value="28";
					el3.options.add(objOption28)
					var objOption29 = document.createElement('option') ;  
					objOption29.text="29"; 
					objOption29.value="29";
					el3.options.add(objOption29)
					var objOption30 = document.createElement('option') ;  
					objOption30.text="30"; 
					objOption30.value="30";
					el3.options.add(objOption30)
					cell3.appendChild(el3);
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.className	=	"input_field_mdropdown validate[optional]";	
					el4.id="cormorbidDurationUomInCon"+ iteration;
					el4.name="cormorbidDurationUomInCon"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Days"; 
					objOption1.value="days";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Weeks"; 
					objOption2.value="weeks";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="Months"; 
					objOption3.value="months";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="Years"; 
					objOption4.value="years";
					el4.options.add(objOption4)
					cell4.appendChild(el4);
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('textarea');
					el5.type="text";
					el5.className	=	"input_field_large validate[optional]";	
					el5.id="cormorbidDetailsInCon"+ iteration;
					el5.name="cormorbidDetailsInCon"+ iteration;
					el5.value="";
					el5.style.width ='178px';
					el5.style.height= '27px';
					el5.style.overflow="auto";
					el5.cols= 20;
					el5.style.overflow="auto";
					cell5.appendChild(el5);	
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('img');
					el6.id = iteration;
					el6.name = 'delInCon'+iteration;
					el6.src="images/delete.png";
					el6.onclick = function(event){deleteRecordFromComrbidTable(event.target.id)};
					cell6.appendChild(el6);
				}
			}
			function deleteRecordFromComrbidTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('coMorCheckTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("coMorCheckTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('comorbidConditionInCon' + i).id		=	'comorbidConditionInCon' + j;
											document.getElementById('comorbidConditionInCon' + j).name		=	'comorbidConditionInCon' + j;
											
											document.getElementById('comorbidAgeInCon' + i).id				=	'comorbidAgeInCon' + j;
											document.getElementById('comorbidAgeInCon' + j).name			=	'comorbidAgeInCon' + j;
											
											document.getElementById('cormorbidDurationInCon' + i).id			=	'cormorbidDurationInCon' + j;
											document.getElementById('cormorbidDurationInCon' + j).name		=	'cormorbidDurationInCon' + j;		

											document.getElementById('cormorbidDurationUomInCon' + i).id		=	'cormorbidDurationUomInCon' + j;
											document.getElementById('cormorbidDurationUomInCon' + j).name	=	'cormorbidDurationUomInCon' + j;	
												
											document.getElementById('cormorbidDetailsInCon' + i).id			=	'cormorbidDetailsInCon' + j;
											document.getElementById('cormorbidDetailsInCon' + j).name		=	'cormorbidDetailsInCon' + j;	
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'delInCon' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromComrbidTable(event.target.id)};
										}(i));
									}
									document.getElementById('coMorCheckTblLength').value			=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('coMorCheckTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromComrbidTable(event.target.id)};
							}
						}
					});
			}
			function hidehisOfDrugAlrgTbl(){
				if(document.getElementById("hisOfDrugAlrgYes").checked == true){
					document.getElementById("hisOfDrugAlrgNo").checked	=	0;
					document.getElementById('hisOfDrugAlrgRemarks').style	='table-row';
				}else{
					document.getElementById("hisOfDrugAlrgRemarks").style	=	"display:none";			
				}
			}
			function hidehisOfDrugAlrgTbl1(){
				if(document.getElementById("hisOfDrugAlrgNo").checked == true){
					document.getElementById("hisOfDrugAlrgYes").checked	=	0;
					document.getElementById("hisOfDrugAlrgRemarks").style	=	"display:none";			
				}
			}
			function showAdditionalOption(id){
				for(var i=1001;i<=1017;i++){
					if(i==id){
						if(i==1015 || i==1016){
							document.getElementById('sh'+id).style="table";
							addRowFromOthers();
						}else{
							document.getElementById('sh'+id).style="table";
						}
					}else{
						document.getElementById('sh'+i).style="display:none";
					}
				}
			}
			function hidelhCheckTbl(){
				if(document.getElementById("lhCheck").checked == true){
					document.getElementById("lhCheckNo").checked	=	0;
					document.getElementById('lhRow').style	='table-row';
				}else{
					document.getElementById("lhRow").style	=	"display:none";			
				}
			}
			function hidelhCheckTbl1(){
				if(document.getElementById("lhCheckNo").checked == true){
					document.getElementById("lhCheck").checked	=	0;
					document.getElementById("lhRow").style	=	"display:none";			
				}
			}
			function addRowToLifeStyleDisplayTblLength(){
				var mlastRow=document.getElementById('lifeStyleDisplayTbl').rows.length-1;
				var tbl = document.getElementById('lifeStyleDisplayTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell1.appendChild(textNode);

					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('lifeStyleDisplayTblLength').value=iteration;
				if(mlastRow>=0){
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('input');
					el1.type="text";
					el1.id="lifeStyleDesc"+ iteration;
					el1.name="lifeStyleDesc"+ iteration;
					el1.value="";
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'id' + iteration;
					el1h.id = 'id' + iteration;
					cell1.appendChild(el1);	
					cell1.appendChild(el1h);	
				}
			}
			function hideMochCheckCheckTbl(){
				if(document.getElementById("mochCheck").checked == true){
					document.getElementById('menstrualH').style		=	"table-row";
					document.getElementById('tblMenstrual').style	=	"table-row";
					document.getElementById('obstreticHry').style	=	"table-row";
					document.getElementById('tblObstretic').style	=	"table-row";
				}else{
					document.getElementById("menstrualH").style		=	"display:none";
					document.getElementById('tblMenstrual').style	=	"display:none";
					document.getElementById("obstreticHry").style	=	"display:none";
					document.getElementById('tblObstretic').style	=	"display:none";					
				}
			}
			function calculateEDD(date,edd){
				var lmp = new Date();
				var dateArr = date.split("/");
				lmp.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
				var tedd = new Date();
				tedd.setFullYear(lmp.getFullYear(),lmp.getMonth()+9,lmp.getDate()+7);
				var month = tedd.getMonth()+1;
				var eddvalue = tedd.getDate()+"/"+month+"/"+tedd.getFullYear();
				document.getElementById(edd).value = eddvalue;
				return true;
			}
			function disableDaysCycle(value,field){
				if(value!=""){
					if(value=="Irregular"){
						document.getElementById(field).disabled = true;
					}
					if(value=="Regular"){
						document.getElementById(field).disabled = false;
					}
				}
			}
			
			function hideGenExaCheckTbl(){
				if(document.getElementById("genExaCheck").checked == true){
					document.getElementById('genExaRow').style		=	"table-row";
				}else{
					document.getElementById("genExaRow").style		=	"display:none";					
				}
			}
			function calculatePounds1(val,field){
				var pounds = Math.round(val*2.2);
				document.getElementById(field).value=pounds;
				var cms = 0;   
				var age = 0;
				cms = document.getElementById('height').value;
				var bmi = 0;
				if(cms!="" && cms!=0 && val !=0){
					bmi = val/((cms/100)*(cms/100));
				}
				document.getElementById('bmi').value = bmi.toFixed(2);
			}
			function calculateWeightinKgs1(value,field){
				var kgs = Math.round(value/2.2);
				document.getElementById(field).value=kgs;
				var pounds =  value;
				var cms = 0;
				var age = 0;
				cms = document.getElementById('height').value;
				var bmi = 0;
				if(cms!=0 && kgs !=0){
					bmi = kgs/((cms/100)*(cms/100));
				}
				document.getElementById('bmi').value = bmi.toFixed(2);
			}

			function calculateCmsFromFeets1(feet,inch,centimeters) {
				var cms = document.getElementById(centimeters).value;
				var f = document.getElementById(feet).value;
				document.getElementById(centimeters).value =0;
				document.getElementById(centimeters).value =Math.round(((document.getElementById(inch).value)*2.54)+(f*30.48));
				cms = document.getElementById(centimeters).value;
				var wt = 0;
				wt = document.getElementById('weightPounds').value;
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi').value = bmi.toFixed(2);
			}

			function calculateCmsFromInches1(feet,inch,centimeters){
				var inches = document.getElementById(inch).value;
				var cms = 0;
				if(inches!=""){
					if(parseInt(inches)<=11){
						cms = document.getElementById(centimeters).value;
						document.getElementById(centimeters).value =0;
						document.getElementById(centimeters).value =Math.round(((document.getElementById(feet).value)*30.48)+(inches*2.54)); 
					}else{
						alert("please enter Inches lessthan or equals to 11");
						document.getElementById(inch).focus();
					}
				}
				cms = document.getElementById(centimeters).value;
				var wt = 0;   
				wt = document.getElementById('weightPounds').value;
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi').value = bmi.toFixed(2);
			}
		 
			function calculateFeetInchesFromCms1(centimeters,feet,inches){
				var cms = centimeters;
				var value =parseInt(cms/30.48);
				var num = Math.round(cms%30.48);
				num = Math.round(num/2.54);
				if(num==12){
					num = 0;
					value = value + 1;
				}
				document.getElementById(feet).value = value;
				document.getElementById(inches).value = num;
				var wt = 0;   
				wt = document.getElementById('weightPounds').value;
				var bmi = 0;
				if(cms!=0 && wt !=0){
					bmi = (wt/2.2)/((cms/100)*(cms/100));
				}
				document.getElementById('bmi').value = bmi.toFixed(2);
			}
			function celtofarenhiet(){
				var xx	=	document.getElementById("temperatureC").value*1.8+32;
				document.getElementById("temperatureF").value=xx;
			}
			function farenhiettocell(){
				var x=(document.getElementById("temperatureF").value-32)*5/9;
				document.getElementById("temperatureC").value=x;
			}
			function hideOrganHeadNeckTbl(){
				if(document.getElementById("organHeadNeck").checked == 1){
					document.getElementById("headNeckglobaltbl").style		=	"table-row";
				}else{
					document.getElementById("headNeckglobaltbl").style		=	"display:none";
				}
			}
			function hideHeadNeckTbl(){
				if(document.getElementById("headNeckAbsent").checked = 0);
				if(document.getElementById("headNeckNormal").checked = 0);
				if(document.getElementById("headNeck").checked == 1){
					document.getElementById("headNeckTbl").style		=	"table-row";
					document.getElementById('addH').style				=	'table-row';
					if(hn==0){
						hn=1;
						document.getElementById("headNeckTblLength").value	=	0;	
						addRowToHeadNeckTable();					
					}
				}else{
					hn=0;
					if(document.getElementById("headNeckTblLength").value>0){
						var table	=	document.getElementById("headNeckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("headNeckTbl").style		=	"display:none";
					document.getElementById("headNeckTblLength").value	=	0;
					document.getElementById('addH').style				=	'display:none';
				}
			}
			function checkheadneck(){
				if(document.getElementById("headNeckAbsent").checked==1){
					document.getElementById("headNeck").checked = 0;
					document.getElementById("headNeckNormal").checked=0;
					hn=0;
					if(document.getElementById("headNeckTblLength").value>0){
						var table	=	document.getElementById("headNeckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("headNeckTbl").style		=	"display:none";
					document.getElementById("headNeckTblLength").value	=	0;
					document.getElementById('addH').style				=	'display:none';
			    }									
			}
			function checkheadneck1(){
				if(document.getElementById("headNeckNormal").checked==1){
					document.getElementById("headNeck").checked = 0;
					document.getElementById("headNeckAbsent").checked=0;
					hn=0;
					if(document.getElementById("headNeckTblLength").value>0){
						var table	=	document.getElementById("headNeckTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("headNeckTbl").style		=	"display:none";
					document.getElementById("headNeckTblLength").value	=	0;
					document.getElementById('addH').style				=	'display:none';
			    }									
			}
			
			function hideRegLymphodalTbl(){
				document.getElementById("regLymphodalAbsent").checked = 0;
				document.getElementById("regLymphodalNormal").checked = 0;
				if(document.getElementById("regLymphodal").checked == 1){
					document.getElementById("regLymphodalTbl").style		=	"table-row";
					document.getElementById('addRL').style				=	'table-row';
					if(rl==0){
						rl=1;
						document.getElementById("regLymphodalTblLength").value	=	0;	
						addRowToRegLymphodalTable();					
					}
				}else{
					rl=0;
					if(document.getElementById("regLymphodalTblLength").value>0){
						var table	=	document.getElementById("regLymphodalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("regLymphodalTbl").style		=	"display:none";
					document.getElementById("regLymphodalTblLength").value	=	0;
					document.getElementById('addRL').style				=	'display:none';
				}
			}
			function checkregLymphodal(){
				if(document.getElementById("regLymphodalAbsent").checked==1){
					document.getElementById("regLymphodal").checked = 0;
					document.getElementById("regLymphodalNormal").checked = 0;
					rl=0;
					if(document.getElementById("regLymphodalTblLength").value>0){
						var table	=	document.getElementById("regLymphodalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("regLymphodalTbl").style		=	"display:none";
					document.getElementById("regLymphodalTblLength").value	=	0;
					document.getElementById('addRL').style				=	'display:none';
			    }
			}
			function checkregLymphodalForNormal(){
				if(document.getElementById("regLymphodalNormal").checked==1){
					document.getElementById("regLymphodal").checked = 0;
					document.getElementById("regLymphodalAbsent").checked = 0;
					rl=0;
					if(document.getElementById("regLymphodalTblLength").value>0){
						var table	=	document.getElementById("regLymphodalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("regLymphodalTbl").style		=	"display:none";
					document.getElementById("regLymphodalTblLength").value	=	0;
					document.getElementById('addRL').style				=	'display:none';
			    }
			}
			function addRowToRegLymphodalTable() {
				var mlastRow=document.getElementById('regLymphodalTbl').rows.length-1;
				var tbl = document.getElementById('regLymphodalTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Node group');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('No.Of Nodes');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Size of Node (In cm)');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Mobility');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Consistency');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Nodal level');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Skin');
					cell8.appendChild(textNode);
					
					
					var cell9 = row.insertCell(9);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('regLymphodalTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('SELECT');
					el1h.id="regLymNodegroup"+ iteration;
					el1h.name="regLymNodegroup"+ iteration;
					el1h.className	=	"input_field_mdropdown validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="CERVICAL"; 
					objOption1.value="CERVICAL";
					el1h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="SUPRACLAVICULAR"; 
					objOption2.value="SUPRACLAVICULAR";
					el1h.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFRACLAVICULAR"; 
					objOption3.value="INFRACLAVICULAR";
					el1h.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="AXILLA"; 
					objOption4.value="AXILLA";
					el1h.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="INGUINAL"; 
					objOption5.value="INGUINAL";
					el1h.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="POPLITEAL"; 
					objOption6.value="POPLITEAL";
					el1h.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="EPITROCHLEAR"; 
					objOption7.value="EPITROCHLEAR";
					el1h.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="OCCIPITAL"; 
					objOption8.value="OCCIPITAL";
					el1h.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="PREAURICULAR"; 
					objOption9.value="PREAURICULAR";
					el1h.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="OTHERS"; 
					objOption10.value="OTHERS";
					el1h.options.add(objOption10)
					cell1.appendChild(el1h);	

					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organRegiLymphodalExamId' + iteration;
					el2h.id = 'organRegiLymphodalExamId' + iteration;
					cell1.appendChild(el2h);
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.type="text";
					el2.id="regLymLaterality"+ iteration;
					el2.name="regLymLaterality"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="RIGHT"; 
					objOption1.value="RIGHT";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LEFT"; 
					objOption2.value="LEFT";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="BOTH"; 
					objOption3.value="BOTH";
					el2.options.add(objOption3)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.type="text";
					el3.id="regLympNoofnodes"+ iteration;
					el3.name="regLympNoofnodes"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2"; 
					objOption2.value="2";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3"; 
					objOption3.value="3";
					el3.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="MULTIPLE"; 
					objOption4.value="MULTIPLE";
					el3.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="MATTED"; 
					objOption5.value="MATTED";
					el3.options.add(objOption5)
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="regLymSizeoflargestnode"+ iteration;
					el4.name="regLymSizeoflargestnode"+ iteration;
					var objOption1 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2"; 
					objOption2.value="2";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="3"; 
					objOption3.value="3";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="3-6"; 
					objOption4.value="3-6";
					el4.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text=">6"; 
					objOption5.value="6";
					el4.options.add(objOption5)
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="regLympMobility"+ iteration;
					el5.name="regLympMobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FIXED"; 
					objOption1.value="FIXED";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="MOBILE"; 
					objOption3.value="MOBILE";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.type="text";
					el6.id="regLymConsistency"+ iteration;
					el6.name="regLymConsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HARD"; 
					objOption1.value="HARD";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el6.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SOFT"; 
					objOption3.value="SOFT";
					el6.options.add(objOption3) 
					cell6.appendChild(el6);
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.type="text";
					el7.id="regLympNodallevel"+ iteration;
					el7.name="regLympNodallevel"+ iteration;
					el7.multiple="multiple";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="I"; 
					objOption1.value="1";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Ia"; 
					objOption2.value="Ia";
					el7.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="Ib"; 
					objOption3.value="Ib";
					el7.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="II"; 
					objOption4.value="II";
					el7.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="III"; 
					objOption5.value="III";
					el7.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="IV"; 
					objOption6.value="IV";
					el7.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="V"; 
					objOption7.value="V";
					el7.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="VI"; 
					objOption8.value="VI";
					el7.options.add(objOption8)
					cell7.appendChild(el7);
					
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('SELECT');
					el8.type="text";
					el8.id="regLymSkin"+ iteration;
					el8.name="regLymSkin"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el8.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="NORMAL"; 
					objOption1.value="NORMAL";
					el8.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="INDURATED"; 
					objOption2.value="INDURATED";
					el8.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="ULCERATED"; 
					objOption3.value="ULCERATED";
					el8.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="BIOPSY SCAR"; 
					objOption4.value="BIOPSY SCAR";
					el8.options.add(objOption4)
					cell8.appendChild(el8);
					
					var cell11 = row.insertCell(9);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'regLymphoDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromRegLymphoTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromRegLymphoTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('regLymphodalTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("regLymphodalTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('regLymNodegroup' + i).id				=	'regLymNodegroup' + j;
											document.getElementById('regLymNodegroup' + j).name			=	'regLymNodegroup' + j;
											document.getElementById('regLymLaterality' + i).id		=	'regLymLaterality' + j;
											document.getElementById('regLymLaterality' + j).name	=	'regLymLaterality' + j;
											
											document.getElementById('regLympNoofnodes' + i).id	=	'regLympNoofnodes' + j;
											document.getElementById('regLympNoofnodes' + j).name=	'regLympNoofnodes' + j;											
											
											document.getElementById('regLymSizeoflargestnode' + i).id	=	'regLymSizeoflargestnode' + j;
											document.getElementById('regLymSizeoflargestnode' + j).name=	'regLymSizeoflargestnode' + j;		
											
											document.getElementById('regLympMobility' + i).id	=	'regLympMobility' + j;
											document.getElementById('regLympMobility' + j).name=	'regLympMobility' + j;		
											
											document.getElementById('regLymConsistency' + i).id	=	'regLymConsistency' + j;
											document.getElementById('regLymConsistency' + j).name=	'regLymConsistency' + j;		
											
											document.getElementById('regLympNodallevel' + i).id	=	'regLympNodallevel' + j;
											document.getElementById('regLympNodallevel' + j).name=	'regLympNodallevel' + j;		
											
											document.getElementById('regLymSkin' + i).id	=	'regLymSkin' + j;
											document.getElementById('regLymSkin' + j).name=	'regLymSkin' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'regLymphoDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromRegLymphoTable(event.target.id)};
										}(i));
									}
									document.getElementById('regLymphodalTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('regLymphodalTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromRegLymphoTable(event.target.id)};
							}
						}
					});
			}
			
			function hideSystemicExaTbl(){
				document.getElementById("systemicExaAbsent").checked = 0;
				if(document.getElementById("systemicExa").checked == 1){
					document.getElementById("systemicExaTable").style		=	"table-row";
					document.getElementById('addM').style				=	'table-row';
					if(ms==0){
						ms=1;
						document.getElementById("systemicExaTblLength").value	=	0;	
						addRowToSystemicExaTable();					
					}
				}else{
					ms=0;
					if(document.getElementById("systemicExaTblLength").value>0){
						var table	=	document.getElementById("systemicExaTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("systemicExaTable").style		=	"display:none";
					document.getElementById("systemicExaTblLength").value	=	0;
					document.getElementById('addM').style				=	'display:none';
				}
			}
			/*Dharani Start*/
			function checkSystemicExa(){
				if(document.getElementById("systemicExaAbsent").checked==1){
					document.getElementById("systemicExa").checked = 0;
					ms=0;
					if(document.getElementById("systemicExaTblLength").value>0){
						var table	=	document.getElementById("systemicExaTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("systemicExaTable").style		=	"display:none";
					document.getElementById("systemicExaTblLength").value	=	0;
					document.getElementById('addM').style				=	'display:none';
			    }
			}
		
			
			function addRowToSystemicExaTable() {
				var mlastRow=document.getElementById('systemicExaTbl').rows.length-1;
				var tbl = document.getElementById('systemicExaTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Cardio Vascular System');
					cell1.appendChild(textNode);					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Respiratory System');
					cell2.appendChild(textNode);
					
					var cell2 = row.insertCell(3);
					var textNode = document.createTextNode('Central Nervous System');
					cell2.appendChild(textNode);
					
					var cell2 = row.insertCell(4);
					var textNode = document.createTextNode('Abdominal Examination');
					cell2.appendChild(textNode);
					
					var cell2 = row.insertCell(5);
					var textNode = document.createTextNode('Delete');
					cell2.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('systemicExaTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="textarea";
					el1h.id="cardioVascularSystem"+ iteration;
					el1h.name="cardioVascularSystem"+ iteration;
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el12h = document.createElement('input');
					el12h.type = 'hidden';
					el12h.name = 'systemicId' + iteration;
					el12h.id = 'systemicId' + iteration;
					cell1.appendChild(el12h);
					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('textarea');
					el2h.type="textarea";
					el2h.id="respiratorySystem"+ iteration;
					el2h.name="respiratorySystem"+ iteration;
					el2h.value="";
					el2h.style.width ='178px';
					el2h.style.height= '27px';
					el2h.style.overflow="auto";
					el2h.cols= 20;
					el2h.style.overflow="auto";
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('textarea');
					el3h.type="textarea";
					el3h.id="centralNervousSystem"+ iteration;
					el3h.name="centralNervousSystem"+ iteration;
					el3h.value="";
					el3h.style.width ='178px';
					el3h.style.height= '27px';
					el3h.style.overflow="auto";
					el3h.cols= 20;
					el3h.style.overflow="auto";
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('textarea');
					el4h.type="textarea";
					el4h.id="abdominalExamination"+ iteration;
					el4h.name="abdominalExamination"+ iteration;
					el4h.value="";
					el4h.style.width ='178px';
					el4h.style.height= '27px';
					el4h.style.overflow="auto";
					el4h.cols= 20;
					el4h.style.overflow="auto";
					cell4.appendChild(el4h);
					
					
					var cell5 = row.insertCell(5);
					var el5h = document.createElement('img');
					el5h.id = iteration;
					el5h.name = 'systemicExaDel'+iteration;
					el5h.src="images/delete.png";
					el5h.onclick = function(event){deleteRecordFromSystemicExaTable(event.target.id)};
					cell5.appendChild(el5h);
				}
			}
			function deleteRecordFromSystemicExaTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('systemicExaTable');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("systemicExaTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('cardioVascularSystem' + i).id		=	'cardioVascularSystem' + j;
											document.getElementById('cardioVascularSystem' + j).name	=	'cardioVascularSystem' + j;
											
											document.getElementById('systemicId' + i).id				=	'systemicId' + j;
											document.getElementById('systemicId' + j).name				=	'systemicId' + j;
											
											document.getElementById('respiratorySystem' + i).id			=	'respiratorySystem' + j;
											document.getElementById('respiratorySystem' + j).name		=	'respiratorySystem' + j;
											
											document.getElementById('centralNervousSystem' + i).id		=	'centralNervousSystem' + j;
											document.getElementById('centralNervousSystem' + j).name	=	'centralNervousSystem' + j;
											
											document.getElementById('abdominalExamination' + i).id		=	'abdominalExamination' + j;
											document.getElementById('abdominalExamination' + j).name	=	'abdominalExamination' + j;
											
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'systemicExaDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromSystemicExaTable(event.target.id)};
										}(i));
									}
									document.getElementById('systemicExaTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('systemicExaTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromSystemicExaTable(event.target.id)};
							}
						}
					});
			}
			
			function hideDifferentialDiagnosisTbl(){
				if(document.getElementById("differentialDiagnosis").checked == 1){
					document.getElementById("differentialDiagnosisTbl").style		=	"table-row";
					document.getElementById('addDD').style				=	'table-row';
					if(dd==0){
						dd=1;
						document.getElementById("differentialDiagnosisTblLength").value	=	0;	
						addRowToDifferentialDiagnosisTable();					
					}
				}else{
					dd=0;
					if(document.getElementById("differentialDiagnosisTblLength").value>0){
						var table	=	document.getElementById("differentialDiagnosisTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("differentialDiagnosisTbl").style		=	"display:none";
					document.getElementById("differentialDiagnosisTblLength").value	=	0;
					document.getElementById('addDD').style				=	'display:none';
				}
			}
			function addRowToDifferentialDiagnosisTable() {
				var mlastRow=document.getElementById('differentialDiagnosisTbl').rows.length-1;
				var tbl = document.getElementById('differentialDiagnosisTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Diagnosis');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Delete');
					cell3.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('differentialDiagnosisTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="diffdiagnosis"+ iteration;
					el1h.name="diffdiagnosis"+ iteration;
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'differntialid' + iteration;
					el2h.id = 'differntialid' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('textarea');
					el2h.type="text";
					el2h.id="difflaterality"+ iteration;
					el2h.name="difflaterality"+ iteration;
					el2h.value="";
					el2h.style.width ='178px';
					el2h.style.height= '27px';
					el2h.style.overflow="auto";
					el2h.cols= 20;
					el2h.style.overflow="auto";
					cell2.appendChild(el2h);			
					
					
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('img');
					el3h.id = iteration;
					el3h.name = 'diffDiagnosisDel'+iteration;
					el3h.src="images/delete.png";
					el3h.onclick = function(event){deleteRecordFromDifferentialDiagnosisTable(event.target.id)};
					cell3.appendChild(el3h);
				}
			}
			function deleteRecordFromDifferentialDiagnosisTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('differentialDiagnosisTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("differentialDiagnosisTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('diffdiagnosis' + i).id				=	'diffdiagnosis' + j;
											document.getElementById('diffdiagnosis' + j).name			=	'diffdiagnosis' + j;
											
											document.getElementById('difflaterality' + i).id				=	'difflaterality' + j;
											document.getElementById('difflaterality' + j).name			=	'difflaterality' + j;
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'diffDiagnosisDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromDifferentialDiagnosisTable(event.target.id)};
										}(i));
									}
									document.getElementById('differentialDiagnosisTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('differentialDiagnosisTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromDifferentialDiagnosisTable(event.target.id)};
							}
						}
					});
			}
			
			function hideThoracicTbl(){
				document.getElementById("thoracicAbsent").checked = 0;
                document.getElementById("thoracicNormal").checked = 0;
				if(document.getElementById("thoracic").checked == 1){
					document.getElementById("thoracicTbl").style		=	"table-row";
					document.getElementById('addT').style				=	'table-row';
					if(te==0){
						te=1;
						document.getElementById("thoracicTblLength").value	=	0;	
						addRowToThoracicTable();					
					}
				}else{
					te=0;
					if(document.getElementById("thoracicTblLength").value>0){
						var table	=	document.getElementById("thoracicTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("thoracicTbl").style		=	"display:none";
					document.getElementById("thoracicTblLength").value	=	0;
					document.getElementById('addT').style				=	'display:none';
				}
			}
		
			function checkthoracic(){
				if(document.getElementById("thoracicAbsent").checked==1){
					document.getElementById("thoracic").checked = 0;
					document.getElementById("thoracicNormal").checked=0;
					te=0;
					if(document.getElementById("thoracicTblLength").value>0){
						var table	=	document.getElementById("thoracicTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("thoracicTbl").style		=	"display:none";
					document.getElementById("thoracicTblLength").value	=	0;
					document.getElementById('addT').style				=	'display:none';
			    }									
			}
			function checkthoracic1(){
				if(document.getElementById("thoracicNormal").checked==1){
					document.getElementById("thoracic").checked = 0;
					document.getElementById("thoracicAbsent").checked=0;
					te=0;
					if(document.getElementById("thoracicTblLength").value>0){
						var table	=	document.getElementById("thoracicTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("thoracicTbl").style		=	"display:none";
					document.getElementById("thoracicTblLength").value	=	0;
					document.getElementById('addT').style				=	'display:none';
			    }									
			}
	
			function addRowToThoracicTable() {
				var mlastRow=document.getElementById('thoracicTbl').rows.length-1;
				var tbl = document.getElementById('thoracicTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Site');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Size (In cm)');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Lesion');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Consistency');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Extent Of Lesion');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('SVCO');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Pleural Effusion');
					cell8.appendChild(textNode);
					
					var cell9 = row.insertCell(9);
					var textNode = document.createTextNode('Pericardial Effusion');
					cell9.appendChild(textNode);
					
					var cell10 = row.insertCell(10);
					var textNode = document.createTextNode('Other Sites');
					cell10.appendChild(textNode);
					
					var cell11 = row.insertCell(11);
					var textNode = document.createTextNode('Delete');
					cell11.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('thoracicTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="thoracicsite"+ iteration;
					el1h.name="thoracicsite"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organThoracicId' + iteration;
					el2h.id = 'organThoracicId' + iteration;
					cell1.appendChild(el2h);
					
					
					
				    var cell2 = row.insertCell(2);
				 	var el2 = document.createElement('input');
					var el2 = document.createElement('SELECT');
					el2.type="text";
					el2.id="thoraciclaterality"+ iteration;
					el2.name="thoraciclaterality"+ iteration;
					el2.value="";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="RIGHT"; 
					objOption1.value="RIGHT";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LEFT"; 
					objOption2.value="LEFT";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="BOTH"; 
					objOption3.value="BOTH";
					el2.options.add(objOption3)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('input');
					el3.type="text";
					el3.id="thoracicsize"+ iteration;
					el3.name="thoracicsize"+ iteration;
					el3.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSpCross]]');
					el3.value="";
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('textarea');
					el4.type="text";
					el4.id="thoracictypeofgrowth"+ iteration;
					el4.name="thoracictypeofgrowth"+ iteration;
					el4.value="";
					el4.style.width ='178px';
					el4.style.height= '27px';
					el4.style.overflow="auto";
					el4.cols= 20;
					el4.style.overflow="auto";
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.type="text";
					el5.id="thoracicconsistency"+ iteration;
					el5.name="thoracicconsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HARD"; 
					objOption1.value="HARD";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SOFT"; 
					objOption3.value="SOFT";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);	
					
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('textarea');
					el6.type="text";
					el6.id="thoracicextentofgrowth"+ iteration;
					el6.name="thoracicextentofgrowth"+ iteration;
					el6.value="";
					el6.style.width ='178px';
					el6.style.height= '27px';
					el6.style.overflow="auto";
					el6.cols= 20;
					el6.style.overflow="auto";
					cell6.appendChild(el6);
					
					
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.id="thoracicsvco"+ iteration;
					el7.name="thoracicsvco"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ABSENT"; 
					objOption1.value="ABSENT";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PRESENT"; 
					objOption2.value="PRESENT";
					el7.options.add(objOption2) 
					cell7.appendChild(el7);	
					
					
					
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('SELECT');
					el8.id="thoracicplural"+ iteration;
					el8.name="thoracicplural"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el8.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ABSENT"; 
					objOption1.value="ABSENT";
					el8.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PRESENT"; 
					objOption2.value="PRESENT";
					el8.options.add(objOption2) 
					cell8.appendChild(el8);
					
					
					var cell9 = row.insertCell(9);
					var el9 = document.createElement('SELECT');
					el9.id="thoracicpericardial"+ iteration;
					el9.name="thoracicpericardial"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el9.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ABSENT"; 
					objOption1.value="ABSENT";
					el9.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PRESENT"; 
					objOption2.value="PRESENT";
					el9.options.add(objOption2) 
					cell9.appendChild(el9);
					
					
					var cell10 = row.insertCell(10);
					var el10 = document.createElement('SELECT');
					el10.id="thoracicotherssites"+ iteration;
					el10.name="thoracicotherssites"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el10.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="INVOLVED"; 
					objOption1.value="INVOLVED";
					el10.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="NOT INVOLVED"; 
					objOption2.value="NOT INVOLVED";
					el10.options.add(objOption2) 
					cell10.appendChild(el10);
					
					
					var cell11 = row.insertCell(11);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'thoracicDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromThoracicTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromThoracicTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('thoracicTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("thoracicTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('thoracicsite' + i).id				=	'thoracicsite' + j;
											document.getElementById('thoracicsite' + j).name			=	'thoracicsite' + j;
											document.getElementById('thoraciclaterality' + i).id		=	'thoraciclaterality' + j;
											document.getElementById('thoraciclaterality' + j).name	=	'thoraciclaterality' + j;
											
											document.getElementById('thoracicsize' + i).id	=	'thoracicsize' + j;
											document.getElementById('thoracicsize' + j).name=	'thoracicsize' + j;											
											
											document.getElementById('thoracictypeofgrowth' + i).id	=	'thoracictypeofgrowth' + j;
											document.getElementById('thoracictypeofgrowth' + j).name=	'thoracictypeofgrowth' + j;		
											
											document.getElementById('thoracicconsistency' + i).id	=	'thoracicconsistency' + j;
											document.getElementById('thoracicconsistency' + j).name=	'thoracicconsistency' + j;		
											
											document.getElementById('thoracicsvco' + i).id	=	'thoracicsvco' + j;
											document.getElementById('thoracicsvco' + j).name=	'thoracicsvco' + j;		
											
											
											document.getElementById('thoracicplural' + i).id	=	'thoracicplural' + j;
											document.getElementById('thoracicplural' + j).name=	'thoracicplural' + j;		
											
											document.getElementById('thoracicpericardial' + i).id	=	'thoracicpericardial' + j;
											document.getElementById('thoracicpericardial' + j).name=	'thoracicpericardial' + j;		
											
											
											
											
											
											document.getElementById('thoracicotherssites' + i).id	=	'thoracicotherssites' + j;
											document.getElementById('thoracicotherssites' + j).name=	'thoracicotherssites' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'thoracicDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromThoracicTable(event.target.id)};
										}(i));
									}
									document.getElementById('thoracicTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('thoracicTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromThoracicTable(event.target.id)};
							}
						}
					});
			}
			
			function hideGenitoTbl(){
				document.getElementById("genitoExtAbsent").checked = 0;
				document.getElementById("genitoExtNormal").checked = 0;
				if(document.getElementById("genito").checked == 1){
					document.getElementById("genitoTbl").style		=	"table-row";
					document.getElementById('addG').style				=	'table-row';
					if(paeg==0){
						paeg=1;
						document.getElementById("genitoTblLength").value	=	0;	
						addRowToGenitoTable();					
					}
				}else{
					paeg=0;
					if(document.getElementById("genitoTblLength").value>0){
						var table	=	document.getElementById("genitoTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoTbl").style		=	"display:none";
					document.getElementById("genitoTblLength").value	=	0;
					document.getElementById('addG').style				=	'display:none';
				}
			}
			function checkgenito(){
				if(document.getElementById("genitoExtAbsent").checked==1){
					document.getElementById("genito").checked = 0;
					document.getElementById("genitoExtNormal").checked=0;
					paeg=0;genitoTblLength
					if(document.getElementById("genitoTblLength").value>0){
						var table	=	document.getElementById("genitoTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoTbl").style		=	"display:none";
					document.getElementById("genitoTblLength").value	=	0;
					document.getElementById('addG').style				=	'display:none';
			    }									
			}
			function checkgenito1(){
				if(document.getElementById("genitoExtNormal").checked==1){
					document.getElementById("genito").checked = 0;
					document.getElementById("genitoExtAbsent").checked=0;
					paeg=0;genitoTblLength
					if(document.getElementById("genitoTblLength").value>0){
						var table	=	document.getElementById("genitoTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoTbl").style		=	"display:none";
					document.getElementById("genitoTblLength").value	=	0;
					document.getElementById('addG').style				=	'display:none';
			    }									
			}
			function addRowToGenitoTable() {
				var mlastRow=document.getElementById('genitoTbl').rows.length-1;
				var tbl = document.getElementById('genitoTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Site');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Size (In Cm)');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Type Of Growth');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Consistency');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Tenderness');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Mobility');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Others');
					cell8.appendChild(textNode);
					
					
					var cell10 = row.insertCell(9);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genitoTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('SELECT');
					el1h.id="genitoPerAbdExtsite"+ iteration;
					el1h.name="genitoPerAbdExtsite"+ iteration;
					el1h.className	=	"input_field_mdropdown validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="KIDNEY"; 
					objOption1.value="KIDNEY";
					el1h.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="TESTIS"; 
					objOption2.value="TESTIS";
					el1h.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="BLADDER"; 
					objOption3.value="BLADDER";
					el1h.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PENIS"; 
					objOption4.value="PENIS";
					el1h.options.add(objOption4) 
					var objOption5 = document.createElement('option') ;  
					objOption5.text="PROSTATE"; 
					objOption5.value="PROSTATE";
					el1h.options.add(objOption5) 
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organAbdomenId' + iteration;
					el2h.id = 'organAbdomenId' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.type="text";
					el2.id="genitoPerAbdExtLaterality"+ iteration;
					el2.name="genitoPerAbdExtLaterality"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="RIGHT"; 
					objOption1.value="RIGHT";
					el2.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LEFT"; 
					objOption2.value="LEFT";
					el2.options.add(objOption2)
                    var objOption3 = document.createElement('option') ;  
					objOption3.text="BOTH"; 
					objOption3.value="BOTH";
					el2.options.add(objOption3)					
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('input');
					el3.type="text";
					el3.id="genitoPerAbdExtSize"+ iteration;
					el3.name="genitoPerAbdExtSize"+ iteration;
					el3.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSpCross]]');
					el3.value="";
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.type="text";
					el4.id="genitoPerAbdextTypeofgrowth"+ iteration;
					el4.name="genitoPerAbdextTypeofgrowth"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ULCERO-PROLIFERATIVE"; 
					objOption1.value="ULCERO-PROLIFERATIVE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ULCERATIVE"; 
					objOption2.value="ULCERATIVE";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="VERRUCOUS"; 
					objOption3.value="VERRUCOUS";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="INFILTRATIVE"; 
					objOption4.value="INFILTRATIVE";
					el4.options.add(objOption4)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="NON-ULCERATIVE"; 
					objOption4.value="NON-ULCERATIVE";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.type="text";
					el5.id="genitoPerAbdExtconsistency"+ iteration;
					el5.name="genitoPerAbdExtconsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HARD"; 
					objOption1.value="HARD";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SOFT"; 
					objOption3.value="SOFT";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.id="genitoPerAbdExttenderness"+ iteration;
					el6.name="genitoPerAbdExttenderness"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="TENDER"; 
					objOption1.value="TENDER";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="NON TENDER"; 
					objOption2.value="NON TENDER";
					el6.options.add(objOption2) 
					cell6.appendChild(el6);
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.id="genitoPerAbdExtMobility"+ iteration;
					el7.name="genitoPerAbdExtMobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="MOBILE"; 
					objOption1.value="MOBILE";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el7.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED"; 
					objOption3.value="FIXED";
					el7.options.add(objOption3) 
					cell7.appendChild(el7);
					
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('textarea');
					el8.type="text";
					el8.id="genitoPerAbdExtOthers"+ iteration;
					el8.name="genitoPerAbdExtOthers"+ iteration;
					el8.value="";
					el8.style.width ='178px';
					el8.style.height= '27px';
					el8.style.overflow="auto";
					el8.cols= 20;
					el8.style.overflow="auto";
					cell8.appendChild(el8);
					
					var cell11 = row.insertCell(9);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'gastroPerAbdExtDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromGenitoPerAbdomenTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromGenitoPerAbdomenTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('genitoTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("genitoTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('genitoPerAbdExtsite' + i).id				=	'genitoPerAbdExtsite' + j;
											document.getElementById('genitoPerAbdExtsite' + j).name			=	'genitoPerAbdExtsite' + j;
											document.getElementById('genitoPerAbdExtLaterality' + i).id		=	'genitoPerAbdExtLaterality' + j;
											document.getElementById('genitoPerAbdExtLaterality' + j).name	=	'genitoPerAbdExtLaterality' + j;
											
											document.getElementById('genitoPerAbdExtSize' + i).id	=	'genitoPerAbdExtSize' + j;
											document.getElementById('genitoPerAbdExtSize' + j).name=	'genitoPerAbdExtSize' + j;											
											
											document.getElementById('genitoPerAbdextTypeofgrowth' + i).id	=	'genitoPerAbdextTypeofgrowth' + j;
											document.getElementById('genitoPerAbdextTypeofgrowth' + j).name=	'genitoPerAbdextTypeofgrowth' + j;		
											
											document.getElementById('genitoPerAbdExtconsistency' + i).id	=	'genitoPerAbdExtconsistency' + j;
											document.getElementById('genitoPerAbdExtconsistency' + j).name=	'genitoPerAbdExtconsistency' + j;		
											
											document.getElementById('genitoPerAbdExttenderness' + i).id	=	'genitoPerAbdExttenderness' + j;
											document.getElementById('genitoPerAbdExttenderness' + j).name=	'genitoPerAbdExttenderness' + j;		
											
											document.getElementById('genitoPerAbdExtMobility' + i).id	=	'genitoPerAbdExtMobility' + j;
											document.getElementById('genitoPerAbdExtMobility' + j).name=	'genitoPerAbdExtMobility' + j;
											
											document.getElementById('genitoPerAbdExtOthers' + i).id	=	'genitoPerAbdExtOthers' + j;
											document.getElementById('genitoPerAbdExtOthers' + j).name=	'genitoPerAbdExtOthers' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'gastroPerAbdExtDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromGenitoPerAbdomenTable(event.target.id)};
										}(i));
									}
									document.getElementById('genitoTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('genitoTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromGenitoPerAbdomenTable(event.target.id)};
							}
						}
					});
			}
			
			function hidePerRectalTbl(){
				if(document.getElementById("perrectal").checked == 1){
					document.getElementById("perrectalAbsent").checked = 0;
					document.getElementById("perrectalNormal").checked = 0;
					document.getElementById("perRectalTbl").style		=	"table-row";
					document.getElementById('addPR').style				=	'table-row';
					if(pr==0){
						pr=1;
						document.getElementById("perRectalTblLength").value	=	0;	
						addRowToPerRectalTable();					
					}
				}else{
					pr=0;genitoTblLength
					if(document.getElementById("perRectalTblLength").value>0){
						var table	=	document.getElementById("perRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("perRectalTbl").style		=	"display:none";
					document.getElementById("perRectalTblLength").value	=	0;
					document.getElementById('addPR').style				=	'display:none';
				}
			}
			function hidePerRectalTbl1(){
			  if(document.getElementById("perrectalAbsent").checked==1){
				document.getElementById("perrectal").checked = 0;
				document.getElementById("perrectalNormal").checked = 0;
				pr=0;
					if(document.getElementById("perRectalTblLength").value>0){
						var table	=	document.getElementById("perRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("perRectalTbl").style		=	"display:none";
					document.getElementById("perRectalTblLength").value	=	0;
					document.getElementById('addPR').style				=	'display:none';
			    }
			}
			function hidePerRectalTbl2(){
			  if(document.getElementById("perrectalNormal").checked==1){
				document.getElementById("perrectalAbsent").checked = 0;
				document.getElementById("perrectal").checked = 0;
				pr=0;
					if(document.getElementById("perRectalTblLength").value>0){
						var table	=	document.getElementById("perRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("perRectalTbl").style		=	"display:none";
					document.getElementById("perRectalTblLength").value	=	0;
					document.getElementById('addPR').style				=	'display:none';
				}
			}
			function addRowToPerRectalTable() {
				var mlastRow=document.getElementById('perRectalTbl').rows.length-1;
				var tbl = document.getElementById('perRectalTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Type of Growth');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Distance From Anal Verge');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Extent Of Growth');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Involvement');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Mobility');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Anal Tone');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Others');
					cell7.appendChild(textNode);
					
					
					var cell10 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('perRectalTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('SELECT');
					el1h.id="gastroRectypeofgrowth"+ iteration;
					el1h.name="gastroRectypeofgrowth"+ iteration;
					el1h.className	=	"input_field_mdropdown validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ULCERATIVE"; 
					objOption1.value="ULCERATIVE";
					el1h.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PROLIFERATIVE"; 
					objOption2.value="PROLIFERATIVE";
					el1h.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="ULCERO-PROLIFERATIVE"; 
					objOption3.value="ULCERO-PROLIFERATIVE";
					el1h.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="RESIDUAL"; 
					objOption4.value="RESIDUAL";
					el1h.options.add(objOption4)
					el1h.setAttribute('class','input_field_medium validate[required]');
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organRectalSpeciExamId' + iteration;
					el2h.id = 'organRectalSpeciExamId' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type="text";
					el2.id="gastroRecDistancefromanalverge"+ iteration;
					el2.name="gastroRecDistancefromanalverge"+ iteration;
					el2.value="";
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('input');
					el3.type="text";
					el3.id="gastroRecExtentofgrowth"+ iteration;
					el3.name="gastroRecExtentofgrowth"+ iteration;
					el3.value="";
					cell3.appendChild(el3);	
					
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="gastroRecInvolvement"+ iteration;
					el4.name="gastroRecInvolvement"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.multiple="multiple";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="CIRCUMFERENTIAL"; 
					objOption1.value="CIRCUMFERENTIAL";
					el4.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RIGHT"; 
					objOption2.value="RIGHT";
					el4.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="LEFT"; 
					objOption3.value="LEFT";
					el4.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="POSTERIOR"; 
					objOption4.value="POSTERIOR";
					el4.options.add(objOption4) 
					var objOption5 = document.createElement('option') ;  
					objOption5.text="ANTERIOR"; 
					objOption5.value="ANTERIOR";
					el4.options.add(objOption5) 
					var objOption6 = document.createElement('option') ;  
					objOption6.text="PROSTATE"; 
					objOption6.value="PROSTATE";
					el4.options.add(objOption6) 
					var objOption7 = document.createElement('option') ;  
					objOption7.text="VAGINAL WALL"; 
					objOption7.value="VAGINAL WALL";
					el4.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="STENOSED"; 
					objOption8.value="STENOSED";
					el4.options.add(objOption8) 	
					cell4.appendChild(el4);
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.type="text";
					el5.id="gastroRecmobility"+ iteration;
					el5.name="gastroRecmobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FIXED"; 
					objOption1.value="FIXED";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="MOBILE"; 
					objOption3.value="MOBILE";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);
					
					
					
					var cell7 = row.insertCell(6);
					var el7 = document.createElement('SELECT');
					el7.type="text";
					el7.id="gastroRecAnaltone"+ iteration;
					el7.name="gastroRecAnaltone"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRESENT"; 
					objOption1.value="PRESENT";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LOST"; 
					objOption2.value="LOST";
					el7.options.add(objOption2) 
					cell7.appendChild(el7);
					
					
					var cell8 = row.insertCell(7);
					var el8 = document.createElement('textarea');
					el8.type="text";
					el8.id="gastroRecOthers"+ iteration;
					el8.name="gastroRecOthers"+ iteration;
					el8.value="";
					el8.style.width ='178px';
					el8.style.height= '27px';
					el8.style.overflow="auto";
					el8.cols= 20;
					el8.style.overflow="auto";
					cell8.appendChild(el8);
					
					
					var cell11 = row.insertCell(8);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'gastroPerrectalDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromPerRectalTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromPerRectalTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('perRectalTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("perRectalTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('gastroRectypeofgrowth' + i).id				=	'gastroRectypeofgrowth' + j;
											document.getElementById('gastroRectypeofgrowth' + j).name			=	'gastroRectypeofgrowth' + j;
											document.getElementById('gastroRecDistancefromanalverge' + i).id		=	'gastroRecDistancefromanalverge' + j;
											document.getElementById('gastroRecDistancefromanalverge' + j).name	=	'gastroRecDistancefromanalverge' + j;
											
											document.getElementById('gastroRecExtentofgrowth' + i).id	=	'gastroRecExtentofgrowth' + j;
											document.getElementById('gastroRecExtentofgrowth' + j).name=	'gastroRecExtentofgrowth' + j;											
											
											
											
											document.getElementById('gastroRecInvolvement' + i).id	=	'gastroRecInvolvement' + j;
											document.getElementById('gastroRecInvolvement' + j).name=	'gastroRecInvolvement' + j;		
											
											document.getElementById('gastroRecmobility' + i).id	=	'gastroRecmobility' + j;
											document.getElementById('gastroRecmobility' + j).name=	'gastroRecmobility' + j;		
											
											document.getElementById('gastroRecAnaltone' + i).id	=	'gastroRecAnaltone' + j;
											document.getElementById('gastroRecAnaltone' + j).name=	'gastroRecAnaltone' + j;		
											
											document.getElementById('gastroRecOthers' + i).id	=	'gastroRecOthers' + j;
											document.getElementById('gastroRecOthers' + j).name=	'gastroRecOthers' + j;		
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'gastroPerrectalDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromPerRectalTable(event.target.id)};
										}(i));
									}
									document.getElementById('perRectalTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('perRectalTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromPerRectalTable(event.target.id)};
							}
						}
					});
			}
			
			function hideBoneSoftTbl(){
				document.getElementById("bonesoftAbsent").checked=0;
				document.getElementById("bonesoftmornormal").checked=0;
			 var bst=0;
				if(document.getElementById("bonesoft").checked == 1){
					document.getElementById("boneSoftTbl").style		=	"table-row";
					document.getElementById('addBS').style				=	'table-row';
					if(bst==0){
						bst=1;
						document.getElementById("boneSoftTblLength").value	=	0;	
						addRowToBoneSoftable();					
					}
				}else{
					bst=0;
					if(document.getElementById("boneSoftTblLength").value>0){
						var table	=	document.getElementById("boneSoftTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("boneSoftTbl").style		=	"display:none";
					document.getElementById("boneSoftTblLength").value	=	0;
					document.getElementById('addBS').style				=	'display:none';
				}
			}
			function checkvalidations(){
				if(document.getElementById("bonesoftAbsent").checked==1){
					document.getElementById("bonesoft").checked = 0;
					document.getElementById("bonesoftmornormal").checked=0;
					bst=0;
					if(document.getElementById("boneSoftTblLength").value>0){
						var table	=	document.getElementById("boneSoftTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("boneSoftTbl").style		=	"display:none";
					document.getElementById("boneSoftTblLength").value	=	0;
					document.getElementById('addBS').style				=	'display:none';
			    }									
			}
			function checkvalidations1(){
				if(document.getElementById("bonesoftmornormal").checked==1){
					document.getElementById("bonesoft").checked = 0;
					document.getElementById("bonesoftAbsent").checked=0;
					bst=0;
					if(document.getElementById("boneSoftTblLength").value>0){
						var table	=	document.getElementById("boneSoftTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("boneSoftTbl").style		=	"display:none";
					document.getElementById("boneSoftTblLength").value	=	0;
					document.getElementById('addBS').style				=	'display:none';
			    }
			}
			function addRowToBoneSoftable() {
				var mlastRow=document.getElementById('boneSoftTbl').rows.length-1;
				var tbl = document.getElementById('boneSoftTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Site');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Laterality');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Size(In Cm)');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Type Of Growth');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Consistency');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Margins');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Skin');
					cell7.appendChild(textNode);
					
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Vascularity');
					cell8.appendChild(textNode);
					
					var cell9 = row.insertCell(9);
					var textNode = document.createTextNode('Neurodeficiet');
					cell9.appendChild(textNode);
					
					var cell10 = row.insertCell(10);
					var textNode = document.createTextNode('Mobility');
					cell10.appendChild(textNode);
					
					var cell11 = row.insertCell(11);
					var textNode = document.createTextNode('Joint');
					cell11.appendChild(textNode);
					
					var cell12 = row.insertCell(12);
					var textNode = document.createTextNode('Fracture');
					cell12.appendChild(textNode);
					
					
					var cell13 = row.insertCell(13);
					var textNode = document.createTextNode('Delete');
					cell13.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('boneSoftTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="textarea";
					el1h.id="bonesoftSite"+ iteration;
					el1h.name="bonesoftSite"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organBoneSoftExamId' + iteration;
					el2h.id = 'organBoneSoftExamId' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell2 = row.insertCell(2);
				 	var el2 = document.createElement('input');
					var el2 = document.createElement('SELECT');
					el2.type="text";
					el2.id="bonesoftLaterality"+ iteration;
					el2.name="bonesoftLaterality"+ iteration;
					el2.value="";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="RIGHT"; 
					objOption1.value="RIGHT";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LEFT"; 
					objOption2.value="LEFT";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="BOTH"; 
					objOption3.value="BOTH";
					el2.options.add(objOption3)
					cell2.appendChild(el2);
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('input');
					el3.type="text";
					el3.id="bonesoftSize"+ iteration;
					el3.name="bonesoftSize"+ iteration;
					el3.value="";
					el3.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSpCross]]');
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.type="text";
					el4.id="bonesoftTypeofgrowth"+ iteration;
					el4.name="bonesoftTypeofgrowth"+ iteration;
					el4.value="";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ULCERO-PROLIFERATIVE"; 
					objOption1.value="ULCERO-PROLIFERATIVE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ULCERATIVE"; 
					objOption2.value="ULCERATIVE";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="VERRUCOUS"; 
					objOption3.value="VERRUCOUS";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="INFILTRATIVE"; 
					objOption4.value="INFILTRATIVE";
					el4.options.add(objOption4)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="NON-ULCERATIVE"; 
					objOption4.value="NON-ULCERATIVE";
					el4.options.add(objOption4)
					cell4.appendChild(el4);
					
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.type="text";
					el5.id="bonesoftConsistency"+ iteration;
					el5.name="bonesoftConsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);	
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.id="bonesoftMargins"+ iteration;
					el6.name="bonesoftMargins"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="WELL-DEFINDED"; 
					objOption1.value="WELL-DEFINDED";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ILL-DEFINED"; 
					objOption2.value="ILL-DEFINED";
					el6.options.add(objOption2) 
					cell6.appendChild(el6);
					
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.id="boneskin"+ iteration;
					el7.name="boneskin"+ iteration;
					var objOption1 = document.createElement('option') ;  
					objOption1.text="NORMAL"; 
					objOption1.value="NORMAL";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="INDURATED"; 
					objOption2.value="INDURATED";
					el7.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="ULCERATED"; 
					objOption3.value="ULCERATED";
					el7.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="BIOPSY SCAR"; 
					objOption4.value="BIOPSY SCAR";
					el7.options.add(objOption4) 
					cell7.appendChild(el7);
					
					
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('SELECT');
					el8.id="bonesoftVasularityoflimb"+ iteration;
					el8.name="bonesoftVasularityoflimb"+ iteration;
					var objOption1 = document.createElement('option') ;  
					objOption1.text="COMPROMISED"; 
					objOption1.value="COMPROMISED";
					el8.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="NOT COMPROMISED"; 
					objOption2.value="NOT COMPROMISED";
					el8.options.add(objOption2) 
					cell8.appendChild(el8);
					
					
					var cell9 = row.insertCell(9);
					var el9 = document.createElement('SELECT');
					el9.id="bonesoftNeurasurgicaloflimb"+ iteration;
					el9.name="bonesoftNeurasurgicaloflimb"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el9.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRESENT"; 
					objOption1.value="PRESENT";
					el9.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el9.options.add(objOption2) 
					cell9.appendChild(el9);
					
					
					var cell10 = row.insertCell(10);
					var el10 = document.createElement('SELECT');
					el10.id="bonemobility"+ iteration;
					el10.name="bonemobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el10.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="NORMAL"; 
					objOption1.value="NORMAL";
					el10.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el10.options.add(objOption2) 
					cell10.appendChild(el10);
					
					
					var cell11 = row.insertCell(11);
					var el11 = document.createElement('SELECT');
					el11.id="bonesoftJointinvolve"+ iteration;
					el11.name="bonesoftJointinvolve"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el11.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="INVOLVED"; 
					objOption1.value="INVOLVED";
					el11.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="NOT INVOLVED"; 
					objOption2.value="NOT INVOLVED";
					el11.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="EFFUSION"; 
					objOption3.value="EFFUSION";
					el11.options.add(objOption3) 
					cell11.appendChild(el11);
					
					
					var cell12 = row.insertCell(12);
					var el12 = document.createElement('SELECT');
					el12.id="bonesoftFractures"+ iteration;
					el12.name="bonesoftFractures"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el12.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRESENT"; 
					objOption1.value="PRESENT";
					el12.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el12.options.add(objOption2) 
					cell12.appendChild(el12);
					
					
					var cell13 = row.insertCell(13);
					var el13h = document.createElement('img');
					el13h.id = iteration;
					el13h.name = 'bonesoftDel'+iteration;
					el13h.src="images/delete.png";
					el13h.onclick = function(event){deleteRecordFromBonesoftTable(event.target.id)};
					cell13.appendChild(el13h);
				}
			}
			function deleteRecordFromBonesoftTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('boneSoftTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("boneSoftTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('bonesoftSite' + i).id				=	'bonesoftSite' + j;
											document.getElementById('bonesoftSite' + j).name			=	'bonesoftSite' + j;
											document.getElementById('bonesoftLaterality' + i).id		=	'bonesoftLaterality' + j;
											document.getElementById('bonesoftLaterality' + j).name	=	'bonesoftLaterality' + j;
											
											document.getElementById('bonesoftSize' + i).id	=	'bonesoftSize' + j;
											document.getElementById('bonesoftSize' + j).name=	'bonesoftSize' + j;											
											
											document.getElementById('bonesoftTypeofgrowth' + i).id	=	'bonesoftTypeofgrowth' + j;
											document.getElementById('bonesoftTypeofgrowth' + j).name=	'bonesoftTypeofgrowth' + j;		
											
											document.getElementById('bonesoftConsistency' + i).id	=	'bonesoftConsistency' + j;
											document.getElementById('bonesoftConsistency' + j).name=	'bonesoftConsistency' + j;		
											
											document.getElementById('bonesoftMargins' + i).id	=	'bonesoftMargins' + j;
											document.getElementById('bonesoftMargins' + j).name=	'bonesoftMargins' + j;		
											
											
											document.getElementById('boneskin' + i).id	=	'boneskin' + j;
											document.getElementById('boneskin' + j).name=	'boneskin' + j;											
											
											document.getElementById('bonesoftVasularityoflimb' + i).id	=	'bonesoftVasularityoflimb' + j;
											document.getElementById('bonesoftVasularityoflimb' + j).name=	'bonesoftVasularityoflimb' + j;		
											
											document.getElementById('bonesoftNeurasurgicaloflimb' + i).id	=	'bonesoftNeurasurgicaloflimb' + j;
											document.getElementById('bonesoftNeurasurgicaloflimb' + j).name=	'bonesoftNeurasurgicaloflimb' + j;		
											
											document.getElementById('bonemobility' + i).id	=	'bonemobility' + j;
											document.getElementById('bonemobility' + j).name=	'bonemobility' + j;		
											
											document.getElementById('bonesoftJointinvolve' + i).id	=	'bonesoftJointinvolve' + j;
											document.getElementById('bonesoftJointinvolve' + j).name=	'bonesoftJointinvolve' + j;		
											
											document.getElementById('bonesoftFractures' + i).id	=	'bonesoftFractures' + j;
											document.getElementById('bonesoftFractures' + j).name=	'bonesoftFractures' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'bonesoftDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromBonesoftTable(event.target.id)};
										}(i));
									}
									document.getElementById('boneSoftTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('boneSoftTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromBonesoftTable(event.target.id)};
							}
						}
					});
			}
			
			
			function hideGastroTumorTbl(){
				document.getElementById("gastrotumorAbsent").checked = 0;
				document.getElementById("gastrotumornormal").checked = 0;
				if(document.getElementById("gastrotumor").checked == 1){
					document.getElementById("gastroTumorTbl").style		=	"table-row";
					document.getElementById('addGT').style				=	'table-row';
					if(gt==0){
						gt=1;
						document.getElementById("gastroTumorTblLength").value	=	0;	
						addRowToGastroTumortable();					
					}
				}else{
					gt=0;
					if(document.getElementById("gastroTumorTblLength").value>0){
						var table	=	document.getElementById("gastroTumorTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("gastroTumorTbl").style		=	"display:none";
					document.getElementById("gastroTumorTblLength").value	=	0;
					document.getElementById('addGT').style				=	'display:none';
				}
			}
			function checkgastro(){
			  if(document.getElementById("gastrotumorAbsent").checked==1){
				document.getElementById("gastrotumor").checked = 0;
				document.getElementById("gastrotumornormal").checked = 0;
				gt=0;
					if(document.getElementById("gastroTumorTblLength").value>0){
						var table	=	document.getElementById("gastroTumorTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("gastroTumorTbl").style		=	"display:none";
					document.getElementById("gastroTumorTblLength").value	=	0;
					document.getElementById('addGT').style				=	'display:none';
			   }
			}
			function checkgastro1(){
			  if(document.getElementById("gastrotumornormal").checked==1){
				document.getElementById("gastrotumor").checked = 0;
				document.getElementById("gastrotumorAbsent").checked = 0;
				gt=0;
					if(document.getElementById("gastroTumorTblLength").value>0){
						var table	=	document.getElementById("gastroTumorTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("gastroTumorTbl").style		=	"display:none";
					document.getElementById("gastroTumorTblLength").value	=	0;
					document.getElementById('addGT').style				=	'display:none';
			   }
			}
			function addRowToGastroTumortable() {
				var mlastRow=document.getElementById('gastroTumorTbl').rows.length-1;
				var tbl = document.getElementById('gastroTumorTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Lump/Quadrant');
					cell1.appendChild(textNode);
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Size (In cm)');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Nature Of Lump');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Consistency');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Tenderness');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Mobility');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Others');
					cell7.appendChild(textNode);
					
					
					
					var cell10 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('gastroTumorTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="gastroPerAbdosite"+ iteration;
					el1h.name="gastroPerAbdosite"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organAbdomenSpeciExamId' + iteration;
					el2h.id = 'organAbdomenSpeciExamId' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell3 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.type="text";
					el3.id="gastroPerabdomensize"+ iteration;
					el3.name="gastroPerabdomensize"+ iteration;
					el3.value="";
					el3.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSpCross]]');
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(3);
					var el4 = document.createElement('SELECT');
					el4.type="text";
					el4.id="gastroPerAbdtypeofgrowth"+ iteration;
					el4.name="gastroPerAbdtypeofgrowth"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="WELL-DEFINED"; 
					objOption1.value="WELL-DEFINED";
					el4.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ILL-DEFINED"; 
					objOption2.value="ILL-DEFINED";
					el4.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="LOBULAR"; 
					objOption3.value="LOBULAR";
					el4.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="GLOBULAR"; 
					objOption4.value="GLOBULAR";
					el4.options.add(objOption4) 
					
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(4);
					var el5 = document.createElement('SELECT');
					el5.type="text";
					el5.id="gastroPerAbdconsistency"+ iteration;
					el5.name="gastroPerAbdconsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HARD"; 
					objOption1.value="HARD";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SOFT"; 
					objOption3.value="SOFT";
					el5.options.add(objOption3) 
					cell5.appendChild(el5);
					
					var cell6 = row.insertCell(5);
					var el6 = document.createElement('SELECT');
					el6.id="gastroPerAbdtenderness"+ iteration;
					el6.name="gastroPerAbdtenderness"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="TENDER"; 
					objOption1.value="TENDER";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="NON TENDER"; 
					objOption2.value="NON TENDER";
					el6.options.add(objOption2) 
					cell6.appendChild(el6);
					
					var cell7 = row.insertCell(6);
					var el7 = document.createElement('SELECT');
					el7.id="gastroPerAbdmobility"+ iteration;
					el7.name="gastroPerAbdmobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="MOBILE"; 
					objOption1.value="MOBILE";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el7.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED"; 
					objOption3.value="FIXED";
					el7.options.add(objOption3) 
					cell7.appendChild(el7);
					
					
					var cell8 = row.insertCell(7);
					var el8 = document.createElement('SELECT');
					el8.type="text";
					el8.id="gastroPerAbdothers"+ iteration;
					el8.name="gastroPerAbdothers"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el8.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="HEPATOMEGALY"; 
					objOption1.value="HEPATOMEGALY";
					el8.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="SPLENOMEGALY"; 
					objOption2.value="SPLENOMEGALY";
					el8.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="ASCITES"; 
					objOption3.value="ASCITES";
					el8.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="DILATED VEINS"; 
					objOption4.value="DILATED VEINS";
					el8.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="SCARS"; 
					objOption5.value="SCARS";
					el8.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="HERNIA"; 
					objOption6.value="HERNIA";
					el8.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="SKIN NODULES"; 
					objOption7.value="SKIN NODULES";
					el8.options.add(objOption7)
					cell8.appendChild(el8);
					
					
					var cell11 = row.insertCell(8);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'gastroPerAbdDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromGastroTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromGastroTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('gastroTumorTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("gastroTumorTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('gastroPerAbdosite' + i).id				=	'gastroPerAbdosite' + j;
											document.getElementById('gastroPerAbdosite' + j).name			=	'gastroPerAbdosite' + j;
											
											document.getElementById('gastroPerabdomensize' + i).id	=	'gastroPerabdomensize' + j;
											document.getElementById('gastroPerabdomensize' + j).name=	'gastroPerabdomensize' + j;											
											
											document.getElementById('gastroPerAbdtypeofgrowth' + i).id	=	'gastroPerAbdtypeofgrowth' + j;
											document.getElementById('gastroPerAbdtypeofgrowth' + j).name=	'gastroPerAbdtypeofgrowth' + j;		
											
											document.getElementById('gastroPerAbdconsistency' + i).id	=	'gastroPerAbdconsistency' + j;
											document.getElementById('gastroPerAbdconsistency' + j).name=	'gastroPerAbdconsistency' + j;		
											
											document.getElementById('gastroPerAbdtenderness' + i).id	=	'gastroPerAbdtenderness' + j;
											document.getElementById('gastroPerAbdtenderness' + j).name=	'gastroPerAbdtenderness' + j;		
											
											
											document.getElementById('gastroPerAbdmobility' + i).id	=	'gastroPerAbdmobility' + j;
											document.getElementById('gastroPerAbdmobility' + j).name=	'gastroPerAbdmobility' + j;		
											
											document.getElementById('gastroPerAbdothers' + i).id	=	'gastroPerAbdothers' + j;
											document.getElementById('gastroPerAbdothers' + j).name=	'gastroPerAbdothers' + j;		
											
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'gastroPerAbdDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromGastroTable(event.target.id)};
										}(i));
									}
									document.getElementById('gastroTumorTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('gastroTumorTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromGastroTable(event.target.id)};
							}
						}
					});
			}
			
			
			
			function hideGenitoPerRectalTbl(){
				document.getElementById("genitoPerrectalAbsent").checked = 0;
				document.getElementById("genitoPerrectalnormal").checked = 0;
				if(document.getElementById("genitoperrectal").checked == 1){
					document.getElementById("genitoPerRectalTbl").style		=	"table-row";
					document.getElementById('addGPR').style				=	'table-row';
					if(pre==0){
						pre=1;
						document.getElementById("genitoPerRectalTblLength").value	=	0;	
						addRowToGenitoPerRectalTable();					
					}
				}else{
					pre=0;genitoTblLength
					if(document.getElementById("genitoPerRectalTblLength").value>0){
						var table	=	document.getElementById("genitoPerRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoPerRectalTbl").style		=	"display:none";
					document.getElementById("genitoPerRectalTblLength").value	=	0;
					document.getElementById('addGPR').style				=	'display:none';
				}
			}
			function checkgenitoperrectal(){
				if(document.getElementById("genitoPerrectalAbsent").checked==1){
					document.getElementById("genitoperrectal").checked = 0;
					document.getElementById("genitoPerrectalnormal").checked=0;
					pre=0;genitoTblLength
					if(document.getElementById("genitoPerRectalTblLength").value>0){
						var table	=	document.getElementById("genitoPerRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoPerRectalTbl").style		=	"display:none";
					document.getElementById("genitoPerRectalTblLength").value	=	0;
					document.getElementById('addGPR').style				=	'display:none';
			    }									
			}
			function checkgenitoperrectal1(){
				if(document.getElementById("genitoPerrectalnormal").checked==1){
					document.getElementById("genitoperrectal").checked = 0;
					document.getElementById("genitoPerrectalAbsent").checked=0;
					pre=0;genitoTblLength
					if(document.getElementById("genitoPerRectalTblLength").value>0){
						var table	=	document.getElementById("genitoPerRectalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoPerRectalTbl").style		=	"display:none";
					document.getElementById("genitoPerRectalTblLength").value	=	0;
					document.getElementById('addGPR').style				=	'display:none';
			    }									
			}
			function addRowToGenitoPerRectalTable() {
				var mlastRow=document.getElementById('genitoPerRectalTbl').rows.length-1;
				var tbl = document.getElementById('genitoPerRectalTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Findings');
					cell1.appendChild(textNode);
					
					
					var cell10 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genitoPerRectalTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="genitoPerRecfindings"+ iteration;
					el1h.name="genitoPerRecfindings"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organAbdomenSpeciExamId' + iteration;
					el2h.id = 'organAbdomenSpeciExamId' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell11 = row.insertCell(2);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'genitoperrectalDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromGenitoPerRectalTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromGenitoPerRectalTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('genitoPerRectalTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("genitoPerRectalTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('genitoPerRecfindings' + i).id				=	'genitoPerRecfindings' + j;
											document.getElementById('genitoPerRecfindings' + j).name			=	'genitoPerRecfindings' + j;
											
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'genitoperrectalDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromGenitoPerRectalTable(event.target.id)};
										}(i));
									}
									document.getElementById('genitoPerRectalTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('genitoPerRectalTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromGenitoPerRectalTable(event.target.id)};
							}
						}
					});
			}
			
			function hideGenitoVaginalTbl(){
				document.getElementById("genitovaginalAbsent").checked = 0;
				document.getElementById("genitovaginalnormal").checked = 0;
				if(document.getElementById("genitovaginal").checked == 1){
					document.getElementById("genitoVaginalTbl").style		=	"table-row";
					document.getElementById('addV').style				=	'table-row';
					if(pve==0){
						pve=1;
						document.getElementById("genitoVaginalTblLength").value	=	0;	
						addRowToGenitoVaginalTable();					
					}
				}else{
					pve=0;genitoTblLength
					if(document.getElementById("genitoVaginalTblLength").value>0){
						var table	=	document.getElementById("genitoVaginalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoVaginalTbl").style		=	"display:none";
					document.getElementById("genitoVaginalTblLength").value	=	0;
					document.getElementById('addV').style				=	'display:none';
				}
			}
			function checkgenitovaginal(){
				if(document.getElementById("genitovaginalAbsent").checked==1){
					document.getElementById("genitovaginal").checked = 0;
					document.getElementById("genitovaginalnormal").checked=0;
					pve=0;
					if(document.getElementById("genitoVaginalTblLength").value>0){
						var table	=	document.getElementById("genitoVaginalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoVaginalTbl").style		=	"display:none";
					document.getElementById("genitoVaginalTblLength").value	=	0;
					document.getElementById('addV').style				=	'display:none';
			    }									
			}
			function checkgenitovaginal1(){
				if(document.getElementById("genitovaginalnormal").checked==1){
					document.getElementById("genitovaginal").checked = 0;
					document.getElementById("genitovaginalAbsent").checked=0;
					pve=0;
					if(document.getElementById("genitoVaginalTblLength").value>0){
						var table	=	document.getElementById("genitoVaginalTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitoVaginalTbl").style		=	"display:none";
					document.getElementById("genitoVaginalTblLength").value	=	0;
					document.getElementById('addV').style				=	'display:none';
			    }									
			}
			function addRowToGenitoVaginalTable() {
				var mlastRow=document.getElementById('genitoVaginalTbl').rows.length-1;
				var tbl = document.getElementById('genitoVaginalTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Findings');
					cell1.appendChild(textNode);
					
					
					var cell10 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genitoVaginalTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('textarea');
					el1h.type="text";
					el1h.id="genitoVagfindings"+ iteration;
					el1h.name="genitoVagfindings"+ iteration;
					el1h.className	=	"input_field_medium validate[required]";
					el1h.value="";
					el1h.style.width ='178px';
					el1h.style.height= '27px';
					el1h.style.overflow="auto";
					el1h.cols= 20;
					el1h.style.overflow="auto";
					cell1.appendChild(el1h);					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organRectalVaginalId' + iteration;
					el2h.id = 'organRectalVaginalId' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell11 = row.insertCell(2);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'genitovaginalDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromGenitoVaginalTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromGenitoVaginalTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('genitoVaginalTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("genitoVaginalTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('genitoVagfindings' + i).id				=	'genitoVagfindings' + j;
											document.getElementById('genitoVagfindings' + j).name			=	'genitoVagfindings' + j;
											document.getElementById('organRectalVaginalId' + i).id				=	'organRectalVaginalId' + j;
											document.getElementById('organRectalVaginalId' + j).name			=	'organRectalVaginalId' + j;
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'genitovaginalDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromGenitoVaginalTable(event.target.id)};
										}(i));
									}
									document.getElementById('genitoVaginalTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('genitoVaginalTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromGenitoPerRectalTable(event.target.id)};
							}
						}
					});
			}
			
			
			
			function hideOrganRightBreastTbl(){
				if(document.getElementById("breastExa").checked == 1){
					document.getElementById("organRightBreastTbl").style		=	"table-row";
					document.getElementById("rightBreast").style		=	"table-row";
					document.getElementById("leftBreast").style		=	"table-row";
					document.getElementById('addBRR').style				=	'table-row';
					document.getElementById('addBRL').style				=	'table-row';
					if(pc==0){
						pc=1;
						document.getElementById("organRightBreastTblLength").value	=	0;	
						addRowToRightBreasttable();	
						addRowToLeftBreasttable();							
					}
				}else{
					document.getElementById("rightBreast").style		=	"display:none";
					document.getElementById("leftBreast").style		=	"display:none";
					pc=0;
					if(document.getElementById("organRightBreastTblLength").value>0){
						var table	=	document.getElementById("organRightBreastTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					if(document.getElementById("organLeftBreastTblLength").value>0){
						var table	=	document.getElementById("organLeftBreastTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("organRightBreastTblLength").value	=	0;
					document.getElementById('addBRR').style				=	'display:none';
					document.getElementById('addBRL').style				=	'display:none';
				}
			}
			function addRowToRightBreasttable() {
				var mlastRow=document.getElementById('organRightBreastTbl').rows.length-1;
				var tbl = document.getElementById('organRightBreastTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('SIze');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Quadrant');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Consistency');
					cell3.appendChild(textNode);
					
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Mobility');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Skin');
					cell5.appendChild(textNode);
					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Remarks');
					cell6.appendChild(textNode);
					
					var cell10 = row.insertCell(7);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('organRightBreastTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type="text";
					el1h.id="size"+ iteration;
					el1h.name="size"+ iteration;
					el1h.value="";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organrightbreastid' + iteration;
					el2h.id = 'organrightbreastid' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.id="quadrant"+ iteration;
					el2.name="quadrant"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="UOM"; 
					objOption1.value="UOM";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LOQ"; 
					objOption2.value="LOQ";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="UIQ"; 
					objOption3.value="UIQ";
					el2.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="LIQ"; 
					objOption4.value="LIQ";
					el2.options.add(objOption4)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="consistency"+ iteration;
					el3.name="consistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="mobility"+ iteration;
					el4.name="mobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREELYMOBILE"; 
					objOption1.value="FREELYMOBILE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED TO MUSCLE"; 
					objOption3.value="FIXED TO MUSCLE";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="FIXED TO CHEST WALL"; 
					objOption4.value="FIXED TO CHEST WALL";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="skin"+ iteration;
					el5.name="skin"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el5.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="YELHERTED"; 
					objOption2.value="YELHERTED";
					el5.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el5.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PEANLOCALISED"; 
					objOption4.value="PEANLOCALISED";
					el5.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="PEANEXTENSION"; 
					objOption5.value="PEANEXTENSION";
					el5.options.add(objOption5)
					cell5.appendChild(el5);	
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('input');
					el6.type="text";
					el6.id="remarks"+ iteration;
					el6.name="remarks"+ iteration;
					el6.value="";
					cell6.appendChild(el6);	
					
					
					var cell11 = row.insertCell(7);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'rightbreastDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromRightBreastTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromRightBreastTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('organRightBreastTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("organRightBreastTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('size' + i).id				=	'size' + j;
											document.getElementById('size' + j).name			=	'size' + j;
											document.getElementById('quadrant' + i).id		=	'quadrant' + j;
											document.getElementById('quadrant' + j).name	=	'quadrant' + j;
											
											document.getElementById('consistency' + i).id	=	'consistency' + j;
											document.getElementById('consistency' + j).name=	'consistency' + j;											
											
											document.getElementById('mobility' + i).id	=	'mobility' + j;
											document.getElementById('mobility' + j).name=	'mobility' + j;			
											
											document.getElementById('skin' + i).id	=	'skin' + j;
											document.getElementById('skin' + j).name=	'skin' + j;				
											
											document.getElementById('remarks' + i).id	=	'remarks' + j;
											document.getElementById('remarks' + j).name=	'remarks' + j;				
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'rightbreastDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromRightBreastTable(event.target.id)};
										}(i));
									}
									document.getElementById('organRightBreastTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('organRightBreastTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromRightBreastTable(event.target.id)};
							}
						}
					});
			}
		
			function addRowToLeftBreasttable() {
				var mlastRow=document.getElementById('organLeftBreastTbl').rows.length-1;
				var tbl = document.getElementById('organLeftBreastTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('SIze');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Quadrant');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Consistency');
					cell3.appendChild(textNode);
					
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Mobility');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Skin');
					cell5.appendChild(textNode);
					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Remarks');
					cell6.appendChild(textNode);
					
					var cell10 = row.insertCell(7);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('organLeftBreastTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type="text";
					el1h.id="size"+ iteration;
					el1h.name="size"+ iteration;
					el1h.value="";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organrightbreastid' + iteration;
					el2h.id = 'organrightbreastid' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.id="quadrant"+ iteration;
					el2.name="quadrant"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="UOM"; 
					objOption1.value="UOM";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LOQ"; 
					objOption2.value="LOQ";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="UIQ"; 
					objOption3.value="UIQ";
					el2.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="LIQ"; 
					objOption4.value="LIQ";
					el2.options.add(objOption4)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="consistency"+ iteration;
					el3.name="consistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="mobility"+ iteration;
					el4.name="mobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREELYMOBILE"; 
					objOption1.value="FREELYMOBILE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED TO MUSCLE"; 
					objOption3.value="FIXED TO MUSCLE";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="FIXED TO CHEST WALL"; 
					objOption4.value="FIXED TO CHEST WALL";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="skin"+ iteration;
					el5.name="skin"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el5.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="YELHERTED"; 
					objOption2.value="YELHERTED";
					el5.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el5.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PEANLOCALISED"; 
					objOption4.value="PEANLOCALISED";
					el5.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="PEANEXTENSION"; 
					objOption5.value="PEANEXTENSION";
					el5.options.add(objOption5)
					cell5.appendChild(el5);	
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('input');
					el6.type="text";
					el6.id="remarks"+ iteration;
					el6.name="remarks"+ iteration;
					el6.value="";
					cell6.appendChild(el6);	
					
					
					var cell11 = row.insertCell(7);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'rightbreastDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromLeftBreastTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromLeftBreastTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('organLeftBreastTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("organLeftBreastTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('size' + i).id				=	'size' + j;
											document.getElementById('size' + j).name			=	'size' + j;
											document.getElementById('quadrant' + i).id		=	'quadrant' + j;
											document.getElementById('quadrant' + j).name	=	'quadrant' + j;
											
											document.getElementById('consistency' + i).id	=	'consistency' + j;
											document.getElementById('consistency' + j).name=	'consistency' + j;											
											
											document.getElementById('mobility' + i).id	=	'mobility' + j;
											document.getElementById('mobility' + j).name=	'mobility' + j;			
											
											document.getElementById('skin' + i).id	=	'skin' + j;
											document.getElementById('skin' + j).name=	'skin' + j;				
											
											document.getElementById('remarks' + i).id	=	'remarks' + j;
											document.getElementById('remarks' + j).name=	'remarks' + j;				
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'rightbreastDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromLeftBreastTable(event.target.id)};
										}(i));
									}
									document.getElementById('organLeftBreastTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('organLeftBreastTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromLeftBreastTable(event.target.id)};
							}
						}
					});
			}
			
			
			function hideOrganHeadNeckTbl(){
				if(document.getElementById("organHeadNeck").checked == true){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("headNeckglobaltbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
				}
			}
			
			function hideOrganBoneSoftTbl(){
				if(document.getElementById("organBoneSoft").checked == true){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organBoneSoftTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
				}
			}
			
			function hideOrganGenitoUrinaryTbl(){
				if(document.getElementById("organGenitoUrinary").checked == true){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organGenitoTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
					document.getElementById("organPerRectalTbl").style			=	"table-row";
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("organGenitoTbl").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style				=	"display:none";
				}
			}
			
			function hideOrganGastroTbl(){
				if(document.getElementById("organGastro").checked == true){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organGastroTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
					document.getElementById("organPerRectalTbl").style			=	"table-row";
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("organGastroTbl").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style				=	"display:none";
				}
			}
			
			function hideGlobalOrganThoracicTbl(){
				if(document.getElementById("globalOrganThoracic").checked == true){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organThoracicTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
					
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
					
				}
			}
			
			function hideDiagnosisPlanTbl(){
				if(document.getElementById("diagnosisplan").checked == true){
					document.getElementById("diagnosticreferals").style			=	"table-row";
				}else{
					document.getElementById("diagnosticreferals").style			=	"display:none";
				}
			}
			
			function hideMainDiagnosticTbl(){
				if(document.getElementById("mainDiagnostic").checked == 1){
					document.getElementById("mainDiagnosticTbl").style		=	"table-row";
				}else{
						document.getElementById("mainDiagnosticTbl").style		=	"display:none";
				}
			}
			function displayImagingxray(){
				if(document.getElementById("imagingxray").checked == 1){
					document.getElementById("imagingxraytext").style		=	"table-row";
				}else{
					document.getElementById("imagingxraytext").style		=	"display:none";
				}
			}
			function displayImagingultrasound(){
				if(document.getElementById("imagingultrasound").checked == 1){
					document.getElementById("imagingultrasoundtext").style		=	"table-row";
				}else{
					document.getElementById("imagingultrasoundtext").style		=	"display:none";
				}
			}
			function displayImagingctscan(){
				if(document.getElementById("imagingctscan").checked == 1){
					document.getElementById("imagingctscantext").style		=	"table-row";
				}else{
					document.getElementById("imagingctscantext").style		=	"display:none";
				}
			}
			function displayImagingmri(){
				if(document.getElementById("imagingmri").checked == 1){
					document.getElementById("imagingmritext").style		=	"table-row";
				}else{
					document.getElementById("imagingmritext").style		=	"display:none";
				}
			}
			function displayImagingpetctscan(){
				if(document.getElementById("imagingpetctscan").checked == 1){
					document.getElementById("imagingpetctscantext").style		=	"table-row";
				}else{
					document.getElementById("imagingpetctscantext").style		=	"display:none";
				}
			}
			function displayImagingspectctscan(){
				if(document.getElementById("imagingspectctscan").checked == 1){
					document.getElementById("imagingspectctscantext").style		=	"table-row";
				}else{
					document.getElementById("imagingspectctscantext").style		=	"display:none";
				}
			}
			function displayImagingfinac(){
				if(document.getElementById("imagingfinac").checked == 1){
					document.getElementById("imagingfinactext").style		=	"table-row";
				}else{
					document.getElementById("imagingfinactext").style		=	"display:none";
				}
			}
			function displayImagingbiopsy(){
				if(document.getElementById("imagingbiopsy").checked == 1){
					document.getElementById("imagingbiopsytext").style		=	"table-row";
				}else{
					document.getElementById("imagingbiopsytext").style		=	"display:none";
				}
			}
			function displayImagingcdforreview(){
				if(document.getElementById("imagingcdforreview").checked == 1){
					document.getElementById("imagingcdforreviewtext").style		=	"table-row";
				}else{
					document.getElementById("imagingcdforreviewtext").style		=	"display:none";
				}
			}
			function displayCytology(){
				if(document.getElementById("cytology").checked == 1){
					document.getElementById("cytologytext").style		=	"table-row";
				}else{
					document.getElementById("cytologytext").style		=	"display:none";
				}
			}
			function displayBiopsyfnac(){
				if(document.getElementById("biopsyfnac").checked == 1){
					document.getElementById("biopsyfnactext").style		=	"table-row";
				}else{
					document.getElementById("biopsyfnactext").style		=	"display:none";
				}
			}
			function displaySugarprofile(){
				if(document.getElementById("sugarprofile").checked == 1){
					document.getElementById("sugarprofiletext").style		=	"table-row";
				}else{
					document.getElementById("sugarprofiletext").style		=	"display:none";
				}
			}
			function displayBloodgases(){
				if(document.getElementById("bloodgases").checked == 1){
					document.getElementById("bloodgasestext").style		=	"table-row";
				}else{
					document.getElementById("bloodgasestext").style		=	"display:none";
				}
			}
			function displayBiochemicaltests(){
				if(document.getElementById("biochemicaltests").checked == 1){
					document.getElementById("biochemicalteststext").style		=	"table-row";
				}else{
					document.getElementById("biochemicalteststext").style		=	"display:none";
				}
			}
			function displayTumourmarkers(){
				if(document.getElementById("tumourmarkers").checked == 1){
					document.getElementById("tumourmarkerstext").style		=	"table-row";
				}else{
					document.getElementById("tumourmarkerstext").style		=	"display:none";
				}
			}
			function displayDruglevels(){
				if(document.getElementById("druglevelsestimation").checked == 1){
					document.getElementById("druglevelsestimationtext").style		=	"table-row";
				}else{
					document.getElementById("druglevelsestimationtext").style		=	"display:none";
				}
			}
			function displayCytogenetics(){
				if(document.getElementById("cytogenetics").checked == 1){
					document.getElementById("cytogeneticstext").style		=	"table-row";
				}else{
					document.getElementById("cytogeneticstext").style		=	"display:none";
				}
			}
			function displayScopies(){
				if(document.getElementById("scopies").checked == 1){
					document.getElementById("scopiestext").style		=	"table-row";
				}else{
					document.getElementById("scopiestext").style		=	"display:none";
				}
			}
			function displayAnyother(){
				if(document.getElementById("anyotherinves").checked == 1){
					document.getElementById("anyotherinvestext").style		=	"table-row";
				}else{
					document.getElementById("anyotherinvestext").style		=	"display:none";
				}
			}
			
			function getDisplayTable(value){
				
				if(value=="1001"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("headNeckglobaltbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					document.getElementById("headneckremarks").style				=	"table-row";
					
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style			=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style			=	"display:none";
					document.getElementById("organBoneSoftTbl").style				=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style				=	"display:none";
					document.getElementById("neurologicalTbl").style				=	"display:none";
					document.getElementById("breastorganLeft").style				=	"display:none";
					document.getElementById("breastorganRight").style				=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					
					
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
				}else if(value=="1002"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organBoneSoftTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
					document.getElementById("bonesofttblremarks").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("breastorganLeft").style				=	"display:none";
					document.getElementById("breastorganRight").style				=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style			=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
					
				}else if(value=="1003"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organGastroTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style			=	"table-row";
					document.getElementById("organPerRectalTbl").style			=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					document.getElementById("perabdominremarks").style				=	"table-row";
					document.getElementById("perrectalremarks").style				=	"table-row";
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
				}else if(value=="1004"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("organGenitoPerRectalTbl").style	=	"table-row";
					document.getElementById("organGenitoVaginalTbl").style		=	"table-row";
					document.getElementById("organGenitoTbl").style				=	"table-row";
					document.getElementById("regionallyremarks").style			=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					
					document.getElementById("perabdominextremarks").style			=	"table-row";
					document.getElementById("organgenitoperrectalremarks").style	=	"table-row";
					document.getElementById("pervaginalremarks").style				=	"table-row";
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
				}else if(value=="1005"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("organThoracicTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					document.getElementById("thoracicremarks").style				=	"table-row";
					
					
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
				}else if(value=="1006"){
					
					document.getElementById("breatstatus").style			 	=	"table-row";
					document.getElementById("breastorganLeft").style			=	"table-row";
					document.getElementById("breastorganRight").style			=	"table-row";
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					document.getElementById("leftbreastremarks").style			=	"table-row";
					document.getElementById("rightbreastremarks").style			=	"table-row";
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("regionallyremarks").style				=	"display:none";

					
				}
				else if(value=="1008"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("luchemiasglobaltbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("luchemiastblremarks").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("neurologicalremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
					
				}else if(value=="1009"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("neurologicalTbl").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("neurologicalremarks").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
					
				}else if(value=="1010"){
					document.getElementById("regionallymphodal").style			=	"table-row";
					document.getElementById("gynaecologyTable").style			=	"table-row";
					document.getElementById("systemicExaTable").style				=	"table-row";
					document.getElementById("organGastroTbl").style				=	"table-row";
					document.getElementById("gynaecologyremarks").style				=	"table-row";
					document.getElementById("regionallyremarks").style				=	"table-row";
					document.getElementById("systemicExaRemarks").style				=	"table-row";
					document.getElementById("perabdominremarks").style				=	"table-row";
					
					
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("organGenitoTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style	=	"display:none";
					document.getElementById("organBoneSoftTbl").style			=	"display:none";
					document.getElementById("pediatricglobaltbl").style			=	"display:none";
					document.getElementById("luchemiasglobaltbl").style			=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style			=	"display:none";
					document.getElementById("breastorganRight").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style		=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					
					
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style	=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style			=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
					
					
				}else{
					document.getElementById("regionallymphodal").style			=	"display:none";
					document.getElementById("systemicExaTable").style				=	"display:none";
					document.getElementById("organThoracicTbl").style			=	"display:none";
					document.getElementById("genitalGayneocologyTbl").style			=	"display:none";
					document.getElementById("organGastroTbl").style				=	"display:none";
					document.getElementById("organPerRectalTbl").style			=	"display:none";
					document.getElementById("organGenitoPerRectalTbl").style			=	"display:none";
					document.getElementById("organBoneSoftTbl").style				=	"display:none";
					document.getElementById("pediatricglobaltbl").style				=	"display:none";
					document.getElementById("luchemiasglobaltbl").style				=	"display:none";
					document.getElementById("neurologicalTbl").style			=	"display:none";
					document.getElementById("breastorganRight").style				=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style			=	"display:none";
					document.getElementById("organGenitoVaginalTbl").style			=	"display:none";
					document.getElementById("headNeckglobaltbl").style			=	"display:none";
					document.getElementById("breastorganLeft").style				=	"display:none";
					document.getElementById("gynaecologyTable").style			=	"display:none";
					document.getElementById("organGenitoTbl").style			=	"display:none";
					
					
					document.getElementById("regionallyremarks").style				=	"display:none";
					document.getElementById("gynaecologyremarks").style				=	"display:none";
					document.getElementById("systemicExaRemarks").style				=	"display:none";
					document.getElementById("perabdominremarks").style				=	"display:none";
					document.getElementById("neurologicalremarks").style				=	"display:none";
					document.getElementById("luchemiastblremarks").style				="display:none";
					document.getElementById("thoracicremarks").style				=	"display:none";
					document.getElementById("perabdominextremarks").style			=	"display:none";
					document.getElementById("organgenitoperrectalremarks").style				=	"display:none";
					document.getElementById("pervaginalremarks").style				=	"display:none";
					document.getElementById("perrectalremarks").style				="display:none";
					document.getElementById("bonesofttblremarks").style				=	"display:none";
					document.getElementById("headneckremarks").style				=	"display:none";
					document.getElementById("breatstatus").style				=	"display:none";
					document.getElementById("leftbreastremarks").style			=	"display:none";
					document.getElementById("rightbreastremarks").style			=	"display:none";
				}
				
			}
			function hideOrganLeftBreastTable(){
				if(document.getElementById("organleftbreast").checked == 1){
					document.getElementById("leftbreastorgan").style		=	"table-row";
				}else{
					document.getElementById("leftbreastorgan").style		=	"display:none";
				}
			}
			function hideLeftBreastAbnormalTbl(){
				if(document.getElementById("leftbreastabnormal").checked == 1){
					document.getElementById("leftbreastnormal").checked	=	0;
					document.getElementById("leftBreastAbnormalTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastAbnormalTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastNormalTbl(){
				if(document.getElementById("leftbreastnormal").checked == 1){
					document.getElementById("leftbreastabnormal").checked	=	0;
					document.getElementById("leftBreastAbnormalTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastPainTbl(){
				if(document.getElementById("leftbreastpain").checked == 1){
					document.getElementById("leftBreastPainTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastPainTbl").style		=	"display:none";
				}
			}
			function hideLeftCyclical(){
				if(document.getElementById("leftbreastcyclical").checked == 1){
					document.getElementById("leftbreastnoncyclical").checked = 0;
					document.getElementById("leftBreastPainNoncyclicTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastNoncyclicTbl(){
				if(document.getElementById("leftbreastnoncyclical").checked == 1){
					document.getElementById("leftbreastcyclical").checked = 0;
					document.getElementById("leftBreastPainNoncyclicTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastPainNoncyclicTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastNippleTbl(){
				if(document.getElementById("leftbreastnipple").checked == 1){
					document.getElementById("leftBreastNippleTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastNippleTbl").style		=	"display:none";
				}
			}
			function hideNippleLeftTbl(){
				if(document.getElementById("leftbreastnipple").checked == 1){
					document.getElementById("leftBreastNippleTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastNippleTbl").style		=	"display:none";
				}
			}
			
			function hideLeftBreastNippleDischargeTbl(){
				if(document.getElementById("leftbreastnipple").checked == 1){
					document.getElementById("leftBreastNippleDischargeTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastNippleDischargeTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastSingleFreeTextTbl(){
				if(document.getElementById("leftbreastsingle").checked == 1){
					document.getElementById("leftbreastsingletextremarks").style		=	"table-row";
				}else{
					document.getElementById("leftbreastsingletextremarks").style		=	"display:none";
				}
			}
			function hideRightBreastSingleFreeTextTbl(){
				if(document.getElementById("rightbreastsingle").checked == 1){
					document.getElementById("rightbreastsingletextremarks").style		=	"table-row";
				}else{
					document.getElementById("rightbreastsingletextremarks").style		=	"display:none";
				}
			}
			function hideRightBreastMultipleFreeTextTbl (){
				if(document.getElementById("rightbreastmultiple").checked == 1){
					document.getElementById("rightbreastmultipletextremarks").style		=	"table-row";
				}else{
					document.getElementById("rightbreastmultipletextremarks").style		=	"display:none";
				}
			}
			function hideLeftBreastMultipleFreeTextTbl (){
				if(document.getElementById("leftbreastmultiple").checked == 1){
					document.getElementById("leftbreastmultipletextremarks").style		=	"table-row";
				}else{
					document.getElementById("leftbreastmultipletextremarks").style		=	"display:none";
				}
			}
			function hideRightregtext(){
				if(document.getElementById("rightbreastregothers").checked == 1){
					document.getElementById("rightbreastregotherstext").style		=	"table-row";
				}else{
					document.getElementById("rightbreastregotherstext").style		=	"display:none";
				}
			}
			function hideLeftOtherstext(){
				if(document.getElementById("leftbreastothers").checked == 1){
					document.getElementById("leftbreastregothremarks").style		=	"table-row";
				}else{
					document.getElementById("leftbreastregothremarks").style		=	"display:none";
				}
			}
			function hideLeftBreastregionalNodesTbl1(){
				if(document.getElementById("leftbreastnodesNo").checked == 1){
					document.getElementById("leftbreastnodesyes").checked = 0;
					document.getElementById("leftBreastNodesTbl").style		=	"display:none";
				}
			}
			function hideLeftBreastregionalNodesTbl(){
				if(document.getElementById("leftbreastnodesyes").checked == 1){
					document.getElementById("leftbreastnodesNo").checked = 0;
					document.getElementById("leftBreastNodesTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastNodesTbl").style		=	"display:none";
				}
			}
			function hideOrganLeftAxilaTbl(){
				if(document.getElementById("leftbreastaxila").checked == 1){
					document.getElementById("leftBreastAxilaTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastAxilaTbl").style		=	"display:none";
				}
			}
			function hideOrganLeftSupramicularTbl(){
				if(document.getElementById("leftbreastsupramicular").checked == 1){
					document.getElementById("leftBreastSupraTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastSupraTbl").style		=	"display:none";
				}
				
			}
			function hideOrganLeftCervicalTbl(){
				if(document.getElementById("leftbreastcervical").checked == 1){
					document.getElementById("leftBreastCervicalTbl").style		=	"table-row";
				}else{
					document.getElementById("leftBreastCervicalTbl").style		=	"display:none";
				}
				
			}
			function hideOrganLeftMammyTbl(){
				if(document.getElementById("leftbreastmammay").checked == 1){
					document.getElementById("leftbreastmammaytbl").style		=	"table-row";
				}else{
					document.getElementById("leftbreastmammaytbl").style		=	"display:none";
				}
				
			}
			
			function hideOrganRightBreastTable(){
				if(document.getElementById("organrightbreast").checked == 1){
					document.getElementById("rightbreastOrgan").style		=	"table-row";
				}else{
					document.getElementById("rightbreastOrgan").style		=	"display:none";
				}
			}
			function hideRightBreastNormalTbl(){
				if(document.getElementById("rightbreastnormal").checked == 1){
					document.getElementById("rightbreastabnormal").checked = 0;
					document.getElementById("rightBreastAbnormalTbl").style		=	"display:none";
				}
			}
			function hideRightBreastAbnormalTbl(){
				if(document.getElementById("rightbreastabnormal").checked == 1){
					document.getElementById("rightbreastnormal").checked = 0;
					document.getElementById("rightBreastAbnormalTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastAbnormalTbl").style		=	"display:none";
				}
			}
			function hideRightBreastPainTbl(){
				if(document.getElementById("rightbreastpain").checked == 1){
					document.getElementById("rightBreastPainTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastPainTbl").style		=	"display:none";
				}
			}
			function hideRightBreastNoncyclicTbl1(){
				if(document.getElementById("rightbreastcyclical").checked == 1){
					document.getElementById("rightbreastnoncyclical").checked = 0;
					document.getElementById("rightBreastPainNoncyclicTbl").style		=	"display:none";
				}
			}
			function hideRightBreastNoncyclicTbl(){
				if(document.getElementById("rightbreastnoncyclical").checked == 1){
					document.getElementById("rightbreastcyclical").checked = 0;
					document.getElementById("rightBreastPainNoncyclicTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastPainNoncyclicTbl").style		=	"display:none";
				}
			}
			function hideRightBreastNippleTbl(){
				if(document.getElementById("rightbreastnipple").checked == 1){
					document.getElementById("rightBreastNippleTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastNippleTbl").style		=	"display:none";
				}
			}
			
			function hideRightBreastNippleDischargeTbl(){
				if(document.getElementById("rightbreastnipple").checked == 1){
					document.getElementById("rightBreastNippleDischargeTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastNippleDischargeTbl").style		=	"display:none";
				}
			}
			function hideRightBreastregionalNodesTbl1(){
				if(document.getElementById("rightbreastnodesNo").checked == 1){
					document.getElementById("rightbreastnodesyes").checked = 0;
					document.getElementById("rightBreastNodesTbl").style		=	"display:none";
				}
			}
			function hideRightBreastregionalNodesTbl(){
				if(document.getElementById("rightbreastnodesyes").checked == 1){
					document.getElementById("rightbreastnodesNo").checked = 0;
					document.getElementById("rightBreastNodesTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastNodesTbl").style		=	"display:none";
				}
			}
			function hideOrganRightAxilaTbl(){
				if(document.getElementById("rightbreastaxila").checked == 1){
					document.getElementById("rightBreastAxilaTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastAxilaTbl").style		=	"display:none";
				}
			}
			function hideOrganRightSupramicularTbl(){
				if(document.getElementById("rightbreastsupramicular").checked == 1){
					document.getElementById("rightBreastSupraTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastSupraTbl").style		=	"display:none";
				}
				
			}
			function hideOrganRightCervicalTbl(){
				if(document.getElementById("rightbreastcervical").checked == 1){
					document.getElementById("rightBreastCervicalTbl").style		=	"table-row";
				}else{
					document.getElementById("rightBreastCervicalTbl").style		=	"display:none";
				}
				
			}
			function hideOrganRightMammyTbl(){
				if(document.getElementById("rightbreastmammay").checked == 1){
					document.getElementById("rightbreastmammaytbl").style		=	"table-row";
				}else{
					document.getElementById("rightbreastmammaytbl").style		=	"display:none";
				}
				
			}
			
		function getIcdByDesc(str,name)	{
				fieldName			=	name;
				var icdcode	 			= 	str;
				xmlHttp					=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url       	 	=   "ajaxAction.do?dispatch=getIcdByDesc&payerId="+icdcode;
					xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
		
			function hidelumpLeftTbl(){
				if(document.getElementById("leftbreastlump").checked == 1){
					document.getElementById("lumpLeftBreastAddRowTbl").style		=	"table-row";
					document.getElementById("lumpLeftBreastTbl").style		=	"table-row";
					document.getElementById('addLLR').style				=	'table-row';
					
					if(ll==0){
						ll=1;
						document.getElementById("lumpLeftBreastTblLength").value	=	0;	
						addRowToLumpLeftBreastable();					
					}
				}else{
					ll=0;
					if(document.getElementById("lumpLeftBreastTblLength").value>0){
						var table	=	document.getElementById("lumpLeftBreastTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("lumpLeftBreastAddRowTbl").style		=	"display:none";
					document.getElementById("lumpLeftBreastTbl").style		=	"display:none";
					document.getElementById("lumpLeftBreastTblLength").value	=	0;
					document.getElementById('addLLR').style				=	'display:none';
				}
			}
			
			function addRowToLumpLeftBreastable() {
				var mlastRow=document.getElementById('lumpLeftBreastTbl').rows.length-1;
				var tbl = document.getElementById('lumpLeftBreastTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('SIze');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Quadrant');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Consistency');
					cell3.appendChild(textNode);
					
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Mobility');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Skin');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Nipple Areolar Complex');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Remarks');
					cell7.appendChild(textNode);
					
					var cell10 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('lumpLeftBreastTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type="text";
					el1h.id="leftlumpsize"+ iteration;
					el1h.name="leftlumpsize"+ iteration;
					el1h.size		=	'3';
					el1h.maxLength	=	10;
					el1h.className	=	"input_field_text validate[optional,custom[onlyNumberSpCross]]";	
					el1h.value="";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organLeftBreastLumpId' + iteration;
					el2h.id = 'organLeftBreastLumpId' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.id="leftlumpquadrant"+ iteration;
					el2.name="leftlumpquadrant"+ iteration;
					
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="UOQ"; 
					objOption1.value="UOQ";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LOQ"; 
					objOption2.value="LOQ";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="UIQ"; 
					objOption3.value="UIQ";
					el2.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="LIQ"; 
					objOption4.value="LIQ";
					el2.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="CENTRAL"; 
					objOption5.value="CENTRAL";
					el2.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="UQ"; 
					objOption6.value="UQ";
					el2.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="LQ"; 
					objOption7.value="LQ";
					el2.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="OQ"; 
					objOption8.value="OQ";
					el2.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="IQ"; 
					objOption9.value="IQ";
					el2.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="ALL"; 
					objOption10.value="ALL";
					el2.options.add(objOption10)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="leftlumpconsistency"+ iteration;
					el3.name="leftlumpconsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="leftlumpmobility"+ iteration;
					el4.name="leftlumpmobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREELY MOBILE"; 
					objOption1.value="FREELY MOBILE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED TO MUSCLE"; 
					objOption3.value="FIXED TO MUSCLE";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="FIXED TO CHEST WALL"; 
					objOption4.value="FIXED TO CHEST WALL";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="leftlumpskin"+ iteration;
					el5.name="leftlumpskin"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el5.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="TEETHERED"; 
					objOption2.value="TEETHERED";
					el5.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el5.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PEAU_D'ORANGE-LOCALIZED "; 
					objOption4.value="PEAUDORANGE-LOCALIZED";
					el5.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="PEAU_D'ORANGE-EXTENSIVE"; 
					objOption5.value="PEAUDORANGE-EXTENSIVE";
					el5.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="ULCERATED"; 
					objOption6.value="ULCERATED";
					el5.options.add(objOption6)
					cell5.appendChild(el5);	
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.id="leftlumpnipplecomplex"+ iteration;
					el6.name="leftlumpnipplecomplex"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el6.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RETRACTED"; 
					objOption2.value="RETRACTED";
					el6.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el6.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PAGETS"; 
					objOption4.value="PAGETS";
					el6.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="DESTROYED "; 
					objOption5.value="DESTROYED ";
					el6.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="THICKENED"; 
					objOption6.value="THICKENED ";
					el6.options.add(objOption6)
					cell6.appendChild(el6);	
					
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('textarea');
					el7.type="text";
					el7.id="leftlumpremarks"+ iteration;
					el7.name="leftlumpremarks"+ iteration;
					el7.cols = 8;
					el7.rows = 2;
					el7.style.width ='178px';
					el7.style.height= '27px';
					el7.style.overflow="auto";
					el7.setAttribute('class','input_field_color');
					cell7.appendChild(el7);	
					
					
					var cell11 = row.insertCell(8);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'leftlumpDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromLumpLeftBreastTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromLumpLeftBreastTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('lumpLeftBreastTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("lumpLeftBreastTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('leftlumpsize' + i).id				=	'leftlumpsize' + j;
											document.getElementById('leftlumpsize' + j).name			=	'leftlumpsize' + j;
											document.getElementById('leftlumpquadrant' + i).id		=	'leftlumpquadrant' + j;
											document.getElementById('leftlumpquadrant' + j).name	=	'leftlumpquadrant' + j;
											
											document.getElementById('leftlumpconsistency' + i).id	=	'leftlumpconsistency' + j;
											document.getElementById('leftlumpconsistency' + j).name=	'leftlumpconsistency' + j;											
											
											document.getElementById('leftlumpmobility' + i).id	=	'leftlumpmobility' + j;
											document.getElementById('leftlumpmobility' + j).name=	'leftlumpmobility' + j;			
											
											document.getElementById('leftlumpskin' + i).id	=	'leftlumpskin' + j;
											document.getElementById('leftlumpskin' + j).name=	'leftlumpskin' + j;				
											
											document.getElementById('leftlumpnipplecomplex' + i).id	=	'leftlumpnipplecomplex' + j;
											document.getElementById('leftlumpnipplecomplex' + j).name=	'leftlumpnipplecomplex' + j;				
											
											document.getElementById('leftlumpremarks' + i).id	=	'leftlumpremarks' + j;
											document.getElementById('leftlumpremarks' + j).name=	'leftlumpremarks' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'leftlumpDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromLumpLeftBreastTable(event.target.id)};
										}(i));
									}
									document.getElementById('lumpLeftBreastTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('lumpLeftBreastTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromLumpLeftBreastTable(event.target.id)};
							}
						}
					});
			}
			var cc	=	0;
			
			function hidelumpRightTbl(){
				if(document.getElementById("rightbreastLump").checked == 1){
					document.getElementById("lumpRightBreastAddRowTbl").style		=	"table-row";
					document.getElementById("lumpRightBreastTbl").style		=	"table-row";
					
					document.getElementById('addLRR').style				=	'table-row';
					if(lr==0){
						lr=1;
						document.getElementById("lumpRightBreastTblLength").value	=	0;	
						addRowToLumpRightBreastable();					
					}
				}else{
					lr=0;
					if(document.getElementById("lumpRightBreastTblLength").value>0){
						var table	=	document.getElementById("lumpRightBreastTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("lumpRightBreastAddRowTbl").style		=	"display:none";
					document.getElementById("lumpRightBreastTbl").style		=	"display:none";
					document.getElementById("lumpRightBreastTblLength").value	=	0;
					document.getElementById('addLRR').style				=	'display:none';
				}
			}
			
			function addRowToLumpRightBreastable() {
				var mlastRow=document.getElementById('lumpRightBreastTbl').rows.length-1;
				var tbl = document.getElementById('lumpRightBreastTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('SIze');
					cell1.appendChild(textNode);
					
					
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Quadrant');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Consistency');
					cell3.appendChild(textNode);
					
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Mobility');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Skin');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('NIPPLE AREOLAR COMPLEX');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Remarks');
					cell7.appendChild(textNode);
					
					var cell10 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('lumpRightBreastTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type="text";
					el1h.id="lumpRightSize"+ iteration;
					el1h.name="lumpRightSize"+ iteration;
					el1h.size		=	'3';
					el1h.maxLength	=	10;
					el1h.className	=	"input_field_text validate[optional,custom[onlyNumberSpCross]]";
					el1h.value="";
					cell1.appendChild(el1h);					
					
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organRightBreastLumpId' + iteration;
					el2h.id = 'organRightBreastLumpId' + iteration;
					cell1.appendChild(el2h);
					
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.id="lumpRightQuadrant"+ iteration;
					el2.name="lumpRightQuadrant"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="UOQ"; 
					objOption1.value="UOQ";
					el2.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="LOQ"; 
					objOption2.value="LOQ";
					el2.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="UIQ"; 
					objOption3.value="UIQ";
					el2.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="LIQ"; 
					objOption4.value="LIQ";
					el2.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="CENTRAL"; 
					objOption5.value="CENTRAL";
					el2.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="UQ"; 
					objOption6.value="UQ";
					el2.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="LQ"; 
					objOption7.value="LQ";
					el2.options.add(objOption7)
					var objOption8 = document.createElement('option') ;  
					objOption8.text="OQ"; 
					objOption8.value="OQ";
					el2.options.add(objOption8)
					var objOption9 = document.createElement('option') ;  
					objOption9.text="IQ"; 
					objOption9.value="IQ";
					el2.options.add(objOption9)
					var objOption10 = document.createElement('option') ;  
					objOption10.text="ALL"; 
					objOption10.value="ALL";
					el2.options.add(objOption10)
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="lumpRightConsistency"+ iteration;
					el3.name="lumpRightConsistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="lumpRightMobility"+ iteration;
					el4.name="lumpRightMobility"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREELY MOBILE"; 
					objOption1.value="FREELY MOBILE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RESTRICTED"; 
					objOption2.value="RESTRICTED";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="FIXED TO MUSCLE"; 
					objOption3.value="FIXED TO MUSCLE";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="FIXED TO CHEST WALL"; 
					objOption4.value="FIXED TO CHEST WALL";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="lumpRightSkin"+ iteration;
					el5.name="lumpRightSkin"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el5.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="TEETHERED"; 
					objOption2.value="TEETHERED";
					el5.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el5.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PEAU D ORANGE-LOCALISED"; 
					objOption4.value="PEAU D ORANGE-LOCALISED";
					el5.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="PEAU D ORANGE-EXTENSION"; 
					objOption5.value="PEAU D ORANGE-EXTENSION";
					el5.options.add(objOption5)
					cell5.appendChild(el5);	
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.id="lumpRightNipplecomplex"+ iteration;
					el6.name="lumpRightNipplecomplex"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREE"; 
					objOption1.value="FREE";
					el6.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="RETRACTED"; 
					objOption2.value="RETRACTED";
					el6.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATED"; 
					objOption3.value="INFILTRATED";
					el6.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="PAGETS"; 
					objOption4.value="PAGETS";
					el6.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="DESTROYED "; 
					objOption5.value="DESTROYED ";
					el6.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="THICKENED"; 
					objOption6.value="THICKENED ";
					el6.options.add(objOption6)
					cell6.appendChild(el6);	
					
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('textarea');
					el7.type="text";
					el7.id="lumpRightRemarks"+ iteration;
					el7.name="lumpRightRemarks"+ iteration;
					el7.cols = 8;
					el7.rows = 2;
					el7.style.width ='178px';
					el7.style.height= '27px';
					el7.style.overflow="auto";
					el7.setAttribute('class','input_field_color');
					cell7.appendChild(el7);	
					
					
					var cell11 = row.insertCell(8);
					var el11h = document.createElement('img');
					el11h.id = iteration;
					el11h.name = 'lumpRightbreastDel'+iteration;
					el11h.src="images/delete.png";
					el11h.onclick = function(event){deleteRecordFromLumpRightBreastTable(event.target.id)};
					cell11.appendChild(el11h);
				}
			}
			function deleteRecordFromLumpRightBreastTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('lumpRightBreastTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("lumpRightBreastTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('lumpRightSize' + i).id				=	'lumpRightSize' + j;
											document.getElementById('lumpRightSize' + j).name			=	'lumpRightSize' + j;
											document.getElementById('lumpRightQuadrant' + i).id		=	'lumpRightQuadrant' + j;
											document.getElementById('lumpRightQuadrant' + j).name	=	'lumpRightQuadrant' + j;
											
											document.getElementById('lumpRightConsistency' + i).id	=	'lumpRightConsistency' + j;
											document.getElementById('lumpRightConsistency' + j).name=	'lumpRightConsistency' + j;											
											
											document.getElementById('lumpRightMobility' + i).id	=	'lumpRightMobility' + j;
											document.getElementById('lumpRightMobility' + j).name=	'lumpRightMobility' + j;			
											
											document.getElementById('lumpRightSkin' + i).id	=	'lumpRightSkin' + j;
											document.getElementById('lumpRightSkin' + j).name=	'lumpRightSkin' + j;				
											
											document.getElementById('lumpRightNipplecomplex' + i).id	=	'lumpRightNipplecomplex' + j;
											document.getElementById('lumpRightNipplecomplex' + j).name=	'lumpRightNipplecomplex' + j;				
											
											document.getElementById('lumpRightRemarks' + i).id	=	'lumpRightRemarks' + j;
											document.getElementById('lumpRightRemarks' + j).name=	'lumpRightRemarks' + j;		
											
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'rightbreastDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromLumpRightBreastTable(event.target.id)};
										}(i));
									}
									document.getElementById('lumpRightBreastTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('lumpRightBreastTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromLumpRightBreastTable(event.target.id)};
							}
						}
					});
			}
			
			
		function hideInvesTreatTbl(){
				if(document.getElementById("investreat").checked == true){
					document.getElementById("invesTreatTbl").style			=	"table-row";
					document.getElementById('addIT').style					=	'table-row';
					if(it==0){
						it=1;
						document.getElementById("invesTreatTblLength").value	=	0;	
						addRowToInvesTreatTbl();					
					}					
				}else{					
					it=0;
					if(document.getElementById("invesTreatTblLength").value>0){
						var table	=	document.getElementById("invesTreatTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("invesTreatTbl").style			=	"display:none";
					document.getElementById("invesTreatTblLength").value	=	0;
					document.getElementById('addIT').style					=	'display:none';
				}
			}
			function addRowToInvesTreatTbl(){
				var mlastRow=document.getElementById('invesTreatTbl').rows.length-1;
				var tbl = document.getElementById('invesTreatTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Investigation');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Report Date');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Impression/Significant Findings');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Delete');
					cell4.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('invesTreatTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);					
					cell0.appendChild(textNode);					
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('textarea');
					el1.type="text";
					el1.id="investigation"+ iteration;
					el1.name="investigation"+ iteration;
					el1.value="";
					el1.style.width ='178px';
					el1.style.height= '27px';
					el1.style.overflow="auto";
					el1.cols= 20;
					el1.style.overflow="auto";
					cell1.appendChild(el1);	
					var el1h1 = document.createElement('input');
					el1h1.type = 'hidden';
					el1h1.name = 'jointPatientInvestigationId' + iteration;
					el1h1.id = 'jointPatientInvestigationId' + iteration;
					cell1.appendChild(el1);
					cell1.appendChild(el1h1);
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type="text";
					el2.id="reportdate"+ iteration;
					el2.name="reportdate"+ iteration;
					el2.value="";
					el2.setAttribute('class','input_field_medium validate[required]');
					
					cell2.appendChild(el2);	
					
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('textarea');
					el3.type="text";
					el3.id="impression"+ iteration;
					el3.name="impression"+ iteration;
					el3.value="";
					el3.style.width ='178px';
					el3.style.height= '27px';
					el3.style.overflow="auto";
					el3.cols= 20;
					el3.style.overflow="auto";
					cell3.appendChild(el3);	
					
					
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('img');
					el4h.id = iteration;
					el4h.name = 'investreatDel'+iteration;
					el4h.src="images/delete.png";
					el4h.onclick = function(event){deleteRecordFromInvestTreatTable(event.target.id)};
					cell4.appendChild(el4h);
					mycalendar(iteration);
					
				}
			}
			function deleteRecordFromInvestTreatTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('invesTreatTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("invesTreatTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('investigation' + i).id		=	'investigation' + j;
											document.getElementById('investigation' + j).name	=	'investigation' + j;
											
											
											document.getElementById('reportdate' + i).id		=	'reportdate' + j;
											document.getElementById('reportdate' + j).name	=	'reportdate' + j;
											
											document.getElementById('impression' + i).id		=	'impression' + j;
											document.getElementById('impression' + j).name	=	'impression' + j;
											
											
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'investreatDel' + j;
											document.getElementById(j).onclick					=	function(event){deleteRecordFromInvestTreatTable(event.target.id)};
										}(i));
									}
									document.getElementById('invesTreatTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('invesTreatTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromInvestTreatTable(event.target.id)};
							}
						}
					});
			}
			
			function hidePriorTreatTbl(){
				if(document.getElementById("priortreat").checked == true){
					document.getElementById("priorTreatTbl").style			=	"table-row";
					document.getElementById('addPT').style					=	'table-row';
					if(to==0){
						to=1;
						document.getElementById("priorTreatTblLength").value	=	0;	
						addRowToPriorTreatTbl();					
					}					
				}else{					
					to=0;
					if(document.getElementById("priorTreatTblLength").value>0){
						var table	=	document.getElementById("priorTreatTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("priorTreatTbl").style			=	"display:none";
					document.getElementById("priorTreatTblLength").value	=	0;
					document.getElementById('addPT').style					=	'display:none';
				}
			}
			function addRowToPriorTreatTbl(){
				var mlastRow=document.getElementById('priorTreatTbl').rows.length-1;
				var tbl = document.getElementById('priorTreatTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Treatment Modality');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Date');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Treatment Details');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Delete');
					cell4.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('priorTreatTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);					
					cell0.appendChild(textNode);					
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('textarea');
					el1.type="text";
					el1.id="priormodality"+ iteration;
					el1.name="priormodality"+ iteration;
					el1.value="";
					el1.style.width ='178px';
					el1.style.height= '27px';
					el1.style.overflow="auto";
					el1.cols= 20;
					el1.style.overflow="auto";
					cell1.appendChild(el1);
					var el1h1 = document.createElement('input');
					el1h1.type = 'hidden';
					el1h1.name = 'jointPriorTreatmentId' + iteration;
					el1h1.id = 'jointPriorTreatmentId' + iteration;
					cell1.appendChild(el1);
					cell1.appendChild(el1h1);	
					
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type="text";
					el2.id="priordate"+ iteration;
					el2.name="priordate"+ iteration;
					el2.value="";
					
					el2.setAttribute('class','input_field_medium validate[required]');
					cell2.appendChild(el2);	
					
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('textarea');
					el3.type="text";
					el3.id="priortreatmentdetails"+ iteration;
					el3.name="priortreatmentdetails"+ iteration;
					el3.value="";
					el3.style.width ='178px';
					el3.style.height= '27px';
					el3.style.overflow="auto";
					el3.cols= 20;
					el3.style.overflow="auto";
					cell3.appendChild(el3);	
					
					
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('img');
					el4h.id = iteration;
					el4h.name = 'priortreatDel'+iteration;
					el4h.src="images/delete.png";
					el4h.onclick = function(event){deleteRecordFromPriorTreatTable(event.target.id)};
					cell4.appendChild(el4h);
					 mycalendar1(iteration);
					
				}
			}
			function deleteRecordFromPriorTreatTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('priorTreatTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("priorTreatTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('priormodality' + i).id		=	'priormodality' + j;
											document.getElementById('priormodality' + j).name	=	'priormodality' + j;
											
											
											document.getElementById('priordate' + i).id		=	'priordate' + j;
											document.getElementById('priordate' + j).name	=	'priordate' + j;
											
											document.getElementById('priortreatmentdetails' + i).id		=	'priortreatmentdetails' + j;
											document.getElementById('priortreatmentdetails' + j).name	=	'priortreatmentdetails' + j;
											
											
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'investreatDel' + j;
											document.getElementById(j).onclick					=	function(event){deleteRecordFromPriorTreatTable(event.target.id)};
										}(i));
									}
									document.getElementById('priorTreatTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('priorTreatTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromPriorTreatTable(event.target.id)};
							}
						}
					});
			}
			function displayExttreat(){
				if(document.getElementById("contitreat").checked == 1){
					document.getElementById("contitreattext").style		=	"table-row";
				}else{
					document.getElementById("contitreattext").style		=	"display:none";
				}
			}
			
				function displayNewtreat(){
				if(document.getElementById("newtreatplan").checked == 1){
					document.getElementById("newtreatplantext").style		=	"table-row";
				}else{
					document.getElementById("newtreatplantext").style		=	"display:none";
				}
			}
			

			function hideCancerTbl1(){
				if(document.getElementById("cancerno").checked == 1){
					document.getElementById("canceryes").checked	=	0;
					document.getElementById("cancertbl").style		=	"display:none";
				}
				
			}
			function hideCancerTbl(){
				if(document.getElementById("canceryes").checked == 1){
					document.getElementById("cancerno").checked	=	0;
					document.getElementById("cancertbl").style		=	"table-row";
				}else{
					document.getElementById("cancertbl").style		=	"display:none";
				}
				
			}
			
			function displayModiftreat(){
				if(document.getElementById("modiftreat").checked == 1){
					document.getElementById("modiftreattext").style		=	"table-row";
				}else{
					document.getElementById("modiftreattext").style		=	"display:none";
				}
			}
			function displayContitreat(){
				if(document.getElementById("contitreat").checked == 1){
					document.getElementById("contitreattext").style		=	"table-row";
				}else{
					document.getElementById("contitreattext").style		=	"display:none";
				}
			}
			function displayTreatstop(){
				if(document.getElementById("treatstop").checked == 1){
					document.getElementById("treatstoptext").style		=	"table-row";
				}else{
					document.getElementById("treatstoptext").style		=	"display:none";
				}
			}
			function displayNotreat(){
				if(document.getElementById("notreat").checked == 1){
					document.getElementById("notreattext").style		=	"table-row";
				}else{
					document.getElementById("notreattext").style		=	"display:none";
				}
			}
			function displayRadical(){
				if(document.getElementById("radicalcurative").checked == 1){
					document.getElementById("radicalcurativetext").style		=	"table-row";
				}else{
					document.getElementById("radicalcurativetext").style		=	"display:none";
				}
			}
			function displayPallia(){
				if(document.getElementById("palliasympto").checked == 1){
					document.getElementById("palliasymptotext").style		=	"table-row";
				}else{
					document.getElementById("palliasymptotext").style		=	"display:none";
				}
			}
			
			function hideHepatomegalyTbl(){
				if(document.getElementById("hepatomegaly").checked == 1){
					document.getElementById("hepatomegalyAbsent").checked=0;
					document.getElementById("luchemiassizeTbl").style		=	"table-row";
				}else{
					document.getElementById("luchemiassizeTbl").style		=	"display:none";
				}
			}
			function hideHepatomegalyTbl1(){
				if(document.getElementById("hepatomegalyAbsent").checked == 1){
					document.getElementById("hepatomegaly").checked=0;
					document.getElementById("luchemiassizeTbl").style		=	"display:none";
				}
			}
			function hideSplemomegalyTbl(){
				if(document.getElementById("splemomegaly").checked == 1){
					document.getElementById("splemomegalyAbsent").checked=0;
					document.getElementById("splemomegalySizeTbl").style		=	"table-row";
				}else{
					document.getElementById("splemomegalySizeTbl").style		=	"display:none";
				}
			}
			function hideSplemomegalyTbl1(){
				if(document.getElementById("splemomegalyAbsent").checked == 1){
					document.getElementById("splemomegaly").checked=0;
					document.getElementById("splemomegalySizeTbl").style		=	"display:none";
				}
			}
			function hideAscites(){
				if(document.getElementById("ascites").checked == 1){
					document.getElementById("ascitesAbsent").checked=0;
				}
			}
			function hideAscites1(){
				if(document.getElementById("ascitesAbsent").checked == 1){
					document.getElementById("ascites").checked=0;
				}
			}
			function displayNotreatComp1(){
				if(document.getElementById("treatcomp").checked == 1){
					document.getElementById("notreatcomptext").value	=	'';
					document.getElementById("notreatcomp").checked	=	0;
					document.getElementById("notreatcomptext").style		=	"display:none";
				}
				
			}
			function displayNotreatComp(){
				if(document.getElementById("notreatcomp").checked == 1){
					document.getElementById("treatcomp").checked	=	0;
					document.getElementById("notreatcomptext").style		=	"table-row";
				}
			}
			
			function hidePediatricTbl(){
				if(document.getElementById("pediatric").checked == true){
					document.getElementById("pediatricTbl").style			=	"table-row";
					document.getElementById('addPRT').style						=	'table-row';
					if(dc==0){
						dc=1;
						document.getElementById("pediatricTblLength").value	=	0;	
						addRowToPediatricTable();					
					}				
				}else{
					dc=0;
					if(document.getElementById("pediatricTblLength").value>0){
						var table	=	document.getElementById("pediatricTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("pediatricTbl").style			=	"display:none";
					document.getElementById("pediatricTblLength").value	=	0;
					document.getElementById('addPRT').style						=	'display:none';					
				}
			}
			
			function addRowToPediatricTable() {
				var mlastRow=document.getElementById('pediatricTbl').rows.length-1;
				var tbl = document.getElementById('pediatricTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Site');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Size');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Mobility');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Cobsistency');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Skin');
					cell5.appendChild(textNode);
					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Delete');
					cell6.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('pediatricTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('input');
					el1.type="text";
					el1.id="pediatricsite"+ iteration;
					el1.name="pediatricsite"+ iteration;
					el1.value="";
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'organdiaId' + iteration;
					el1h.id = 'organdiaId' + iteration;
					cell1.appendChild(el1);		
					cell1.appendChild(el1h);					
					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('input');
					el2h.type="text";
					el2h.id="pediatricsize"+ iteration;
					el2h.name="pediatricsize"+ iteration;
					el2h.value="";
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('input');
					el3h.type="text";
					el3h.id="pediatricmobility"+ iteration;
					el3h.name="pediatricmobility"+ iteration;
					el3h.value="";
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('SELECT');
					el4h.id="consistency"+ iteration;
					el4h.name="consistency"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="SOFT"; 
					objOption1.value="SOFT";
					el4h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="FIRM"; 
					objOption2.value="FIRM";
					el4h.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="HARD"; 
					objOption3.value="HARD";
					el4h.options.add(objOption3)
					cell4.appendChild(el4h);	
					
					
					var cell6 = row.insertCell(5);
					var el6h = document.createElement('input');
					el6h.type="text";
					el6h.id="pediatricskin"+ iteration;
					el6h.name="pediatricskin"+ iteration;
					el6h.value="";
					cell6.appendChild(el6h);
					
					var cell5 = row.insertCell(6);
					var el5h = document.createElement('img');
					el5h.id = iteration;
					el5h.name = 'pediatricDel'+iteration;
					el5h.src="images/delete.png";
					el5h.onclick = function(event){deleteRecordFromPediatricTable(event.target.id)};
					cell5.appendChild(el5h);
					dynCalendarForPediatric(iteration);
				}
			}
			
			function deleteRecordFromPediatricTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('pediatricTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("pediatricTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('pediatricsite' + i).id			=	'pediatricsite' + j;
											document.getElementById('pediatricsite' + j).name		=	'pediatricsite' + j;
											
											document.getElementById('pediatricsize' + i).id			=	'pediatricsize' + j;
											document.getElementById('pediatricsize' + j).name			=	'pediatricsize' + j;
											
											document.getElementById('pediatricmobility' + i).id			=	'pediatricmobility' + j;
											document.getElementById('pediatricmobility' + j).name			=	'pediatricmobility' + j;		

											document.getElementById('hosOrLab' + i).id				=	'hosOrLab' + j;
											document.getElementById('hosOrLab' + j).name			=	'hosOrLab' + j;													
											
											document.getElementById('pediatricskin' + i).id				=	'pediatricskin' + j;
											document.getElementById('pediatricskin' + j).name			=	'pediatricskin' + j;													
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'diaCncrDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromPediatricTable(event.target.id)};
										}(i));
									}
									document.getElementById('pediatricTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('pediatricTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromPediatricTable(event.target.id)};
							}
						}
					});
			}
			
			
		function hidGynaecologyTbl(){
				if(document.getElementById("gynaecology").checked == 1){
					document.getElementById("gynaecologyTbl").style		=	"table-row";
					document.getElementById('addGL').style				=	'table-row';
					if(pc==0){
						pc=1;
						document.getElementById("gynaecologyTblLength").value	=	0;	
						addRowToGynaecologyTable();					
					}
				}else{
					pc=0;
					if(document.getElementById("gynaecologyTblLength").value>0){
						var table	=	document.getElementById("gynaecologyTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("gynaecologyTbl").style		=	"display:none";
					document.getElementById("gynaecologyTblLength").value	=	0;
					document.getElementById('addGL').style				=	'display:none';
				}
			}
			function addRowToGynaecologyTable() {
				var mlastRow=document.getElementById('gynaecologyTbl').rows.length-1;
				var tbl = document.getElementById('gynaecologyTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Onset');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Duration');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('UOM');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Severity');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Course');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Cyclical');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Interminent');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Any precipitating');
					cell8.appendChild(textNode);
					
					
					
					var cell10 = row.insertCell(9);
					var textNode = document.createTextNode('Any Relieving');
					cell10.appendChild(textNode);
					
					var cell11 = row.insertCell(10);
					var textNode = document.createTextNode('Any Previous episodes');
					cell11.appendChild(textNode);
					
					var cell12 = row.insertCell(11);
					var textNode = document.createTextNode('Vulval');
					cell12.appendChild(textNode);
					
					var cell13 = row.insertCell(12);
					var textNode = document.createTextNode('Abdominal Pain');
					cell13.appendChild(textNode);
					
					var cell14 = row.insertCell(13);
					var textNode = document.createTextNode('Pelvic Pain');
					cell14.appendChild(textNode);
					
					var cell15 = row.insertCell(14);
					var textNode = document.createTextNode('Urinary Symptoms');
					cell15.appendChild(textNode);
					
					var cell16 = row.insertCell(15);
					var textNode = document.createTextNode('Bowel Symptoms');
					cell16.appendChild(textNode);
					
					var cell17 = row.insertCell(16);
					var textNode = document.createTextNode('Fever');
					cell17.appendChild(textNode);
					
					var cell18 = row.insertCell(17);
					var textNode = document.createTextNode('Cough');
					cell18.appendChild(textNode);
					
					var cell19 = row.insertCell(18);
					var textNode = document.createTextNode('Tiredness');
					cell19.appendChild(textNode);
					
					var cell20 = row.insertCell(19);
					var textNode = document.createTextNode('Weightloss');
					cell20.appendChild(textNode);
					
					var cell21 = row.insertCell(20);
					var textNode = document.createTextNode('Abdominal Distension');
					cell21.appendChild(textNode);
					
					
					var cell22 = row.insertCell(21);
					var textNode = document.createTextNode('Delete');
					cell22.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('gynaecologyTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('SELECT');
					el1h.id="onset"+ iteration;
					el1h.name="onset"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ACUTE"; 
					objOption1.value="ACUTE";
					el1h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="CRADUAL"; 
					objOption2.value="CRADUAL";
					el1h.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="POSTCOITAL"; 
					objOption3.value="POSTCOITAL";
					el1h.options.add(objOption3)
					cell1.appendChild(el1h);	

					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'lymphaticsysid' + iteration;
					el2h.id = 'lymphaticsysid' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type="text";
					el2.id="duration"+ iteration;
					el2.name="duration"+ iteration;
					el2.value="";
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="uom"+ iteration;
					el3.name="uom"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="WEEKS"; 
					objOption1.value="WEEKS";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="MONTHS"; 
					objOption2.value="MONTHS";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="YEARS"; 
					objOption3.value="YEARS";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('input');
					el4.id="severity"+ iteration;
					el4.name="severity"+ iteration;
					el4.value="";
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="course"+ iteration;
					el5.name="course"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="WORSENITY"; 
					objOption1.value="WORSENITY";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="IMPROVING"; 
					objOption2.value="IMPROVING";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="CONTINUINING"; 
					objOption3.value="CONTINUINING";
					el5.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="FLUCTUATE"; 
					objOption4.value="FLUCTUATE";
					el5.options.add(objOption4) 
					cell5.appendChild(el5);
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('INPUT');
					el6.type="text";
					el6.id="cyclical"+ iteration;
					el6.name="cyclical"+ iteration;
					el6.value="";
					cell6.appendChild(el6);
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.type="text";
					el7.id="interminent"+ iteration;
					el7.name="interminent"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="INTERMINENT"; 
					objOption1.value="INTERMINENT";
					el7.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="CONTINUOUS"; 
					objOption2.value="CONTINUOUS";
					el7.options.add(objOption2)
					cell7.appendChild(el7);
					
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('INPUT');
					el8.type="text";
					el8.id="precipating"+ iteration;
					el8.name="precipating"+ iteration;
					el8.value="";
					cell8.appendChild(el8);
					
					var cell9 = row.insertCell(9);
					var el9 = document.createElement('INPUT');
					el9.type="text";
					el9.id="relieving"+ iteration;
					el9.name="relieving"+ iteration;
					el9.value="";
					cell9.appendChild(el9);
					
					var cell10 = row.insertCell(10);
					var el10 = document.createElement('INPUT');
					el10.type="text";
					el10.value="";
					el10.id="previous"+ iteration;
					el10.name="previous"+ iteration;
					el10.value="";
					cell10.appendChild(el10);
					
					var cell11 = row.insertCell(11);
					var el11 = document.createElement('SELECT');
					el11.type="text";
					el11.id="vulval"+ iteration;
					el11.name="vulval"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el11.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="VULVAL ITCHING"; 
					objOption1.value="VULVAL ITCHING";
					el11.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="DISCOMFORT"; 
					objOption2.value="DISCOMFORT";
					el11.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SKIN CHANGES"; 
					objOption3.value="SKIN CHANGES";
					el11.options.add(objOption3)
					cell11.appendChild(el11);
					
					var cell12 = row.insertCell(12);
					var el12 = document.createElement('SELECT');
					el12.type="text";
					el12.id="abdominalpain"+ iteration;
					el12.name="abdominalpain"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el12.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el12.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el12.options.add(objOption2)
					cell12.appendChild(el12);
					
					var cell13 = row.insertCell(13);
					var el13 = document.createElement('SELECT');
					el13.type="text";
					el13.id="pelvicpain"+ iteration;
					el13.name="pelvicpain"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el13.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el13.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el13.options.add(objOption2)
					cell13.appendChild(el13);
					
					var cell14 = row.insertCell(14);
					var el14 = document.createElement('SELECT');
					el14.type="text";
					el14.id="urinarysymp"+ iteration;
					el14.name="urinarysymp"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el14.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="FREQUENCY"; 
					objOption1.value="FREQUENCY";
					el14.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="URGENCY"; 
					objOption2.value="URGENCY";
					el14.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="DYSURIA"; 
					objOption3.value="DYSURIA";
					el14.options.add(objOption3)
					cell14.appendChild(el14);
					
					var cell15 = row.insertCell(15);
					var el15 = document.createElement('SELECT');
					el15.type="text";
					el15.id="urinarysymp"+ iteration;
					el15.name="urinarysymp"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el15.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="CHANGE IN BOWEL"; 
					objOption1.value="CHANGE IN BOWEL";
					el15.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PAIN ON DEJECALION"; 
					objOption2.value="PAIN ON DEJECALION";
					el15.options.add(objOption2)
					cell15.appendChild(el15);
					
					var cell16 = row.insertCell(16);
					var el16 = document.createElement('SELECT');
					el16.type="text";
					el16.id="feverpain"+ iteration;
					el16.name="feverpain"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el16.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el16.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el16.options.add(objOption2)
					cell16.appendChild(el16);
					
					var cell17 = row.insertCell(17);
					var el17 = document.createElement('SELECT');
					el17.type="text";
					el17.id="coughpain"+ iteration;
					el17.name="coughpain"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el17.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el17.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el17.options.add(objOption2)
					cell17.appendChild(el17);
					
					var cell18 = row.insertCell(18);
					var el18 = document.createElement('SELECT');
					el18.type="text";
					el18.id="tiredpain"+ iteration;
					el18.name="tiredpain"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el18.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el18.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el18.options.add(objOption2)
					cell18.appendChild(el18);
					
					var cell19 = row.insertCell(19);
					var el19 = document.createElement('SELECT');
					el19.type="text";
					el19.id="weightloss"+ iteration;
					el19.name="weightloss"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el19.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el19.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el19.options.add(objOption2)
					cell19.appendChild(el19);
					
					var cell20 = row.insertCell(20);
					var el20 = document.createElement('SELECT');
					el20.type="text";
					el20.id="abdominaldist"+ iteration;
					el20.name="abdominaldist"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el20.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="PRSENT"; 
					objOption1.value="PRSENT";
					el20.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ABSENT"; 
					objOption2.value="ABSENT";
					el20.options.add(objOption2)
					cell20.appendChild(el20);
					
					var cell21 = row.insertCell(21);
					var el21h = document.createElement('img');
					el21h.id = iteration;
					el21h.name = 'gaynaeoDel'+iteration;
					el21h.src="images/delete.png";
					el21h.onclick = function(event){deleteRecordFromGynaecologicalTable(event.target.id)};
					cell21.appendChild(el21h);
				}
			}
			function deleteRecordFromGynaecologicalTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('regLymphodalTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("regLymphodalTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('nodegroup' + i).id				=	'nodegroup' + j;
											document.getElementById('nodegroup' + j).name			=	'nodegroup' + j;
											document.getElementById('laterality' + i).id		=	'laterality' + j;
											document.getElementById('laterality' + j).name	=	'laterality' + j;
											
											document.getElementById('noofnodes' + i).id	=	'noofnodes' + j;
											document.getElementById('noofnodes' + j).name=	'noofnodes' + j;											
											
											document.getElementById('sizeoflargestnode' + i).id	=	'sizeoflargestnode' + j;
											document.getElementById('sizeoflargestnode' + j).name=	'sizeoflargestnode' + j;		
											
											document.getElementById('mobility' + i).id	=	'mobility' + j;
											document.getElementById('mobility' + j).name=	'mobility' + j;		
											
											document.getElementById('consistency' + i).id	=	'consistency' + j;
											document.getElementById('consistency' + j).name=	'consistency' + j;		
											
											document.getElementById('nodallevel' + i).id	=	'nodallevel' + j;
											document.getElementById('nodallevel' + j).name=	'nodallevel' + j;		
											
											document.getElementById('regskin' + i).id	=	'regskin' + j;
											document.getElementById('regskin' + j).name=	'regskin' + j;		
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'regLymphoDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromRegLymphoTable(event.target.id)};
										}(i));
									}
									document.getElementById('regLymphodalTblLength').value				=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('regLymphodalTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromRegLymphoTable(event.target.id)};
							}
						}
					});
			}	
			
			function hidePasthisTbl(){
				if(document.getElementById("pasthis").checked == 1){
					document.getElementById("pasthisno").checked = 0;
					document.getElementById("pasthisyes").style		=	"table-row";
				}else{
					document.getElementById("pasthisyes").style		=	"display:none";
				}
			}
			function hidePasthisTbl1(){
				if(document.getElementById("pasthisno").checked == 1){
					document.getElementById("pasthis").checked = 0;
					document.getElementById("pasthisyes").style		=	"display:none";
				}
			}
			function hideNoFamHisCheckTbl(){
				if(document.getElementById("famHisCheckno").checked == 1){
					document.getElementById("famHisChecknotext").style		=	"table-row";
				}else{
					document.getElementById("famHisChecknotext").style		=	"display:none";
				}
			}
			function hideNoPasthisTbl(){
				if(document.getElementById("pasthisno").checked == 1){
					document.getElementById("pasthistext").style		=	"table-row";
					document.getElementById("pasthisyes").style		=	"display:none";
					document.getElementById("pasthis").checked=0;
				}else{
					document.getElementById("pasthistext").style		=	"display:none";
				}
			}
			function displayPastsurgery(){
				if(document.getElementById("surgpast").checked == 1){
					document.getElementById("surgpasttext").style		=	"table-row";
				}else{
					document.getElementById("surgpasttext").style		=	"display:none";
				}
			}
			function displayMajorPastsurgery(){
				if(document.getElementById("majorpastsurg").checked == 1){
					document.getElementById("majorsurgpasttext").style		=	"table-row";
				}else{
					document.getElementById("majorsurgpasttext").style		=	"display:none";
				}
			}
			function displayComplaintsPast(){
				if(document.getElementById("comppast").checked == 1){
					document.getElementById("complaintspast").style		=	"table-row";
				}else{
					document.getElementById("complaintspast").style		=	"display:none";
				}
			}
			function displayOthers(){
				if(document.getElementById("pastothers").checked == 1){
					document.getElementById("pastotherstext").style		=	"table-row";
				}else{
					document.getElementById("pastotherstext").style		=	"display:none";
				}
			}
			function hideNoComorbidTbl(){
				if(document.getElementById("coMorCheckNo").checked == 1){
					document.getElementById("nocomorbidtext").style		=	"table-row";
				}else{
					document.getElementById("nocomorbidtext").style		=	"display:none";
				}
			}
			
			function hideGenitalTble(){
				document.getElementById("genitalGynaecologyAbsent").checked = 0;
				document.getElementById("genitalGynaecologyNormal").checked = 0;
				if(document.getElementById("genitalGayne").checked == 1){
					document.getElementById("genitalGayneocologyTbl").style		=	"table-row";
					document.getElementById('addGLT').style				=	'table-row';
					if(ge==0){
						ge=1;
						document.getElementById("genitalGayneocologyTblLength").value	=	0;	
						addRowToGenitalGayneocologyTable();					
					}
				}else{
					ge=0;
					if(document.getElementById("genitalGayneocologyTblLength").value>0){
						var table	=	document.getElementById("genitalGayneocologyTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitalGayneocologyTbl").style		=	"display:none";
					document.getElementById("genitalGayneocologyTblLength").value	=	0;
					document.getElementById('addGLT').style				=	'display:none';
				}
			}
			
			function checkgenitalGayne(){
				if(document.getElementById("genitalGynaecologyAbsent").checked==1){
					document.getElementById("genitalGayne").checked = 0;
					document.getElementById("genitalGynaecologyNormal").checked=0;
					ge=0;
					if(document.getElementById("genitalGayneocologyTblLength").value>0){
						var table	=	document.getElementById("genitalGayneocologyTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitalGayneocologyTbl").style		=	"display:none";
					document.getElementById("genitalGayneocologyTblLength").value	=	0;
					document.getElementById('addGLT').style				=	'display:none';
			    }
			}
			function checkgenitalGayne1(){
				if(document.getElementById("genitalGynaecologyNormal").checked==1){
					document.getElementById("genitalGayne").checked = 0;
					document.getElementById("genitalGynaecologyAbsent").checked=0;
					ge=0;
					if(document.getElementById("genitalGayneocologyTblLength").value>0){
						var table	=	document.getElementById("genitalGayneocologyTbl");
						for(var i = table.rows.length - 1; i > 0; i--){
							table.deleteRow(i);
						}
					}
					document.getElementById("genitalGayneocologyTbl").style		=	"display:none";
					document.getElementById("genitalGayneocologyTblLength").value	=	0;
					document.getElementById('addGLT').style				=	'display:none';
			    }
			}
			
			function addRowToGenitalGayneocologyTable() {
				var mlastRow=document.getElementById('genitalGayneocologyTbl').rows.length-1;
				var tbl = document.getElementById('genitalGayneocologyTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('VULVA');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('PER VAGINAL');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('PER SPECULAM');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('GROWTH');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('FORNICES');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('VAGINAL INVOLVEMENT');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('OTHERS');
					cell7.appendChild(textNode);
					
					
					var cell22 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell22.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genitalGayneocologyTblLength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('SELECT');
					el1h.id="genitalvulva"+ iteration;
					el1h.name="genitalvulva"+ iteration;
					el1h.className	=	"input_field_mdropdown validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1h.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="NORMAL"; 
					objOption1.value="NORMAL";
					el1h.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="ULCERS"; 
					objOption2.value="ULCERS";
					el1h.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="SCARS"; 
					objOption3.value="SCARS";
					el1h.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="MASSES"; 
					objOption4.value="MASSES";
					el1h.options.add(objOption4)
					var objOption5 = document.createElement('option') ;  
					objOption5.text="VARICOSITIES"; 
					objOption5.value="VARICOSITIES";
					el1h.options.add(objOption5)
					var objOption6 = document.createElement('option') ;  
					objOption6.text="ABNORMAL DISCHARGE"; 
					objOption6.value="ABNORMAL DISCHARGE";
					el1h.options.add(objOption6)
					var objOption7 = document.createElement('option') ;  
					objOption7.text="BLEEDING"; 
					objOption7.value="BLEEDING";
					el1h.options.add(objOption7)
					cell1.appendChild(el1h);	

					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'organGenitalExamId' + iteration;
					el2h.id = 'organGenitalExamId' + iteration;
					cell1.appendChild(el2h);
					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('textarea');
					el2.type="text";
					el2.id="genitalpervaginal"+ iteration;
					el2.name="genitalpervaginal"+ iteration;
					el2.value="";
					el2.style.width ='178px';
					el2.style.height= '27px';
					el2.style.overflow="auto";
					el2.cols= 20;
					el2.style.overflow="auto";
					cell2.appendChild(el2);
				
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT');
					el3.id="genitalperspeculam"+ iteration;
					el3.name="genitalperspeculam"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<2"; 
					objOption1.value="<2";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="2-4"; 
					objOption2.value="2-4";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text=">4"; 
					objOption3.value=">4";
					el3.options.add(objOption3)
					cell3.appendChild(el3);	
					
					var cell4 = row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.id="genitalgrowth"+ iteration;
					el4.name="genitalgrowth"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ULCERATIVE"; 
					objOption1.value="ULCERATIVE";
					el4.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="PROLIFERATIVE"; 
					objOption2.value="PROLIFERATIVE";
					el4.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="INFILTRATIVE"; 
					objOption3.value="INFILTRATIVE";
					el4.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="NON-ULCERATIVE"; 
					objOption4.value="NON-ULCERATIVE";
					el4.options.add(objOption4)
					cell4.appendChild(el4);	
					
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.id="genitalfornices"+ iteration;
					el5.name="genitalfornices"+ iteration;
					el5.multiple="multiple";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="ANTERIOR"; 
					objOption1.value="ANTERIOR";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="POSTERIOR"; 
					objOption2.value="POSTERIOR";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="RIGHT LATERAL"; 
					objOption3.value="RIGHT LATERAL";
					el5.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="LEFT LATERAL"; 
					objOption4.value="LEFT LATERAL";
					el5.options.add(objOption4) 
					cell5.appendChild(el5);
					
					
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.id="genitalvaginalinvolve"+ iteration;
					el6.name="genitalvaginalinvolve"+ iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.multiple="multiple";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="U/3"; 
					objOption1.value="U/3";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="U/2"; 
					objOption2.value="U/2";
					el6.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="L/3"; 
					objOption3.value="L/3";
					el6.options.add(objOption3) 
					var objOption4 = document.createElement('option') ;  
					objOption4.text="ANTERIOR"; 
					objOption4.value="ANTERIOR";
					el6.options.add(objOption4) 
					var objOption5 = document.createElement('option') ;  
					objOption5.text="POSTERIOR"; 
					objOption5.value="POSTERIOR";
					el6.options.add(objOption5) 
					var objOption6 = document.createElement('option') ;  
					objOption6.text="RIGHT LATERAL"; 
					objOption6.value="RIGHT LATERAL";
					el6.options.add(objOption6) 
					var objOption8 = document.createElement('option') ;  
					objOption8.text="LEFT LATERAL"; 
					objOption8.value="LEFT LATERAL";
					el6.options.add(objOption8) 
					cell6.appendChild(el6);
					
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('textarea');
					el7.type="text";
					el7.id="genitalothers"+ iteration;
					el7.name="genitalothers"+ iteration;
					el7.value="";
					el7.style.width ='178px';
					el7.style.height= '27px';
					el7.style.overflow="auto";
					el7.cols= 20;
					el7.style.overflow="auto";
					cell7.appendChild(el7);
					
					
					var cell21 = row.insertCell(8);
					var el21h = document.createElement('img');
					el21h.id = iteration;
					el21h.name = 'gaynaeoGenitoDel'+iteration;
					el21h.src="images/delete.png";
					el21h.onclick = function(event){deleteRecordFromGynaecologicalGenitoTable(event.target.id)};
					cell21.appendChild(el21h);
				}
			}
			
			
			function deleteRecordFromGynaecologicalGenitoTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('genitalGayneocologyTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("genitalGayneocologyTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											
											document.getElementById('genitalvulva' + i).id			=	'genitalvulva' + j;
											document.getElementById('genitalvulva' + j).name		=	'genitalvulva' + j;
											
											document.getElementById('genitalpervaginal' + i).id			=	'genitalpervaginal' + j;
											document.getElementById('genitalpervaginal' + j).name			=	'genitalpervaginal' + j;
											
											document.getElementById('genitalperspeculam' + i).id			=	'genitalperspeculam' + j;
											document.getElementById('genitalperspeculam' + j).name			=	'genitalperspeculam' + j;		

											document.getElementById('genitalgrowth' + i).id				=	'genitalgrowth' + j;
											document.getElementById('genitalgrowth' + j).name			=	'genitalgrowth' + j;													
											
											document.getElementById('genitalfornices' + i).id				=	'genitalfornices' + j;
											document.getElementById('genitalfornices' + j).name			=	'genitalfornices' + j;													
											
											document.getElementById('genitalvaginalinvolve' + i).id				=	'genitalvaginalinvolve' + j;
											document.getElementById('genitalvaginalinvolve' + j).name			=	'genitalvaginalinvolve' + j;	
											
											document.getElementById('genitalothers' + i).id				=	'genitalothers' + j;
											document.getElementById('genitalothers' + j).name			=	'genitalothers' + j;	
											
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'gaynaeoGenitoDel' + j;
											document.getElementById(j).onclick						=	function(event){deleteRecordFromGynaecologicalGenitoTable(event.target.id)};
										}(i));
									}
									document.getElementById('genitalGayneocologyTblLength').value		=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('genitalGayneocologyTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromGynaecologicalGenitoTable(event.target.id)};
							}
						}
					});
			}
			
			
			
			
			
			
			
			function ClearPatId(){
				document.getElementById("icdcodeajax").value	=	"";
				document.getElementById("icdcodeajax").readOnly	=	false;
				document.getElementById("icdcodeid").value	=	"";
				document.getElementById("icdcodeiddesc").value	=	"";
			}
			
			function hideClinicalstaging(){
				if(document.getElementById("clinclstaging").checked == 1){
					document.getElementById("clinstaging").style		=	"table-row";
				}else{
					document.getElementById("ct").value	=	'';
					document.getElementById("cn").value	=	'';
					document.getElementById("cm").value	=	'';
					document.getElementById("clinstaging").style		=	"display:none";
				}
			}
			function hidePoststaging(){
				if(document.getElementById("poststaging").checked == 1){
					document.getElementById("postsstaging").style		=	"table-row";
				}else{
					document.getElementById("yt").value	=	'';
					document.getElementById("yn").value	=	'';
					document.getElementById("ym").value	=	'';
					document.getElementById("postsstaging").style		=	"display:none";
				}
			}
			
			function hidePathstaging(){
				if(document.getElementById("pathstaging").checked == 1){
					document.getElementById("pathologystaging").style		=	"table-row";
					document.getElementById("pathologystaging1").style		=	"table-row";
				}else{
					document.getElementById("pt").value	=	'';
					document.getElementById("pn").value	=	'';
					document.getElementById("pm").value	=	'';
					document.getElementById("ypt").value=	'';
					document.getElementById("ypn").value=	'';
					document.getElementById("ypm").value=	'';
					document.getElementById("pathologystaging").style		=	"display:none";
					document.getElementById("pathologystaging1").style		=	"display:none";
				}
			}
			
			function addRowToMenstrualTableInOrganicForm1(val,meHistory) {
				$('#menstrualHistory option:selected').each(function() {
					var menHis	=	$(this).val();
					if(menHis == 1008 || val==2){
						if(val==2){
							$('#tblMenstrual').empty();
						}
						var s = "<tr><td align=right  width=8% >Others</td><td><input type=hidden id=hmenstrualHistorys1 name=hmenstrualHistorys1 value="+document.getElementById('menstrualHistory').value+"></td><td><input type=hidden id=menstualHistoryId1 name=menstualHistoryId1 ></td><td><textarea id=msdescription1 name=msdescription1 rows=3 cols=122></textarea></td></tr>"
						if(val==2){
							$("#tblMenstrual").append(s);
						}
						document.getElementById('menstrualtablelength').value = 1;
						s="";
					}else if(menHis == 1001){
						document.getElementById('MenstrualHis').style				=	'table-row';
					}else if(menHis == 1002){
						document.getElementById('ContraceptionHis').style				=	'table-row';
					}else if(menHis == 1009){
						if(val==0){
						var flag	=	0;
							if(document.getElementById("tblHrtTablelength").value>0){
								var table	=	document.getElementById("tblHrt");
								for(var i = table.rows.length - 1; i > 0; i--){
									var hrtId	=	document.getElementById("hrtId"+i).value;
									if(hrtId!= null && hrtId !="") {
										flag	=	1;
									}else{
										table.deleteRow(i);
									}
								}
							}
							if(flag==0){
								document.getElementById("tblHrtTablelength").value	=	0;	
								addRowForHrt();
							}
						}
						document.getElementById("tblHrt").style		=	"table-row";
					}
				});
			}
			
			function addRowToMenstrualTableInOrganicForm(val,meHistory) {
				$('#menstrualHistory option:selected').each(function() {
					var menHis	=	$(this).val();
					if(menHis == 1008 || val==2){
						$('#tblMenstrual').empty();
						var s = "<tr><td align=right  width=8% >Others</td><td><input type=hidden id=hmenstrualHistorys1 name=hmenstrualHistorys1 value="+document.getElementById('menstrualHistory').value+"></td><td><input type=hidden id=menstualHistoryId1 name=menstualHistoryId1 ></td><td><textarea id=msdescription1 name=msdescription1 rows=3 cols=122></textarea></td></tr>"
						$("#tblMenstrual").append(s);
						document.getElementById('menstrualtablelength').value = 1;
						s="";
					}else if(menHis == 1001){
						document.getElementById('MenstrualHis').style				=	'table-row';
					}else if(menHis == 1002){
						document.getElementById('ContraceptionHis').style				=	'table-row';
					}else if(menHis == 1009){
						if(val==0){
						var flag	=	0;
							if(document.getElementById("tblHrtTablelength").value>0){
								var table	=	document.getElementById("tblHrt");
								for(var i = table.rows.length - 1; i > 0; i--){
									var hrtId	=	document.getElementById("hrtId"+i).value;
									if(hrtId!= null && hrtId !="") {
										flag	=	1;
									}else{
										table.deleteRow(i);
									}
								}
							}
							if(flag==0){
								document.getElementById("tblHrtTablelength").value	=	0;	
								addRowForHrt();
							}
						}
						document.getElementById("tblHrt").style		=	"table-row";
					}
				});
			}
			function addRowForHrt(){
				var mlastRow=document.getElementById('tblHrt').rows.length-1;
				var tbl = document.getElementById('tblHrt');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Hormone');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('From');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('To');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Route Of Admin');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('For Index Cancer');
					cell5.appendChild(textNode);
					
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Delete');
					cell6.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('tblHrtTablelength').value=iteration;
				if(mlastRow>=0){
					
					
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);					
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('textarea');
					el1.type="text";
					el1.id="hormone"+ iteration;
					el1.name="hormone"+ iteration;
					el1.value="";
					el1.style.width ='178px';
					el1.style.height= '27px';
					el1.style.overflow="auto";
					el1.cols= 20;
					el1.style.overflow="auto";
					var el12 		= 	document.createElement('input') ;
					el12.type		=	'hidden';
					el12.name		=	'hrtId'+iteration;
					el12.id			=	'hrtId'+iteration;
					el12.value		=	"";
					cell1.appendChild(el1);	
					cell1.appendChild(el12);						
					
					var cell2 = row.insertCell(2);
					var el2h = document.createElement('input');
					el2h.type="text";
					el2h.id="hrtfromDate"+ iteration;
					el2h.name="hrtfromDate"+ iteration;
					el2h.value="";
					el2h.setAttribute('class','input_field_medium validate[custom[custdate],required] text-input datepicker ');
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var el3h = document.createElement('input');
					el3h.type="text";
					el3h.id="hrttoDate"+ iteration;
					el3h.name="hrttoDate"+ iteration;
					el3h.value="";
					el3h.setAttribute('class','input_field_medium validate[custom[custdate],future[#hrtfromDate'+iteration+']] text-input datepicker ');
					cell3.appendChild(el3h);					
					
					var cell4 = row.insertCell(4);
					var el4h = document.createElement('textarea');
					el4h.type="text";
					el4h.id="hrtrouteOfAdmin"+ iteration;
					el4h.name="hrtrouteOfAdmin"+ iteration;
					el4h.value="";
					el4h.style.width ='178px';
					el4h.style.height= '27px';
					el4h.style.overflow="auto";
					el4h.cols= 20;
					el4h.style.overflow="auto";
					cell4.appendChild(el4h);
					
					var cell5 = row.insertCell(5);
					var el5h = document.createElement('input');
					el5h.type="text";
					el5h.id="hrtindexCancer"+ iteration;
					el5h.name="hrtindexCancer"+ iteration;
					el5h.value="";
					cell5.appendChild(el5h);
					
					var cell6 = row.insertCell(6);
					var el6h = document.createElement('img');
					el6h.id = iteration;
					el6h.name = 'diaCncrDel'+iteration;
					el6h.src="images/delete.png";
					el6h.onclick = function(event){deleteRecordFromHrtTable(event.target.id)};
					cell6.appendChild(el6h);
					dynCalendarForHrt(iteration);
				}
			}
			
			function addRowToObstreticTableInOrganicForm(val){
				$('#obstreticHistory option:selected').each(function() {
					var el	=	$(this).val();
					if(el == "Others" || val==2){
						
						$('#tblObstretic').empty();
						var s = "<tr><td align=right  width=8% >Others</td><td><input type=hidden id=obstreticHistoryId1 name=obstreticHistoryId1 value=Others></td><td><input type=hidden id=obsId1 name=obsId1 ></td><td><textarea id=remarks1 name=remarks1 rows=3 cols=122></textarea></td></tr>"
						$("#tblObstretic").append(s);
						document.getElementById('obstretictablelength').value = 1;
						s="";
					}else{
						
						document.getElementById("obstreticRow").style	=	'table-row';
					}
				});
			}
			
			
			
			function resetHealthCheckValue(){
				document.getElementById('healthCheckId').value="";
				document.getElementById('healthCheckName').value="";
				document.getElementById('healthCheckName').readOnly=false;
				document.getElementById('healthMatDeptId').value="";
				document.getElementById('healthMatDeptDesc').value="";
				document.getElementById('healthMatGrpId').value="";
				document.getElementById('healthMatGrpDesc').value="";
			}
			function getHealthCheckService() {
				var str			=	document.getElementById('healthCheckId').value;
				if(str == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Enter Service Id', 
						timeout:   3000 
					});
					return false;
				} 
				var totalHealthCheckLength	=	document.getElementById('healthCheckServiceTblLength').value;
				if(totalHealthCheckLength !=""){
					for(var i=1;i<=totalHealthCheckLength;i++){
						if(str == document.getElementById('hserviceItemID'+i).value){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'Health Package Already Added Select It', 
								timeout:   3000 
							});
							return false;
						}
					}
				}
			}
			function addRowHealthCheckTable(result,val) {
				var items		=	result.split("#");
				var mlastRow	=	document.getElementById('healthCheckServiceTbl').rows.length-1;
				var tbl 		= 	document.getElementById('healthCheckServiceTbl');
				var lastRow 	= 	tbl.rows.length;
				var iteration 	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow);		
				var cell0 		= 	row.insertCell(0);
				var textNode 	= 	document.createTextNode(iteration);
				cell0.appendChild(textNode);  
				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'Checkbox';
				el1.name 		= 	'htxtRow1' + iteration;
				el1.id 			= 	'htxtRow1' + iteration;
				cell1.appendChild(el1);
				el1.checked		=	true;
				el1.onchange	=	function(){checkServiceAvaileHealthCheck(iteration)}
				var cell2 		= 	row.insertCell(2);
				
				
				var el2=document.createElement("div");
				el2.id="hgrpDesc"+iteration;
				el2.name="hgrpDesc"+iteration;
				var textNode = document.createTextNode(items[1]);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var el21 		= 	document.createElement('input') ;
				el21.type		=	'hidden';
				el21.name		=	'hserviceGroupID'+iteration;
				el21.id			=	'hserviceGroupID'+iteration;
				el21.value		=	items[0];
				cell2.appendChild(el21);				
				var cell3 		=	row.insertCell(3);
				
				
				var el3=document.createElement("div");
				el3.id="hdeptDesc"+iteration;
				el3.name="hdeptDesc"+iteration;
				var textNode = document.createTextNode(items[3]);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				var el31 		= 	document.createElement('input') ;
				el31.type		=	'hidden';
				el31.name		=	'hserviceDepartmentID'+iteration;
				el31.id			=	'hserviceDepartmentID'+iteration;
				el31.value		=	items[2];
				cell3.appendChild(el31);
				var cell4 		= 	row.insertCell(4);
				
				
				var el4=document.createElement("div");
				el4.id="hmatSerDesc"+iteration;
				el4.name="hmatSerDesc"+iteration;
				var textNode = document.createTextNode(items[5]);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				var el41 		= 	document.createElement('input') ;
				el41.type		=	'hidden';
				el41.name		=	'hserviceItemID'+iteration;
				el41.id			=	'hserviceItemID'+iteration;
				el41.value		=	items[4];
				cell4.appendChild(el41);	 
				var cell5 		= 	row.insertCell(5);
				
				
				var el5=document.createElement("div");
				el5.id="hservicePriceVal"+iteration;
				el5.name="hservicePriceVal"+iteration;
				var textNode = document.createTextNode(items[7]);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				var el51 		= 	document.createElement('input');
				el51.type 		= 	'hidden';
				el51.name 		= 	'hservicePrice' + iteration;
				el51.id 		= 	'hservicePrice' + iteration;
				el51.value		=	items[7];
				cell5.appendChild(el51);
				var cell6 		= 	row.insertCell(6);
				if(result!=""){
					var el6		 	= 	document.createElement('input');
					el6.className	=	'input_field_text';
					el6.type		=	'text';
					el6.name 		= 	'hserviceQuantity' + iteration;
					el6.id 			= 	'hserviceQuantity' + iteration;
					el6.value		=	'1';
					el6.size		=	'2';
					el6.readOnly=true;
					el6.className	=	"input_field_text validate[optional,custom[onlyNumbers]]";	
					cell6.appendChild(el6); 
				}else{
					var el6=document.createElement("div");
					el6.id="hserviceQuantity"+iteration;
					el6.name="hserviceQuantity"+iteration;
					var textNode = document.createTextNode("1");
					el6.appendChild(textNode);
					cell6.appendChild(el6);
				}	
				
				var cell7 		= 	row.insertCell(7);
				
				
				var el7=document.createElement("div");
				el7.id="huomSer"+iteration;
				el7.name="huomSer"+iteration;
				var textNode = document.createTextNode(items[6]);
				el7.appendChild(textNode);
				cell7.appendChild(el7);
				
				var netPrice	=	parseInt(items[7])*el6.value;
				var cell8 		= 	row.insertCell(8);
				
				
				var el8=document.createElement("div");
				el8.id="hnetPrice"+iteration;
				el8.name="hnetPrice"+iteration;
				var textNode = document.createTextNode(netPrice);
				el8.appendChild(textNode);
				cell8.appendChild(el8);
							
				var cell10 		= 	row.insertCell(9);
				var el10 		= 	document.createElement('input');
				el10.type 		= 	'checkbox';
				el10.name 		= 	'hservicePriority' + iteration;
				el10.id 		= 	'hservicePriority' + iteration;
				cell10.appendChild(el10);
				var cell11 		= 	row.insertCell(10);	
				if(val=="DROP000021"){
					if(result!=""){
						var el11 		= 	document.createElement('SELECT');
						
						el11.name 		= 	'hdoctorIdForSer' + iteration;
						el11.id 		= 	'hdoctorIdForSer' + iteration;
						el11.className	=	"input_field_mdropdown validate[required]";	
						el11.onfocus	=function(){getHlckRoasterDocotrsList('hdoctorIdForSer' + iteration,document.getElementById('hserviceDepartmentID'+iteration).value)};
						el11.value 		= 	items[8];
						el11.onchange	=	function(){getDoctorAvailableHelthCheck('hdoctorIdForSer' + iteration,this.value)};
						cell11.appendChild(el11);
					}else{
						var el11=document.createElement("div");
						el11.id="hdoctorIdForSer"+iteration;
						el11.name="hdoctorIdForSer"+iteration;
						var textNode = document.createTextNode(items[6]);
						el11.appendChild(textNode);
						cell11.appendChild(el11);
					}
				}else{
					var el11=document.createElement("div");
					cell11.appendChild(el11);
				}
				var cell10 		= 	row.insertCell(11);
				if(val=="DROP000021"){
					var el10 		= 	document.createElement('input');
					el10.type 		= 	'checkbox';
					el10.name 		= 	'hprimaryConsult' + iteration;
					el10.id 		= 	'hprimaryConsult' + iteration;
					el10.onclick=function(){checkPrimaryDoctorCheckBox(iteration,this.value)};
					cell10.appendChild(el10);
				}else{
					var el10=document.createElement("div");
					cell10.appendChild(el10);
				}
				
				
				var cell17 		= 	row.insertCell(12);
				var el17=document.createElement("div");
				el17.id="hlckOrderId"+iteration;
				el17.name="hlckOrderId"+iteration;
				cell17.appendChild(el17);
				
				var cell18 		= 	row.insertCell(13);
				var el18=document.createElement("div");
				el18.id="hlckCaptureFrom"+iteration;
				el18.name="hlckCaptureFrom"+iteration;
				cell18.appendChild(el18);
				
				var cell19 		= 	row.insertCell(14);
				var el19=document.createElement("div");
				el19.id="hlckGeneratedTime"+iteration;
				el19.name="hlckGeneratedTime"+iteration;
				cell19.appendChild(el19);
				
				var cell20 		= 	row.insertCell(15);
				if(result==""){
					var el12g 		= 	document.createElement('input');
					el12g.type 		= 	'text';
					el12g.name 		= 	'hreasonForCancelSer' + iteration;
					el12g.id 		= 	'hreasonForCancelSer' + iteration;
					el12g.size		=	40;
				}else{
					var el12g 		= 	document.createElement('input');
					el12g.type 		= 	'hidden';
					el12g.name 		= 	'hreasonForCancelSer' + iteration;
					el12g.id 		= 	'hreasonForCancelSer' + iteration;
				}
				cell20.appendChild(el12g);
				
				var cell12 		= 	row.insertCell(16);
				var el12 		= 	document.createElement('input');
				el12.type 		= 	'hidden';
				el12.name 		= 	'hpayerLineID' + iteration;
				el12.id 		= 	'hpayerLineID' + iteration;
				el12.value 		= 	items[9];
				cell12.appendChild(el12);
				var cell13 		= 	row.insertCell(17);
				var el13 		= 	document.createElement('input');
				el13.type 		= 	'hidden';
				el13.name 		= 	'healthPackageIdBOM' + iteration;
				el13.id 		= 	'healthPackageIdBOM' + iteration;
				el13.value 		= 	items[10];
				cell13.appendChild(el13);
				
				var cell14		= 	row.insertCell(18);
				var el14 		= 	document.createElement('input');
				el14.type 		= 	'hidden';
				el14.name 		= 	'hserviceRenderedId' + iteration;
				el14.id 		= 	'hserviceRenderedId' + iteration;
				el14.value 		= 	"";
				cell14.appendChild(el14);
				
				var cell15 		= 	row.insertCell(19);
				var el15 		= 	document.createElement('input');
				el15.type 		= 	'hidden';
				el15.name 		= 	'hserviceAvailed' + iteration;
				el15.id 		= 	'hserviceAvailed' + iteration;
				
				cell15.appendChild(el15);
				var cell16 		= 	row.insertCell(20);
				var el46 		= 	document.createElement('input') ;
				el46.type		=	'hidden';
				el46.name		=	'hserviceAlias'+iteration;
				el46.id			=	'hserviceAlias'+iteration;
				el46.value		=	items[5];
				cell16.appendChild(el46);	 
				
				var cell17		= 	row.insertCell(21);
				var el47 		= 	document.createElement('input') ;
				el47.type		=	'hidden';
				el47.name		=	'hserviceCode'+iteration;
				el47.id			=	'hserviceCode'+iteration;
				el47.value		=	items[11];
				cell17.appendChild(el47);	
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=getDoctorsList",
					dataType:"json",
					success: function(data){
						if(data.Routes.length){
							$.each(data.Routes, function(i,data){
								 $('#hdoctorIdForSer'+iteration).append($('<option>', { 
									value: data.employeeId,
									text : data.firstName 
								}));
							});
						}
					}
				});
				document.saveForm.healthCheckServiceTblLength.value	=	lastRow;
				resetHealthCheckValue();
				$("#saveForm").validationEngine();
			}	
			
			function hideLeftMattedYes(){
				if(document.getElementById("leftbreastaxilamaltredyes").checked==1){
					document.getElementById("leftbreastaxilamaltredno").checked	=	0;
				}
			}
			function hideLeftMattedNo(){
				if(document.getElementById("leftbreastaxilamaltredno").checked==1){
					document.getElementById("leftbreastaxilamaltredyes").checked	=	0;
				}
			}
			
			function hideLeftMobileYes(){
				if(document.getElementById("leftbreastaxilamobileyes").checked==1){
					document.getElementById("leftbreastaxilamobileno").checked	=	0;
				}
			}
			function hideLeftMobileNo(){
				if(document.getElementById("leftbreastaxilamobileno").checked==1){
					document.getElementById("leftbreastaxilamobileyes").checked	=	0;
				}
			}
			
			function hideRightMattedYes(){
				if(document.getElementById("rightbreastaxilamaltredyes").checked==1){
					document.getElementById("rightbreastaxilamaltredno").checked	=	0;
				}
			}
			function hideRightMattedNo(){
				if(document.getElementById("rightbreastaxilamaltredno").checked==1){
					document.getElementById("rightbreastaxilamaltredyes").checked	=	0;
				}
			}
			
			function hideRightMobileYes(){
				if(document.getElementById("rightbreastaxilamobileyes").checked==1){
					document.getElementById("rightbreastaxilamobileno").checked	=	0;
				}
			}
			function hideRightMobileNo(){
				if(document.getElementById("rightbreastaxilamobileno").checked==1){
					document.getElementById("rightbreastaxilamobileyes").checked	=	0;
				}
			}