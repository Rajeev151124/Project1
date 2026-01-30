<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); 
   ArrayList list	=	new ArrayList();
   ArrayList salesList	=	new ArrayList();
   String storeDesc="";
   String patId="";
   String fromDate1 = "";
   String toDate1 = "";
   SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
   %>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
			
			.pointerEvents{
           pointer-events:none !important;
         }
		</style>
		<script>
		    function changeAttendingDoctor(){
			document.getElementById('consultingDoctor').value = "";	
		    }
            function changesurdoctor(){
			document.getElementById('surdoctor').value = "";	
		    }
            function changesurNondoctor(){
			document.getElementById('surNondoctor').value = "";	
		    }			
			$(document).ready(function(){
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					<%	if(request.getAttribute("status") != null) {
							String status 	=	(String) request.getAttribute("status");  %>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Medical Counselling', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
					<%	}	
					if(request.getAttribute("suRPdf") != null){
					String surid = request.getAttribute("suRPdf").toString(); %>
					printSurgical('<%=surid%>');
	            <%		}	
					if(request.getAttribute("medicalPrint") != null){
					String medid = request.getAttribute("medicalPrint").toString(); %>
					printMedical('<%=medid%>');
	            <%		}
					if(request.getAttribute("nonSurPdf") != null){
					String nonSurid = request.getAttribute("nonSurPdf").toString(); %>
					printNonSurgical('<%=nonSurid%>');
	            <%		}				%>
				doctOn();
				dmoOn();
				//addDiagnosisRows();
				//addDiagnosisRowssur();
				//addDiagnosisRowsNonsur();
			});
			
			var wind=""; 
			function printMedical(printMedicalId){
				wind = window.open("Prints/MedicalCounselling"+printMedicalId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			function printSurgical(printSurgicalId){
				wind = window.open("Prints/SurgicalCounselling"+printSurgicalId+".pdf","Report1","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			function printNonSurgical(printNonSurgicalId){
				wind = window.open("Prints/NonSurgicalCounselling"+printNonSurgicalId+".pdf","Report2","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;
			}
							
			function getPayerPriceForBed(str,name)	{
				var customergroup		=	str;
				fieldName	 			= 	name;		
				xmlHttp					=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url       	 	=   "ajaxAction.do?dispatch=getRateTypeWithPrice&customergroup="+customergroup;
					xmlHttp.onreadystatechange	=	stateChangedBed;
					xmlHttp.open("GET",url,false);
					xmlHttp.send(null);
				
				}
			}					
			function stateChangedBed() { 
				if (xmlHttp.readyState == 4) { 
					var combo			=	document.getElementById(fieldName);
					combo.options.length=	0;
					var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
					if(results.childNodes[0] != null ){
						var items		=	results.childNodes[0].nodeValue.split("~");
						var count		=	items.length;
						var i			=	0;
						var j			=	1;
						combo.options[0]= 	new Option('','');
						while(i<count) {
							var options	=	items[i];
							var m 		= 	new Option(items[i+1],items[i]);
							combo.options[j]=	m;
							if(stateValue != "" && stateValue == items[i+1]) {
								combo.options[j].selected 	= 	true;
							}
							i 			= 	i + 2;
							j 			= 	j + 1;
						}
					}
					//jQuery.unblockUI();	
				}
			}
			function getInsuranceCompaniesByPayerN(str,name)	{
				var payerId				=	str;
				fieldName	 			= 	name;		
				xmlHttp					=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url       	 	=   "ajaxAction.do?dispatch=getInsuranceCompaniesByPayer&payerId="+payerId;
					xmlHttp.onreadystatechange	=	stateChangedGenericN;
					xmlHttp.open("GET",url,false);
					xmlHttp.send(null);
					
				}
			}
	
		function stateChangedGenericN() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseText;		
				if(results != null && results !="") {
						var items			=	results.split("~");		
						var count			=	items.length;
						var i				=	0;
						var j				=	1;
						combo.options[0] 	= 	new Option('','');
						while(i < count) {
							var m 			= 	new Option(items[i+1],items[i]);
							combo.options[j]=	m;
							if(stateValue!="" && stateValue == items[i+1]){
								combo.options[j].selected 	= 	true;
							}
							i 				= 	i + 2;
							j 				= 	j + 1;
						}
					}
				jQuery.unblockUI();	
			}
		}
		function GetICDValueFromChild(id,purpose,code,desc) {
									if(purpose=="famHis"){
										document.getElementById("familyHistoryID").value=id;
										document.getElementById("familyHistory").value=code;
									} if(purpose  =="proDiag"){
										/*document.getElementById("pDiagnosisID").value=id;
										document.getElementById("provisionalDiagnosis").value=code;
										document.getElementById("provdesc").value=desc;*/
										addRowToProvisionalTable(id,code+":"+desc,"");
									} if(purpose  =="finDiag"){
										/*document.getElementById("fDiagnosisID").value=id;
										document.getElementById("finalDiagnosis").value=code;
										document.getElementById("finaldesc").value=desc;*/
										addRowToFinalTable(id,code+":"+desc,"");
									} if(purpose  =="drugs"){
										document.getElementById("drugsID").value=id;
										document.getElementById("drugs").value=id;
									}
								}
		function checkQuote() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
		
		function checkQuote(event) {
    if (event.keyCode == 13) { // Enter key
      event.preventDefault(); // Prevents form submission
      return false; // Stops the action
    }
  }
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Financial Counselling Screen</h3>
				</div> 
				<form name="saveForm" id="saveForm"  method="post" action="financialCounsellingAction.do" onkeydown="checkQuote(event)">
					<div class="webfx-main-body">
						<!-- begin tab pane -->
						<div class="tab-pane" id="article-tab">
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF Medical  -->
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Medical Counselling</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									function resetServiceValues(){
										document.getElementById("patientId").value='';
										document.getElementById("patientId").readOnly=false;
										document.getElementById("patientName").value='';
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#patientId" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchPatient",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #patientId ").val( ui.item.id );
												document.getElementById("patientId").readOnly=true;
												$("#patientName").val( ui.item.name );
												document.getElementById("patientName").readOnly=true;
												$("#interCat").val( ui.item.interPatientCategory );
													document.getElementById("interCat").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("patientId").value='';
													document.getElementById("patientName").value='';
													document.getElementById("interCat").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
										
									});
									
									function icuOn(){
										var icud=document.getElementById("icuDays").value;
										var icucost= document.getElementById("icuCharge").value;
											if(icud!="" && icucost!=""){
												var icuest= parseFloat(icud)*parseFloat(icucost);
												document.getElementById("icuEstimate").value=icuest;
											}
										totalAmt();
									}
									function invesOn(){
										var invesd=document.getElementById("investDays").value;
										var invescost= document.getElementById("investCharge").value;
											if(invesd!="" && invescost!=""){
												var invesest= parseFloat(invesd)*parseFloat(invescost);
												document.getElementById("investEstimate").value=invesest;
											}
											totalAmt();
									}
									function doctOn(){
										var docFeed=document.getElementById("docFeeDays").value;
										var docFeecost= document.getElementById("docFeeCharge").value;
										if(docFeed!="" && docFeecost!=""){
												var docFeeest= parseFloat(docFeed)*parseFloat(docFeecost);
												document.getElementById("docFeeEstimate").value=docFeeest;
											}
											totalAmt();
									}
									function dmoOn(){
										var dmoFeed=document.getElementById("dmoFeeDays").value;
										var dmoFeecost= document.getElementById("dmoFeeCharge").value;
										if(dmoFeed!="" && dmoFeecost!=""){
												var dmoFeeest= parseFloat(dmoFeed)*parseFloat(dmoFeecost);
												document.getElementById("dmoFeeEstimate").value=dmoFeeest;
											}
											totalAmt();
									}
									function totalAmt(){
											var estimateDys=document.getElementById("estimateDays").value;
											var room=document.getElementById("roomRent").value;
											var icuTot= document.getElementById("icuEstimate").value;
											var invesTot= document.getElementById("investEstimate").value;
											var docFeeTot= document.getElementById("docFeeEstimate").value;
											var doctorFee= document.getElementById("doctorFee").value;
											var icdLength=document.getElementById('diagTblLength').value;
											var dmoTot =document.getElementById("dmoFeeEstimate").value;
											var addAdmTot =document.getElementById("addAdmFee").value;
											
											var tot= 0.00;
											if(room!=""){
												
												 tot= parseFloat(tot)+(parseFloat(room)*parseFloat(estimateDys));
												
											}
											
											if(document.getElementById('estimate').checked){
												if(dmoTot!=""){
													 tot= parseFloat(tot)+(parseFloat(dmoTot));
												}	
												if(docFeeTot!=""){
												 tot= parseFloat(tot)+(parseFloat(docFeeTot));
												}
												if(icuTot!=""){
												 tot= parseFloat(tot)+(parseFloat(icuTot));
												}
												if(invesTot!=""){
												 tot= parseFloat(tot)+(parseFloat(invesTot));
												}
											}else{
												if(doctorFee!=""){
												tot= parseFloat(tot)+(parseFloat(doctorFee));
											}
											}
											if(addAdmTot!=""){
												 tot= parseFloat(tot)+(parseFloat(addAdmTot));
											}
											document.getElementById("estimateAmount").value=tot;
									}
									$(function() {
										$('#admDate').datepicker({ 
											//minDate: new Date,
											dateFormat: 'dd/mm/yy',
									   });
									$('#counselDate').datepicker({ 
									    dateFormat: 'dd/mm/yy',
                                        maxDate: 0 
                                    });
									  
								   });
									function displayChargeRow(){
										if(document.getElementById('actuals').checked) {
											document.getElementById("chargeRow").style.display = 'none';
											document.getElementById("investigationRow").style.display = 'none';
											document.getElementById("doctorFeeRow").style.display = 'none';
											document.getElementById("icuRow").style.display = 'none';
											document.getElementById("doctfee").style.display = 'table-row';
											document.getElementById("invest").style.display = 'table-row';
											document.getElementById("icuAc").style.display = 'table-row';
											document.getElementById("dmoFeeRow").style.display = 'none';
											totalAmt();
										}else {
											document.getElementById("chargeRow").style.display = 'table-row';
											document.getElementById("investigationRow").style.display = 'table-row';
											document.getElementById("doctorFeeRow").style.display = 'table-row';
											document.getElementById("icuRow").style.display = 'table-row';
											document.getElementById("doctfee").style.display = 'none';
											document.getElementById("invest").style.display = 'none';
											document.getElementById("icuAc").style.display = 'none';
											document.getElementById("dmoFeeRow").style.display = 'table-row';
											totalAmt();
											}

									}
					
									function getPrice(){
										var hour 		= 	document.getElementById("roomOpted");
										var estHr		= 	hour.options[hour.selectedIndex].text;
										var ss=estHr.split("---");
										document.getElementById("roomRent").value= ss[1];
										totalAmt();
									}
									function setTarrif(){
										var rateGrp=document.getElementById('rateType').value;
										var payer=document.getElementById('category').value;
										if(rateGrp.startsWith("X0")){
											rateGrp="Z004";
										}
										if(rateGrp!='Z004'){
											document.getElementById('subCategory').disabled=true;
											getPayerPriceForBed(0110000006,'roomOpted');
										}else{
											document.getElementById('subCategory').disabled=false;
											getInsuranceCompaniesByPayerN(document.getElementById('category').value,'subCategory');
										}
									}
									function MM_openBrWindow(theURL,purpose,winName,features) { //v2.0
										targetWin = window.open(theURL,purpose,winName,features);
										targetWin.focus();
									}
									function addDiagnosisRows(val) {
										document.getElementById('diagRow').style.display = "table-row";
										var tbl 		= 	document.getElementById('diagTbl');
										var lastRow 	= 	document.getElementById('diagTblLength').value;
										var iteration	= 	parseInt(lastRow)+1;
										var row 		= 	tbl.insertRow(iteration);
										
														
										var cell1 		= 	row.insertCell(0);
										var el0 		= 	document.createElement('input');
										el0.type		= 	'text';
										el0.name 		= 	'descrip' + iteration;
										el0.id 			= 	'descrip' + iteration;
										el0.readOnly    =   true;
										el0.setAttribute('class','input_field_exdropdown validate[required]');
										var el0h 		= 	document.createElement('input');
										el0h.type		= 	'hidden';
										el0h.name 		= 	'descId' + iteration;
										el0h.id 		= 	'descId' + iteration;
										cell1.appendChild(el0h);
										cell1.appendChild(el0);
										
										var cell2 		= 	row.insertCell(1);
										var el2 		= 	document.createElement('input');
										el2.type		= 	'button';
										el2.name 		= 	'icd' + iteration;
										el2.id 			= 	'icd' + iteration;
										el2.value		= 	'Search ICD';    
										el2.onclick= function (){MM_openBrWindow('ICDSearchSFSS.jsp?lno='+el5.value+'&purpose=diagnosis&identityParam=tab1','123','width=800,height=700')};
										el2.setAttribute('class','input_field_medium validate[optional]');
										cell2.appendChild(el2);
									
										var cell4 = row.insertCell(2);
										var el4 = document.createElement('img');
										el4.name = 'del'+ iteration;
										el4.id =  iteration;
										el4.src="images/delete.png";				
										el4.onclick = function(event){deletediagRow(event.target.id)};
										cell4.appendChild(el4);
										
                                        var cell5 = row.insertCell(3);//Added by Srikar for delete related issue
										var el5 		= 	document.createElement('input') ;
					                    el5.type		=	'hidden';
										el5.id			=	'ite'+iteration;
					                    el5.name		=	'ite'+iteration;
										el5.value		=	iteration;
										//alert("-----473----"+el5.value);
					                    cell5.appendChild(el5);
										
										document.saveForm.diagTblLength.value	=	iteration;
										$("#saveForm").validationEngine();
									}
			
									function deletediagRow(event) {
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
														//document.getElementById('diagRow').style.display = 'none';
														var tbl 		= 	document.getElementById('diagTbl');
														var length  	= 	tbl.rows.length;
															document.getElementById("diagTbl").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('descrip'+i).id				=	'descrip' + j;
																	document.getElementById('descrip'+j).name			=	'descrip' + j;
																	document.getElementById('descId'+i).id			=	'descId' + j;
																	document.getElementById('descId'+j).name		=	'descId' + j;											
																	document.getElementById('icd'+i).id				=	'icd' + j;
																	document.getElementById('icd'+j).name			=	'icd' + j;
																	document.getElementById('ite'+i).id			    =	'ite' + j;
																	document.getElementById('ite'+j).name			=	'ite' + j;
																	document.getElementById('ite'+j).value			=	j;
																	document.getElementById(i).id						=	j;
																	document.getElementById(j).name						=	'del' + j;
																	document.getElementById(j).onclick					=	function(event){deletediagRow(event.target.id)};
																
																}(i));
															}
															document.getElementById('diagTblLength').value				=	length-2;
															//Added by srikar for after deleting the all services then header should not display
														if(document.getElementById('diagTbl').rows.length <= 1) { // 1 is the header row
                                                            document.getElementById('diagRow').style.display = 'none'; //End here
                                                         }
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('diagTblLength').value != 0){
														document.getElementById(index).onclick			=	function(event){deletediagRow(event.target.id)};
													}
												}
											});
									}
									   
									
									function GetICDValueFromChild1(id,iteration,ite,purpose,code,desc) {
									
										if(iteration  =="diagnosis"){												
											if(ite>0){												
												//document.getElementById('descrip'+ite).value=code;
												document.getElementById('descrip'+ite).value=purpose;												
												document.getElementById('descrip'+ite).focus();
												document.getElementById('descId'+ite).value=id;
											}else{												
												//document.getElementById('descrip'+ite).value=code;
												document.getElementById('descrip'+ite).value=purpose;												
												document.getElementById('descrip'+ite).focus();
												document.getElementById('descId'+ite).value=id;
											}
										}
									}
									function getTarrif(){
											var payer=document.getElementById('category').value;
											var insuranceId=document.getElementById('subCategory').value;
											var jqxhr = $.post("ajaxAction.do?dispatch=getTarrifByPayerAndInsurance&payerId="+payer+"&insuranceId="+insuranceId, {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																if(responseText!=""){
																	document.getElementById('payerTarrif').value=responseText;
																	var tarif=document.getElementById('payerTarrif').value;
																	getPayerPriceForBed(tarif,'roomOpted');
																}else{
																	jQuery.blockUI({ 
																		theme:     true, 
																		title:    'Encounter', 
																		message:  'No Tarrif assigned for payer and insurance', 
																		timeout:   3000 
																	});
																	document.getElementById('subCategory').value='';
																}
																
															}) 
									}
			function addRemoveMed(){
				var payerGrp = document.getElementById('rateType').value;
				if(payerGrp=="Z010"){
					$('.md span').remove();
					$('#title').toggleClass("validate[required]");
					$('#roomEligble').removeClass("validate[required]");
					$('#sumInsured').removeClass("validate[required]");
				}else{
					$('.md span').remove();
					$('.md').append("<span class='mandatory'>*</span>");					
					$('#sumInsured').addClass("validate[required]");
					$('#roomEligble').addClass("validate[required]");
				}
					
			}
				function getDoctorServicePriceMed(empId) {
									var str				=	document.getElementById('consultingDoctor').value;
									var payer			=	document.getElementById('category').value;
									var episodeRateType	=	document.getElementById('roomOpted').value;
									var ss= episodeRateType.split("---");
									var payerGrp		=	document.getElementById('rateType').value;
									var patientId		=	document.getElementById("patientId").value;
									var deptDocId		=	document.getElementById("deptId").value;
									var interPatCat		=	document.getElementById('interCat').value;
									var payerTarrif = document.getElementById('payerTarrif').value;
									var subCategory = document.getElementById('subCategory').value;
									if(patientId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Enter PatientId', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									 
									 if(payerGrp == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									if(payer == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer Category', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									/*if(subCategory == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									if(payerTarrif == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}*/
									if(episodeRateType == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Room Opted', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									if(deptDocId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Department', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
									if(payerGrp!="" && payer!="" && payerTarrif!="" && str!="" &&  patientId!="" && deptDocId!="" && interPatCat!="" && episodeRateType!="" ){
										
										getDoctorServicePriceFromPayerMed(payerGrp,payer,payerTarrif,str,ss[1],patientId,deptDocId,interPatCat);//sudha
									}else{
										
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select above all mandatory feilds', 
											timeout:   2000 
										});
										document.getElementById('consultingDoctor').value="";
										return false;
									}
								}
		
		
	function getDoctorServicePriceFromPayerMed(payerGrp,payer,str,doctorId,epRateType,patientId,docDeptId,interPatCat)	{
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayer&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat;    
			xmlHttp.onreadystatechange	=	matChangedDoctorMed;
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
	
	function matChangedDoctorMed() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						console.log("-----"+serviceGroup[7]);
						document.getElementById('doctorFee').value		=	serviceGroup[7];
						document.getElementById('docFeeCharge').value		=	serviceGroup[7];
					i++;
				}
				jQuery.unblockUI();	
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			//jQuery.unblockUI();
		}
		totalAmt();
	}
			
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%" border="0">
												<tr >
													<td  width="25%" align="right">Patient ID<span class="mandatory">*</span> </td>
													<td  width="25%" >
													<input type="text" id="patientId" name="patientId" style="text-transform:capitalize;"  class="input_field_medium validate[required,minSize[3],maxSize[40]]" maxlength="40" /> 
													<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
													<td width="25%" align=right>Payer<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="rateType"  name="rateType" class="input_field_mdropdown validate[required]" onChange="getPayerPlan(this.value,'category');addRemoveMed();" >
															<option  value="">Select</option>
															<% 	try {
																		Hashtable ht			=	 util.getMsCustomerAccGroupList();
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
												</tr>
												<tr > 
													<td  width="25%" align=right>Patient Name  <span class="mandatory">*</span> </td>
													<td  width="25%"> <input type="text" id="patientName" name="patientName" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[120]]" maxlength="120"/> 
													<input type="hidden" id="interCat" name="interCat" /></td>
													<td width="25%" align=right>Payer Category<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="category"  name="category" class="input_field_mdropdown validate[required]"  onChange="setTarrif(this.value,'subCategory');">
															<option  value="">Select</option>
															<% 			try {
																		Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
												</tr>
												<tr >
													<td width="25%" align="right" >Date of Admission <span class="mandatory">*</span></td>
													<td width="25%" ><input type="text" id="admDate" name="admDate" class="input_field_medium validate[required] text-input datepicker" type="text" />        </td>
													<td  width="25%" align=right>Payer Sub Category<span class="mandatory">*</span>   </td>
													<td width="25%" >
														<select id="subCategory"  name="subCategory" class="input_field_mdropdown validate[optional]" onChange="getTarrif();">
															<option  value="">Select</option>
															<% 			try {
																		Hashtable ht			=	 util.getPayerInsuranceCompanyList();
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>	
														<input type="hidden" maxlength="10" name="payerTarrif" id="payerTarrif" class="input_field_small"  value="0110000006"/>																																																											
													</td>
												</tr>
												<tr>
													<td width="25%" class="md" align="right">Room Eligibility<span class="mandatory">*</span></td>
													<td width="25%" ><select id="roomEligble" name="roomEligble" class="input_field_mdropdown validate[optional]">
														<option value="">Select</option>
													<% 			try {	    
																	Hashtable ht		=	util.getRateTypeList();			
																	ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																	Integer id			=	0; 
																	String desc			=	"";
																	if(listOfIds!=null){
																		for(int i=0;i<listOfIds.size();i++) {
																			id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																			desc 			= 	ht.get(id).toString();%>
																				<option value="<%=id%>" > <%=desc%></option>
														<% 								
																		}
																	}
																} catch (Exception e) {
																	e.printStackTrace();
																	} 	%>
																</select>									
													</td>
													<td  width="25%" colspan="1"class="md"  align="right">Total Sum Insured <span class="mandatory">*</span></td>
													<td  width="25%" colspan="1"> <input type="text" id="sumInsured" name="sumInsured" style="text-transform:capitalize;" onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td width="25%" align="right">Room Opted<span class="mandatory">*</span></td>
													<td width="25%" ><select id="roomOpted" name="roomOpted" class="input_field_mdropdown validate[required]" onChange="getPrice(); changeAttendingDoctor();">
														<option value="">Select</option>
															</select>									
													</td>
													<td width="25%" align="right" >Room Upgradation</td>
													<td width="25%" ><select id="roomUpgrade" name="roomUpgrade" class="input_field_mdropdown validate[optional]">
														<option value="">Select</option>
															<% 			try {	    
																			Hashtable ht		=	util.getRateTypeList();			
																			ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																			Integer id			=	0; 
																			String desc			=	"";
																			if(listOfIds!=null){
																				for(int i=0;i<listOfIds.size();i++) {
																					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																					desc 			= 	ht.get(id).toString();%>
																					
																						<option value="<%=id%>" > <%=desc%></option>
																<% 								
																				}
																			}
																		} catch (Exception e) {
																			e.printStackTrace();
																			} 	%>
																</select>
													</td>
													
												</tr>	
												<tr >
													<td width="25%" align="right">Department<span class="mandatory">*</span></td>
													<td width="25%" >
														<select id="deptId" name="deptId" class="input_field_medium validate[required]" onchange="getDoctorListForDept(this.value,'consultingDoctor')"> 
															<option value="">Select</option>
										<% 					try {
																Hashtable ht		= 	util.getDepartmentListByCondition();
																ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																int id				=	0; 
																String desc			=	"";
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
										<%							}
																}
															} catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
														</select>
													</td>
														
													<td width="25%" align="right">Counselled On</td>
													<% 	Date d= new Date();
														SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
														String currDate=sdf1.format(d);	%>
													<td width="25%" ><input type="text" id="counselDate" name="counselDate"  value="<%=currDate%>" class="input_field_medium validate[custom[custdate]] text-input datepicker" max="<%= currDate %>"  /></td>
													
												</tr>
												<tr >
													<td width="25%" align="right">Admiting Doctor <span class="mandatory">*</span></td>
													<td width="25%" >
													<select id="consultingDoctor" name="consultingDoctor" class="input_field_medium validate[required]"onchange="getDoctorServicePriceMed(this.value)">
														<option value="">Select</option>
												<%		try {
															Hashtable ht		= 	util.getEmployeeList();
															ArrayList listOfIds =	(ArrayList)ht.get("Ids");
															int id				=	0; 
															String desc			=	"";
															if(listOfIds != null) {
																for(int i=0;i<listOfIds.size();i++) {
																	id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc 		= 	ht.get(id).toString();	%>
																	<option value="<%=id%>"> <%=desc%></option>					 
									<%							}
															}
														} catch(Exception ex) {
															ex.printStackTrace();
														} 	%>
													</select>
													</td>
													
													<td width="25%" align="right" >Counselled By</td>
													<%	 String username			=	"";	
														 String name				=	"";
														 String designation		=	"";
														 HttpSession userses		=	request.getSession(false);
														 UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
														 if(user != null) {
															 username 			=	user.getUserName();
												  
													   }%>
													   <td  width="25%"> <input type="text" id="counselBy" name="counselBy" value="<%=username%>" readOnly  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]" onkeypress="return checkQuote();"  maxlength="40" /> </td>
													
												</tr>
												<tr >
													<td width="25%" align="right">Room Rent</td>
													<td  width="25%"> <input type="text" id="roomRent" name="roomRent" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],maxSize[8]]"  onkeypress="return checkQuote();" maxlength="40" onblur="totalAmt();" readOnly /> </td>
													
													<td width="25%" align="right">Estimated Days to stay</td>
													<td width="25%" ><input type="text" id="estimateDays" name="estimateDays" onblur="totalAmt();" class="input_field_medium validate[required,custom[integer],maxSize[3]]" onkeypress="return checkQuote();" value="1" />     </td>
															
												</tr>
												<tr>
													<td width="25%" align="right">Doctor Fee</td>
													<td width="25%" ><input type="text" id="doctorFee" name="doctorFee" onblur="totalAmt();"  class="input_field_medium validate[required,custom[amount]]" onkeypress="return checkQuote();" readOnly />     </td>
													<td width="25%" align="right">Deposit Requested</td>
													<td width="25%" ><input type="text" id="DepositReq" name="DepositReq" class="input_field_medium validate[optional,custom[integer],maxSize[15]]" onkeypress="return checkQuote();" />     </td>
													
												</tr>
												<tr>
													<td width="25%" align="right">Addl.Adm.Cost</td>
													<td width="25%" ><input type="text" id="addAdmFee" name="addAdmFee" onblur="totalAmt();"  class="input_field_medium validate[optional,custom[amount]]" onkeypress="return checkQuote();" maxlength="10" />     </td>
													<td></td>
													<td></td>
												</tr>
												<tr> 
													<td  width="25%" colspan="1" align="right">Diagnosis</td>
													<td  width="25%" colspan="3"> <input width="25%" type="button" id="addDiag" name="addDiag" value="Add" onclick="addDiagnosisRows()"/></td>
													
												</tr>
												<tr width="100%"id="diagRow" style="display:none" >
													<td colspan="4">
														<table width="100%" id="diagTbl" border="0">
															<tr class="hder">
																<td width="25%" colspan="1" align="center">Description</td>	
																<td align="left" colspan="1" width="25%">Search</td>
																<td align="left" colspan="1" width="25%">Delete</td>
															</tr>
														</table>
														<input type="hidden" id="diagTblLength" name="diagTblLength" value="0"/>								
													</td>
												</tr>
												<tr align="left">
													<td colspan="4" align="left"><fieldset class="step"><legend>Patient Charges </legend></fieldset></td>
												</tr>	
												<tr>
													<td width="25%" colspan="2" align="right">Drugs & Consumables</td>
													<td width="25%" colspan="2" ><input type="text" id="consumCharge" name="consumCharge" onkeypress="return checkQuote();" value="Actuals" readOnly /></td>
												</tr>
												<tr>
													<td width="25%" colspan="2" align="right">Bed side Procedures</td>
													<td width="25%" colspan="2"><input type="text" id="bedProc" name="bedProc" value="Actuals" onkeypress="return checkQuote();" readOnly /></td>
												</tr>
												<tr>
													<td width="25%" colspan="2" align="right">Blood & Blood produts</td>
													<td width="25%" colspan="2" ><input type="text" id="bloodProduct" name="bloodProduct" onkeypress="return checkQuote();" value="Actuals" readOnly /></td>
												</tr>
												<tr>
													<td width="25%" colspan="2"align=right>Charge</td>
													<td width="25%" colspan="2">
														<input type="radio" name="charge" value="actuals" id="actuals" checked onclick="displayChargeRow(this.value)">Actuals
														<input type="radio" name="charge" value="estimate" id="estimate"  onclick="displayChargeRow(this.value)">Estimation
													</td>
												</tr>
												<tr id="icuAc">
													<td width="25%" colspan="2" align="right">ICU & Other charges(if Applicable)</td>
													<td width="25%" colspan="2" ><input type="text" id="icuActuals" name="icuActuals" onkeypress="return checkQuote();" value="Actuals" readOnly /></td>
												</tr>
												<tr id="invest">
													<td width="25%" colspan="2"  align="right">Investigations</td>
													<td width="25%" colspan="2"><input type="text" id="investigationsActuals" name="investigationsActuals" onkeypress="return checkQuote();" value="Actuals"  readOnly /></td>
												</tr>
												<tr id="doctfee">
													<td width="25%" colspan="2" align="right">Doctor fees(Daily Doctor Visit + Visiting Consultant)<span class="mandatory">*</span></td>
													<td width="25%" colspan="2"><input type="text" id="doctorActuals" name="doctorActuals" onkeypress="return checkQuote();" value="Actuals" readOnly /></td>
												</tr>
												<tr width="100%" id="chargeRow" colspan="1" class="hder" style="display:none;">
														<td width="25%" colspan="1" align="right"></td>
														<td align="left" colspan="1" width="25%">Days/No</td>
														<td align="left" colspan="1" width="25%">Cost</td>
														<td align="left" colspan="1" width="25%">Estimated Charges</td>
												</tr>
												<tr id="icuRow" width="100%" style="display:none;" >
													<td  width="25%" align="right">ICU & Other charges(if Applicable)<span class="mandatory">*</span></td>
													<td width="25%" align="left"><input type="text" id="icuDays" name="icuDays" value="1"  onblur="icuOn();" class="input_field_medium validate[required,custom[integer],maxSize[3]]" /></td>
													<td width="25%" align="left"><input type="text" id="icuCharge" name="icuCharge"  onblur="icuOn();" class="input_field_medium validate[required,custom[amount]]"/></td>
													<td width="25%" align="left"><input type="text" id="icuEstimate" name="icuEstimate" onblur="totalAmt();" class="input_field_medium validate[required,custom[amount]]" readOnly /></td>
												</tr>
												<tr id="investigationRow" style="display:none;" >
													<td width="25%"  align="right">Investigations<span class="mandatory">*</span></td>
													<td width="25%" align="left" ><input type="text" id="investDays" name="investDays" value="1"  onblur="invesOn();" class="input_field_medium validate[required,custom[integer],maxSize[3]]" /></td>
													<td width="25%" align="left"><input type="text" id="investCharge" name="investCharge" onblur="invesOn();" class="input_field_medium validate[required,custom[amount]]" /></td>
													<td width="25%" align="left"><input type="text" id="investEstimate" name="investEstimate" onblur="totalAmt();" class="input_field_medium validate[required,custom[amount]]" readOnly /></td>
													
												</tr>
												<tr id="doctorFeeRow" style="display:none;">
													<td   width="25%" align="right">Doctor fees(Daily Doctor Visit)<span class="mandatory">*</span></td>
													<td width="25%"align="left" ><input type="text" id="docFeeDays" name="docFeeDays" value="1"  onblur="doctOn();" class="input_field_medium validate[required,custom[integer],maxSize[3]]" /></td>
													<td width="25%" align="left"><input type="text" id="docFeeCharge" name="docFeeCharge" onblur="doctOn();" class="input_field_medium validate[required,custom[amount]]" /></td>
													<td width="25%" align="left" ><input type="text" id="docFeeEstimate" name="docFeeEstimate" onblur="totalAmt();" class="input_field_medium validate[required,custom[amount]]" readOnly  /></td>
													
												</tr>
												<tr id="dmoFeeRow" style="display:none;">
													<td  width="25%" align="right">DMO Charges<span class="mandatory">*</span></td>
													<td width="25%"align="left" ><input type="text" id="dmoFeeDays" name="dmoFeeDays" value="1"  onblur="dmoOn();" class="input_field_medium validate[required,custom[integer],maxSize[3]]" /></td>
													<td width="25%" align="left"><input type="text" id="dmoFeeCharge" name="dmoFeeCharge" value="500" onblur="dmoOn();" class="input_field_medium validate[required,custom[amount]]" /></td>
													<td width="25%" align="left" ><input type="text" id="dmoFeeEstimate" name="dmoFeeEstimate" onblur="totalAmt();" class="input_field_medium validate[required,custom[amount]]"  readOnly /></td>
													
												</tr>
												<tr>
													<td  colspan="2" width="25%" align=right>Estimated Amount <span class="mandatory">*</span>  </td>
													<td  width="25%"> <input type="text" id="estimateAmount" name="estimateAmount"  onblur="totalAmt();" class="input_field_medium validate[required,custom[amount],minSize[3],maxSize[10]]" style="text-transform:capitalize;" onkeypress="return checkQuote();" readOnly /> </td>
												</tr>
												<TR>
													<td colspan="4" width="100%"  align="right" >
														<table >
															<tr width="100%"  align="right">
																<td  align="right">
																	<input type="submit" id="medsave" class="addPointerEvents" name="medsave" value="Save" onclick="set('saveMedicalCounsel'); " />
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
								
							</div>
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Surgical Package Counselling</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<script>
								
									$(function() {
										$('#suradmDate').datepicker({ 
											//minDate: new Date,
											dateFormat: 'dd/mm/yy',
									   });
									   $('#surcounselDate').datepicker({ 
											//minDate: new Date,
											dateFormat: 'dd/mm/yy',
									   });
									  
								   });
								   $(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#surpatientId" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchPatient",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #surpatientId ").val( ui.item.id );
												document.getElementById("surpatientId").readOnly=true;
												$("#surpatientName").val( ui.item.name );
												document.getElementById("surpatientName").readOnly=true;
												$("#interPatientCategory").val( ui.item.interPatientCategory );
												document.getElementById("interPatientCategory").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("surpatientId").value='';
													document.getElementById("surpatientName").value='';
													document.getElementById("interPatientCategory").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
										
									});
									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#surProc" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchOTProcedures",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
											},
											select: function( event, ui ) {
												$( "#surProc" ).val( ui.item.matName);
												$( "#surProcId" ).val( ui.item.matId);
												document.getElementById("surProc").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("surProc").value='';
													document.getElementById("surProcId").value='';
													return false;
												}else{
													document.getElementById("surProc").readOnly=true;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.matName +"</a>" )
											.appendTo( ul );
											
										};	
									});
									
									function totalSurAmt(){
										var surestimate=document.getElementById("surestimateDays").value;
										var surroom=document.getElementById("surroomRent").value;
										var fee= document.getElementById("consultationfee").value;
										var suradmCharge=document.getElementById("suraddAdmFee").value;
										var icdLengthSur=document.getElementById('diagTblLengthsur').value;
										var procLengthSur=document.getElementById('serviceTblLength').value;
										var tot= 0.00;
									
										if(procLengthSur!="" ){
											var tot= 0.00;
												for(var i=1;i<=procLengthSur;i++) {
													var costprocSur= document.getElementById("costproc"+i).value;
													if(costprocSur!=""){
														tot= parseFloat(tot)+parseFloat(costprocSur);
													}
												}
												
										}
										if(surroom!=""){
											 tot= parseFloat(tot)+(parseFloat(surroom)*parseFloat(surestimate));
										}
										
										if(fee!=""){
											 tot= parseFloat(tot)+(parseFloat(fee));
										}
										if(suradmCharge!=""){
											 tot= parseFloat(tot)+(parseFloat(suradmCharge));
										}
										
										document.getElementById("totalSurAmount").value=tot;
									}
									function setTarrifForSur(){
										var surrateGrp=document.getElementById('surrateType').value;
										var surpayer=document.getElementById('surcategory').value;
										if(surrateGrp.startsWith("X0")){
											surrateGrp="Z004";
										}
										if(surrateGrp!='Z004'){
											document.getElementById('sursubCategory').disabled=true;
											getPayerPriceForBed(0110000006,'surroomOpted');
										}else{
											document.getElementById('sursubCategory').disabled=false;
											getInsuranceCompaniesByPayerN(document.getElementById('surcategory').value,'sursubCategory');
										}
									}
									function getPriceSur(){
										var hour 		= 	document.getElementById("surroomOpted");
										var estHr		= 	hour.options[hour.selectedIndex].text;
										var ss=estHr.split("---");
										document.getElementById("surroomRent").value= ss[1];
										 totalSurAmt(); 
										
									}
									function MM_openBrWindow(theURL,purpose,winName,features) { //v2.0
										targetWin = window.open(theURL,purpose,winName,features);
										targetWin.focus();
									}
									function addDiagnosisRowssur(val) {
										document.getElementById('diagRowsur').style.display = "table-row";
                                        var tbl = document.getElementById('diagTblsur');
                                        var lastRow = document.getElementById('diagTblLengthsur').value;
                                   // alert("===1222====" + lastRow);
                                        var iteration = parseInt(lastRow)+1;
                                   // alert("---1224------" + iteration);
                                        var row = tbl.insertRow(iteration);
	
										var cell1 		= 	row.insertCell(0);
										var el0 		= 	document.createElement('input');
										el0.type		= 	'text';
										el0.name 		= 	'descripsur' + iteration;
										el0.id 			= 	'descripsur' + iteration;
										el0.readOnly    =   true;
										el0.setAttribute('class','input_field_exdropdown validate[required]');
										var el0h 		= 	document.createElement('input');
										el0h.type		= 	'hidden';
										el0h.name 		= 	'descIdsur' + iteration;
										el0h.id 		= 	'descIdsur' + iteration;
										cell1.appendChild(el0h);
										cell1.appendChild(el0);
										
										var cell2 		= 	row.insertCell(1);
										var el2 		= 	document.createElement('input');
										el2.type		= 	'button';
										el2.name 		= 	'icdsur' + iteration;
										el2.id 			= 	'icdsur' + iteration;
										el2.value		= 	'Search ICD';  
										el2.onclick= function (){MM_openBrWindow('ICDSearchSFSS.jsp?lno='+el5.value	+'&purpose=diagnosis&identityParam=tab2','123','width=800,height=700')};
										el2.setAttribute('class','input_field_medium validate[optional]');
										cell2.appendChild(el2);
									
										
										var cell4 = row.insertCell(2);
										var el4 = document.createElement('img');
										el4.name = 'del'+ iteration;
										el4.id =  iteration;
										el4.src="images/delete.png";				
										//el4.onclick = function(event){deletediagRowsur(event.target.id)};
										el4.onclick = function(event){deletediagRowsur(event.target.id)};
										cell4.appendChild(el4);
										
										var cell5 = row.insertCell(3); //Added by Srikar for delete related issue
										var el5 		= 	document.createElement('input') ;
					                    el5.type		=	'hidden';
										el5.id			=	'itesur'+iteration;
					                    el5.name		=	'itesur'+iteration;
										el5.value		=	iteration;
										//alert("-----1264----"+el5.value);
					                    cell5.appendChild(el5);
										
										document.saveForm.diagTblLengthsur.value	=	iteration;
										$("#saveForm").validationEngine();
									}
			
			                        function deletediagRowsur(event) {
										//alert("--------"+event);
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
														//document.getElementById('diagRowsur').style.display = 'none';
														var tbl 		= 	document.getElementById('diagTblsur');
														var length  	= 	tbl.rows.length;
														document.getElementById("diagTblsur").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
																    document.getElementById('descripsur'+i).id			=	'descripsur' + j;
																	document.getElementById('descripsur'+j).name		=	'descripsur' + j;
																	document.getElementById('descIdsur'+i).id			=	'descIdsur' + j;
																	document.getElementById('descIdsur'+j).name		    =	'descIdsur' + j;											
																	document.getElementById('icdsur'+i).id				=	'icdsur' + j;
																	document.getElementById('icdsur'+j).name			=	'icdsur' + j;
																	document.getElementById('itesur'+i).id			    =	'itesur' + j;
																	document.getElementById('itesur'+j).name			=	'itesur' + j;
																	document.getElementById('itesur'+j).value			=	j;
																	document.getElementById(i).id						=	j;
																	document.getElementById(j).name						=	'del' + j;
																	document.getElementById(j).onclick					=	function(event){deletediagRowsur(event.target.id)};
																
																}(i));
															}
															document.getElementById('diagTblLengthsur').value				=	length-2;
															//Added by srikar for after deleting the all services then header should not display
														if(document.getElementById('diagTblsur').rows.length <= 1) { // 1 is the header row
                                                            document.getElementById('diagRowsur').style.display = 'none'; //End here
                                                         }
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('diagTblLengthsur').value != 0){
														document.getElementById(index).onclick			=	function(event){deletediagRowsur(event.target.id)};
													}
												}
											});
									}
									function GetICDValueFromChild2(id,iteration,ite,purpose,code,desc) {
								        console.log("1308=========="+ite);
										if(iteration  =="diagnosis"){												
											if(ite>0){												
												//document.getElementById('descripsur'+ite).value=code;
												document.getElementById('descripsur'+ite).value=purpose;
												document.getElementById('descripsur'+ite).focus();
												document.getElementById('descIdsur'+ite).value=id;
											}else{												
												//document.getElementById('descripsur'+ite).value=code;
												document.getElementById('descripsur'+ite).value=purpose;
												document.getElementById('descripsur'+ite).focus();
												document.getElementById('descIdsur'+ite).value=id;
											}
										}
									}
									
									function resetServiceValue(){
										document.getElementById('surProcId').value="";
										document.getElementById('surProc').value="";
										document.getElementById('surProc').readOnly=false;
									}
		
									function getServicePriceForOT() {
											var str			=	document.getElementById('surProcId').value;
											if(str == "") {
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Surgical Counselling', 
													message:  'Select Service', 
													timeout:   2000 
												});
												return false;
											}
											addRowToServiceTable();
									}
		
									function addRowToServiceTable(){
										document.getElementById('serviceTblrow').style.display = "table-row";
											var matId =  document.getElementById("surProcId").value;
											var matdesc =  document.getElementById("surProc").value;
											document.getElementById('serviceTbl').style.display	=	"table-row";
											var tbl 		= document.getElementById('serviceTbl');
											var iteration	= tbl.rows.length;	
											
											var row = tbl.insertRow(iteration);
											
												
											var cell1 = row.insertCell(0);
											var el1h = document.createElement('input');
											el1h.type="hidden";
											el1h.id="materialid"+ iteration;
											el1h.name="materialid"+ iteration;
											el1h.value=matId;
											cell1.appendChild(el1h);
											var el45 = document.createElement('div');
											el45.name = 'matDesc' + iteration;
											el45.id 	= 'matDesc' + iteration;
											var textNode =	document.createTextNode(matdesc);
											el45.appendChild(textNode);
											cell1.appendChild(el45);
											
											
											var cell4 = row.insertCell(1);
											
											var el1h = document.createElement('input');
											el1h.type="text";
											el1h.id="costproc"+ iteration;
											el1h.name="costproc"+ iteration;
											el1h.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[8]]');
											el1h.setAttribute("onkeypress", "return checkQuote();");
											el1h.onblur	=	function (){totalSurAmt(iteration);};
											cell4.appendChild(el1h);
											
											var cell6 = row.insertCell(2);
											var el6 = document.createElement('img');
											el6.id = iteration;
											el6.name = 'del'+iteration;
											el6.src="images/delete.png";
											el6.size = 5;
											el6.onclick = function(event){deleteService(event.target.id)};
											cell6.appendChild(el6);
											
											document.getElementById("serviceTblLength").value=iteration;
											resetServiceValue();
									}
									function deleteService(event) {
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
														var tbl 		= 	document.getElementById('serviceTbl');
														var length  	= 	tbl.rows.length;
													document.getElementById("serviceTbl").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('materialid'+i).id				=	'materialid' + j;
																	document.getElementById('materialid'+j).name			=	'materialid' + j;
																	document.getElementById('matDesc'+i).id			=	'matDesc' + j;
																	document.getElementById('matDesc'+j).name		=	'matDesc' + j;											
																	document.getElementById('costproc'+i).id				=	'costproc' + j;
																	document.getElementById('costproc'+j).name			=	'costproc' + j;
																	document.getElementById(i).id						=	j;
																	document.getElementById(j).name						=	'del' + j;
																	document.getElementById(j).onclick					=	function(event){deleteService(event.target.id)};
																
																}(i));
															}
															document.getElementById('serviceTblLength').value				=	length-2;
															//Added by srikar for after deleting the all services then header should not display
														if(document.getElementById('serviceTbl').rows.length <= 1) { // 1 is the header row
                                                            document.getElementById('serviceTblrow').style.display = 'none'; //End here
                                                         }
														//}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('serviceTblLength').value != 0){
														document.getElementById(index).onclick			=	function(event){deleteService(event.target.id)};
													}
												}
											});
									}
								function getDoctorServicePriceSur(empId) {
									var str				=	document.getElementById('surdoctor').value;
									var payer			=	document.getElementById('surcategory').value;
									var episodeRateType	=	document.getElementById('surroomOpted').value;
									var ss= episodeRateType.split("---");
									var payerGrp		=	document.getElementById('surrateType').value;
									var patientId		=	document.getElementById("surpatientId").value;
									var deptDocId		=	document.getElementById("deptIdsur").value;
									var interPatCat		=	document.getElementById('interPatientCategory').value;
									var payerTarrif = document.getElementById('payerTarrifsur').value;
									var subCategory = document.getElementById('sursubCategory').value;
									 
									 if(payerGrp == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									if(payer == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer Category', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									/*if(subCategory == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									if(payerTarrif == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}*/
									if(episodeRateType == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Room Opted', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									if(deptDocId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Department', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									if(patientId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Enter Doctor Consultation Fee', 
											timeout:   2000 
										});
									//	document.getElementById('surdoctor').value="";
										return false;
									}
									
									if(payerGrp!="" && payer!="" && payerTarrif!="" && str!=""  && deptDocId!=""  && episodeRateType!="" ){
										getDoctorServicePriceFromPayerSurCoun(payerGrp,payer,payerTarrif,str,ss[1],patientId,deptDocId,interPatCat);//sudha
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select above all mandatory feilds', 
											timeout:   2000 
										});
										document.getElementById('surdoctor').value="";
										return false;
									}
									
								}
		
		
	function getDoctorServicePriceFromPayerSurCoun(payerGrp,payer,str,doctorId,epRateType,patientId,docDeptId,interPatCat)	{
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayer&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat;    
			xmlHttp.onreadystatechange	=	matChangedDoctorCC;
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
	
	function matChangedDoctorCC() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						console.log("-----"+serviceGroup[7]);
						document.getElementById('consultationfee').value		=	serviceGroup[7];
					i++;
				}
				jQuery.unblockUI();	
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			//jQuery.unblockUI();
		}
		 totalSurAmt(); 
	}
	
	
		
			function getTarrifSur(){
				var payer=document.getElementById('surcategory').value;
				var insuranceId=document.getElementById('sursubCategory').value;
				var jqxhr = $.post("ajaxAction.do?dispatch=getTarrifByPayerAndInsurance&payerId="+payer+"&insuranceId="+insuranceId, {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									if(responseText!=""){
										document.getElementById('payerTarrifsur').value=responseText;
										var tarif=document.getElementById('payerTarrifsur').value;
										getPayerPriceForBed(tarif,'surroomOpted');
									}else{
										jQuery.blockUI({ 
											theme:     true, 
											title:    'Encounter', 
											message:  'No Tarrif assigned for payer and insurance', 
											timeout:   3000 
										});
										document.getElementById('sursubCategory').value='';
									}
									
								}) 
			}
								
			function addRemoveSur(){
				var payerGrp = document.getElementById('surrateType').value;
				if(payerGrp=="Z010"){
					$('.md span').remove();
					$('#title').toggleClass("validate[required]");
					$('#surroomEligble').removeClass("validate[required]");
					$('#sursumInsured').removeClass("validate[required]");
					
				}else{
					$('.md span').remove();
					$('.md').append("<span class='mandatory'>*</span>");					
					$('#surroomEligble').addClass("validate[required]");
					$('#sursumInsured').addClass("validate[required]");
				}
					
			}
			 
 function checkInValues(){
	var checkedIncusions =" ";
 
	if(document.getElementById('checkIcuIn').checked){
		checkedIncusions=checkedIncusions+"," +"ICU Charges";
	}
	if(document.getElementById('checkRoomIn').checked){
		checkedIncusions=checkedIncusions+"," +"Room Rent";
	}
	if(document.getElementById('ckeckPharmIn').checked){
		checkedIncusions=checkedIncusions+"," +"Pharmacy";
	}
	if(document.getElementById('checkInvesIn').checked){
		checkedIncusions=checkedIncusions+"," +"Investigartions";
	}
	if(document.getElementById('checkImplantIn').checked){
		checkedIncusions=checkedIncusions+"," +"Implants";
	}
	if(document.getElementById('checkbedIn').checked){
		checkedIncusions=checkedIncusions+"," +"BedSide Procedures";
	}
	if(document.getElementById('ckeckBloodIn').checked){
		checkedIncusions=checkedIncusions+","+"Blood & BloodProducts";
	}
	if(document.getElementById('checkOTIn').checked){
		checkedIncusions=checkedIncusions+"," +"OT Charges";
	}
	if(document.getElementById('ckeckSurgnIn').checked){
		checkedIncusions=checkedIncusions+"," +"Surgeon Charges";
	}
	if(document.getElementById('checkSurgryIn').checked){
		checkedIncusions=checkedIncusions+"," +"Surgery Charges";
	}
	if(document.getElementById('checkAnsthtistIn').checked){
		checkedIncusions=checkedIncusions+"," +"Anesthetist Charges";
	}
	if(document.getElementById('ckeckDietIn').checked){
		checkedIncusions=checkedIncusions+"," +"Diet Charges";
	}
	if(document.getElementById('checkadmissnIn').checked){
		checkedIncusions=checkedIncusions+"," +"Admission Charges";
	}
	if(document.getElementById('ckeckEMRIn').checked){
		checkedIncusions=checkedIncusions+"," +"EMR Charges";
	}
	if(document.getElementById('checkConsIn').checked){
		checkedIncusions=checkedIncusions+"," +"Consumables";
	}
	if(document.getElementById('checkDoctrFeeIn').checked){
		checkedIncusions=checkedIncusions+"," +"Doctor Consultation Fee";
	}
 document.getElementById('checkedIncusions').value=checkedIncusions;
 
 
 }
 
  
 function checkExValues(){
 var checkedExcusions =" ";
 
	if(document.getElementById('checkIcuEx').checked){
		checkedExcusions=checkedExcusions+"" +"ICU Charges";
	}
	if(document.getElementById('checkRoomEx').checked){
		checkedExcusions=checkedExcusions+"," +"Room Rent";
	}
	if(document.getElementById('ckeckPharmEx').checked){
		checkedExcusions=checkedExcusions+"," +"Pharmacy";
	}
	if(document.getElementById('checkInvesEx').checked){
		checkedExcusions=checkedExcusions+"," +"Investigations";
	}
	if(document.getElementById('checkImplantEx').checked){
		checkedExcusions=checkedExcusions+"," +"Implants";
	}
	if(document.getElementById('checkbedEx').checked){
		checkedExcusions=checkedExcusions+"," +"BedSide Procedures";
	}
	if(document.getElementById('ckeckBloodEx').checked){
		checkedExcusions=checkedExcusions+"," +"Blood & BloodProducts";
	}
	if(document.getElementById('checkOTEx').checked){
		checkedExcusions=checkedExcusions+"," +"OT Charges";
	}
	if(document.getElementById('ckeckSurgnEx').checked){
		checkedExcusions=checkedExcusions+"," +"Surgeon Charges";
	}
	if(document.getElementById('checkSurgryEx').checked){
		checkedExcusions=checkedExcusions+"," +"Surgery Charges";
	}
	if(document.getElementById('checkAnsthtistEx').checked){
		checkedExcusions=checkedExcusions+"," +"Anesthetist Charges";
	}
	if(document.getElementById('ckeckDietEx').checked){
		checkedExcusions=checkedExcusions+"," +"Diet Charges";
	}
	if(document.getElementById('checkadmissnEx').checked){
		checkedExcusions=checkedExcusions+"," +"Admission Charges";
	}
	if(document.getElementById('ckeckEMREx').checked){
		checkedExcusions=checkedExcusions+"," +"EMR Charges";
	}
	if(document.getElementById('ckeckDmoEx').checked){
		checkedExcusions=checkedExcusions+"," +"DMO Charges";
	}
	if(document.getElementById('checkcomEx').checked){
		checkedExcusions=checkedExcusions+"," +"Complications";
	}
	if(document.getElementById('ckeckconsumdEx').checked){
		checkedExcusions=checkedExcusions+"," +"Consumables";
	}
	if(document.getElementById('ckeckCrossEx').checked){
		checkedExcusions=checkedExcusions+"," +"Cross Consultations";
	}
	if(document.getElementById('ckeckDiabEx').checked){
		checkedExcusions=checkedExcusions+"," +"Diabetes";
	}
	if(document.getElementById('ckeckHyperEx').checked){
		checkedExcusions=checkedExcusions+"," +"Hypertension";
	}
	if(document.getElementById('checkInstrEx').checked){
		checkedExcusions=checkedExcusions+"," +"Instrumentations Charges";
	}
	if(document.getElementById('checkOTconsumEx').checked){
		checkedExcusions=checkedExcusions+"," +"OT Consumables";
	}
 document.getElementById('checkedExcusions').value=checkedExcusions;
 
 
 }
 
	function resetServiceValuesSur(){
		document.getElementById("surpatientId").value='';
		document.getElementById("surpatientId").readOnly=false;
		document.getElementById("surpatientName").value='';
	}
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%" colspan="2">
											<table width="100%" border="0">
												<tr >
													<td  width="25%" align="right">Patient ID</td>
													<td  width="25%" ><input type="text" id="surpatientId" name="surpatientId" style="text-transform:capitalize;" class="input_field_medium validate[optional],minSize[3],maxSize[40]]" maxlength="40" />
													<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValuesSur()"/></td>
													<td width="25%" align=right>Payer<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="surrateType"  name="surrateType" class="input_field_mdropdown " onChange="getPayerPlan(this.value,'surcategory');addRemoveSur();">
															<option  value="">Select</option>
															<% 	try {
																		Hashtable ht			=	 util.getMsCustomerAccGroupList();
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
													
												</tr>
												<tr >
													<td  width="25%" align=right>Patient Name <span class="mandatory">*</span></td>
													<td  width="25%"> <input type="text" id="surpatientName" name="surpatientName" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[120]]" onkeypress="return checkQuote();" maxlength="120"/> 
													<input type="hidden" id="interPatientCategory" name="interPatientCategory" /></td>
													<td width="25%" align=right>Payer Category<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="surcategory"  name="surcategory" class="input_field_mdropdown validate[required]" onChange="setTarrifForSur(this.value,'sursubCategory');">
															<option  value="">Select</option>
															<% 			try {
																		Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
												</tr>
												<tr >
													<td width="25%" align="right">Date of Admission <span class="mandatory">*</span></td>
													<td width="25%" ><input type="text" id="suradmDate" name="suradmDate" class="input_field_medium validate[required] text-input datepicker" type="text" />        </td>
													<td  width="25%" align=right>Payer Sub Category  </td>
														<td width="25%" >
															<select id="sursubCategory"  name="sursubCategory" class="input_field_mdropdown validate[optional]" onChange="getTarrifSur();">
																<option  value="">Select</option>
																<% 			try {
																			Hashtable ht			=	 util.getPayerInsuranceCompanyList();
																			ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																			String id				=	""; 
																			String desc				=	"";
																			for(int i=0;i<listOfIds.size();i++) {
																				id 					= 	listOfIds.get(i).toString();
																				desc 				= 	ht.get(id).toString();	%>
																				<option value="<%=id%>"> <%=desc%></option>
																<%	
																			}
																		} catch (Exception ex) {
																			ex.printStackTrace();
																		}	%>
															</select>	
															<input type="hidden" maxlength="10" name="payerTarrifsur" id="payerTarrifsur" class="input_field_small"  value="0110000006"/>																																													
														</td>
												</tr>
												<tr >
													<td width="25%" class="md" align="right">Room Eligibility<span class="mandatory">*</span></td>
													<td width="25%" >
														<select id="surroomEligble" name="surroomEligble" class="input_field_mdropdown validate[optional]">
															<option value="">Select</option>
															<% 	try {	    
																	Hashtable ht		=	util.getRateTypeList();			
																	ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																	Integer id			=	0; 
																	String desc			=	"";
																	if(listOfIds!=null){
																		for(int i=0;i<listOfIds.size();i++) {
																			id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																			desc 			= 	ht.get(id).toString();%>
																				<option value="<%=id%>" > <%=desc%></option>
															<% 								
																		}
																	}
																} catch (Exception e) {
																	e.printStackTrace();
																	} 	%>
														</select>									
													</td>
													<td  width="25%" class="md" align=right>Total Sum Insured <span class="mandatory">*</span></td>
													<td  width="25%"> <input type="text" id="sursumInsured" name="sursumInsured" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  onkeypress="return checkQuote();" maxlength="40"/> </td>
												
												</tr>
												<tr >
													<td width="25%" align="right">Room Opted<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="surroomOpted" name="surroomOpted" class="input_field_mdropdown validate[required]" onChange="getPriceSur();changesurdoctor();">
														</select>									
													</td>
													<td width="25%" align="right" >Room Upgradation</td>
													<td width="25%" >
														<select id="surroomUpgrade" name="surroomUpgrade" class="input_field_mdropdown validate[optional]">
															<option value="">Select</option>
																<% 			try {	    
																				Hashtable ht		=	util.getRateTypeList();			
																				ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																				Integer id			=	0; 
																				String desc			=	"";
																				if(listOfIds!=null){
																					for(int i=0;i<listOfIds.size();i++) {
																						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																						desc 			= 	ht.get(id).toString();%>
																						
																							<option value="<%=id%>" > <%=desc%></option>
																	<% 								
																					}
																				}
																			} catch (Exception e) {
																				e.printStackTrace();
																				} 	%>
														</select>									
													</td>
												</tr>
												<tr >
													<td width="25%" align="right">Department<span class="mandatory">*</span></td>
													<td>
														<select id="deptIdsur" name="deptIdsur" class="input_field_medium validate[required]"onchange="getDoctorListForDept(this.value,'surdoctor')"> 
															<option value="">Select</option>
										<% 					try {
																Hashtable ht		= 	util.getDepartmentListByCondition();
																ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																int id				=	0; 
																String desc			=	"";
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
										<%							}
																}
															} catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
														</select>
													</td>
													<td width="25%" align="right">Implants </td>
													<td width="25%" ><input type="text" id="surinclsionImplants" name="surinclsionImplants"  class="input_field_medium validate[optional]" onkeypress="return checkQuote();" />     </td>
													
												</tr>
												<tr>
													<td  width="25%" align="right">Admiting Doctor<span class="mandatory">*</span> </td>
													<td width="25%">
														<select id="surdoctor" name="surdoctor" class="input_field_mdropdown validate[required]" onchange="getDoctorServicePriceSur(this.value)">
															<option value="">Select</option>
													<%		try {
																Hashtable ht		= 	util.getEmployeeList();
																ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																int id				=	0; 
																String desc			=	"";
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
										<%							}
																}
															} catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
														</select>
													</td>
														<td  width="25%" align=right>Consultation Fee<span class="mandatory">*</span></td>
														<td  width="25%"> <input type="text" id="consultationfee" name="consultationfee" onblur="totalSurAmt();" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],maxSize[8]]" onkeypress="return checkQuote();"  /> </td>
													</tr>
												<tr >
													<td width="25%" align="right">Estimated Days to stay</td>
													<td width="25%" ><input type="text" id="surestimateDays" name="surestimateDays" onblur="totalSurAmt();" class="input_field_medium validate[required,custom[integer],maxSize[15]]" onkeypress="return checkQuote();" value="1" />     </td>
													<td width="25%" align="right">Room Rent</td>
													<td  width="25%"> <input type="text" id="surroomRent" name="surroomRent" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],maxSize[8]]"  onkeypress="return checkQuote();" maxlength="40" onblur="totalSurAmt();" readOnly /> </td>
													
												</tr>
												<tr >
													<td width="25%" align="right">Other Details</td>
													<td width="25%" ><textarea id="surexclusionsDetails" name="surexclusionsDetails"  ></textarea>    </td>
													<td width="25%" align="right">Addl.Adm.Cost</td>
													<td width="25%" ><input type="text" id="suraddAdmFee" name="suraddAdmFee" onblur="totalSurAmt();"  class="input_field_medium validate[optional,custom[amount]]" onkeypress="return checkQuote();" maxlength="10"  />     </td>
												</tr>
												<tr id="text" > <td class="red" align="center" colspan="4">NOTE:- TWO SURGERIES DONE AT SAME SITTING WITH SAME SPECIALITY DOCTOR,50% WILL BE CHARGED FOR SECOND SURGERY(WHICHEVER IS LOWER THAN FIRST SURGERY PACKAGE COST)</td></tr>
												<tr><td colspan="4"></td></tr>
												<tr>
													<td  width="25%"colspan="1" align="right">Diagnosis</td>
													<td  width="25%" colspan="3"> <input width="25%" type="button" id="addDiagsur" name="addDiagsur" value="Add" onclick="addDiagnosisRowssur()"/></td>
												</tr>
												<tr width="100%"id="diagRowsur"  style="display:none">
													<td colspan="4">
														<table width="100%" id="diagTblsur" border="0">
															<tr class="hder">
																<td width="25%" colspan="1" align="center">Description</td>	
																<td align="left" colspan="1" width="25%">Search</td>	
																<td align="left" colspan="1" width="25%">Delete</td>
															</tr>
														</table>
														<input type="hidden" id="diagTblLengthsur" name="diagTblLengthsur" value="0"/>								
													</td>
												</tr>
												<tr>
													<td  width="25%"colspan="1" align="right">Procedure/Surgery Name<span class="mandatory">*</span> </td>
													
													<td  width="25%" colspan="3" >
													<input type="text" size="25" class="input_field_medium validate[optional]" name="surProc" id="surProc" onkeypress="return checkQuote();"/>
													<input type="hidden" name="surProcId"  id="surProcId"/>
													<input type="button" id="addsurProc" name="addsurProc" value="Add" onclick="getServicePriceForOT();"/>
													<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/></td>

												</tr>
												<tr width="100%" id="serviceTblrow"  style="display:none">
													<td colspan="4" >
														<table width="100%" id="serviceTbl" name="serviceTbl" border="1">
															<tr class="hder">
																<td width="25%" colspan="1" align="right">Service Name</td>	
																<td align="left" colspan="1" width="25%">Price</td>	
																<td align="left" colspan="2" width="50%">Delete</td>
															</tr>
														</table>
														<input type="hidden" id="serviceTblLength" name="serviceTblLength" value="0"/>								
													</td>
												</tr>
												
												<tr >
													<td colspan="1"  align="right">Package Inclusions  :-  </td>
													<td  colspan="3" >
													<label><input type="checkbox" name="checkadmissnIn" id="checkadmissnIn" onclick="checkInValues();" />Admission Charges</label>
													<label><input type="checkbox" name="checkAnsthtistIn" id="checkAnsthtistIn" onclick="checkInValues();" />Anesthetist</label>
													<label><input type="checkbox" name="checkbedIn" id="checkbedIn" onclick="checkInValues();" />BedSide Procedures</label>
													<label><input type="checkbox" name="ckeckBloodIn" id="ckeckBloodIn" onclick="checkInValues();" />Blood & Blood Products</label>
													<label><input type="checkbox" name="checkConsIn" id="checkConsIn" onclick="checkInValues();" />Consumables</label>
													</td>
												</tr>
												<tr>
												<td colspan="1"></td>
													<td colspan="3" >
													<label><input type="checkbox" name="ckeckDietIn" id="ckeckDietIn" onclick="checkInValues();" />Diet</label>
													<label><input type="checkbox" name="checkDoctrFeeIn" id="checkDoctrFeeIn" onclick="checkInValues();" />Doctor Consultation Fee</label>
													<label><input type="checkbox" name="ckeckEMRIn" id="ckeckEMRIn" onclick="checkInValues();" />EMR Charges</label>
													<label><input type="checkbox" name="checkIcuIn" id="checkIcuIn" onclick="checkInValues();" />ICU Charges</label>
													<label><input type="checkbox" name="checkInvesIn" id="checkInvesIn" onclick="checkInValues();" />Investigations</label>
													<label><input type="checkbox" name="checkImplantIn" id="checkImplantIn" onclick="checkInValues();" />Implants</label>
													</td>
												</tr>
												<tr>
												<td colspan="1"></td>
													<td colspan="3" >
													<label><input type="checkbox" name="checkOTIn" id="checkOTIn" onclick="checkInValues();" />OT Charges</label>
													<label><input type="checkbox" name="ckeckPharmIn" id="ckeckPharmIn" onclick="checkInValues();" />Pharmacy</label>
													<label><input type="checkbox" name="checkRoomIn" id="checkRoomIn" onclick="checkInValues();" />Room Rent</label>
													<label><input type="checkbox" name="ckeckSurgnIn" id="ckeckSurgnIn" onclick="checkInValues();" />Surgeon Charges</label>
													<label><input type="checkbox" name="checkSurgryIn" id="checkSurgryIn" onclick="checkInValues()"; />Surgery Charges</label>
													<input type="hidden" name="checkedIncusions" id="checkedIncusions" value=""/>
													</td>
												</tr>
												<tr></tr>
												<tr></tr>
												<tr></tr>
												<tr></tr>
												<tr></tr>
												<tr></tr>
												<tr></tr>
												<tr >
													<td  colspan="1" align="right">Package Exclusions  :-  </td>
													<td colspan="3" >
													<label><input type="checkbox" name="checkadmissnEx" id="checkadmissnEx" onclick="checkExValues();" />Admission Charges</label>
													<label><input type="checkbox" name="checkAnsthtistEx" id="checkAnsthtistEx" onclick="checkExValues();" />Anesthetist</label>
													<label><input type="checkbox" name="checkbedEx" id="checkbedEx" onclick="checkExValues();" />BedSide Procedures</label>
													<label><input type="checkbox" name="ckeckBloodEx" id="ckeckBloodEx" onclick="checkExValues();" />Blood & Blood Products</label>
													<label><input type="checkbox" name="checkcomEx" id="checkcomEx" onclick="checkExValues();" />Complications</label>
												</tr >
												<tr >
													<td  colspan="1" > </td>
													<td colspan="3" >
													<label><input type="checkbox" name="ckeckconsumdEx" id="ckeckconsumdEx" onclick="checkExValues();" />Consumables</label>
													<label><input type="checkbox" name="ckeckCrossEx" id="ckeckCrossEx" onclick="checkExValues();" />Cross Consultations</label>													
													<label><input type="checkbox" name="ckeckDiabEx" id="ckeckDiabEx" onclick="checkExValues();" />Diabetes</label>
													<label><input type="checkbox" name="ckeckDietEx" id="ckeckDietEx" onclick="checkExValues();" />Diet</label>
													<label><input type="checkbox" name="ckeckDmoEx" id="ckeckDmoEx" onclick="checkExValues();" />DMO Charges</label>
													<label><input type="checkbox" name="ckeckEMREx" id="ckeckEMREx" onclick="checkExValues();"  />EMR Charges</label>
												</td>
												</tr >
												<tr >
													<td  colspan="1" > </td>
													<td colspan="3" >
													<label><input type="checkbox" name="ckeckHyperEx" id="ckeckHyperEx" onclick="checkExValues();"  />Hypertension</label>
													<label><input type="checkbox" name="checkIcuEx" id="checkIcuEx" onclick="checkExValues();" />ICU Charges</label>
													<label><input type="checkbox" name="checkImplantEx" id="checkImplantEx" onclick="checkExValues();" />Implants</label>
													<label><input type="checkbox" name="checkInstrEx" id="checkInstrEx" onclick="checkExValues();" />Instrumentations Charges</label>
													<label><input type="checkbox" name="checkInvesEx" id="checkInvesEx" onclick="checkExValues();" />Investigations</label>
													<label><input type="checkbox" name="checkOTEx" id="checkOTEx" onclick="checkExValues();" />OT Charges</label>
													</td>
												</tr>
												<tr >
													<td  colspan="1" > </td>
													<td colspan="3" >
													<label><input type="checkbox" name="checkOTconsumEx" id="checkOTconsumEx" onclick="checkExValues();" />OT Consumables</label>
													<label><input type="checkbox" name="ckeckPharmEx" id="ckeckPharmEx" onclick="checkExValues();" />Pharmacy</label>
													<label><input type="checkbox" name="checkRoomEx" id="checkRoomEx" onclick="checkExValues();"/>Room Rent</label>
													<label><input type="checkbox" name="ckeckSurgnEx" id="ckeckSurgnEx" onclick="checkExValues();" />Surgeon Charges</label>
													<label><input type="checkbox" name="checkSurgryEx" id="checkSurgryEx" onclick="checkExValues();" />Surgery Charges</label>
													<input type="hidden" name="checkedExcusions" id="checkedExcusions" value=""/>
													</td>
												</tr >
												<tr >
													<td  width="25%" colspan="1" align=right>Estimated Amount <span class="mandatory">*</span></td>
													<td  width="25%"colspan="3" > <input type="text" id="totalSurAmount" name="totalSurAmount" onblur="totalSurAmt();" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],minSize[3],maxSize[10]]" maxlength="10" readOnly /> </td>
												</tr>
												<tr>
													<td colspan="2" width="100%"  align="right" >
														<table >
															<tr width="100%"  align="right">
																<td  align="right">
																	<input type="submit" id="sursave" class="addPointerEvents" name="sursave" value="Save" onclick="set('saveSurgicalCounsel'); " />
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
							<div class="tab-page" id="use-page" >
								<h2 id="tab3" class="tab">Surgical NonPackage Counselling</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "use-page" ) );
								</script>
								<script>
									$(function() {
											var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
											previousValue = "";
											$( "#surNonpatientId" ).autocomplete({
												minLength: 3,
												source: "ajaxAction.do?dispatch=searchPatient",
												open: function(event, ui) {
													$(this).autocomplete("widget").css({
														"width": 600
													});					
													},
												select: function( event, ui ) {
													$(" #surNonpatientId ").val( ui.item.id );
													document.getElementById("surNonpatientId").readOnly=true;
													$("#surNonpatientName").val( ui.item.name );
													document.getElementById("surNonpatientName").readOnly=true;
													$("#surNonInter").val( ui.item.interPatientCategory );
													document.getElementById("surNonInter").readOnly=true;
													return false;
												},
												change: function( event, ui ) {
													if(ui.item==null){
														document.getElementById("surNonpatientId").value='';
														document.getElementById("surNonpatientName").value='';
														document.getElementById("surNonInter").value='';
														return false;
													}
												}
											}).keyup(function() {
												var isValid = false;
												for (i in validOptions) {
													if (validOptions[i]==(this.value.slice(-1))) {
														isValid = true;
													}
												}
												if (isValid) {
													this.value = previousValue
												} else {
													previousValue = this.value;
												}
											}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
												return $( "<li>" )
												.append( "<a>" + item.id + "-" + item.name + "</a>" )
												.appendTo( ul );
												
											};	
											
									});
function GetICDValueFromChild3(id,iteration,ite,purpose,code,desc) {	
				if(iteration  =="diagnosis"){												
					if(ite>0){												
						//document.getElementById('descripNonsur'+ite).value=code;
						document.getElementById('descripNonsur'+ite).value=purpose;
						document.getElementById('descripNonsur'+ite).focus();
						document.getElementById('descIdNonsur'+ite).value=id;
					}else{												
						//document.getElementById('descripNonsur'+ite).value=code;
						document.getElementById('descripNonsur'+ite).value=purpose;
						document.getElementById('descripNonsur'+ite).focus();
						document.getElementById('descIdNonsur'+ite).value=id;
					}
				}
			}
			
			
			
									$(function() {
										$('#surNonadmDate').datepicker({ 
											//minDate: new Date,
											dateFormat: 'dd/mm/yy',
									   });
									   $('#surNoncounselDate').datepicker({ 
											//minDate: new Date,
											dateFormat: 'dd/mm/yy',
									   });
									  
								   });
									function setTarrifForNonSur(){
										var nonrateGrp=document.getElementById('surnonrateType').value;
										var nonpayer=document.getElementById('surnoncategory').value;
										if(nonrateGrp.startsWith("X0")){
											nonrateGrp="Z004";
										}
										if(nonrateGrp!='Z004'){
											document.getElementById('surnonsubCategory').disabled=true;
											getPayerPriceForBed(0110000006,'surNonroomOpted');
										}else{
											document.getElementById('surnonsubCategory').disabled=false;
											getInsuranceCompaniesByPayerN(document.getElementById('surnoncategory').value,'surnonsubCategory');
										}
									}
									
									function getPriceNonSur(){
										var hour 		= 	document.getElementById("surNonroomOpted");
										var estHr		= 	hour.options[hour.selectedIndex].text;
										var ss=estHr.split("---");
										document.getElementById("surNonroomRent").value= ss[1];
										totalNonSur();
									}
									function chargePercentage(){
										var fee=document.getElementById("surgeonFee").value;
										if(fee!=null && fee!=""){
										var thrtyPercnt= (30*parseFloat(fee))/100;
										var twentyFive = (25*parseFloat(fee))/100;
										document.getElementById("anesthetistCharges").value=parseFloat(thrtyPercnt);
										document.getElementById("asstsurgeonCharge").value=parseFloat(twentyFive);
										}

									}
	function addDiagnosisRowsNonsur(val) {
		
				document.getElementById('diagRowNonsur').style.display = "table-row";
				var tbl 		= 	document.getElementById('diagTblNonsur');
				var lastRow 	= 	document.getElementById('diagTblLengthNonsur').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				
				
								
				var cell1 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('input');
				el0.type		= 	'text';
				el0.name 		= 	'descripNonsur' + iteration;
				el0.id 			= 	'descripNonsur' + iteration;
				el0.readOnly    =   true;
				el0.setAttribute('class','input_field_exdropdown validate[required]');
				var el0h 		= 	document.createElement('input');
				el0h.type		= 	'hidden';
				el0h.name 		= 	'descIdNonsur' + iteration;
				el0h.id 		= 	'descIdNonsur' + iteration;
				cell1.appendChild(el0h);
				cell1.appendChild(el0);
				
				var cell2 		= 	row.insertCell(1);
				var el2 		= 	document.createElement('input');
				el2.type		= 	'button';
				el2.name 		= 	'icdNonsur' + iteration;
				el2.id 			= 	'icdNonsur' + iteration;
				el2.value		= 	'Search ICD';    
				el2.onclick= function (){MM_openBrWindow('ICDSearchSFSS.jsp?lno='+el5.value+'&purpose=diagnosis&identityParam=tab3','123','width=800,height=700')};
				el2.setAttribute('class','input_field_medium validate[optional]');
				cell2.appendChild(el2);
			
				/*var cell1c 		= 	row.insertCell(2);
				var el0c 		= 	document.createElement('input');
				el0c.type		= 	'text';
				el0c.name 		= 	'costNonsur' + iteration;
				el0c.id 			= 	'costNonsur' + iteration;
				el0c.onblur	=	function (){totalNonSur(iteration);};
				el0c.setAttribute('class','input_field_medium validate[optional]');
				cell1c.appendChild(el0c);*/
				
				
				var cell4 = row.insertCell(2);
				var el4 = document.createElement('img');
				el4.name = 'del'+ iteration;
				el4.id =  iteration;
				el4.src="images/delete.png";				
				el4.onclick = function(event){deletediagRowNonsur(event.target.id)};
				cell4.appendChild(el4);
				
				var cell5 = row.insertCell(3); //Added by Srikar for delete related issue
				var el5 		= 	document.createElement('input') ;
			    el5.type		=	'hidden';
			    el5.id			=	'iteNonsur'+iteration;
				el5.name		=	'iteNonsur'+iteration;
	            el5.value		=	iteration;
			    cell5.appendChild(el5);
											
				document.saveForm.diagTblLengthNonsur.value	=	iteration;
				$("#saveForm").validationEngine();
			}
			
			function deletediagRowNonsur(event) {
										//alert("--------"+event);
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
														//document.getElementById('diagRowsur').style.display = 'none';
														var tbl 		= 	document.getElementById('diagTblNonsur');
														var length  	= 	tbl.rows.length;
														document.getElementById("diagTblNonsur").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
											                    document.getElementById('descripNonsur'+i).id			=	'descripNonsur' + j;
											                    document.getElementById('descripNonsur'+j).name			=	'descripNonsur' + j;
											                    document.getElementById('descIdNonsur'+i).id			=	'descIdNonsur' + j;
											                    document.getElementById('descIdNonsur'+j).name		    =	'descIdNonsur' + j;											
											                    document.getElementById('icdNonsur'+i).id				=	'icdNonsur' + j;
											                    document.getElementById('icdNonsur'+j).name			    =	'icdNonsur' + j;
											                    document.getElementById('iteNonsur'+i).id			    =	'iteNonsur' + j;
											                    document.getElementById('iteNonsur'+j).name			    =	'iteNonsur' + j;
											                    document.getElementById('iteNonsur'+j).value			=	j;
											                    document.getElementById(i).id						    =	j;
											                    document.getElementById(j).name						    =	'del' + j;
											                    document.getElementById(j).onclick					    =	function(event){deletediagRowNonsur(event.target.id)};
																}(i));
															}
															document.getElementById('diagTblLengthNonsur').value				=	length-2;
															//Added by srikar for after deleting the all services then header should not display
														if(document.getElementById('diagTblNonsur').rows.length <= 1) { // 1 is the header row
                                                            document.getElementById('diagRowNonsur').style.display = 'none'; //End here
                                                         }
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('diagTblLengthNonsur').value != 0){
														document.getElementById(index).onclick			=	function(event){deletediagRowNonsur(event.target.id)};
													}
												}
											});
									}
									function totalNonSur(){
										var nonroom=document.getElementById("surNonroomRent").value;
										var nondays=document.getElementById("surNonestimateDays").value;
										var nonicu= document.getElementById("surNonicuCharges").value;
										var nondmo= document.getElementById("dmoCharges").value;
										var noncrs=document.getElementById("cross").value;
										var nonot=document.getElementById("otCharges").value;
										var nonpow= document.getElementById("powCharges").value;
										var nonfee= document.getElementById("surgeonFee").value;
										var nonanest= document.getElementById("anesthetistCharges").value;
										var nonasst= document.getElementById("asstsurgeonCharge").value;
										var consultationCharges =document.getElementById("consultationCharges").value;
										var icdLengthNonSur=document.getElementById('diagTblLengthNonsur').value;
										var surgryLengthNonSur=document.getElementById('procTblLengthNonsur').value;
										var riskCharges =document.getElementById("risk").value;
										var seroPstvCharge=document.getElementById('seroPstv').value;
										var emgCasesCharge=document.getElementById('emgCases').value;
										var surnonadmCharge=document.getElementById('surNonaddAdmFee').value;
										var tot= 0.00;
										/*if(icdLengthNonSur!="" ){
												var tot= 0.00;
												for(var i=1;i<=icdLengthNonSur;i++) {
													var costicdnon= document.getElementById("costNonsur"+i).value;
													if(costicdnon!=""){
														tot= parseFloat(tot)+parseFloat(costicdnon);
													}
												}
												
											}*/
											if(surgryLengthNonSur!="" ){
												var tot= 0.00;
												for(var i=1;i<=surgryLengthNonSur;i++) {
													var costdiagnon= document.getElementById("costnon"+i).value;
													if(costdiagnon!=""){
														tot= parseFloat(tot)+parseFloat(costdiagnon);
													}
												}
												
											}
										if(nonroom!=""){
											 tot= parseFloat(tot)+(parseFloat(nonroom)*parseFloat(nondays));
										}
										if(nonicu!=""){
											 tot= parseFloat(tot)+(parseFloat(nonicu));
										}
										if(nondmo!=""){
											 tot= parseFloat(tot)+(parseFloat(nondmo));
										}
										if(noncrs!=""){
											 tot= parseFloat(tot)+(parseFloat(noncrs));
										}
										if(nonot!=""){
											 tot= parseFloat(tot)+(parseFloat(nonot));
										}
										if(nonpow!=""){
											 tot= parseFloat(tot)+(parseFloat(nonpow));
										}
										if(nonfee!=""){
											 tot= parseFloat(tot)+(parseFloat(nonfee));
										}
										if(nonanest!=""){
											 tot= parseFloat(tot)+(parseFloat(nonanest));
										}
										if(nonasst!=""){
											 tot= parseFloat(tot)+(parseFloat(nonasst));
										}
										if(consultationCharges!=""){
											 tot= parseFloat(tot)+(parseFloat(consultationCharges));
										}
										if(emgCasesCharge!=""){
											 tot= parseFloat(tot)+(parseFloat(emgCasesCharge));
										}
										if(seroPstvCharge!=""){
											 tot= parseFloat(tot)+(parseFloat(seroPstvCharge));
										}
										if(riskCharges!=""){
											 tot= parseFloat(tot)+(parseFloat(riskCharges));
										}
										if(surnonadmCharge!=""){
											 tot= parseFloat(tot)+(parseFloat(surnonadmCharge));
										}
										document.getElementById("totalNonSurAmount").value=tot;
									}
				function getTarrifSurnon(){
					var payer=document.getElementById('surnoncategory').value;
					var insuranceId=document.getElementById('surnonsubCategory').value;
					var jqxhr = $.post("ajaxAction.do?dispatch=getTarrifByPayerAndInsurance&payerId="+payer+"&insuranceId="+insuranceId, {type: "data",success: function (data) {	}	})
									.done(function(responseText) { 
										if(responseText!=""){
											document.getElementById('payerTarrifsurnon').value=responseText;
											var tarif=document.getElementById('payerTarrifsurnon').value;
											getPayerPriceForBed(tarif,'surNonroomOpted');
										}else{
											jQuery.blockUI({ 
												theme:     true, 
												title:    'Encounter', 
												message:  'No Tarrif assigned for payer and insurance', 
												timeout:   3000 
											});
											document.getElementById('surnonsubCategory').value='';
										}
										
									}) 
				}
				
					
											
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#surnonProc" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOTProcedures",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#surnonProc" ).val( ui.item.matName);
					$( "#surnonProcId" ).val( ui.item.matId);
					document.getElementById("surnonProc").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("surnonProc").value='';
						document.getElementById("surnonProcId").value='';
						return false;
					}else{
						document.getElementById("surnonProc").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName +"</a>" )
				.appendTo( ul );
				
			};	
		});
			
			
		function getServicePriceForOTNonpkg() {
			/* if(document.getElementById("surnonProcId").value==""){
				alert("select Patient ID");
				resetServiceValueNonpkg();
				return false;
			} */ 
			var str			=	document.getElementById('surnonProcId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Surgical Counselling', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			addRowToServiceTableNonpkg();
		}
		
		function addRowToServiceTableNonpkg(){
			document.getElementById('procRowNonsur').style.display = "table-row";
			    var matId =  document.getElementById("surnonProcId").value;
				var matdesc =  document.getElementById("surnonProc").value;
				document.getElementById('procTblNonsur').style.display	=	"table-row";
				var tbl 		= document.getElementById('procTblNonsur');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
					
				var cell1 = row.insertCell(0);
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialidnon"+ iteration;
				el1h.name="materialidnon"+ iteration;
				el1h.value=matId;
				cell1.appendChild(el1h);
				//cell1.appendChild(el1);
				
				//var cell4 = row.insertCell(1);
				var el45 = document.createElement('div');
				el45.name = 'matDescnon' + iteration;
				el45.id 	= 'matDescnon' + iteration;
				var textNode =	document.createTextNode(matdesc);
				el45.appendChild(textNode);
				cell1.appendChild(el45);
				
				
				var cell4 = row.insertCell(1);
				
				var el1h = document.createElement('input');
				el1h.type="text";
				el1h.id="costnon"+ iteration;
				el1h.name="costnon"+ iteration;
				el1h.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[8]]');
				el1h.onblur	=	function (){totalNonSur(iteration);};
				//el1h.value=matId;
				cell4.appendChild(el1h);
				
				var cell6 = row.insertCell(2);
				var el6 = document.createElement('img');
				el6.id = iteration;
				el6.name = 'del'+iteration;
				el6.src="images/delete.png";
				el6.size = 5;
				el6.onclick = function(event){deleteServiceNonpkg(event.target.id)};
				cell6.appendChild(el6);
				
				document.getElementById("procTblLengthNonsur").value=iteration;
				resetServiceValueNonpkg();
				
			}
			function deleteServiceNonpkg(event) {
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
								var tbl 		= 	document.getElementById('procTblNonsur');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("procTblNonsur").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											//document.getElementById('relationId'+i).id	=	'relationId' + j;
											//document.getElementById('relationId'+j).name	=	'relationId' + j;
											document.getElementById('materialidnon'+i).id				=	'materialidnon' + j;
											document.getElementById('materialidnon'+j).name			=	'materialidnon' + j;
											document.getElementById('matDescnon'+i).id			=	'matDescnon' + j;
											document.getElementById('matDescnon'+j).name		=	'matDescnon' + j;											
											document.getElementById('costnon'+i).id				=	'costnon' + j;
											document.getElementById('costnon'+j).name			=	'costnon' + j;
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'del' + j;
											document.getElementById(j).onclick					=	function(event){deleteServiceNonpkg(event.target.id)};
										
										}(i));
									}
									document.getElementById('procTblLengthNonsur').value				=	length-2;
									//Added by srikar for after deleting the all services then header should not display
									if(document.getElementById('procTblNonsur').rows.length <= 1) { // 1 is the header row
                                        document.getElementById('procRowNonsur').style.display = 'none'; //End here
                                    }
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('procTblLengthNonsur').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteServiceNonpkg(event.target.id)};
							}
						}
					});
			}
			function resetServiceValueNonpkg(){
			document.getElementById('surnonProcId').value="";
			document.getElementById('surnonProc').value="";
			document.getElementById('surnonProc').readOnly=false;
		}
		function getDoctorServicePriceSurNon(empId) {
									var str				=	document.getElementById('surNondoctor').value;
									var payer			=	document.getElementById('surnoncategory').value;
									var episodeRateType	=	document.getElementById('surNonroomOpted').value;
									var ss= episodeRateType.split("---");
										//document.getElementById("surroomRent").value= ss[1];
										 
									var payerGrp		=	document.getElementById('surnonrateType').value;
									var patientId		=	document.getElementById("surNonpatientId").value;
									var deptDocId		=	document.getElementById("deptIdNonsur").value;
									var interPatCat		=	document.getElementById('surNonInter').value;
									var payerTarrif = document.getElementById('payerTarrifsurnon').value;
									var subCategory = document.getElementById('surnonsubCategory').value;
									
									 
									 if(payerGrp == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
									if(payer == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Payer Category', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
									/*if(subCategory == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
									if(payerTarrif == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Selectpayer Subcategory', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}*/
									if(episodeRateType == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Room Opted', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
									if(deptDocId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select Department', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
									if(patientId == "") {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Enter Doctor Consultation Fee', 
											timeout:   2000 
										});
										//document.getElementById('surNondoctor').value="";
										return false;
									}
									
									if(payerGrp!="" && payer!="" && payerTarrif!="" && str!=""  && deptDocId!="" && episodeRateType!="" ){
											getDoctorServicePriceFromPayerSurCounNon(payerGrp,payer,payerTarrif,str,ss[1],patientId,deptDocId,interPatCat);//sudha
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Financial Counselling', 
											message:  'Please Select above all mandatory feilds', 
											timeout:   2000 
										});
										document.getElementById('surNondoctor').value="";
										return false;
									}
								}
		
	function getDoctorServicePriceFromPayerSurCounNon(payerGrp,payer,str,doctorId,epRateType,patientId,docDeptId,interPatCat)	{
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayer&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat;    
			xmlHttp.onreadystatechange	=	matChangedDoctorCCNon;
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
	
	function matChangedDoctorCCNon() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						//addServiceRows(items[i]);
						console.log("-----"+serviceGroup[7]);
						document.getElementById('consultationCharges').value		=	serviceGroup[7];
					i++;
				}
				jQuery.unblockUI();	
			}else{
				//deleteDocPrice();
			//	document.getElementById('consultationfee').value		=	"";
				//alert('Consulting not assigned to Selected Payer Plan');
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			//jQuery.unblockUI();
		}
		totalNonSur();
	}
	function addRemoveSurNon(){
				var payerGrp = document.getElementById('surnonrateType').value;
				if(payerGrp=="Z010"){
					$('.md span').remove();
					$('#title').toggleClass("validate[required]");
					$('#surNonroomEligble').removeClass("validate[required]");
					$('#surNonsumInsured').removeClass("validate[required]");
				}else{
					$('.md span').remove();
					$('.md').append("<span class='mandatory'>*</span>");					
					$('#surNonroomEligble').addClass("validate[required]");
					$('#surNonsumInsured').addClass("validate[required]");
				}
					
	}			
				function resetServiceValuesNonsur(){
					document.getElementById("surNonpatientId").value='';
					document.getElementById("surNonpatientId").readOnly=false;
					document.getElementById("surNonpatientName").value='';
				}
				
				function GetICDValueFromChild(id, purpose, code, desc, p1) {
					document.getElementById('descrip' + p1).value = desc;
					document.getElementById('descId' + p1).value = id;  
				}

		

								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%" border="0">
												<tr >
													<td  width="25%" align="right">Patient ID </td>
													<td  width="25%" ><input type="text" id="surNonpatientId" name="surNonpatientId" style="text-transform:capitalize;"  class="input_field_medium validate[optional,minSize[3],maxSize[40]]" maxlength="40" />
													<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValuesNonsur()"/></td>
													<td width="25%" align=right>Payer<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="surnonrateType"  name="surnonrateType" class="input_field_mdropdown validate[required]" onChange="getPayerPlan(this.value,'surnoncategory');addRemoveSurNon();">
															<option  value="">Select</option>
															<% 	try {
																		Hashtable ht			=	 util.getMsCustomerAccGroupList();
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
													
												</tr>
												<tr >
													<td  width="25%" align=right>Patient Name <span class="mandatory">*</span> </td>
													<td  width="25%"> <input type="text" id="surNonpatientName" name="surNonpatientName" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[120]]" maxlength="120"/>
													<input type="hidden" id="surNonInter" name="surNonInter" /></td>
													<td width="25%" align=right>Payer Category<span class="mandatory">*</span> </td>
													<td width="25%" >
														<select id="surnoncategory"  name="surnoncategory" class="input_field_mdropdown validate[required]" onChange="setTarrifForNonSur(this.value,'surnonsubCategory');">
															<option  value="">Select</option>
															<% 			try {
																		Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
																		ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																		String id				=	""; 
																		String desc				=	"";
																		for(int i=0;i<listOfIds.size();i++) {
																			id 					= 	listOfIds.get(i).toString();
																			desc 				= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>
															<%	
																		}
																	} catch (Exception ex) {
																		ex.printStackTrace();
																	}	%>
														</select>									
													</td>
												</tr>
												<tr >
													<td width="25%" align="right" >Date of Admission<span class="mandatory">*</span></td>
													<td width="25%" ><input type="text" id="surNonadmDate" name="surNonadmDate" class="input_field_medium validate[required] text-input datepicker" type="text" />        </td>
													<td  width="25%" align=right>Payer Sub Category  </td>
														<td width="25%" >
															<select id="surnonsubCategory"  name="surnonsubCategory" class="input_field_mdropdown validate[optional]"  onChange="getTarrifSurnon();">
																<option  value="">Select</option>
																<% 			try {
																			Hashtable ht			=	 util.getPayerInsuranceCompanyList();
																			ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																			String id				=	""; 
																			String desc				=	"";
																			for(int i=0;i<listOfIds.size();i++) {
																				id 					= 	listOfIds.get(i).toString();
																				desc 				= 	ht.get(id).toString();	%>
																				<option value="<%=id%>"> <%=desc%></option>
																<%	
																			}
																		} catch (Exception ex) {
																			ex.printStackTrace();
																		}	%>
															</select>	
															<input type="hidden" maxlength="10" name="payerTarrifsurnon" id="payerTarrifsurnon" class="input_field_small"  value="0110000006"/>																																																												
														</td>
												</tr>	
																<tr >
													
													<td width="25%" class="md" align="right">Room Eligibility<span class="mandatory">*</span></td>
													<td width="25%" ><select id="surNonroomEligble" name="surNonroomEligble" class="input_field_mdropdown validate[optional]">
														<option value="">Select</option>
													<% 			try {	    
																	Hashtable ht		=	util.getRateTypeList();			
																	ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																	Integer id			=	0; 
																	String desc			=	"";
																	if(listOfIds!=null){
																		for(int i=0;i<listOfIds.size();i++) {
																			id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																			desc 			= 	ht.get(id).toString();%>
																				<option value="<%=id%>" > <%=desc%></option>
														<% 								
																		}
																	}
																} catch (Exception e) {
																	e.printStackTrace();
																	} 	%>
																</select>									
														</td>
														<td  width="25%" class="md" align=right>Total Sum Insured <span class="mandatory">*</span></td>
														<td  width="25%"> <input type="text" id="surNonsumInsured" name="surNonsumInsured" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td width="25%" align="right">Room Opted <span class="mandatory">*</span></td>
													<td width="25%" ><select id="surNonroomOpted" name="surNonroomOpted" class="input_field_mdropdown validate[required]" onChange="getPriceNonSur(); changesurNondoctor();">
													<option value="">Select</option>
															</select>
													<td width="25%" align="right" >Room Upgradation</td>
													<td width="25%" ><select id="surNonroomUpgrade" name="surNonroomUpgrade" class="input_field_mdropdown validate[optional]">
														<option value="">Select</option>
															<% 			try {	    
																			Hashtable ht		=	util.getRateTypeList();			
																			ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																			Integer id			=	0; 
																			String desc			=	"";
																			if(listOfIds!=null){
																				for(int i=0;i<listOfIds.size();i++) {
																					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																					desc 			= 	ht.get(id).toString();%>
																					
																						<option value="<%=id%>" > <%=desc%></option>
																<% 								
																				}
																			}
																		} catch (Exception e) {
																			e.printStackTrace();
																			} 	%>
																</select>									</td>
													
												</tr>
												<tr >
													<td width="25%" align="right">Department<span class="mandatory">*</span></td>
														<td>
															<select id="deptIdNonsur" name="deptIdNonsur" class="input_field_medium validate[required]" onchange="getDoctorListForDept(this.value,'surNondoctor')"> 
																<option value="">Select</option>
											<% 					try {
																	Hashtable ht		= 	util.getDepartmentListByCondition();
																	ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																	int id				=	0; 
																	String desc			=	"";
																	if(listOfIds != null) {
																		for(int i=0;i<listOfIds.size();i++) {
																			id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																			desc 		= 	ht.get(id).toString();	%>
																			<option value="<%=id%>"> <%=desc%></option>					 
											<%							}
																	}
																} catch(Exception ex) {
																	ex.printStackTrace();
																} 	%>
															</select>
														</td>
														<td width="25%" align="right">Room Rent</td>
														<td  width="25%"> <input type="text" id="surNonroomRent" name="surNonroomRent" onblur="totalNonSur();"style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],maxSize[8]]"  readOnly /> </td>
													
													
												</tr>
												<tr >
													<td  width="25%" align="right">Admiting Dotor<span class="mandatory">*</span> </td>
													<td>
														<select id="surNondoctor" name="surNondoctor" class="input_field_mdropdown validate[required]" onchange="getDoctorServicePriceSurNon(this.value)" >
															<option value="">Select</option>
													<%		try {
																Hashtable ht		= 	util.getEmployeeList();
																ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																int id				=	0; 
																String desc			=	"";
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
										<%							}
																}
															} catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
														</select>
													</td>
													<td width="25%" align="right">Estimated Days to stay</td>
													<td width="25%" ><input type="text" id="surNonestimateDays" name="surNonestimateDays" onblur="totalNonSur();" class="input_field_medium validate[required,custom[integer],maxSize[15]]" value="1" />     </td>
												</tr>	
												<tr >
													<td  width="25%" align=right>Consultation Fee<span class="mandatory">*</span></td>
													<td  width="25%"> <input type="text" id="consultationCharges" name="consultationCharges" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],maxSize[8]]"/> </td>
													<td  width="25%" align=right>ICU Charges</td>
													<td  width="25%"> <input type="text" id="surNonicuCharges" name="surNonicuCharges" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr>
													<td width="25%" align="right">Addl.Adm.Cost</td>
													<td width="25%" ><input type="text" id="surNonaddAdmFee" name="surNonaddAdmFee" onblur="totalNonSur();"  class="input_field_medium validate[optional,custom[amount]]" maxlength="10" />     </td>
													<td></td>
													<td></td>
												</tr>
												<tr>
													<td  width="25%" align="right">Diagnosis</td>
													<td  width="25%" > <input width="25%" type="button" id="addDiagNonsur" name="addDiagNonsur" value="Add" onclick="addDiagnosisRowsNonsur()"/></td>
												</tr>
												<tr width="100%"id="diagRowNonsur"  style="display:none">
													<td colspan="4">
														<table width="100%" id="diagTblNonsur" border="0">
															<tr class="hder">
																<td width="25%" colspan="1" align="center">Description</td>	
																<td align="left" colspan="1" width="25%">Search</td>	
																<td align="left" colspan="1" width="25%">Delete</td>
															</tr>
														</table>
														<input type="hidden" id="diagTblLengthNonsur" name="diagTblLengthNonsur" value="0"/>								
													</td>
												</tr>
												<tr>
													<td  width="25%"colspan="1" align="right">Procedure/Surgery Name<span class="mandatory">*</span> </td>
													
													<td  width="25%" colspan="3" >
													<input type="text" size="25" class="input_field_medium validate[optional]" name="surnonProc" id="surnonProc"/>
													<input type="hidden" name="surnonProcId"  id="surnonProcId"/>
													<input type="button" id="addsurnonProc" name="addsurnonProc" value="Add" onclick="getServicePriceForOTNonpkg();"/>
													<input type="button" id="serviceResetBtnnon" name="serviceResetBtnnon" value="Clear" onclick="resetServiceValueNonpkg()"/></td>

												</tr>
												<tr width="100%"id="procRowNonsur"  style="display:none">
													<td colspan="4">
														<table width="100%" id="procTblNonsur" border="0">
															<tr class="hder">
																<td width="25%" colspan="1" align="right">Service Name</td>	
																<td align="left" colspan="1" width="25%">Price</td>
																<td align="left" colspan="2" width="25%">Delete</td>
															</tr>
														</table>
														<input type="hidden" id="procTblLengthNonsur" name="procTblLengthNonsur" value="0"/>								
													</td>
												</tr>
												<tr >
													<td  width="25%" align=right>Pharmacy & Consumables </td>
													<td  width="25%"> <input type="text" id="consumableCharge" name="consumableCharge" value="Actuals" readOnly style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>Investigations </td>
													<td  width="25%"> <input type="text" id="invest" name="invest" style="text-transform:capitalize;" value="Actuals" readOnly class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td  width="25%" align=right>DMO Charges(Approxmately)<span class="mandatory">*</span></td>
													<td  width="25%"> <input type="text" id="dmoCharges" name="dmoCharges" value="500" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/></td>
												
													<td  width="25%" align=right>Cross Consultations </td>
													<td  width="25%"> <input type="text" id="cross" name="cross" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												
												<tr >
													<td  width="25%" align=right>Bed side procedures,blood products& etc</td>
													<td  width="25%"> <input type="text" id="bloodProducts" name="bloodProducts" value="Actuals" readOnly style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>OT Charges</td>
													<td  width="25%"> <input type="text" id="otCharges" name="otCharges" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td  width="25%" align=right>POW Charges </td>
													<td  width="25%"> <input type="text" id="powCharges" name="powCharges" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>Surgeon </td>
													<td>
														<select id="surgeon1" name="surgeon1" class="input_field_mdropdown validate[optional]" >
															<option value="">Select</option>
													<%		try {
																Hashtable ht		= 	util.getDoctorList();
																ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																int id				=	0; 
																String desc			=	"";
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
										<%							}
																}
															} catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
														</select>
													</td>
												</tr>
												<tr >
													<td  width="25%" align=right>Surgeon Fee </td>
													<td  width="25%"> <input type="text" id="surgeonFee" name="surgeonFee" onblur="chargePercentage();totalNonSur();""  style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[integer],maxSize[15]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>Anaesthetist charges-30% on surgeon fees</td>
													<td  width="25%"> <input type="text" id="anesthetistCharges" name="anesthetistCharges" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td  width="25%" align=right>Asst.surgeon fee-25% on surgeon fees</td>
													<td  width="25%"> <input type="text" id="asstsurgeonCharge" name="asstsurgeonCharge" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[15]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>High Risk-25% of package cost </td>
													<td  width="25%"> <input type="text" id="risk" name="risk" value=""   style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[30]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td  width="25%" align=right>Seropositive(HIV,HBsAG,HCV) cases-25% of package cost </td>
													<td  width="25%"> <input type="text" id="seroPstv" name="seroPstv" value=""  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[30]]"  maxlength="40"/> </td>
												
													<td  width="25%" align=right>Emergency cases(Between 8PM-7AM).Public Holidays and auspicious days-25% of package cost</td>
													<td  width="25%"> <input type="text" id="emgCases" name="emgCases" value=""  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[30]]"  maxlength="40"/> </td>
												</tr>
												<tr >
													<td  width="25%" align=right>Implants</td>
													<td  width="25%"> <input type="text" id="implantsApprox" name="implantsApprox"  style="text-transform:capitalize;" class="input_field_medium validate[optional]" /> </td>
												
													<td  width="25%" align=right>Estimated Amount <span class="mandatory">*</span> </td>
													<td  width="25%"> <input type="text" id="totalNonSurAmount" name="totalNonSurAmount" onblur="totalNonSur();" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount],minSize[3],maxSize[10]]"  maxlength="10" readOnly /> </td>
												</tr>
												<tr></tr>
												<tr></tr>
												<tr>
													<td colspan="2" width="100%"  align="right" >
														<table >
															<tr width="100%"  align="right">
																<td  align="right">
																	<input type="submit" id="nonSursave" class="addPointerEvents" name="nonSursave" value="Save" onclick="set('saveNonSurCounsel'); " />
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
						</div>
					</div>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="surNonpatientId" name="surNonpatientId"/>
					<input type="hidden" id="surpatientId" name="surpatientId"/>
					<input type="hidden" id="patientId" name="patientId"/>
					<input type="hidden" id="interPatientCategory" name="interPatientCategory"/>
					
				</form>
			</div>
		</div>
	</body>
</html>