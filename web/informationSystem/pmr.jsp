 <head>
		<style>
			.clickable {cursor: pointer;}
			td.clickable:hover {text-decoration: underline !important; }
		</style>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#pmrid tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			function visible(){
				document.getElementById("patient").style.display			=	"none";
				document.getElementById("episode").style.display			=	"none";
				document.getElementById("clinical").style.display			=	"none";
				document.getElementById("admissionCheck").style.display		=	"none";
				document.getElementById("dietPlan").style.display			=	"none";
				document.getElementById("otSchedule").style.display			=	"none";
				document.getElementById("testLab").style.display			=	"none";
				document.getElementById("testRed").style.display			=	"none";
				document.getElementById("medical").style.display			=	"none";
				document.getElementById("backid").style.display				=	"none";
			}
			
			function visiblePMR(){
				document.getElementById("mainTable").style.display			=	"table";
				document.getElementById("patient").style.display			=	"none";
				document.getElementById("episode").style.display			=	"none";
				document.getElementById("clinical").style.display			=	"none";
				document.getElementById("admissionCheck").style.display		=	"none";
				document.getElementById("dietPlan").style.display			=	"none";
				document.getElementById("otSchedule").style.display			=	"none";
				document.getElementById("testLab").style.display			=	"none";
				document.getElementById("testRed").style.display			=	"none";
				document.getElementById("medical").style.display			=	"none";
				document.getElementById("backid").style.display				=	"none";
			}
		
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					visiblePMR();
					var patientid	=	document.getElementById('patientid').value;
					var episodeid		=	document.getElementById('episodeid').value;
					var oTable1 	= 	$("#pmrid").dataTable();
					oTable1.fnDestroy();
					oTable	=	$("#pmrid").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPMR&patientid="+patientid+"&episodeid="+episodeid,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if(aData[0]!=""){
														$('td:eq(0)', nRow).addClass('clickable').click(function() {
															getPatientDetails(aData[0]);
															return false;
														});
													}
													if(aData[1]!=""){
														$('td:eq(1)', nRow).addClass('clickable').click(function() {
															getEpisodeDetails(aData[1]);
															return false;
														});
													}
													if(aData[2]!=""){
														$('td:eq(2)', nRow).addClass('clickable').click(function() {
															getClinicalDetails(aData[2]);
															return false;
														});
													}															
													if(aData[3]!=""){
														$('td:eq(3)', nRow).addClass('clickable').click(function() {
															getAdmissionDetails(aData[3]);
															return false;
														});	
													}		
													  
													if(aData[4]!=""){
														$('td:eq(4)', nRow).addClass('clickable').click(function() {
															getDietPlanDetails(aData[4]);
															return false;
														});
													}  
													if(aData[5]!=""){
														$('td:eq(5)', nRow).addClass('clickable').click(function() {
															getOTSchedulingDetails(aData[5]);
															return false;
														});
													}  
													if(aData[6]!=""){
														$('td:eq(6)', nRow).addClass('clickable').click(function() {
															getLabDetails(aData[9]);
															return false;
														});
													}
													 if(aData[7]!=""){
														$('td:eq(7)', nRow).addClass('clickable').click(function() {
															getRadDetails(aData[10]);
															return false;
														});
													} 
													if(aData[8]!=""){
														$('td:eq(8)', nRow).addClass('clickable').click(function() {
															getMedicalDetails(aData[8]);
															return false;
														});
													} 
													 if(aData[9]!=""){
														$('td:eq(9)', nRow).addClass('clickable').click(function() {
															//getTestDetails(aData[9]);
															return false;
														});
													}  
													if(aData[10]!=""){
														$('td:eq(10)', nRow).addClass('clickable').click(function() {
														//	getMedicalDetails(aData[10]);
															return false;
															});
													}  
													  
													return nRow;
												},
												"aoColumns": [
																{ "sName": "PatientID" },
																{ "sName": "EpisodeID" },
																{ "sName": "ClinicalRecordId"},
																{ "sName": "AdmissionID" },
																{ "sName": "DietPlanID" },
																{ "sName": "OTSchedulingID" },
																{ "sName": "TestID" },
																{ "sName": "resultid"},
																{ "sName": "testname" },
																{ "sName": "patresultid","bSortable": false ,"bVisible": false},
																{ "sName": "MedicalDischargeID" ,"bSortable": false ,"bVisible": false}
																
															  ]
						});	
						document.getElementById("mainTable").style.display			=	"table";
						document.getElementById("backid").style.display				=	"none";				
				});
			}); 
				
			/* Ajax Data grid*/
			var oTable;
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			
			function getPatientDetails(val){
				visible();
				document.getElementById("patient").style.display			=	"table";
				var oTable1 	= 	$("#patId").dataTable();
				oTable1.fnDestroy();
				var oTable;
				oTable	=	$("#patId").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "pmrAction.do?dispatch=searchPatientDetails&patientId="+val,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"bInfo": false,
								"bFilter": false,
								"bPaginate": false,
								"aoColumns": [
												{ "sName": "patientid" ,"bSortable": false},
												{ "sName": "patientType" ,"bSortable": false},
												{ "sName": "catagory","bSortable": false},
												{ "sName": "first","bSortable": false },
												{ "sName": "dob" ,"bSortable": false},
												{ "sName": "gender" ,"bSortable": false},
												{ "sName": "bldgroup","bSortable": false },
												{ "sName": "spouse","bSortable": false },
												{ "sName": "materialstatus" ,"bSortable": false}
												
											 ]
							});	
							document.getElementById("mainTable").style.display			=	"none";
							document.getElementById("backid").style.display				=	"table";
				}
			
				function getEpisodeDetails(val){
					visible();
					document.getElementById("episode").style.display			=	"table";
					var oTable1 	= 	$("#epId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#epId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchEpisodeDetails&episodeId="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "epId" ,"bSortable": false},
											{ "sName": "episodetype" ,"bSortable": false},
											{ "sName": "date" ,"bSortable": false},
											{ "sName": "dept","bSortable": false},
											{ "sName": "ser" ,"bSortable": false},
											{ "sName": "orderQty","bSortable": false },
											{ "sName": "cfgQty" ,"bSortable": false}
										 ]
						});	
					document.getElementById("mainTable").style.display			=	"none";
					document.getElementById("backid").style.display				=	"table";
			    }
				
				function getClinicalDetails(val){
					getChiefDetailsDetails(val);
					getReviewDetails(val);
					getProvisionalDiagDetails(val);
					getFinalDiagDetails(val);
					getPharmacyDetails(val);
					getNursingDetails(val);
					getVitalsDetails(val);
					document.getElementById("mainTable").style.display			=	"none";
					document.getElementById("backid").style.display			=	"table";
				}
				
				function getChiefDetailsDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#ccId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#ccId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchChiefComplaintsDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "cheif" ,"bSortable": false},
											{ "sName": "history" ,"bSortable": false},
											{ "sName": "sdate" ,"bSortable": false},
											{ "sName": "stime","bSortable": false},
											{ "sName": "edate" ,"bSortable": false},
											{ "sName": "etime","bSortable": false },
											{ "sName": "desc" ,"bSortable": false}
										 ]
						});	
			
			    }
				
				function getReviewDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#reId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#reId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchReviewSysDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "review" ,"bSortable": false},
											{ "sName": "exam" ,"bSortable": false},
											{ "sName": "ass" ,"bSortable": false},
											{ "sName": "find1","bSortable": false},
											{ "sName": "find2" ,"bSortable": false},
											{ "sName": "desc","bSortable": false }
										 ]
						});	
			
			    }
				
				function getProvisionalDiagDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#prId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#prId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchProvisionalDiagDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "code" ,"bSortable": false},
											{ "sName": "desc" ,"bSortable": false}
										 ]
						});	
			
			    }
				
				function getFinalDiagDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#fiId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#fiId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchFinalDiagDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "code" ,"bSortable": false},
											{ "sName": "desc" ,"bSortable": false}
										 ]
						});	
			
			    }
				
				function getNursingDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#niId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#niId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchNurseIPDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "care" ,"bSortable": false},
											{ "sName": "uom" ,"bSortable": false},
											{ "sName": "interval" ,"bSortable": false},
											{ "sName": "sdate","bSortable": false},
											{ "sName": "edate" ,"bSortable": false},
											{ "sName": "entry","bSortable": false }
										 ]
						});	
			
			    }
				
				function getVitalsDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#viId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#viId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchVitalsDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "date" ,"bSortable": false},
											{ "sName": "time" ,"bSortable": false},
											{ "sName": "pul" ,"bSortable": false},
											{ "sName": "hrt","bSortable": false},
											{ "sName": "tem" ,"bSortable": false},
											{ "sName": "temp","bSortable": false },
											{ "sName": "itr","bSortable": false }
										 ]
						});	
			
			    }
				
				function getPharmacyDetails(val){
					visible();
					document.getElementById("clinical").style.display			=	"table";
					var oTable1 	= 	$("#phaId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#phaId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPharmacyDetails&clnicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "date" ,"bSortable": false},
											{ "sName": "time" ,"bSortable": false},
											{ "sName": "pul" ,"bSortable": false},
											{ "sName": "hrt","bSortable": false},
											{ "sName": "tem" ,"bSortable": false}
										 ]
						});	
			    }
				
				function getAdmissionDetails(val){
					visible();
					document.getElementById("admissionCheck").style.display			=	"inline";
					var oTable1 	= 	$("#adId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#adId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchAdmiChecListkDetails&admissionid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false}
											
										 ]
						});	
						document.getElementById("mainTable").style.display			=	"none";
						document.getElementById("backid").style.display			=	"table";
			    }
				function getDietPlanDetails(val){
					getDietDetails(val);
					getDietPlanSubDetails(val);
					document.getElementById("mainTable").style.display			=	"none";
					document.getElementById("backid").style.display			=	"table";
				}
				
				function getDietDetails(val){
					visible();
					document.getElementById("dietPlan").style.display			=	"inline";
					var oTable1 	= 	$("#dpId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#dpId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchDietPlanDetails&dietplanid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"bInfo": false,
							"bFilter": false,
							"bPaginate": false,
							"aoColumns": [
											{ "sName": "Pname" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "modif","bSortable": false },
											{ "sName": "fdate","bSortable": false },
											{ "sName": "tdate","bSortable": false }
										 ]
						});	
			    }
				
				function getDietPlanSubDetails(val){
					visible();
					document.getElementById("dietPlan").style.display			=	"inline";
					var oTable1 	= 	$("#dsId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#dsId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchDietPlanSubDetails&dietplanid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "modif","bSortable": false }
										 ]
						});	
			    }
				
				function getOTSchedulingDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					getAnesthetistDetails(val);
					getIntraOPCheckListDetails(val);
					getPreOPCheckListDetails(val);
					getIntraOperativeTaskDetails(val);
					getPreOperativeTaskDetails(val);
					getPostOperativeTaskDetails(val);
					getAnesthesiaCareUnitDetails(val);
					getPreOperativeAssesmentDetails(val);
					getSurgeonNotesDetails(val);
					document.getElementById("mainTable").style.display			=	"none";
					document.getElementById("backid").style.display			=	"table";
				}
				
				function getAnesthetistDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#atId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#atId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchAnesthetistDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getIntraOPCheckListDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#intraOpId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#intraOpId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchIntraOPCheckListDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getPreOPCheckListDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#preId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#preId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPreOPCheckListDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getIntraOperativeTaskDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#intraId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#intraId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchIntraOperativeTaskDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false}
										 ]
						});	
				}
				
				function getPreOperativeTaskDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#taskId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#taskId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPreOperativeTaskDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getPostOperativeTaskDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#posttaskId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#posttaskId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPostOperativeTaskDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getAnesthesiaCareUnitDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#cUnitId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#cUnitId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchAnesthesiaCareUnitDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false}
										 ]
						});	
				}
				
				function getPreOperativeAssesmentDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#assId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#assId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchPreOperativeAssesmentDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false }
										 ]
						});	
				}
				
				function getSurgeonNotesDetails(val){
					visible();
					document.getElementById("otSchedule").style.display			=	"inline";
					var oTable1 	= 	$("#notesId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#notesId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchSurgeonNotesDetails&otscheduleid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							//"bInfo": false,
							"bFilter": false,
							//"bPaginate": false,
							"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false}
											
										 ]
						});	
				}
				
				function getLabDetails(val){
					visible();
					document.getElementById("testLab").style.display			=	"inline";
					var oTable1 	= 	$("#testIdLab").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#testIdLab").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchLabDetails&resultid="+val,
							"bProcessing": true,
							"bJQueryUI": true,
							//"bFilter": false,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"bInfo": false,
							"bFilter": false,
							"bPaginate": false,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false}
										 ]
						});	
						document.getElementById("mainTable").style.display			=	"none";
						document.getElementById("backid").style.display			=	"table";
				}
				
				function getRadDetails(val){
					visible();
					document.getElementById("testRed").style.display			=	"inline";
					var oTable1 	= 	$("#testIdRed").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#testIdRed").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchRadDetails&resultid="+val,
							"bProcessing": true,
							"bJQueryUI": true,
							//"bFilter": false,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"bInfo": false,
							"bFilter": false,
							"bPaginate": false,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false}
										 ]
						});	
						document.getElementById("mainTable").style.display			=	"none";
						document.getElementById("backid").style.display			=	"table";
				}
				
				function getMedicalDetails(val){
					visible();
					document.getElementById("medical").style.display			=	"inline";
					var oTable1 	= 	$("#meId").dataTable();
					oTable1.fnDestroy();
					var oTable;
					oTable	=	$("#meId").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "pmrAction.do?dispatch=searchMedicalDetails&medicalid="+val,
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"bInfo": false,
							"bFilter": false,
							"bPaginate": false,
							//"aLengthMenu": [[5,10, 25, 50, -1], [5,10,25, 50, "All"]],
							//"iDisplayLength": 5,
							"aoColumns": [
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false},
											{ "sName": "room" ,"bSortable": false},
											{ "sName": "bed" ,"bSortable": false},
											{ "sName": "epidate","bSortable": false},
											{ "sName": "reaction","bSortable": false },
											{ "sName": "dietProf" ,"bSortable": false},
											{ "sName": "type","bSortable": false},
											{ "sName": "prefrence" ,"bSortable": false}
											
										 ]
						});	
						document.getElementById("mainTable").style.display			=	"none";
						document.getElementById("backid").style.display			=	"table";
				}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>PMR Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="pmrAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>PatientID</td>
									<td><input type="text" id="patientid" name="patientid" /></td>
									<td>EpisodeID</td>
									<td><input type="text" id="episodeid" name="episodeid" /></td>
									<td><input type="button" id="search" name="search" value="Search" /></td>
								</tr>
							</table>
						</div>
						<div id="mainTable" style="display:none;">
							<table id="pmrid" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PatientID</th>
										<th>EpisodeID</th>
										<th>Consultation</th>
										<th>Nursing</th>
										<th>DietPlanID</th>
										<th>Operation TheaterID</th>
										<th>LabTestID</th>
										<th>RadiologyTestID</th>
										<th>Discharge Identity No</th>
										<th>LabID</th>
										<th>RedID</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="patient" style="display:none;width:100%;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Patient Details</legend></fieldset></div>
							<table id="patId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PatientID</th>
										<th>Type</th>
										<th>Category</th>
										<th>PatienttName</th>
										<th>DOB</th>
										<th>Gender</th>
										<th>BloodGroup</th>
										<th>Spouse</th>
										<th>MaritalStatus</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="episode" style="display:none;width:100%;" >
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Episode Details</legend></fieldset></div>
							<table id="epId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>EpisodeID</th>
										<th>Episode Type</th>
										<th>Generated Date</th>
										<th>Department</th>
										<th>Service</th>
										<th>Order Qty</th>
										<th>Confirmed Qty</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id ="clinical" style="display:none;width:100%;">
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend><h3><center>Clinical Record Details</center></h3></legend></fieldset></div>
							<div><fieldset class="step"><legend>Chief Complaints</legend></fieldset></div>
							<table id="ccId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Chief Complaints</th>
										<th>History</th>
										<th>Description</th>
										<th>Start Date</th>
										<th>Start TIme</th>
										<th>End Date</th>
										<th>End Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend>Review Of Systems</legend></fieldset></div>
							<table id="reId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Review System</th>
										<th>Examination</th>
										<th>Assessment</th>
										<th>Finding 1</th>
										<th>Finding 2</th>
										<th>Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend>Provisional Diagnosis</legend></fieldset></div>
							<table id="prId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>code</th>
										<th>Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend>Final Diagnosis</legend></fieldset></div>
							<table id="fiId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>code</th>
										<th>Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						   <div>&nbsp;</div>
							<div><fieldset class="step"><legend>Pharmacy</legend></fieldset></div>
							<table id="phaId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>MaterailServeceID</th>
										<th>MaterialServiceName</th>
										<th>Uom</th>
										<th>Duration</th>
										<th>Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table> 
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend>Instructions to Nurse</legend></fieldset></div>
							<table id="niId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Care Type</th>
										<th>UOM</th>
										<th>Interval</th>
										<th>Start Date</th>
										<th>End Date</th>
										<th>No.Entries</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend>Vitals</legend></fieldset></div>
							<table id="viId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Vital Date</th>
										<th>Vital Time</th>
										<th>Comments</th>
										<th>Pulse Rate</th>
										<th>Heart Rate</th>
										<th>TemperatureFrom</th>
										<th>Temperature</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="admissionCheck" style="display:none;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing AdmissionCheckList </legend></fieldset></div>
							<table id="adId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>RunningID</th>
										<th>EpisodeID</th>
										<th>NurseID</th>
										<th>Nurse Name</th>
										<th>DoctorID</th>
										<th>Doctor Name</th>
										<th>ID Band On</th>
										<th>Consent Taken</th>
										<th>History Physical Completed</th>
										<th>Proposed Care</th>
										<th>OutCome Result</th>
										<th>Possible Complication</th>
										<th>Cost Awareness</th>
										<th>Created By </th>
										<th>Created Date</th>
										<th>Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="dietPlan" style="display:none;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>DietPlan Details</legend></fieldset></div>
							<table id="dpId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PatientName</th>
										<th>Room</th>
										<th>Bed</th>
										<th>EpisodeGeneratedDate</th>
										<th>Reactions</th>
										<th>Diet Profile</th>
										<th>Diet Type</th>
										<th>Diet Preference</th>
										<th>Diet Modifier</th>
										<th>From Date</th>
										<th>To Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Diet Details</legend></fieldset></div>
							<table id="dsId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>DietPlanID</th>
										<th>ServiceTime</th>
										<th>PayerPlan</th>
										<th>Service Name</th>
										<th>Service Price</th>
										<th>Quantity</th>
										<th>Calories</th>
										<th>Min Amount</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="otSchedule" style="display:none;">
							<div>&nbsp;</div>
							<div><fieldset class="step"><legend><h3><center>OT Process</center></h3></legend></fieldset></div>
							<div ><fieldset class="step"><legend>Anesthetist Intra Operative</legend></fieldset></div>
							<table id="atId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Start Date</th>
										<th>End Date</th>
										<th>AnesthesiaType</th>
										<th>Patient Position</th>
										<th>Antisialogogue</th>
										<th>Ett Size</th>
										<th>Induction Agent</th>
										<th>Inhalation Agent</th>
										<th>IV CATH</th>
										<th>Muscle Relaxant</th>
										<th>Narcotics</th>
										<th>Ventilation</th>
										<th>O2</th>
										<th>N2o</th>
										<th>Local Anesthesia Used</th>
										<th>LpNeedleUsed</th>
										<th>SiteOfInjection</th>
										<th>IntraOp Complications</th>
										<th>Anesthetist Notes</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing Intra OP Check List</legend></fieldset></div>
							<table id="intraOpId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>NurseID</th>
										<th>PatientID</th>
										<th>Procedure Performed</th>
										<th>ConsentTaken</th>
										<th>BowelWashGiven</th>
										<th>BloodArranged</th>
										<th>PreOpMedicationGiven</th>
										<th>SiteMarkingDone</th>
										<th>PartPreparationDone</th>
										<th>InvestigationDone</th>
										<th>ValuableRemoved</th>
										<th>IdBandOn</th>
										<th>AllergyBandOn</th>
										<th>OperationDate</th>
										<th>OperationStartTime</th>
										<th>OperationEndTime</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing Pre OP Check List</legend></fieldset></div>
							<table id="preId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>NurseID</th>
										<th>PatientID</th>
										<th>Procedure Performed</th>
										<th>ConsentTaken</th>
										<th>BowelWashGiven</th>
										<th>BloodArranged</th>
										<th>PreOpMedicationGiven</th>
										<th>SiteMarkingDone</th>
										<th>PartPreparationDone</th>
										<th>InvestigationDone</th>
										<th>ValuableRemoved</th>
										<th>IdBandOn</th>
										<th>AllergyBandOn</th>
										<th>OperationDate</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing Intra Operative Task</legend></fieldset></div>
							<table id="intraId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>OT Set up Start Date</th>
										<th>OT Set up Start Time</th>
										<th>OT Set up end Date</th>
										<th>OT Set Up End Time</th>
										<th>OT Start Time</th>
										<th>OT End Time</th>
										<th>Anesthesia Start Date</th>
										<th>Anesthesia Start Time</th>
										<th>Anesthesia End Date</th>
										<th>Anesthesia End Time</th>
										<th>Surgery Start Time</th>
										<th>Surgery End Time</th>
										<th>Primary Procedure Start time</th>
										<th>Primary Procedure End time</th>
										<th>Additional Procedure Start Time</th>
										<th>Additional Procedure End Time</th>
										<th>OT clean up Time</th>
										<th>OT clean End Time</th>
										<th>Pre Procedure Count</th>
										<th>Post Procedure Count</th>
										<th>Count Done</th>
										<th>Sent to lab</th>
										<th>Soiled</th>
										<th>Comments</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing Pre Operative Task</legend></fieldset></div>
							<table id="taskId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Pre Anesthesia Check</th>
										<th>Procedure</th>
										<th>Part Preparation Code</th>
										<th>NPO</th>
										<th>Start Date</th>
										<th>Water Allowed</th>
										<th>Enema/Bowel Wash Code</th>
										<th>Valuables Removed</th>
										<th>Patient Life Support</th>
										<th>Tracheostomy</th>
										<th>Tranctions/pop</th>
										<th>Drains</th>
										<th>Urinary Catheter</th>
										<th>Pace Maker</th>
										<th>Nurse ID</th>
										<th>Comments</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Nursing Post Operative Task</legend></fieldset></div>
							<table id="posttaskId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Intra OP Complications</th>
										<th>If Intubated</th>
										<th>Inspiratory Rate</th>
										<th>Expiratory Rate</th>
										<th>Tidal Volume</th>
										<th>Minute Volume</th>
										<th>Air Pressure</th>
										<th>Oxyzen level</th>
										<th>Saturation</th>
										<th>isExtubation</th>
										<th>AnesthetistID</th>
										<th>NurseID</th>
										<th>Invasive Lines In Si</th>
										<th>Dressing</th>
										<th>Patient Transfer</th>
										<th>Nurse Notes</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Post Anesthesia Care Unit</legend></fieldset></div>
							<table id="cUnitId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PrimaryID</th>
										<th>Additional ProcedureID</th>
										<th>Special Instruction</th>
										<th>Patient Transfer</th>
										<th>Anesthetist Comment</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>POA - Pre Operative Assesment</legend></fieldset></div>
							<table id="assId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Procedure Date</th>
										<th>IsPreviousAnesthesiaUsed</th>
										<th>Pre Anesthesia Complication</th>
										<th>Peri. Pulses</th>
										<th>Oral Cavity</th>
										<th>Neck Exam</th>
										<th>Thromboembolism Risk</th>
										<th>Assessment Notes</th>
										<th>Associated Notes</th>
										<th>Anesthesia Planned</th>
										<th>Pre OP Instruction</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Surgeon Notes</legend></fieldset></div>
							<table id="notesId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PatientID</th>
										<th>EpisodeID</th>
										<th>OperationTheaterID</th>
										<th>SurgeonID</th>
										<th>Asst.SurgeonID</th>
										<th>AnesthetistID</th>
										<th>Asst.AnesthetistID</th>
										<th>Scrub Nurse</th>
										<th>Circulatory Nurse</th>
										<th>TechnicianID</th>
										<th>SurgeonNotes</th>
										<th>BiopsyPerformed</th>
										<th>Generated By</th>
										<th>Generated Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="testLab" style="display:none;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Lab Process</legend></fieldset></div>
							<table id="testIdLab" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Lab Name</th>
										<th>SampleID</th>
										<th>Sample Type</th>
										<th>Samp.Collected Date</th>
										<th>Test ID</th>
										<th>Test Name</th>
										<th>Parameter of Test ID</th>
										<th>Result</th>
										<th>Lower Specification</th>
										<th>Upper Specification</th>
										<th>Commnets</th>
										<th>Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						
						<div id="testRed" style="display:none;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Radiology Process</legend></fieldset></div>
							<table id="testIdRed" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>PatientResultID</th>
										<th>PatientAcknowledgementID</th>
										<th>Result</th>
										<th>SensitiveResult</th>
										<th>Status</th>
										<th>Procedural</th>
										<th>PostProceduralID</th>
										<th>Generated By</th>
										<th>Generated Date</th>
										<th>Comments</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						<div id="medical" style="display:none;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Discharge Process</legend></fieldset></div>
							<table id="meId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>EpisodeID</th>
										<th>DischargeID</th>
										<th>Discharge Date</th>
										<th>Discharge Time</th>
										<th>Death Date</th>
										<th>Death Time</th>
										<th>Cause Of Death</th>
										<th>Entry Date</th>
										<th>DoctorID</th>
										<th>Resource</th>
										<th>Patient Status</th>
										<th>Progress Of Stay</th>
										<th>Resource</th>
										<th>Follow Up</th>
										<th>Time Frame</th>
										<th>Appointment Date</th>
										<th>Hospital Course</th>
										<th>Created By </th>
										<th>Created Date</th>
										<th>Time</th>
										<th>Advice</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					
						<div id ="backid" style="display:none;"><input type="button" id="back" name="back" value="BACK" onclick="visiblePMR()"/></div>	
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
				</form>
			</div>
		</div>
    </body>