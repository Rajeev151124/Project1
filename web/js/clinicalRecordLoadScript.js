	function getChiefComplaintsWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){ // modified for added the conditions for the cheif complenets
				if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){ 

						if(data.signOff=="" || data.signOff=="0"){
							if(data.ccName==''){
								addRowToChiefComplaintTable(data.ccNameId,'Others');
							}else{
								addRowToChiefComplaintTable(data.ccNameId,data.ccName);
							}
							document.getElementById("ccPkId"+j).value=data.ccId;
							document.getElementById("chiefComplaintDesc"+j).value=data.ccDesc;
							j++;
						}else{ 
							if(data.ccName==''){
								addRowToChiefComplaintTable(data.ccNameId,'Others');
							}else{
								addRowToChiefComplaintTable(data.ccNameId,data.ccName);
							}
							document.getElementById("ccPkId"+j).value=data.ccId;
							document.getElementById("chiefComplaintDesc"+j).value=data.ccDesc;
							j++;
						}
				if(data.signOff =="1"){
		            document.getElementById("mainRecord").disabled	=	true;
					document.getElementById("mainSignOff").disabled	=	true;
					document.getElementById("orderSave").disabled	=	true;
	}
					});
				}else{
					addRowToChiefComplaintTable("others","Others");
				}
			}
		});
	}
	
	function getPatHistPresentIllnessWhileLoad(){
		 //alert("getPatHistPresentIllnessWhileLoad ---- while signoff the button "); 
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&time=load&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//alert(JSON.stringify(data));
				if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							if(data.ccDesc==''){
								addRowToHistoryIllnessTable(data.ccId,'Others');
							}else{
								addRowToHistoryIllnessTable(data.ccId,data.ccDesc);
							}
							document.getElementById("hisIllnessPkId"+j).value=data.illnessId;
							document.getElementById("hisIllnessDesc"+j).value=data.illnessDesc;
							j++;
						}else{
							if(data.ccDesc==''){
								addRowToHistoryIllnessTable(data.ccId,'Others');
							}else{
								addRowToHistoryIllnessTable(data.ccId,data.ccDesc);
							}
							document.getElementById("hisIllnessPkId"+j).value=data.illnessId;
							document.getElementById("hisIllnessDesc"+j).value=data.illnessDesc;
							j++;
						}	
					});
				}else{
					addRowToHistoryIllnessTable("others","Others");
				}
			}
		});
	}
	function getPainScoreWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getPainScoreForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
			// alert(JSON.stringify(data));
			 if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("painScoreId").value = data.painScoreId;
							document.getElementById("painScore").value = data.painScoreValue;
							document.getElementById("painScoreRemarks").value = data.painScoreRemarks;
						}else{
							document.getElementById("painScoreId").value = data.painScoreId;
							document.getElementById("painScore").value = data.painScoreValue;
							document.getElementById("painScoreRemarks").value = data.painScoreRemarks;
						}
					});
				}
			}
		});
	}
	function getPaediatricWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
	$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getPaediatricForPP&episodeId="+epdId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("DevelopmentAssessmentNormalforAge").value = data.DevelopmentAssessmentNormalforAge;
						
						if(document.getElementById("DevelopmentAssessmentNormalforAge").value!=""){
							if(document.getElementById("DevelopmentAssessmentNormalforAge").value=="No"){
					              document.getElementById("DevelopmentAssessmentNormalforAge1").click();
                                  document.getElementById("remarksForOp").style.display="table-cell";
                                  document.getElementById("remarksForOpPaedtric").value=data.remarksForOp;
                            }else{
								 document.getElementById("DevelopmentAssessmentNormalforAge").click();
								   document.getElementById("remarksForOp").style.display="none";
							}
							}else{	}
						    document.getElementById("NutritionalAssessmentNormalforAge").value = data.NutritionalAssessmentNormalforAge;
							if(document.getElementById("NutritionalAssessmentNormalforAge").value!=""){
							if(document.getElementById("NutritionalAssessmentNormalforAge").value=="No"){
								   document.getElementById("NutritionalAssessmentNormalforAge1").click();
                                  document.getElementById("remarksForNutri").style.display="table-cell";
                                  document.getElementById("remarksForOpNutritional").value=data.remarksForNutri;
                            }else{
								   document.getElementById("NutritionalAssessmentNormalforAge").click();
								   document.getElementById("remarksForNutri").style.display="none";
							}
							}else{
								
							}
							document.getElementById("HtCentiles").value = data.HtCentiles;
							document.getElementById("WtCentiles").value = data.WtCentiles;
							document.getElementById("HeadCircumference").value = data.HeadCircumference;
							document.getElementById("HCCentiles").value = data.HCCentiles;
							document.getElementById("Anaemia").value = data.Anaemia;
						    document.getElementById("ImmunizationTillDate").value=data.ImmunizationTillDate;
							if(document.getElementById("ImmunizationTillDate").value!=""){
						  if(document.getElementById("ImmunizationTillDate").value=="Yes"){
							  document.getElementById("ImmunizationTillDate").click();
						  }else if(document.getElementById("ImmunizationTillDate").value="No"){
							    document.getElementById("ImmunizationTillDate1").click();
						  }else{}
						}else{	}
							document.getElementById("ImmunizationAdvised").value = data.ImmunizationAdvised;
							document.getElementById("NextImmunizationDue").value = data.NextImmunizationDue;
							document.getElementById("ImmunizationRemarks").value = data.ImmunizationRemarks;
							document.getElementById("SpecialNeeds").value = data.SpecialNeeds;
						}
					});
				}
			}
		});
	}function getGynaecWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
	$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getGynaecForPP&episodeId="+epdId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("menstraulHist").value=data.menstrualHist;
							document.getElementById("bowelBladderIssues").value=data.bowelBladderIssues;
							document.getElementById("maritalHist").value=data.maritalHist;
							document.getElementById("obstreticHist").value=data.obstreticHist;
							document.getElementById("contraceptiveHist").value=data.contraceptiveHist;
							document.getElementById("papSmear").value=data.papSmear;
							document.getElementById("geneticHist").value=data.geneticHist;
						    document.getElementById("thyroid").value=data.thyroid;
						    document.getElementById("tb").value=data.tb;
						    document.getElementById("dm").value=data.dm;
						    document.getElementById("ht").value=data.ht;
						    document.getElementById("asthama").value=data.asthama;
						    document.getElementById("fits").value=data.fits;
						    document.getElementById("migraine").value=data.migraine;
						    document.getElementById("cystyes").value=data.cystocele;
						    document.getElementById("rectyes").value=data.rectocele;
							if(document.getElementById("thyroid").value=="1"){
								document.getElementById("thyroid").checked=true;
							}else{
								document.getElementById("thyroid").checked=false;
							}if(document.getElementById("tb").value=="1"){
								document.getElementById("tb").checked=true;
							}else{
								document.getElementById("tb").checked=false;
							}if(document.getElementById("dm").value=="1"){
								document.getElementById("dm").checked=true;
							}else{
								document.getElementById("dm").checked=false;
							}if(document.getElementById("ht").value=="1"){
								document.getElementById("ht").checked=true;
							}else{
								document.getElementById("ht").checked=false;
							}if(document.getElementById("asthama").value=="1"){
								document.getElementById("asthama").checked=true;
							}else{
								document.getElementById("asthama").checked=false;
							}if(document.getElementById("fits").value=="1"){
								document.getElementById("fits").checked=true;
							}else{
								document.getElementById("fits").checked=false;
							}if(document.getElementById("migraine").value=="1"){
								document.getElementById("migraine").checked=true;
							}else{
								document.getElementById("migraine").checked=false;
							}if(document.getElementById("rectyes").value=="1"){
								document.getElementById("rectyes").checked=true;
								document.getElementById("rectno").checked=false;
							}else if(document.getElementById("rectyes").value=="0"){ 
								document.getElementById("rectyes").checked=false;
								document.getElementById("rectno").checked=true;
							}else{
							document.getElementById("rectyes").checked=false;	
							document.getElementById("rectno").checked=false;
							}if(document.getElementById("cystyes").value=="1"){
								document.getElementById("cystyes").checked=true;
								document.getElementById("cystno").checked=false;
							}else if(document.getElementById("cystyes").value=="0"){
								document.getElementById("cystyes").checked=false;
								document.getElementById("cystno").checked=true;
							}else{
							document.getElementById("cystyes").checked=false;	
							document.getElementById("cystno").checked=false;
							}
						//	alert("=========="+data.cervicalMovement);
							document.getElementById("cervicalMovementTenderness").value=data.cervicalMovement;
						
							if(document.getElementById("cervicalMovementTenderness").value=="1"){	//alert("cervicalMovementTenderness"+document.getElementById("cervicalMovementTenderness").value);
								document.getElementById("cervicalMovementTenderness").click();
							}else if(document.getElementById("cervicalMovementTenderness").value=="0"){
								document.getElementById("cervicalMovementTendernessNo").click();
							}else{
								
							}
						   $("#cervix option[value='"+data.cervix+"']").attr("selected",true);
						   $("#discharge option[value='"+data.discharge+"']").attr("selected",true);
						   $("#position option[value='"+data.uterusPosition+"']").attr("selected",true);
							document.getElementById("pedalNennatalRevert").value=data.pedalNenNatalRevert;
							document.getElementById("perRectalExamination").value=data.perRectalExam;
							document.getElementById("leftFornix").value=data.ltFormix;
							document.getElementById("rightFornix").value=data.rtFornix;
							document.getElementById("details").value=data.details;
							document.getElementById("mobility").value=data.mobility;
							document.getElementById("uterusSize").value=data.uterusSize;
							document.getElementById("vagina").value=data.vagina;
						}
					});
				}
			}
		});
	}function getOpthalamicWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
	$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getOpthalamicForPP&episodeId="+epdId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						//alert("==============="+data.right1);
						if(data.signOff=="" || data.signOff=="0"){
						 $("#detailsOpthalimic1 option[value='"+data.parameter1+"']").attr("selected",true);
						 $("#detailsOpthalimic2 option[value='"+data.parameter2+"']").attr("selected",true);
						 $("#detailsOpthalimic3 option[value='"+data.parameter3+"']").attr("selected",true);
						 $("#detailsOpthalimic4 option[value='"+data.parameter4+"']").attr("selected",true);
						 $("#detailsOpthalimic5 option[value='"+data.parameter5+"']").attr("selected",true);
						 $("#detailsOpthalimic6 option[value='"+data.parameter6+"']").attr("selected",true);
						 $("#detailsOpthalimic7 option[value='"+data.parameter7+"']").attr("selected",true);
						document.getElementById("right1").value=data.right1;
						document.getElementById("right2").value=data.right2;
						document.getElementById("right3").value=data.right3;
						document.getElementById("right4").value=data.right4;
						document.getElementById("right5").value=data.right5;
						document.getElementById("right6").value=data.right6;
						document.getElementById("right7").value=data.right7;
						document.getElementById("left1").value=data.left1;
						document.getElementById("left2").value=data.left2;
						document.getElementById("left3").value=data.left3;
						document.getElementById("left4").value=data.left4;
						document.getElementById("left5").value=data.left5;
						document.getElementById("left6").value=data.left6;
						document.getElementById("left7").value=data.left7;
						}
					});
				}
			}
		});
	}
	function getDentalCaseHistoryWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
	$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getDentalCaseHistoryForPP&episodeId="+epdId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						//alert("==============="+data.calculus);
						if(data.signOff=="" || data.signOff=="0"){
						document.getElementById("calculus").value=data.calculus;
						document.getElementById("stains").value=data.stains;
						document.getElementById("dentalCaries").value=data.dentalCaries;
						}
					});
				}
			}
		});
	}
	function getRosWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getROSForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var rosItemLen=parseInt(document.getElementById('rosDataLen').value);
					for(var j=1;j<=parseInt(rosItemLen);j++){
						document.getElementById("rosDeptCheck"+j).checked	=	false;
					}
					$.each(data.Messages, function(i,data){
						for(var j=1;j<=parseInt(rosItemLen);j++){
							if(document.getElementById('rosId'+j).value==data.masterRosId){
								if(data.signOff=="" || data.signOff=="0"){
									document.getElementById("rosTextDesc"+j).value		=	data.rosDesc;
									document.getElementById("prePopuTxtRos"+j).value	=	data.rosDesc;
									document.getElementById("rosPkId"+j).value			=	data.rosId;
									document.getElementById("rosDeptCheck"+j).checked	=	true;
								}
								break;
							}
						}
					});
				}
			}
		});
	}
	
	function getGeneralExaminationsWhileLoad(){		
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var rosItemLen=parseInt(document.getElementById('genExamDataLen').value);
					for(var j=1;j<=parseInt(rosItemLen);j++){
						document.getElementById("gesDeptCheck"+j).checked	=	false;
					}
					$.each(data.Messages, function(i,data){
						for(var j=1;j<=parseInt(rosItemLen);j++){
							if(document.getElementById('genExamId'+j).value==data.masterGenExamId){
								if(data.signOff=="" || data.signOff=="0"){
									document.getElementById("genExamTextDesc"+j).value		=	data.genExamDesc;
									document.getElementById("prePopuTxt"+j).value			=	data.genExamDesc;
									document.getElementById("genExamPkId"+j).value			=	data.genExamId;
									document.getElementById("gesDeptCheck"+j).checked		=	true;
								}	
								break;
							}
						}
					});
				}
			}
		});
	}
	
	function getDiagnosisWhileLoad(pageType){
		 //alert("getDiagnosisWhileLoad");
		var patId="";
		var epdId="";
		if(pageType=='clinical'){
			patId=document.getElementById('patientID').value;
			epdId=document.getElementById('episodeID').value;
		}else{
			patId=document.getElementById('patientId').value;
			epdId=document.getElementById('episodeId').value;
		}
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getDiagnosisForPP&time=load&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var j=1,k=1;
					if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
						$.each(data.Messages, function(i,data){
							if(data.capturedFrom=="" || data.capturedFrom=="ClinicalRecord"){
								if(data.diagType!="" && data.diagType=="Provisional"){
									if(data.signOff=="" || data.signOff=="0"){
										if(data.masterIcdId=='others'){
											addRowToProvisionalTable(data.masterIcdId,data.icdDesc,data.diagDesc);
										}else{
											addRowToProvisionalTable(data.masterIcdId,data.icdId+":"+data.icdDesc,data.diagDesc);
										}
										document.getElementById("pdDiagPkId"+j).value=data.diagId;
										j++;
									}
								}else if(data.diagType!="" && data.diagType=="Final"){
									if(data.signOff=="" || data.signOff=="0"){
										if(data.masterIcdId=='others'){
											addRowToFinalTable(data.masterIcdId,data.icdDesc,data.diagDesc);
										}else{
											addRowToFinalTable(data.masterIcdId,data.icdId+":"+data.icdDesc,data.diagDesc);
										}
										document.getElementById("fdDiagPkId"+k).value=data.diagId;
										k++;
									}
								}		
							}
						});
					}else{
						$.each(data.Messages, function(i,data){
							if(data.diagType!="" && data.diagType=="Provisional"){
								if(data.signOff=="" || data.signOff=="0"){
									if(data.masterIcdId=='others'){
										addRowToProvisionalTable(data.masterIcdId,data.icdDesc,data.diagDesc);
									}else{
										addRowToProvisionalTable(data.masterIcdId,data.icdId+":"+data.icdDesc,data.diagDesc);
									}
									document.getElementById("pdDiagPkId"+j).value=data.diagId;
									j++;
								}
							}else if(data.diagType!="" && data.diagType=="Final"){
								if(data.signOff=="" || data.signOff=="0"){
									if(data.masterIcdId=='others'){
										addRowToFinalTable(data.masterIcdId,data.icdDesc,data.diagDesc);
									}else{
										//alert("==="+data.masterIcdId+"==1=="+data.icdId+":"+data.icdDesc+"==2=="+data.diagDesc);
										addRowToFinalTable(data.masterIcdId,data.icdId+":"+data.icdDesc,data.diagDesc);
										//alert("==="+123);
									}
									document.getElementById("fdDiagPkId"+k).value=data.diagId;
									k++;
								}
							}
						});
					}	
				}
			}
		});
	}
	// currently comment this method 
	/* function getProcedureTableWhileLoad(){
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getProceduresForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						addRowToProcedureTable("1");
						document.getElementById("cpProcedure"+j).value=data.cptCode;
						document.getElementById("cpHProcedure"+j).innerHTML=data.cptCode;
						document.getElementById("cpId"+j).value=data.procId;
						document.getElementById("cptRemarks"+j).value=data.procDesc;
						document.getElementById("dateOfProc"+j).value=data.ccDateOfProc;
						j++;
					});
				}
			}
		});
	}
	 */
	function getMedicationHistoryDataWhileLoad(){
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getMedicationHistForPP&episodeType="+epdType+"&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
			if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("medicationTextHistoryId").value=data.medHistId;
							document.getElementById("medicationHistoryText").value=data.medHistDesc;
							document.getElementById("medicationTextHistoryUser").value=data.ccUser;
						}else{
							document.getElementById("medicationTextHistoryId").value=data.medHistId;
							document.getElementById("medicationHistoryText").value=data.medHistDesc;
							document.getElementById("medicationTextHistoryUser").value=data.ccUser;
						}	
					});
				}
			}
		});
	}
	function getPastMedicationAndSurgicalHistoryDataWhileLoad(){
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
			if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							if(data.historyType=="M"){
								document.getElementById("medicalAndSurgicalHistoryTextId").value=data.surHistId;
								document.getElementById("medicalAndSurgicalHistoryText").value=data.surHistDesc;
								document.getElementById("medicalAndSurgicalHistoryTextUser").value=data.ccUser;
							}else{
								 
								document.getElementById("surgicalHistoryTextId").value=data.surHistId;
								document.getElementById("surgicalHistoryText").value=data.surHistDesc;
								document.getElementById("surgicalHistoryTextUser").value=data.ccUser;
							}
						}else{
							if(data.historyType=="M"){
								document.getElementById("medicalAndSurgicalHistoryTextId").value=data.surHistId;
								document.getElementById("medicalAndSurgicalHistoryText").value=data.surHistDesc;
								document.getElementById("medicalAndSurgicalHistoryTextUser").value=data.ccUser;
							}else{
								document.getElementById("surgicalHistoryTextId").value=data.surHistId;
								document.getElementById("surgicalHistoryText").value=data.surHistDesc;
								document.getElementById("surgicalHistoryTextUser").value=data.ccUser;
							}
						}	
					});
				}
			}
		});
	}
	// added by Anil kumar .....
	function getPastMedicationAndSurgicalHistoryDataWhileLoadForPreviousEncounter(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		const today = new Date();
		const options = { year: 'numeric', month: '2-digit', day: '2-digit' };
		const formattedDate = new Intl.DateTimeFormat('en-CA', options).format(today);
		console.log(formattedDate); 
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getSurgicalHistoryForPPreviouseEncounter&patientID="+patId+"&episodeId="+epdId+"&formattedDate="+formattedDate,
			dataType:"json",
			success: function(data){
			if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						//if(data.signOff=="" || data.signOff=="0"){
							if(data.historyType=="M"){
								//document.getElementById("medicalAndSurgicalHistoryTextId").value=data.surHistId;
								document.getElementById("medicalAndSurgicalHistoryText1").value=data.surHistDesc;
								document.getElementById("medicalAndSurgicalHistoryTextUser").value=data.ccUser;
							}else{
								 
								//document.getElementById("surgicalHistoryTextId").value=data.surHistId;
								document.getElementById("surgicalHistoryText1").value=data.surHistDesc;
								document.getElementById("surgicalHistoryTextUser").value=data.ccUser;
							}
						
					});
				}
			}
		});
	}
	
	function getFamilyHistoryDataWhileLoad(){
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							// alert("==="+data.signOff);
							document.getElementById("familyHistoryTextId").value=data.famHistId;
							document.getElementById("familyHistoryTextUser").value=data.ccUser;
							document.getElementById("familyHistoryText").value=data.famHistDesc;
						}else{
							document.getElementById("familyHistoryTextId").value=data.famHistId;
							document.getElementById("familyHistoryTextUser").value=data.ccUser;
							document.getElementById("familyHistoryText").value=data.famHistDesc;
						}	
					});
				}
			}
		});
	}
	
	function getOccupationHistoryDataWhileLoad(){
		//alert("getOccupationHistoryDataWhileLoad");
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getOccupationalHistForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("occupationalHistoryTextId").value=data.occupId;
							document.getElementById("occupationalHistoryTextUser").value=data.ccUser;
							document.getElementById("occupationalHistoryText").value=data.occupDesc;
						}else{
							document.getElementById("occupationalHistoryTextId").value=data.occupId;
							document.getElementById("occupationalHistoryTextUser").value=data.ccUser;
							document.getElementById("occupationalHistoryText").value=data.occupDesc;
						}
					});
				}
			}
		});
	}
	
	function getSocialTableWhileLoad(){
	var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getPersonalHistoryForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							addRowToPersonalTable(data.historyId,data.histDesc);
							document.getElementById("personalHistoryId"+j).value=data.persHistoryId;
							j++;
						}else{
							addRowToPersonalTable(data.historyId,data.histDesc);
							document.getElementById("personalHistoryId"+j).value=data.persHistoryId;
							j++;
						}	
					});
				}
			}
		});
	}
	
	function getMensturalHistoryTableWhileLoad(){
	//alert("getMensturalHistoryTableWhileLoad");
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$('#tblMenstrual').empty();
					$("#menstrualtablelength").val("");
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							if(data.menstHistory==1008){
								addRowToMenstrualTable("2",data.menstHistory);
								$("select[name='menstrualHistory'] option[value='"+data.menstHistory+"']").attr("selected", true);
								//$("select[name='menstrualHistory'] option[value!='"+data.menstHistory+"']").attr("selected", true);
								document.getElementById("hmenstrualHistorys"+j).value=data.menstHistory;
								document.getElementById("msdescription"+j).value=data.menstDesc;
								document.getElementById("menstualHistoryId"+j).value=data.menstHistoryId;
							}else{
								addRowToMenstrualTable("1",data.menstHistory);
								var menMonths='menmonths'+j;
								var menYears='menyears'+j;
								var contraception='contraception'+j;
								var menstrualCycle='menstrualCycle'+j;
								var daysCycle='daysCycle'+j;
								var periodOfGestation='periodOfGestation'+j;
								//$("select[name='menstrualHistory'] option[value='1008']").attr("disabled", true);
								document.getElementById("hmenstrualHistorys"+j).value=data.menstHistory;
								document.getElementById("menstrualHistorys"+j).value=data.menstHistoryDesc;
								$("select[name='"+menMonths+"'] option[value='"+data.menstMonths+"']").attr("selected", true);
								$("select[name='"+menYears+"'] option[value='"+data.menstYear+"']").attr("selected", true);
								document.getElementById("date"+j).value=data.menstDate;
								$("select[name="+contraception+"] option[value='"+data.contraceptive+"']").attr("selected", true);
								$("select[name='"+menstrualCycle+"'] option[value='"+data.menstCycle+"']").attr("selected", true);
								document.getElementById("edd"+j).value=data.menstEdd;
								$("select[name='"+daysCycle+"'] option[value='"+data.mestDayCycle+"']").attr("selected", true);
								$("select[name='"+periodOfGestation+"'] option[value='"+data.periodOfGest+"']").attr("selected", true);
								document.getElementById("msdescription"+j).value=data.menstDesc;
								document.getElementById("menstualHistoryId"+j).value=data.menstHistoryId;
								if(data.menstDate!=""){
									calculateEDD(data.menstDate,'edd'+j)
								}
								j++;
							}
						}else{
							if(data.menstHistory==1008){
								addRowToMenstrualTable("2",data.menstHistory);
								$("select[name='menstrualHistory'] option[value='"+data.menstHistory+"']").attr("selected", true);
								$("select[name='menstrualHistory'] option[value!='"+data.menstHistory+"']").attr("disabled", true);
								document.getElementById("hmenstrualHistorys"+j).value=data.menstHistory;
								document.getElementById("msdescription"+j).value=data.menstDesc;
								document.getElementById("menstualHistoryId"+j).value=data.menstHistoryId;
							}else{
								addRowToMenstrualTable("1",data.menstHistory);
								var menMonths='menmonths'+j;
								var menYears='menyears'+j;
								var contraception='contraception'+j;
								var menstrualCycle='menstrualCycle'+j;
								var daysCycle='daysCycle'+j;
								var periodOfGestation='periodOfGestation'+j;
								$("select[name='menstrualHistory'] option[value='1008']").attr("disabled", true);
								document.getElementById("hmenstrualHistorys"+j).value=data.menstHistory;
								document.getElementById("menstrualHistorys"+j).value=data.menstHistoryDesc;
								$("select[name='"+menMonths+"'] option[value='"+data.menstMonths+"']").attr("selected", true);
								$("select[name='"+menYears+"'] option[value='"+data.menstYear+"']").attr("selected", true);
								document.getElementById("date"+j).value=data.menstDate;
								$("select[name="+contraception+"] option[value='"+data.contraceptive+"']").attr("selected", true);
								$("select[name='"+menstrualCycle+"'] option[value='"+data.menstCycle+"']").attr("selected", true);
								document.getElementById("edd"+j).value=data.menstEdd;
								$("select[name='"+daysCycle+"'] option[value='"+data.mestDayCycle+"']").attr("selected", true);
								$("select[name='"+periodOfGestation+"'] option[value='"+data.periodOfGest+"']").attr("selected", true);
								document.getElementById("msdescription"+j).value=data.menstDesc;
								document.getElementById("menstualHistoryId"+j).value=data.menstHistoryId;
								if(data.menstDate!=""){
									calculateEDD(data.menstDate,'edd'+j)
								}
								j++;
							}
						}	
					});
				}
			}
		});
	}
	
	function getObstraticHistoryTableWhileLoad(){
		//alert("getObstraticHistoryTableWhileLoad");
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getObstetricHistForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$('#tblObstretic').empty();
					$("#obstretictablelength").val("");
					var j=1;
					$.each(data.Messages, function(i,data){ //alert("====testing");
						if(data.signOff=="" || data.signOff=="0"){
							if(data.obsHistory=="Others"){
								addRowToObstreticTable("2");
								$("select[name='obstreticHistory'] option[value='Others']").attr("selected", true);
								//$("select[name='obstreticHistory'] option[value!='Others']").attr("disabled", true);
								document.getElementById("obsId"+j).value=data.obsHistId;
								document.getElementById("remarks"+j).value=data.obsHistDesc;
							}else{
								addRowToObstreticTable("1");
								var obsyears='obsyears'+j;
								var obsmonths='obsmonths'+j;
								var gravida='gravida'+j;
								var parity='parity'+j;
								document.getElementById("obstreticHistory").value='Obstreric History Details';
								//$("select[name='obstreticHistory'] option[value='Others']").attr("disabled", true);
								document.getElementById("obstreticHistorys"+j).value='Obstreric History Details';
								$("select[name='"+obsyears+"'] option[value='"+data.obsHistYear+"']").attr("selected", true);
								$("select[name='"+obsmonths+"'] option[value='"+data.obsHistMonths+"']").attr("selected", true);
								$("select[name="+gravida+"] option[value='"+data.obsHistGravida+"']").attr("selected", true);
								$("select[name='"+parity+"'] option[value='"+data.obsHistParity+"']").attr("selected", true);
								document.getElementById("maritalStatus"+j).value=data.maritialStat;
								document.getElementById("gpla"+j).value=data.obsHistGPLA;
								document.getElementById("obsId"+j).value=data.obsHistId;
								
								j++;
							}
						}	else{
							if(data.obsHistory=="Others"){
								addRowToObstreticTable("2");
								$("select[name='obstreticHistory'] option[value='Others']").attr("selected", true);
								//$("select[name='obstreticHistory'] option[value!='Others']").attr("disabled", true);
								document.getElementById("obsId"+j).value=data.obsHistId;
								document.getElementById("remarks"+j).value=data.obsHistDesc;
							}else{
								addRowToObstreticTable("1");
								var obsyears='obsyears'+j;
								var obsmonths='obsmonths'+j;
								var gravida='gravida'+j;
								var parity='parity'+j;
								document.getElementById("obstreticHistory").value='Obstreric History Details';
								//$("select[name='obstreticHistory'] option[value='Others']").attr("disabled", true);
								document.getElementById("obstreticHistorys"+j).value='Obstreric History Details';
								$("select[name='"+obsyears+"'] option[value='"+data.obsHistYear+"']").attr("selected", true);
								$("select[name='"+obsmonths+"'] option[value='"+data.obsHistMonths+"']").attr("selected", true);
								$("select[name="+gravida+"] option[value='"+data.obsHistGravida+"']").attr("selected", true);
								$("select[name='"+parity+"'] option[value='"+data.obsHistParity+"']").attr("selected", true);
								document.getElementById("maritalStatus"+j).value=data.maritialStat;
								document.getElementById("gpla"+j).value=data.obsHistGPLA;
								document.getElementById("obsId"+j).value=data.obsHistId;
								
								j++;
							}
						}
					});
				}
			}
		});
	}
	
	function getChildBirthHistoryTableWhileLoad(){
		//alert("getChildBirthHistoryTableWhileLoad");
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getChildBirthForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$('#tblPreBirth').empty();
					$("#pbirthtablelength").val("");
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							addRowToPreBirthTable("1");
							var mths='mths'+j;
							var yrs='yrs'+j;
							var methodOfDelivery='methodOfDelivery'+j;
							var babyGender='babyGender'+j;
							var totNum=data.chldMnthYear;
							var month=parseInt(data.chldMnthYear)%12;
							//console.log("month------"+month);
							var tYear=parseInt(data.chldMnthYear)-parseInt(month);
							//console.log("tYear------"+tYear);
							var year=parseInt(tYear)/12;
							//console.log("year------"+year);
							$("select[name='"+mths+"'] option[value='"+month+"']").attr("selected", true);
							$("select[name='"+yrs+"'] option[value='"+year+"']").attr("selected", true);
							$("select[name="+methodOfDelivery+"] option[value='"+data.mthdOfDel+"']").attr("selected", true);
							$("select[name='"+babyGender+"'] option[value='"+data.babyGender+"']").attr("selected", true);
							document.getElementById("pbcId"+j).value=data.childBirthId;
							j++;
						}else{
							addRowToPreBirthTable("1");
							var mths='mths'+j;
							var yrs='yrs'+j;
							var methodOfDelivery='methodOfDelivery'+j;
							var babyGender='babyGender'+j;
							var totNum=data.chldMnthYear;
							var month=parseInt(data.chldMnthYear)%12;
							//console.log("month------"+month);
							var tYear=parseInt(data.chldMnthYear)-parseInt(month);
							//console.log("tYear------"+tYear);
							var year=parseInt(tYear)/12;
							//console.log("year------"+year);
							$("select[name='"+mths+"'] option[value='"+month+"']").attr("selected", true);
							$("select[name='"+yrs+"'] option[value='"+year+"']").attr("selected", true);
							$("select[name="+methodOfDelivery+"] option[value='"+data.mthdOfDel+"']").attr("selected", true);
							$("select[name='"+babyGender+"'] option[value='"+data.babyGender+"']").attr("selected", true);
							document.getElementById("pbcId"+j).value=data.childBirthId;
						}	
					});
				}
			}
		});
	}
	
	function getImmunizationHistoryDataWhileLoad(){
		var epdId=document.getElementById('episodeID').value;
		var tatId=document.getElementById('tatId').value;
		var epdType=document.getElementById('episodeType').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getImmunizationForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							document.getElementById("immunizationTextId").value=data.patImmunId;
							document.getElementById("immunizationText").value=data.patImmunDesc;
							document.getElementById("immunizationTextTemp").value=data.patImmunDesc;
						}
					});
				}
			}
		});
	}
	// Added by  Anil kumar.....
	function getFamilyHistoryForcheckPreviousData(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		const today = new Date();
		const options = { year: 'numeric', month: '2-digit', day: '2-digit' };
		const formattedDate = new Intl.DateTimeFormat('en-CA', options).format(today);
		//console.log(formattedDate); 
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getFamilyHistoryForPreviousData&patientID="+patId+"&episodeId="+epdId+"&formattedDate="+formattedDate,
			dataType:"json",
			success: function(data){
			if(data.Messages.length){  
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0" ){ //alert(data.familyHistoryDesc);
							  //document.getElementById("familyHistoryTextId").value=data.familyHistoryId;
							  document.getElementById("familyHistoryTextUser").value=data.familyHistoryUser;
								document.getElementById("familyHistoryText1").value=data.familyHistoryDesc;
						}	else{
							//alert(data.familyHistoryDesc);
							//document.getElementById("familyHistoryTextId").value=data.familyHistoryId;
							document.getElementById("familyHistoryTextUser").value=data.familyHistoryUser;
							document.getElementById("familyHistoryText1").value=data.familyHistoryDesc;
						}
					});
				}
			}
		});
	}
	
	
	// added anilkumar for the occupinationa history
	function getOccupationHistoryForPreviousEncounter(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		const today = new Date();
		const options = { year: 'numeric', month: '2-digit', day: '2-digit' };
		const formattedDate = new Intl.DateTimeFormat('en-CA', options).format(today);
		//console.log(formattedDate); 
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getOccupationHistoryForPreviousEncounter&patientID="+patId+"&episodeId="+epdId+"&formattedDate="+formattedDate,
			dataType:"json",
			success: function(data){ 
			if(data.Messages.length){
				$.each(data.Messages, function(i,data){
					if(data.signOff=="" || data.signOff=="0"){
						//document.getElementById("occupationalHistoryTextId").value=data.occupId;
						document.getElementById("occupationalHistoryTextUser").value=data.ccUser;
						document.getElementById("occupationalHistoryText1").value=data.occupDesc;
					}else{
						//document.getElementById("occupationalHistoryTextId").value=data.occupId;
						document.getElementById("occupationalHistoryTextUser").value=data.ccUser;
						document.getElementById("occupationalHistoryText1").value=data.occupDesc;
					}
				});
			}
			}
		});
	}
	// added by anil kumar
	function getMedicationHistoryPreviousEncounter(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		const today = new Date();
		const options = { year: 'numeric', month: '2-digit', day: '2-digit' };
		const formattedDate = new Intl.DateTimeFormat('en-CA', options).format(today);
		//console.log(formattedDate); 
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getMedicationHistoryPreviousEncounter&patientID="+patId+"&episodeId="+epdId+"&formattedDate="+formattedDate,
			dataType:"json",
			success: function(data){ 
			if(data.Messages.length){
					var j=1;
					$.each(data.Messages, function(i,data){
						if(data.signOff=="" || data.signOff=="0"){
							//document.getElementById("medicationTextHistoryId").value=data.medHistId;
							document.getElementById("medicationHistoryText1").value=data.medHistDesc;
							document.getElementById("medicationTextHistoryUser").value=data.ccUser;
						}else{
							//document.getElementById("medicationTextHistoryId").value=data.medHistId;
							document.getElementById("medicationHistoryText1").value=data.medHistDesc;
							document.getElementById("medicationTextHistoryUser").value=data.ccUser;
						}	
					});
				}
			}
		});
	}
	
	// soccial history/
	
	function getSocialHistoryPreviousEncounter() {
	    var patId = document.getElementById('patientID').value;
	    var epdId = document.getElementById('episodeID').value;
	    var tatId = document.getElementById('tatId').value;
	    var epdType = document.getElementById('episodeType').value;

	    $.ajax({
	        type: "GET",
	        url: "ajaxAction.do?dispatch=getSocialHistoryPreviousEncounter&patientID=" + patId + "&episodeType=" + epdType + "&episodeId=" + epdId + "&tatId=" + tatId,
	        dataType: "json",
	        success: function(data) {
	            var textarea = document.getElementById("tblPersonalvalue");

	            if (data && data.Messages && data.Messages.length) { 
	                var descriptions = [];

	                $.each(data.Messages, function(i, message) {
	                    if (message) {
	                        var description = (message.signOff === "" || message.signOff === "1") ? message.histDesc : message.histDesc;
	                        
	                        if (description) {
	                            descriptions.push(description);
	                        }
	                    }
	                });

	                if (descriptions.length > 0) {
	                    textarea.value = descriptions.join("\n");
	                } else {
	                    textarea.value = ""; // Clear if no descriptions are found
	                }
	            } else {
	                textarea.value = ""; // Clear if no messages are found
	            }
	        }
	    });
	}



