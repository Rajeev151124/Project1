
			function EmplyoeeAuditLogReport(user){
				str = 'Patient Audit Log Report';
				$("#pdf").live('click',function(){
					generatePDF(false,str+' ','Employee Id : '+ document.getElementById('employeeId').value,'#EmplyoeeAuditLogReportTbl',user);
					//generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#EncounteOpenCloseReportTbl',user);
				});
				$("#EmplyoeeAuditLogReportTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  Employee Id "
									+ document.getElementById('employeeId').value,
							"bShowAll" : false
						} ]
					},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "sno" },
									{ "sName": "employee_Id" },
									{ "sName": "field_Name" },
									{ "sName": "old_Value" },
									{ "sName": "new_Value" },
									{ "sName": "Generated_Date" },
									{ "sName": "Updated_By" }
								]
				});
			}
			$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#employeeId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #employeeId ").val( ui.item.id );												
												document.getElementById("employeeId").readOnly=true;
												
												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("employeeId").value='';
													
													
													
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
			
			function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function trendAnalysisCheck(){
				if(document.getElementById('reportCategory').value=='TrendAnalysisReport'){	
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}else{
					document.getElementById('fromDate').disabled=false;
					document.getElementById('fromDate').value='';
				}
				if(document.getElementById('reportCategory').value=='CurrentInPatientCheckList'){
				   cancelMandatory();
				 }else{
					 showMandatory();
				 }
				if(document.getElementById('reportCategory').value=='EmplyoeeAuditLogReport'){	
					document.getElementById('patientIdLbl').style.display="table-cell";
					document.getElementById('patientIdTxt').style.display="table-cell";
					$('#fromDateLbl').hide();
					$('#toDateLbl').hide();
					$('#fromDateTxt').hide();
					$('#toDateTxt').hide();
				}else{
					$('#patientIdLbl').hide();
					$('#patientIdTxt').hide();
					document.getElementById('fromDateLbl').style.display="table-cell";
					document.getElementById('toDateLbl').style.display="table-cell";
					document.getElementById('fromDateTxt').style.display="table-cell";
					document.getElementById('toDateTxt').style.display="table-cell";
				}
			}
						
			function cancelMandatory(){
			    if(document.getElementById('reportCategory').value=='CurrentInPatientCheckList'){
					$('#fromDate').removeClass('input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker');
					$('#toDate').removeClass('input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker');
					$('#frmDt').hide();
					$('#toDte').hide();
					if(document.getElementById('fromDate').value=='' && document.getElementById('toDate').value!=''){				    
						document.getElementById('toDate').value='';
						document.getElementById('fromDate').value='';
					}
				}
			}
			
			
			function showMandatory(){
			   	$('#frmDt').show();
				$('#toDte').show();				  			 
			    $('#fromDate').addClass('input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker');
			    $('#toDate').addClass('input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker');
			}
		