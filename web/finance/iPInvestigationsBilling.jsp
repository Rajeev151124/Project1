<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }.ui-widget-overlay {
                background:unset !important;
               }.ui-dialog{
				top: 587px;
				left: 1344px;
				height: auto;
				width: 183px !important;
				display: block;
				}
		</style>
		
	<script>
			$(document).ready(function() {
			$("#outpatient").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%
			if(request.getAttribute("patientId")!=null && !request.getAttribute("patientId").equals("")){%> 
			document.getElementById('epdPatId').value='<%=request.getAttribute("patientId")%>';
			<% }
			if(request.getAttribute("episodeId")!=null &&  !request.getAttribute("episodeId").equals("") ){%>
				document.getElementById('episodeId').value='<%=request.getAttribute("episodeId")%>';
			<%}if(request.getAttribute("receiptId")!=null){
				String id = request.getAttribute("receiptId").toString(); %>
				printFile1('<%=id%>');
	<%		}  %>
		});
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
function printFile1(recId){
				var wind1="";
				wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
		}
		function set(target){ 
			$('.addPointerEvents').addClass('pointerEvents');
							   setTimeout(function () {
				$('.addPointerEvents').removeClass('pointerEvents');
			}, 3000)
			document.outpatient.dispatch.value=target;
				$('#outpatient').trigger('submit');
			 
		}	
		window.onload = function() {
	<%		String msg = "";
			if (request.getAttribute("status") != null) {
				msg = request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
	<%		}
			if(request.getAttribute("patientId")!=null){
				String paId=(String)request.getAttribute("patientId");%>
				document.getElementById("patientId").value='<%=paId%>';
	<%		}
			if (request.getParameter("patient") != null) {
				String paId = (String) request.getAttribute("patient");%>
				document.getElementById("patientId").value='<%=paId%>';
	<%		}
			int j = 1;
			String patid ="";
			String s[] = new String[2];
			if(request.getParameter("patid")!=null){
				patid = request.getParameter("patid");
				s=patid.split("=");
				patid = s[1];
			}
			String patinetType="";
			String fName="";
			String lName="";
			String mName="";
			String dob="";
			String gender="";
			String name="";
			String deptname="";
			String refDoc="";
			String refHos="";
			String discId="";
			String age="";
			String paymenttType="";
			Double outStandingAmt	=	0.0;
			if (request.getAttribute("FormBean") != null) {
				form = (PaymentDetailsTbl) request.getAttribute("FormBean");
				if(form.getPatientDetailsTbl()!=null){
					if(form.getPatientDetailsTbl().getFirstName()!=null){	
						fName=form.getPatientDetailsTbl().getFirstName();
					}
					if(form.getPatientDetailsTbl().getLastName()!=null){
						lName=form.getPatientDetailsTbl().getLastName();
					}
					if(form.getPatientDetailsTbl().getDob()!=null){
						dob=form.getPatientDetailsTbl().getDob().toString();
					}
					if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
				age=form.getAge();
				if(form.getEpisodeDetailsTbl()!=null){
					if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
						name=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
					}else if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
						name=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
					}
					if(form.getEpisodeDetailsTbl()!=null && form.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
						deptname=form.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
					}
					if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
						refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
					}
					if(form.getEpisodeDetailsTbl().getRefHospital()!=null){
						refHos=form.getEpisodeDetailsTbl().getRefHospital();
					}
				}
				if(form.getTotalAuthAmount()!=null){
					outStandingAmt	=	form.getTotalAuthAmount();
				}
				if(form.getDiscountHeaderTbl()!=null){
					discId=form.getDiscountHeaderTbl().getDiscountId();
				}%>
				$('#patientId').attr('readonly', true);
		<%	}if(request.getAttribute("patientType") != null){
		       patinetType=(String)request.getAttribute("patientType");
			   if(patinetType.equals("CREDIT")){
				  paymenttType="CREDIT";
				  
			   }else{
				   paymenttType="CASH";
			   }
		    }%>
	}		
		$(function() {
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForIpPharmacyWithDetails",
					position: {
						my: "right top",
						of: "#patientId",
						collision:"fit",
					},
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
						$( "#patientName" ).val( ui.item.name );
						$( "#lastName" ).val( ui.item.lastName );
						$( "#age" ).val( ui.item.dob );
						$( "#mobileNo" ).val( ui.item.mobile );
						$( "#emailId" ).val( ui.item.emailId );
						$( "#episodeId" ).val( ui.item.episodeId );
						$( "#gender" ).val( ui.item.genderId );
						var doctorName = ui.item.empFirstName +" "+ui.item.empMiddleName+" "+ui.item.empLastName;
						$( "#consultingDr" ).val(doctorName);
						document.getElementById("patientId").readOnly=true;
						$( "#department" ).val( ui.item.deptDesc );
						getCurrentPayerPlanIP(ui.item.id,ui.item.episodeId);
                       	getPaymentType(ui.item.payer);							
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							$( "#firstName" ).val('');
							$( "#lastName" ).val('');
							$( "#age" ).val('');
							$( "#mobileNo" ).val('');
							$( "#emailId" ).val('');
							$( "#gender" ).val('');
							$( "#ageYear" ).val('');
							$( "#ageMonth" ).val('');
							$( "#ageDays" ).val('');
							$( "#department" ).val('');
							return false;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					 .append( "<a>" + item.id + "-" + item.name +"-"+ item.episodeId + "-" + item.gender+ "-" + item.age+"-" + item.mobile+  "</a>" )
					.appendTo( ul );
					
				};	
				paymentModeSelectInitial();
			});
		
	document.addEventListener("keydown", function(event) {
    if (event.key === "Enter") {
        event.preventDefault(); // Stop form submission or unintended clicks
        return false;
    }
});	 
	 function paymentModeSelectInitial(){
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNumber2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			dynamicCal(2);
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			//alert('cheque');
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			dynamicCal(2);
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			dynamicCal(2);
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
		 	function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			if(value==1004 || value==1005){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[required,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[required]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}
			else if(value==1001 || 1007){
				$('#amt2').addClass("validate[required,custom[amount]]");
			}
			
		}
		
		function calcBalance() {
				var recAmt 		= 	document.getElementById('recAmt').value;
				var netamt 		= 	document.getElementById('netAmt').value;
				if(recAmt != null && recAmt != "" && netamt != null && netamt != "") {
					var bal 	= 	parseFloat(netamt)-parseFloat(recAmt);
					document.getElementById('bal').value				=	bal.toFixed(2);
				}
			if(parseInt(recAmt)>parseInt(netamt)){
					
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy billing issue', 
						message:  'Please Received Amount not greater than Total Amount', 
						timeout:   2000 
					});
					document.getElementById("amt2").value ="";
					document.getElementById("recAmt").value ="";
					document.getElementById("bal").value ="";
				}else{
								document.getElementById("amt2").value = parseFloat(document.getElementById("recAmt").value);
				}
				if(recAmt==0.0){
			}else{			
			  /* if(document.getElementById("paymentType").value="cash"){
				document.getElementById("paymentTbl").style.display="table";
				document.getElementById("btnAdd").style.display="table";
			  } */
			}
			var discAmt 		= 	document.getElementById('discAmt').value;   
			if(parseFloat(recAmt)==parseFloat(netamt)){
				if(parseFloat(discAmt)<=0.0){
				}
			}else{			
			}
			}
		
		 function paymentModeSelect(value,iteration){
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="table";
				document.getElementById("batchNo"+iteration).style.display="table";
				document.getElementById("approvalNo"+iteration).style.display="table";
				document.getElementById("tid"+iteration).style.display="table";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1004' || document.getElementById("paymentMode"+iteration).value=='1005'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
			else if(document.getElementById("paymentMode"+iteration).value=='1008'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}
			
			else if(document.getElementById("paymentMode"+iteration).value=='1009'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}
			
			
			else{
				document.getElementById("amt"+iteration).style.display="none";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
		
		function getServicePriceandUOM() {
				var str			=	document.getElementById('serviceId').value;
				var payerLen	=	document.getElementById('payerTblLength').value;
				var episodeRateType	=	document.getElementById('rateTypeForOp').value;
				 var interPatientCategory	=	'';
				 var payer		=	document.getElementById('payerId').value;
				 var payerGrp	=	"";
				 var payerTarrif =	"";
				 getServicePriceMatrix(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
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
			function getPreviousDayOrders(){
						var patId=document.getElementById('patientId').value;
						var epdId=document.getElementById('episodeId').value;
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
										.done(function(responseText) { 
							document.getElementById('previousOrders').value=responseText;
						}) 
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
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);		
					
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
					el6.onblur	=	function(){getNetPrice(document.outpatient.serviceTblLength.value)}
					el6.readOnly=true;
					el6.size		=	'2';
					el6.value		=	'1';
					cell6.appendChild(el6); 
					var netPrice	=	parseInt(items[7]);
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
					var cell10 		= 	row.insertCell(7);
					var el10 		= 	document.createElement('input');
					el10.type 		= 	'checkbox';
					el10.name 		= 	'serPriority' + iteration;
					el10.id 		= 	'serPriority' + iteration;
					cell10.appendChild(el10);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'doctorIdForSer' + iteration;
					el11.id 		= 	'doctorIdForSer' + iteration;
					el11.value 		= 	items[8];
					cell10.appendChild(el11);
					var cell12 		= 	row.insertCell(8);
					if(result==""){
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'text';
						el12.name 		= 	'reasonForCancelSer' + iteration;
						el12.id 		= 	'reasonForCancelSer' + iteration;
						el12.size		=	40;
						el12.onblur		=	function(){checkCharacter(iteration)};
						}else{
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'hidden';
						el12.name 		= 	'reasonForCancelSer' + iteration;
						el12.id 		= 	'reasonForCancelSer' + iteration;
						el12.onblur		=	function(){checkCharacter(iteration)};
				       }
					cell12.appendChild(el12);
					
					//Order Id
					var cell17 		= 	row.insertCell(9);
					var el17=document.createElement("div");
					el17.id="orderId"+iteration;
					el17.name="orderId"+iteration;
					
					cell17.appendChild(el17);
					//Capture From
					var cell18 		= 	row.insertCell(10);
					var el18=document.createElement("div");
					el18.id="captureFrom"+iteration;
					el18.name="captureFrom"+iteration;
			
					cell18.appendChild(el18);
					//Generated Time
					var cell19 		= 	row.insertCell(11);
					var el19=document.createElement("div");
					el19.id="generatedTime"+iteration;
					el19.name="generatedTime"+iteration;
					cell19.appendChild(el19);
					
					var cell12g 	= 	row.insertCell(12);
					var el121g 		= 	document.createElement('input');
					el121g.type 	= 	'hidden';
					el121g.name 	= 	'payerLineID' + iteration;
					el121g.id 		= 	'payerLineID' + iteration;
					el121g.value 	= 	items[9];
					cell12g.appendChild(el121g);
					//var cell13 		= 	row.insertCell(11);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'serviceRenderedIdOpd' + iteration;
					el13.id 		= 	'serviceRenderedIdOpd' + iteration;
					cell12g.appendChild(el13);
					var cell14 		= 	row.insertCell(13);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceAvailed' + iteration;
					el14.id 		= 	'serviceAvailed' + iteration;
					cell14.appendChild(el14);
					
					var cell15 		= 	row.insertCell(14);
					var el45 		= 	document.createElement('input') ;
					el45.type		=	'hidden';
					el45.name		=	'serviceAlias'+iteration;
					el45.id			=	'serviceAlias'+iteration;
					el45.value		=	items[5];
					cell15.appendChild(el45);
					
					var cell16 		= 	row.insertCell(15);
					var el46 		= 	document.createElement('input') ;
					el46.type		=	'hidden';
					el46.name		=	'serviceCode'+iteration;
					el46.id			=	'serviceCode'+iteration;
					el46.value		=	items[10];
					cell16.appendChild(el46);
					var el466 		= 	document.createElement('input') ;
					el466.type		=	'hidden';
					el466.name		=	'serPackId'+iteration;
					el466.id		=	'serPackId'+iteration;
					el466.value		=	items[11];
					cell16.appendChild(el466);
					
					var el467 		= 	document.createElement('input') ;
					el467.type		=	'hidden';
					el467.name		=	'roomCharge'+iteration;
					el467.id		=	'roomCharge'+iteration;
					el467.value		=	items[12];
					cell16.appendChild(el467);
					var el468 		= 	document.createElement('input') ;
					el468.type		=	'hidden';
					el468.name		=	'nursingCare'+iteration;
					el468.id		=	'nursingCare'+iteration;
					el468.value		=	items[13];
					cell16.appendChild(el468);
					var el469 		= 	document.createElement('input') ;
					el469.type		=	'hidden';
					el469.name		=	'medicalSupportFacility'+iteration;
					el469.id		=	'medicalSupportFacility'+iteration;
					el469.value		=	items[14];
					cell16.appendChild(el469);
					var el470 		= 	document.createElement('input') ;
					el470.type		=	'hidden';
					el470.name		=	'addnlNursingCare'+iteration;
					el470.id		=	'addnlNursingCare'+iteration;
					el470.value		=	items[15];
					cell16.appendChild(el470);
					var el471 		= 	document.createElement('input') ;
					el471.type		=	'hidden';
					el471.name		=	'addnlMedicalSupportFacility'+iteration;
					el471.id		=	'addnlMedicalSupportFacility'+iteration;
					el471.value		=	items[16];
					cell16.appendChild(el471);
					 var el472 		= 	document.createElement('input') ;
					el472.type		=	'hidden';
					el472.name		=	'luxuryTaxAmt'+iteration;
					el472.id		=	'luxuryTaxAmt'+iteration;
					el472.value		=	items[17];
					cell16.appendChild(el472);
					
		            var el101 = document.createElement('img');
		             el101.name = 'ServcDel' + iteration;
		             el101.id = 'ServcDel' + iteration;
					 el101.class = 'delete' + iteration;
		             el101.src="images/delete.png";
					 el101.onclick = function(){deleteRecordFromServicesTable(iteration,items[7])};
					 el101.value		=	items[18];
		             cell17.appendChild(el101);
					 
					document.outpatient.serviceTblLength.value	=	lastRow;
					calculateTotalAmts();
					$("#outpatient").validationEngine();
					
				}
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
				function calculateTotalAmts(){
						var serTab			=	document.getElementById('serviceTblLength').value;
						var totAmt=0;
						for(var i=1;i<=serTab;i++){
						    totAmt=parseInt(totAmt)+parseInt(document.getElementById('netAmountId'+i).value);
						}
						if(document.getElementById('serviceTblLength').value>0){
							document.getElementById('netAmt').value=totAmt;
						}else{
							document.getElementById('netAmt').value=0;
						}
				}
						function sub(){
				            var patId=document.getElementById('patientId').value;
				            var epdId=document.getElementById('episodeId').value;
				            document.outpatient.dispatch.value= "saveIpServiceBilling";
				            $('#outpatient')[0].submit();
	                      }
						  
										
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
																document.getElementById('serPriority' + i).id		=	'serPriority' + j;
							                                    document.getElementById('serPriority' + j).name		=	'serPriority' + j;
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
																document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
																document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
																document.getElementById('doctorIdForSer' + i).id		=	'doctorIdForSer' + j;
																document.getElementById('doctorIdForSer' + j).name	=	'doctorIdForSer' + j;
																document.getElementById('reasonForCancelSer' + i).id		=	'reasonForCancelSer' + j;
																document.getElementById('reasonForCancelSer' + j).name	=	'reasonForCancelSer' + j;
																document.getElementById('orderId' + i).id		=	'orderId' + j;
																document.getElementById('orderId' + j).name	=	'orderId' + j;
																document.getElementById('captureFrom' + i).id		=	'captureFrom' + j;
																document.getElementById('captureFrom' + j).name	=	'captureFrom' + j;
																document.getElementById('generatedTime' + i).id		=	'generatedTime' + j;
																document.getElementById('generatedTime' + j).name	=	'generatedTime' + j;
																document.getElementById('payerLineID' + i).id		=	'payerLineID' + j;
																document.getElementById('payerLineID' + j).name	=	'payerLineID' + j;
																document.getElementById('serviceRenderedIdOpd' + i).id		=	'serviceRenderedIdOpd' + j;
																document.getElementById('serviceRenderedIdOpd' + j).name	=	'serviceRenderedIdOpd' + j;
																document.getElementById('serviceAvailed' + i).id		=	'serviceAvailed' + j;
																document.getElementById('serviceAvailed' + j).name	=	'serviceAvailed' + j;
																document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
																document.getElementById('serviceCode' + j).name	=	'serviceCode' + j;
																document.getElementById('serPackId' + i).id		=	'serPackId' + j;
																document.getElementById('serPackId' + j).name	=	'serPackId' + j;
																document.getElementById('roomCharge' + i).id		=	'roomCharge' + j;
																document.getElementById('roomCharge' + j).name	=	'roomCharge' + j;
																document.getElementById('nursingCare' + i).id		=	'nursingCare' + j;
																document.getElementById('nursingCare' + j).name	=	'nursingCare' + j;
																document.getElementById('medicalSupportFacility' + i).id		=	'medicalSupportFacility' + j;
																document.getElementById('medicalSupportFacility' + j).name	=	'medicalSupportFacility' + j;
																document.getElementById('addnlNursingCare' + i).id		=	'addnlNursingCare' + j;
																document.getElementById('addnlNursingCare' + j).name	=	'addnlNursingCare' + j;
																document.getElementById('addnlMedicalSupportFacility' + i).id		=	'addnlMedicalSupportFacility' + j;
																document.getElementById('addnlMedicalSupportFacility' + j).name	=	'addnlMedicalSupportFacility' + j;
																document.getElementById('luxuryTaxAmt' + i).id		=	'luxuryTaxAmt' + j;
																document.getElementById('luxuryTaxAmt' + j).name	=	'luxuryTaxAmt' + j;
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
		function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			if(lastRow < 20){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				var cell10 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'paymentMode' + iteration;
				el0.id 			= 	'paymentMode' + iteration;
				cell10.align	=	'center'
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption)						
				<% try{
					 Hashtable ht			=	util.getPaymentModeList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el0.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				
				// create a new cell   --1 text field name
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[optional]';
				el4.style.display='none';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				cell14.align	=	'center'
				el4.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getBankList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el4.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>																		
				cell14.appendChild(el4);
				// create a new cell   --5 //text field validation 
				var cell15 		= 	row.insertCell(5);
				var el5 		= 	document.createElement('SELECT');
				el5.name 		= 	'cardType' + iteration;
				el5.id 			= 	'cardType' + iteration;
				el5.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				var objOption4	=	document.createElement('option');
				var objOption5	=	document.createElement('option');
				var objOption6	=	document.createElement('option');
				objOption1.text	=	"VISA Card"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"VISA ELECTRON"; 
				objOption2.value=	"VISAELECTRON";
				objOption3.text	=	"MASTER CARD"; 
				objOption3.value=	"MASTERCARD";
				objOption4.text	=	"MAESTRO"; 
				objOption4.value=	"MAESTRO";
				objOption5.text	=	"CIRRUS"; 
				objOption5.value=	"CIRRUS";
				objOption6.text	=	"AMERICAN EXPRESS"; 
				objOption6.value=	"AMERICANEXPRESS";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				el5.options.add(objOption4)
				el5.options.add(objOption5)
				el5.options.add(objOption6)
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNo' + iteration;
					el6.id = 'batchNo' + iteration;
					el6.className	=	"input_field_medium validate[optional]"; 
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[optional]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[optional,custom[onlyNumbers,minSize[3]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				//added code for date
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				//added code for cheque/neft R.no
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				//added code for remarks
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				//create a cell for delete --7
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromPaymentTable(iteration)};
				cell11.appendChild(el11);
				dynamicCal(iteration);
					document.getElementById("paymentTblLength").value	=	lastRow;
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
function amountBalance(value,iteration){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			var amt=0.00;
			for(var i=3;i<lastRow;i++){
				if(document.getElementById("amt"+i).value !=''){
					amt	=	amt	+ parseFloat(document.getElementById("amt"+i).value);
				}	
			}
			var payingAmt	=	parseFloat(document.getElementById("recAmt").value);
			var remain		=	payingAmt	-	amt;
			if(remain >0){
				document.getElementById("amt2").value	=	remain;
			}else{
				document.getElementById("amt2").value	=	0.00;
			}
			//alert(value);
		}		
function deleteRecordFromPaymentTable(index) {

		document.getElementById('rowDel' + index).onclick	=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromPaymentTable(index)};
					},
					Yes: function () {
						var length=document.getElementById('paymentTbl').rows.length-1;
						document.getElementById("paymentTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								  $("#chequeDate" + i).datepicker("destroy");
								document.getElementById('paymentMode'+i).id			=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).name		=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).onchange 	= 	function() { paymentModeSelect(this.value,j)};
								document.getElementById('amt'+i).id					=	'amt' + j;
								document.getElementById('amt'+j).name				=	'amt' + j;
								document.getElementById('holderName' + i).id		=	'holderName' + j;
								document.getElementById('holderName' + j).name		=	'holderName' + j;
								document.getElementById('cardNumber' + i).id		=	'cardNumber' + j;
								document.getElementById('cardNumber' + j).name		=	'cardNumber' + j;
								document.getElementById('bank' + i).id				=	'bank' + j;
								document.getElementById('bank' + j).name			=	'bank' + j;
								document.getElementById('cardType' + i).id			=	'cardType' + j;
								document.getElementById('cardType' + j).name		=	'cardType' + j;
								document.getElementById('approvalNo' + i).id		=	'approvalNo' + j;
								document.getElementById('approvalNo' + j).name		=	'approvalNo' + j;
								document.getElementById('tid' + i).id		=	'tid' + j;
								document.getElementById('tid' + j).name		=	'tid' + j;
								document.getElementById('chequeDate'+i).id			=	'chequeDate' + j;
								document.getElementById('chequeDate'+j).name		=	'chequeDate' + j;
								document.getElementById('batchNo' + i).id			=	'batchNo' + j;
								document.getElementById('batchNo' + j).name			=	'batchNo' + j;
								document.getElementById('rowDel' + i).id			=	'rowDel' + j;
								document.getElementById('rowDel' + j).name			=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromPaymentTable(j)};
							$("#chequeDate" + j).datepicker({ minDate: 0 });
							}(i));	
						}
						document.getElementById('paymentTblLength').value		=	length-1;
						if(document.getElementById('paymentTblLength').value == 0) {
							document.getElementById("paymentTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('paymentTblLength').value != 0){
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromPaymentTable(index)};
					}
				},
					 create: function() {
						var dialogElement = $(this);
						var windowWidth = $(window).width();
						var windowHeight = $(window).height();
						var dialogWidth = dialogElement.width();
						var dialogHeight = dialogElement.height();

						// Calculate the top and left positions to center the dialog
						var top = (windowHeight - dialogHeight) / 5;
						var left = (windowWidth - dialogWidth) / 2;
						// Set the dialog's position manually
						dialogElement.dialog("option", "position", [left, top]);
					}

				
			});
	}			
function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}		
	function getPaymentType(value){
			 
				var patientId = document.getElementById("patientId").value;
				var episodeId = document.getElementById("episodeId").value;
				 if(value=='CASH'){
					//alert("-----------if----------"+ value);
				//document.getElementById('paymentTbl').style.display='table';				
                   // document.getElementById('PaymentModeAddButtonId').style.display='table';	
					//document.getElementById("pName").value 	='CASH';
					//document.getElementById("payer1").value	='CASH';	
                    document.getElementById("netAmt").disabled=true;
                    document.getElementById("bal").disabled=true;	
					document.getElementById("cashType").checked=true;
					document.getElementById("creditType").disabled=true;					
				}else{//alert("-----------el----------"+ value);
				    $('.recAmtId span').remove();
				    document.getElementById('paymentTbl').style.display='none';					
                    document.getElementById('PaymentModeAddButtonId').style.display='none';	
					document.getElementById("netAmt").disabled=true;
                    document.getElementById("recAmt").disabled=true;
                    document.getElementById("bal").disabled=true;
					
					//creditType
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getPatientPayerType&patientId="+patientId+"&episodeId="+episodeId,
						dataType:"json",
						success: function(data){
							if(data.length){
								$.each(data, function(i,data){
										document.getElementById("pName").value  = data.payerName; 
										document.getElementById("payer1").value = data.payerName; 
								});
							if(document.getElementById("pName").value=='CASH'){

								/* jQuery.blockUI({ 
									theme:     true, 
									title:    'OP Pharmacy', 
									message:  'You Are A Cash Patient. You Cannot Change Into Credit Mode ', 
									timeout:   2000
								}); */
								$('.recAmtId').append("<span class='mandatory'>*</span>");
								document.getElementById('paymentTbl').style.display='table';				
                                document.getElementById('PaymentModeAddButtonId').style.display='table';
								
								document.getElementById("cashType").disabled=false;
								document.getElementById("cashType").checked=true;
								document.getElementById("creditType").disabled=true;
								document.getElementById("pName").value 	='CASH';
					            document.getElementById("payer1").value	='CASH'; 	
								document.getElementById("recAmt").disabled=false;
                                document.getElementById("bal").disabled=false;
							}else{
								document.getElementById("creditType").disabled=false;
								document.getElementById("cashType").disabled=true;
								document.getElementById("creditType").checked=true;
							}
							}
						}
						
					});
			    }
			}	
		function checkBalance(){
			var payingAmt	=	parseFloat(document.getElementById("recAmt").value);
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
				//alert("totalAmt");
				
			}
			if(document.getElementById("netAmt").value == ""){
					jQuery.blockUI({ 
					theme:     true, 
					title:    'Ip Investigation Billing', 
					message:  'Please add atleast one service', 
					timeout:   2000 
				});
				return false;
			}
			//alert("============"+document.getElementById("pName").value);
			if((document.getElementById("pName").value=="CASH") && payingAmt != totalAmt){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}
			var formStatus=$('#outpatient').validationEngine('validate');
			//alert("set"+formStatus);
			 if(formStatus){
				 return true;
			 }else{
				 return false;
			 }
			return true;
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
					<h3>IP Investigations Billing</h3>    
				</div>
			
			<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
			<FORM name="outpatient" id="outpatient" action="iPInvestigationsBillingAction.do" method="post">
				<table width="100%" border="0">
				<tr>
				<td>
				
				</td>
				</tr>
					<tr>
						<td>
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
										<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required,custom[onlyLetterNumber]]" maxlength="14" size="20" value="<%=pID%>" />
										</td>
							
							<td>
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValue()"/>
							</td>
									<%String epdId="";
									if(form.getEpisodeDetailsTbl()!=null){
										epdId=form.getEpisodeDetailsTbl().getEpisodeId();
									}%>
									<td align=right>Episode ID</td>
									<td >
										<input type="text" 	class="input_field_medium" id="episodeId" readonly="readonly" size="20" name="episodeId" value="<%=epdId%>"/>
										<input 	type="hidden" id="receiptNo" name="receiptNo" value="<%=form.getReceiptNo()%>"/>
									</td>
									
									<td align=right>Patient Name</td>
									<td>
										<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=fName%> <%=mName%> <%=lName%>"/>
									</td>
								</tr>
								<tr>
							<td align=right>Gender</td>
							<td>
							<select style="width:144px" name="gender" id="gender" class="input_field_dropdown validate[required]" style="pointer-events: none;">
									<option value="" selected="">Select</option>
									<option value="1001">Male</option>
									<option value="1002">Female</option>
								</select>
							</td>
							<td></td>
							<td align=right>Age</td>
							<td>
									<input 	type="text" class="input_field_medium" id="age" readonly="readonly" size="15" name="age" value="<%=age%>"/>
									<input type="hidden" id="dateofBirth" name="dateofBirth"/>
								</td>
									<td align=right><b>Payer Category :</b></td>
									<td>
								<!--	<%	String payerId = "";
										String payerDesc = "";
										int g=0;
										if ( form.getPatientDetailsTbl() != null) {
											Hashtable ht1 =	util.getTPAListpayer(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
											ArrayList listOfIds1 = (ArrayList) ht1.get("Ids");
											Hashtable ht =	util.getTPAListpayer1(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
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
										}%>-->
										<input type="hidden"  id="payerId" name="payerId" value=""/>
												<input type="hidden"  id="payerName" name="payerName" value=""/>
												
										Cash <input type="radio" checked name="paymentType" id="cashType" value="cash" onclick="getPaymentType(this.value);"/>
										Credit<input type="radio" checked name="paymentType" id="creditType" value="credit" onclick="getPaymentType(this.value);"/>
									</td> 
							</tr>
								<tr>
							<td align=right>Department</td>
									<td>
										<input type="text" class="input_field_medium" id="department" readonly="readonly" size="20" name="department" value="<%=deptname%>"/>
									</td>
									<td></td>
									<td align=right >Doctor</td>
									<td>
										<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly" size="15" name="consultingDr" value="<%=name%>"/>
									</td>
								<!--<%	if(paymenttType.equals("CASH")){%>
									<td align="right">
										
									</td>
									<td>
										Credit<input type="radio" name="paymentType" id="creditType" value="credit" />
									</td>
								<%}else{%>
									<td align="right">
										Cash <input type="radio" name="paymentType" id="cashType" value="cash"/>
									</td>
									<td>
										
									</td>
								<%}%>-->
							</tr>
								
								<tr id="rateTypeIdForDisp"  style="display:none">
							<td width="25%" align="right">Rate Type <span class="mandatory">*</span></td>  
							<td>
								<select id="rateTypeForOp" name="rateTypeForOp" class="input_field_mdropdown validate[required]" >
									<option value="1013"> IPD GENERAL</option> 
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
								<td></td>	<td></td><td></td><td></td><td></td><td></td>
							</tr>
						</table>
						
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
										getServicePriceandUOM();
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
							
						</script>
						<table width="100%">
						<tr id="serviceHideIpd">
							<td align="center"><b>Service Name</b>
								<input type="text" class="input_field_medium" name="serviceName" id="serviceName" style="width:200px">
								<input type="hidden" name="serviceId"  id="serviceId">
								<!-- Add Button Disabled -->
								<input type="button" value="Add" onclick="getServicePriceandUOM();" disabled="true" style="display:none;"/>
								<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()" style="display:none;"/>
								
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
									<td>Priority</td>
										</tr>
									</table>
									<input type="hidden" name="serviceTblLength" id="serviceTblLength" value=""/>
								</div>
							</td>
						</tr>
						</table>
						
						<!--Rahiman payment grids code start here -->
							<table width="100%" border="0">
							<tr>
							<td colspan="20">
									
									<tr style="display:none">
										<td align="right">Discount: Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="discAmt" name="discAmt" class="input_field_medium validate[custom[amount]]" onchange="GetPercentage()" > <input type="text" id="disc" name="disc" size="5" class="input_field_medium " onchange="GetOfferAmount()">% </td>
										<td align="right">Reason For Discount</td>
										<td>&nbsp;<textarea id="discAuthorisedBy" name="discAuthorisedBy"></textarea></td>
									</tr>
									
									
									<tr>
										<td align="right">Total Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="netAmt" name="netAmt"  value="" class="input_field_medium validate[custom[amount],maxSize[15]]"  ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right" class="recAmtId">Received Amount<span class="mandatory">*</span></td>
										<td>&#x20b9; &nbsp;<input type="text" id="recAmt" name="recAmt" class="input_field_medium validate[required,custom[amount],maxSize[15]]" onblur="calcBalance();"></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Outstanding Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="bal" name="bal" class="input_field_medium " readonly></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									
									<tr>
										<td colspan="6">
											<table width="100%" border="0" id="paymentTbl">
												<tr align="center">
												   <td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
												</tr>
												<tr class="hder">
													<td width="12%">Payment Mode<span class="mandatory">*</span></td>
													<td width="5%">Amount<span class="mandatory">*</span></td>
													<td width="12%">Card Holder Name<span class="mandatory">*</span></td>
													<td width="12%">Card Number<span class="mandatory">*</span></td>
													<td width="12%">Bank<span class="mandatory">*</span></td>
													<td width="12%">Card Type</td>
													<td width="8%">Batch Number</td>
													<td width="7%">Invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
												</tr>
												<tr>
													<td align="center">
														<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);"class="input_field_mdropdown validate[required]">
															<option  value="" >Select</option>
																<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("Cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else{%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
															     }	
															}catch(Exception ex){
																	ex.printStackTrace();
																} %>	
														</select>
															<script>
													 $("#paymentMode2 option[value=1007]").hide();
															</script>
														
													</td>
													<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" style="display:table"/></td>
													<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" style="display:table"/></td>
													<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required, custom[onlyNumbers,minSize[4],maxSize[16]]]" style="display:table"/></td>
													<td align="center"><select id="bank2" name="bank2" class="input_field_medium validate[required]" style="display:table">
															<option value="" >Select</option>
															<%
															try {
															Hashtable ht = util.getBankList();
															ArrayList listOfIds = (ArrayList) ht.get("Ids");
															int id = 0;
															String desc = "";
															for (int i = 0; i < listOfIds.size(); i++) {
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
															<option  value="<%=id%>"><%=desc%></option>
												<%			}
														} catch (Exception ex) {
																ex.printStackTrace();
															}%>
														</select>
													</td>
													<td align="center"><select id="cardType2" name="cardType2"  style="display:table">
														<option value="" >Select</option>
														<option value="VISA" >VISA Card</option>
														<option value="VISAELECTRON" >VISA ELECTRON</option>
														<option value="MASTERCARD" >MASTER CARD</option>
														<option value="MAESTRO" >MAESTRO</option>
														<option value="CIRRUS">CIRRUS</option>
														<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
													</select>
												</td>
												<td align="center"><input type="text" name="batchNumber2" id="batchNumber2"  style="display:table"/></td>
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:table"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2"  class="input_field_medium validate[optional,custom[onlyNumbers,minSize[3]]]" style="display:table"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" > </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:table"/></td>
												
												<td align="center"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="PaymentModeAddButtonId" style="display:table;">
										<td colspan="4" align="right">
											<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
										</td>
									</tr>
									<TR>
									<input type="hidden" name="confirm" id="confirm" >
									<TH class=tblFooters align=right colSpan=7>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" 
									  onclick="if(checkBalance()){
										  console.log('checkblance true');
									  set('saveIpServiceBilling');document.getElementById('save').disabled=true}else{
									   console.log
									  ('checkblance false');document.getElementById('save').disabled=false;return false;}"">
										<input type="hidden" name="patientId" id="patientId" value="<%=pID%>" />
										<input type="hidden" id="requestFrom" name="requestFrom" value = "" />
										<input type="hidden" id="epdPatId" name="epdPatId">
										<input type="hidden" id="epdId" name="epdId"> 
										<input type="hidden" id="payerTblLength" name="payerTblLength" value="1"/>
										<input type="hidden" id="interPatientCategory" name="interPatientCategory"/>
										<input type="hidden" id="dispatch" name="dispatch">
										<input type="hidden" id="pName" name="pName">
										<input type="hidden" id="payer1" name="payer1">
										<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
											<input type="hidden" name="previousOrders" id="previousOrders">
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										
									</TH>
								</TR>	
							</td>
						</tr>
					</table>		
				</td>
			</table>			
		</form>
	<div id="patientCategory-content"></div>
  </div>
 </div>
</body>
