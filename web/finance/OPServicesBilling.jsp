<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");
%>
<%Utility util = Utility.getInstance();
SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script>
	
	
			$(document).ready(function() {
				$("#outpatient").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%
			if(request.getAttribute("patientId")!=null && !request.getAttribute("patientId").equals("")){%> 
			document.getElementById('epdPatId').value='<%=request.getAttribute("patientId")%>';
			<% }
			if(request.getAttribute("episodeId")!=null &&  !request.getAttribute("episodeId").equals("") ){%>
				document.getElementById('episodeId').value='<%=request.getAttribute("episodeId")%>';
				<%}
				if(request.getAttribute("stat")!=null && request.getAttribute("stat").equals("")){%>
			 if(document.getElementById("requestFrom").value=='paId'&& document.getElementById("requestFrom").value=='epdId' ){
				 			
							$('<div></div>').appendTo('body')
								.html('<div><h5><center>DO YOU TO PRINT DETAILS?</h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 2000000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
								 
							} else{ 
							   $('<div></div>').appendTo('body')
								.html('<div><h5><center> DO YOU WANT TO CONTINUE  PAYMENT OR DISCOUNT</center></h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 2000000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},
										Discount: function () {
											document.outpatient.dispatch.value	=	'oPServiceDiscountRedirect';
											$("#outpatient")[0].submit();
											$(this).dialog("close");
										},
										Payment: function () {
									    document.outpatient.dispatch.value	=	'oPServiceBillingRdirect';
											$("#outpatient")[0].submit();
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();	
									}
								});
							}
<%}%>  		
		});
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
		
		function set(target){ 
		var formStatus=$('#outpatient').validationEngine('validate');
         if(formStatus){	
		   document.outpatient.dispatch.value=target;
	     }	
		}
		window.onload = function() {
		
		<%String msg = "";
			if (request.getAttribute("status") != null) {
				msg = request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
				
	<%} 	if(request.getAttribute("patientId")!=null){
				String paId=(String)request.getAttribute("patientId");%>
				document.getElementById("patientId").value='<%=paId%>';
	<%		}
			if (request.getParameter("patient") != null) {
				String paId = (String) request.getAttribute("patient");%>
				document.getElementById("patientId").value='<%=paId%>';
				<%	}
				
			int j = 1;
			String patid ="";
			String s[] = new String[2];
			if(request.getParameter("patid")!=null){
				patid = request.getParameter("patid");
				s=patid.split("=");
				patid = s[1];
			}
			String fName="";
			String lName="";
			String mName="";
			String dob="";
			String gender="";
			String name="";
			Long consultantDrId =0L;
			String refDoc="";
			String refHos="";
			String discId="";
			String spacility= ""; 
			String age="";
			String epdPatId="";
			String episode="";
			Double outStandingAmt	=	0.0;
			String paymenttType="";
			String patinetType="";
			if (request.getAttribute("FormBean") != null) {
				form = (EpisodeDetailsTbl) request.getAttribute("FormBean");
				if(form.getPatientDetailsTbl()!=null){
					if(form.getPatientDetailsTbl().getFirstName()!=null){	
						fName=form.getPatientDetailsTbl().getFirstName();
					}
						if(form.getPatientDetailsTbl().getPatientId()!=null){	
						epdPatId=form.getPatientDetailsTbl().getPatientId();%>
						document.getElementById('epdPatId').value='<%=epdPatId%>';
						<%
					}
					if(form.getEpisodeId()!=null){
						episode=form.getEpisodeId();%>
						document.getElementById('episode').value='<%=episode%>';
						<%
					}
					 
					if(form.getPatientDetailsTbl().getLastName()!=null){
						lName=form.getPatientDetailsTbl().getLastName();
					}
					if(form.getPatientDetailsTbl().getDob()!=null){
						dob=form.getPatientDetailsTbl().getDob().toString();
						 age=util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));
					}
					if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					      gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
					if(form!=null){
					if(form.getEmpDetailsTbl()!=null ){
						name=form.getEmpDetailsTbl().getFirstName()+" "+form.getEmpDetailsTbl().getLastName();
					}
					if(form.getEmpDetailsTbl()!=null ){
						consultantDrId=form.getEmpDetailsTbl().getEmployeeId();
					}
				     if(form.getMasterDepartmentTbl()!=null ){
					   spacility=form.getMasterDepartmentTbl().getDepartmentDesc();
					}
					if(form.getRefDoctor()!=null){
						refDoc=form.getRefDoctor();
					}
					
					if(form.getRefHospital()!=null){
						refHos=form.getRefHospital();
					}
				}%>  //alert('<%=episode%>');
				$('#patientId').attr('readonly', true);
			//	document.getElementById('paymentMode2').value = 1002;
				document.getElementById("age").value='<%=age%>'
			//	paymentModeSelectInitial();changeMandotory(1002);validationForRemarks();
				  <%if(request.getAttribute("epiPayer")!=null){%>
						document.getElementById("payerName").value='<%=request.getAttribute("epiPayer")%>'
				  <%}if(request.getAttribute("epiPayerId")!=null){%>
						document.getElementById("payerId").value='<%=request.getAttribute("epiPayerId")%>'
				  <%}%>	 
				<%}if(request.getAttribute("patientType") != null){
		        patinetType=(String)request.getAttribute("patientType");
			   if(patinetType.equals("CREDIT")){
				  paymenttType="CREDIT";
			   }else{
				   paymenttType="CASH";
			   }
		    }%>
									
		}		
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOpenEpisodeOPPatients", //  changed for IP adn OP
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #episodeId ").val( ui.item.episode );
					document.getElementById("episodeId").readOnly=true;
					$(" #patientStatus ").val(ui.item.patientStatus);
					
					if(ui.item.patientStatus=='Inactive'){
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
							document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+ui.item.remarks;
					}
					
					$(" #category ").val(ui.item.category);
					if(ui.item.category=='Foreign National'){
						alert("Only dollars are accepted");
					}
					return false;
					},
				
					change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" +item.episode+ "-" +item.openDate+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		               
			function resetService(){
			$('#blockedId').html(" ");
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("episodeId").value='';			
			document.getElementById("episodeId").readOnly=false;
			document.getElementById("patientName").value='';			
			document.getElementById("gender").value='';			
			document.getElementById("age").value='';		
			//document.getElementById("payerName").value='';			
			document.getElementById("department").value='';			
			document.getElementById("consultingDr").value='';
			//window.location.reload();
		}
		 
		//Service add code start here 
		
		
		function getServicePriceandUOM() {
			// alert('serviceId====');
				var str			=	document.getElementById('serviceId').value;
				var payerLen	=	document.getElementById('payerTblLength').value;
				var episodeRateType	=	document.getElementById('rateTypeForOp').value;
				 var interPatientCategory	=	'';
				 var payer		=	document.getElementById('payerId').value;
				  getServicePriceMatrix(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
				 var payerGrp	=	"";
				 var payerTarrif =	"";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
			}
				function getNetPrice(length){
				var tot= new Number(0); 
				for(var i=1;i<=parseInt(length);i++){
					if(document.getElementById("serviceQuantity"+i).value!='' && document.getElementById('servicePrice'+i).value!=''){
						document.getElementById('netPrice'+i).innerHTML=(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
						tot = tot+(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
					}
				}
				$('#grandTotal').val(tot.toFixed(2));
				
			}
			function serviceAvailCheckForPharmacy(iteration){
				if(document.getElementById('pharmacyAvailed'+iteration).value==1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Service cannot be cancelled after confirmation', 
						
						timeout:   2000 
					});
					document.getElementById('pharmacyCheck'+iteration).checked=true;
				}
			}
			
			function adjustServiceTable(result) {
				
				var items		=	result.split("#");
				var serTab			=	document.getElementById('serviceTblLength').value;
				var flag=true;
				if(serTab!=""){
					for(var i=1;i<=parseInt(serTab);i++){
						if(document.getElementById('serviceItemID'+i).value==items[4] && items[4] == 'DROP000021'){
							if(items[3]==""){
								document.getElementById('deptDesc'+i).innerHTML=$("#deptIdAttending option:selected").text();
							}else{
								document.getElementById('deptDesc'+i).innerHTML=items[3];
							}
							document.getElementById('serviceDepartmentID'+i).value=items[2];
							document.getElementById('servicePriceVal'+i).innerHTML=items[7];
							document.getElementById('servicePrice'+i).value=items[7];
							document.getElementById('netPrice'+i).innerHTML=items[7];
							document.getElementById('doctorIdForSer'+i).value=items[8];
							document.getElementById('payerLineID'+i).value=items[9];
							document.getElementById('fullDoctorFee'+i).value=items[18];
							flag=false;
						}
					}
				}
				if(flag){
					var mlastRow	=	document.getElementById('serviceTbl').rows.length-1;
					var tbl 		= 	document.getElementById('serviceTbl');
					var lastRow 	= 	tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);		
				//	alert("===mlastRow======"+mlastRow+"====tbl==="+tbl+"===lastRow=="+lastRow+"===iteration=="+iteration+"==row=="+row);
					var cell0 		= 	row.insertCell(0);
					var textNode 	= 	document.createTextNode(iteration);
					cell0.id		=	'id'+iteration;
					cell0.name		=	'id'+iteration;
					cell0.appendChild(textNode); 
					if(result !="" && items[4]=="DROP000021"){
						var el0h 		= 	document.createElement('input') ;
						el0h.type		=	'hidden';
						el0h.name		=	'fullDoctorFee'+iteration;
						el0h.id			=	'fullDoctorFee'+iteration;
						el0h.value		=	items[18];
						cell0.appendChild(el0h);
					}
					var cell2 		= 	row.insertCell(1);
					var el2 		= 	document.createTextNode(items[1]);
					var el2=document.createElement("div");
					el2.id="matSerDesc"+iteration;
					el2.name="matSerDesc"+iteration;
					var textNode = document.createTextNode(items[1]);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					var el21 		= 	document.createElement('input') ;
					el21.type		=	'hidden';
					el21.name		=	'serviceGroupID'+iteration;
					el21.id			=	'serviceGroupID'+iteration;
					el21.value		=	items[0];
					cell2.appendChild(el21);				
					var cell3 		=	row.insertCell(2);
					var el3=document.createElement("div");
					el3.id="deptDesc"+iteration;
					el3.name="deptDesc"+iteration;
					var deptDesc	=	items[3];
					if(items[4] == 'DROP000021'){
						if(deptDesc==""){
							deptDesc=$("#deptIdAttending option:selected").text();
						}
					}		
					var textNode = document.createTextNode(deptDesc);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					var el31 		= 	document.createElement('input') ;
					el31.type		=	'hidden';
					el31.name		=	'serviceDepartmentID'+iteration;
					el31.id			=	'serviceDepartmentID'+iteration;
					var depId="";
					if(items[2] != ''){
						depId=items[2];
					}else{
						depId=document.getElementById('deptIdAttending').value;
					}
					el31.value		=	depId;
					cell3.appendChild(el31);
					
					if(items[19] == "ZER1" || items[19] == "ZLEI"){//For lab Services only
						var cell4 		= 	row.insertCell(3);
						var el4=document.createElement("div");
						el4.id="grpDesc"+iteration;
						el4.name="grpDesc"+iteration;
						var alink = document.createElement("a");
						alink.id="link"+iteration;
						alink.href = "#k";
						alink.text = items[5];
						el4.appendChild(alink);
						
						var el5=document.createElement("div");
						el5.id="large"+iteration;
						el5.className	=	'large';
						var innerDiv=document.createElement("div");
						innerDiv.id="tip"+iteration;
						innerDiv.className	=	'ttip';
						el5.appendChild(innerDiv);
						el4.appendChild(el5);
						cell4.appendChild(el4);
						//Hidden 
						var el41 		= 	document.createElement('input') ;
						el41.type		=	'hidden';
						el41.name		=	'serviceItemID'+iteration;
						el41.id			=	'serviceItemID'+iteration;
						el41.value		=	items[4];
						cell4.appendChild(el41);
						
						$('#link'+iteration).click(function() {
							$(".ttip").fadeOut("fast");
							$(".large").fadeOut("fast");
							var $this = $(this);
							$.ajax({
								type: "POST",
								url: "episodeAction.do?dispatch=getTestDetails&materialId="+items[4],
								dataType:"json",
								success: function(data){
									if(data.test.length){
										var testsList = "<table><tr><td><b>'"+items[5]+"'</b></td></tr>"
										$.each(data.test, function(key,val){
											testsList += '<tr><td>'+val.testDesc+'</td></tr>';
										});
										testsList += "</table>";
										$this.parent().children('#large'+iteration).html(function() {
											$('#tip'+iteration).css({
												left: $this.position() + '20px',
												top: $this.position() + '50px'
											}).show().html(testsList);
										}).fadeIn("fast");
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Lab Details', 
											message:  'No Test Under This Panel', 
											timeout:   2000 
										});
									
									}
								}
							});
						});
						$('.ttip').mouseleave(function() {
							$(this).hide();
							$(".large").fadeOut("fast");
						});
						
					}else{
						var cell4 		= 	row.insertCell(3);
						var el4=document.createElement("div");
						el4.id="grpDesc"+iteration;
						el4.name="grpDesc"+iteration;
						var textNode = document.createTextNode(items[5]);
						el4.appendChild(textNode);
						cell4.appendChild(el4);
						var el41 		= 	document.createElement('input') ;
						el41.type		=	'hidden';
						el41.name		=	'serviceItemID'+iteration;
						el41.id			=	'serviceItemID'+iteration;
						el41.value		=	items[4];
						cell4.appendChild(el41);
					}
					var cell5 		= 	row.insertCell(4);
					var el5=document.createElement("div");
					el5.id="servicePriceVal"+iteration;
					el5.name="servicePriceVal"+iteration;
					var textNode = document.createTextNode(items[7]);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
					
					var el51 		= 	document.createElement('input');
					el51.type 		= 	'hidden';
					el51.name 		= 	'servicePrice' + iteration;
					el51.id 		= 	'servicePrice' + iteration;
					el51.value		=	items[7];
					cell5.appendChild(el51);
					var cell6 		= 	row.insertCell(5);
					var el6		 	= 	document.createElement('input');
					el6.className	=	'input_field_text';
					el6.type		=	'text';
					el6.name 		= 	'serviceQuantity' + iteration;
					el6.id 			= 	'serviceQuantity' + iteration;
					el6.setAttribute("onkeypress", "return checkQuote();");
					el6.onblur	=	function(){getNetPrice(document.outpatient.serviceTblLength.value)}
					//if(result !="" && items[4]=="DROP000021"){
					el6.readOnly=true;
				//	}else if(result !="" && items[4]=="BEDC000001"){
				//		el6.readOnly=true;
				//	}else{
					//	el6.readOnly=false;
				//	}
					el6.size		=	'2';
					el6.value		=	'1';
					cell6.appendChild(el6); 
					var netPrice	=	parseInt(items[7])*parseInt($('#serviceQuantity'+iteration).val());
					var cell8 		= 	row.insertCell(6);
				    var el8=document.createElement("div");
					el8.id="netPrice"+iteration;
					el8.name="netPrice"+iteration;
					var textNode = document.createTextNode(netPrice);
					el8.appendChild(textNode);
					cell8.appendChild(el8);
					
					var el91 		= 	document.createElement('input');
					el91.type 		= 	'hidden';
					el91.name 		= 	'netAmountId' + iteration;
					el91.id 		= 	'netAmountId' + iteration;
					el91.value		=	netPrice;
					cell8.appendChild(el91); 
					
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'doctorIdForSer' + iteration;
					el11.id 		= 	'doctorIdForSer' + iteration;
					el11.value 		= 	items[8];
					cell8.appendChild(el11);
					
				//	var cell12g 	= 	row.insertCell(12);
					var el121 		= 	document.createElement('input');
					el121.type 	= 	'hidden';
					el121.name 	= 	'payerLineID' + iteration;
					el121.id 		= 	'payerLineID' + iteration;
					el121.value 	= 	items[9];
					cell8.appendChild(el121);
					//Order Id
					var cell17 		= 	row.insertCell(7);
		            var el101 = document.createElement('img');
		             el101.name = 'ServcDel' + iteration;
		             el101.id = 'ServcDel' + iteration;
					 el101.class = 'delete' + iteration;
		             el101.src="images/delete.png";
					
					 el101.onclick = function(){deleteRecordFromServicesTable(iteration,items[7])};
					//  alert("==ss===netPrice=="+netPrice);
					 el101.value		=	items[18];
		             cell17.appendChild(el101);
					document.outpatient.serviceTblLength.value	=	lastRow;
					calculateTotalAmts();
					$("#outpatient").validationEngine();
					//alert("=========="+result);
				}
			}
			
			function getPreviousDayOrders(){
						var patId=document.getElementById('patientId').value;
						var epdId=document.getElementById('episodeId').value;
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
										.done(function(responseText) { 
							//document.getElementById('previousOrders').value=responseText;
						}) 
			}
			function addServiceRows(result) {
				getPreviousDayOrders();
				var items		=	result.split("#");
				var orderedItems	=	document.getElementById('previousOrders').value;
				var n 				= 	orderedItems.indexOf(items[4]);
				var preViousFalg	=	false;
			    var currentFalg		=	false;
				if(parseInt(n)>=0){
					preViousFalg=true;
				}
				var tblLength			=	document.getElementById('serviceTblLength').value;
				for(var i=1;i<=tblLength;i++){
					if(document.getElementById('serviceItemID'+i).value == items[4]){
							currentFalg=true;
						}
					}
				if(preViousFalg || currentFalg){
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Service has been ordered. Do you want to add it?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														Yes: function () {
															$(this).remove();
															adjustServiceTable(result);
														},
														No: function () {
															$(this).dialog("close");
															resetServiceValue();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														resetServiceValue();
													}
												});
										}else{
											adjustServiceTable(result);
										}
				
			}
		/* 	// delete 
			$(document).on("click", ".delete", function(){
        $(this).parents(".midTable tr").remove();
		//alert(lineNo);
		lineNo=lineNo-1;
		//alert(lineNo);
		document.getElementById('serviceTblLength').value=lineNo;
		//alert();
		$(".add-new").removeAttr("disabled");
    }); */
			function sub(){
    	       if(document.getElementById('patientId').value==""){
				alert("Please Select Patient ID");
    	       }else{
				   //alert("loop");
    	    	   var patId=document.getElementById('patientId').value;
   				   var epdId=document.getElementById('episodeId').value;
				   document.getElementById("OpOrderSave").style.pointerEvents = "none";        
                  setTimeout(function () {
                document.getElementById("OpOrderSave").style.pointerEvents = "unset";
                  }, 3000); 
				    document.outpatient.dispatch.value= "saveOpServiceBilling";
   				   $('#outpatient')[0].submit();
    	       }
		   
			}
			                         //Delete from Services Table
									function deleteRecordFromServicesTable(index,price) {
										document.getElementById('ServcDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index,price)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('serviceTblLength').value;
														document.getElementById("serviceTbl").deleteRow(index);
														//alert("index"+index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('id'+i).id			=	'id' + j;
																document.getElementById('id'+j).name			=	'id' + j;
																document.getElementById('serviceGroupID'+i).id			=	'serviceGroupID' + j;
																document.getElementById('serviceGroupID'+j).name			=	'serviceGroupID' + j;
																document.getElementById('serviceDepartmentID'+i).id			=	'serviceDepartmentID' + j;
																document.getElementById('serviceDepartmentID'+j).name			=	'serviceDepartmentID' + j;
																document.getElementById('servicePrice'+i).id			=	'servicePrice' + j;
																document.getElementById('servicePrice'+j).name			=	'servicePrice' + j;
																document.getElementById('netAmountId'+i).id			=	'netAmountId' + j;
																document.getElementById('netAmountId'+j).name			=	'netAmountId' + j;
																document.getElementById('serviceItemID'+i).id			=	'serviceItemID' + j;
																document.getElementById('serviceItemID'+j).name			=	'serviceItemID' + j;
																
																document.getElementById('matSerDesc'+i).id			=	'matSerDesc' + j;
																document.getElementById('matSerDesc'+j).name			=	'matSerDesc' + j;
																document.getElementById('deptDesc'+i).id		=	'deptDesc' + j;
																document.getElementById('deptDesc'+j).name		=	'deptDesc' + j;
																document.getElementById('grpDesc' + i).id		=	'grpDesc' + j;
																document.getElementById('grpDesc' + j).name		=	'grpDesc' + j;
																document.getElementById('servicePriceVal' + i).id			=	'servicePriceVal' + j;
																document.getElementById('servicePriceVal' + j).name			=	'servicePriceVal' + j;
																document.getElementById('serviceQuantity' + i).id		=	'serviceQuantity' + j;
																document.getElementById('serviceQuantity' + j).name	=	'serviceQuantity' + j;
																document.getElementById('netPrice' + i).id			=	'netPrice' + j;
																document.getElementById('netPrice' + j).name		=	'netPrice' + j;
																document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
																document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
																document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j,price)};
																document.getElementById('id' + j).innerHTML 	=	j;
															}(i));	
														}
														
														document.getElementById('serviceTblLength').value		=	length-1;
													    calculateTotalAmts();
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('serviceTblLength').value != 0){
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index,price)};
													}
												}
											});
									}
			
			function printPatient() {
				var patTyp=document.getElementById("PatientId").value;
				var ptype=patTyp.substring(0,3);
				if(ptype!="EXT"){
					var queryString 	= 	"";	 
					var pid				= 	document.getElementById("PatientId").value;	 
					queryString 		= 	queryString +"patientId="+pid+"&";   
					//MM_openBrWindow('patientInfoPrint.jsp?'+queryString,'','width=750,height=900');	
				}
			}
			
			</script>
	 <style>
	.headTable{
	width:100%;
	}
	.headTable tr td{
	width:200px;
	}
	</style>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>OP Services Billing</h3>    
				</div>
			
			<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
			<FORM name="outpatient" id="outpatient" action="oPServicesBillingAction.do" method="post">
				<table width="100%" border="0">
				<tr>
				<td>
				
				</td>
				</tr>
					<tr>
						<td>
						<!-- header part start here -->
						<table width="100%" border="0" class="headTable">
							<tr>
									<td align=right>Patient ID<span class="mandatory">*</span></td>
									<td>
		<%								String pID ="";
										if(request.getParameter("patID")!=null){
											pID = request.getParameter("patID");
										}else{
											if(form.getPatientDetailsTbl()!=null){
											pID=form.getPatientDetailsTbl().getPatientId();
										}}%>
										<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" onkeypress="return checkQuote();" name="patientId" value="<%=pID%>" />
										</td>
							
							<td>
										<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('searchOpdService');" />
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetService()"/>
										
									
								
							</td>
									<%String epdId="";
									if(form!=null && form.getEpisodeId()!=null){
										epdId=form.getEpisodeId();
									}%>
									<td align=right>Episode ID</td>
									<td >
										<input type="text" 	class="input_field_medium" id="episodeId" readonly=" xc" size="20" 	onkeypress="return checkQuote();" name="episodeId" value="<%=episode%>"/>
										<input 	type="hidden" id="receiptNo" name="receiptNo" value=""/>
									</td>
									
									<td align=right>Patient Name</td>
									<td>
										<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="20" onkeypress="return checkQuote();" name="patientName" value="<%=fName%> <%=mName%> <%=lName%>"/>
									</td>
								</tr>
								<tr>
							<td align=right>Gender</td>
							<td>
								<input type="text" class="input_field_medium" id="gender" readonly="readonly" size="20" onkeypress="return checkQuote();" name="gender" value="<%=gender%>"/>
							</td>
							<td></td>
							<td align=right>Age</td>
							<td>
									<input 	type="text" class="input_field_medium" id="age" readonly="readonly" size="15" onkeypress="return checkQuote();" name="age" value="<%=age%>"/>
									<input type="hidden" id="dateofBirth" name="dateofBirth"/>
								</td>
									<td align=right><b>Payer Category :</b></td>
									<td>
									<%	String payerId = "";
										String payerDesc = "";
										int g=0;
										if ( form.getPatientDetailsTbl() != null) {
											Hashtable ht1 =	util.getTPAListpayer(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeId());
											ArrayList listOfIds1 = (ArrayList) ht1.get("Ids");
											Hashtable ht =	util.getTPAListpayer1(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeId());
											ArrayList listOfIds = (ArrayList) ht.get("Ids");
											if (listOfIds != null) {
											g = listOfIds1.size();%>	
									<%			for (int i = 0; i < listOfIds.size(); i++) {
													payerId = listOfIds.get(i).toString();
													payerDesc = ht.get(payerId).toString();
													if(i==0){%>
														<b><%=payerDesc%></b>
									<%				}else{%>
														<%=payerDesc%>
									<%				}
												}
												%>
												
												<input type="hidden"  id="payerId" name="payerId" value="<%=payerId%>"/>
												<input type="hidden"  id="payerName" name="payerName" value="<%=payerDesc%>"/>
												
										<%	}
										}%>
									</td> 
							</tr>
								<tr>
							<td align=right>Department</td>
									<td>
										<input type="text" class="input_field_medium" id="department" readonly="readonly" size="20" onkeypress="return checkQuote();" name="department" value="<%=spacility%>"/>
									</td>
									<td></td>
									<td align=right >Doctor</td>
									<td>
										<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly" size="15" onkeypress="return checkQuote();" name="consultingDr" value="<%=name%>"/>
										<input type="hidden"  id="consultingDrId" name="consultingDrId" value="<%=consultantDrId%>"/>
									</td>
									<%	if(paymenttType.equals("CASH")){%>
									<td align="right">
										Cash <input type="radio" checked name="paymentType" id="cashType" value="cash" onclick="getPaymentType();"/>
									</td>
									<td>
										Credit<input type="radio" name="paymentType" id="creditType" value="credit" onclick="getPaymentType();" />
									</td>
								<%}else{%>
									<td align="right">
										Cash <input type="radio" name="paymentType" id="cashType" value="cash" onclick="getPaymentType();"/>
									</td>
									<td>
										Credit<input type="radio" checked name="paymentType" id="creditType" value="credit" onclick="getPaymentType();" />
									</td>
								<%}%>
							</tr>
								
								<tr id="rateTypeIdForDisp" style="display:none">
							<td width="25%" align="right">Rate Type <span class="mandatory">*</span></td>  
							<td>
								<select id="rateTypeForOp" name="rateTypeForOp" class="input_field_mdropdown validate[required]" >
									<option value="1013"> OPD GENERAL</option> 
							<%		try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<!--<option value="<%=id%>"> <%=desc%></option>	-->				 
							<%				}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
								<td></td>
								<td></td>
								<td></td>
								<td></td>
								<td></td>
								<td></td>
								
								</tr>
								
								</table>
						<!-- header part end here -->
							<!-- sevice order table start here -->
							<!--Service autocomplete code start here -->
		<script>
							$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
								$( "#serviceName" ).autocomplete({
									minLength: 3,
									source: "ajaxAction.do?dispatch=searchInvestigationServices",
									open: function(event, ui) {
									$(this).autocomplete("widget").css({
										"width": 500
									});					
									},
									select: function( event, ui ) {
										$( "#serviceName" ).val( ui.item.matName);
										$( "#serviceId" ).val( ui.item.matId);
										//Added for Issue_369
										getServicePriceandUOM();
										//End for Issue_369
										document.getElementById("serviceName").readOnly=true;
										resetServiceValue();
										return false;
									},
									change: function( event, ui ) {
										if(ui.item==null){
											document.getElementById("serviceName").value='';
											document.getElementById("serviceId").value='';
											return false;
										}else{
											document.getElementById("serviceName").readOnly=true;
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
									.append( "<a>" + item.matName +"-"+item.matGrpName+"-"+item.matDeptName+"</a>" )
									.appendTo( ul );
									
								};	
							});
							function resetPatientValue(){
								document.getElementById('patientId').value="";
								document.getElementById('patientId').readOnly=false;
								document.getElementById('episodeId').value="";
								document.getElementById('patientName').value="";
								document.getElementById('gender').value="";
								document.getElementById('age').value="";
								document.getElementById('department').value="";
								document.getElementById('consultingDr').value="";
							}
							function resetServiceValue(){
								document.getElementById('serviceId').value="";
								document.getElementById('serviceName').value="";
								document.getElementById('serviceName').readOnly=false;
							}
							function calculateTotalAmts(){
								var serTab			=	document.getElementById('serviceTblLength').value;
								var totAmt=0;
									for(var i=1;i<=serTab;i++){
										totAmt=parseInt(totAmt)+parseInt(document.getElementById('netAmountId'+i).value);
									}
									if(document.getElementById('serviceTblLength').value>0){
										document.getElementById('Services').value=totAmt;
									}else{
										document.getElementById('Services').value=0;
									}
								
							}
							function getPaymentType(){
								//alert("heloo");
								var patientId = document.getElementById("patientId").value;
								var episodeId = document.getElementById("episodeId").value;
								if(document.getElementById('payerId').value=='0110000006'){
									document.getElementById("cashType").checked=true;
									document.getElementById("creditType").disabled=true;
								}else{
									document.getElementById("creditType").checked=true;
									document.getElementById("cashType").disabled=true;
								}
							}
							
							function checkQuote() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
						</script>
						<table width="100%">
						<tr id="serviceHideIpd">
							<td align="center"><b>Service Name</b>
								<input type="text" class="input_field_medium" name="serviceName" id="serviceName" onkeypress="return checkQuote();" style="width:200px">
								<input type="hidden" name="serviceId"  id="serviceId">
								<!-- Add Button Disabled -->
								<input type="button" value="Add" onclick="getServicePriceandUOM();" disabled="true"/>
								<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
							<!-- 	<span class="tblFooters">
									<input name="serviceBtn" type="button" value="..." id="serviceBtn" onclick="javascript:PopupCenter('materialSFS.jsp','111',835,650,'search')"/>
								</span> -->
								
							</td>
						</tr>
						<tr align="center" id="serviceHdrId" style="display:table-row;">
							<td colspan="11" align="left"><fieldset class="step"><legend>Services</legend></fieldset></td>
						</tr>
						<tr id="serviceHdrId1" style="display:table-row;">
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;"> 
								<a name="k"></a>
									<table width="100%" border="0" id="serviceTbl" name="serviceTbl">
									<tr class="hder">
									<td >S.No</td>
									<td>Service Group</td>
									<td>Department</td>
									<td>Service</td>
									<td>Unit Price</td>
									<td>Quantity</td>
									<td>Net Amt</td>
									<td>Delete</td>
									</tr>
									</table>
									<input type="hidden" name="serviceTblLength" id="serviceTblLength" value=""/>
								</div>
							</td>
						</tr>
						</table>
		               <table width="100%" border="0">						
						<tr align="center">
									<td colspan="8" style="font-size:14px;font-weight:bold;">Total
										<input type="text" 	class="input_field_medium " id="Services" readonly="readonly" maxlength="14" size="20" onkeypress="return checkQuote();" name="Services" value="" />
										<input type="button" name="OpOrderSave" id="OpOrderSave" value="Save" onclick="sub()"/> 
									</td>
							</tr>
							                <input type="hidden" name="episodeId" id="episodeId" value="<%=epdId%>"  />
												<input type="hidden" name="patientId" id="patientId" value="<%=pID%>" />
												<input type="hidden" id="requestFrom" name="requestFrom" value = "" />
												<input type="hidden" id="epdPatId" name="epdPatId">
										         <input type="hidden" id="episode" name="episode"> 
												 <input type="hidden" id="previousOrders" name="previousOrders">
												 <input type="hidden" id="epdId" name="epdId"> 
												
												
							</table>
							<!-- service order table end here -->
						
										<input type="hidden" id="payerTblLength" name="payerTblLength" value="1"/> 
										<input type="hidden" id="dispatch" name="dispatch">
										
									    <input type="hidden" id="interPatientCategory" name="interPatientCategory"/>		
									
						</td>
					</tr>		
				</table>	

    				
			</form>
		 <div id="patientCategory-content"></div>
		</div>
		</div>
	</body>