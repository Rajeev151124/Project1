<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.RtdPackageHdrPatientTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacBillHeadsPatTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacBedTypePatTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacServicePackPatTbl" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RtdPackageHdrPatientTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<style>
	       .pointerEvents{
                pointer-events:none !important;
				background:#bcbcbc;
                }	
		</style>
		<script>
			
			$(function() {
				$('#fromDate').datepicker({ 
					//maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				/*$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });*/
			});
			
			function set(target) {
				 var formStatus=$('#saveForm').validationEngine('validate');
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			//Services
			
			function addConditionServicesRows() {
				var mlastRow=document.getElementById('serDetailsTbl').rows.length-1;
				var tbl = document.getElementById('serDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					//var cell9 = row.insertCell(2);
					//var textNode = document.createTextNode('Delete');
					//cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('serDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'rtdPacServicePackId' + iteration;
					el12.id 		= 	'rtdPacServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'servicesId' + iteration;
					el0.id 			= 	'servicesId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						Hashtable ht		=	util.getMaterialSPListForRTSOnly();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'serviceQty' + iteration;
					el2.id = 'serviceQty' + iteration;
					el2.size = 15;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					//el9.name = 'serdel' + iteration;
					//el9.id = 'serdel' + iteration;
					//el9.src="images/delete.png";
					//el9.onclick = function(){deleteRecordFromServiceTable(iteration)};
					//cell9.appendChild(el9); 
				}
			}
			
			
			function deleteRecordFromServiceTable(event) {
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
								var tbl 		= 	document.getElementById('serDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("serDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('servicesId'+i).id				=	'servicesId' + j;
										document.getElementById('servicesId'+j).name				=	'servicesId' + j;
										document.getElementById('serviceQty'+i).id				=	'serviceQty' + j;
										document.getElementById('serviceQty'+j).name			=	'serviceQty' + j;
										document.getElementById('serdel'+i).id						=	'serdel' +j;
										document.getElementById('serdel'+j).name					=	'serdel' + j;
										document.getElementById('serdel'+j).onclick				=	function(){deleteRecordFromServiceTable(j)};
									}(i));
								}
								document.getElementById('serDetailsTblLength').value			=	length-2;
								if(document.getElementById('serDetailsTblLength').value == 0){
									document.getElementById("serDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('serDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromServiceTable(j)};
							}
						}
					});
			}
			
			function getIpdPkgDetails(value){
				if(document.getElementById("patientId").value !=""){
					if(value!=""){
						if(document.getElementById("serDetailsTblLength").value>0){
							$("#serDetailsTbl tr").remove();
							document.getElementById("serDetailsTblLength").value=0
						} 
						$.ajax({
							type: "POST",
							url: "ajaxAction.do?dispatch=getRtdPkgDetails&packageId="+value+"&interPatPer="+document.getElementById("interPatPer").value,
							dataType:"json",
							success: function(data){
								if(data.Messages.length){
									$.each(data.Messages, function(i,small){
										$.each(small, function(property, cheif) {
											//console.log("property----"+property);
											if(property=="ipdHdtAmtStay"){
												if(cheif.length){
													$.each(cheif, function(s,packAmtStay){
														document.getElementById("packageAmount").value=packAmtStay.packAmt;
														document.getElementById("noOfDaysStay").value=packAmtStay.noStay;
														if(packAmtStay.grpId=="Z010"){
															disableOnChange(packAmtStay.payerActive,'rateId');
														}else if(packAmtStay.grpId=="Z003"){
															disableOnChange(packAmtStay.payerActive,'payerId');
														}else if(packAmtStay.grpId=="Z005"){
															disableOnChange(packAmtStay.payerActive,'tpaCorporateId');
														}
													});	
												}
											}
											if(property=="packServiceArray"){
												if(cheif.length){
													$.each(cheif, function(s,packSerData){
														addConditionServicesRowsForAjax(packSerData);
													});	
												}
											}
										});	
									});
								}
							}
						});
					}else {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'RTD Package Payer Rate ', 
							message:  'Select Rtd Package', 
							timeout:   2000 
						});
					}
				}else{
					document.getElementById('service').value = '';
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'RTD Package Payer Rate ', 
			            message:  'Please select PatientId', 
			            timeout:   2000 
			        });
				}
			}
			
			
			
			function addConditionServicesRowsForAjax(packSerData) {
				var mlastRow=document.getElementById('serDetailsTbl').rows.length-1;
				var tbl = document.getElementById('serDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					//var cell9 = row.insertCell(2);
					//var textNode = document.createTextNode('Delete');
					//cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('serDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'rtdPacServicePackId' + iteration;
					el12.id 		= 	'rtdPacServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'servicesId' + iteration;
					el0.id 			= 	'servicesId' + iteration;
					el0.setAttribute('class','input_field_xldropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					//var objOption	=	document.createElement('option') ;  
					//objOption.text	=	"Select"; 
					//objOption.value	=	"";
					//el0.options.add(objOption);
				<% 	try {
						Hashtable ht		=	util.getMaterialSPListForRTSOnly();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
							if('<%=id%>'==packSerData.matSercode){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								objOption1.disabled=true;
								el0.options.add(objOption1) ;	
							}
							//el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'serviceQty' + iteration;
					el2.id = 'serviceQty' + iteration;
					el2.size = 15;
					el2.readOnly = true;
					el2.value = packSerData.matSerqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					//el9.name = 'serdel' + iteration;
					//el9.id = 'serdel' + iteration;
					//el9.src="images/delete.png";
					//el9.onclick = function(){deleteRecordFromServiceTable(iteration)};
					//cell9.appendChild(el9); 
				}
			}
			
			//Bill Sub Head
			
			
			
			//bill Head Script
			
			
			
			function loadValues(reset) {
		<%		if(request.getAttribute("rtdPacPayerRateHeader") != null) {
					form 	=	(RtdPackageHdrPatientTbl) request.getAttribute("rtdPacPayerRateHeader");%>
					document.getElementById('packClear').disabled=true;
					
					document.getElementById('serAdd').disabled=true;
		<%			if(form.getRtdPackageHdrPatientId()!=null){   %>
						$("#rtdPackageHdrPatientId").val('<%=form.getRtdPackageHdrPatientId()%>');
		<%			}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z010")) {  %>
						$("#rateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#rateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#payerId").attr("disabled",true);
						$("#tpaCorporateId").attr("disabled",true);
	<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004")) {  %>
						$("#payerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#payerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#rateId").attr("disabled",true);
						$("#tpaCorporateId").attr("disabled",true);
	<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003")) {  %>
						$("#tpaCorporateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#tpaCorporateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#rateId").attr("disabled",true);
						$("#payerId").attr("disabled",true);
	<%				}if(form.getPatientDetailsTbl()!=null){ %>
						$("#patientId").val('<%=form.getPatientDetailsTbl().getPatientId()%>');
	<%					if(form.getPatientDetailsTbl().getFirstName()!=null){			%>
							$("#patientName").val('<%=form.getPatientDetailsTbl().getFirstName()%>');
	<%					}					
					}if(form.getEpisodeDetailsTbl()!=null){ %>
						$("#episodeId").val('<%=form.getEpisodeDetailsTbl().getEpisodeId()%>');
		<%			}if(form.getMasterRateTypeTbl()!=null){ %>
						$("#rateTypeId").val('<%=form.getMasterRateTypeTbl().getRateTypeId()%>');
						$("#rateTypeDesc").val('<%=form.getMasterRateTypeTbl().getRateTypeDesc()%>');
		<%			}
					if(form.getRtdPackageHdrCustTbl()!=null){ 
						String materialDesc="";
						String materialId="";
						String payerName="";
						if(form.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl()!=null){
							materialDesc=form.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
							materialId=form.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						}
						if(form.getRtdPackageHdrCustTbl().getMsCustomerSpTbl()!=null){
							payerName=form.getRtdPackageHdrCustTbl().getMsCustomerSpTbl().getName1();
						}
						String name=materialDesc+" => "+payerName+" => "+materialId;%>
						$("#packageName").val('<%=name%>');
						$("#service").val('<%=form.getRtdPackageHdrCustTbl().getRtdPackageHdrCustId()%>');
		<%			}
					if(form.getNoOfDaysStay()!=null){     %>
						$("#noOfDaysStay").val('<%=form.getNoOfDaysStay()%>');
						document.getElementById("noOfDaysStay").readOnly		=	true;
		<%			}if(form.getPackageAmount()!=null){    %>
						$("#packageAmount").val('<%=form.getPackageAmount()%>');
						document.getElementById("packageAmount").readOnly		=	true;
		<%			}if(form.getValidityFrom()!=null) {    %>
						document.getElementById("fromDate").value	=	'<%=sdf.format(form.getValidityFrom()) %>';
						$('#fromDate').attr('readonly',true).datepicker("destroy");
	<%				}if(form.getValidityTo()!=null) { 	  %>
						document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
	<%				}
						if(request.getAttribute("serDetails")!=null){
							ArrayList serlist =(ArrayList)request.getAttribute("serDetails");
							if(serlist!=null && serlist.size()>0){
								Iterator mit = serlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									RtdPacServicePackPatTbl bhBean	=	(RtdPacServicePackPatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionServicesRows();
									}
				<%					if(bhBean.getRtdPacServicePackPatId()!=null){  %>
										document.getElementById("rtdPacServicePackId<%=k%>").value	 =	'<%=bhBean.getRtdPacServicePackPatId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#servicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#servicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getQuantity()!=null){  %>
										document.getElementById("serviceQty<%=k%>").value	 =	'<%=bhBean.getQuantity()%>';
										document.getElementById("serviceQty<%=k%>").readOnly		=	true;
				<%					}%>
										document.getElementById("serdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
				}else{ %>
			<%	}  %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'RTD Package Patient Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			
			function addDate(){
			    var fromFormat			=	document.getElementById("fromDate").value;
				var numberOfDaysToAdd   = document.getElementById("noOfDaysStay").value;
				//console.log("-fromFormat----"+fromFormat);
				var val 		= fromFormat.split("/");
				var finalVal	=	val[1]+'/'+val[0]+'/'+val[2];
				//console.log("-finalVal----"+finalVal);
				var someDate 	= new Date(finalVal);
				//console.log("-someDate----"+someDate);
				someDate.setDate(someDate.getDate() + parseInt(numberOfDaysToAdd)); 
				var dd1 = someDate.getDate();
				var mm1 = someDate.getMonth() + 1;
				var y1 = someDate.getFullYear();
				var someFormattedDate1 = dd1 + '/'+ mm1 + '/'+ y1;
				//console.log("-someFormattedDate1----"+someFormattedDate1);
			    document.getElementById("toDate").value	=	someFormattedDate1;
			}
			
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPayerOFPatientForRtd",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
						});					
						},
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.id );
						$( "#episodeId" ).val( ui.item.episodeID );
						$( "#patientName" ).val( ui.item.name );
						$( "#rateTypeDesc" ).val( ui.item.rateType );
						$( "#rateTypeId" ).val( ui.item.rateTypeId );
						$( "#activePayerId" ).val( ui.item.payerActive );
						$( "#activePayerTariffId" ).val( ui.item.payerTarrif );
						document.getElementById('requestService').innerHTML=ui.item.requestService;
						document.getElementById("patientId").readOnly=true;
						document.getElementById("episodeId").readOnly=true;
						document.getElementById("patientName").readOnly=true;
						//console.log(ui.item.grpId);
						document.getElementById('interPatPer').value = ui.item.interPatPercentage;
						if(ui.item.grpId=="Z010"){
							document.getElementById("rateId").value=ui.item.payerActive;
							disableOnChange(ui.item.payerActive,'rateId');
						}else if(ui.item.grpId=="Z004"){
							document.getElementById("payerId").value=ui.item.payerActive;
							disableOnChange(ui.item.payerActive,'payerId');
						}else if(ui.item.grpId=="Z003"){
							//console.log(ui.item.payerActive)
							document.getElementById("tpaCorporateId").value=ui.item.payerActive;
							//$("select[name='tpaCorporateId'] option[value='"+ui.item.payerActive+"']").attr("selected", true);
							disableOnChange(ui.item.payerActive,'tpaCorporateId');
						}
						//getIpdPackagesByPayerandRateType(ui.item.rateTypeId,ui.item.payerActive,ui.item.payerTarrif,'service');
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("rateTypeId").value='';
							document.getElementById("activePayerId").value='';
							document.getElementById("activePayerTariffId").value='';
							document.getElementById("rateTypeDesc").value='';
							document.getElementById("rateId").value='';
							document.getElementById("payerId").value='';
							document.getElementById("tpaCorporateId").value='';
							document.getElementById('payerId').disabled=false;
							document.getElementById('tpaCorporateId').disabled=false;
							document.getElementById('rateId').disabled=false;
							document.getElementById('requestService').innerHTML="";
							//getIpdPackagesByPayerandRateType('','','','service');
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
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.episodeID + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("episodeId").value='';
				document.getElementById("rateTypeId").value='';
				document.getElementById("activePayerId").value='';
				document.getElementById("activePayerTariffId").value='';
				
				document.getElementById("service").value='';
				document.getElementById("packageName").value='';
				document.getElementById("requestService").innerHTML='';
				document.getElementById("rateTypeDesc").value='';
				document.getElementById("rateId").value='';
				document.getElementById("payerId").value='';
				document.getElementById("tpaCorporateId").value='';
				document.getElementById('payerId').disabled=false;
				document.getElementById('tpaCorporateId').disabled=false;
				document.getElementById('rateId').disabled=false;
				//getIpdPackagesByPayerandRateType('','','','service');
				document.getElementById("noOfDaysStay").value='';
				document.getElementById("packageAmount").value='';
				document.getElementById("fromDate").value='';
				document.getElementById("toDate").value='';
				if(document.getElementById("serDetailsTblLength").value>0){
					$("#serDetailsTbl tr").remove();
					document.getElementById("serDetailsTblLength").value=0
				} 
			}
			
			function resetPackageValues(){
				document.getElementById("service").value='';
				document.getElementById("packageName").value='';
				document.getElementById("noOfDaysStay").value='';
				document.getElementById("packageAmount").value='';
				document.getElementById("fromDate").value='';
				document.getElementById("toDate").value='';
				if(document.getElementById("serDetailsTblLength").value>0){
					$("#serDetailsTbl tr").remove();
					document.getElementById("serDetailsTblLength").value=0
				} 
			}
			
			function disableEnable(strBoolean){
				document.getElementById('tpaCorporateId').disabled=strBoolean;
				document.getElementById('tpaCorporateId').value="";
			}
			
			function toggle(strBln){
				document.getElementById('rateId').disabled=strBln;
				document.getElementById('rateId').value="";
				document.getElementById('payerId').disabled=strBln;
				document.getElementById('payerId').value="";
			}
			function disableOnChange(value,str){
				if(value == "" && str == 'rateId'){
					document.getElementById('payerId').disabled=false;
					document.getElementById('payerId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'rateId'){
					document.getElementById('payerId').disabled=true;
					document.getElementById('payerId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'payerId'){
					document.getElementById('rateId').disabled=false;
					document.getElementById('rateId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'payerId'){
					document.getElementById('rateId').disabled=true;
					document.getElementById('rateId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'tpaCorporateId'){
					toggle(false);
				}else if(value != "" && str == 'tpaCorporateId'){
					toggle(true);
				}
			}
			
			$(function() {
				$( "#packageName" ).focus(function() {
					var rateTypeId		=	document.getElementById("rateTypeId").value;
					var payerId			=	document.getElementById("activePayerId").value;
					var payerTariffId	=	document.getElementById("activePayerTariffId").value;
					$( "#packageName" ).autocomplete({
						source: "ajaxAction.do?dispatch=getRtdPackagesByPayerandRateTypeForAssign"+"&rateType="+rateTypeId+"&payer="+payerId+"&payerTariff="+payerTariffId,
						open: function(event, ui) {
							$(this).autocomplete("widget").css({
								"width": 600,
								"max-height":'200px',
								"overflow-y": 'auto',
								"overflow-x": 'hidden'
							});					
							},
						select: function( event, ui ) {
							$( "#service" ).val( ui.item.id );
							$( "#packageName" ).val( ui.item.name );
							getIpdPkgDetails(ui.item.id);
							return false;
						},
						
						change: function( event, ui ) {
							if(ui.item==null){
								document.getElementById('service').value="";
								document.getElementById('packageName').value="";
								return false;
							}
						}
					}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
						return $( "<li>" )
						 .append( "<a>" + item.name +"</a>" )
						.appendTo( ul );
					};
				});		
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>RTD Package Assignment To Patient</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="rtdPackagePateintAction.do" method="post">			
					<input type="hidden" name="rtdPackageHdrPatientId" id="rtdPackageHdrPatientId"/>
					<table>
						<tr>
							<td align="right">Patient Id <span class="mandatory">*</span></td>
							<td>
							<%if(request.getAttribute("buttonText") != null) { %>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly/>
							<%} else{%>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								</b>
								<label id="requestService" name="requestService"></label>
							<%  } %>
							</td>
						</tr>
						<tr>
							<td align="right">Patient Name </td>
							<td> <input  type="text" id="patientName" name="patientName" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Episode Id</td>
							<td> <input  type="text" id="episodeId" name="episodeId" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Rate</td>
							<td align="left">
								<select id="rateId" name="rateId"  onchange="disableOnChange(this.value,'rateId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String rateId		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											rateId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(rateId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
						</tr>
						<tr>
							<td align="right">Payer (Insurance)</td>							
							<td align="left">
								<select id="payerId" name="payerId" onchange="disableOnChange(this.value,'payerId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String payerId		=	null;
										String id			=	null; 
										String desc			=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											payerId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(payerId)) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>	
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
						</tr>							
						<tr>
							<td align="right">Corporate</td>							
							<td align="left">
								<select id="tpaCorporateId" name="tpaCorporateId" onchange="disableOnChange(this.value,'tpaCorporateId');"class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTPACorporateList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										String tpaId		=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											tpaId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id == tpaId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Rate Type<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" readOnly name="rateTypeDesc" id="rateTypeDesc" />
								<input type="hidden" readOnly name="rateTypeId" id="rateTypeId" />
								<input type="hidden" readOnly name="activePayerId" id="activePayerId" />
								<input type="hidden" readOnly name="activePayerTariffId" id="activePayerTariffId" />
							</td>
						</tr>	
						<tr>
							<td align="right">Package<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<input type="text" name="packageName" id="packageName" class="input_field_medium validate[required]" />
								<input type="button" id="packClear" name="packClear" value="Clear" onclick="resetPackageValues()"/>
								<input type="hidden" name="service" id="service" />
							</td>
							
						</tr>
						<tr>
							<td align="right" width="20%">No. of Days Stay<span class="mandatory">*</span></td>
							<td align="left" width="28%"><input type="text" name="noOfDaysStay" id="noOfDaysStay" class="input_field_medium validate[required,integer]"  readOnly /></td>
						</tr>
						<tr>
							<td align="right" width="20%">Amount</td>
							<td align="left" width="28%"><input type="text" name="packageAmount" id="packageAmount" class="input_field_medium validate[optional,amount]" readOnly /></td>
						</tr>
						<tr>
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required] text-input datepicker" maxlength="40" onchange="addDate();" readOnly /> - 
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[required] text-input datepicker" maxlength="40" readOnly />  </td>
						</tr>	
					</table>
					<table width="100%">
						
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Service(s)</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="serDetailsTbl" border="0" width="100%">
									<input type="hidden" name="serDetailsTblLength" id="serDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button"  id="serAdd" name="serAdd" value="Add" style="display:none;"/></td>
						</tr> 
						<tr></tr>
						<tr></tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="cancelPackage" name="cancelPackage" value="Cancel Package" class="addPointerEvents" onclick="set('cancelPackage');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save'); " />
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="interPatPer" name="interPatPer" />
								<input type="hidden" id="schemeServicePackLength" name="schemeServicePackLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>