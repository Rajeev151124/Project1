	$(function() {
		$("#templateId").change(function() {
			var patId=document.getElementById('patientId').value;
			var episodeId=document.getElementById('episodeId').value;
			var tempId=document.getElementById('templateId').value;
			var patientCatId = document.getElementById("categoryPat").value;
			var element		= 	document.getElementById("templateId");
			var templateName = 	element.options[element.selectedIndex].text;
			var vTemp	=	document.getElementById("tempc").innerHTML;
			var vPR		=	document.getElementById("heart").innerHTML;
			var	vRR		=	document.getElementById("resp").innerHTML;
			var	vLowBP	=	document.getElementById("lowBP").innerHTML;
			var	vHighBP	=	document.getElementById("highBP").innerHTML;
			var	vSPO2	=	document.getElementById("spo").innerHTML;
			var vWeight	=	document.getElementById("weight").innerHTML;
			var vHeight	=	document.getElementById("height").innerHTML;
			var vBMI	=	document.getElementById("bmiVit").innerHTML;
			//console.log(vTemp+"---"+vPR+"---"+vRR+"-----"+vBP+"----"+vSPO2+"-----"+vWeight+"---"+vHeight+"----"+vBMI);
			if(tempId=='opNote' || tempId=="ipNote" || tempId=="dischargeNote" || tempId=="opFollowUpNote" || tempId=="neuroClinicalNote" ){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId='+tempId+'&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;
				popupdialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			}else if(tempId=='PrescriptionNote'){
				//alert(123456);
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId='+tempId+'&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;
				window.open(url, '123', 'scrollbars=yes,width=1000,height=580,left=0,top=0');
			}else if(tempId=='mealNote'){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='mealPlan.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'123','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
				//var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}else if(tempId=='rylesTubeNote'){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='rylesTubeFeedNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'123','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
				//var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;')
			}else if(tempId=='physiotherapyNote'){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='physiotherapyNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'123','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
				//var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;')
			}else if(tempId=='OPPrescriptionNote'){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId='+tempId+'&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;
				popupdialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			}else if(tempId=='CovidScreenCheckList'){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='CovidScreen.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'123','width=900,height=1500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
				//var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;')
			} else if(tempId=="ancNote"){
		          if(patientCatId!="" && document.getElementById("episodeType").value=="opd"){
					   var patientEntCatId=patientCatId;
					   var catValueDesc='ancNote';
					     if(patientEntCatId!="null" && patientEntCatId!=""){
							$.ajax({
									type: "POST",
									url: "ajaxAction.do?dispatch=checkWeatherPatientIsEligibleTheTransaction&patientEntCatId="+patientEntCatId+"&entScreenMapCode="+catValueDesc+"&patId="+patId,
									dataType:"json",
									success: function(data){
										if(data.Messages.length){
											$.each(data.Messages, function(i,data){
												transApproved=data.transApproved;
												if(transApproved=="transApproved" ){
												//Sucuess
														$("#templateId").val('');
					                                    $("#searchData").empty();
				                          	            $("#displayTemplate").empty();
					                               document.getElementById("save").style.display="none";
					                               document.getElementById("SignOff").style.display="none";
					                               var url='ANCNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					                               window.open(url,'123','width=900,height=1500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
												}else{
													alert('Employee is not eligible for this service');
													return false;
												}
											});
										}else{
											alert('Employee is not eligible for this service');
											return false;
										}
										}
								  });
								}else{
									alert("Category Not Mapped")
								}
				}else{
	                                                    $("#templateId").val('');
					                                    $("#searchData").empty();
				                          	            $("#displayTemplate").empty();
					                               document.getElementById("save").style.display="none";
					                               document.getElementById("SignOff").style.display="none";
					                               var url='ANCNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					                               window.open(url,'123','width=900,height=1500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
	            }
					
				}
			
			
			else if(tempId!=""){
				$("#searchData").empty();
				document.getElementById("save").style.display="table";
				document.getElementById("SignOff").style.display="table";
				var templateId = $(this).val();
				var draftValue	=	0;
				//alert("id value"+templateId);
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=searchDraft&templateId="+templateId+"&patientId="+patId+"&episodeId="+episodeId,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$("#displayTemplate").empty();
							$.each(data.Messages, function(i,data){
								if(data.draft ==0){
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchTemplate&templateId="+templateId,
										dataType:"json",
										success: function(data){
										var k="";
										var k1="";
										var dir;
										var k2="";
										var tableName;
										var flag	=	true;
										var count	= 3;
										var row=0;
										var widthValue=0;
										var dateText="";
										var timeText="";
										var dateTimeText="";
										var vitalFlag	= false;
										var myArray = new Array();//sudhakar
											if(data.Messages.length){
												$("#displayTemplate").empty();
												$.each(data.Messages, function(i,data){
													if(data.textType	==	"Label" && data.display != null){
														dir		=	data.display
														if(!flag){
															$('#'+tableName).append(k);
															$('#'+tableName).append(k1);
															k="";
															k1="";
															for(var m=2;m<=row;m++){
																var dump	="";
																var $tr = $('#'+tableName).find("tbody tr:last").clone();
																$tr.find("input,select,textarea").attr("name", function()
																{
																	var parts = this.id.match(/(\D+)(\d+)$/);
																	return parts[1] + ++parts[2];
																}).attr("id", function(){
																	var parts = this.id.match(/(\D+)(\d+)$/);
																	return parts[1] + ++parts[2];
																}).val("");
																$('#'+tableName).find("tbody tr:last").after($tr);
																$tr.find("input,select,textarea").attr("name", function()
																{
																	var parts = this.id.match(/(\D+)(\d+)$/);
																	//console.log("name-----"+parts[0]);
																	if(dump != parts[0]){
																		if($('*[name='+parts[0]+']').attr('type')==undefined){
																		var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
																		}else{
																			var type=$('*[name='+parts[0]+']').attr('type');
																		}
																		var aObj={"textType":type,"textFieldName":parts[0]}
																		//$("#displayTemplate").append(k);
																		//alert(aObj);
																		dump	=	parts[0];
																		myArray.push(aObj);
																	}
																})
															}
															createDatePiker2(dateText,row);
															createTimePiker2(timeText,row);
															createDateTimePiker2(dateTimeText,row);
															//createDatePiker(dateText,row);
															//createTimePiker(timeText,row);
															//createDateTimePiker(dateTimeText,row);
															dateText="";
															timeText="";
															dateTimeText="";
															//var JSONString	=	JSON.stringify(myArray);
															//alert(JSONString.toString())
															//document.getElementById("saveData").value	=	JSONString.toString();
															flag=true;
														}else{
															$("#displayTemplate").append(k);
															k="";
															flag=true;
														}	
													}
													if(dir	==	"Vertical"){
														if(data.textType =="Label"){
															vitalFlag	= false;
															k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr>"
															$("#displayTemplate").append(k);
															k="";
															if((data.textFieldName =="Vital Parameters") || (data.textFieldName =="Vital Signs") || (data.textFieldName =="Objective Parameters")){
																vitalFlag	= true;
															}
														}
														//console.log(vitalFlag+"----"+data.textType+"--"+data.textFieldName);
														if(vitalFlag){
															if(data.textType =="Text"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																	if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
																}
																//alert(data.textFieldName);
																k=k+"</td><td><input type=text id='"+comId+"' name='"+comId+"' ";
																
																if(comId=="Temp"){
																	if(vTemp!=''){
																		//k = k+"value='"+vTemp+" &deg;F' ";
																		k = k+"value='"+vTemp+" F' ";
																	}
																}else if(comId=="PR"){
																	if(vPR!=''){
																		k = k+"value='"+vPR+" /Min' ";
																	}
																}else if(comId=="RR"){
																	if(vRR!=''){
																		k = k+"value='"+vRR+" /Min' ";
																	}
																}else if(comId=="BP"){
																	if(vLowBP!=''){
																		k = k+"value='"+vLowBP+"/"+vHighBP+" mmHg' ";
																	}
																}else if(comId=="SPO2"){
																	if(vSPO2!=''){
																		k = k+"value='"+vSPO2+" %' ";
																	}
																}else if(comId=="Weight"){
																	if(vWeight!=''){
																		k = k+"value='"+vWeight+" KGs' ";
																	}
																}else if(comId=="Height"){
																	if(vHeight!=''){
																		k = k+"value='"+vHeight+" Cms' ";
																	}
																}else if(comId=="BMI"){
																	if(vBMI!=''){
																		k = k+"value='"+vBMI+"' ";
																	}
																}
																if(data.textOption!="Optional"){
																	k = k+"class='input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
																}else{
																	k = k+"class='input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
																}
																/*if(comId=="Temp"){
																	k = k+"<sup>o</sup>F";
																}else if(comId=="PR"){
																	k = k+"<b>/Min</b>";
																}else if(comId=="RR"){
																	k = k+"<b>/Min</b>";
																}else if(comId=="BP"){
																	k = k+"<b>mmHg</b>";
																}else if(comId=="SP"){
																	k = k+"<b>%</b>";
																}else if(comId=="Weight"){
																	k = k+"<b>KGs</b>";
																}else if(comId=="Height"){
																	k = k+"<b>Cms</b>";
																}*/
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																k="";
															}
														}else{
															if(data.textType =="Text"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																	if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
																}
																//alert(data.textFieldName);
																k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
																}else{
																	k = k+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
																}
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="TextArea"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																if(data.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																}
																k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') class=";
																if(data.textOption!="Optional"){
																	k = k+"'validate[required,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
																}else{
																	k = k+"'validate[optional,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
																}
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="CheckBox"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																if(data.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																}
																k=k+"</td><td style='text-align:left'>"
																var temp	= data.textFieldValue;
																var check1	=	temp.split(",");
																for(var i=0;i<check1.length;i++){
																	k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
																	if(data.textOption!="Optional"){
																		k = k+"'validate[required]' />"	
																	}else{
																		k = k+"'validate[optional]' />"	
																	}
																	k=k+check1[i];
																}
																k = k+"</td></tr>";		
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="Radio"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																if(data.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																}
																k=k+"</td><td style='text-align:left'>"
																var temp	= 	data.textFieldValue;
																var check1	=	temp.split(",");
																for(var i=0;i<check1.length;i++){
																	k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
																	if(data.textOption!="Optional"){
																		k = k+"'validate[required]' />"	
																	}else{
																		k = k+"'validate[optional]' />"	
																	}
																	k=k+check1[i];
																}
																k = k+"</td></tr>";		
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="Dropdown"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																if(data.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																}
																k=k+"</td><td style='text-align:left'>"
																var temp	=	data.textFieldValue;
																var check1	=	temp.split(",");
																k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_mdropdown validate[required]' >"	
																}else{
																	k = k+"'input_field_mdropdown validate[optional]' >"	
																}
																k=k+"<option value=''>Select</option>";
																for(var i=0;i<check1.length;i++){
																	k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
																}
																k = k+"</select></td></tr>";		
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="ListBox"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																if(data.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																}
																k=k+"</td><td style='text-align:left'>"
																var temp	=	data.textFieldValue;
																var check1	=	temp.split(",");
																k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_mdropdown validate[required]' >"	
																}else{
																	k = k+"'input_field_mdropdown validate[optional]' >"	
																}
																for(var i=0;i<check1.length;i++){
																	k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
																}
																k = k+"</select></td></tr>";		
																$("#displayTemplate").append(k);
																k="";
															}
															if(data.textType =="Date"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																	if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
																}
																//alert(data.textFieldName);
																k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
																if(data.textOption!="Optional"){
																	//k = k+"'input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker]' maxlength='"+data.textSize+"' />"	
																	k = k+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
																}else{
																	k = k+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
																}
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																//$('#'+data.textFieldName).timepicker({});
																$('#'+comId).datepicker({
																	dateFormat: 'dd/mm/yy',
																	changeMonth: true,
																	changeYear: true,
																});
																k="";
															}
															if(data.textType =="Time"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																	if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
																}
																//alert(data.textFieldName);
																k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_medium validate[required]'/>"	
																}else{
																	k = k+"'input_field_medium validate[optional]'/>"
																}
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																$('#'+comId).timepicker({});
																k="";
															}
															if(data.textType =="DateTime"){
																var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
																	if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
																}
																//alert(data.textFieldName);
																k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_medium validate[required] text-input datepicker'/>"	
																}else{
																	k = k+"'input_field_medium validate[optional] text-input datepicker'/>"
																}
																k = k+"</td></tr>";
																$("#displayTemplate").append(k);
																$('#'+comId).datepicker({
																	dateFormat: 'dd/mm/yy',
																	changeMonth: true,
																	changeYear: true,
																	onSelect: function(datetext){
																		var d = new Date(); // for now
																		datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																		$('#'+comId).val(datetext);
																	},
																});
																k="";
															}
														}
														
														
														//var aObj={"textType":data.textType,"textFieldName":data.textFieldName}
														var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
													}else{
														if(data.textType =="Label"){
															var colCount	=	data.column;
															var sp	=	data.textFieldName;
															tableName = sp.replace(/[^A-Za-z]+/g, '');
															//var sp	=	data.textFieldName;
															//tableName		=	sp.split(" ")[0];
															//k="<tr><td><table id='"+tableName+"' name='"+tableName+"'><tr><td colspan='2'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td><td><input type='button' id='addRow' value='Add row' onclick=insRow('"+tableName+"'); /></td></tr></table></td></tr>"
															k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
															$("#displayTemplate").append(k);
															k="";
															row=data.row;
															//alert(row+"----"+colCount);
															widthValue=parseInt(100/colCount);
															//alert(widthValue);
														}
														if(data.textType =="Text"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															//k1=k1+"<td><input type=text id='"+data.textFieldName+"' name='"+data.textFieldName+"' class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
															}else{
																k1 = k1+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
															}
															k1 = k1+"</td>";
														}
														if(data.textType =="TextArea"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																//k1=k1+"<tr><td><input type=text id='"+data.textFieldName+"1' name='"+data.textFieldName+"1' class=";
																k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															//k1=k1+"</td><td><textarea id='"+data.textFieldName+"' name='"+data.textFieldName+"' class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_large validate[required,maxSize["+data.textSize+"]]' />"	
															}else{
																k1 = k1+"'input_field_large validate[optional,maxSize["+data.textSize+"]]' />"	
															}
															k1 = k1+"</td>";	
														}
														if(data.textType =="CheckBox"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																//k1=k1+"<tr><td><input type=checkbox id='"+data.textFieldName+"1' name='"+data.textFieldName+"1' class=";
																k1=k1+"<tr><td width='"+widthValue+"%'>";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'>";
															}
															var temp	= data.textFieldValue;
															var check1	=	temp.split(",");
															for(var i=0;i<check1.length;i++){
																k1=k1+"<input type=checkbox id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
																if(data.textOption!="Optional"){
																	k1 = k1+"'validate[required]' />"	
																}else{
																	k1 = k1+"'validate[optional]' />"	
																}
																k1=k1+check1[i];
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															k1 = k1+"</td>";
														/*	k ="<td><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td>"
															var temp	= data.textFieldValue;
															var check1	=	temp.split(",");
															for(var i=0;i<check1.length;i++){
																k=k+"<input type=checkbox id='"+data.textFieldName+"' name='"+data.textFieldName+"' value='"+check1[i]+"' class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_medium validate[required]' />"	
																}else{
																	k = k+"'input_field_medium validate[optional]' />"	
																}
																k=k+check1[i];
															}
															k = k+"</td>";		
															$("#displayTemplate").append(k);
															k="";*/
														}
														if(data.textType =="Radio"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																//k1=k1+"<tr><td><input type=checkbox id='"+data.textFieldName+"1' name='"+data.textFieldName+"1' class=";
																k1=k1+"<tr><td width='"+widthValue+"%'>";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'>";
															}
															var temp	= data.textFieldValue;
															var check1	=	temp.split(",");
															for(var i=0;i<check1.length;i++){
																k1=k1+"<input type=radio id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
																if(data.textOption!="Optional"){
																	k1 = k1+"'validate[required]' />"	
																}else{
																	k1 = k1+"'validate[optional]' />"	
																}
																k1=k1+check1[i];
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															k1 = k1+"</td>";
															/*k ="<td><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td>"
															var temp	= 	data.textFieldValue;
															var check1	=	temp.split(",");
															for(var i=0;i<check1.length;i++){
																k=k+"<input type=radio id='"+data.textFieldName+"' name='"+data.textFieldName+"' value='"+check1[i]+"' class=";
																if(data.textOption!="Optional"){
																	k = k+"'input_field_medium validate[required]' />"	
																}else{
																	k = k+"'input_field_medium validate[optional]' />"	
																}
																k=k+check1[i];
															}
															k = k+"</td>";		
															$("#displayTemplate").append(k);
															k="";*/
														}
														if(data.textType =="Dropdown"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															var temp	=	data.textFieldValue;
															var check1	=	temp.split(",");
															//k1=k1+"<td><select  id='"+data.textFieldName+"' name='"+data.textFieldName+"'  class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_mdropdown validate[required]' >"	
															}else{
																k1 = k1+"'input_field_mdropdown validate[optional]' >"	
															}
															k1=k1+"<option value=''>Select</option>";
															for(var i=0;i<check1.length;i++){
																k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
															}
															k1 = k1+"</select></td>";		
															//$("#displayTemplate").append(k);
															//k="";
														}
														if(data.textType =="ListBox"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															var temp	=	data.textFieldValue;
															var check1	=	temp.split(",");
															//k1=k1+"<td><select  id='"+data.textFieldName+"' name='"+data.textFieldName+"'  class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_mdropdown validate[required]' >"	
															}else{
																k1 = k1+"'input_field_mdropdown validate[optional]' >"	
															}
															for(var i=0;i<check1.length;i++){
																k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
															}
															k1 = k1+"</select></td>";
																/*k ="<td><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td>"
															var temp	=	data.textFieldValue;
															var check1	=	temp.split(",");
															k=k+"<select  id='"+data.textFieldName+"' name='"+data.textFieldName+"' multiple size='5'  class=";
															if(data.textOption!="Optional"){
																k = k+"'input_field_mdropdown validate[required]' >"	
															}else{
																k = k+"'input_field_mdropdown validate[optional]' >"	
															}
															for(var i=0;i<check1.length;i++){
																k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
															}
															k = k+"</select></td>";		
															$("#displayTemplate").append(k);
															k="";*/
														}
														if(data.textType =="Date"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															//k1=k1+"<td><input type=text id='"+data.textFieldName+"' name='"+data.textFieldName+"' class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
																//k1 = k1+"'input_field_medium validate[required,custom[onlyLetterSp],maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
															}else{
																k1 = k1+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
															}
															k1 = k1+"</td>";
															/*$('#'+data.textFieldName).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
															});*/
															if(dateText == ""){
																//dateText	=	comId+'1';
																dateText	=	comId;
															}else{
																//dateText	=	dateText+'@'+ comId+'1';
																dateText	=	dateText+'@'+ comId;
															}
															//alert("====dateText===="+dateText);
														}
														if(data.textType =="Time"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															//k1=k1+"<td><input type=text id='"+data.textFieldName+"' name='"+data.textFieldName+"' class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
																//k1 = k1+"'input_field_medium validate[required,custom[onlyLetterSp],maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
															}else{
																k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
															}
															k1 = k1+"</td>";
															if(timeText == ""){
																timeText	=	comId;
															}else{
																timeText	=	timeText+'@'+comId;
															}
															//$('#'+data.textFieldName).timepicker({}); 
														}
														if(data.textType =="DateTime"){
															var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
															if(flag){
																k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
																flag= false;
															}else{
																k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
																k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
															}
															if(data.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span></td>"
															}else{
																k = k+"</td>"
															}
															//k1=k1+"<td><input type=text id='"+data.textFieldName+"' name='"+data.textFieldName+"' class=";
															if(data.textOption!="Optional"){
																k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
																//k1 = k1+"'input_field_medium validate[required,custom[onlyLetterSp],maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
															}else{
																k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
															}
															k1 = k1+"</td>";
															if(dateTimeText == ""){
																dateTimeText	=	comId;
															}else{
																dateTimeText	=	dateTimeText+'@'+comId;
															}
															/*$('#'+data.textFieldName).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
																onSelect: function(datetext){
																	var d = new Date(); // for now
																	datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																	$('#'+data.textFieldName).val(datetext);
																},
															});*/
														}
														var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^A-Za-z]+/g, '')+'1'}
													}//Horizontal else
													//var aObj={"textType":data.textType,"textFieldName":data.textFieldName+'1'}
													//var aObj={"textType":data.textType+'1',"textFieldName":data.textFieldName}
													//$("#displayTemplate").append(k);
													myArray.push(aObj);
												});
												if(!flag){
													k=k+"</tr>";
													k1=k1+"</tr>";
													//alert("k..?"+k);
													//alert("k1..?"+k1);
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
													for(var m=2;m<=row;m++){
														var dump="";
														var $tr = $('#'+tableName).find("tbody tr:last").clone();
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).attr("id", function(){
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).val("");
														$('#'+tableName).find("tbody tr:last").after($tr);
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															//console.log("name-----"+parts[0]);
															if(dump != parts[0]){
																if($('*[name='+parts[0]+']').attr('type')==undefined){
																	var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
																}else{
																	var type=$('*[name='+parts[0]+']').attr('type');
																}
																var aObj={"textType":type,"textFieldName":parts[0]}
																//$("#displayTemplate").append(k);
																//alert(aObj);
																dump	=	parts[0];
																myArray.push(aObj);
															}	
														})
													}
													createDatePiker(dateText,row);//Sandeep
													createTimePiker(timeText,row);
													createDateTimePiker(dateTimeText,row);
													dateText="";
													timeText="";
													dateTimeText="";
													//var JSONString	=	JSON.stringify(myArray);
													//alert(JSONString.toString())
													//document.getElementById("saveData").value	=	JSONString.toString();
													flag=true;
												}else{
													$("#displayTemplate").append(k);
													k="";
													flag=true;
												}
											}
											var JSONString	=	JSON.stringify(myArray);
											//alert(" value"+JSONString.toString());
											//console.log("---"+JSONString.toString())
											document.getElementById("saveData").value	=	JSONString.toString();
											$("#clinicalForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
											k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
											$("#displayTemplate").append(k);
											k="";
											k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
											$("#displayTemplate").append(k);
											k="";
											k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
											$("#displayTemplate").append(k);
											k="";
											k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
											$("#displayTemplate").append(k);
											k="";
											k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
											$("#displayTemplate").append(k);
											k="";
											if(templateName.toUpperCase()=="WELLS DVT SCORE"){
												document.getElementById("WellsDVTScoreRow").style.display="table-row";
											}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
												document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
											}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
												document.getElementById("nutritionalAssessmentRow").style.display="table-row";
											}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
												document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
											}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
												document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
											}
										}	
									});
									
								}else{
									$("#displayTemplate").empty();
									var dateText="";
									var timeText="";
									var dateTimeText="";
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchTemplateRecoredData&patientId="+patId+"&templateId="+tempId+"&episodeId="+episodeId,
										dataType:"json",
										success: function(data){
											if(data.Messages.length){
												var j=0;
												$.each(data.Messages, function(i,small){
													$.each(small, function(property, cheif) {
													var date;
													var generatedBy;
													var templateCount;
													var templateID;
													var templateDesc;
													var flag = true;
													var k="";
													var k1="";
													var flag2=true;
													var tableName;
													var count=0;
													var column=0;
													var widthValue=0;
													//var j=0;
													header=0;
													var myArray = new Array();
														$.each(cheif, function(s,bedData){
															if(bedData.displayDir !=null && bedData.displayDir!=""){
																if(bedData.displayDir	==	"Vertical"){
																	if(flag){
																		$("#displayTemplate").append(k);
																		k="";
																	}else{
																		k	 = k+"</tr>"
																		k1	 = k1+"</tr>"
																		$('#'+tableName).append(k);
																		$('#'+tableName).append(k1);
																		k="";
																		k1="";
																	}
																	flag=true;
																}else{
																	//header	=	3
																	if(flag){
																		$("#displayTemplate").append(k);
																		k="";
																	}else{
																		k	 = k+"</tr>"
																		k1	 = k1+"</tr>"
																		$('#'+tableName).append(k);
																		$('#'+tableName).append(k1);
																		k="";
																		k1="";
																	}
																	column	=	bedData.column;
																	header	=	bedData.column;
																	count=column;
																	tableName	=	'table'+j;
																	j++;
																	flag=false;
																	flag2=true;
																}
															}
															if(flag){
																if(bedData.textType =="Label"){
																	k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr>"
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="Text"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																		if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span>"
																	}
																	//alert(data.textFieldName);
																	k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k=k+" value='"+bedData.textFieldValue+"' ";
																	}
																	if(bedData.textOption!="Optional"){
																		k = k+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"	
																	}else{
																		k = k+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"
																	}
																	k = k+"</td></tr>";
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="TextArea"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	
																	if(bedData.textOption!="Optional"){
																		k = k+"class='validate[required,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
																	}else{
																		k = k+"class='validate[optional,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
																	}
																	if(bedData.textFieldValue!=null){
																		k=k+""+bedData.textFieldValue+"";
																	}
																	k = k+"</textarea></td></tr>";
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="CheckBox"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	k=k+"</td><td style='text-align:left'>"
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	for(var i=0;i<check2.length;i++){
																		k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k=k+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+" class='validate[required]' />"	
																		}else{
																			k = k+" class='validate[optional]' />"	
																		}
																		k=k+check2[i];
																	}
																	k = k+"</td></tr>";		
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="Radio"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	k=k+"</td><td style='text-align:left'>"
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	for(var i=0;i<check2.length;i++){
																		k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k=k+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+" class='validate[required]' />"	
																		}else{
																			k = k+" class='validate[optional]' />"	
																		}
																		k=k+check2[i];
																	}
																	k = k+"</td></tr>";		
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="Dropdown"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	k=k+"</td><td style='text-align:left'>"
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
																	if(bedData.textOption!="Optional"){
																		k = k+"'input_field_mdropdown validate[required]' >"	
																	}else{
																		k = k+"'input_field_mdropdown validate[optional]' >"	
																	}
																	k=k+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k = k+"</select></td></tr>";		
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="ListBox"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	k=k+"</td><td style='text-align:left'>"
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
																	if(bedData.textOption!="Optional"){
																		k = k+"'input_field_mdropdown validate[required]' >"	
																	}else{
																		k = k+"'input_field_mdropdown validate[optional]' >"	
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k = k+"</select></td></tr>";		
																	$("#displayTemplate").append(k);
																	k="";
																}else if(bedData.textType =="Date"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	//alert(data.textFieldName);
																	k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k=k+" value='"+bedData.textFieldValue+"' ";
																	}
																	if(bedData.textOption!="Optional"){
																		//k = k+"'input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker]' maxlength='"+data.textSize+"' />"	
																		k = k+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
																	}else{
																		k = k+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
																	}
																	k = k+"</td></tr>";
																	$("#displayTemplate").append(k);
																	//$('#'+data.textFieldName).timepicker({});
																	$('#'+comId).datepicker({
																		dateFormat: 'dd/mm/yy',
																		changeMonth: true,
																		changeYear: true,
																	});
																	k="";
																}else if(bedData.textType =="Time"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	//alert(data.textFieldName);
																	k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k=k+" value='"+bedData.textFieldValue+"' ";
																	}
																	if(bedData.textOption!="Optional"){
																		k = k+"class='input_field_medium validate[required]'/>"	
																	}else{
																		k = k+"class='input_field_medium validate[optional]'/>"
																	}
																	k = k+"</td></tr>";
																	$("#displayTemplate").append(k);
																	$('#'+comId).timepicker({});
																	k="";
																}else if(bedData.textType =="DateTime"){
																	var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
																	k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																	if(bedData.textOption!="Optional"){
																		k = k+"<span class=mandatory>*</span>"
																	}
																	//alert(data.textFieldName);
																	k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k=k+" value='"+bedData.textFieldValue+"' ";
																	}
																	if(bedData.textOption!="Optional"){
																		k = k+"class='input_field_medium validate[required] text-input datepicker'/>"	
																	}else{
																		k = k+"class='input_field_medium validate[optional] text-input datepicker'/>"
																	}
																	k = k+"</td></tr>";
																	$("#displayTemplate").append(k);
																	$('#'+comId).datepicker({
																		dateFormat: 'dd/mm/yy',
																		changeMonth: true,
																		changeYear: true,
																		onSelect: function(datetext){
																			var d = new Date(); // for now
																			datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																			$('#'+comId).val(datetext);
																		},
																	});
																	k="";
																}
																//var aObj={"textType":data.textType,"textFieldName":data.textFieldName}
																var aObj={"textType":bedData.textType,"textFieldName":bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
															}else{
																if(bedData.textType =="Label"){
																	var colCount	=	bedData.column;
																	var sp	=	bedData.fieldName;
																	tableName = sp.replace(/[^A-Za-z]+/g, '');
																	k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
																	$("#displayTemplate").append(k);
																	k="";
																	row=bedData.row;
																	widthValue=parseInt(100/colCount);
																	//alert(widthValue);
																}else if(bedData.textType =="Text"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			/*if(bedData.textOption!="Optional"){
																				k = k+"<span class=mandatory>*</span></td>"
																			}else{
																				k = k+"</td>"
																			}
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"	
																			}else{
																				k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"
																			}*/
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			/*if(bedData.textOption!="Optional"){
																				k = k+"<span class=mandatory>*</span></td>"
																			}else{
																				k = k+"</td>"
																			}
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"	
																			}else{
																				k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"
																			}*/
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			count--;
																			flag2=false;
																		}else{
																			count--;
																			k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																		}
																		if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																		}
																	}
																}else if(bedData.textType =="TextArea"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																		}
																		if(bedData.textFieldValue!=null){
																			k1=k1+""+bedData.textFieldValue+"";
																		}
																		k1 = k1+"</textarea></td>";
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																			count--;
																			flag2=false;
																		}else{
																			count--;
																			k1=k1+"<td  width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																		}
																		if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																		}
																		if(bedData.textFieldValue!=null){
																			k1=k1+""+bedData.textFieldValue+"";
																		}
																		k1 = k1+"</textarea></td>";
																	}
																}else if(bedData.textType =="CheckBox"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= 	bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																			flag2=false;
																		}else{
																			k1=k1+"<td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																		}
																	}
																}else if(bedData.textType =="Radio"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= 	bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																			flag2=false;
																		}else{
																			k1=k1+"<td width='"+widthValue+"%'>"
																			for(var i=0;i<check2.length;i++){
																				k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+" checked ";
																				}
																				k1=k1+" value='"+check2[i]+"' ";
																				if(bedData.textOption!="Optional"){
																					k1 = k1+"class='validate[required]'/>"+check2[i]	
																				}else{
																					k1 = k1+"class='validate[optional]'/>"+check2[i]
																				}
																			}
																			k1=k1+" </td> ";
																			count--;
																		}
																	}
																}else if(bedData.textType =="Dropdown"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= 	bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			k1=k1+"<option value=''>Select</option>";
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			k1=k1+"<option value=''>Select</option>";
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			k1=k1+"<option value=''>Select</option>";
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																			flag2=false;
																		}else{
																			k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			k1=k1+"<option value=''>Select</option>";
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																		}
																	}
																}else if(bedData.textType =="ListBox"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	var check1	=	"";
																	if(bedData.textFieldValue!=null){
																		var temp1	= 	bedData.textFieldValue;//save data
																		check1	=	temp1.split(",");
																	}
																	var temp2	= 	bedData.templateFieldValue;//template data
																	var check2	=	temp2.split(",");
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																			flag2=false;
																		}else{
																			k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																			if(bedData.textOption!="Optional"){
																				k1 = k1+"class='validate[required]'>"	
																			}else{
																				k1 = k1+"class='validate[optional]'>"
																			}
																			for(var i=0;i<check2.length;i++){
																				if(check1.indexOf(check2[i])>-1){
																					k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}else{
																					k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																				}
																			}
																			k1=k1+"</select></td> ";
																			count--;
																		}
																	}
																}else if(bedData.textType =="Date"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			count--;
																			flag2=false;
																		}else{
																			count--;
																			k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																		}
																		if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																		}
																	}
																	
																	if(dateText==""){
																		dateText	= comId;
																	}else{
																		dateText	= dateText+'@'+comId;
																	}
																}else if(bedData.textType =="Time"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			count--;
																			flag2=false;
																		}else{
																			count--;
																			k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																		}
																		if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																		}
																	}
																	if(timeText==""){
																		timeText	= comId;
																	}else{
																		timeText	= timeText+'@'+comId;
																	}
																}else if(bedData.textType =="DateTime"){
																	var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
																	if(count == 0){
																		//count=3;
																		count	=	column;
																		//k=k+"</tr>"
																		k1=k1+"</tr>"
																		flag2	=	true;
																	}
																	if(header > 0){
																		header--;
																		if(flag2){
																			k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																			flag2=false;
																		}else{
																			k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																			k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																			count--;
																		}
																		if(bedData.textOption!="Optional"){
																			k = k+"<span class=mandatory>*</span></td>"
																		}else{
																			k = k+"</td>"
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																		}
																	}else{
																		if(flag2){
																			k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																			count--;
																			flag2=false;
																		}else{
																			count--;
																			k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																		}
																		if(bedData.textFieldValue!=null){
																				k1=k1+" value='"+bedData.textFieldValue+"' ";
																			}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																		}else{
																			k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																		}
																	}
																	if(dateTimeText==""){
																		dateTimeText	= comId;
																	}else{
																		dateTimeText	= dateTimeText+'@'+comId;
																	}
																}
																var aObj={"textType":bedData.textType,"textFieldName":bedData.fieldName.replace(/[^a-zA-Z0-9]/g, '')}
															}
															myArray.push(aObj);
														});
														if(flag){
															$("#displayTemplate").append(k);
															k="";
														}else{
															k	 = k+"</tr>"
															k1	 = k1+"</tr>"
															$('#'+tableName).append(k);
															$('#'+tableName).append(k1);
															k="";
															k1="";
														}
														var JSONString	=	JSON.stringify(myArray);
														//alert(" value"+JSONString.toString());
														//console.log("---"+JSONString.toString())
														document.getElementById("saveData").value	=	JSONString.toString();
													});
												});
												k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
												$("#displayTemplate").append(k);
												k="";
												k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
												$("#displayTemplate").append(k);
												k="";
												k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
												$("#displayTemplate").append(k);
												k="";
												k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
												$("#displayTemplate").append(k);
												k="";
												k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
												$("#displayTemplate").append(k);
												k="";
												if(templateName.toUpperCase()=="WELLS DVT SCORE"){
													document.getElementById("WellsDVTScoreRow").style.display="table-row";
												}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
													document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
												}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
													document.getElementById("nutritionalAssessmentRow").style.display="table-row";
												}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
													document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
												}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
													document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
												}
											}
											createDatePiker1(dateText);
											createTimePiker1(timeText);
											createDateTimePiker1(dateTimeText);											
										}
									});
									
									
								}
							});
						}	
					}
				});
			}else{
				$("#displayTemplate").empty();
				$("#searchData").empty();
				document.getElementById("save").style.display="none";
			}
		});
	});

	//var myArray = new Array();
	function insRow(name){
		var $tr = $('#'+name).find("tbody tr:last").clone();
		$tr.find("input,select").attr("name", function()
		{
			var parts = this.id.match(/(\D+)(\d+)$/);
			return parts[1] + ++parts[2];
		}).attr("id", function(){
			var parts = this.id.match(/(\D+)(\d+)$/);
			return parts[1] + ++parts[2];
		}).val("");
		$('#'+name).find("tbody tr:last").after($tr);
		
		//var $tr = $("#name").find("tbody tr:last");
		$tr.find("input,select").attr("name", function()
		{
			var parts = this.id.match(/(\D+)(\d+)$/);
			//console.log("name-----"+parts[0]);
			if($('*[name='+parts[0]+']').attr('type')==undefined){
				var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
				//console.log("type------"+type);
			}else{
				var type=$('*[name='+parts[0]+']').attr('type');
				//console.log("type------"+type);
			}
			var aObj={"textType":type,"textFieldName":parts[0]}
			//$("#displayTemplate").append(k);
			//alert(aObj);
			myArray.push(aObj);
		})
		var JSONString	=	JSON.stringify(myArray);
			//alert(JSONString.toString())
		document.getElementById("saveData").value	=	JSONString.toString();
	}

	$('#searchTemplate').live('click', function (event) {
		var patId		=	document.getElementById('patientId').value;
		var epsId		=	document.getElementById('episodeId').value;
		var tempId		=	document.getElementById('templateIdForSearch').value;
		var element1	= 	document.getElementById("templateIdForSearch");
		var tempDesc	= 	element1.options[element1.selectedIndex].text; 
		var fromDate	=	document.getElementById('templateFromDate').value;
		var toDate		=	document.getElementById('templateToDate').value;
		var generatedBy	=	document.getElementById('templateGenBy').value;
		var tempType	=	document.getElementById('templateType').value;
		var recordTemplate	=	document.getElementById('recordTemplate').checked;
		/*if(fromDate=="" && toDate=="" && generatedBy==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Clinical Note Search', 
				message:  "Please enter any one Search Criteria", 
				timeout:   3000 
			});*/
		//}else{
			if(fromDate!="" && toDate==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Clinical Note Search', 
					message:  "Please Enter TO Date", 
					timeout:   3000 
				});
				return false;
			}else if(toDate!="" && fromDate==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Clinical Note Search', 
					message:  "Please Enter From Date", 
					timeout:   3000 
				});
				return false;
			}
			/*if(tempId!=""){*/
			if(tempId!="" && (tempId.indexOf("consultNote")==0 || tempId.indexOf("admissionNote")==0)){
				if(tempId.indexOf("consultNote")==0){
					var tatId	=	tempId.split('#');
					clinicalNotesPrintPreviewSFS(tatId[1]);
				}else{
					clinicalNotesPrintPreviewSFS('');
				}
				
			}else if(tempId!="" && tempId.indexOf("dischargeNote")==0){
				openDischargeNoteSFS();
			}else if(tempId!="" && tempId.indexOf("mealPlanNote")==0){
				var url='mealPlan.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
			}else if(tempId!="" && tempId.indexOf("rylesTubeFeedNote")==0){
				var url='rylesTubeFeedNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
			}else if(tempId!="" && tempId.indexOf("physiotherapyNote")==0){
				var url='physiotherapyNote.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
				window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
			}else if(tempId!="" && tempId.indexOf("opFollowUpNote")==0){
				var tatId	=	tempId.split('#');
			}else if(tempId!="" && tempId.indexOf("OPPrescriptionNote")==0){
				var tatId	=	tempId.split('#');
				openOPFollowUpNoteSFSFromSearchNotes(tatId[1]);
			}else{
				$("#searchSaveData").empty();
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=searchTemplateDataAccToSearchCriteria&patientId="+patId+"&templateId="+tempId+"&frmDte="+fromDate+"&toDte="+toDate+"&genBy="+generatedBy+"&episodeId="+epsId+"&templateType="+tempType+"&recordTemplate="+recordTemplate,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							var j=0;
							//console.log("length-----"+data.Messages.length);
							$.each(data.Messages, function(i,small){
								//console.log("i-----"+i);
								$.each(small, function(property, cheif) {
								var date;
								var generatedBy;
								var templateCount;
								var templateID;
								var templateDesc;
								var flag = true;
								var k="";
								var k1="";
								var flag2=true;
								var tableName;
								var count=0;
								var column=0;
								var widthValue=0;
								//var j=0;
								header=0;
									$.each(cheif, function(s,bedData){
										if(bedData.displayDir !=null && bedData.displayDir !="" ){
											if(bedData.displayDir	==	"Vertical"){
												if(flag){
													$("#searchSaveData").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
												}
												flag=true;
											}else{
												//header	=	3
												if(flag){
													$("#searchSaveData").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
												}
												column	=	bedData.column;
												header	=	bedData.column;
												count=column;
												tableName	=	'table'+j;
												j++;
												flag=false;
												flag2=true;
											}
										}
										if(flag){
												if(bedData.textType == "Label"){
													k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr>"
												}else{
													if(bedData.textFieldValue == null){
														k=k+"<tr><td style='text-align:left' width='20%'>"+bedData.textFieldName+"</td><td style='text-align:left'>  </td></tr>"
													}else{
														k=k+"<tr><td style='text-align:left' width='20%'>"+bedData.textFieldName+"</td><td style='text-align:left;white-space: pre-line;'>"+bedData.textFieldValue+"</td></tr>"
														date=bedData.date;
														generatedBy=bedData.generatedBy;
														templateCount=bedData.templateCount;
														templateID=bedData.tempId;
														templateDesc=bedData.templtDesc;
													}	
												}
										}else{
											if(bedData.textType == "Label"){
												//console.log("sudhakar");
													k=k+"<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+column+"'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
													$("#searchSaveData").append(k);
													k="";
													widthValue	=	parseInt(100/column);
											}else{
												if(bedData.textFieldValue == null){
													if(count == 0){
														//count=3;
														count	=	column;
														//k=k+"</tr>"
														k1=k1+"</tr>"
														flag2	=	true;
													}
													if(header > 0){
														header--;
														//k=k+"<tr><td>"+bedData.textFieldName+"</td>"
														if(flag2){
															k=k+"<tr><td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															k1=k1+"<tr><td style='text-align:left' width='"+widthValue+"%'>  </td>"
															count--;
															flag2=false;
														}else{
															k=k+"<td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															count--;
															k1=k1+"<td style='text-align:left' width='"+widthValue+"%'>  </td>"
														}
													}else{
														if(flag2){
															k1=k1+"<tr><td style='text-align:left' width='"+widthValue+"%'>  </td>"
															count--;
															flag2=false;
														}else{
															count--;
															k1=k1+"<td style='text-align:left' width='"+widthValue+"%'>  </td>"
														}
													}
													date=bedData.date;
													generatedBy=bedData.generatedBy;
													templateCount=bedData.templateCount;
													templateID=bedData.tempId;
													templateDesc=bedData.templtDesc;
												}else{
													if(count == 0){
														//count=3;
														count	=	column;
														//k=k+"</tr>"
														k1=k1+"</tr>"
														flag2	=	true;
													}
													if(header > 0){
														header--;
														//k=k+"<tr><td>"+bedData.textFieldName+"</td>"
														if(flag2){
															k=k+"<tr><td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															k1=k1+"<tr><td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
															count--;
															flag2=false;
														}else{
															k=k+"<td style='text-align:left' style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															count--;
															k1=k1+"<td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
														}
													}else{
														if(flag2){
															k1=k1+"<tr><td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
															count--;
															flag2=false;
														}else{
															count--;
															k1=k1+"<td  style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
														}
													}
													date=bedData.date;
													generatedBy=bedData.generatedBy;
													templateCount=bedData.templateCount;
													templateID=bedData.tempId;
													templateDesc=bedData.templtDesc;
												}
											}
										}
									});
									if(flag){
										$("#searchSaveData").append(k);
										k="";
									}else{
										k	 = k+"</tr>"
										k1	 = k1+"</tr>"
										$('#'+tableName).append(k);
										$('#'+tableName).append(k1);
										k="";
										k1="";
									}
									k="<tr class=spaceUnderHdr id=WellsDVTScoreRow1 style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow1 style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow1 style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow1 style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow1 style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k=k+"<tr><td align='right' colspan='2'><hr><b>"+generatedBy+"</b>&nbsp;&nbsp;&nbsp;<i>"+date+"</i></td></tr>";
									var det=templateCount+",'"+patId+"',"+templateID;
									if(templateDesc!=""){
										tempDesc=templateDesc;
									}
									k=k+"<tr><td align='right' colspan='2'><input type='button' value='Print' id='"+tempDesc+"' onClick=dynamicNotesPrint("+det+",this.id);></input></td></tr>";
									$("#searchSaveData").append(k);
									k="";
									if(tempDesc.toUpperCase()=="WELLS DVT SCORE"){
										document.getElementById("WellsDVTScoreRow1").style.display="table-row";
									}else if(tempDesc.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
										document.getElementById("morseFallRiskAssessmentRow1").style.display="table-row";
									}else if(tempDesc.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
										document.getElementById("nutritionalAssessmentRow1").style.display="table-row";
									}else if(tempDesc.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
										document.getElementById("bradenPressureUlcerRiskAssessmentRow1").style.display="table-row";
									}else if(tempDesc.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
										document.getElementById("behaviouralRatingScaleRow1").style.display="table-row";
									}
								});
							});
							
						}	
					}
				});
			}	
			/*}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Clinical Note Search', 
					message:  "Please Choose Clinical Note", 
					timeout:   3000 
				});
			}*/
		//}
				
	});	
	
	function dynamicNotesPrint(count,patId,id,tempDesc){
		//alert('in----'+count+'---'+patId+'----'+id+'-----'+tempDesc);
		var url='dynamicNotesPrintSFS.jsp?patientId='+patId+'&templateCount='+count+'&templateId='+id+'&desc='+tempDesc;
		window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
	}
	
	function createDatePiker1(dateText){
		var check1	=	dateText.split("@");
		for(var i=0;i<check1.length;i++){					
			$('#'+check1[i]).datepicker({
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}	
	}
	
	function createTimePiker1(dateText){
		var check1	=	dateText.split("@");
		for(var i=0;i<check1.length;i++){	
			$('#'+check1[i]).timepicker({});
		}
	}
	
	function createDateTimePiker1(dateText){
		var check1	=	dateText.split("@");
		for(var i=0;i<check1.length;i++){
		$('#'+check1[i]).datepicker({
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
				onSelect: function(datetext){
					var d = new Date(); // for now
					datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
					$(this).val(datetext);
				},
			});
		}	
	}
	
	function createDatePiker(dateText,row){
		//var check1	=	dateText.split("@");
		for(var i=1;i<=row;i++){					
			$('#'+dateText+i).datepicker({
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}	
	}
	function createDatePiker2(dateText,row){
		var check1	=	dateText.split("@");
		for(var j=0;j<check1.length;j++){
			for(var i=1;i<=row;i++){					
				$('#'+check1[j]+i).datepicker({
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			}	
		}
	}
	
	function createTimePiker(dateText,row){
		//var check1	=	dateText.split("@");
		for(var i=1;i<=row;i++){	
			$('#'+dateText+i).timepicker({});
		}
	}
	function createTimePiker2(dateText,row){
		var check1	=	dateText.split("@");
		for(var j=0;j<check1.length;j++){
			for(var i=1;i<=row;i++){					
				$('#'+check1[j]+i).timepicker({});
			}	
		}
	}
	
	function createDateTimePiker(dateText,row){
		//var check1	=	dateText.split("@");
		for(var i=1;i<=row;i++){
			$('#'+dateText+i).datepicker({
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
				onSelect: function(datetext){
					var d = new Date(); // for now
					datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
					$(this).val(datetext);
				},
			});
		}	
	}
	function createDateTimePiker2(dateText,row){
		var check1	=	dateText.split("@");
		for(var j=0;j<check1.length;j++){
			for(var i=1;i<=row;i++){					
				$('#'+check1[j]+i).datepicker({
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					onSelect: function(datetext){
						var d = new Date(); // for now
						datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
						$(this).val(datetext);
				},
				});
			}	
		}
	}
	
	function capitalizeSentences(id){
		var capText1 = document.getElementById(""+id+"").value;
		var capText = "";
		if(capText1!= null && capText1!=""){
			var lastChar = capText1[capText1.length -1];
			if(lastChar=="."){
				capText = capText1.slice("",-1);
			}else{
				capText = capText1;
			}
			var allCaps = false;//document.getElementById("allCaps").checked
			//var capLock = true;//convert to small words
			var capLock = false;//convert to as it is i.e without checks upper and lower case letters
			if(capLock == 1 || capLock == true){
				capText = capText.toLowerCase();
			}
			if(allCaps == 1 || allCaps == true){
				capText = capText.replace(/\n/g,". [-<br>-] ");
				var wordSplit = ' ';
			}else{
				capText = capText.replace(/\.\n/g,".[-<br>-]. ");
				capText = capText.replace(/\.\s\n/g,". [-<br>-]. ");
				var wordSplit = '. ';
			}
			var wordArray = capText.split(wordSplit);
			var numWords = wordArray.length;
			for(x=0;x<numWords;x++) {
				wordArray[x] = wordArray[x].replace(wordArray[x].charAt(0),wordArray[x].charAt(0).toUpperCase());
				if(allCaps == 1 || allCaps == true){
					if(x==0) {
						capText = wordArray[x]+" ";
					}else if(x != numWords -1){
						capText = capText+wordArray[x]+" ";
					}else if(x == numWords -1){
						capText = capText+wordArray[x];
					}
				}else{
					if(x==0) {
						capText = wordArray[x]+". ";
					}else if(x != numWords -1){
						capText = capText+wordArray[x]+". ";
					}else if(x == numWords -1){
						capText = capText+wordArray[x];
					}
				}
			}
			if(allCaps == 1 || allCaps == true){
				capText = capText.replace(/\.\s\[-<br>-\]\s/g,"\n");
				capText = capText.replace(/\.\s\[-<br>-\]/g,"\n");
			}else{
				capText = capText.replace(/\[-<br>-\]\.\s/g,"\n");
			}
			capText = capText.replace(/\si\s/g," I ");      	
			document.getElementById(""+id+"").value = capText;
		}
	}
	// Added By Anil kumar 
	$('#getpreviousNotes').live('click', function (event) {
	var patId=document.getElementById('patientId').value;
	var episodeId="";
	var tempId=document.getElementById('templateId').value;
	var element		= 	document.getElementById("templateId");
	var templateName = 	element.options[element.selectedIndex].text;
	var vTemp="";
	var vPR="";
	var	vRR="";
	var	vLowBP="";
	var	vHighBP="";
	var	vSPO2="";
	var vWeight="";
	var vHeight="";
	var vBMI="";
	
							$("#displayTemplate").empty();
							var dateText="";
							var timeText="";
							var dateTimeText="";
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=searchTemplateRecoredData2&patientId="+patId+"&templateId="+tempId+"&episodeId="+episodeId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){	                    
						var j=0;
						$.each(data.Messages, function(i,small){
						$.each(small, function(property, cheif) {
						$.each(data.Messages, function(i,data){
					  if(data.draft ==0){
						  alert("No previous Record ");
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=searchTemplate&templateId="+tempId,
								dataType:"json",
								success: function(data){
								var k="";
								var k1="";
								var dir;
								var k2="";
								var tableName;
								var flag	=	true;
								var count	= 3;
								var row=0;
								var widthValue=0;
								var dateText="";
								var timeText="";
								var dateTimeText="";
								var vitalFlag	= false;
								var myArray = new Array();
									if(data.Messages.length){
										$("#displayTemplate").empty();
										$.each(data.Messages, function(i,data){
											if(data.textType	==	"Label" && data.display != null){
												dir		=	data.display
												if(!flag){
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
													for(var m=2;m<=row;m++){
														var dump	="";
														var $tr = $('#'+tableName).find("tbody tr:last").clone();
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).attr("id", function(){
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).val("");
														$('#'+tableName).find("tbody tr:last").after($tr);
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															if(dump != parts[0]){
																if($('*[name='+parts[0]+']').attr('type')==undefined){
																var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
																}else{
																	var type=$('*[name='+parts[0]+']').attr('type');
																}
																var aObj={"textType":type,"textFieldName":parts[0]}
																dump	=	parts[0];
																myArray.push(aObj);
															}
														})
													}
													createDatePiker(dateText,row);
													createTimePiker(timeText,row);
													createDateTimePiker(dateTimeText,row);
													dateText="";
													timeText="";
													dateTimeText="";
													flag=true;
												}else{
													$("#displayTemplate").append(k);
													k="";
													flag=true;
												}	
											}
											if(dir	==	"Vertical"){
												if(data.textType =="Label"){
													vitalFlag	= false;
													k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr>"
													$("#displayTemplate").append(k);
													k="";
													if((data.textFieldName =="Vital Parameters") || (data.textFieldName =="Vital Signs")){
														vitalFlag	= true;
													}
												}
												if(vitalFlag){
													if(data.textType =="Text"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td><input type=text id='"+comId+"' name='"+comId+"' ";
														
														if(comId=="Temp"){
															if(vTemp!=''){
																k = k+"value='"+vTemp+" F' ";
															}
														}else if(comId=="PR"){
															if(vPR!=''){
																k = k+"value='"+vPR+" /Min' ";
															}
														}else if(comId=="RR"){
															if(vRR!=''){
																k = k+"value='"+vRR+" /Min' ";
															}
														}else if(comId=="BP"){
															if(vLowBP!=''){
																k = k+"value='"+vLowBP+"/"+vHighBP+" mmHg' ";
															}
														}else if(comId=="SPO2"){
															if(vSPO2!=''){
																k = k+"value='"+vSPO2+" %' ";
															}
														}else if(comId=="Weight"){
															if(vWeight!=''){
																k = k+"value='"+vWeight+" KGs' ";
															}
														}else if(comId=="Height"){
															if(vHeight!=''){
																k = k+"value='"+vHeight+" Cms' ";
															}
														}else if(comId=="BMI"){
															if(vBMI!=''){
																k = k+"value='"+vBMI+"' ";
															}
														}
														if(data.textOption!="Optional"){
															k = k+"class='input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
														}else{
															k = k+"class='input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
														}
														
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
												}else{
													if(data.textType =="Text"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
														}else{
															k = k+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="TextArea"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') class=";
														if(data.textOption!="Optional"){
															k = k+"'validate[required,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
														}else{
															k = k+"'validate[optional,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="CheckBox"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	= data.textFieldValue;
														var check1	=	temp.split(",");
														for(var i=0;i<check1.length;i++){
															k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
															if(data.textOption!="Optional"){
																k = k+"'validate[required]' />"	
															}else{
																k = k+"'validate[optional]' />"	
															}
															k=k+check1[i];
														}
														k = k+"</td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Radio"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	= 	data.textFieldValue;
														var check1	=	temp.split(",");
														for(var i=0;i<check1.length;i++){
															k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
															if(data.textOption!="Optional"){
																k = k+"'validate[required]' />"	
															}else{
																k = k+"'validate[optional]' />"	
															}
															k=k+check1[i];
														}
														k = k+"</td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Dropdown"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	=	data.textFieldValue;
														var check1	=	temp.split(",");
														k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_mdropdown validate[required]' >"	
														}else{
															k = k+"'input_field_mdropdown validate[optional]' >"	
														}
														k=k+"<option value=''>Select</option>";
														for(var i=0;i<check1.length;i++){
															k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
														}
														k = k+"</select></td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="ListBox"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	=	data.textFieldValue;
														var check1	=	temp.split(",");
														k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_mdropdown validate[required]' >"	
														}else{
															k = k+"'input_field_mdropdown validate[optional]' >"	
														}
														for(var i=0;i<check1.length;i++){
															k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
														}
														k = k+"</select></td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Date"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
														}else{
															k = k+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).datepicker({
															dateFormat: 'dd/mm/yy',
															changeMonth: true,
															changeYear: true,
														});
														k="";
													}
													if(data.textType =="Time"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required]'/>"	
														}else{
															k = k+"'input_field_medium validate[optional]'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).timepicker({});
														k="";
													}
													if(data.textType =="DateTime"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required] text-input datepicker'/>"	
														}else{
															k = k+"'input_field_medium validate[optional] text-input datepicker'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).datepicker({
															dateFormat: 'dd/mm/yy',
															changeMonth: true,
															changeYear: true,
															onSelect: function(datetext){
																var d = new Date(); 
																datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																$('#'+comId).val(datetext);
															},
														});
														k="";
													}
												}
												
												
												var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
											}else{
												if(data.textType =="Label"){
													var colCount	=	data.column;
													var sp	=	data.textFieldName;
													tableName = sp.replace(/[^A-Za-z]+/g, '');
													k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
													$("#displayTemplate").append(k);
													k="";
													row=data.row;
													widthValue=parseInt(100/colCount);
												}
												if(data.textType =="Text"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
													}else{
														k1 = k1+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
													}
													k1 = k1+"</td>";
												}
												if(data.textType =="TextArea"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_large validate[required,maxSize["+data.textSize+"]]' />"	
													}else{
														k1 = k1+"'input_field_large validate[optional,maxSize["+data.textSize+"]]' />"	
													}
													k1 = k1+"</td>";	
												}
												if(data.textType =="CheckBox"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'>";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'>";
													}
													var temp	= data.textFieldValue;
													var check1	=	temp.split(",");
													for(var i=0;i<check1.length;i++){
														k1=k1+"<input type=checkbox id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
														if(data.textOption!="Optional"){
															k1 = k1+"'validate[required]' />"	
														}else{
															k1 = k1+"'validate[optional]' />"	
														}
														k1=k1+check1[i];
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													k1 = k1+"</td>";
												
												}
												if(data.textType =="Radio"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'>";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'>";
													}
													var temp	= data.textFieldValue;
													var check1	=	temp.split(",");
													for(var i=0;i<check1.length;i++){
														k1=k1+"<input type=radio id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
														if(data.textOption!="Optional"){
															k1 = k1+"'validate[required]' />"	
														}else{
															k1 = k1+"'validate[optional]' />"	
														}
														k1=k1+check1[i];
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													k1 = k1+"</td>";
												
												}
												if(data.textType =="Dropdown"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													var temp	=	data.textFieldValue;
													var check1	=	temp.split(",");
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_mdropdown validate[required]' >"	
													}else{
														k1 = k1+"'input_field_mdropdown validate[optional]' >"	
													}
													k1=k1+"<option value=''>Select</option>";
													for(var i=0;i<check1.length;i++){
														k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
													k1 = k1+"</select></td>";		
												}
												if(data.textType =="ListBox"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													var temp	=	data.textFieldValue;
													var check1	=	temp.split(",");
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_mdropdown validate[required]' >"	
													}else{
														k1 = k1+"'input_field_mdropdown validate[optional]' >"	
													}
													for(var i=0;i<check1.length;i++){
														k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
													k1 = k1+"</select></td>";
														
												}
												if(data.textType =="Date"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													
													if(dateText == ""){
														dateText	=	comId;
													}else{
														dateText	=	dateText+'@'+ comId;
													}
												}
												if(data.textType =="Time"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													if(timeText == ""){
														timeText	=	comId;
													}else{
														timeText	=	timeText+'@'+comId;
													}
												}
												if(data.textType =="DateTime"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													if(dateTimeText == ""){
														dateTimeText	=	comId;
													}else{
														dateTimeText	=	dateTimeText+'@'+comId;
													}
												
												}
												var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^A-Za-z]+/g, '')+'1'}
											}
											myArray.push(aObj);
										});
										if(!flag){
											k=k+"</tr>";
											k1=k1+"</tr>";
											$('#'+tableName).append(k);
											$('#'+tableName).append(k1);
											k="";
											k1="";
											for(var m=2;m<=row;m++){
												var dump="";
												var $tr = $('#'+tableName).find("tbody tr:last").clone();
												$tr.find("input,select,textarea").attr("name", function()
												{
													var parts = this.id.match(/(\D+)(\d+)$/);
													return parts[1] + ++parts[2];
												}).attr("id", function(){
													var parts = this.id.match(/(\D+)(\d+)$/);
													return parts[1] + ++parts[2];
												}).val("");
												$('#'+tableName).find("tbody tr:last").after($tr);
												$tr.find("input,select,textarea").attr("name", function()
												{
													var parts = this.id.match(/(\D+)(\d+)$/);
													if(dump != parts[0]){
														if($('*[name='+parts[0]+']').attr('type')==undefined){
															var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
														}else{
															var type=$('*[name='+parts[0]+']').attr('type');
														}
														var aObj={"textType":type,"textFieldName":parts[0]}
														dump	=	parts[0];
														myArray.push(aObj);
													}	
												})
											}
											createDatePiker(dateText,row);
											createTimePiker(timeText,row);
											createDateTimePiker(dateTimeText,row);
											dateText="";
											timeText="";
											dateTimeText="";
											flag=true;
										}else{
											$("#displayTemplate").append(k);
											k="";
											flag=true;
										}
									}
									var JSONString	=	JSON.stringify(myArray);
									document.getElementById("saveData").value	=	JSONString.toString();
									$("#clinicalForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
									k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									if(templateName.toUpperCase()=="WELLS DVT SCORE"){
										document.getElementById("WellsDVTScoreRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
										document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
										document.getElementById("nutritionalAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
										document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
										document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
									}
								}	
							});
							
						}
						else{
											var date;
											var generatedBy;
											var templateCount;
											var templateID;
											var templateDesc;
											var flag = true;
											var k="";
											var k1="";
											var flag2=true;
											var tableName;
											var count=0;
											var column=0;
											var widthValue=0;
											header=0;
											var myArray = new Array();
												$.each(cheif, function(s,bedData){
													if(bedData.displayDir !=null && bedData.displayDir!=""){
														if(bedData.displayDir	==	"Vertical"){
															if(flag){
																$("#displayTemplate").append(k);
																k="";
															}else{
																k	 = k+"</tr>"
																k1	 = k1+"</tr>"
																$('#'+tableName).append(k);
																$('#'+tableName).append(k1);
																k="";
																k1="";
															}
															flag=true;
														}else{
															if(flag){
																$("#displayTemplate").append(k);
																k="";
															}else{
																k	 = k+"</tr>"
																k1	 = k1+"</tr>"
																$('#'+tableName).append(k);
																$('#'+tableName).append(k1);
																k="";
																k1="";
															}
															column	=	bedData.column;
															header	=	bedData.column;
															count=column;
															tableName	=	'table'+j;
															j++;
															flag=false;
															flag2=true;
														}
													}
													if(flag){
														if(bedData.textType =="Label"){
															k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr>"
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Text"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																if(bedData.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"	
															}else{
																k = k+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="TextArea"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
															
															if(bedData.textOption!="Optional"){
																k = k+"class='validate[required,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
															}else{
																k = k+"class='validate[optional,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
															}
															if(bedData.textFieldValue!=null){
																k=k+""+bedData.textFieldValue+"";
															}
															k = k+"</textarea></td></tr>";
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="CheckBox"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															for(var i=0;i<check2.length;i++){
																k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																if(check1.indexOf(check2[i])>-1){
																	k=k+" checked ";
																}
																if(bedData.textOption!="Optional"){
																	k = k+" class='validate[required]' />"	
																}else{
																	k = k+" class='validate[optional]' />"	
																}
																k=k+check2[i];
															}
															k = k+"</td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Radio"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															for(var i=0;i<check2.length;i++){
																k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																if(check1.indexOf(check2[i])>-1){
																	k=k+" checked ";
																}
																if(bedData.textOption!="Optional"){
																	k = k+" class='validate[required]' />"	
																}else{
																	k = k+" class='validate[optional]' />"	
																}
																k=k+check2[i];
															}
															k = k+"</td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Dropdown"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
															if(bedData.textOption!="Optional"){
																k = k+"'input_field_mdropdown validate[required]' >"	
															}else{
																k = k+"'input_field_mdropdown validate[optional]' >"	
															}
															k=k+"<option value=''>Select</option>";
															for(var i=0;i<check2.length;i++){
																if(check1.indexOf(check2[i])>-1){
																	k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																}else{
																	k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																}
															}
															k = k+"</select></td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="ListBox"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
															if(bedData.textOption!="Optional"){
																k = k+"'input_field_mdropdown validate[required]' >"	
															}else{
																k = k+"'input_field_mdropdown validate[optional]' >"	
															}
															for(var i=0;i<check2.length;i++){
																if(check1.indexOf(check2[i])>-1){
																	k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																}else{
																	k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																}
															}
															k = k+"</select></td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Date"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
															});
															k="";
														}else if(bedData.textType =="Time"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required]'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional]'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).timepicker({});
															k="";
														}else if(bedData.textType =="DateTime"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required] text-input datepicker'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional] text-input datepicker'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
																onSelect: function(datetext){
																	var d = new Date();
																	datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																	$('#'+comId).val(datetext);
																},
															});
															k="";
														}
														var aObj={"textType":bedData.textType,"textFieldName":bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
													}else{
														if(bedData.textType =="Label"){
															var colCount	=	bedData.column;
															var sp	=	bedData.fieldName;
															tableName = sp.replace(/[^A-Za-z]+/g, '');
															k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
															$("#displayTemplate").append(k);
															k="";
															row=bedData.row;
															widthValue=parseInt(100/colCount);
														}else if(bedData.textType =="Text"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																}
															}
														}else if(bedData.textType =="TextArea"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																}
																if(bedData.textFieldValue!=null){
																	k1=k1+""+bedData.textFieldValue+"";
																}
																k1 = k1+"</textarea></td>";
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																}
																if(bedData.textFieldValue!=null){
																	k1=k1+""+bedData.textFieldValue+"";
																}
																k1 = k1+"</textarea></td>";
															}
														}else if(bedData.textType =="CheckBox"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Radio"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Dropdown"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="ListBox"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Date"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																}
															}
															
															if(dateText==""){
																dateText	= comId;
															}else{
																dateText	= dateText+'@'+comId;
															}
														}else if(bedData.textType =="Time"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																}
															}
															if(timeText==""){
																timeText	= comId;
															}else{
																timeText	= timeText+'@'+comId;
															}
														}else if(bedData.textType =="DateTime"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																}
															}
															if(dateTimeText==""){
																dateTimeText	= comId;
															}else{
																dateTimeText	= dateTimeText+'@'+comId;
															}
														}
														var aObj={"textType":bedData.textType,"textFieldName":bedData.fieldName.replace(/[^a-zA-Z0-9]/g, '')}
													}
													myArray.push(aObj);
												});
												if(flag){
													$("#displayTemplate").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
												}
												var JSONString	=	JSON.stringify(myArray);
												document.getElementById("saveData").value	=	JSONString.toString();
								
										k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										if(templateName.toUpperCase()=="WELLS DVT SCORE"){
											document.getElementById("WellsDVTScoreRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
											document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
											document.getElementById("nutritionalAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
											document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
											document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
										}
									
									createDatePiker1(dateText);
									createTimePiker1(timeText);
									createDateTimePiker1(dateTimeText);											
								}
							});
						});
						});
				}
				}
							
						
});
});
	$(function() {
		$("#StaicTemplateId").change(function() {
			var patId=document.getElementById('patientId').value;
			var episodeId=document.getElementById('episodeId').value;
			var tempId=document.getElementById('StaicTemplateId').value;
			var element		= 	document.getElementById("StaicTemplateId");
			var templateName = 	element.options[element.selectedIndex].text;
			var vTemp	=	document.getElementById("tempc").innerHTML;
			var vPR		=	document.getElementById("heart").innerHTML;
			var	vRR		=	document.getElementById("resp").innerHTML;
			var	vLowBP	=	document.getElementById("lowBP").innerHTML;
			var	vHighBP	=	document.getElementById("highBP").innerHTML;
			var	vSPO2	=	document.getElementById("spo").innerHTML;
			var vWeight	=	document.getElementById("weight").innerHTML;
			var vHeight	=	document.getElementById("height").innerHTML;
			var vBMI	=	document.getElementById("bmiVit").innerHTML;
			//console.log(vTemp+"---"+vPR+"---"+vRR+"-----"+vBP+"----"+vSPO2+"-----"+vWeight+"---"+vHeight+"----"+vBMI);
			/*if(tempId=='opNote' || tempId=="ipNote" || tempId=="dischargeNote" || tempId=="opFollowUpNote" || tempId=="neuroClinicalNote"){
				$("#templateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId='+tempId+'&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;
				popupdialog(url,'__blank','scrollbars=yes,width:1300,height:650;');
			}*/
			 if(tempId=='hamilton'){//Aravind Started
				$("#StaicTemplateId").val('');
				$("#searchData").empty();
				$("#displayTemplate").empty();
				document.getElementById("save").style.display="none";
				document.getElementById("SignOff").style.display="none";
				var url='hamiltonRatingScale.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+StaicTemplateId;
				window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
			}
			 //start of aravind For ZUNG SELF RATING DEPRESSION SCALE
			 else if(tempId=='zungDepression'){ 
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='zungSelfDepressionScale.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+StaicTemplateId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}

			//Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist started by Rasheed
				else if(tempId=='adultSelfNote'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='adultSelfReportScale.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				//Ageing Male's Symptoms (AMS) Questionnaire
				else if(tempId=='ageingSymptoms'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='ageingMaleSymptomsQuestionnaire.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				//Hamilton Depression Rating Scale  
				else if(tempId=='hamiltonDepression'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='hamiltonDepressionRating.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				//The Alcohol Use Disorders Identification Test: Self-Report Version  
				else if(tempId=='alcoholTestSelf'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='alcoholTestSelf.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				//Clinical Opiate Withdrawal Scale 
				else if(tempId=='clinicalOpiate'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='clinicalOpiate.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				//Barnes Akathisia Rating Scale (BAS)  started by Rasheed
				else if(tempId=='barness'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='barnessAkathisia.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
			   // Clinical Global Impression (CGI) 
				else if(tempId=='clinicalGlobal'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='clinicalGlobalImpression.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
			 //Liebowitz Social Phobia Symptom Scale
				else if(tempId=='liebowitzSocial'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='liebowitzSocialPhobia.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
				else if(tempId=='folsteinMiniMental'){
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='folsteinMiniMental.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
	          //End of Rasheed

			 //Start by Spandana
			 else if(tempId=='yongMania'){//  young Mania Rating Scale
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='youngManiaRatingScale.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='mantgomery') { //Mantgomery Asberg Depression Rating Scale
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='mantgomeryAsbergDepRating.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='briefPsychiatric'){//Brief Psychiatric Rating Scale
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='briefPsychiatricRating.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='yaleBrown'){//YALE-BROWN OBSESSIVE COMPULSIVE SCALE (Y-BOCS)
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='yaleBrownObsessionCompulsive.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='congnitive'){//Cognitive Fab A Frontal Assessment Battery at Bedside
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='cognitiveFabAtBedside.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='simpsonAngus'){//SIMPSON ANGUS EXTRAPYRAMIDAL SIDE EFFECTS SCALE
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='simpsonAngusExtraPyramidal.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='behavioral'){//BIS/BAS Scales Behavioral Approach System
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='behavioralApproachSystem.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='abnormal'){//ABNORMAL INVOLUNTARY MOVEMENT SCALE (AIMS)
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='abnormalInvoluntaryMovement.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='montreal'){//MONTREAL COGNITIVE ASSESSMENT (MOCA)
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='montrealCognitiveAssessment.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}else if(tempId=='dementia'){//International HIV Dementia Scale (IHDS)
					$("#StaicTemplateId").val('');
					$("#searchData").empty();
					$("#displayTemplate").empty();
					document.getElementById("save").style.display="none";
					document.getElementById("SignOff").style.display="none";
					var url='internationalHivDementia.jsp?patientId='+patId+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+tempId;
					window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				}
			 //End of spandana
		});

    });
	
	// added anilkumar 
	// Added By Anil kumar 
	$('#getpreviousNotes').live('click', function (event) {
	var patId=document.getElementById('patientId').value;
	var episodeId="";
	var tempId=document.getElementById('templateId').value;
	var element		= 	document.getElementById("templateId");
	var templateName = 	element.options[element.selectedIndex].text;
	var vTemp="";
	var vPR="";
	var	vRR="";
	var	vLowBP="";
	var	vHighBP="";
	var	vSPO2="";
	var vWeight="";
	var vHeight="";
	var vBMI="";
	
							$("#displayTemplate").empty();
							var dateText="";
							var timeText="";
							var dateTimeText="";
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=searchTemplateRecoredData2&patientId="+patId+"&templateId="+tempId+"&episodeId="+episodeId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){	                    
						var j=0;
						$.each(data.Messages, function(i,small){
						$.each(small, function(property, cheif) {
						$.each(data.Messages, function(i,data){
					  if(data.draft ==0){
						  alert("No previous Record ");
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=searchTemplate&templateId="+tempId,
								dataType:"json",
								success: function(data){
								var k="";
								var k1="";
								var dir;
								var k2="";
								var tableName;
								var flag	=	true;
								var count	= 3;
								var row=0;
								var widthValue=0;
								var dateText="";
								var timeText="";
								var dateTimeText="";
								var vitalFlag	= false;
								var myArray = new Array();
									if(data.Messages.length){
										$("#displayTemplate").empty();
										$.each(data.Messages, function(i,data){
											if(data.textType	==	"Label" && data.display != null){
												dir		=	data.display
												if(!flag){
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
													for(var m=2;m<=row;m++){
														var dump	="";
														var $tr = $('#'+tableName).find("tbody tr:last").clone();
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).attr("id", function(){
															var parts = this.id.match(/(\D+)(\d+)$/);
															return parts[1] + ++parts[2];
														}).val("");
														$('#'+tableName).find("tbody tr:last").after($tr);
														$tr.find("input,select,textarea").attr("name", function()
														{
															var parts = this.id.match(/(\D+)(\d+)$/);
															if(dump != parts[0]){
																if($('*[name='+parts[0]+']').attr('type')==undefined){
																var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
																}else{
																	var type=$('*[name='+parts[0]+']').attr('type');
																}
																var aObj={"textType":type,"textFieldName":parts[0]}
																dump	=	parts[0];
																myArray.push(aObj);
															}
														})
													}
													createDatePiker(dateText,row);
													createTimePiker(timeText,row);
													createDateTimePiker(dateTimeText,row);
													dateText="";
													timeText="";
													dateTimeText="";
													flag=true;
												}else{
													$("#displayTemplate").append(k);
													k="";
													flag=true;
												}	
											}
											if(dir	==	"Vertical"){
												if(data.textType =="Label"){
													vitalFlag	= false;
													k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr>"
													$("#displayTemplate").append(k);
													k="";
													if((data.textFieldName =="Vital Parameters") || (data.textFieldName =="Vital Signs")){
														vitalFlag	= true;
													}
												}
												if(vitalFlag){
													if(data.textType =="Text"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td><input type=text id='"+comId+"' name='"+comId+"' ";
														
														if(comId=="Temp"){
															if(vTemp!=''){
																k = k+"value='"+vTemp+" F' ";
															}
														}else if(comId=="PR"){
															if(vPR!=''){
																k = k+"value='"+vPR+" /Min' ";
															}
														}else if(comId=="RR"){
															if(vRR!=''){
																k = k+"value='"+vRR+" /Min' ";
															}
														}else if(comId=="BP"){
															if(vLowBP!=''){
																k = k+"value='"+vLowBP+"/"+vHighBP+" mmHg' ";
															}
														}else if(comId=="SPO2"){
															if(vSPO2!=''){
																k = k+"value='"+vSPO2+" %' ";
															}
														}else if(comId=="Weight"){
															if(vWeight!=''){
																k = k+"value='"+vWeight+" KGs' ";
															}
														}else if(comId=="Height"){
															if(vHeight!=''){
																k = k+"value='"+vHeight+" Cms' ";
															}
														}else if(comId=="BMI"){
															if(vBMI!=''){
																k = k+"value='"+vBMI+"' ";
															}
														}
														if(data.textOption!="Optional"){
															k = k+"class='input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
														}else{
															k = k+"class='input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
														}
														
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
												}else{
													if(data.textType =="Text"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
														}else{
															k = k+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="TextArea"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') class=";
														if(data.textOption!="Optional"){
															k = k+"'validate[required,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
														}else{
															k = k+"'validate[optional,maxSize["+data.textSize+"]]' rows=3 cols=80 />"	
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="CheckBox"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	= data.textFieldValue;
														var check1	=	temp.split(",");
														for(var i=0;i<check1.length;i++){
															k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
															if(data.textOption!="Optional"){
																k = k+"'validate[required]' />"	
															}else{
																k = k+"'validate[optional]' />"	
															}
															k=k+check1[i];
														}
														k = k+"</td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Radio"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	= 	data.textFieldValue;
														var check1	=	temp.split(",");
														for(var i=0;i<check1.length;i++){
															k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check1[i]+"' class=";
															if(data.textOption!="Optional"){
																k = k+"'validate[required]' />"	
															}else{
																k = k+"'validate[optional]' />"	
															}
															k=k+check1[i];
														}
														k = k+"</td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Dropdown"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	=	data.textFieldValue;
														var check1	=	temp.split(",");
														k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_mdropdown validate[required]' >"	
														}else{
															k = k+"'input_field_mdropdown validate[optional]' >"	
														}
														k=k+"<option value=''>Select</option>";
														for(var i=0;i<check1.length;i++){
															k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
														}
														k = k+"</select></td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="ListBox"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
														if(data.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'>"
														var temp	=	data.textFieldValue;
														var check1	=	temp.split(",");
														k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_mdropdown validate[required]' >"	
														}else{
															k = k+"'input_field_mdropdown validate[optional]' >"	
														}
														for(var i=0;i<check1.length;i++){
															k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
														}
														k = k+"</select></td></tr>";		
														$("#displayTemplate").append(k);
														k="";
													}
													if(data.textType =="Date"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
														}else{
															k = k+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).datepicker({
															dateFormat: 'dd/mm/yy',
															changeMonth: true,
															changeYear: true,
														});
														k="";
													}
													if(data.textType =="Time"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required]'/>"	
														}else{
															k = k+"'input_field_medium validate[optional]'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).timepicker({});
														k="";
													}
													if(data.textType =="DateTime"){
														var comId	=	data.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
														k ="<tr><td width='25%' style='text-align:left'><label>"+data.textFieldName+"</label>"
															if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
														}
														k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' class=";
														if(data.textOption!="Optional"){
															k = k+"'input_field_medium validate[required] text-input datepicker'/>"	
														}else{
															k = k+"'input_field_medium validate[optional] text-input datepicker'/>"
														}
														k = k+"</td></tr>";
														$("#displayTemplate").append(k);
														$('#'+comId).datepicker({
															dateFormat: 'dd/mm/yy',
															changeMonth: true,
															changeYear: true,
															onSelect: function(datetext){
																var d = new Date(); 
																datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																$('#'+comId).val(datetext);
															},
														});
														k="";
													}
												}
												
												
												var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
											}else{
												if(data.textType =="Label"){
													var colCount	=	data.column;
													var sp	=	data.textFieldName;
													tableName = sp.replace(/[^A-Za-z]+/g, '');
													k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+data.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
													$("#displayTemplate").append(k);
													k="";
													row=data.row;
													widthValue=parseInt(100/colCount);
												}
												if(data.textType =="Text"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"	
													}else{
														k1 = k1+"'input_field_medium validate[optional,maxSize["+data.textSize+"]]' maxlength='"+data.textSize+"' />"
													}
													k1 = k1+"</td>";
												}
												if(data.textType =="TextArea"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_large validate[required,maxSize["+data.textSize+"]]' />"	
													}else{
														k1 = k1+"'input_field_large validate[optional,maxSize["+data.textSize+"]]' />"	
													}
													k1 = k1+"</td>";	
												}
												if(data.textType =="CheckBox"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'>";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'>";
													}
													var temp	= data.textFieldValue;
													var check1	=	temp.split(",");
													for(var i=0;i<check1.length;i++){
														k1=k1+"<input type=checkbox id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
														if(data.textOption!="Optional"){
															k1 = k1+"'validate[required]' />"	
														}else{
															k1 = k1+"'validate[optional]' />"	
														}
														k1=k1+check1[i];
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													k1 = k1+"</td>";
												
												}
												if(data.textType =="Radio"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'>";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'>";
													}
													var temp	= data.textFieldValue;
													var check1	=	temp.split(",");
													for(var i=0;i<check1.length;i++){
														k1=k1+"<input type=radio id='"+comId+"1' name='"+comId+"1' value='"+check1[i]+"' class=";
														if(data.textOption!="Optional"){
															k1 = k1+"'validate[required]' />"	
														}else{
															k1 = k1+"'validate[optional]' />"	
														}
														k1=k1+check1[i];
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													k1 = k1+"</td>";
												
												}
												if(data.textType =="Dropdown"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1'  class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													var temp	=	data.textFieldValue;
													var check1	=	temp.split(",");
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_mdropdown validate[required]' >"	
													}else{
														k1 = k1+"'input_field_mdropdown validate[optional]' >"	
													}
													k1=k1+"<option value=''>Select</option>";
													for(var i=0;i<check1.length;i++){
														k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
													k1 = k1+"</select></td>";		
												}
												if(data.textType =="ListBox"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"1' name='"+comId+"1' multiple size='5' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													var temp	=	data.textFieldValue;
													var check1	=	temp.split(",");
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_mdropdown validate[required]' >"	
													}else{
														k1 = k1+"'input_field_mdropdown validate[optional]' >"	
													}
													for(var i=0;i<check1.length;i++){
														k1=k1+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
													k1 = k1+"</select></td>";
														
												}
												if(data.textType =="Date"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													
													if(dateText == ""){
														dateText	=	comId;
													}else{
														dateText	=	dateText+'@'+ comId;
													}
												}
												if(data.textType =="Time"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													if(timeText == ""){
														timeText	=	comId;
													}else{
														timeText	=	timeText+'@'+comId;
													}
												}
												if(data.textType =="DateTime"){
													var comId	=	data.textFieldName.replace(/[^A-Za-z]+/g, '');
													if(flag){
														k =k+"<tr class='hder'><td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
														flag= false;
													}else{
														k =k+"<td width='"+widthValue+"%'><label>"+data.textFieldName+"</label>"
														k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"1' name='"+comId+"1' class=";
													}
													if(data.textOption!="Optional"){
														k = k+"<span class=mandatory>*</span></td>"
													}else{
														k = k+"</td>"
													}
													if(data.textOption!="Optional"){
														k1 = k1+"'input_field_medium validate[required] text-input datepicker'/>"	
													}else{
														k1 = k1+"'input_field_medium validate[optional] text-input datepicker'/>"
													}
													k1 = k1+"</td>";
													if(dateTimeText == ""){
														dateTimeText	=	comId;
													}else{
														dateTimeText	=	dateTimeText+'@'+comId;
													}
												
												}
												var aObj={"textType":data.textType,"textFieldName":data.textFieldName.replace(/[^A-Za-z]+/g, '')+'1'}
											}
											myArray.push(aObj);
										});
										if(!flag){
											k=k+"</tr>";
											k1=k1+"</tr>";
											$('#'+tableName).append(k);
											$('#'+tableName).append(k1);
											k="";
											k1="";
											for(var m=2;m<=row;m++){
												var dump="";
												var $tr = $('#'+tableName).find("tbody tr:last").clone();
												$tr.find("input,select,textarea").attr("name", function()
												{
													var parts = this.id.match(/(\D+)(\d+)$/);
													return parts[1] + ++parts[2];
												}).attr("id", function(){
													var parts = this.id.match(/(\D+)(\d+)$/);
													return parts[1] + ++parts[2];
												}).val("");
												$('#'+tableName).find("tbody tr:last").after($tr);
												$tr.find("input,select,textarea").attr("name", function()
												{
													var parts = this.id.match(/(\D+)(\d+)$/);
													if(dump != parts[0]){
														if($('*[name='+parts[0]+']').attr('type')==undefined){
															var type=$('*[name='+parts[0]+']').prop('tagName');//no need text field type
														}else{
															var type=$('*[name='+parts[0]+']').attr('type');
														}
														var aObj={"textType":type,"textFieldName":parts[0]}
														dump	=	parts[0];
														myArray.push(aObj);
													}	
												})
											}
											createDatePiker(dateText,row);
											createTimePiker(timeText,row);
											createDateTimePiker(dateTimeText,row);
											dateText="";
											timeText="";
											dateTimeText="";
											flag=true;
										}else{
											$("#displayTemplate").append(k);
											k="";
											flag=true;
										}
									}
									var JSONString	=	JSON.stringify(myArray);
									document.getElementById("saveData").value	=	JSONString.toString();
									$("#clinicalForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
									k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
									$("#displayTemplate").append(k);
									k="";
									if(templateName.toUpperCase()=="WELLS DVT SCORE"){
										document.getElementById("WellsDVTScoreRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
										document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
										document.getElementById("nutritionalAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
										document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
									}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
										document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
									}
								}	
							});
							
						}
						else{
											var date;
											var generatedBy;
											var templateCount;
											var templateID;
											var templateDesc;
											var flag = true;
											var k="";
											var k1="";
											var flag2=true;
											var tableName;
											var count=0;
											var column=0;
											var widthValue=0;
											header=0;
											var myArray = new Array();
												$.each(cheif, function(s,bedData){
													if(bedData.displayDir !=null && bedData.displayDir!=""){
														if(bedData.displayDir	==	"Vertical"){
															if(flag){
																$("#displayTemplate").append(k);
																k="";
															}else{
																k	 = k+"</tr>"
																k1	 = k1+"</tr>"
																$('#'+tableName).append(k);
																$('#'+tableName).append(k1);
																k="";
																k1="";
															}
															flag=true;
														}else{
															if(flag){
																$("#displayTemplate").append(k);
																k="";
															}else{
																k	 = k+"</tr>"
																k1	 = k1+"</tr>"
																$('#'+tableName).append(k);
																$('#'+tableName).append(k1);
																k="";
																k1="";
															}
															column	=	bedData.column;
															header	=	bedData.column;
															count=column;
															tableName	=	'table'+j;
															j++;
															flag=false;
															flag2=true;
														}
													}
													if(flag){
														if(bedData.textType =="Label"){
															k=k+"<tr><td colspan='2'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr>"
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Text"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
																if(bedData.textOption!="Optional"){
															k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"	
															}else{
																k = k+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' />"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="TextArea"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
															
															if(bedData.textOption!="Optional"){
																k = k+"class='validate[required,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
															}else{
																k = k+"class='validate[optional,maxSize["+bedData.textSize+"]]' cols=80 rows=3>"	
															}
															if(bedData.textFieldValue!=null){
																k=k+""+bedData.textFieldValue+"";
															}
															k = k+"</textarea></td></tr>";
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="CheckBox"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															for(var i=0;i<check2.length;i++){
																k=k+"<input type=checkbox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																if(check1.indexOf(check2[i])>-1){
																	k=k+" checked ";
																}
																if(bedData.textOption!="Optional"){
																	k = k+" class='validate[required]' />"	
																}else{
																	k = k+" class='validate[optional]' />"	
																}
																k=k+check2[i];
															}
															k = k+"</td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Radio"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															for(var i=0;i<check2.length;i++){
																k=k+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																if(check1.indexOf(check2[i])>-1){
																	k=k+" checked ";
																}
																if(bedData.textOption!="Optional"){
																	k = k+" class='validate[required]' />"	
																}else{
																	k = k+" class='validate[optional]' />"	
																}
																k=k+check2[i];
															}
															k = k+"</td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Dropdown"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															k=k+"<select  id='"+comId+"' name='"+comId+"'  class=";
															if(bedData.textOption!="Optional"){
																k = k+"'input_field_mdropdown validate[required]' >"	
															}else{
																k = k+"'input_field_mdropdown validate[optional]' >"	
															}
															k=k+"<option value=''>Select</option>";
															for(var i=0;i<check2.length;i++){
																if(check1.indexOf(check2[i])>-1){
																	k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																}else{
																	k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																}
															}
															k = k+"</select></td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="ListBox"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'>"
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;
																check1	=	temp1.split(",");
															}
															var temp2	= bedData.templateFieldValue;
															var check2	=	temp2.split(",");
															k=k+"<select  id='"+comId+"' name='"+comId+"' multiple size='5'  class=";
															if(bedData.textOption!="Optional"){
																k = k+"'input_field_mdropdown validate[required]' >"	
															}else{
																k = k+"'input_field_mdropdown validate[optional]' >"	
															}
															for(var i=0;i<check2.length;i++){
																if(check1.indexOf(check2[i])>-1){
																	k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																}else{
																	k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																}
															}
															k = k+"</select></td></tr>";		
															$("#displayTemplate").append(k);
															k="";
														}else if(bedData.textType =="Date"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
															});
															k="";
														}else if(bedData.textType =="Time"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required]'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional]'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).timepicker({});
															k="";
														}else if(bedData.textType =="DateTime"){
															var comId	=	bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '');
															k ="<tr><td width='25%' style='text-align:left'><label>"+bedData.textFieldName+"</label>"
															if(bedData.textOption!="Optional"){
																k = k+"<span class=mandatory>*</span>"
															}
															k=k+"</td><td style='text-align:left'><input type=text id='"+comId+"' name='"+comId+"' ";
															if(bedData.textFieldValue!=null){
																k=k+" value='"+bedData.textFieldValue+"' ";
															}
															if(bedData.textOption!="Optional"){
																k = k+"class='input_field_medium validate[required] text-input datepicker'/>"	
															}else{
																k = k+"class='input_field_medium validate[optional] text-input datepicker'/>"
															}
															k = k+"</td></tr>";
															$("#displayTemplate").append(k);
															$('#'+comId).datepicker({
																dateFormat: 'dd/mm/yy',
																changeMonth: true,
																changeYear: true,
																onSelect: function(datetext){
																	var d = new Date();
																	datetext=datetext+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds();
																	$('#'+comId).val(datetext);
																},
															});
															k="";
														}
														var aObj={"textType":bedData.textType,"textFieldName":bedData.textFieldName.replace(/[^a-zA-Z0-9]/g, '')}
													}else{
														if(bedData.textType =="Label"){
															var colCount	=	bedData.column;
															var sp	=	bedData.fieldName;
															tableName = sp.replace(/[^A-Za-z]+/g, '');
															k="<tr><td colspan='2'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+colCount+"'><fieldset class='step'><legend>"+bedData.textFieldName+"</legend></fieldset></td></tr></table></td></tr>"
															$("#displayTemplate").append(k);
															k="";
															row=bedData.row;
															widthValue=parseInt(100/colCount);
														}else if(bedData.textType =="Text"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"' /></td>"
																}
															}
														}else if(bedData.textType =="TextArea"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																}
																if(bedData.textFieldValue!=null){
																	k1=k1+""+bedData.textFieldValue+"";
																}
																k1 = k1+"</textarea></td>";
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><textarea id='"+comId+"' name='"+comId+"' onBlur=capitalizeSentences('"+comId+"') ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,maxSize["+bedData.textSize+"]]' maxlength='"+bedData.textSize+"'>"
																}
																if(bedData.textFieldValue!=null){
																	k1=k1+""+bedData.textFieldValue+"";
																}
																k1 = k1+"</textarea></td>";
															}
														}else if(bedData.textType =="CheckBox"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=checkBox id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Radio"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]+""	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]+""
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'>"
																	for(var i=0;i<check2.length;i++){
																		k1=k1+"<input type=radio id='"+comId+"' name='"+comId+"' value='"+check2[i]+"' ";
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+" checked ";
																		}
																		k1=k1+" value='"+check2[i]+"' ";
																		if(bedData.textOption!="Optional"){
																			k1 = k1+"class='validate[required]'/>"+check2[i]	
																		}else{
																			k1 = k1+"class='validate[optional]'/>"+check2[i]
																		}
																	}
																	k1=k1+" </td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Dropdown"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	k1=k1+"<option value=''>Select</option>";
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="ListBox"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															var check1	=	"";
															if(bedData.textFieldValue!=null){
																var temp1	= 	bedData.textFieldValue;//save data
																check1	=	temp1.split(",");
															}
															var temp2	= 	bedData.templateFieldValue;//template data
															var check2	=	temp2.split(",");
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																	flag2=false;
																}else{
																	k1=k1+"<td width='"+widthValue+"%'><select  id='"+comId+"' name='"+comId+"' multiple size='5' ";
																	if(bedData.textOption!="Optional"){
																		k1 = k1+"class='validate[required]'>"	
																	}else{
																		k1 = k1+"class='validate[optional]'>"
																	}
																	for(var i=0;i<check2.length;i++){
																		if(check1.indexOf(check2[i])>-1){
																			k1=k1+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}else{
																			k1=k1+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
																		}
																	}
																	k1=k1+"</select></td> ";
																	count--;
																}
															}
														}else if(bedData.textType =="Date"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required,custom[custdate]] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional,custom[custdate]] text-input datepicker' /></td>"
																}
															}
															
															if(dateText==""){
																dateText	= comId;
															}else{
																dateText	= dateText+'@'+comId;
															}
														}else if(bedData.textType =="Time"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required]' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional]' /></td>"
																}
															}
															if(timeText==""){
																timeText	= comId;
															}else{
																timeText	= timeText+'@'+comId;
															}
														}else if(bedData.textType =="DateTime"){
															var comId	=	bedData.fieldName.replace(/[^A-Za-z0-9]+/g, '');
															if(count == 0){
																count	=	column;
																k1=k1+"</tr>"
																flag2	=	true;
															}
															if(header > 0){
																header--;
																if(flag2){
																	k=k+"<tr class='hder'><td  width='"+widthValue+"%'><label>"+bedData.textFieldName+"<label>"
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																	flag2=false;
																}else{
																	k=k+"<td width='"+widthValue+"%'><label>"+bedData.textFieldName+"</label>"
																	k1=k1+"<td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																	count--;
																}
																if(bedData.textOption!="Optional"){
																	k = k+"<span class=mandatory>*</span></td>"
																}else{
																	k = k+"</td>"
																}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																}
															}else{
																if(flag2){
																	k1=k1+"<tr><td width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																	count--;
																	flag2=false;
																}else{
																	count--;
																	k1=k1+"<td  width='"+widthValue+"%'><input type=text id='"+comId+"' name='"+comId+"' ";
																}
																if(bedData.textFieldValue!=null){
																		k1=k1+" value='"+bedData.textFieldValue+"' ";
																	}
																if(bedData.textOption!="Optional"){
																	k1 = k1+"class='input_field_medium validate[required] text-input datepicker' /></td>"	
																}else{
																	k1 = k1+"class='input_field_medium validate[optional] text-input datepicker' /></td>"
																}
															}
															if(dateTimeText==""){
																dateTimeText	= comId;
															}else{
																dateTimeText	= dateTimeText+'@'+comId;
															}
														}
														var aObj={"textType":bedData.textType,"textFieldName":bedData.fieldName.replace(/[^a-zA-Z0-9]/g, '')}
													}
													myArray.push(aObj);
												});
												if(flag){
													$("#displayTemplate").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													$('#'+tableName).append(k);
													$('#'+tableName).append(k1);
													k="";
													k1="";
												}
												var JSONString	=	JSON.stringify(myArray);
												document.getElementById("saveData").value	=	JSONString.toString();
								
										k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td align=left colspan='2'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td align=left colspan='2'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td align=left colspan='2'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td align=left colspan='2'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td align=left colspan='2'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
										$("#displayTemplate").append(k);
										k="";
										if(templateName.toUpperCase()=="WELLS DVT SCORE"){
											document.getElementById("WellsDVTScoreRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
											document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
											document.getElementById("nutritionalAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
											document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
										}else if(templateName.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
											document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
										}
									
									createDatePiker1(dateText);
									createTimePiker1(timeText);
									createDateTimePiker1(dateTimeText);											
								}
							});
						});
						});
				}
				}
							
						
});
});