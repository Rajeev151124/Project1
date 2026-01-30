		//Added For OP Follow Up  Note
		function getServicesForOPFollowUpNote(epdId,epdType,docId,tatId){
			//alert("anil");
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					//alert(JSON.stringify("==cvn==="+JSON.stringify(data)));
					document.getElementById("laboratory").value = "";
			document.getElementById("laboratoryPP").innerHTML = "";
			document.getElementById("radiology").value = "";
			document.getElementById("radiologyPP").innerHTML = "";
			document.getElementById("followUpAdvice").value = "";
			document.getElementById("followUpAdvicePP").innerHTML = "";
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="ClinicalRecord"){
									//addRowToServicesTablePP(data);
								}
							});
						}else{
							$.each(data.Messages, function(i,data){
								//if(data.capturedFrom=="OPFollowUpNote"){//Displaying only services which is ordered from OP FOLLOW UP NOte
									if(data.serMatGrpId=="38"){
										if(document.getElementById('radiology').value==""){
											document.getElementById('radiology').value=data.serName;
											document.getElementById('radiologyPP').innerHTML=data.serName;
										}else{
											document.getElementById('radiology').value = document.getElementById('radiology').value+"\n"+data.serName;
											document.getElementById('radiologyPP').innerHTML = document.getElementById('radiologyPP').innerHTML+"\n"+data.serName;
										}
									}else{
										if(document.getElementById('laboratory').value==""){
											document.getElementById('laboratory').value=data.serName;
											document.getElementById('laboratoryPP').innerHTML=data.serName;
										}else{
											document.getElementById('laboratory').value = document.getElementById('laboratory').value+"\n"+data.serName;
											document.getElementById('laboratoryPP').innerHTML = document.getElementById('laboratoryPP').innerHTML+"\n"+data.serName;
										}
									}
								//}
							});
						}
					}/*else{
						alert('laboratoryRow');
						document.getElementById('laboratoryRow').style="display:none";
						document.getElementById('radiologyRow').style="display:none";
					}*/
				}
			});
		}
		/* function getRecommendationsForOPFollowUpNote(epdId,epdType,docId,tatId){
			document.getElementById('recommendations').value		=	"";
			document.getElementById('recommendationsPP').innerHTML	=	"";
				document.getElementById('admissionDetails').value		=	"";
			document.getElementById('admissionDetailsPP').innerHTML	=	"";
			document.getElementById('admissionDetailsPP').innerHTML	=	"";
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getRecommendationsForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					
			document.getElementById('admissionDetailsPP').innerHTML	=	"";
			
						document.getElementById("recommendations").value = "";
			document.getElementById("recommendationsPP").innerHTML = "";
					//console.log(JSON.stringify(data));
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="ClinicalRecord"){
									//addRowToServicesTablePP(data);
								}
							});
						}else{
							var abc=data.Messages.length
						
							$.each(data.Messages, function(i,data){
								//if(data.capturedFrom=="OPFollowUpNote"){
									if(document.getElementById('recommendations').value==""){
										document.getElementById('recommendations').value=data.recommendations;
										document.getElementById('recommendationsPP').innerHTML=data.recommendations;
									}else{
										document.getElementById('recommendations').value = document.getElementById('recommendations').value+"\n"+data.recommendations;
										document.getElementById('recommendationsPP').innerHTML = document.getElementById('recommendationsPP').innerHTML+"\n"+data.recommendations;
									}
									
									if(document.getElementById('admissionDetails').value ==""){
										//alert("12=="+data.admissionDetails);
									if(data.admissionDetails =="" ){
									//alert("data ");	
									}else{
										//alert("no data ");
									
									if(data.admissionDetails =="ward"){
										document.getElementById('admissionDetailsPP').innerHTML = document.getElementById('admissionDetailsPP').innerHTML+"\n"+data.admissionDetails+" / "+data.genderData;;
									}else{
										document.getElementById('admissionDetailsPP').innerHTML = document.getElementById('admissionDetailsPP').innerHTML+"\n"+data.admissionDetails;
									}
									}
									}else{
									document.getElementById('admissionDetailsPP').innerHTML = document.getElementById('admissionDetailsPP').innerHTML+"\n"+data.admissionDetails+data.genderData;
									
									}
								
								
							});
								
						}
					}
				}
			});
		} */
		function getRecommendationsForOPFollowUpNote(epdId,epdType,docId,tatId){
			document.getElementById('recommendations').value		=	"";
			document.getElementById('recommendationsPP').innerHTML	=	"";
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getRecommendationsForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="ClinicalRecord"){
									//addRowToServicesTablePP(data);
								}
							});
						}else{
							$.each(data.Messages, function(i,data){
								//if(data.capturedFrom=="OPFollowUpNote"){
									if(document.getElementById('recommendations').value==""){
										document.getElementById('recommendations').value=data.recommendations;
										document.getElementById('recommendationsPP').innerHTML=data.recommendations;
									}else{
										document.getElementById('recommendations').value = document.getElementById('recommendations').value+"\n"+data.recommendations;
										document.getElementById('recommendationsPP').innerHTML = document.getElementById('recommendationsPP').innerHTML+"\n"+data.recommendations;
									}
								//}
							});
						}
					}
				}
			});
		}
		
		function getOpdDrugsForOPFollowUpNote(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getOpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					document.getElementById("medications").value = "";
			document.getElementById("medicationsPP").innerHTML = "";
					if(data.Messages.length){ 
						$.each(data.Messages, function(i,data){
							//if(data.captureFrom=="OPFollowUpNote"){//Displaying medication orders which is ordered from OP FOLLOW UP NOte
								var str = "";
								if(data.opdDrgDosage == "ADVBYDOC"){
									str		=	data.opdDrgName +"\n"+data.opdDrgDesc+".";
								}else{
									var DrgDosageQuan	=	"";
									var drgDurationUOM	=	"";
									var opdDrgDosage	=	"";
									var opdDrgInst  	=	"";
									if(data.opdDrgDosageQuan=="1"){
										DrgDosageQuan	=	"One";
										}else if(data.opdDrgDosageQuan	==	"2"){
											DrgDosageQuan	=	"Two";
										}else if(data.opdDrgDosageQuan	==	"3"){
											DrgDosageQuan	=	"Three";
										}else if(data.opdDrgDosageQuan	==	"4"){
											DrgDosageQuan	=	"Four";
										}else if(data.opdDrgDosageQuan	==	"5"){
											DrgDosageQuan	=	"Five";
										}else if(data.opdDrgDosageQuan	==	"0.5"){
											DrgDosageQuan	=	"Half";
										}
										if(data.opdDrgDuration=="1"){
											if(data.opdDrgDurationUOM=="Day(s)"){
												drgDurationUOM	=	"Day.";
											}else if(data.opdDrgDurationUOM=="Week(s)"){
												drgDurationUOM	=	"Week.";
											}else if(data.opdDrgDurationUOM=="Month(s)"){
												drgDurationUOM	=	"Month.";
											}else if(data.opdDrgDurationUOM=="Year(s)"){
												drgDurationUOM	=	"Year.";
											}
										}else{
											if(data.opdDrgDurationUOM=="Day(s)"){
												drgDurationUOM	=	"Days.";
											}else if(data.opdDrgDurationUOM=="Week(s)"){
												drgDurationUOM	=	"Weeks.";
											}else if(data.opdDrgDurationUOM=="Month(s)"){
												drgDurationUOM	=	"Months.";
											}else if(data.opdDrgDurationUOM=="Year(s)"){
												drgDurationUOM	=	"Years.";
											}		
										}
										if(data.opdDrgDosageDesc!=null){
											if(data.opdDrgDosageDesc=="OD"){
												opdDrgDosage	=	"One time a day";
											}else if(data.opdDrgDosageDesc=="BD"){
												opdDrgDosage	=	"Two times a day";
											}else if(data.opdDrgDosageDesc=="TD"){
												opdDrgDosage	=	"Three times a day";
											}else if(data.opdDrgDosageDesc=="QD"){
												opdDrgDosage	=	"Four times a day";
											}else if(data.opdDrgDosageDesc=="SOS"){
												opdDrgDosage	=	"As needed";
											}else if(data.opdDrgDosageDesc=="STAT"){
												opdDrgDosage	=	"STAT";
											}else if(data.opdDrgDosageDesc=="HS"){
												opdDrgDosage	=	"at Bed time";
											}
										}
										if(data.formOfDosageDesc!=null){
											if(data.formOfDosageDesc=="Capsule"){
												var Capsule	=	"";
												if(DrgDosageQuan=="One" || DrgDosageQuan=="Half"){
													Capsule	=	"Capsule";
												}else{
													Capsule	=	"Capsules";
												}
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+DrgDosageQuan+"  "+Capsule+"  "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+DrgDosageQuan+"  "+Capsule+"  "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+"  for "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+". ";
												}
											}else if(data.formOfDosageDesc=="CRM"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+opdDrgDosage+" "+data.opdDrgDesc+" "+data.opdDrgInst+"."; 
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Drops"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for  "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Gel"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}
											}else if(data.formOfDosageDesc=="Granule"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+data.opdDrgDesc+"  "+opdDrgDosage+" for  "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}
											}else if(data.formOfDosageDesc=="Inhaler"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Injection"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+"  for "+data.opdDrgDuration+"  "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Kit"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="OINT"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="LOTN"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Paint"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Patch"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="PESSARIES"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="PFS"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+"  for "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Powder"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for  "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Resp"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Rotacap"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"   "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"   "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Solution"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Spray"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Suppository"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Suspension"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+" "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+data.opdDrgRoute+" "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Syrup"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+data.opdDrgRoute+"  "+opdDrgDosage+" "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+data.opdDrgRoute+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="Tablet"){
												var tab	=	"";
												if(DrgDosageQuan=="One" || DrgDosageQuan=="Half"){
													tab	=	"Tablet"
												}else{
													tab	=	"Tablets";
												}
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+DrgDosageQuan+"  "+tab+" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+DrgDosageQuan+"  "+tab+" "+data.opdDrgRoute+"  "+opdDrgDosage+"  "+data.opdDrgDesc+"  for "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="DEV"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName+" "+opdDrgDosage+" "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName+" "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="INF"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else if(data.formOfDosageDesc=="LOTN"){
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}else{
												if(data.opdDrgDosageDesc=="STAT"){
													str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
												}else{
													str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
												}	
											}
										}else{
											if(data.opdDrgDosageDesc=="STAT"){
												str		=	data.opdDrgName +" "+opdDrgDosage+"  "+data.opdDrgDesc+" "+data.opdDrgInst+".";
											}else{
												str		=	data.opdDrgName +" "+data.opdDrgDesc+"  "+opdDrgDosage+" for   "+data.opdDrgDuration+" "+drgDurationUOM+" "+data.opdDrgInst+".";
											}
										}
								}
								if(document.getElementById('medications').value==""){
									document.getElementById('medications').value=str;
									document.getElementById('medicationsPP').innerHTML=str;
								}else{
									
									document.getElementById('medications').value = document.getElementById('medications').value+"\n"+str;
									document.getElementById('medicationsPP').innerHTML = document.getElementById('medicationsPP').innerHTML+"<br>"+str;;
									//console.log("check==="+document.getElementById('medicationsPP').innerHTML);
								}
							//}
						});
					}/*else{
						document.getElementById('medicationsRow').style="display:none";
					} */
				}
			});
		}
		function getFollowUpAdviceForOPFollowUpNote(epdId,epdType,docId,tatId){ 
		if(document.getElementById("nextAppointmentTableLengthPP").value>0){
			$("#nextAppointmentTablePP tr").remove();
			document.getElementById("nextAppointmentTableLengthPP").value=0;
		}
		   $.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getFollowUpAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){ 
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.followupAdvice==""){
								if(data.nextAppointmentDate!=""){
									
									addRowToNextAppointmentDateTableOPFollowUPNote(data);
								}
							}else{
								if(document.getElementById('followUpAdvice').value==""){
									document.getElementById('followUpAdvice').value=data.followupAdvice;
									document.getElementById('followUpAdvicePP').innerHTML=data.followupAdvice;
								}else{
									document.getElementById('followUpAdvice').value = document.getElementById('followUpAdvice').value+"\n"+data.followupAdvice;
									document.getElementById('followUpAdvicePP').innerHTML = document.getElementById('followUpAdvicePP').innerHTML+"\n"+data.followupAdvice;
								}
							}
						});
					}/* else{
						document.getElementById('followUpAdviceRow').style="display:none";
					} */
				}
			});
		}
		function getScheduleDetailsOfPatientOPFollowUpNote(patVal,tatId){
			if(document.getElementById("appointmentTableLengthPP").value!="" && document.getElementById("appointmentTableLengthPP").value>0){
				$("#appointmentTablePP tr").remove();
				document.getElementById("appointmentTableLengthPP").value=0;
			}
			 //alert("after the appoinment1");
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
											addRowAppointmentDetailsOPFollowUPNote(scheData)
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
	
		function addRowAppointmentDetailsOPFollowUPNote(scheData) {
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
		function addRowToNextAppointmentDateTableOPFollowUPNote(data){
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
		//Added For Previous Consultant Note
		/*function getPrevEncounterDetails(patId,consDocDeptId,docId,epdId){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getPrevEncounterDetails&patientId="+patId+"&consDocDeptId="+consDocDeptId+"&consDocId="+docId+"&currentEncounterId="+epdId,
				dataType:"json",
				success: function(data){
					if(data.encounterDetails.length){
						$.each(data.encounterDetails, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToChiefComplaintPP(data);
								}
							}else{
								addRowToChiefComplaintPP(data);
							}
						});
					}else{
						document.getElementById('ccRow').style="display:none";
					}
					if(chiefCount==0){
						document.getElementById('ccRow').style="display:none";
					}
				}
			});
		}*/
		function getSignOffTime(epdId,tatId){
			$.ajax({
				type: "get",
				url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+epdId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.doctorDetails.length){
						$.each(data.doctorDetails, function(i,data){
							document.getElementById("noteSignOftimePrt").innerHTML		=	data.signOffDate;
							document.getElementById("noteSignOfUserPrt").innerHTML	=	data.doctorFullName;
							document.getElementById('attndDoc1').innerHTML 			= 	data.doctorFullName;
							if(data.tatDoctorFullName!=""){
								document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
								document.getElementById('attndDoc').innerHTML = data.tatDoctorFullName;
								document.getElementById('attndDocDept').innerHTML = data.tatDocDeptDesc;
							}
						});
					}
				}
			});	
		}
		function getChiefComplaintsForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			//document.getElementById('chief').innerHTML = "";
			//alert('Sandy');
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToChiefComplaintPP(data);
								}
							}else{
								addRowToChiefComplaintPP(data);
							}
						});
					}else{
						document.getElementById('ccRow').style="display:none";
					}
					if(chiefCount==0){
						document.getElementById('ccRow').style="display:none";
					}
				}
			});
		}
		function addRowToChiefComplaintPP(data){
			if(chiefCount==0){
				chiefComplaints = data.ccName+" "+data.ccDesc;
				chiefCount = 1;
			}else{
				chiefComplaints = chiefComplaints+"</br>"+data.ccName+""+data.ccDesc;
			}
			document.getElementById('chief').innerHTML = chiefComplaints;
		}
		function getPatHistPresentIllnessForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToPatHistoryIllnessPP(data);
							}
						});
					}else{
						document.getElementById('illRow').style="display:none";
					}
					if(historyIllCount==0){
						document.getElementById('illRow').style="display:none";
					}
				}
			});
		}
		function addRowToPatHistoryIllnessPP(data){
			if(historyIllCount==0){
				historyIllNess = data.illnessDesc;
				historyIllCount = 1;
			}else{
				historyIllNess = historyIllNess+"</br>"+data.illnessDesc;
			}
			document.getElementById('presentIllness').innerHTML = historyIllNess;
		}
		//Pain Score
		function getPatPainScoreForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToPatPainScorePP(data);
							}
						});
					}else{
						document.getElementById('painScoreRow').style="display:none";
					}
					if(painScoreCount==0){
						document.getElementById('painScoreRow').style="display:none";
					}
				}
			});
		}
		function addRowToPatPainScorePP(data){
			if(painScoreCount==0){
				painScore = data.painScoreValue+":-"+data.painScoreRemarks;
				painScoreCount = 1;
			}else{
				painScore = painScore+"</br>"+data.painScoreValue+":-"+data.painScoreRemarks;
			}
			document.getElementById('painScore1').innerHTML = painScore;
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
						document.getElementById('allergiesRow').style="display:none";
					}
				}
			});
			
		}
		function addRowToPatAllergiesForPP(data){
			if(allergiesCount==0){
				allergies = data.allergy+"-"+data.allergen+"-"+data.reaction;
				allergiesCount = 1;
			}else{
				allergies = allergies+"</br>"+data.allergy+"-"+data.allergen+"-"+data.reaction;
			}
			document.getElementById('allergies').innerHTML = allergies;
		}
		function getSurgicalHistoryForPP(epdId,epdType,tatId){
			var medFlag	=	"0";
			var surFlag	=	"0";
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
									}
								}else{
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}
								
							}
						});
					}else{
						document.getElementById('surgRow').style="display:none";
						document.getElementById('medicalRow').style="display:none";
					}
					if(medFlag	==	"0"){
						document.getElementById('medicalRow').style="display:none";
					}if(surFlag	==	"0"){
						document.getElementById('surgRow').style="display:none";
					}
				}
			});
		}
		function addRowToSurgicalHistoryTblPP(data){
			if(surCount==0){
				surgicalHistory = data.surHistDesc;
				surCount = 1;
			}else{
				surgicalHistory = surgicalHistory+"</br>"+data.surHistDesc;
			}
			document.getElementById('surgical').innerHTML = surgicalHistory;
		}
		function addRowToMedicalHistoryTblPP(data){
			if(medCount==0){
				medicalHistory = data.surHistDesc;
				medCount = 1;
			}else{
				medicalHistory = medicalHistory+"</br>"+data.surHistDesc;
			}
			document.getElementById('medical').innerHTML = medicalHistory;
		}
		function getImmunizationForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
						document.getElementById('immunRow').style="display:none";
					}
					if(immunizationCount==0){
						document.getElementById('immunRow').style="display:none";
					}
				}
			});
		}
		function addRowToImmunizationTblPP(data){
			if(immunizationCount==0){
				immunization = data.patImmunDesc;
				immunizationCount = 1;
			}else{
				immunization = immunization+"</br>"+data.patImmunDesc;
			}
			document.getElementById('immunTbl').innerHTML = immunization;
		}
		function getFamilyHistoryForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToFamilyHistoryTblPP(data);
							}
						});
					}else{
						document.getElementById('famRow').style="display:none";
					}
					if(familyHistCount==0){
						document.getElementById('famRow').style="display:none";
					}
				}
			});
		}
		function addRowToFamilyHistoryTblPP(data){
			if(familyHistCount==0){
				familyHistory = data.famHistDesc;
				familyHistCount = 1;
			}else{
				familyHistory = familyHistory+"</br>"+data.famHistDesc;
			}
			document.getElementById('fHistoryData').innerHTML = familyHistory;
		}
		//Personal History
		function getPersonalHistoryForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToPersonalHistoryTblPP(data);
							}
						});
					}else{
						document.getElementById('persRow').style="display:none";
					}
					if(personalHistCount==0){
						document.getElementById('persRow').style="display:none";
					}
				}
			});
		}
		function addRowToPersonalHistoryTblPP(data){
			if(personalHistCount==0){
				if(data.persHistory=="Others"){
					personalHistory = data.histDesc;
				}else{
					personalHistory = data.persHistory+":"+data.histDesc;
				}
				personalHistCount = 1;
			}else{
				if(data.persHistory=="Others"){
					personalHistory = personalHistory+"</br>"+data.histDesc;
				}else{
					personalHistory = personalHistory+"</br>"+data.persHistory+":"+data.histDesc;
				}
			}
			document.getElementById('pHistoryData').innerHTML = personalHistory;
		}
		//Medication History
		function getMedicationHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToMedicationTblPP(data);
							}
						});
					}else{
						document.getElementById('medRow').style="display:none";
					}
					if(medicationCount==0){
						document.getElementById('medRow').style="display:none";
					}
				}
			});
		}
		function addRowToMedicationTblPP(data){
			if(medicationCount==0){
				medication = data.medHistDesc;
				medicationCount = 1;
			}else{
				medication = medication+"</br>"+data.medHistDesc;
			}
			document.getElementById('medctnHistoryData').innerHTML = medication;
		}
		function getOccupationalHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToOccupationTblPP(data);
							}
						});
					}else{
						document.getElementById('occupRow').style="display:none";
					}
					if(occupationCount==0){
						document.getElementById('occupRow').style="display:none";
					}
				}
			});
		}
		function addRowToOccupationTblPP(data){
			if(occupationCount==0){
				occupation = data.occupDesc;
				occupationCount = 1;
			}else{
				occupation = occupation+"</br>"+data.occupDesc;
			}
			document.getElementById('oHistory').innerHTML = occupation;
		}
		function getMenstrualHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToMenstrualTablePP(data);
							}
						});
					}else{
						document.getElementById('menstRow').style="display:none";
					}
					var mlastRow3=document.getElementById('menstrualTblPP').rows.length;
					if(mlastRow3==0){
						document.getElementById('menstRow').style="display:none";
					}
				}
			});
		}
		function addRowToMenstrualTablePP(data){
			if(data.menstHistory == 1008){
				document.getElementById('othersMenstrualTbl').style.display="table";
				document.getElementById('normalMenstrualTbl').style.display="none";
				menstrual = data.menstHistoryDesc;
				document.getElementById('othersMenstrualTblPP').innerHTML = menstrual;
			}else{
				document.getElementById('normalMenstrualTbl').style.display="table";
				document.getElementById('othersMenstrualTbl').style.display="none";
				var mlastRow=document.getElementById('menstrualTblPP').rows.length-1;
				var tbl = document.getElementById('menstrualTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.style="display:none";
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
					cell12.style="display:none";
					var iteration = 1;
					var row = tbl.insertRow(1);
				}
				mlastRow=0;
				document.getElementById('menstrualTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'menHistCheckPP' + iteration;
					el0.id 		= 	'menHistCheckPP' + iteration;
					el0.style 	= 	'display:none';
					el0.checked	=	false;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="menHistPP"+iteration;
					el1.name="menHistPP"+iteration;
					var textNode = document.createTextNode(data.menstHistory);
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
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToObstetricHistTablePP(data);
							}
						});
					}else{
						document.getElementById('obsRow').style="display:none";
					}
					var mlastRow2=document.getElementById('obstetricTblPP').rows.length;
					if(mlastRow2==0){
						document.getElementById('obsRow').style="display:none";
					}
				}
			});
		}
		function addRowToObstetricHistTablePP(data){
			if(data.obsHistory=="Others"){
				document.getElementById('othersObstetricTbl').style.display="table";
				document.getElementById('normalObstetricTbl').style.display="none";
				obstetric = data.obsHistDesc;
				document.getElementById('othersObstHistory').innerHTML = obstetric;
			}else{
				document.getElementById('normalObstetricTbl').style.display="table";
				document.getElementById('othersObstetricTbl').style.display="none";
				var mlastRow=document.getElementById('obstetricTblPP').rows.length-1;
				var tbl = document.getElementById('obstetricTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.style	=	'display:none';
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
				document.getElementById('obstetricTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'obsHistCheckPP' + iteration;
					el0.id 		= 	'obsHistCheckPP' + iteration;
					el0.checked	=	false;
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
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToChildBirthTablePP(data);
							}
						});
					}else{
						document.getElementById('childRow').style="display:none";
					}
					var mlastRow1=document.getElementById('birthTblPP').rows.length;
					if(mlastRow1){
						document.getElementById('childRow').style="display:none";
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
			if(mlastRow==-1) {
				var cell2 = row.insertCell(0);
				var textNode = document.createTextNode('Month / Year');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(1);
				var textNode = document.createTextNode('Method of delivery');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode('Baby Gender');
				cell4.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('birthTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --1
				var cell1 = row.insertCell(0);
				var el1=document.createElement("div");
				el1.id="birthMnthYrPP"+iteration;
				el1.name="birthMnthYrPP"+iteration;
				var textNode = document.createTextNode(data.chldMnthYear);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2=document.createElement("div");
				el2.id="birthDelMthdPP"+iteration;
				el2.name="birthDelMthdPP"+iteration;
				var textNode = document.createTextNode(data.mthdOfDel);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(2);
				var el3=document.createElement("div");
				el3.id="babyGndrPP"+iteration;
				el3.name="babyGndrPP"+iteration;
				var textNode = document.createTextNode(data.babyGender);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
			}
		}
		//niharika starts here
		function getReferralConsultantPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getReferralConsultant&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addReferralConsultantPP(data);
						});
					}else{
						document.getElementById('referralConsultantPP').style="display:none";
					}
				}
			});
		}
		//niharika ends here
		function getVitalsForPP(epdId,epdType){
			var patId = document.getElementById("patientID").value;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getVitalsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToVitalsTable(data);
						});
					}else{
						document.getElementById('vitalsRow').style="display:none";
					}
				}
			});
		}
		function addRowToVitalsTable(data){
			var tbl = document.getElementById('vitalsTable');
			var cellRowCount	=	0;
			if(data.tempc!="" && document.getElementById("vitTempPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell1 = row.insertCell(parseInt(0));//cellRowCount
				var xx	=	data.tempc*1.8+32+ " F";
				//var textNode = document.createTextNode('Temperature'+' :'+xx);
				document.getElementById("vitTempPP1").innerHTML=Math.round(xx, 3);;
				//cell1.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.heart!="" && document.getElementById("vitPulseRatePP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Pulse Rate'+' :'+data.heart+ '/Min');
				document.getElementById("vitPulseRatePP1").innerHTML=data.heart+ '/Min';
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}

			if(data.resp!="" && document.getElementById("vitRespPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Resp. Rate'+' :'+data.resp+ "/Min");
				document.getElementById("vitRespPP1").innerHTML=data.resp+ "/Min";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if((data.bps!="" || data.bpd!="") && document.getElementById("vitBpPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('BP'+' :'+data.bps+'/'+data.bpd+ " mmhg");
				document.getElementById("vitBpPP1").innerHTML=data.bps+'/'+data.bpd+ " mmhg";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.spo!="" && document.getElementById("vitSpo2PP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('SPO2'+' :'+data.spo+"%");
				document.getElementById("vitSpo2PP1").innerHTML=data.spo+"%";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.weight!="" && document.getElementById("vitWeightPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Weight'+' :'+data.weight+" Kgs");
				document.getElementById("vitWeightPP1").innerHTML=data.weight+" Kgs";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.height!="" && document.getElementById("vitHeightPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Height'+' :'+data.height+" Cms");
				document.getElementById("vitHeightPP1").innerHTML=data.height+" Cms";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.bmi!="" && document.getElementById("bmiVitPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('BMI'+' :'+data.bmi);
				document.getElementById("bmiVitPP1").innerHTML=data.bmi
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
		}
		function getROSForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToROSTablePP(data);
							}
						});
					}else{
						document.getElementById('rosRow').style="display:none";
					}
					if(rosCount==0){
						document.getElementById('rosRow').style="display:none";
					}
				}
			});
		}
		function addRowToROSTablePP(data){
			var tbl = document.getElementById('ros');
			var row = tbl.insertRow(rosCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.width="25%";
			cell1.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(data.rosName);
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
			var textNode = document.createTextNode(data.rosDesc);
			cell02.appendChild(textNode);
			
			rosCount=rosCount+1;
		}
		function getGenExaminationForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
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
								}
							}else{
								addRowToGenExaminationTablePP(data);
							}
						});
					}else{
						document.getElementById('genExamRow').style="display:none";
					}
					if(genExamCount==0){
						document.getElementById('genExamRow').style="display:none";
					}
				}
			});
		}
		function addRowToGenExaminationTablePP(data){
			var tbl = document.getElementById('genExamination');
			var row = tbl.insertRow(genExamCount);
			$(row).addClass('prntNml');
			
			var cell01 = row.insertCell(0);
			cell01.width="25%";
			cell01.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(data.genExamName);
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
			var textNode = document.createTextNode(data.genExamDesc);
			cell1.appendChild(textNode);
			
			genExamCount=genExamCount+1;
		}
		function getDiagnosisForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="" || data.capturedFrom=="ClinicalRecord"){
									if(data.diagType=='Final'){
										if(time!=""){
											if(data.signOff=="1"){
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
							$.each(data.Messages, function(i,data){
								if(data.diagType=='Final'){
									if(time!=""){
										if(data.signOff=="1"){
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
					if(pdCount==0){
						document.getElementById('pdRow').style="display:none";
					}
					if(fdCount==0){
						document.getElementById('fdRow').style="display:none";
					}
					if(pdCount==0 && fdCount==0){
						document.getElementById('impressionRow').style="display:none";
					}
				}
			});
		}
		function addRowToProvDiagnosisTablePP(data){
			var tbl = document.getElementById('pDiagnosis');
			var row = tbl.insertRow(pdCount);
			$(row).addClass('prntNml');
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.icdId!=""){
				str	=	data.icdId+": ";
			}
			var textNode = document.createTextNode(str+data.diagDesc);
			cell3.appendChild(textNode);
			pdCount=pdCount+1;
		}
		
		function addRowToFinalDiagnosisTablePP(data){
			var tbl = document.getElementById('fDiagnosis');
			var row = tbl.insertRow(fdCount);
			$(row).addClass('prntNml');
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.icdId!=""){
				str	=	data.icdId+": ";
			}
			var textNode = document.createTextNode(str+data.diagDesc);
			cell3.appendChild(textNode);
			fdCount=fdCount+1;
		}
		//Services
		function getServicesForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="ClinicalRecord"){
									addRowToServicesTablePP(data);
								}
							});
						}else{
							$.each(data.Messages, function(i,data){
								addRowToServicesTablePP(data);
							});
						}
					}else{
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
				}
			});
		}
		function addRowToServicesTablePP(data){
			if(data.serMatGrpId=="29"){
				if(l==0){
					labServ = data.serName;
					l=1;
				}else{
					labServ = labServ+"</br>"+data.serName;
				}
				document.getElementById('laboratoryTbl').innerHTML = labServ;
			}else if(data.serMatGrpId=="38"){
				if(r==0){
					radServ = data.serName;
					r=1;
				}else{
					radServ = radServ+"</br>"+data.serName;
				}
				document.getElementById('radiologyTbl').innerHTML = radServ;
			}else{
				if(o==0){
					otherServ = data.serName;
					o=1;
				}else{
					otherServ = otherServ+"</br>"+data.serName;
				}
				document.getElementById('othersTbl').innerHTML = otherServ;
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
					}else{
						document.getElementById('drugsRow').style="display:none";
					} 
				}
			});
		}
		function addRowToOPDDrugsTablePP(data){
			var tbl = document.getElementById('drugsTable');
			var row = tbl.insertRow(drugsCount);
			$(row).addClass('prntNml');
			var str = "";
			
			drugsCount=drugsCount+1;
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			
			if(data.opdDrgDosage == "ADVBYDOC"){
				str		=	data.opdDrgName +" "+data.opdDrgDesc;
			}else{
				str		=	data.opdDrgDosageQuan+" Dose(s) "+data.opdDrgDosage+" time(s) *  "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
				str		=	data.opdDrgName +" "+str+" "+data.opdDrgDesc;
			}
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(str);
			cell1.appendChild(textNode);
		}
		function getIpdDrugsForPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToIpdDrugsTablePP(data);
						});
					}else{
						document.getElementById('drugsRow').style="display:none";
					}  
				}
			});
		}
		function addRowToIpdDrugsTablePP(data){
			var tbl = document.getElementById('drugsTable');
			var row = tbl.insertRow(drugsCount);
			var str1 = "";
			$(row).addClass('prntNml');
			
			drugsCount=drugsCount+1;
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			var str1	=	data.ipdDrgDosageQuan+" Tab(s) "+data.ipdDrgDosage+" time(s) *  "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
			str1		=	data.ipdDrgName +" "+str1;
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(str1);
			cell1.appendChild(textNode);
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
						document.getElementById('genInstRow').style="display:none";
					} 
				}
			});
		}
		function addRowToGenInstructTablePP(data){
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
			cell1.style.verticalAlign='top';
			var textNode = document.createTextNode(data.genInst);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.genInstDesc);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(data.genInstStrtDate);
			cell3.appendChild(textNode);
			
			genInstCount=genInstCount+1;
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
						document.getElementById('procRow').style="display:none";
					}
				}
			});
		} 
		function addRowToProcedureTablePP(data){
			var tbl = document.getElementById('procTable');
			var row = tbl.insertRow(procCount);
			$(row).addClass('prntNml');
			var cell2 = row.insertCell(0);
			cell2.style.verticalAlign='top';
			cell2.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.cptCode!=""){
				str	=	data.cptCode+": ";
			}
			var textNode = document.createTextNode(str+data.procDesc);
			cell2.appendChild(textNode);
			
			procCount=procCount+1;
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
						document.getElementById('refRow').style="display:none";
					}
				}
			});
		}
		function addRowToReffernceTablePP(data){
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
			var textNode = document.createTextNode(data.frmSpeciality);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(data.frmDocName);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(data.toSpeciality);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(data.toDocName);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.reffNotes);
			cell2.appendChild(textNode);
			
			reffCount=reffCount+1;
		}
		function getScheduleDetailsOfPatientPP(patVal,tatId){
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
									}else{
										document.getElementById('appRow').style="display:none";
									}
								}
							});	
						});
					}
				}
			});
		}
		function addRowAppointmentDetailsPP(scheData) {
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
			var textNode = document.createTextNode(scheData.scheId);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(scheData.PatId);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(scheData.scheDate);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(scheData.scFromtime);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			var textNode = document.createTextNode(scheData.scTotime);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(5);
			var textNode = document.createTextNode(scheData.docName);
			cell2.appendChild(textNode);
			
			appointmentCount=appointmentCount+1;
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
								document.getElementById('phyAdviceRow').style="table-row";
								addRowToPhysicianAdvTablePP(data);
							}
							if(data.isAdmAdvice==1){
								document.getElementById('admissionAdviceRow').style="table-row";
								addRowToAdmissionAdviceTablePP(data);
							}
						});
					}else{
						document.getElementById('phyAdviceRow').style="display:none";
						document.getElementById('admissionAdviceRow').style="display:none";
					}
				}
			});
		} 
		function addRowToPhysicianAdvTablePP(data){
			var tbl = document.getElementById('phyAdviceTable');
			var row = tbl.insertRow(physicianAdvCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.advice);
			cell1.appendChild(textNode);
			
			physicianAdvCount=physicianAdvCount+1;
		}
		//Admission advice
		function addRowToAdmissionAdviceTablePP(data){
			var tbl = document.getElementById('admissionAdviceTable');
			var row = tbl.insertRow(admissionAdvCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.admissionAdvice);
			cell1.appendChild(textNode);
			
			admissionAdvCount=admissionAdvCount+1;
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
						document.getElementById('pendingInvestRow').style="display:none";
					}
				}
			});
		}
		function addRowToPendingInvestigationTablePP(data){
			var tbl = document.getElementById('pendingInvestTable');
			var row = tbl.insertRow(pendingInvestCount);
			$(row).addClass('prntNml');
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.PendingInvestigations);
			cell1.appendChild(textNode);
			pendingInvestCount=pendingInvestCount+1;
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
						if(nextAppointmentCount==0){
							document.getElementById('nextAppRow').style="display:none";
						}
					}else{
						document.getElementById('followUPAdviceRow').style="display:none";
						document.getElementById('nextAppRow').style="display:none";
					}
				}
			});
		}
		
		function addRowToNextAppointmentDateTablePP(data){
			if(appointmentCount==0){
				document.getElementById('nextAppointmentDate').innerHTML	=	data.nextAppointmentDate;
				nextAppointmentCount	=	nextAppointmentCount+1;
			}
			
		}
		
		function addRowToFollowUpAdviceTablePP(data){
			var tbl = document.getElementById('followupAdivceTable');
			var row = tbl.insertRow(followupAdviceCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.followupAdvice);
			cell1.appendChild(textNode);
			
			followupAdviceCount=followupAdviceCount+1;
		}
		
		//delete option start here
			 function treatmentHistoryLen(event) {				 
										var index= event;
										document.getElementById('ccdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ccdel' + index).onclick			=	function(){treatmentHistoryLen(index)};
													},
													Yes: function () {
														var tbl 		= 	document.getElementById('treatmentHistory');
														var length  	= 	tbl.rows.length;
														if(length>0){
															var ccPkId		=	document.getElementById('treatmentHistoryId'+index).value;
															if(ccPkId!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=TreatmentHistoryTbl&column=treatmentHistoryId&id="+ccPkId,
																	success: function(data){ }
																});
															}
															document.getElementById("treatmentHistory").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('drugName'+i).id			=	'drugName' + j;
																	document.getElementById('drugName'+j).name			=	'drugName' + j;

																	document.getElementById('freQuency'+i).id			=	'freQuency' + j;
																	document.getElementById('freQuency'+j).name			=	'freQuency' + j;

																	document.getElementById('lastDoseTaken'+i).id			=	'lastDoseTaken' + j;
																	document.getElementById('lastDoseTaken'+j).name			=	'lastDoseTaken' + j;

																	document.getElementById('ccdel'+i).id			=	'ccdel' + j;
																	document.getElementById('ccdel'+j).name			=	'ccdel' + j;

																	document.getElementById('treatmentHistoryId'+i).id			=	'treatmentHistoryId' + j;
																	document.getElementById('treatmentHistoryId'+j).name			=	'treatmentHistoryId' + j;
																	
																	document.getElementById('ccdel'+j).onclick					=	function(event){treatmentHistoryLen(j)};
																}(i));
															}
															
														}
															var tabLet = parseInt(length)-2;
															document.getElementById('treatmentHistoryLen').value				=	tabLet
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('treatmentHistoryLen').value != 0){
														document.getElementById('ccdel' + index).onclick			=	function(){treatmentHistoryLen(index)};
													}
												}
											});
									} 
									
									
								
									
									//refral consutant
									
									function referralConsultantLen(event) {			
//alert(event);									
										var index= event;
										document.getElementById('ccdelR' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ccdelR' + index).onclick			=	function(){referralConsultantLen(index)};
													},
													Yes: function () {
														var tbl 		= 	document.getElementById('referralConsultant');
														var length  	= 	tbl.rows.length;
														if(length>0){
															var ccPkIdR		=	document.getElementById('referralConsultantsId'+index).value;
															if(ccPkIdR!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=ReferralConsultantsTbl&column=referralConsultantsId&id="+ccPkIdR,
																	success: function(data){ }
																});
															}
															document.getElementById("referralConsultant").deleteRow(index);
															for(var i=parseInt(index)+1;i<length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('DrName'+i).id			=	'DrName' + j;
																	document.getElementById('DrName'+j).name			=	'DrName' + j;

																	document.getElementById('InformedTime'+i).id			=	'InformedTime' + j;
																	document.getElementById('InformedTime'+j).name			=	'InformedTime' + j;

																	document.getElementById('ReviewedTime'+i).id			=	'ReviewedTime' + j;
																	document.getElementById('ReviewedTime'+j).name			=	'ReviewedTime' + j;
																	
																	document.getElementById('Department'+i).id			=	'Department' + j;
																	document.getElementById('Department'+j).name			=	'Department' + j;

																	document.getElementById('AdviseGiven'+i).id			=	'AdviseGiven' + j;
																	document.getElementById('AdviseGiven'+j).name			=	'AdviseGiven' + j;

																	document.getElementById('ccdelR'+i).id			=	'ccdelR' + j;
																	document.getElementById('ccdelR'+j).name			=	'ccdelR' + j;

																	document.getElementById('referralConsultantsId'+i).id			=	'referralConsultantsId' + j;
																	document.getElementById('referralConsultantsId'+j).name			=	'referralConsultantsId' + j;
																	
																	document.getElementById('ccdelR'+j).onclick					=	function(event){referralConsultantLen(j)};
																}(i));
															}
															
														}
															var tabLet = parseInt(length)-2;
															document.getElementById('referralConsultantLen').value				=	tabLet
															//alert("tabLet==="+tabLet);
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('referralConsultantLen').value != 0){
														document.getElementById('ccdel' + index).onclick			=	function(){referralConsultantLen(index)};
													}
												}
											});
									}
									
			//delete otion start here
			
			
			//Rahiman added code start here
			function getTreatmentHistory(){
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getTreatmentHistory&opFollowUpNoteId="+document.getElementById('opFollowUpNoteId').value,
					dataType:"json",
					success: function(data){
						//alert("123=="+JSON.stringify(data) )
						if(data.Treatment.length){
							var length =data.Treatment.length;
							//alert(length);
							$.each(data.Treatment, function(i,data){
								addConditionRows(data);
								
							});
						}
					}
				});
				
			}	
			function getTreatmentHistoryPP(){
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getTreatmentHistory&opFollowUpNoteId="+document.getElementById('opFollowUpNoteId').value,
					dataType:"json",
					success: function(data){
						//alert("123=="+JSON.stringify(data) );
						if(data.Treatment.length){
							var length =data.Treatment.length;
							$.each(data.Treatment, function(i,data){
								addConditionRowsPP(data);
							});
						}
					}
				});
				
			}
			function getReferralConsultant(){
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getReferralConsultant&opFollowUpNoteId="+document.getElementById('opFollowUpNoteId').value,
					dataType:"json",
					success: function(data){
						//alert(JSON.stringify(data));
						if(data.Referral.length){
							$.each(data.Referral, function(i,data){
								addReferralConsultant(data);
								//addReferralConsultantPP(data);
							//	alert(data.id);
							});
						}
					}
				});
				
			}	
			function getReferralConsultantPP(){
				
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getReferralConsultant&opFollowUpNoteId="+document.getElementById('opFollowUpNoteId').value,
					dataType:"json",
					success: function(data){
						//alert(JSON.stringify(data));
						if(data.Referral.length){
							$.each(data.Referral, function(i,data){
								//addReferralConsultant(data);
								addReferralConsultantPP(data);
							//	alert(data.id);
							});
						}
					}
				});
				
			}
			 function addConditionRowsPP(val) {
			// alert("abc");
			 var mlastRow=document.getElementById('treatmentHistoryPP').rows.length-1;
			var tbl = document.getElementById('treatmentHistoryPP');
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
				var textNode = document.createTextNode('Drug Name');
				cell1.appendChild(textNode);
				var cell5 = row.insertCell(2);
				var textNode = document.createTextNode('Frequency');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(2);
				var textNode = document.createTextNode('Last Dose Taken');
				cell6.appendChild(textNode);
				
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('treatmentHistoryLenPP').value=iteration;
			 if(mlastRow>=0){
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createTextNode(iteration);
				cell0.appendChild(el0); 
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createTextNode(val.drugName);
				el1.name 		= 	'drugName' + iteration;
				el1.id 			= 	'drugName' + iteration;
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createTextNode(val.frequency);
				el5.name 		= 	'frequency' + iteration;
				el5.id 			= 	'frequency' + iteration;
				
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(3);
				var el6 		= 	document.createTextNode(val.lastDoseTaken);
				el6.type 		= 	'text';
				el6.name 		= 	'lastDoseTaken' + iteration;
				el6.id 			= 	'lastDoseTaken' + iteration;
				
				cell6.appendChild(el6);	

				var cell7 		=	row.insertCell(4);
				var el7 		= 	document.createElement('input');
				el7.type 		= 	'hidden';
				el7.name 		= 	'treatmentHistoryId' + iteration;
				el7.id 			= 	'treatmentHistoryId' + iteration;
				if(val.id!="null" && val.id!=""){
					el7.value 		=  val.id;
				}
				cell7.appendChild(el7);	
				}	
			//	document.previewForm.treatmentHistoryLenPP.value	=	iteration;
			//	document.getElementById('treatmentHistoryLenPP').value=iteration;
				//document.getElementById('treatmentHistoryLen').value=document.getElementById('treatmentHistoryLen').value+1;
				//dynamicCal(iteration);
				//$("#saveForm").validationEngine();
				
				//distressFieldsAddRow(val);
			} 
			function addConditionRows(val) {
				var tbl 		= 	document.getElementById('treatmentHistory');
				var lastRow 	= 	document.getElementById('treatmentHistoryLen').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				row.className	=	'deleteRow' ;
				 var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createTextNode(iteration);
				cell0.setAttribute('style', 'display:none');
				cell0.appendChild(el0); 
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'drugName' + iteration;
				el1.id 			= 	'drugName' + iteration;
				if(val.drugName!="null" && val.drugName!="" && val.drugName!=undefined){
					el1.value 		=  val.drugName;	
				}
				
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'freQuency' + iteration;
				el5.id 			= 	'freQuency' + iteration;
				if(val.frequency!="null" && val.frequency!="" && val.frequency!=undefined){
					el5.value 		=  val.frequency;
				}
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(3);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'lastDoseTaken' + iteration;
				el6.id 			= 	'lastDoseTaken' + iteration;
				if(val.lastDoseTaken!="null" && val.lastDoseTaken!="" && val.lastDoseTaken!=undefined){
					el6.value 		=  val.lastDoseTaken;
				}
				cell6.appendChild(el6);
				
				var cellD8 		=	row.insertCell(4);
				var elD8 		= 	 document.createElement('img');
				elD8.src="images/delete.png";
				elD8.name 		= 	'ccdel'+iteration;
				elD8.id 			= 	'ccdel'+iteration;
				//elD8.value 			= 	'Delete' ;
				elD8.className 			= 	'ccdel' ;
				elD8.onclick = function(event){treatmentHistoryLen(iteration)};
			//	elD8.setAttribute("onclick", "treatmentHistoryLen('selectedField')")
				cellD8.appendChild(elD8);	

				var cell7 		=	row.insertCell(5);
				var el7 		= 	document.createElement('input');
				el7.type 		= 	'hidden';
				el7.name 		= 	'treatmentHistoryId' + iteration;
				el7.id 			= 	'treatmentHistoryId' + iteration;
				if(val.id!="null" && val.id!="" && val.id!=undefined){
					el7.value 		=  val.id;
					//alert(val.id);
				}
				cell7.appendChild(el7);	
					
				document.printPreviewForm.treatmentHistoryLen.value	=	iteration;
				document.getElementById('treatmentHistoryLen').value=iteration;
			}
			// added by Anilkumar for fetcing the booking information.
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
			
			
			
			
			
			function addReferralConsultant(val) {
				var tbl 		= 	document.getElementById('referralConsultant');
				var lastRow 	= 	document.getElementById('referralConsultantLen').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createTextNode(iteration);
					cell0.setAttribute('style', 'display:none');
				cell0.appendChild(el0); 
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'DrName' + iteration;
				el1.id 			= 	'DrName' + iteration;
				el1.setAttribute("class", "validate[custom[onlyLetterSp]]");
				if(val.DrName!="null" && val.DrName!="" && val.DrName!=undefined){
					el1.value 		=  val.DrName;	
				}
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'InformedTime' + iteration;
				el5.id 			= 	'InformedTime' + iteration;
				if(val.InformedTime!="null" && val.InformedTime!="" && val.InformedTime!=undefined){
					el5.value 		=  val.InformedTime;
				}
				cell5.appendChild(el5);
				
				var cell6 		= 	row.insertCell(3);
				var el6 		= 	document.createElement('input');
				el6.type		= 	'text';
				el6.name 		= 	'ReviewedTime' + iteration;
				el6.id 			= 	'ReviewedTime' + iteration;
				if(val.ReviewedTime!="null" && val.ReviewedTime!="" && val.ReviewedTime!=undefined){
					el6.value 		=  val.ReviewedTime;
				}
				cell6.appendChild(el6);
				
				
				 var cell7 		=	row.insertCell(4);
				var el7 		= 	document.createElement('input');
				el7.type 		= 	'text';
				el7.name 		= 	'Department' + iteration;
				el7.id 			= 	'Department' + iteration;
				el7.setAttribute("class", "validate[custom[onlyLetterSp]]");
				if(val.Department!="null" && val.Department!="" && val.Department!=undefined){
					el7.value 		=  val.Department;
				}
				cell7.appendChild(el7);	
				
				var cell8 		=	row.insertCell(5);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'text';
				el8.name 		= 	'AdviseGiven' + iteration;
				el8.id 			= 	'AdviseGiven' + iteration;
				el8.setAttribute("class", "validate[custom[onlyLetterSp]]");
				if(val.AdviseGiven!="null" && val.AdviseGiven!="" && val.AdviseGiven!=undefined){
					el8.value 		=  val.AdviseGiven;
				}
				cell8.appendChild(el8);	 
				
				var cellRD8 		=	row.insertCell(6);
				var elRD8 		= 	 document.createElement('img');
				elRD8.src="images/delete.png";
				elRD8.name 		= 	'ccdelR'+iteration;
				elRD8.id 			= 	'ccdelR'+iteration;
				//elD8.value 			= 	'Delete' ;
				elRD8.className 			= 	'ccdelR' ;
				elRD8.onclick = function(event){referralConsultantLen(iteration)};
				cellRD8.appendChild(elRD8);
			//	elD8.setAttribute("onclick", "treatmentHistoryLen('selectedField')")

				var cell9 		=	row.insertCell(7);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'hidden';
				el9.name 		= 	'referralConsultantsId' + iteration;
				el9.id 			= 	'referralConsultantsId' + iteration;
				if(val.id!="null" && val.id!="" && val.id!=undefined){
					el9.value 		=  val.id;
				}
				cell9.appendChild(el9);	
					
				document.printPreviewForm.referralConsultantLen.value	=	iteration;
				document.getElementById('referralConsultantLen').value=iteration;
				$("#InformedTime"+iteration).timepicker();
				$("#ReviewedTime"+iteration).timepicker();
			}
			
			function addReferralConsultantPP(val) {
				var mlastRow=document.getElementById('referralConsultantPP').rows.length-1;
			var tbl = document.getElementById('referralConsultantPP');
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
				var textNode = document.createTextNode('Dr Name');
				cell1.appendChild(textNode);
				var cell5 = row.insertCell(2);
				var textNode = document.createTextNode('Informed Time');
				cell5.appendChild(textNode);
				var cell6 = row.insertCell(3);
				var textNode = document.createTextNode('Reviewed Time');
				cell6.appendChild(textNode);
				var cell7 = row.insertCell(4);
				var textNode = document.createTextNode('Department');
				cell7.appendChild(textNode);
				var cell8 = row.insertCell(5);
				var textNode = document.createTextNode('Advise Given');
				cell8.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('referralConsultantLenPP').value=iteration;
				
				
				if(mlastRow>=0){
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createTextNode(iteration);
				cell0.appendChild(el0); 
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createTextNode(val.DrName);
				el1.name 		= 	'DrName' + iteration;
				el1.id 			= 	'DrName' + iteration;
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createTextNode(val.InformedTime);
				el5.name 		= 	'InformedTime' + iteration;
				el5.id 			= 	'InformedTime' + iteration;
				cell5.appendChild(el5);
				
				var cell6 		= 	row.insertCell(3);
				var el6 		= 	document.createTextNode(val.ReviewedTime);
				el6.type		= 	'text';
				el6.name 		= 	'ReviewedTime' + iteration;
				el6.id 			= 	'ReviewedTime' + iteration;
				cell6.appendChild(el6);
				
				
				 var cell7 		=	row.insertCell(4);
				var el7 		= 	document.createTextNode(val.Department);
				el7.name 		= 	'Department' + iteration;
				el7.id 			= 	'Department' + iteration;
				cell7.appendChild(el7);	
				
				var cell8 		=	row.insertCell(5);
				var el8 		= 		document.createTextNode(val.AdviseGiven);
				el8.type 		= 	'text';
				el8.name 		= 	'AdviseGiven' + iteration;
				el8.id 			= 	'AdviseGiven' + iteration;
				cell8.appendChild(el8);	 

				var cell9 		=	row.insertCell(6);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'hidden';
				el9.name 		= 	'referralConsultantsId' + iteration;
				el9.id 			= 	'referralConsultantsId' + iteration;
				if(val.id!="null" && val.id!="" && val.id!=undefined){
					el9.value 		=  val.id;
				}
				cell9.appendChild(el9);	
					
			//	document.previewForm.referralConsultantLen.value	=	iteration;
				//document.getElementById('referralConsultantLenPP').value=iteration;
			//	$("#InformedTime"+iteration).timepicker();
			//	$("#ReviewedTime"+iteration).timepicker();
			}
			}
			//Rahiman added code end here