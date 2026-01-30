<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PatientPrescribeDrugsTbl"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeActiveProblemsTbl"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeProcedurePerformedTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDiagnosisTbl"%>
<%@ page import="java.util.Vector"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MedicalDischargeDetailsTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
		<script>
		
			$(function() {
				$('#appointmentDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			    });
			    $('#dischargeDate1').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			    });
			    $('#deathDate1').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			    });
			});
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function set(target){
				document.searchForm.dispatch.value=target;
			}
			
			function displayStatus(){
				document.getElementById("display").disabled=true;
			}	
			
			function MM_openBrWindow2(theURL,winName,features) { 
			  window.open(theURL,winName,features);
			}
			
			function setIdValue(value){
				document.getElementById("patId").value = value;
			}
			
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus();
			}

			function GetValueFromChild1(myValue,val){
				document.getElementById('patientId1').value=myValue;
				document.getElementById('patientId1').focus();
			}
		
			function MM_openBrWindow(theURL,winName,features) {
			  window.open(theURL,winName,features);
			}
			
			function GetICDValueFromChild(idval,purpose,code,desc) {
				if(purpose=="finDiag"){
					document.getElementById("fDiagnosisID").value=idval;
					document.getElementById("finaldiag").value=code;
					document.getElementById("fdescription").value=desc;
				}if(purpose=="active"){
					document.getElementById("activeDiagnosisID").value=idval;
					document.getElementById("activediag").value=code;
					document.getElementById("activedescription").value=desc;
				}		
			}
			
			function addRowToFinalTable(val) {
				var flag="false";
				if(val=="save"){
					if(document.getElementById('finaldiag').value == "") {
						alert("Select final diagnosis");
						flag = "true";
					}
				}else{
					flag = "false";
				}
				if (document.getElementById('finaltablelength').value>=1) {
					var a=document.getElementById('finaltablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('hfinalDiagnosiss'+b).value) == (document.getElementById('fDiagnosisID').value)  ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				if (flag!="true") {
					var mlastRow=document.getElementById('tblFinal').rows.length-1;
					var aRow1 = document.getElementById('txtRow1'+mlastRow);
					var tbl = document.getElementById('tblFinal');
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					//row.setAttribute("class","hder");
					var flag="flase";
					if(mlastRow==-1)  {
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('S.No.');
						cell0.appendChild(textNode);
					/*  var cell1 = row.insertCell(1);
						var textNode = document.createTextNode('  ');
						cell1.appendChild(textNode);*/						  
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Final Diagnosis');
						cell2.appendChild(textNode);						  
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Description');
						cell3.appendChild(textNode);						  
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
					}
					document.getElementById('finaltablelength').value=iteration;		  
					if(mlastRow>=0)  {
						// if there's no header row in the table, then iteration = lastRow + 1 
						// create a new cell  --0 or Index
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(iteration);
						  cell0.appendChild(textNode);
						  // create a new cell --1
					/*	  var cell1 = row.insertCell(1);
						  var el1 = document.createElement('input');
						  el1.type = 'Checkbox';
						  el1.name = 'checkPatient' + iteration;
						  el1.id = 'checkPatient' + iteration;
						  el1.size = 11;
						  cell1.appendChild(el1);*/
						
						  // create a new cell  --2
						  var cell2 = row.insertCell(1);
						  var el2h = document.createElement('input');
						  el2h.type = 'hidden';
						  el2h.name = 'hfinalDiagnosiss' + iteration;
						  el2h.id = 'hfinalDiagnosiss' + iteration;
						  el2h.value = document.getElementById('fDiagnosisID').value;
						  var el2 = document.createElement('input');
						  el2.type = 'text';
						  el2.name = 'finalDiagnosiss' + iteration;
						  el2.id = 'finalDiagnosiss' + iteration;
						  el2.size = 15;
						  el2.readonly=true;
						  el2.disabled=true;
						  el2.value= document.getElementById('finaldiag').value;
						//  getClinicalDescriptionFromId(document.getElementById('finalDiagnosis').value,'finalDiagnosiss','finalDiagnosiss',iteration);
						  cell2.appendChild(el2); 
						  cell2.appendChild(el2h);   
						 // alert("hchief :"+document.getElementById('hcheifComplaints'+iteration).value);
						  
						// create a new cell   --3
						  var cell3 = row.insertCell(2);
						  var el3 = document.createElement('input');
						  var el3h = document.createElement('input');
						  el3h.type = 'hidden';
						  el3h.name = 'hfinalDiagnosiss1' + iteration;
						  el3h.id = 'hfinalDiagnosiss1' + iteration;
						  el3h.value = document.getElementById('fdescription').value;
						  el3h.size = 140;
						  el3.type = 'text';
						  el3.name = 'fdescription' + iteration;
						  el3.id = 'fdescription' + iteration;
						  el3.size = 140;
						  el3.readonly=true;
						  el3.disabled=true;
						  el3.value= document.getElementById('fdescription').value;
						//  getClinicalDescriptionFromId(document.getElementById('fdescription').value,'finalDiagnosiss','finalDiagnosiss',iteration);
						  cell3.appendChild(el3); 
						  cell3.appendChild(el3h);   
						  el3.size = 100;
						  el3.onkeypress=function (){};
						  cell3.appendChild(el3); 		  			  

						}
				}
				document.getElementById("finaldiag").value="";
				document.getElementById("fdescription").value="";
			}
			function addRowToActiveTable(val) {
				var flag="false";
				if(val=="save"){
					if(document.getElementById('activediag').value == "") {
						alert("Select Active Problems");
						flag = "true";
					}
				}else{
					flag = "false";
				}
				if (document.getElementById('activetablelength').value>=1) {
					var a=document.getElementById('activetablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('hActiveDiagnosiss'+b).value) == (document.getElementById('activeDiagnosisID').value)  ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				if (flag!="true") {
					var mlastRow=document.getElementById('tblFinalActive').rows.length-1;
					var aRow1 = document.getElementById('txtRow1'+mlastRow);
					var tbl = document.getElementById('tblFinalActive');
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					//row.setAttribute("class","hder");
					var flag="flase";
					if(mlastRow==-1)  {
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('S.No.');
						cell0.appendChild(textNode);
					/*  var cell1 = row.insertCell(1);
						var textNode = document.createTextNode('  ');
						cell1.appendChild(textNode);*/						  
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Active Problems Code');
						cell2.appendChild(textNode);						  
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Description');
						cell3.appendChild(textNode);						  
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
					}
					document.getElementById('activetablelength').value=iteration;		  
					if(mlastRow>=0)  {
						// if there's no header row in the table, then iteration = lastRow + 1 
						// create a new cell  --0 or Index
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(iteration);
						  cell0.appendChild(textNode);
						  // create a new cell --1
					/*	  var cell1 = row.insertCell(1);
						  var el1 = document.createElement('input');
						  el1.type = 'Checkbox';
						  el1.name = 'checkPatient' + iteration;
						  el1.id = 'checkPatient' + iteration;
						  el1.size = 11;
						  cell1.appendChild(el1);*/
						
						  // create a new cell  --2
						  var cell2 = row.insertCell(1);
						  var el2h = document.createElement('input');
						  el2h.type = 'hidden';
						  el2h.name = 'hActiveDiagnosiss' + iteration;
						  el2h.id = 'hActiveDiagnosiss' + iteration;
						  el2h.value = document.getElementById('activeDiagnosisID').value;
						  var el2 = document.createElement('input');
						  el2.type = 'text';
						  el2.name = 'activeDiagnosiss' + iteration;
						  el2.id = 'activeDiagnosiss' + iteration;
						  el2.size = 15;
						  el2.readonly=true;
						  el2.disabled=true;
						  el2.value= document.getElementById('activediag').value;
						//  getClinicalDescriptionFromId(document.getElementById('finalDiagnosis').value,'finalDiagnosiss','finalDiagnosiss',iteration);
						  cell2.appendChild(el2); 
						  cell2.appendChild(el2h);   
						 // alert("hchief :"+document.getElementById('hcheifComplaints'+iteration).value);
						  
						// create a new cell   --3
						  var cell3 = row.insertCell(2);
						  var el3 = document.createElement('input');
						  var el3h = document.createElement('input');
						  el3h.type = 'hidden';
						  el3h.name = 'hActiveDiagnosiss1' + iteration;
						  el3h.id = 'hActiveDiagnosiss1' + iteration;
						  el3h.value = document.getElementById('activedescription').value;
						  el3h.size = 140;
						  el3.type = 'text';
						  el3.name = 'activedescription' + iteration;
						  el3.id = 'activedescription' + iteration;
						  el3.size = 140;
						  el3.readonly=true;
						  el3.disabled=true;
						  el3.value= document.getElementById('activedescription').value;
						//  getClinicalDescriptionFromId(document.getElementById('activedescription').value,'finalDiagnosiss','finalDiagnosiss',iteration);
						  cell3.appendChild(el3); 
						  cell3.appendChild(el3h);   
						  el3.size = 100;
						  el3.onkeypress=function (){};
						  cell3.appendChild(el3); 		  			  

						}
				}
				document.getElementById("activediag").value="";
				document.getElementById("activedescription").value="";
			}
			function addRowToDrugsTable() {
				var flag="false";
				if(document.getElementById('drugs').value == ""){
					alert("Select Drug");
					flag = "true";
				}
				if (document.getElementById('drugstablelength').value>=1) {
					var a=document.getElementById('drugstablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if(  (document.getElementById('hdrugss'+b).value) == (document.getElementById('drugs').value)  ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				
				if (flag!="true") {
				  var mlastRow=document.getElementById('tblDrugs').rows.length-1;
				  var aRow1 = document.getElementById('txtRow1'+mlastRow);
				  var tbl = document.getElementById('tblDrugs');
				  var lastRow = tbl.rows.length;
				  var iteration = lastRow;
				  var row = tbl.insertRow(lastRow);
				  var flag="flase";
					if(mlastRow==-1)  {
						  var cell0 = row.insertCell(0);
						  var textNode = document.createTextNode('S.No.');
						  cell0.appendChild(textNode);
						  
						  var cell1 = row.insertCell(1);
						  var textNode = document.createTextNode('check');
						  cell1.appendChild(textNode);
						  
						  var cell2 = row.insertCell(2);
						  var textNode = document.createTextNode('Drugs');
						  cell2.appendChild(textNode);
						  
						  var cell3 = row.insertCell(3);
						  var textNode = document.createTextNode('Molecule');
						  cell3.appendChild(textNode);
						  
						  var cell4 = row.insertCell(4);
						  var textNode = document.createTextNode('Route');
						  cell4.appendChild(textNode);	

						  var cell5 = row.insertCell(5);
						  var textNode = document.createTextNode('Dosage');
						  cell5.appendChild(textNode);	

						  var cell6 = row.insertCell(6);
						  var textNode = document.createTextNode('Duration UOM');
						  cell6.appendChild(textNode);			
						  
						  var cell7 = row.insertCell(7);
						  var textNode = document.createTextNode('Duration');
						  cell7.appendChild(textNode);			  			  		  
						
						  var iteration = 1;
						  var row = tbl.insertRow(1);
						  mlastRow=0;
						  }
						  document.getElementById('drugstablelength').value=iteration;		  
						 if(mlastRow>=0)
						  {
						  // if there's no header row in the table, then iteration = lastRow + 1 
						 
						  // create a new cell  --0 or Index
						  var cell0 = row.insertCell(0);
						  var textNode = document.createTextNode(iteration);
						  cell0.appendChild(textNode);
						  
						  // create a new cell --1
						  var cell1 = row.insertCell(1);
						  var el1 = document.createElement('input');
						  el1.type = 'Checkbox';
						  el1.name = 'checkPatient' + iteration;
						  el1.id = 'checkPatient' + iteration;
						  el1.size = 11;
						  cell1.appendChild(el1);
						
						  // create a new cell  --2
						  var cell2 = row.insertCell(2);
						  var el2h = document.createElement('input');
						  el2h.type = 'hidden';
						  el2h.name = 'hdrugss' + iteration;
						  el2h.id = 'hdrugss' + iteration;
						  el2h.value = document.getElementById('drugs').value;
						  var el2 = document.createElement('input');
						  el2.type = 'text';
						  el2.name = 'drugss' + iteration;
						  el2.id = 'drugss' + iteration;
						  el2.size = 15;
						  el2.readOnly=true;
						 // el2.value= document.getElementById('ros').value;
						  getDescriptionFromIdMRoute(document.getElementById('drugs').value,'drugss','dosages',iteration,'molecules','route');
						  cell2.appendChild(el2); 
						  cell2.appendChild(el2h);   
						 // alert("hchief :"+document.getElementById('hcheifComplaints'+iteration).value);
						  
						// create a new cell   --3
						  var cell3 = row.insertCell(3);
						  var el3 = document.createElement('input');
						  el3.type = 'text';
						  el3.name = 'molecules' + iteration;
						  el3.id = 'molecules' + iteration;
						  el3.size = 11;
						  el3.readOnly =true;
						  //el3.onkeypress=function (){};
						  cell3.appendChild(el3); 		  			  

						// create a new cell   --4
						  var cell4 = row.insertCell(4);
						  var el4 = document.createElement('input');
						  el4.type = 'text';
						  el4.name = 'route' + iteration;
						  el4.id = 'route' + iteration;
						  el4.size = 11;
						  el4.readOnly =true;
						  //el4.onkeypress=function (){};
						  cell4.appendChild(el4); 		
						  
						// create a new cell   --5
						  var cell5 = row.insertCell(5);
						  var el5 = document.createElement('input');
						  el5.type = 'text';
						  el5.name = 'dosages' + iteration;
						  el5.id = 'dosages' + iteration;
						  el5.size = 11;
						  el5.readOnly =true;
						//  getDescriptionFromId(document.getElementById('drugs').value,'dosages','dosages',iteration);
						  cell5.appendChild(el5); 
						  var cell6 = row.insertCell(6);
						  var el6 = document.createElement('select') ;
						  el6.name = 'durationUom' + iteration;
						  el6.id = 'durationUom' + iteration;
						  var objOption = document.createElement('option') ;
						  var objOption0 = document.createElement('option') ;
						  var objOption1 = document.createElement('option') ;  
						  var objOption2 = document.createElement('option') ;
						  var objOption3 = document.createElement('option') ;  
						  objOption.text="Select"; 
						  objOption.value="";
						  objOption0.text="Days"; 
						  objOption0.value="Days";
						  objOption1.text="Weeks"; 
						  objOption1.value="Weeks";
						  objOption2.text="Months"; 
						  objOption2.value="Months";
						  objOption3.text="Years"; 
						  objOption3.value="Years";
						  el6.options.add(objOption)
						  el6.options.add(objOption0)
						  el6.options.add(objOption1)
						  el6.options.add(objOption2)
						  el6.options.add(objOption3)
						  cell6.appendChild(el6); 
					 	  var cell7 = row.insertCell(7);
						  var el7 = document.createElement('select');
						  el7.name = 'duration' + iteration;
			              el7.id = 'duration' + iteration;
			              el7.setAttribute('class','input_field_color');
			             for(i=0;i<10;i++){
							var objOption0 = document.createElement('option') ;  
							objOption0.text=i; 
							objOption0.value=i;
							el7.options.add(objOption0)  				  
						}				  
							cell7.appendChild(el7); 
						  
					}
				}
			}

			function getSelectedDiagnosis(){
			  document.getElementById("diagnosisdetails").value="";
			  var count = 0;
			  var list = new Array();
			  var obj = document.getElementById("finaldiag");
				for(var i=0;i< obj.options.length;i++){
					if(obj.options[i].selected){
					  if(obj.options[i].value!=""){
						 list[count]= obj.options[i].value;
						 count++;
					   }
					}
				}
				document.getElementById("diagnosisdetails").value=list;
			}
			
			//function getActiveProblem(){
			//  document.getElementById("activeProblems").value="";
			//  var count = 0;
			//  var list = new Array();
			//  var obj = document.getElementById("actprob");
			//  for(var i=0;i< obj.options.length;i++){
			//	if(obj.options[i].selected){
			//	  if(obj.options[i].value!=""){
			//		 list[count]= obj.options[i].value;
			//		 count++;
			//	   }
			//	}
			// }
			//  document.getElementById("activeProblems").value=list
			//}
			
			function getProcedureDetails2(){
				document.getElementById("procedure2").value="";
				var count = 0;
				var list = new Array();
				var obj = document.getElementById("proc2");
				for(var i=0;i< obj.options.length;i++){
					if(obj.options[i].selected){
						if(obj.options[i].value!=""){
							list[count]= obj.options[i].value;
							count++;
						}
					}
				}
				document.getElementById("procedure2").value=list;
			}
			
			function getProcedureDetails(){
				document.getElementById("procedure").value="";
				var count = 0;
				var list = new Array();
				var obj = document.getElementById("proc");
				for(var i=0;i< obj.options.length;i++){
					if(obj.options[i].selected){
						if(obj.options[i].value!=""){
							list[count]= obj.options[i].value;
							count++;
						}
					}
				}
				document.getElementById("procedure").value=list;
			}
			
			function fetchValidation(){
				$("#patientStatus").removeClass("validate[required]");
				$("#admissionDate1").removeClass("validate[required]");
				$("#primaryConsultant1").removeClass("validate[required]"); 
				$("#admissionDate2").removeClass("validate[required]");
				$("#primaryConsultantD").removeClass("validate[required]");
				$("#progressOfStay").removeClass("validate[required]");
				$("#dischargeDate1").removeClass("validate[required]");
				$("#Time2").removeClass("validate[required]");
				$("#hospitalCourse").removeClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]");
				$("#patientStatus1").removeClass("validate[required]");
				$("#progressOfStay1").removeClass("validate[required]");
				$("#deathDate1").removeClass("validate[required]");
				$("#Time3").removeClass("validate[required]");
				$("#causeOfDeath").removeClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]");
			}
			function fetchValidationReset(){
				$("#patientId").removeClass("validate[required]");
				$("#patientStatus").removeClass("validate[required]");
				$("#admissionDate1").removeClass("validate[required]");
				$("#primaryConsultant1").removeClass("validate[required]"); 
				$("#admissionDate2").removeClass("validate[required]");
				$("#primaryConsultantD").removeClass("validate[required]");
				$("#progressOfStay").removeClass("validate[required]");
				$("#dischargeDate1").removeClass("validate[required]");
				$("#Time2").removeClass("validate[required]");
				$("#hospitalCourse").removeClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]");
				$("#patientStatus1").removeClass("validate[required]");
				$("#progressOfStay1").removeClass("validate[required]");
				$("#deathDate1").removeClass("validate[required]");
				$("#Time3").removeClass("validate[required]");
				$("#causeOfDeath").removeClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]");
			}
			
			function medicalDisFunction(value){
				if(value=="Yes"){
					document.getElementById('dischargeDiv').style.display="inline";
					document.getElementById('deathDiv').style.display="none";
					document.getElementById("patientId").value="";
				}else{
					document.getElementById('dischargeDiv').style.display="none";
					document.getElementById('deathDiv').style.display="inline";
					document.getElementById("patientId").value="";
				}
			}
			
			function checkDischargeTime() {
				var date 		= 	new Date();
				var curHour		=	date.getHours();
				var curMin		=	date.getMinutes();
				var time1		=   document.getElementById("Time2").value.split(" ");
				var time2		=	time1[0].split(":");
				if(curHour<12 && time1[1]=="am") {
					if(time2[0]>=curHour) {
						if(time2[0] == curHour) {
							if(time2[1] > curMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Medical Discharge', 
									message:  'Select current/Past Discharge Time', 
									timeout:   2000 
								});
								document.getElementById("Time2").value="";
							}						
						}
					}
				} else if(curHour>12 && time1[1]=="pm") {
					if(time2[0] == 12){
						time2[0] = 0;
					}
					if((parseInt(time2[0])+12) >= curHour) {
						if((parseInt(time2[0])+12) == curHour) {
							if(time2[1] > curMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Medical Discharge', 
									message:  'Select current/Past Discharge Time', 
									timeout:   2000 
								});
								document.getElementById("Time2").value="";
							}						
						}
					}
				}
			}
			
			function checkDeathTime()  {
				var date 		= 	new Date();
				var curHour		=	date.getHours();
				var curMin		=	date.getMinutes();
				var time1		=   document.getElementById("Time3").value.split(" ");
				var time2		=	time1[0].split(":");
				if(curHour<12 && time1[1]=="am") {
					if(time2[0]>=curHour) {
						if(time2[0] == curHour) {
							if(time2[1] > curMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Medical Discharge', 
									message:  'Select current/Past Death Time', 
									timeout:   2000 
								});
								document.getElementById("Time3").value="";
							}						
						}
					}
				} else if(curHour>12 && time1[1]=="pm") {
					if(time2[0] == 12){
						time2[0] = 0;
					}
					if((parseInt(time2[0])+12) >= curHour) {
						if((parseInt(time2[0])+12) == curHour) {
							if(time2[1] > curMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Medical Discharge', 
									message:  'Select current/Past Death Time', 
									timeout:   2000 
								});
								document.getElementById("Time3").value="";
							}						
						}
					}
				}
			}
			
			$(document).ready(function(){
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				document.getElementById('dischargeDiv').style.display="table";	
				document.getElementById('deathDiv').style.display="none"; 
			<%  if(request.getAttribute("dischargeid")!=null){
					String disID=(String)request.getAttribute("dischargeid");%>
					document.getElementById("dischargeId").value		=	  '<%=disID%>';
			<%	}	
				if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("dischargeid")!=null){%>	
						$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
									},
									Yes: function () {
										document.searchForm.dispatch.value	=	'printPrescription';
										$("#searchForm")[0].submit();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
					<%}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'MedicalDischargeCheckList', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% 	}
				}  
				Vector listOfParamVec 		= 	new Vector();
				Vector listOfParamVecPro 		= 	new Vector();
				Vector listOfParamVecProdeth 		= 	new Vector();
			    if(request.getAttribute("searchmedicalbean")!=null){
					bean =(MedicalDischargeDetailsTbl)request.getAttribute("searchmedicalbean"); %>
						document.getElementById("dischargeId").value		=	  '<%=bean.getDischargeId()%>';
					<%	if(bean.getMedicaldischarge()!=null && bean.getMedicaldischarge().equalsIgnoreCase("Yes")){ %>
							document.getElementById('dischargeDiv').style.display="table";	
							document.getElementById('deathDiv').style.display="none";	
					<%		if(bean.getPatientDetailsTbl() != null) { %>
									document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
					<%		} 
							if(bean.getEpisodeDetailsTbl() != null) {%>
									document.getElementById("episodeID").value		=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%		}
							if(bean.getEmpDetailsTblByPrimaryConsultantId()!= null) { 
									String fname= "";
									long consultId=0;
									if(bean.getEmpDetailsTblByPrimaryConsultantId().getFirstName()!=null){
										 fname= bean.getEmpDetailsTblByPrimaryConsultantId().getFirstName();
									}
									if(bean.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId()!=null){
										 consultId= bean.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId();
									}
								%>
									document.getElementById("primaryConsultant1").value		=	  '<%=fname%>';
									document.getElementById("primaryConsultant").value		=	  '<%=consultId%>';
				<%		    } 
							if(bean.getAdmissionDate()!=null){	
									 SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									 String db = sdf.format(bean.getAdmissionDate());	%>
								     document.getElementById("admissionDate1").value	=	  '<%=db%>';
				<%		    }
							if(bean.getAppointmentDate()!=null){	
									 SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									 String ad = sdf.format(bean.getAppointmentDate()); 		%>
								     document.getElementById("appointmentDate1").value	=	  '<%=ad%>';
				<%		    }
				
							if(bean.getDischargeDate()!=null){	
									 SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									 String d = sdf.format(bean.getDischargeDate()); 		%>
								     document.getElementById("dischargeDate1").value	=	  '<%=d%>';
				<%		    }
				
							if(bean.getReferalDoctor()!= null) { %>
									document.getElementById("referalDoctor").value		=	'<%=bean.getReferalDoctor()%>';
					<%		}
							if(bean.getDischargeTime()!= null) { %>
									document.getElementById("Time2").value		=	'<%=bean.getDischargeTime()%>';
					<%		}
							//if(request.getAttribute("activeprob")!=null) { 
							//	ArrayList arr		= 	(ArrayList)request.getAttribute("activeprob");
							//	Iterator it =	arr.iterator();
							//	while(it.hasNext()) {
							//		MedicalDischargeActiveProblemsTbl mact	=	(MedicalDischargeActiveProblemsTbl)it.next();
							//		listOfParamVec.add(mact.getMasterActiveProblemsTbl().getActiveProblemId());
							//	}
						//	}
							if(request.getAttribute("arrayListProcedure")!=null) {
								ArrayList arr		= 	(ArrayList)request.getAttribute("arrayListProcedure");
								Iterator it =	arr.iterator();
								while(it.hasNext()) {
									MedicalDischargeProcedurePerformedTbl mpro	=	(MedicalDischargeProcedurePerformedTbl)it.next();
									listOfParamVecPro.add(mpro.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
								}
							}
					}if(bean.getMedicaldischarge()!=null && bean.getMedicaldischarge().equalsIgnoreCase("No")){%>
							document.getElementById('dischargeDiv').style.display="none";	
							document.getElementById('deathDiv').style.display="table";	
							document.getElementById('death').checked=true;
					
					<%		if(bean.getPatientDetailsTbl() != null) { %>
									document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
					<%		} 
							if(bean.getEpisodeDetailsTbl() != null) {%>
									document.getElementById("episodeID").value		=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%		}
							if(bean.getEmpDetailsTblByPrimaryConsultantId()!= null) { 
									String fname= "";
									long consultId=0;
									if(bean.getEmpDetailsTblByPrimaryConsultantId().getFirstName()!=null){
										 fname= bean.getEmpDetailsTblByPrimaryConsultantId().getFirstName();
									}
									if(bean.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId()!=null){
										 consultId= bean.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId();
									}
								%>
									document.getElementById("primaryConsultantD").value		=	  '<%=fname%>';
									document.getElementById("primaryConsultant2").value		=	  '<%=consultId%>';
				<%		    } 
							if(bean.getAdmissionDate()!=null){	
									 SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									 String db = sdf.format(bean.getAdmissionDate());	%>
								     document.getElementById("admissionDate2").value	=	  '<%=db%>';
				<%		    }
							if(bean.getDeathDate()!=null){	
									 SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									 String d = sdf.format(bean.getDeathDate()); 		%>
								     document.getElementById("deathDate1").value	=	  '<%=d%>';
				<%		    }
							if(bean.getDeathTime()!= null) { %>
									document.getElementById("Time3").value		=	'<%=bean.getDeathTime()%>';
					<%		}
							if(request.getAttribute("arrayListProcedure")!=null) {
								ArrayList arr		= 	(ArrayList)request.getAttribute("arrayListProcedure");
								Iterator it =	arr.iterator();
								while(it.hasNext()) {
									MedicalDischargeProcedurePerformedTbl mpro	=	(MedicalDischargeProcedurePerformedTbl)it.next();
									listOfParamVecProdeth.add(mpro.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
								}
							}
					}
				}//bean if
				
			    if(request.getAttribute("ServiceNotConfirmed")!=null){  %>
					MM_openBrWindow2("medicalDischargeConfirm.jsp",'345','width=450,height=300');
		   <%   }
				if(request.getAttribute("Printdischargeid")!=null){
					String id = request.getAttribute("Printdischargeid").toString(); %>
					printFile('<%=id%>');
		<%		}  %>
			}); 
			
			function resetValues() {
				document.getElementById("medicaldischarge").click();
			}
			var wind=""; 
			function printFile(patientId){
				wind = window.open("Prints/Prescription"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				// window.print("Prints/PatientReport"+patientId+".pdf");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Medical Discharge Details</h3>    
				</div>
	    <form name="searchForm" id="searchForm" action="medDisAction.do" method="post">
		<table width="100%" border=0>
			<tr>
				<td align="right" width="40%">&nbsp;</td>
				<td align="left" width="9%">Discharge
				<input type="radio" id="medicaldischarge"  size="20" name="medicaldischarge" value="Yes" checked onclick="medicalDisFunction(this.value)"/></td>
				<td width="20%">Death
				<input type="radio" id="death"  size="20" name="medicaldischarge" value="No" onclick="medicalDisFunction(this.value)"/></td>
				<td align="right" width="38%">&nbsp;</td>
			</tr>
			<tr> 
			<%	if(bean.getPatientDetailsTbl() != null) { %>
					<td>&nbsp;</td>
					<td align="left" >Patient ID:<span class="mandatory">*</span></td>
					<td colspan="2"><input type="text" id="patientId"  name="patientId" class="input_field_medium validate[required]" readOnly="readOnly"/>
				<!--	<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>
					<input name="search1" type="submit" id="search1" value="Fetch" onclick="set('search1');fetchValidation();"/>-->
					<input type="hidden" name="dispatch" id="dispatch"/></td>
			<%  }else{%>
					<td>&nbsp;</td>
					<td align="left" >Patient ID:<span class="mandatory">*</span></td>
					<td colspan="2"><input type="text" id="patientId"  name="patientId" class="input_field_medium validate[required]" readOnly="readOnly"/>
					<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>
					<input name="search1" type="submit" id="search1" value="Fetch" onclick="set('search1');fetchValidation();"/>
					<input type="hidden" name="dispatch" id="dispatch"/></td>
			<%   }%>	
			</tr>
			<input type="hidden" id="dischargeId" size="11" name="dischargeId"/>
			<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
		</table>
		<div id="dischargeDiv" name ="dischargeDiv">
			<table width="100%">
				<tbody> 
					<input type="hidden" id="patId" size="21" name="patId" />
				<!--	<input type="hidden" id="dischargeId" size="11" name="dischargeId" />-->
					<input type="hidden" id="createdDate" size="11" name="createdDate" />
					<input type="hidden" id="episodeID" size="11" name="episodeID" />
					<input type="hidden" id="createdTime" size="11" name="createdTime" />
					<input type="hidden" id="diagnosisID" size="11" name="diagnosisID" />
					<input type="hidden" id="description" size="11" name="description" />
					<input type="hidden" id="drugId" size="11" name="drugId" />
					<input type="hidden" id="diagnosisType" size="11" name="diagnosisType" value="Final"/>
					<input type="hidden" id="captureFrom" size="11" name="captureFrom" value="Medical Discharge"/>
					<tr>
						<td width="20%" align=right>Admission Date<span class="mandatory">*</span></td>
						<td width="29%"><input type="text"  id="admissionDate1" size="11" name="admissionDate1" class="input_field_medium validate[required]" readOnly="readOnly" /></td>
						<td width="14%" align="right">Discharge Date<span class="mandatory">*</span></td>  
						<%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){%> 
						<td width="37%"><input type="text" id="dischargeDate1"  disbaled="disbaled" name="dischargeDate1" />&nbsp;</td>
						<%	}}
							else{
								Date d	=	new Date();
								SimpleDateFormat	sdf	=	new SimpleDateFormat("dd/MM/yyyy");
								String cdate	=	sdf.format(d);%>
								<td width="37%"><input type="text" id="dischargeDate1"   name="dischargeDate1" class="input_field_medium validate[required,custom[custdate],past[now]]  text-input datepicker" value="<%=cdate%>" />&nbsp;
						<%	}%>
					</tr>
					<tr> 
						<td width="20%" align="right">Primary Consultant<span class="mandatory">*</span></td>						
						<td><input type="text"  id="primaryConsultant1" size="11" name="primaryConsultant1"  class="input_field_medium validate[required]" readOnly="readOnly"  />
						<input type="hidden" id="primaryConsultant" size="11" name="primaryConsultant"  readOnly="readOnly" />&nbsp;</td>
						<td width="14%" align="right">Discharge Time<span class="mandatory">*</span></td>
						<td ><input type="text"  id="Time2" readOnly="readOnly" ONBLUR="validateDatePicker(this);checkDischargeTime();" name="Time2" class="input_field_medium validate[required]"/> 
						 <IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" ONCLICK="selectTime(this,document.getElementById('Time2'))">  
					</tr>
					<tr> 
						<td width="20%" align="right">Secondary Consultant</td>
						<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td colspan="14"><select id="secondaryConsultant" name="secondaryConsultant"   >
							<option value="" >Select</option>
							  <% try{
									Hashtable ht=util.getRefDoctorList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int secondary=0;
									if(bean.getEmpDetailsTblBySecondaryConsultantId()!=null){
										secondary=Integer.parseInt(bean.getEmpDetailsTblBySecondaryConsultantId().getEmployeeId().toString());
									}	
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
										    id =Integer.parseInt(listOfIds.get(i).toString());
											desc= ht.get(id).toString();
											if(secondary==id){	 %>
												    <option value="<%=id%>" selected> <%=desc%></option>
										  <%}else{   %>
												<option value="<%=id%>" > <%=desc%></option>
										 <% }
										}
									}
								} catch(Exception ex){ex.printStackTrace();}  	 %>
							  </select>
						&nbsp;</td>
						<%  }}
						else{
						%>
						<td colspan="14"><select id="secondaryConsultant" name="secondaryConsultant"  class="input_field_mdropdown">
							<option value="" >Select</option>
							 <% try{
									Hashtable ht=util.getRefDoctorList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int secondary=0;
									if(bean.getEmpDetailsTblBySecondaryConsultantId()!=null){
										secondary=Integer.parseInt(bean.getEmpDetailsTblBySecondaryConsultantId().getEmployeeId().toString());
									}	
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
										    id =Integer.parseInt(listOfIds.get(i).toString());
											desc= ht.get(id).toString();
											if(secondary==id){	 %>
												<option value="<%=id%>" selected> <%=desc%></option>
										  <%} else{   %>
												<option value="<%=id%>" > <%=desc%></option>
										 <% }
										}
									}
								} catch(Exception ex){ex.printStackTrace();}  	 %>
							  </select>
						&nbsp;</td>
						<%}%>
					</tr>
					<tr> 
						<td width="20%" align="right">Patient Status<span class="mandatory">*</span></td>
						<%  if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){ %> 
						<td colspan="3" ><select id="patientStatus" name="patientStatus"  disabled="disabled" class="input_field_mdropdown" >
							<option value="" >Select</option>
							  <%try{
									Hashtable ht=util.getPatientStatusList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int patientStatus=0;
									if(bean.getMasterPatientStatusTbl()!=null){
										patientStatus=Integer.parseInt(bean.getMasterPatientStatusTbl().getPatientStatusId().toString());
									}	
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id =Integer.parseInt(listOfIds.get(i).toString());
											desc= ht.get(id).toString();
											if(patientStatus==id){   %>
												<option value="<%=id%>" selected> <%=desc%></option>
										<%  } else {  %>
											    <option value="<%=id%>" > <%=desc%></option>
								       <%   }
									    }
								    }
							    } catch(Exception ex){ex.printStackTrace();}   %>
							  </select>
						&nbsp;</td>
						<%}}
						else{%>
							<td colspan="3" ><select id="patientStatus" name="patientStatus"  class="input_field_mdropdown validate[required]">
									<option value="" >Select</option>
									  <% try{
											Hashtable ht=util.getPatientStatusList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";int patientStatus=0;
											if(bean.getMasterPatientStatusTbl()!=null){
												patientStatus=Integer.parseInt(bean.getMasterPatientStatusTbl().getPatientStatusId().toString());
											}	
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
												    id =Integer.parseInt(listOfIds.get(i).toString());
													desc= ht.get(id).toString();
													    if(patientStatus==id){	 %>
															<option value="<%=id%>" selected> <%=desc%></option>
												   <%	} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
												   <%   }
												}
											}
								     	} catch(Exception ex){ex.printStackTrace();} %>
									  </select>
					&nbsp;  </td>
					<%}%>
					</tr>
					<tr > 
						<td width="20%" align=right >Progress Of Stay:<span class="mandatory">*</span> </td>
						<%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td colspan="3" ><select name="progressOfStay" id="progressOfStay"   disabled="disabled" class="input_field_mdropdown">
						<option value="" >Select</option>
						<%String progressOfStay="";
							if(bean.getProgressOfStay()!=null){
								progressOfStay=bean.getProgressOfStay();
							}
						%>
						<option value="Complicated" <%if(progressOfStay.equalsIgnoreCase("Complicated")) {out.println("selected");}%>>Complicated</option>
						<option value="Uncomplicated"<%if(progressOfStay.equalsIgnoreCase("Uncomplicated")){out.println("selected");}%>>Uncomplicated</option>
						</select>
						&nbsp;</td>
						<%}}
						else{
						%>
						<td colspan="3" ><select name="progressOfStay" id="progressOfStay"  class="input_field_mdropdown validate[required]" >
						<option value="" >Select</option>
						<%String progressOfStay="";
							if(bean.getProgressOfStay()!=null){
								progressOfStay=bean.getProgressOfStay();
							}
						%>
						<option value="Complicated" <%if(progressOfStay.equalsIgnoreCase("Complicated")) {out.println("selected");}%>>Complicated</option>
						<option value="Uncomplicated"<%if(progressOfStay.equalsIgnoreCase("Uncomplicated")){out.println("selected");}%>>Uncomplicated</option>
						</select>
						&nbsp;</td>
						<%}%>
					</tr>
					<th class="tblFooters" align="left" height="27" colSpan="5"><b>Discharge Medicine  and Instruction</b></th>
					<tr>
						<%	if(request.getAttribute("buttonText")!=null){	%>
						<td colspan="4">
					    <table width =100% class="data" id="tablestructure">
						    <thead>
								<tr class="hder">
									<th id="b">S.NO.</th>
									<th id="th2">Drugs</th>
									<th id="th3">Molecule</th>
									<th id="th4">Route</th>
									<th id="th5">Dosage</th>
									<th id="th4">Duration UOM</th>
									<th id="th5">Duration</th>        
								</tr>
							</thead>
							<tbody>
								<% if(request.getAttribute("buttonText").equals("update")){ 
									if(request.getAttribute("drugList")!=null && !request.getAttribute("drugList").equals("")){
										ArrayList	list	=	(ArrayList)request.getAttribute("drugList");
										if(list!=null && list.size()>0 ){
											Iterator it = list.iterator();
											int i	=	1;
											while(it.hasNext()){
												PatientPrescribeDrugsTbl ppd = (PatientPrescribeDrugsTbl)it.next();
												String drug		=	"";
												String molecule	=	"";
												String route	=	"";
												String dosage	=	"";
												String uom		=	"";
												String duration	=	"";
												String desc		=	"";	
												if(ppd.getMsMatServiceHeaderSpTbl()!=null){
													desc		=	util.getMasterPharmacyMedical(ppd.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
													
													String[] arr	=	desc.split(",");	
													
													if(arr[0]!=null){
														drug		=	arr[0];
													}
													if(arr[1]!=null){
														dosage		=	arr[1];
													}
													if(arr[2]!=null){
														molecule	=	arr[2];
													}
													if(arr[3]!=null){
														route		=	arr[3];	
													}
												}
												if(ppd.getDurationUom()!=null){
													uom			=	ppd.getDurationUom();
												}
												if(ppd.getDuration()!=null){
													duration	=	ppd.getDuration();
												}	%>
											<tr>
												<td><%=i%></td>
												<td><%=drug%></td>
												<td><%=molecule%></td>
												<td><%=route%></td>
												<td><%=dosage%></td>
												<td><%=uom%></td>
												<td><%=duration%></td>
											</tr>
							
						<%				i++;	} 
										}
									}
								}%>
						    </tbody> 
						</table>		
						</td><%}else{ %>
							<td align="right">Drug</td>
							<td colspan="2" ><select name="drugs" id="drugs" class="input_field_mdropdown" >
									  <option value="">Select</option>
										   <% try{
										  Hashtable ht= util.getDrugsMaterialPhrcy();
										  ArrayList listOfIds =(ArrayList)ht.get("Ids");
										  int id=0; String desc="";
										  if(listOfIds!=null){
										  for(int i=0;i<listOfIds.size();i++){
											 id =Integer.parseInt(listOfIds.get(i).toString());
											 desc = ht.get(id).toString();%>
										   <option value="<%=id%>"> <%=desc%></option>
										   <%
											 }
											  } 
										  }       
											   catch(Exception ex){ex.printStackTrace();}
										 %>  
									</select><input type="button" name="add" value="Add" onclick="addRowToDrugsTable(); "/></td>
					</tr>
				<%}%>
					<input type="hidden" id="patientId" name="patientId"/>
					<input type="hidden" id="captureFrom" name="captureFrom" value="Medical Discharge"/>
				</tbody>
			</table>
			<table class="odd" id="tblDrugs" border="1" width="100%">
					<input type="hidden" name="drugstablelength" id="drugstablelength" /> 
				</table> 
			<table class="data" id="tablestructure" width="100%">
				<thead>
					<tr>
						<th colspan="3" align="left" >Procedure Performed</th>
					</tr>
				</thead>
				<tbody>
					<tr >
					  	<td align="right" width="7%">Procedure Code</td>
							<%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td align="left" width="40%"><select multiple="multiple" class="input_field_mdropdown" disbaled="disbaled"  size="6" id="proc" name="proc"  onchange="getProcedureDetails()">
						  <option value=""></option>
						  <% try{  
								Hashtable ht= util.getProcedureList();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								int id=0; String desc="";
								for(int i=0;i<listOfIds.size();i++){
									id =Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString(); 
									if(listOfParamVecPro.contains(id)){%>
										<option value="<%=id%>" selected> <%=desc%></option>
						<%			}else{%>
										<option value="<%=id%>" disabled> <%=desc%></option>
						  <%		} }
								}catch(Exception ex){} %>
						</select>
						<input type="hidden" id="procedure"   name="procedure"/>
						</td>
						 <%}}
						 else{
						 %>
						 <td align="left" width="29%"><select multiple="multiple" class="input_field_mdropdown" size="6" id="proc" name="proc"  onchange="getProcedureDetails()">
						  
						 <% try{ 
								Hashtable ht= util.getProcedureList();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								int id=0; String desc="";
								for(int i=0;i<listOfIds.size();i++){
									id = Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString(); %>
									<option value="<%=id%>" > <%=desc%></option>
						  <%	}
							}catch(Exception ex){} %>
						</select>
						<input type="hidden" id="procedure"   name="procedure" value="" />
						</td>
						<%}%>
					
					</tr>
				</tbody>
			</table>
			<table class="data" id="tablestructure" width="100%">
			    <thead>
					<tr>
						<th align="left" >Active Problems</th>
						<th width="654" id="th3"></th>
					</tr>
				</thead>
				<tbody>
					<tr>
					   <% if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")){ %>
							    <td colspan="2"> 
								<table width =100% class="data" id="tablestructure">
									<thead>
									    <tr class="hder">
											<th id="th2">Active Code </th>
											<th id="th2">Description</th>
										</tr>
									</thead>
									<tbody>
									 <% try {
											if(request.getAttribute("arrayListFinalDiag")!=null) { 
												ArrayList list		= 	(ArrayList)request.getAttribute("arrayListFinalDiag");
												if(list!=null && list.size()>0 ){
													Iterator it = list.iterator();
													while(it.hasNext()){
														PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)it.next();
														if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("ActiveProblem")){	
															String finDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
															String desc="";
															if(addVO.getDescription()!=null){
																desc=addVO.getDescription(); 
															}  %>
										
															<tr>
															  <td><%=finDiag%></td>
															  <td><%=desc%></td>
															</tr>
									  <%			    }
													}
												 }
										    }
										}catch(Exception e){
											e.printStackTrace();
										}   %>
									</tbody>
							    </table>
							    </td>
					 <%  }}else{%>
							<td align="right" width="20%">Active Problems Code </td>
							<td><input type="text" class="input_field_text" name="activediag" id="activediag" readOnly="true"/>
								 <input type="text" class="input_field_large" name="activedescription" id="activedescription" size="50" readOnly="true"/>
								 <input type="hidden" id="activeDiagnosisID" name="activeDiagnosisID" value="" /><input name="button2" type="button" onclick="MM_openBrWindow('ICDSearchSFS.jsp?purpose=active','123','scrollbars=yes,width=950,height=650')"  value="..." />
								 <input type="button" name="add" value="Add" onclick="addRowToActiveTable('save');"/>
							</td> 
					<%	} %>
					</tr>
				</tbody>
			</table>
			<table class="odd" id="tblFinalActive"  name="tblFinalActive" border="1" width="100%" >
				<input type="hidden" name="activetablelength" id="activetablelength" />  
			</table>
			<table class="data" id="tablestructure" width="100%">
			    <thead>
					<tr>
						<th align="left" >Final Diagnosis</th>
						<th width="654" id="th3"></th>
					</tr>
				</thead>
				<tbody>
					<tr>
					   <% if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")){ %>
							    <td colspan="2"> 
								<table width =100% class="data" id="tablestructure">
									<thead>
									    <tr class="hder">
											<th id="th2">Final Diagnosis Code</th>
											<th id="th2">Description</th>
										</tr>
									</thead>
									<tbody>
									 <% try {
											if(request.getAttribute("arrayListFinalDiag")!=null) { 
												ArrayList list		= 	(ArrayList)request.getAttribute("arrayListFinalDiag");
												if(list!=null && list.size()>0 ){
													Iterator it = list.iterator();
													while(it.hasNext()){
														PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)it.next();
														if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("Final")){
															String finDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
															String desc="";
															if(addVO.getDescription()!=null){
																desc=addVO.getDescription(); 
															}  %>
										
															<tr>
															  <td><%=finDiag%></td>
															  <td><%=desc%></td>
															</tr>
												<%		}
									  			    }
												 }
										    }
										}catch(Exception e){
											e.printStackTrace();
										}   %>
									</tbody>
							    </table>
							    </td>
					 <%  }}else{%>
							<td align="right" width="20%">Final Diagnosis Code </td>
							<td><input type="text" class="input_field_text" name="finaldiag" id="finaldiag" readOnly="true"/>
								 <input type="text" class="input_field_large" name="fdescription" id="fdescription" size="50" readOnly="true"/>
								 <input type="hidden" id="fDiagnosisID" name="fDiagnosisID" value="" /><input name="button2" type="button" onclick="MM_openBrWindow('ICDSearchSFS.jsp?purpose=finDiag','123','scrollbars=yes,width=950,height=650')"  value="..." />
								 <input type="button" name="add" value="Add" onclick="addRowToFinalTable('save');"/>
							</td> 
					<%	} %>
					</tr>
				</tbody>
			</table>
			<table class="odd" id="tblFinal"  name="tblFinal" border="1" width="100%" >
				<input type="hidden" name="finaltablelength" id="finaltablelength" />  
			</table>	
			<table class="data" id="tablestructure" width="100%">
				<tbody>
					<tr>
						<td width="20%" align="right">Referral Doctor<span class="mandatory"></span></td>
						<td colspan="2">
						<input type="text" id="referalDoctor"   name="referalDoctor" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" />   </td>
					</tr>
					
					<tr >
						<td align="right">Follow Up:<span class="mandatory"></span></td>
						<td width="14%">Duration</td>
						<td>&nbsp;</td>
						<td>Time Frame</td>
					</tr>
					<tr >
						<td align=right><span class="mandatory"></span></td>
						<%
						if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")){
									
						%> 
						<td width="14%">  
						        <% String durati	=	"";
									if(bean.getDuration()!=null){
										durati	= "0"+Integer.toString(bean.getDuration());										
									}
								%>
						<select name="duration" id="duration" class="input_field_dropdown" disabled="disabled"> 
							<option value="" >Select</option>
							<option value="00" <%if(durati.equalsIgnoreCase("00")) {out.println("selected");}%>>00</option>
							<option value="01" <%if(durati.equalsIgnoreCase("01")) {out.println("selected");}%>>01</option>
							<option value="02" <%if(durati.equalsIgnoreCase("02")) {out.println("selected");}%>>02</option>
							<option value="03" <%if(durati.equalsIgnoreCase("03")) {out.println("selected");}%>>03</option>
							<option value="04" <%if(durati.equalsIgnoreCase("04")) {out.println("selected");}%>>04</option>
							<option value="05" <%if(durati.equalsIgnoreCase("05")) {out.println("selected");}%>>05</option>
							<option value="06" <%if(durati.equalsIgnoreCase("06")) {out.println("selected");}%>>06</option>
							<option value="07" <%if(durati.equalsIgnoreCase("07")) {out.println("selected");}%>>07</option>
							<option value="08" <%if(durati.equalsIgnoreCase("08")) {out.println("selected");}%>>08</option>
							<option value="09" <%if(durati.equalsIgnoreCase("09")) {out.println("selected");}%>>09</option>
					    </select>
						</td>
					 <%     }
					    }
					 else{ %>
						<td width="14%">        
							<select name="duration" id="duration" class="input_field_dropdown" value="<%=bean.getDuration()%>"> 
								<option value="" >Select</option>
								   <% String duration	=	"";
										if(bean.getDuration()!=null){
											duration	= Integer.toString(bean.getDuration());
										} 														%>
								<option value="00" <%if(duration.equalsIgnoreCase("00")) {out.println("selected");}%>>00</option>
								<option value="01" <%if(duration.equalsIgnoreCase("01")) {out.println("selected");}%>>01</option>
								<option value="02" <%if(duration.equalsIgnoreCase("02")) {out.println("selected");}%>>02</option>
								<option value="03" <%if(duration.equalsIgnoreCase("03")) {out.println("selected");}%>>03</option>
								<option value="04" <%if(duration.equalsIgnoreCase("04")) {out.println("selected");}%>>04</option>
								<option value="05" <%if(duration.equalsIgnoreCase("05")) {out.println("selected");}%>>05</option>
								<option value="06" <%if(duration.equalsIgnoreCase("06")) {out.println("selected");}%>>06</option>
								<option value="07" <%if(duration.equalsIgnoreCase("07")) {out.println("selected");}%>>07</option>
								<option value="08" <%if(duration.equalsIgnoreCase("08")) {out.println("selected");}%>>08</option>
								<option value="09" <%if(duration.equalsIgnoreCase("09")) {out.println("selected");}%>>09</option>
							</select>
						</td>
					<%  } 
						if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")){
						%> 
							<td>&nbsp;</td>
						<td><select name="timeFrame" id="timeFrame" class="input_field_dropdown" disabled="disabled"  value="<%=bean.getTimeFrame()%>" /> 
							  <option value="" >Select</option>
							   <% String timeFrame	=	"";
									if(bean.getTimeFrame()!=null){
										timeFrame	=	bean.getTimeFrame();
									}
								%>
						<option value="Day" <%if(timeFrame.equalsIgnoreCase("Day")) {out.println("selected");}%>>Day</option>
						<option value="Week" <%if(timeFrame.equalsIgnoreCase("Week")) {out.println("selected");}%>>Week</option>
						<option value="Month" <%if(timeFrame.equalsIgnoreCase("Month")) {out.println("selected");}%>>Month</option>
						<option value="Year" <%if(timeFrame.equalsIgnoreCase("Year")) {out.println("selected");}%>>Year</option>
						</select>		 </td>
						<%}}
						else{
						%>
						 <td>&nbsp;</td>
						<td><select name="timeFrame" id="timeFrame" class="input_field_dropdown" value="<%=bean.getTimeFrame()%>" /> 
							  <option value="" >Select</option>
							   <% String timeFrame	=	"";
									if(bean.getTimeFrame()!=null){
										timeFrame	=	bean.getTimeFrame();
									}
								%>
						<option value="Day" <%if(timeFrame.equalsIgnoreCase("Day")) {out.println("selected");}%>>Day</option>
						<option value="Week" <%if(timeFrame.equalsIgnoreCase("Week")) {out.println("selected");}%>>Week</option>
						<option value="Month" <%if(timeFrame.equalsIgnoreCase("Month")) {out.println("selected");}%>>Month</option>
						<option value="Year" <%if(timeFrame.equalsIgnoreCase("Year")) {out.println("selected");}%>>Year</option>
						</select>		 </td>
						<%}%>
					</tr>
					
				    <tr>
						<td width="20%" align="right">Appointment Date<span class="mandatory"></span></td>
						<td colspan="4" >
					     <input type="text" class="input_field_medium" id="appointmentDate1" size="11" name="appointmentDate1" readOnly="readOnly" /></td>
					</tr>
					
					<tr><td align="right">Hospital Course<span class="mandatory">*</span></td>
						<td align="left">
						 <%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<textarea style="border: outset;overflow:auto;" class="input_textarea" id="hospitalCourse" name="hospitalCourse" readOnly="readOnly"  cols="30" rows="5">
					  <%=bean.getHospitalCourse()%>
					   </textarea>	  </td>
					   <%}}
						else{
					   %>
					    <textarea id="hospitalCourse" name="hospitalCourse" style="border: outset;overflow:auto;" class="input_textarea validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]" cols="25" rows="5" ></textarea></td>
					   <%}%>
						<td width="14%" align="right">Advice:</td>
						<td width="37%">
						<%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){
										if(bean.getAdvice()!=null){%>
											<textarea id="advice" name="advice" style="border: outset;overflow:auto;" class="input_textarea" cols="30" rows="5" ><%=bean.getAdvice()%></textarea></td>
									<%	}else{%>
											<textarea id="advice" name="advice" style="border: outset;overflow:auto;" class="input_textarea" cols="30" rows="5" ></textarea></td>
								<%		} 
						 			}
							}else{ %>
								<textarea id="advice" name="advice" style="border: outset;overflow:auto;" class="input_textarea" cols="30" rows="5" ></textarea></td>
						 <% }%>
					</tr>
					<tr>
					<%		if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){  %>
									<th colspan="4" align="right"><input type="submit" name="print" id="print" value="Print" onclick="set('printPrescription');"></th>

						<%			}
							}else{ %>
								<th class="tblFooters" align="right" height="27" colSpan="4">
									<input name="save" type="submit" value="Add Discharge Detail" onclick="checkDischargeTime();set('save');"/>
									<input type="submit" name="reset" id="reset" value="Reset" onclick="set('reset');fetchValidationReset();" />
								</th>	
						<%  }%>
						
					</tr>
				</tbody>
			</table>
		</div>
		<div id="deathDiv" name ="deathDiv" >
				<table width="100%">
			    <tbody>
						<input type="hidden" id="patId" size="21" name="patId" />
					<!--	<input type="hidden" id="dischargeId" size="11" name="dischargeId"/>-->
						<input type="hidden" id="deathId" size="11" name="deathId"/>
						<input type="hidden" id="createdDate" size="11" name="createdDate" />
						
				<!--	<input type="hidden" id="episodeID" size="11" name="episodeID" /> -->
				
						<input type="hidden" id="createdTime" size="11" name="createdTime" />
						<input type="hidden" id="diagnosisID" size="11" name="diagnosisID" />
						<input type="hidden" id="drugId" size="11" name="drugId" />
						<input type="hidden" id="diagnosisType" size="11" name="diagnosisType" value="Final"/>
						<input type="hidden" id="captureFrom" size="11" name="captureFrom" value="Medical Death"/>				
					<tr>
						<td width="20%" align="right">Admission Date<span class="mandatory">*</span></td>
						<td width="29%"><input type="text"  id="admissionDate2" name="admissionDate2" class="input_field_medium validate[required]" readOnly="readOnly" />
						&nbsp;&nbsp;	</td>
						<td width="14%" align="right">Death Date<span class="mandatory">*</span></td>
						<%	Date d	=	new Date();
							SimpleDateFormat	sdf	=	new SimpleDateFormat("dd/MM/yyyy");
							String cdate	=	sdf.format(d);%>
						<td width="37%"><input type="text" id="deathDate1" name="deathDate1" class="input_field_medium validate[required,custom[custdate],past[now]]  text-input datepicker" value="<%=cdate%>"/>
						&nbsp;</td>
					</tr>
					<tr > 
						<td align=right >Primary Consultant<span class="mandatory">*</span></td>
						<td><input type="text" id="primaryConsultantD" size="11" name="primaryConsultantD"  class="input_field_medium validate[required]" readOnly="readOnly"  />
						<input type="hidden" id="primaryConsultant2" size="11" name="primaryConsultant2"  readOnly="readOnly" />
						&nbsp;</td>
						<td align=right>Death Time<span class="mandatory">*</span></td>
						<td ><input type="text"  id="Time3" readOnly="readOnly" onblur="checkDeathTime()" class="input_field_medium validate[required]" name="Time3" /> 
						 <IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" ONCLICK="selectTime(this,document.getElementById('Time3'))">  
					</tr>
					<tr> 
						<td align="right">Secondary Consultant</td>
							<%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td><select id="secondaryConsultant1" name="secondaryConsultant1" class="input_field_mdropdown" >
							<option value="" >Select</option>
							  
							  <% try{
									Hashtable ht=util.getEmployeeList();
						   
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
												   int id=0; String desc="";int secondary=0;
									if(bean.getEmpDetailsTblBySecondaryConsultantId()!=null){
										secondary=Integer.parseInt(bean.getEmpDetailsTblBySecondaryConsultantId().getEmployeeId().toString());
									}	
									if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													 id =Integer.parseInt(listOfIds.get(i).toString());
													 desc= ht.get(id).toString();
													 if(secondary==id){	
												   %>
												   <option value="<%=id%>" selected> <%=desc%></option>
												   <%}
													else{   %>
															<option value="<%=id%>" > <%=desc%></option>
													 <% }
												}
									}
									} catch(Exception ex){ex.printStackTrace();}  	 %>
							  </select>
						&nbsp;</td>
						<%}}
						else{
						%>
						<td><select id="secondaryConsultant1" name="secondaryConsultant1" class="input_field_mdropdown">
							<option value="" >Select</option>
							  
							  <% try{
									Hashtable ht=util.getEmployeeList();
						   
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
												   int id=0; String desc="";int secondary=0;
									if(bean.getEmpDetailsTblBySecondaryConsultantId()!=null){
										secondary=Integer.parseInt(bean.getEmpDetailsTblBySecondaryConsultantId().getEmployeeId().toString());
									}	
									if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													 id =Integer.parseInt(listOfIds.get(i).toString());
													 desc= ht.get(id).toString();
													 if(secondary==id){	
												   %>
												   <option value="<%=id%>" selected> <%=desc%></option>
												   <%}
													else{   %>
															<option value="<%=id%>" > <%=desc%></option>
													 <% }
												}
									}
									} catch(Exception ex){ex.printStackTrace();}  	 %>
							  </select>
						&nbsp;</td>
						<%}%>
						<td align="right">Cause Of Death<span class="mandatory"><span class="mandatory">*</span></span></td>
						<%
							if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){			%> 
									<td ><textarea id="causeOfDeath" name="causeOfDeath" cols="25" rows="5" readOnly="readOnly"  textarea style="overflow:auto">
									<%=bean.getCauseOfDeath()%>
									</textarea>
							 <% }
							} else {  %> 
									<td ><textarea id="causeOfDeath" name="causeOfDeath" style="overflow:auto;" class="validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]" cols="30" rows="5" ></textarea></td>
							<%}%>
					</tr>
					<tr > 
						<td align="right">Patient Status<span class="mandatory">*</span></td>
						<%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td colspan="3" ><select id="patientStatus1" name="patientStatus1"  disabled="disabled"  >
							<option value="" >Select</option>
							  
							  <% try{
									Hashtable ht=util.getPatientStatusList();
						   
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
												   int id=0; String desc="";int patientStatus=0;
									if(bean.getMasterPatientStatusTbl()!=null){
										patientStatus=Integer.parseInt(bean.getMasterPatientStatusTbl().getPatientStatusId().toString());
									}	
									if(listOfIds!=null){
												   for(int i=0;i<listOfIds.size();i++){
													 id =Integer.parseInt(listOfIds.get(i).toString());
													 desc= ht.get(id).toString();
													 if(patientStatus==id){	
								   %>
								   <option value="<%=id%>" selected> <%=desc%></option>
								   <%}
									 else{
								   %>
											<option value="<%=id%>" > <%=desc%></option>
									 
								   <%
							  }}
								  }
							  }       
							  catch(Exception ex){ex.printStackTrace();}  
						 %>
							  </select>
						&nbsp;</td>
						<%}}
						else{%>
							<td colspan="3" ><select id="patientStatus1" name="patientStatus1" class="input_field_medium validate[required]" >
									<option value="" >Select</option>
									  <% try{
											Hashtable ht=util.getPatientStatusList();
						   
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";int patientStatus=0;
											if(bean.getMasterPatientStatusTbl()!=null){
												patientStatus=Integer.parseInt(bean.getMasterPatientStatusTbl().getPatientStatusId().toString());
											}	
											if(listOfIds!=null){
											    for(int i=0;i<listOfIds.size();i++){
													id =Integer.parseInt(listOfIds.get(i).toString());
													desc= ht.get(id).toString();
													if(patientStatus==id){ %>
														<option value="<%=id%>" selected> <%=desc%></option>
												  <%}else{%>
														<option value="<%=id%>" > <%=desc%></option>			 
												  <%}
											    }
											}
									    }       
									  catch(Exception ex){ex.printStackTrace();} %>
									  </select>
						
					&nbsp;</td>
						<%  }%>
					</tr>
					<tr> 
						<td align=right >Progress Of Stay:<span class="mandatory">*</span> </td>
						<%  if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td colspan="3" ><select name="progressOfStay1" id="progressOfStay1"   disabled="disabled" >
						<option value="" >Select</option>
						<%String progressOfStay1="";
							if(bean.getProgressOfStay()!=null){
								progressOfStay1=bean.getProgressOfStay();
							}
						%>
						<option value="Complicated" <%if(progressOfStay1.equalsIgnoreCase("Complicated")) {out.println("selected");}%>>Complicated</option>
						<option value="Uncomplicated"<%if(progressOfStay1.equalsIgnoreCase("Uncomplicated")){out.println("selected");}%>>Uncomplicated</option>
						</select>
						&nbsp;</td>
						<%}}
						else{
						%>
						<td colspan="3" ><select name="progressOfStay1" id="progressOfStay1" class="input_field_medium validate[required]">
						<option value="" >Select</option>
						<%String progressOfStay1="";
							if(bean.getProgressOfStay()!=null){
								progressOfStay1=bean.getProgressOfStay();
							}
						%>
						<option value="Complicated" <%if(progressOfStay1.equalsIgnoreCase("Complicated")) {out.println("selected");}%>>Complicated</option>
						<option value="Uncomplicated"<%if(progressOfStay1.equalsIgnoreCase("Uncomplicated")){out.println("selected");}%>>Uncomplicated</option>
						</select>
						&nbsp;</td>
						<%}%>
					</tr>
					<input type="hidden" id="captureFrom1" size="11" name="captureFrom1" value="Medical Death"/>
				</tbody>
			</table>
			<table class="data" id="tablestructure" width="100%">
				<THEAD>
					<tr>
						<TH align="left" colspan="2" >Procedure Performed</TH>
					</tr>
				</THEAD>
				<tbody>
				<tr>
				  	<td width="20%" align="right">Procedure Code</td>
							<%
								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){
						%> 
						<td align="left"><select multiple="multiple" disabled="disbaled"  size="6" id="proc2" name="proc2"  onchange="getProcedureDetails2();">
						  <option value=""></option>
						  <% try{  
								
							 Hashtable ht= util.getProcedureList();
							 
							 ArrayList listOfIds =(ArrayList)ht.get("Ids");
							 int id=0; String desc="";
							 for(int i=0;i<listOfIds.size();i++){
								id =Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); 
								if(listOfParamVecProdeth.contains(id)){ %>
									<option value="<%=id%>" selected> <%=desc%></option>
						<%		}else{%>
									<option value="<%=id%>" disabled> <%=desc%></option>
						  <%	}
						    } }catch(Exception ex){} %>
						</select>
						<input type="hidden" id="procedure2"   name="procedure2"/>
						</td>
						 <%}}
						 else{
						 %>
						 <td align="left"><select multiple="multiple" size="6" id="proc2" name="proc2"  onchange="getProcedureDetails2();">
						  <option value=""></option>
						  <% try{
								Hashtable ht= util.getProcedureList();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								int id=0; String desc="";
								for(int i=0;i<listOfIds.size();i++){
									id = Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString(); %>
									<option value="<%=id%>" > <%=desc%></option>
						  <%	} }catch(Exception ex){} %>
						</select>
						 [use Ctrl to select multiple Options]
						<input type="hidden" id="procedure2"   name="procedure2" value="" />
						</td>
						<%}%>
				</tr>
					<tr>
						<td align="right">Death Notes</td>
		 <%					if(request.getAttribute("buttonText")!=null){	
										if(request.getAttribute("buttonText").equals("update")){	%> 
								<td colspan="2" align="left">
				
								<textarea id="deathNotes" name="deathNotes" readOnly="readOnly" cols="30" rows="5" textarea style="overflow:auto">
								  <%=bean.getDeathNotes()%>
								</textarea>	  </td>
						<%} } else{	%>
							  <td colspan="2" align="left">
								<textarea id="deathNotes" name="deathNotes" cols="30" rows="5" textarea style="overflow:auto">
								</textarea>	 
							  </td>
						<%  }%>
					</tr>
					<tr>
						<TH class="tblFooters" align="right" height="27"  colSpan="5">
					   <%   if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){  %>
									<input type="submit" name="print" id="print" value="Print" onclick="set('printPrescription');">
						<%		}
							}else {  %>
								<input name="savedeath" type="submit" id="savedeath" value="Add Death Detail" onclick="checkDeathTime();set('savedeath');"/>
								<input type="reset" name="reset" id="reset" value="Reset" onclick="set('reset');fetchValidationReset();"/>
					  <% 	}  %>
					 
						 </TH>
					</tr>
				</tbody>
			</table>
		</div>
		</form>
		</div>
		</div>
	</body>